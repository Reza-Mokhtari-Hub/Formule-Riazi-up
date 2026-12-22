package com.r.m.f.r.feature.learning.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import kotlin.math.ceil

@Composable
fun FractionBarDiagram(
    numerator: Int,
    denominator: Int,
    label: String? = null,
    modifier: Modifier = Modifier
) {
    if (denominator <= 0) return
    val absNum = kotlin.math.abs(numerator).coerceAtMost(denominator * 3)
    val safeDen = denominator.coerceIn(1, 20)
    val barsNeeded = ceil(absNum.toFloat() / safeDen.toFloat()).toInt().coerceAtLeast(1)
    val filledColor = if (numerator < 0) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary
    val emptyColor = MaterialTheme.colorScheme.surfaceContainerHigh
    val borderColor = MaterialTheme.colorScheme.outlineVariant

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.sm),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (!label.isNullOrBlank()) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.weight(1f)
                    )
                }
                MathExpressionText(
                    expression = "$numerator/$denominator",
                    color = filledColor,
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                )
            }

            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    for (barIndex in 0 until barsNeeded) {
                        val remaining = (absNum - barIndex * safeDen).coerceIn(0, safeDen)
                        Canvas(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(28.dp)
                        ) {
                            val gap = 4.dp.toPx()
                            val totalGap = gap * (safeDen - 1)
                            val segmentWidth = ((size.width - totalGap) / safeDen).coerceAtLeast(2f)
                            val corner = CornerRadius(6.dp.toPx(), 6.dp.toPx())
                            for (i in 0 until safeDen) {
                                val x = i * (segmentWidth + gap)
                                drawRoundRect(
                                    color = if (i < remaining) filledColor else emptyColor,
                                    topLeft = Offset(x, 0f),
                                    size = Size(segmentWidth, size.height),
                                    cornerRadius = corner
                                )
                                drawRoundRect(
                                    color = borderColor,
                                    topLeft = Offset(x, 0f),
                                    size = Size(segmentWidth, size.height),
                                    cornerRadius = corner,
                                    style = Stroke(width = 1.dp.toPx())
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FractionCompareDiagram(
    leftNum: Int,
    leftDen: Int,
    rightNum: Int,
    rightDen: Int,
    operator: String,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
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
            MathExpressionText(
                expression = "$leftNum/$leftDen  $operator  $rightNum/$rightDen",
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.align(Alignment.CenterHorizontally),
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
            FractionBarDiagram(
                numerator = leftNum,
                denominator = leftDen,
                label = "کسر اول (${NumberFormatter.formatDigits("$leftNum/$leftDen", numberStyle)})"
            )
            FractionBarDiagram(
                numerator = rightNum,
                denominator = rightDen,
                label = "کسر دوم (${NumberFormatter.formatDigits("$rightNum/$rightDen", numberStyle)})"
            )
        }
    }
}

@Composable
fun FractionNumberLineDiagram(
    numerator: Int,
    denominator: Int,
    maxWhole: Int = 2,
    label: String? = null,
    modifier: Modifier = Modifier
) {
    if (denominator <= 0 || maxWhole <= 0) return
    val safeDen = denominator.coerceIn(1, 12)
    val safeMax = maxWhole.coerceIn(1, 4)
    val value = (numerator.toFloat() / safeDen.toFloat()).coerceIn(0f, safeMax.toFloat())
    val numberStyle = LocalNumberStyle.current
    val primaryColor = MaterialTheme.colorScheme.primary
    val axisColor = MaterialTheme.colorScheme.onSurfaceVariant
    val tickColor = MaterialTheme.colorScheme.outline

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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (!label.isNullOrBlank()) label else "نمایش کسر روی محور اعداد",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                com.r.m.f.r.core.components.StackedFraction(
                    numerator = numerator.toString(),
                    denominator = safeDen.toString(),
                    color = primaryColor
                )
            }
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                ) {
                    val pad = 16.dp.toPx()
                    val y = size.height * 0.56f
                    val usable = (size.width - pad * 2f).coerceAtLeast(1f)
                    drawLine(axisColor, Offset(pad, y), Offset(size.width - pad, y), strokeWidth = 2.dp.toPx())
                    val totalTicks = safeMax * safeDen
                    for (t in 0..totalTicks) {
                        val x = pad + (t.toFloat() / totalTicks) * usable
                        val isWhole = t % safeDen == 0
                        val halfH = if (isWhole) 10.dp.toPx() else 5.dp.toPx()
                        drawLine(
                            color = if (isWhole) axisColor else tickColor,
                            start = Offset(x, y - halfH),
                            end = Offset(x, y + halfH),
                            strokeWidth = if (isWhole) 2.2.dp.toPx() else 1.2.dp.toPx()
                        )
                    }
                    val markerX = pad + (value / safeMax.toFloat()) * usable
                    drawCircle(color = primaryColor, radius = 7.dp.toPx(), center = Offset(markerX, y))
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    for (w in 0..safeMax) {
                        Text(
                            text = NumberFormatter.formatInt(w, numberStyle),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun FractionOfAmountDiagram(
    numerator: Int,
    denominator: Int,
    totalAmount: Int,
    label: String? = null,
    modifier: Modifier = Modifier
) {
    if (denominator <= 0 || totalAmount <= 0) return
    val safeDen = denominator.coerceIn(1, 12)
    val safeNum = numerator.coerceIn(0, safeDen)
    val perGroup = totalAmount / safeDen
    val selectedTotal = perGroup * safeNum
    val numberStyle = LocalNumberStyle.current
    val filledColor = MaterialTheme.colorScheme.primary
    val emptyColor = MaterialTheme.colorScheme.surfaceContainerHigh
    val borderColor = MaterialTheme.colorScheme.outlineVariant

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.sm),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (!label.isNullOrBlank()) label else "کسر از یک مقدار",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                com.r.m.f.r.core.components.MathTypeset(
                    expression = "{frac:$safeNum|$safeDen} × $totalAmount = $selectedTotal",
                    color = filledColor
                )
            }
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(34.dp)
                ) {
                    val gap = 4.dp.toPx()
                    val totalGap = gap * (safeDen - 1)
                    val segW = ((size.width - totalGap) / safeDen).coerceAtLeast(2f)
                    val corner = CornerRadius(6.dp.toPx(), 6.dp.toPx())
                    for (i in 0 until safeDen) {
                        val x = i * (segW + gap)
                        drawRoundRect(
                            color = if (i < safeNum) filledColor else emptyColor,
                            topLeft = Offset(x, 0f),
                            size = Size(segW, size.height),
                            cornerRadius = corner
                        )
                        drawRoundRect(
                            color = borderColor,
                            topLeft = Offset(x, 0f),
                            size = Size(segW, size.height),
                            cornerRadius = corner,
                            style = Stroke(width = 1.dp.toPx())
                        )
                    }
                }
            }
            Text(
                text = NumberFormatter.formatDigits(
                    "هر قسمت = $totalAmount ÷ $safeDen = $perGroup ، پس $safeNum قسمت = $selectedTotal",
                    numberStyle
                ),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
