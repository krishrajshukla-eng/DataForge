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
    fun unknownQuestion_isHonestAboutOnlineAi() {
        val answer = WandaLocalKnowledge.answer("Quantum gravity samjhao")
        assertTrue(answer.contains("online AI"))
    }
}
