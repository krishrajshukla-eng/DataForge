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
    fun sqlQuestion_getsSqlAnswer() {
        assertTrue(WandaLocalKnowledge.answer("SQL database samjhao").contains("SQL"))
    }
}
