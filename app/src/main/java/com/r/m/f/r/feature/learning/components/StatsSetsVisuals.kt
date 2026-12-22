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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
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
import kotlin.math.min

@Composable
private fun StatsSetsFrame(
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
fun FrequencyTableDiagram(
    spec: VisualSpec.FrequencyTableSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val totalCount = spec.rows.sumOf { it.second }.coerceAtLeast(1)
    val primary = MaterialTheme.colorScheme.primary

    StatsSetsFrame(
        title = spec.label.ifBlank { "جدول فراوانی" },
        modifier = modifier
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f))
                        .padding(horizontal = Spacing.sm, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "دسته / داده",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.weight(1.2f)
                    )
                    Text(
                        text = "فراوانی",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.weight(0.9f)
                    )
                    Text(
                        text = "نسبی / تجمعی",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        textAlign = TextAlign.End,
                        modifier = Modifier.weight(1.1f)
                    )
                }
                spec.rows.forEachIndexed { idx, (label, freq, third) ->
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    val pct = (freq * 100) / totalCount
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                if (idx % 2 == 1) MaterialTheme.colorScheme.surfaceContainerLowest
                                else Color.Transparent
                            )
                            .padding(horizontal = Spacing.sm, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = NumberFormatter.formatDigits(label, numberStyle),
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1.2f)
                        )
                        Text(
                            text = NumberFormatter.formatInt(freq, numberStyle),
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                            color = primary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.weight(0.9f)
                        )
                        Text(
                            text = NumberFormatter.formatDigits("$pct٪ ($third)", numberStyle),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.End,
                            modifier = Modifier.weight(1.1f)
                        )
                    }
                }
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f))
                        .padding(horizontal = Spacing.sm, vertical = 5.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "جمع کل",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    Text(
                        text = NumberFormatter.formatDigits("$totalCount (۱۰۰٪)", numberStyle),
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProbabilitySpinnerDiagram(
    spec: VisualSpec.ProbabilitySpinnerSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val palette = listOf(
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.tertiary,
        MaterialTheme.colorScheme.secondary,
        MaterialTheme.colorScheme.error,
        MaterialTheme.colorScheme.primary.copy(alpha = 0.65f),
        MaterialTheme.colorScheme.tertiary.copy(alpha = 0.65f)
    )
    val total = spec.sectors.sumOf { it.second.coerceAtLeast(1) }.coerceAtLeast(1)
    val borderColor = MaterialTheme.colorScheme.surface
    val pointerColor = MaterialTheme.colorScheme.onSurface

    StatsSetsFrame(
        title = spec.label.ifBlank { "گردونه احتمال" },
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            Canvas(modifier = Modifier.size(124.dp)) {
                val diameter = min(size.width, size.height) - 18.dp.toPx()
                val left = (size.width - diameter) / 2f
                val top = (size.height - diameter) / 2f + 4.dp.toPx()
                var startAngle = -90f
                spec.sectors.forEachIndexed { idx, (_, weight) ->
                    val sweep = (weight.coerceAtLeast(1).toFloat() / total.toFloat()) * 360f
                    drawArc(
                        color = palette[idx % palette.size],
                        startAngle = startAngle,
                        sweepAngle = sweep,
                        useCenter = true,
                        topLeft = Offset(left, top),
                        size = Size(diameter, diameter)
                    )
                    drawArc(
                        color = borderColor,
                        startAngle = startAngle,
                        sweepAngle = sweep,
                        useCenter = true,
                        topLeft = Offset(left, top),
                        size = Size(diameter, diameter),
                        style = Stroke(width = 2.dp.toPx())
                    )
                    startAngle += sweep
                }
                val center = Offset(left + diameter / 2f, top + diameter / 2f)
                drawCircle(color = borderColor, radius = 6.dp.toPx(), center = center)
                drawCircle(color = pointerColor, radius = 3.5.dp.toPx(), center = center)
                val arrow = Path().apply {
                    moveTo(center.x, top - 2.dp.toPx())
                    lineTo(center.x - 6.dp.toPx(), top - 11.dp.toPx())
                    lineTo(center.x + 6.dp.toPx(), top - 11.dp.toPx())
                    close()
                }
                drawPath(arrow, color = pointerColor)
            }

            FlowRow(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                spec.sectors.forEachIndexed { idx, (label, weight) ->
                    val pct = (weight.coerceAtLeast(1) * 100) / total
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(palette[idx % palette.size])
                        )
                        Text(
                            text = NumberFormatter.formatDigits("$label: $weight/$total ($pct٪)", numberStyle),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun NumberSystemNestedDiagram(
    spec: VisualSpec.NumberSystemNestedSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val highlight = spec.highlightSystem.uppercase()
    val semantic = LocalSemanticColors.current

    @Composable
    fun boxBorder(sys: String, fallback: Color): BorderStroke =
        if (highlight == sys) BorderStroke(2.5.dp, MaterialTheme.colorScheme.primary)
        else BorderStroke(1.dp, fallback.copy(alpha = 0.6f))

    @Composable
    fun boxBg(sys: String, base: Color): Color =
        if (highlight == sys) MaterialTheme.colorScheme.primaryContainer
        else base

    StatsSetsFrame(
        title = spec.label.ifBlank { "سلسله‌مراتب مجموعه‌های عددی (R = Q ∪ I)" },
        modifier = modifier
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(14.dp),
            color = boxBg("R", MaterialTheme.colorScheme.surfaceContainerHighest),
            border = boxBorder("R", MaterialTheme.colorScheme.outline)
        ) {
            Column(
                modifier = Modifier.padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "R  (اعداد حقیقی)",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (highlight.isNotBlank() && spec.highlightValue.isNotBlank()) {
                        Surface(
                            shape = CircleShape,
                            color = semantic.successContainer
                        ) {
                            Text(
                                text = NumberFormatter.formatDigits("${spec.highlightValue} ∈ $highlight", numberStyle),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = semantic.onSuccessContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        modifier = Modifier.weight(2.2f),
                        shape = RoundedCornerShape(10.dp),
                        color = boxBg("Q", MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)),
                        border = boxBorder("Q", MaterialTheme.colorScheme.secondary)
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "Q  (گویا)",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp),
                                color = boxBg("Z", MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f)),
                                border = boxBorder("Z", MaterialTheme.colorScheme.tertiary)
                            ) {
                                Column(
                                    modifier = Modifier.padding(8.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = "Z  (صحیح: …، 2−، 1−)",
                                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(8.dp),
                                        color = boxBg("W", MaterialTheme.colorScheme.surface),
                                        border = boxBorder("W", MaterialTheme.colorScheme.primary)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(6.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = NumberFormatter.formatDigits("W  (0)", numberStyle),
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = boxBg("N", MaterialTheme.colorScheme.surfaceContainerHigh),
                                                border = boxBorder("N", MaterialTheme.colorScheme.primary)
                                            ) {
                                                Text(
                                                    text = NumberFormatter.formatDigits("N: 1,2,3,…", numberStyle),
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                    color = MaterialTheme.colorScheme.onSurface,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Surface(
                        modifier = Modifier.weight(0.95f),
                        shape = RoundedCornerShape(10.dp),
                        color = boxBg("I", MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f)),
                        border = boxBorder("I", MaterialTheme.colorScheme.error)
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "I (گنگ)",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = NumberFormatter.formatDigits("√2\n√3\n√5\nπ", numberStyle),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SetOperationVennDiagram(
    spec: VisualSpec.SetOperationVennSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val highlightFill = primary.copy(alpha = 0.42f)
    val dimFill = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.55f)
    val op = spec.operation.uppercase()
    val opLabel = when (op) {
        "INTER" -> "اشتراک A ∩ B"
        "DIFF_AB" -> "تفاضل A − B"
        "DIFF_BA" -> "تفاضل B − A"
        else -> "اجتماع A ∪ B"
    }

    StatsSetsFrame(
        title = spec.label.ifBlank { opLabel },
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(132.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.size(width = 250.dp, height = 124.dp)) {
                    val r = 54.dp.toPx()
                    val cy = size.height / 2f + 4.dp.toPx()
                    val cA = Offset(size.width * 0.36f, cy)
                    val cB = Offset(size.width * 0.64f, cy)
                    val pathA = Path().apply {
                        addOval(androidx.compose.ui.geometry.Rect(cA.x - r, cA.y - r, cA.x + r, cA.y + r))
                    }
                    val pathB = Path().apply {
                        addOval(androidx.compose.ui.geometry.Rect(cB.x - r, cB.y - r, cB.x + r, cB.y + r))
                    }

                    // Base circles
                    drawPath(pathA, color = if (op == "UNION" || op == "DIFF_AB") highlightFill else dimFill)
                    drawPath(pathB, color = if (op == "UNION" || op == "DIFF_BA") highlightFill else dimFill)

                    // Intersection region highlight/clear
                    clipPath(pathA) {
                        clipPath(pathB, clipOp = ClipOp.Intersect) {
                            val interColor = when (op) {
                                "UNION", "INTER" -> highlightFill
                                else -> dimFill
                            }
                            drawRect(interColor)
                        }
                    }

                    drawCircle(color = primary, radius = r, center = cA, style = Stroke(width = 2.dp.toPx()))
                    drawCircle(color = tertiary, radius = r, center = cB, style = Stroke(width = 2.dp.toPx()))
                }
                Row(
                    modifier = Modifier.width(226.dp),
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
        Text(
            text = "ناحیه پررنگ: $opLabel",
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
            color = LocalSemanticColors.current.primaryText,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
