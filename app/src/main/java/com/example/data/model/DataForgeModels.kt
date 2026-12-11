package com.example.data.model

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class LearningTrack(val label: String, val shortLabel: String) {
    DATA_SCIENTIST("Data Scientist", "DS"),
    DATA_ENGINEER("Data Engineer", "DE"),
    DATA_ANALYST("Data Analyst", "DA"),
    FULL_STACK_DATA("Full-Stack Data", "All");

    companion object {
        fun fromRaw(raw: String?): LearningTrack =
            entries.firstOrNull { it.name == raw } ?: DATA_SCIENTIST
    }
}

enum class SkillLevel(val label: String) {
    BEGINNER("Beginner"),
    INTERMEDIATE("Intermediate"),
    ADVANCED("Advanced");

    companion object {
        fun fromRaw(raw: String?): SkillLevel =
            entries.firstOrNull { it.name == raw } ?: BEGINNER
    }
}

enum class ResearchDomain(val label: String) {
    UNSOLVED_ML("Unsolved ML"),
    CAUSAL_AI("Causal AI"),
    DATA_SYSTEMS("Data Systems"),
    CLIMATE_HEALTH("Climate & Env"),
    LLM_REASONING("LLM & AI Safety"),
    EVALUATION("Eval & Benchmarks"),
    CIVIL_MECHANICAL("Civil & Mech"),
    ENERGY_AEROSPACE("Energy & Aero"),
    BIOMEDICAL("Biomedical Eng");

    companion object {
        fun fromRaw(raw: String?): ResearchDomain =
            entries.firstOrNull { it.name == raw } ?: UNSOLVED_ML
    }
}

enum class ResearchStatus(val label: String) {
    OPEN_PROBLEM("Open Problem"),
    ACTIVE_RESEARCH("Active Research"),
    TECH_BREAKTHROUGH("Tech Frontier");

    companion object {
        fun fromRaw(raw: String?): ResearchStatus =
            entries.firstOrNull { it.name == raw } ?: OPEN_PROBLEM
    }
}

enum class ProblemPlatform(val label: String) {
    LEETCODE("LeetCode"),
    HACKERRANK("HackerRank"),
    GEEKSFORGEEKS("GeeksforGeeks"),
    CODEFORCES("Codeforces"),
    CODECHEF("CodeChef"),
    INTERVIEWBIT("InterviewBit"),
    KAGGLE("Kaggle ML"),
    DATAFORGE("DataForge")
}

// --- FIRESTORE DATA CLASSES (1:1 parity with firestore.rules) ---

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "Data Learner",
    val track: String = LearningTrack.DATA_SCIENTIST.name,
    val skillLevel: String = SkillLevel.BEGINNER.name,
    val dailyMinutes: Long = 30L,
    val xp: Long = 0L,
    val streakDays: Long = 1L,
    val completedTopicIds: List<String> = emptyList(),
    val solvedChallengeIds: List<String> = emptyList(),
    val bookmarkedResourceIds: List<String> = emptyList(),
    val upvotedPostIds: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class RoadmapItem(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val description: String = "",
    val track: String = LearningTrack.DATA_SCIENTIST.name,
    val weekNumber: Long = 1L,
    val daySlot: String = "Day 1",
    val estimatedMinutes: Long = 30L,
    val shortCoverageTip: String = "",
    val completed: Boolean = false,
    val source: String = "CUSTOM",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class QuizAttempt(
    @DocumentId val id: String = "",
    val userId: String = "",
    val quizId: String = "",
    val topicTitle: String = "",
    val track: String = LearningTrack.DATA_SCIENTIST.name,
    val score: Long = 0L,
    val correctCount: Long = 0L,
    val totalQuestions: Long = 1L,
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class InterviewReport(
    @DocumentId val id: String = "",
    val userId: String = "",
    val mode: String = "CANDIDATE",
    val candidateName: String = "",
    val sector: String = "",
    val roleTitle: String = "",
    val overallScore: Long = 0L,
    val verdict: String = "DEVELOPING",
    val summary: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class AppVisit(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val track: String = LearningTrack.DATA_SCIENTIST.name,
    val deviceType: String = "ANDROID_PHONE",
    @ServerTimestamp val visitedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class UserActivity(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val section: String = "LEARN",
    val actionDetail: String = "",
    val deviceType: String = "ANDROID_PHONE",
    @ServerTimestamp val createdAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class SystemScaleConfig(
    @DocumentId val id: String = "scale_profile",
    val maxConcurrentUsersTarget: Long = 5000L,
    val autoRefreshMinutes: Long = 5L,
    val queryPageSize: Long = 100L,
    val botProtectionEnabled: Boolean = true,
    val offlineCacheEnabled: Boolean = true,
    val updatedBy: String = "",
    @ServerTimestamp val updatedAt: Timestamp? = null
)

data class EcosystemHealthReport(
    val status: String = "CHECKING",
    val firestoreLatencyMs: Long = 0L,
    val authVerified: Boolean = true,
    val appCheckActive: Boolean = true,
    val botProtectionActive: Boolean = true,
    val checkedAtMillis: Long = System.currentTimeMillis(),
    val diagnosticNote: String = "Running live cloud health probe..."
)

@Keep
@IgnoreExtraProperties
data class ResearchPost(
    @DocumentId val id: String = "",
    val authorId: String = "",
    val authorName: String = "",
    val visibility: String = "public",
    val title: String = "",
    val summary: String = "",
    val domain: String = ResearchDomain.UNSOLVED_ML.name,
    val status: String = ResearchStatus.OPEN_PROBLEM.name,
    val paperUrl: String? = null,
    val upvoteCount: Long = 0L,
    val commentCount: Long = 0L,
    val lastCommentId: String? = null,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class ResearchComment(
    @DocumentId val id: String = "",
    val postId: String = "",
    val authorId: String = "",
    val authorName: String = "",
    val visibility: String = "public",
    val body: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null
)

// --- OFFLINE CURRICULUM, NOTEBOOKS, CHALLENGES, GATE, CAREER & WELLNESS MODELS ---

data class QuizQuestion(
    val id: String,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class GateQuestion(
    val id: String,
    val subject: String,
    val yearTag: String,
    val marks: Int,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class CurriculumTopic(
    val id: String,
    val title: String,
    val subtitle: String,
    val track: LearningTrack,
    val level: SkillLevel,
    val estimatedMinutes: Int,
    val keyConcepts: List<String>,
    val lessonMarkdown: String,
    val codeExample: String,
    val microStudyTip: String,
    val quizQuestions: List<QuizQuestion>
)

data class NotebookCell(
    val id: String,
    val title: String,
    val markdownNote: String,
    val starterCode: String,
    val expectedHint: String
)

data class InteractiveNotebook(
    val id: String,
    val title: String,
    val track: LearningTrack,
    val level: SkillLevel,
    val runtimeTag: String,
    val summary: String,
    val cells: List<NotebookCell>
)

data class ChallengeTestRule(
    val description: String,
    val requiredTokens: List<String>,
    val forbiddenTokens: List<String> = emptyList(),
    val expectedOutputContains: String? = null
)

data class CodingChallenge(
    val id: String,
    val title: String,
    val track: LearningTrack,
    val difficulty: String,
    val language: String,
    val xpReward: Int,
    val prompt: String,
    val sampleInput: String,
    val expectedOutput: String,
    val starterCode: String,
    val hint: String,
    val referenceSolution: String,
    val testRules: List<ChallengeTestRule>,
    val platform: ProblemPlatform = ProblemPlatform.DATAFORGE,
    val problemCode: String = "",
    val sourceUrl: String = "",
    val shortTermGrowthTip: String = "Master the core time/space invariant in 15 minutes and re-code without peeking tomorrow.",
    val longTermGrowthTip: String = "Recognize this pattern in distributed systems, query planners, and production ML pipelines."
)

data class PortfolioProject(
    val id: String,
    val title: String,
    val track: LearningTrack,
    val difficulty: SkillLevel,
    val durationWeeks: Int,
    val problemStatement: String,
    val datasetSource: String,
    val techStack: List<String>,
    val deliverables: List<String>,
    val resumeImpact: String
)

enum class ResourceType(val label: String) {
    GITHUB("GitHub Repo"),
    BOOK("Book"),
    WEBSITE("Website & Course")
}

data class StudyResource(
    val id: String,
    val title: String,
    val authorOrOrg: String,
    val type: ResourceType,
    val track: LearningTrack,
    val description: String,
    val url: String,
    val tag: String
)

data class FrontierResearchTemplate(
    val id: String,
    val title: String,
    val summary: String,
    val domain: ResearchDomain,
    val status: ResearchStatus,
    val paperUrl: String
)

data class GeneratedRoadmapDraft(
    val title: String,
    val description: String,
    val track: String,
    val weekNumber: Int,
    val daySlot: String,
    val estimatedMinutes: Int,
    val shortCoverageTip: String
)

data class CompanyOpportunity(
    val id: String,
    val companyName: String,
    val industry: String,
    val roles: List<String>,
    val requiredSkills: List<String>,
    val growthOutlook: String,
    val careersUrl: String
)

data class SocialMentor(
    val id: String,
    val name: String,
    val platform: String,
    val specialty: String,
    val whyFollow: String,
    val profileUrl: String
)

data class SkillDescriptor(
    val id: String,
    val skillName: String,
    val stream: String,
    val description: String,
    val masteryChecklist: List<String>
)

data class CareerGrowthComparison(
    val streamTitle: String,
    val bestFor: String,
    val jobLadderPath: String,
    val businessStartupPath: String,
    val coreSkills: List<String>
)

data class LegendQuote(
    val id: String,
    val figureName: String,
    val eraAndTitle: String,
    val quote: String,
    val takeaway: String
)

data class MindPeaceSong(
    val id: String,
    val title: String,
    val vibeCategory: String,
    val artistOrStyle: String,
    val moodBenefit: String,
    val listenUrl: String
)

data class AiChatMessage(
    val id: String,
    val isUser: Boolean,
    val text: String
)

data class InterviewEvaluationResult(
    val overallScore: Int,
    val technicalScore: Int,
    val problemSolvingScore: Int,
    val communicationScore: Int,
    val verdict: String,
    val strengths: List<String>,
    val improvements: List<String>,
    val summary: String
)

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}
