package com.example.ui.screens

import com.example.ui.tr
import com.example.ui.trf

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.AnimatedProgressBar
import com.example.ui.components.rememberReducedMotion

private data class DemoStep(
    val emoji: String,
    val title: String,
    val body: String,
    val judgeLine: String
)

private val demoSteps = listOf(
    DemoStep(
        emoji = "🎯",
        title = "Problem: padhai bikhri hui hai",
        body = "Student ke paas videos, notes aur apps sab alag-alag hain. DhiTekhne ek hi jagah roadmap, practice, GATE, career aur motivation jodta hai.",
        judgeLine = "Judge ko bolo: ek app, poora career safar."
    ),
    DemoStep(
        emoji = "🗺️",
        title = "Learn + Roadmap",
        body = "Data Scientist, Data Engineer ya Data Analyst track chuno. Topics, notebooks aur personal roadmap step-by-step aage badhata hai, XP aur streak ke saath.",
        judgeLine = "Dikhayo: Learn tab aur animated XP progress."
    ),
    DemoStep(
        emoji = "💻",
        title = "Practice jo turant jawab de",
        body = "Coding challenges aur GATE drills me jawab chunte hi sahi par hara tick, galat par halka shake. Galti wahin samajh aati hai, wahin sudharti hai.",
        judgeLine = "Dikhayo: Practice tab me ek GATE sawal grade karke."
    ),
    DemoStep(
        emoji = "❤️",
        title = "Wanda, tumhari sathi",
        body = "Laal Wanda button har screen par saans leta hai. Tap karo, Wanda awaaz me swagat karegi, Hindi me sawal sunegi aur simple bhasha me jawab degi — offline gyaan ke saath bhi.",
        judgeLine = "Dikhayo: Wanda kholo aur mic se ek sawal poochho."
    ),
    DemoStep(
        emoji = "🌿",
        title = "Refreshment + suraksha",
        body = "Thak jao to Wellness section me saans aur motivation. Aur peeche privacy, bot protection aur signed release — production level ki neev, free/open-source par.",
        judgeLine = "Band karo is line par: student ka dost, production ki taiyaari ke saath."
    )
)

/**
 * Offline 2-minute guided demo for hackathons / judges.
 * Pure local content: no network, no tracking, dismissible any time.
 */
@Composable
fun HackathonDemoScreen(
    onClose: () -> Unit,
    onOpenWanda: () -> Unit,
    modifier: Modifier = Modifier
) {
    var step by rememberSaveable { mutableIntStateOf(0) }
    val reducedMotion = rememberReducedMotion()
    val current = demoSteps[step]
    val isLast = step == demoSteps.lastIndex

    Surface(modifier = modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = trf("Hackathon Demo • %1\$s/%2\$s", step + 1, demoSteps.size),
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
                IconButton(onClick = onClose, modifier = Modifier.testTag("demo_close_button")) {
                    Icon(Icons.Rounded.Close, contentDescription = tr("Demo band karo"))
                }
            }

            AnimatedProgressBar(progress = (step + 1).toFloat() / demoSteps.size)

            AnimatedContent(
                targetState = step,
                transitionSpec = {
                    if (reducedMotion) {
                        fadeIn(tween(0)) togetherWith fadeOut(tween(0))
                    } else {
                        (slideInHorizontally(tween(320)) { it / 3 } + fadeIn(tween(320))) togetherWith
                            (slideOutHorizontally(tween(320)) { -it / 3 } + fadeOut(tween(200)))
                    }
                },
                label = "demoStep",
                modifier = Modifier.weight(1f)
            ) { index ->
                val item = demoSteps[index]
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Text(text = tr(item.emoji), style = MaterialTheme.typography.displayMedium)
                        Text(
                            text = tr(item.title),
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold)
                        )
                        Text(text = tr(item.body), style = MaterialTheme.typography.bodyLarge)
                        Spacer(modifier = Modifier.weight(1f))
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = tr(item.judgeLine),
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                demoSteps.indices.forEach { index ->
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 3.dp)
                            .size(if (index == step) 10.dp else 7.dp)
                            .clip(CircleShape)
                            .background(
                                if (index == step) MaterialTheme.colorScheme.primary
                                else Color.Gray.copy(alpha = 0.4f)
                            )
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { if (step > 0) step-- },
                    enabled = step > 0,
                    modifier = Modifier.weight(1f).testTag("demo_back_button")
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.size(6.dp))
                    Text(tr("Peeche"))
                }
                if (isLast) {
                    Button(
                        onClick = onOpenWanda,
                        modifier = Modifier.weight(1f).testTag("demo_open_wanda_button")
                    ) {
                        Text(tr("Wanda se milo"))
                    }
                } else {
                    Button(
                        onClick = { step++ },
                        modifier = Modifier.weight(1f).testTag("demo_next_button")
                    ) {
                        Text(tr("Aage"))
                        Spacer(modifier = Modifier.size(6.dp))
                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                }
            }
            Text(
                text = tr("Ye demo offline chalta hai, koi data save nahi hota."),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
