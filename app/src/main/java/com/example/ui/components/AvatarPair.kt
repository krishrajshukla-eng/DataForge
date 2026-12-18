package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Original ladka-ladki tech avatar jodi — kisi ki copy nahi, code se bani halki illustration.
 * Boy: teal hoodie + laptop. Girl: orange jacket + headset + tablet.
 */
@Composable
fun AvatarPairIllustration(modifier: Modifier = Modifier) {
    Canvas(
        modifier = modifier.semantics {
            contentDescription = "DataForge ke original ladka-ladki tech avatar dost"
        }
    ) {
        val w = size.width
        val h = size.height
        fun x(v: Float) = w * v / 320f
        fun y(v: Float) = h * v / 220f
        fun r(v: Float) = (w / 320f) * v
        drawCircle(Color(0xFF0EA5E9).copy(alpha = 0.14f), radius = r(88f), center = Offset(x(160f), y(105f)))
        drawCircle(Color(0xFFFBBF24), radius = r(5f), center = Offset(x(70f), y(42f)))
        drawCircle(Color(0xFF4ADE80), radius = r(6f), center = Offset(x(252f), y(38f)))
        // Ladka
        drawCircle(Color(0xFFF2C29B), radius = r(30f), center = Offset(x(112f), y(72f)))
        drawArc(Color(0xFF1F2937), startAngle = 180f, sweepAngle = 180f, useCenter = true,
            topLeft = Offset(x(82f), y(36f)), size = Size(x(60f), y(52f)))
        drawCircle(Color(0xFF111827), radius = r(3.5f), center = Offset(x(101f), y(73f)))
        drawCircle(Color(0xFF111827), radius = r(3.5f), center = Offset(x(123f), y(73f)))
        drawArc(Color(0xFF111827), startAngle = 20f, sweepAngle = 140f, useCenter = false,
            topLeft = Offset(x(100f), y(76f)), size = Size(x(24f), y(18f)), style = Stroke(width = r(3f), cap = StrokeCap.Round))
        drawRoundRect(Color(0xFF0F766E), topLeft = Offset(x(76f), y(108f)), size = Size(x(72f), y(88f)), cornerRadius = CornerRadius(r(18f)))
        drawRoundRect(Color(0xFF111827), topLeft = Offset(x(82f), y(150f)), size = Size(x(60f), y(38f)), cornerRadius = CornerRadius(r(6f)))
        drawRoundRect(Color(0xFF22D3EE), topLeft = Offset(x(88f), y(156f)), size = Size(x(48f), y(26f)), cornerRadius = CornerRadius(r(3f)))
        drawLine(Color(0xFFF2C29B), Offset(x(78f), y(132f)), Offset(x(48f), y(112f)), strokeWidth = r(11f), cap = StrokeCap.Round)
        drawLine(Color(0xFFF2C29B), Offset(x(146f), y(132f)), Offset(x(174f), y(114f)), strokeWidth = r(11f), cap = StrokeCap.Round)
        // Ladki
        drawRoundRect(Color(0xFF3B2314), topLeft = Offset(x(184f), y(28f)), size = Size(x(60f), y(104f)), cornerRadius = CornerRadius(r(28f)))
        drawCircle(Color(0xFFC68642), radius = r(29f), center = Offset(x(214f), y(72f)))
        drawArc(Color(0xFF111827), startAngle = 180f, sweepAngle = 180f, useCenter = true,
            topLeft = Offset(x(186f), y(38f)), size = Size(x(56f), y(48f)))
        drawCircle(Color(0xFF111827), radius = r(3.5f), center = Offset(x(203f), y(73f)))
        drawCircle(Color(0xFF111827), radius = r(3.5f), center = Offset(x(225f), y(73f)))
        drawArc(Color(0xFF111827), startAngle = 20f, sweepAngle = 140f, useCenter = false,
            topLeft = Offset(x(202f), y(76f)), size = Size(x(24f), y(18f)), style = Stroke(width = r(3f), cap = StrokeCap.Round))
        drawArc(Color(0xFFF97316), startAngle = 180f, sweepAngle = 180f, useCenter = false,
            topLeft = Offset(x(184f), y(42f)), size = Size(x(60f), y(60f)), style = Stroke(width = r(6f), cap = StrokeCap.Round))
        drawRoundRect(Color(0xFFF97316), topLeft = Offset(x(178f), y(68f)), size = Size(x(12f), y(22f)), cornerRadius = CornerRadius(r(5f)))
        drawRoundRect(Color(0xFFF97316), topLeft = Offset(x(238f), y(68f)), size = Size(x(12f), y(22f)), cornerRadius = CornerRadius(r(5f)))
        drawRoundRect(Color(0xFFEA580C), topLeft = Offset(x(180f), y(110f)), size = Size(x(68f), y(86f)), cornerRadius = CornerRadius(r(18f)))
        drawRoundRect(Color(0xFF111827), topLeft = Offset(x(188f), y(148f)), size = Size(x(52f), y(40f)), cornerRadius = CornerRadius(r(7f)))
        drawRoundRect(Color(0xFF4ADE80), topLeft = Offset(x(194f), y(154f)), size = Size(x(40f), y(28f)), cornerRadius = CornerRadius(r(3f)))
        drawLine(Color(0xFFC68642), Offset(x(246f), y(130f)), Offset(x(276f), y(104f)), strokeWidth = r(11f), cap = StrokeCap.Round)
        drawRoundRect(Color(0xFF334155), topLeft = Offset(x(132f), y(196f)), size = Size(x(56f), y(10f)), cornerRadius = CornerRadius(r(5f)))
    }
}

@Composable
fun AvatarPairCard(
    message: String,
    onClose: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(if (compact) 10.dp else 14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AvatarPairIllustration(
                modifier = Modifier.fillMaxWidth().height(if (compact) 110.dp else 170.dp)
            )
            Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
                Text(
                    text = message,
                    modifier = Modifier.padding(10.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (onClose != null) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = onClose) { Text("Avatar band karo") }
                }
            }
        }
    }
}

/** Samay wale sandesh: aate hi welcome, 45 chai, 1 ghanta rukna nahi, 2 ghante mood. */
fun avatarPairMessage(minutes: Long, lang: String, name: String): String {
    val who = name.ifBlank { "boss" }
    val interesting = when (lang) {
        "hindi" -> listOf(
            "रुकना नहीं है, $who — आपको बहुत आगे जाना है!",
            "आज का एक छोटा कदम, कल का बड़ा परिणाम। लगे रहो $who!",
            "गलती मतलब जानकारी मिली — उससे सीखो, डरो मत $who।",
            "ध्यान एक चीज़ पर, फ़ोन किनारे। तुम कर सकते हो $who!",
            "महान लोग भी रोज़ थोड़ा-थोड़ा करके बने थे। आज तुम्हारी बारी है $who।"
        )
        "english" -> listOf(
            "RUKNA NHI H, $who — AAPKO BHOT AAGE JANA H! (Do not stop, you have far to go.)",
            "One small step today, a big result tomorrow. Keep going $who!",
            "A mistake is data — learn from it, do not fear it $who.",
            "Focus on one thing, phone aside. You can do it $who!",
            "Legends were built a little every day. Today is your turn $who."
        )
        else -> listOf(
            "RUKNA NHI H, $who — AAPKO BHOT AAGE JANA H!",
            "Ek chhota kadam aaj, kal bada result. Lage raho $who!",
            "Galti matlab data mila — usse seekho, daro mat $who.",
            "Focus ek cheez par, phone side me. Tum kar sakte ho $who!",
            "Legend bhi roz thoda-thoda karke bane the. Aaj tumhari baari hai $who."
        )
    }
    return when {
        minutes >= 120 -> when (lang) {
            "hindi" -> "🔥 2 घंटे, $who! आज मूड में हो boss, आग लगा दोगे — ऐसे ही काम करते रहो, development ज़रूरी होगी!"
            "english" -> "🔥 2 hours, $who! Aaj mood me ho boss, aag laga doge — aise hi kaam karte raho, development zaroori hogi!"
            else -> "🔥 2 ghante, $who! Aaj mood me ho boss, aag laga doge — aise hi kaam karte raho, development zaroori hogi!"
        }
        minutes >= 60 -> when (lang) {
            "hindi" -> "💪 1 घंटा हो गया, $who — रुकना नहीं है, आपको बहुत आगे जाना है!"
            "english" -> "💪 1 hour done, $who — RUKNA NHI H, AAPKO BHOT AAGE JANA H!"
            else -> "💪 1 ghanta ho gaya, $who — RUKNA NHI H, AAPKO BHOT AAGE JANA H!"
        }
        minutes >= 45 -> when (lang) {
            "hindi" -> "☕ $who, 45 मिनट हो गए — चाय पी लो, फिर लग जाओ।"
            "english" -> "☕ $who, 45 minutes done — chai pi lo, then back to it."
            else -> "☕ $who, 45 minute ho gaye — chai pi lo, phir lag jao."
        }
        minutes >= 10 -> interesting[((minutes / 10) % interesting.size).toInt()]
        else -> when (lang) {
            "hindi" -> "आइए $who! और काम कर रहे हो — थकना मत, आपको बहुत आगे जाना है। 💪"
            "english" -> "Welcome, $who! Keep working — do not tire, you have far to go. 💪"
            else -> "Aaiye $who! Aur kaam kar rahe ho — thakna mat, aapko bahut aage jana hai. 💪"
        }
    }
}
