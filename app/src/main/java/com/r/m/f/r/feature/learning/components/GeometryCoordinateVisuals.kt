package com.r.m.f.r.feature.learning.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.tan

@Composable
private fun GeomVisualFrame(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.sm),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            if (title.isNotBlank()) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            content()
        }
    }
}

@Composable
fun ParallelTransversalDiagram(
    spec: VisualSpec.ParallelTransversalSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val outline = MaterialTheme.colorScheme.onSurface
    val acute = spec.acuteDegrees.coerceIn(25, 85)
    val obtuse = 180 - acute

    GeomVisualFrame(
        title = NumberFormatter.formatDigits(
            spec.label.ifBlank { "دو خط موازی و خط مورب ($acute° و $obtuse°)" },
            numberStyle
        ),
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(104.dp)
            ) {
                val y1 = size.height * 0.30f
                val y2 = size.height * 0.72f
                val xStart = 20.dp.toPx()
                val xEnd = size.width - 20.dp.toPx()

                // Two parallel lines
                drawLine(outline, Offset(xStart, y1), Offset(xEnd, y1), strokeWidth = 2.5.dp.toPx(), cap = StrokeCap.Round)
                drawLine(outline, Offset(xStart, y2), Offset(xEnd, y2), strokeWidth = 2.5.dp.toPx(), cap = StrokeCap.Round)

                // Small parallel arrows on left
                listOf(y1, y2).forEach { y ->
                    val ax = xStart + 14.dp.toPx()
                    drawLine(primary, Offset(ax - 5.dp.toPx(), y - 4.dp.toPx()), Offset(ax, y), 2.dp.toPx())
                    drawLine(primary, Offset(ax - 5.dp.toPx(), y + 4.dp.toPx()), Offset(ax, y), 2.dp.toPx())
                }

                // Transversal line passing through center
                val rad = acute * PI / 180.0
                val midX = size.width / 2f
                val midY = (y1 + y2) / 2f
                val dyHalf = size.height * 0.45f
                val dxHalf = (dyHalf / tan(rad)).toFloat().coerceAtMost(size.width * 0.38f)

                val pTop = Offset(midX + dxHalf, midY - dyHalf)
                val pBot = Offset(midX - dxHalf, midY + dyHalf)
                drawLine(primary, pBot, pTop, strokeWidth = 2.5.dp.toPx(), cap = StrokeCap.Round)

                // Intersections
                val t1 = (y1 - pBot.y) / (pTop.y - pBot.y)
                val i1 = Offset(pBot.x + t1 * (pTop.x - pBot.x), y1)
                val t2 = (y2 - pBot.y) / (pTop.y - pBot.y)
                val i2 = Offset(pBot.x + t2 * (pTop.x - pBot.x), y2)

                // Corresponding acute angle arcs (top-right at both intersections)
                val arcR = 16.dp.toPx()
                listOf(i1, i2).forEach { c ->
                    drawArc(
                        color = primary.copy(alpha = 0.25f),
                        startAngle = -acute.toFloat(),
                        sweepAngle = acute.toFloat(),
                        useCenter = true,
                        topLeft = Offset(c.x - arcR, c.y - arcR),
                        size = Size(arcR * 2, arcR * 2)
                    )
                    drawArc(
                        color = primary,
                        startAngle = -acute.toFloat(),
                        sweepAngle = acute.toFloat(),
                        useCenter = false,
                        topLeft = Offset(c.x - arcR, c.y - arcR),
                        size = Size(arcR * 2, arcR * 2),
                        style = Stroke(width = 2.dp.toPx())
                    )
                }

                // Obtuse angle arc at upper intersection (top-left)
                drawArc(
                    color = tertiary.copy(alpha = 0.22f),
                    startAngle = -180f,
                    sweepAngle = obtuse.toFloat(),
                    useCenter = true,
                    topLeft = Offset(i1.x - arcR, i1.y - arcR),
                    size = Size(arcR * 2, arcR * 2)
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = NumberFormatter.formatDigits("زاویه تند (متناظر): $acute°", numberStyle),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = LocalSemanticColors.current.primaryText
                )
                Text(
                    text = NumberFormatter.formatDigits("زاویه باز (مکمل): $obtuse°", numberStyle),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = tertiary
                )
            }
        }
    }
}

@Composable
fun TriangleDiagramView(
    spec: VisualSpec.TriangleDiagramSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val fill = primary.copy(alpha = 0.12f)
    val a = spec.angleA.coerceIn(15, 130)
    val b = spec.angleB.coerceIn(15, 130)
    val c = (180 - a - b).coerceIn(15, 140)

    GeomVisualFrame(
        title = NumberFormatter.formatDigits(
            spec.label.ifBlank { "مثلث با زاویه‌های $a°، $b° و $c°" },
            numberStyle
        ),
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(112.dp)
            ) {
                val baseY = size.height * 0.80f
                val leftX = size.width * 0.16f
                val rightX = if (spec.showExterior) size.width * 0.62f else size.width * 0.84f
                val baseLen = rightX - leftX

                // Compute apex from base angles a and c using law of sines (clamped inside canvas)
                val sinA = sin(a * PI / 180.0)
                val sinC = sin(c * PI / 180.0)
                val sinB = sin((a + c) * PI / 180.0).coerceAtLeast(0.25)
                val sideAB = baseLen * (sinC / sinB)
                val rawApexX = leftX + (sideAB * cos(a * PI / 180.0)).toFloat()
                val rawApexY = baseY - (sideAB * sinA).toFloat()

                val apexX = rawApexX.coerceIn(size.width * 0.14f, size.width * 0.82f)
                val apexY = rawApexY.coerceIn(14.dp.toPx(), baseY - 26.dp.toPx())

                val pA = Offset(leftX, baseY)
                val pB = Offset(apexX, apexY)
                val pC = Offset(rightX, baseY)

                val triPath = Path().apply {
                    moveTo(pA.x, pA.y)
                    lineTo(pB.x, pB.y)
                    lineTo(pC.x, pC.y)
                    close()
                }
                drawPath(triPath, color = fill)
                drawPath(
                    triPath,
                    color = primary,
                    style = Stroke(width = 2.5.dp.toPx(), join = StrokeJoin.Round)
                )

                val arcR = 14.dp.toPx()
                // Corner dots
                drawCircle(primary, 3.5.dp.toPx(), pA)
                drawCircle(secondary, 3.5.dp.toPx(), pB)
                drawCircle(tertiary, 3.5.dp.toPx(), pC)

                if (spec.showExterior) {
                    val extEnd = Offset(size.width * 0.90f, baseY)
                    drawLine(
                        color = tertiary,
                        start = pC,
                        end = extEnd,
                        strokeWidth = 2.5.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 6f), 0f)
                    )
                    drawArc(
                        color = tertiary.copy(alpha = 0.25f),
                        startAngle = -110f,
                        sweepAngle = 110f,
                        useCenter = true,
                        topLeft = Offset(pC.x - arcR, pC.y - arcR),
                        size = Size(arcR * 2, arcR * 2)
                    )
                    drawArc(
                        color = tertiary,
                        startAngle = -110f,
                        sweepAngle = 110f,
                        useCenter = false,
                        topLeft = Offset(pC.x - arcR, pC.y - arcR),
                        size = Size(arcR * 2, arcR * 2),
                        style = Stroke(width = 2.dp.toPx())
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = NumberFormatter.formatDigits("∠A = $a°", numberStyle),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = LocalSemanticColors.current.primaryText
                )
                Text(
                    text = NumberFormatter.formatDigits("∠B = $b°", numberStyle),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = secondary
                )
                Text(
                    text = NumberFormatter.formatDigits(
                        if (spec.showExterior) "∠C = $c° | خارجی = ${a + b}°" else "∠C = $c°",
                        numberStyle
                    ),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = tertiary
                )
            }
        }
    }
}

@Composable
fun RightTrianglePythagorasDiagram(
    spec: VisualSpec.RightTrianglePythagorasSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val secondary = MaterialTheme.colorScheme.secondary

    GeomVisualFrame(
        title = NumberFormatter.formatDigits(
            spec.label.ifBlank { "مثلث قائم‌الزاویه (رابطهٔ فیثاغورس)" },
            numberStyle
        ),
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(106.dp)
            ) {
                val ratio = (spec.legA.toFloat() / spec.legB.coerceAtLeast(1).toFloat()).coerceIn(0.45f, 1.4f)
                val maxH = size.height * 0.72f
                val maxW = size.width * 0.56f
                var triH = maxH
                var triW = triH / ratio
                if (triW > maxW) {
                    triW = maxW
                    triH = triW * ratio
                }
                val startX = (size.width - triW) / 2f
                val baseY = size.height * 0.84f
                val pCorner = Offset(startX, baseY)
                val pTop = Offset(startX, baseY - triH)
                val pRight = Offset(startX + triW, baseY)

                val triPath = Path().apply {
                    moveTo(pCorner.x, pCorner.y)
                    lineTo(pTop.x, pTop.y)
                    lineTo(pRight.x, pRight.y)
                    close()
                }
                drawPath(triPath, color = primary.copy(alpha = 0.12f))
                drawLine(secondary, pCorner, pTop, strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)
                drawLine(secondary, pCorner, pRight, strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)
                drawLine(tertiary, pTop, pRight, strokeWidth = 3.5.dp.toPx(), cap = StrokeCap.Round)

                val sq = 11.dp.toPx()
                drawRect(
                    color = primary,
                    topLeft = Offset(pCorner.x, pCorner.y - sq),
                    size = Size(sq, sq),
                    style = Stroke(width = 1.8.dp.toPx())
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Text(
                    text = NumberFormatter.formatDigits("ضلع a = ${spec.legA}", numberStyle),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = secondary
                )
                Text(
                    text = NumberFormatter.formatDigits("ضلع b = ${spec.legB}", numberStyle),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = secondary
                )
                Text(
                    text = NumberFormatter.formatDigits("وتر c = ${spec.hypLabel}", numberStyle),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = tertiary
                )
            }
        }
    }
}

@Composable
fun LinearGraphDiagram(
    spec: VisualSpec.LinearGraphSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val gridColor = MaterialTheme.colorScheme.outlineVariant
    val axisColor = MaterialTheme.colorScheme.onSurface
    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val range = 5
    val den = if (spec.slopeDen == 0) 1 else spec.slopeDen
    val m = spec.slopeNum.toFloat() / den.toFloat()
    val b = spec.intercept.toFloat()

    GeomVisualFrame(
        title = NumberFormatter.formatDigits(
            spec.label.ifBlank { "نمودار خط روی صفحهٔ مختصات" },
            numberStyle
        ),
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Canvas(modifier = Modifier.size(168.dp)) {
                    val pad = 12.dp.toPx()
                    val step = (size.width - pad * 2) / (range * 2f)
                    val cx = size.width / 2f
                    val cy = size.height / 2f

                    for (i in -range..range) {
                        val px = cx + i * step
                        val py = cy - i * step
                        drawLine(gridColor, Offset(px, pad), Offset(px, size.height - pad), strokeWidth = 1.dp.toPx())
                        drawLine(gridColor, Offset(pad, py), Offset(size.width - pad, py), strokeWidth = 1.dp.toPx())
                    }
                    // Axes
                    drawLine(axisColor, Offset(pad, cy), Offset(size.width - pad, cy), strokeWidth = 2.dp.toPx())
                    drawLine(axisColor, Offset(cx, pad), Offset(cx, size.height - pad), strokeWidth = 2.dp.toPx())

                    // Clipped line points inside [-range, range] x [-range, range]
                    val pts = mutableListOf<Offset>()
                    for (ix in -50..50) {
                        val x = ix / 10f
                        val y = m * x + b
                        if (x in -range.toFloat()..range.toFloat() && y in -range.toFloat()..range.toFloat()) {
                            pts.add(Offset(cx + x * step, cy - y * step))
                        }
                    }
                    if (pts.size >= 2) {
                        drawLine(
                            color = primary,
                            start = pts.first(),
                            end = pts.last(),
                            strokeWidth = 3.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                    }
                    spec.highlightPoints.forEach { (hx, hy) ->
                        if (hx in -range..range && hy in -range..range) {
                            drawCircle(tertiary, radius = 5.dp.toPx(), center = Offset(cx + hx * step, cy - hy * step))
                        }
                    }
                }
            }
        }
    }
}
