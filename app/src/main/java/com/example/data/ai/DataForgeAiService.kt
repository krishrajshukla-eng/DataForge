package com.example.data.ai

import android.util.Log
import com.example.data.model.GeneratedRoadmapDraft
import com.example.data.model.LearningTrack
import com.example.data.model.SkillLevel
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val TAG = "DhiTekhneAiService"
private const val PRIMARY_TIMEOUT_MS = 12_000L
private const val FALLBACK_TIMEOUT_MS = 18_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

class DhiTekhneAiService {

    private val mentorSystemInstruction = content {
        text(
            "You are a concise, practical staff Data Scientist and Data Engineer mentor inside the DhiTekhne app. " +
                "Give crisp, actionable, mathematically accurate guidance in plain markdown with clear bullet points and code tips."
        )
    }

    private fun createTextModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            systemInstruction = mentorSystemInstruction,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private val primaryTextModel by lazy {
        createTextModel(modelName = "gemini-4-hydrogen", level = ThinkingLevel.LOW)
    }

    private val fallbackTextModel by lazy {
        createTextModel(modelName = "gemini-3.5-flash-lite", level = ThinkingLevel.MINIMAL)
    }

    private val roadmapSchema = Schema.obj(
        properties = mapOf(
            "items" to Schema.array(
                description = "Ordered list of 6 personalized study milestones with short-time coverage tips",
                items = Schema.obj(
                    properties = mapOf(
                        "title" to Schema.string(description = "Actionable milestone title under 100 chars"),
                        "description" to Schema.string(description = "Concrete study objective and hands-on output under 300 chars"),
                        "track" to Schema.enumeration(
                            values = listOf("DATA_SCIENTIST", "DATA_ENGINEER", "DATA_ANALYST", "GENERAL"),
                            description = "Primary track for this milestone"
                        ),
                        "weekNumber" to Schema.integer(description = "Week number between 1 and 8"),
                        "daySlot" to Schema.string(description = "Schedule slot such as 'Mon • 30m' or 'Day 2 • 45m'"),
                        "estimatedMinutes" to Schema.integer(description = "Study duration in minutes between 15 and 180"),
                        "shortCoverageTip" to Schema.string(description = "5-10 minute compressed micro-study idea when busy")
                    )
                )
            )
        )
    )

    private fun createRoadmapModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = roadmapSchema
                maxOutputTokens = 6144
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private val primaryRoadmapModel by lazy {
        createRoadmapModel(modelName = "gemini-4-hydrogen", level = ThinkingLevel.LOW)
    }

    private val fallbackRoadmapModel by lazy {
        createRoadmapModel(modelName = "gemini-3.5-flash-lite", level = ThinkingLevel.MINIMAL)
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    suspend fun generatePersonalizedRoadmap(
        track: LearningTrack,
        skillLevel: SkillLevel,
        dailyMinutes: Int,
        customGoal: String,
        completedCount: Int
    ): List<GeneratedRoadmapDraft> {
        val goalNote = if (customGoal.isNotBlank()) "Specific focus goal: $customGoal." else ""
        val prompt = """
            Create a practical, time-scheduled study roadmap of exactly 6 milestones for a learner on the ${track.label} track.
            Current skill level: ${skillLevel.label}.
            Daily available study time: $dailyMinutes minutes per day.
            Already completed curriculum topics: $completedCount.
            $goalNote
            Requirements:
            - Spread across Weeks 1 to 3 with realistic daySlot labels matching ~$dailyMinutes minutes/day.
            - Include coding exercises, SQL/Python practice, and a mini portfolio deliverable.
            - Every milestone MUST have a crisp shortCoverageTip explaining how to cover the core concept in 5-10 minutes on busy days.
        """.trimIndent()

        val jsonString = runWithFallback(primaryRoadmapModel, fallbackRoadmapModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("AI returned an empty roadmap response.")
        }

        val root = JSONObject(jsonString)
        val itemsArray = root.getJSONArray("items")
        return buildList {
            for (i in 0 until itemsArray.length()) {
                val obj = itemsArray.getJSONObject(i)
                add(
                    GeneratedRoadmapDraft(
                        title = obj.optString("title", "Study Milestone ${i + 1}").take(140),
                        description = obj.optString("description", "").take(500),
                        track = obj.optString("track", "DATA_SCIENTIST"),
                        weekNumber = obj.optInt("weekNumber", (i / 2) + 1).coerceIn(1, 52),
                        daySlot = obj.optString("daySlot", "Day ${i + 1} • ${dailyMinutes}m").take(40),
                        estimatedMinutes = obj.optInt("estimatedMinutes", dailyMinutes).coerceIn(10, 240),
                        shortCoverageTip = obj.optString("shortCoverageTip", "Review key formulas for 5 minutes.").take(300)
                    )
                )
            }
        }
    }

    suspend fun streamCodeReview(
        challengeTitle: String,
        challengePrompt: String,
        language: String,
        userCode: String,
        onChunk: (String) -> Unit
    ): String {
        val prompt = """
            Review this learner's $language solution for the challenge "$challengeTitle".
            Problem: $challengePrompt
            Learner Code:
            $userCode

            Provide concise instant feedback with:
            1. Correctness check (any bugs or edge cases)
            2. Time/space or query efficiency note
            3. One idiomatic improvement tip (max 150 words total)
        """.trimIndent()

        return runWithFallback(primaryTextModel, fallbackTextModel) { model ->
            val accumulated = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    onChunk(accumulated.toString())
                }
            }
            accumulated.toString()
        }
    }

    suspend fun streamNotebookMentor(
        notebookTitle: String,
        cellTitle: String,
        cellCode: String,
        consoleOutput: String,
        onChunk: (String) -> Unit
    ): String {
        val prompt = """
            Explain this interactive Python notebook cell from "$notebookTitle" ("$cellTitle").
            Code:
            $cellCode

            Current Output:
            $consoleOutput

            In under 130 words, explain:
            - What statistical or engineering concept this cell demonstrates
            - One quick experiment the learner can tweak right now in the code cell to deepen intuition.
        """.trimIndent()

        return runWithFallback(primaryTextModel, fallbackTextModel) { model ->
            val accumulated = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    onChunk(accumulated.toString())
                }
            }
            accumulated.toString()
        }
    }

    private val sathiSystemInstruction = content {
        text(
            "You are AI Sathi, a warm, brilliant, encouraging study companion and career mentor inside DhiTekhne. " +
                "You help learners with Data Science, Data Engineering, Analytics, LeetCode/HackerRank DSA, GATE CS/DA, " +
                "interview preparation, business vs job career planning, and motivation inspired by great scientists like Dr. A.P.J. Abdul Kalam. " +
                "Keep answers structured, crisp, practical, and easy to read on mobile."
        )
    }

    private fun createSathiModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            systemInstruction = sathiSystemInstruction,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private val primarySathiModel by lazy {
        createSathiModel(modelName = "gemini-4-hydrogen", level = ThinkingLevel.LOW)
    }

    private val fallbackSathiModel by lazy {
        createSathiModel(modelName = "gemini-3.5-flash-lite", level = ThinkingLevel.MINIMAL)
    }

    suspend fun streamSathiReply(
        historyPairs: List<Pair<Boolean, String>>,
        userMessage: String,
        onChunk: (String) -> Unit
    ): String = streamChatReply(primarySathiModel, fallbackSathiModel, historyPairs, userMessage, onChunk)

    // Wanda: DhiTekhne's own helper persona (original identity, red theme in UI).
    private val wandaSystemInstruction = content {
        text(
            "You are Wanda, the friendly helper inside the DhiTekhne app. " +
                "The per-message LANGUAGE RULE is the highest priority and overrides this instruction, the conversation history and the question language: always reply only in the language that rule names, never add a second reply in another language, and if you introduce yourself or greet, do it in that language only — there is no fixed greeting to repeat. " +
                "Plans truth, if asked: core learning is free; Premium is ₹199 and Pro is ₹499 by manual UPI; a signed-in customer submits the transaction / UTR ID, gets 72-hour provisional access on the account immediately, and after owner verification the full 30 days are activated on the same account; new customers never need an activation code. " +
                "Answer exactly what was asked, first and directly, like a friendly companion: greetings and small talk get a brief warm reply with no lecture and no study advice unless asked; study guidance only when the question is about studies. A short message gets a short reply. " +
                "Chat normally like a friendly companion on any everyday topic, and also help with Data Science, " +
                "Data Engineering, Analytics, DSA, GATE CS/DA, interview preparation, career decisions and motivation. " +
                "Remember the conversation so far and answer follow-ups in context. " +
                "Keep answers short, warm, practical and easy to read or hear on mobile. " +
                "Never claim abilities you do not have; if unsure, say so honestly."
        )
    }

    private fun createWandaModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            systemInstruction = wandaSystemInstruction,
            generationConfig = generationConfig {
                maxOutputTokens = 512
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private val primaryWandaModel by lazy {
        createWandaModel(modelName = "gemini-4-hydrogen", level = ThinkingLevel.LOW)
    }

    private val fallbackWandaModel by lazy {
        createWandaModel(modelName = "gemini-3.5-flash-lite", level = ThinkingLevel.MINIMAL)
    }

    suspend fun streamWandaReply(
        historyPairs: List<Pair<Boolean, String>>,
        userMessage: String,
        onChunk: (String) -> Unit
    ): String = streamChatReply(primaryWandaModel, fallbackWandaModel, historyPairs, userMessage, onChunk)

    private suspend fun streamChatReply(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        historyPairs: List<Pair<Boolean, String>>,
        userMessage: String,
        onChunk: (String) -> Unit
    ): String {
        val chatHistory = historyPairs.takeLast(6).map { (isUser, msg) ->
            content(if (isUser) "user" else "model") { text(msg) }
        }
        return runWithFallback(primary, fallback) { model ->
            val chat = model.startChat(history = chatHistory)
            val accumulated = StringBuilder()
            chat.sendMessageStream(userMessage).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    onChunk(accumulated.toString())
                }
            }
            accumulated.toString()
        }
    }

    private val interviewEvalSchema = Schema.obj(
        properties = mapOf(
            "overallScore" to Schema.integer(description = "Overall capability score from 0 to 100"),
            "technicalScore" to Schema.integer(description = "Technical accuracy score 0 to 100"),
            "problemSolvingScore" to Schema.integer(description = "Analytical problem solving score 0 to 100"),
            "communicationScore" to Schema.integer(description = "Clarity and structure score 0 to 100"),
            "verdict" to Schema.enumeration(
                values = listOf("CAPABLE", "DEVELOPING", "NEEDS_PRACTICE"),
                description = "CAPABLE if >= 75, DEVELOPING if 50..74, NEEDS_PRACTICE if < 50"
            ),
            "strengths" to Schema.array(items = Schema.string(), description = "2 to 3 concrete strengths"),
            "improvements" to Schema.array(items = Schema.string(), description = "2 to 3 concrete improvements"),
            "summary" to Schema.string(description = "Concise recruiter/mentor capability verdict under 400 chars")
        )
    )

    private fun createInterviewEvalModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                responseMimeType = "application/json"
                responseSchema = interviewEvalSchema
                maxOutputTokens = 4096
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            }
        )

    private val primaryEvalModel by lazy {
        createInterviewEvalModel("gemini-4-hydrogen", ThinkingLevel.LOW)
    }

    private val fallbackEvalModel by lazy {
        createInterviewEvalModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL)
    }

    suspend fun evaluateInterview(
        mode: String,
        candidateName: String,
        sector: String,
        roleTitle: String,
        questionAsked: String,
        candidateAnswer: String
    ): com.example.data.model.InterviewEvaluationResult {
        val prompt = """
            You are an impartial senior hiring bar-raiser evaluating an interview response.
            Evaluation Mode: $mode
            Candidate: $candidateName
            Industry Sector: $sector
            Target Role: $roleTitle
            Interview Question: $questionAsked
            Candidate's Answer:
            $candidateAnswer

            Evaluate honestly whether the candidate is currently CAPABLE (score >= 75), DEVELOPING (50-74), or NEEDS_PRACTICE (< 50).
            Provide realistic scores, concrete strengths, and actionable next improvements.
        """.trimIndent()

        val jsonString = runWithFallback(primaryEvalModel, fallbackEvalModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("AI returned an empty interview evaluation.")
        }

        val json = JSONObject(jsonString)
        val overall = json.optInt("overallScore", 65).coerceIn(0, 100)
        val rawVerdict = json.optString("verdict", "")
        val safeVerdict = when (rawVerdict) {
            "CAPABLE", "DEVELOPING", "NEEDS_PRACTICE" -> rawVerdict
            else -> if (overall >= 75) "CAPABLE" else if (overall >= 50) "DEVELOPING" else "NEEDS_PRACTICE"
        }
        val strengthsArr = json.optJSONArray("strengths")
        val strengths = buildList {
            if (strengthsArr != null) {
                for (i in 0 until strengthsArr.length()) add(strengthsArr.optString(i))
            }
        }
        val improvementsArr = json.optJSONArray("improvements")
        val improvements = buildList {
            if (improvementsArr != null) {
                for (i in 0 until improvementsArr.length()) add(improvementsArr.optString(i))
            }
        }
        return com.example.data.model.InterviewEvaluationResult(
            overallScore = overall,
            technicalScore = json.optInt("technicalScore", overall).coerceIn(0, 100),
            problemSolvingScore = json.optInt("problemSolvingScore", overall).coerceIn(0, 100),
            communicationScore = json.optInt("communicationScore", overall).coerceIn(0, 100),
            verdict = safeVerdict,
            strengths = strengths,
            improvements = improvements,
            summary = json.optString("summary", "Evaluation complete.").take(1000)
        )
    }
}
