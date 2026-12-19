package com.example

import com.example.ui.L10n
import com.example.ui.tr
import com.example.ui.trf

import android.os.Bundle
import android.widget.Toast
import android.net.Uri
import android.content.Intent
import android.content.Context
import android.content.ClipboardManager
import android.content.ClipData
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import com.example.ui.components.AnimatedProgressBar
import com.example.ui.components.rememberBreathingScale
import com.example.ui.components.rememberPressScale
import com.example.ui.components.rememberReducedMotion
import com.example.ui.components.LegendCreditText
import com.example.ui.components.LegendPhoto
import com.example.ui.components.DtLogoMark
import com.example.ui.components.LiveBadge
import com.example.ui.components.rememberLogoBlinkAlpha
import com.example.ui.screens.HackathonDemoScreen
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Work
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Help
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.MoreVert
import kotlinx.coroutines.tasks.await
import androidx.compose.material.icons.outlined.Code
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.SelfImprovement
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.HelpOutline
import androidx.compose.material.icons.outlined.Newspaper
import androidx.compose.material.icons.outlined.SmartToy
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material.icons.outlined.ZoomIn
import androidx.compose.material.icons.outlined.ZoomOut
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Button
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.ai.DhiTekhneAiService
import com.example.data.catalog.CareerAndWellnessCatalog
import com.example.data.catalog.CurriculumCatalog
import com.example.data.catalog.NotebookAndChallengeCatalog
import com.example.data.catalog.RefreshmentCatalog
import com.example.data.firebase.DhiTekhneRepository
import com.example.data.firebase.dhiTekhneFirestore
import com.example.data.firebase.configureAppCheck
import com.example.data.firebase.signOutUser
import com.example.data.model.UiState
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.ProfileSetupScreen
import com.example.ui.screens.pendingPersonalProfile
import com.example.ui.screens.personalProfileDoneLocally
import com.example.ui.screens.savePersonalProfile
import com.example.ui.screens.CareerHubScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.NotebookScreen
import com.example.ui.screens.OwnerDashboardScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.ProgressReportScreen
import com.example.ui.screens.ResearchFeedScreen
import com.example.ui.screens.ReviewsSection
import com.example.ui.screens.RoadmapScreen
import com.example.ui.screens.TopicDetailScreen
import com.example.ui.screens.WandaScreen
import com.example.ui.screens.WellnessMotivationScreen
import com.example.ui.theme.DhiTekhneTheme
import com.example.viewmodel.DhiTekhneViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import kotlin.math.roundToInt

private const val OWNER_EMAIL = "krishrajshukla@gmail.com"
private const val MIN_ZOOM = 0.8f
private const val MAX_ZOOM = 1.4f

private enum class MainTab(
    val route: String,
    val label: String,
    val activitySection: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    LEARN("learn", "Learn", "LEARN", Icons.Filled.School, Icons.Outlined.School),
    PRACTICE("practice", "Practice", "DRILLS", Icons.Filled.Code, Icons.Outlined.Code),
    CAREER("career", "Career", "CAREER", Icons.Filled.Work, Icons.Outlined.WorkOutline),
    WELLNESS("wellness", "Refreshment", "REFRESH", Icons.Filled.SelfImprovement, Icons.Outlined.SelfImprovement),
    PLANS("plans", "Plans", "PLANS", Icons.Filled.WorkspacePremium, Icons.Outlined.WorkspacePremium),
    AI_HELPER("ai-helper", "AI Helper", "AI_HELPER", Icons.Filled.SmartToy, Icons.Outlined.SmartToy),
    NEWS("news", "News", "NEWS", Icons.Filled.Newspaper, Icons.Outlined.Newspaper),
    HACKATHON("hackathon", "Hackathon", "HACKATHON", Icons.Filled.EmojiEvents, Icons.Outlined.EmojiEvents),
    HELP("help", "Help & Feedback", "HELP", Icons.Filled.Help, Icons.Outlined.HelpOutline)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure Firebase App Check with launch intent before any UI or ViewModel creation
        configureAppCheck(this, intent)

        enableEdgeToEdge()

        // Bhasha ki pasand pehli screen se pehle laagu karo, taaki Welcome
        // bhi wahi bhasha dikhaye jo pichhli baar chuni gayi thi.
        L10n.changeLang(
            getSharedPreferences("df_settings", Context.MODE_PRIVATE)
                .getString("app_lang", "hinglish") ?: "hinglish"
        )

        setContent {
            val themePrefs = remember { getSharedPreferences("df_settings", Context.MODE_PRIVATE) }
            val setLang: (String) -> Unit = { code ->
                L10n.changeLang(code)
                themePrefs.edit().putString("app_lang", code).apply()
            }
            var themeMode by rememberSaveable {
                mutableStateOf(themePrefs.getString("theme_mode", "dark") ?: "dark")
            } // dark | light | eye | system — pasand yaad rehti hai
            val setThemeMode: (String) -> Unit = { mode ->
                themeMode = mode
                themePrefs.edit().putString("theme_mode", mode).apply()
            }
            val systemDark = isSystemInDarkTheme()
            val isDarkTheme = themeMode == "dark" || (themeMode == "system" && systemDark)
            var zoomScale by rememberSaveable { mutableFloatStateOf(1.0f) }

            val baseDensity = LocalDensity.current
            val scaledDensity = remember(baseDensity, zoomScale) {
                Density(
                    density = baseDensity.density * zoomScale,
                    fontScale = baseDensity.fontScale * zoomScale
                )
            }

            CompositionLocalProvider(LocalDensity provides scaledDensity) {
                DhiTekhneTheme(darkTheme = isDarkTheme, eyeComfort = themeMode == "eye") {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        AppNavigation(
                            isDarkTheme = isDarkTheme,
                            zoomScale = zoomScale,
                            onZoomIn = { zoomScale = (zoomScale + 0.1f).coerceAtMost(MAX_ZOOM) },
                            onZoomOut = { zoomScale = (zoomScale - 0.1f).coerceAtLeast(MIN_ZOOM) },
                            onResetZoom = { zoomScale = 1.0f },
                            onToggleTheme = { setThemeMode(when (themeMode) { "dark" -> "light"; "light" -> "eye"; "eye" -> "system"; else -> "dark" }) },
                            themeMode = themeMode,
                            onThemeChange = setThemeMode,
                            onLangChange = setLang
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AppNavigation(
    themeMode: String,
    onThemeChange: (String) -> Unit,
    isDarkTheme: Boolean,
    zoomScale: Float,
    onZoomIn: () -> Unit,
    onZoomOut: () -> Unit,
    onResetZoom: () -> Unit,
    onToggleTheme: () -> Unit,
    onLangChange: (String) -> Unit
) {
    var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }

    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            currentUser = auth.currentUser
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    var welcomeDone by rememberSaveable { mutableStateOf(false) }
    if (!welcomeDone) {
        // Ek hi Welcome parda: swagat, Legend, bot jaanch aur Explore sab ek saath.
        // Bhasha L10n se aati hai — yahan badalna poore app par laagu hota hai.
        WelcomeScreen(
            lang = L10n.lang,
            onLangChange = onLangChange,
            onStart = { welcomeDone = true }
        )
        return
    }
    val user = currentUser
    if (user == null) {
        AuthScreen(onAuthSuccess = { currentUser = Firebase.auth.currentUser })
    } else {
        // Personal account poora hue bina app nahi khulta (Insta jaisa):
        // naam + umar pehle, phir andar. Password kabhi manga/dikhaya nahi jata.
        val gateContext = androidx.compose.ui.platform.LocalContext.current
        var profileState by remember(user.uid) { mutableStateOf("checking") }
        LaunchedEffect(user.uid) {
            val pending = pendingPersonalProfile(gateContext, user.uid)
            if (pending != null) {
                savePersonalProfile(gateContext, pending.first, pending.second) { profileState = "done" }
            } else if (personalProfileDoneLocally(gateContext, user.uid)) {
                profileState = "done"
            } else {
                try {
                    val snap = com.google.firebase.firestore.FirebaseFirestore.getInstance()
                        .collection("users").document(user.uid).get().await()
                    val age = snap.getLong("age") ?: 0L
                    val name = snap.getString("displayName").orEmpty()
                    profileState = if (snap.exists() && age in 5..120 && name.isNotBlank()) "done" else "needed"
                } catch (e: Exception) {
                    profileState = "needed"
                }
            }
        }
        if (profileState == "checking") {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(tr("Tumhara account khul raha hai..."), style = MaterialTheme.typography.titleMedium)
            }
            return
        }
        if (profileState == "needed") {
            ProfileSetupScreen(
                initialName = user.displayName.orEmpty(),
                onDone = { profileState = "done" }
            )
            return
        }
        val uid = user.uid
        val userEmail = user.email.orEmpty()
        // STRICT OWNER GATE: User/Owner mode switcher ONLY exists for verified krishrajshukla@gmail.com
        val isOwnerAccount = userEmail.equals(OWNER_EMAIL, ignoreCase = true) && user.isEmailVerified
        key(uid) {
            DhiTekhneMainShell(
                currentUserId = uid,
                userEmail = userEmail,
                userDisplayName = user.displayName ?: "Data Explorer",
                isOwnerAccount = isOwnerAccount,
                isDarkTheme = isDarkTheme,
                zoomScale = zoomScale,
                onZoomIn = onZoomIn,
                onZoomOut = onZoomOut,
                onResetZoom = onResetZoom,
                onToggleTheme = onToggleTheme,
                themeMode = themeMode,
                onThemeChange = onThemeChange,
                onLangChange = onLangChange
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DhiTekhneMainShell(
    currentUserId: String,
    userEmail: String,
    userDisplayName: String,
    isOwnerAccount: Boolean,
    isDarkTheme: Boolean,
    zoomScale: Float,
    onZoomIn: () -> Unit,
    onZoomOut: () -> Unit,
    onResetZoom: () -> Unit,
    onToggleTheme: () -> Unit,
    themeMode: String = "dark",
    onThemeChange: (String) -> Unit = {},
    onLangChange: (String) -> Unit = {}
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val viewModel: DhiTekhneViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val db = dhiTekhneFirestore(app)
                DhiTekhneViewModel(
                    repository = DhiTekhneRepository(db),
                    aiService = DhiTekhneAiService(),
                    currentUserId = currentUserId,
                    isOwnerAccount = isOwnerAccount
                )
            }
        }
    )

    val profileState by viewModel.userProfileState.collectAsStateWithLifecycle()
    val roadmapState by viewModel.roadmapState.collectAsStateWithLifecycle()
    val quizAttemptsState by viewModel.quizAttemptsState.collectAsStateWithLifecycle()
    val researchPostsState by viewModel.researchPostsState.collectAsStateWithLifecycle()
    val interviewReportsState by viewModel.interviewReportsState.collectAsStateWithLifecycle()
    val premiumEntitlementState by viewModel.premiumEntitlementState.collectAsStateWithLifecycle()
    val ownerVisitsState by viewModel.ownerVisitsState.collectAsStateWithLifecycle()
    val ownerActivitiesState by viewModel.ownerActivitiesState.collectAsStateWithLifecycle()
    val scaleConfig by viewModel.scaleConfigState.collectAsStateWithLifecycle()
    val healthReport by viewModel.healthReport.collectAsStateWithLifecycle()
    val secondsUntilNextRefresh by viewModel.secondsUntilNextRefresh.collectAsStateWithLifecycle()
    val codeReviewState by viewModel.codeReviewState.collectAsStateWithLifecycle()
    val notebookMentorState by viewModel.notebookMentorState.collectAsStateWithLifecycle()
    val roadmapGenState by viewModel.roadmapGenState.collectAsStateWithLifecycle()
    val interviewEvalState by viewModel.interviewEvalState.collectAsStateWithLifecycle()
    val wandaMessages by viewModel.wandaMessages.collectAsStateWithLifecycle()
    val wandaStreamingText by viewModel.wandaStreamingText.collectAsStateWithLifecycle()
    val wandaLoading by viewModel.wandaLoading.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(snackbarMessage) {
        if (!snackbarMessage.isNullOrBlank()) {
            snackbarHostState.showSnackbar(tr(snackbarMessage!!))
            viewModel.clearSnackbar()
        }
    }

    var isOwnerMode by rememberSaveable { mutableStateOf(false) }
    // Ensure non-owner accounts can never enter Owner Mode even across state restoration
    val effectiveOwnerMode = isOwnerAccount && isOwnerMode

    var currentTab by rememberSaveable { mutableStateOf(MainTab.LEARN) }
    var learnSubTab by rememberSaveable { mutableIntStateOf(0) }
    var activeTopicId by rememberSaveable { mutableStateOf<String?>(null) }
    var activeNotebookId by rememberSaveable { mutableStateOf<String?>(null) }
    var showPortfoliosLibrary by rememberSaveable { mutableStateOf(false) }
    var showWanda by rememberSaveable { mutableStateOf(false) }
    var showHackathonDemo by rememberSaveable { mutableStateOf(false) }
    var showProgressReport by rememberSaveable { mutableStateOf(false) }
    var showProfileDialog by remember { mutableStateOf(false) }
    var showDotsMenu by remember { mutableStateOf(false) }
    var showLangDialog by remember { mutableStateOf(false) }
    var showZoomDialog by remember { mutableStateOf(false) }
    var settingsSection by remember { mutableStateOf<String?>(null) }
    var showHelpDialog by remember { mutableStateOf(false) }
    var showDeleteDataDialog by remember { mutableStateOf(false) }
    var isWideScreenDevice by remember { mutableStateOf(false) }

    val profile = (profileState as? UiState.Success)?.data
    val zoomPercent = (zoomScale * 100f).roundToInt()

    // Full-screen sub-routes with BackHandler
    val activeTopic = activeTopicId?.let { CurriculumCatalog.findTopic(it) }
    val activeNotebook = activeNotebookId?.let { id ->
        NotebookAndChallengeCatalog.notebooks.firstOrNull { it.id == id }
    }

    if (showHackathonDemo) {
        BackHandler { showHackathonDemo = false }
        HackathonDemoScreen(
            onClose = { showHackathonDemo = false },
            onOpenWanda = { showHackathonDemo = false; showWanda = true }
        )
        return
    }

    if (showWanda) {
        BackHandler { showWanda = false }
        WandaScreen(
            messages = wandaMessages,
            streamingText = wandaStreamingText,
            isLoading = wandaLoading,
            onSendMessage = { msg -> viewModel.sendWandaMessage(msg) },
            onClearChat = { viewModel.clearWandaChat() },
            onBack = { showWanda = false },
            themeMode = themeMode,
            onLangChange = onLangChange
        )
        return
    }

    if (showProgressReport) {
        BackHandler { showProgressReport = false }
        ProgressReportScreen(
            quizAttemptsState = quizAttemptsState,
            interviewReportsState = interviewReportsState,
            onBack = { showProgressReport = false },
            onStartQuiz = {
                showProgressReport = false
                currentTab = MainTab.LEARN
                learnSubTab = 0
            },
            onPracticeTopic = { topicTitle ->
                val topic = CurriculumCatalog.topics.firstOrNull { it.title == topicTitle }
                showProgressReport = false
                if (topic != null) {
                    activeTopicId = topic.id
                } else {
                    currentTab = MainTab.PRACTICE
                }
            }
        )
        return
    }

    if (activeTopic != null) {
        BackHandler { activeTopicId = null }
        TopicDetailScreen(
            topic = activeTopic,
            isCompleted = profile?.completedTopicIds?.contains(activeTopic.id) == true,
            onBack = { activeTopicId = null },
            onMarkCompleted = {
                viewModel.logUserActivity("TOPIC")
                viewModel.completeTopic(activeTopic.id)
            },
            onQuizSubmitted = { quizId, title, track, correct, total ->
                viewModel.logUserActivity("TOPIC")
                viewModel.saveQuizAttempt(quizId, title, track, correct, total)
            }
        )
        return
    }

    if (activeNotebook != null) {
        BackHandler { activeNotebookId = null }
        NotebookScreen(
            notebook = activeNotebook,
            mentorState = notebookMentorState,
            onAskMentor = { cellTitle, cellCode, output ->
                viewModel.logUserActivity("NOTEBOOK")
                viewModel.requestNotebookMentor(activeNotebook.title, cellTitle, cellCode, output)
            },
            onResetMentor = { viewModel.resetNotebookMentor() },
            onBack = { activeNotebookId = null }
        )
        return
    }

    if (showPortfoliosLibrary) {
        BackHandler { showPortfoliosLibrary = false }
        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            topBar = {
                TopAppBar(
                    navigationIcon = {
                        IconButton(
                            onClick = { showPortfoliosLibrary = false },
                            modifier = Modifier.testTag("library_back_button")
                        ) {
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = tr("Back"))
                        }
                    },
                    title = { Text(tr("Portfolios, GitHub & Books")) }
                )
            }
        ) { inner ->
            LibraryScreen(
                profile = profile,
                onToggleBookmark = { id, bookmarked -> viewModel.toggleBookmark(id, bookmarked) },
                modifier = Modifier
                    .fillMaxSize()
                    .padding(inner)
            )
        }
        return
    }

    if (effectiveOwnerMode) {
        BackHandler { isOwnerMode = false }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 680.dp
        isWideScreenDevice = useNavRail
        val compactBar = maxWidth < 400.dp

        LaunchedEffect(currentUserId) {
            viewModel.logSessionVisit()
            // Active login device record: naam + platform + last seen, sirf khud ke account me
            runCatching {
                val androidId = android.provider.Settings.Secure.getString(
                    context.contentResolver, android.provider.Settings.Secure.ANDROID_ID
                ).orEmpty()
                val deviceId = java.security.MessageDigest.getInstance("SHA-256")
                    .digest(androidId.toByteArray())
                    .joinToString("") { "%02x".format(it) }.take(32)
                val deviceName = (android.os.Build.MANUFACTURER + " " + android.os.Build.MODEL).trim().take(80)
                val ref = dhiTekhneFirestore(context)
                    .collection("users").document(currentUserId)
                    .collection("devices").document(deviceId)
                val snap = ref.get().await()
                if (!snap.exists()) {
                    ref.set(
                        mapOf(
                            "userId" to currentUserId,
                            "deviceName" to deviceName,
                            "platform" to "Android app",
                            "createdAt" to com.google.firebase.firestore.FieldValue.serverTimestamp(),
                            "lastSeenAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
                        )
                    ).await()
                } else {
                    ref.update(
                        mapOf(
                            "deviceName" to deviceName,
                            "platform" to "Android app",
                            "lastSeenAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
                        )
                    ).await()
                }
            }
        }

        LaunchedEffect(currentTab, effectiveOwnerMode) {
            if (!effectiveOwnerMode) {
                viewModel.logUserActivity(currentTab.activitySection)
            }
        }

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                TopAppBar(
                    title = {
                        Column {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                // Phone par sab ek dusre par na chadhe: chhoti
                                // screen par logo/naam compact, three-dot ke
                                // liye jagah hamesha bachi rehti hai.
                                DtLogoMark(size = if (compactBar) 34.dp else 42.dp)
                                Spacer(modifier = Modifier.width(if (compactBar) 7.dp else 10.dp))
                                Text(
                                    text = tr("DhiTekhne"),
                                    style = if (compactBar) MaterialTheme.typography.titleLarge
                                        else MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                LiveBadge()
                            }
                            Text(
                                text = if (effectiveOwnerMode) trf("Owner Mode • %1\$s%%", zoomPercent)
                                else trf("%1\$s • DhiTekhne • %2\$s%%", tr(currentTab.label), zoomPercent),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (effectiveOwnerMode) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                                maxLines = 1,
                                overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                            )
                        }
                    },
                    actions = {
                        // STRICT OWNER VISIBILITY: Only rendered when signed in as verified krishrajshukla@gmail.com
                        if (isOwnerAccount) {
                            IconButton(
                                onClick = { isOwnerMode = !isOwnerMode },
                                modifier = Modifier.testTag("owner_mode_toggle_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.AdminPanelSettings,
                                    contentDescription = if (effectiveOwnerMode) tr("Switch to User Mode") else tr("Switch to Owner Mode"),
                                    tint = if (effectiveOwnerMode) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                        Box {
                            IconButton(
                                onClick = { showDotsMenu = true },
                                modifier = Modifier.testTag("three_dots_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.MoreVert,
                                    contentDescription = tr("Menu")
                                )
                            }
                            DropdownMenu(
                                expanded = showDotsMenu,
                                onDismissRequest = { showDotsMenu = false }
                            ) {
                                DropdownMenuItem(
                                    text = { Text(tr("👤 Profile")) },
                                    onClick = { showDotsMenu = false; showProfileDialog = true },
                                    modifier = Modifier.testTag("dots_profile")
                                )
                                DropdownMenuItem(
                                    text = { Text(tr("⚙️ Settings")) },
                                    onClick = { showDotsMenu = false; settingsSection = "Settings" },
                                    modifier = Modifier.testTag("dots_settings")
                                )
                                DropdownMenuItem(
                                    text = { Text(tr("🌐 Language / भाषा")) },
                                    onClick = { showDotsMenu = false; showLangDialog = true },
                                    modifier = Modifier.testTag("dots_language")
                                )
                                DropdownMenuItem(
                                    text = { Text(tr("🔍 Zoom")) },
                                    onClick = { showDotsMenu = false; showZoomDialog = true },
                                    modifier = Modifier.testTag("dots_zoom")
                                )
                                DropdownMenuItem(
                                    text = { Text(tr("🎨 Theme")) },
                                    onClick = { showDotsMenu = false; settingsSection = "Theme Setting" },
                                    modifier = Modifier.testTag("dots_theme")
                                )
                                DropdownMenuItem(
                                    text = { Text(tr("🆘 Help & Feedback")) },
                                    onClick = { showDotsMenu = false; showHelpDialog = true },
                                    modifier = Modifier.testTag("dots_help")
                                )
                            }
                        }
                    }
                )
            },
            floatingActionButton = {
                if (!effectiveOwnerMode) {
                    WandaFab(themeMode = themeMode, onClick = { showWanda = true })
                }
            },
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (!effectiveOwnerMode) {
                    SectionNavRow(
                        currentTab = currentTab,
                        onSelect = { currentTab = it }
                    )
                    TopicDecorStrip(currentTab = currentTab)
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(bottom = if (effectiveOwnerMode) 0.dp else 84.dp)
                ) {
                TabEntranceBox(currentTab = currentTab) {
                    val contentModifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 920.dp)

                    if (effectiveOwnerMode) {
                        OwnerDashboardScreen(
                            userEmail = userEmail,
                            visitsState = ownerVisitsState,
                            activitiesState = ownerActivitiesState,
                            researchPostsState = researchPostsState,
                            scaleConfig = scaleConfig,
                            healthReport = healthReport,
                            secondsUntilNextRefresh = secondsUntilNextRefresh,
                            onRefreshHealthNow = { viewModel.refreshHealthProbe() },
                            onSaveScaleConfig = { users, mins, pageSz, botOn, cacheOn ->
                                viewModel.saveScaleConfig(users, mins, pageSz, botOn, cacheOn)
                            },
                            onSwitchToUserMode = { isOwnerMode = false },
                            modifier = contentModifier
                        )
                    } else {
                        when (currentTab) {
                            MainTab.LEARN -> {
                                Column(modifier = contentModifier) {
                                    // Equal tabs: dono hamesha barabar width/height, text overlap nahi.
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 16.dp, vertical = 10.dp)
                                            .clip(RoundedCornerShape(14.dp))
                                            .background(MaterialTheme.colorScheme.surfaceContainerLow)
                                            .padding(4.dp),
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        EqualLearnTab(
                                            label = "Curriculum",
                                            selected = learnSubTab == 0,
                                            onClick = { learnSubTab = 0 },
                                            modifier = Modifier.weight(1f).testTag("learn_subtab_curriculum")
                                        )
                                        EqualLearnTab(
                                            label = "Roadmap",
                                            selected = learnSubTab == 1,
                                            onClick = {
                                                learnSubTab = 1
                                                viewModel.logUserActivity("ROADMAP")
                                            },
                                            modifier = Modifier.weight(1f).testTag("learn_subtab_roadmap")
                                        )
                                        EqualLearnTab(
                                            label = "Explore",
                                            selected = learnSubTab == 2,
                                            onClick = {
                                                learnSubTab = 2
                                                viewModel.logUserActivity("RESEARCH")
                                            },
                                            modifier = Modifier.weight(1f).testTag("learn_subtab_explore")
                                        )
                                    }
                                    if (learnSubTab == 0) {
                                        LearnScreen(
                                            profile = profile,
                                            onOpenTopic = { topicId ->
                                                val t = CurriculumCatalog.findTopic(topicId)
                                                viewModel.logUserActivity("TOPIC")
                                                activeTopicId = topicId
                                            },
                                            onOpenNotebook = { nbId ->
                                                val nb = NotebookAndChallengeCatalog.notebooks.firstOrNull { it.id == nbId }
                                                viewModel.logUserActivity("NOTEBOOK")
                                                activeNotebookId = nbId
                                            },
                                            onQuickOpenCoding = { currentTab = MainTab.PRACTICE },
                                            onQuickOpenCareer = { currentTab = MainTab.CAREER },
                                            onQuickOpenPeace = { currentTab = MainTab.WELLNESS },
                                            onQuickOpenAiSathi = {
                                                // AI Sathi hata diya: ek hi AI dost Wanda hai,
                                                // online na chale to offline gyaan se jawab deti hai.
                                                viewModel.logUserActivity("WANDA")
                                                showWanda = true
                                            },
                                            modifier = Modifier.weight(1f)
                                        )
                                    } else if (learnSubTab == 1) {
                                        RoadmapScreen(
                                            profile = profile,
                                            roadmapState = roadmapState,
                                            quizAttemptsState = quizAttemptsState,
                                            roadmapGenState = roadmapGenState,
                                            onGenerateAiPlan = { track, level, mins, goal ->
                                                viewModel.logUserActivity("ROADMAP")
                                                viewModel.generateAndSaveAiRoadmap(track, level, mins, goal)
                                            },
                                            onAddCustomItem = { title, desc, track, wk, slot, mins, tip ->
                                                viewModel.addCustomRoadmapItem(title, desc, track, wk, slot, mins, tip)
                                            },
                                            onToggleCompleted = { id, done -> viewModel.toggleRoadmapCompleted(id, done) },
                                            onDeleteItem = { id -> viewModel.deleteRoadmapItem(id) },
                                            modifier = Modifier.weight(1f)
                                        )
                                    } else {
                                        ResearchFeedScreen(
                                            profile = profile,
                                            postsState = researchPostsState,
                                            observeComments = { postId -> viewModel.observeCommentsForPost(postId) },
                                            onCreatePost = { title, summary, domain, status, url ->
                                                viewModel.logUserActivity("RESEARCH")
                                                viewModel.createResearchPost(title, summary, domain, status, url)
                                            },
                                            onToggleUpvote = { postId, upvoted ->
                                                viewModel.toggleResearchUpvote(postId, upvoted)
                                            },
                                            onPostComment = { postId, body, onSuccess ->
                                                viewModel.logUserActivity("RESEARCH")
                                                viewModel.postComment(postId, body, onSuccess)
                                            },
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }
                            MainTab.PRACTICE -> PracticeScreen(
                                profile = profile,
                                codeReviewState = codeReviewState,
                                onChallengeSolved = { id, xp ->
                                    viewModel.logUserActivity("DRILLS")
                                    viewModel.markChallengeSolved(id, xp)
                                },
                                onToggleChallengeSolved = { id, solved, xp ->
                                    viewModel.logUserActivity("DRILLS")
                                    viewModel.toggleChallengeSolved(id, solved, xp)
                                },
                                onRequestAiReview = { title, prompt, lang, code ->
                                    viewModel.logUserActivity("DRILLS")
                                    viewModel.requestAiCodeReview(title, prompt, lang, code)
                                },
                                onResetAiReview = { viewModel.resetCodeReview() },
                                modifier = contentModifier
                            )
                            MainTab.CAREER -> CareerHubScreen(
                                interviewEvalState = interviewEvalState,
                                interviewReportsState = interviewReportsState,
                                onEvaluateInterview = { mode, name, sector, role, q, ans ->
                                    viewModel.logUserActivity("INTERVIEW")
                                    viewModel.evaluateAndSaveInterview(mode, name, sector, role, q, ans)
                                },
                                onResetInterviewEval = { viewModel.resetInterviewEval() },
                                onOpenPortfoliosHub = {
                                    viewModel.logUserActivity("CAREER")
                                    showPortfoliosLibrary = true
                                },
                                modifier = contentModifier,
                                initialTab = 0
                            )
                            MainTab.WELLNESS -> WellnessMotivationScreen(
                                modifier = contentModifier
                            )
                            MainTab.PLANS -> PlansSection(
                                onOpenProfile = { showProfileDialog = true },
                                onOpenHelp = { currentTab = MainTab.HELP },
                                userEmail = userEmail,
                                entitlement = (premiumEntitlementState as? com.example.data.model.UiState.Success)?.data,
                                onSubmitPremium = { plan, txn, coupon -> viewModel.submitPremiumRequest(plan, txn, coupon) },
                                modifier = contentModifier
                            )
                            MainTab.AI_HELPER, MainTab.NEWS, MainTab.HACKATHON -> {
                                key(currentTab) {
                                    CareerHubScreen(
                                        interviewEvalState = interviewEvalState,
                                        interviewReportsState = interviewReportsState,
                                        onEvaluateInterview = { mode, name, sector, role, q, ans ->
                                            viewModel.logUserActivity("INTERVIEW")
                                            viewModel.evaluateAndSaveInterview(mode, name, sector, role, q, ans)
                                        },
                                        onResetInterviewEval = { viewModel.resetInterviewEval() },
                                        onOpenPortfoliosHub = {
                                            viewModel.logUserActivity("CAREER")
                                            showPortfoliosLibrary = true
                                        },
                                        modifier = contentModifier,
                                        initialTab = when (currentTab) {
                                            MainTab.AI_HELPER -> 5
                                            MainTab.NEWS -> 6
                                            else -> 4
                                        }
                                    )
                                }
                            }
                            MainTab.HELP -> HelpSection(
                                onOpenPlans = { currentTab = MainTab.PLANS },
                                modifier = contentModifier
                            )
                        }
                    }
                }
                }
            }
        }
    }

    if (showLangDialog) {
        AlertDialog(
            onDismissRequest = { showLangDialog = false },
            title = { Text(tr("🌐 Language / भाषा")) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("english" to "English", "hinglish" to "Hinglish", "hindi" to "भाषा").forEach { (code, label) ->
                        OutlinedButton(
                            onClick = { onLangChange(code); showLangDialog = false },
                            modifier = Modifier.fillMaxWidth().testTag("dots_lang_" + code)
                        ) { Text((if (L10n.lang == code) "✓ " else "") + label) }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showLangDialog = false }) { Text(tr("Close")) }
            }
        )
    }
    if (showZoomDialog) {
        AlertDialog(
            onDismissRequest = { showZoomDialog = false },
            title = { Text(trf("🔍 Zoom %1\$s%%", zoomPercent)) },
            text = {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = onZoomOut,
                        enabled = zoomScale > MIN_ZOOM + 0.01f,
                        modifier = Modifier.weight(1f).testTag("dots_zoom_out")
                    ) { Text("−") }
                    OutlinedButton(
                        onClick = onResetZoom,
                        modifier = Modifier.weight(1f).testTag("dots_zoom_reset")
                    ) { Text("100%") }
                    OutlinedButton(
                        onClick = onZoomIn,
                        enabled = zoomScale < MAX_ZOOM - 0.01f,
                        modifier = Modifier.weight(1f).testTag("dots_zoom_in")
                    ) { Text("+") }
                }
            },
            confirmButton = {
                TextButton(onClick = { showZoomDialog = false }) { Text(tr("Close")) }
            }
        )
    }

    val currentSettingsSection = settingsSection
    if (currentSettingsSection != null) {
        AlertDialog(
            onDismissRequest = { settingsSection = null },
            title = { Text(tr(currentSettingsSection)) },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    when (currentSettingsSection) {
                        "Theme Setting" -> {
                            Text(tr("Apne hisaab se theme chuno. Pasand yaad rahegi."))
                            listOf(
                                "dark" to "Dark — raat / kam roshni",
                                "light" to "Light — din / kagaz jaisa",
                                "eye" to "Eye Comfort — aankh ke liye naram",
                                "system" to "System — phone ke hisaab se"
                            ).forEach { (mode, label) ->
                                OutlinedButton(
                                    onClick = { onThemeChange(mode) },
                                    modifier = Modifier.fillMaxWidth().testTag("theme_option_" + mode)
                                ) {
                                    Text((if (themeMode == mode) "✓ " else "") + tr(label))
                                }
                            }
                        }
                        "Specification" -> {
                            Text(tr("App: DhiTekhne"))
                            Text(tr("Version: ") + com.example.BuildConfig.VERSION_NAME + tr(" (") + com.example.BuildConfig.VERSION_CODE + tr(")"))
                            Text(tr("Device: ") + android.os.Build.MANUFACTURER + tr(" ") + android.os.Build.MODEL)
                            Text(tr("Android: ") + android.os.Build.VERSION.RELEASE + tr(" (API ") + android.os.Build.VERSION.SDK_INT + tr(")"))
                            Text(tr("DhiTekhne Android App"))
                            Text(tr("Sections: Learn, Practice, Career, Refreshment, Plans, AI Helper, News, Hackathon, Help & Feedback"))
                            Text(tr("Coding challenges: ") + (CareerAndWellnessCatalog.leetCodeAndHackerRankProblems.size + NotebookAndChallengeCatalog.challenges.size))
                            Text(tr("GATE questions: ") + CareerAndWellnessCatalog.gateQuestions.size)
                        }
                        "App History" -> {
                            Text(tr("Your learning progress on this account:"))
                            Text(tr("Modules completed: ") + (profile?.completedTopicIds?.size ?: 0) + tr("/") + CurriculumCatalog.topics.size)
                            Text(tr("Problems solved: ") + (profile?.solvedChallengeIds?.size ?: 0))
                            Text(tr("Quiz attempts: ") + ((quizAttemptsState as? UiState.Success)?.data?.size ?: 0))
                            Text(tr("XP: ") + (profile?.xp ?: 0))
                            Text(
                                tr("AI sawal ka text history me nahi rakha jata."),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            OutlinedButton(
                                onClick = { settingsSection = null; showProgressReport = true },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text(tr("Progress Report kholo")) }
                        }
                        "Modification" -> {
                            Text(tr("Version 1.9.5 me kya badla:"))
                            Text(tr("• App ka naya naam DhiTekhne — Sanskrit Dhi (buddhi) + Greek Techne (kala aur kaushal)"))
                            Text(tr("• Hindi Marg (raasta), Japanese Kaizen (roz sudhaar), French Lumière (roshni) — naam ki poori kahani"))
                            Text(tr("• Naya DT logo, wahi garam human-made rang; LIVE nishan"))
                            Text(tr("• Email se login, password reset aur email verification joda gaya"))
                            Text(tr("• Suraksha aur sachche daave: premium sirf account entitlement se, App Check abhi enforced nahi"))
                            Text(tr("• Poora anuvaad: English chuno to poora English, भाषा chuno to poori Hindi, Hinglish professional"))
                            Text(tr("• Wanda Hinglish / Hindi / English, asal jawab, baar-baar bahaana nahi"))
                            Text(tr("• Three-dots Settings menu profile se alag"))
                        }
                        "Logo" -> {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                DtLogoMark(size = 56.dp)
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(tr("DhiTekhne"), style = MaterialTheme.typography.titleLarge)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        LiveBadge()
                                    }
                                    Text(tr("Buddhi aur kaushal se apna raasta — roz sudhaar, roshni ki taraf"))
                                    Text(tr("Kaizen: Aaj ka lakshya, roz thoda sudhaar. Lumière: logo ka roshni bindu aur Wanda ki madad."))
                                    Text(tr("Legend Organizational Unit"))
                                    Text(tr("Developed and Designed by Krishraj Shukla"))
                                }
                            }
                        }
                        "General" -> {
                            Text(tr("Language / भाषा"))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf("english" to "English", "hinglish" to "Hinglish", "hindi" to "भाषा").forEach { (code, label) ->
                                    OutlinedButton(
                                        onClick = { onLangChange(code) },
                                        modifier = Modifier.testTag("lang_option_" + code)
                                    ) {
                                        Text((if (L10n.lang == code) "✓ " else "") + label)
                                    }
                                }
                            }
                            Text(tr("Bhasha poore app par laagu hoti hai aur yaad rehti hai."))
                            Text(tr("Current zoom: ") + zoomPercent + tr("%"))
                            OutlinedButton(onClick = onResetZoom, modifier = Modifier.fillMaxWidth()) {
                                Text(tr("Reset zoom to 100%"))
                            }
                            OutlinedButton(
                                onClick = { settingsSection = null; showHelpDialog = true },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text(tr("Help & Feedback")) }
                        }
                        else -> {
                            Text(tr("Theme, zoom aur madad — sab yahin se."))
                            OutlinedButton(
                                onClick = { settingsSection = "Theme Setting" },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text(tr("Theme Setting")) }
                            OutlinedButton(onClick = onResetZoom, modifier = Modifier.fillMaxWidth()) {
                                Text(tr("Reset zoom to 100% (currently ") + zoomPercent + tr("%)"))
                            }
                            OutlinedButton(
                                onClick = { settingsSection = null; showHelpDialog = true },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text(tr("Help & Feedback")) }
                            OutlinedButton(
                                onClick = { settingsSection = null; showDeleteDataDialog = true },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text(tr("Delete My Data")) }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { settingsSection = null }) { Text(tr("Close")) }
            }
        )
    }

    if (showProfileDialog) {
        val totalProblems = NotebookAndChallengeCatalog.challenges.size +
            CareerAndWellnessCatalog.leetCodeAndHackerRankProblems.size
        AlertDialog(
            onDismissRequest = { showProfileDialog = false },
            title = { Text(tr("Account & Display")) },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Telegram jaisa gol avatar: apni photo lagao, badlo ya hatao.
                    // Photo chhoti (256px) karke khud ke account profile me rehti
                    // hai, isliye web par lagayi photo app me bhi dikhti hai.
                    val photoPrefs = androidx.compose.runtime.remember {
                        context.getSharedPreferences("df_profile", android.content.Context.MODE_PRIVATE)
                    }
                    var photoData by rememberSaveable {
                        mutableStateOf(profile?.photoData?.takeIf { it.isNotBlank() }
                            ?: photoPrefs.getString("photoData", "") ?: "")
                    }
                    LaunchedEffect(profile?.photoData) {
                        val remote = profile?.photoData.orEmpty()
                        if (remote.isNotBlank() && remote != photoData) {
                            photoData = remote
                            photoPrefs.edit().putString("photoData", remote).apply()
                        }
                    }
                    fun savePhoto(dataUrl: String) {
                        photoData = dataUrl
                        photoPrefs.edit().putString("photoData", dataUrl).apply()
                        dhiTekhneFirestore(context).collection("users").document(currentUserId)
                            .update(mapOf("photoData" to dataUrl,
                                "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()))
                    }
                    val photoPicker = rememberLauncherForActivityResult(
                        ActivityResultContracts.GetContent()
                    ) { uri ->
                        if (uri != null) {
                            try {
                                val input = context.contentResolver.openInputStream(uri)
                                val original = android.graphics.BitmapFactory.decodeStream(input)
                                input?.close()
                                if (original != null) {
                                    val side = minOf(original.width, original.height)
                                    val cropped = android.graphics.Bitmap.createBitmap(
                                        original, (original.width - side) / 2, (original.height - side) / 2, side, side
                                    )
                                    val small = android.graphics.Bitmap.createScaledBitmap(cropped, 256, 256, true)
                                    val out = java.io.ByteArrayOutputStream()
                                    small.compress(android.graphics.Bitmap.CompressFormat.JPEG, 82, out)
                                    val encoded = android.util.Base64.encodeToString(out.toByteArray(), android.util.Base64.NO_WRAP)
                                    savePhoto("data:image/jpeg;base64," + encoded)
                                    Toast.makeText(context, tr("Photo lag gayi — avatar ab tumhari photo dikhayega."), Toast.LENGTH_LONG).show()
                                }
                            } catch (e: Exception) {
                                Toast.makeText(context, tr("Photo nahi lagi. Doosri photo chun kar koshish karo."), Toast.LENGTH_LONG).show()
                            }
                        }
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
                        val photoBitmap = androidx.compose.runtime.remember(photoData) {
                            try {
                                if (photoData.startsWith("data:image")) {
                                    val bytes = android.util.Base64.decode(photoData.substringAfter(","), android.util.Base64.DEFAULT)
                                    android.graphics.BitmapFactory.decodeByteArray(bytes, 0, bytes.size)
                                } else null
                            } catch (e: Exception) { null }
                        }
                        if (photoBitmap != null) {
                            Image(
                                bitmap = photoBitmap.asImageBitmap(),
                                contentDescription = tr("Meri profile photo"),
                                contentScale = androidx.compose.ui.layout.ContentScale.Crop,
                                modifier = Modifier.size(84.dp).clip(androidx.compose.foundation.shape.CircleShape)
                                    .testTag("profile_photo_avatar")
                            )
                        } else {
                            Box(
                                modifier = Modifier.size(84.dp).clip(androidx.compose.foundation.shape.CircleShape)
                                    .background(MaterialTheme.colorScheme.primaryContainer)
                                    .testTag("profile_photo_avatar"),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = (profile?.displayName ?: userDisplayName).trim()
                                        .split(" ").mapNotNull { it.firstOrNull() }.take(2)
                                        .joinToString("").uppercase().ifBlank { "DT" },
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Button(onClick = { photoPicker.launch("image/*") }, modifier = Modifier.testTag("profile_photo_change")) {
                                Text(tr(if (photoData.isBlank()) "Apni photo lagao" else "Photo badlo"))
                            }
                            if (photoData.isNotBlank()) {
                                OutlinedButton(onClick = { savePhoto("") }, modifier = Modifier.testTag("profile_photo_remove")) {
                                    Text(tr("Photo hatao"))
                                }
                            }
                        }
                    }
                    Text(
                        tr("Photo sirf tumhare account me rehti hai aur web-app dono par dikhti hai. Share karne par photo nahi jati."),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        // User ka naam asal roop me — dictionary-translate mat karo.
                        text = profile?.displayName ?: userDisplayName,
                        style = MaterialTheme.typography.titleMedium
                    )
                    if (userEmail.isNotBlank()) {
                        Text(
                            text = userEmail,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = "XP: ${profile?.xp ?: 0}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    AnimatedProgressBar(
                        progress = run {
                            val done = (profile?.completedTopicIds?.size ?: 0) +
                                (profile?.solvedChallengeIds?.size ?: 0)
                            val total = CurriculumCatalog.topics.size + totalProblems
                            if (total > 0) done.toFloat() / total.toFloat() else 0f
                        }
                    )
                    Text(
                        text = trf("Modules: %1\$s/%2\$s • Problems Solved: %3\$s/%4\$s", profile?.completedTopicIds?.size ?: 0, CurriculumCatalog.topics.size, profile?.solvedChallengeIds?.size ?: 0, totalProblems),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    // Settings sab yahin: bhasha, zoom, theme aur baaki section
                    Text(tr("Settings"), style = MaterialTheme.typography.titleSmall)
                    Text(tr("🌐 Language / भाषा"), style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("english" to "English", "hinglish" to "Hinglish", "hindi" to "भाषा").forEach { (code, label) ->
                            OutlinedButton(
                                onClick = { onLangChange(code) },
                                modifier = Modifier.testTag("profile_lang_" + code)
                            ) {
                                Text((if (L10n.lang == code) "✓ " else "") + label)
                            }
                        }
                    }
                    Text(trf("Zoom %1\$s%%", zoomPercent), style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = onZoomOut,
                            enabled = zoomScale > MIN_ZOOM + 0.01f,
                            modifier = Modifier.weight(1f).testTag("profile_zoom_out")
                        ) { Text("−") }
                        OutlinedButton(
                            onClick = onResetZoom,
                            modifier = Modifier.weight(1f).testTag("profile_zoom_reset")
                        ) { Text(tr("Reset zoom to 100%")) }
                        OutlinedButton(
                            onClick = onZoomIn,
                            enabled = zoomScale < MAX_ZOOM - 0.01f,
                            modifier = Modifier.weight(1f).testTag("profile_zoom_in")
                        ) { Text("+") }
                    }
                    Text(tr("Theme Setting"), style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("dark" to "Dark", "light" to "Light", "eye" to "Eye Comfort", "system" to "System").forEach { (mode, label) ->
                            OutlinedButton(
                                onClick = { onThemeChange(mode) },
                                modifier = Modifier.testTag("profile_theme_" + mode)
                            ) {
                                Text((if (themeMode == mode) "✓ " else "") + tr(label))
                            }
                        }
                    }
                    listOf(
                        "Settings", "General", "App History", "Specification",
                        "Modification", "Logo", "Theme Setting"
                    ).forEach { item ->
                        OutlinedButton(
                            onClick = {
                                showProfileDialog = false
                                settingsSection = item
                            },
                            modifier = Modifier.fillMaxWidth()
                                .testTag("profile_settings_" + item.lowercase().replace(" ", "_"))
                        ) { Text(tr(item)) }
                    }
                    Text(tr("Active login devices"), style = MaterialTheme.typography.titleSmall)
                    Text(
                        tr("Jis device par ye account login hai, wo yahan device naam ke saath dikhta hai. Sirf tumhe dikhta hai."),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    var devicesText by rememberSaveable { mutableStateOf("Device list load ho rahi hai…") }
                    androidx.compose.runtime.LaunchedEffect(Unit) {
                        devicesText = runCatching {
                            val androidId = android.provider.Settings.Secure.getString(
                                context.contentResolver, android.provider.Settings.Secure.ANDROID_ID
                            ).orEmpty()
                            val myDeviceId = java.security.MessageDigest.getInstance("SHA-256")
                                .digest(androidId.toByteArray())
                                .joinToString("") { "%02x".format(it) }.take(32)
                            val docs = dhiTekhneFirestore(context)
                                .collection("users").document(currentUserId)
                                .collection("devices")
                                .orderBy("lastSeenAt", com.google.firebase.firestore.Query.Direction.DESCENDING)
                                .limit(20).get().await().documents
                            if (docs.isEmpty()) "Abhi koi device record nahi hai."
                            else {
                                val fmt = java.text.SimpleDateFormat("dd MMM, hh:mm a", java.util.Locale.ENGLISH)
                                docs.joinToString("\n") { d ->
                                    val seen = d.getTimestamp("lastSeenAt")?.toDate()
                                    "📱 " + d.getString("deviceName").orEmpty() +
                                        " · " + d.getString("platform").orEmpty() +
                                        (if (d.id == myDeviceId) " · Ye device" else "") +
                                        (if (seen != null) " · Last seen: " + fmt.format(seen) else "")
                                }
                            }
                        }.getOrElse { "Device list abhi nahi khuli — nayi Firestore rules publish hone ke baad dikhegi." }
                    }
                    Text(devicesText, style = MaterialTheme.typography.bodySmall)
                    // Professional profile card (Naukri/LinkedIn jaisa) — user bhare, wahi share ho
                    val profContext = androidx.compose.ui.platform.LocalContext.current
                    val profPrefs = androidx.compose.runtime.remember {
                        profContext.getSharedPreferences("df_profile", android.content.Context.MODE_PRIVATE)
                    }
                    var profHeadline by rememberSaveable { mutableStateOf(profPrefs.getString("headline", "Data Science Student") ?: "Data Science Student") }
                    var profSkills by rememberSaveable { mutableStateOf(profPrefs.getString("skills", "") ?: "") }
                    var profGoal by rememberSaveable { mutableStateOf(profPrefs.getString("goal", "") ?: "") }
                    var profProject by rememberSaveable { mutableStateOf(profPrefs.getString("project", "") ?: "") }
                    Text(tr("Mera Profile Card"), style = MaterialTheme.typography.titleSmall)
                    Text(
                        tr("Share your profile for the certificate. After upgrading to Premium or Pro, the certificate will carry this name and your verified progress. It certifies self-progress; it is not a degree."),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = profHeadline,
                        onValueChange = { profHeadline = it; profPrefs.edit().putString("headline", it).apply() },
                        label = { Text(tr("Headline — jaise Data Science Student")) },
                        modifier = Modifier.fillMaxWidth(), singleLine = true
                    )
                    OutlinedTextField(
                        value = profSkills,
                        onValueChange = { profSkills = it; profPrefs.edit().putString("skills", it).apply() },
                        label = { Text(tr("Skills — Python, SQL, DSA")) },
                        modifier = Modifier.fillMaxWidth(), singleLine = true
                    )
                    OutlinedTextField(
                        value = profProject,
                        onValueChange = { profProject = it; profPrefs.edit().putString("project", it).apply() },
                        label = { Text(tr("Sabse achha project")) },
                        modifier = Modifier.fillMaxWidth(), singleLine = true
                    )
                    OutlinedTextField(
                        value = profGoal,
                        onValueChange = { profGoal = it; profPrefs.edit().putString("goal", it).apply() },
                        label = { Text(tr("Career lakshya")) },
                        modifier = Modifier.fillMaxWidth(), singleLine = true
                    )
                    OutlinedButton(
                        onClick = {
                            val shareText = buildString {
                                appendLine(profile?.displayName ?: userDisplayName)
                                appendLine(profHeadline)
                                appendLine(trf("XP: %1\$s · Modules: %2\$s/%3\$s · Problems Solved: %4\$s/%5\$s", profile?.xp ?: 0, profile?.completedTopicIds?.size ?: 0, CurriculumCatalog.topics.size, profile?.solvedChallengeIds?.size ?: 0, totalProblems))
                                if (profSkills.isNotBlank()) appendLine(trf("Skills: %1\$s", profSkills))
                                if (profProject.isNotBlank()) appendLine(trf("Project: %1\$s", profProject))
                                if (profGoal.isNotBlank()) appendLine(trf("Lakshya: %1\$s", profGoal))
                                appendLine(tr("Certificate ke liye ye profile share kiya hai — naam/progress certificate par aayega (Premium/Pro Plans)."))
                                append(tr("DhiTekhne par seekh raha hu — From Learning to Engineering"))
                            }
                            val sendIntent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(android.content.Intent.EXTRA_TEXT, shareText)
                            }
                            runCatching {
                                profContext.startActivity(
                                    android.content.Intent.createChooser(sendIntent, tr("Share profile"))
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth().testTag("share_profile_button")
                    ) { Text(tr("Share profile")) }
                    // Meri bheji khabar — Verified / Unverified nishan ke saath, sirf khud ko
                    var myNewsText by rememberSaveable { mutableStateOf("Meri bheji khabar load ho rahi hai…") }
                    androidx.compose.runtime.LaunchedEffect(Unit) {
                        val uid = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.uid
                        myNewsText = if (uid == null) {
                            "News you submit will appear here with a Verified or Under Review status after sign-in."
                        } else {
                            runCatching {
                                val docs = dhiTekhneFirestore(profContext)
                                    .collection("news_submissions")
                                    .whereEqualTo("userId", uid).limit(20).get().await().documents
                                if (docs.isEmpty()) "Tumne abhi koi khabar nahi bheji. News section se bhejo."
                                else docs.joinToString("\n") { d ->
                                    val badge = when (d.getString("status")) {
                                        "approved" -> "✅ Verified — site par gayi"
                                        "rejected" -> "❌ Asweekar — " + (d.getString("reviewNote") ?: "source pakka nahi laga")
                                        else -> "⏳ Unverified — jaanch me hai"
                                    }
                                    badge + "\n" + d.getString("headline").orEmpty()
                                }
                            }.getOrElse { "Bheji khabar nahi khuli — internet ya rules publish jaancho." }
                        }
                    }
                    Text(tr("Meri bheji khabar"), style = MaterialTheme.typography.titleSmall)
                    // Bheji khabar ka asal text — dictionary-translate mat karo.
                    Text(myNewsText, style = MaterialTheme.typography.bodySmall)
                    var historyText by rememberSaveable { mutableStateOf("History load ho rahi hai…") }
                    androidx.compose.runtime.LaunchedEffect(Unit) {
                        val uid = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.uid
                        historyText = if (uid == null) {
                            "Your activity history will appear here after sign-in."
                        } else {
                            runCatching {
                                val db = dhiTekhneFirestore(profContext)
                                val lines = mutableListOf<Pair<Long, String>>()
                                db.collection("user_activities").whereEqualTo("userId", uid).limit(30).get().await()
                                    .documents.forEach { d ->
                                        val t = d.getTimestamp("createdAt")?.toDate()?.time ?: 0L
                                        lines.add(t to "Section gaya: " + d.getString("section").orEmpty())
                                    }
                                db.collection("users").document(uid).collection("quiz_attempts").limit(20).get().await()
                                    .documents.forEach { d ->
                                        val t = d.getTimestamp("createdAt")?.toDate()?.time ?: 0L
                                        lines.add(t to "Quiz diya: " + d.getString("topicTitle").orEmpty() +
                                            " (" + (d.getLong("correctCount") ?: 0) + "/" + (d.getLong("totalQuestions") ?: 0) + ")")
                                    }
                                db.collection("news_submissions").whereEqualTo("userId", uid).limit(20).get().await()
                                    .documents.forEach { d ->
                                        val t = d.getTimestamp("createdAt")?.toDate()?.time ?: 0L
                                        lines.add(t to "Khabar bheji: " + d.getString("headline").orEmpty() +
                                            " (" + d.getString("status").orEmpty() + ")")
                                    }
                                val fmt = java.text.SimpleDateFormat("dd MMM, hh:mm a", java.util.Locale.ENGLISH)
                                if (lines.isEmpty()) "Abhi koi activity save nahi hai. Kuch seekho, quiz do, history yahi banegi."
                                else lines.sortedByDescending { it.first }.take(30)
                                    .joinToString("\n") { (t, text) ->
                                        (if (t > 0) fmt.format(java.util.Date(t)) + " — " else "") + text
                                    }
                            }.getOrElse { "History nahi khuli — internet ya rules publish jaancho." }
                        }
                    }
                    Text(tr("Meri History"), style = MaterialTheme.typography.titleSmall)
                    Text(
                        tr("Jo tumne app me kiya, samay ke saath. AI sawal ka text history me nahi rakha jata."),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(historyText, style = MaterialTheme.typography.bodySmall)
                    Text(
                        tr("Email, password and AI questions are never included in a share. Nothing is shared without your action."),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = onToggleTheme,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(
                                imageVector = if (isDarkTheme) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(tr(if (isDarkTheme) "Light / Eye Comfort" else "Dark / Eye Comfort"))
                        }
                        OutlinedButton(
                            onClick = onResetZoom,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(trf("Zoom %1\$s%%", zoomPercent))
                        }
                    }
                    // STRICT OWNER VISIBILITY: Only shown when signed in with verified krishrajshukla@gmail.com
                    if (isOwnerAccount) {
                        OutlinedButton(
                            onClick = {
                                isOwnerMode = !isOwnerMode
                                showProfileDialog = false
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Icon(Icons.Outlined.AdminPanelSettings, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(tr(if (effectiveOwnerMode) "Switch to User Mode" else "Open Owner Mode"))
                        }
                    }
                    Button(
                        onClick = {
                            showProfileDialog = false
                            showProgressReport = true
                        },
                        modifier = Modifier.fillMaxWidth().testTag("open_progress_report_button")
                    ) {
                        Text(tr("⭐ Meri Progress Report"))
                    }
                    OutlinedButton(
                        onClick = { showProfileDialog = false; showHackathonDemo = true },
                        modifier = Modifier.fillMaxWidth().testTag("hackathon_demo_button")
                    ) {
                        Text(tr("Hackathon Demo (2 min, offline)"))
                    }
                    OutlinedButton(
                        onClick = { showProfileDialog = false; currentTab = MainTab.PLANS },
                        modifier = Modifier.fillMaxWidth().testTag("open_plans_button")
                    ) {
                        Text(tr("Plans aur Certificate dekho"))
                    }
                    OutlinedButton(
                        onClick = { showProfileDialog = false; showHelpDialog = true },
                        modifier = Modifier.fillMaxWidth().testTag("help_feedback_button")
                    ) {
                        Text(tr("Help & Feedback"))
                    }
                    OutlinedButton(
                        onClick = {
                            showProfileDialog = false
                            showDeleteDataDialog = true
                        },
                        modifier = Modifier.fillMaxWidth().testTag("delete_my_data_button")
                    ) {
                        Text(tr("Delete My Data"))
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        showProfileDialog = false
                        signOutUser(credentialManager = credentialManager, scope = scope)
                    },
                    modifier = Modifier.testTag("sign_out_button")
                ) {
                    Icon(Icons.AutoMirrored.Outlined.Logout, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(tr("Sign Out"))
                }
            },
            dismissButton = {
                TextButton(onClick = { showProfileDialog = false }) {
                    Text(tr("Close"))
                }
            }
        )
    }

    if (showHelpDialog) {
        val helpContext = androidx.compose.ui.platform.LocalContext.current
        AlertDialog(
            onDismissRequest = { showHelpDialog = false },
            title = { Text(tr("Help & Feedback")) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(tr("Found an issue or have a suggestion? Email our support team and we will review it. No GitHub account is needed."))
                    Text(tr("Contact Us: live79584@gmail.com"), style = MaterialTheme.typography.bodyMedium)
                    Text(
                        tr("Aam sawaal: Premium Plans section se UPI ke baad activate hota hai, core learning free hai. Wanda internet ho to online chat karti hai, na ho to offline gyaan se jawab deti hai."),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        runCatching {
                            helpContext.startActivity(
                                android.content.Intent(
                                    android.content.Intent.ACTION_SENDTO,
                                    android.net.Uri.parse("mailto:live79584@gmail.com?subject=DhiTekhne%20Feedback")
                                )
                            )
                        }
                    },
                    modifier = Modifier.testTag("help_email_button")
                ) { Text(tr("Email bhejo")) }
            },
            dismissButton = {
                TextButton(onClick = { showHelpDialog = false }) { Text(tr("Close")) }
            }
        )
    }

    if (showDeleteDataDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDataDialog = false },
            title = { Text(tr("Delete my data?")) },
            text = {
                Text(
                    tr("This permanently deletes your profile, XP, quiz attempts, roadmap, ") +
                        tr("interview reports and activity logs, then signs you out. ") +
                        tr("Public research posts you published will remain; see PRIVACY.md. ") +
                        tr("This cannot be undone.")
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showDeleteDataDialog = false
                        viewModel.deleteMyData { success ->
                            if (success) signOutUser(credentialManager = credentialManager, scope = scope)
                        }
                    },
                    modifier = Modifier.testTag("confirm_delete_my_data_button")
                ) { Text(tr("Delete permanently")) }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDataDialog = false }) { Text(tr("Cancel")) }
            }
        )
    }
}


@Composable
private fun SectionNavRow(currentTab: MainTab, onSelect: (MainTab) -> Unit) {
    // 8 section ek line me; Help & Feedback is patti se hataya kyunki wo
    // three-dot list me hai hi. Phone par patti left se slide hoti hai —
    // beech me rakhne se pehle section screen se bahar kat jaate the.
    // Help section khud three-dot/Plans se khulta hai.
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        MainTab.entries.filter { it != MainTab.HELP }.forEach { tab ->
            val selected = currentTab == tab
            // Video jaisi rang-birangi tile: har section ka apna rang,
            // chuna hua bhara hua, baaki halke rang par.
            val tileColor = when (tab) {
                MainTab.LEARN -> androidx.compose.ui.graphics.Color(0xFF0B4FD6)
                MainTab.PRACTICE -> androidx.compose.ui.graphics.Color(0xFF0284C7)
                MainTab.CAREER -> androidx.compose.ui.graphics.Color(0xFF0E3A8A)
                MainTab.WELLNESS -> androidx.compose.ui.graphics.Color(0xFFF97316)
                MainTab.PLANS -> androidx.compose.ui.graphics.Color(0xFF0891B2)
                MainTab.AI_HELPER -> androidx.compose.ui.graphics.Color(0xFF6D4BD8)
                MainTab.NEWS -> androidx.compose.ui.graphics.Color(0xFF2563EB)
                MainTab.HACKATHON -> androidx.compose.ui.graphics.Color(0xFFEA580C)
                MainTab.HELP -> androidx.compose.ui.graphics.Color(0xFF0B4FD6)
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        if (selected) tileColor
                        else tileColor.copy(alpha = 0.13f)
                    )
                    .selectable(selected = selected, role = Role.Tab) { onSelect(tab) }
                    .padding(horizontal = 14.dp, vertical = 11.dp)
                    .testTag("nav_tab_${tab.route}"),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                        contentDescription = tr(tab.label),
                        modifier = Modifier.size(17.dp),
                        tint = if (selected) androidx.compose.ui.graphics.Color.White
                            else tileColor
                    )
                    Text(
                        text = tr(tab.label),
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                        ),
                        color = if (selected) androidx.compose.ui.graphics.Color.White
                            else MaterialTheme.colorScheme.onSurface,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun PlansSection(
    onOpenProfile: () -> Unit,
    onOpenHelp: () -> Unit,
    userEmail: String = "",
    entitlement: com.example.data.firebase.PremiumEntitlement? = null,
    onSubmitPremium: (String, String, String) -> Unit = { _, _, _ -> },
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var payPlan by rememberSaveable { mutableStateOf("Premium ₹199") }
    var payEmail by rememberSaveable(userEmail) { mutableStateOf(userEmail) }
    var payTxn by rememberSaveable { mutableStateOf("") }
    // Demo-video coupon: bhugtan se pehle apply karo, keemat sach me kam
    // hoti hai (Premium ₹149, Pro ₹399). Galat code par keemat nahi badalti.
    var couponInput by rememberSaveable { mutableStateOf("") }
    var couponApplied by rememberSaveable { mutableStateOf(false) }
    var couponMessage by rememberSaveable { mutableStateOf("") }
    val premiumAmount = if (couponApplied) 149 else 199
    val proAmount = if (couponApplied) 399 else 499
    // Apna payment interface: coupon ke baad plan + tareeka chuno.
    // UPI asal hai; Card/Netbanking Razorpay DEMO hai — asal paisa nahi
    // lagega, card jaankari yahan kabhi nahi li jati, demo se Premium
    // sakriya nahi hota.
    var checkoutPlan by rememberSaveable { mutableStateOf("Premium") }
    var checkoutMethod by rememberSaveable { mutableStateOf("UPI") }
    // Payment page alag hai: Plans par click karne ke baad hi khulta hai,
    // coupon/QR sirf wahi dikhte hain. Band karne par QR bhi band.
    var showPaymentPage by rememberSaveable { mutableStateOf(false) }
    var showRazorpayDemo by rememberSaveable { mutableStateOf(false) }
    var demoMessage by rememberSaveable { mutableStateOf("") }
    // Apna gateway: QR baar-baar nahi dikhta. "Bhugtan karo" dabane par hi
    // chuni rakam ka QR 10 minute ke liye sakriya hota hai, phir khud band.
    var paySessionStartedAt by rememberSaveable { mutableLongStateOf(0L) }
    var paySessionPlan by rememberSaveable { mutableStateOf("") }
    var paySessionAmount by rememberSaveable { mutableIntStateOf(0) }
    var paySessionMessage by rememberSaveable { mutableStateOf("") }
    var payNowMs by remember { mutableLongStateOf(System.currentTimeMillis()) }
    val paySessionActive = com.example.data.firebase.PaymentGatewayPolicy
        .isSessionActive(paySessionStartedAt, payNowMs)
    LaunchedEffect(paySessionStartedAt) {
        while (paySessionStartedAt > 0L) {
            payNowMs = System.currentTimeMillis()
            if (!com.example.data.firebase.PaymentGatewayPolicy.isSessionActive(paySessionStartedAt, payNowMs)) {
                paySessionStartedAt = 0L
                paySessionMessage = "QR ka 10 minute poora ho gaya — QR band kar diya gaya hai. Naya QR chahiye to Bhugtan karo phir se dabao."
                break
            }
            kotlinx.coroutines.delay(500)
        }
    }
    fun stopPaySession(message: String = "") {
        if (paySessionStartedAt > 0L) paySessionMessage = message
        paySessionStartedAt = 0L
    }
    fun openUpi(amount: Int, planName: String) {
        payPlan = planName
        val uri = Uri.parse(com.example.data.firebase.PaymentGatewayPolicy.upiUri(amount, planName.substringBefore(" ")))
        try {
            context.startActivity(Intent(Intent.ACTION_VIEW, uri))
        } catch (e: Exception) {
            Toast.makeText(context, tr("No UPI app found. QR scan karo ya UPI ID copy karo."), Toast.LENGTH_LONG).show()
        }
    }
    Column(
        modifier = modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        if (!showPaymentPage) {
        Text(tr("Plans"), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(
            tr("Core learning hamesha free hai. Premium/Pro me planner, analytics, offline pack aur certificate jaise saboot wale tools milte hain."),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        if (entitlement != null && entitlement.plan.isNotBlank()) {
            val live = entitlement.isLive()
            val expiryText = if (entitlement.expiresAtMs > 0L) {
                java.text.SimpleDateFormat("dd MMM yyyy, hh:mm a", java.util.Locale.getDefault())
                    .format(java.util.Date(entitlement.expiresAtMs))
            } else ""
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        tr(when {
                            live && entitlement.status == "active" ->
                                "Your account: " + entitlement.plan + " is active" + if (expiryText.isNotBlank()) " until " + expiryText + "." else "."
                            live ->
                                "Your account: provisional " + entitlement.plan + " access is active" + if (expiryText.isNotBlank()) " until " + expiryText else "" +
                                    " while payment verification is completed. The full month will be activated on this account after verification — no code is needed."
                            entitlement.status == "rejected" ->
                                "Your account: the last payment could not be verified. Please check the transaction ID or contact Help & Feedback."
                            else ->
                                "Your account: " + entitlement.plan + " access has ended. You may renew from the plans below; core learning remains free."
                        }),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth().testTag("payment_entry"),
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(tr("Payment page alag hai"), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    tr("Plan chuno aur click karo — alag payment page khulega. Coupon, bhugtan ka tareeka aur QR sirf usi payment page par dikhenge; Plans page par QR nahi dikhta."),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Button(onClick = { checkoutPlan = "Premium"; checkoutMethod = "UPI"; showPaymentPage = true }, modifier = Modifier.fillMaxWidth().testTag("open_payment_page")) { Text(tr("Premium payment page kholo")) }
                OutlinedButton(onClick = { checkoutPlan = "Pro"; checkoutMethod = "UPI"; showPaymentPage = true }, modifier = Modifier.fillMaxWidth()) { Text(tr("Pro payment page kholo")) }
            }
        }
        listOf(
            Triple("Free ₹0", "Learn, Practice, Career, Refreshment, AI Helper, News, Hackathon aur Help — core learning free.", "Hamesha free"),
            Triple(if (couponApplied) "Premium ₹149/month" else "Premium ₹199/month", "Weekly planner, DSA analytics, offline pack and Progress Certificate.", "Share your profile for the certificate"),
            Triple(if (couponApplied) "Pro ₹399" else "Pro ₹499", "Premium sab kuch + Field Lab deep playbooks aur evaluation checklist.", "Gehri engineering soch ke liye")
        ).forEach { (title, body, note) ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(tr(title), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(tr(body), style = MaterialTheme.typography.bodyMedium)
                    Text(tr(note), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                    if (title.startsWith("Premium")) {
                        Button(onClick = { checkoutPlan = "Premium"; checkoutMethod = "UPI"; showPaymentPage = true }, modifier = Modifier.fillMaxWidth().testTag("open_payment_premium")) { Text(tr("Premium payment page kholo")) }
                    }
                    if (title.startsWith("Pro")) {
                        Button(onClick = { checkoutPlan = "Pro"; checkoutMethod = "UPI"; showPaymentPage = true }, modifier = Modifier.fillMaxWidth().testTag("open_payment_pro")) { Text(tr("Pro payment page kholo")) }
                    }
                }
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(tr("Certificate kaise milega?"), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    tr("1) Complete and share your profile. 2) Choose Premium or Pro, pay by UPI and submit the transaction ID: provisional access starts on your account immediately, and the full month is activated after payment verification. 3) The certificate carries your name and progress. It is a self-progress certificate, not a university or company degree."),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Button(onClick = onOpenProfile, modifier = Modifier.fillMaxWidth()) { Text(tr("Mera Profile kholo")) }
                OutlinedButton(onClick = onOpenHelp, modifier = Modifier.fillMaxWidth()) { Text(tr("Payment me madad chahiye? Help & Feedback")) }
            }
        }
        }
        if (showPaymentPage) {
        OutlinedButton(onClick = { stopPaySession(""); showPaymentPage = false }, modifier = Modifier.testTag("payment_back")) { Text(tr("Plans par wapas")) }
        Text(tr("Payment page"), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(
            tr("Ye alag payment page hai. Coupon yahi lagega aur QR sirf yahi dikhega — Bhugtan karo dabane par 10 minute ke liye."),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(tr("Coupon code hai? Bhugtan se pehle yahan lagao"), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    tr("Demo video wala coupon lagane par Premium ₹199 ki jagah ₹149 aur Pro ₹499 ki jagah ₹399 lagega — UPI button me kam rakam bhari milegi. Galat code par keemat nahi badlegi."),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedTextField(
                    value = couponInput,
                    onValueChange = { couponInput = it.uppercase() },
                    label = { Text(tr("Coupon code")) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !couponApplied
                )
                if (!couponApplied) {
                    Button(onClick = {
                        if (com.example.data.firebase.PremiumPolicy.isValidCoupon(couponInput)) {
                            couponApplied = true
                            stopPaySession("Coupon badal gaya — purana QR band kar diya gaya hai. Bhugtan karo dabane par nayi rakam ka QR aayega.")
                            couponMessage = "Coupon lag gaya — Premium ab ₹149, Pro ab ₹399. UPI button se kam rakam hi bhejo."
                        } else {
                            couponMessage = "Ye coupon code sahi nahi laga — keemat wahi hai. Code jaanch kar phir koshish karo."
                        }
                    }, modifier = Modifier.fillMaxWidth()) { Text(tr("Coupon lagao")) }
                } else {
                    OutlinedButton(onClick = {
                        couponApplied = false
                        stopPaySession("Coupon badal gaya — purana QR band kar diya gaya hai. Bhugtan karo dabane par nayi rakam ka QR aayega.")
                        couponInput = ""
                        couponMessage = "Coupon hat gaya — keemat Premium ₹199, Pro ₹499 hai."
                    }, modifier = Modifier.fillMaxWidth()) { Text(tr("Coupon hatao")) }
                }
                if (couponMessage.isNotBlank()) {
                    Text(tr(couponMessage), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                }
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(tr("Apna payment interface — coupon ke baad yahan se bhugtan chuno"), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    tr("UPI asal hai. Card aur Netbanking abhi Razorpay DEMO hai — asal paisa nahi lagega, card ki jaankari yahan kabhi mat likho, aur demo se Premium sakriya nahi hoga."),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(tr("Plan chuno"), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Premium", "Pro").forEach { plan ->
                        if (checkoutPlan == plan) {
                            Button(onClick = { if (checkoutPlan != plan) stopPaySession("Plan badal gaya — purana QR band kar diya gaya hai."); checkoutPlan = plan }, modifier = Modifier.weight(1f)) { Text(tr(plan)) }
                        } else {
                            OutlinedButton(onClick = { if (checkoutPlan != plan) stopPaySession("Plan badal gaya — purana QR band kar diya gaya hai."); checkoutPlan = plan }, modifier = Modifier.weight(1f)) { Text(tr(plan)) }
                        }
                    }
                }
                Text(tr("Bhugtan ka tareeka"), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                listOf("UPI (asal)" to "UPI", "Card — Razorpay DEMO" to "CARD", "Netbanking — Razorpay DEMO" to "NETBANKING").forEach { (label, value) ->
                    if (checkoutMethod == value) {
                        Button(onClick = { if (checkoutMethod != value) stopPaySession("Bhugtan ka tareeka badal gaya — purana QR band kar diya gaya hai."); checkoutMethod = value }, modifier = Modifier.fillMaxWidth()) { Text(tr(label)) }
                    } else {
                        OutlinedButton(onClick = { if (checkoutMethod != value) stopPaySession("Bhugtan ka tareeka badal gaya — purana QR band kar diya gaya hai."); checkoutMethod = value }, modifier = Modifier.fillMaxWidth()) { Text(tr(label)) }
                    }
                }
                val listPrice = if (checkoutPlan == "Pro") 499 else 199
                val discount = if (couponApplied) (if (checkoutPlan == "Pro") 100 else 50) else 0
                val total = listPrice - discount
                Text(
                    tr(checkoutPlan + ": keemat ₹" + listPrice + " − chhoot ₹" + discount + " = kul ₹" + total),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    tr("QR yahan hamesha nahi dikhta. Bhugtan karo dabane par hi chuni rakam ka QR 10 minute ke liye sakriya hoga."),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Button(onClick = {
                    if (checkoutMethod == "UPI") {
                        paySessionPlan = checkoutPlan
                        paySessionAmount = total
                        payPlan = checkoutPlan + " ₹" + total
                        paySessionMessage = ""
                        payNowMs = System.currentTimeMillis()
                        paySessionStartedAt = payNowMs
                    } else {
                        stopPaySession()
                        showRazorpayDemo = true
                        demoMessage = ""
                    }
                }, modifier = Modifier.fillMaxWidth().testTag("pay_now_button")) { Text(tr("Bhugtan karo")) }
                if (paySessionMessage.isNotBlank() && !paySessionActive) {
                    Text(tr(paySessionMessage), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                }
                if (paySessionActive) {
                    val qrBitmap = remember(paySessionStartedAt, paySessionAmount, paySessionPlan) {
                        try {
                            val matrix = com.google.zxing.qrcode.QRCodeWriter().encode(
                                com.example.data.firebase.PaymentGatewayPolicy.upiUri(paySessionAmount, paySessionPlan),
                                com.google.zxing.BarcodeFormat.QR_CODE, 720, 720
                            )
                            val bmp = android.graphics.Bitmap.createBitmap(720, 720, android.graphics.Bitmap.Config.ARGB_8888)
                            for (x in 0 until 720) for (y in 0 until 720) {
                                bmp.setPixel(x, y, if (matrix[x, y]) android.graphics.Color.BLACK else android.graphics.Color.WHITE)
                            }
                            bmp
                        } catch (e: Exception) { null }
                    }
                    Surface(
                        modifier = Modifier.fillMaxWidth().testTag("pay_qr_session"),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                tr(paySessionPlan + " — ₹" + paySessionAmount + " ka QR sakriya hai"),
                                style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold
                            )
                            Text(
                                tr("Bacha samay: " + com.example.data.firebase.PaymentGatewayPolicy.countdownText(paySessionStartedAt, payNowMs)),
                                style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Black,
                                modifier = Modifier.testTag("pay_qr_countdown")
                            )
                            Text(
                                tr("Chuni rakam QR me band hai — khud rakam mat likho. Bhugtan se pehle naam jaancho: KRISHRAJ SHUKLA."),
                                style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center
                            )
                            if (qrBitmap != null) {
                                Image(bitmap = qrBitmap.asImageBitmap(), contentDescription = tr("UPI QR code"), modifier = Modifier.size(260.dp))
                            }
                            Button(onClick = { openUpi(paySessionAmount, paySessionPlan + " ₹" + paySessionAmount) }, modifier = Modifier.fillMaxWidth()) {
                                Text(tr("UPI app me ₹" + paySessionAmount + " bhugtan karo"))
                            }
                            OutlinedButton(onClick = {
                                val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                cm.setPrimaryClip(ClipData.newPlainText("DhiTekhne UPI", com.example.data.firebase.PaymentGatewayPolicy.UPI_ID))
                                Toast.makeText(context, tr("UPI ID copied. Please verify the payee name: KRISHRAJ SHUKLA."), Toast.LENGTH_LONG).show()
                            }, modifier = Modifier.fillMaxWidth()) { Text(tr("Copy UPI ID")) }
                            OutlinedButton(onClick = { stopPaySession("QR band kar diya gaya hai.") }, modifier = Modifier.fillMaxWidth()) { Text(tr("QR band karo")) }
                        }
                    }
                }
                OutlinedButton(onClick = {
                    val subject = Uri.encode("DhiTekhne purchase jaankari — " + checkoutPlan + " ₹" + total + if (checkoutMethod == "UPI") "" else " (DEMO)")
                    val bodyText = Uri.encode(
                        "Namaste,\n\nDhiTekhne purchase ki poori jaankari:\nPlan: " + checkoutPlan +
                        "\nKeemat: ₹" + listPrice +
                        "\nCoupon: " + (if (couponApplied) "DEMOVIDEO" else "koi nahi") +
                        "\nChhoot: ₹" + discount +
                        "\nKul rakam: ₹" + total +
                        "\nBhugtan ka tareeka: " + checkoutMethod + (if (checkoutMethod == "UPI") " (asal)" else " (Razorpay DEMO — asal paisa nahi laga, ye asal purchase nahi hai)") +
                        "\nTransaction ID: " + payTxn.trim() +
                        "\nMera email: " + payEmail.trim() +
                        "\n\nDhanyavaad."
                    )
                    try {
                        context.startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:krishrajshukla@gmail.com?subject=" + subject + "&body=" + bodyText)))
                    } catch (e: Exception) {
                        Toast.makeText(context, tr("No email app found. Please contact us via Help & Feedback."), Toast.LENGTH_LONG).show()
                    }
                }, modifier = Modifier.fillMaxWidth()) { Text(tr("Purchase ki jaankari owner ko email karo")) }
                if (showRazorpayDemo) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(tr("RAZORPAY DEMO — asal bhugtan nahi hai"), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(
                                tr("DEMO: " + checkoutPlan + " ₹" + listPrice + " − chhoot ₹" + discount + " = ₹" + total + " · " + checkoutMethod),
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Button(onClick = {
                                demoMessage = "DEMO safal dikhaya gaya — ye asal purchase nahi hai, paisa nahi kata aur Premium sakriya nahi hua."
                            }, modifier = Modifier.fillMaxWidth()) { Text(tr("DEMO bhugtan safal dikhao")) }
                            OutlinedButton(onClick = { showRazorpayDemo = false }, modifier = Modifier.fillMaxWidth()) { Text(tr("Band karo")) }
                            if (demoMessage.isNotBlank()) {
                                Text(tr(demoMessage), style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(tr("Submit your transaction ID after payment"), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    tr("Isi payment page par Bhugtan karo dabane par chuni rakam ka QR sirf 10 minute ke liye sakriya hota hai; UPI app me bhi wahi rakam bhari milti hai. Please verify the payee name before paying: KRISHRAJ SHUKLA. After payment, submit the transaction / UTR ID here while signed in: provisional access starts on your account immediately for 72 hours, and the full month is activated on the same account after payment verification — no activation code is needed. This is a manual UPI process, not an automated checkout."),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(tr("UPI ID aur QR sirf Bhugtan karo dabane ke baad 10 minute ke liye dikhte hain — baar-baar nahi."), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                OutlinedTextField(value = payPlan, onValueChange = { payPlan = it }, label = { Text(tr("Plan")) }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(value = payEmail, onValueChange = { payEmail = it }, label = { Text(tr("Your account email")) }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(value = payTxn, onValueChange = { payTxn = it }, label = { Text(tr("UPI transaction / UTR ID")) }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                Button(onClick = {
                    if (!com.example.data.firebase.PremiumPolicy.isValidTransactionId(payTxn)) {
                        Toast.makeText(context, tr("Please enter a valid UPI transaction / UTR ID."), Toast.LENGTH_LONG).show()
                    } else {
                        onSubmitPremium(if (payPlan.startsWith("Pro")) "PRO" else "PREMIUM", payTxn, if (couponApplied) com.example.data.firebase.PremiumPolicy.COUPON_CODE else "")
                    }
                }, modifier = Modifier.fillMaxWidth()) { Text(tr("Submit transaction ID — activate on my account")) }
                OutlinedButton(onClick = {
                    if (!payEmail.contains("@") || payTxn.trim().length < 6) {
                        Toast.makeText(context, tr("Sahi email aur transaction ID likho."), Toast.LENGTH_LONG).show()
                    } else {
                        val subject = Uri.encode(trf("DhiTekhne %1\$s activation — transaction %2\$s", payPlan, payTxn.trim()))
                        val bodyText = Uri.encode(trf("Namaste,\n\nMaine DhiTekhne %1\$s ke liye UPI payment kiya hai.\nMera email: %2\$s\nUPI transaction / UTR ID: %3\$s\n\nKripya bhugtan ki jaanch karke poora 30 din ka access isi account/email par sakriya kar dijiye. Provisional access ke baad full month activation chahiye; activation code nahi chahiye.\nDhanyavaad.", payPlan, payEmail.trim(), payTxn.trim()))
                        try {
                            context.startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:krishrajshukla@gmail.com?subject=" + subject + "&body=" + bodyText)))
                        } catch (e: Exception) {
                            Toast.makeText(context, tr("No email app found. Please contact us via Help & Feedback."), Toast.LENGTH_LONG).show()
                        }
                    }
                }, modifier = Modifier.fillMaxWidth()) { Text(tr("Email support instead")) }
            }
        }
        }
    }
}

@Composable
private fun HelpSection(onOpenPlans: () -> Unit, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Column(
        modifier = modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(tr("Help & Feedback"), style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(
            tr("Found an issue or have a suggestion? Email our support team and we will review it. No GitHub account is needed."),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(tr("Contact Us: live79584@gmail.com"), style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
        Text(tr("Har field ke Telegram channel — asal public link"), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Text(
            tr("Jo field chahiye, usi ka channel yahin se kholo — Data Science, AI, Python, GATE, Coding, Hackathon aur Jobs. Ye channel DhiTekhne ke nahi hain; link jaanch kar diye gaye asal public link hain. Job/internship ke liye paisa kabhi mat do aur apply se pehle company ki official website par jaancho."),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(tr("Data Science"), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(tr("Data Science by ODS.ai"), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(tr("AI, Big Data, ML, Statistics — Data Science ki har badi khabar aur seekh."), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Button(onClick = {
                    try { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/opendatascience"))) }
                    catch (e: Exception) { Toast.makeText(context, tr("Telegram nahi khula. Link browser me kholo: https://t.me/opendatascience"), Toast.LENGTH_LONG).show() }
                }, modifier = Modifier.fillMaxWidth()) { Text(tr("Telegram channel kholo")) }
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(tr("AI / Machine Learning"), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(tr("KDnuggets"), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(tr("AI, ML aur Data Science ke naye trend aur seekhne wale article."), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Button(onClick = {
                    try { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/KDnuggets"))) }
                    catch (e: Exception) { Toast.makeText(context, tr("Telegram nahi khula. Link browser me kholo: https://t.me/KDnuggets"), Toast.LENGTH_LONG).show() }
                }, modifier = Modifier.fillMaxWidth()) { Text(tr("Telegram channel kholo")) }
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(tr("Python"), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(tr("Python / Django"), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(tr("Python aur Django ke upyogi post aur sansadhan."), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Button(onClick = {
                    try { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/pythonl"))) }
                    catch (e: Exception) { Toast.makeText(context, tr("Telegram nahi khula. Link browser me kholo: https://t.me/pythonl"), Toast.LENGTH_LONG).show() }
                }, modifier = Modifier.fillMaxWidth()) { Text(tr("Telegram channel kholo")) }
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(tr("GATE CS/DA"), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(tr("Gate Smashers"), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(tr("GATE CS/DA ki taiyaari, lecture aur update."), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Button(onClick = {
                    try { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/gatesmashersofficial"))) }
                    catch (e: Exception) { Toast.makeText(context, tr("Telegram nahi khula. Link browser me kholo: https://t.me/gatesmashersofficial"), Toast.LENGTH_LONG).show() }
                }, modifier = Modifier.fillMaxWidth()) { Text(tr("Telegram channel kholo")) }
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(tr("GATE"), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(tr("GATE Wallah official"), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(tr("GATE update, notes, strategy aur live session."), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Button(onClick = {
                    try { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/gatewallah_official"))) }
                    catch (e: Exception) { Toast.makeText(context, tr("Telegram nahi khula. Link browser me kholo: https://t.me/gatewallah_official"), Toast.LENGTH_LONG).show() }
                }, modifier = Modifier.fillMaxWidth()) { Text(tr("Telegram channel kholo")) }
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(tr("GATE CS/DA"), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(tr("GO Classes"), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(tr("GATE CS/DA test, DPP aur taiyaari update."), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Button(onClick = {
                    try { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/goclasses_cse"))) }
                    catch (e: Exception) { Toast.makeText(context, tr("Telegram nahi khula. Link browser me kholo: https://t.me/goclasses_cse"), Toast.LENGTH_LONG).show() }
                }, modifier = Modifier.fillMaxWidth()) { Text(tr("Telegram channel kholo")) }
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(tr("Coding / DSA"), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(tr("Learn programming with CodeChef"), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(tr("CodeChef ke course, practice path aur contest update — official group."), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Button(onClick = {
                    try { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/learncpwithcodechef"))) }
                    catch (e: Exception) { Toast.makeText(context, tr("Telegram nahi khula. Link browser me kholo: https://t.me/learncpwithcodechef"), Toast.LENGTH_LONG).show() }
                }, modifier = Modifier.fillMaxWidth()) { Text(tr("Telegram channel kholo")) }
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(tr("Hackathon"), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(tr("WeMakeDevs"), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(tr("Hackathon aur developer event ki khabar, khaaskar Bharat me."), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Button(onClick = {
                    try { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/WeMakeDevs"))) }
                    catch (e: Exception) { Toast.makeText(context, tr("Telegram nahi khula. Link browser me kholo: https://t.me/WeMakeDevs"), Toast.LENGTH_LONG).show() }
                }, modifier = Modifier.fillMaxWidth()) { Text(tr("Telegram channel kholo")) }
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(tr("Jobs / Internships"), style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                Text(tr("Jobs and Internships India"), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(tr("India me job aur internship ke mauke. Apply karne se pehle company ki official website par jaancho; job ke liye paisa kabhi mat do."), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Button(onClick = {
                    try { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/jobsandinternshipsindia"))) }
                    catch (e: Exception) { Toast.makeText(context, tr("Telegram nahi khula. Link browser me kholo: https://t.me/jobsandinternshipsindia"), Toast.LENGTH_LONG).show() }
                }, modifier = Modifier.fillMaxWidth()) { Text(tr("Telegram channel kholo")) }
            }
        }

        Text(
            tr("Jawab kab milega? Aam taur par 2–3 kaam wale din me jawab dene ki koshish karte hain. Ye pakka vaada nahi hai — chhoti team hai, par har sandesh padha jata hai."),
            style = MaterialTheme.typography.bodyLarge
        )
        // Review upar dikhe — sirf asal user ka, jaanch ke baad; nakli nahi
        ReviewsSection()
        var faqQuery by rememberSaveable { mutableStateOf("") }
        OutlinedTextField(
            value = faqQuery,
            onValueChange = { faqQuery = it },
            label = { Text(tr("Sawaal khojo")) },
            modifier = Modifier.fillMaxWidth().testTag("help_faq_search"),
            singleLine = true
        )
        val faqs = listOf(
            tr("Premium kaise milega? Plans section me UPI bhugtan ki jaanch ke baad Premium sakriya hota hai; core learning hamesha free hai."),
            tr("Certificate kaise milega? Pehle apna profile share karo taaki naam aur progress certificate par aaye."),
            tr("Wanda jawab nahi de rahi? Internet ho to Wanda online jawab deti hai, warna app ke andar ke gyaan se.")
        )
        val shownFaqs = faqs.filter { faqQuery.isBlank() || it.contains(faqQuery.trim(), ignoreCase = true) }
        if (shownFaqs.isEmpty()) {
            Text(tr("Koi sawaal nahi mila — neeche form se poochh lo."), style = MaterialTheme.typography.bodyLarge)
        }
        shownFaqs.forEach { faq ->
            Text(faq, style = MaterialTheme.typography.bodyLarge)
        }
        var helpMessage by rememberSaveable { mutableStateOf("") }
        var helpStatus by rememberSaveable { mutableStateOf("") }
        var helpError by rememberSaveable { mutableStateOf(false) }
        OutlinedTextField(
            value = helpMessage,
            onValueChange = { helpMessage = it },
            label = { Text(tr("Apni baat likho")) },
            supportingText = { Text(tr("Kya hua, kahan hua aur kis device par — itna likho to sudhaar tez hoga. Password ya OTP kabhi mat bhejo.")) },
            isError = helpError,
            modifier = Modifier.fillMaxWidth().testTag("help_message_input"),
            minLines = 3
        )
        if (helpStatus.isNotEmpty()) {
            Text(
                tr(helpStatus),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                color = if (helpError) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
            )
        }
        Button(
            onClick = {
                if (helpMessage.trim().length < 10) {
                    helpError = true
                    helpStatus = "Apni baat thodi aur saaf likho — kam se kam 10 akshar."
                } else {
                    helpError = false
                    val body = android.net.Uri.encode(helpMessage.trim())
                    val opened = runCatching {
                        context.startActivity(
                            android.content.Intent(
                                android.content.Intent.ACTION_SENDTO,
                                android.net.Uri.parse("mailto:live79584@gmail.com?subject=DhiTekhne%20Feedback&body=" + body)
                            )
                        )
                    }.isSuccess
                    helpStatus = if (opened) {
                        "Email app khul gaya — wahan Send dabana hai, tabhi sandesh jayega. Jawab aam taur par 2–3 kaam wale din me dene ki koshish karte hain."
                    } else {
                        "Koi email app nahi mila. Kripya Help & Feedback par email karo: live79584@gmail.com"
                    }
                    helpError = !opened
                }
            },
            modifier = Modifier.fillMaxWidth().testTag("help_section_email_button")
        ) { Text(tr("Email bhejo")) }
        OutlinedButton(onClick = onOpenPlans, modifier = Modifier.fillMaxWidth()) { Text(tr("Plans dekho")) }
        OutlinedButton(onClick = {
            runCatching {
                context.startActivity(
                    android.content.Intent(
                        android.content.Intent.ACTION_VIEW,
                        android.net.Uri.parse("https://www.linkedin.com/in/krishraj-shukla-265998276")
                    )
                )
            }
        }, modifier = Modifier.fillMaxWidth()) { Text(tr("Connect on LinkedIn — Krishraj Shukla")) }
    }
}

@Composable
private fun EqualLearnTab(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(48.dp)
            .clip(RoundedCornerShape(11.dp))
            .background(
                if (selected) MaterialTheme.colorScheme.primary
                else MaterialTheme.colorScheme.surfaceContainerLow
            )
            .selectable(selected = selected, role = Role.Tab) { onClick() }
            .padding(horizontal = 8.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = tr(label),
            style = MaterialTheme.typography.labelLarge.copy(
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
            ),
            color = if (selected) MaterialTheme.colorScheme.onPrimary
                else MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun WandaFab(themeMode: String = "light", onClick: () -> Unit) {
    val interaction = remember { MutableInteractionSource() }
    val pulse = rememberBreathingScale(enabled = false)
    val press = rememberPressScale(interaction)
    ExtendedFloatingActionButton(
        onClick = onClick,
        interactionSource = interaction,
        containerColor = com.example.ui.screens.wandaColorFor(themeMode),
        contentColor = androidx.compose.ui.graphics.Color.White,
        icon = { Text(tr("🕵️‍♀️"), fontSize = 18.sp) },
        text = { Text(tr("Wanda")) },
        modifier = Modifier
            .graphicsLayer {
                val combined = pulse * press
                scaleX = combined
                scaleY = combined
            }
            .testTag("open_wanda_fab")
    )
}

@Composable
private fun TabEntranceBox(currentTab: MainTab, content: @Composable () -> Unit) {
    val reducedMotion = rememberReducedMotion()
    val entrance = remember { Animatable(1f) }
    LaunchedEffect(currentTab) {
        if (!reducedMotion) {
            entrance.snapTo(0f)
            entrance.animateTo(1f, animationSpec = tween(durationMillis = 280))
        } else {
            entrance.snapTo(1f)
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                alpha = entrance.value
                translationX = (1f - entrance.value) * 36f
            },
        contentAlignment = Alignment.TopCenter
    ) { content() }
}



/* Har section me sambandhit original drawing sajawat — emoji drishya, koi copy tasveer nahi.
   Khali jagah bhari lagti hai, halki harkat, reduced-motion par sthir. */
@Composable
private fun TopicDecorStrip(currentTab: MainTab) {
    val scene = when (currentTab) {
        MainTab.LEARN -> listOf("🎓", "📚", "💻", "☕", "🌱")
        MainTab.PRACTICE -> listOf("🧩", "⌨️", "🤖", "🔁", "🏆")
        MainTab.CAREER -> listOf("💼", "📈", "🏢", "🎯", "🤝")
        MainTab.WELLNESS -> listOf("🧘", "🎵", "🍵", "🌸", "😌")
        MainTab.PLANS -> listOf("💳", "🎓", "⭐", "📜", "🤝")
        MainTab.AI_HELPER -> listOf("🤖", "🧠", "✨", "🛠️", "📚")
        MainTab.NEWS -> listOf("📰", "📡", "🌍", "💹", "🔴")
        MainTab.HACKATHON -> listOf("🏆", "⏰", "👥", "💻", "🎉")
        MainTab.HELP -> listOf("💬", "📩", "🙏", "🛠️", "❤️")
    }
    val reducedMotion = rememberReducedMotion()
    val bob = remember { Animatable(0f) }
    androidx.compose.runtime.LaunchedEffect(currentTab, reducedMotion) {
        if (reducedMotion) { bob.snapTo(0f) } else {
            while (true) {
                bob.animateTo(1f, animationSpec = tween(durationMillis = 1800))
                bob.animateTo(0f, animationSpec = tween(durationMillis = 1800))
            }
        }
    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.horizontalGradient(
                    listOf(
                        androidx.compose.ui.graphics.Color(0xFF0B4FD6),
                        androidx.compose.ui.graphics.Color(0xFF38BDF8)
                    )
                )
            )
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        scene.forEachIndexed { i, emoji ->
            val lift = if (i % 2 == 0) bob.value else 1f - bob.value
            Text(
                tr(emoji),
                fontSize = if (i == 2) 30.sp else 23.sp,
                modifier = Modifier.graphicsLayer {
                    translationY = -lift * 7f
                    rotationZ = (lift - 0.5f) * 5f
                }
            )
        }
    }
}

@Composable
private fun WelcomeScreen(lang: String, onLangChange: (String) -> Unit, onStart: () -> Unit) {
    val welcomeIds = listOf("kalam", "aryabhata", "ada_lovelace", "turing", "marie_curie", "ramanujan")
    val welcomeLines = mapOf(
        "kalam" to "Sapne, mehnat aur rocket vigyaan",
        "aryabhata" to "Ganit aur khagol ki neev",
        "ada_lovelace" to "Pehli programmer ki soch",
        "turing" to "Computer ki neev",
        "marie_curie" to "Shodh me lagan",
        "ramanujan" to "Ganit ki pratibha"
    )
    val legends = welcomeIds.mapNotNull { id -> RefreshmentCatalog.legends.firstOrNull { it.id == id } }
    var index by rememberSaveable { mutableIntStateOf(0) }
    androidx.compose.runtime.LaunchedEffect(Unit) {
        while (true) {
            kotlinx.coroutines.delay(2200)
            if (legends.isNotEmpty()) index = (index + 1) % legends.size
        }
    }
    val primaryColor = MaterialTheme.colorScheme.primary
    val secondaryColor = MaterialTheme.colorScheme.secondary
    val tertiaryColor = MaterialTheme.colorScheme.tertiary
    val colors = listOf(primaryColor, secondaryColor, tertiaryColor, secondaryColor)
    val legend = legends.getOrNull(index)
    var botTick by rememberSaveable { mutableStateOf(false) }
    var botInput by rememberSaveable { mutableStateOf("") }
    var botMsg by rememberSaveable { mutableStateOf<String?>(null) }
    var botSeed by rememberSaveable { mutableIntStateOf(kotlin.random.Random.nextInt(1000, 99999)) }
    var botIssuedAt by rememberSaveable { mutableLongStateOf(System.currentTimeMillis()) }
    var botFails by rememberSaveable { mutableIntStateOf(0) }
    var botLockedUntil by rememberSaveable { mutableLongStateOf(0L) }
    var botLockLeft by rememberSaveable { mutableIntStateOf(0) }
    androidx.compose.runtime.LaunchedEffect(botLockedUntil) {
        while (System.currentTimeMillis() < botLockedUntil) {
            botLockLeft = ((botLockedUntil - System.currentTimeMillis() + 999) / 1000).toInt()
            kotlinx.coroutines.delay(500)
        }
        botLockLeft = 0
    }
    val botNumA = (botSeed % 9) + 3
    val botNumB = ((botSeed / 7) % 8) + 2
    val botMinus = botSeed % 2 == 0
    val botBig = maxOf(botNumA, botNumB)
    val botSmall = minOf(botNumA, botNumB)
    val botAnswer = if (botMinus) botBig - botSmall else botNumA + botNumB
    val botLabel = if (botMinus) "$botBig − $botSmall" else "$botNumA + $botNumB"

    @Composable
    fun WelcomeContent(modifier: Modifier = Modifier, scrollable: Boolean = true) {
        Column(
            modifier = (if (scrollable) modifier.verticalScroll(rememberScrollState()) else modifier).padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val logoAlpha = rememberLogoBlinkAlpha()
            Text(
                tr("DT"),
                style = MaterialTheme.typography.displayLarge,
                color = colors[index % colors.size],
                fontWeight = FontWeight.Black,
                modifier = Modifier.graphicsLayer { alpha = logoAlpha }
            )
            Spacer(modifier = Modifier.height(8.dp))
                Text(tr("Welcome to DhiTekhne"), style = MaterialTheme.typography.headlineLarge, color = MaterialTheme.colorScheme.onBackground, textAlign = TextAlign.Center)
                Text(
                    tr("Welcome to Legend Organizational Unit"),
                    style = MaterialTheme.typography.titleLarge,
                    color = colors[0],
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center
                )
                Text(
                    tr("Buddhi aur kaushal se apna raasta — roz sudhaar, roshni ki taraf"),
                    style = MaterialTheme.typography.titleMedium,
                    color = colors[3],
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Text(
                    tr("The Web Platform Designed for Engineers"),
                    style = MaterialTheme.typography.titleMedium,
                    color = colors[3],
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(6.dp))
                val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
                val greeting = when (lang) {
                    "english" -> (if (hour < 12) "Good morning" else if (hour < 17) "Good afternoon" else "Good evening") +
                        ". Welcome to DhiTekhne, where consistent daily effort builds a career. Let us take today's first step."
                    "hindi" -> (if (hour < 12) "सुप्रभात" else if (hour < 17) "शुभ दोपहर" else "शुभ संध्या") +
                        "। DhiTekhne में आपका स्वागत है — जहाँ रोज़ की निरंतर मेहनत करियर बनाती है। आइए, आज का पहला कदम लेते हैं।"
                    else -> (if (hour < 12) "Good morning" else if (hour < 17) "Good afternoon" else "Good evening") +
                        ". DhiTekhne me aapka swagat hai — jahan roz ki nirantar mehnat career banati hai. Aaiye, aaj ka pehla kadam lete hain."
                }
                Text(
                    // Greeting pehle se chuni bhasha me hai.
                    greeting,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(tr("Language / भाषा"), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onBackground)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("english" to "English", "hinglish" to "Hinglish", "hindi" to "भाषा").forEach { (code, label) ->
                        val selected = lang == code
                        OutlinedButton(
                            onClick = { onLangChange(code) },
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = if (selected) MaterialTheme.colorScheme.primaryContainer
                                    else MaterialTheme.colorScheme.surface,
                                contentColor = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                            ),
                            border = BorderStroke(
                                2.dp,
                                if (selected) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.outline
                            )
                        ) { Text(tr(label), fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium) }
                    }
                }
                Text(
                    tr("Designed by engineers, for engineers"),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(20.dp))
                if (legend != null) {
                    Surface(
                        shape = RoundedCornerShape(24.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, colors[index % colors.size])
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            LegendPhoto(legend = legend, sizeDp = 84)
                            Text(tr(legend.name), style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onBackground, textAlign = TextAlign.Center)
                            Text(tr(welcomeLines[legend.id] ?: legend.field), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
                            LegendCreditText(
                                legend = legend,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    tr("Please confirm you are human and solve the short sum to continue."),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(8.dp))
                run {
                    // Bot checker: tick + jod-ghata sum + samay jaanch + galat koshish par rukawat.
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Checkbox(
                                    checked = botTick,
                                    onCheckedChange = {
                                        botTick = it; botMsg = null
                                        if (it && botInput.trim().toIntOrNull() == botAnswer && botLockLeft == 0) onStart()
                                    },
                                    modifier = Modifier.testTag("welcome_not_robot_tick")
                                )
                                Text(
                                    tr("I am not a robot"),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.weight(1f))
                                Text(tr("🛡️"), fontSize = 24.sp)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedTextField(
                                    value = botInput,
                                    onValueChange = {
                                        val newValue = it.filter { ch -> ch.isDigit() }.take(3)
                                        botInput = newValue; botMsg = null
                                        // Tick aur sum kisi bhi kram me — sahi jawab + tick = turant aage.
                                        if (botTick && newValue.trim().toIntOrNull() == botAnswer && botLockLeft == 0) onStart()
                                    },
                                    label = { Text(trf("Sum: %1\$s = ?", botLabel)) },
                                    singleLine = true,
                                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                                        keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
                                    ),
                                    modifier = Modifier.weight(1f).testTag("welcome_bot_sum_input")
                                )
                                Button(
                                    onClick = {
                                        when {
                                            botLockLeft > 0 -> botMsg = trf("Ruko, %1\$s second baki hain.", botLockLeft)
                                            !botTick -> botMsg = "Please tick \u201cI am not a robot\u201d first."
                                            botInput.trim().toIntOrNull() == botAnswer -> onStart()
                                            else -> {
                                                botFails++
                                                botMsg = trf("Incorrect answer. A new sum has been generated. (%1\$s/3)", botFails)
                                                if (botFails >= 3) botLockedUntil = System.currentTimeMillis() + minOf(120, 30 * (1 shl (botFails - 3))) * 1000L
                                                botSeed = kotlin.random.Random.nextInt(1000, 99999); botTick = false; botInput = ""; botIssuedAt = System.currentTimeMillis()
                                            }
                                        }
                                    },
                                    enabled = botLockLeft == 0,
                                    modifier = Modifier.height(52.dp).testTag("welcome_start_button")
                                ) { Text(tr("Explore Now")) }
                            }
                            if (botLockLeft > 0) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    trf("⏳ Bahut galat koshish ho gayi. %1\$s second ruko, phir naya sum milega.", botLockLeft),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                            if (botMsg != null) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(tr(botMsg!!), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                tr("This check deters automated access. Account security is enforced by Firebase Authentication and Firestore rules."),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            Spacer(modifier = Modifier.height(18.dp))
            Text(
                tr("Developed and designed by Krishraj Shukla"),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            WelcomeContent(modifier = Modifier.widthIn(max = 620.dp).fillMaxWidth())
        }
    }
}
