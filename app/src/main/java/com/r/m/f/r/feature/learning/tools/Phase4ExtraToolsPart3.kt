package com.r.m.f.r.feature.learning.tools

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.EducationalResultCard
import com.r.m.f.r.core.components.FormulaContainer
import com.r.m.f.r.core.components.NumericInputField
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.math.Phase8AlgebraAndNumbersMath
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.components.AlgebraTilesDiagram
import com.r.m.f.r.feature.learning.components.BalanceEquationDiagram
import com.r.m.f.r.feature.learning.components.FiguralPatternDiagram
import com.r.m.f.r.feature.learning.components.SequenceDifferenceDiagram
import com.r.m.f.r.feature.learning.components.StepExplanationBox
import kotlin.math.roundToInt

@Composable
private fun ExtraToolCardShell(
    title: String,
    subtitle: String,
    content: @Composable () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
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
fun AlgebraExtraTools() {
    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        DistributiveTilesToolCard()
        EquationSolutionCheckerToolCard()
    }
}

@Composable
private fun DistributiveTilesToolCard() {
    val numberStyle = LocalNumberStyle.current
    var kSlider by remember { mutableFloatStateOf(2f) }
    var aSlider by remember { mutableFloatStateOf(2f) }
    var bSlider by remember { mutableFloatStateOf(3f) }

    val k = kSlider.roundToInt().coerceIn(1, 4)
    val a = aSlider.roundToInt().coerceIn(1, 2)
    val b = bSlider.roundToInt().coerceIn(1, 3)
    val totalX = k * a
    val totalU = k * b

    ExtraToolCardShell(
        title = "کارگاه توزیع‌پذیری و کاشی‌های جبری",
        subtitle = "ضریب بیرون پرانتز و جمله‌های داخل را تغییر دهید تا نتیجهٔ بسط را روی کاشی‌ها ببینید."
    ) {
        Column {
            Text(
                text = NumberFormatter.formatDigits("ضریب بیرون پرانتز (k): $k", numberStyle),
                style = MaterialTheme.typography.labelLarge
            )
            Slider(value = kSlider, onValueChange = { kSlider = it }, valueRange = 1f..4f, steps = 2)

            Text(
                text = NumberFormatter.formatDigits("ضریب x داخل پرانتز (a): $a", numberStyle),
                style = MaterialTheme.typography.labelLarge
            )
            Slider(value = aSlider, onValueChange = { aSlider = it }, valueRange = 1f..2f, steps = 0)

            Text(
                text = NumberFormatter.formatDigits("عدد ثابت داخل پرانتز (b): $b", numberStyle),
                style = MaterialTheme.typography.labelLarge
            )
            Slider(value = bSlider, onValueChange = { bSlider = it }, valueRange = 1f..3f, steps = 1)
        }

        FormulaContainer(expression = "$k(${a}x + $b) = ${totalX}x + $totalU")
        AlgebraTilesDiagram(
            VisualSpec.AlgebraTilesSpec(
                xCount = totalX,
                unitCount = totalU,
                label = "$k دسته از (${a}x + $b) برابر ${totalX}x + $totalU"
            )
        )
        StepExplanationBox(
            steps = listOf(
                "$k × ${a}x = ${totalX}x",
                "$k × $b = $totalU",
                "جمع جمله‌ها: ${totalX}x + $totalU"
            )
        )
    }
}

@Composable
private fun EquationSolutionCheckerToolCard() {
    val numberStyle = LocalNumberStyle.current
    var aText by remember { mutableStateOf("2") }
    var bText by remember { mutableStateOf("3") }
    var rhsText by remember { mutableStateOf("11") }
    var testXText by remember { mutableStateOf("4") }

    val a = NumberTheoryEngine.normalizeNumericInput(aText).toIntOrNull()
    val b = NumberTheoryEngine.normalizeNumericInput(bText).toIntOrNull()
    val rhs = NumberTheoryEngine.normalizeNumericInput(rhsText).toIntOrNull()
    val testX = NumberTheoryEngine.normalizeNumericInput(testXText).toIntOrNull()

    ExtraToolCardShell(
        title = "آزمایشگر بررسی جواب معادله",
        subtitle = "عددی را به‌عنوان جواب احتمالی x امتحان کنید تا تعادل ترازو را ببینید."
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            NumericInputField(aText, { aText = it }, "a", keyboardType = KeyboardType.Text, modifier = Modifier.weight(1f))
            NumericInputField(bText, { bText = it }, "b", keyboardType = KeyboardType.Text, modifier = Modifier.weight(1f))
            NumericInputField(rhsText, { rhsText = it }, "طرف راست", keyboardType = KeyboardType.Text, modifier = Modifier.weight(1f))
        }
        NumericInputField(
            value = testXText,
            onValueChange = { testXText = it },
            label = "مقدار امتحانی برای x",
            keyboardType = KeyboardType.Text,
            modifier = Modifier.fillMaxWidth()
        )
        if (a != null && b != null && rhs != null && testX != null) {
            val leftVal = a * testX + b
            val balanced = leftVal == rhs
            val eqLabel = Phase8AlgebraAndNumbersMath.formatLinear(a, b)
            FormulaContainer(expression = "$eqLabel = $rhs  |  x = $testX")
            BalanceEquationDiagram(
                VisualSpec.BalanceEquationSpec(
                    leftLabel = "$a($testX) + ($b) = $leftVal",
                    rightLabel = "$rhs",
                    isBalanced = balanced
                )
            )
            EducationalResultCard(
                label = if (balanced) "ترازو متعادل است" else "ترازو نامتعادل است",
                result = NumberFormatter.formatDigits(
                    if (balanced) "آفرین! x = $testX جواب درست است." else "نادرست: $leftVal ≠ $rhs",
                    numberStyle
                ),
                subtitle = if (!balanced) {
                    val hint = if (leftVal < rhs) "مقدار سمت چپ کوچک‌تر است" else "مقدار سمت چپ بزرگ‌تر است"
                    NumberFormatter.formatDigits(hint, numberStyle)
                } else null
            )
        }
    }
}

@Composable
fun PatternsExtraTools() {
    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
        FiguralPatternExplorerToolCard()
        RuleMachineToolCard()
    }
}

@Composable
private fun FiguralPatternExplorerToolCard() {
    val numberStyle = LocalNumberStyle.current
    val shapes = listOf("L" to "الگوی L", "T" to "الگوی T", "STAIR" to "مثلثی (پلکانی)", "SQ" to "مربع کامل")
    var selectedShape by remember { mutableIntStateOf(0) }
    var stageSlider by remember { mutableFloatStateOf(4f) }

    val shapeKey = shapes[selectedShape].first
    val n = stageSlider.roundToInt().coerceIn(2, 12)

    fun countAt(k: Int): Int = when (shapeKey) {
        "L" -> 2 * k - 1
        "T" -> 2 * k + 2
        "STAIR" -> k * (k + 1) / 2
        else -> k * k
    }

    val previewCounts = (1..4).map(::countAt)
    val previewDiffs = (0 until 3).map { previewCounts[it + 1] - previewCounts[it] }
    val formulaText = when (shapeKey) {
        "L" -> "2n − 1"
        "T" -> "2n + 2"
        "STAIR" -> "{frac:n(n + 1)|2}"
        else -> "{pow:n|2}"
    }

    ExtraToolCardShell(
        title = "نمایشگر الگوهای شکلی و اختلاف‌ها",
        subtitle = "نوع شکل هندسی را انتخاب کنید و تعداد کاشی را در هر مرحله ببینید."
    ) {
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            shapes.forEachIndexed { idx, (_, title) ->
                FilterChip(
                    selected = selectedShape == idx,
                    onClick = { selectedShape = idx },
                    label = { Text(title) },
                    modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                )
            }
        }
        FiguralPatternDiagram(
            VisualSpec.FiguralPatternSpec(
                stageCounts = previewCounts,
                shapeKind = shapeKey,
                label = "چهار مرحلهٔ اول ${shapes[selectedShape].second}"
            )
        )
        SequenceDifferenceDiagram(
            VisualSpec.SequenceDifferenceSpec(
                terms = previewCounts,
                differences = previewDiffs,
                label = "اختلاف تعداد کاشی در هر مرحله"
            )
        )
        FormulaContainer(expression = formulaText)
        Text(
            text = NumberFormatter.formatDigits("شماره مرحله مورد نظر (n): $n", numberStyle),
            style = MaterialTheme.typography.labelLarge
        )
        Slider(value = stageSlider, onValueChange = { stageSlider = it }, valueRange = 2f..12f, steps = 9)
        EducationalResultCard(
            label = "نتیجه پیش‌بینی",
            result = NumberFormatter.formatDigits("شکل ${n}ام دارای ${countAt(n)} کاشی است", numberStyle)
        )
    }
}

@Composable
private fun RuleMachineToolCard() {
    val numberStyle = LocalNumberStyle.current
    var dSlider by remember { mutableFloatStateOf(3f) }
    var cSlider by remember { mutableFloatStateOf(2f) }
    var targetN by remember { mutableFloatStateOf(10f) }

    val d = dSlider.roundToInt().coerceIn(1, 8)
    val c = cSlider.roundToInt().coerceIn(-5, 8)
    val n = targetN.roundToInt().coerceIn(1, 25)
    val terms = (1..5).map { d * it + c }
    val ruleStr = Phase8AlgebraAndNumbersMath.formatLinear(d, c, "n")

    ExtraToolCardShell(
        title = "ماشین جملهٔ عمومی (ورودی-خروجی)",
        subtitle = "ضریب n و عدد ثابت را تنظیم کنید تا دنباله و جملهٔ nام بلافاصله ساخته شود."
    ) {
        Column {
            Text(
                text = NumberFormatter.formatDigits("اختلاف ثابت (ضریب n): $d", numberStyle),
                style = MaterialTheme.typography.labelLarge
            )
            Slider(value = dSlider, onValueChange = { dSlider = it }, valueRange = 1f..8f, steps = 6)

            Text(
                text = NumberFormatter.formatDigits("عدد ثابت: $c", numberStyle),
                style = MaterialTheme.typography.labelLarge
            )
            Slider(value = cSlider, onValueChange = { cSlider = it }, valueRange = -5f..8f, steps = 12)

            Text(
                text = NumberFormatter.formatDigits("شماره جملهٔ مورد نظر (n): $n", numberStyle),
                style = MaterialTheme.typography.labelLarge
            )
            Slider(value = targetN, onValueChange = { targetN = it }, valueRange = 1f..25f, steps = 23)
        }
        FormulaContainer(expression = "{sub:a|n} = $ruleStr")
        SequenceDifferenceDiagram(
            VisualSpec.SequenceDifferenceSpec(
                terms = terms,
                differences = List(4) { d },
                label = "پنج جملهٔ اول این قاعده"
            )
        )
        EducationalResultCard(
            label = NumberFormatter.formatDigits("جملهٔ ${n}ام", numberStyle),
            result = NumberFormatter.formatInt(d * n + c, numberStyle),
            subtitle = NumberFormatter.formatDigits("$d($n) + ($c) = ${d * n + c}", numberStyle)
        )
    }
}
