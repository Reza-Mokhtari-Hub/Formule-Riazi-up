package com.r.m.f.r.feature.learning.tools

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.EducationalResultCard
import com.r.m.f.r.core.components.FormulaContainer
import com.r.m.f.r.core.components.NumericInputField
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.NumberSystem
import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.math.Phase8GeometryStatsSetsMath
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.components.AngleDiagramView
import com.r.m.f.r.feature.learning.components.BarChartDiagram
import com.r.m.f.r.feature.learning.components.VennDiagramView
import kotlin.math.roundToInt

@Composable
private fun LabCardContainer(
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = LocalSemanticColors.current.primaryText
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            content()
        }
    }
}

@Composable
fun LinesAnglesTrianglesToolCard(modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    var mode by remember { mutableIntStateOf(0) } // 0 = angle lab, 1 = triangle lab
    var angleSlider by remember { mutableFloatStateOf(60f) }
    var triA by remember { mutableStateOf("60") }
    var triB by remember { mutableStateOf("50") }

    val deg = angleSlider.roundToInt().coerceIn(5, 179)

    LabCardContainer(
        title = "آزمایشگاه زاویه و مثلث",
        subtitle = "زاویه را بچرخانید تا نوع، متمم و مکمل آن را ببینید؛ یا دو زاویه مثلث را بررسی کنید.",
        modifier = modifier
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            FilterChip(
                selected = mode == 0,
                onClick = { mode = 0 },
                label = { Text("زاویه‌سنج") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
            FilterChip(
                selected = mode == 1,
                onClick = { mode = 1 },
                label = { Text("مثلث‌یاب") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
        }

        if (mode == 0) {
            Text(
                text = NumberFormatter.formatDigits("اندازه زاویه: $deg°", numberStyle),
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold)
            )
            Slider(
                value = angleSlider,
                onValueChange = { angleSlider = it },
                valueRange = 5f..179f
            )
            val kind = Phase8GeometryStatsSetsMath.classifyAngle(deg)
            val comp = Phase8GeometryStatsSetsMath.complementOf(deg)
            val supp = Phase8GeometryStatsSetsMath.supplementOf(deg)
            AngleDiagramView(VisualSpec.AngleDiagramSpec(deg, kind.labelFa))
            EducationalResultCard(
                label = "مشخصات زاویه",
                result = kind.labelFa,
                subtitle = NumberFormatter.formatDigits(
                    "متمم: ${comp?.let { "$it°" } ?: "ندارد"}  |  مکمل: ${supp?.let { "$it°" } ?: "ندارد"}",
                    numberStyle
                )
            )
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                NumericInputField(triA, { triA = it }, "زاویه اول (°)", modifier = Modifier.weight(1f), keyboardType = KeyboardType.Number)
                NumericInputField(triB, { triB = it }, "زاویه دوم (°)", modifier = Modifier.weight(1f), keyboardType = KeyboardType.Number)
            }
            val a = NumberTheoryEngine.normalizeNumericInput(triA).toIntOrNull()
            val b = NumberTheoryEngine.normalizeNumericInput(triB).toIntOrNull()
            if (a == null || b == null) {
                Text("دو عدد صحیح برای زوایای مثلث وارد کنید.", color = MaterialTheme.colorScheme.error)
            } else {
                val tri = Phase8GeometryStatsSetsMath.classifyTriangleByAngles(a, b)
                if (!tri.isValid) {
                    Text(
                        text = NumberFormatter.formatDigits("مجموع دو زاویه باید کمتر از 180° و هرکدام مثبت باشد.", numberStyle),
                        color = MaterialTheme.colorScheme.error
                    )
                } else {
                    EducationalResultCard(
                        label = "زاویه سوم و نوع مثلث",
                        result = NumberFormatter.formatDigits("${tri.angleC}° — ${tri.byAnglesFa}", numberStyle),
                        subtitle = NumberFormatter.formatDigits("زاویه خارجی مجاور زاویه سوم: ${tri.exteriorAtC}°", numberStyle)
                    )
                }
            }
        }
    }
}

@Composable
fun CoordinateGraphsToolCard(modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    var mode by remember { mutableIntStateOf(0) } // 0 = tap plane, 1 = linear line y = mx + b
    var pointX by remember { mutableIntStateOf(2) }
    var pointY by remember { mutableIntStateOf(3) }
    var slopeSlider by remember { mutableFloatStateOf(1f) }
    var interceptSlider by remember { mutableFloatStateOf(0f) }

    val m = slopeSlider.roundToInt()
    val b = interceptSlider.roundToInt()
    val gridColor = MaterialTheme.colorScheme.outlineVariant
    val axisColor = MaterialTheme.colorScheme.onSurface
    val primary = MaterialTheme.colorScheme.primary
    val tertiary = MaterialTheme.colorScheme.tertiary
    val range = 5

    LabCardContainer(
        title = "آزمایشگاه صفحه مختصات و خط",
        subtitle = "روی صفحه مختصات ضربه بزنید تا ناحیه نقطه را ببینید، یا شیب و عرض از مبدأ خط را تغییر دهید.",
        modifier = modifier
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            FilterChip(
                selected = mode == 0,
                onClick = { mode = 0 },
                label = { Text("یافتن ناحیه نقطه") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
            FilterChip(
                selected = mode == 1,
                onClick = { mode = 1 },
                label = { Text("نمودار خط y = mx + b") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
        }

        if (mode == 1) {
            Text(
                text = NumberFormatter.formatDigits("شیب (m): $m  |  عرض از مبدأ (b): $b", numberStyle),
                style = MaterialTheme.typography.labelLarge
            )
            Slider(value = slopeSlider, onValueChange = { slopeSlider = it }, valueRange = -3f..3f, steps = 5)
            Slider(value = interceptSlider, onValueChange = { interceptSlider = it }, valueRange = -4f..4f, steps = 7)
            val eq = when {
                m == 0 -> "y = $b"
                b == 0 -> "y = ${if (m == 1) "" else if (m == -1) "-" else m}x"
                b > 0 -> "y = ${if (m == 1) "" else if (m == -1) "-" else m}x + $b"
                else -> "y = ${if (m == 1) "" else if (m == -1) "-" else m}x - ${-b}"
            }
            FormulaContainer(expression = eq)
        }

        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Canvas(
                    modifier = Modifier
                        .size(230.dp)
                        .pointerInput(mode) {
                            if (mode == 0) {
                                detectTapGestures { offset ->
                                    val pad = 18.dp.toPx()
                                    val step = (size.width - pad * 2) / (range * 2f)
                                    val cx = size.width / 2f
                                    val cy = size.height / 2f
                                    pointX = ((offset.x - cx) / step).roundToInt().coerceIn(-range, range)
                                    pointY = ((cy - offset.y) / step).roundToInt().coerceIn(-range, range)
                                }
                            }
                        }
                ) {
                    val pad = 18.dp.toPx()
                    val step = (size.width - pad * 2) / (range * 2)
                    val cx = size.width / 2f
                    val cy = size.height / 2f

                    for (i in -range..range) {
                        val px = cx + i * step
                        val py = cy - i * step
                        drawLine(gridColor, Offset(px, pad), Offset(px, size.height - pad), 1.dp.toPx())
                        drawLine(gridColor, Offset(pad, py), Offset(size.width - pad, py), 1.dp.toPx())
                    }
                    drawLine(axisColor, Offset(pad, cy), Offset(size.width - pad, cy), 2.dp.toPx())
                    drawLine(axisColor, Offset(cx, pad), Offset(cx, size.height - pad), 2.dp.toPx())

                    if (mode == 0) {
                        val px = cx + pointX * step
                        val py = cy - pointY * step
                        drawLine(primary.copy(alpha = 0.4f), Offset(px, cy), Offset(px, py), 1.5.dp.toPx())
                        drawLine(primary.copy(alpha = 0.4f), Offset(cx, py), Offset(px, py), 1.5.dp.toPx())
                        drawCircle(primary, 7.dp.toPx(), Offset(px, py))
                    } else {
                        val x1 = -range.toFloat()
                        val y1 = m * x1 + b
                        val x2 = range.toFloat()
                        val y2 = m * x2 + b
                        drawLine(
                            color = tertiary,
                            start = Offset(cx + x1 * step, cy - y1 * step),
                            end = Offset(cx + x2 * step, cy - y2 * step),
                            strokeWidth = 3.dp.toPx(),
                            cap = StrokeCap.Round
                        )
                        for (xv in -2..2) {
                            val yv = m * xv + b
                            if (yv in -range..range) {
                                drawCircle(primary, 4.5.dp.toPx(), Offset(cx + xv * step, cy - yv * step))
                            }
                        }
                    }
                }
            }
        }

        if (mode == 0) {
            val q = Phase8GeometryStatsSetsMath.quadrantOf(pointX, pointY)
            EducationalResultCard(
                label = "نقطه انتخاب‌شده",
                result = NumberFormatter.formatDigits("($pointX , $pointY)", numberStyle),
                subtitle = q.labelFa
            )
        } else {
            val tableStr = (-2..2).joinToString("   |   ") { x -> "($x, ${m * x + b})" }
            Text(
                text = NumberFormatter.formatDigits("جدول نقاط: $tableStr", numberStyle),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun StatisticsProbabilityToolCard(modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    var mode by remember { mutableIntStateOf(0) } // 0 = stats, 1 = educational probability
    var dataText by remember { mutableStateOf("12, 15, 18, 15, 20, 10") }
    var favSlider by remember { mutableFloatStateOf(3f) }
    var totalSlider by remember { mutableFloatStateOf(8f) }

    LabCardContainer(
        title = "کارگاه آمار و احتمال آموزشی",
        subtitle = "داده‌های عددی را تحلیل کنید یا احتمال ساده یک پیشامد آموزشی (مانند مهره‌های رنگی) را بسنجید.",
        modifier = modifier
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            FilterChip(
                selected = mode == 0,
                onClick = { mode = 0 },
                label = { Text("تحلیل داده و نمودار") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
            FilterChip(
                selected = mode == 1,
                onClick = { mode = 1 },
                label = { Text("احتمال ساده") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
        }

        if (mode == 0) {
            OutlinedTextField(
                value = dataText,
                onValueChange = { dataText = it },
                label = { Text("اعداد را با ویرگول یا فاصله جدا کنید") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            val parsed = Phase8GeometryStatsSetsMath.parseIntList(dataText)
            val summary = parsed?.let { Phase8GeometryStatsSetsMath.summarizeData(it) }
            if (summary == null) {
                Text("حداقل یک عدد صحیح معتبر وارد کنید.", color = MaterialTheme.colorScheme.error)
            } else {
                EducationalResultCard(
                    label = "شاخص‌های آماری",
                    result = NumberFormatter.formatDigits(
                        "میانگین: ${summary.mean.toDecimalString(2)} | میانه: ${summary.median.toDecimalString(2)}",
                        numberStyle
                    ),
                    subtitle = NumberFormatter.formatDigits(
                        "مد: ${if (summary.modes.isEmpty()) "ندارد" else summary.modes.joinToString("، ")} | دامنه تغییرات: ${summary.range}",
                        numberStyle
                    )
                )
                BarChartDiagram(
                    VisualSpec.BarChartSpec(
                        bars = summary.frequencyTable.take(8).map { (v, f) -> v.toString() to f },
                        label = "نمودار فراوانی داده‌ها"
                    )
                )
            }
        } else {
            val total = totalSlider.roundToInt().coerceAtLeast(2)
            val fav = favSlider.roundToInt().coerceIn(0, total)
            Text(
                text = NumberFormatter.formatDigits("تعداد مهره‌های مطلوب (قرمز): $fav از کل $total مهره", numberStyle),
                style = MaterialTheme.typography.labelLarge
            )
            Slider(value = totalSlider, onValueChange = { totalSlider = it }, valueRange = 2f..12f, steps = 9)
            Slider(value = favSlider, onValueChange = { favSlider = it }, valueRange = 0f..total.toFloat(), steps = (total - 1).coerceAtLeast(0))

            val p = Phase8GeometryStatsSetsMath.probability(fav, total)
            if (p != null) {
                val pct = (p.toDouble() * 100.0).roundToInt()
                EducationalResultCard(
                    label = "احتمال وقوع پیشامد",
                    result = "${p.toDisplayString()} (${NumberFormatter.formatDigits("$pct٪", numberStyle)})",
                    subtitle = NumberFormatter.formatDigits("احتمال رخ ندادن (متمم): ${(total - fav)}/$total", numberStyle)
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SetsNumberSystemsToolCard(modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    var mode by remember { mutableIntStateOf(0) } // 0 = venn ops, 1 = number systems
    var op by remember { mutableIntStateOf(0) } // union, intersection, A-B, B-A
    var testNumText by remember { mutableStateOf("0") }

    val setA = remember { setOf(1, 2, 3, 4) }
    val setB = remember { setOf(3, 4, 5, 6) }

    LabCardContainer(
        title = "آزمایشگاه مجموعه‌ها و دسته‌بندی اعداد",
        subtitle = "اجتماع، اشتراک و تفاضل مجموعه‌ها را با نمودار ون ببینید و قرارداد کتاب درسی ایران را برای N و W مرور کنید.",
        modifier = modifier
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            FilterChip(
                selected = mode == 0,
                onClick = { mode = 0 },
                label = { Text("عملیات و نمودار ون") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
            FilterChip(
                selected = mode == 1,
                onClick = { mode = 1 },
                label = { Text("دسته‌بندی N تا R") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
        }

        if (mode == 0) {
            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                listOf("A ∪ B", "A ∩ B", "A − B", "B − A").forEachIndexed { idx, label ->
                    FilterChip(
                        selected = op == idx,
                        onClick = { op = idx },
                        label = { Text(label) },
                        modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                    )
                }
            }
            val resSet = when (op) {
                0 -> Phase8GeometryStatsSetsMath.union(setA, setB)
                1 -> Phase8GeometryStatsSetsMath.intersection(setA, setB)
                2 -> Phase8GeometryStatsSetsMath.difference(setA, setB)
                else -> Phase8GeometryStatsSetsMath.difference(setB, setA)
            }.sorted()
            val label = listOf("اجتماع A ∪ B", "اشتراک A ∩ B", "تفاضل A − B", "تفاضل B − A")[op]
            VennDiagramView(
                VisualSpec.VennDiagramSpec(
                    onlyA = (setA - setB).sorted().map { it.toString() },
                    both = (setA.intersect(setB)).sorted().map { it.toString() },
                    onlyB = (setB - setA).sorted().map { it.toString() },
                    label = "A = {1, 2, 3, 4} و B = {3, 4, 5, 6}"
                )
            )
            EducationalResultCard(
                label = label,
                result = NumberFormatter.formatDigits("{${resSet.joinToString("، ")}}", numberStyle)
            )
        } else {
            NumericInputField(
                value = testNumText,
                onValueChange = { testNumText = it },
                label = "یک عدد صحیح برای بررسی عضویت (مثلاً 0، 5، 3−)",
                keyboardType = KeyboardType.Text,
                modifier = Modifier.fillMaxWidth()
            )
            val parsedInt = NumberTheoryEngine.normalizeNumericInput(testNumText).toIntOrNull()
            if (parsedInt != null) {
                val smallest = Phase8GeometryStatsSetsMath.smallestSetForInteger(parsedInt)
                EducationalResultCard(
                    label = "کوچک‌ترین مجموعه شامل این عدد",
                    result = "${smallest.symbol} (${smallest.labelFa})",
                    subtitle = smallest.descriptionFa
                )
            }

            // Nested diagram N ⊂ W ⊂ Z ⊂ Q ⊂ R
            val layers = listOf(
                NumberSystem.REALS to MaterialTheme.colorScheme.surfaceContainerHighest,
                NumberSystem.RATIONALS to MaterialTheme.colorScheme.secondaryContainer,
                NumberSystem.INTEGERS to MaterialTheme.colorScheme.tertiaryContainer,
                NumberSystem.WHOLE to MaterialTheme.colorScheme.primaryContainer,
                NumberSystem.NATURAL to MaterialTheme.colorScheme.surface
            )
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                color = layers[0].second,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "R (حقیقی = Q ∪ I)",
                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        color = layers[1].second,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary)
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("Q (گویا)", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(10.dp),
                                color = layers[2].second,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary)
                            ) {
                                Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Text("Z (صحیح)", style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold))
                                    Surface(
                                        modifier = Modifier.fillMaxWidth(),
                                        shape = RoundedCornerShape(8.dp),
                                        color = layers[3].second,
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(8.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = NumberFormatter.formatDigits("W (حسابـی): 0 , ...", numberStyle),
                                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                color = MaterialTheme.colorScheme.onPrimaryContainer
                                            )
                                            Box(
                                                modifier = Modifier
                                                    .background(layers[4].second, RoundedCornerShape(6.dp))
                                                    .padding(horizontal = 10.dp, vertical = 4.dp)
                                            ) {
                                                Text(
                                                    text = NumberFormatter.formatDigits("N = {1, 2, 3, …}", numberStyle),
                                                    style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "نکته: 0 عضو W است ولی عضو N نیست (0 ∉ N).",
                            style = MaterialTheme.typography.labelSmall,
                            color = LocalSemanticColors.current.primaryText
                        )
                    }
                }
            }
        }
    }
}
