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
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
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
import com.r.m.f.r.core.math.Rational
import com.r.m.f.r.core.math.SequenceKind
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.components.BalanceEquationDiagram
import com.r.m.f.r.feature.learning.components.IntegerNumberLineDiagram
import com.r.m.f.r.feature.learning.components.PatternSequenceDiagram
import com.r.m.f.r.feature.learning.components.SquareRootBracketDiagram
import com.r.m.f.r.feature.learning.components.StepExplanationBox
import java.math.BigInteger
import kotlin.math.roundToInt

@Composable
private fun ToolCardFrame(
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
private fun InlineErrorBanner(message: String) {
    Surface(
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.errorContainer,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onErrorContainer,
            modifier = Modifier.padding(Spacing.sm)
        )
    }
}

@Composable
fun PowersRootsToolCard(modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    var mode by remember { mutableIntStateOf(0) } // 0 = power, 1 = sqrt
    var baseText by remember { mutableStateOf("3") }
    var expText by remember { mutableStateOf("4") }
    var radicandText by remember { mutableStateOf("50") }
    var errorText by remember { mutableStateOf<String?>(null) }

    val baseVal = NumberTheoryEngine.normalizeNumericInput(baseText).toLongOrNull()
    val expVal = NumberTheoryEngine.normalizeNumericInput(expText).toIntOrNull()
    val radVal = NumberTheoryEngine.normalizeNumericInput(radicandText).toLongOrNull()

    ToolCardFrame(
        title = "آزمایشگاه توان و ریشه",
        subtitle = "محاسبه دقیق توان‌های عدد صحیح یا تخمین جذر بین دو مربع کامل متوالی.",
        modifier = modifier
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            FilterChip(
                selected = mode == 0,
                onClick = { mode = 0; errorText = null },
                label = { Text("محاسبه توان") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
            FilterChip(
                selected = mode == 1,
                onClick = { mode = 1; errorText = null },
                label = { Text("تخمین جذر") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
        }

        if (mode == 0) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                NumericInputField(
                    value = baseText,
                    onValueChange = { baseText = it },
                    label = "پایه (a)",
                    keyboardType = KeyboardType.Number,
                    modifier = Modifier.weight(1f)
                )
                NumericInputField(
                    value = expText,
                    onValueChange = { expText = it },
                    label = "توان (0 تا 12)",
                    keyboardType = KeyboardType.Number,
                    modifier = Modifier.weight(1f)
                )
            }
            if (baseVal == null || expVal == null || expVal !in 0..12 || kotlin.math.abs(baseVal) > 50) {
                InlineErrorBanner("پایه را بین 50− تا 50 و توان را بین 0 تا 12 وارد کنید.")
            } else {
                val res = remember(baseVal, expVal) {
                    Phase8AlgebraAndNumbersMath.computePower(baseVal, expVal)
                }
                val baseLabel = if (baseVal < 0) "($baseVal)" else "$baseVal"
                EducationalResultCard(
                    label = if (baseVal == 0L && expVal == 0) "نکته مهم" else "نتیجه توان",
                    result = if (baseVal == 0L && expVal == 0) "تعریف‌نشده" else res.value.toString(),
                    subtitle = "$baseLabel${NumberTheoryEngine.toSuperscript(expVal)}"
                )
                StepExplanationBox(steps = res.stepsFa)
            }
        } else {
            NumericInputField(
                value = radicandText,
                onValueChange = { radicandText = it },
                label = "عدد زیر رادیکال (0 تا 10000)",
                keyboardType = KeyboardType.Number,
                modifier = Modifier.fillMaxWidth()
            )
            if (radVal == null || radVal !in 0..10_000) {
                InlineErrorBanner("لطفاً یک عدد صحیح بین 0 تا 10000 وارد کنید.")
            } else {
                val est = remember(radVal) { Phase8AlgebraAndNumbersMath.estimateSquareRoot(radVal) }
                EducationalResultCard(
                    label = if (est.isPerfectSquare) "جذر دقیق" else "تخمین جذر",
                    result = if (est.isPerfectSquare) {
                        "√$radVal = ${est.lowerRoot}"
                    } else {
                        "${est.lowerRoot} < √$radVal < ${est.upperRoot}"
                    },
                    subtitle = if (est.isPerfectSquare) {
                        NumberFormatter.formatDigits("${est.lowerRoot} × ${est.lowerRoot} = $radVal", numberStyle)
                    } else {
                        NumberFormatter.formatDigits("نزدیک‌تر به ${est.closerRoot} (چون ${est.closerRoot}² = ${est.closerRoot * est.closerRoot})", numberStyle)
                    }
                )
                SquareRootBracketDiagram(
                    VisualSpec.SquareRootBracketSpec(est.radicand, est.lowerRoot, est.upperRoot)
                )
            }
        }
        errorText?.let { InlineErrorBanner(it) }
    }
}

@Composable
fun IntegersRationalsToolCard(modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    var mode by remember { mutableIntStateOf(0) } // 0 = integer line & op, 1 = rational compare
    var aText by remember { mutableStateOf("-3") }
    var bText by remember { mutableStateOf("5") }
    var intOp by remember { mutableIntStateOf(0) } // +, -, ×

    var n1 by remember { mutableStateOf("-2") }
    var d1 by remember { mutableStateOf("3") }
    var n2 by remember { mutableStateOf("-3") }
    var d2 by remember { mutableStateOf("4") }

    ToolCardFrame(
        title = "آزمایشگاه اعداد صحیح و گویا",
        subtitle = "جمع، تفریق، ضرب اعداد صحیح روی محور و مقایسه دقیق کسرهای علامت‌دار.",
        modifier = modifier
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            FilterChip(
                selected = mode == 0,
                onClick = { mode = 0 },
                label = { Text("اعداد صحیح") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
            FilterChip(
                selected = mode == 1,
                onClick = { mode = 1 },
                label = { Text("مقایسه اعداد گویا") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
        }

        if (mode == 0) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                NumericInputField(
                    value = aText,
                    onValueChange = { aText = it },
                    label = "عدد اول",
                    keyboardType = KeyboardType.Text,
                    modifier = Modifier.weight(1f)
                )
                NumericInputField(
                    value = bText,
                    onValueChange = { bText = it },
                    label = "عدد دوم",
                    keyboardType = KeyboardType.Text,
                    modifier = Modifier.weight(1f)
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                listOf("جمع (+)", "تفریق (−)", "ضرب (×)").forEachIndexed { idx, label ->
                    FilterChip(
                        selected = intOp == idx,
                        onClick = { intOp = idx },
                        label = { Text(label) },
                        modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                    )
                }
            }
            val a = NumberTheoryEngine.normalizeNumericInput(aText).toIntOrNull()
            val b = NumberTheoryEngine.normalizeNumericInput(bText).toIntOrNull()
            if (a == null || b == null || kotlin.math.abs(a) > 200 || kotlin.math.abs(b) > 200) {
                InlineErrorBanner("دو عدد صحیح بین 200− تا 200 وارد کنید.")
            } else {
                val (symbol, res) = when (intOp) {
                    0 -> "+" to (a + b)
                    1 -> "−" to (a - b)
                    else -> "×" to (a * b)
                }
                val bFmt = if (b < 0) "($b)" else "$b"
                EducationalResultCard(
                    label = "حاصل محاسبه",
                    result = res.toString(),
                    subtitle = "$a $symbol $bFmt = $res"
                )
                if (kotlin.math.abs(res) <= 18) {
                    IntegerNumberLineDiagram(VisualSpec.IntegerNumberLineSpec(res, highlightOpposite = true))
                } else {
                    Text(
                        text = NumberFormatter.formatDigits("قرینه حاصل: ${-res} | قدرمطلق حاصل: ${kotlin.math.abs(res)}", numberStyle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("عدد گویای اول", style = MaterialTheme.typography.labelMedium)
                    NumericInputField(n1, { n1 = it }, "صورت", keyboardType = KeyboardType.Text)
                    NumericInputField(d1, { d1 = it }, "مخرج", keyboardType = KeyboardType.Text)
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text("عدد گویای دوم", style = MaterialTheme.typography.labelMedium)
                    NumericInputField(n2, { n2 = it }, "صورت", keyboardType = KeyboardType.Text)
                    NumericInputField(d2, { d2 = it }, "مخرج", keyboardType = KeyboardType.Text)
                }
            }
            val rn1 = NumberTheoryEngine.normalizeNumericInput(n1).toLongOrNull()
            val rd1 = NumberTheoryEngine.normalizeNumericInput(d1).toLongOrNull()
            val rn2 = NumberTheoryEngine.normalizeNumericInput(n2).toLongOrNull()
            val rd2 = NumberTheoryEngine.normalizeNumericInput(d2).toLongOrNull()
            if (rn1 == null || rd1 == null || rn2 == null || rd2 == null || rd1 == 0L || rd2 == 0L) {
                InlineErrorBanner("صورت‌ها و مخرج‌های غیرصفر صحیح وارد کنید.")
            } else {
                val r1 = Rational.of(rn1, rd1)
                val r2 = Rational.of(rn2, rd2)
                val cmp = r1.compareTo(r2)
                val sym = when {
                    cmp < 0 -> "<"
                    cmp > 0 -> ">"
                    else -> "="
                }
                val sum = r1 + r2
                EducationalResultCard(
                    label = "مقایسه دقیق",
                    result = "${r1.toDisplayString()} $sym ${r2.toDisplayString()}",
                    subtitle = "مجموع دقیق: ${sum.toDisplayString()} (≈ ${sum.toDecimalString(2)})"
                )
            }
        }
    }
}

@Composable
fun AlgebraEquationsToolCard(modifier: Modifier = Modifier) {
    var aText by remember { mutableStateOf("3") }
    var bText by remember { mutableStateOf("4") }
    var cText by remember { mutableStateOf("1") }
    var dText by remember { mutableStateOf("12") }

    val a = NumberTheoryEngine.normalizeNumericInput(aText).toIntOrNull()
    val b = NumberTheoryEngine.normalizeNumericInput(bText).toIntOrNull()
    val c = NumberTheoryEngine.normalizeNumericInput(cText).toIntOrNull()
    val d = NumberTheoryEngine.normalizeNumericInput(dText).toIntOrNull()

    ToolCardFrame(
        title = "حل‌گر ترازوی معادله خطی",
        subtitle = "ضرایب معادله ax + b = cx + d را وارد کنید تا مراحل ترازوی حل و پاسخ دقیق نمایش داده شود.",
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            NumericInputField(aText, { aText = it }, "a", keyboardType = KeyboardType.Text, modifier = Modifier.weight(1f))
            NumericInputField(bText, { bText = it }, "b", keyboardType = KeyboardType.Text, modifier = Modifier.weight(1f))
            NumericInputField(cText, { cText = it }, "c", keyboardType = KeyboardType.Text, modifier = Modifier.weight(1f))
            NumericInputField(dText, { dText = it }, "d", keyboardType = KeyboardType.Text, modifier = Modifier.weight(1f))
        }

        if (a == null || b == null || c == null || d == null) {
            InlineErrorBanner("تمام ضرایب را به‌صورت عدد صحیح وارد کنید.")
        } else {
            val leftLabel = Phase8AlgebraAndNumbersMath.formatLinear(a, b)
            val rightLabel = Phase8AlgebraAndNumbersMath.formatLinear(c, d)
            val solved = remember(a, b, c, d) {
                Phase8AlgebraAndNumbersMath.solveLinearEquation(a, b, c, d)
            }
            FormulaContainer(expression = "$leftLabel = $rightLabel")
            BalanceEquationDiagram(
                VisualSpec.BalanceEquationSpec(
                    leftLabel = leftLabel,
                    rightLabel = rightLabel,
                    isBalanced = solved.solution != null || solved.hasInfiniteSolutions
                )
            )
            val resultStr = when {
                solved.solution != null -> "x = ${solved.solution.toDisplayString()}"
                solved.hasInfiniteSolutions -> "بی‌نهایت جواب"
                else -> "جواب ندارد"
            }
            EducationalResultCard(
                label = "پاسخ معادله",
                result = resultStr,
                subtitle = solved.solution?.takeIf { !it.isInteger }?.let { "مقدار اعشاری: ${it.toDecimalString(2)}" }
            )
            StepExplanationBox(steps = solved.stepsFa)
        }
    }
}

@Composable
fun PatternsSequencesToolCard(modifier: Modifier = Modifier) {
    val numberStyle = LocalNumberStyle.current
    var kind by remember { mutableStateOf(SequenceKind.ARITHMETIC) }
    var firstSlider by remember { mutableFloatStateOf(2f) }
    var stepSlider by remember { mutableFloatStateOf(3f) }
    var guessText by remember { mutableStateOf("") }
    var feedback by remember { mutableStateOf<String?>(null) }

    val first = firstSlider.roundToInt().toLong()
    val param = if (kind == SequenceKind.GEOMETRIC) stepSlider.roundToInt().coerceIn(2, 4).toLong()
    else stepSlider.roundToInt().coerceIn(-5, 8).toLong()

    val seq = remember(kind, first, param) {
        Phase8AlgebraAndNumbersMath.generateSequence(kind, first, param, 5)
    }
    val shownTerms = seq.terms.take(4)
    val hiddenNext = seq.terms.last()

    ToolCardFrame(
        title = "سازنده الگوها و دنباله‌ها",
        subtitle = "جمله شروع و قاعده الگو را تنظیم کنید و جمله پنجم را حدس بزنید.",
        modifier = modifier
    ) {
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            SequenceKind.entries.forEach { k ->
                FilterChip(
                    selected = kind == k,
                    onClick = {
                        kind = k
                        stepSlider = if (k == SequenceKind.GEOMETRIC) 2f else 3f
                        feedback = null
                        guessText = ""
                    },
                    label = { Text(k.labelFa) },
                    modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                )
            }
        }

        Column {
            Text(
                text = NumberFormatter.formatDigits("جمله اول: $first", numberStyle),
                style = MaterialTheme.typography.labelLarge
            )
            Slider(
                value = firstSlider,
                onValueChange = { firstSlider = it; feedback = null },
                valueRange = 1f..10f,
                steps = 8
            )
            Text(
                text = NumberFormatter.formatDigits(
                    if (kind == SequenceKind.ARITHMETIC) "اختلاف ثابت: $param" else "نسبت ضربی: $param",
                    numberStyle
                ),
                style = MaterialTheme.typography.labelLarge
            )
            Slider(
                value = stepSlider,
                onValueChange = { stepSlider = it; feedback = null },
                valueRange = if (kind == SequenceKind.GEOMETRIC) 2f..4f else -5f..8f,
                steps = if (kind == SequenceKind.GEOMETRIC) 1 else 12
            )
        }

        FormulaContainer(expression = shownTerms.joinToString(" , ") + " , ?")
        if (shownTerms.all { it in BigInteger.ONE..BigInteger.valueOf(12) }) {
            PatternSequenceDiagram(
                VisualSpec.PatternSequenceSpec(
                    counts = shownTerms.map { it.toInt() },
                    label = "نمایش نقطه‌ای ۴ جمله اول"
                )
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            NumericInputField(
                value = guessText,
                onValueChange = { guessText = it },
                label = "جمله پنجم؟",
                keyboardType = KeyboardType.Text,
                modifier = Modifier.weight(1f)
            )
            Button(
                onClick = {
                    val g = NumberTheoryEngine.normalizeNumericInput(guessText).toBigIntegerOrNull()
                    feedback = when {
                        g == null -> "یک عدد صحیح وارد کنید."
                        g == hiddenNext -> "آفرین! جمله پنجم دقیقاً $hiddenNext است. (${seq.ruleFa})"
                        else -> "دوباره بررسی کنید! پاسخ درست $hiddenNext است. (${seq.ruleFa})"
                    }
                },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            ) {
                Text("بررسی")
            }
        }
        feedback?.let { msg ->
            EducationalResultCard(
                label = "نتیجه بررسی",
                result = NumberFormatter.formatDigits(msg, numberStyle)
            )
        }
    }
}
