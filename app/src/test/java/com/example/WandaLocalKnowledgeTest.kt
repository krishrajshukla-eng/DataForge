package com.example

import com.example.data.ai.WandaLocalKnowledge
import org.junit.Assert.assertTrue
import org.junit.Test

class WandaLocalKnowledgeTest {

    @Test
    fun greeting_isTheOwnersLine() {
        assertTrue(
            WandaLocalKnowledge.GREETING.contains("main Wanda, aapki DataForge sathi")
        )
    }

    @Test
    fun roadmapQuestion_getsRoadmapAnswer() {
        val answer = WandaLocalKnowledge.answer("Mera roadmap banao")
        assertTrue(answer.contains("Roadmap"))
    }

    @Test
    fun unknownQuestion_givesUsefulAnswerWithoutExcuse() {
        val answer = WandaLocalKnowledge.answer("Quantum gravity samjhao")
        assertTrue(answer.isNotBlank())
        assertTrue(!answer.contains("online AI abhi nahi"))
    }

    @Test
    fun howAreYou_getsDirectFriendlyReplyInChosenLanguage() {
        assertTrue(WandaLocalKnowledge.answer("how are you", "english").contains("doing well"))
        assertTrue(WandaLocalKnowledge.answer("kya haal hai", "hinglish").contains("theek hu"))
        assertTrue(WandaLocalKnowledge.answer("क्या हाल है", "hindi").contains("ठीक हूँ"))
        // Lecture nahi: padhai ka gyaan nahi ghusna chahiye
        assertTrue(!WandaLocalKnowledge.answer("how are you", "english").contains("Roadmap"))
    }

    @Test
    fun languageChoice_changesStudyAnswerLanguage() {
        assertTrue(WandaLocalKnowledge.answer("GATE preparation", "english").contains("mock test"))
        assertTrue(WandaLocalKnowledge.answer("GATE ki taiyaari", "hindi").contains("mock test"))
        assertTrue(WandaLocalKnowledge.greeting("english").contains("How are you"))
        assertTrue(WandaLocalKnowledge.greeting("hindi").contains("आप कैसे हैं"))
    }

    @Test
    fun sqlQuestion_getsSqlAnswer() {
        assertTrue(WandaLocalKnowledge.answer("SQL database samjhao").contains("SQL"))
    }
}
