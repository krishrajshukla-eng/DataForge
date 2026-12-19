package com.example

import com.example.data.firebase.PremiumPolicy
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Premium provisional access ka niyam — nakli ID se baar-baar muft na mile. */
class PremiumPolicyTest {

    private val dayMs = 24L * 60L * 60L * 1000L
    private val now = 1_800_000_000_000L

    @Test
    fun `transaction id saaf aur jaanchi jati hai`() {
        assertEquals("ABC123XYZ", PremiumPolicy.normalizeTransactionId(" abc123xyz "))
        assertTrue(PremiumPolicy.isValidTransactionId("123456789012"))
        assertFalse(PremiumPolicy.isValidTransactionId("abc"))
        assertFalse(PremiumPolicy.isValidTransactionId("abc def!@#"))
    }

    @Test
    fun `rakam plan se bandhi hai`() {
        assertEquals(199L, PremiumPolicy.amountFor("PREMIUM"))
        assertEquals(499L, PremiumPolicy.amountFor("PRO"))
    }

    @Test
    fun `pehli baar provisional milta hai`() {
        assertTrue(
            PremiumPolicy.provisionalEligible(
                existingStatus = null, existingExpiresAtMs = 0L,
                lastProvisionalAtMs = 0L, nowMs = now
            )
        )
    }

    @Test
    fun `active plan chalte hue provisional nahi milta`() {
        assertFalse(
            PremiumPolicy.provisionalEligible(
                existingStatus = "active", existingExpiresAtMs = now + 10 * dayMs,
                lastProvisionalAtMs = 0L, nowMs = now
            )
        )
    }

    @Test
    fun `25 din ke andar dobara provisional nahi milta`() {
        assertFalse(
            PremiumPolicy.provisionalEligible(
                existingStatus = "provisional", existingExpiresAtMs = now - dayMs,
                lastProvisionalAtMs = now - 10 * dayMs, nowMs = now
            )
        )
        assertTrue(
            PremiumPolicy.provisionalEligible(
                existingStatus = "provisional", existingExpiresAtMs = now - 30 * dayMs,
                lastProvisionalAtMs = now - 30 * dayMs, nowMs = now
            )
        )
    }

    @Test
    fun `samay khatam hone par access band`() {
        assertTrue(PremiumPolicy.isEntitlementLive("provisional", now + dayMs, now))
        assertTrue(PremiumPolicy.isEntitlementLive("active", now + dayMs, now))
        assertFalse(PremiumPolicy.isEntitlementLive("active", now - dayMs, now))
        assertFalse(PremiumPolicy.isEntitlementLive("rejected", now + dayMs, now))
    }
}
