package com.r.m.f.r.feature.learning.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.sin

@Composable
private fun VisualFrame(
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
            Text(
                text = title,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            content()
        }
    }
}

@Composable
fun SquareRootBracketDiagram(
    spec: VisualSpec.SquareRootBracketSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val outline = MaterialTheme.colorScheme.outline
    val lowerSq = spec.lowerRoot * spec.lowerRoot
    val upperSq = spec.upperRoot * spec.upperRoot
    val isExact = spec.lowerRoot == spec.upperRoot
    val fraction = if (isExact || upperSq == lowerSq) {
        0.5f
    } else {
        ((spec.radicand - lowerSq).toFloat() / (upperSq - lowerSq).toFloat()).coerceIn(0f, 1f)
    }

    VisualFrame(
        title = NumberFormatter.formatDigits(
            if (isExact) "جذر دقیق: √${spec.radicand} = ${spec.lowerRoot}"
            else "قرار گرفتن √${spec.radicand} بین دو جذر کامل متوالی",
            numberStyle
        ),
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                val padX = 28.dp.toPx()
                val cy = size.height * 0.52f
                val endX = size.width - padX
                drawLine(
                    color = outline,
                    start = Offset(padX, cy),
                    end = Offset(endX, cy),
                    strokeWidth = 3.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawCircle(color = tertiary, radius = 6.dp.toPx(), center = Offset(padX, cy))
                drawCircle(color = tertiary, radius = 6.dp.toPx(), center = Offset(endX, cy))
                val markerX = padX + (endX - padX) * fraction
                drawCircle(color = primary, radius = 9.dp.toPx(), center = Offset(markerX, cy))
                drawCircle(color = primary.copy(alpha = 0.25f), radius = 15.dp.toPx(), center = Offset(markerX, cy))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = NumberFormatter.formatDigits("${spec.lowerRoot} (√$lowerSq)", numberStyle),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = NumberFormatter.formatDigits("√${spec.radicand}", numberStyle),
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = LocalSemanticColors.current.primaryText
                )
                Text(
                    text = NumberFormatter.formatDigits("${spec.upperRoot} (√$upperSq)", numberStyle),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
fun IntegerNumberLineDiagram(
    spec: VisualSpec.IntegerNumberLineSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val maxBound = max(5, abs(spec.value) + 1)
    val outline = MaterialTheme.colorScheme.outline
    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val semantic = LocalSemanticColors.current

    VisualFrame(
        title = NumberFormatter.formatDigits(
            if (spec.highlightOpposite && spec.value != 0) {
                "نمایش ${spec.value} و قرینه آن (${-spec.value}) روی محور اعداد صحیح"
            } else {
                "نمایش ${spec.value} روی محور اعداد صحیح"
            },
            numberStyle
        ),
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
            ) {
                val padX = 20.dp.toPx()
                val cy = size.height * 0.56f
                val span = size.width - padX * 2
                fun xOf(v: Int): Float = padX + ((v + maxBound).toFloat() / (maxBound * 2).toFloat()) * span

                drawLine(
                    color = outline,
                    start = Offset(padX - 8.dp.toPx(), cy),
                    end = Offset(size.width - padX + 8.dp.toPx(), cy),
                    strokeWidth = 2.5.dp.toPx(),
                    cap = StrokeCap.Round
                )

                for (t in -maxBound..maxBound) {
                    val tx = xOf(t)
                    val tickHalf = if (t == 0) 9.dp.toPx() else 5.dp.toPx()
                    drawLine(
                        color = if (t == 0) primary else outline,
                        start = Offset(tx, cy - tickHalf),
                        end = Offset(tx, cy + tickHalf),
                        strokeWidth = if (t == 0) 3.dp.toPx() else 1.5.dp.toPx()
                    )
                }

                val zeroX = xOf(0)
                val valX = xOf(spec.value)
                drawLine(
                    color = primary.copy(alpha = 0.55f),
                    start = Offset(zeroX, cy - 16.dp.toPx()),
                    end = Offset(valX, cy - 16.dp.toPx()),
                    strokeWidth = 4.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawCircle(color = primary, radius = 7.dp.toPx(), center = Offset(valX, cy))

                if (spec.highlightOpposite && spec.value != 0) {
                    val oppX = xOf(-spec.value)
                    drawCircle(color = tertiary, radius = 7.dp.toPx(), center = Offset(oppX, cy))
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = NumberFormatter.formatDigits("−$maxBound", numberStyle),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = NumberFormatter.formatInt(0, numberStyle),
                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                    color = semantic.primaryText
                )
                Text(
                    text = NumberFormatter.formatDigits("+$maxBound", numberStyle),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun BalanceEquationDiagram(
    spec: VisualSpec.BalanceEquationSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val primary = MaterialTheme.colorScheme.primary
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val secondaryContainer = MaterialTheme.colorScheme.secondaryContainer
    val secondary = MaterialTheme.colorScheme.secondary
    val outline = MaterialTheme.colorScheme.outline
    val tilt = if (spec.isBalanced) 0f else 12f

    VisualFrame(
        title = if (spec.isBalanced) "مدل ترازو (دو طرف برابر هستند)" else "مدل ترازو (دو طرف برابر نیستند)",
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = Spacing.sm),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Surface(
                        shape = MaterialTheme.shapes.small,
                        color = primaryContainer,
                        border = BorderStroke(1.5.dp, primary),
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = Spacing.xs)
                    ) {
                        Text(
                            text = NumberFormatter.formatDigits(spec.leftLabel, numberStyle),
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp)
                        )
                    }
                    Text(
                        text = if (spec.isBalanced) "=" else "≠",
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                        color = primary,
                        modifier = Modifier.padding(horizontal = 4.dp)
                    )
                    Surface(
                        shape = MaterialTheme.shapes.small,
                        color = secondaryContainer,
                        border = BorderStroke(1.5.dp, secondary),
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = Spacing.xs)
                    ) {
                        Text(
                            text = NumberFormatter.formatDigits(spec.rightLabel, numberStyle),
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(vertical = 8.dp, horizontal = 6.dp)
                        )
                    }
                }
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(34.dp)
                ) {
                    val cx = size.width / 2f
                    val beamY = 8.dp.toPx()
                    val leftEnd = Offset(size.width * 0.2f, beamY - tilt)
                    val rightEnd = Offset(size.width * 0.8f, beamY + tilt)
                    drawLine(
                        color = outline,
                        start = leftEnd,
                        end = rightEnd,
                        strokeWidth = 4.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                    val triangle = Path().apply {
                        moveTo(cx, beamY + 2.dp.toPx())
                        lineTo(cx - 16.dp.toPx(), size.height - 2.dp.toPx())
                        lineTo(cx + 16.dp.toPx(), size.height - 2.dp.toPx())
                        close()
                    }
                    drawPath(path = triangle, color = primary)
                }
            }
        }
    }
}

@Composable
fun PatternSequenceDiagram(
    spec: VisualSpec.PatternSequenceSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val shown = spec.counts.take(5)
    VisualFrame(title = spec.label, modifier = modifier) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.Bottom
            ) {
                shown.forEachIndexed { idx, count ->
                    val dotCount = count.coerceIn(0, 12)
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        val cols = when {
                            dotCount <= 3 -> dotCount.coerceAtLeast(1)
                            dotCount <= 6 -> 3
                            else -> 4
                        }
                        val rows = (dotCount + cols - 1) / cols
                        Column(
                            verticalArrangement = Arrangement.spacedBy(3.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            repeat(rows) { r ->
                                Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                                    val itemsInRow = minOf(cols, dotCount - r * cols)
                                    repeat(itemsInRow) {
                                        Box(
                                            modifier = Modifier
                                                .size(10.dp)
                                                .clip(CircleShape)
                                                .background(
                                                    if (idx % 2 == 0) MaterialTheme.colorScheme.primary
                                                    else MaterialTheme.colorScheme.tertiary
                                                )
                                        )
                                    }
                                }
                            }
                        }
                        Text(
                            text = NumberFormatter.formatDigits("ش${idx + 1}: $count", numberStyle),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AngleDiagramView(
    spec: VisualSpec.AngleDiagramSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val primary = MaterialTheme.colorScheme.primary
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val outline = MaterialTheme.colorScheme.outline
    val deg = spec.degrees.coerceIn(1, 359)

    VisualFrame(
        title = NumberFormatter.formatDigits("${spec.label} (${deg}°)", numberStyle),
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            ) {
                val origin = Offset(size.width * 0.48f, size.height * 0.72f)
                val rayLen = minOf(size.width * 0.36f, size.height * 0.58f)
                val rad = deg * (PI / 180.0)
                val endX = origin.x + (cos(rad) * rayLen).toFloat()
                val endY = origin.y - (sin(rad) * rayLen).toFloat()
                val arcRadius = rayLen * 0.36f

                drawArc(
                    color = primaryContainer,
                    startAngle = 0f,
                    sweepAngle = -deg.toFloat(),
                    useCenter = true,
                    topLeft = Offset(origin.x - arcRadius, origin.y - arcRadius),
                    size = Size(arcRadius * 2, arcRadius * 2)
                )
                if (deg == 90) {
                    val sq = arcRadius * 0.65f
                    drawRect(
                        color = primary,
                        topLeft = Offset(origin.x, origin.y - sq),
                        size = Size(sq, sq),
                        style = Stroke(width = 2.dp.toPx())
                    )
                } else {
                    drawArc(
                        color = primary,
                        startAngle = 0f,
                        sweepAngle = -deg.toFloat(),
                        useCenter = false,
                        topLeft = Offset(origin.x - arcRadius, origin.y - arcRadius),
                        size = Size(arcRadius * 2, arcRadius * 2),
                        style = Stroke(width = 2.5.dp.toPx())
                    )
                }
                drawLine(
                    color = outline,
                    start = origin,
                    end = Offset(origin.x + rayLen, origin.y),
                    strokeWidth = 3.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawLine(
                    color = primary,
                    start = origin,
                    end = Offset(endX, endY),
                    strokeWidth = 3.dp.toPx(),
                    cap = StrokeCap.Round
                )
                drawCircle(color = primary, radius = 4.5.dp.toPx(), center = origin)
            }
        }
    }
}

@Composable
fun CoordinatePointsDiagram(
    spec: VisualSpec.CoordinatePointSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val gridColor = MaterialTheme.colorScheme.outlineVariant
    val axisColor = MaterialTheme.colorScheme.onSurface
    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val range = 5

    VisualFrame(title = spec.label, modifier = modifier) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Canvas(
                    modifier = Modifier.size(160.dp)
                ) {
                    val pad = 12.dp.toPx()
                    val step = (size.width - pad * 2) / (range * 2)
                    val cx = size.width / 2f
                    val cy = size.height / 2f

                    for (i in -range..range) {
                        val px = cx + i * step
                        val py = cy - i * step
                        drawLine(
                            color = gridColor,
                            start = Offset(px, pad),
                            end = Offset(px, size.height - pad),
                            strokeWidth = 1.dp.toPx()
                        )
                        drawLine(
                            color = gridColor,
                            start = Offset(pad, py),
                            end = Offset(size.width - pad, py),
                            strokeWidth = 1.dp.toPx()
                        )
                    }
                    drawLine(
                        color = axisColor,
                        start = Offset(pad, cy),
                        end = Offset(size.width - pad, cy),
                        strokeWidth = 2.dp.toPx()
                    )
                    drawLine(
                        color = axisColor,
                        start = Offset(cx, pad),
                        end = Offset(cx, size.height - pad),
                        strokeWidth = 2.dp.toPx()
                    )
                    if (spec.points.size >= 2) {
                        for (i in 0 until spec.points.lastIndex) {
                            val p1 = spec.points[i]
                            val p2 = spec.points[i + 1]
                            drawLine(
                                color = tertiary,
                                start = Offset(
                                    cx + p1.first.coerceIn(-range, range) * step,
                                    cy - p1.second.coerceIn(-range, range) * step
                                ),
                                end = Offset(
                                    cx + p2.first.coerceIn(-range, range) * step,
                                    cy - p2.second.coerceIn(-range, range) * step
                                ),
                                strokeWidth = 2.5.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                        }
                    }
                    spec.points.forEach { (x, y) ->
                        val px = cx + x.coerceIn(-range, range) * step
                        val py = cy - y.coerceIn(-range, range) * step
                        drawCircle(color = primary, radius = 5.5.dp.toPx(), center = Offset(px, py))
                    }
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "نقاط نمایش‌داده‌شده:",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    spec.points.forEachIndexed { i, (x, y) ->
                        Text(
                            text = NumberFormatter.formatDigits("نقطه ${i + 1}: ($x , $y)", numberStyle),
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun BarChartDiagram(
    spec: VisualSpec.BarChartSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val maxVal = (spec.bars.maxOfOrNull { it.second } ?: 1).coerceAtLeast(1)
    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val outline = MaterialTheme.colorScheme.outlineVariant

    VisualFrame(title = spec.label, modifier = modifier) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            spec.bars.forEachIndexed { idx, (label, value) ->
                val ratio = (value.toFloat() / maxVal.toFloat()).coerceIn(0f, 1f)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = NumberFormatter.formatDigits(label, numberStyle),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.width(64.dp),
                        maxLines = 1
                    )
                    Canvas(
                        modifier = Modifier
                            .weight(1f)
                            .height(20.dp)
                    ) {
                        drawRoundRect(
                            color = outline.copy(alpha = 0.45f),
                            size = Size(size.width, size.height),
                            cornerRadius = CornerRadius(6.dp.toPx())
                        )
                        if (ratio > 0f) {
                            drawRoundRect(
                                color = if (idx % 2 == 0) primary else tertiary,
                                size = Size(size.width * ratio, size.height),
                                cornerRadius = CornerRadius(6.dp.toPx())
                            )
                        }
                    }
                    Text(
                        text = NumberFormatter.formatInt(value, numberStyle),
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.width(28.dp),
                        textAlign = TextAlign.End
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VennDiagramView(
    spec: VisualSpec.VennDiagramSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary

    VisualFrame(title = spec.label, modifier = modifier) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(126.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(width = 240.dp, height = 120.dp)) {
                    val r = 54.dp.toPx()
                    val cy = size.height / 2f
                    val cA = Offset(size.width * 0.36f, cy)
                    val cB = Offset(size.width * 0.64f, cy)
                    drawCircle(color = primary.copy(alpha = 0.22f), radius = r, center = cA)
                    drawCircle(color = tertiary.copy(alpha = 0.22f), radius = r, center = cB)
                    drawCircle(color = primary, radius = r, center = cA, style = Stroke(width = 2.dp.toPx()))
                    drawCircle(color = tertiary, radius = r, center = cB, style = Stroke(width = 2.dp.toPx()))
                }
                Row(
                    modifier = Modifier.width(220.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = NumberFormatter.formatDigits(spec.onlyA.joinToString("\n").ifEmpty { "—" }, numberStyle),
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.width(66.dp)
                    )
                    Text(
                        text = NumberFormatter.formatDigits(spec.both.joinToString("\n").ifEmpty { "∅" }, numberStyle),
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.width(56.dp)
                    )
                    Text(
                        text = NumberFormatter.formatDigits(spec.onlyB.joinToString("\n").ifEmpty { "—" }, numberStyle),
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.width(66.dp)
                    )
                }
            }
        }
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = NumberFormatter.formatDigits("فقط A: {${spec.onlyA.joinToString("، ")}}", numberStyle),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = NumberFormatter.formatDigits("اشتراک: {${spec.both.joinToString("، ")}}", numberStyle),
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                color = LocalSemanticColors.current.primaryText
            )
            Text(
                text = NumberFormatter.formatDigits("فقط B: {${spec.onlyB.joinToString("، ")}}", numberStyle),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
