package com.example.ui.screens

import com.example.ui.tr
import com.example.ui.trf

import android.content.Intent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.InterviewReport
import com.example.data.model.QuizAttempt
import com.example.data.model.UiState
import com.example.data.report.ProgressReport
import com.example.data.report.TopicProgress
import kotlinx.coroutines.delay

private val StarGold = Color(0xFFFFC107)

/**
 * Quiz + Interview progress report, star rating ke saath.
 * Data asli attempts se banta hai; kuch na ho to imaandar empty state.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressReportScreen(
    quizAttemptsState: UiState<List<QuizAttempt>>,
    interviewReportsState: UiState<List<InterviewReport>>,
    onBack: () -> Unit,
    onStartQuiz: () -> Unit,
    onPracticeTopic: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val attempts = (quizAttemptsState as? UiState.Success)?.data.orEmpty()
    val interviews = (interviewReportsState as? UiState.Success)?.data.orEmpty()
    val loading = quizAttemptsState is UiState.Loading &&
        interviewReportsState is UiState.Loading
    val report = remember(attempts, interviews) {
        ProgressReport.from(attempts, interviews)
    }
    val context = LocalContext.current

    Scaffold(
        modifier = modifier,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("progress_report_back_button")
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = tr("Back"))
                    }
                },
                title = { Text(tr("Meri Progress Report")) }
            )
        }
    ) { inner ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(inner)
                .testTag("progress_report_screen"),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (loading) {
                item {
                    Text(
                        tr("Report ban rahi hai..."),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else if (!report.hasData) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            StarRow(stars = 0)
                            Text(
                                tr("Abhi koi quiz ya interview nahi diya"),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                tr("Pehla quiz do, phir yahan tumhari report aur star dikhenge. ") +
                                    tr("Har sahi jawab tumhe agle star ke paas le jayega!"),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Button(
                                onClick = onStartQuiz,
                                modifier = Modifier.testTag("progress_report_start_quiz")
                            ) {
                                Text(tr("Pehla quiz do"))
                            }
                        }
                    }
                }
            } else {
                item { StarCard(report) }
                item { SummaryCard(report) }
                report.weakestTopic?.let { weak ->
                    if (report.topics.size > 1 && weak.accuracyPercent < 70) {
                        item {
                            WeakTopicCard(
                                weak = weak,
                                onPractice = { onPracticeTopic(weak.topicTitle) }
                            )
                        }
                    }
                }
                if (report.topics.isNotEmpty()) {
                    item {
                        Text(
                            tr("Topic-wise report"),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    items(report.topics, key = { it.topicTitle }) { topic ->
                        TopicRow(topic)
                    }
                }
                item {
                    OutlinedButton(
                        onClick = {
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, tr("Meri DhiTekhne Progress Report"))
                                putExtra(Intent.EXTRA_TEXT, report.shareText())
                            }
                            context.startActivity(
                                Intent.createChooser(intent, tr("Report share karo"))
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("progress_report_share")
                    ) {
                        Icon(Icons.Rounded.Share, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(tr("Report share karo"))
                    }
                }
            }
        }
    }
}

@Composable
private fun StarCard(report: ProgressReport) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            StarRow(stars = report.stars)
            Text(
                tr(when (report.stars) {
                    5 -> "Legend performance! 🏆"
                    4 -> "Bahut badhiya! Ek star aur paas hai"
                    3 -> "Achha chal raha hai, lage raho"
                    2 -> "Shuruaat ho gayi, practice badhao"
                    else -> "Har legend yahin se shuru karta hai"
                }),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                tr(report.starExplanationHindi()),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

/** Star ek-ek karke chamakte hue aate hain, halki si animation ke saath. */
@Composable
private fun StarRow(stars: Int) {
    var shown by remember(stars) { mutableIntStateOf(0) }
    LaunchedEffect(stars) {
        shown = 0
        repeat(stars) {
            delay(180)
            shown++
        }
    }
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        repeat(5) { index ->
            val filled = index < shown
            val scale by animateFloatAsState(
                targetValue = if (filled) 1.15f else 1f,
                animationSpec = tween(250),
                label = "star_$index"
            )
            Icon(
                imageVector = if (index < stars) Icons.Rounded.Star else Icons.Rounded.StarBorder,
                contentDescription = if (index < stars) tr("Star mila") else tr("Star baki hai"),
                tint = if (index < stars) StarGold
                else MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier
                    .size(40.dp)
                    .scale(scale)
            )
        }
    }
}

@Composable
private fun SummaryCard(report: ProgressReport) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                tr("Kul hisaab"),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            report.quizAccuracyPercent?.let { accuracy ->
                SummaryLine(
                    "Quiz accuracy",
                    trf("%1\$s%% (%2\$s/%3\$s sahi)", accuracy, report.totalCorrect, report.totalQuestions)
                )
                SummaryLine("Quiz attempts", "${report.quizAttempts}")
                report.bestQuizPercent?.let { SummaryLine("Sabse best quiz", "$it%") }
            }
            report.interviewAverage?.let { average ->
                SummaryLine("Interview average", "$average/100")
                SummaryLine("Interviews diye", "${report.interviewCount}")
            }
            report.strongestTopic?.let {
                SummaryLine(
                    "Sabse mazboot topic",
                    trf("%1\$s (%2\$s%%)", tr(it.topicTitle), it.accuracyPercent)
                )
            }
        }
    }
}

@Composable
private fun SummaryLine(label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth()) {
        Text(
            tr(label),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.weight(1f)
        )
        Text(
            tr(value),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
private fun WeakTopicCard(weak: TopicProgress, onPractice: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                tr("Yahan thodi practice chahiye"),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                trf("\"%1\$s\" me abhi %2\$s%% sahi hai. Ek baar phir padh kar quiz do, star badh jayega. Atko to Wanda se poochh lena!", tr(weak.topicTitle), weak.accuracyPercent),
                style = MaterialTheme.typography.bodyMedium
            )
            Button(
                onClick = onPractice,
                modifier = Modifier.testTag("progress_report_practice_weak")
            ) {
                Text(tr("Is topic ki practice karo"))
            }
        }
    }
}

@Composable
private fun TopicRow(topic: TopicProgress) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    tr(topic.topicTitle),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    "${topic.accuracyPercent}%",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            LinearProgressIndicator(
                progress = { topic.accuracyPercent / 100f },
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                trf("%1\$s/%2\$s sahi • %3\$s attempts", topic.correct, topic.total, topic.attempts),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
