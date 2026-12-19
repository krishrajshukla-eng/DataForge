package com.example.ui.screens

import com.example.ui.tr
import com.example.ui.trf

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.catalog.CareerAndWellnessCatalog
import com.example.data.catalog.ChallengeValidationResult
import com.example.data.catalog.NotebookAndChallengeCatalog
import com.example.data.model.GateQuestion
import com.example.data.model.ProblemPlatform
import com.example.data.model.UserProfile
import com.example.ui.components.AccentPill
import com.example.ui.components.rememberReducedMotion
import com.example.ui.components.MonospaceCodeBlock
import com.example.ui.components.SectionHeader
import com.example.ui.components.SlidingSectionPager
import com.example.ui.components.trackAccentColor
import com.example.ui.theme.CodeSurfaceBg
import com.example.ui.theme.CodeTextPrimary
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.TrackDaAccent
import com.example.ui.theme.TrackDeAccent
import com.example.ui.theme.TrackDsAccent
import com.example.ui.theme.TrackResearchAccent
import com.example.viewmodel.AiTextState
import java.util.Calendar
import kotlinx.coroutines.launch

private enum class StatusFilter(val label: String) {
    ALL("All"),
    SOLVED("Solved"),
    UNSOLVED("Unsolved")
}

private fun platformAccentColor(platform: ProblemPlatform): Color = when (platform) {
    ProblemPlatform.LEETCODE -> TrackDeAccent
    ProblemPlatform.HACKERRANK -> TrackDaAccent
    ProblemPlatform.GEEKSFORGEEKS -> Color(0xFF3E7C4F)
    ProblemPlatform.CODEFORCES -> Color(0xFF2E6E8E)
    ProblemPlatform.CODECHEF -> Color(0xFFB85C38)
    ProblemPlatform.INTERVIEWBIT -> Color(0xFF2E7D6B)
    ProblemPlatform.KAGGLE -> Color(0xFF7A5C7E)
    ProblemPlatform.DHITEKHNE -> TrackDsAccent
}

@Composable
fun PracticeScreen(
    profile: UserProfile?,
    codeReviewState: AiTextState,
    onChallengeSolved: (challengeId: String, xpReward: Int) -> Unit,
    onToggleChallengeSolved: (challengeId: String, currentlySolved: Boolean, xpReward: Int) -> Unit,
    onRequestAiReview: (title: String, prompt: String, language: String, code: String) -> Unit,
    onResetAiReview: () -> Unit,
    modifier: Modifier = Modifier
) {
    val pagerState = rememberPagerState(initialPage = 0, pageCount = { 2 }) // 0 = Coding, 1 = GATE
    val scope = rememberCoroutineScope()
    val reducedMotion = rememberReducedMotion()

    val allChallenges = remember {
        CareerAndWellnessCatalog.leetCodeAndHackerRankProblems + NotebookAndChallengeCatalog.challenges
    }
    val dayOfYear = remember { Calendar.getInstance().get(Calendar.DAY_OF_YEAR) }
    val dailyChallenge = allChallenges[dayOfYear % allChallenges.size]

    var platformFilter by remember { mutableStateOf<ProblemPlatform?>(null) }
    var statusFilter by remember { mutableStateOf(StatusFilter.ALL) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedChallenge by remember { mutableStateOf(dailyChallenge) }

    val codeBuffers = remember {
        mutableStateMapOf<String, String>().apply {
            allChallenges.forEach { put(it.id, it.starterCode) }
        }
    }
    var lastValidation by remember(selectedChallenge.id) { mutableStateOf<ChallengeValidationResult?>(null) }
    var showHint by remember(selectedChallenge.id) { mutableStateOf(false) }
    var showSolution by remember(selectedChallenge.id) { mutableStateOf(false) }

    // GATE quiz selections
    val gateSelections = remember { mutableStateMapOf<String, Int>() }
    var gateSubmitted by remember { mutableStateOf(false) }

    LaunchedEffect(selectedChallenge.id) {
        onResetAiReview()
    }

    val solvedIds = profile?.solvedChallengeIds?.toSet() ?: emptySet()
    val totalSolvedCount = remember(allChallenges, solvedIds) {
        allChallenges.count { it.id in solvedIds }
    }
    val totalUnsolvedCount = allChallenges.size - totalSolvedCount
    val masteryFraction = if (allChallenges.isEmpty()) 0f else totalSolvedCount.toFloat() / allChallenges.size.toFloat()

    val filteredChallenges = remember(allChallenges, platformFilter, statusFilter, searchQuery, solvedIds) {
        val q = searchQuery.trim().lowercase()
        allChallenges.filter { ch ->
            val platformMatch = platformFilter == null || ch.platform == platformFilter
            val chSolved = ch.id in solvedIds
            val statusMatch = when (statusFilter) {
                StatusFilter.ALL -> true
                StatusFilter.SOLVED -> chSolved
                StatusFilter.UNSOLVED -> !chSolved
            }
            val queryMatch = q.isEmpty() ||
                ch.title.lowercase().contains(q) ||
                ch.platform.label.lowercase().contains(q) ||
                ch.language.lowercase().contains(q) ||
                ch.problemCode.lowercase().contains(q) ||
                ch.difficulty.lowercase().contains(q)
            platformMatch && statusMatch && queryMatch
        }
    }

    val currentCode = codeBuffers[selectedChallenge.id] ?: selectedChallenge.starterCode
    val accent = trackAccentColor(selectedChallenge.track)
    val isSolved = selectedChallenge.id in solvedIds

    Column(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            SectionHeader(
                title = "All-Sources Coding & GATE Arena",
                subtitle = "LeetCode • HackerRank • GeeksforGeeks • Codeforces • CodeChef • InterviewBit • Kaggle ML + GATE"
            )
            // Gamified Mastery Progress & Daily Pick Spotlight Card
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("practice_mastery_card"),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, TrackDsAccent.copy(alpha = 0.35f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = trf("Coding Mastery • %1\$s%%", (masteryFraction * 100).toInt()),
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = trf("%1\$s Solved • %2\$s Unsolved across %3\$s sources", totalSolvedCount, totalUnsolvedCount, ProblemPlatform.entries.size),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        AccentPill(
                            text = "${profile?.xp ?: 0} XP",
                            accentColor = TrackDaAccent
                        )
                    }
                    LinearProgressIndicator(
                        progress = { masteryFraction },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp),
                        color = TrackDaAccent,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                scope.launch {
                                    if (reducedMotion) pagerState.scrollToPage(0)
                                    else pagerState.animateScrollToPage(0)
                                }
                                platformFilter = null
                                statusFilter = StatusFilter.ALL
                                searchQuery = ""
                                selectedChallenge = dailyChallenge
                            }
                            .testTag("daily_spotlight_button"),
                        shape = RoundedCornerShape(12.dp),
                        color = TrackDeAccent.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, TrackDeAccent.copy(alpha = 0.35f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocalFireDepartment,
                                contentDescription = null,
                                tint = TrackDeAccent,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = trf("Today's Challenge • %1\$s", tr(dailyChallenge.platform.label)),
                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                    color = TrackDeAccent
                                )
                                Text(
                                    text = tr(dailyChallenge.title),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    maxLines = 1
                                )
                            }
                            Text(
                                text = "+${dailyChallenge.xpReward} XP",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = TrackDaAccent
                            )
                        }
                    }
                }
            }
        }
        SlidingSectionPager(
            tabs = listOf(trf("Coding (%1\$s)", allChallenges.size), trf("GATE CS & DA (%1\$s)", CareerAndWellnessCatalog.gateQuestions.size)),
            tabTestTags = listOf("practice_tab_coding", "practice_tab_gate"),
            pagerState = pagerState,
            modifier = Modifier.weight(1f)
        ) { page ->
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (page == 0) {
            // Search + Multi-Platform + Solved/Unsolved Filter Block
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text(tr("Search LeetCode, GFG, Codeforces, CodeChef, SQL, DP...")) },
                        leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = tr("Search problems")) },
                        trailingIcon = {
                            if (searchQuery.isNotBlank()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(Icons.Rounded.Close, contentDescription = tr("Clear search"))
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("practice_search_input")
                    )

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = platformFilter == null,
                                onClick = { platformFilter = null },
                                label = { Text(trf("All Sources (%1\$s)", allChallenges.size)) }
                            )
                        }
                        items(ProblemPlatform.entries) { plat ->
                            val count = allChallenges.count { it.platform == plat }
                            FilterChip(
                                selected = platformFilter == plat,
                                onClick = { platformFilter = if (platformFilter == plat) null else plat },
                                label = { Text(trf("%1\$s (%2\$s)", tr(plat.label), count)) },
                                modifier = Modifier.testTag("platform_filter_${plat.name.lowercase()}")
                            )
                        }
                    }

                    // Solved / Unsolved filter row
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(StatusFilter.entries) { sf ->
                            val badge = when (sf) {
                                StatusFilter.ALL -> trf("%1\$s (%2\$s)", tr(sf.label), allChallenges.size)
                                StatusFilter.SOLVED -> trf("✓ %1\$s (%2\$s)", tr(sf.label), totalSolvedCount)
                                StatusFilter.UNSOLVED -> trf("○ %1\$s (%2\$s)", tr(sf.label), totalUnsolvedCount)
                            }
                            FilterChip(
                                selected = statusFilter == sf,
                                onClick = { statusFilter = sf },
                                label = { Text(tr(badge)) },
                                modifier = Modifier.testTag("status_filter_${sf.name.lowercase()}")
                            )
                        }
                    }
                }
            }

            // Problem Selector Strip
            item {
                if (filteredChallenges.isEmpty()) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Text(
                            text = tr("No problems match the selected source, search, or Solved/Unsolved filter."),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                } else {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        items(filteredChallenges, key = { it.id }) { ch ->
                            val active = ch.id == selectedChallenge.id
                            val chSolved = ch.id in solvedIds
                            val platformColor = platformAccentColor(ch.platform)
                            Surface(
                                modifier = Modifier
                                    .width(236.dp)
                                    .clickable { selectedChallenge = ch }
                                    .testTag("challenge_chip_${ch.id}"),
                                shape = RoundedCornerShape(16.dp),
                                color = if (active) platformColor.copy(alpha = 0.16f)
                                else MaterialTheme.colorScheme.surfaceContainerLow,
                                border = BorderStroke(
                                    width = if (active) 1.5.dp else 1.dp,
                                    color = if (active) platformColor else MaterialTheme.colorScheme.outlineVariant
                                )
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = if (ch.problemCode.isNotBlank()) trf("%1\$s • %2\$s", tr(ch.platform.label), ch.problemCode) else tr(ch.platform.label),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = platformColor
                                        )
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                imageVector = if (chSolved) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                                contentDescription = if (chSolved) tr("Solved") else tr("Unsolved"),
                                                tint = if (chSolved) TrackDaAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(15.dp)
                                            )
                                            Spacer(modifier = Modifier.width(3.dp))
                                            Text(
                                                text = tr(if (chSolved) "Solved" else "Unsolved"),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (chSolved) TrackDaAccent else MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = tr(ch.title),
                                        style = MaterialTheme.typography.titleSmall,
                                        maxLines = 2,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = trf("%1\$s • %2\$s • +%3\$s XP", ch.language, tr(ch.difficulty.label), ch.xpReward),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Active Problem Prompt Card with Explicit Solved / Unsolved Toggle
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                AccentPill(
                                    text = selectedChallenge.platform.label,
                                    accentColor = platformAccentColor(selectedChallenge.platform)
                                )
                                AccentPill(text = selectedChallenge.language, accentColor = accent)
                                AccentPill(
                                    text = selectedChallenge.difficulty,
                                    accentColor = when (selectedChallenge.difficulty) {
                                        "Easy" -> TrackDaAccent
                                        "Medium" -> TrackDeAccent
                                        else -> TrackResearchAccent
                                    }
                                )
                            }
                            Surface(
                                modifier = Modifier
                                    .clickable {
                                        onToggleChallengeSolved(
                                            selectedChallenge.id,
                                            isSolved,
                                            selectedChallenge.xpReward
                                        )
                                    }
                                    .testTag("toggle_solved_status_button"),
                                shape = RoundedCornerShape(999.dp),
                                color = if (isSolved) TrackDaAccent.copy(alpha = 0.2f)
                                else TrackResearchAccent.copy(alpha = 0.14f),
                                border = BorderStroke(
                                    1.dp,
                                    if (isSolved) TrackDaAccent else TrackResearchAccent
                                )
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (isSolved) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                                        contentDescription = tr("Toggle solved status"),
                                        tint = if (isSolved) TrackDaAccent else TrackResearchAccent,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text(
                                        text = tr(if (isSolved) "SOLVED" else "UNSOLVED"),
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = if (isSolved) TrackDaAccent else TrackResearchAccent
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = tr(selectedChallenge.title),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = tr(selectedChallenge.prompt),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surface
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = trf("Input: %1\$s", selectedChallenge.sampleInput),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = trf("Expected: %1\$s", selectedChallenge.expectedOutput),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = accent
                                )
                            }
                        }
                        if (selectedChallenge.sourceUrl.isNotBlank()) {
                            Spacer(modifier = Modifier.height(8.dp))
                            val ctx = androidx.compose.ui.platform.LocalContext.current
                            OutlinedButton(
                                onClick = {
                                    runCatching {
                                        ctx.startActivity(
                                            android.content.Intent(
                                                android.content.Intent.ACTION_VIEW,
                                                android.net.Uri.parse(selectedChallenge.sourceUrl)
                                            )
                                        )
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("open_official_problem_link")
                            ) {
                                Text(trf("Open Original on %1\$s (%2\$s)", tr(selectedChallenge.platform.label), selectedChallenge.problemCode))
                            }
                        }
                    }
                }
            }

            // Short-Term & Long-Term Growth Tips Card
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("problem_growth_tips_card"),
                    shape = RoundedCornerShape(16.dp),
                    color = TrackDaAccent.copy(alpha = 0.08f),
                    border = BorderStroke(1.dp, TrackDaAccent.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = tr("Growth Tips: Short-Term & Long-Term Mastery"),
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = TrackDaAccent
                        )
                        Text(
                            text = tr(selectedChallenge.shortTermGrowthTip),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = tr(selectedChallenge.longTermGrowthTip),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }

            // Code Workspace
            item {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = trf("Your %1\$s Workspace", selectedChallenge.language),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        TextButton(
                            onClick = {
                                codeBuffers[selectedChallenge.id] = selectedChallenge.starterCode
                                lastValidation = null
                            }
                        ) {
                            Text(tr("Reset Code"))
                        }
                    }
                    OutlinedTextField(
                        value = currentCode,
                        onValueChange = { codeBuffers[selectedChallenge.id] = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("challenge_code_editor"),
                        minLines = 7,
                        textStyle = TextStyle(
                            fontFamily = JetBrainsMonoFamily,
                            fontSize = 13.sp,
                            lineHeight = 20.sp,
                            color = CodeTextPrimary
                        ),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = CodeSurfaceBg,
                            unfocusedContainerColor = CodeSurfaceBg,
                            focusedBorderColor = accent,
                            unfocusedBorderColor = Color(0xFF8A7967),
                            cursorColor = accent
                        )
                    )
                }
            }

            // Action Buttons
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = {
                            val res = NotebookAndChallengeCatalog.evaluateChallenge(selectedChallenge, currentCode)
                            lastValidation = res
                            if (res.passedAll && !isSolved) {
                                onChallengeSolved(selectedChallenge.id, selectedChallenge.xpReward)
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("run_challenge_tests_button")
                    ) {
                        Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(tr("Check Tests"))
                    }
                    OutlinedButton(
                        onClick = {
                            onRequestAiReview(
                                selectedChallenge.title,
                                selectedChallenge.prompt,
                                selectedChallenge.language,
                                currentCode
                            )
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("ai_code_review_button")
                    ) {
                        Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(tr("AI Review"))
                    }
                }
            }

            // Instant Offline Validation Card
            if (lastValidation != null) {
                val res = lastValidation!!
                item {
                    val borderCol = if (res.passedAll) TrackDaAccent else TrackDeAccent
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = borderCol.copy(alpha = 0.1f),
                        border = BorderStroke(1.dp, borderCol.copy(alpha = 0.45f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = if (res.passedAll) trf("All %1\$s Checks Passed!", res.totalCount)
                                else trf("%1\$s / %2\$s Checks Passed", res.passedCount, res.totalCount),
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = borderCol
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            res.details.forEach { (desc, ok) ->
                                Row(
                                    modifier = Modifier.padding(vertical = 3.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = if (ok) Icons.Rounded.CheckCircle else Icons.Rounded.Cancel,
                                        contentDescription = null,
                                        tint = if (ok) TrackDaAccent else TrackResearchAccent,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = tr(desc),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // AI Code Review Panel
            if (codeReviewState !is AiTextState.Idle) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = TrackDsAccent.copy(alpha = 0.1f),
                        border = BorderStroke(1.dp, TrackDsAccent.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Rounded.AutoAwesome,
                                    contentDescription = null,
                                    tint = TrackDsAccent,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = tr("Instant AI Code Review"),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = TrackDsAccent
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            when (codeReviewState) {
                                AiTextState.Loading -> {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Text(tr("Reviewing your solution..."), style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                                is AiTextState.Streaming -> Text(tr(codeReviewState.text), style = MaterialTheme.typography.bodySmall)
                                is AiTextState.Success -> Text(tr(codeReviewState.text), style = MaterialTheme.typography.bodySmall)
                                is AiTextState.Error -> Text(
                                    tr(codeReviewState.message),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TrackResearchAccent
                                )
                                AiTextState.Idle -> Unit
                            }
                        }
                    }
                }
            }

            // Hint & Solution Toggles
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    TextButton(
                        onClick = { showHint = !showHint },
                        modifier = Modifier.testTag("toggle_hint_button")
                    ) {
                        Icon(Icons.Rounded.Lightbulb, contentDescription = null, modifier = Modifier.size(17.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(tr(if (showHint) "Hide Hint" else "Show Hint"))
                    }
                    TextButton(
                        onClick = { showSolution = !showSolution },
                        modifier = Modifier.testTag("toggle_solution_button")
                    ) {
                        Icon(Icons.Rounded.Visibility, contentDescription = null, modifier = Modifier.size(17.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(tr(if (showSolution) "Hide Solution" else "Reference Solution"))
                    }
                }
            }

            if (showHint) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = TrackDeAccent.copy(alpha = 0.1f),
                        border = BorderStroke(1.dp, TrackDeAccent.copy(alpha = 0.35f))
                    ) {
                        Text(
                            text = trf("Hint: %1\$s", tr(selectedChallenge.hint)),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }

            if (showSolution) {
                item {
                    MonospaceCodeBlock(
                        code = selectedChallenge.referenceSolution,
                        label = trf("REFERENCE SOLUTION (%1\$s)", selectedChallenge.language)
                    )
                }
            }
                } else {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = TrackDsAccent.copy(alpha = 0.12f),
                    border = BorderStroke(1.dp, TrackDsAccent.copy(alpha = 0.35f))
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Rounded.School, contentDescription = null, tint = TrackDsAccent)
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = tr("GATE CS & Data Science/AI (DA) Drill"),
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = tr("Works 100% offline • Linear Algebra, Probability, Algorithms, DBMS & ML"),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            items(CareerAndWellnessCatalog.gateQuestions, key = { it.id }) { q ->
                GateQuestionCard(
                    question = q,
                    selectedOption = gateSelections[q.id],
                    submitted = gateSubmitted,
                    onSelectOption = { idx ->
                        if (!gateSubmitted) gateSelections[q.id] = idx
                    }
                )
            }

            item {
                val totalMarks = CareerAndWellnessCatalog.gateQuestions.sumOf { it.marks }
                val earnedMarks = CareerAndWellnessCatalog.gateQuestions.sumOf { q ->
                    if (gateSelections[q.id] == q.correctIndex) q.marks else 0
                }
                if (gateSubmitted) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = TrackDaAccent.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, TrackDaAccent.copy(alpha = 0.45f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = trf("GATE Mock Score: %1\$s / %2\$s Marks", earnedMarks, totalMarks),
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = TrackDaAccent
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            OutlinedButton(
                                onClick = {
                                    gateSelections.clear()
                                    gateSubmitted = false
                                }
                            ) {
                                Text(tr("Retake GATE Drill"))
                            }
                        }
                    }
                } else {
                    Button(
                        onClick = { gateSubmitted = true },
                        enabled = gateSelections.isNotEmpty(),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("submit_gate_quiz_button")
                    ) {
                        Text(trf("Grade GATE Answers (%1\$s/%2\$s)", gateSelections.size, CareerAndWellnessCatalog.gateQuestions.size))
                    }
                }
            }
                }
            }
        }
    }
}

@Composable
private fun GateQuestionCard(
    question: GateQuestion,
    selectedOption: Int?,
    submitted: Boolean,
    onSelectOption: (Int) -> Unit
) {
    val reducedMotion = rememberReducedMotion()
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AccentPill(text = question.subject, accentColor = TrackDsAccent)
                AccentPill(text = trf("%1\$s Marks • %2\$s", question.marks, tr(question.yearTag)), accentColor = TrackDeAccent)
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = tr(question.prompt),
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(10.dp))
            question.options.forEachIndexed { idx, opt ->
                val isSelected = selectedOption == idx
                val isCorrect = idx == question.correctIndex
                val borderColor = when {
                    submitted && isCorrect -> TrackDaAccent
                    submitted && isSelected && !isCorrect -> TrackResearchAccent
                    isSelected -> TrackDsAccent
                    else -> MaterialTheme.colorScheme.outlineVariant
                }
                val bgColor = when {
                    submitted && isCorrect -> TrackDaAccent.copy(alpha = 0.14f)
                    submitted && isSelected && !isCorrect -> TrackResearchAccent.copy(alpha = 0.12f)
                    isSelected -> TrackDsAccent.copy(alpha = 0.12f)
                    else -> MaterialTheme.colorScheme.surface
                }
                val optionScale by animateFloatAsState(
                    targetValue = if (submitted && isCorrect && !reducedMotion) 1.03f else 1f,
                    animationSpec = tween(durationMillis = 350),
                    label = "quizCorrectScale"
                )
                val shake = remember(question.id, idx) { Animatable(0f) }
                LaunchedEffect(submitted, isSelected, isCorrect) {
                    if (submitted && isSelected && !isCorrect && !reducedMotion) {
                        shake.animateTo(
                            targetValue = 0f,
                            animationSpec = keyframes {
                                durationMillis = 320
                                0f at 0
                                (-8f) at 60
                                8f at 130
                                (-5f) at 200
                                5f at 260
                                0f at 320
                            }
                        )
                    }
                }
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .graphicsLayer {
                            scaleX = optionScale
                            scaleY = optionScale
                            translationX = shake.value
                        }
                        .clickable(enabled = !submitted) { onSelectOption(idx) },
                    shape = RoundedCornerShape(12.dp),
                    color = bgColor,
                    border = BorderStroke(1.dp, borderColor)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = trf("%1\$s. %2\$s", 'A' + idx, tr(opt)),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        if (submitted && isCorrect) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = tr("Sahi jawab"),
                                tint = TrackDaAccent,
                                modifier = Modifier.size(20.dp)
                            )
                        } else if (submitted && isSelected) {
                            Icon(
                                imageVector = Icons.Rounded.Cancel,
                                contentDescription = tr("Galat jawab"),
                                tint = TrackResearchAccent,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
            if (submitted) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = trf("Solution: %1\$s", tr(question.explanation)),
                    style = MaterialTheme.typography.bodySmall,
                    color = TrackDaAccent
                )
            }
        }
    }
}
