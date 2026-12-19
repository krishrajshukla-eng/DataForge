package com.example.ui.components

import com.example.ui.tr

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.catalog.LegendCard

/** Legal Legend photo with monogram fallback (offline/load fail par bhi card khaali nahi). */
@Composable
fun LegendPhoto(legend: LegendCard, sizeDp: Int = 64, modifier: Modifier = Modifier) {
    var failed by remember(legend.id, legend.photoUrl) { mutableStateOf(false) }
    if (legend.photoUrl != null && !failed) {
        AsyncImage(
            model = legend.photoUrl,
            contentDescription = tr(legend.name),
            modifier = modifier.size(sizeDp.dp).clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentScale = ContentScale.Crop,
            onError = { failed = true }
        )
    } else {
        Box(
            modifier = modifier.size(sizeDp.dp).background(
                Brush.linearGradient(
                    colors = listOf(Color(legend.gradientStartArgb), Color(legend.gradientEndArgb))
                ),
                shape = CircleShape
            ),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier.size(sizeDp.dp).background(Color.Black.copy(alpha = 0.28f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = tr(legend.initials),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun LegendCreditText(legend: LegendCard, modifier: Modifier = Modifier, color: Color = MaterialTheme.colorScheme.onSurfaceVariant) {
    val lines = buildList {
        if (legend.photoUrl != null) {
            add("Photo: " + (legend.photoCredit ?: "") + " · " + (legend.photoLicense ?: "") + " · Wikimedia Commons")
        }
        legend.photoNote?.let { add(it) }
    }
    if (lines.isNotEmpty()) {
        Column(modifier = modifier) {
            lines.forEach { line ->
                Text(text = tr(line), style = MaterialTheme.typography.labelSmall, color = color)
            }
        }
    }
}
