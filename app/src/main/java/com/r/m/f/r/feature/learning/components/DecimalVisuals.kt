package com.r.m.f.r.feature.learning.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.domain.math.DecimalMath
import com.r.m.f.r.domain.math.DigitParser

@Composable
fun DecimalPlaceValueTable(
    numberString: String,
    highlightZeroNote: Boolean = false,
    modifier: Modifier = Modifier
) {
    val parsed = DigitParser.parseBigDecimal(numberString) ?: return
    val entries = DecimalMath.breakdownPlaceValues(parsed)
    val integerEntries = entries.filter { !it.isFractionPart }
    val fractionEntries = entries.filter { it.isFractionPart }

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
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.Bottom
                ) {
                    integerEntries.forEach { entry ->
                        PlaceValueCell(
                            label = entry.placeLabelFa,
                            digit = entry.digit.toString(),
                            isFraction = false
                        )
                    }

                    if (fractionEntries.isNotEmpty()) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Bottom,
                            modifier = Modifier.padding(horizontal = 2.dp, vertical = 6.dp)
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.padding(bottom = 2.dp)
                            ) {
                                Text(
                                    text = " • ",
                                    color = MaterialTheme.colorScheme.onSecondary,
                                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                                )
                            }
                            Text(
                                text = "ممیز",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    fractionEntries.forEach { entry ->
                        PlaceValueCell(
                            label = entry.placeLabelFa,
                            digit = entry.digit.toString(),
                            isFraction = true
                        )
                    }
                }
            }

            if (highlightZeroNote) {
                Text(
                    text = DecimalMath.trailingZeroNote(numberString),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

@Composable
private fun PlaceValueCell(
    label: String,
    digit: String,
    isFraction: Boolean
) {
    val container = if (isFraction) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.surfaceContainerLowest
    }
    val ink = if (isFraction) {
        MaterialTheme.colorScheme.onPrimaryContainer
    } else {
        MaterialTheme.colorScheme.onSurface
    }
    Surface(
        shape = MaterialTheme.shapes.extraSmall,
        color = container,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.widthIn(min = 52.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            MathExpressionText(
                expression = digit,
                color = ink,
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold)
            )
        }
    }
}

@Composable
fun DecimalNumberLineDiagram(
    value: Double,
    start: Int = 0,
    end: Int = 2,
    modifier: Modifier = Modifier
) {
    val safeStart = start
    val safeEnd = end.coerceAtLeast(safeStart + 1)
    val clamped = value.coerceIn(safeStart.toDouble(), safeEnd.toDouble())
    val fraction = ((clamped - safeStart) / (safeEnd - safeStart)).toFloat()
    val lineColor = MaterialTheme.colorScheme.outline
    val tickColor = MaterialTheme.colorScheme.onSurfaceVariant
    val markerColor = MaterialTheme.colorScheme.primary

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.sm),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "محور اعداد (هر خط کوچک = یک دهم)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                MathExpressionText(
                    expression = DecimalMath.formatClean(value.toBigDecimal()),
                    color = markerColor,
                    style = MaterialTheme.typography.labelLarge
                )
            }

            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Column {
                    Canvas(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(36.dp)
                    ) {
                        val pad = 16.dp.toPx()
                        val usableWidth = size.width - pad * 2
                        val y = size.height * 0.58f
                        drawLine(
                            color = lineColor,
                            start = Offset(pad, y),
                            end = Offset(size.width - pad, y),
                            strokeWidth = 2.5.dp.toPx()
                        )
                        val totalTenths = (safeEnd - safeStart) * 10
                        for (i in 0..totalTenths) {
                            val x = pad + (usableWidth * i / totalTenths)
                            val isMajor = i % 10 == 0
                            val tickTop = if (isMajor) y - 10.dp.toPx() else y - 5.dp.toPx()
                            val tickBottom = if (isMajor) y + 10.dp.toPx() else y + 4.dp.toPx()
                            drawLine(
                                color = if (isMajor) lineColor else tickColor.copy(alpha = 0.5f),
                                start = Offset(x, tickTop),
                                end = Offset(x, tickBottom),
                                strokeWidth = if (isMajor) 2.dp.toPx() else 1.dp.toPx()
                            )
                        }
                        val markerX = pad + usableWidth * fraction
                        drawCircle(
                            color = markerColor,
                            radius = 7.dp.toPx(),
                            center = Offset(markerX, y)
                        )
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        for (tick in safeStart..safeEnd) {
                            Box(contentAlignment = Alignment.Center) {
                                MathExpressionText(
                                    expression = tick.toString(),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    style = MaterialTheme.typography.labelSmall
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
fun DecimalRoundingDiagram(
    original: String,
    rounded: String,
    targetPlaceLabel: String,
    decidingDigit: Int,
    modifier: Modifier = Modifier
) {
    val roundsUp = decidingDigit >= 5
    val accent = if (roundsUp) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiary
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
                    text = "تقریب تا جایگاه $targetPlaceLabel",
                    style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                com.r.m.f.r.core.components.MathTypeset(
                    expression = "$original ≈ $rounded",
                    color = accent
                )
            }
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(26.dp)
                ) {
                    val pad = 12.dp.toPx()
                    val y = size.height / 2f
                    val usable = (size.width - pad * 2f).coerceAtLeast(1f)
                    drawLine(accent.copy(alpha = 0.25f), Offset(pad, y), Offset(size.width - pad, y), strokeWidth = 6.dp.toPx())
                    val midX = pad + usable * 0.5f
                    drawLine(accent, Offset(midX, 2.dp.toPx()), Offset(midX, size.height - 2.dp.toPx()), strokeWidth = 2.dp.toPx())
                    val digitFrac = (decidingDigit.coerceIn(0, 9) / 9f)
                    val dx = pad + usable * digitFrac
                    drawCircle(color = accent, radius = 7.dp.toPx(), center = Offset(dx, y))
                }
            }
            Text(
                text = if (roundsUp) {
                    "رقم تصمیم‌گیرنده $decidingDigit است (۵ یا بیشتر) ← یک واحد به جایگاه $targetPlaceLabel اضافه می‌شود."
                } else {
                    "رقم تصمیم‌گیرنده $decidingDigit است (کمتر از ۵) ← رقم جایگاه $targetPlaceLabel ثابت می‌ماند."
                },
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
