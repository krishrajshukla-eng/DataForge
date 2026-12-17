package com.example.data.firebase

import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory

/**
 * Debug-only App Check provider installer.
 *
 * This file lives in the debug source set because the
 * firebase-appcheck-debug library is a debugImplementation dependency;
 * referencing it from the main source set breaks release compilation.
 */
fun installDebugAppCheckProvider() {
    FirebaseAppCheck.getInstance().installAppCheckProviderFactory(
        DebugAppCheckProviderFactory.getInstance()
    )
}
