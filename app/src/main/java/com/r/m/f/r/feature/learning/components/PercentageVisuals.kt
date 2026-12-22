package com.r.m.f.r.feature.learning.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.design.Spacing
import kotlin.math.roundToInt

@Composable
fun PercentageGridDiagram(
    percent: Float,
    label: String? = null,
    modifier: Modifier = Modifier
) {
    val clamped = percent.coerceIn(0f, 100f)
    val filledCells = clamped.roundToInt().coerceIn(0, 100)
    val filledColor = MaterialTheme.colorScheme.primary
    val emptyColor = MaterialTheme.colorScheme.surfaceContainerHigh

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.sm),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = label ?: "شبکه ۱۰۰ تایی درصد",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                MathExpressionText(
                    expression = "${clamped.roundToInt()}%",
                    color = filledColor,
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                )
            }

            // Progress bar companion
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(emptyColor)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth((clamped / 100f).coerceIn(0f, 1f))
                        .height(10.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(filledColor)
                )
            }

            // 10×10 shaded square grid
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Canvas(
                    modifier = Modifier
                        .widthIn(max = 220.dp)
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .padding(top = 4.dp)
                ) {
                    val count = 10
                    val gap = 2.5.dp.toPx()
                    val cellW = (size.width - gap * (count - 1)) / count
                    val cellH = (size.height - gap * (count - 1)) / count
                    val radius = CornerRadius(3.dp.toPx(), 3.dp.toPx())
                    for (idx in 0 until 100) {
                        val row = idx / count
                        val col = idx % count
                        val x = col * (cellW + gap)
                        val y = row * (cellH + gap)
                        drawRoundRect(
                            color = if (idx < filledCells) filledColor else emptyColor,
                            topLeft = Offset(x, y),
                            size = Size(cellW, cellH),
                            cornerRadius = radius
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PercentPieChartDiagram(
    slices: List<Pair<String, Int>>,
    label: String = "",
    modifier: Modifier = Modifier
) {
    val safeSlices = if (slices.isEmpty()) listOf("بخش ۱" to 100) else slices
    val total = safeSlices.sumOf { it.second.coerceAtLeast(0) }.coerceAtLeast(1)
    val palette = listOf(
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.secondary,
        MaterialTheme.colorScheme.tertiary,
        MaterialTheme.colorScheme.error,
        MaterialTheme.colorScheme.primaryContainer
    )
    val dividerColor = MaterialTheme.colorScheme.surface
    val style = com.r.m.f.r.core.theme.LocalNumberStyle.current

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.sm),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label.ifBlank { "نمودار دایره‌ای درصدها (مجموع ۳۶۰°)" },
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.fillMaxWidth()
            )
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Canvas(
                    modifier = Modifier
                        .widthIn(max = 176.dp)
                        .fillMaxWidth()
                        .aspectRatio(1f)
                ) {
                    val stroke = androidx.compose.ui.graphics.drawscope.Stroke(width = 2.dp.toPx())
                    var startAngle = -90f
                    safeSlices.forEachIndexed { idx, (_, value) ->
                        val v = value.coerceAtLeast(0)
                        val sweep = (v.toFloat() / total.toFloat()) * 360f
                        if (sweep > 0f) {
                            drawArc(
                                color = palette[idx % palette.size],
                                startAngle = startAngle,
                                sweepAngle = sweep,
                                useCenter = true
                            )
                            drawArc(
                                color = dividerColor,
                                startAngle = startAngle,
                                sweepAngle = sweep,
                                useCenter = true,
                                style = stroke
                            )
                            startAngle += sweep
                        }
                    }
                }
            }
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                safeSlices.forEachIndexed { idx, (name, value) ->
                    val pct = (value.coerceAtLeast(0) * 100f / total).roundToInt()
                    val deg = (value.coerceAtLeast(0) * 360f / total).roundToInt()
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .widthIn(min = 12.dp)
                                    .height(12.dp)
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(palette[idx % palette.size])
                            )
                            Text(
                                text = name,
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        Text(
                            text = com.r.m.f.r.core.settings.NumberFormatter.formatDigits("$pct٪  ($deg°)", style),
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun PercentChangeBarDiagram(
    oldValue: Int,
    newValue: Int,
    label: String = "",
    modifier: Modifier = Modifier
) {
    val safeOld = oldValue.coerceAtLeast(1)
    val safeNew = newValue.coerceAtLeast(0)
    val maxVal = maxOf(safeOld, safeNew, 1).toFloat()
    val diff = safeNew - safeOld
    val pctChange = ((diff * 100f) / safeOld).roundToInt()
    val isIncrease = diff >= 0
    val oldColor = MaterialTheme.colorScheme.outline
    val newColor = if (isIncrease) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
    val track = MaterialTheme.colorScheme.surfaceContainerHigh
    val style = com.r.m.f.r.core.theme.LocalNumberStyle.current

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
                text = label.ifBlank { "مقایسه مقدار اولیه و نهایی" },
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp)
                ) {
                    val pad = 4.dp.toPx()
                    val barH = 20.dp.toPx()
                    val usableW = (size.width - pad * 2).coerceAtLeast(10f)
                    val y1 = 6.dp.toPx()
                    val y2 = y1 + barH + 12.dp.toPx()
                    val radius = CornerRadius(6.dp.toPx())

                    drawRoundRect(color = track, topLeft = Offset(pad, y1), size = Size(usableW, barH), cornerRadius = radius)
                    drawRoundRect(color = oldColor, topLeft = Offset(pad, y1), size = Size(usableW * (safeOld / maxVal), barH), cornerRadius = radius)

                    drawRoundRect(color = track, topLeft = Offset(pad, y2), size = Size(usableW, barH), cornerRadius = radius)
                    drawRoundRect(color = newColor, topLeft = Offset(pad, y2), size = Size(usableW * (safeNew / maxVal), barH), cornerRadius = radius)
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = com.r.m.f.r.core.settings.NumberFormatter.formatDigits("اولیه: $safeOld", style),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = com.r.m.f.r.core.settings.NumberFormatter.formatDigits(
                        "نهایی: $safeNew (${if (isIncrease) "+" else ""}$pctChange٪)",
                        style
                    ),
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = newColor
                )
            }
        }
    }
}

