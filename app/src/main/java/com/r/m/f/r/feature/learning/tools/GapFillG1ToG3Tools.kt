package com.r.m.f.r.feature.learning.tools

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.MathTypeset
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.components.PizzaFractionDiagram
import com.r.m.f.r.feature.learning.components.UnitCubeCuboidDiagram

@Composable
fun GapFillG1FractionsTools() {
    val numberStyle = LocalNumberStyle.current
    var slices by remember { mutableIntStateOf(4) }
    var shaded by remember { mutableIntStateOf(1) }
    var isBar by remember { mutableStateOf(false) }

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        // Tool 1: Interactive cuttable pizza / fraction bar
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
                    text = "پیتزا و نوار کسر بریدنی",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = !isBar,
                        onClick = { isBar = false },
                        label = { Text("پیتزا") },
                        modifier = Modifier.heightIn(min = 48.dp).testTag("g1_mode_pizza")
                    )
                    FilterChip(
                        selected = isBar,
                        onClick = { isBar = true },
                        label = { Text("نوار کسر") },
                        modifier = Modifier.heightIn(min = 48.dp).testTag("g1_mode_bar")
                    )
                }
                PizzaFractionDiagram(
                    VisualSpec.PizzaFractionSpec(
                        slices = slices,
                        shaded = shaded.coerceAtMost(slices),
                        isBar = isBar,
                        label = "${shaded.coerceAtMost(slices)} بخش از $slices بخش مساوی"
                    )
                )
                MathTypeset(
                    expression = "کسر انتخاب‌شده: {frac:${shaded.coerceAtMost(slices)}|$slices}"
                )
                Text(
                    text = "تعداد برش‌های مساوی (مخرج):",
                    style = MaterialTheme.typography.labelLarge
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            slices = (slices - 1).coerceAtLeast(2)
                            shaded = shaded.coerceAtMost(slices)
                        },
                        modifier = Modifier.weight(1f).heightIn(min = 56.dp).testTag("g1_slice_dec")
                    ) { Text("کمتر (−)") }
                    Button(
                        onClick = { slices = (slices + 1).coerceAtMost(12) },
                        modifier = Modifier.weight(1f).heightIn(min = 56.dp).testTag("g1_slice_inc")
                    ) { Text("برش بیشتر (+)") }
                }
                Text(
                    text = "تعداد برش‌های رنگ‌شده (صورت):",
                    style = MaterialTheme.typography.labelLarge
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { shaded = (shaded - 1).coerceAtLeast(0) },
                        modifier = Modifier.weight(1f).heightIn(min = 56.dp).testTag("g1_shade_dec")
                    ) { Text("برداشتن (−)") }
                    Button(
                        onClick = { shaded = (shaded + 1).coerceAtMost(slices) },
                        modifier = Modifier.weight(1f).heightIn(min = 56.dp).testTag("g1_shade_inc")
                    ) { Text("رنگ کردن (+)") }
                }
            }
        }

        // Tool 2: Interactive fraction-of-a-set explorer
        var totalObjects by remember { mutableIntStateOf(12) }
        var parts by remember { mutableIntStateOf(3) }
        val perGroup = totalObjects / parts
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
                    text = "کسر از یک دستهٔ مهره‌ها",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
                val primary = MaterialTheme.colorScheme.primary
                val neutral = MaterialTheme.colorScheme.surfaceVariant
                val outline = MaterialTheme.colorScheme.outline
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(92.dp)
                        .semantics {
                            contentDescription = NumberFormatter.formatDigits(
                                "$totalObjects مهره در $parts دسته، هر دسته $perGroup مهره",
                                numberStyle
                            )
                        }
                ) {
                    val cols = totalObjects.coerceAtMost(6)
                    val rows = ((totalObjects + cols - 1) / cols).coerceAtLeast(1)
                    val cellW = size.width / cols
                    val cellH = size.height / rows
                    val r = (minOf(cellW, cellH) * 0.34f).coerceAtMost(18f)
                    for (i in 0 until totalObjects) {
                        val row = i / cols
                        val col = i % cols
                        val cx = col * cellW + cellW / 2f
                        val cy = row * cellH + cellH / 2f
                        val fill = if (i < perGroup) primary else neutral
                        drawCircle(color = fill, radius = r, center = Offset(cx, cy))
                        drawCircle(color = outline, radius = r, center = Offset(cx, cy), style = Stroke(2f))
                    }
                }
                MathTypeset(
                    expression = "{frac:1|$parts} از $totalObjects = $totalObjects ÷ $parts = $perGroup"
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(2, 3, 4).forEach { p ->
                        FilterChip(
                            selected = parts == p,
                            onClick = {
                                parts = p
                                totalObjects = when (p) {
                                    2 -> 10
                                    3 -> 12
                                    else -> 12
                                }
                            },
                            label = {
                                Text(NumberFormatter.formatDigits("یک‌${p}ام", numberStyle)
                                    .replace("یک‌2ام", "نصف")
                                    .replace("یک‌3ام", "یک‌سوم")
                                    .replace("یک‌4ام", "یک‌چهارم")
                                    .replace("یک‌۲ام", "نصف")
                                    .replace("یک‌۳ام", "یک‌سوم")
                                    .replace("یک‌۴ام", "یک‌چهارم"))
                            },
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun GapFillG2VolumeTools() {
    val numberStyle = LocalNumberStyle.current
    var length by remember { mutableIntStateOf(3) }
    var width by remember { mutableIntStateOf(2) }
    var height by remember { mutableIntStateOf(2) }
    val layerCount = length * width
    val volume = layerCount * height

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        // Tool 1: Interactive unit-cube cuboid builder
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
                    text = "سازندهٔ مکعب‌مستطیل با مکعب‌های واحد",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
                UnitCubeCuboidDiagram(
                    VisualSpec.UnitCubeCuboidSpec(
                        length = length,
                        width = width,
                        height = height,
                        label = "$height لایهٔ $layerCount تایی = $volume مکعب واحد"
                    )
                )
                MathTypeset(expression = "حجم = $length × $width × $height = $volume")
                DimensionStepperRow("طول (تعداد در ردیف)", length, 1, 5) { length = it }
                DimensionStepperRow("عرض (تعداد ردیف)", width, 1, 4) { width = it }
                DimensionStepperRow("ارتفاع (تعداد لایه)", height, 1, 4) { height = it }
            }
        }

        // Tool 2: Volume vs Capacity converter
        var liters by remember { mutableIntStateOf(2) }
        val cm3 = liters * 1000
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
                    text = "مقایسهٔ حجم و گنجایش (لیتر و سانتی‌متر مکعب)",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
                val fill = MaterialTheme.colorScheme.primary
                val bg = MaterialTheme.colorScheme.surfaceVariant
                val outline = MaterialTheme.colorScheme.outline
                Canvas(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {
                    val ratio = liters / 5f
                    drawRect(color = bg, topLeft = Offset.Zero, size = size)
                    drawRect(color = fill.copy(alpha = 0.8f), topLeft = Offset.Zero, size = Size(size.width * ratio, size.height))
                    drawRect(color = outline, topLeft = Offset.Zero, size = size, style = Stroke(3f))
                }
                Text(
                    text = NumberFormatter.formatDigits(
                        "$liters لیتر = $cm3 میلی‌لیتر = $cm3 سانتی‌متر مکعب",
                        numberStyle
                    ),
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { liters = (liters - 1).coerceAtLeast(1) },
                        modifier = Modifier.weight(1f).heightIn(min = 56.dp).testTag("g2_liter_dec")
                    ) { Text("کمتر (−)") }
                    Button(
                        onClick = { liters = (liters + 1).coerceAtMost(5) },
                        modifier = Modifier.weight(1f).heightIn(min = 56.dp).testTag("g2_liter_inc")
                    ) { Text("بیشتر (+)") }
                }
            }
        }
    }
}

@Composable
private fun DimensionStepperRow(
    label: String,
    value: Int,
    min: Int,
    max: Int,
    onChange: (Int) -> Unit
) {
    val numberStyle = LocalNumberStyle.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = NumberFormatter.formatDigits("$label: $value", numberStyle),
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.weight(1f)
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = { onChange((value - 1).coerceAtLeast(min)) },
                modifier = Modifier.heightIn(min = 48.dp)
            ) { Text("−") }
            Button(
                onClick = { onChange((value + 1).coerceAtMost(max)) },
                modifier = Modifier.heightIn(min = 48.dp)
            ) { Text("+") }
        }
    }
}

@Composable
fun GapFillG3ReasoningTools() {
    val numberStyle = LocalNumberStyle.current
    var selectedStrategy by remember { mutableIntStateOf(0) }
    val strategies = listOf(
        "الگو و تعمیم" to ("مجموع اعداد طبیعی ۱ تا n" to listOf("برای n=1 ← ۱", "برای n=2 ← ۱+۲=۳", "برای n=3 ← ۱+۲+۳=۶", "فرمول کلی: {frac:n(n+1)|2}")),
        "کار از آخر" to ("عددی را در ۲ ضرب کردیم و ۵ افزودیم، ۱۷ شد" to listOf("خروجی: ۱۷", "برعکس +۵ ← ۱۷−۵=۱۲", "برعکس ×۲ ← ۱۲÷۲=۶", "بررسی: ۲×۶+۵=۱۷ ✓")),
        "مثال نقض" to ("ادعا: هر عدد فرد بزرگ‌تر از ۱ اول است" to listOf("۳ اول است", "۵ اول است", "۷ اول است", "ولی ۹ = ۳×۳ اول نیست! (مثال نقض)"))
    )
    val (title, detail) = strategies[selectedStrategy]
    val (prompt, steps) = detail

    var guess by remember { mutableIntStateOf(1) }
    val targetTotal = 26 // 3*x + 2*y = 26 where x+y=10 => x=6, y=4
    val legs = 3 * guess + 2 * (10 - guess)

    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        // Tool 1: Strategy step explorer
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
                    text = "کاوشگر راهبردهای استدلال",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    strategies.forEachIndexed { idx, pair ->
                        FilterChip(
                            selected = selectedStrategy == idx,
                            onClick = { selectedStrategy = idx },
                            label = { Text(pair.first) },
                            modifier = Modifier.heightIn(min = 48.dp)
                        )
                    }
                }
                Text(
                    text = "$title: $prompt",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold)
                )
                steps.forEachIndexed { i, s ->
                    Surface(
                        modifier = Modifier.fillMaxWidth().clickable { },
                        shape = MaterialTheme.shapes.small,
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f)
                    ) {
                        MathTypeset(
                            expression = "${i + 1}. $s",
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }
            }
        }

        // Tool 2: Smart guess-and-check balance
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
                    text = "آزمایشگاه حدس و آزمایش",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = NumberFormatter.formatDigits(
                        "مجموع ۱۰ سه‌چرخه و دوچرخه ۲۶ چرخ دارد. حدس تعداد سه‌چرخه‌ها: $guess",
                        numberStyle
                    ),
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = NumberFormatter.formatDigits(
                        "تعداد چرخ‌های حدس تو: $legs چرخ — ${
                            when {
                                legs < targetTotal -> "کمتر از ۲۶ است؛ تعداد سه‌چرخه‌ها را بیشتر کن."
                                legs > targetTotal -> "بیشتر از ۲۶ است؛ تعداد سه‌چرخه‌ها را کمتر کن."
                                else -> "آفرین! دقیقاً درست است ($guess سه‌چرخه و ${10 - guess} دوچرخه)."
                            }
                        }",
                        numberStyle
                    ),
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.SemiBold),
                    color = if (legs == targetTotal) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = { guess = (guess - 1).coerceAtLeast(0) },
                        modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("g3_guess_dec")
                    ) { Text("کمتر (−)") }
                    Button(
                        onClick = { guess = (guess + 1).coerceAtMost(10) },
                        modifier = Modifier.weight(1f).heightIn(min = 48.dp).testTag("g3_guess_inc")
                    ) { Text("بیشتر (+)") }
                }
            }
        }
    }
}
