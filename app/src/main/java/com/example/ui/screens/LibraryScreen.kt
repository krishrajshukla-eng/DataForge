package com.example.ui.screens

import com.example.ui.tr
import com.example.ui.trf

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.WorkOutline
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import com.example.data.catalog.PortfolioAndResourceCatalog
import com.example.data.model.PortfolioProject
import com.example.data.model.ResourceType
import com.example.data.model.StudyResource
import com.example.data.model.UserProfile
import com.example.ui.components.AccentPill
import com.example.ui.components.SectionHeader
import com.example.ui.components.trackAccentColor
import com.example.ui.theme.TrackDaAccent
import com.example.ui.theme.TrackDeAccent
import com.example.ui.theme.TrackDsAccent

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LibraryScreen(
    profile: UserProfile?,
    onToggleBookmark: (resourceId: String, currentlyBookmarked: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var sectionIndex by remember { mutableIntStateOf(0) } // 0 = Portfolios, 1 = Study Resources
    var resourceFilter by remember { mutableStateOf<ResourceType?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var showBookmarkedOnly by remember { mutableStateOf(false) }

    val bookmarkedIds = profile?.bookmarkedResourceIds?.toSet() ?: emptySet()

    val filteredResources = remember(resourceFilter, searchQuery, showBookmarkedOnly, bookmarkedIds) {
        PortfolioAndResourceCatalog.studyResources.filter { res ->
            val matchesType = resourceFilter == null || res.type == resourceFilter
            val matchesBookmark = !showBookmarkedOnly || res.id in bookmarkedIds
            val q = searchQuery.trim().lowercase()
            val matchesQuery = q.isEmpty() ||
                res.title.lowercase().contains(q) ||
                res.authorOrOrg.lowercase().contains(q) ||
                res.description.lowercase().contains(q) ||
                res.tag.lowercase().contains(q)
            matchesType && matchesBookmark && matchesQuery
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionHeader(
                title = "Portfolios & Study Hub",
                subtitle = "Real-world project blueprints, GitHub repos, books & top sites"
            )
        }

        item {
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                SegmentedButton(
                    selected = sectionIndex == 0,
                    onClick = { sectionIndex = 0 },
                    shape = SegmentedButtonDefaults.itemShape(0, 2),
                    modifier = Modifier.testTag("library_tab_portfolios")
                ) {
                    Text(tr("Project Portfolios"))
                }
                SegmentedButton(
                    selected = sectionIndex == 1,
                    onClick = { sectionIndex = 1 },
                    shape = SegmentedButtonDefaults.itemShape(1, 2),
                    modifier = Modifier.testTag("library_tab_resources")
                ) {
                    Text(tr("Repos, Books & Sites"))
                }
            }
        }

        if (sectionIndex == 0) {
            items(PortfolioAndResourceCatalog.portfolioProjects, key = { it.id }) { project ->
                PortfolioProjectCard(project = project)
            }
        } else {
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null) },
                    placeholder = { Text(tr("Search GitHub repos, books, courses...")) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("resource_search_input")
                )
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = resourceFilter == null && !showBookmarkedOnly,
                            onClick = {
                                resourceFilter = null
                                showBookmarkedOnly = false
                            },
                            label = { Text(tr("All")) }
                        )
                    }
                    items(ResourceType.entries) { type ->
                        FilterChip(
                            selected = resourceFilter == type,
                            onClick = {
                                resourceFilter = if (resourceFilter == type) null else type
                            },
                            label = { Text(tr(type.label)) }
                        )
                    }
                    item {
                        FilterChip(
                            selected = showBookmarkedOnly,
                            onClick = { showBookmarkedOnly = !showBookmarkedOnly },
                            label = { Text(trf("Saved (%1\$s)", bookmarkedIds.size)) }
                        )
                    }
                }
            }

            items(filteredResources, key = { it.id }) { resource ->
                StudyResourceCard(
                    resource = resource,
                    isBookmarked = resource.id in bookmarkedIds,
                    onToggleBookmark = { onToggleBookmark(resource.id, resource.id in bookmarkedIds) },
                    onOpenUrl = {
                        runCatching {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(resource.url))
                            context.startActivity(intent)
                        }
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PortfolioProjectCard(project: PortfolioProject) {
    val accent = trackAccentColor(project.track)
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("portfolio_card_${project.id}"),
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
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AccentPill(text = project.track.label, accentColor = accent, icon = Icons.Rounded.WorkOutline)
                    AccentPill(text = project.difficulty.label, accentColor = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Text(
                    text = trf("%1\$s wk", project.durationWeeks),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = tr(project.title),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = tr(project.problemStatement),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = trf("Dataset: %1\$s", tr(project.datasetSource)),
                style = MaterialTheme.typography.labelSmall,
                color = accent
            )
            Spacer(modifier = Modifier.height(10.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                project.techStack.forEach { tech ->
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        Text(
                            text = tr(tech),
                            style = MaterialTheme.typography.labelSmall,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = tr("Key Deliverables"),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            project.deliverables.forEach { step ->
                Row(
                    modifier = Modifier.padding(vertical = 2.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = TrackDaAccent,
                        modifier = Modifier
                            .padding(top = 2.dp)
                            .size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = tr(step),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                color = TrackDaAccent.copy(alpha = 0.1f)
            ) {
                Text(
                    text = trf("Resume Impact: %1\$s", tr(project.resumeImpact)),
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(10.dp)
                )
            }
        }
    }
}

@Composable
private fun StudyResourceCard(
    resource: StudyResource,
    isBookmarked: Boolean,
    onToggleBookmark: () -> Unit,
    onOpenUrl: () -> Unit
) {
    val typeIcon = when (resource.type) {
        ResourceType.GITHUB -> Icons.Rounded.Code
        ResourceType.BOOK -> Icons.AutoMirrored.Rounded.MenuBook
        ResourceType.WEBSITE -> Icons.Rounded.Language
    }
    val typeAccent = when (resource.type) {
        ResourceType.GITHUB -> TrackDsAccent
        ResourceType.BOOK -> TrackDeAccent
        ResourceType.WEBSITE -> TrackDaAccent
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("resource_card_${resource.id}"),
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    AccentPill(text = resource.type.label, accentColor = typeAccent, icon = typeIcon)
                    AccentPill(text = resource.tag, accentColor = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.testTag("bookmark_${resource.id}")
                ) {
                    Icon(
                        imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = if (isBookmarked) tr("Remove bookmark") else tr("Save bookmark"),
                        tint = if (isBookmarked) TrackDeAccent else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Text(
                text = tr(resource.title),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = tr(resource.authorOrOrg),
                style = MaterialTheme.typography.labelSmall,
                color = typeAccent
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = tr(resource.description),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedButton(
                onClick = onOpenUrl,
                modifier = Modifier.height(40.dp)
            ) {
                Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(tr("Open Resource"))
            }
        }
    }
}
