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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.ChatBubbleOutline
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.data.catalog.PortfolioAndResourceCatalog
import com.example.data.model.FrontierResearchTemplate
import com.example.data.model.ResearchComment
import com.example.data.model.ResearchDomain
import com.example.data.model.ResearchPost
import com.example.data.model.ResearchStatus
import com.example.data.model.UiState
import com.example.data.model.UserProfile
import com.example.ui.components.AccentPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.researchStatusColor
import com.example.ui.theme.TrackDaAccent
import com.example.ui.theme.TrackDsAccent
import com.example.ui.theme.TrackResearchAccent
import kotlinx.coroutines.flow.Flow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResearchFeedScreen(
    profile: UserProfile?,
    postsState: UiState<List<ResearchPost>>,
    observeComments: (String) -> Flow<UiState<List<ResearchComment>>>,
    onCreatePost: (title: String, summary: String, domain: ResearchDomain, status: ResearchStatus, paperUrl: String?) -> Unit,
    onToggleUpvote: (postId: String, currentlyUpvoted: Boolean) -> Unit,
    onPostComment: (postId: String, body: String, onSuccess: () -> Unit) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var statusFilter by remember { mutableStateOf<ResearchStatus?>(null) }
    var domainFilter by remember { mutableStateOf<ResearchDomain?>(null) }
    var sortByLatest by remember { mutableStateOf(false) }
    var showCreateDialog by remember { mutableStateOf(false) }
    var activeDiscussionPost by remember { mutableStateOf<ResearchPost?>(null) }

    val upvotedIds = profile?.upvotedPostIds?.toSet() ?: emptySet()
    val livePosts = (postsState as? UiState.Success)?.data ?: emptyList()

    val displayedPosts = remember(livePosts, statusFilter, domainFilter, sortByLatest) {
        val filtered = livePosts.filter { post ->
            val stOk = statusFilter == null || ResearchStatus.fromRaw(post.status) == statusFilter
            val domOk = domainFilter == null || ResearchDomain.fromRaw(post.domain) == domainFilter
            stOk && domOk
        }
        if (sortByLatest) filtered.sortedByDescending { it.createdAt?.seconds ?: 0L }
        else filtered.sortedByDescending { it.upvoteCount }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Editorial Research Frontier Banner
        item {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = Color(0xFF0B1120),
                border = BorderStroke(1.dp, Color(0xFF6E5F4E))
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    Image(
                        painter = painterResource(id = R.drawable.img_research_frontier_1797012788049),
                        contentDescription = tr("Unsolved research frontiers artwork"),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.matchParentSize()
                    )
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color(0xAA0B1120), Color(0xEE0B1120))
                                )
                            )
                    )
                    Column(modifier = Modifier.padding(18.dp)) {
                        AccentPill(
                            text = "ALL-ENGINEERING OPEN FRONTIERS",
                            accentColor = TrackDaAccent,
                            icon = Icons.Rounded.Public
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = tr("Real-World Unsolved Engineering Problems"),
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color(0xFFF8FAFC)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = tr("Trending open problems across AI/CS, Civil, Mechanical, Robotics, Energy, Aerospace, Biomedical & Climate. Upvote and debate solutions."),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFFCBD5E1)
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Button(
                            onClick = { showCreateDialog = true },
                            modifier = Modifier.testTag("post_research_topic_button")
                        ) {
                            Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(tr("Submit Open Problem or Tech Trend"))
                        }
                    }
                }
            }
        }

        // Curated Open Problems Shelf (1-tap launch into live Firestore discussion)
        item {
            SectionHeader(
                title = trf("Trending Engineering Frontiers (%1\$s Fields)", PortfolioAndResourceCatalog.frontierTemplates.size),
                subtitle = "CS/AI, Civil, Mechanical, Aerospace, Energy, Biomedical & Climate — launch any into live discussion"
            )
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(PortfolioAndResourceCatalog.frontierTemplates, key = { it.id }) { frontier ->
                    val alreadyLive = livePosts.any { it.title.equals(frontier.title, ignoreCase = true) }
                    FrontierTemplateCard(
                        frontier = frontier,
                        alreadyLive = alreadyLive,
                        onLaunchLive = {
                            onCreatePost(
                                frontier.title,
                                frontier.summary,
                                frontier.domain,
                                frontier.status,
                                frontier.paperUrl
                            )
                        }
                    )
                }
            }
        }

        // Community Feed Filter & Sort Row
        item {
            SectionHeader(
                title = "Community Research Feed",
                subtitle = trf("%1\$s active threads • upvote & discuss in real time", livePosts.size)
            )
        }

        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = statusFilter == null,
                            onClick = { statusFilter = null },
                            label = { Text(tr("All Status")) }
                        )
                    }
                    items(ResearchStatus.entries) { st ->
                        FilterChip(
                            selected = statusFilter == st,
                            onClick = { statusFilter = if (statusFilter == st) null else st },
                            label = { Text(tr(st.label)) }
                        )
                    }
                    item {
                        FilterChip(
                            selected = sortByLatest,
                            onClick = { sortByLatest = !sortByLatest },
                            label = { Text(tr(if (sortByLatest) "Sort: Latest" else "Sort: Top Upvoted")) }
                        )
                    }
                }
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = domainFilter == null,
                            onClick = { domainFilter = null },
                            label = { Text(tr("All Engineering Fields")) }
                        )
                    }
                    items(ResearchDomain.entries) { dom ->
                        FilterChip(
                            selected = domainFilter == dom,
                            onClick = { domainFilter = if (domainFilter == dom) null else dom },
                            label = { Text(tr(dom.label)) }
                        )
                    }
                }
            }
        }

        when (postsState) {
            UiState.Loading -> {
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }
            }
            is UiState.Error -> {
                item {
                    Text(
                        text = tr(postsState.message),
                        color = TrackResearchAccent,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
            is UiState.Success -> {
                if (displayedPosts.isEmpty()) {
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
                                    text = tr("Start the first live research thread"),
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = tr("Tap 'Launch Thread' on any Featured Frontier above or submit your own unsolved real-world problem."),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    items(displayedPosts, key = { it.id }) { post ->
                        val isUpvoted = post.id in upvotedIds
                        ResearchPostCard(
                            post = post,
                            isUpvoted = isUpvoted,
                            onUpvote = { onToggleUpvote(post.id, isUpvoted) },
                            onOpenDiscussion = { activeDiscussionPost = post },
                            onOpenPaper = { url ->
                                runCatching {
                                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                                }
                            }
                        )
                    }
                }
            }
        }
    }

    if (showCreateDialog) {
        CreateResearchPostDialog(
            onDismiss = { showCreateDialog = false },
            onSubmit = { title, summary, domain, status, paperUrl ->
                onCreatePost(title, summary, domain, status, paperUrl)
                showCreateDialog = false
            }
        )
    }

    if (activeDiscussionPost != null) {
        val currentPost = livePosts.firstOrNull { it.id == activeDiscussionPost!!.id } ?: activeDiscussionPost!!
        val commentsFlow = remember(currentPost.id) { observeComments(currentPost.id) }
        val commentsState by commentsFlow.collectAsStateWithLifecycle(initialValue = UiState.Loading)

        ModalBottomSheet(
            onDismissRequest = { activeDiscussionPost = null },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ) {
            DiscussionSheetContent(
                post = currentPost,
                commentsState = commentsState,
                onSendComment = { body, clearInput ->
                    onPostComment(currentPost.id, body, clearInput)
                }
            )
        }
    }
}

@Composable
private fun FrontierTemplateCard(
    frontier: FrontierResearchTemplate,
    alreadyLive: Boolean,
    onLaunchLive: () -> Unit
) {
    val accent = researchStatusColor(frontier.status)
    Surface(
        modifier = Modifier
            .width(274.dp)
            .testTag("frontier_card_${frontier.id}"),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                AccentPill(text = frontier.status.label, accentColor = accent)
                AccentPill(text = frontier.domain.label, accentColor = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = tr(frontier.title),
                style = MaterialTheme.typography.titleSmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = tr(frontier.summary),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedButton(
                onClick = onLaunchLive,
                enabled = !alreadyLive,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
            ) {
                Icon(Icons.Rounded.RocketLaunch, contentDescription = null, modifier = Modifier.size(15.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(tr(if (alreadyLive) "Live in Feed" else "Launch Live Thread"))
            }
        }
    }
}

@Composable
private fun ResearchPostCard(
    post: ResearchPost,
    isUpvoted: Boolean,
    onUpvote: () -> Unit,
    onOpenDiscussion: () -> Unit,
    onOpenPaper: (String) -> Unit
) {
    val status = ResearchStatus.fromRaw(post.status)
    val domain = ResearchDomain.fromRaw(post.domain)
    val statusColor = researchStatusColor(status)

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpenDiscussion)
            .testTag("research_post_${post.id}"),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    AccentPill(text = status.label, accentColor = statusColor)
                    AccentPill(text = domain.label, accentColor = TrackDsAccent)
                }
                Text(
                    text = trf("by %1\$s", post.authorName),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = tr(post.title),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = tr(post.summary),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Surface(
                        modifier = Modifier
                            .clickable(onClick = onUpvote)
                            .testTag("upvote_post_${post.id}"),
                        shape = RoundedCornerShape(12.dp),
                        color = if (isUpvoted) TrackDaAccent.copy(alpha = 0.2f)
                        else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            1.dp,
                            if (isUpvoted) TrackDaAccent else MaterialTheme.colorScheme.outlineVariant
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.KeyboardArrowUp,
                                contentDescription = tr("Upvote"),
                                tint = if (isUpvoted) TrackDaAccent else MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${post.upvoteCount}",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = if (isUpvoted) TrackDaAccent else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Surface(
                        modifier = Modifier
                            .clickable(onClick = onOpenDiscussion)
                            .testTag("discuss_post_${post.id}"),
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ChatBubbleOutline,
                                contentDescription = tr("Discuss"),
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = trf("%1\$s Discuss", post.commentCount),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }

                if (!post.paperUrl.isNullOrBlank()) {
                    IconButton(onClick = { onOpenPaper(post.paperUrl) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                            contentDescription = tr("Open reference paper"),
                            tint = TrackDsAccent
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DiscussionSheetContent(
    post: ResearchPost,
    commentsState: UiState<List<ResearchComment>>,
    onSendComment: (body: String, onSuccess: () -> Unit) -> Unit
) {
    var draftComment by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp, vertical = 8.dp)
    ) {
        Text(
            text = tr(post.title),
            style = MaterialTheme.typography.titleLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = tr(post.summary),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(12.dp))
        HorizontalDivider()
        Spacer(modifier = Modifier.height(12.dp))
        Text(
            text = trf("Peer Discussion (%1\$s)", post.commentCount),
            style = MaterialTheme.typography.titleSmall
        )
        Spacer(modifier = Modifier.height(8.dp))

        when (commentsState) {
            UiState.Loading -> {
                CircularProgressIndicator(modifier = Modifier.padding(16.dp))
            }
            is UiState.Error -> {
                Text(
                    text = tr(commentsState.message),
                    style = MaterialTheme.typography.bodySmall,
                    color = TrackResearchAccent
                )
            }
            is UiState.Success -> {
                if (commentsState.data.isEmpty()) {
                    Text(
                        text = tr("No hypotheses shared yet. Share a paper, benchmark, or approach below!"),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(vertical = 12.dp)
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(240.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(commentsState.data, key = { it.id }) { comment ->
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLow
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = tr(comment.authorName),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TrackDsAccent
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = tr(comment.body),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = draftComment,
                onValueChange = { draftComment = it },
                placeholder = { Text(tr("Add a research insight or question...")) },
                modifier = Modifier
                    .weight(1f)
                    .testTag("comment_input_field"),
                maxLines = 3
            )
            IconButton(
                onClick = {
                    val trimmed = draftComment.trim()
                    if (trimmed.isNotEmpty()) {
                        onSendComment(trimmed) { draftComment = "" }
                    }
                },
                enabled = draftComment.isNotBlank(),
                modifier = Modifier.testTag("send_comment_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.Send,
                    contentDescription = tr("Post comment"),
                    tint = TrackDsAccent
                )
            }
        }
    }
}

@Composable
private fun CreateResearchPostDialog(
    onDismiss: () -> Unit,
    onSubmit: (title: String, summary: String, domain: ResearchDomain, status: ResearchStatus, paperUrl: String?) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var summary by remember { mutableStateOf("") }
    var paperUrl by remember { mutableStateOf("") }
    var selectedDomain by remember { mutableStateOf(ResearchDomain.UNSOLVED_ML) }
    var selectedStatus by remember { mutableStateOf(ResearchStatus.OPEN_PROBLEM) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(tr("Submit Open Problem or Tech Trend")) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text(tr("Title (min 5 chars)")) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = summary,
                    onValueChange = { summary = it },
                    label = { Text(tr("Why is it unsolved / what is the breakthrough?")) },
                    minLines = 3,
                    maxLines = 4,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = paperUrl,
                    onValueChange = { paperUrl = it },
                    label = { Text(tr("Optional arXiv / GitHub URL")) },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Text(tr("Status"), style = MaterialTheme.typography.labelLarge)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(ResearchStatus.entries) { st ->
                        FilterChip(
                            selected = selectedStatus == st,
                            onClick = { selectedStatus = st },
                            label = { Text(tr(st.label)) }
                        )
                    }
                }
                Text(tr("Domain"), style = MaterialTheme.typography.labelLarge)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(ResearchDomain.entries) { dom ->
                        FilterChip(
                            selected = selectedDomain == dom,
                            onClick = { selectedDomain = dom },
                            label = { Text(tr(dom.label)) }
                        )
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSubmit(title, summary, selectedDomain, selectedStatus, paperUrl.ifBlank { null })
                },
                enabled = title.trim().length >= 5 && summary.trim().length >= 10
            ) {
                Text(tr("Publish"))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(tr("Cancel")) }
        }
    )
}
