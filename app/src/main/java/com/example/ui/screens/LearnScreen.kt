package com.example.ui.screens

import com.example.ui.tr
import com.example.ui.trf

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.OfflinePin
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.SelfImprovement
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.catalog.CurriculumCatalog
import com.example.data.catalog.NotebookAndChallengeCatalog
import com.example.data.model.CurriculumTopic
import com.example.data.model.InteractiveNotebook
import com.example.data.model.LearningTrack
import com.example.data.model.UserProfile
import com.example.ui.components.AccentPill
import com.example.ui.components.DailyChallengeCard
import com.example.ui.components.EngineerJourneyCard
import com.example.ui.components.MetricBadgeTile
import com.example.ui.components.SectionHeader
import com.example.ui.components.SlidingSectionPager
import com.example.ui.components.trackAccentColor
import com.example.ui.theme.CyanPrimaryDark
import com.example.ui.theme.TrackDaAccent
import com.example.ui.theme.TrackDeAccent
import com.example.ui.theme.TrackDsAccent

@Composable
fun LearnScreen(
    profile: UserProfile?,
    onOpenTopic: (String) -> Unit,
    onOpenNotebook: (String) -> Unit,
    onQuickOpenCoding: () -> Unit = {},
    onQuickOpenCareer: () -> Unit = {},
    onQuickOpenPeace: () -> Unit = {},
    onQuickOpenAiSathi: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var selectedTrack by remember { mutableStateOf(LearningTrack.DATA_SCIENTIST) }

    val completedIds = profile?.completedTopicIds?.toSet() ?: emptySet()
    val trackFilters = listOf(
        LearningTrack.DATA_SCIENTIST,
        LearningTrack.DATA_ENGINEER,
        LearningTrack.DATA_ANALYST
    )
    val filteredTopics = remember(selectedTrack) {
        CurriculumCatalog.topics.filter { it.track == selectedTrack }
    }
    val totalTopics = CurriculumCatalog.topics.size
    val completedCount = CurriculumCatalog.topics.count { it.id in completedIds }
    val completionFraction = if (totalTopics == 0) 0f else completedCount.toFloat() / totalTopics.toFloat()

    val pagerState = rememberPagerState(initialPage = 0, pageCount = { 4 })
    SlidingSectionPager(
        tabs = listOf("Home", "Notebooks", "Curriculum", "Vibe Coding"),
        tabTestTags = listOf("learn_tab_home", "learn_tab_notebooks", "learn_tab_curriculum", "learn_tab_vibe_coding"),
        pagerState = pagerState,
        modifier = modifier
    ) { page ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            when (page) {
                0 -> {
        item {
            LearnHeroCard(
                displayName = profile?.displayName ?: "Data Explorer",
                completedCount = completedCount,
                totalTopics = totalTopics,
                completionFraction = completionFraction,
                dailyMinutes = profile?.dailyMinutes?.toInt() ?: 45
            )
        }

        item { EngineerJourneyCard() }

        item { DailyChallengeCard() }

        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MetricBadgeTile(
                    value = "${profile?.xp ?: 0} XP",
                    label = "Mastery",
                    icon = Icons.Rounded.Bolt,
                    tint = TrackDsAccent,
                    modifier = Modifier.weight(1f)
                )
                MetricBadgeTile(
                    value = "${profile?.completedTopicIds?.size ?: 0}/$totalTopics",
                    label = "Modules",
                    icon = Icons.Rounded.LocalFireDepartment,
                    tint = TrackDeAccent,
                    modifier = Modifier.weight(1f)
                )
                MetricBadgeTile(
                    value = "${profile?.solvedChallengeIds?.size ?: 0}",
                    label = "Solved",
                    icon = Icons.Rounded.CheckCircle,
                    tint = TrackDaAccent,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Ultra-Simple 2x2 Quick Start Menu (Easy for everyone)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(
                    title = "What would you like to do?",
                    subtitle = "Tap any card below to get started in 1 click"
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickActionTile(
                        title = "Solve Coding",
                        subtitle = "LeetCode, GFG, HR & GATE",
                        icon = Icons.Rounded.Code,
                        accent = TrackDeAccent,
                        onClick = onQuickOpenCoding,
                        testTag = "quick_tile_coding",
                        modifier = Modifier.weight(1f)
                    )
                    QuickActionTile(
                        title = "Jobs & Career",
                        subtitle = "Interviews & companies",
                        icon = Icons.Rounded.Work,
                        accent = TrackDsAccent,
                        onClick = onQuickOpenCareer,
                        testTag = "quick_tile_career",
                        modifier = Modifier.weight(1f)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    QuickActionTile(
                        title = "Mind Peace",
                        subtitle = "Breathing, songs & quotes",
                        icon = Icons.Rounded.SelfImprovement,
                        accent = TrackDaAccent,
                        onClick = onQuickOpenPeace,
                        testTag = "quick_tile_peace",
                        modifier = Modifier.weight(1f)
                    )
                    QuickActionTile(
                        title = "Wanda se poochho",
                        subtitle = "Padhai, code aur career madad",
                        icon = Icons.Rounded.AutoAwesome,
                        accent = Color(0xFF7A5C7E),
                        onClick = onQuickOpenAiSathi,
                        testTag = "quick_tile_wanda",
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

                }
                1 -> {
        // Interactive Python Notebooks Shelf
        item {
            SectionHeader(
                title = "Interactive Python Notebooks",
                subtitle = "Edit & execute NumPy, Pandas, PySpark & SaaS metric cells offline + AI mentor"
            )
        }

        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(NotebookAndChallengeCatalog.notebooks, key = { it.id }) { notebook ->
                    NotebookPreviewCard(
                        notebook = notebook,
                        onClick = { onOpenNotebook(notebook.id) }
                    )
                }
            }
        }

                }
                2 -> {
        // Curriculum Tracks & Offline Quizzes
        item {
            SectionHeader(
                title = "Curriculum & Offline Quizzes",
                subtitle = "Ek samay ek hi track khulega, slide ki tarah — quizzes offline, instant explanations"
            )
        }

        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(trackFilters) { track ->
                    FilterChip(
                        selected = selectedTrack == track,
                        onClick = { selectedTrack = track },
                        label = { Text(tr(track.label)) },
                        modifier = Modifier.testTag("track_filter_${track.name.lowercase()}")
                    )
                }
            }
        }

        item {
            val trackIndex = trackFilters.indexOf(selectedTrack).coerceAtLeast(0)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = { if (trackIndex > 0) selectedTrack = trackFilters[trackIndex - 1] },
                    enabled = trackIndex > 0,
                    modifier = Modifier.testTag("track_slide_prev")
                ) { Text(tr("← Peeche")) }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = trf("%1\$s · %2\$s / %3\$s", tr(selectedTrack.label), trackIndex + 1, trackFilters.size),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = tr(trackFilters.indices.joinToString(" ") { if (it == trackIndex) "●" else "○" }),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                OutlinedButton(
                    onClick = {
                        if (trackIndex < trackFilters.lastIndex) selectedTrack = trackFilters[trackIndex + 1]
                    },
                    enabled = trackIndex < trackFilters.lastIndex,
                    modifier = Modifier.testTag("track_slide_next")
                ) { Text(tr("Aage →")) }
            }
        }

        items(filteredTopics, key = { it.id }) { topic ->
            TopicCard(
                topic = topic,
                isCompleted = topic.id in completedIds,
                onClick = { onOpenTopic(topic.id) }
            )
        }
                }
                else -> {
                    item {
                        SectionHeader(
                            title = "Vibe Coding — AI ke saath advanced bano",
                            subtitle = "AI ke saath tez code karo, par andha bharosa nahi: prompt, jaanch, test, sudhaar"
                        )
                    }
                    items(VIBE_CODING_STEPS, key = { it.first }) { (title, body) ->
                        VibeInfoCard(title = title, body = body)
                    }
                    item {
                        SectionHeader(
                            title = "Har topic ek jaisa: Guide, Video, Practice",
                            subtitle = "SQL, ML, Data Science, DSA aur nayi languages — legal official source hi"
                        )
                    }
                    items(NEW_LANGUAGES, key = { it.name }) { lang ->
                        LanguageCard(lang = lang)
                    }
                    item {
                        SectionHeader(
                            title = "🤖 AI/ML Hub — hamara main perspective",
                            subtitle = "Career raaste, project ideas aur pakke resources — box bhara hua"
                        )
                    }
                    items(AI_ML_CAREERS, key = { it.first }) { (title, body) -> VibeInfoCard(title = title, body = body) }
                    item { SectionHeader(title = "💡 AI/ML project ideas — aaj se shuru karo", subtitle = "Chhota banao, asal user ko dikhao, phir bada karo") }
                    items(AI_ML_PROJECTS, key = { it.first }) { (title, body) -> VibeInfoCard(title = title, body = body) }
                    item { SectionHeader(title = "📖 AI/ML resources: Guide, Video, Practice", subtitle = "Official, legal, free source hi") }
                    items(AI_ML_RESOURCES, key = { it.name }) { lang -> LanguageCard(lang = lang) }
                    item {
                        SectionHeader(
                            title = "Upcoming branches — aage aur broader 🚀",
                            subtitle = "Taiyaari me hain, imaandari se coming soon — jhootha daava nahi"
                        )
                    }
                    items(UPCOMING_BRANCHES, key = { it.first }) { (title, body) ->
                        VibeInfoCard(title = title, body = body)
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickActionTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(18.dp),
        color = accent.copy(alpha = 0.12f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.4f))
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(accent.copy(alpha = 0.22f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = tr(title),
                    tint = accent,
                    modifier = Modifier.size(22.dp)
                )
            }
            Text(
                text = tr(title),
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = tr(subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
private fun LearnHeroCard(
    displayName: String,
    completedCount: Int,
    totalTopics: Int,
    completionFraction: Float,
    dailyMinutes: Int
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = Color(0xFF0F172A),
        border = BorderStroke(1.dp, Color(0xFF6E5F4E))
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = R.drawable.img_hero_dataforge_1797012789558),
                contentDescription = tr("DhiTekhne learning banner"),
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                Color(0xEE090E1A),
                                Color(0xBB0F172A),
                                Color(0x88090E1A)
                            )
                        )
                    )
            )
            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AccentPill(
                        text = "OFFLINE READY",
                        accentColor = CyanPrimaryDark,
                        icon = Icons.Rounded.OfflinePin
                    )
                    Text(
                        text = trf("%1\$sm / day goal", dailyMinutes),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFCBD5E1)
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = trf("Welcome back, %1\$s", displayName.substringBefore(" ")),
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color(0xFFF8FAFC)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = trf("%1\$s of %2\$s core modules mastered across DS, DE & Analytics", completedCount, totalTopics),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFCBD5E1)
                )
                Spacer(modifier = Modifier.height(14.dp))
                LinearProgressIndicator(
                    progress = { completionFraction.coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(8.dp)
                        .clip(RoundedCornerShape(50)),
                    color = CyanPrimaryDark,
                    trackColor = Color(0xFF4A3D30)
                )
            }
        }
    }
}

@Composable
private fun NotebookPreviewCard(
    notebook: InteractiveNotebook,
    onClick: () -> Unit
) {
    val accent = trackAccentColor(notebook.track)
    Surface(
        modifier = Modifier
            .width(268.dp)
            .clickable(onClick = onClick)
            .testTag("notebook_card_${notebook.id}"),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AccentPill(
                    text = notebook.track.shortLabel + " LAB",
                    accentColor = accent,
                    icon = Icons.Rounded.Terminal
                )
                Text(
                    text = trf("%1\$s cells", notebook.cells.size),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = tr(notebook.title),
                style = MaterialTheme.typography.titleMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = tr(notebook.summary),
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.PlayCircle,
                    contentDescription = tr("Launch notebook"),
                    tint = accent,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = tr("Launch Interactive Notebook"),
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = accent
                )
            }
        }
    }
}

@Composable
private fun TopicCard(
    topic: CurriculumTopic,
    isCompleted: Boolean,
    onClick: () -> Unit
) {
    val accent = trackAccentColor(topic.track)
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("topic_card_${topic.id}"),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(
            width = 1.dp,
            color = if (isCompleted) TrackDaAccent.copy(alpha = 0.45f)
            else MaterialTheme.colorScheme.outlineVariant
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AccentPill(text = topic.track.label, accentColor = accent)
                    AccentPill(text = topic.level.label, accentColor = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                if (isCompleted) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = tr("Completed"),
                        tint = TrackDaAccent,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = tr(topic.title),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = tr(topic.subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.Schedule,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = trf("%1\$s min", topic.estimatedMinutes),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Rounded.Quiz,
                            contentDescription = null,
                            tint = accent,
                            modifier = Modifier.size(15.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = trf("%1\$sQ Offline Quiz", topic.quizQuestions.size),
                            style = MaterialTheme.typography.labelSmall,
                            color = accent
                        )
                    }
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = tr("Open topic"),
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}


private data class LanguageGuide(
    val name: String,
    val why: String,
    val guideUrl: String,
    val videoUrl: String,
    val practiceUrl: String
)

private val UPCOMING_BRANCHES = listOf(
    "🤖 AI & Generative AI — Chalu hai" to "AI/ML Hub upar chalu hai; advanced GenAI taiyaari me hai.",
    "📊 Data Science Advanced — Coming soon" to "Gehri statistics, experimentation aur bade data par kaam.",
    "💹 Finance & FinTech — Coming soon" to "Trading ke peeche ka data, risk aur paisa samajhna.",
    "🛡️ Cybersecurity — Coming soon" to "Surakshit system banana aur raksha karna.",
    "☁️ Cloud & DevOps — Coming soon" to "App ko duniya bhar me chalana aur scale karna.",
    "🦾 Robotics & IoT — Coming soon" to "Sensor, machine aur asal duniya ki takneek.",
    "⛓️ Blockchain & Web3 — Coming soon" to "Smart contract aur vikendrit system.",
    "🧬 HealthTech & Bioinformatics — Coming soon" to "Data se ilaaj aur jeevan vigyaan me madad.",
    "🚀 SpaceTech — Coming soon" to "Satellite data aur antariksh ke bade sapne."
)

private val AI_ML_CAREERS = listOf(
    "🧠 ML Engineer" to "Model banana, train karna, deploy karna. Python, scikit-learn, PyTorch aur API ki samajh.",
    "📊 Data Scientist" to "Data se sawaal ka jawab: statistics, experiment, chart aur kahani. Business samajh sabse badi taakat.",
    "💬 GenAI / LLM Engineer" to "Prompt, RAG, agent aur AI product banana. Wanda jaisi cheez isi raaste se banti hai.",
    "👁️ Computer Vision" to "Photo/video se samajh: detection, OCR, quality check. Factory aur hospital me badi maang.",
    "⚙️ MLOps Engineer" to "Model ko asal duniya me chalana: pipeline, monitoring, kharcha aur bharosa.",
    "🚀 AI Product Builder" to "Chhota AI product bana kar asal user tak le jana — hackathon aur startup ka raasta."
)

private val AI_ML_PROJECTS = listOf(
    "📚 Notes se sawaal-jawab (RAG)" to "Apne class notes daalo, AI unhi se jawab de. Seekh: embedding, search, imaandaar jawab.",
    "🏭 Machine kharab hone se pehle chetaavni" to "Vibration/temperature data se fault pehle pakdo — Field Lab wala asal problem.",
    "📰 Khabar ka saral saar" to "Official RSS headline ko saral Hindi me samjhao, source link ke saath. Copy nahi, saar apne shabdo me.",
    "🧾 Dukaan ka hisaab dost" to "Chhoti dukaan ki bikri ka andaza aur stock salah — data chhota, fayda asal.",
    "🎓 Padhai plan agent" to "Samay aur lakshya do, roz ka plan bane. Wanda se baat karke shuru karo.",
    "🌦️ Kisaan mausam dost" to "Mausam data saral bhasha me: kab boyein, kab paani dein. Gaon ke liye asal kaam."
)

private val AI_ML_RESOURCES = listOf(
    LanguageGuide("Google ML Crash Course", "ML ki neev saral shabdo me, practice ke saath.", "https://developers.google.com/machine-learning/crash-course", "https://www.youtube.com/results?search_query=machine+learning+course+freeCodeCamp", "https://www.kaggle.com/learn"),
    LanguageGuide("Hugging Face Learn", "NLP, LLM aur model istemal karna seekho.", "https://huggingface.co/learn", "https://www.youtube.com/results?search_query=hugging+face+transformers+course", "https://huggingface.co/spaces"),
    LanguageGuide("PyTorch Tutorials", "Deep learning ka official raasta, code ke saath.", "https://pytorch.org/tutorials/", "https://www.youtube.com/results?search_query=pytorch+course+beginner", "https://www.kaggle.com/competitions"),
    LanguageGuide("scikit-learn Guide", "Classic ML ke har model ki official samajh.", "https://scikit-learn.org/stable/user_guide.html", "https://www.youtube.com/results?search_query=scikit+learn+course", "https://www.kaggle.com/learn/intro-to-machine-learning"),
    LanguageGuide("fast.ai Course", "Upar se neeche, pehle bana kar seekho.", "https://course.fast.ai/", "https://www.youtube.com/results?search_query=fastai+practical+deep+learning", "https://www.kaggle.com/competitions"),
    LanguageGuide("Gemini API Docs", "AI product banana: API, prompt aur suraksha.", "https://ai.google.dev/gemini-api/docs", "https://www.youtube.com/results?search_query=build+AI+app+gemini+api+tutorial", "https://aistudio.google.com/")
)

private val VIBE_CODING_STEPS = listOf(
    "Step 1: Sahi prompt likho" to "Goal, context, file, expected output aur test saaf likho. Chhota kaam do, ek saath poora app mat maango. Prompt jitna saaf, jawab utna kaam ka.",
    "Step 2: Code jaancho, andha copy nahi" to "AI ka code padho, samjho, security aur galti jaancho. Password/API key kabhi prompt me mat do. Samajh na aaye to AI se line-by-line samjhao.",
    "Step 3: Test aur galti sudharo" to "Code chalao, error padho, chhota test banao. Error ka poora message AI ko do, phir fix jaanch kar lagao. Git me chhote commit rakho taaki galti wapas ho sake.",
    "Step 4: Advanced banna" to "AI se sirf jawab nahi, design, trade-off aur behtar tareeka poochho. Khud code likhne ki practice bhi rakho — interview me samajh kaam aayegi, copy nahi."
)

private val NEW_LANGUAGES = listOf(
    LanguageGuide("Python", "Data, automation aur ML ki neev.", "https://docs.python.org/3/tutorial/", "https://www.youtube.com/results?search_query=Python+beginner+course+freeCodeCamp", "https://www.hackerrank.com/domains/python"),
    LanguageGuide("JavaScript", "Web ka dil — browser aur Node dono.", "https://developer.mozilla.org/en-US/docs/Web/JavaScript/Guide", "https://www.youtube.com/results?search_query=JavaScript+beginner+course+The+Net+Ninja", "https://www.hackerrank.com/domains/javascript"),
    LanguageGuide("TypeScript", "JavaScript me type suraksha — bade project me galti pehle pakdo.", "https://www.typescriptlang.org/docs/handbook/intro.html", "https://www.youtube.com/results?search_query=TypeScript+beginner+course+freeCodeCamp", "https://www.typescriptlang.org/play"),
    LanguageGuide("Java", "Backend aur Android ki purani majboot neev.", "https://dev.java/learn/", "https://www.youtube.com/results?search_query=Java+beginner+course+freeCodeCamp", "https://www.hackerrank.com/domains/java"),
    LanguageGuide("Kotlin", "Android aur backend — null safety, coroutines, Compose ki neev.", "https://kotlinlang.org/docs/home.html", "https://www.youtube.com/results?search_query=Kotlin+beginner+course+Android+freeCodeCamp", "https://play.kotlinlang.org/"),
    LanguageGuide("C++", "DSA aur system code ke liye tez bhasha.", "https://www.learncpp.com/", "https://www.youtube.com/results?search_query=C%2B%2B+beginner+course+freeCodeCamp", "https://www.hackerrank.com/domains/cpp"),
    LanguageGuide("Rust", "Ownership, borrowing, error handling — tez aur surakshit system code.", "https://doc.rust-lang.org/book/", "https://www.youtube.com/results?search_query=Rust+beginner+course+freeCodeCamp", "https://github.com/rust-lang/rustlings"),
    LanguageGuide("Go", "Backend, API aur cloud tools — saaf bhasha, tez compile.", "https://go.dev/learn/", "https://www.youtube.com/results?search_query=Go+Golang+beginner+course+freeCodeCamp", "https://go.dev/tour/"),
    LanguageGuide("SQL Advanced", "Join, index, transaction, window function — data kaam ke liye.", "https://www.postgresql.org/docs/current/tutorial.html", "https://www.youtube.com/results?search_query=advanced+SQL+window+functions+index+tutorial", "https://sqlbolt.com/"),
    LanguageGuide("ML", "Model, training, evaluation — Google ML crash course se shuru karo.", "https://developers.google.com/machine-learning/crash-course", "https://www.youtube.com/results?search_query=machine+learning+course+freeCodeCamp", "https://www.kaggle.com/learn"),
    LanguageGuide("Data Science", "Pandas se data saaf karna, groupby, merge aur chart banana.", "https://pandas.pydata.org/docs/user_guide/index.html", "https://www.youtube.com/results?search_query=data+science+python+pandas+course+freeCodeCamp", "https://www.kaggle.com/learn/pandas"),
    LanguageGuide("DSA", "Array, tree, graph, sorting — interview ki neev.", "https://www.geeksforgeeks.org/data-structures/", "https://www.youtube.com/results?search_query=data+structures+algorithms+course+freeCodeCamp", "https://leetcode.com/problemset/"),
    LanguageGuide("HTML & CSS", "Accessible, semantic web page aur styling.", "https://developer.mozilla.org/en-US/docs/Learn_web_development", "https://www.youtube.com/results?search_query=HTML+CSS+beginner+project+freeCodeCamp", "https://www.frontendmentor.io/challenges")
)
@Composable
private fun VibeInfoCard(title: String, body: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(tr(title), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(tr(body), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun LanguageCard(lang: LanguageGuide) {
    val context = LocalContext.current
    fun open(url: String) {
        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
    }
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(tr(lang.name), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(tr(lang.why), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { open(lang.guideUrl) }, modifier = Modifier.weight(1f)) { Text(tr("Guide")) }
                OutlinedButton(onClick = { open(lang.videoUrl) }, modifier = Modifier.weight(1f)) { Text(tr("Video")) }
                OutlinedButton(onClick = { open(lang.practiceUrl) }, modifier = Modifier.weight(1f)) { Text(tr("Practice")) }
            }
        }
    }
}
