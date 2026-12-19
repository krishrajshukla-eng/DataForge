package com.example.ui.screens

import com.example.ui.tr
import com.example.ui.trf

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.catalog.NotebookAndChallengeCatalog
import com.example.data.model.InteractiveNotebook
import com.example.data.model.NotebookCell
import com.example.ui.components.AccentPill
import com.example.ui.components.trackAccentColor
import com.example.ui.theme.CodeOutputSuccess
import com.example.ui.theme.CodeSurfaceBg
import com.example.ui.theme.CodeTextPrimary
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.TrackDaAccent
import com.example.ui.theme.TrackDeAccent
import com.example.ui.theme.TrackResearchAccent
import com.example.viewmodel.AiTextState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotebookScreen(
    notebook: InteractiveNotebook,
    mentorState: AiTextState,
    onAskMentor: (cellTitle: String, cellCode: String, output: String) -> Unit,
    onResetMentor: () -> Unit,
    onBack: () -> Unit
) {
    val cells = remember(notebook.id) {
        mutableStateListOf<NotebookCell>().apply { addAll(notebook.cells) }
    }
    val cellCodeMap = remember(notebook.id) {
        mutableStateMapOf<String, String>().apply {
            notebook.cells.forEach { put(it.id, it.starterCode) }
        }
    }
    val cellOutputMap = remember(notebook.id) {
        mutableStateMapOf<String, String>()
    }
    var activeMentorCellId by remember(notebook.id) { mutableStateOf<String?>(null) }

    LaunchedEffect(notebook.id) {
        onResetMentor()
    }

    val accent = trackAccentColor(notebook.track)

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = tr(notebook.title),
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1
                        )
                        Text(
                            text = tr(notebook.runtimeTag),
                            style = MaterialTheme.typography.labelSmall,
                            color = accent
                        )
                    }
                },
                navigationIcon = {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("notebook_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = tr("Back")
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            AccentPill(text = notebook.track.label, accentColor = accent, icon = Icons.Rounded.Terminal)
                            AccentPill(text = "Offline Kernel", accentColor = TrackDaAccent)
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = tr(notebook.summary),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            itemsIndexed(cells, key = { _, c -> c.id }) { index, cell ->
                val code = cellCodeMap[cell.id] ?: cell.starterCode
                val output = cellOutputMap[cell.id]

                Surface(
                    modifier = Modifier.fillMaxWidth(),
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
                            Text(
                                text = trf("In [%1\$s]: %2\$s", index + 1, tr(cell.title)),
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(
                                onClick = {
                                    cellCodeMap[cell.id] = cell.starterCode
                                    cellOutputMap.remove(cell.id)
                                },
                                modifier = Modifier.size(36.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Refresh,
                                    contentDescription = tr("Reset cell"),
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        if (cell.markdownNote.isNotBlank()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = tr(cell.markdownNote),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        OutlinedTextField(
                            value = code,
                            onValueChange = { cellCodeMap[cell.id] = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("notebook_editor_${cell.id}"),
                            textStyle = TextStyle(
                                fontFamily = JetBrainsMonoFamily,
                                fontSize = 12.5.sp,
                                lineHeight = 19.sp,
                                color = CodeTextPrimary
                            ),
                            shape = RoundedCornerShape(12.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedContainerColor = CodeSurfaceBg,
                                unfocusedContainerColor = CodeSurfaceBg,
                                focusedBorderColor = accent,
                                unfocusedBorderColor = Color(0xFF1E293B),
                                cursorColor = accent
                            )
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Button(
                                onClick = {
                                    cellOutputMap[cell.id] = NotebookAndChallengeCatalog.executeNotebookCell(code)
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp)
                                    .testTag("run_cell_${cell.id}")
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(tr("Run Cell"))
                            }
                            OutlinedButton(
                                onClick = {
                                    val currentOut = cellOutputMap[cell.id]
                                        ?: NotebookAndChallengeCatalog.executeNotebookCell(code).also {
                                            cellOutputMap[cell.id] = it
                                        }
                                    activeMentorCellId = cell.id
                                    onAskMentor(cell.title, code, currentOut)
                                },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(44.dp)
                                    .testTag("mentor_cell_${cell.id}")
                            ) {
                                Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(17.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(tr("AI Explain"))
                            }
                        }

                        if (output != null) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                color = Color(0xFF06111A),
                                border = BorderStroke(1.dp, CodeOutputSuccess.copy(alpha = 0.35f))
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = "Out [${index + 1}]:",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = CodeOutputSuccess
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = tr(output),
                                        fontFamily = JetBrainsMonoFamily,
                                        fontSize = 12.5.sp,
                                        lineHeight = 18.sp,
                                        color = Color(0xFFD1FAE5)
                                    )
                                }
                            }
                        }

                        if (activeMentorCellId == cell.id && mentorState !is AiTextState.Idle) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                color = TrackDeAccent.copy(alpha = 0.1f),
                                border = BorderStroke(1.dp, TrackDeAccent.copy(alpha = 0.35f))
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Rounded.AutoAwesome,
                                            contentDescription = null,
                                            tint = TrackDeAccent,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = tr("AI Notebook Mentor"),
                                            style = MaterialTheme.typography.labelLarge,
                                            color = TrackDeAccent
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    when (mentorState) {
                                        AiTextState.Loading -> {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                CircularProgressIndicator(
                                                    modifier = Modifier.size(16.dp),
                                                    strokeWidth = 2.dp
                                                )
                                                Spacer(modifier = Modifier.width(8.dp))
                                                Text(tr("Analyzing cell..."), style = MaterialTheme.typography.bodySmall)
                                            }
                                        }
                                        is AiTextState.Streaming -> Text(
                                            text = tr(mentorState.text),
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                        is AiTextState.Success -> Text(
                                            text = tr(mentorState.text),
                                            style = MaterialTheme.typography.bodySmall
                                        )
                                        is AiTextState.Error -> Text(
                                            text = tr(mentorState.message),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = TrackResearchAccent
                                        )
                                        AiTextState.Idle -> Unit
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item {
                OutlinedButton(
                    onClick = {
                        val nextIdx = cells.size + 1
                        val newId = "custom_cell_$nextIdx"
                        cells.add(
                            NotebookCell(
                                id = newId,
                                title = trf("%1\$s. Scratchpad Experiment", nextIdx),
                                markdownNote = "Write any numeric vector or formula and run immediately.",
                                starterCode = "vals = [10, 20, 30, 40]\nprint(\"Mean:\", mean(vals))\nprint(\"Std:\", std(vals))",
                                expectedHint = ""
                            )
                        )
                        cellCodeMap[newId] = "vals = [10, 20, 30, 40]\nprint(\"Mean:\", mean(vals))\nprint(\"Std:\", std(vals))"
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("add_notebook_cell_button")
                ) {
                    Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(tr("Add New Python Code Cell"))
                }
            }
        }
    }
}
