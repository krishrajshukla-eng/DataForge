package com.example.ui.screens

import com.example.ui.tr
import com.example.ui.trf

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.CurriculumTopic
import com.example.data.model.LearningTrack
import com.example.ui.components.AccentPill
import com.example.ui.components.MonospaceCodeBlock
import com.example.ui.components.trackAccentColor
import com.example.ui.theme.TrackDaAccent
import com.example.ui.theme.TrackDeAccent
import com.example.ui.theme.TrackResearchAccent

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun TopicDetailScreen(
    topic: CurriculumTopic,
    isCompleted: Boolean,
    onBack: () -> Unit,
    onMarkCompleted: () -> Unit,
    onQuizSubmitted: (quizId: String, topicTitle: String, track: LearningTrack, correctCount: Int, totalQuestions: Int) -> Unit
) {
    var activeTab by remember { mutableIntStateOf(0) } // 0 = Lesson, 1 = Offline Quiz
    val selectedAnswers = remember(topic.id) { mutableStateMapOf<String, Int>() }
    var quizSubmitted by remember(topic.id) { mutableStateOf(false) }

    val accent = trackAccentColor(topic.track)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = tr(topic.title),
                        style = MaterialTheme.typography.titleMedium,
                        maxLines = 1
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("topic_detail_back")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = tr("Back to curriculum")
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = activeTab == 0,
                        onClick = { activeTab = 0 },
                        shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                        modifier = Modifier.testTag("tab_lesson_notes")
                    ) {
                        Text(tr("Lesson Notes"))
                    }
                    SegmentedButton(
                        selected = activeTab == 1,
                        onClick = { activeTab = 1 },
                        shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                        modifier = Modifier.testTag("tab_offline_quiz")
                    ) {
                        Text(trf("Offline Quiz (%1\$sQ)", topic.quizQuestions.size))
                    }
                }
            }

            if (activeTab == 0) {
                item {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AccentPill(text = topic.track.label, accentColor = accent)
                        AccentPill(text = topic.level.label, accentColor = MaterialTheme.colorScheme.onSurfaceVariant)
                        AccentPill(text = "Offline Ready", accentColor = TrackDaAccent, icon = Icons.Rounded.OfflinePin)
                    }
                }

                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = tr("Key Concepts"),
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                topic.keyConcepts.forEach { concept ->
                                    AccentPill(text = concept, accentColor = accent)
                                }
                            }
                        }
                    }
                }

                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = tr("Core Playbook"),
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = tr(topic.lessonMarkdown),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                item {
                    MonospaceCodeBlock(
                        code = topic.codeExample,
                        label = "REFERENCE IMPLEMENTATION"
                    )
                }

                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = TrackDeAccent.copy(alpha = 0.12f),
                        border = BorderStroke(1.dp, TrackDeAccent.copy(alpha = 0.35f))
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Bolt,
                                contentDescription = null,
                                tint = TrackDeAccent,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = tr("Short-Time Micro-Study Idea"),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = TrackDeAccent
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = tr(topic.microStudyTip),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = { activeTab = 1 },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("start_quiz_button")
                        ) {
                            Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(tr("Take Quiz"))
                        }
                        Button(
                            onClick = onMarkCompleted,
                            enabled = !isCompleted,
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("complete_topic_button")
                        ) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(tr(if (isCompleted) "Completed" else "Complete +50 XP"))
                        }
                    }
                }
            } else {
                // Offline Quiz Runner
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = accent.copy(alpha = 0.1f),
                        border = BorderStroke(1.dp, accent.copy(alpha = 0.3f))
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.OfflinePin,
                                contentDescription = null,
                                tint = accent,
                                modifier = Modifier.size(22.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = tr("100% Offline Quiz Mode"),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = tr("Grades immediately on-device and syncs your score to your progress tracker."),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                topic.quizQuestions.forEachIndexed { qIndex, question ->
                    item(key = question.id) {
                        val chosen = selectedAnswers[question.id]
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = trf("Question %1\$s of %2\$s", qIndex + 1, topic.quizQuestions.size),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = accent
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = tr(question.prompt),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(12.dp))

                                question.options.forEachIndexed { optIndex, optionText ->
                                    val isSelected = chosen == optIndex
                                    val isCorrectOption = optIndex == question.correctIndex
                                    val borderColor = when {
                                        quizSubmitted && isCorrectOption -> TrackDaAccent
                                        quizSubmitted && isSelected && !isCorrectOption -> TrackResearchAccent
                                        isSelected -> accent
                                        else -> MaterialTheme.colorScheme.outlineVariant
                                    }
                                    val bgColor = when {
                                        quizSubmitted && isCorrectOption -> TrackDaAccent.copy(alpha = 0.14f)
                                        quizSubmitted && isSelected && !isCorrectOption -> TrackResearchAccent.copy(alpha = 0.14f)
                                        isSelected -> accent.copy(alpha = 0.12f)
                                        else -> MaterialTheme.colorScheme.surface
                                    }

                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 4.dp)
                                            .clickable(enabled = !quizSubmitted) {
                                                selectedAnswers[question.id] = optIndex
                                            }
                                            .testTag("quiz_${question.id}_opt_$optIndex"),
                                        shape = RoundedCornerShape(12.dp),
                                        color = bgColor,
                                        border = BorderStroke(1.dp, borderColor)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(12.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = "${('A' + optIndex)}.",
                                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                                color = borderColor
                                            )
                                            Spacer(modifier = Modifier.width(10.dp))
                                            Text(
                                                text = tr(optionText),
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                modifier = Modifier.weight(1f)
                                            )
                                            if (quizSubmitted && isCorrectOption) {
                                                Icon(
                                                    imageVector = Icons.Rounded.CheckCircle,
                                                    contentDescription = tr("Correct"),
                                                    tint = TrackDaAccent,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            } else if (quizSubmitted && isSelected && !isCorrectOption) {
                                                Icon(
                                                    imageVector = Icons.Rounded.Cancel,
                                                    contentDescription = tr("Incorrect"),
                                                    tint = TrackResearchAccent,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                            }
                                        }
                                    }
                                }

                                if (quizSubmitted) {
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = trf("Why: %1\$s", tr(question.explanation)),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    val allAnswered = selectedAnswers.size == topic.quizQuestions.size
                    val correctCount = topic.quizQuestions.count { q -> selectedAnswers[q.id] == q.correctIndex }

                    if (quizSubmitted) {
                        val pct = (correctCount * 100) / topic.quizQuestions.size.coerceAtLeast(1)
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            color = if (pct >= 67) TrackDaAccent.copy(alpha = 0.14f) else TrackDeAccent.copy(alpha = 0.14f),
                            border = BorderStroke(1.dp, if (pct >= 67) TrackDaAccent else TrackDeAccent)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = trf("Score: %1\$s%% (%2\$s / %3\$s)", pct, correctCount, topic.quizQuestions.size),
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = tr(if (pct >= 67) "Strong mastery! Score synced and XP awarded."
                                    else "Review the explanations above and retry to lock in mastery."),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                OutlinedButton(
                                    onClick = {
                                        selectedAnswers.clear()
                                        quizSubmitted = false
                                    },
                                    modifier = Modifier.testTag("retry_quiz_button")
                                ) {
                                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(tr("Retry Quiz"))
                                }
                            }
                        }
                    } else {
                        Button(
                            onClick = {
                                quizSubmitted = true
                                onQuizSubmitted(
                                    "quiz_${topic.id}",
                                    topic.title,
                                    topic.track,
                                    correctCount,
                                    topic.quizQuestions.size
                                )
                            },
                            enabled = allAnswered,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("submit_quiz_button")
                        ) {
                            Text(
                                tr(if (allAnswered) "Grade Offline Quiz & Sync Score"
                                else trf("Answer all %1\$s questions to submit", topic.quizQuestions.size))
                            )
                        }
                    }
                }
            }
        }
    }
}
