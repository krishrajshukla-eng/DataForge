package com.example.ui.screens

import com.example.ui.tr
import com.example.ui.trf

import android.content.Intent
import android.net.Uri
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Business
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.WorkOutline
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.catalog.AiHelperCatalog
import com.example.data.firebase.dataForgeFirestore
import com.example.data.catalog.CareerAndWellnessCatalog
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import org.json.JSONObject
import com.example.data.model.CareerGrowthComparison
import com.example.data.model.CompanyOpportunity
import com.example.data.model.InterviewEvaluationResult
import com.example.data.model.InterviewReport
import com.example.data.model.SkillDescriptor
import com.example.data.model.SocialMentor
import com.example.data.model.UiState
import com.example.ui.components.AccentPill
import com.example.ui.components.SectionHeader
import com.example.ui.theme.TrackDaAccent
import com.example.ui.theme.TrackDeAccent
import com.example.ui.theme.TrackDsAccent
import com.example.ui.theme.TrackResearchAccent
import com.example.viewmodel.InterviewEvalUiState

private val CAREER_TABS = listOf(
    "Interview & Recruiter",
    "Jobs & Companies",
    "Skills & Job/Biz",
    "Social Legends",
    "Hackathon",
    "AI Helper",
    "News"
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun CareerHubScreen(
    interviewEvalState: InterviewEvalUiState,
    interviewReportsState: UiState<List<InterviewReport>>,
    onEvaluateInterview: (
        mode: String,
        candidateName: String,
        sector: String,
        roleTitle: String,
        questionAsked: String,
        candidateAnswer: String
    ) -> Unit,
    onResetInterviewEval: () -> Unit,
    onOpenPortfoliosHub: () -> Unit,
    modifier: Modifier = Modifier,
    initialTab: Int = 0
) {
    val context = LocalContext.current
    var selectedTab by remember(initialTab) { mutableIntStateOf(initialTab.coerceIn(0, CAREER_TABS.lastIndex)) }

    // Interview / Recruiter Lab State
    var isRecruiterMode by remember { mutableStateOf(false) }
    var selectedSector by remember { mutableStateOf(CareerAndWellnessCatalog.interviewSectors.first()) }
    var candidateName by remember { mutableStateOf("") }
    var roleTitle by remember { mutableStateOf("Data Scientist") }
    var questionText by remember {
        mutableStateOf(
            CareerAndWellnessCatalog.sampleInterviewQuestions[CareerAndWellnessCatalog.interviewSectors.first()]
                ?.first().orEmpty()
        )
    }
    var answerText by remember { mutableStateOf("") }

    val openUrl: (String) -> Unit = { url ->
        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    SectionHeader(
                        title = "Career, Jobs & Interview Lab",
                        subtitle = "Candidate & Recruiter AI capability rating, companies, skills, job vs business & social mentors"
                    )
                }
            }
        }

        // Quick link to Projects, GitHub Repos & Books Library
        item {
            OutlinedButton(
                onClick = onOpenPortfoliosHub,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("open_portfolios_library_button")
            ) {
                Icon(Icons.Rounded.RocketLaunch, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(tr("Open Real-World Portfolios, GitHub Repos & Books"))
            }
        }

        // 4-section selector chips
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                CAREER_TABS.forEachIndexed { idx, label ->
                    item(key = label) {
                        FilterChip(
                            selected = selectedTab == idx,
                            onClick = { selectedTab = idx },
                            label = { Text(tr(label)) },
                            modifier = Modifier.testTag("career_subtab_$idx")
                        )
                    }
                }
            }
        }

        when (selectedTab) {
            0 -> {
                // INTERVIEW & RECRUITER CAPABILITY LAB
                item {
                    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                        SegmentedButton(
                            selected = !isRecruiterMode,
                            onClick = { isRecruiterMode = false },
                            shape = SegmentedButtonDefaults.itemShape(0, 2),
                            modifier = Modifier.testTag("interview_mode_candidate")
                        ) {
                            Text(tr("Candidate Training"))
                        }
                        SegmentedButton(
                            selected = isRecruiterMode,
                            onClick = { isRecruiterMode = true },
                            shape = SegmentedButtonDefaults.itemShape(1, 2),
                            modifier = Modifier.testTag("interview_mode_recruiter")
                        ) {
                            Text(tr("Recruiter / Employer"))
                        }
                    }
                }

                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            AccentPill(
                                text = if (isRecruiterMode) "RECRUITER CAPABILITY INTERVIEW" else "INDUSTRIAL & COMPANY MOCK INTERVIEW",
                                accentColor = if (isRecruiterMode) TrackDeAccent else TrackDsAccent,
                                icon = if (isRecruiterMode) Icons.Rounded.Groups else Icons.Rounded.Psychology
                            )
                            Text(
                                text = tr(if (isRecruiterMode)
                                    "Evaluate any job applicant's technical answer. AI scores capability across Technical, Problem Solving & Communication and issues a CAPABLE / DEVELOPING / NEEDS_PRACTICE hiring verdict."
                                else
                                    "Practice real industrial & company interviews across sectors and get an impartial capability rating."),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Text(tr("Select Industry Sector"), style = MaterialTheme.typography.labelLarge)
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                items(CareerAndWellnessCatalog.interviewSectors) { sec ->
                                    FilterChip(
                                        selected = selectedSector == sec,
                                        onClick = {
                                            selectedSector = sec
                                            val firstQ = CareerAndWellnessCatalog.sampleInterviewQuestions[sec]?.firstOrNull()
                                            if (firstQ != null) questionText = firstQ
                                            onResetInterviewEval()
                                        },
                                        label = { Text(tr(sec)) }
                                    )
                                }
                            }

                            val presetQs = CareerAndWellnessCatalog.sampleInterviewQuestions[selectedSector].orEmpty()
                            if (presetQs.isNotEmpty()) {
                                Text(tr("Tap a Preset Question or Edit Below:"), style = MaterialTheme.typography.labelSmall)
                                presetQs.forEachIndexed { i, q ->
                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { questionText = q },
                                        shape = RoundedCornerShape(10.dp),
                                        color = if (questionText == q) TrackDsAccent.copy(alpha = 0.14f)
                                        else MaterialTheme.colorScheme.surface,
                                        border = BorderStroke(
                                            1.dp,
                                            if (questionText == q) TrackDsAccent else MaterialTheme.colorScheme.outlineVariant
                                        )
                                    ) {
                                        Text(
                                            text = trf("Q%1\$s: %2\$s", i + 1, tr(q)),
                                            style = MaterialTheme.typography.bodySmall,
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                }
                            }

                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedTextField(
                                    value = candidateName,
                                    onValueChange = { candidateName = it },
                                    label = { Text(tr(if (isRecruiterMode) "Candidate Name" else "Your Name")) },
                                    singleLine = true,
                                    modifier = Modifier.weight(1f)
                                )
                                OutlinedTextField(
                                    value = roleTitle,
                                    onValueChange = { roleTitle = it },
                                    label = { Text(tr("Target Role")) },
                                    singleLine = true,
                                    modifier = Modifier.weight(1f)
                                )
                            }

                            OutlinedTextField(
                                value = questionText,
                                onValueChange = { questionText = it },
                                label = { Text(tr("Interview Question")) },
                                minLines = 2,
                                maxLines = 3,
                                modifier = Modifier.fillMaxWidth()
                            )

                            OutlinedTextField(
                                value = answerText,
                                onValueChange = { answerText = it },
                                label = { Text(tr(if (isRecruiterMode) "Candidate's Response" else "Your Answer")) },
                                placeholder = { Text(tr("Explain methodology, metrics, trade-offs, and architecture...")) },
                                minLines = 4,
                                maxLines = 7,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("interview_answer_input")
                            )

                            Button(
                                onClick = {
                                    onEvaluateInterview(
                                        if (isRecruiterMode) "RECRUITER" else "CANDIDATE",
                                        candidateName,
                                        selectedSector,
                                        roleTitle,
                                        questionText,
                                        answerText
                                    )
                                },
                                enabled = interviewEvalState !is InterviewEvalUiState.Evaluating,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("evaluate_interview_button")
                            ) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    tr(if (isRecruiterMode) "Rate Candidate Capability (AI)"
                                    else "Evaluate My Interview Answer (AI)")
                                )
                            }
                        }
                    }
                }

                // Live Evaluation Result
                when (interviewEvalState) {
                    InterviewEvalUiState.Evaluating -> {
                        item {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                color = TrackDsAccent.copy(alpha = 0.1f)
                            ) {
                                Row(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    CircularProgressIndicator(modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(tr("Scoring technical depth, problem solving & capability verdict..."))
                                }
                            }
                        }
                    }
                    is InterviewEvalUiState.Error -> {
                        item {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(14.dp),
                                color = TrackResearchAccent.copy(alpha = 0.12f),
                                border = BorderStroke(1.dp, TrackResearchAccent.copy(alpha = 0.4f))
                            ) {
                                Text(
                                    text = tr(interviewEvalState.message),
                                    color = TrackResearchAccent,
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                        }
                    }
                    is InterviewEvalUiState.Success -> {
                        item {
                            EvaluationResultCard(result = interviewEvalState.result)
                        }
                    }
                    InterviewEvalUiState.Idle -> Unit
                }

                // Saved Cloud Interview Reports History
                item {
                    SectionHeader(
                        title = "Saved Capability Scorecards",
                        subtitle = "Your past Candidate & Recruiter evaluations synced to cloud"
                    )
                }

                when (interviewReportsState) {
                    UiState.Loading -> {
                        item { CircularProgressIndicator(modifier = Modifier.padding(12.dp)) }
                    }
                    is UiState.Error -> {
                        item {
                            Text(
                                text = tr(interviewReportsState.message),
                                color = TrackResearchAccent,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                    is UiState.Success -> {
                        if (interviewReportsState.data.isEmpty()) {
                            item {
                                Text(
                                    text = tr("No saved interviews yet. Complete an evaluation above to store your first capability scorecard."),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        } else {
                            items(interviewReportsState.data, key = { it.id }) { report ->
                                SavedReportCard(report = report)
                            }
                        }
                    }
                }
            }

            1 -> {
                // JOBS & COMPANIES DIRECTORY
                item {
                    SectionHeader(
                        title = "Target Companies & Organizations",
                        subtitle = "Where to apply across Big Tech, AI Hardware, Lakehouse, FinTech, Aerospace & Industrial AI"
                    )
                }
                items(CareerAndWellnessCatalog.companiesDirectory, key = { it.id }) { company ->
                    CompanyCard(company = company, onOpenCareers = { openUrl(company.careersUrl) })
                }
            }

            2 -> {
                // STREAM SUGGESTIONS, JOB VS BUSINESS GROWTH & SKILLS MATRIX
                item {
                    SectionHeader(
                        title = "Stream Selection: Job vs Business Growth",
                        subtitle = "Compare corporate career ladders with startup & independent business paths"
                    )
                }
                items(CareerAndWellnessCatalog.careerGrowthPaths, key = { it.streamTitle }) { growth ->
                    CareerGrowthCard(growth = growth)
                }

                item {
                    SectionHeader(
                        title = "Core Skills Matrix & Mastery Checklist",
                        subtitle = "Exact competencies hiring managers & clients verify"
                    )
                }
                items(CareerAndWellnessCatalog.skillDescriptors, key = { it.id }) { skill ->
                    SkillDescriptorCard(skill = skill)
                }
            }

            4 -> {
                // HACKATHON GUIDE & NEWS (official source links, no copied news)
                item {
                    SectionHeader(
                        title = "Hackathon Guide & News",
                        subtitle = "Taiyaari, team, problem, demo — aur khabar official source se"
                    )
                }
                items(HACKATHON_GUIDE, key = { it.first }) { (title, body) ->
                    GuideCard(title = title, body = body)
                }
                item {
                    SectionHeader(
                        title = "Khabar aur mauke",
                        subtitle = "Live khabar ka daava nahi — taaza tareekh official link par jaancho"
                    )
                }
                items(NEWS_SOURCES, key = { it.first }) { (title, body, url) ->
                    NewsSourceCard(title = title, body = body, onOpen = { openUrl(url) })
                }
            }

            5 -> {
                item {
                    SectionHeader(
                        title = "AI Helper — kaunsa agent kis kaam ke liye",
                        subtitle = trf("%1\$s AI agents ka brief, keemat official link par jaanchna", AiHelperCatalog.agents.size)
                    )
                }
                item { AiHelperSection(openUrl = openUrl) }
            }

            6 -> {
                item {
                    SectionHeader(
                        title = "News — top khabar pakke srot se",
                        subtitle = "Headline, srot, tareekh aur official link. Khabar copy nahi hoti."
                    )
                }
                item { LiveNewsSection(openUrl = openUrl) }
                item { NewsSubmitSection() }
            }

            3 -> {
                // LINKEDIN LEGENDS, INSTAGRAM & YOUTUBE MENTORS
                item {
                    SectionHeader(
                        title = "LinkedIn Legends & Social Mentors",
                        subtitle = "Top voices on LinkedIn, Instagram & YouTube for daily career growth & DSA/AI prep"
                    )
                }
                items(CareerAndWellnessCatalog.socialMentors, key = { it.id }) { mentor ->
                    SocialMentorCard(mentor = mentor, onOpenProfile = { openUrl(mentor.profileUrl) })
                }
            }
        }

        // Career ke neeche khali jagah nahi — drawing, sources aur hausla
        item {
            SectionHeader(
                title = "🎓💼 Career dost — drawing, sources aur hausla",
                subtitle = "College se job tak ka safar, pakke sources, apne shabdo ke thoughts"
            )
        }
        items(CAREER_FILL_CARDS, key = { it.first }) { (title, body) ->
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
        items(CAREER_SOURCES, key = { it.first }) { (title, url) ->
            OutlinedButton(onClick = { openUrl(url) }, modifier = Modifier.fillMaxWidth()) {
                Text(trf("%1\$s — official source kholo ↗", tr(title)))
            }
        }
    }
}

private val CAREER_FILL_CARDS = listOf(
    "🎓📚💻☕ College se shuruaat" to "Class ki padhai ke saath ek chhota project har semester. Degree kagaz hai, project saboot hai.",
    "💼📄🤝🏢 Pehli job ki taiyaari" to "Resume ek page, GitHub par chalta hua kaam, interview ki roz thodi practice.",
    "📈🧾🏪🚀 Business soch" to "Naukri ho ya apna kaam, graahak ki dikkat samajhna hi asal kala hai.",
    "🔥 Hausla" to "Rukna nahi hai, aapko bahut aage jaana hai. Aaj ka ek chhota kadam kal ki badi jeet hai.",
    "🌱 Roz thoda, pakka" to "Bade log bhi roz thoda-thoda karke bane the. Gati se zyada disha kaam aati hai.",
    "🛠️ Galti matlab seekh" to "Galti ho gayi to ghabraiye mat. Galti hi batati hai ki seekhna kahan hai."
)

private val CAREER_SOURCES = listOf(
    "LinkedIn Jobs" to "https://www.linkedin.com/jobs/",
    "Unstop — hackathon/internship" to "https://unstop.com/",
    "National Career Service (sarkari)" to "https://www.ncs.gov.in/",
    "GitHub — kaam dikhao" to "https://github.com/",
    "Kaggle — data practice" to "https://www.kaggle.com/",
    "Devpost — hackathon" to "https://devpost.com/"
)

@Composable
private fun EvaluationResultCard(result: InterviewEvaluationResult) {
    val verdictColor = when (result.verdict) {
        "CAPABLE" -> TrackDaAccent
        "DEVELOPING" -> TrackDeAccent
        else -> TrackResearchAccent
    }
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("interview_eval_result_card"),
        shape = RoundedCornerShape(18.dp),
        color = verdictColor.copy(alpha = 0.1f),
        border = BorderStroke(1.5.dp, verdictColor.copy(alpha = 0.55f))
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AccentPill(text = trf("VERDICT: %1\$s", tr(result.verdict)), accentColor = verdictColor)
                Text(
                    text = "${result.overallScore} / 100",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = verdictColor
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(trf("Technical: %1\$s%%", result.technicalScore), style = MaterialTheme.typography.labelMedium)
                Text(trf("Problem Solving: %1\$s%%", result.problemSolvingScore), style = MaterialTheme.typography.labelMedium)
                Text(trf("Clarity: %1\$s%%", result.communicationScore), style = MaterialTheme.typography.labelMedium)
            }
            Text(text = tr(result.summary), style = MaterialTheme.typography.bodySmall)
            if (result.strengths.isNotEmpty()) {
                Text(tr("Strengths:"), style = MaterialTheme.typography.labelLarge, color = TrackDaAccent)
                result.strengths.forEach { s ->
                    Text("• " + tr(s), style = MaterialTheme.typography.bodySmall)
                }
            }
            if (result.improvements.isNotEmpty()) {
                Text(tr("Areas to Improve:"), style = MaterialTheme.typography.labelLarge, color = TrackDeAccent)
                result.improvements.forEach { imp ->
                    Text("• " + tr(imp), style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
private fun SavedReportCard(report: InterviewReport) {
    val verdictColor = when (report.verdict) {
        "CAPABLE" -> TrackDaAccent
        "DEVELOPING" -> TrackDeAccent
        else -> TrackResearchAccent
    }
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
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    AccentPill(text = report.mode, accentColor = TrackDsAccent)
                    AccentPill(text = report.verdict, accentColor = verdictColor)
                }
                Text(
                    text = "${report.overallScore}/100",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = verdictColor
                )
            }
            Text(
                text = trf("%1\$s • %2\$s (%3\$s)", report.candidateName, tr(report.roleTitle), tr(report.sector)),
                style = MaterialTheme.typography.titleSmall
            )
            Text(
                text = tr(report.summary),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CompanyCard(company: CompanyOpportunity, onOpenCareers: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(tr(company.companyName), style = MaterialTheme.typography.titleMedium)
                    Text(
                        tr(company.industry),
                        style = MaterialTheme.typography.labelSmall,
                        color = TrackDsAccent
                    )
                }
                Icon(Icons.Rounded.Business, contentDescription = null, tint = TrackDsAccent)
            }
            Text(
                text = trf("Hiring Roles: %1\$s", company.roles.joinToString(" • ") { tr(it) }),
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium)
            )
            Text(
                text = tr(company.growthOutlook),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                company.requiredSkills.forEach { sk ->
                    AccentPill(text = sk, accentColor = TrackDaAccent)
                }
            }
            OutlinedButton(
                onClick = onOpenCareers,
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(tr("Explore Careers & Apply"))
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CareerGrowthCard(growth: CareerGrowthComparison) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(tr(growth.streamTitle), style = MaterialTheme.typography.titleMedium, color = TrackDsAccent)
            Text(tr(growth.bestFor), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            HorizontalDivider()
            Row(verticalAlignment = Alignment.Top) {
                Icon(Icons.Rounded.WorkOutline, contentDescription = null, tint = TrackDaAccent, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(tr("Job Career Ladder"), style = MaterialTheme.typography.labelLarge, color = TrackDaAccent)
                    Text(tr(growth.jobLadderPath), style = MaterialTheme.typography.bodySmall)
                }
            }
            Row(verticalAlignment = Alignment.Top) {
                Icon(Icons.Rounded.RocketLaunch, contentDescription = null, tint = TrackDeAccent, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(tr("Business & Startup Path"), style = MaterialTheme.typography.labelLarge, color = TrackDeAccent)
                    Text(tr(growth.businessStartupPath), style = MaterialTheme.typography.bodySmall)
                }
            }
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                growth.coreSkills.forEach { sk ->
                    AccentPill(text = sk, accentColor = TrackDsAccent)
                }
            }
        }
    }
}

@Composable
private fun SkillDescriptorCard(skill: SkillDescriptor) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            AccentPill(text = skill.stream, accentColor = TrackDeAccent)
            Text(tr(skill.skillName), style = MaterialTheme.typography.titleSmall)
            Text(
                tr(skill.description),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            skill.masteryChecklist.forEach { item ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = TrackDaAccent, modifier = Modifier.size(14.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(tr(item), style = MaterialTheme.typography.bodySmall)
                }
            }
        }
    }
}

@Composable
private fun SocialMentorCard(mentor: SocialMentor, onOpenProfile: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpenProfile),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(tr(mentor.name), style = MaterialTheme.typography.titleSmall)
                AccentPill(text = mentor.platform, accentColor = TrackDsAccent)
            }
            Text(tr(mentor.specialty), style = MaterialTheme.typography.labelMedium, color = TrackDaAccent)
            Text(
                tr(mentor.whyFollow),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, tint = TrackDsAccent, modifier = Modifier.size(15.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(tr("Follow Profile"), style = MaterialTheme.typography.labelMedium, color = TrackDsAccent)
            }
        }
    }
}

private val HACKATHON_GUIDE = listOf(
    "1. Team banao" to "3-4 log kaafi hain: ek frontend, ek backend/data, ek presentation aur research. Alag-alag taakat jodo, pehle din tay karo aakhri faisla kaun lega.",
    "2. Problem statement chuno" to "Wahi problem lo jiska 24-48 ghante me chhota lekin chalta hua demo ban sake. Badi samasya ka chhota hissa suljhao; judge ko saaf dikhe: kiske liye, kya dard, hal kya.",
    "3. 24-48 ghante ka plan" to "Pehle 2 ghante problem aur demo ki kahani pakki. Sabse mushkil hissa pehle. Har 4-6 ghante chalta version save karo. Aakhri 3 ghante sirf demo, slide aur rehearsal.",
    "4. Project ideas" to "Aas-paas ki asal dikkat lo: hostel khana barbaadi, bus ki bheed, kisaan ko mausam ki saral khabar, chhoti dukaan ka hisaab. Chhota data, saaf demo, asal user ki ek baat.",
    "5. Presentation aur demo" to "2 minute ki kahani: dikkat, hal, live demo, aage ka plan. Backup video rakho, internet na ho to bhi demo chale. Slide kam, demo zyada.",
    "6. Aam galtiyaan" to "Aakhri ghante tak feature jodna, neend chhodna, ek hi laptop par sab kaam, rehearsal na karna. Baari-baari aaram bhi plan ka hissa hai."
)

private val NEWS_SOURCES = listOf(
    Triple("Hackathon — Smart India Hackathon", "Official problem statement aur tareekh yahi jaancho.", "https://www.sih.gov.in/"),
    Triple("Hackathon — Unstop", "Aane wale hackathon aur competition ki list.", "https://unstop.com/hackathons"),
    Triple("Hackathon — Devpost", "Duniya bhar ke online hackathon.", "https://devpost.com/hackathons"),
    Triple("Exam — GATE official", "GATE ki tareekh sirf official site se pakki karo.", "https://gate2026.iitg.ac.in/"),
    Triple("Exam — NTA official", "NTA exam ki ghoshna official jagah se.", "https://www.nta.ac.in/"),
    Triple("Naukri — Unstop Jobs", "Requirement company ke career page par bhi jaanchna.", "https://unstop.com/jobs"),
    Triple("Innovation — PIB official", "Bharat sarkar ki ghoshna, credit PIB ka.", "https://pib.gov.in/"),
    Triple("Innovation — ISRO official", "ISRO launch ki khabar official site se.", "https://www.isro.gov.in/"),
    Triple("Trade — NSE official", "Bazaar ki ghoshna exchange se, afwaah par paisa nahi.", "https://www.nseindia.com/"),
    Triple("Trade — BSE official", "BSE ki official ghoshna yahan dekho.", "https://www.bseindia.com/")
)

@Composable
private fun GuideCard(title: String, body: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(tr(title), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Text(tr(body), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun NewsSourceCard(title: String, body: String, onOpen: () -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth().clickable { onOpen() },
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(tr(title), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(tr(body), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = tr("Official source kholo"), modifier = Modifier.size(18.dp))
        }
    }
}


@Composable
private fun AiHelperSection(openUrl: (String) -> Unit) {
    var query by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Sab") }
    var page by remember { mutableIntStateOf(0) }
    val filtered = AiHelperCatalog.agents.filter { a ->
        (category == "Sab" || a.category == category) &&
            (query.isBlank() || (a.name + " " + a.category + " " + a.bestFor + " " + a.whenToUse).contains(query, ignoreCase = true))
    }
    val perPage = 10
    val pages = maxOf(1, (filtered.size + perPage - 1) / perPage)
    val safePage = page.coerceIn(0, pages - 1)
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        OutlinedTextField(
            value = query,
            onValueChange = { query = it; page = 0 },
            label = { Text(tr("Kaam khojo — jaise code, tasveer, padhai")) },
            modifier = Modifier.fillMaxWidth().testTag("ai_helper_search"),
            singleLine = true
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(listOf("Sab") + AiHelperCatalog.categories) { cat ->
                FilterChip(
                    selected = category == cat,
                    onClick = { category = cat; page = 0 },
                    label = { Text(tr(cat)) }
                )
            }
        }
        Text(trf("%1\$s AI agent mile", filtered.size), style = MaterialTheme.typography.bodySmall)
        filtered.drop(safePage * perPage).take(perPage).forEach { agent ->
            Surface(
                modifier = Modifier.fillMaxWidth().clickable { openUrl(agent.officialUrl) },
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Column(modifier = Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(tr(agent.name), style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        AccentPill(text = agent.category, accentColor = TrackDsAccent)
                    }
                    Text(trf("Best: %1\$s", tr(agent.bestFor)), style = MaterialTheme.typography.bodySmall)
                    Text(trf("Kab: %1\$s", tr(agent.whenToUse)), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(trf("Keemat: %1\$s · Official site kholo ↗", tr(agent.pricing)), style = MaterialTheme.typography.labelMedium, color = TrackDsAccent)
                }
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            OutlinedButton(onClick = { page = safePage - 1 }, enabled = safePage > 0) { Text(tr("Peeche")) }
            Text("${safePage + 1} / $pages")
            OutlinedButton(onClick = { page = safePage + 1 }, enabled = safePage < pages - 1) { Text(tr("Aage")) }
        }
    }
}

private data class NewsItem(val category: String, val source: String, val title: String, val url: String, val date: String)

private val NEWS_FEEDS = listOf(
    Triple("AI Launch", "Gadgets 360", "https://feeds.feedburner.com/gadgets360-latest"),
    Triple("AI Launch", "Google AI Blog", "https://blog.google/technology/ai/rss/"),
    Triple("Trading", "Economic Times Markets", "https://economictimes.indiatimes.com/markets/rssfeeds/1977021501.cms"),
    Triple("Trading", "Livemint Markets", "https://www.livemint.com/rss/markets"),
    Triple("Business", "BBC Business", "https://feeds.bbci.co.uk/news/business/rss.xml"),
    Triple("Business", "CNBC Business", "https://search.cnbc.com/rs/search/combinedcms/view.xml?partnerId=wrss01&id=10001147"),
    Triple("Technology", "BBC Technology", "https://feeds.bbci.co.uk/news/technology/rss.xml"),
    Triple("Technology", "Economic Times Tech", "https://economictimes.indiatimes.com/tech/rssfeeds/13357270.cms"),
    Triple("Engineering", "IEEE Spectrum", "https://spectrum.ieee.org/rss/fulltext"),
    Triple("Engineering", "PIB", "https://pib.gov.in/RssMain.aspx?ModId=6&Lang=1&Regid=3"),
    Triple("Finance", "Economic Times Economy", "https://economictimes.indiatimes.com/news/economy/rssfeeds/1373380680.cms"),
    Triple("Finance", "BBC World", "https://feeds.bbci.co.uk/news/world/rss.xml")
)

private fun decodeXml(text: String): String = text
    .replace(Regex("<!\\[CDATA\\[([\\s\\S]*?)\\]\\]>"), "$1")
    .replace("&amp;", "&").replace("&lt;", "<").replace("&gt;", ">")
    .replace("&quot;", "\"").replace("&#39;", "'").replace("&apos;", "'")
    .replace(Regex("<[^>]+>"), "").trim()

private fun httpGetText(url: String): String {
    val conn = URL(url).openConnection() as HttpURLConnection
    conn.connectTimeout = 7000
    conn.readTimeout = 7000
    conn.instanceFollowRedirects = true
    conn.setRequestProperty("User-Agent", "Mozilla/5.0 DhiTekhne")
    conn.setRequestProperty("Accept", "application/rss+xml, application/xml, text/xml, application/json, */*")
    val code = conn.responseCode
    if (code !in 200..299) throw IllegalStateException("HTTP $code")
    return conn.inputStream.bufferedReader().use { it.readText() }
}

private fun parseRssXml(category: String, source: String, xml: String): List<NewsItem> =
    xml.split(Regex("<item[\\s>]")).drop(1).take(15).mapNotNull { block ->
        val title = decodeXml(Regex("<title>([\\s\\S]*?)</title>").find(block)?.groupValues?.get(1).orEmpty())
        val link = decodeXml(Regex("<link>([\\s\\S]*?)</link>").find(block)?.groupValues?.get(1).orEmpty())
        val date = decodeXml(Regex("<pubDate>([\\s\\S]*?)</pubDate>").find(block)?.groupValues?.get(1).orEmpty()).take(25)
        if (title.isNotBlank() && link.startsWith("http")) NewsItem(category, source, title, link, date) else null
    }

private fun parseRss2Json(category: String, source: String, jsonText: String): List<NewsItem> {
    val items = JSONObject(jsonText).optJSONArray("items") ?: return emptyList()
    return (0 until minOf(items.length(), 15)).mapNotNull { index ->
        val item = items.optJSONObject(index) ?: return@mapNotNull null
        val title = decodeXml(item.optString("title"))
        val link = item.optString("link").trim()
        val date = item.optString("pubDate").trim().take(25)
        if (title.isNotBlank() && link.startsWith("http")) NewsItem(category, source, title, link, date) else null
    }
}

/**
 * Ek feed teen tareeke se: pehle direct, phir rss2json, phir allorigins
 * raw. Jo pehle asal khabar de wahi rakho; khaali/"Access Denied" wala
 * jawab safal nahi mana jata, agla tareeka aazmaya jata hai.
 */
private fun fetchFeed(category: String, source: String, feedUrl: String): List<NewsItem> {
    val encoded = URLEncoder.encode(feedUrl, "UTF-8")
    val attempts: List<() -> List<NewsItem>> = listOf(
        { parseRssXml(category, source, httpGetText(feedUrl)) },
        {
            parseRss2Json(
                category, source,
                httpGetText("https://api.rss2json.com/v1/api.json?rss_url=$encoded")
            )
        },
        {
            parseRssXml(
                category, source,
                httpGetText("https://api.allorigins.win/raw?url=$encoded")
            )
        }
    )
    for (attempt in attempts) {
        val items = runCatching { attempt() }.getOrDefault(emptyList())
        if (items.isNotEmpty()) return items
    }
    return emptyList()
}

private suspend fun fetchNews(): List<NewsItem> = withContext(Dispatchers.IO) {
    // Ek saath ~3 feed hi chalao, taaki phone/network par bojh na pade.
    val perFeed = mutableListOf<List<NewsItem>>()
    for (batch in NEWS_FEEDS.chunked(3)) {
        perFeed += coroutineScope {
            batch.map { (cat, source, feedUrl) ->
                async { fetchFeed(cat, source, feedUrl) }
            }.awaitAll()
        }
    }
    // Har shreni ki khabar taaza-kram me rakho, phir round-robin se
    // kul 100 chuno — taaki sirf sabse taaza 100 lene se koi shreni
    // (jaise Trading/Business) khaali na reh jaye. Chuni hui khabar
    // dikhane ke liye phir taaza-kram me sajti hai.
    val byCategory = NEWS_FEEDS.map { it.first }.distinct().map { category ->
        perFeed.flatten()
            .filter { it.category == category }
            .distinctBy { it.title }
            .sortedByDescending { runCatching { java.util.Date.parse(it.date) }.getOrDefault(0L) }
    }
    val selected = mutableListOf<NewsItem>()
    val seenTitles = mutableSetOf<String>()
    var index = 0
    while (selected.size < 100) {
        var addedInRound = false
        for (categoryItems in byCategory) {
            if (selected.size >= 100) break
            val item = categoryItems.getOrNull(index) ?: continue
            if (seenTitles.add(item.title)) {
                selected += item
                addedInRound = true
            }
        }
        if (!addedInRound && byCategory.all { index >= it.size }) break
        index++
    }
    selected.sortedByDescending {
        runCatching { java.util.Date.parse(it.date) }.getOrDefault(0L)
    }
}

@Composable
private fun LiveNewsSection(openUrl: (String) -> Unit) {
    var news by remember { mutableStateOf<List<NewsItem>?>(null) }
    var category by remember { mutableStateOf("Sab") }
    var page by remember { mutableIntStateOf(0) }
    LaunchedEffect(Unit) { news = fetchNews() }
    val categories = listOf("Sab", "AI Launch", "Trading", "Business", "Technology", "Engineering", "Finance")
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(categories) { cat ->
                FilterChip(selected = category == cat, onClick = { category = cat; page = 0 }, label = { Text(tr(cat)) })
            }
        }
        val all = news
        if (all == null) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                CircularProgressIndicator(modifier = Modifier.size(20.dp))
                Text(tr("Taaza khabar official sroto se aa rahi hai…"))
            }
        } else if (all.isEmpty()) {
            Text(tr("Khabar abhi nahi aa payi — internet jaancho, ya Hackathon & News tab ke official link dekho. Nakli khabar hum nahi dikhate."))
        } else {
            val filtered = all.filter { category == "Sab" || it.category == category }
            val perPage = 10
            val pages = maxOf(1, (filtered.size + perPage - 1) / perPage)
            val safePage = page.coerceIn(0, pages - 1)
            Text(trf("🔥 Trending taaza khabar · %1\$s khabar · har card par srot ka naam hai", filtered.size), style = MaterialTheme.typography.bodySmall)
            filtered.drop(safePage * perPage).take(perPage).forEach { item ->
                Surface(
                    modifier = Modifier.fillMaxWidth().clickable { openUrl(item.url) },
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(15.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        AccentPill(text = if (category == "Sab" && safePage == 0) trf("🔥 Trending · %1\$s", tr(item.category)) else tr(item.category), accentColor = TrackDeAccent)
                        Text(item.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold) // Headline srot ki bhasha me hi rahe
                        Text(
                            item.source + if (item.date.isNotBlank()) " · ${item.date}" else "",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(tr("Poori khabar official site par ↗"), style = MaterialTheme.typography.labelMedium, color = TrackDsAccent)
                    }
                }
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                OutlinedButton(onClick = { page = safePage - 1 }, enabled = safePage > 0) { Text(tr("Peeche")) }
                Text("${safePage + 1} / $pages")
                OutlinedButton(onClick = { page = safePage + 1 }, enabled = safePage < pages - 1) { Text(tr("Aage")) }
            }
        }
    }
}


@Composable
private fun NewsSubmitSection() {
    val context = LocalContext.current
    var headline by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("AI Launch") }
    var sourceUrl by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }
    var sending by remember { mutableStateOf(false) }
    val scope = androidx.compose.runtime.rememberCoroutineScope()
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SectionHeader(
            title = "Khabar bhejo — jaanch ke baad hi site par",
            subtitle = "Bina official source link wali khabar approve nahi hoti"
        )
        OutlinedTextField(
            value = headline, onValueChange = { headline = it },
            label = { Text(tr("Headline apne shabdo me")) },
            modifier = Modifier.fillMaxWidth().testTag("news_submit_headline"), singleLine = true
        )
        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(listOf("AI Launch", "Trading", "Business", "Technology", "Engineering", "Finance")) { cat ->
                FilterChip(selected = category == cat, onClick = { category = cat }, label = { Text(tr(cat)) })
            }
        }
        OutlinedTextField(
            value = sourceUrl, onValueChange = { sourceUrl = it },
            label = { Text(tr("Official source link (https)")) },
            modifier = Modifier.fillMaxWidth().testTag("news_submit_source"), singleLine = true
        )
        OutlinedTextField(
            value = description, onValueChange = { description = it },
            label = { Text(tr("Chhota varnan (2-3 line)")) },
            modifier = Modifier.fillMaxWidth().testTag("news_submit_desc")
        )
        Button(
            onClick = {
                val uid = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.uid
                when {
                    uid == null -> status = "Pehle sign in karo, tabhi khabar jaanch ki kataar me jayegi."
                    headline.trim().length < 8 -> status = "Headline thodi saaf likho."
                    !sourceUrl.trim().startsWith("https://") -> status = "Official source ka https link lazmi hai."
                    sending -> Unit
                    else -> {
                        sending = true
                        status = "Bhej rahe hain…"
                        scope.launch {
                            val result = runCatching {
                                val db = dataForgeFirestore(context)
                                // Spam seema: ek user ki pending khabar 5 se zyada nahi
                                val pending = db.collection("news_submissions")
                                    .whereEqualTo("userId", uid)
                                    .whereEqualTo("status", "pending")
                                    .limit(5)
                                    .get().await()
                                check(pending.size() < 5) { "Tumhari 5 khabar pehle se jaanch me hain, pehle unka faisla ho jaye." }
                                db.collection("news_submissions").add(
                                    mapOf(
                                        "userId" to uid,
                                        "headline" to headline.trim().take(160),
                                        "category" to category,
                                        "sourceUrl" to sourceUrl.trim().take(500),
                                        "description" to description.trim().take(500),
                                        "status" to "pending",
                                        "createdAt" to com.google.firebase.firestore.FieldValue.serverTimestamp()
                                    )
                                ).await()
                            }
                            sending = false
                            status = result.fold(
                                onSuccess = { "Khabar jaanch ki kataar me chali gayi. Profile me Verified / Jaanch me hai ka nishan dikhega." },
                                onFailure = { it.message ?: "Khabar nahi gayi, internet jaanch kar phir bhejo." }
                            )
                            if (result.isSuccess) { headline = ""; sourceUrl = ""; description = "" }
                        }
                    }
                }
            },
            enabled = !sending,
            modifier = Modifier.fillMaxWidth().testTag("news_submit_button")
        ) { Text(tr("Jaanch ke liye bhejo")) }
        if (status.isNotBlank()) Text(tr(status), style = MaterialTheme.typography.bodySmall)
    }
}
