package com.example.ui.components

import com.example.ui.tr

import android.content.Context
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import kotlin.math.cos
import kotlin.math.sin

/**
 * Engineer journey painting — bilkul original drawing, code se bani hui.
 * School -> College -> Pehli Job -> Apna Business -> Growth.
 * Kisi tasveer, cartoon ya brand ki copy nahi. Halki movement hi hai:
 * raaste ki bindiyaan chalti hain, suraj ki kirnein dheere ghoomti hain.
 * Reduced motion par sab sthir.
 */
@Composable
fun EngineerJourneyCard(modifier: Modifier = Modifier) {
    val reducedMotion = rememberReducedMotion()
    val transition = rememberInfiniteTransition(label = "journey")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = if (reducedMotion) 0f else 36f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "journeyPhase"
    )
    val bob by transition.animateFloat(
        initialValue = 0f,
        targetValue = if (reducedMotion) 0f else 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "journeyBob"
    )

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                tr("School se Growth tak — engineer ka safar"),
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp
            )
            Text(
                tr("Har station ek kadam hai. Aaj jahan ho, wahi se shuru karo."),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .padding(top = 8.dp)
                    .semantics {
                        contentDescription =
                            tr("Original drawing: school, college, pehli job, apna business aur growth ka safar")
                    }
            ) {
                val w = size.width
                val h = size.height
                // Aasmaan
                drawRect(
                    brush = Brush.verticalGradient(
                        listOf(Color(0xFFDCEFE6), Color(0xFFF7EBD2))
                    ),
                    size = Size(w, h)
                )
                // Suraj aur ghoomti kirnein
                val sun = Offset(w * 0.88f, h * 0.22f)
                for (i in 0 until 8) {
                    val a = (i * 45f + phase * 2f) * Math.PI / 180.0
                    drawLine(
                        color = Color(0xFFE9C46A),
                        start = Offset(sun.x + cos(a).toFloat() * 20f, sun.y + sin(a).toFloat() * 20f),
                        end = Offset(sun.x + cos(a).toFloat() * 30f, sun.y + sin(a).toFloat() * 30f),
                        strokeWidth = 4f
                    )
                }
                drawCircle(Color(0xFFF4B942), radius = 17f, center = sun)
                // Pahadiyaan
                val hills = Path().apply {
                    moveTo(0f, h * 0.78f)
                    quadraticBezierTo(w * 0.22f, h * 0.52f, w * 0.45f, h * 0.76f)
                    quadraticBezierTo(w * 0.68f, h * 0.55f, w, h * 0.78f)
                    lineTo(w, h); lineTo(0f, h); close()
                }
                drawPath(hills, Color(0xFFB7CBA8))
                // Safar ka raasta — chalti bindiyaan
                val road = Path().apply {
                    moveTo(w * 0.06f, h * 0.86f)
                    quadraticBezierTo(w * 0.30f, h * 0.62f, w * 0.52f, h * 0.82f)
                    quadraticBezierTo(w * 0.74f, h * 0.60f, w * 0.95f, h * 0.78f)
                }
                drawPath(
                    road,
                    color = Color(0xFF8A5A12),
                    style = Stroke(
                        width = 5f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(14f, 12f), phase)
                    )
                )
                val lift = bob * 4f
                // 1) School — chhota ghar, jhanda
                val sx = w * 0.10f; val sy = h * 0.86f
                drawRect(Color(0xFFFFF3DF), Offset(sx - 26f, sy - 42f), Size(52f, 42f))
                drawPath(Path().apply {
                    moveTo(sx - 32f, sy - 42f); lineTo(sx, sy - 66f); lineTo(sx + 32f, sy - 42f); close()
                }, Color(0xFFB85C38))
                drawRect(Color(0xFF315C5B), Offset(sx - 8f, sy - 26f), Size(16f, 26f))
                drawLine(Color(0xFF5B4A3A), Offset(sx, sy - 66f), Offset(sx, sy - 84f - lift), 3f)
                drawPath(Path().apply {
                    moveTo(sx, sy - 84f - lift); lineTo(sx + 18f, sy - 78f - lift); lineTo(sx, sy - 72f - lift); close()
                }, Color(0xFF2F6B4F))
                // 2) College — unchi imarat, ghadi
                val cx = w * 0.32f; val cy = h * 0.80f
                drawRect(Color(0xFFEFE3C8), Offset(cx - 24f, cy - 74f), Size(48f, 74f))
                drawRect(Color(0xFF315C5B), Offset(cx - 28f, cy - 82f), Size(56f, 10f))
                drawCircle(Color.White, 11f, Offset(cx, cy - 58f))
                drawLine(Color(0xFF29251F), Offset(cx, cy - 58f), Offset(cx, cy - 66f), 3f)
                drawLine(Color(0xFF29251F), Offset(cx, cy - 58f), Offset(cx + 6f, cy - 55f), 3f)
                for (r in 0..1) for (c in 0..2) {
                    drawRect(Color(0xFF9FC5B5), Offset(cx - 17f + c * 14f, cy - 38f + r * 18f), Size(9f, 12f))
                }
                // 3) Pehli Job — office aur briefcase
                val jx = w * 0.54f; val jy = h * 0.84f
                drawRect(Color(0xFFDCEBE2), Offset(jx - 22f, jy - 86f), Size(44f, 86f))
                for (r in 0..3) for (c in 0..2) {
                    drawRect(Color(0xFF315C5B), Offset(jx - 15f + c * 13f, jy - 76f + r * 18f), Size(8f, 11f))
                }
                drawRoundRect(
                    Color(0xFF8A5A12), Offset(jx + 16f, jy - 30f - lift),
                    Size(34f, 24f), CornerRadius(5f, 5f)
                )
                drawLine(Color(0xFF5B4A3A), Offset(jx + 26f, jy - 30f - lift), Offset(jx + 26f, jy - 38f - lift), 4f)
                drawLine(Color(0xFF5B4A3A), Offset(jx + 40f, jy - 30f - lift), Offset(jx + 40f, jy - 38f - lift), 4f)
                // 4) Apna Business — dukaan, board
                val bx = w * 0.74f; val by = h * 0.82f
                drawRect(Color(0xFFFFF3DF), Offset(bx - 28f, by - 46f), Size(56f, 46f))
                for (i in 0..3) {
                    drawRect(
                        if (i % 2 == 0) Color(0xFFB85C38) else Color(0xFFFFF3DF),
                        Offset(bx - 30f + i * 15f, by - 58f), Size(15f, 13f)
                    )
                }
                drawRect(Color(0xFF315C5B), Offset(bx - 18f, by - 34f), Size(36f, 20f))
                drawCircle(Color(0xFFF4B942), 6f, Offset(bx + 22f, by - 66f - lift))
                // 5) Growth — upar jata teer aur paudha
                val gx = w * 0.92f; val gy = h * 0.80f
                val bars = listOf(18f, 30f, 44f)
                bars.forEachIndexed { i, bh ->
                    drawRect(Color(0xFF2F6B4F), Offset(gx - 30f + i * 16f, gy - bh), Size(11f, bh))
                }
                drawLine(Color(0xFFB85C38), Offset(gx - 34f, gy - 26f), Offset(gx + 14f, gy - 62f - lift), 5f)
                drawPath(Path().apply {
                    moveTo(gx + 14f, gy - 62f - lift); lineTo(gx + 2f, gy - 60f - lift)
                    lineTo(gx + 12f, gy - 50f - lift); close()
                }, Color(0xFFB85C38))
            }
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                listOf("🏫 School", "🎓 College", "💼 Job", "🏪 Business", "📈 Growth").forEach {
                    Text(tr(it), fontSize = 11.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}

/** Aaj ka lakshya — roz ek chhota asal kaam, tareekh se tay, sabke liye ek jaisa. */
object DailyChallenge {
    val tasks: List<String> = listOf(
        "Ek DSA problem bina hint ke hal karo, phir apne shabdo me samjhao.",
        "Apne project ka ek chhota hissa aaj chalakar dikhao — screenshot lo.",
        "SQL ki ek query likho jo do table jode, result jaancho.",
        "Ek Legend card padho aur uski seekh apni copy me likho.",
        "GATE ke 5 sawal samay lagakar karo, galti ki wajah likho.",
        "GitHub par aaj ka kaam commit karo, saaf sandesh ke saath.",
        "Ek AI agent ke baare me padho — wo kis kaam me sabse achha hai?",
        "Apne resume ki ek line sudharo: kaam, upkaran, parinaam.",
        "Python me ek chhota function likho aur teen test chalao.",
        "News me ek technology khabar padho, srot par jaakar pakka karo.",
        "Field Lab ka ek problem chuno, uske dataset aur upkaran likho.",
        "Ek dost ko aaj seekhi cheez 2 minute me samjhao.",
        "Interview ke ek sawal ka jawab bolkar abhyaas karo.",
        "Apne kal ke lakshya ko ek line me likho aur samay tay karo."
    )

    fun forDay(dayOfYear: Int): String =
        tasks[((dayOfYear % tasks.size) + tasks.size) % tasks.size]
}

/**
 * Aaj ka lakshya card: roz ka kaam, ho jaye to nishan, asal streak
 * (phone me hi rehta hai, koi nakli ank nahi).
 */
@Composable
fun DailyChallengeCard(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val prefs = remember {
        context.getSharedPreferences("dataforge_daily", Context.MODE_PRIVATE)
    }
    val todayCal = remember { Calendar.getInstance() }
    val dateFmt = remember { SimpleDateFormat("yyyy-MM-dd", Locale.US) }
    val todayKey = remember { dateFmt.format(todayCal.time) }
    val yesterdayKey = remember {
        dateFmt.format((todayCal.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, -1) }.time)
    }
    var doneDate by remember { mutableStateOf(prefs.getString("done_date", null)) }
    var streak by remember { mutableStateOf(prefs.getInt("streak", 0)) }
    val doneToday = doneDate == todayKey

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(tr("🎯 Aaj ka lakshya"), fontWeight = FontWeight.Bold, fontSize = 15.sp)
            Text(
                tr(DailyChallenge.forDay(todayCal.get(Calendar.DAY_OF_YEAR))),
                fontSize = 13.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
            Row(
                modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    tr(if (streak > 0) "🔥 $streak din ki lagan" else "Aaj se lagan shuru karo"),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Button(
                    enabled = !doneToday,
                    onClick = {
                        val newStreak = if (doneDate == yesterdayKey) streak + 1 else 1
                        prefs.edit()
                            .putString("done_date", todayKey)
                            .putInt("streak", newStreak)
                            .apply()
                        doneDate = todayKey
                        streak = newStreak
                    }
                ) {
                    Text(tr(if (doneToday) "Ho gaya ✓" else "Ho gaya, nishan lagao"))
                }
            }
        }
    }
}
