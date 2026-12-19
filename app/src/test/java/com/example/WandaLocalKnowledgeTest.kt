package com.example

import com.example.data.ai.WandaLocalKnowledge
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WandaLocalKnowledgeTest {

    @Test
    fun greeting_isTheOwnersLine() {
        assertTrue(
            WandaLocalKnowledge.GREETING.contains("main Wanda, aapki DhiTekhne sathi")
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
    fun welcomeAndFreshStart_followChosenLanguage() {
        assertTrue(WandaLocalKnowledge.welcome("english").contains("Ask me about studies"))
        assertFalse(WandaLocalKnowledge.welcome("english").contains("poochho"))
        assertTrue(WandaLocalKnowledge.welcome("hindi").contains("जो चाहें पूछिए"))
        assertTrue(WandaLocalKnowledge.freshStart("english").contains("what would you like to lighten"))
        assertTrue(WandaLocalKnowledge.freshStart("hindi").contains("आज क्या हलका करना है"))
        assertTrue(WandaLocalKnowledge.freshStart("hinglish").contains("Batao, aaj kya halka"))
    }

    @Test
    fun languageGate_rejectsWrongLanguageReplies() {
        assertTrue(WandaLocalKnowledge.matchesLanguage("Start with arrays, then practise two problems daily.", "english"))
        assertFalse(WandaLocalKnowledge.matchesLanguage("Main theek hu, aap kaise hain?", "english"))
        assertFalse(WandaLocalKnowledge.matchesLanguage("मैं ठीक हूँ, आप कैसे हैं?", "english"))
        assertTrue(WandaLocalKnowledge.matchesLanguage("मैं ठीक हूँ, आप कैसे हैं?", "hindi"))
        assertFalse(WandaLocalKnowledge.matchesLanguage("Main theek hu, aap kaise hain?", "hindi"))
        assertTrue(WandaLocalKnowledge.matchesLanguage("Main theek hu, aap kaise hain?", "hinglish"))
        assertFalse(WandaLocalKnowledge.matchesLanguage("I am doing well, thank you for asking me today.", "hinglish"))
        assertFalse(WandaLocalKnowledge.matchesLanguage("मैं ठीक हूँ, आप कैसे हैं?", "hinglish"))
    }

    @Test
    fun premiumAnswer_trueFlowInEveryLanguage() {
        val hinglish = WandaLocalKnowledge.answer("Premium payment kaise karu", "hinglish")
        assertTrue(hinglish.contains("₹199") && hinglish.contains("₹499"))
        assertTrue(hinglish.contains("72 ghante") && hinglish.contains("30 din"))
        assertTrue(hinglish.contains("activation code nahi chahiye"))
        val english = WandaLocalKnowledge.answer("Premium payment", "english")
        assertTrue(english.contains("72-hour") && english.contains("30 days"))
        assertTrue(english.contains("do not need an activation code"))
        val hindi = WandaLocalKnowledge.answer("Premium भुगतान", "hindi")
        assertTrue(hindi.contains("72 घंटे") && hindi.contains("30 दिन"))
        assertTrue(hindi.contains("सक्रियण कोड नहीं चाहिए"))
    }

    @Test
    fun hindiJoke_isDevanagari() {
        val joke = WandaLocalKnowledge.answer("चुटकुला सुनाओ", "hindi")
        assertTrue(joke.contains("प्रोग्रामर"))
        assertFalse(joke.contains("Programmer bank kyun"))
    }

    @Test
    fun sqlQuestion_getsSqlAnswer() {
        assertTrue(WandaLocalKnowledge.answer("SQL database samjhao").contains("SQL"))
    }
}
