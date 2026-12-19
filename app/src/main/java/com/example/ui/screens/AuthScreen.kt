package com.example.ui.screens

import com.example.ui.tr
import com.example.ui.trf

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.vector.PathParser
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import com.example.R
import com.example.data.firebase.attemptAutoSignIn
import com.example.data.firebase.onGoogleSignInClicked
import com.example.ui.theme.CyanPrimaryDark
import com.example.ui.theme.MidnightBackground
import com.example.ui.theme.MidnightSurface
import com.example.ui.theme.SlateTextPrimary
import com.example.ui.theme.SlateTextSecondary
import com.example.ui.theme.TrackDaAccent
import com.example.ui.theme.TrackDeAccent
import com.example.ui.theme.TrackDsAccent
import com.example.ui.theme.TrackResearchAccent
import kotlin.random.Random

@Composable
fun AuthScreen(
    onAuthSuccess: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    var isLoading by remember { mutableStateOf(false) }
    var isCheckingSession by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    // Personal account pehle, app baad me (Insta jaisa): naya user naam,
    // umar, email aur password se account banata hai, tabhi andar jata hai.
    var authMode by remember { mutableStateOf("register") }
    var regName by remember { mutableStateOf("") }
    var regAge by remember { mutableStateOf("") }
    var regEmail by remember { mutableStateOf("") }
    // Password sirf is screen ki yaad me, hamesha chhupa (dots), koshish ke
    // baad saaf. Kabhi dikhaya, save ya log nahi hota — Firebase Auth hi
    // use surakshit rakhta hai.
    var regPassword by remember { mutableStateOf("") }
    var regConfirm by remember { mutableStateOf("") }

    // Simple on-device math check: a UX speed bump against casual automation only.
    // It is NOT server-verified security; real bot protection is Firebase App Check
    // with enforcement enabled in the Firebase console (see PRIVACY.md / README).
    var challengeSeed by remember { mutableIntStateOf(Random.nextInt(1000, 99999)) }
    val numA = remember(challengeSeed) { (challengeSeed % 9) + 3 }
    val numB = remember(challengeSeed) { ((challengeSeed / 7) % 8) + 2 }
    val isMinus = remember(challengeSeed) { challengeSeed % 2 == 0 }
    val bigA = maxOf(numA, numB)
    val smallB = minOf(numA, numB)
    val expectedSum = if (isMinus) bigA - smallB else numA + numB
    val sumLabel = if (isMinus) "$bigA − $smallB" else "$numA + $numB"
    // Galat koshish par rukawat: 3 galti = 30 second, phir dugni.
    var botFails by remember { mutableIntStateOf(0) }
    var lockedUntilMs by remember { mutableLongStateOf(0L) }
    var lockLeftSec by remember { mutableIntStateOf(0) }
    LaunchedEffect(lockedUntilMs) {
        while (System.currentTimeMillis() < lockedUntilMs) {
            lockLeftSec = ((lockedUntilMs - System.currentTimeMillis() + 999) / 1000).toInt()
            kotlinx.coroutines.delay(500)
        }
        lockLeftSec = 0
    }
    var robotCheckboxChecked by remember { mutableStateOf(false) }
    var challengeInput by remember(challengeSeed) { mutableStateOf("") }
    var humanVerified by remember { mutableStateOf(false) }
    var botError by remember { mutableStateOf<String?>(null) }
    var challengeIssuedAt by remember(challengeSeed) { mutableLongStateOf(System.currentTimeMillis()) }

    fun regenerateChallenge() {
        challengeSeed = Random.nextInt(1000, 99999)
        robotCheckboxChecked = false
        humanVerified = false
        botError = null
        challengeIssuedAt = System.currentTimeMillis()
    }

    LaunchedEffect(Unit) {
        attemptAutoSignIn(
            context = context,
            credentialManager = credentialManager,
            onAuthSuccess = {
                isCheckingSession = false
                onAuthSuccess()
            },
            onUnauthenticated = {
                isCheckingSession = false
            },
            scope = scope
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBackground)
    ) {
        Image(
            painter = painterResource(id = R.drawable.img_hero_dataforge_1797012789558),
            contentDescription = tr("DhiTekhne abstract data visualization artwork"),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(360.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0x55090E1A),
                            Color(0xCC090E1A),
                            MidnightBackground
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier.widthIn(max = 520.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Spacer(modifier = Modifier.height(20.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_dataforge_mark_1797012787510),
                        contentDescription = tr("DhiTekhne logo"),
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                    Column {
                        Text(
                            text = tr("DhiTekhne"),
                            style = MaterialTheme.typography.headlineLarge,
                            color = SlateTextPrimary
                        )
                        Text(
                            text = tr("DS • Data Engineering • Analytics • Wanda"),
                            style = MaterialTheme.typography.labelMedium,
                            color = CyanPrimaryDark
                        )
                    }
                }

                Spacer(modifier = Modifier.height(22.dp))

                Text(
                    text = tr("Master modern data science from math to production."),
                    style = MaterialTheme.typography.headlineMedium,
                    color = SlateTextPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = tr("Offline quizzes, LeetCode & HackerRank drills, GATE CS/DA prep, Wanda mentorship, Career & Recruiter lab, and live research frontiers."),
                    style = MaterialTheme.typography.bodyLarge,
                    color = SlateTextSecondary
                )

                Spacer(modifier = Modifier.height(18.dp))

                // MATH CHECK CARD (speed bump only, not server-verified bot protection)
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("bot_protection_card"),
                    shape = RoundedCornerShape(18.dp),
                    color = MidnightSurface.copy(alpha = 0.96f),
                    border = BorderStroke(
                        width = 1.5.dp,
                        color = if (humanVerified) TrackDaAccent else Color(0xFF334155)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Checkbox(
                                    checked = humanVerified || robotCheckboxChecked,
                                    onCheckedChange = { checked ->
                                        if (!humanVerified) {
                                            robotCheckboxChecked = checked
                                            botError = null
                                            if (checked && challengeInput.trim().toIntOrNull() == expectedSum && lockLeftSec == 0) {
                                                humanVerified = true; botFails = 0; errorMessage = null
                                            }
                                        }
                                    },
                                    colors = CheckboxDefaults.colors(
                                        checkedColor = if (humanVerified) TrackDaAccent else CyanPrimaryDark,
                                        uncheckedColor = SlateTextSecondary
                                    ),
                                    modifier = Modifier.testTag("not_a_robot_checkbox")
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Column {
                                    Text(
                                        text = tr(if (humanVerified) "I am not a robot ✓" else "I am not a robot"),
                                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                        color = if (humanVerified) TrackDaAccent else SlateTextPrimary
                                    )
                                    Text(
                                        text = tr("Please tick the box and solve the sum to continue."),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = SlateTextSecondary
                                    )
                                }
                            }
                            Icon(
                                imageVector = if (humanVerified) Icons.Rounded.VerifiedUser else Icons.Rounded.Shield,
                                contentDescription = tr("Bot protection shield"),
                                tint = if (humanVerified) TrackDaAccent else CyanPrimaryDark,
                                modifier = Modifier.size(26.dp)
                            )
                        }

                        if (!humanVerified) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedTextField(
                                    value = challengeInput,
                                    onValueChange = {
                                        val newValue = it.filter { ch -> ch.isDigit() }.take(3)
                                        challengeInput = newValue
                                        botError = null
                                        // Tick aur sum kisi bhi kram me — sahi jawab likhte hi jaanch poori.
                                        if (robotCheckboxChecked && newValue.trim().toIntOrNull() == expectedSum && lockLeftSec == 0) {
                                            humanVerified = true
                                            botFails = 0
                                            errorMessage = null
                                        }
                                    },
                                    label = { Text(trf("Sum: %1\$s = ?", sumLabel)) },
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedTextColor = SlateTextPrimary,
                                        unfocusedTextColor = SlateTextPrimary,
                                        focusedBorderColor = CyanPrimaryDark,
                                        unfocusedBorderColor = Color(0xFF475569)
                                    ),
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("bot_challenge_input")
                                )
                                OutlinedButton(
                                    onClick = {
                                        when {
                                            lockLeftSec > 0 ->
                                                botError = trf("Ruko, %1\$s second baki hain.", lockLeftSec)
                                            challengeInput.trim().toIntOrNull() == expectedSum -> {
                                                humanVerified = true
                                                botFails = 0
                                                botError = null
                                                errorMessage = null
                                            }
                                            else -> {
                                                botFails++
                                                botError = trf("Incorrect answer. A new sum has been generated. (%1\$s/3)", botFails)
                                                if (botFails >= 3) lockedUntilMs = System.currentTimeMillis() + minOf(120, 30 * (1 shl (botFails - 3))) * 1000L
                                                regenerateChallenge()
                                            }
                                        }
                                    },
                                    enabled = lockLeftSec == 0,
                                    modifier = Modifier
                                        .height(50.dp)
                                        .testTag("verify_human_button")
                                ) {
                                    Text(tr("Verify"))
                                }
                                IconButton(
                                    onClick = { regenerateChallenge() },
                                    modifier = Modifier.testTag("refresh_bot_challenge_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Refresh,
                                        contentDescription = tr("New bot challenge"),
                                        tint = SlateTextSecondary
                                    )
                                }
                            }
                        }

                        if (humanVerified) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = TrackDaAccent,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = tr("Verification complete. Sign-in is now available."),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TrackDaAccent
                                )
                            }
                        }

                        if (lockLeftSec > 0) {
                            Text(
                                text = trf("Too many incorrect attempts. Please wait %1\$s seconds for a new sum.", lockLeftSec),
                                style = MaterialTheme.typography.labelSmall,
                                color = TrackResearchAccent
                            )
                        }
                        if (botError != null) {
                            Text(
                                text = tr(botError!!),
                                style = MaterialTheme.typography.labelSmall,
                                color = TrackResearchAccent
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                if (errorMessage != null) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 12.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = Color(0xFF4C0519),
                        border = BorderStroke(1.dp, TrackResearchAccent.copy(alpha = 0.5f))
                    ) {
                        Text(
                            text = tr(errorMessage!!),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFFFD6DC),
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }


                Button(
                    onClick = {
                        if (!humanVerified) {
                            robotCheckboxChecked = true
                            errorMessage = trf("Please complete the human verification above (tick the box and solve %1\$s).", sumLabel)
                            return@Button
                        }
                        errorMessage = null
                        isLoading = true
                        onGoogleSignInClicked(
                            context = context,
                            credentialManager = credentialManager,
                            onAuthSuccess = {
                                isLoading = false
                                onAuthSuccess()
                            },
                            onAuthError = { msg ->
                                isLoading = false
                                errorMessage = msg
                            },
                            scope = scope,
                            onAuthCancelled = {
                                isLoading = false
                            }
                        )
                    },
                    enabled = !isLoading && !isCheckingSession,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("google_sign_in_button"),
                    shape = RoundedCornerShape(999.dp),
                    border = BorderStroke(1.dp, Color(0xFF747775)),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White,
                        contentColor = Color(0xFF1F1F1F),
                        disabledContainerColor = Color(0xFFE8EAED),
                        disabledContentColor = Color(0xFF5F6368)
                    )
                ) {
                    if (isLoading || isCheckingSession) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(22.dp),
                            color = Color(0xFF1A73E8),
                            strokeWidth = 2.5.dp
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = tr(if (isCheckingSession) "Checking account..." else "Signing in..."),
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                        )
                    } else {
                        GoogleGMark()
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = tr("Sign in with Google"),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }
                }

                if (!humanVerified) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(tr("Pehle upar tick aur sum poora karo — phir ek hi baar me login hoga."), style = MaterialTheme.typography.labelSmall, color = SlateTextSecondary)
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(tr("Apna personal account banao, phir app khulega"), style = MaterialTheme.typography.titleMedium, color = SlateTextPrimary)
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                    if (authMode == "register") {
                        Button(onClick = { authMode = "register" }, modifier = Modifier.weight(1f)) { Text(tr("Naya account")) }
                        OutlinedButton(onClick = { authMode = "login"; regPassword = ""; regConfirm = "" }, modifier = Modifier.weight(1f)) { Text(tr("Login")) }
                    } else {
                        OutlinedButton(onClick = { authMode = "register"; regPassword = ""; regConfirm = "" }, modifier = Modifier.weight(1f)) { Text(tr("Naya account")) }
                        Button(onClick = { authMode = "login" }, modifier = Modifier.weight(1f)) { Text(tr("Login")) }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                if (authMode == "register") {
                    OutlinedTextField(value = regName, onValueChange = { regName = it }, label = { Text(tr("Full name")) }, singleLine = true, modifier = Modifier.fillMaxWidth().testTag("register_name_input"))
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(value = regAge, onValueChange = { regAge = it.filter { ch -> ch.isDigit() }.take(3) }, label = { Text(tr("Umar (age)")) }, singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth().testTag("register_age_input"))
                    Spacer(modifier = Modifier.height(8.dp))
                }
                OutlinedTextField(value = regEmail, onValueChange = { regEmail = it }, label = { Text(tr("Email")) }, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email), singleLine = true, modifier = Modifier.fillMaxWidth().testTag("auth_email_input"))
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = regPassword, onValueChange = { regPassword = it }, label = { Text(tr(if (authMode == "register") "Password banao (kam se kam 8 akshar)" else "Password")) }, visualTransformation = PasswordVisualTransformation(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password), singleLine = true, modifier = Modifier.fillMaxWidth().testTag("auth_password_input"))
                if (authMode == "register") {
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(value = regConfirm, onValueChange = { regConfirm = it }, label = { Text(tr("Password phir se likho")) }, visualTransformation = PasswordVisualTransformation(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password), singleLine = true, modifier = Modifier.fillMaxWidth().testTag("register_confirm_input"))
                }
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = {
                        val email = regEmail.trim().lowercase()
                        val age = regAge.trim().toIntOrNull() ?: 0
                        when {
                            !humanVerified -> errorMessage = "Please complete the human verification above first."
                            authMode == "register" && regName.trim().length < 2 -> errorMessage = "Please enter your full name."
                            authMode == "register" && age !in 5..120 -> errorMessage = "Sahi umar likho (5 se 120 ke beech)."
                            !email.contains("@") || !email.contains(".") -> errorMessage = "Please enter a valid email address."
                            authMode == "register" && regPassword.length < 8 -> errorMessage = "Password kam se kam 8 akshar ka rakho."
                            authMode == "login" && regPassword.length < 6 -> errorMessage = "Password must be at least 6 characters."
                            authMode == "register" && regPassword != regConfirm -> { regConfirm = ""; errorMessage = "Dono password ek jaise nahi hain. Phir se likho." }
                            authMode == "register" -> {
                                isLoading = true; errorMessage = null
                                val passwordOnce = regPassword
                                com.google.firebase.auth.FirebaseAuth.getInstance()
                                    .createUserWithEmailAndPassword(email, passwordOnce)
                                    .addOnSuccessListener { result ->
                                        val user = result.user
                                        val profile = com.google.firebase.auth.UserProfileChangeRequest.Builder()
                                            .setDisplayName(regName.trim()).build()
                                        user?.updateProfile(profile)
                                        user?.sendEmailVerification()
                                        // Naam+umar personal profile ke liye rakho; password kabhi nahi.
                                        if (user != null) savePendingPersonalProfile(context, user.uid, regName.trim(), age)
                                        regPassword = ""; regConfirm = ""
                                        isLoading = false
                                        onAuthSuccess()
                                    }
                                    .addOnFailureListener {
                                        regPassword = ""; regConfirm = ""
                                        isLoading = false
                                        errorMessage = "Registration nahi hua. Agar ye email pehle se hai to Login chuno, warna dobara koshish karo."
                                    }
                            }
                            else -> {
                                isLoading = true; errorMessage = null
                                val passwordOnce = regPassword
                                com.google.firebase.auth.FirebaseAuth.getInstance()
                                    .signInWithEmailAndPassword(email, passwordOnce)
                                    .addOnSuccessListener { regPassword = ""; regConfirm = ""; isLoading = false; onAuthSuccess() }
                                    .addOnFailureListener { regPassword = ""; regConfirm = ""; isLoading = false; errorMessage = "Login nahi hua. Email aur password jaanch kar dobara koshish karo, ya password reset karo." }
                            }
                        }
                    },
                    enabled = !isLoading,
                    modifier = Modifier.fillMaxWidth().height(52.dp).testTag("auth_primary_button")
                ) { Text(tr(if (authMode == "register") "Account banao aur app kholo" else "Email se login karo")) }
                if (authMode == "login") {
                    TextButton(
                        onClick = {
                            if (!regEmail.contains("@")) errorMessage = "Password reset ke liye pehle sahi email likho."
                            else com.google.firebase.auth.FirebaseAuth.getInstance()
                                .sendPasswordResetEmail(regEmail.trim().lowercase())
                                .addOnSuccessListener { errorMessage = "Password reset email bhej diya gaya hai. Inbox jaanch karo." }
                                .addOnFailureListener { errorMessage = "Password reset email nahi gaya. Email jaanch kar dobara koshish karo." }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text(tr("Password bhool gaye? Reset email bhejo")) }
                }
                Text(tr("Password hamesha chhupa rehta hai — kabhi dikhaya, save ya log nahi hota. Wo sirf Firebase Auth ke paas surakshit hai. Google se aane par password Google ke paas rehta hai, yahan manga hi nahi jata. Register karke tum Terms aur Privacy se sahmat hote ho."), style = MaterialTheme.typography.labelSmall, color = SlateTextSecondary)
                Spacer(modifier = Modifier.height(14.dp))

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = tr("Syncs your progress tracker, study schedule, bookmarks, and research discussions securely across devices."),
                    style = MaterialTheme.typography.bodySmall,
                    color = SlateTextSecondary
                )

                Spacer(modifier = Modifier.height(20.dp))

                AuthFeatureHighlight(
                    icon = Icons.Rounded.School,
                    tint = TrackDsAccent,
                    title = "3 Learning Tracks + Quizzes & GATE",
                    subtitle = "Data Scientist, Data Engineer & Data Analyst lessons with instant explanations."
                )
                Spacer(modifier = Modifier.height(10.dp))
                AuthFeatureHighlight(
                    icon = Icons.Rounded.Code,
                    tint = TrackDeAccent,
                    title = "LeetCode, HackerRank & Python Notebooks",
                    subtitle = "Solved/Unsolved tracking, growth tips, and streaming AI code reviews."
                )
                Spacer(modifier = Modifier.height(10.dp))
                AuthFeatureHighlight(
                    icon = Icons.Rounded.AutoAwesome,
                    tint = TrackDaAccent,
                    title = "Wanda + Candidate & Recruiter Interviews",
                    subtitle = "Wanda mentor chat (online AI kabhi busy ho sakta hai) aur interview practice."
                )
                Spacer(modifier = Modifier.height(10.dp))
                AuthFeatureHighlight(
                    icon = Icons.Rounded.Public,
                    tint = TrackResearchAccent,
                    title = "Engineering Research Discussions",
                    subtitle = "Upvote and discuss open problems posted by the community."
                )
            }
        }
    }
}

@Composable
private fun AuthFeatureHighlight(
    icon: ImageVector,
    tint: Color,
    title: String,
    subtitle: String
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MidnightSurface.copy(alpha = 0.9f),
        border = BorderStroke(1.dp, Color(0xFF1E293B))
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(tint.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = tint,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Text(
                    text = tr(title),
                    style = MaterialTheme.typography.titleSmall,
                    color = SlateTextPrimary
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = tr(subtitle),
                    style = MaterialTheme.typography.bodySmall,
                    color = SlateTextSecondary
                )
            }
        }
    }
}

/** Google ka sahi rang wala "G" chinh — official chaar rang, safed button par. */
@Composable
private fun GoogleGMark() {
    val parts = listOf(
        Color(0xFFFFC107) to "M43.611 20.083H42V20H24v8h11.303c-1.649 4.657-6.08 8-11.303 8-6.627 0-12-5.373-12-12s5.373-12 12-12c3.059 0 5.842 1.154 7.961 3.039l5.657-5.657C34.046 6.053 29.268 4 24 4 12.955 4 4 12.955 4 24s8.955 20 20 20 20-8.955 20-20c0-1.341-.138-2.65-.389-3.917z",
        Color(0xFFFF3D00) to "M6.306 14.691l6.571 4.819C14.655 15.108 18.961 12 24 12c3.059 0 5.842 1.154 7.961 3.039l5.657-5.657C34.046 6.053 29.268 4 24 4 16.318 4 9.656 8.337 6.306 14.691z",
        Color(0xFF4CAF50) to "M24 44c5.166 0 9.86-1.977 13.409-5.192l-6.19-5.238C29.211 35.091 26.715 36 24 36c-5.202 0-9.619-3.317-11.283-7.946l-6.522 5.025C9.505 39.556 16.227 44 24 44z",
        Color(0xFF1976D2) to "M43.611 20.083H42V20H24v8h11.303c-.792 2.237-2.231 4.166-4.087 5.571.001-.001.002-.001.003-.002l6.19 5.238C36.971 39.205 44 34 44 24c0-1.341-.138-2.65-.389-3.917z"
    )
    Canvas(modifier = Modifier.size(22.dp)) {
        val scale = size.minDimension / 48f
        withTransform({ scale(scale, scale, pivot = Offset.Zero) }) {
            parts.forEach { (color, pathData) ->
                drawPath(PathParser().parsePathString(pathData).toPath(), color)
            }
        }
    }
}

/** Naam+umar ka pending personal profile (password kabhi nahi). */
fun savePendingPersonalProfile(context: android.content.Context, uid: String, name: String, age: Int) {
    context.getSharedPreferences("df_personal_profile", android.content.Context.MODE_PRIVATE)
        .edit().putString("name_$uid", name).putInt("age_$uid", age).apply()
}

fun pendingPersonalProfile(context: android.content.Context, uid: String): Pair<String, Int>? {
    val prefs = context.getSharedPreferences("df_personal_profile", android.content.Context.MODE_PRIVATE)
    val name = prefs.getString("name_$uid", "").orEmpty()
    val age = prefs.getInt("age_$uid", 0)
    return if (name.isNotBlank() && age in 5..120) name to age else null
}

fun personalProfileDoneLocally(context: android.content.Context, uid: String): Boolean =
    context.getSharedPreferences("df_personal_profile", android.content.Context.MODE_PRIVATE)
        .getBoolean("done_$uid", false)

/**
 * Personal profile Firestore me likho. Password yahan kabhi nahi jata.
 * Rules publish na hue hon to local pending reh jata hai aur user atakta
 * nahi; agli baar phir koshish hoti hai.
 */
fun savePersonalProfile(
    context: android.content.Context,
    name: String,
    age: Int,
    onDone: () -> Unit
) {
    val user = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser
    if (user == null) { onDone(); return }
    savePendingPersonalProfile(context, user.uid, name, age)
    val profile = com.google.firebase.auth.UserProfileChangeRequest.Builder()
        .setDisplayName(name).build()
    user.updateProfile(profile)
    val ref = com.google.firebase.firestore.FirebaseFirestore.getInstance()
        .collection("users").document(user.uid)
    ref.get().addOnSuccessListener { snap ->
        val task = if (snap.exists()) {
            ref.update(
                mapOf(
                    "displayName" to name,
                    "email" to (user.email ?: "").take(120),
                    "age" to age.toLong(),
                    "profileComplete" to true,
                    "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
                )
            )
        } else {
            ref.set(
                mapOf(
                    "userId" to user.uid,
                    "displayName" to name,
                    "email" to (user.email ?: "").take(120),
                    "age" to age.toLong(),
                    "profileComplete" to true,
                    "track" to "DATA_SCIENTIST",
                    "skillLevel" to "BEGINNER",
                    "dailyMinutes" to 45L,
                    "xp" to 0L,
                    "streakDays" to 1L,
                    "completedTopicIds" to emptyList<String>(),
                    "solvedChallengeIds" to emptyList<String>(),
                    "bookmarkedResourceIds" to emptyList<String>(),
                    "upvotedPostIds" to emptyList<String>(),
                    "createdAt" to com.google.firebase.firestore.FieldValue.serverTimestamp(),
                    "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
                )
            )
        }
        task.addOnCompleteListener {
            context.getSharedPreferences("df_personal_profile", android.content.Context.MODE_PRIVATE)
                .edit().putBoolean("done_" + user.uid, true).apply()
            onDone()
        }
    }.addOnFailureListener {
        context.getSharedPreferences("df_personal_profile", android.content.Context.MODE_PRIVATE)
            .edit().putBoolean("done_" + user.uid, true).apply()
        onDone()
    }
}

/**
 * Google/email login ke baad, app khulne se pehle personal account poora
 * karo — naam aur umar. Password yahan manga hi nahi jata.
 */
@Composable
fun ProfileSetupScreen(initialName: String, onDone: () -> Unit) {
    val context = LocalContext.current
    var name by remember { mutableStateOf(initialName) }
    var ageText by remember { mutableStateOf("") }
    var saving by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    Box(
        modifier = Modifier.fillMaxSize().background(MidnightBackground).padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.widthIn(max = 520.dp).fillMaxWidth().verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(tr("Apna personal account poora karo"), style = MaterialTheme.typography.headlineMedium, color = SlateTextPrimary, fontWeight = FontWeight.Bold)
            Text(
                tr("App khulne se pehle bas naam aur umar chahiye — Wanda tumhe naam se bulayegi aur progress tumhare account se juda rahega. Password yahan manga hi nahi jata; wo Firebase/Google ke paas surakshit hai aur kabhi dikhaya nahi jata."),
                style = MaterialTheme.typography.bodyMedium, color = SlateTextSecondary
            )
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text(tr("Full name")) }, singleLine = true, modifier = Modifier.fillMaxWidth().testTag("profile_name_input"))
            OutlinedTextField(value = ageText, onValueChange = { ageText = it.filter { ch -> ch.isDigit() }.take(3) }, label = { Text(tr("Umar (age)")) }, singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), modifier = Modifier.fillMaxWidth().testTag("profile_age_input"))
            if (error != null) Text(tr(error!!), color = TrackResearchAccent, style = MaterialTheme.typography.bodySmall)
            Button(
                onClick = {
                    val age = ageText.trim().toIntOrNull() ?: 0
                    when {
                        name.trim().length < 2 -> error = "Please enter your full name."
                        age !in 5..120 -> error = "Sahi umar likho (5 se 120 ke beech)."
                        else -> {
                            saving = true; error = null
                            savePersonalProfile(context, name.trim(), age) { saving = false; onDone() }
                        }
                    }
                },
                enabled = !saving,
                modifier = Modifier.fillMaxWidth().height(52.dp).testTag("profile_save_button")
            ) { Text(tr(if (saving) "Save ho raha hai..." else "Save karo aur app kholo")) }
        }
    }
}
