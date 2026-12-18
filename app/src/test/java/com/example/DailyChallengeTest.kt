package com.example

import com.example.ui.components.DailyChallenge
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyChallengeTest {

    @Test
    fun `har din ka lakshya tay aur dohraane yogya hai`() {
        assertEquals(DailyChallenge.forDay(100), DailyChallenge.forDay(100))
        assertTrue(DailyChallenge.forDay(100).isNotBlank())
    }

    @Test
    fun `lakshya suchi me paryaapt aur alag kaam hain`() {
        assertTrue(DailyChallenge.tasks.size >= 14)
        assertEquals(DailyChallenge.tasks.size, DailyChallenge.tasks.toSet().size)
    }

    @Test
    fun `saal ke har din lakshya milta hai`() {
        for (day in 1..366) {
            assertTrue(DailyChallenge.forDay(day).isNotBlank())
        }
    }
}
