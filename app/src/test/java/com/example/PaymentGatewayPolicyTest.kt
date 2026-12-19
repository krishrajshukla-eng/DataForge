package com.example

import com.example.data.firebase.PaymentGatewayPolicy
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PaymentGatewayPolicyTest {
    @Test fun binaCouponPooriKeemat() {
        assertEquals(199, PaymentGatewayPolicy.total("Premium", false))
        assertEquals(499, PaymentGatewayPolicy.total("Pro", false))
    }
    @Test fun couponParKamKeemat() {
        assertEquals(149, PaymentGatewayPolicy.total("Premium", true))
        assertEquals(399, PaymentGatewayPolicy.total("Pro", true))
    }
    @Test fun qrMeChuniRakamBand() {
        assertTrue(PaymentGatewayPolicy.upiUri(149, "Premium").contains("am=149"))
        assertTrue(PaymentGatewayPolicy.upiUri(399, "Pro").contains("am=399"))
        assertTrue(PaymentGatewayPolicy.upiUri(199, "Premium").contains("tn=DhiTekhne%20Premium"))
    }
    @Test fun qrSirfDasMinuteSakriya() {
        val start = 1_000_000L
        assertTrue(PaymentGatewayPolicy.isSessionActive(start, start))
        assertTrue(PaymentGatewayPolicy.isSessionActive(start, start + 9 * 60 * 1000L))
        assertFalse(PaymentGatewayPolicy.isSessionActive(start, start + 10 * 60 * 1000L))
        assertEquals("10:00", PaymentGatewayPolicy.countdownText(start, start))
        assertEquals("0:00", PaymentGatewayPolicy.countdownText(start, start + 10 * 60 * 1000L))
    }
}
