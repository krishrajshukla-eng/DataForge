package com.example

import android.os.Bundle
import android.widget.Toast
import android.net.Uri
import android.content.Intent
import android.content.Context
import android.content.ClipboardManager
import android.content.ClipData
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.ui.graphics.graphicsLayer
import com.example.ui.components.AnimatedProgressBar
import com.example.ui.components.rememberBreathingScale
import com.example.ui.components.rememberPressScale
import com.example.ui.components.rememberReducedMotion
import com.example.ui.components.LegendCreditText
import com.example.ui.components.LegendPhoto
import com.example.ui.components.DfLogoMark
import com.example.ui.components.LiveBadge
import com.example.ui.components.rememberLogoBlinkAlpha
import com.example.ui.screens.HackathonDemoScreen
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
import com.example.data.ai.DataForgeAiService
import com.example.data.catalog.CareerAndWellnessCatalog
import com.example.data.catalog.CurriculumCatalog
import com.example.data.catalog.NotebookAndChallengeCatalog
import com.example.data.catalog.RefreshmentCatalog
import com.example.data.firebase.DataForgeRepository
import com.example.data.firebase.dataForgeFirestore
import com.example.data.firebase.configureAppCheck
import com.example.data.firebase.signOutUser
import com.example.data.model.UiState
import com.example.ui.screens.AiSathiScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.CareerHubScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.NotebookScreen
import com.example.ui.screens.OwnerDashboardScreen
import com.example.ui.screens.PracticeScreen
import com.example.ui.screens.ProgressReportScreen
import com.example.ui.screens.ResearchFeedScreen
import com.example.ui.screens.RoadmapScreen
import com.example.ui.screens.TopicDetailScreen
import com.example.ui.screens.WandaScreen
import com.example.ui.screens.WellnessMotivationScreen
import com.example.ui.theme.DataForgeTheme
import com.example.viewmodel.DataForgeViewModel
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

        setContent {
            val themePrefs = remember { getSharedPreferences("df_settings", Context.MODE_PRIVATE) }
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
                DataForgeTheme(darkTheme = isDarkTheme, eyeComfort = themeMode == "eye") {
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
                            onThemeChange = setThemeMode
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
    onToggleTheme: () -> Unit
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
    var welcomeStage by rememberSaveable { mutableIntStateOf(0) }
    var welcomeLang by rememberSaveable { mutableStateOf("hinglish") }
    if (!welcomeDone) {
        WelcomeScreen(
            stage = welcomeStage,
            lang = welcomeLang,
            onLangChange = { welcomeLang = it },
            onExplore = { welcomeStage = 1 },
            onStart = { welcomeDone = true }
        )
        return
    }
    val user = currentUser
    if (user == null) {
        AuthScreen(onAuthSuccess = { currentUser = Firebase.auth.currentUser })
    } else {
        val uid = user.uid
        val userEmail = user.email.orEmpty()
        // STRICT OWNER GATE: User/Owner mode switcher ONLY exists for verified krishrajshukla@gmail.com
        val isOwnerAccount = userEmail.equals(OWNER_EMAIL, ignoreCase = true) && user.isEmailVerified
        key(uid) {
            DataForgeMainShell(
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
                welcomeLang = welcomeLang
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DataForgeMainShell(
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
    welcomeLang: String = "hinglish"
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    val viewModel: DataForgeViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val db = dataForgeFirestore(app)
                DataForgeViewModel(
                    repository = DataForgeRepository(db),
                    aiService = DataForgeAiService(),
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
    val ownerVisitsState by viewModel.ownerVisitsState.collectAsStateWithLifecycle()
    val ownerActivitiesState by viewModel.ownerActivitiesState.collectAsStateWithLifecycle()
    val scaleConfig by viewModel.scaleConfigState.collectAsStateWithLifecycle()
    val healthReport by viewModel.healthReport.collectAsStateWithLifecycle()
    val secondsUntilNextRefresh by viewModel.secondsUntilNextRefresh.collectAsStateWithLifecycle()
    val codeReviewState by viewModel.codeReviewState.collectAsStateWithLifecycle()
    val notebookMentorState by viewModel.notebookMentorState.collectAsStateWithLifecycle()
    val roadmapGenState by viewModel.roadmapGenState.collectAsStateWithLifecycle()
    val interviewEvalState by viewModel.interviewEvalState.collectAsStateWithLifecycle()
    val sathiMessages by viewModel.sathiMessages.collectAsStateWithLifecycle()
    val sathiStreamingText by viewModel.sathiStreamingText.collectAsStateWithLifecycle()
    val sathiLoading by viewModel.sathiLoading.collectAsStateWithLifecycle()
    val sathiError by viewModel.sathiError.collectAsStateWithLifecycle()
    val wandaMessages by viewModel.wandaMessages.collectAsStateWithLifecycle()
    val wandaStreamingText by viewModel.wandaStreamingText.collectAsStateWithLifecycle()
    val wandaLoading by viewModel.wandaLoading.collectAsStateWithLifecycle()
    val snackbarMessage by viewModel.snackbarMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(snackbarMessage) {
        if (!snackbarMessage.isNullOrBlank()) {
            snackbarHostState.showSnackbar(snackbarMessage!!)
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
    var showAiSathi by rememberSaveable { mutableStateOf(false) }
    var showWanda by rememberSaveable { mutableStateOf(false) }
    var showHackathonDemo by rememberSaveable { mutableStateOf(false) }
    var showProgressReport by rememberSaveable { mutableStateOf(false) }
    var showProfileDialog by remember { mutableStateOf(false) }
    var showThreeDotsMenu by remember { mutableStateOf(false) }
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
            themeMode = themeMode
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

    if (showAiSathi) {
        BackHandler { showAiSathi = false }
        AiSathiScreen(
            messages = sathiMessages,
            streamingText = sathiStreamingText,
            isLoading = sathiLoading,
            errorMessage = sathiError,
            onSendMessage = { msg ->
                viewModel.logUserActivity("AI_SATHI")
                viewModel.sendSathiMessage(msg)
            },
            onClearChat = { viewModel.clearSathiChat() },
            onBack = { showAiSathi = false }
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
                            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
                        }
                    },
                    title = { Text("Portfolios, GitHub & Books") }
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

        LaunchedEffect(currentUserId) {
            viewModel.logSessionVisit()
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
                                DfLogoMark()
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "DataForge",
                                    style = MaterialTheme.typography.titleLarge
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                LiveBadge()
                            }
                            Text(
                                text = if (effectiveOwnerMode) "Owner Mode • $zoomPercent%"
                                else "${currentTab.label} • dost ke saath seekho • $zoomPercent%",
                                style = MaterialTheme.typography.labelSmall,
                                color = if (effectiveOwnerMode) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary
                            )
                        }
                    },
                    actions = {
                        IconButton(
                            onClick = onZoomOut,
                            enabled = zoomScale > MIN_ZOOM + 0.01f,
                            modifier = Modifier.testTag("zoom_out_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ZoomOut,
                                contentDescription = "Zoom out"
                            )
                        }
                        IconButton(
                            onClick = onZoomIn,
                            enabled = zoomScale < MAX_ZOOM - 0.01f,
                            modifier = Modifier.testTag("zoom_in_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ZoomIn,
                                contentDescription = "Zoom in"
                            )
                        }
                        // STRICT OWNER VISIBILITY: Only rendered when signed in as verified krishrajshukla@gmail.com
                        if (isOwnerAccount) {
                            IconButton(
                                onClick = { isOwnerMode = !isOwnerMode },
                                modifier = Modifier.testTag("owner_mode_toggle_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.AdminPanelSettings,
                                    contentDescription = if (effectiveOwnerMode) "Switch to User Mode" else "Switch to Owner Mode",
                                    tint = if (effectiveOwnerMode) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                        IconButton(
                            onClick = { showProfileDialog = true },
                            modifier = Modifier.testTag("profile_menu_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Person,
                                contentDescription = "Mera profile"
                            )
                        }
                        Box {
                            IconButton(
                                onClick = { showThreeDotsMenu = true },
                                modifier = Modifier.testTag("account_three_dots_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.MoreVert,
                                    contentDescription = "Settings menu"
                                )
                            }
                            DropdownMenu(
                                expanded = showThreeDotsMenu,
                                onDismissRequest = { showThreeDotsMenu = false }
                            ) {
                                listOf(
                                    "Settings", "General", "App History", "Specification",
                                    "Modification", "Logo", "Theme Setting"
                                ).forEach { item ->
                                    DropdownMenuItem(
                                        text = { Text(item) },
                                        onClick = {
                                            showThreeDotsMenu = false
                                            settingsSection = item
                                        },
                                        modifier = Modifier.testTag("three_dots_" + item.lowercase().replace(" ", "_"))
                                    )
                                }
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
                Box(modifier = Modifier.weight(1f)) {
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
                                                viewModel.logUserActivity("AI_SATHI")
                                                showAiSathi = true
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

    val currentSettingsSection = settingsSection
    if (currentSettingsSection != null) {
        AlertDialog(
            onDismissRequest = { settingsSection = null },
            title = { Text(currentSettingsSection) },
            text = {
                Column(
                    modifier = Modifier.verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    when (currentSettingsSection) {
                        "Theme Setting" -> {
                            Text("Apne hisaab se theme chuno. Pasand yaad rahegi.")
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
                                    Text((if (themeMode == mode) "✓ " else "") + label)
                                }
                            }
                        }
                        "Specification" -> {
                            Text("App: DataForge")
                            Text("Version: 1.6.3 (11)")
                            Text("Device: " + android.os.Build.MANUFACTURER + " " + android.os.Build.MODEL)
                            Text("Android: " + android.os.Build.VERSION.RELEASE + " (API " + android.os.Build.VERSION.SDK_INT + ")")
                            Text("Package: com.aistudio.dataforge.qrxmvd")
                            Text("Sections: Learn, Practice, Career, Refreshment, Plans, AI Helper, News, Hackathon, Help & Feedback")
                            Text("Coding challenges: " + (CareerAndWellnessCatalog.leetCodeAndHackerRankProblems.size + NotebookAndChallengeCatalog.challenges.size))
                            Text("GATE questions: " + CareerAndWellnessCatalog.gateQuestions.size)
                        }
                        "App History" -> {
                            Text("Tumhari padhai ka hisaab, isi account ka:")
                            Text("Modules pure: " + (profile?.completedTopicIds?.size ?: 0) + "/" + CurriculumCatalog.topics.size)
                            Text("Problems solve: " + (profile?.solvedChallengeIds?.size ?: 0))
                            Text("Quiz koshish: " + ((quizAttemptsState as? UiState.Success)?.data?.size ?: 0))
                            Text("XP: " + (profile?.xp ?: 0))
                            Text(
                                "AI sawal ka text history me nahi rakha jata.",
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            OutlinedButton(
                                onClick = { settingsSection = null; showProgressReport = true },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text("Progress Report kholo") }
                        }
                        "Modification" -> {
                            Text("Version 1.6.3 me kya badla:")
                            Text("• Avatar sirf website par, app saaf aur halka")
                            Text("• App ke garam, human-made rang; DF logo blink + LIVE nishan")
                            Text("• 51 Legend desh ke saath; coding 50, GATE 50, quiz 24 — kul 124 sawal")
                            Text("• Wanda Hinglish / Hindi / English, asal jawab, baar-baar bahaana nahi")
                            Text("• Three-dots Settings menu profile se alag")
                        }
                        "Logo" -> {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                DfLogoMark(size = 56.dp)
                                Spacer(modifier = Modifier.width(12.dp))
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text("DataForge", style = MaterialTheme.typography.titleLarge)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        LiveBadge()
                                    }
                                    Text("Legend Organizational Unit")
                                    Text("Developed and Designed by Krishraj Shukla")
                                }
                            }
                        }
                        "General" -> {
                            Text("Bhasha: Wanda me Hinglish, Hindi ya English chun sakte ho.")
                            Text("Zoom abhi: " + zoomPercent + "%")
                            OutlinedButton(onClick = onResetZoom, modifier = Modifier.fillMaxWidth()) {
                                Text("Zoom 100% karo")
                            }
                            OutlinedButton(
                                onClick = { settingsSection = null; showHelpDialog = true },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text("Help & Feedback") }
                        }
                        else -> {
                            Text("Theme, zoom aur madad — sab yahin se.")
                            OutlinedButton(
                                onClick = { settingsSection = "Theme Setting" },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text("Theme Setting") }
                            OutlinedButton(onClick = onResetZoom, modifier = Modifier.fillMaxWidth()) {
                                Text("Zoom 100% karo (abhi " + zoomPercent + "%)")
                            }
                            OutlinedButton(
                                onClick = { settingsSection = null; showHelpDialog = true },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text("Help & Feedback") }
                            OutlinedButton(
                                onClick = { settingsSection = null; showDeleteDataDialog = true },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text("Delete My Data") }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { settingsSection = null }) { Text("Band karo") }
            }
        )
    }

    if (showProfileDialog) {
        val totalProblems = NotebookAndChallengeCatalog.challenges.size +
            CareerAndWellnessCatalog.leetCodeAndHackerRankProblems.size
        AlertDialog(
            onDismissRequest = { showProfileDialog = false },
            title = { Text("Account & Display") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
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
                        text = "Modules: ${profile?.completedTopicIds?.size ?: 0}/${CurriculumCatalog.topics.size} • Problems Solved: ${profile?.solvedChallengeIds?.size ?: 0}/$totalProblems",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    // Professional profile card (Naukri/LinkedIn jaisa) — user bhare, wahi share ho
                    val profContext = androidx.compose.ui.platform.LocalContext.current
                    val profPrefs = androidx.compose.runtime.remember {
                        profContext.getSharedPreferences("df_profile", android.content.Context.MODE_PRIVATE)
                    }
                    var profHeadline by rememberSaveable { mutableStateOf(profPrefs.getString("headline", "Data Science Student") ?: "Data Science Student") }
                    var profSkills by rememberSaveable { mutableStateOf(profPrefs.getString("skills", "") ?: "") }
                    var profGoal by rememberSaveable { mutableStateOf(profPrefs.getString("goal", "") ?: "") }
                    var profProject by rememberSaveable { mutableStateOf(profPrefs.getString("project", "") ?: "") }
                    Text("Mera Profile Card", style = MaterialTheme.typography.titleSmall)
                    Text(
                        "Certificate ke liye profile share karein — Plans me Premium/Pro lene ke baad certificate par yahi naam aur tumhari progress aayegi. Certificate self-progress ka saboot hai, degree nahi.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = profHeadline,
                        onValueChange = { profHeadline = it; profPrefs.edit().putString("headline", it).apply() },
                        label = { Text("Headline — jaise Data Science Student") },
                        modifier = Modifier.fillMaxWidth(), singleLine = true
                    )
                    OutlinedTextField(
                        value = profSkills,
                        onValueChange = { profSkills = it; profPrefs.edit().putString("skills", it).apply() },
                        label = { Text("Skills — Python, SQL, DSA") },
                        modifier = Modifier.fillMaxWidth(), singleLine = true
                    )
                    OutlinedTextField(
                        value = profProject,
                        onValueChange = { profProject = it; profPrefs.edit().putString("project", it).apply() },
                        label = { Text("Sabse achha project") },
                        modifier = Modifier.fillMaxWidth(), singleLine = true
                    )
                    OutlinedTextField(
                        value = profGoal,
                        onValueChange = { profGoal = it; profPrefs.edit().putString("goal", it).apply() },
                        label = { Text("Career lakshya") },
                        modifier = Modifier.fillMaxWidth(), singleLine = true
                    )
                    OutlinedButton(
                        onClick = {
                            val shareText = buildString {
                                appendLine(profile?.displayName ?: userDisplayName)
                                appendLine(profHeadline)
                                appendLine("XP: ${profile?.xp ?: 0} · Modules: ${profile?.completedTopicIds?.size ?: 0}/${CurriculumCatalog.topics.size} · Problems Solved: ${profile?.solvedChallengeIds?.size ?: 0}/$totalProblems")
                                if (profSkills.isNotBlank()) appendLine("Skills: $profSkills")
                                if (profProject.isNotBlank()) appendLine("Project: $profProject")
                                if (profGoal.isNotBlank()) appendLine("Lakshya: $profGoal")
                                appendLine("Certificate ke liye ye profile share kiya hai — naam/progress certificate par aayega (Premium/Pro Plans).")
                                append("DataForge par seekh raha hu — From Learning to Engineering")
                            }
                            val sendIntent = android.content.Intent(android.content.Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(android.content.Intent.EXTRA_TEXT, shareText)
                            }
                            runCatching {
                                profContext.startActivity(
                                    android.content.Intent.createChooser(sendIntent, "Profile share karo")
                                )
                            }
                        },
                        modifier = Modifier.fillMaxWidth().testTag("share_profile_button")
                    ) { Text("Profile share karo") }
                    // Meri bheji khabar — Verified / Unverified nishan ke saath, sirf khud ko
                    var myNewsText by rememberSaveable { mutableStateOf("Meri bheji khabar load ho rahi hai…") }
                    androidx.compose.runtime.LaunchedEffect(Unit) {
                        val uid = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.uid
                        myNewsText = if (uid == null) {
                            "Sign in karne par tumhari bheji khabar yahan Verified / Jaanch me nishan ke saath dikhegi."
                        } else {
                            runCatching {
                                val docs = dataForgeFirestore(profContext)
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
                    Text("Meri bheji khabar", style = MaterialTheme.typography.titleSmall)
                    Text(myNewsText, style = MaterialTheme.typography.bodySmall)
                    var historyText by rememberSaveable { mutableStateOf("History load ho rahi hai…") }
                    androidx.compose.runtime.LaunchedEffect(Unit) {
                        val uid = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.uid
                        historyText = if (uid == null) {
                            "Sign in karne par tumhari activity history yahan dikhegi."
                        } else {
                            runCatching {
                                val db = dataForgeFirestore(profContext)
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
                    Text("Meri History", style = MaterialTheme.typography.titleSmall)
                    Text(
                        "Jo tumne app me kiya, samay ke saath. AI sawal ka text history me nahi rakha jata.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(historyText, style = MaterialTheme.typography.bodySmall)
                    Text(
                        "Share me email, password ya AI sawal kabhi nahi jata. Bina tumhare dabaye kuch share nahi hota.",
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
                            Text(if (isDarkTheme) "Light / Eye Comfort" else "Dark / Eye Comfort")
                        }
                        OutlinedButton(
                            onClick = onResetZoom,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Zoom $zoomPercent%")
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
                            Text(if (effectiveOwnerMode) "Switch to User Mode" else "Open Owner Mode")
                        }
                    }
                    Button(
                        onClick = {
                            showProfileDialog = false
                            showProgressReport = true
                        },
                        modifier = Modifier.fillMaxWidth().testTag("open_progress_report_button")
                    ) {
                        Text("⭐ Meri Progress Report")
                    }
                    OutlinedButton(
                        onClick = { showProfileDialog = false; showHackathonDemo = true },
                        modifier = Modifier.fillMaxWidth().testTag("hackathon_demo_button")
                    ) {
                        Text("Hackathon Demo (2 min, offline)")
                    }
                    OutlinedButton(
                        onClick = { showProfileDialog = false; currentTab = MainTab.PLANS },
                        modifier = Modifier.fillMaxWidth().testTag("open_plans_button")
                    ) {
                        Text("Plans aur Certificate dekho")
                    }
                    OutlinedButton(
                        onClick = { showProfileDialog = false; showHelpDialog = true },
                        modifier = Modifier.fillMaxWidth().testTag("help_feedback_button")
                    ) {
                        Text("Help & Feedback")
                    }
                    OutlinedButton(
                        onClick = {
                            showProfileDialog = false
                            showDeleteDataDialog = true
                        },
                        modifier = Modifier.fillMaxWidth().testTag("delete_my_data_button")
                    ) {
                        Text("Delete My Data")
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
                    Text("Sign Out")
                }
            },
            dismissButton = {
                TextButton(onClick = { showProfileDialog = false }) {
                    Text("Close")
                }
            }
        )
    }

    if (showHelpDialog) {
        val helpContext = androidx.compose.ui.platform.LocalContext.current
        AlertDialog(
            onDismissRequest = { showHelpDialog = false },
            title = { Text("Help & Feedback") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("Koi galti mile ya sujhaav ho to hume email karo, hum wahi dekh kar sudhaar karte hain. GitHub kholne ki zaroorat nahi.")
                    Text("Contact Us: live79584@gmail.com", style = MaterialTheme.typography.bodyMedium)
                    Text(
                        "Aam sawaal: Premium Plans section se UPI ke baad activate hota hai, core learning free hai. Wanda internet ho to online chat karti hai, na ho to offline gyaan se jawab deti hai.",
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
                                    android.net.Uri.parse("mailto:live79584@gmail.com?subject=DataForge%20Feedback")
                                )
                            )
                        }
                    },
                    modifier = Modifier.testTag("help_email_button")
                ) { Text("Email bhejo") }
            },
            dismissButton = {
                TextButton(onClick = { showHelpDialog = false }) { Text("Close") }
            }
        )
    }

    if (showDeleteDataDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDataDialog = false },
            title = { Text("Delete my data?") },
            text = {
                Text(
                    "This permanently deletes your profile, XP, quiz attempts, roadmap, " +
                        "interview reports and activity logs, then signs you out. " +
                        "Public research posts you published will remain; see PRIVACY.md. " +
                        "This cannot be undone."
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showDeleteDataDialog = false
                        viewModel.deleteMyData {
                            signOutUser(credentialManager = credentialManager, scope = scope)
                        }
                    },
                    modifier = Modifier.testTag("confirm_delete_my_data_button")
                ) { Text("Delete permanently") }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDataDialog = false }) { Text("Cancel") }
            }
        )
    }
}


@Composable
private fun SectionNavRow(currentTab: MainTab, onSelect: (MainTab) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        MainTab.entries.forEach { tab ->
            val selected = currentTab == tab
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(999.dp))
                    .background(
                        if (selected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surfaceContainerLow
                    )
                    .selectable(selected = selected, role = Role.Tab) { onSelect(tab) }
                    .padding(horizontal = 14.dp, vertical = 9.dp)
                    .testTag("nav_tab_${tab.route}"),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                        contentDescription = tab.label,
                        modifier = Modifier.size(17.dp),
                        tint = if (selected) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = tab.label,
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                        ),
                        color = if (selected) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
private fun PlansSection(onOpenProfile: () -> Unit, onOpenHelp: () -> Unit, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var payPlan by rememberSaveable { mutableStateOf("Premium ₹199") }
    var payEmail by rememberSaveable { mutableStateOf("") }
    var payTxn by rememberSaveable { mutableStateOf("") }
    fun openUpi(amount: Int, planName: String) {
        payPlan = planName
        val uri = Uri.parse("upi://pay?pa=shuklakrishraj@nyes&pn=KRISHRAJ%20SHUKLA&am=" + amount + "&cu=INR&tn=DataForge%20" + planName.substringBefore(" "))
        try {
            context.startActivity(Intent(Intent.ACTION_VIEW, uri))
        } catch (e: Exception) {
            Toast.makeText(context, "UPI app nahi mila. Website par QR scan karo ya UPI ID copy karke bhejo.", Toast.LENGTH_LONG).show()
        }
    }
    Column(
        modifier = modifier.verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text("Plans", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(
            "Core learning hamesha free hai. Premium/Pro me planner, analytics, offline pack aur certificate jaise saboot wale tools milte hain.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        listOf(
            Triple("Free ₹0", "Learn, Practice, Career, Refreshment, AI Helper, News, Hackathon aur Help — core learning free.", "Hamesha free"),
            Triple("Premium ₹199", "Weekly planner, DSA analytics, offline pack aur Progress Certificate.", "Certificate ke liye profile share karo"),
            Triple("Pro ₹499", "Premium sab kuch + Field Lab deep playbooks aur evaluation checklist.", "Gehri engineering soch ke liye")
        ).forEach { (title, body, note) ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(body, style = MaterialTheme.typography.bodyMedium)
                    Text(note, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                    if (title.startsWith("Premium")) {
                        Button(onClick = { openUpi(199, "Premium ₹199") }, modifier = Modifier.fillMaxWidth()) { Text("UPI se Premium ₹199 bhejo") }
                    }
                    if (title.startsWith("Pro")) {
                        Button(onClick = { openUpi(499, "Pro ₹499") }, modifier = Modifier.fillMaxWidth()) { Text("UPI se Pro ₹499 bhejo") }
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
                Text("Payment ke baad transaction ID bhejo", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    "UPI button se app khulega, rakam bhari milegi. Bhugtan se pehle naam jaanch lena — KRISHRAJ SHUKLA dikhna chahiye. Laptop par ho to website Plans me QR scan karo. Payment ke baad apna email aur transaction / UTR ID yahan se owner ko bhejo; owner jaanch karke activation code email karega. Nakli checkout nahi, asal manual UPI raasta hai.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text("UPI ID: shuklakrishraj@nyes", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("Ye ID apne UPI app me daal kar bhi Premium ₹199 / Pro ₹499 bhej sakte ho. Naam KRISHRAJ SHUKLA jaanch lena.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                OutlinedButton(onClick = {
                    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    cm.setPrimaryClip(ClipData.newPlainText("DataForge UPI", "shuklakrishraj@nyes"))
                    Toast.makeText(context, "UPI ID copy ho gayi. Naam KRISHRAJ SHUKLA jaanch kar bhejo.", Toast.LENGTH_LONG).show()
                }, modifier = Modifier.fillMaxWidth()) { Text("UPI ID copy karo") }
                OutlinedTextField(value = payPlan, onValueChange = { payPlan = it }, label = { Text("Plan") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(value = payEmail, onValueChange = { payEmail = it }, label = { Text("Tumhara email (activation code yahi aayega)") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                OutlinedTextField(value = payTxn, onValueChange = { payTxn = it }, label = { Text("UPI transaction / UTR ID") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                Button(onClick = {
                    if (!payEmail.contains("@") || payTxn.trim().length < 6) {
                        Toast.makeText(context, "Sahi email aur transaction ID likho.", Toast.LENGTH_LONG).show()
                    } else {
                        val subject = Uri.encode("DataForge " + payPlan + " activation — transaction " + payTxn.trim())
                        val bodyText = Uri.encode("Namaste,\n\nMaine DataForge " + payPlan + " ke liye UPI payment kiya hai.\nMera email: " + payEmail.trim() + "\nUPI transaction / UTR ID: " + payTxn.trim() + "\n\nKripya jaanch karke activation code isi email par bhej dijiye.\nDhanyavaad.")
                        try {
                            context.startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:krishrajshukla@gmail.com?subject=" + subject + "&body=" + bodyText)))
                        } catch (e: Exception) {
                            Toast.makeText(context, "Email app nahi mila. Help & Feedback se sampark karo.", Toast.LENGTH_LONG).show()
                        }
                    }
                }, modifier = Modifier.fillMaxWidth()) { Text("Owner ko email bhejo") }
            }
        }
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            color = MaterialTheme.colorScheme.surfaceVariant,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Certificate kaise milega?", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(
                    "1) Mera Profile bhar kar share karo. 2) Premium/Pro Plans lo — payment manual UPI se hota hai, owner jaanch karke activation deta hai, auto-activation ka jhooth nahi. 3) Certificate par tumhara naam aur progress aayegi. Ye self-progress certificate hai, kisi university/company ki degree nahi — nakli certificate hum nahi banate.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Button(onClick = onOpenProfile, modifier = Modifier.fillMaxWidth()) { Text("Mera Profile kholo") }
                OutlinedButton(onClick = onOpenHelp, modifier = Modifier.fillMaxWidth()) { Text("Payment me madad chahiye? Help & Feedback") }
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
        Text("Help & Feedback", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(
            "Koi galti mile ya sujhaav ho to hume email karo, hum wahi dekh kar sudhaar karte hain. GitHub kholne ki zaroorat nahi.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text("Contact Us: live79584@gmail.com", style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
        Text(
            "Aam sawaal: Premium Plans section se manual UPI ke baad activate hota hai, core learning free hai. Certificate ke liye pehle profile share karo — naam/progress certificate par aayega. Wanda internet ho to online chat karti hai, na ho to offline gyaan se jawab deti hai.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Button(
            onClick = {
                runCatching {
                    context.startActivity(
                        android.content.Intent(
                            android.content.Intent.ACTION_SENDTO,
                            android.net.Uri.parse("mailto:live79584@gmail.com?subject=DataForge%20Feedback")
                        )
                    )
                }
            },
            modifier = Modifier.fillMaxWidth().testTag("help_section_email_button")
        ) { Text("Email bhejo") }
        OutlinedButton(onClick = onOpenPlans, modifier = Modifier.fillMaxWidth()) { Text("Plans dekho") }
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
            text = label,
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
    val pulse = rememberBreathingScale(enabled = true)
    val press = rememberPressScale(interaction)
    ExtendedFloatingActionButton(
        onClick = onClick,
        interactionSource = interaction,
        containerColor = com.example.ui.screens.wandaColorFor(themeMode),
        contentColor = androidx.compose.ui.graphics.Color.White,
        icon = { Text("🕵️‍♀️", fontSize = 22.sp) },
        text = { Text("Wanda") },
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
        modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        scene.forEachIndexed { i, emoji ->
            val lift = if (i % 2 == 0) bob.value else 1f - bob.value
            Text(
                emoji,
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
private fun WelcomeScreen(stage: Int, lang: String, onLangChange: (String) -> Unit, onExplore: () -> Unit, onStart: () -> Unit) {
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
    var botGateOpen by rememberSaveable { mutableStateOf(false) }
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
                "DF",
                style = MaterialTheme.typography.displayLarge,
                color = colors[index % colors.size],
                fontWeight = FontWeight.Black,
                modifier = Modifier.graphicsLayer { alpha = logoAlpha }
            )
            Spacer(modifier = Modifier.height(12.dp))
            if (stage == 0) {
                Text("Welcome to DataForge", style = MaterialTheme.typography.headlineLarge, color = MaterialTheme.colorScheme.onBackground)
                val hour = java.util.Calendar.getInstance().get(java.util.Calendar.HOUR_OF_DAY)
                val greeting = when (lang) {
                    "english" -> (if (hour < 12) "Good morning" else if (hour < 17) "Good afternoon" else "Good evening") +
                        ", sir/ma'am. Welcome to DataForge, where small daily effort is forged into a career. Let us take today's first step."
                    "hindi" -> (if (hour < 12) "सुप्रभात" else if (hour < 17) "शुभ दोपहर" else "शुभ संध्या") +
                        ", सर/मैम। DataForge में आपका स्वागत है — जहाँ रोज़ की छोटी मेहनत career में ढलती है। आइए, आज का पहला कदम लेते हैं।"
                    else -> (if (hour < 12) "Good morning" else if (hour < 17) "Good afternoon" else "Good evening") +
                        ", sir/ma'am. Aapka swagat hai DataForge me — jahan roz ki chhoti mehnat career me dhalti hai. Aaiye, aaj ka pehla kadam lete hain."
                }
                Text(
                    greeting,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.secondary,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text("Bhasha / Language", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onBackground)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("hinglish" to "Hinglish", "hindi" to "Hindi", "english" to "English").forEach { (code, label) ->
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
                        ) { Text(label, fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium) }
                    }
                }
                Text(
                    "Engineer ne engineer ke liye banaya hai",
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
                            LegendPhoto(legend = legend, sizeDp = 104)
                            Text(legend.name, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onBackground, textAlign = TextAlign.Center)
                            Text(welcomeLines[legend.id] ?: legend.field, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
                            LegendCreditText(
                                legend = legend,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
                if (!botGateOpen) {
                    Button(
                        onClick = { botGateOpen = true; botIssuedAt = System.currentTimeMillis() },
                        modifier = Modifier.fillMaxWidth().testTag("welcome_explore_button")
                    ) {
                        Text("Explore DataForge")
                    }
                    Text(
                        "Explore dabane par bot jaanch hogi — \u201cI am not a robot\u201d tick aur chhota sa sum. Seedha andar nahi, pehle jaanch.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                } else {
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
                                    onCheckedChange = { botTick = it; botMsg = null },
                                    modifier = Modifier.testTag("welcome_not_robot_tick")
                                )
                                Text(
                                    "I am not a robot",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.weight(1f))
                                Text("🛡️", fontSize = 24.sp)
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedTextField(
                                    value = botInput,
                                    onValueChange = { botInput = it.filter { ch -> ch.isDigit() }.take(3); botMsg = null },
                                    label = { Text("Sum: $botLabel = ?") },
                                    singleLine = true,
                                    keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                                        keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
                                    ),
                                    modifier = Modifier.weight(1f).testTag("welcome_bot_sum_input")
                                )
                                Button(
                                    onClick = {
                                        val elapsed = System.currentTimeMillis() - botIssuedAt
                                        when {
                                            botLockLeft > 0 -> botMsg = "Ruko, $botLockLeft second baki hain."
                                            !botTick -> botMsg = "Pehle \u201cI am not a robot\u201d par tick karo."
                                            elapsed < 900L -> {
                                                botFails++
                                                botMsg = "Bahut tez jawab — bot jaisi gati lagi. ($botFails/3)"
                                                if (botFails >= 3) botLockedUntil = System.currentTimeMillis() + minOf(120, 30 * (1 shl (botFails - 3))) * 1000L
                                                botSeed = kotlin.random.Random.nextInt(1000, 99999); botTick = false; botInput = ""; botIssuedAt = System.currentTimeMillis()
                                            }
                                            botInput.trim().toIntOrNull() == botAnswer -> onExplore()
                                            else -> {
                                                botFails++
                                                botMsg = "Sum ka jawab galat hai. Naya sum diya hai. ($botFails/3)"
                                                if (botFails >= 3) botLockedUntil = System.currentTimeMillis() + minOf(120, 30 * (1 shl (botFails - 3))) * 1000L
                                                botSeed = kotlin.random.Random.nextInt(1000, 99999); botTick = false; botInput = ""; botIssuedAt = System.currentTimeMillis()
                                            }
                                        }
                                    },
                                    enabled = botLockLeft == 0,
                                    modifier = Modifier.height(52.dp).testTag("welcome_bot_verify_button")
                                ) { Text("Verify karo") }
                            }
                            if (botLockLeft > 0) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    "⏳ Bahut galat koshish ho gayi. $botLockLeft second ruko, phir naya sum milega.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                            if (botMsg != null) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(botMsg!!, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                "Ye jaanch casual bots ko rokti hai. Asal suraksha Firebase App Check aur rules se aati hai — imaandari se.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            } else {
                Text(
                    "Welcome to Legend Organizational Unit",
                    style = MaterialTheme.typography.headlineMedium,
                    color = colors[0],
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    "The Web Platform Designed for Engineers",
                    style = MaterialTheme.typography.headlineSmall,
                    color = colors[3],
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(28.dp))
                Button(onClick = onStart, modifier = Modifier.fillMaxWidth().testTag("welcome_start_button")) {
                    Text("Explore Now")
                }
            }
            Spacer(modifier = Modifier.height(28.dp))
            Text(
                "Developed and Designed by Krishraj Shukla — ek student engineer, tumhaare jaise doston ke liye ☕",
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
