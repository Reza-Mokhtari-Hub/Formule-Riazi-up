package com.r.m.f.r.core.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.theme.GradeBandPalettes
import com.r.m.f.r.core.theme.LocalIsDarkTheme
import com.r.m.f.r.feature.home.SectionCategory
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Original geometric Canvas header art tailored to each section category
 * and grade band (dark/light aware, zero external bitmaps or emojis).
 */
@Composable
fun SectionHeaderArt(
    category: SectionCategory,
    modifier: Modifier = Modifier,
    minGrade: Int = 5
) {
    val isDark = LocalIsDarkTheme.current
    val palette = when {
        minGrade <= 3 -> GradeBandPalettes.EarlyPrimary
        minGrade <= 6 -> GradeBandPalettes.UpperPrimary
        else -> GradeBandPalettes.LowerSecondary
    }
    val bgStart = palette.container(isDark)
    val bgEnd = bgStart.copy(alpha = if (isDark) 0.55f else 0.35f)
    val strokeColor = palette.accent(isDark).copy(alpha = 0.35f)
    val dotColor = palette.accent(isDark).copy(alpha = 0.22f)

    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(92.dp)
            .semantics { contentDescription = "تصویر تزئینی بخش ${category.labelFa}" }
    ) {
        drawRoundRect(
            brush = Brush.horizontalGradient(listOf(bgStart, bgEnd)),
            size = size,
            cornerRadius = CornerRadius(24.dp.toPx(), 24.dp.toPx())
        )
        val w = size.width
        val h = size.height

        when (category) {
            SectionCategory.NUMBERS_OPERATIONS -> {
                // Subtle counting dots & concentric rings
                for (i in 0..4) {
                    val cx = w * (0.14f + i * 0.16f)
                    val cy = h * if (i % 2 == 0) 0.35f else 0.65f
                    drawCircle(color = dotColor, radius = (10f + i * 2.5f).dp.toPx(), center = Offset(cx, cy))
                }
                drawCircle(
                    color = strokeColor,
                    radius = h * 0.38f,
                    center = Offset(w * 0.85f, h * 0.5f),
                    style = Stroke(width = 2.5.dp.toPx())
                )
            }
            SectionCategory.ALGEBRA_PATTERNS -> {
                // Smooth sine wave curve representing equations & sequences
                val path = Path().apply {
                    moveTo(0f, h * 0.55f)
                    var x = 0f
                    while (x <= w) {
                        val y = h * 0.52f + sin(x / w * 4f * PI).toFloat() * h * 0.24f
                        lineTo(x, y)
                        x += 12f
                    }
                }
                drawPath(path, color = strokeColor, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))
                for (i in 0..3) {
                    val x = w * (0.15f + i * 0.22f)
                    val y = h * 0.52f + sin(x / w * 4f * PI).toFloat() * h * 0.24f
                    drawCircle(color = dotColor, radius = 6.dp.toPx(), center = Offset(x, y))
                }
            }
            SectionCategory.GEOMETRY_MEASUREMENT -> {
                // Triangle + rotated square + compass arc
                val tri = Path().apply {
                    moveTo(w * 0.16f, h * 0.78f)
                    lineTo(w * 0.28f, h * 0.22f)
                    lineTo(w * 0.40f, h * 0.78f)
                    close()
                }
                drawPath(tri, color = strokeColor, style = Stroke(width = 2.5.dp.toPx()))
                drawRect(
                    color = dotColor,
                    topLeft = Offset(w * 0.58f, h * 0.26f),
                    size = Size(h * 0.46f, h * 0.46f),
                    style = Stroke(width = 2.5.dp.toPx())
                )
                drawCircle(color = dotColor, radius = h * 0.28f, center = Offset(w * 0.86f, h * 0.52f))
            }
            SectionCategory.STATISTICS_PROBABILITY -> {
                // Clean bar chart motif
                val heights = listOf(0.32f, 0.58f, 0.44f, 0.74f, 0.52f)
                heights.forEachIndexed { idx, frac ->
                    val bw = 18.dp.toPx()
                    val bx = w * 0.16f + idx * (bw + 16.dp.toPx())
                    val bh = h * frac
                    drawRoundRect(
                        color = if (idx == 3) strokeColor else dotColor,
                        topLeft = Offset(bx, h * 0.88f - bh),
                        size = Size(bw, bh),
                        cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
                    )
                }
                drawArc(
                    color = strokeColor,
                    startAngle = -90f,
                    sweepAngle = 210f,
                    useCenter = true,
                    topLeft = Offset(w * 0.72f, h * 0.18f),
                    size = Size(h * 0.64f, h * 0.64f)
                )
            }
            SectionCategory.TOOLS -> {
                // Ruler ticks & grid motif
                for (i in 0..9) {
                    val x = w * (0.08f + i * 0.09f)
                    val tickH = if (i % 3 == 0) h * 0.42f else h * 0.22f
                    drawLine(
                        color = strokeColor,
                        start = Offset(x, h * 0.85f),
                        end = Offset(x, h * 0.85f - tickH),
                        strokeWidth = 2.5.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }
            }
            SectionCategory.GAMES -> {
                // Playful 5-point star bursts
                listOf(Offset(w * 0.20f, h * 0.42f), Offset(w * 0.78f, h * 0.55f)).forEachIndexed { idx, c ->
                    val rOuter = (if (idx == 0) 20f else 26f).dp.toPx()
                    val rInner = rOuter * 0.46f
                    val star = Path().apply {
                        for (i in 0 until 10) {
                            val angle = -PI / 2 + i * PI / 5
                            val r = if (i % 2 == 0) rOuter else rInner
                            val px = c.x + (cos(angle) * r).toFloat()
                            val py = c.y + (sin(angle) * r).toFloat()
                            if (i == 0) moveTo(px, py) else lineTo(px, py)
                        }
                        close()
                    }
                    drawPath(star, color = if (idx == 0) dotColor else strokeColor)
                }
                drawCircle(color = Color.Transparent, radius = 1f)
            }
        }
    }
}
