package com.example.data.firebase

import android.content.Context
import com.example.R
import com.example.data.model.GeneratedRoadmapDraft
import com.example.data.model.LearningTrack
import com.example.data.model.QuizAttempt
import com.example.data.model.ResearchComment
import com.example.data.model.ResearchDomain
import com.example.data.model.ResearchPost
import com.example.data.model.ResearchStatus
import com.example.data.model.RoadmapItem
import com.example.data.model.SkillLevel
import com.example.data.model.UserProfile
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

/** Named Firestore database har jagah — default database galti se istemal na ho. */
fun dhiTekhneFirestore(context: Context): FirebaseFirestore =
    FirebaseFirestore.getInstance(
        context.applicationContext.getString(R.string.firestore_database_id)
    )

/**
 * XP ek hi baar milne ka niyam (shudh tark, test yogya):
 * jo cheez pehle se poori hai, use dobara poora karne par XP nahi badhega.
 * Pehle arrayUnion ke saath har tap par xp increment ho jata tha.
 */
object XpAwardPolicy {
    fun xpForNewCompletion(alreadyCompleted: Boolean, xpGain: Long): Long =
        if (alreadyCompleted) 0L else xpGain.coerceAtLeast(0L)

    fun xpForRoadmapToggle(wasCompleted: Boolean, nowCompleted: Boolean, xpGain: Long = 30L): Long =
        if (!wasCompleted && nowCompleted) xpGain.coerceAtLeast(0L) else 0L
}

/**
 * Premium account-activation ka niyam (shudh tark, test yogya).
 * Sachhai: manual UPI ka transaction ID akela bhugtan ka saboot nahi hai.
 * Isliye ID jama karte hi 72 ghante ka provisional access account par milta
 * hai (owner na ho tab bhi features chalein), aur poora mahina bhugtan ki
 * jaanch ke baad (owner approve, aage Razorpay webhook) sakriya hota hai.
 * Provisional 25 din me ek hi baar, ek transaction ID ek hi baar.
 */
object PremiumPolicy {
    const val PROVISIONAL_HOURS = 72L
    const val PROVISIONAL_GAP_DAYS = 25L
    const val PLAN_DAYS = 30L

    fun normalizeTransactionId(raw: String): String =
        raw.trim().uppercase().replace(" ", "")

    fun isValidTransactionId(raw: String): Boolean =
        normalizeTransactionId(raw).matches(Regex("^[A-Z0-9-]{6,40}$"))

    fun amountFor(plan: String): Long = if (plan == "PRO") 499L else 199L

    /**
     * Demo-video coupon: video dekhne walon ke liye asal chhoot —
     * Premium ₹199 se ₹50 kam = ₹149, Pro ₹499 se ₹100 kam = ₹399.
     * Nakli discount nahi: UPI rakam sach me kam hoti hai, aur request
     * me coupon + chhoot likhi jati hai taaki owner bhugtan jaanchte
     * samay kam rakam dekh kar galat na samjhe. Code badalna/band karna
     * ho to yahi ek jagah badlo (web par bhi wahi code hai).
     */
    const val COUPON_CODE = "DEMOVIDEO"

    fun normalizeCoupon(raw: String): String =
        raw.trim().uppercase().replace(" ", "").replace("-", "")

    fun isValidCoupon(raw: String): Boolean = normalizeCoupon(raw) == COUPON_CODE

    fun discountFor(plan: String, coupon: String): Long =
        if (!isValidCoupon(coupon)) 0L else if (plan == "PRO") 100L else 50L

    fun amountFor(plan: String, coupon: String): Long =
        amountFor(plan) - discountFor(plan, coupon)

    fun isEntitlementLive(status: String, expiresAtMs: Long, nowMs: Long): Boolean =
        (status == "active" || status == "provisional") && expiresAtMs > nowMs

    /** Provisional kab mile: active plan chal raha ho to nahi (wahi kaafi hai),
     *  aur pichhla provisional 25 din ke andar mila ho to dobara nahi. */
    fun provisionalEligible(
        existingStatus: String?,
        existingExpiresAtMs: Long,
        lastProvisionalAtMs: Long,
        nowMs: Long
    ): Boolean {
        if (existingStatus == "active" && existingExpiresAtMs > nowMs) return false
        if (lastProvisionalAtMs > 0L &&
            nowMs - lastProvisionalAtMs < PROVISIONAL_GAP_DAYS * 24L * 60L * 60L * 1000L
        ) return false
        return true
    }
}

data class PremiumEntitlement(
    val plan: String = "",
    val status: String = "",
    val transactionId: String = "",
    val expiresAtMs: Long = 0L
) {
    fun isLive(nowMs: Long = System.currentTimeMillis()): Boolean =
        PremiumPolicy.isEntitlementLive(status, expiresAtMs, nowMs)
}

class DhiTekhneRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(dhiTekhneFirestore(context))

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
    }

    private fun currentDisplayName(): String {
        val raw = auth.currentUser?.displayName?.trim()
        return if (!raw.isNullOrBlank()) raw.take(80) else "Data Explorer"
    }

    // --- USER PROFILE ---

    suspend fun ensureUserProfileExists(): Result<Unit> {
        var docPath = "users/unauthenticated"
        return try {
            val uid = requireUserId()
            val ref = db.collection("users").document(uid)
            docPath = ref.path
            val snap = ref.get().await()
            if (!snap.exists()) {
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to currentDisplayName(),
                    "email" to (auth.currentUser?.email ?: "").take(120),
                    "track" to LearningTrack.DATA_SCIENTIST.name,
                    "skillLevel" to SkillLevel.BEGINNER.name,
                    "dailyMinutes" to 45L,
                    "xp" to 0L,
                    "streakDays" to 1L,
                    "completedTopicIds" to emptyList<String>(),
                    "solvedChallengeIds" to emptyList<String>(),
                    "bookmarkedResourceIds" to emptyList<String>(),
                    "upvotedPostIds" to emptyList<String>(),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                ref.set(payload).await()
            } else {
                // Purane user ki email bhi owner mode ke liye taaza rakho.
                val email = (auth.currentUser?.email ?: "").take(120)
                if (email.isNotBlank() && snap.getString("email") != email) {
                    ref.update(mapOf("email" to email, "updatedAt" to FieldValue.serverTimestamp())).await()
                }
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    fun observeUserProfile(userId: String): Flow<UserProfile?> = flow {
        val path = "users/$userId"
        emitAll(
            db.collection("users").document(userId)
                .snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) {
                        snapshot.toObject(
                            UserProfile::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        )
                    } else null
                }
                .catch { error ->
                    logStreamErrorIfAuthenticated(error, OperationType.GET, path, userId)
                    throw error
                }
        )
    }

    suspend fun updateLearningPreferences(
        track: LearningTrack,
        skillLevel: SkillLevel,
        dailyMinutes: Int
    ): Result<Unit> {
        var docPath = "users/unauthenticated"
        return try {
            val uid = requireUserId()
            val clampedMinutes = dailyMinutes.coerceIn(10, 360).toLong()
            val ref = db.collection("users").document(uid)
            docPath = ref.path
            ref.update(
                mapOf(
                    "track" to track.name,
                    "skillLevel" to skillLevel.name,
                    "dailyMinutes" to clampedMinutes,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun markTopicCompleted(topicId: String, xpGain: Long = 50L): Result<Unit> {
        var docPath = "users/unauthenticated"
        return try {
            val uid = requireUserId()
            require(topicId.isNotBlank())
            val ref = db.collection("users").document(uid)
            docPath = ref.path
            db.runTransaction<Void?> { tx ->
                val snap = tx.get(ref)
                @Suppress("UNCHECKED_CAST")
                val done = (snap.get("completedTopicIds") as? List<String>).orEmpty()
                val award = XpAwardPolicy.xpForNewCompletion(topicId in done, xpGain)
                val updates = mutableMapOf<String, Any>(
                    "completedTopicIds" to FieldValue.arrayUnion(topicId),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                if (award > 0L) updates["xp"] = FieldValue.increment(award)
                tx.update(ref, updates)
                null
            }.await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun markChallengeSolved(challengeId: String, xpGain: Long): Result<Unit> {
        var docPath = "users/unauthenticated"
        return try {
            val uid = requireUserId()
            require(challengeId.isNotBlank())
            val ref = db.collection("users").document(uid)
            docPath = ref.path
            db.runTransaction<Void?> { tx ->
                val snap = tx.get(ref)
                @Suppress("UNCHECKED_CAST")
                val done = (snap.get("solvedChallengeIds") as? List<String>).orEmpty()
                val award = XpAwardPolicy.xpForNewCompletion(challengeId in done, xpGain)
                val updates = mutableMapOf<String, Any>(
                    "solvedChallengeIds" to FieldValue.arrayUnion(challengeId),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                if (award > 0L) updates["xp"] = FieldValue.increment(award)
                tx.update(ref, updates)
                null
            }.await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleResourceBookmark(resourceId: String, currentlyBookmarked: Boolean): Result<Unit> {
        var docPath = "users/unauthenticated"
        return try {
            val uid = requireUserId()
            require(resourceId.isNotBlank())
            val ref = db.collection("users").document(uid)
            docPath = ref.path
            val arrayOp = if (currentlyBookmarked) {
                FieldValue.arrayRemove(resourceId)
            } else {
                FieldValue.arrayUnion(resourceId)
            }
            ref.update(
                mapOf(
                    "bookmarkedResourceIds" to arrayOp,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    // --- QUIZ ATTEMPTS ---

    fun observeQuizAttempts(userId: String): Flow<List<QuizAttempt>> = flow {
        val path = "users/$userId/quiz_attempts"
        emitAll(
            db.collection("users").document(userId).collection("quiz_attempts")
                .limit(50)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        QuizAttempt::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    logStreamErrorIfAuthenticated(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    suspend fun recordQuizAttempt(
        quizId: String,
        topicTitle: String,
        track: LearningTrack,
        correctCount: Int,
        totalQuestions: Int
    ): Result<Unit> {
        var docPath = "users/unauthenticated/quiz_attempts"
        return try {
            val uid = requireUserId()
            val safeTotal = totalQuestions.coerceIn(1, 50)
            val safeCorrect = correctCount.coerceIn(0, safeTotal)
            val score = ((safeCorrect * 100) / safeTotal).coerceIn(0, 100)
            val safeTrack = when (track) {
                LearningTrack.FULL_STACK_DATA -> LearningTrack.DATA_SCIENTIST.name
                else -> track.name
            }
            val attemptRef = db.collection("users").document(uid)
                .collection("quiz_attempts").document()
            docPath = attemptRef.path

            val batch = db.batch()
            batch.set(
                attemptRef,
                mapOf(
                    "userId" to uid,
                    "quizId" to quizId.take(80),
                    "topicTitle" to topicTitle.take(120),
                    "track" to safeTrack,
                    "score" to score.toLong(),
                    "correctCount" to safeCorrect.toLong(),
                    "totalQuestions" to safeTotal.toLong(),
                    "createdAt" to FieldValue.serverTimestamp()
                )
            )
            val xpBonus = if (score >= 60) 60L else 20L
            batch.update(
                db.collection("users").document(uid),
                mapOf(
                    "xp" to FieldValue.increment(xpBonus),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            )
            batch.commit().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    // --- PERSONALIZED STUDY ROADMAP ---

    fun observeRoadmapItems(userId: String): Flow<List<RoadmapItem>> = flow {
        val path = "users/$userId/roadmap_items"
        emitAll(
            db.collection("users").document(userId).collection("roadmap_items")
                .limit(50)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        RoadmapItem::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedWith(compareBy<RoadmapItem> { it.weekNumber }.thenBy { it.createdAt?.seconds ?: 0L })
                }
                .catch { error ->
                    logStreamErrorIfAuthenticated(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    suspend fun addRoadmapItem(
        title: String,
        description: String,
        track: String,
        weekNumber: Int,
        daySlot: String,
        estimatedMinutes: Int,
        shortCoverageTip: String,
        source: String = "CUSTOM"
    ): Result<Unit> {
        var docPath = "users/unauthenticated/roadmap_items"
        return try {
            val uid = requireUserId()
            val safeTitle = title.trim().take(140)
            require(safeTitle.isNotEmpty()) { "Title cannot be empty" }
            val safeTrack = if (track in setOf("DATA_SCIENTIST", "DATA_ENGINEER", "DATA_ANALYST", "GENERAL")) {
                track
            } else "GENERAL"
            val ref = db.collection("users").document(uid).collection("roadmap_items").document()
            docPath = ref.path
            ref.set(
                mapOf(
                    "userId" to uid,
                    "title" to safeTitle,
                    "description" to description.trim().take(500),
                    "track" to safeTrack,
                    "weekNumber" to weekNumber.coerceIn(1, 52).toLong(),
                    "daySlot" to daySlot.trim().ifEmpty { "Day 1" }.take(40),
                    "estimatedMinutes" to estimatedMinutes.coerceIn(5, 240).toLong(),
                    "shortCoverageTip" to shortCoverageTip.trim().take(300),
                    "completed" to false,
                    "source" to if (source == "AI_PLAN") "AI_PLAN" else "CUSTOM",
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun saveGeneratedRoadmapBatch(drafts: List<GeneratedRoadmapDraft>): Result<Unit> {
        var docPath = "users/unauthenticated/roadmap_items"
        return try {
            val uid = requireUserId()
            val col = db.collection("users").document(uid).collection("roadmap_items")
            docPath = col.path
            val batch = db.batch()
            drafts.take(12).forEach { draft ->
                val safeTitle = draft.title.trim().take(140).ifEmpty { "Study Milestone" }
                val safeTrack = if (draft.track in setOf("DATA_SCIENTIST", "DATA_ENGINEER", "DATA_ANALYST", "GENERAL")) {
                    draft.track
                } else "GENERAL"
                val ref = col.document()
                batch.set(
                    ref,
                    mapOf(
                        "userId" to uid,
                        "title" to safeTitle,
                        "description" to draft.description.trim().take(500),
                        "track" to safeTrack,
                        "weekNumber" to draft.weekNumber.coerceIn(1, 52).toLong(),
                        "daySlot" to draft.daySlot.trim().ifEmpty { "Day 1" }.take(40),
                        "estimatedMinutes" to draft.estimatedMinutes.coerceIn(5, 240).toLong(),
                        "shortCoverageTip" to draft.shortCoverageTip.trim().take(300),
                        "completed" to false,
                        "source" to "AI_PLAN",
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
            }
            batch.commit().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleRoadmapItemCompleted(itemId: String, completed: Boolean): Result<Unit> {
        var docPath = "users/unauthenticated/roadmap_items/$itemId"
        return try {
            val uid = requireUserId()
            require(itemId.isNotBlank())
            val itemRef = db.collection("users").document(uid)
                .collection("roadmap_items").document(itemId)
            docPath = itemRef.path
            val userRef = db.collection("users").document(uid)
            db.runTransaction<Void?> { tx ->
                val wasCompleted = tx.get(itemRef).getBoolean("completed") == true
                tx.update(
                    itemRef,
                    mapOf(
                        "completed" to completed,
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                // XP sirf adhoora -> poora hone par; on/off ghumane se XP nahi badhega.
                val award = XpAwardPolicy.xpForRoadmapToggle(wasCompleted, completed)
                if (award > 0L) {
                    tx.update(
                        userRef,
                        mapOf(
                            "xp" to FieldValue.increment(award),
                            "updatedAt" to FieldValue.serverTimestamp()
                        )
                    )
                }
                null
            }.await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteRoadmapItem(itemId: String): Result<Unit> {
        var docPath = "users/unauthenticated/roadmap_items/$itemId"
        return try {
            val uid = requireUserId()
            require(itemId.isNotBlank())
            val ref = db.collection("users").document(uid)
                .collection("roadmap_items").document(itemId)
            docPath = ref.path
            ref.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    // --- RESEARCH & OPEN PROBLEMS COMMUNITY FEED ---

    fun observeResearchPosts(userId: String): Flow<List<ResearchPost>> = flow {
        val path = "research_posts"
        emitAll(
            db.collection("research_posts")
                .whereEqualTo("visibility", "public")
                .limit(50)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        ResearchPost::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.upvoteCount }
                }
                .catch { error ->
                    logStreamErrorIfAuthenticated(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    suspend fun createResearchPost(
        title: String,
        summary: String,
        domain: ResearchDomain,
        status: ResearchStatus,
        paperUrl: String?
    ): Result<String> {
        var docPath = "research_posts"
        return try {
            val uid = requireUserId()
            val cleanTitle = title.trim().take(160)
            val cleanSummary = summary.trim().take(1500)
            require(cleanTitle.length >= 5) { "Title must be at least 5 characters." }
            require(cleanSummary.length >= 10) { "Summary must be at least 10 characters." }

            val ref = db.collection("research_posts").document()
            docPath = ref.path
            val cleanUrl = paperUrl?.trim()?.take(300)?.takeIf { it.isNotEmpty() }
            val payload = mapOf(
                "authorId" to uid,
                "authorName" to currentDisplayName(),
                "visibility" to "public",
                "title" to cleanTitle,
                "summary" to cleanSummary,
                "domain" to domain.name,
                "status" to status.name,
                "paperUrl" to cleanUrl,
                "upvoteCount" to 0L,
                "commentCount" to 0L,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null }

            ref.set(payload).await()
            Result.success(ref.id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleResearchPostUpvote(postId: String, currentlyUpvoted: Boolean): Result<Unit> {
        var docPath = "research_posts/$postId"
        return try {
            val uid = requireUserId()
            require(postId.isNotBlank())
            val postRef = db.collection("research_posts").document(postId)
            val upvoteRef = postRef.collection("upvotes").document(uid)
            val userRef = db.collection("users").document(uid)
            docPath = postRef.path

            val batch = db.batch()
            if (currentlyUpvoted) {
                batch.delete(upvoteRef)
                batch.update(
                    postRef,
                    mapOf(
                        "upvoteCount" to FieldValue.increment(-1L),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                batch.update(
                    userRef,
                    mapOf(
                        "upvotedPostIds" to FieldValue.arrayRemove(postId),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
            } else {
                batch.set(
                    upvoteRef,
                    mapOf(
                        "userId" to uid,
                        "postId" to postId,
                        "createdAt" to FieldValue.serverTimestamp()
                    )
                )
                batch.update(
                    postRef,
                    mapOf(
                        "upvoteCount" to FieldValue.increment(1L),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
                batch.update(
                    userRef,
                    mapOf(
                        "upvotedPostIds" to FieldValue.arrayUnion(postId),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                )
            }
            batch.commit().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    fun observeResearchComments(postId: String, userId: String): Flow<List<ResearchComment>> = flow {
        val path = "research_posts/$postId/comments"
        emitAll(
            db.collection("research_posts").document(postId).collection("comments")
                .whereEqualTo("visibility", "public")
                .limit(50)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        ResearchComment::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedBy { it.createdAt?.seconds ?: Long.MAX_VALUE }
                }
                .catch { error ->
                    logStreamErrorIfAuthenticated(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    suspend fun addResearchComment(postId: String, body: String): Result<Unit> {
        var docPath = "research_posts/$postId/comments"
        return try {
            val uid = requireUserId()
            val cleanBody = body.trim().take(1000)
            require(postId.isNotBlank())
            require(cleanBody.isNotEmpty()) { "Comment cannot be empty." }

            val postRef = db.collection("research_posts").document(postId)
            val commentRef = postRef.collection("comments").document()
            docPath = commentRef.path

            val batch = db.batch()
            batch.set(
                commentRef,
                mapOf(
                    "postId" to postId,
                    "authorId" to uid,
                    "authorName" to currentDisplayName(),
                    "visibility" to "public",
                    "body" to cleanBody,
                    "createdAt" to FieldValue.serverTimestamp()
                )
            )
            batch.update(
                postRef,
                mapOf(
                    "commentCount" to FieldValue.increment(1L),
                    "lastCommentId" to commentRef.id,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            )
            batch.commit().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleChallengeSolved(
        challengeId: String,
        currentlySolved: Boolean,
        xpGain: Long
    ): Result<Unit> {
        var docPath = "users/unauthenticated"
        return try {
            val uid = requireUserId()
            require(challengeId.isNotBlank())
            val ref = db.collection("users").document(uid)
            docPath = ref.path
            db.runTransaction<Void?> { tx ->
                val snap = tx.get(ref)
                @Suppress("UNCHECKED_CAST")
                val done = (snap.get("solvedChallengeIds") as? List<String>).orEmpty()
                val updates = mutableMapOf<String, Any>(
                    "solvedChallengeIds" to if (currentlySolved) {
                        FieldValue.arrayRemove(challengeId)
                    } else {
                        FieldValue.arrayUnion(challengeId)
                    },
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                // Asal sthiti document se padho: pehle se solved hai to XP dobara nahi.
                val award = if (currentlySolved) 0L
                    else XpAwardPolicy.xpForNewCompletion(challengeId in done, xpGain)
                if (award > 0L) updates["xp"] = FieldValue.increment(award)
                tx.update(ref, updates)
                null
            }.await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    // --- PRIVACY: DELETE MY DATA ---
    // Deletes the signed-in user's profile, progress subcollections and
    // analytics logs. Public research posts/comments are community content
    // and are not removed here; see PRIVACY.md.
    suspend fun deleteMyData(): Result<Unit> {
        return try {
            val uid = requireUserId()
            val userRef = db.collection("users").document(uid)
            for (sub in listOf("quiz_attempts", "roadmap_items", "interview_reports", "devices")) {
                val docs = userRef.collection(sub).get().await().documents
                for (chunk in docs.chunked(400)) {
                    val batch = db.batch()
                    chunk.forEach { batch.delete(it.reference) }
                    batch.commit().await()
                }
            }
            for (col in listOf("app_visits", "user_activities")) {
                val docs = db.collection(col).whereEqualTo("userId", uid).get().await().documents
                for (chunk in docs.chunked(400)) {
                    val batch = db.batch()
                    chunk.forEach { batch.delete(it.reference) }
                    batch.commit().await()
                }
            }
            // Apna review aur pending news submission bhi hatao (rules ijazat dete hain).
            runCatching { db.collection("reviews").document(uid).delete().await() }
            runCatching {
                val mine = db.collection("news_submissions").whereEqualTo("userId", uid).get().await().documents
                mine.filter { it.getString("status") == "pending" }.forEach { it.reference.delete().await() }
            }
            userRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, "users/${auth.currentUser?.uid}")
            Result.failure(e)
        }
    }

    // --- OWNER MODE: APP VISITOR TRACKING ---

    // Privacy: visit log carries no display name or device details, only the
    // account id, chosen track and server time, for aggregate owner counts.
    suspend fun logAppVisit(track: LearningTrack): Result<Unit> {
        var docPath = "app_visits"
        return try {
            val uid = requireUserId()
            val ref = db.collection("app_visits").document()
            docPath = ref.path
            ref.set(
                mapOf(
                    "userId" to uid,
                    "track" to track.name,
                    "visitedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    fun observeOwnerVisits(userId: String, pageSize: Long = 50L): Flow<List<com.example.data.model.AppVisit>> = flow {
        val path = "app_visits"
        emitAll(
            db.collection("app_visits")
                .limit(pageSize.coerceIn(1L, 50L))
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        com.example.data.model.AppVisit::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.visitedAt?.seconds ?: 0L }
                }
                .catch { error ->
                    logStreamErrorIfAuthenticated(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    // --- OWNER MODE: USER ACTIVITY TREE ---

    // Privacy: activity log records only which section was used. It never
    // stores AI questions, titles, display names or device details.
    suspend fun logUserActivity(section: String): Result<Unit> {
        var docPath = "user_activities"
        return try {
            val uid = requireUserId()
            val allowedSections = setOf(
                "LEARN", "DRILLS", "CAREER", "RESEARCH", "PEACE",
                "AI_SATHI", "TOPIC", "NOTEBOOK", "INTERVIEW", "ROADMAP"
            )
            val safeSection = if (section in allowedSections) section else "LEARN"
            val ref = db.collection("user_activities").document()
            docPath = ref.path
            ref.set(
                mapOf(
                    "userId" to uid,
                    "section" to safeSection,
                    "createdAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    fun observeOwnerActivities(
        userId: String,
        pageSize: Long = 50L
    ): Flow<List<com.example.data.model.UserActivity>> = flow {
        val path = "user_activities"
        emitAll(
            db.collection("user_activities")
                .limit(pageSize.coerceIn(1L, 50L))
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        com.example.data.model.UserActivity::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    logStreamErrorIfAuthenticated(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    // --- ECOSYSTEM 5000+ USER SCALE CONFIG & LIVE HEALTH PROBE ---

    fun observeSystemScaleConfig(userId: String): Flow<com.example.data.model.SystemScaleConfig> = flow {
        val path = "system_config/scale_profile"
        emitAll(
            db.collection("system_config").document("scale_profile")
                .snapshots()
                .map { snapshot ->
                    if (snapshot.exists()) {
                        snapshot.toObject(
                            com.example.data.model.SystemScaleConfig::class.java,
                            DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                        ) ?: com.example.data.model.SystemScaleConfig()
                    } else {
                        com.example.data.model.SystemScaleConfig()
                    }
                }
                .catch { error ->
                    logStreamErrorIfAuthenticated(error, OperationType.GET, path, userId)
                    emit(com.example.data.model.SystemScaleConfig())
                }
        )
    }

    suspend fun updateSystemScaleConfig(
        maxConcurrentUsersTarget: Long,
        autoRefreshMinutes: Long,
        queryPageSize: Long,
        botProtectionEnabled: Boolean,
        offlineCacheEnabled: Boolean
    ): Result<Unit> {
        var docPath = "system_config/scale_profile"
        return try {
            val uid = requireUserId()
            val ref = db.collection("system_config").document("scale_profile")
            docPath = ref.path
            ref.set(
                mapOf(
                    "maxConcurrentUsersTarget" to maxConcurrentUsersTarget.coerceIn(1000L, 100000L),
                    "autoRefreshMinutes" to autoRefreshMinutes.coerceIn(1L, 60L),
                    "queryPageSize" to queryPageSize.coerceIn(1L, 50L),
                    "botProtectionEnabled" to botProtectionEnabled,
                    "offlineCacheEnabled" to offlineCacheEnabled,
                    "updatedBy" to uid,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun runLiveHealthProbe(botProtectionActive: Boolean): com.example.data.model.EcosystemHealthReport {
        val startMs = System.currentTimeMillis()
        val user = auth.currentUser
        return try {
            db.collection("system_config").document("scale_profile").get().await()
            val latency = (System.currentTimeMillis() - startMs).coerceAtLeast(1L)
            val status = when {
                latency <= 1200L -> "HEALTHY"
                latency <= 3000L -> "DEGRADED"
                else -> "HIGH_LATENCY"
            }
            com.example.data.model.EcosystemHealthReport(
                status = status,
                firestoreLatencyMs = latency,
                authVerified = user?.isEmailVerified == true,
                appCheckActive = false, // App Check abhi enforced nahi hai — sach dikhao
                botProtectionActive = botProtectionActive,
                checkedAtMillis = System.currentTimeMillis(),
                diagnosticNote = "Cloud Firestore round-trip verified in ${latency}ms • Bounded listeners active"
            )
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            val latency = (System.currentTimeMillis() - startMs).coerceAtLeast(1L)
            com.example.data.model.EcosystemHealthReport(
                status = "OFFLINE_CACHE",
                firestoreLatencyMs = latency,
                authVerified = user?.isEmailVerified == true,
                appCheckActive = false,
                botProtectionActive = botProtectionActive,
                checkedAtMillis = System.currentTimeMillis(),
                diagnosticNote = "Cloud jaanch abhi nahi hui: Local offline quizzes & cache active"
            )
        }
    }

    // --- INTERVIEW EVALUATION REPORTS ---

    fun observeInterviewReports(userId: String): Flow<List<com.example.data.model.InterviewReport>> = flow {
        val path = "users/$userId/interview_reports"
        emitAll(
            db.collection("users").document(userId).collection("interview_reports")
                .limit(50)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        com.example.data.model.InterviewReport::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    ).sortedByDescending { it.createdAt?.seconds ?: 0L }
                }
                .catch { error ->
                    logStreamErrorIfAuthenticated(error, OperationType.LIST, path, userId)
                    throw error
                }
        )
    }

    suspend fun saveInterviewReport(
        mode: String,
        candidateName: String,
        sector: String,
        roleTitle: String,
        overallScore: Int,
        verdict: String,
        summary: String
    ): Result<Unit> {
        var docPath = "users/unauthenticated/interview_reports"
        return try {
            val uid = requireUserId()
            val ref = db.collection("users").document(uid)
                .collection("interview_reports").document()
            docPath = ref.path
            val safeMode = if (mode == "RECRUITER") "RECRUITER" else "CANDIDATE"
            val safeVerdict = if (verdict in setOf("CAPABLE", "DEVELOPING", "NEEDS_PRACTICE")) {
                verdict
            } else "DEVELOPING"
            ref.set(
                mapOf(
                    "userId" to uid,
                    "mode" to safeMode,
                    "candidateName" to candidateName.trim().ifEmpty { currentDisplayName() }.take(80),
                    "sector" to sector.trim().ifEmpty { "Tech" }.take(60),
                    "roleTitle" to roleTitle.trim().ifEmpty { "Data Scientist" }.take(100),
                    "overallScore" to overallScore.coerceIn(0, 100).toLong(),
                    "verdict" to safeVerdict,
                    "summary" to summary.trim().ifEmpty { "Evaluation completed." }.take(1200),
                    "createdAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    // --- PREMIUM: account par activation ---
    fun observePremiumEntitlement(userId: String): Flow<PremiumEntitlement?> = flow {
        emitAll(
            db.collection("premium_entitlements").document(userId)
                .snapshots()
                .map { snap ->
                    if (!snap.exists()) null else PremiumEntitlement(
                        plan = snap.getString("plan").orEmpty(),
                        status = snap.getString("status").orEmpty(),
                        transactionId = snap.getString("transactionId").orEmpty(),
                        expiresAtMs = snap.getTimestamp("expiresAt")?.toDate()?.time ?: 0L
                    )
                }
                .catch { error ->
                    logStreamErrorIfAuthenticated(error, OperationType.GET, "premium_entitlements/$userId", userId)
                    throw error
                }
        )
    }

    /**
     * Transaction ID jama karo: request account se jud jati hai aur yogya ho
     * to 72 ghante ka provisional access turant account par sakriya ho jata
     * hai. Poora mahina bhugtan jaanch ke baad owner approve karega.
     * Return: "provisional" / "pending" / "duplicate".
     */
    suspend fun submitPremiumRequest(plan: String, rawTransactionId: String, coupon: String = ""): Result<String> {
        var docPath = "premium_requests/unauthenticated"
        return try {
            val uid = requireUserId()
            val email = (auth.currentUser?.email ?: "").take(120)
            val safePlan = if (plan == "PRO") "PRO" else "PREMIUM"
            val txn = PremiumPolicy.normalizeTransactionId(rawTransactionId)
            require(PremiumPolicy.isValidTransactionId(txn)) { "invalid-transaction-id" }
            val requestRef = db.collection("premium_requests").document(txn)
            docPath = requestRef.path
            val existingRequest = runCatching { requestRef.get().await() }.getOrNull()
            if (existingRequest == null || existingRequest.exists()) {
                // Ya to ye ID pehle jama ho chuki hai, ya kisi aur ke naam par hai.
                return Result.success("duplicate")
            }
            val entitlementRef = db.collection("premium_entitlements").document(uid)
            val entitlementSnap = entitlementRef.get().await()
            val nowMs = System.currentTimeMillis()
            val eligible = PremiumPolicy.provisionalEligible(
                existingStatus = entitlementSnap.getString("status"),
                existingExpiresAtMs = entitlementSnap.getTimestamp("expiresAt")?.toDate()?.time ?: 0L,
                lastProvisionalAtMs = entitlementSnap.getTimestamp("provisionalGrantedAt")?.toDate()?.time ?: 0L,
                nowMs = nowMs
            )
            val batch = db.batch()
            val requestData = mutableMapOf<String, Any>(
                "userId" to uid,
                "email" to email,
                "plan" to safePlan,
                "amount" to PremiumPolicy.amountFor(safePlan, coupon),
                "transactionId" to txn,
                "status" to "pending",
                "createdAt" to FieldValue.serverTimestamp()
            )
            // Coupon sirf tab likho jab asal me laga ho — bina coupon wali
            // request pehle jaisi hi rehti hai (purani rules par bhi chalegi).
            if (PremiumPolicy.isValidCoupon(coupon)) {
                requestData["couponCode"] = PremiumPolicy.COUPON_CODE
                requestData["discountAmount"] = PremiumPolicy.discountFor(safePlan, coupon)
                requestData["listPrice"] = PremiumPolicy.amountFor(safePlan)
            }
            batch.set(requestRef, requestData)
            if (eligible) {
                val expires = com.google.firebase.Timestamp(
                    java.util.Date(nowMs + PremiumPolicy.PROVISIONAL_HOURS * 60L * 60L * 1000L)
                )
                if (entitlementSnap.exists()) {
                    batch.update(
                        entitlementRef,
                        mapOf(
                            "email" to email,
                            "plan" to safePlan,
                            "status" to "provisional",
                            "transactionId" to txn,
                            "updatedAt" to FieldValue.serverTimestamp(),
                            "expiresAt" to expires,
                            "provisionalGrantedAt" to FieldValue.serverTimestamp()
                        )
                    )
                } else {
                    batch.set(
                        entitlementRef,
                        mapOf(
                            "userId" to uid,
                            "email" to email,
                            "plan" to safePlan,
                            "status" to "provisional",
                            "transactionId" to txn,
                            "createdAt" to FieldValue.serverTimestamp(),
                            "updatedAt" to FieldValue.serverTimestamp(),
                            "expiresAt" to expires,
                            "provisionalGrantedAt" to FieldValue.serverTimestamp()
                        )
                    )
                }
            }
            batch.commit().await()
            Result.success(if (eligible) "provisional" else "pending")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    private fun logStreamErrorIfAuthenticated(
        error: Throwable,
        operationType: OperationType,
        path: String,
        expectedUid: String
    ) {
        val firestoreError = generateSequence(error) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && error is CancellationException) return
        val exceptionToLog = firestoreError ?: (error as? Exception)
        if (exceptionToLog != null && auth.currentUser?.uid == expectedUid) {
            handleFirestoreError(exceptionToLog, operationType, path)
        }
    }
}
