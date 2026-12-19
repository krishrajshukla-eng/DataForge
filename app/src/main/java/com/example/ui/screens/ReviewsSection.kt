package com.example.ui.screens

import com.example.ui.tr
import com.example.ui.trf

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.firebase.dataForgeFirestore
import com.example.ui.components.SectionHeader
import com.example.ui.theme.TrackDeAccent
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

/**
 * User reviews — sirf asal review, owner jaanch ke baad hi public.
 *
 * Firestore collection "reviews", doc id = userId (ek account, ek review).
 * Naya review hamesha "pending" jata hai; Owner Dashboard se approve hone
 * par hi sabko dikhta hai. Yahan koi nakli review/testimonial nahi hai —
 * khaali ho to saaf likha aata hai. Average rating asal approved review
 * ki ginati se banti hai. User ka likha text aur naam kabhi translate
 * nahi hota (tr me nahi lapeta gaya).
 */
private data class UserReviewUi(
    val id: String,
    val userName: String,
    val rating: Int,
    val text: String,
    val status: String,
    val createdAtMs: Long
)

private fun DocumentSnapshot.toUserReview(): UserReviewUi = UserReviewUi(
    id = id,
    userName = getString("userName").orEmpty(),
    rating = (getLong("rating") ?: 0L).toInt().coerceIn(0, 5),
    text = getString("text").orEmpty(),
    status = getString("status").orEmpty(),
    createdAtMs = getTimestamp("createdAt")?.toDate()?.time ?: 0L
)

private fun reviewStars(rating: Int): String {
    val safe = rating.coerceIn(0, 5)
    return "★".repeat(safe) + "☆".repeat(5 - safe)
}

private fun reviewDateText(createdAtMs: Long): String =
    if (createdAtMs > 0L) {
        SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(createdAtMs))
    } else {
        ""
    }

@Composable
fun ReviewsSection(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var uid by remember { mutableStateOf(FirebaseAuth.getInstance().currentUser?.uid) }
    var displayName by remember { mutableStateOf(FirebaseAuth.getInstance().currentUser?.displayName) }
    var email by remember { mutableStateOf(FirebaseAuth.getInstance().currentUser?.email) }
    DisposableEffect(Unit) {
        val auth = FirebaseAuth.getInstance()
        val listener = FirebaseAuth.AuthStateListener { changed ->
            uid = changed.currentUser?.uid
            displayName = changed.currentUser?.displayName
            email = changed.currentUser?.email
        }
        auth.addAuthStateListener(listener)
        onDispose { auth.removeAuthStateListener(listener) }
    }

    var approved by remember { mutableStateOf<List<UserReviewUi>?>(null) }
    var loadFailed by remember { mutableStateOf(false) }
    var own by remember { mutableStateOf<UserReviewUi?>(null) }
    var rating by remember { mutableIntStateOf(0) }
    var text by remember { mutableStateOf("") }
    var sending by remember { mutableStateOf(false) }
    var message by remember { mutableStateOf("") }

    fun loadApproved() {
        scope.launch {
            try {
                approved = dataForgeFirestore(context)
                    .collection("reviews")
                    .whereEqualTo("status", "approved")
                    .limit(100)
                    .get().await()
                    .documents.map { it.toUserReview() }
                    .sortedByDescending { it.createdAtMs }
                loadFailed = false
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                approved = emptyList()
                loadFailed = true
            }
        }
    }

    fun loadOwn(currentUid: String?) {
        if (currentUid == null) {
            own = null
            return
        }
        scope.launch {
            try {
                val snap = dataForgeFirestore(context)
                    .collection("reviews").document(currentUid).get().await()
                own = if (snap.exists()) snap.toUserReview() else null
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                // Rules publish na hue hon to form dikhta rahega; bhejne par
                // saaf sandesh milega ki niyam publish karne honge.
                own = null
            }
        }
    }

    LaunchedEffect(Unit) { loadApproved() }
    LaunchedEffect(uid) { loadOwn(uid) }

    Column(
        modifier = modifier.fillMaxWidth().testTag("reviews_section"),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        SectionHeader(
            title = "User reviews — asal, jaanch ke baad",
            subtitle = "Yahan sirf asal user ke review dikhte hain. Review pehle jaanch ki kataar me jata hai; owner approve kare tabhi yahan dikhta hai. Koi nakli review nahi hai."
        )

        val list = approved
        when {
            list == null -> {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    CircularProgressIndicator(modifier = Modifier.size(20.dp))
                    Text(tr("Review load ho rahe hain…"), style = MaterialTheme.typography.bodySmall)
                }
            }
            loadFailed -> {
                Text(
                    tr("Review abhi load nahi hue — internet jaanch kar phir koshish karo."),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            list.isEmpty() -> {
                Text(
                    tr("Abhi koi review nahi — pehle aap dijiye."),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            else -> {
                val average = list.sumOf { it.rating }.toDouble() / list.size
                Text(
                    trf(
                        "Average rating: %1\$s / 5 · %2\$s asal review",
                        String.format(Locale.US, "%.1f", average),
                        list.size
                    ),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                list.forEach { review ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                reviewStars(review.rating) + "  " + review.userName,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = TrackDeAccent
                            )
                            Text(review.text, style = MaterialTheme.typography.bodyMedium)
                            val dateText = reviewDateText(review.createdAtMs)
                            if (dateText.isNotBlank()) {
                                Text(
                                    dateText,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        val ownReview = own
        if (ownReview != null) {
            Text(
                tr("Tumhara review"),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                reviewStars(ownReview.rating) + "  " + ownReview.text,
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                tr(
                    when (ownReview.status) {
                        "approved" -> "Tumhara review approve ho gaya hai — yahan sabko dikh raha hai."
                        "rejected" -> "Tumhara review approve nahi hua. Use hata kar naya review bhej sakte ho."
                        else -> "Tumhara review jaanch me hai — owner approve karega tab sabko dikhega."
                    }
                ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            OutlinedButton(
                onClick = {
                    val currentUid = uid ?: return@OutlinedButton
                    scope.launch {
                        try {
                            dataForgeFirestore(context)
                                .collection("reviews").document(currentUid)
                                .delete().await()
                            own = null
                            message = "Review hat gaya. Ab naya review bhej sakte ho."
                            loadApproved()
                        } catch (e: CancellationException) {
                            throw e
                        } catch (e: Exception) {
                            message = "Review hataya nahi gaya — phir koshish karo."
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().testTag("review_delete_button")
            ) { Text(tr("Apna review hatao")) }
        } else {
            Text(
                tr("Apna review do"),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold
            )
            if (uid == null) {
                Text(
                    tr("Review dene ke liye pehle sign in karo. Ek account se ek hi review jata hai."),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Text(tr("Star chuno"), style = MaterialTheme.typography.labelLarge)
            Row {
                (1..5).forEach { star ->
                    IconButton(
                        onClick = { rating = star },
                        modifier = Modifier.testTag("review_star_" + star)
                    ) {
                        Icon(
                            imageVector = if (star <= rating) Icons.Rounded.Star else Icons.Rounded.StarBorder,
                            contentDescription = trf("%1\$s star", star),
                            tint = if (star <= rating) TrackDeAccent
                            else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
            }
            OutlinedTextField(
                value = text,
                onValueChange = { text = it.take(600) },
                label = { Text(tr("Apna review likho")) },
                placeholder = {
                    Text(tr("DhiTekhne me kya achha laga, kya sudharna chahiye — apne shabdo me likho"))
                },
                modifier = Modifier.fillMaxWidth().testTag("review_text_field"),
                minLines = 3
            )
            Button(
                onClick = {
                    val currentUid = uid
                    val cleanText = text.trim()
                    when {
                        currentUid == null -> {
                            message = "Review dene ke liye pehle sign in karo. Ek account se ek hi review jata hai."
                        }
                        rating !in 1..5 || cleanText.isEmpty() -> {
                            message = "Star chuno aur review likho — dono zaroori hain."
                        }
                        else -> {
                            sending = true
                            scope.launch {
                                try {
                                    val ref = dataForgeFirestore(context)
                                        .collection("reviews").document(currentUid)
                                    val existing = ref.get().await()
                                    if (existing.exists()) {
                                        own = existing.toUserReview()
                                        message = "Tumhara review pehle se hai — ek account se ek hi review jata hai. Naya dena ho to pehle purana hatao."
                                    } else {
                                        val name = displayName?.trim()?.take(80)?.ifBlank { null }
                                            ?: email?.substringBefore("@")?.trim()?.take(80)?.ifBlank { null }
                                            ?: "Learner"
                                        ref.set(
                                            mapOf(
                                                "userId" to currentUid,
                                                "userName" to name,
                                                "rating" to rating.toLong(),
                                                "text" to cleanText,
                                                "status" to "pending",
                                                "createdAt" to FieldValue.serverTimestamp()
                                            )
                                        ).await()
                                        own = UserReviewUi(
                                            id = currentUid,
                                            userName = name,
                                            rating = rating,
                                            text = cleanText,
                                            status = "pending",
                                            createdAtMs = System.currentTimeMillis()
                                        )
                                        text = ""
                                        rating = 0
                                        message = "Dhanyavaad! Tumhara review jaanch ki kataar me gaya — approve hone par yahan dikhega."
                                    }
                                } catch (e: CancellationException) {
                                    throw e
                                } catch (e: Exception) {
                                    message = if ((e.message ?: "").contains("PERMISSION_DENIED")) {
                                        "Review nahi gaya — suraksha niyam ne roka. Owner ko batao, niyam publish karne honge."
                                    } else {
                                        "Review nahi gaya — internet ya sign-in jaanch kar phir koshish karo."
                                    }
                                } finally {
                                    sending = false
                                }
                            }
                        }
                    }
                },
                enabled = !sending,
                modifier = Modifier.fillMaxWidth().testTag("review_submit_button")
            ) {
                Text(tr(if (sending) "Bheja ja raha hai…" else "Review bhejo"))
            }
        }
        if (message.isNotBlank()) {
            Text(tr(message), style = MaterialTheme.typography.bodySmall)
        }
    }
}

/**
 * Owner Dashboard ki review jaanch kataar: pending review approve/reject.
 * Sirf verified owner login par dashboard khulta hai aur Firestore rules
 * bhi update sirf verified owner ko dete hain (status + reviewedAt).
 */
@Composable
fun OwnerReviewQueue() {
    val context = LocalContext.current
    var items by remember { mutableStateOf<List<UserReviewUi>?>(null) }
    var message by remember { mutableStateOf("") }
    val scope = rememberCoroutineScope()

    fun load() {
        scope.launch {
            items = try {
                dataForgeFirestore(context)
                    .collection("reviews").limit(100).get().await()
                    .documents.map { it.toUserReview() }
                    .sortedWith(
                        compareBy<UserReviewUi>({ if (it.status == "pending") 0 else 1 })
                            .thenByDescending { it.createdAtMs }
                    )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                message = "Review kataar nahi khuli — Firestore rules publish hue hain ya nahi jaancho."
                emptyList()
            }
        }
    }

    LaunchedEffect(Unit) { load() }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        SectionHeader(
            title = "Review jaanch kataar",
            subtitle = "User ke asal review — padh kar approve karo, tabhi sabko dikhega. Nakli ya galat review asweekar karo."
        )
        val list = items
        if (list == null) {
            CircularProgressIndicator(modifier = Modifier.size(22.dp))
        } else if (list.isEmpty()) {
            Text(tr("Abhi koi review nahi aaya hai."), style = MaterialTheme.typography.bodySmall)
        } else {
            list.forEach { item ->
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(15.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        val badge = when (item.status) {
                            "approved" -> "✅ Approve — sabko dikh raha hai"
                            "rejected" -> "❌ Asweekar — sabko nahi dikh raha"
                            else -> "⏳ Jaanch me hai — abhi sabko nahi dikh raha"
                        }
                        Text(
                            tr(badge),
                            style = MaterialTheme.typography.labelMedium,
                            color = TrackDeAccent
                        )
                        Text(
                            reviewStars(item.rating) + "  " + item.userName,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(item.text, style = MaterialTheme.typography.bodySmall)
                        val dateText = reviewDateText(item.createdAtMs)
                        if (dateText.isNotBlank()) {
                            Text(
                                dateText,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            if (item.status != "approved") {
                                Button(onClick = {
                                    scope.launch {
                                        try {
                                            dataForgeFirestore(context)
                                                .collection("reviews").document(item.id)
                                                .update(
                                                    mapOf(
                                                        "status" to "approved",
                                                        "reviewedAt" to FieldValue.serverTimestamp()
                                                    )
                                                ).await()
                                            message = "Review approve ho gaya — ab sabko dikhega."
                                            load()
                                        } catch (e: CancellationException) {
                                            throw e
                                        } catch (e: Exception) {
                                            message = trf("Approve nahi hua: %1\$s", e.message ?: "")
                                        }
                                    }
                                }) { Text(tr("Approve")) }
                            }
                            if (item.status != "rejected") {
                                OutlinedButton(onClick = {
                                    scope.launch {
                                        try {
                                            dataForgeFirestore(context)
                                                .collection("reviews").document(item.id)
                                                .update(
                                                    mapOf(
                                                        "status" to "rejected",
                                                        "reviewedAt" to FieldValue.serverTimestamp()
                                                    )
                                                ).await()
                                            message = "Review asweekar kar diya."
                                            load()
                                        } catch (e: CancellationException) {
                                            throw e
                                        } catch (e: Exception) {
                                            message = trf("Asweekar nahi hua: %1\$s", e.message ?: "")
                                        }
                                    }
                                }) { Text(tr("Asweekar")) }
                            }
                        }
                    }
                }
            }
        }
        if (message.isNotBlank()) {
            Text(tr(message), style = MaterialTheme.typography.bodySmall)
        }
    }
}
