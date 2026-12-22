package com.r.m.f.r.feature.learning.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.design.Spacing

@Composable
fun RatioBarDiagram(
    left: Int,
    right: Int,
    leftLabel: String,
    rightLabel: String,
    modifier: Modifier = Modifier
) {
    val safeLeft = left.coerceAtLeast(1)
    val safeRight = right.coerceAtLeast(1)
    val maxVal = maxOf(safeLeft, safeRight).toFloat()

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
                    text = "نمودار مقایسه نسبت",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                MathExpressionText(
                    expression = "$left : $right",
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                )
            }

            RatioSingleBar(
                label = leftLabel,
                value = left,
                fraction = (safeLeft / maxVal).coerceIn(0.08f, 1f),
                barColor = MaterialTheme.colorScheme.primary
            )
            RatioSingleBar(
                label = rightLabel,
                value = right,
                fraction = (safeRight / maxVal).coerceIn(0.08f, 1f),
                barColor = MaterialTheme.colorScheme.secondary
            )
        }
    }
}

@Composable
private fun RatioSingleBar(
    label: String,
    value: Int,
    fraction: Float,
    barColor: androidx.compose.ui.graphics.Color
) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            MathExpressionText(
                expression = value.toString(),
                color = MaterialTheme.colorScheme.onSurface,
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold)
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(14.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(MaterialTheme.colorScheme.surfaceContainerHigh)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction)
                    .height(14.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(barColor)
            )
        }
    }
}

@Composable
fun ProportionTableDiagram(
    topHeader: String,
    bottomHeader: String,
    columns: List<Pair<String, String>>,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(Spacing.sm)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = topHeader,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.weight(1.4f)
                )
                columns.forEach { (top, _) ->
                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        MathExpressionText(
                            expression = top,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }
                }
            }
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 8.dp),
                color = MaterialTheme.colorScheme.outlineVariant
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = bottomHeader,
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1.4f),
                    textAlign = TextAlign.Start
                )
                columns.forEach { (_, bottom) ->
                    Box(
                        modifier = Modifier.weight(1f),
                        contentAlignment = Alignment.Center
                    ) {
                        MathExpressionText(
                            expression = bottom,
                            color = MaterialTheme.colorScheme.primary,
                            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun InverseProportionDiagram(
    workers1: Int,
    days1: Int,
    workers2: Int,
    days2: Int,
    label: String = "",
    modifier: Modifier = Modifier
) {
    val safeW1 = workers1.coerceAtLeast(1)
    val safeD1 = days1.coerceAtLeast(1)
    val safeW2 = workers2.coerceAtLeast(1)
    val safeD2 = days2.coerceAtLeast(1)
    val totalWork = safeW1 * safeD1
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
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
                text = label.ifBlank { "نمودار تناسب معکوس (حاصل‌ضرب ثابت)" },
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            androidx.compose.runtime.CompositionLocalProvider(
                androidx.compose.ui.platform.LocalLayoutDirection provides androidx.compose.ui.unit.LayoutDirection.Ltr
            ) {
                androidx.compose.foundation.Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(82.dp)
                ) {
                    val maxDays = maxOf(safeD1, safeD2).toFloat()
                    val pad = 8.dp.toPx()
                    val barH = 22.dp.toPx()
                    val row1Y = 10.dp.toPx()
                    val row2Y = row1Y + barH + 18.dp.toPx()
                    val usableW = (size.width - pad * 2).coerceAtLeast(10f)

                    drawRoundRect(
                        color = track,
                        topLeft = androidx.compose.ui.geometry.Offset(pad, row1Y),
                        size = androidx.compose.ui.geometry.Size(usableW, barH),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(6.dp.toPx())
                    )
                    drawRoundRect(
                        color = primary,
                        topLeft = androidx.compose.ui.geometry.Offset(pad, row1Y),
                        size = androidx.compose.ui.geometry.Size(usableW * (safeD1 / maxDays), barH),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(6.dp.toPx())
                    )
                    drawRoundRect(
                        color = track,
                        topLeft = androidx.compose.ui.geometry.Offset(pad, row2Y),
                        size = androidx.compose.ui.geometry.Size(usableW, barH),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(6.dp.toPx())
                    )
                    drawRoundRect(
                        color = secondary,
                        topLeft = androidx.compose.ui.geometry.Offset(pad, row2Y),
                        size = androidx.compose.ui.geometry.Size(usableW * (safeD2 / maxDays), barH),
                        cornerRadius = androidx.compose.ui.geometry.CornerRadius(6.dp.toPx())
                    )
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = com.r.m.f.r.core.settings.NumberFormatter.formatDigits("$safeW1 نفر ← $safeD1 روز", style),
                    style = MaterialTheme.typography.labelMedium,
                    color = primary
                )
                Text(
                    text = com.r.m.f.r.core.settings.NumberFormatter.formatDigits("$safeW2 نفر ← $safeD2 روز", style),
                    style = MaterialTheme.typography.labelMedium,
                    color = secondary
                )
            }
            Text(
                text = com.r.m.f.r.core.settings.NumberFormatter.formatDigits(
                    "حاصل‌ضرب ثابت (حجم کل کار): $safeW1 × $safeD1 = $safeW2 × $safeD2 = $totalWork",
                    style
                ),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun ScaleMapDiagram(
    mapCm: Int,
    realMeters: Int,
    scalePerCm: Int,
    label: String = "",
    modifier: Modifier = Modifier
) {
    val safeCm = mapCm.coerceIn(1, 12)
    val primary = MaterialTheme.colorScheme.primary
    val onSurfaceVar = MaterialTheme.colorScheme.onSurfaceVariant
    val secondary = MaterialTheme.colorScheme.secondary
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
                text = label.ifBlank { "مقیاس و فاصلهٔ روی نقشه" },
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                color = onSurfaceVar
            )
            androidx.compose.runtime.CompositionLocalProvider(
                androidx.compose.ui.platform.LocalLayoutDirection provides androidx.compose.ui.unit.LayoutDirection.Ltr
            ) {
                androidx.compose.foundation.Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                ) {
                    val pad = 14.dp.toPx()
                    val y = size.height * 0.55f
                    val span = (size.width - pad * 2).coerceAtLeast(10f)
                    val step = span / safeCm

                    // Ruler base line
                    drawLine(
                        color = onSurfaceVar.copy(alpha = 0.5f),
                        start = androidx.compose.ui.geometry.Offset(pad, y),
                        end = androidx.compose.ui.geometry.Offset(pad + span, y),
                        strokeWidth = 2.dp.toPx()
                    )
                    // Highlighted segment
                    drawLine(
                        color = primary,
                        start = androidx.compose.ui.geometry.Offset(pad, y),
                        end = androidx.compose.ui.geometry.Offset(pad + span, y),
                        strokeWidth = 5.dp.toPx()
                    )
                    for (i in 0..safeCm) {
                        val x = pad + i * step
                        val tickH = if (i == 0 || i == safeCm) 16.dp.toPx() else 9.dp.toPx()
                        drawLine(
                            color = if (i == 0 || i == safeCm) secondary else primary,
                            start = androidx.compose.ui.geometry.Offset(x, y - tickH / 2),
                            end = androidx.compose.ui.geometry.Offset(x, y + tickH / 2),
                            strokeWidth = if (i == 0 || i == safeCm) 3.dp.toPx() else 1.5.dp.toPx()
                        )
                    }
                    drawCircle(color = secondary, radius = 5.dp.toPx(), center = androidx.compose.ui.geometry.Offset(pad, y))
                    drawCircle(color = secondary, radius = 5.dp.toPx(), center = androidx.compose.ui.geometry.Offset(pad + span, y))
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = com.r.m.f.r.core.settings.NumberFormatter.formatDigits("روی نقشه: $safeCm سانتی‌متر", style),
                    style = MaterialTheme.typography.labelMedium,
                    color = primary
                )
                Text(
                    text = com.r.m.f.r.core.settings.NumberFormatter.formatDigits("واقعیت: $realMeters متر", style),
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = secondary
                )
            }
            Text(
                text = com.r.m.f.r.core.settings.NumberFormatter.formatDigits("مقیاس: هر ۱ سانتی‌متر = $scalePerCm متر واقعی", style),
                style = MaterialTheme.typography.bodySmall,
                color = onSurfaceVar
            )
        }
    }
}

