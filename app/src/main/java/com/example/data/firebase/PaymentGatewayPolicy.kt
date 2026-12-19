package com.example.data.firebase

/**
 * Apna payment gateway ka saaf niyam (web + app ek jaisa):
 * QR hamesha nahi dikhta. User plan + coupon chun kar "Bhugtan karo"
 * dabaye, tabhi chuni rakam ka QR sirf 10 minute ke liye sakriya hota hai.
 * Rakam QR ke andar band rehti hai — user ko khud rakam nahi likhni padti.
 */
object PaymentGatewayPolicy {
    const val SESSION_MS: Long = 10L * 60L * 1000L
    const val PAYEE_NAME: String = "KRISHRAJ SHUKLA"
    const val UPI_ID: String = "shuklakrishraj@nyes"

    fun listPrice(plan: String): Int = if (plan.equals("Pro", true)) 499 else 199

    fun discount(plan: String, couponApplied: Boolean): Int =
        if (!couponApplied) 0 else if (plan.equals("Pro", true)) 100 else 50

    fun total(plan: String, couponApplied: Boolean): Int =
        listPrice(plan) - discount(plan, couponApplied)

    /** Chuni rakam band karke UPI link/QR payload. */
    fun upiUri(amount: Int, plan: String): String {
        val cleanPlan = if (plan.equals("Pro", true)) "Pro" else "Premium"
        return "upi://pay?pa=" + UPI_ID + "&pn=KRISHRAJ%20SHUKLA&am=" + amount +
            "&cu=INR&tn=DhiTekhne%20" + cleanPlan
    }

    fun isSessionActive(startedAtMs: Long, nowMs: Long): Boolean =
        startedAtMs > 0L && nowMs >= startedAtMs && nowMs - startedAtMs < SESSION_MS

    fun remainingMs(startedAtMs: Long, nowMs: Long): Long =
        if (!isSessionActive(startedAtMs, nowMs)) 0L else SESSION_MS - (nowMs - startedAtMs)

    fun countdownText(startedAtMs: Long, nowMs: Long): String {
        val totalSec = ((remainingMs(startedAtMs, nowMs) + 999L) / 1000L).toInt()
        return "%d:%02d".format(totalSec / 60, totalSec % 60)
    }
}
