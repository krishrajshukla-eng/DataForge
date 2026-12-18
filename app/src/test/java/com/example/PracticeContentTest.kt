package com.example

import com.example.data.catalog.CareerAndWellnessCatalog
import com.example.data.catalog.NotebookAndChallengeCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PracticeContentTest {

    @Test
    fun codingChallenges_areAtLeastFiftyWithUniqueIds() {
        val all = CareerAndWellnessCatalog.leetCodeAndHackerRankProblems +
            NotebookAndChallengeCatalog.challenges
        assertTrue("Coding challenges: " + all.size, all.size >= 50)
        assertEquals(all.size, all.map { it.id }.toSet().size)
        assertTrue(all.all { it.prompt.isNotBlank() && it.referenceSolution.isNotBlank() })
        assertTrue(all.all { it.testRules.isNotEmpty() })
    }

    @Test
    fun gateQuestions_areAtLeastThirtyAndWellFormed() {
        val questions = CareerAndWellnessCatalog.gateQuestions
        assertTrue("GATE questions: " + questions.size, questions.size >= 30)
        assertEquals(questions.size, questions.map { it.id }.toSet().size)
        assertTrue(questions.all { it.options.size == 4 })
        assertTrue(questions.all { it.correctIndex in it.options.indices })
        assertTrue(questions.all { it.explanation.isNotBlank() && it.subject.isNotBlank() })
    }
}
