package com.r.m.f.r.feature.learning.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.math.abs
import kotlin.math.ceil
import kotlin.math.max
import kotlin.math.sqrt

@Composable
private fun AlgebraVisualFrame(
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AlgebraTilesDiagram(
    spec: VisualSpec.AlgebraTilesSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val primary = MaterialTheme.colorScheme.primary
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val onPrimaryContainer = MaterialTheme.colorScheme.onPrimaryContainer
    val secondary = MaterialTheme.colorScheme.secondary
    val secondaryContainer = MaterialTheme.colorScheme.secondaryContainer
    val onSecondaryContainer = MaterialTheme.colorScheme.onSecondaryContainer
    val error = MaterialTheme.colorScheme.error
    val errorContainer = MaterialTheme.colorScheme.errorContainer
    val onErrorContainer = MaterialTheme.colorScheme.onErrorContainer

    val posX = spec.xCount.coerceIn(0, 8)
    val negX = spec.negXCount.coerceIn(0, 6)
    val posU = spec.unitCount.coerceIn(0, 12)
    val negU = spec.negUnitCount.coerceIn(0, 10)

    AlgebraVisualFrame(
        title = NumberFormatter.formatDigits(
            spec.label.ifBlank { "نمایش کاشی‌های جبری" },
            numberStyle
        ),
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                repeat(posX) {
                    Surface(
                        shape = MaterialTheme.shapes.extraSmall,
                        color = primaryContainer,
                        border = BorderStroke(1.5.dp, primary),
                        modifier = Modifier
                            .width(46.dp)
                            .height(28.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "x",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = onPrimaryContainer
                            )
                        }
                    }
                }
                repeat(negX) {
                    Surface(
                        shape = MaterialTheme.shapes.extraSmall,
                        color = errorContainer,
                        border = BorderStroke(1.5.dp, error),
                        modifier = Modifier
                            .width(46.dp)
                            .height(28.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "−x",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = onErrorContainer
                            )
                        }
                    }
                }
                repeat(posU) {
                    Surface(
                        shape = MaterialTheme.shapes.extraSmall,
                        color = secondaryContainer,
                        border = BorderStroke(1.5.dp, secondary),
                        modifier = Modifier.size(28.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = NumberFormatter.formatDigits("+1", numberStyle),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = onSecondaryContainer
                            )
                        }
                    }
                }
                repeat(negU) {
                    Surface(
                        shape = MaterialTheme.shapes.extraSmall,
                        color = errorContainer.copy(alpha = 0.72f),
                        border = BorderStroke(1.dp, error),
                        modifier = Modifier.size(28.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = NumberFormatter.formatDigits("−1", numberStyle),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = onErrorContainer
                            )
                        }
                    }
                }
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            if (posX > 0 || negX > 0) {
                Text(
                    text = NumberFormatter.formatDigits("کاشی مستطیلی: متغیر x (خالص: ${posX - negX}x)", numberStyle),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            if (posU > 0 || negU > 0) {
                Text(
                    text = NumberFormatter.formatDigits("کاشی مربع: واحد (خالص: ${posU - negU})", numberStyle),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun EquationStepsDiagram(
    spec: VisualSpec.EquationStepsSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val primary = MaterialTheme.colorScheme.primary
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val outline = MaterialTheme.colorScheme.outlineVariant

    AlgebraVisualFrame(
        title = NumberFormatter.formatDigits(
            spec.label.ifBlank { "نردبان گام‌به‌گام حل معادله" },
            numberStyle
        ),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            spec.steps.forEachIndexed { idx, (equation, note) ->
                val isLast = idx == spec.steps.lastIndex
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                ) {
                    Surface(
                        shape = MaterialTheme.shapes.extraSmall,
                        color = if (isLast) primary else primaryContainer,
                        border = BorderStroke(1.dp, if (isLast) primary else outline),
                        modifier = Modifier.weight(1.1f)
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = Spacing.xs, vertical = 6.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            MathExpressionText(
                                expression = equation,
                                color = if (isLast) MaterialTheme.colorScheme.onPrimary else semantic.primaryText,
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold)
                            )
                        }
                    }
                    Text(
                        text = NumberFormatter.formatDigits(note, numberStyle),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(0.9f)
                    )
                }
            }
        }
    }
}

@Composable
fun FiguralPatternDiagram(
    spec: VisualSpec.FiguralPatternSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val outline = MaterialTheme.colorScheme.outlineVariant
    val stages = spec.stageCounts.take(4)

    AlgebraVisualFrame(
        title = NumberFormatter.formatDigits(
            spec.label.ifBlank { "نمایش هندسی مراحل الگو" },
            numberStyle
        ),
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.Bottom
            ) {
                stages.forEachIndexed { idx, count ->
                    val stageNum = idx + 1
                    val fillColor = when (idx % 3) {
                        0 -> primary
                        1 -> secondary
                        else -> tertiary
                    }
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Canvas(modifier = Modifier.size(width = 68.dp, height = 62.dp)) {
                            val cell = 11.dp.toPx()
                            val gap = 2.dp.toPx()
                            val step = cell + gap
                            val totalW = when (spec.shapeKind) {
                                "L" -> stageNum * step
                                "T" -> max(3, stageNum + 2) * step
                                "SQ" -> max(1, ceil(sqrt(count.toFloat())).toInt()) * step
                                "STAIR" -> stageNum * step
                                else -> max(1, minOf(count, 4)) * step
                            }
                            val originX = (size.width - totalW) / 2f
                            val baseY = size.height - cell - 2.dp.toPx()

                            fun drawCell(col: Int, row: Int) {
                                val x = originX + col * step
                                val y = baseY - row * step
                                if (x >= -cell && x <= size.width && y >= -cell) {
                                    drawRoundRect(
                                        color = fillColor,
                                        topLeft = Offset(x, y),
                                        size = Size(cell, cell),
                                        cornerRadius = CornerRadius(2.5.dp.toPx(), 2.5.dp.toPx())
                                    )
                                    drawRoundRect(
                                        color = outline,
                                        topLeft = Offset(x, y),
                                        size = Size(cell, cell),
                                        cornerRadius = CornerRadius(2.5.dp.toPx(), 2.5.dp.toPx()),
                                        style = Stroke(width = 0.8.dp.toPx())
                                    )
                                }
                            }

                            when (spec.shapeKind) {
                                "L" -> {
                                    // L-shape with (2*n - 1) tiles: vertical arm n, horizontal arm n
                                    for (r in 0 until stageNum.coerceAtMost(4)) drawCell(0, r)
                                    for (c in 1 until stageNum.coerceAtMost(4)) drawCell(c, 0)
                                }
                                "T" -> {
                                    val cols = (stageNum + 2).coerceAtMost(5)
                                    val mid = cols / 2
                                    val topRow = stageNum.coerceAtMost(3)
                                    for (c in 0 until cols) drawCell(c, topRow)
                                    for (r in 0 until topRow) drawCell(mid, r)
                                }
                                "SQ" -> {
                                    val side = ceil(sqrt(count.toFloat())).toInt().coerceIn(1, 4)
                                    var drawn = 0
                                    for (r in 0 until side) {
                                        for (c in 0 until side) {
                                            if (drawn < count) {
                                                drawCell(c, r)
                                                drawn++
                                            }
                                        }
                                    }
                                }
                                "STAIR" -> {
                                    val cols = stageNum.coerceAtMost(4)
                                    for (c in 0 until cols) {
                                        for (r in 0..c) drawCell(c, r)
                                    }
                                }
                                else -> {
                                    val maxPerRow = 4
                                    for (i in 0 until count.coerceAtMost(16)) {
                                        drawCell(i % maxPerRow, i / maxPerRow)
                                    }
                                }
                            }
                        }
                        Text(
                            text = NumberFormatter.formatDigits("شکل $stageNum ($count)", numberStyle),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun SequenceDifferenceDiagram(
    spec: VisualSpec.SequenceDifferenceSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val primary = MaterialTheme.colorScheme.primary
    val primaryContainer = MaterialTheme.colorScheme.primaryContainer
    val onPrimaryContainer = MaterialTheme.colorScheme.onPrimaryContainer
    val tertiary = MaterialTheme.colorScheme.tertiary

    val terms = spec.terms.take(6)
    val diffs = spec.differences.take(max(0, terms.size - 1))

    AlgebraVisualFrame(
        title = NumberFormatter.formatDigits(
            spec.label.ifBlank {
                if (spec.isGeometric) "نسبت ضربی بین جمله‌های متوالی" else "اختلاف بین جمله‌های متوالی"
            },
            numberStyle
        ),
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    terms.forEach { t ->
                        Surface(
                            shape = MaterialTheme.shapes.extraSmall,
                            color = primaryContainer,
                            border = BorderStroke(1.dp, primary),
                            modifier = Modifier.width(44.dp)
                        ) {
                            Text(
                                text = NumberFormatter.formatInt(t, numberStyle),
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = onPrimaryContainer,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(vertical = 4.dp)
                            )
                        }
                    }
                }
                if (diffs.isNotEmpty()) {
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(20.dp)
                    ) {
                        val n = terms.size
                        val slotW = size.width / n
                        for (i in diffs.indices) {
                            val x1 = slotW * (i + 0.5f)
                            val x2 = slotW * (i + 1.5f)
                            val midX = (x1 + x2) / 2f
                            val path = Path().apply {
                                moveTo(x1, 2.dp.toPx())
                                quadraticTo(midX, size.height - 1.dp.toPx(), x2, 2.dp.toPx())
                            }
                            drawPath(
                                path = path,
                                color = tertiary,
                                style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
                            )
                            drawCircle(
                                color = tertiary,
                                radius = 2.5.dp.toPx(),
                                center = Offset(x2, 3.dp.toPx())
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        diffs.forEach { d ->
                            val lbl = when {
                                spec.isGeometric -> "×$d"
                                d >= 0 -> "+$d"
                                else -> "−${abs(d)}"
                            }
                            Text(
                                text = NumberFormatter.formatDigits(lbl, numberStyle),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = tertiary,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.width(42.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}
