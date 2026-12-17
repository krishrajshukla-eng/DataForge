package com.example.data.firebase

/**
 * Release no-op for the debug App Check provider installer.
 *
 * Release builds use the reCAPTCHA App Check provider instead
 * (see AppCheckConfig.kt), and the firebase-appcheck-debug library
 * is not on the release classpath.
 */
fun installDebugAppCheckProvider() {
    // No-op in release builds.
}
