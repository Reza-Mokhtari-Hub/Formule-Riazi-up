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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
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
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin

@Composable
private fun PrimaryDiagramFrame(
    title: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.sm),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (title.isNotBlank()) {
                val numberStyle = LocalNumberStyle.current
                Text(
                    text = NumberFormatter.formatDigits(title, numberStyle),
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )
            }
            content()
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ObjectGroupCountDiagram(
    spec: VisualSpec.ObjectGroupCountSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val safeCount = spec.count.coerceIn(0, 100)
    val safeGroupSize = spec.groupSize.coerceIn(1, 20)
    val fullGroups = safeCount / safeGroupSize
    val remainder = safeCount % safeGroupSize
    val primaryColor = MaterialTheme.colorScheme.primary
    val tertiaryColor = MaterialTheme.colorScheme.tertiary
    val groupBg = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
    val remBg = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f)

    PrimaryDiagramFrame(
        title = spec.label.ifBlank { "شمارش دسته‌ای ($safeCount تا)" },
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                repeat(fullGroups) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = groupBg,
                        border = BorderStroke(1.5.dp, primaryColor.copy(alpha = 0.6f))
                    ) {
                        Column(
                            modifier = Modifier.padding(6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            MiniObjectGrid(
                                count = safeGroupSize,
                                itemKind = spec.itemKind,
                                tint = primaryColor
                            )
                            Text(
                                text = NumberFormatter.formatInt(safeGroupSize, numberStyle),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = primaryColor
                            )
                        }
                    }
                }
                if (remainder > 0) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = remBg,
                        border = BorderStroke(1.5.dp, tertiaryColor.copy(alpha = 0.7f))
                    ) {
                        Column(
                            modifier = Modifier.padding(6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            MiniObjectGrid(
                                count = remainder,
                                itemKind = spec.itemKind,
                                tint = tertiaryColor
                            )
                            Text(
                                text = NumberFormatter.formatInt(remainder, numberStyle),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = tertiaryColor
                            )
                        }
                    }
                }
            }
        }
        val summary = if (fullGroups > 0 && remainder > 0) {
            "$fullGroups دستهٔ ${safeGroupSize}تایی و $remainder دانه = $safeCount"
        } else if (fullGroups > 0) {
            "$fullGroups دستهٔ ${safeGroupSize}تایی = $safeCount"
        } else {
            "$remainder دانه"
        }
        Text(
            text = NumberFormatter.formatDigits(summary, numberStyle),
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
private fun MiniObjectGrid(count: Int, itemKind: String, tint: Color) {
    val cols = when {
        count <= 5 -> count.coerceAtLeast(1)
        count <= 10 -> 5
        else -> 5
    }
    val rows = (count + cols - 1) / cols
    val cellDp = 15.dp
    Canvas(
        modifier = Modifier
            .width(cellDp * cols)
            .height(cellDp * rows)
    ) {
        val step = size.width / cols.toFloat()
        val r = step * 0.34f
        for (i in 0 until count) {
            val row = i / cols
            val col = i % cols
            val cx = col * step + step / 2f
            val cy = row * step + step / 2f
            when (itemKind) {
                "star" -> {
                    val path = Path()
                    for (p in 0 until 10) {
                        val angle = (-PI / 2.0) + p * (PI / 5.0)
                        val rad = if (p % 2 == 0) r * 1.15f else r * 0.48f
                        val px = cx + (cos(angle) * rad).toFloat()
                        val py = cy + (sin(angle) * rad).toFloat()
                        if (p == 0) path.moveTo(px, py) else path.lineTo(px, py)
                    }
                    path.close()
                    drawPath(path, color = tint)
                }
                "square" -> {
                    drawRoundRect(
                        color = tint,
                        topLeft = Offset(cx - r, cy - r),
                        size = Size(r * 2f, r * 2f),
                        cornerRadius = CornerRadius(r * 0.25f)
                    )
                }
                else -> {
                    drawCircle(color = tint, radius = r, center = Offset(cx, cy))
                }
            }
        }
    }
}

@Composable
fun TenBlocksDiagram(
    spec: VisualSpec.TenBlocksSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val hundreds = spec.hundreds.coerceIn(0, 4)
    val tens = spec.tens.coerceIn(0, 12)
    val ones = spec.ones.coerceIn(0, 12)
    val total = hundreds * 100 + tens * 10 + ones
    val hundredColor = MaterialTheme.colorScheme.tertiary
    val tenColor = MaterialTheme.colorScheme.primary
    val oneColor = semantic.success

    PrimaryDiagramFrame(
        title = spec.label.ifBlank { "نمایش ارزش مکانی عدد $total" },
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.Bottom
            ) {
                if (hundreds > 0) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                            repeat(hundreds) {
                                Canvas(modifier = Modifier.size(44.dp)) {
                                    drawRoundRect(
                                        color = hundredColor.copy(alpha = 0.85f),
                                        size = size,
                                        cornerRadius = CornerRadius(4.dp.toPx())
                                    )
                                    val step = size.width / 10f
                                    for (i in 1 until 10) {
                                        drawLine(
                                            Color.White.copy(alpha = 0.45f),
                                            Offset(i * step, 0f),
                                            Offset(i * step, size.height),
                                            strokeWidth = 0.8f
                                        )
                                        drawLine(
                                            Color.White.copy(alpha = 0.45f),
                                            Offset(0f, i * step),
                                            Offset(size.width, i * step),
                                            strokeWidth = 0.8f
                                        )
                                    }
                                }
                            }
                        }
                        Text(
                            text = NumberFormatter.formatDigits("$hundreds صدتایی", numberStyle),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = hundredColor
                        )
                    }
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                        verticalAlignment = Alignment.Bottom
                    ) {
                        if (tens == 0) {
                            Box(
                                modifier = Modifier
                                    .height(44.dp)
                                    .width(18.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text("۰", color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        } else {
                            repeat(tens.coerceAtMost(9)) {
                                Canvas(
                                    modifier = Modifier
                                        .width(12.dp)
                                        .height(64.dp)
                                ) {
                                    drawRoundRect(
                                        color = tenColor,
                                        size = size,
                                        cornerRadius = CornerRadius(3.dp.toPx())
                                    )
                                    val step = size.height / 10f
                                    for (i in 1 until 10) {
                                        drawLine(
                                            Color.White.copy(alpha = 0.55f),
                                            Offset(0f, i * step),
                                            Offset(size.width, i * step),
                                            strokeWidth = 1f
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Text(
                        text = NumberFormatter.formatDigits("$tens دهتایی", numberStyle),
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = tenColor
                    )
                }

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    if (ones == 0) {
                        Box(
                            modifier = Modifier
                                .height(44.dp)
                                .width(18.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("۰", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    } else {
                        val rows = (ones + 2) / 3
                        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            for (r in 0 until rows) {
                                Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                                    val inRow = min(3, ones - r * 3)
                                    repeat(inRow) {
                                        Box(
                                            modifier = Modifier
                                                .size(12.dp)
                                                .clip(RoundedCornerShape(3.dp))
                                                .background(oneColor)
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Text(
                        text = NumberFormatter.formatDigits("$ones یکی", numberStyle),
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = oneColor
                    )
                }
            }
        }
        val expanded = buildList {
            if (hundreds > 0) add("${hundreds * 100}")
            if (tens > 0 || hundreds > 0) add("${tens * 10}")
            add("$ones")
        }.joinToString(" + ")
        Text(
            text = NumberFormatter.formatDigits("$expanded = $total", numberStyle),
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@Composable
fun FrogHopLineDiagram(
    spec: VisualSpec.FrogHopLineSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val axisColor = MaterialTheme.colorScheme.onSurfaceVariant
    val hopColor = if (spec.step >= 0) semantic.success else MaterialTheme.colorScheme.error
    val startColor = MaterialTheme.colorScheme.primary
    val endVal = spec.start + spec.step * spec.hops
    val minVal = minOf(0, spec.start, endVal)
    val maxVal = maxOf(spec.maxVal, spec.start, endVal, minVal + 5)
    val span = (maxVal - minVal).coerceAtLeast(1)

    PrimaryDiagramFrame(
        title = spec.label.ifBlank { "پرش روی محور اعداد" },
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(82.dp)
                        .padding(horizontal = 8.dp)
                ) {
                    val left = 12f
                    val right = size.width - 12f
                    val w = (right - left).coerceAtLeast(1f)
                    val axisY = size.height * 0.72f

                    fun xOf(v: Int): Float = left + ((v - minVal).toFloat() / span.toFloat()) * w

                    // Main axis
                    drawLine(
                        color = axisColor,
                        start = Offset(left, axisY),
                        end = Offset(right, axisY),
                        strokeWidth = 3f
                    )

                    // Ticks
                    val tickStep = when {
                        span <= 20 -> 1
                        span <= 40 -> 5
                        else -> 10
                    }
                    var t = minVal
                    while (t <= maxVal) {
                        val tx = xOf(t)
                        drawLine(
                            color = axisColor,
                            start = Offset(tx, axisY - 6f),
                            end = Offset(tx, axisY + 6f),
                            strokeWidth = 2f
                        )
                        t += tickStep
                    }

                    // Hop arcs
                    val arcCount = spec.hops.coerceIn(0, 12)
                    for (i in 0 until arcCount) {
                        val v0 = spec.start + i * spec.step
                        val v1 = v0 + spec.step
                        val x0 = xOf(v0)
                        val x1 = xOf(v1)
                        val midX = (x0 + x1) / 2f
                        val arcHeight = min(size.height * 0.56f, 18f + kotlin.math.abs(x1 - x0) * 0.45f)
                        val path = Path().apply {
                            moveTo(x0, axisY - 4f)
                            quadraticTo(midX, axisY - arcHeight * 1.4f, x1, axisY - 4f)
                        }
                        drawPath(path, color = hopColor, style = Stroke(width = 3.5f))
                        // Landing dot
                        drawCircle(
                            color = hopColor,
                            radius = 5f,
                            center = Offset(x1, axisY)
                        )
                    }

                    // Start dot
                    drawCircle(
                        color = startColor,
                        radius = 7f,
                        center = Offset(xOf(spec.start), axisY)
                    )
                }

                val stepSign = if (spec.step >= 0) "+" else ""
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = NumberFormatter.formatInt(minVal, numberStyle),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = NumberFormatter.formatDigits(
                            "شروع: ${spec.start} | ${spec.hops} پرش ${stepSign}${spec.step}تایی → $endVal",
                            numberStyle
                        ),
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = hopColor
                    )
                    Text(
                        text = NumberFormatter.formatInt(maxVal, numberStyle),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun ColumnArithmeticDiagram(
    spec: VisualSpec.ColumnArithmeticSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val isAdd = spec.operator == "+"
    val result = if (isAdd) spec.top + spec.bottom else (spec.top - spec.bottom)
    val maxDigits = maxOf(
        spec.top.toString().length,
        spec.bottom.toString().length,
        kotlin.math.abs(result).toString().length
    ).coerceIn(2, 4)

    val carries = IntArray(maxDigits + 1)
    if (spec.showCarryBorrow && isAdd) {
        var c = 0
        var a = spec.top
        var b = spec.bottom
        for (i in 0 until maxDigits) {
            val s = (a % 10) + (b % 10) + c
            c = s / 10
            if (i + 1 < carries.size) carries[i + 1] = c
            a /= 10
            b /= 10
        }
    }
    val borrows = BooleanArray(maxDigits)
    if (spec.showCarryBorrow && !isAdd && spec.top >= spec.bottom) {
        var br = 0
        var a = spec.top
        var b = spec.bottom
        for (i in 0 until maxDigits) {
            val da = (a % 10) - br
            val db = b % 10
            if (da < db) {
                br = 1
                if (i + 1 < borrows.size) borrows[i + 1] = true
            } else {
                br = 0
            }
            a /= 10
            b /= 10
        }
    }

    val topStr = spec.top.toString().padStart(maxDigits, ' ')
    val botStr = spec.bottom.toString().padStart(maxDigits, ' ')
    val resStr = result.toString().padStart(maxDigits, ' ')
    val placeNames = listOf("یکان", "دهگان", "صدگان", "هزارگان")

    PrimaryDiagramFrame(
        title = spec.label.ifBlank { "محاسبهٔ ستونی" },
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                // Place value headers
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(modifier = Modifier.width(24.dp))
                    for (idx in maxDigits - 1 downTo 0) {
                        Text(
                            text = placeNames.getOrElse(idx) { "" },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.width(34.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }
                // Carry / Borrow row
                if (spec.showCarryBorrow) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Box(modifier = Modifier.width(24.dp))
                        for (idx in maxDigits - 1 downTo 0) {
                            val badge = when {
                                isAdd && carries[idx] > 0 -> "+${NumberFormatter.formatInt(carries[idx], numberStyle)}"
                                !isAdd && borrows[idx] -> "قرض"
                                else -> ""
                            }
                            Text(
                                text = badge,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = if (isAdd) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.error,
                                modifier = Modifier.width(34.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }
                // Top number
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(modifier = Modifier.width(24.dp))
                    topStr.forEach { ch ->
                        Text(
                            text = if (ch == ' ') "" else NumberFormatter.formatDigits(ch.toString(), numberStyle),
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.width(34.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }
                // Operator + bottom number
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isAdd) "+" else "−",
                        style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.width(24.dp),
                        textAlign = TextAlign.Center
                    )
                    botStr.forEach { ch ->
                        Text(
                            text = if (ch == ' ') "" else NumberFormatter.formatDigits(ch.toString(), numberStyle),
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.width(34.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }
                HorizontalDivider(
                    modifier = Modifier
                        .width((24 + maxDigits * 44).dp)
                        .padding(vertical = 2.dp),
                    thickness = 2.dp,
                    color = MaterialTheme.colorScheme.primary
                )
                // Result row
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Box(modifier = Modifier.width(24.dp))
                    resStr.forEach { ch ->
                        Text(
                            text = if (ch == ' ') "" else NumberFormatter.formatDigits(ch.toString(), numberStyle),
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                            color = semantic.success,
                            modifier = Modifier.width(34.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DotArrayDiagram(
    spec: VisualSpec.DotArraySpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val rows = spec.rows.coerceIn(1, 10)
    val cols = spec.cols.coerceIn(1, 10)
    val total = rows * cols
    val palette = listOf(
        MaterialTheme.colorScheme.primary,
        MaterialTheme.colorScheme.tertiary,
        LocalSemanticColors.current.success,
        MaterialTheme.colorScheme.secondary
    )

    PrimaryDiagramFrame(
        title = spec.label.ifBlank { "آرایهٔ $rows در $cols" },
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Column(
                verticalArrangement = Arrangement.spacedBy(6.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                for (r in 0 until rows) {
                    val rowColor = if (spec.highlightGroups) palette[r % palette.size] else palette[0]
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (spec.highlightGroups) rowColor.copy(alpha = 0.14f) else Color.Transparent
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            repeat(cols) {
                                Box(
                                    modifier = Modifier
                                        .size(16.dp)
                                        .clip(CircleShape)
                                        .background(rowColor)
                                )
                            }
                        }
                    }
                }
            }
        }
        Text(
            text = NumberFormatter.formatDigits("$rows ردیف × $cols ستون = $total", numberStyle),
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EqualSharingDiagram(
    spec: VisualSpec.EqualSharingSpec,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val groups = spec.groups.coerceIn(1, 8)
    val total = spec.total.coerceIn(0, 64)
    val each = total / groups
    val rem = total % groups
    val primaryColor = MaterialTheme.colorScheme.primary
    val warnColor = MaterialTheme.colorScheme.tertiary

    PrimaryDiagramFrame(
        title = spec.label.ifBlank { "تقسیم مساوی $total بین $groups دسته" },
        modifier = modifier
    ) {
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                repeat(groups) { g ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                        border = BorderStroke(1.5.dp, primaryColor.copy(alpha = 0.6f))
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = NumberFormatter.formatDigits("دستهٔ ${g + 1}", numberStyle),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = primaryColor
                            )
                            MiniObjectGrid(count = each, itemKind = "circle", tint = primaryColor)
                            Text(
                                text = NumberFormatter.formatInt(each, numberStyle),
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
                if (rem > 0) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                        border = BorderStroke(1.5.dp, warnColor.copy(alpha = 0.7f))
                    ) {
                        Column(
                            modifier = Modifier.padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "باقیمانده",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = warnColor
                            )
                            MiniObjectGrid(count = rem, itemKind = "star", tint = warnColor)
                            Text(
                                text = NumberFormatter.formatInt(rem, numberStyle),
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = warnColor
                            )
                        }
                    }
                }
            }
        }
        val summary = if (rem == 0) {
            "$total ÷ $groups = $each"
        } else {
            "$total ÷ $groups = $each و باقیمانده $rem"
        }
        Text(
            text = NumberFormatter.formatDigits(summary, numberStyle),
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
