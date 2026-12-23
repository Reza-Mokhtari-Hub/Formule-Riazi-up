package com.r.m.f.r.feature.learning.tools

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.MathTypeset
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.components.TreeDiagramView
import kotlin.math.min
import kotlin.math.roundToInt

@Composable
fun GapFillG4TransformationsTools() {
    val numberStyle = LocalNumberStyle.current
    var mode by remember { mutableIntStateOf(0) }
    var px by remember { mutableIntStateOf(2) }
    var py by remember { mutableIntStateOf(1) }
    var dx by remember { mutableIntStateOf(2) }
    var dy by remember { mutableIntStateOf(2) }
    var k by remember { mutableIntStateOf(2) }

    val modes = listOf("انتقال", "بازتاب محور x", "بازتاب محور y", "دوران ۹۰°", "دوران ۱۸۰°", "تجانس")
    val (qx, qy) = when (mode) {
        0 -> (px + dx) to (py + dy)
        1 -> px to -py
        2 -> -px to py
        3 -> -py to px
        4 -> -px to -py
        else -> (px * k) to (py * k)
    }

    val gridColor = MaterialTheme.colorScheme.outlineVariant
    val axisColor = MaterialTheme.colorScheme.onSurfaceVariant
    val origColor = MaterialTheme.colorScheme.primary
    val imgColor = MaterialTheme.colorScheme.tertiary

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Text(
                text = "آزمایشگاه لمسی تبدیل‌های هندسی",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "نقطه اصلی را روی صفحه بکش یا با دکمه‌ها جابه‌جا کن:",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Canvas(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(210.dp)
                    .pointerInput(Unit) {
                        detectDragGestures { change, _ ->
                            change.consume()
                            val range = 6
                            val step = min(size.width, size.height) / (range * 2f + 1.5f)
                            val cx = size.width / 2f
                            val cy = size.height / 2f
                            px = ((change.position.x - cx) / step).roundToInt().coerceIn(-5, 5)
                            py = ((cy - change.position.y) / step).roundToInt().coerceIn(-5, 5)
                        }
                    }
                    .testTag("g4_transform_canvas")
            ) {
                val range = 6
                val step = min(size.width, size.height) / (range * 2f + 1.5f)
                val cx = size.width / 2f
                val cy = size.height / 2f
                for (i in -range..range) {
                    drawLine(gridColor, Offset(cx + i * step, cy - range * step), Offset(cx + i * step, cy + range * step), 1f)
                    drawLine(gridColor, Offset(cx - range * step, cy - i * step), Offset(cx + range * step, cy - i * step), 1f)
                }
                drawLine(axisColor, Offset(cx - range * step, cy), Offset(cx + range * step, cy), 2.5f)
                drawLine(axisColor, Offset(cx, cy - range * step), Offset(cx, cy + range * step), 2.5f)

                val p = Offset(cx + px * step, cy - py * step)
                val q = Offset(cx + qx.coerceIn(-range, range) * step, cy - qy.coerceIn(-range, range) * step)
                // Draw small triangle anchored at P and transformed triangle anchored at Q
                drawLine(origColor, p, Offset(cx + (px + 1).coerceIn(-range, range) * step, cy - py * step), 3f)
                drawLine(imgColor.copy(alpha = 0.65f), p, q, 2.5f)
                drawCircle(origColor, 11f, p)
                drawCircle(imgColor, 11f, q)
                drawCircle(Color.White, 4f, q)
            }
            MathTypeset(expression = "($px , $py) ⇐ ($qx , $qy)")
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                modes.take(3).forEachIndexed { i, lbl ->
                    FilterChip(
                        selected = mode == i,
                        onClick = { mode = i },
                        label = { Text(lbl) },
                        modifier = Modifier.heightIn(min = 48.dp)
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                modes.drop(3).forEachIndexed { idx, lbl ->
                    val i = idx + 3
                    FilterChip(
                        selected = mode == i,
                        onClick = { mode = i },
                        label = { Text(lbl) },
                        modifier = Modifier.heightIn(min = 48.dp)
                    )
                }
            }
            if (mode == 0) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(onClick = { dx = (dx - 1).coerceAtLeast(-4) }, modifier = Modifier.weight(1f).heightIn(min = 48.dp)) { Text("چپ") }
                    Button(onClick = { dx = (dx + 1).coerceAtMost(4) }, modifier = Modifier.weight(1f).heightIn(min = 48.dp)) { Text("راست") }
                    OutlinedButton(onClick = { dy = (dy - 1).coerceAtLeast(-4) }, modifier = Modifier.weight(1f).heightIn(min = 48.dp)) { Text("پایین") }
                    Button(onClick = { dy = (dy + 1).coerceAtMost(4) }, modifier = Modifier.weight(1f).heightIn(min = 48.dp)) { Text("بالا") }
                }
            } else if (mode == 5) {
                Text(
                    text = NumberFormatter.formatDigits("نسبت تجانس: $k — نسبت مساحت: ${k * k} برابر", numberStyle),
                    style = MaterialTheme.typography.labelLarge
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(2, 3).forEach { factor ->
                        FilterChip(
                            selected = k == factor,
                            onClick = { k = factor },
                            label = { Text(NumberFormatter.formatDigits("نسبت $factor", numberStyle)) },
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun GapFillG5CountingTools() {
    val numberStyle = LocalNumberStyle.current
    var branchA by remember { mutableIntStateOf(2) }
    var branchB by remember { mutableIntStateOf(3) }
    val total = branchA * branchB

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Column(
                modifier = Modifier.padding(Spacing.md),
                verticalArrangement = Arrangement.spacedBy(Spacing.sm)
            ) {
                Text(
                    text = "سازندهٔ نمودار درختی و اصل ضرب",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
                TreeDiagramView(
                    VisualSpec.TreeDiagramSpec(
                        branchA = branchA,
                        branchB = branchB,
                        labelA = "گام ۱",
                        labelB = "گام ۲",
                        caption = "$branchA × $branchB = $total حالت در فضای نمونه"
                    )
                )
                MathTypeset(expression = "n(S) = $branchA × $branchB = $total  ،  احتمال هر مسیر = {frac:1|$total}")
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(NumberFormatter.formatDigits("شاخه‌های گام اول: $branchA", numberStyle))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { branchA = (branchA - 1).coerceAtLeast(1) }, modifier = Modifier.heightIn(min = 48.dp)) { Text("−") }
                        Button(onClick = { branchA = (branchA + 1).coerceAtMost(5) }, modifier = Modifier.heightIn(min = 48.dp)) { Text("+") }
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(NumberFormatter.formatDigits("شاخه‌های گام دوم: $branchB", numberStyle))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { branchB = (branchB - 1).coerceAtLeast(1) }, modifier = Modifier.heightIn(min = 48.dp)) { Text("−") }
                        Button(onClick = { branchB = (branchB + 1).coerceAtMost(4) }, modifier = Modifier.heightIn(min = 48.dp)) { Text("+") }
                    }
                }
            }
        }
    }
}
