package com.example

import com.example.data.model.InterviewReport
import com.example.data.model.QuizAttempt
import com.example.data.report.ProgressReport
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressReportTest {

    private fun attempt(topic: String, correct: Long, total: Long) = QuizAttempt(
        topicTitle = topic,
        correctCount = correct,
        totalQuestions = total
    )

    private fun interview(score: Long) = InterviewReport(overallScore = score)

    @Test
    fun empty_hasNoDataAndZeroStars() {
        val report = ProgressReport.from(emptyList(), emptyList())
        assertFalse(report.hasData)
        assertEquals(0, report.stars)
        assertNull(report.performancePercent)
        assertNull(report.weakestTopic)
    }

    @Test
    fun aggregation_topicsAndAccuracy() {
        val report = ProgressReport.from(
            attempts = listOf(
                attempt("SQL", 8, 10),
                attempt("SQL", 2, 10),
                attempt("Python", 9, 10)
            ),
            interviews = listOf(interview(80), interview(60))
        )
        assertEquals(3, report.quizAttempts)
        assertEquals(19L, report.totalCorrect)
        assertEquals(30L, report.totalQuestions)
        assertEquals(63, report.quizAccuracyPercent)
        assertEquals(90, report.bestQuizPercent)
        assertEquals(70, report.interviewAverage)
        assertEquals("Python", report.strongestTopic?.topicTitle)
        assertEquals("SQL", report.weakestTopic?.topicTitle)
        assertEquals(50, report.weakestTopic?.accuracyPercent)
    }

    @Test
    fun stars_fiveNeedsPerformanceAndFiveAttempts() {
        val fewAttempts = ProgressReport.from(
            attempts = listOf(attempt("SQL", 10, 10), attempt("Python", 10, 10)),
            interviews = emptyList()
        )
        assertEquals(100, fewAttempts.performancePercent)
        assertEquals(4, fewAttempts.stars)

        val enoughAttempts = ProgressReport.from(
            attempts = List(5) { attempt("Topic$it", 9, 10) },
            interviews = emptyList()
        )
        assertEquals(90, enoughAttempts.performancePercent)
        assertEquals(5, enoughAttempts.stars)
    }

    @Test
    fun stars_thresholds() {
        fun starsFor(correct: Long) = ProgressReport.from(
            attempts = listOf(attempt("SQL", correct, 100)),
            interviews = emptyList()
        ).stars

        assertEquals(4, starsFor(84))
        assertEquals(4, starsFor(70))
        assertEquals(3, starsFor(55))
        assertEquals(2, starsFor(40))
        assertEquals(1, starsFor(39))
    }

    @Test
    fun performance_blendsQuizAndInterview() {
        val report = ProgressReport.from(
            attempts = listOf(attempt("SQL", 100, 100)),
            interviews = listOf(interview(0))
        )
        // 100 ka 70% + 0 ka 30% = 70
        assertEquals(70, report.performancePercent)
        assertEquals(4, report.stars)
    }

    @Test
    fun invalidAttempts_areIgnoredAndClamped() {
        val report = ProgressReport.from(
            attempts = listOf(
                attempt("SQL", 15, 10), // correct total se zyada, clamp hoga
                attempt("Python", 0, 0) // total zero, ignore hoga
            ),
            interviews = listOf(interview(150))
        )
        assertEquals(1, report.quizAttempts)
        assertEquals(10L, report.totalCorrect)
        assertEquals(100, report.interviewAverage)
    }

    @Test
    fun shareText_hasStarsAndNoPersonalData() {
        val report = ProgressReport.from(
            attempts = List(5) { attempt("SQL", 9, 10) },
            interviews = listOf(interview(90))
        )
        val text = report.shareText()
        assertTrue(text.contains("5/5"))
        assertTrue(text.contains("90%"))
        assertFalse(text.contains("@"))
    }
}
