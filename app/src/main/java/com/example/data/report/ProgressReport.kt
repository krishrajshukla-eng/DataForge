package com.example.data.report

import com.example.data.model.InterviewReport
import com.example.data.model.QuizAttempt
import com.example.ui.tr
import com.example.ui.trf
import kotlin.math.roundToInt

/** Ek topic ka hisaab: kitne sahi, kitne kul. */
data class TopicProgress(
    val topicTitle: String,
    val correct: Long,
    val total: Long,
    val attempts: Int
) {
    val accuracyPercent: Int
        get() = if (total <= 0L) 0 else (correct * 100.0 / total).roundToInt()
}

/**
 * Quiz + interview ki progress report.
 * Koi nakli data nahi: sab kuch user ke asli attempts se banta hai.
 */
data class ProgressReport(
    val quizAttempts: Int,
    val totalCorrect: Long,
    val totalQuestions: Long,
    val bestQuizPercent: Int?,
    val interviewCount: Int,
    val interviewAverage: Int?,
    val topics: List<TopicProgress>
) {
    val hasData: Boolean get() = quizAttempts > 0 || interviewCount > 0
    val totalAttempts: Int get() = quizAttempts + interviewCount

    val quizAccuracyPercent: Int?
        get() = if (totalQuestions <= 0L) null
        else (totalCorrect * 100.0 / totalQuestions).roundToInt()

    /**
     * Kul performance percent:
     * quiz accuracy ka 70% hissa + interview average ka 30% hissa.
     * Sirf ek hi ho to wahi pura mana jata hai.
     */
    val performancePercent: Int?
        get() {
            val quiz = quizAccuracyPercent
            val interview = interviewAverage
            return when {
                quiz != null && interview != null ->
                    (quiz * 0.7 + interview * 0.3).roundToInt()
                quiz != null -> quiz
                interview != null -> interview
                else -> null
            }
        }

    /**
     * Star formula (saaf aur khula):
     * performance 85+ = 5 star, 70+ = 4, 55+ = 3, 40+ = 2, usse kam = 1.
     * 5 star ke liye kam se kam 5 attempts bhi chahiye, taaki ek achhe
     * din par hi sabse bada star na mil jaye — mehnat bhi ginti hai.
     */
    val stars: Int
        get() {
            val performance = performancePercent ?: return 0
            val byPerformance = when {
                performance >= 85 -> 5
                performance >= 70 -> 4
                performance >= 55 -> 3
                performance >= 40 -> 2
                else -> 1
            }
            return if (byPerformance == 5 && totalAttempts < 5) 4 else byPerformance
        }

    /** Sabse kamzor topic, jahan practice ki sabse zyada zaroorat hai. */
    val weakestTopic: TopicProgress?
        get() = topics.filter { it.total > 0L }
            .minWithOrNull(compareBy({ it.accuracyPercent }, { -it.total }))

    val strongestTopic: TopicProgress?
        get() = topics.filter { it.total > 0L }
            .maxWithOrNull(compareBy({ it.accuracyPercent }, { it.total }))

    fun starExplanationHindi(): String {
        if (!hasData) return tr("Pehla quiz ya interview do, phir star milenge.")
        val performance = performancePercent ?: 0
        val base = trf(
            "Performance %1\$s%% hai (quiz accuracy 70%% + interview average 30%%). " +
                "85%%+ par 5 star, 70%%+ par 4, 55%%+ par 3, 40%%+ par 2 star milte hain.",
            performance
        )
        return if (performance >= 85 && totalAttempts < 5) {
            base + trf(
                " 5 star ke liye kul 5 attempts chahiye, abhi %1\$s hue hain — thodi aur practice karo, 5 star pakka!",
                totalAttempts
            )
        } else {
            base
        }
    }

    /** Share karne layak saaf summary. Koi private jaankari nahi. */
    fun shareText(): String {
        val starLine = "⭐".repeat(stars) + "☆".repeat(5 - stars)
        val lines = mutableListOf(
            tr("Meri DhiTekhne Progress Report"),
            trf("Star rating: %1\$s (%2\$s/5)", starLine, stars)
        )
        quizAccuracyPercent?.let {
            lines += trf("Quiz accuracy: %1\$s%% (%2\$s/%3\$s sahi, %4\$s attempts)", it, totalCorrect, totalQuestions, quizAttempts)
        }
        interviewAverage?.let {
            lines += trf("Interview average: %1\$s/100 (%2\$s interviews)", it, interviewCount)
        }
        strongestTopic?.let {
            lines += trf("Sabse mazboot topic: %1\$s (%2\$s%%)", tr(it.topicTitle), it.accuracyPercent)
        }
        lines += tr("DhiTekhne par seekh raha hu — career ka bojh halka ho raha hai!")
        return lines.joinToString("\n")
    }

    companion object {
        fun from(attempts: List<QuizAttempt>, interviews: List<InterviewReport>): ProgressReport {
            val validAttempts = attempts.filter { it.totalQuestions > 0L }
            val topics = validAttempts
                .groupBy { it.topicTitle.ifBlank { "General" } }
                .map { (title, list) ->
                    TopicProgress(
                        topicTitle = title,
                        correct = list.sumOf { it.correctCount.coerceIn(0L, it.totalQuestions) },
                        total = list.sumOf { it.totalQuestions },
                        attempts = list.size
                    )
                }
                .sortedByDescending { it.accuracyPercent }

            val best = validAttempts.maxOfOrNull {
                (it.correctCount.coerceIn(0L, it.totalQuestions) * 100.0 / it.totalQuestions)
                    .roundToInt()
            }
            val interviewAverage = if (interviews.isEmpty()) null
            else interviews.map { it.overallScore.coerceIn(0L, 100L) }.average().roundToInt()

            return ProgressReport(
                quizAttempts = validAttempts.size,
                totalCorrect = validAttempts.sumOf {
                    it.correctCount.coerceIn(0L, it.totalQuestions)
                },
                totalQuestions = validAttempts.sumOf { it.totalQuestions },
                bestQuizPercent = best,
                interviewCount = interviews.size,
                interviewAverage = interviewAverage,
                topics = topics
            )
        }
    }
}
