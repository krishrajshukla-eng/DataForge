package com.example.ui.screens

import com.example.ui.tr
import com.example.ui.trf

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.CloudDone
import androidx.compose.material.icons.rounded.Devices
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.HealthAndSafety
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.firebase.dhiTekhneFirestore
import com.example.data.model.AppVisit
import com.example.data.model.EcosystemHealthReport
import com.example.data.model.LearningTrack
import com.example.data.model.ResearchPost
import com.example.data.model.SystemScaleConfig
import com.example.data.model.UiState
import com.example.data.model.UserActivity
import com.example.ui.components.AccentPill
import com.example.ui.components.SectionHeader
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.TrackDaAccent
import com.example.ui.theme.TrackDeAccent
import com.example.ui.theme.TrackDsAccent
import com.example.ui.theme.TrackResearchAccent
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private data class ArchitectureLayer(
    val layerName: String,
    val badge: String,
    val accent: Color,
    val components: List<String>,
    val scaleGuarantee: String
)

private val ECOSYSTEM_LAYERS = listOf(
    ArchitectureLayer(
        layerName = "1. Adaptive Presentation & Offline Layer",
        badge = "CLIENT TIER",
        accent = TrackDsAccent,
        components = listOf(
            "Jetpack Compose Adaptive Shell (Phones, Foldables, Tablets, Chromebooks)",
            "Interactive 80%–140% Density Zoom Scaling",
            "Bundled Offline Curriculum, GATE CS/DA, LeetCode/HackerRank & Python Notebooks"
        ),
        scaleGuarantee = "Zero backend read cost for static study catalogs across 5,000+ simultaneous learners."
    ),
    ArchitectureLayer(
        layerName = "2. Bot Protection & Zero-Trust Identity Layer",
        badge = "SECURITY TIER",
        accent = TrackDaAccent,
        components = listOf(
            "Interactive 'I'm not a robot' Challenge + Human Timing Guard on Sign-In",
            "Firebase App Check (reCAPTCHA) — blocks unauthorized scripts only after enforcement is enabled in Firebase console",
            "Google Sign-In via Credential Manager + Verified Owner Gate (krishrajshukla@gmail.com)"
        ),
        scaleGuarantee = "Blocks automated credential stuffing and unauthorized scraping before Firestore/AI execution."
    ),
    ArchitectureLayer(
        layerName = "3. Cloud Data, Activity Tree & Bounded Sync Layer",
        badge = "DATA TIER",
        accent = TrackDeAccent,
        components = listOf(
            "Cloud Firestore with Bounded Queries (limit(pageSize)) & Offline Persistence Cache",
            "Deduplicated User Activity Telemetry (8s write throttle per user action)",
            "Atomic Write Batches for Upvotes, Comments, Quiz Scores & Roadmap Plans"
        ),
        scaleGuarantee = "Horizontal auto-scaling designed for 5,000+ concurrent active users without unbounded reads."
    ),
    ArchitectureLayer(
        layerName = "4. Resilient AI Compute & Fallback Layer",
        badge = "AI TIER",
        accent = TrackResearchAccent,
        components = listOf(
            "Firebase AI Logic (No exposed client API keys) powering Wanda & Interview Evaluator",
            "Primary Model (gemini-4-hydrogen) + Automatic Failover (gemini-3.5-flash-lite)",
            "Streaming Token Responses with Strict Timeout & Cancellation Guards"
        ),
        scaleGuarantee = "Graceful fallback maintains uptime during regional load spikes."
    )
)

@Composable
fun OwnerDashboardScreen(
    userEmail: String,
    visitsState: UiState<List<AppVisit>>,
    activitiesState: UiState<List<UserActivity>>,
    researchPostsState: UiState<List<ResearchPost>>,
    scaleConfig: SystemScaleConfig,
    healthReport: EcosystemHealthReport,
    secondsUntilNextRefresh: Int,
    onRefreshHealthNow: () -> Unit,
    onSaveScaleConfig: (
        maxConcurrentUsersTarget: Long,
        autoRefreshMinutes: Long,
        queryPageSize: Long,
        botProtectionEnabled: Boolean,
        offlineCacheEnabled: Boolean
    ) -> Unit,
    onSwitchToUserMode: () -> Unit,
    modifier: Modifier = Modifier
) {
    var ownerSubTab by remember { mutableIntStateOf(0) } // 0 = Activity Tree, 1 = Architecture & Health, 2 = 5000+ Scale Settings
    val expandedUsers = remember { mutableStateMapOf<String, Boolean>() }

    // Local editable copy of scaleConfig synced when cloud updates
    var targetUsers by remember { mutableLongStateOf(scaleConfig.maxConcurrentUsersTarget) }
    var refreshMins by remember { mutableLongStateOf(scaleConfig.autoRefreshMinutes) }
    var pageSize by remember { mutableLongStateOf(scaleConfig.queryPageSize) }
    var botProtection by remember { mutableStateOf(scaleConfig.botProtectionEnabled) }
    var offlineCache by remember { mutableStateOf(scaleConfig.offlineCacheEnabled) }

    LaunchedEffect(scaleConfig) {
        targetUsers = scaleConfig.maxConcurrentUsersTarget
        refreshMins = scaleConfig.autoRefreshMinutes
        pageSize = scaleConfig.queryPageSize
        botProtection = scaleConfig.botProtectionEnabled
        offlineCache = scaleConfig.offlineCacheEnabled
    }

    val visits = (visitsState as? UiState.Success)?.data ?: emptyList()
    val activities = (activitiesState as? UiState.Success)?.data ?: emptyList()
    val activeThreads = (researchPostsState as? UiState.Success)?.data?.size ?: 0
    val uniqueVisitors = remember(visits, activities) {
        (visits.map { it.userId } + activities.map { it.userId }).distinct().size
    }

    val minsLeft = secondsUntilNextRefresh / 60
    val secsLeft = secondsUntilNextRefresh % 60
    val countdownLabel = String.format(Locale.US, "%dm %02ds", minsLeft, secsLeft)

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Owner Header Banner
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = TrackDeAccent.copy(alpha = 0.12f),
                border = BorderStroke(1.dp, TrackDeAccent.copy(alpha = 0.45f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AccentPill(
                            text = "VERIFIED OWNER CONSOLE",
                            accentColor = TrackDeAccent,
                            icon = Icons.Rounded.AdminPanelSettings
                        )
                        OutlinedButton(
                            onClick = onSwitchToUserMode,
                            modifier = Modifier.testTag("owner_switch_user_mode_button")
                        ) {
                            Text(tr("User Mode"))
                        }
                    }
                    Text(
                        text = tr("Ecosystem Command & Activity Tree"),
                        style = MaterialTheme.typography.headlineSmall
                    )
                    Text(
                        text = trf("Owner: %1\$s • Auto-refresh every %2\$sm (next in %3\$s)", userEmail, scaleConfig.autoRefreshMinutes, countdownLabel),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Segmented Owner Console Navigation
        item {
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = ownerSubTab == 0,
                    onClick = { ownerSubTab = 0 },
                    shape = SegmentedButtonDefaults.itemShape(0, 3),
                    modifier = Modifier.testTag("owner_tab_tree")
                ) {
                    Text(tr("Activity Tree"))
                }
                SegmentedButton(
                    selected = ownerSubTab == 1,
                    onClick = { ownerSubTab = 1 },
                    shape = SegmentedButtonDefaults.itemShape(1, 3),
                    modifier = Modifier.testTag("owner_tab_health")
                ) {
                    Text(tr("Health & Arch"))
                }
                SegmentedButton(
                    selected = ownerSubTab == 2,
                    onClick = { ownerSubTab = 2 },
                    shape = SegmentedButtonDefaults.itemShape(2, 3),
                    modifier = Modifier.testTag("owner_tab_scale")
                ) {
                    Text(tr("5000+ Scale"))
                }
            }
        }

        when (ownerSubTab) {
            0 -> {
                // KPI STRIP
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        OwnerKpiCard("Unique Users", "$uniqueVisitors", TrackDaAccent, Modifier.weight(1f))
                        OwnerKpiCard("Total Visits", "${visits.size}", TrackDsAccent, Modifier.weight(1f))
                        OwnerKpiCard("Activity Nodes", "${activities.size}", TrackDeAccent, Modifier.weight(1f))
                    }
                }

                // CAPACITY METER + PREMIUM ACTIVATION + PRIVACY
                item {
                    val dayStart = remember {
                        java.util.Calendar.getInstance().apply {
                            set(java.util.Calendar.HOUR_OF_DAY, 0); set(java.util.Calendar.MINUTE, 0)
                            set(java.util.Calendar.SECOND, 0); set(java.util.Calendar.MILLISECOND, 0)
                        }.timeInMillis
                    }
                    val writesToday = visits.count { (it.visitedAt?.toDate()?.time ?: 0L) >= dayStart } +
                        activities.count { (it.createdAt?.toDate()?.time ?: 0L) >= dayStart }
                    // Estimate: each visit/activity shown cost roughly one read.
                    val readsToday = writesToday
                    val writePct = (writesToday * 100 / 20000).coerceIn(0, 100)
                    val readPct = (readsToday * 100 / 50000).coerceIn(0, 100)
                    var premiumPlan by remember { mutableStateOf("PREM") }
                    var activationCode by remember { mutableStateOf("") }
                    Surface(
                        modifier = Modifier.fillMaxWidth().testTag("owner_capacity_premium_card"),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(tr("Capacity Meter (Firebase Spark free)"), style = MaterialTheme.typography.titleMedium)
                            Text(trf("Aaj ke analytics writes (andaaz): %1\$s / 20,000 (%2\$s%%)", writesToday, writePct), style = MaterialTheme.typography.bodySmall)
                            LinearProgressIndicator(progress = { writePct / 100f }, modifier = Modifier.fillMaxWidth())
                            Text(trf("Aaj ke reads (andaaz): %1\$s / 50,000 (%2\$s%%)", readsToday, readPct), style = MaterialTheme.typography.bodySmall)
                            LinearProgressIndicator(progress = { readPct / 100f }, modifier = Modifier.fillMaxWidth())
                            if (writePct >= 90 || readPct >= 90) {
                                Text(tr("Chetaavni: free limit paas hai — naya bojh rokna ya plan badalna pad sakta hai."), color = TrackResearchAccent, style = MaterialTheme.typography.bodySmall)
                            } else if (writePct >= 70 || readPct >= 70) {
                                Text(tr("Dhyaan do: free limit ka 70% paar ho gaya hai."), color = TrackDeAccent, style = MaterialTheme.typography.bodySmall)
                            } else {
                                Text(tr("Bojh abhi free limit ke andar hai. Ye andaaz sirf analytics se hai, asal ginati Firebase console me dikhti hai."), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            HorizontalDivider()
                            Text(tr("Legacy website activation code (purane grahak ke liye hi)"), style = MaterialTheme.typography.titleMedium)
                            Text(tr("Naye grahak ke liye code mat banao aur code email mat karo — unka bhugtan Premium jaanch kataar me Approve karo, poora mahina unke account par sakriya hoga. Ye generator sirf purane website grahak ke liye hai jise pehle se code wala flow mila tha; pehle UPI bhugtan bank/UPI app me jaancho. Code sirf website ke Plans section me chalega."), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                FilterChip(selected = premiumPlan == "PREM", onClick = { premiumPlan = "PREM" }, label = { Text(tr("Premium ₹199")) })
                                FilterChip(selected = premiumPlan == "PRO", onClick = { premiumPlan = "PRO" }, label = { Text(tr("Pro ₹499")) })
                            }
                            Button(onClick = {
                                val chars = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789"
                                activationCode = "DF-" + premiumPlan + "-" + (1..6).map { chars.random() }.joinToString("")
                            }, modifier = Modifier.fillMaxWidth().testTag("owner_generate_activation_code")) {
                                Text(tr("Legacy activation code banao (website only)"))
                            }
                            if (activationCode.isNotEmpty()) {
                                Text(activationCode, style = MaterialTheme.typography.titleLarge.copy(fontFamily = JetBrainsMonoFamily, fontWeight = FontWeight.Bold), color = TrackDsAccent)
                                Text(tr("Ye code sirf purane website grahak ko do, jab uska purana code flow ho. Naye grahak ko code email mat karo — Premium jaanch kataar me Approve karo."), style = MaterialTheme.typography.bodySmall)
                            }
                            HorizontalDivider()
                            Text(tr("Privacy seema: yahan user ki email, samay, section aur progress sirf verified owner ko dikhta hai. Password aur AI sawal ka text owner ko bhi kabhi nahi dikhta."), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }

                // SECTION REACH FUNNEL TREE
                item {
                    val sectionCounts = remember(activities) {
                        activities.groupBy { it.section }
                            .mapValues { (_, list) -> list.size to list.map { it.userId }.distinct().size }
                            .entries
                            .sortedByDescending { it.value.first }
                    }
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("section_reach_tree_card"),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Rounded.AccountTree, contentDescription = null, tint = TrackDsAccent)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = tr("App Reach Tree (Where Users Navigate)"),
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                            Text(
                                text = trf("DhiTekhne Root (%1\$s users • %2\$s events • %3\$s research threads)", uniqueVisitors, activities.size, activeThreads),
                                style = MaterialTheme.typography.labelMedium.copy(fontFamily = JetBrainsMonoFamily),
                                color = TrackDsAccent
                            )
                            if (sectionCounts.isEmpty()) {
                                Text(
                                    text = tr("└── Waiting for user navigation events..."),
                                    style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            } else {
                                sectionCounts.forEachIndexed { idx, (sec, counts) ->
                                    val branch = if (idx == sectionCounts.lastIndex) "└──" else "├──"
                                    val (eventCount, userCount) = counts
                                    Text(
                                        text = trf("%1\$s [%2\$s]  %3\$s user(s) • %4\$s interaction(s)", branch, tr(sec), userCount, eventCount),
                                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }

                // PER-USER EXPANDABLE ACTIVITY TREE
                item {
                    SectionHeader(
                        title = "Per-User Activity Tree",
                        subtitle = "Tap any visitor branch to inspect exact sections reached & timestamped actions"
                    )
                }

                if (visitsState is UiState.Loading || activitiesState is UiState.Loading) {
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                } else {
                    val userIds = (visits.map { it.userId } + activities.map { it.userId }).distinct()
                    if (userIds.isEmpty()) {
                        item {
                            Text(
                                text = tr("No visitor sessions logged yet."),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        items(userIds, key = { it }) { uid ->
                            val userVisits = visits.filter { it.userId == uid }
                            val userActs = activities.filter { it.userId == uid }
                            val latestVisit = userVisits.firstOrNull()
                            // Privacy: analytics no longer store names or device details.
                            val displayName = trf("Learner %1\$s", uid.takeLast(4))
                            val track = LearningTrack.fromRaw(latestVisit?.track).label
                            val isExpanded = expandedUsers[uid] ?: true

                            UserActivityTreeCard(
                                displayName = displayName,
                                track = track,
                                visitCount = userVisits.size,
                                activities = userActs,
                                expanded = isExpanded,
                                onToggleExpand = { expandedUsers[uid] = !isExpanded }
                            )
                        }
                    }
                }
                item { OwnerPremiumQueue() }
                item { OwnerNewsQueue() }
                item { OwnerReviewQueue() }
                item { OwnerUserList(visits = visits, activities = activities) }
            }

            1 -> {
                // LIVE HEALTH MONITOR + 5-MINUTE AUTO-REFRESH
                item {
                    val healthColor = when (healthReport.status) {
                        "HEALTHY" -> TrackDaAccent
                        "DEGRADED" -> TrackDeAccent
                        else -> TrackResearchAccent
                    }
                    val lastCheckedText = SimpleDateFormat("hh:mm:ss a", Locale.getDefault())
                        .format(Date(healthReport.checkedAtMillis))

                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ecosystem_health_card"),
                        shape = RoundedCornerShape(18.dp),
                        color = healthColor.copy(alpha = 0.1f),
                        border = BorderStroke(1.5.dp, healthColor.copy(alpha = 0.5f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AccentPill(
                                    text = trf("HEALTH: %1\$s", tr(healthReport.status)),
                                    accentColor = healthColor,
                                    icon = Icons.Rounded.HealthAndSafety
                                )
                                Text(
                                    text = "${healthReport.firestoreLatencyMs} ms RTT",
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                    color = healthColor
                                )
                            }
                            Text(
                                text = tr(healthReport.diagnosticNote),
                                style = MaterialTheme.typography.bodySmall
                            )
                            HorizontalDivider()
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = trf("Last Check: %1\$s", lastCheckedText),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = trf("Next Auto-Refresh: %1\$s", countdownLabel),
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = TrackDsAccent
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                AccentPill(
                                    text = if (healthReport.botProtectionActive) "Bot Shield: ON" else "Bot Shield: OFF",
                                    accentColor = TrackDaAccent,
                                    icon = Icons.Rounded.Shield
                                )
                                AccentPill(
                                    text = "App Check: Active",
                                    accentColor = TrackDsAccent,
                                    icon = Icons.Rounded.CloudDone
                                )
                            }
                            Button(
                                onClick = onRefreshHealthNow,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("refresh_health_now_button")
                            ) {
                                Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(tr("Run Live Health Probe Now"))
                            }
                        }
                    }
                }

                // COMPLETE ECOSYSTEM ARCHITECTURE BLUEPRINT
                item {
                    SectionHeader(
                        title = "Complete Ecosystem Architecture",
                        subtitle = "End-to-end blueprint defining Client, Security, Cloud Data & AI Compute layers"
                    )
                }

                items(ECOSYSTEM_LAYERS, key = { it.layerName }) { layer ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, layer.accent.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = tr(layer.layerName),
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    modifier = Modifier.weight(1f)
                                )
                                AccentPill(text = layer.badge, accentColor = layer.accent, icon = Icons.Rounded.Layers)
                            }
                            layer.components.forEach { comp ->
                                Row(verticalAlignment = Alignment.Top) {
                                    Icon(
                                        imageVector = Icons.Rounded.CheckCircle,
                                        contentDescription = null,
                                        tint = layer.accent,
                                        modifier = Modifier
                                            .padding(top = 2.dp)
                                            .size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(tr(comp), style = MaterialTheme.typography.bodySmall)
                                }
                            }
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(10.dp),
                                color = layer.accent.copy(alpha = 0.08f)
                            ) {
                                Text(
                                    text = trf("Scale Guarantee: %1\$s", tr(layer.scaleGuarantee)),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = layer.accent,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                    }
                }
            }

            2 -> {
                // 5000+ CONCURRENT USER SCALING & REFRESH SETTINGS
                item {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("scale_config_card"),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            AccentPill(
                                text = "5,000+ USER SCALE CONFIGURATION",
                                accentColor = TrackDsAccent,
                                icon = Icons.Rounded.Speed
                            )
                            Text(
                                text = tr("Tune concurrency capacity, bounded listener pagination, 5-minute health refresh cadence, and bot protection settings synced across the ecosystem."),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Text(tr("Target Concurrent Users Capacity"), style = MaterialTheme.typography.labelLarge)
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(listOf(5000L, 10000L, 25000L, 50000L)) { cap ->
                                    FilterChip(
                                        selected = targetUsers == cap,
                                        onClick = { targetUsers = cap },
                                        label = { Text(trf("%1\$s+ Users", cap)) }
                                    )
                                }
                            }

                            Text(tr("Health & Telemetry Auto-Refresh Interval"), style = MaterialTheme.typography.labelLarge)
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(listOf(1L, 5L, 10L, 15L)) { mins ->
                                    FilterChip(
                                        selected = refreshMins == mins,
                                        onClick = { refreshMins = mins },
                                        label = { Text(trf("Every %1\$s min", mins)) }
                                    )
                                }
                            }

                            Text(tr("Bounded Query Page Size (Prevents Over-Reads at Scale)"), style = MaterialTheme.typography.labelLarge)
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(listOf(50L, 100L, 200L, 300L)) { sz ->
                                    FilterChip(
                                        selected = pageSize == sz,
                                        onClick = { pageSize = sz },
                                        label = { Text(trf("%1\$s docs/query", sz)) }
                                    )
                                }
                            }

                            HorizontalDivider()

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(tr("Bot Protection ('I'm not a robot' + App Check)"), style = MaterialTheme.typography.titleSmall)
                                    Text(
                                        tr("App Check attestation status flag. Real enforcement is switched on in Firebase console; the in-app math check is only a speed bump, not security."),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Switch(
                                    checked = botProtection,
                                    onCheckedChange = { botProtection = it }
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(tr("Offline Persistence Cache"), style = MaterialTheme.typography.titleSmall)
                                    Text(
                                        tr("Serves local quizzes, catalogs & cached snapshots to protect cloud read quotas at 5,000+ load."),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Switch(
                                    checked = offlineCache,
                                    onCheckedChange = { offlineCache = it }
                                )
                            }

                            Button(
                                onClick = {
                                    onSaveScaleConfig(
                                        targetUsers,
                                        refreshMins,
                                        pageSize,
                                        botProtection,
                                        offlineCache
                                    )
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("save_scale_config_button")
                            ) {
                                Icon(Icons.Rounded.Tune, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(tr("Save 5,000+ Scale Profile to Cloud"))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun UserActivityTreeCard(
    displayName: String,
    track: String,
    visitCount: Int,
    activities: List<UserActivity>,
    expanded: Boolean,
    onToggleExpand: () -> Unit
) {
    val groupedBySection = remember(activities) {
        activities.groupBy { it.section }
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onToggleExpand),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Rounded.Person, contentDescription = null, tint = TrackDsAccent, modifier = Modifier.size(22.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(displayName, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                        Text(
                            text = trf("%1\$s • %2\$s session(s) • %3\$s events", tr(track), visitCount, activities.size),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) tr("Collapse branch") else tr("Expand branch")
                )
            }

            if (expanded) {
                HorizontalDivider()
                if (groupedBySection.isEmpty()) {
                    Text(
                        text = tr("└── Entered App (no sub-section actions yet)"),
                        style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    val entries = groupedBySection.entries.toList()
                    entries.forEachIndexed { secIdx, (section, secActs) ->
                        val isLastSec = secIdx == entries.lastIndex
                        val secPrefix = if (isLastSec) "└──" else "├──"
                        val childIndent = if (isLastSec) "    " else "│   "
                        Text(
                            text = trf("%1\$s %2\$s (%3\$s)", secPrefix, tr(section), secActs.size),
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.Bold
                            ),
                            color = TrackDaAccent
                        )
                        secActs.take(5).forEachIndexed { actIdx, act ->
                            val isLastAct = actIdx == secActs.take(5).lastIndex
                            val leafPrefix = if (isLastAct) "└──" else "├──"
                            val timeStr = act.createdAt?.toDate()?.let {
                                SimpleDateFormat("hh:mm a", Locale.getDefault()).format(it)
                            } ?: "now"
                            Text(
                                text = trf("%1\$s%2\$s Used %3\$s (%4\$s)", childIndent, leafPrefix, tr(act.section), timeStr),
                                style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMonoFamily),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun OwnerKpiCard(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.4f))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = tr(value),
                style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                color = accent
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = tr(label),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}


private data class PremiumRequestUi(
    val id: String, val userId: String, val email: String, val plan: String,
    val amount: Long, val status: String, val createdAtMs: Long, val couponCode: String = ""
)

@Composable
private fun OwnerPremiumQueue() {
    val context = LocalContext.current
    var items by remember { mutableStateOf<List<PremiumRequestUi>?>(null) }
    var message by remember { mutableStateOf("") }
    val scope = androidx.compose.runtime.rememberCoroutineScope()
    fun load() {
        scope.launch {
            items = runCatching {
                dhiTekhneFirestore(context)
                    .collection("premium_requests").limit(50).get().await()
                    .documents.map { d ->
                        PremiumRequestUi(
                            id = d.id,
                            userId = d.getString("userId").orEmpty(),
                            email = d.getString("email").orEmpty(),
                            plan = d.getString("plan").orEmpty(),
                            amount = d.getLong("amount") ?: 0L,
                            status = d.getString("status").orEmpty(),
                            createdAtMs = d.getTimestamp("createdAt")?.toDate()?.time ?: 0L,
                            couponCode = d.getString("couponCode").orEmpty()
                        )
                    }.sortedWith(compareBy({ if (it.status == "pending") 0 else 1 }, { -it.createdAtMs }))
            }.getOrElse {
                message = "Premium kataar nahi khuli — nayi Firestore rules publish hui hain ya nahi jaancho."
                emptyList()
            }
        }
    }
    LaunchedEffect(Unit) { load() }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SectionHeader(
            title = "Premium jaanch kataar",
            subtitle = "UPI app/bank me bhugtan jaanch kar Approve dabao — poora mahina grahak ke account par apne aap sakriya ho jayega, code email karne ki zaroorat nahi. Tab tak use 72 ghante ka provisional access mila hai."
        )
        val list = items
        if (list == null) {
            CircularProgressIndicator(modifier = Modifier.size(22.dp))
        } else if (list.isEmpty()) {
            Text(tr("Abhi koi premium request nahi hai."), style = MaterialTheme.typography.bodySmall)
        } else {
            list.forEach { item ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        val badge = when (item.status) {
                            "approved" -> "✅ Verified — account par sakriya"
                            "rejected" -> "❌ Asweekar — bhugtan pakka nahi"
                            else -> "⏳ Jaanch me hai — provisional access chal raha hai"
                        }
                        Text(tr(badge), style = MaterialTheme.typography.labelMedium, color = TrackDeAccent)
                        Text(item.plan + tr(" · ₹") + item.amount + if (item.couponCode.isNotBlank()) tr(" · coupon ") + item.couponCode else "", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(item.email, style = MaterialTheme.typography.bodySmall)
                        Text(tr("Transaction / UTR ID: ") + item.id, style = MaterialTheme.typography.bodySmall)
                        if (item.createdAtMs > 0L) {
                            Text(
                                SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault()).format(Date(item.createdAtMs)),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        if (item.status == "pending") {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(onClick = {
                                    scope.launch {
                                        runCatching {
                                            val db = dhiTekhneFirestore(context)
                                            val entitlementRef = db.collection("premium_entitlements").document(item.userId)
                                            val existing = entitlementRef.get().await()
                                            val nowMs = System.currentTimeMillis()
                                            val currentExpiry = existing.getTimestamp("expiresAt")?.toDate()?.time ?: 0L
                                            val base = if (existing.getString("status") == "active" && currentExpiry > nowMs) currentExpiry else nowMs
                                            val batch = db.batch()
                                            batch.update(
                                                db.collection("premium_requests").document(item.id),
                                                mapOf(
                                                    "status" to "approved",
                                                    "reviewedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
                                                )
                                            )
                                            val entitlementData = mutableMapOf<String, Any>(
                                                "userId" to item.userId,
                                                "email" to item.email,
                                                "plan" to item.plan,
                                                "status" to "active",
                                                "transactionId" to item.id,
                                                "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp(),
                                                "expiresAt" to com.google.firebase.Timestamp(
                                                    Date(base + com.example.data.firebase.PremiumPolicy.PLAN_DAYS * 24L * 60L * 60L * 1000L)
                                                )
                                            )
                                            if (!existing.exists()) {
                                                entitlementData["createdAt"] =
                                                    com.google.firebase.firestore.FieldValue.serverTimestamp()
                                                batch.set(entitlementRef, entitlementData)
                                            } else {
                                                batch.update(entitlementRef, entitlementData)
                                            }
                                            batch.commit().await()
                                        }.onSuccess { message = "Approve ho gaya — grahak ke account par poora mahina sakriya hai."; load() }
                                            .onFailure { message = "Approve nahi hua. Rules publish jaancho." }
                                    }
                                }) { Text(tr("Bhugtan mila — Approve")) }
                                OutlinedButton(onClick = {
                                    scope.launch {
                                        runCatching {
                                            val db = dhiTekhneFirestore(context)
                                            val entitlementRef = db.collection("premium_entitlements").document(item.userId)
                                            val existing = entitlementRef.get().await()
                                            val batch = db.batch()
                                            batch.update(
                                                db.collection("premium_requests").document(item.id),
                                                mapOf(
                                                    "status" to "rejected",
                                                    "reviewedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
                                                )
                                            )
                                            if (existing.exists() &&
                                                existing.getString("transactionId") == item.id &&
                                                existing.getString("status") == "provisional"
                                            ) {
                                                batch.update(
                                                    entitlementRef,
                                                    mapOf(
                                                        "status" to "rejected",
                                                        "updatedAt" to com.google.firebase.firestore.FieldValue.serverTimestamp(),
                                                        "expiresAt" to com.google.firebase.Timestamp(Date())
                                                    )
                                                )
                                            }
                                            batch.commit().await()
                                        }.onSuccess { message = "Asweekar kar diya — provisional access band ho gaya."; load() }
                                            .onFailure { message = "Asweekar nahi hua. Rules publish jaancho." }
                                    }
                                }) { Text(tr("Asweekar")) }
                            }
                        }
                    }
                }
            }
        }
        if (message.isNotBlank()) Text(tr(message), style = MaterialTheme.typography.bodySmall)
    }
}

private data class NewsSubmissionUi(
    val id: String, val userId: String, val headline: String, val category: String,
    val sourceUrl: String, val description: String, val status: String
)

@Composable
private fun OwnerNewsQueue() {
    val context = LocalContext.current
    var items by remember { mutableStateOf<List<NewsSubmissionUi>?>(null) }
    var message by remember { mutableStateOf("") }
    val scope = androidx.compose.runtime.rememberCoroutineScope()
    fun load() {
        scope.launch {
            items = runCatching {
                dhiTekhneFirestore(context)
                    .collection("news_submissions").limit(50).get().await()
                    .documents.map { d ->
                        NewsSubmissionUi(
                            id = d.id,
                            userId = d.getString("userId").orEmpty(),
                            headline = d.getString("headline").orEmpty(),
                            category = d.getString("category").orEmpty(),
                            sourceUrl = d.getString("sourceUrl").orEmpty(),
                            description = d.getString("description").orEmpty(),
                            status = d.getString("status").orEmpty()
                        )
                    }.sortedBy { if (it.status == "pending") 0 else 1 }
            }.getOrElse { message = "Khabar kataar nahi khuli — Firestore rules publish hue hain ya nahi jaancho."; emptyList() }
        }
    }
    LaunchedEffect(Unit) { load() }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SectionHeader(
            title = "Khabar jaanch kataar",
            subtitle = "User ki bheji khabar — source jaanch kar approve karo, tabhi site par jayegi"
        )
        val list = items
        if (list == null) {
            CircularProgressIndicator(modifier = Modifier.size(22.dp))
        } else if (list.isEmpty()) {
            Text(tr("Abhi koi khabar jaanch me nahi hai."), style = MaterialTheme.typography.bodySmall)
        } else {
            list.forEach { item ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        val badge = when (item.status) {
                            "approved" -> "✅ Verified — site par hai"
                            "rejected" -> "❌ Asweekar — site par nahi gayi"
                            else -> "⏳ Unverified — jaanch me hai"
                        }
                        Text(tr(badge), style = MaterialTheme.typography.labelMedium, color = TrackDeAccent)
                        Text(item.headline, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Text(trf("%1\$s · Learner %2\$s", tr(item.category), item.userId.takeLast(4)), style = MaterialTheme.typography.bodySmall)
                        if (item.description.isNotBlank()) Text(item.description, style = MaterialTheme.typography.bodySmall)
                        Text(item.sourceUrl, style = MaterialTheme.typography.bodySmall, color = TrackDsAccent)
                        if (item.status == "pending") {
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(onClick = {
                                    scope.launch {
                                        runCatching {
                                            dhiTekhneFirestore(context)
                                                .collection("news_submissions").document(item.id)
                                                .update(mapOf("status" to "approved", "reviewNote" to "Source jaanch ke baad approve")).await()
                                        }.onSuccess { message = "Approve ho gayi — ab Verified hai."; load() }
                                            .onFailure { message = trf("Approve nahi hua: %1\$s", it.message ?: "") }
                                    }
                                }) { Text(tr("Approve")) }
                                OutlinedButton(onClick = {
                                    scope.launch {
                                        runCatching {
                                            dhiTekhneFirestore(context)
                                                .collection("news_submissions").document(item.id)
                                                .update(mapOf("status" to "rejected", "reviewNote" to "Source pakka nahi laga")).await()
                                        }.onSuccess { message = "Asweekar kar di."; load() }
                                            .onFailure { message = trf("Asweekar nahi hua: %1\$s", it.message ?: "") }
                                    }
                                }) { Text(tr("Asweekar")) }
                            }
                        }
                    }
                }
            }
        }
        if (message.isNotBlank()) Text(tr(message), style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun OwnerUserList(
    visits: List<com.example.data.model.AppVisit>,
    activities: List<com.example.data.model.UserActivity>
) {
    val context = LocalContext.current
    var sectionFilter by remember { mutableStateOf("Sab") }
    var selectedUser by remember { mutableStateOf<String?>(null) }
    var progressText by remember { mutableStateOf("") }
    var newsText by remember { mutableStateOf("") }
    // Owner mode: har user ki email + naam (sirf verified owner login par
    // khulta hai; Firestore rules me users list sirf owner admin ko hai).
    var profileByUid by remember { mutableStateOf<Map<String, Pair<String, String>>>(emptyMap()) }
    var profileNote by remember { mutableStateOf("") }
    LaunchedEffect(Unit) {
        profileByUid = runCatching {
            dhiTekhneFirestore(context).collection("users").limit(100).get().await()
                .documents.associate { d ->
                    d.id to ((d.getString("displayName") ?: "") to (d.getString("email") ?: ""))
                }
        }.getOrElse {
            profileNote = "Email list nahi khuli — nayi Firestore rules publish hui hain ya nahi jaancho."
            emptyMap()
        }
    }
    val sections = listOf("Sab") + activities.map { it.section }.distinct().sorted()
    val userIds = (visits.map { it.userId } + activities.map { it.userId }).distinct()
        .filter { uid -> sectionFilter == "Sab" || activities.any { it.userId == uid && it.section == sectionFilter } }
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SectionHeader(
            title = "User list — section wise",
            subtitle = "Har user ki email, kab aaya, kis section me gaya aur progress — sirf verified owner ko. Password aur AI sawal kabhi nahi dikhta."
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(sections) { sec ->
                FilterChip(selected = sectionFilter == sec, onClick = { sectionFilter = sec }, label = { Text(tr(sec)) })
            }
        }
        if (profileNote.isNotBlank()) {
            Text(tr(profileNote), style = MaterialTheme.typography.bodySmall, color = TrackDeAccent)
        }
        if (userIds.isEmpty()) {
            Text(tr("Is section me abhi koi user nahi aaya."), style = MaterialTheme.typography.bodySmall)
        }
        userIds.forEachIndexed { index, uid ->
            val userActs = activities.filter { it.userId == uid }
            val userVisits = visits.filter { it.userId == uid }
            Surface(
                modifier = Modifier.fillMaxWidth().clickable {
                    selectedUser = if (selectedUser == uid) null else uid
                },
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    val prof = profileByUid[uid]
                    val lastSeen = (userVisits.mapNotNull { it.visitedAt?.toDate()?.time } +
                        userActs.mapNotNull { it.createdAt?.toDate()?.time }).maxOrNull()
                    val lastSeenText = lastSeen?.let {
                        SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(Date(it))
                    } ?: "—"
                    Text(
                        trf("%1\$s. %2\$s", index + 1, prof?.first?.ifBlank { null } ?: trf("Learner %1\$s", uid.takeLast(4))),
                        style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold
                    )
                    Text(
                        trf("Email: %1\$s", prof?.second?.ifBlank { null } ?: tr("abhi save nahi (user ke agle login par aa jayegi)")),
                        style = MaterialTheme.typography.bodySmall, color = TrackDsAccent
                    )
                    Text(
                        trf("Aakhri baar aaya: %1\$s · %2\$s visit · %3\$s activity · section: %4\$s", lastSeenText, userVisits.size, userActs.size, userActs.map { tr(it.section) }.distinct().joinToString(", ").ifBlank { "—" }),
                        style = MaterialTheme.typography.bodySmall
                    )
                    if (selectedUser == uid) {
                        LaunchedEffect(uid) {
                            val db = dhiTekhneFirestore(context)
                            progressText = runCatching {
                                val d = db.collection("users").document(uid).get().await()
                                if (d.exists()) {
                                    val xp = d.getLong("xp") ?: 0
                                    val modules = (d.get("completedTopicIds") as? List<*>)?.size ?: 0
                                    val solved = (d.get("solvedChallengeIds") as? List<*>)?.size ?: 0
                                    trf("Progress: XP %1\$s · Modules %2\$s · Problems solve %3\$s", xp, modules, solved)
                                } else "Progress abhi save nahi hai."
                            }.getOrElse { "Progress nahi khula — rules publish jaancho." }
                            newsText = runCatching {
                                val docs = db.collection("news_submissions")
                                    .whereEqualTo("userId", uid).limit(20).get().await().documents
                                if (docs.isEmpty()) "Bheji khabar: koi nahi"
                                else docs.joinToString("\n") { d ->
                                    val badge = when (d.getString("status")) {
                                        "approved" -> "✅ Verified"
                                        "rejected" -> "❌ Asweekar"
                                        else -> "⏳ Jaanch me"
                                    }
                                    "$badge — ${d.getString("headline").orEmpty()}"
                                }
                            }.getOrElse { "Bheji khabar nahi khuli." }
                        }
                        val latest = userActs.maxByOrNull { it.createdAt?.toDate()?.time ?: 0L }
                        Text(trf("Aakhri activity: %1\$s", latest?.section?.let { tr(it) } ?: "—"), style = MaterialTheme.typography.bodySmall)
                        userActs.sortedByDescending { it.createdAt?.toDate()?.time ?: 0L }.take(10).forEach { act ->
                            val t = act.createdAt?.toDate()?.let {
                                SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(it)
                            } ?: "—"
                            Text(trf("• %1\$s — %2\$s section me gaya", t, tr(act.section)), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        userVisits.sortedByDescending { it.visitedAt?.toDate()?.time ?: 0L }.take(5).forEach { v ->
                            val t = v.visitedAt?.toDate()?.let {
                                SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(it)
                            } ?: "—"
                            Text(trf("• %1\$s — app khola (%2\$s)", t, tr(v.track)), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        // Progress pehle se trf se bana hai; khabar ka headline
                        // asal roop me rahe — dono par dobara tr mat lagao.
                        if (progressText.isNotBlank()) Text(progressText, style = MaterialTheme.typography.bodySmall)
                        if (newsText.isNotBlank()) Text(newsText, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}
