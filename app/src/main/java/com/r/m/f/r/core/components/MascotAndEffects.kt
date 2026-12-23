package com.r.m.f.r.core.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.feedback.ReducedMotionUtil
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin


/**
 * Original geometric blossom-star companion ("گل‌گوهر"). Does not resemble any existing character.
 */
@Composable
fun FormulaMascot(
    mood: MascotMood,
    modifier: Modifier = Modifier,
    size: Dp = 64.dp
) {
    val context = LocalContext.current
    val reducedMotion = remember(context) { ReducedMotionUtil.isReducedMotionEnabled(context) }
    val bodyColor = MaterialTheme.colorScheme.primary
    val accentColor = MaterialTheme.colorScheme.tertiary
    val cheekColor = MaterialTheme.colorScheme.secondaryContainer
    val eyeColor = MaterialTheme.colorScheme.onPrimary

    val bobOffset = if (reducedMotion) {
        0f
    } else {
        val transition = rememberInfiniteTransition(label = "mascot_bob")
        val y by transition.animateFloat(
            initialValue = -2f,
            targetValue = 2f,
            animationSpec = infiniteRepeatable(
                animation = tween(if (mood == MascotMood.CELEBRATE) 420 else 1300, easing = FastOutSlowInEasing),
                repeatMode = RepeatMode.Reverse
            ),
            label = "bob_y"
        )
        y
    }

    Box(
        modifier = modifier
            .size(size)
            .offset { IntOffset(0, bobOffset.roundToInt()) }
            .semantics { contentDescription = mood.descriptionFa }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val cx = this.size.width / 2f
            val cy = this.size.height / 2f
            val r = minOf(this.size.width, this.size.height) * 0.42f

            // Original 6-petal rounded diamond halo
            val petalPath = Path()
            val petals = 6
            for (i in 0 until petals) {
                val angle = (i * 360.0 / petals - 90.0) * PI / 180.0
                val px = cx + (r * 0.88f) * cos(angle).toFloat()
                val py = cy + (r * 0.88f) * sin(angle).toFloat()
                drawCircle(color = bodyColor.copy(alpha = 0.25f), radius = r * 0.44f, center = Offset(px, py))
            }
            if (mood == MascotMood.CELEBRATE) {
                // Little geometric spark dots above mascot
                drawCircle(color = accentColor, radius = r * 0.11f, center = Offset(cx - r * 0.8f, cy - r * 0.9f))
                drawCircle(color = accentColor, radius = r * 0.1f, center = Offset(cx + r * 0.8f, cy - r * 0.9f))
            }

            // Rounded inner gem face
            drawCircle(color = bodyColor, radius = r * 0.88f, center = Offset(cx, cy))
            // Soft rosy cheeks
            drawCircle(color = cheekColor.copy(alpha = 0.85f), radius = r * 0.16f, center = Offset(cx - r * 0.42f, cy + r * 0.16f))
            drawCircle(color = cheekColor.copy(alpha = 0.85f), radius = r * 0.16f, center = Offset(cx + r * 0.42f, cy + r * 0.16f))

            // Eyes
            val eyeY = if (mood == MascotMood.THINKING) cy - r * 0.14f else cy - r * 0.08f
            drawCircle(color = eyeColor, radius = r * 0.11f, center = Offset(cx - r * 0.28f, eyeY))
            drawCircle(color = eyeColor, radius = r * 0.11f, center = Offset(cx + r * 0.28f, eyeY))

            // Mouth / expression
            when (mood) {
                MascotMood.HAPPY -> {
                    petalPath.moveTo(cx - r * 0.26f, cy + r * 0.2f)
                    petalPath.quadraticTo(cx, cy + r * 0.44f, cx + r * 0.26f, cy + r * 0.2f)
                    drawPath(petalPath, color = eyeColor, style = Stroke(width = r * 0.11f, cap = StrokeCap.Round))
                }
                MascotMood.THINKING -> {
                    drawLine(
                        color = eyeColor,
                        start = Offset(cx - r * 0.18f, cy + r * 0.26f),
                        end = Offset(cx + r * 0.18f, cy + r * 0.22f),
                        strokeWidth = r * 0.1f,
                        cap = StrokeCap.Round
                    )
                    // Small thinking bubble dot
                    drawCircle(color = accentColor, radius = r * 0.1f, center = Offset(cx + r * 0.86f, cy - r * 0.62f))
                }
                MascotMood.CELEBRATE -> {
                    petalPath.moveTo(cx - r * 0.32f, cy + r * 0.14f)
                    petalPath.quadraticTo(cx, cy + r * 0.52f, cx + r * 0.32f, cy + r * 0.14f)
                    drawPath(petalPath, color = eyeColor, style = Stroke(width = r * 0.12f, cap = StrokeCap.Round))
                }
            }
        }
    }
}

/**
 * Lightweight Canvas confetti burst honoring system reduced-motion setting.
 */
@Composable
fun ConfettiCelebrationOverlay(
    trigger: Int,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val reducedMotion = remember(context) { ReducedMotionUtil.isReducedMotionEnabled(context) }
    if (reducedMotion || trigger <= 0) return

    val progress = remember { Animatable(0f) }
    val colors = listOf(
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.secondary,
        MaterialTheme.colorScheme.tertiary,
        Color(0xFFFFB74D),
        Color(0xFF4DB6AC)
    )
    LaunchedEffect(trigger) {
        progress.snapTo(0f)
        progress.animateTo(1f, animationSpec = tween(1400, easing = LinearEasing))
    }
    if (progress.value <= 0f || progress.value >= 1f) return

    Canvas(modifier = modifier.fillMaxSize()) {
        val count = 26
        val t = progress.value
        for (i in 0 until count) {
            val angle = (i * 137.5) * PI / 180.0
            val speed = 0.28f + (i % 5) * 0.1f
            val x = size.width * 0.5f + cos(angle).toFloat() * size.width * speed * t
            val y = size.height * 0.18f + sin(angle).toFloat() * size.height * speed * t + (t * t * size.height * 0.65f)
            val alpha = (1f - t).coerceIn(0f, 1f)
            drawCircle(
                color = colors[i % colors.size].copy(alpha = alpha),
                radius = 5f + (i % 3) * 3f,
                center = Offset(x, y)
            )
        }
    }
}

/**
 * Gentle horizontal shake for wrong-answer feedback (respects reduced motion).
 */
@Composable
fun rememberShakeOffset(trigger: Int): Int {
    val context = LocalContext.current
    val reducedMotion = remember(context) { ReducedMotionUtil.isReducedMotionEnabled(context) }
    val offset = remember { Animatable(0f) }
    LaunchedEffect(trigger) {
        if (!reducedMotion && trigger > 0) {
            val steps = listOf(-12f, 12f, -8f, 8f, -4f, 4f, 0f)
            for (s in steps) {
                offset.animateTo(s, animationSpec = tween(38))
            }
        }
    }
    return offset.value.roundToInt()
}

/**
 * Smoothly animated XP counter respecting user digit style.
 */
@Composable
fun AnimatedXpText(
    xp: Int,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
    color: Color = MaterialTheme.colorScheme.primary
) {
    val context = LocalContext.current
    val reducedMotion = remember(context) { ReducedMotionUtil.isReducedMotionEnabled(context) }
    val numberStyle = LocalNumberStyle.current
    val displayed = if (reducedMotion) {
        xp
    } else {
        val anim by animateIntAsState(
            targetValue = xp,
            animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing),
            label = "xp_counter"
        )
        anim
    }
    Text(
        text = NumberFormatter.formatDigits("$displayed امتیاز", numberStyle),
        style = style,
        color = color,
        modifier = modifier
    )
}
