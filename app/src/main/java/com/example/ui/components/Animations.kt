package com.example.ui.components

import com.example.ui.tr

import android.provider.Settings
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.progressSemantics
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

/** True when the user turned system animations off (accessibility / battery saver). */
@Composable
fun rememberReducedMotion(): Boolean {
    val context = LocalContext.current
    return remember(context) {
        runCatching {
            Settings.Global.getFloat(
                context.contentResolver,
                Settings.Global.ANIMATOR_DURATION_SCALE,
                1f
            ) == 0f
        }.getOrDefault(false)
    }
}

/**
 * Gentle breathing pulse for the Wanda button. One slow, cheap scale loop;
 * fully off when [enabled] is false or the user prefers reduced motion.
 */
@Composable
fun rememberBreathingScale(enabled: Boolean = true): Float {
    val reducedMotion = rememberReducedMotion()
    val transition = rememberInfiniteTransition(label = "wandaPulse")
    val scale by transition.animateFloat(
        initialValue = 1f,
        targetValue = if (enabled && !reducedMotion) 1.045f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "wandaPulseScale"
    )
    return scale
}

/** Small press feedback for central buttons: scale to 97% while pressed. */
@Composable
fun rememberPressScale(interactionSource: InteractionSource): Float {
    val pressed by interactionSource.collectIsPressedAsState()
    val reducedMotion = rememberReducedMotion()
    val scale by animateFloatAsState(
        targetValue = if (pressed && !reducedMotion) 0.97f else 1f,
        animationSpec = tween(durationMillis = 120),
        label = "pressScale"
    )
    return scale
}

/** XP / level progress bar that smoothly animates whenever [progress] changes. */
@Composable
fun AnimatedProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary,
    trackColor: Color = MaterialTheme.colorScheme.surfaceVariant
) {
    val target = progress.coerceIn(0f, 1f)
    val reducedMotion = rememberReducedMotion()
    val animated by animateFloatAsState(
        targetValue = target,
        animationSpec = tween(
            durationMillis = if (reducedMotion) 0 else 650,
            easing = FastOutSlowInEasing
        ),
        label = "xpProgress"
    )
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(10.dp)
            .clip(RoundedCornerShape(50))
            .background(trackColor)
            .progressSemantics(animated)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(animated)
                .fillMaxHeight()
                .clip(RoundedCornerShape(50))
                .background(color)
        )
    }
}

/**
 * News-channel jaisa LIVE nishan: chhota laal badge, safed bindu halka blink
 * karta hai. Reduced motion par blink band, badge sthir dikhta hai.
 */
@Composable
fun LiveBadge(modifier: Modifier = Modifier) {
    val reducedMotion = rememberReducedMotion()
    val transition = rememberInfiniteTransition(label = "liveBlink")
    val dotAlpha by transition.animateFloat(
        initialValue = 1f,
        targetValue = if (reducedMotion) 1f else 0.35f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "liveDotAlpha"
    )
    Row(
        modifier = modifier
            .semantics { contentDescription = tr("Live news: roz taaza khabar official srot se") }
            .clip(RoundedCornerShape(50))
            .background(Color(0xFFC62828))
            .padding(horizontal = 7.dp, vertical = 3.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(Color.White.copy(alpha = dotAlpha))
        )
        Text(
            text = tr(" LIVE NEWS"),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White
        )
    }
}

/** DT logo ki halki chamak: dheere alpha badalta hai, reduced-motion par sthir. */
@Composable
fun rememberLogoBlinkAlpha(): Float {
    val reducedMotion = rememberReducedMotion()
    val transition = rememberInfiniteTransition(label = "dfLogoBlink")
    val alpha by transition.animateFloat(
        initialValue = 1f,
        targetValue = if (reducedMotion) 1f else 0.68f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "dfLogoAlpha"
    )
    return alpha
}

/** Chhota DT logo nishan jo halka blink karta hai. */
@Composable
fun DtLogoMark(modifier: Modifier = Modifier, size: Dp = 34.dp) {
    val alpha = rememberLogoBlinkAlpha()
    Box(
        modifier = modifier
            .size(size)
            .graphicsLayer { this.alpha = alpha }
            .clip(RoundedCornerShape(12.dp))
            .background(Brush.linearGradient(listOf(Color(0xFF0B4FD6), Color(0xFF38BDF8))))
            .semantics { contentDescription = tr("DhiTekhne DT logo") },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = tr("DT"),
            color = Color.White,
            fontWeight = FontWeight.Black,
            fontSize = 13.sp
        )
    }
}
