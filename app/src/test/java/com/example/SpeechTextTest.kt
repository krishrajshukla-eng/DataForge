package com.example

import com.example.data.ai.SpeechText
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SpeechTextTest {

    @Test
    fun romanHindiBecomesDevanagari() {
        val cleaned = SpeechText.clean("Hello, main Wanda, aapki DhiTekhne sathi hu.")
        assertTrue(cleaned.contains("मैं"))
        assertTrue(cleaned.contains("आपकी"))
        assertTrue(cleaned.contains("साथी"))
        assertTrue(cleaned.contains("धी टेखने"))
        assertFalse(cleaned.contains("Data Forge"))
    }

    @Test
    fun markdownEmojiAndLinksRemoved() {
        val cleaned = SpeechText.clean("**Bold** ⭐ dekho [site](https://example.com) aur `code`")
        assertFalse(cleaned.contains("*"))
        assertFalse(cleaned.contains("⭐"))
        assertFalse(cleaned.contains("https"))
        assertTrue(cleaned.contains("site"))
    }

    @Test
    fun techWordsPronounced() {
        val cleaned = SpeechText.clean("AI aur DSA me Python seekho")
        assertTrue(cleaned.contains("A I"))
        assertTrue(cleaned.contains("D S A"))
        assertTrue(cleaned.contains("पाइथन"))
    }

    @Test
    fun longTextChunked() {
        val long = (1..20).joinToString(" ") { "Ye ek lamba vaakya hai number $it." }
        val chunks = SpeechText.chunks(long, maxChars = 80)
        assertTrue(chunks.size > 1)
        assertTrue(chunks.all { it.length <= 80 })
    }

    @Test
    fun englishChoice_noDevanagariConversion() {
        val cleaned = SpeechText.clean("Hello, main Wanda hu, aapki sathi.", lang = "english")
        assertTrue(cleaned.contains("main"))
        assertFalse(cleaned.contains("मैं"))
    }

    @Test
    fun dhitekhnePronouncedByLanguage() {
        assertTrue(
            SpeechText.clean("Welcome to DhiTekhne.", lang = "english")
                .contains("Dhi Tekhne")
        )
        assertTrue(
            SpeechText.clean("DhiTekhne me swagat hai.", lang = "hindi")
                .contains("धी टेखने")
        )
        assertFalse(
            SpeechText.clean("Welcome to DhiTekhne.", lang = "english")
                .contains("Data Forge")
        )
    }

    @Test
    fun emptyTextNoChunks() {
        assertEquals(emptyList<String>(), SpeechText.chunks("  ⭐  "))
    }
}
