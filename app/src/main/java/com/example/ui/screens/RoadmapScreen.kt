package com.example.ui.screens

import com.example.ui.tr
import com.example.ui.trf

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.catalog.CurriculumCatalog
import com.example.data.model.LearningTrack
import com.example.data.model.QuizAttempt
import com.example.data.model.RoadmapItem
import com.example.data.model.SkillLevel
import com.example.data.model.UiState
import com.example.data.model.UserProfile
import com.example.ui.components.AccentPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.trackAccentColor
import com.example.ui.theme.TrackDaAccent
import com.example.ui.theme.TrackDeAccent
import com.example.ui.theme.TrackDsAccent
import com.example.ui.theme.TrackResearchAccent
import com.example.viewmodel.RoadmapGenState
import kotlin.math.roundToInt

@Composable
fun RoadmapScreen(
    profile: UserProfile?,
    roadmapState: UiState<List<RoadmapItem>>,
    quizAttemptsState: UiState<List<QuizAttempt>>,
    roadmapGenState: RoadmapGenState,
    onGenerateAiPlan: (LearningTrack, SkillLevel, Int, String) -> Unit,
    onAddCustomItem: (String, String, String, Int, String, Int, String) -> Unit,
    onToggleCompleted: (String, Boolean) -> Unit,
    onDeleteItem: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTrack by remember(profile?.track) {
        mutableStateOf(LearningTrack.fromRaw(profile?.track))
    }
    var selectedLevel by remember(profile?.skillLevel) {
        mutableStateOf(SkillLevel.fromRaw(profile?.skillLevel))
    }
    var dailyMinutesSlider by remember(profile?.dailyMinutes) {
        mutableFloatStateOf((profile?.dailyMinutes?.toFloat() ?: 45f).coerceIn(15f, 180f))
    }
    var focusGoal by remember { mutableStateOf("") }
    var showAddDialog by remember { mutableStateOf(false) }

    val roadmapItems = (roadmapState as? UiState.Success)?.data ?: emptyList()
    val quizAttempts = (quizAttemptsState as? UiState.Success)?.data ?: emptyList()
    val completedRoadmap = roadmapItems.count { it.completed }
    val roadmapProgress = if (roadmapItems.isEmpty()) 0f else completedRoadmap.toFloat() / roadmapItems.size.toFloat()

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Built-in Progress Tracker Summary
        item {
            ProgressTrackerCard(
                profile = profile,
                roadmapCompleted = completedRoadmap,
                roadmapTotal = roadmapItems.size,
                roadmapProgress = roadmapProgress,
                quizAttempts = quizAttempts
            )
        }

        // Personalized AI Study Plan & Time-Scheduling Generator
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, TrackDsAccent.copy(alpha = 0.35f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = TrackDsAccent,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = tr("Personalized Study Plan Generator"),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = tr("Generates a time-scheduled roadmap matched to your track, current skill level, and daily minutes — complete with 5-minute busy-day coverage tips."),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    Text(tr("Target Track"), style = MaterialTheme.typography.labelLarge)
                    Spacer(modifier = Modifier.height(6.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(LearningTrack.entries) { track ->
                            FilterChip(
                                selected = selectedTrack == track,
                                onClick = { selectedTrack = track },
                                label = { Text(tr(track.label)) }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(tr("Current Skill Level"), style = MaterialTheme.typography.labelLarge)
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        SkillLevel.entries.forEach { lvl ->
                            FilterChip(
                                selected = selectedLevel == lvl,
                                onClick = { selectedLevel = lvl },
                                label = { Text(tr(lvl.label)) }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    val minutesInt = (dailyMinutesSlider / 5f).roundToInt() * 5
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(tr("Daily Available Time"), style = MaterialTheme.typography.labelLarge)
                        Text(
                            text = trf("%1\$s min / day", minutesInt),
                            style = MaterialTheme.typography.labelLarge,
                            color = TrackDsAccent
                        )
                    }
                    Slider(
                        value = dailyMinutesSlider,
                        onValueChange = { dailyMinutesSlider = it },
                        valueRange = 15f..180f,
                        modifier = Modifier.testTag("daily_minutes_slider")
                    )

                    OutlinedTextField(
                        value = focusGoal,
                        onValueChange = { focusGoal = it },
                        label = { Text(tr("Optional focus (e.g., SQL interviews, PySpark, RAG)")) },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("roadmap_goal_input")
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = {
                            onGenerateAiPlan(selectedTrack, selectedLevel, minutesInt, focusGoal)
                        },
                        enabled = roadmapGenState !is RoadmapGenState.Generating,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("generate_ai_roadmap_button")
                    ) {
                        if (roadmapGenState is RoadmapGenState.Generating) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(tr("Crafting Personalized Schedule..."))
                        } else {
                            Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(tr("Generate AI Study Roadmap"))
                        }
                    }

                    if (roadmapGenState is RoadmapGenState.Error) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = tr(roadmapGenState.message),
                            style = MaterialTheme.typography.bodySmall,
                            color = TrackResearchAccent
                        )
                    }
                }
            }
        }

        // Scheduled Roadmap List Header
        item {
            SectionHeader(
                title = "Your Time-Scheduled Roadmap",
                subtitle = trf("%1\$s of %2\$s milestones completed", completedRoadmap, roadmapItems.size),
                trailing = {
                    OutlinedButton(
                        onClick = { showAddDialog = true },
                        modifier = Modifier.testTag("add_custom_roadmap_button")
                    ) {
                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(tr("Add Slot"))
                    }
                }
            )
        }

        when (roadmapState) {
            UiState.Loading -> {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }
            is UiState.Error -> {
                item {
                    Text(
                        text = tr(roadmapState.message),
                        color = TrackResearchAccent,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            is UiState.Success -> {
                if (roadmapItems.isEmpty()) {
                    item {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = tr("No study blocks scheduled yet"),
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = tr("Tap 'Generate AI Study Roadmap' above to build a custom weekly schedule matched to your daily time budget, or add a manual study slot."),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    items(roadmapItems, key = { it.id }) { item ->
                        RoadmapMilestoneCard(
                            item = item,
                            onToggle = { checked -> onToggleCompleted(item.id, checked) },
                            onDelete = { onDeleteItem(item.id) }
                        )
                    }
                }
            }
        }

        // Recent Offline Quiz History
        if (quizAttempts.isNotEmpty()) {
            item {
                SectionHeader(
                    title = "Recent Quiz History",
                    subtitle = "Synced scores from your offline & online quizzes"
                )
            }
            items(quizAttempts.take(5), key = { it.id }) { attempt ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = tr(attempt.topicTitle),
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text(
                                text = trf("%1\$s/%2\$s correct • %3\$s", attempt.correctCount, attempt.totalQuestions, tr(LearningTrack.fromRaw(attempt.track).label)),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        AccentPill(
                            text = "${attempt.score}%",
                            accentColor = if (attempt.score >= 67) TrackDaAccent else TrackDeAccent
                        )
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AddRoadmapItemDialog(
            defaultMinutes = (dailyMinutesSlider / 5f).roundToInt() * 5,
            onDismiss = { showAddDialog = false },
            onConfirm = { title, desc, week, slot, mins, tip ->
                onAddCustomItem(title, desc, selectedTrack.name, week, slot, mins, tip)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun ProgressTrackerCard(
    profile: UserProfile?,
    roadmapCompleted: Int,
    roadmapTotal: Int,
    roadmapProgress: Float,
    quizAttempts: List<QuizAttempt>
) {
    val totalTopics = CurriculumCatalog.topics.size
    val completedTopics = profile?.completedTopicIds?.size ?: 0
    val avgQuiz = if (quizAttempts.isEmpty()) 0 else quizAttempts.map { it.score }.average().roundToInt()

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = tr("Built-In Progress Tracker"),
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                ProgressMiniStat("Modules", "$completedTopics/$totalTopics", TrackDsAccent)
                ProgressMiniStat("Avg Quiz", if (quizAttempts.isEmpty()) "—" else "$avgQuiz%", TrackDaAccent)
                ProgressMiniStat("Drills", "${profile?.solvedChallengeIds?.size ?: 0}", TrackDeAccent)
                ProgressMiniStat("Roadmap", "$roadmapCompleted/$roadmapTotal", TrackResearchAccent)
            }
            Spacer(modifier = Modifier.height(14.dp))
            LinearProgressIndicator(
                progress = { roadmapProgress.coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(50)),
                color = TrackDaAccent
            )
        }
    }
}

@Composable
private fun ProgressMiniStat(label: String, value: String, color: androidx.compose.ui.graphics.Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = tr(value),
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = color
        )
        Text(
            text = tr(label),
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun RoadmapMilestoneCard(
    item: RoadmapItem,
    onToggle: (Boolean) -> Unit,
    onDelete: () -> Unit
) {
    val accent = trackAccentColor(LearningTrack.fromRaw(item.track))
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("roadmap_item_${item.id}"),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(
            1.dp,
            if (item.completed) TrackDaAccent.copy(alpha = 0.45f)
            else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(verticalAlignment = Alignment.Top) {
                Checkbox(
                    checked = item.completed,
                    onCheckedChange = onToggle
                )
                Spacer(modifier = Modifier.width(6.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        AccentPill(text = trf("Wk %1\$s • %2\$s", item.weekNumber, item.daySlot), accentColor = accent, icon = Icons.Rounded.Schedule)
                        if (item.source == "AI_PLAN") {
                            AccentPill(text = "AI Plan", accentColor = TrackDsAccent)
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = tr(item.title),
                        style = MaterialTheme.typography.titleSmall.copy(
                            textDecoration = if (item.completed) TextDecoration.LineThrough else TextDecoration.None
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (item.description.isNotBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = tr(item.description),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = tr("Delete milestone"),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            if (item.shortCoverageTip.isNotBlank()) {
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp),
                    color = TrackDeAccent.copy(alpha = 0.1f)
                ) {
                    Row(
                        modifier = Modifier.padding(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Bolt,
                            contentDescription = null,
                            tint = TrackDeAccent,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = trf("Short-Time Coverage: %1\$s", tr(item.shortCoverageTip)),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AddRoadmapItemDialog(
    defaultMinutes: Int,
    onDismiss: () -> Unit,
    onConfirm: (title: String, desc: String, week: Int, daySlot: String, minutes: Int, tip: String) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var daySlot by remember { mutableStateOf("Wed • ${defaultMinutes}m") }
    var shortTip by remember { mutableStateOf("") }
    var weekText by remember { mutableStateOf("1") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(tr("Add Scheduled Study Block")) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text(tr("Study Topic / Milestone")) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text(tr("Hands-on Deliverable")) },
                    maxLines = 2,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = weekText,
                        onValueChange = { weekText = it.filter(Char::isDigit).take(2) },
                        label = { Text(tr("Week")) },
                        singleLine = true,
                        modifier = Modifier.weight(0.35f)
                    )
                    OutlinedTextField(
                        value = daySlot,
                        onValueChange = { daySlot = it },
                        label = { Text(tr("Day & Slot")) },
                        singleLine = true,
                        modifier = Modifier.weight(0.65f)
                    )
                }
                OutlinedTextField(
                    value = shortTip,
                    onValueChange = { shortTip = it },
                    label = { Text(tr("5-min busy-day shortcut idea")) },
                    maxLines = 2,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val wk = weekText.toIntOrNull()?.coerceIn(1, 52) ?: 1
                    onConfirm(title, description, wk, daySlot, defaultMinutes, shortTip)
                },
                enabled = title.trim().length >= 3
            ) {
                Text(tr("Save"))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(tr("Cancel")) }
        }
    )
}
