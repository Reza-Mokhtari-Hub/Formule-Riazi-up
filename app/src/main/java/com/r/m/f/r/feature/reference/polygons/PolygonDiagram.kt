package com.r.m.f.r.feature.reference.polygons

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun PolygonDiagram(
    sides: Long,
    polygonNameFa: String,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val colorScheme = MaterialTheme.colorScheme
    val semantic = LocalSemanticColors.current

    val primary = colorScheme.primary
    val fill = colorScheme.primaryContainer.copy(alpha = 0.50f)
    val interiorColor = colorScheme.secondary
    val interiorFill = colorScheme.secondary.copy(alpha = 0.24f)
    val exteriorColor = semantic.info
    val exteriorFill = semantic.info.copy(alpha = 0.20f)
    val guideColor = colorScheme.outlineVariant

    val diagramDescription = if (sides <= 12L) {
        "نمودار $polygonNameFa منتظم با نمایش زاویه داخلی و خارجی"
    } else {
        "طرح شماتیک چندضلعی با ${NumberFormatter.formatDigits(sides.toString(), numberStyle)} ضلع"
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Spacing.xs)
    ) {
        Text(
            text = polygonNameFa,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = colorScheme.onSurface
        )

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(210.dp)
                .semantics { contentDescription = diagramDescription }
        ) {
            val center = Offset(size.width / 2f, size.height / 2f + 4.dp.toPx())
            val maxRadius = minOf(size.width, size.height) * 0.34f

            if (sides in 3L..12L) {
                val n = sides.toInt()
                // Place vertex 0 toward the upper-right so the exterior ray fits cleanly on screen
                val startAngleRad = -PI / 2.0 + (PI / n.toDouble())
                val vertices = List(n) { i ->
                    val angle = startAngleRad + (2.0 * PI * i / n)
                    Offset(
                        x = center.x + (maxRadius * cos(angle)).toFloat(),
                        y = center.y + (maxRadius * sin(angle)).toFloat()
                    )
                }

                // Subtle circumscribed helper circle
                drawCircle(
                    color = guideColor,
                    radius = maxRadius,
                    center = center,
                    style = Stroke(
                        width = 1.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 8f), 0f)
                    )
                )

                // Polygon fill and outline
                val path = Path().apply {
                    moveTo(vertices.first().x, vertices.first().y)
                    for (i in 1 until n) {
                        lineTo(vertices[i].x, vertices[i].y)
                    }
                    close()
                }
                drawPath(path = path, color = fill)
                drawPath(
                    path = path,
                    color = primary,
                    style = Stroke(
                        width = 2.5.dp.toPx(),
                        join = StrokeJoin.Round
                    )
                )

                // Highlight angles at vertex vCurr using edges to vPrev and vNext
                val vPrev = vertices[n - 1]
                val vCurr = vertices[0]
                val vNext = vertices[1]

                val dirIn = Offset(vCurr.x - vPrev.x, vCurr.y - vPrev.y)
                val lenIn = kotlin.math.hypot(dirIn.x, dirIn.y).coerceAtLeast(1f)
                val unitIn = Offset(dirIn.x / lenIn, dirIn.y / lenIn)

                val rayLen = maxRadius * 0.65f
                val extEnd = Offset(vCurr.x + unitIn.x * rayLen, vCurr.y + unitIn.y * rayLen)

                // Dashed extension line for exterior angle
                drawLine(
                    color = exteriorColor,
                    start = vCurr,
                    end = extEnd,
                    strokeWidth = 2.dp.toPx(),
                    cap = StrokeCap.Round,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 7f), 0f)
                )

                val arcRadius = minOf(maxRadius * 0.34f, 26.dp.toPx())
                val arcTopLeft = Offset(vCurr.x - arcRadius, vCurr.y - arcRadius)
                val arcSize = Size(arcRadius * 2f, arcRadius * 2f)

                val angleToPrev = Math.toDegrees(atan2((vPrev.y - vCurr.y).toDouble(), (vPrev.x - vCurr.x).toDouble())).toFloat()
                val angleToNext = Math.toDegrees(atan2((vNext.y - vCurr.y).toDouble(), (vNext.x - vCurr.x).toDouble())).toFloat()
                val angleToExt = Math.toDegrees(atan2((extEnd.y - vCurr.y).toDouble(), (extEnd.x - vCurr.x).toDouble())).toFloat()

                val interiorSweep = positiveSweep(angleToNext, angleToPrev)
                val exteriorSweep = positiveSweep(angleToExt, angleToNext)

                drawArc(
                    color = interiorFill,
                    startAngle = angleToNext,
                    sweepAngle = interiorSweep,
                    useCenter = true,
                    topLeft = arcTopLeft,
                    size = arcSize
                )
                drawArc(
                    color = interiorColor,
                    startAngle = angleToNext,
                    sweepAngle = interiorSweep,
                    useCenter = false,
                    topLeft = arcTopLeft,
                    size = arcSize,
                    style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
                )

                val extArcRadius = arcRadius * 1.16f
                val extTopLeft = Offset(vCurr.x - extArcRadius, vCurr.y - extArcRadius)
                val extArcSize = Size(extArcRadius * 2f, extArcRadius * 2f)
                drawArc(
                    color = exteriorFill,
                    startAngle = angleToExt,
                    sweepAngle = exteriorSweep,
                    useCenter = true,
                    topLeft = extTopLeft,
                    size = extArcSize
                )
                drawArc(
                    color = exteriorColor,
                    startAngle = angleToExt,
                    sweepAngle = exteriorSweep,
                    useCenter = false,
                    topLeft = extTopLeft,
                    size = extArcSize,
                    style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
                )

                // Vertex dots
                val dotRadius = 3.5.dp.toPx()
                vertices.forEachIndexed { idx, pt ->
                    drawCircle(
                        color = if (idx == 0) exteriorColor else primary,
                        radius = if (idx == 0) dotRadius * 1.25f else dotRadius,
                        center = pt
                    )
                }
            } else {
                // High-side-count schematic polygon approaching a circle
                drawCircle(
                    color = fill,
                    radius = maxRadius,
                    center = center
                )
                drawCircle(
                    color = primary,
                    radius = maxRadius,
                    center = center,
                    style = Stroke(
                        width = 2.5.dp.toPx(),
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 6f), 0f)
                    )
                )
                val tickCount = 24
                for (i in 0 until tickCount) {
                    val angle = 2.0 * PI * i / tickCount
                    val inner = Offset(
                        center.x + ((maxRadius - 5.dp.toPx()) * cos(angle)).toFloat(),
                        center.y + ((maxRadius - 5.dp.toPx()) * sin(angle)).toFloat()
                    )
                    val outer = Offset(
                        center.x + ((maxRadius + 5.dp.toPx()) * cos(angle)).toFloat(),
                        center.y + ((maxRadius + 5.dp.toPx()) * sin(angle)).toFloat()
                    )
                    drawLine(
                        color = primary.copy(alpha = 0.6f),
                        start = inner,
                        end = outer,
                        strokeWidth = 1.5.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }
            }
        }

        if (sides in 3L..12L) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(Spacing.md),
                verticalAlignment = Alignment.CenterVertically
            ) {
                LegendChip(color = interiorColor, label = "زاویه داخلی")
                LegendChip(color = exteriorColor, label = "زاویه خارجی")
            }
        } else {
            Text(
                text = "نمایش شماتیک: با افزایش تعداد ضلع‌ها (${NumberFormatter.formatDigits(sides.toString(), numberStyle)} ضلع)، چندضلعی منتظم به دایره نزدیک می‌شود و هر زاویه داخلی به 180° نزدیک‌تر می‌گردد.",
                style = MaterialTheme.typography.bodySmall,
                color = colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = Spacing.xs)
            )
        }
    }
}

@Composable
private fun LegendChip(
    color: androidx.compose.ui.graphics.Color,
    label: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(color)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

private fun positiveSweep(fromDeg: Float, toDeg: Float): Float {
    var diff = toDeg - fromDeg
    while (diff < 0f) diff += 360f
    while (diff >= 360f) diff -= 360f
    return diff
}
