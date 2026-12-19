package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ai.DhiTekhneAiService
import com.example.data.ai.WandaLocalKnowledge
import com.example.data.firebase.DhiTekhneRepository
import com.example.data.firebase.PremiumEntitlement
import com.example.data.model.AiChatMessage
import com.example.data.model.AppVisit
import com.example.data.model.EcosystemHealthReport
import com.example.data.model.InterviewEvaluationResult
import com.example.data.model.InterviewReport
import com.example.data.model.LearningTrack
import com.example.data.model.QuizAttempt
import com.example.data.model.ResearchComment
import com.example.data.model.ResearchDomain
import com.example.data.model.ResearchPost
import com.example.data.model.ResearchStatus
import com.example.data.model.RoadmapItem
import com.example.data.model.SkillLevel
import com.example.data.model.SystemScaleConfig
import com.example.data.model.UiState
import com.example.data.model.UserActivity
import com.example.data.model.UserProfile
import com.example.ui.L10n
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.UUID

private const val TAG = "DhiTekhneVM"
private const val STOP_TIMEOUT_MS = 5000L

/** Raw Firebase/token error user ko kabhi mat dikhao — saaf Hindi me batao. */
private fun friendlyError(e: Throwable?, fallback: String): String {
    val m = e?.message.orEmpty().lowercase()
    return when {
        "token" in m || "app check" in m || "unauthenticated" in m ->
            "Security verification could not be completed. Please restart the app and sign in again. Your data is safe."
        "permission" in m -> "Your data could not be saved due to a security rule. Please try again shortly."
        "network" in m || "unavailable" in m -> "Network issue. Please check your connection and try again."
        else -> fallback
    }
}

sealed interface AiTextState {
    data object Idle : AiTextState
    data object Loading : AiTextState
    data class Streaming(val text: String) : AiTextState
    data class Success(val text: String) : AiTextState
    data class Error(val message: String) : AiTextState
}

sealed interface RoadmapGenState {
    data object Idle : RoadmapGenState
    data object Generating : RoadmapGenState
    data class Success(val count: Int) : RoadmapGenState
    data class Error(val message: String) : RoadmapGenState
}

sealed interface InterviewEvalUiState {
    data object Idle : InterviewEvalUiState
    data object Evaluating : InterviewEvalUiState
    data class Success(val result: InterviewEvaluationResult) : InterviewEvalUiState
    data class Error(val message: String) : InterviewEvalUiState
}

class DhiTekhneViewModel(
    private val repository: DhiTekhneRepository,
    private val aiService: DhiTekhneAiService,
    val currentUserId: String,
    val isOwnerAccount: Boolean = false
) : ViewModel() {

    private var hasLoggedSessionVisit = false
    private var lastActivityKey = ""
    private var lastActivityTimestampMs = 0L

    private val _snackbarMessage = MutableStateFlow<String?>(null)
    val snackbarMessage: StateFlow<String?> = _snackbarMessage.asStateFlow()

    val userProfileState: StateFlow<UiState<UserProfile?>> =
        repository.observeUserProfile(currentUserId)
            .toUiStateFlow("Failed to load profile")

    val roadmapState: StateFlow<UiState<List<RoadmapItem>>> =
        repository.observeRoadmapItems(currentUserId)
            .toUiStateFlow("Failed to load study roadmap")

    val quizAttemptsState: StateFlow<UiState<List<QuizAttempt>>> =
        repository.observeQuizAttempts(currentUserId)
            .toUiStateFlow("Failed to load quiz history")

    val researchPostsState: StateFlow<UiState<List<ResearchPost>>> =
        repository.observeResearchPosts(currentUserId)
            .toUiStateFlow("Failed to load research feed")

    val interviewReportsState: StateFlow<UiState<List<InterviewReport>>> =
        repository.observeInterviewReports(currentUserId)
            .toUiStateFlow("Failed to load interview reports")

    val scaleConfigState: StateFlow<SystemScaleConfig> =
        repository.observeSystemScaleConfig(currentUserId)
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
                initialValue = SystemScaleConfig()
            )

    val premiumEntitlementState: StateFlow<UiState<PremiumEntitlement?>> =
        repository.observePremiumEntitlement(currentUserId)
            .toUiStateFlow("Failed to load premium status")

    fun submitPremiumRequest(plan: String, transactionId: String, coupon: String = "") {
        viewModelScope.launch {
            repository.submitPremiumRequest(plan, transactionId, coupon)
                .onSuccess { result ->
                    _snackbarMessage.value = when (result) {
                        "provisional" ->
                            "Transaction ID received. Provisional access is active on your account for 72 hours while payment verification is completed. The full month will be activated after verification."
                        "duplicate" ->
                            "This transaction ID has already been submitted. If this is your payment, please contact Help & Feedback."
                        else ->
                            "Transaction ID received and saved to your account. Access will be activated after payment verification."
                    }
                }
                .onFailure { err ->
                    _snackbarMessage.value = friendlyError(
                        err,
                        "The transaction ID could not be submitted. Please check it and try again."
                    )
                }
        }
    }

    val ownerVisitsState: StateFlow<UiState<List<AppVisit>>> =
        if (isOwnerAccount) {
            repository.observeOwnerVisits(currentUserId)
                .toUiStateFlow("Failed to load visitor analytics")
        } else {
            MutableStateFlow<UiState<List<AppVisit>>>(UiState.Success(emptyList())).asStateFlow()
        }

    val ownerActivitiesState: StateFlow<UiState<List<UserActivity>>> =
        if (isOwnerAccount) {
            repository.observeOwnerActivities(currentUserId)
                .toUiStateFlow("Failed to load user activity tree")
        } else {
            MutableStateFlow<UiState<List<UserActivity>>>(UiState.Success(emptyList())).asStateFlow()
        }

    private val _healthReport = MutableStateFlow(EcosystemHealthReport())
    val healthReport: StateFlow<EcosystemHealthReport> = _healthReport.asStateFlow()

    private val _secondsUntilNextRefresh = MutableStateFlow(300)
    val secondsUntilNextRefresh: StateFlow<Int> = _secondsUntilNextRefresh.asStateFlow()

    private val _codeReviewState = MutableStateFlow<AiTextState>(AiTextState.Idle)
    val codeReviewState: StateFlow<AiTextState> = _codeReviewState.asStateFlow()

    private val _notebookMentorState = MutableStateFlow<AiTextState>(AiTextState.Idle)
    val notebookMentorState: StateFlow<AiTextState> = _notebookMentorState.asStateFlow()

    private val _roadmapGenState = MutableStateFlow<RoadmapGenState>(RoadmapGenState.Idle)
    val roadmapGenState: StateFlow<RoadmapGenState> = _roadmapGenState.asStateFlow()

    private val _sathiMessages = MutableStateFlow(
        listOf(
            AiChatMessage(
                id = "welcome_sathi",
                isUser = false,
                text = "Namaste! I am AI Sathi, your DhiTekhne learning & career companion. Ask me about Data Science, Data Engineering, LeetCode/HackerRank DSA, GATE CS/DA, interview prep, job vs startup career paths, or motivation!"
            )
        )
    )
    val sathiMessages: StateFlow<List<AiChatMessage>> = _sathiMessages.asStateFlow()

    private val _sathiStreamingText = MutableStateFlow<String?>(null)
    val sathiStreamingText: StateFlow<String?> = _sathiStreamingText.asStateFlow()

    private val _sathiLoading = MutableStateFlow(false)
    val sathiLoading: StateFlow<Boolean> = _sathiLoading.asStateFlow()

    private val _sathiError = MutableStateFlow<String?>(null)
    val sathiError: StateFlow<String?> = _sathiError.asStateFlow()

    // Wanda chat state. Privacy (Step 2): question text is never logged to
    // analytics or Firestore; it lives only in this in-memory list.
    private val _wandaMessages = MutableStateFlow(
        listOf(
            AiChatMessage(
                id = "welcome_wanda",
                isUser = false,
                // Chuni hui bhasha (L10n) ke hisaab se greeting + follow-up.
                text = WandaLocalKnowledge.welcome(L10n.lang, com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.displayName)
            )
        )
    )
    val wandaMessages: StateFlow<List<AiChatMessage>> = _wandaMessages.asStateFlow()

    private val _wandaStreamingText = MutableStateFlow<String?>(null)
    val wandaStreamingText: StateFlow<String?> = _wandaStreamingText.asStateFlow()

    private val _wandaLoading = MutableStateFlow(false)
    val wandaLoading: StateFlow<Boolean> = _wandaLoading.asStateFlow()

    private val _interviewEvalState = MutableStateFlow<InterviewEvalUiState>(InterviewEvalUiState.Idle)
    val interviewEvalState: StateFlow<InterviewEvalUiState> = _interviewEvalState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.ensureUserProfileExists().onFailure { err ->
                Log.w(TAG, "Profile bootstrap failed: ${err.message}")
            }
        }
        if (isOwnerAccount) {
            startFiveMinuteHealthMonitor()
        }
    }

    private fun startFiveMinuteHealthMonitor() {
        viewModelScope.launch {
            refreshHealthProbe()
            while (isActive) {
                val intervalSec = (scaleConfigState.value.autoRefreshMinutes.coerceIn(1L, 60L) * 60L).toInt()
                var remaining = intervalSec
                while (remaining > 0 && isActive) {
                    _secondsUntilNextRefresh.value = remaining
                    delay(1000L)
                    remaining--
                }
                if (isActive) {
                    refreshHealthProbe()
                }
            }
        }
    }

    fun refreshHealthProbe() {
        viewModelScope.launch {
            val botOn = scaleConfigState.value.botProtectionEnabled
            _healthReport.value = repository.runLiveHealthProbe(botProtectionActive = botOn)
            val intervalSec = (scaleConfigState.value.autoRefreshMinutes.coerceIn(1L, 60L) * 60L).toInt()
            _secondsUntilNextRefresh.value = intervalSec
        }
    }

    fun saveScaleConfig(
        maxConcurrentUsersTarget: Long,
        autoRefreshMinutes: Long,
        queryPageSize: Long,
        botProtectionEnabled: Boolean,
        offlineCacheEnabled: Boolean
    ) {
        if (!isOwnerAccount) return
        viewModelScope.launch {
            repository.updateSystemScaleConfig(
                maxConcurrentUsersTarget = maxConcurrentUsersTarget,
                autoRefreshMinutes = autoRefreshMinutes,
                queryPageSize = queryPageSize,
                botProtectionEnabled = botProtectionEnabled,
                offlineCacheEnabled = offlineCacheEnabled
            ).onSuccess {
                _snackbarMessage.value = "Ecosystem scale config saved (${maxConcurrentUsersTarget}+ users, ${autoRefreshMinutes}m refresh)"
                refreshHealthProbe()
            }.onFailure { err ->
                _snackbarMessage.value = friendlyError(err, "Failed to update scale config.")
            }
        }
    }

    fun logSessionVisit() {
        if (hasLoggedSessionVisit) return
        hasLoggedSessionVisit = true
        viewModelScope.launch {
            val rawTrack = (userProfileState.value as? UiState.Success)?.data?.track
            val track = LearningTrack.fromRaw(rawTrack)
            repository.logAppVisit(track = track).onFailure { err ->
                Log.w(TAG, "Visit log skipped: ${err.message}")
            }
        }
    }

    fun logUserActivity(section: String) {
        val now = System.currentTimeMillis()
        // Aggregate-only analytics: at most one event per section per minute.
        // This also limits write-quota abuse from rapid automated tapping.
        if (section == lastActivityKey && now - lastActivityTimestampMs < 60_000L) return
        lastActivityKey = section
        lastActivityTimestampMs = now
        viewModelScope.launch {
            repository.logUserActivity(section = section).onFailure { err ->
                Log.w(TAG, "Activity trace skipped: ${err.message}")
            }
        }
    }

    fun deleteMyData(onDone: (Boolean) -> Unit) {
        viewModelScope.launch {
            val result = repository.deleteMyData()
            onDone(result.isSuccess)
        }
    }

    fun clearSnackbar() {
        _snackbarMessage.value = null
    }

    fun showMessage(message: String) {
        _snackbarMessage.value = message
    }

    fun resetCodeReview() {
        _codeReviewState.value = AiTextState.Idle
    }

    fun resetNotebookMentor() {
        _notebookMentorState.value = AiTextState.Idle
    }

    fun resetRoadmapGenState() {
        _roadmapGenState.value = RoadmapGenState.Idle
    }

    fun resetInterviewEval() {
        _interviewEvalState.value = InterviewEvalUiState.Idle
    }

    // --- AI SATHI CHATBOT ---

    fun sendSathiMessage(rawText: String) {
        val trimmed = rawText.trim()
        if (trimmed.isEmpty() || _sathiLoading.value) return
        val historySnapshot = _sathiMessages.value.map { it.isUser to it.text }
        val userMsg = AiChatMessage(id = UUID.randomUUID().toString(), isUser = true, text = trimmed)
        _sathiMessages.value = _sathiMessages.value + userMsg
        _sathiError.value = null
        _sathiStreamingText.value = null
        _sathiLoading.value = true

        viewModelScope.launch {
            try {
                val reply = aiService.streamSathiReply(
                    historyPairs = historySnapshot,
                    userMessage = trimmed,
                    onChunk = { partial -> _sathiStreamingText.value = partial }
                )
                val finalReply = reply.trim()
                if (finalReply.isNotEmpty()) {
                    _sathiMessages.value = _sathiMessages.value + AiChatMessage(
                        id = UUID.randomUUID().toString(),
                        isUser = false,
                        text = finalReply
                    )
                } else {
                    _sathiError.value = "AI Sathi returned an empty reply. Please try again."
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI Sathi timed out", e)
                _sathiError.value = "AI Sathi timed out. Please try again."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI Sathi error", e)
                _sathiError.value = friendlyError(e, "AI Sathi could not respond right now.")
            } finally {
                _sathiStreamingText.value = null
                _sathiLoading.value = false
            }
        }
    }

    fun clearSathiChat() {
        if (_sathiLoading.value) return
        _sathiError.value = null
        _sathiStreamingText.value = null
        _sathiMessages.value = listOf(
            AiChatMessage(
                id = "welcome_sathi_reset",
                isUser = false,
                text = "Fresh session started! What topic, coding problem, GATE concept, or career decision can AI Sathi help you with?"
            )
        )
    }

    // --- WANDA HELPER ---

    private var wandaOfflineNoticeShown = false

    fun sendWandaMessage(rawText: String) {
        val langTag = Regex("^\\[lang:(hinglish|hindi|english)]\\s*").find(rawText.trim())
        val wandaLang = langTag?.groupValues?.get(1) ?: "hinglish"
        val langInstruction = when (wandaLang) {
            "hindi" -> "LANGUAGE RULE (highest priority, overrides system instruction, history and question language): reply ONLY in Devanagari Hindi script (technical names like Python/GATE may stay in English). Ignore the language of every previous message and of the question itself; previous messages are context only. Do not add a second reply in another language. Sawal: "
            "english" -> "LANGUAGE RULE (highest priority, overrides system instruction, history and question language): reply ONLY in simple English, with no Devanagari and no Roman Hindi (Hinglish) words. Ignore the language of every previous message and of the question itself; previous messages are context only. Do not add a second reply in another language. Question: "
            else -> "LANGUAGE RULE (highest priority, overrides system instruction, history and question language): reply ONLY in Roman Hindi (Hinglish), with no Devanagari script. Ignore the language of every previous message and of the question itself; previous messages are context only. Do not add a second reply in another language. Sawal: "
        }
        val trimmed = rawText.trim().removePrefix(langTag?.value ?: "").take(1000)
        if (trimmed.isEmpty() || _wandaLoading.value) return
        // Pichhli bhasha ke assistant jawab naye jawab ko na khichein:
        // welcome aur doosri bhasha ke assistant message history se hatao.
        // User ke message sirf sandarbh ke liye rehte hain; prompt me bhi
        // saaf likha hai ki history ki bhasha ignore karo.
        val historySnapshot = _wandaMessages.value
            .filter { msg ->
                !msg.id.startsWith("welcome") &&
                    (msg.isUser || WandaLocalKnowledge.matchesLanguage(msg.text, wandaLang))
            }
            .map { it.isUser to it.text }
        _wandaMessages.value = _wandaMessages.value +
            AiChatMessage(id = UUID.randomUUID().toString(), isUser = true, text = trimmed)
        _wandaStreamingText.value = null
        val casual = WandaLocalKnowledge.casualAnswer(trimmed, wandaLang, com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.displayName)
        if (casual != null) {
            _wandaMessages.value = _wandaMessages.value +
                AiChatMessage(id = UUID.randomUUID().toString(), isUser = false, text = casual)
            return
        }
        _wandaLoading.value = true

        viewModelScope.launch {
            try {
                var reply = ""
                var lastError: Exception? = null
                // Online pehle, ek baar phir koshish — turant haar nahi.
                for (attempt in 0..1) {
                    try {
                        reply = aiService.streamWandaReply(
                            historyPairs = historySnapshot,
                            userMessage = langInstruction + trimmed,
                            onChunk = { partial ->
                                // Saaf galat bhasha wala partial mat dikhao;
                                // antim jawab par poora language gate lagega.
                                _wandaStreamingText.value =
                                    if (WandaLocalKnowledge.clearlyWrongLanguage(partial, wandaLang)) {
                                        null
                                    } else {
                                        partial
                                    }
                            }
                        ).trim()
                        if (reply.isNotEmpty() &&
                            WandaLocalKnowledge.matchesLanguage(reply, wandaLang)
                        ) {
                            break
                        }
                        if (reply.isNotEmpty() && attempt == 0) {
                            // Galat bhasha ka jawab dikhaye bina ek baar
                            // online phir koshish; phir bhi galat ho to
                            // neeche local fallback lagega.
                            _wandaStreamingText.value = null
                            kotlinx.coroutines.delay(600)
                        }
                    } catch (e: CancellationException) {
                        throw e
                    } catch (e: Exception) {
                        lastError = e
                        if (attempt == 0) kotlinx.coroutines.delay(1200)
                    }
                }
                if (reply.isEmpty() && lastError != null) throw lastError!!
                // Language quality gate: online jawab chuni bhasha me na ho
                // to use (ya doosri bhasha ka extra jawab) bilkul mat
                // dikhao — usi bhasha ka on-device jawab dikhao.
                val finalReply = when {
                    reply.isEmpty() -> WandaLocalKnowledge.answer(trimmed, wandaLang, com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.displayName)
                    WandaLocalKnowledge.matchesLanguage(reply, wandaLang) -> reply
                    else -> {
                        Log.w(TAG, "Wanda online reply failed language gate for $wandaLang, using local answer")
                        WandaLocalKnowledge.answer(trimmed, wandaLang, com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.displayName)
                    }
                }
                _wandaMessages.value = _wandaMessages.value +
                    AiChatMessage(id = UUID.randomUUID().toString(), isUser = false, text = finalReply)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Honest fallback: online AI unavailable, answer on-device.
                Log.w(TAG, "Wanda online AI unavailable, using local knowledge: ${e.message}")
                _wandaMessages.value = _wandaMessages.value + AiChatMessage(
                    id = UUID.randomUUID().toString(),
                    isUser = false,
                    text = (if (wandaOfflineNoticeShown) "" else {
                        wandaOfflineNoticeShown = true
                        when (wandaLang) {
                            "english" -> "Honestly: right now I am answering from my own DhiTekhne knowledge. "
                            "hindi" -> "सच कहूँ तो: अभी मैं अपने DhiTekhne ज्ञान से जवाब दे रही हूँ। "
                            else -> "Ek baat imaandari se: abhi main apne DhiTekhne gyaan se jawab de rahi hu. "
                        }
                    }) + WandaLocalKnowledge.answer(trimmed, wandaLang, com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.displayName)
                )
            } finally {
                _wandaStreamingText.value = null
                _wandaLoading.value = false
            }
        }
    }

    fun clearWandaChat() {
        if (_wandaLoading.value) return
        _wandaStreamingText.value = null
        _wandaMessages.value = listOf(
            AiChatMessage(
                id = "welcome_wanda_reset",
                isUser = false,
                text = WandaLocalKnowledge.freshStart(L10n.lang, com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.displayName)
            )
        )
    }

    // --- INTERVIEW TRAINING & RECRUITER CAPABILITY EVALUATOR ---

    fun evaluateAndSaveInterview(
        mode: String,
        candidateName: String,
        sector: String,
        roleTitle: String,
        questionAsked: String,
        candidateAnswer: String
    ) {
        if (candidateAnswer.trim().length < 12) {
            _interviewEvalState.value = InterviewEvalUiState.Error(
                "Please enter a more detailed answer (at least 12 characters) for fair evaluation."
            )
            return
        }
        viewModelScope.launch {
            _interviewEvalState.value = InterviewEvalUiState.Evaluating
            try {
                val evalResult = aiService.evaluateInterview(
                    mode = mode,
                    candidateName = candidateName.ifBlank { "Candidate" },
                    sector = sector,
                    roleTitle = roleTitle.ifBlank { "Data Scientist" },
                    questionAsked = questionAsked,
                    candidateAnswer = candidateAnswer.trim()
                )
                _interviewEvalState.value = InterviewEvalUiState.Success(evalResult)
                repository.saveInterviewReport(
                    mode = mode,
                    candidateName = candidateName.ifBlank { "Candidate" },
                    sector = sector,
                    roleTitle = roleTitle.ifBlank { "Data Scientist" },
                    overallScore = evalResult.overallScore,
                    verdict = evalResult.verdict,
                    summary = evalResult.summary
                ).onSuccess {
                    _snackbarMessage.value = "Interview verdict (${evalResult.verdict}) saved!"
                }.onFailure { err ->
                    Log.w(TAG, "Could not save interview report: ${err.message}")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Interview evaluation timed out", e)
                _interviewEvalState.value = InterviewEvalUiState.Error("Evaluation timed out. Please retry.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Interview evaluation failed", e)
                _interviewEvalState.value = InterviewEvalUiState.Error(
                    friendlyError(e, "Interview evaluation failed.")
                )
            }
        }
    }

    // --- CURRICULUM & QUIZZES ---

    fun completeTopic(topicId: String) {
        viewModelScope.launch {
            repository.markTopicCompleted(topicId)
                .onSuccess { _snackbarMessage.value = "Topic completed! +50 XP synced" }
                .onFailure { _snackbarMessage.value = friendlyError(it, "Saved locally; sync pending.") }
        }
    }

    fun saveQuizAttempt(
        quizId: String,
        topicTitle: String,
        track: LearningTrack,
        correctCount: Int,
        totalQuestions: Int
    ) {
        viewModelScope.launch {
            repository.recordQuizAttempt(quizId, topicTitle, track, correctCount, totalQuestions)
                .onSuccess {
                    val pct = (correctCount * 100) / totalQuestions.coerceAtLeast(1)
                    _snackbarMessage.value = "Quiz recorded: $pct% ($correctCount/$totalQuestions)"
                }
                .onFailure {
                    _snackbarMessage.value = friendlyError(it, "Quiz scored offline; sync pending.")
                }
        }
    }

    // --- CHALLENGES & AI CODE REVIEW ---

    fun markChallengeSolved(challengeId: String, xpReward: Int) {
        viewModelScope.launch {
            repository.markChallengeSolved(challengeId, xpReward.toLong())
                .onSuccess { _snackbarMessage.value = "Challenge solved! +$xpReward XP" }
                .onFailure { _snackbarMessage.value = friendlyError(it, "Could not save challenge progress.") }
        }
    }

    fun toggleChallengeSolved(challengeId: String, currentlySolved: Boolean, xpReward: Int) {
        viewModelScope.launch {
            repository.toggleChallengeSolved(
                challengeId = challengeId,
                currentlySolved = currentlySolved,
                xpGain = if (currentlySolved) 0L else xpReward.toLong()
            ).onSuccess {
                _snackbarMessage.value = if (currentlySolved) {
                    "Marked problem as Unsolved"
                } else {
                    "Marked problem as Solved! +$xpReward XP"
                }
            }.onFailure { err ->
                _snackbarMessage.value = friendlyError(err, "Could not update problem status.")
            }
        }
    }

    fun requestAiCodeReview(
        challengeTitle: String,
        challengePrompt: String,
        language: String,
        userCode: String
    ) {
        viewModelScope.launch {
            _codeReviewState.value = AiTextState.Loading
            try {
                val result = aiService.streamCodeReview(
                    challengeTitle = challengeTitle,
                    challengePrompt = challengePrompt,
                    language = language,
                    userCode = userCode,
                    onChunk = { partial -> _codeReviewState.value = AiTextState.Streaming(partial) }
                )
                if (result.isNotBlank()) {
                    _codeReviewState.value = AiTextState.Success(result)
                } else {
                    _codeReviewState.value = AiTextState.Error("AI returned an empty review.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Code review timed out", e)
                _codeReviewState.value = AiTextState.Error("AI review timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Code review failed", e)
                _codeReviewState.value = AiTextState.Error(
                    friendlyError(e, "AI code review failed.")
                )
            }
        }
    }

    // --- INTERACTIVE NOTEBOOK AI MENTOR ---

    fun requestNotebookMentor(
        notebookTitle: String,
        cellTitle: String,
        cellCode: String,
        consoleOutput: String
    ) {
        viewModelScope.launch {
            _notebookMentorState.value = AiTextState.Loading
            try {
                val result = aiService.streamNotebookMentor(
                    notebookTitle = notebookTitle,
                    cellTitle = cellTitle,
                    cellCode = cellCode,
                    consoleOutput = consoleOutput,
                    onChunk = { partial -> _notebookMentorState.value = AiTextState.Streaming(partial) }
                )
                if (result.isNotBlank()) {
                    _notebookMentorState.value = AiTextState.Success(result)
                } else {
                    _notebookMentorState.value = AiTextState.Error("Mentor returned an empty explanation.")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Notebook mentor timed out", e)
                _notebookMentorState.value = AiTextState.Error("Mentor request timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Notebook mentor failed", e)
                _notebookMentorState.value = AiTextState.Error(
                    friendlyError(e, "Failed to fetch notebook insight.")
                )
            }
        }
    }

    // --- PERSONALIZED AI STUDY ROADMAP ---

    fun generateAndSaveAiRoadmap(
        track: LearningTrack,
        skillLevel: SkillLevel,
        dailyMinutes: Int,
        customGoal: String
    ) {
        viewModelScope.launch {
            _roadmapGenState.value = RoadmapGenState.Generating
            try {
                repository.updateLearningPreferences(track, skillLevel, dailyMinutes)
                val completedCount = (userProfileState.value as? UiState.Success)?.data?.completedTopicIds?.size ?: 0
                val drafts = aiService.generatePersonalizedRoadmap(
                    track = track,
                    skillLevel = skillLevel,
                    dailyMinutes = dailyMinutes,
                    customGoal = customGoal,
                    completedCount = completedCount
                )
                repository.saveGeneratedRoadmapBatch(drafts)
                    .onSuccess {
                        _roadmapGenState.value = RoadmapGenState.Success(drafts.size)
                        _snackbarMessage.value = "Generated ${drafts.size} personalized roadmap blocks!"
                    }
                    .onFailure { err ->
                        _roadmapGenState.value = RoadmapGenState.Error(
                            friendlyError(err, "Failed to save roadmap to cloud.")
                        )
                    }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Roadmap generation timed out", e)
                _roadmapGenState.value = RoadmapGenState.Error("Study plan generation timed out. Please retry.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Roadmap generation failed", e)
                _roadmapGenState.value = RoadmapGenState.Error(
                    friendlyError(e, "Failed to generate personalized study plan.")
                )
            }
        }
    }

    fun addCustomRoadmapItem(
        title: String,
        description: String,
        track: String,
        weekNumber: Int,
        daySlot: String,
        estimatedMinutes: Int,
        shortCoverageTip: String
    ) {
        viewModelScope.launch {
            repository.addRoadmapItem(
                title = title,
                description = description,
                track = track,
                weekNumber = weekNumber,
                daySlot = daySlot,
                estimatedMinutes = estimatedMinutes,
                shortCoverageTip = shortCoverageTip,
                source = "CUSTOM"
            ).onSuccess {
                _snackbarMessage.value = "Added study block to roadmap"
            }.onFailure { err ->
                _snackbarMessage.value = friendlyError(err, "Could not add roadmap item.")
            }
        }
    }

    fun toggleRoadmapCompleted(itemId: String, completed: Boolean) {
        viewModelScope.launch {
            repository.toggleRoadmapItemCompleted(itemId, completed)
                .onSuccess {
                    if (completed) _snackbarMessage.value = "Milestone checked off! +30 XP"
                }
                .onFailure { err ->
                    _snackbarMessage.value = friendlyError(err, "Could not update milestone.")
                }
        }
    }

    fun deleteRoadmapItem(itemId: String) {
        viewModelScope.launch {
            repository.deleteRoadmapItem(itemId)
                .onFailure { err ->
                    _snackbarMessage.value = friendlyError(err, "Could not remove milestone.")
                }
        }
    }

    // --- RESOURCES BOOKMARKING ---

    fun toggleBookmark(resourceId: String, currentlyBookmarked: Boolean) {
        viewModelScope.launch {
            repository.toggleResourceBookmark(resourceId, currentlyBookmarked)
                .onSuccess {
                    _snackbarMessage.value = if (currentlyBookmarked) "Removed bookmark" else "Saved to your study bookmarks"
                }
                .onFailure { err ->
                    _snackbarMessage.value = friendlyError(err, "Bookmark sync failed.")
                }
        }
    }

    // --- RESEARCH & OPEN PROBLEMS FEED ---

    fun createResearchPost(
        title: String,
        summary: String,
        domain: ResearchDomain,
        status: ResearchStatus,
        paperUrl: String?,
        onCreated: () -> Unit = {}
    ) {
        viewModelScope.launch {
            repository.createResearchPost(title, summary, domain, status, paperUrl)
                .onSuccess {
                    _snackbarMessage.value = "Published to Research Frontier Feed"
                    onCreated()
                }
                .onFailure { err ->
                    _snackbarMessage.value = friendlyError(err, "Could not publish research topic.")
                }
        }
    }

    fun toggleResearchUpvote(postId: String, currentlyUpvoted: Boolean) {
        viewModelScope.launch {
            repository.toggleResearchPostUpvote(postId, currentlyUpvoted)
                .onFailure { err ->
                    _snackbarMessage.value = friendlyError(err, "Could not update upvote.")
                }
        }
    }

    fun observeCommentsForPost(postId: String): Flow<UiState<List<ResearchComment>>> =
        repository.observeResearchComments(postId, currentUserId)
            .map<List<ResearchComment>, UiState<List<ResearchComment>>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val root = firestoreError ?: error
                Log.w(TAG, "Error observing comments for $postId", root)
                emit(UiState.Error(root.message ?: "Failed to load discussion comments"))
            }

    fun postComment(postId: String, body: String, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            repository.addResearchComment(postId, body)
                .onSuccess { onSuccess() }
                .onFailure { err ->
                    _snackbarMessage.value = friendlyError(err, "Could not post comment.")
                }
        }
    }

    private fun <T> Flow<T>.toUiStateFlow(fallbackError: String): StateFlow<UiState<T>> =
        this.map<T, UiState<T>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, fallbackError, rootError)
                emit(UiState.Error(friendlyError(rootError, fallbackError)))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
                initialValue = UiState.Loading
            )
}
