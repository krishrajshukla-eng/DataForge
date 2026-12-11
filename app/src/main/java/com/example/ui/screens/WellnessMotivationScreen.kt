package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.FormatQuote
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SelfImprovement
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.catalog.CareerAndWellnessCatalog
import com.example.data.model.LegendQuote
import com.example.data.model.MindPeaceSong
import com.example.ui.components.AccentPill
import com.example.ui.components.SectionHeader
import com.example.ui.theme.TrackDaAccent
import com.example.ui.theme.TrackDeAccent
import com.example.ui.theme.TrackDsAccent
import kotlinx.coroutines.delay

@Composable
fun WellnessMotivationScreen(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var activeTab by remember { mutableIntStateOf(0) } // 0 = Legendary Motivation, 1 = Mind Peace Mode

    // Interactive 4-7-8 Breathing Timer state
    var breathingRunning by remember { mutableStateOf(false) }
    var breathCycleSecond by remember { mutableIntStateOf(0) }

    LaunchedEffect(breathingRunning) {
        while (breathingRunning) {
            delay(1000L)
            breathCycleSecond = (breathCycleSecond + 1) % 19 // 4s inhale + 7s hold + 8s exhale
        }
    }

    val breathPhaseLabel = when {
        !breathingRunning -> "Tap Start for 4-7-8 Calm"
        breathCycleSecond < 4 -> "Inhale Gently (${4 - breathCycleSecond}s)"
        breathCycleSecond < 11 -> "Hold Calmly (${11 - breathCycleSecond}s)"
        else -> "Exhale Slowly (${19 - breathCycleSecond}s)"
    }
    val targetOrbScale = when {
        !breathingRunning -> 0.85f
        breathCycleSecond < 4 -> 1.15f
        breathCycleSecond < 11 -> 1.18f
        else -> 0.78f
    }
    val animatedOrbScale by animateFloatAsState(
        targetValue = targetOrbScale,
        animationSpec = tween(durationMillis = 900),
        label = "breath_orb_scale"
    )

    val openUrl: (String) -> Unit = { url ->
        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = activeTab == 0,
                    onClick = { activeTab = 0 },
                    shape = SegmentedButtonDefaults.itemShape(0, 2),
                    modifier = Modifier.testTag("wellness_tab_motivation")
                ) {
                    Text("Legendary Motivation")
                }
                SegmentedButton(
                    selected = activeTab == 1,
                    onClick = { activeTab = 1 },
                    shape = SegmentedButtonDefaults.itemShape(1, 2),
                    modifier = Modifier.testTag("wellness_tab_mind_peace")
                ) {
                    Text("Mind Peace Mode")
                }
            }
        }

        if (activeTab == 0) {
            // MOTIVATION HERO ARTWORK
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = Color(0xFF0E172A),
                    border = BorderStroke(1.dp, Color(0xFF28364F))
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_motivation_legends_1797014360456),
                            contentDescription = "Inspirational scientific achievement sunrise artwork",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.matchParentSize()
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(Color(0x990B1120), Color(0xEC0B1120))
                                    )
                                )
                        )
                        Column(modifier = Modifier.padding(18.dp)) {
                            AccentPill(
                                text = "HALL OF SCIENTIFIC LEGENDS",
                                accentColor = TrackDeAccent,
                                icon = Icons.Rounded.AutoAwesome
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "Fuel Your Ambition With Timeless Thinkers",
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color(0xFFF8FAFC)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Wisdom from Dr. A.P.J. Abdul Kalam, Swami Vivekananda, Aryabhata, Srinivasa Ramanujan, Sir C.V. Raman, Einstein, Curie & Tesla.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFCBD5E1)
                            )
                        }
                    }
                }
            }

            items(CareerAndWellnessCatalog.legendaryQuotes, key = { it.id }) { legend ->
                LegendQuoteCard(legend = legend)
            }
        } else {
            // MIND PEACE MODE HERO ARTWORK
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = Color(0xFF0B1426),
                    border = BorderStroke(1.dp, Color(0xFF243B55))
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_mind_peace_1797014375848),
                            contentDescription = "Serene twilight lake aurora artwork for mind peace",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.matchParentSize()
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(Color(0x88091220), Color(0xEB091220))
                                    )
                                )
                        )
                        Column(modifier = Modifier.padding(18.dp)) {
                            AccentPill(
                                text = "MIND PEACE & GOOD VIBES",
                                accentColor = TrackDaAccent,
                                icon = Icons.Rounded.SelfImprovement
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "Breathe, Reset & Enter Deep Calm Flow",
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color(0xFFF8FAFC)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Take 2 minutes to calm exam stress, listen to soothing focus playlists, and return to coding refreshed.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFCBD5E1)
                            )
                        }
                    }
                }
            }

            // Guided 4-7-8 Breathing Card
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    color = TrackDaAccent.copy(alpha = 0.08f),
                    border = BorderStroke(1.dp, TrackDaAccent.copy(alpha = 0.35f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "4-7-8 Guided Breathing Reset",
                            style = MaterialTheme.typography.titleMedium,
                            color = TrackDaAccent
                        )
                        Box(
                            modifier = Modifier
                                .size(110.dp)
                                .scale(animatedOrbScale)
                                .background(
                                    Brush.radialGradient(
                                        listOf(TrackDaAccent.copy(alpha = 0.6f), TrackDsAccent.copy(alpha = 0.15f))
                                    ),
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.SelfImprovement,
                                contentDescription = "Breathing indicator",
                                tint = Color.White,
                                modifier = Modifier.size(38.dp)
                            )
                        }
                        Text(
                            text = breathPhaseLabel,
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
                        )
                        Button(
                            onClick = {
                                breathingRunning = !breathingRunning
                                if (!breathingRunning) breathCycleSecond = 0
                            },
                            modifier = Modifier.testTag("toggle_breathing_button")
                        ) {
                            Icon(
                                imageVector = if (breathingRunning) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (breathingRunning) "Pause Breathing" else "Start 4-7-8 Breathing")
                        }
                    }
                }
            }

            // Good-Vibes & Focus Song Suggestions
            item {
                SectionHeader(
                    title = "Good-Vibes & Focus Songs",
                    subtitle = "Handpicked calming instrumentals, Indian classical flute, lo-fi beats & ambient rain"
                )
            }

            items(CareerAndWellnessCatalog.mindPeaceSongs, key = { it.id }) { song ->
                SongSuggestionCard(song = song, onListen = { openUrl(song.listenUrl) })
            }

            // Calm Affirmations
            item {
                SectionHeader(
                    title = "Positive Study Affirmations",
                    subtitle = "Quiet reminders for steady, burnout-free growth"
                )
            }

            items(CareerAndWellnessCatalog.mindPeaceAffirmations) { affirmation ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Text(
                        text = "✦ $affirmation",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun LegendQuoteCard(legend: LegendQuote) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.FormatQuote,
                    contentDescription = null,
                    tint = TrackDeAccent,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Column {
                    Text(legend.figureName, style = MaterialTheme.typography.titleMedium)
                    Text(
                        legend.eraAndTitle,
                        style = MaterialTheme.typography.labelSmall,
                        color = TrackDeAccent
                    )
                }
            }
            Text(
                text = "“${legend.quote}”",
                style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                color = MaterialTheme.colorScheme.onSurface
            )
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                color = TrackDsAccent.copy(alpha = 0.08f)
            ) {
                Text(
                    text = "Action Takeaway: ${legend.takeaway}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}

@Composable
private fun SongSuggestionCard(song: MindPeaceSong, onListen: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    Icon(Icons.Rounded.MusicNote, contentDescription = null, tint = TrackDaAccent, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(song.title, style = MaterialTheme.typography.titleSmall)
                }
                AccentPill(text = song.vibeCategory, accentColor = TrackDaAccent)
            }
            Text(song.artistOrStyle, style = MaterialTheme.typography.labelSmall, color = TrackDsAccent)
            Text(
                song.moodBenefit,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            OutlinedButton(
                onClick = onListen,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Play Good-Vibes Track")
            }
        }
    }
}
