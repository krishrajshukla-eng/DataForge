package com.example.data.firebase

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.util.Log
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import com.example.BuildConfig
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential.Companion.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext

private const val AUTH_TAG = "Auth"

// Ek baar me ek hi Google login koshish — dohra tap do sheet nahi kholega.
private val googleSignInInProgress = java.util.concurrent.atomic.AtomicBoolean(false)

tailrec fun Context?.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

fun FirebaseAuth.authStateFlow(): Flow<FirebaseUser?> = callbackFlow {
    val listener = FirebaseAuth.AuthStateListener { auth ->
        trySend(auth.currentUser)
    }
    addAuthStateListener(listener)
    awaitClose { removeAuthStateListener(listener) }
}

fun attemptAutoSignIn(
    context: Context,
    credentialManager: CredentialManager,
    onAuthSuccess: () -> Unit,
    onUnauthenticated: () -> Unit,
    scope: CoroutineScope
) {
    val existingUser = try {
        Firebase.auth.currentUser
    } catch (_: Exception) {
        null
    }
    if (existingUser != null) {
        onAuthSuccess()
        return
    }
    // Khud se Google sheet mat kholo: wo manual Google click se takrati thi,
    // pehla click band ho jata tha aur dusra click lagta tha. Sirf maujooda
    // Firebase session jaancho; Google login user ke click par hi hoga.
    onUnauthenticated()
}

fun onGoogleSignInClicked(
    context: Context,
    credentialManager: CredentialManager,
    onAuthSuccess: () -> Unit,
    onAuthError: (String) -> Unit,
    scope: CoroutineScope,
    onAuthCancelled: () -> Unit = {}
) {
    if (!googleSignInInProgress.compareAndSet(false, true)) return
    val activity = context.findActivity() ?: run {
        googleSignInInProgress.set(false)
        onAuthError("Google sign-in could not be opened. Please restart the app and try again.")
        return
    }
    val clientId = BuildConfig.DEFAULT_WEB_CLIENT_ID
    if (clientId.isBlank()) {
        googleSignInInProgress.set(false)
        onAuthError(
            "Google Sign-In is not configured in this build: " +
                "DEFAULT_WEB_CLIENT_ID is missing. See README > Firebase Configuration."
        )
        return
    }
    val signInOption = GetSignInWithGoogleOption.Builder(serverClientId = clientId).build()
    val googleIdOption = GetGoogleIdOption.Builder()
        .setFilterByAuthorizedAccounts(false)
        .setServerClientId(clientId)
        .setAutoSelectEnabled(false)
        .build()
    val request = GetCredentialRequest.Builder()
        .addCredentialOption(signInOption)
        .addCredentialOption(googleIdOption)
        .build()
    scope.launch {
        try {
            val cred = credentialManager.getCredential(activity, request).credential
            if (cred is CustomCredential && cred.type == TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                val token = GoogleIdTokenCredential.createFrom(cred.data).idToken
                Firebase.auth.signInWithCredential(
                    GoogleAuthProvider.getCredential(token, null)
                ).await()
                googleSignInInProgress.set(false)
                onAuthSuccess()
            } else {
                googleSignInInProgress.set(false)
                onAuthError("Google sign-in was not completed. Please tap the Google button again.")
            }
        } catch (e: GetCredentialCancellationException) {
            googleSignInInProgress.set(false)
            Log.w(AUTH_TAG, "Google Sign-In flow cancelled or dismissed: ${e.message}", e)
            onAuthCancelled()
        } catch (e: CancellationException) {
            googleSignInInProgress.set(false)
            throw e
        } catch (e: Exception) {
            googleSignInInProgress.set(false)
            Log.e(AUTH_TAG, "Google Sign-In failed", e)
            val m = (e.message.orEmpty() + " " + e.javaClass.simpleName).lowercase()
            onAuthError(
                when {
                    "nocredential" in m || "no credential" in m ->
                        "Is phone par Google account nahi mila. Phone Settings me Google account jodo, ya email se account banao."
                    "network" in m -> "Network issue. Please check your connection and try again."
                    "token" in m || "credential" in m || "provider" in m || "configuration" in m ->
                        "Google sign-in abhi jaanch me atka hai. Thodi der baad ek baar phir koshish karo, ya email se login karo. Tumhara account surakshit hai."
                    else -> "Google sign-in was not completed. Please try again."
                }
            )
        }
    }
}

fun signOutUser(
    credentialManager: CredentialManager,
    scope: CoroutineScope,
    onSignOutComplete: () -> Unit = {}
) {
    scope.launch {
        withContext(NonCancellable) {
            try {
                credentialManager.clearCredentialState(ClearCredentialStateRequest())
            } catch (e: Exception) {
                Log.w(AUTH_TAG, "Failed to clear credential state: ${e.message}")
            } finally {
                Firebase.auth.signOut()
                onSignOutComplete()
            }
        }
    }
}
