package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SelfImprovement
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.catalog.LegendCard
import com.example.data.catalog.PlaylistCategory
import com.example.data.catalog.RefreshmentCatalog
import com.example.ui.components.AccentPill
import com.example.ui.components.SectionHeader
import com.example.ui.theme.TrackDaAccent
import com.example.ui.theme.TrackDeAccent
import com.example.ui.theme.TrackDsAccent
import java.util.Calendar
import kotlinx.coroutines.delay

/**
 * Refreshment section: padhai ke beech saans lene ki jagah.
 * Teen hisse — Legend cards, Mind Chill exercises, Legend Playlist.
 * Koi tracking nahi, koi data bahar nahi jata.
 */
@Composable
fun WellnessMotivationScreen(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var activeTab by remember { mutableIntStateOf(0) } // 0 Legends, 1 Mind Chill, 2 Playlist
    var selectedCategory by remember { mutableStateOf("Sab") }

    val openUrl: (String) -> Unit = { url ->
        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
    }

    val todayLegend = remember {
        RefreshmentCatalog.legendOfTheDay(Calendar.getInstance().get(Calendar.DAY_OF_YEAR))
    }

    val pagerState = rememberPagerState(initialPage = 0, pageCount = { 3 })
    val scope = rememberCoroutineScope()
    LaunchedEffect(pagerState.currentPage) { activeTab = pagerState.currentPage }

    Column(modifier = modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(text = "Refreshment", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(
                text = "Thak gaye ho? Saans lo, legend se seekho. Ungli se slide karo ya upar ke tab dabao.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(10.dp))
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(selected = activeTab == 0, onClick = { scope.launch { pagerState.animateScrollToPage(0) } }, shape = SegmentedButtonDefaults.itemShape(0, 3), modifier = Modifier.testTag("refreshment_tab_legends")) { Text("Legends") }
                SegmentedButton(selected = activeTab == 1, onClick = { scope.launch { pagerState.animateScrollToPage(1) } }, shape = SegmentedButtonDefaults.itemShape(1, 3), modifier = Modifier.testTag("refreshment_tab_mind_chill")) { Text("Mind Chill") }
                SegmentedButton(selected = activeTab == 2, onClick = { scope.launch { pagerState.animateScrollToPage(2) } }, shape = SegmentedButtonDefaults.itemShape(2, 3), modifier = Modifier.testTag("refreshment_tab_playlist")) { Text("Playlist") }
            }
            Spacer(Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                repeat(3) { i ->
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .size(if (i == activeTab) 10.dp else 8.dp)
                            .background(
                                color = if (i == activeTab) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant,
                                shape = CircleShape
                            )
                    )
                }
            }
        }

        HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                when (page) {
                    0 -> {
                        item { SectionHeader(title = "Aaj ke Legend", subtitle = "Roz ek naya legend, card par tap karke seekh kholo") }
                        item { LegendFlipCard(legend = todayLegend, isToday = true) }
                        item { SectionHeader(title = "Sab Legends", subtitle = "Har card me ek seekh aur aaj ka ek chhota action") }
                        item {
                            Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                RefreshmentCatalog.categories.forEach { category ->
                                    FilterChip(selected = selectedCategory == category, onClick = { selectedCategory = category }, label = { Text(category) }, modifier = Modifier.testTag("legend_category_$category"))
                                }
                            }
                        }
                        items(RefreshmentCatalog.legendsInCategory(selectedCategory), key = { it.id }) { legend ->
                            LegendFlipCard(legend = legend, isToday = legend.id == todayLegend.id)
                        }
                    }
                    1 -> {
                        item { BreathingCard() }
                        item { EyeRuleCard() }
                        item { StretchCard() }
                    }
                    else -> {
                        item { SectionHeader(title = "Legend Playlist", subtitle = "Gaane YouTube par official channel se khulenge, app me kuch download nahi hota") }
                        items(RefreshmentCatalog.playlist, key = { it.id }) { category ->
                            PlaylistCard(category = category, onOpen = { openUrl(category.youtubeSearchUrl) })
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LegendMonogram(legend: LegendCard, sizeDp: Int = 64) {
    // Halki saans leti gradient ring — zinda lage, bhaari na pade.
    val transition = rememberInfiniteTransition(label = "legend_ring")
    val pulse by transition.animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600),
            repeatMode = RepeatMode.Reverse
        ),
        label = "legend_ring_pulse"
    )
    Box(
        modifier = Modifier
            .size(sizeDp.dp)
            .scale(pulse)
            .background(
                Brush.linearGradient(
                    colors = listOf(Color(legend.gradientStartArgb), Color(legend.gradientEndArgb))
                ),
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = legend.initials,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}

@Composable
private fun LegendFlipCard(legend: LegendCard, isToday: Boolean) {
    var flipped by remember(legend.id) { mutableStateOf(false) }
    val rotation by animateFloatAsState(
        targetValue = if (flipped) 180f else 0f,
        animationSpec = tween(durationMillis = 450),
        label = "legend_card_flip"
    )
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { flipped = !flipped }
            .testTag("legend_card_${legend.id}"),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(
            1.dp,
            if (isToday) TrackDeAccent.copy(alpha = 0.6f)
            else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    rotationY = rotation
                    cameraDistance = 14f * density
                }
        ) {
            if (rotation <= 90f) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LegendMonogram(legend = legend)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        if (isToday) {
                            AccentPill(
                                text = "AAJ KE LEGEND",
                                accentColor = TrackDeAccent,
                                icon = Icons.Rounded.AutoAwesome
                            )
                        }
                        Text(legend.name, style = MaterialTheme.typography.titleMedium)
                        Text(
                            legend.category,
                            style = MaterialTheme.typography.labelSmall,
                            color = TrackDaAccent
                        )
                        Text(
                            legend.field,
                            style = MaterialTheme.typography.labelSmall,
                            color = TrackDeAccent
                        )
                        Text(
                            "Seekh dekhne ke liye card par tap karo",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .graphicsLayer { rotationY = 180f },
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        legend.name,
                        style = MaterialTheme.typography.titleSmall,
                        color = TrackDeAccent
                    )
                    Text(legend.seekh, style = MaterialTheme.typography.bodyMedium)
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp),
                        color = TrackDsAccent.copy(alpha = 0.10f)
                    ) {
                        Text(
                            text = "Aaj ka action: ${legend.aajKaAction}",
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BreathingCard() {
    var running by remember { mutableStateOf(false) }
    var secondInCycle by remember { mutableIntStateOf(0) } // 4-4-4 = 12 second ka cycle
    var rounds by remember { mutableIntStateOf(0) }

    LaunchedEffect(running) {
        while (running) {
            delay(1000L)
            val next = secondInCycle + 1
            if (next >= 12) {
                secondInCycle = 0
                rounds += 1
            } else {
                secondInCycle = next
            }
        }
    }

    val phaseLabel = when {
        !running -> "Start dabao, 4-4-4 saans shuru karo"
        secondInCycle < 4 -> "Saans andar lo (${4 - secondInCycle})"
        secondInCycle < 8 -> "Roko, shaant raho (${8 - secondInCycle})"
        else -> "Saans bahar chhodo (${12 - secondInCycle})"
    }
    val targetScale = when {
        !running -> 0.85f
        secondInCycle < 4 -> 1.18f
        secondInCycle < 8 -> 1.18f
        else -> 0.78f
    }
    val orbScale by animateFloatAsState(
        targetValue = targetScale,
        animationSpec = tween(durationMillis = 900),
        label = "breath_orb_scale"
    )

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
                "4-4-4 Breathing",
                style = MaterialTheme.typography.titleMedium,
                color = TrackDaAccent
            )
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .scale(orbScale)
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
                    contentDescription = "Saans ka sanket",
                    tint = Color.White,
                    modifier = Modifier.size(38.dp)
                )
            }
            Text(
                phaseLabel,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
            )
            if (rounds > 0) {
                Text(
                    "Poore round: $rounds",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Button(
                onClick = {
                    running = !running
                    if (!running) secondInCycle = 0
                },
                modifier = Modifier.testTag("toggle_breathing_button")
            ) {
                Icon(
                    imageVector = if (running) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(if (running) "Roko" else "Start karo")
            }
        }
    }
}

@Composable
private fun EyeRuleCard() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text("20-20-20 Aankhon ka niyam", style = MaterialTheme.typography.titleMedium)
            Text(
                "Har 20 minute screen ke baad, 20 feet door ki cheez ko 20 second dekho. " +
                    "Aankhein thakegi nahi, dhyaan bhi taaza rahega.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun StretchCard() {
    val steps = listOf(
        "Gardan ko dheere se daayein ghumao, 5 second ruko, phir baayein.",
        "Kandhe kaan tak uthao, 3 second roko, phir dheere chhodo. 3 baar karo.",
        "Kalaai ko gol ghumao, dono haathon se, 10-10 baar.",
        "Khade hokar 2 minute idhar-udhar chalo, paani piyo."
    )
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("Gardan-Kandha Stretch", style = MaterialTheme.typography.titleMedium)
            steps.forEachIndexed { index, step ->
                Text(
                    "${index + 1}. $step",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun PlaylistCard(category: PlaylistCategory, onOpen: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Rounded.MusicNote,
                    contentDescription = null,
                    tint = TrackDaAccent,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(category.title, style = MaterialTheme.typography.titleSmall)
            }
            Text(
                category.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            OutlinedButton(
                onClick = onOpen,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("playlist_open_${category.id}")
            ) {
                Icon(
                    Icons.AutoMirrored.Rounded.OpenInNew,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text("YouTube par suno (bahar khulega)")
            }
        }
    }
}
