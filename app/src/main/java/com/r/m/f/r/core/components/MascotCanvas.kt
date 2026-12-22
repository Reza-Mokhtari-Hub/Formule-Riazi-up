package com.r.m.f.r.core.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class MascotMood(val descriptionFa: String) {
    HAPPY("دوست ریاضی خوشحال"),
    THINKING("دوست ریاضی در حال فکر کردن"),
    CELEBRATE("دوست ریاضی در حال تشویق")
}

/**
 * Original minimal geometric pink star-buddy mascot drawn purely with Compose Canvas.
 */
@Composable
fun MathMascotCanvas(
    mood: MascotMood = MascotMood.HAPPY,
    size: Dp = 88.dp,
    modifier: Modifier = Modifier
) {
    val bodyColor = MaterialTheme.colorScheme.primary
    val bellyColor = MaterialTheme.colorScheme.primaryContainer
    val accentColor = MaterialTheme.colorScheme.secondary
    val eyeColor = Color(0xFF2B1320)
    val cheekColor = Color(0xFFFF8CB8).copy(alpha = 0.65f)
    val white = Color.White

    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = mood.descriptionFa }
    ) {
        val w = this.size.width
        val h = this.size.height
        val cx = w / 2f

        // Celebrate sparkles
        if (mood == MascotMood.CELEBRATE) {
            drawCircle(accentColor, radius = w * 0.055f, center = Offset(w * 0.14f, h * 0.18f))
            drawCircle(accentColor, radius = w * 0.045f, center = Offset(w * 0.86f, h * 0.16f))
            drawCircle(bodyColor.copy(alpha = 0.6f), radius = w * 0.035f, center = Offset(w * 0.82f, h * 0.34f))
        }

        // Little graduation antenna / leaf tuft
        val tuftPath = Path().apply {
            moveTo(cx, h * 0.22f)
            quadraticTo(cx - w * 0.08f, h * 0.06f, cx - w * 0.14f, h * 0.12f)
            quadraticTo(cx - w * 0.06f, h * 0.18f, cx, h * 0.22f)
            close()
        }
        drawPath(tuftPath, color = accentColor)
        val tuftRight = Path().apply {
            moveTo(cx, h * 0.22f)
            quadraticTo(cx + w * 0.10f, h * 0.04f, cx + w * 0.16f, h * 0.11f)
            quadraticTo(cx + w * 0.07f, h * 0.17f, cx, h * 0.22f)
            close()
        }
        drawPath(tuftRight, color = accentColor.copy(alpha = 0.85f))

        // Rounded owl-like pebble body
        drawRoundRect(
            color = bodyColor,
            topLeft = Offset(w * 0.16f, h * 0.20f),
            size = Size(w * 0.68f, h * 0.68f),
            cornerRadius = CornerRadius(w * 0.32f, w * 0.32f)
        )

        // Belly patch
        drawRoundRect(
            color = bellyColor,
            topLeft = Offset(w * 0.26f, h * 0.44f),
            size = Size(w * 0.48f, h * 0.38f),
            cornerRadius = CornerRadius(w * 0.22f, w * 0.22f)
        )

        // Small arms / wings
        val wingOffsetY = if (mood == MascotMood.CELEBRATE) h * 0.34f else h * 0.48f
        drawOval(
            color = bodyColor,
            topLeft = Offset(w * 0.06f, wingOffsetY),
            size = Size(w * 0.16f, h * 0.24f)
        )
        drawOval(
            color = bodyColor,
            topLeft = Offset(w * 0.78f, wingOffsetY),
            size = Size(w * 0.16f, h * 0.24f)
        )

        // Little feet
        drawRoundRect(
            color = accentColor,
            topLeft = Offset(w * 0.30f, h * 0.84f),
            size = Size(w * 0.14f, h * 0.08f),
            cornerRadius = CornerRadius(w * 0.05f, w * 0.05f)
        )
        drawRoundRect(
            color = accentColor,
            topLeft = Offset(w * 0.56f, h * 0.84f),
            size = Size(w * 0.14f, h * 0.08f),
            cornerRadius = CornerRadius(w * 0.05f, w * 0.05f)
        )

        // Eyes
        val leftEye = Offset(w * 0.38f, h * 0.42f)
        val rightEye = Offset(w * 0.62f, h * 0.42f)
        drawCircle(white, radius = w * 0.085f, center = leftEye)
        drawCircle(white, radius = w * 0.085f, center = rightEye)
        val pupilShiftX = if (mood == MascotMood.THINKING) w * 0.02f else 0f
        val pupilShiftY = if (mood == MascotMood.THINKING) -h * 0.02f else 0f
        drawCircle(eyeColor, radius = w * 0.048f, center = Offset(leftEye.x + pupilShiftX, leftEye.y + pupilShiftY))
        drawCircle(eyeColor, radius = w * 0.048f, center = Offset(rightEye.x + pupilShiftX, rightEye.y + pupilShiftY))
        drawCircle(white, radius = w * 0.018f, center = Offset(leftEye.x + pupilShiftX - w * 0.015f, leftEye.y + pupilShiftY - h * 0.015f))
        drawCircle(white, radius = w * 0.018f, center = Offset(rightEye.x + pupilShiftX - w * 0.015f, rightEye.y + pupilShiftY - h * 0.015f))

        // Rosy cheeks
        drawOval(cheekColor, topLeft = Offset(w * 0.24f, h * 0.50f), size = Size(w * 0.11f, h * 0.06f))
        drawOval(cheekColor, topLeft = Offset(w * 0.65f, h * 0.50f), size = Size(w * 0.11f, h * 0.06f))

        // Mouth based on mood
        val mouthPath = Path().apply {
            when (mood) {
                MascotMood.HAPPY -> {
                    moveTo(w * 0.43f, h * 0.56f)
                    quadraticTo(cx, h * 0.64f, w * 0.57f, h * 0.56f)
                }
                MascotMood.CELEBRATE -> {
                    moveTo(w * 0.41f, h * 0.54f)
                    quadraticTo(cx, h * 0.68f, w * 0.59f, h * 0.54f)
                }
                MascotMood.THINKING -> {
                    moveTo(w * 0.44f, h * 0.58f)
                    quadraticTo(cx, h * 0.55f, w * 0.56f, h * 0.58f)
                }
            }
        }
        drawPath(
            path = mouthPath,
            color = eyeColor,
            style = Stroke(width = w * 0.032f, cap = StrokeCap.Round)
        )

        // Subtle math "+" badge on belly
        val plusColor = bodyColor.copy(alpha = 0.85f)
        val plusStroke = w * 0.028f
        drawLine(
            color = plusColor,
            start = Offset(cx - w * 0.06f, h * 0.72f),
            end = Offset(cx + w * 0.06f, h * 0.72f),
            strokeWidth = plusStroke,
            cap = StrokeCap.Round
        )
        drawLine(
            color = plusColor,
            start = Offset(cx, h * 0.66f),
            end = Offset(cx, h * 0.78f),
            strokeWidth = plusStroke,
            cap = StrokeCap.Round
        )
    }
}

/**
 * Clean circular progress ring driven by a real 0f..1f fraction.
 */
@Composable
fun CircularProgressRing(
    progress: Float,
    size: Dp = 36.dp,
    strokeWidth: Dp = 4.dp,
    trackColor: Color = MaterialTheme.colorScheme.surfaceVariant,
    indicatorColor: Color = MaterialTheme.colorScheme.primary,
    modifier: Modifier = Modifier
) {
    val clamped = progress.coerceIn(0f, 1f)
    Canvas(modifier = modifier.size(size)) {
        val strokePx = strokeWidth.toPx()
        val inset = strokePx / 2f
        val arcSize = Size(this.size.width - strokePx, this.size.height - strokePx)
        drawArc(
            color = trackColor,
            startAngle = 0f,
            sweepAngle = 360f,
            useCenter = false,
            topLeft = Offset(inset, inset),
            size = arcSize,
            style = Stroke(width = strokePx, cap = StrokeCap.Round)
        )
        if (clamped > 0f) {
            drawArc(
                color = indicatorColor,
                startAngle = -90f,
                sweepAngle = clamped * 360f,
                useCenter = false,
                topLeft = Offset(inset, inset),
                size = arcSize,
                style = Stroke(width = strokePx, cap = StrokeCap.Round)
            )
        }
    }
}
