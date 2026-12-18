package com.example

import com.example.data.firebase.XpAwardPolicy
import org.junit.Assert.assertEquals
import org.junit.Test

/** XP ek hi baar milne ka niyam — dobara complete karne par progress nakli na bane. */
class XpAwardPolicyTest {

    @Test
    fun `pehli baar complete karne par poora XP milta hai`() {
        assertEquals(50L, XpAwardPolicy.xpForNewCompletion(alreadyCompleted = false, xpGain = 50L))
    }

    @Test
    fun `dobara complete karne par XP nahi badhta`() {
        assertEquals(0L, XpAwardPolicy.xpForNewCompletion(alreadyCompleted = true, xpGain = 50L))
    }

    @Test
    fun `nakaratmak XP kabhi nahi milta`() {
        assertEquals(0L, XpAwardPolicy.xpForNewCompletion(alreadyCompleted = false, xpGain = -10L))
    }

    @Test
    fun `roadmap milestone sirf adhoora se poora hone par XP deta hai`() {
        assertEquals(30L, XpAwardPolicy.xpForRoadmapToggle(wasCompleted = false, nowCompleted = true))
        assertEquals(0L, XpAwardPolicy.xpForRoadmapToggle(wasCompleted = true, nowCompleted = true))
        assertEquals(0L, XpAwardPolicy.xpForRoadmapToggle(wasCompleted = true, nowCompleted = false))
        assertEquals(0L, XpAwardPolicy.xpForRoadmapToggle(wasCompleted = false, nowCompleted = false))
    }
}
