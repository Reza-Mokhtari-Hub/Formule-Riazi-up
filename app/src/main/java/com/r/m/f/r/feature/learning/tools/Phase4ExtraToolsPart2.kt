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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.FormulaContainer
import com.r.m.f.r.core.components.NumericInputField
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.domain.math.DecimalMath
import com.r.m.f.r.domain.math.DigitParser
import com.r.m.f.r.feature.learning.components.InverseProportionDiagram
import com.r.m.f.r.feature.learning.components.PercentChangeBarDiagram
import com.r.m.f.r.feature.learning.components.PercentPieChartDiagram
import com.r.m.f.r.feature.learning.components.RatioBarDiagram
import com.r.m.f.r.feature.learning.components.ScaleMapDiagram
import java.math.BigDecimal
import java.math.RoundingMode
import kotlin.math.roundToInt

/**
 * Tools 2 & 3 for Ratio module so it provides 3 interactive tools:
 * 1) RatioToolCard (simplify & solve direct proportion)
 * 2) RatioShareSplitToolCard (split a total amount by a : b)
 * 3) RatioInverseAndScaleToolCard (inverse proportion & map scale explorer)
 */
@Composable
fun RatioExtraTools(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
    ) {
        RatioShareSplitToolCard()
        RatioInverseAndScaleToolCard()
    }
}

@Composable
private fun RatioShareSplitToolCard() {
    var totalInput by remember { mutableStateOf("100") }
    var shareA by remember { mutableIntStateOf(2) }
    var shareB by remember { mutableIntStateOf(3) }
    val total = DigitParser.parseBigDecimal(totalInput)?.takeIf { it > BigDecimal.ZERO } ?: BigDecimal("100")
    val sum = BigDecimal(shareA + shareB)
    val valA = total.multiply(BigDecimal(shareA)).divide(sum, 2, RoundingMode.HALF_UP)
    val valB = total.subtract(valA)
    val style = LocalNumberStyle.current

    ExtraToolShellCard(
        title = "ابزار ۲: تقسیم مقدار به نسبت معلوم",
        subtitle = "مقدار کل و سهم‌های دو نفر را تغییر بده تا سهم دقیق هرکدام را ببینی."
    ) {
        NumericInputField(
            value = totalInput,
            onValueChange = { totalInput = it },
            label = "مقدار کل",
            keyboardType = KeyboardType.Decimal,
            modifier = Modifier.fillMaxWidth().testTag("ratio_split_total_input")
        )
        Text("سهم اول: ${NumberFormatter.formatInt(shareA, style)}", style = MaterialTheme.typography.labelLarge)
        Slider(value = shareA.toFloat(), onValueChange = { shareA = it.toInt().coerceIn(1, 9) }, valueRange = 1f..9f)
        Text("سهم دوم: ${NumberFormatter.formatInt(shareB, style)}", style = MaterialTheme.typography.labelLarge)
        Slider(value = shareB.toFloat(), onValueChange = { shareB = it.toInt().coerceIn(1, 9) }, valueRange = 1f..9f)

        FormulaContainer(
            expression = "${DecimalMath.formatClean(total)} → $shareA : $shareB  |  ${DecimalMath.formatClean(valA)} و ${DecimalMath.formatClean(valB)}"
        )
        RatioBarDiagram(shareA, shareB, "نفر اول (${NumberFormatter.formatDigits(DecimalMath.formatClean(valA), style)})", "نفر دوم (${NumberFormatter.formatDigits(DecimalMath.formatClean(valB), style)})")
    }
}

@Composable
private fun RatioInverseAndScaleToolCard() {
    var isScaleMode by remember { mutableStateOf(false) }
    var workers1 by remember { mutableIntStateOf(3) }
    var days1 by remember { mutableIntStateOf(8) }
    var workers2 by remember { mutableIntStateOf(6) }
    var mapCm by remember { mutableIntStateOf(4) }
    var scalePerCm by remember { mutableIntStateOf(50) }
    val style = LocalNumberStyle.current

    ExtraToolShellCard(
        title = "ابزار ۳: تناسب معکوس و مقیاس نقشه",
        subtitle = "اثر افزایش تعداد کارگر بر زمان یا تبدیل طول روی نقشه به متر واقعی را آزمایش کن."
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            FilterChip(
                selected = !isScaleMode,
                onClick = { isScaleMode = false },
                label = { Text("تناسب معکوس") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
            FilterChip(
                selected = isScaleMode,
                onClick = { isScaleMode = true },
                label = { Text("مقیاس نقشه") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
        }
        if (!isScaleMode) {
            val days2 = ((workers1 * days1).toDouble() / workers2.coerceAtLeast(1))
            val d2Rounded = BigDecimal.valueOf(days2).setScale(2, RoundingMode.HALF_UP)
            Text("حالت اول: ${NumberFormatter.formatInt(workers1, style)} کارگر، ${NumberFormatter.formatInt(days1, style)} روز", style = MaterialTheme.typography.labelLarge)
            Slider(value = workers1.toFloat(), onValueChange = { workers1 = it.toInt().coerceIn(1, 10) }, valueRange = 1f..10f)
            Slider(value = days1.toFloat(), onValueChange = { days1 = it.toInt().coerceIn(2, 16) }, valueRange = 2f..16f)
            Text("تعداد کارگر جدید: ${NumberFormatter.formatInt(workers2, style)} نفر", style = MaterialTheme.typography.labelLarge)
            Slider(value = workers2.toFloat(), onValueChange = { workers2 = it.toInt().coerceIn(1, 12) }, valueRange = 1f..12f)
            FormulaContainer(expression = "$workers1 × $days1 = $workers2 × ${DecimalMath.formatClean(d2Rounded)}")
            InverseProportionDiagram(workers1, days1, workers2, days2.roundToInt().coerceAtLeast(1))
        } else {
            val realM = mapCm * scalePerCm
            Text("فاصله روی نقشه: ${NumberFormatter.formatInt(mapCm, style)} سانتی‌متر", style = MaterialTheme.typography.labelLarge)
            Slider(value = mapCm.toFloat(), onValueChange = { mapCm = it.toInt().coerceIn(1, 12) }, valueRange = 1f..12f)
            Text("مقیاس هر سانتی‌متر: ${NumberFormatter.formatInt(scalePerCm, style)} متر", style = MaterialTheme.typography.labelLarge)
            Slider(value = scalePerCm.toFloat(), onValueChange = { scalePerCm = (it.toInt() / 10 * 10).coerceIn(10, 200) }, valueRange = 10f..200f)
            FormulaContainer(expression = "$mapCm × $scalePerCm = $realM")
            ScaleMapDiagram(mapCm, realM, scalePerCm)
        }
    }
}

/**
 * Tools 2 & 3 for Percentage module so it provides 3 interactive tools:
 * 1) PercentageToolCard (percent of, what %, increase, decrease + 100-grid)
 * 2) PercentageReverseAndChangeToolCard (find whole, percent change, successive change)
 * 3) PercentagePieChartToolCard (interactive pie chart + degree conversion)
 */
@Composable
fun PercentageExtraTools(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
    ) {
        PercentageReverseAndChangeToolCard()
        PercentagePieChartToolCard()
    }
}

private enum class PctExtraMode(val labelFa: String) {
    FIND_WHOLE("پیداکردن کل"),
    CHANGE("درصد تغییر"),
    SUCCESSIVE("درصد دوباره")
}

@Composable
private fun PercentageReverseAndChangeToolCard() {
    var mode by remember { mutableStateOf(PctExtraMode.FIND_WHOLE) }
    var aInput by remember { mutableStateOf("30") }
    var bInput by remember { mutableStateOf("25") }
    var baseInput by remember { mutableStateOf("100") }

    ExtraToolShellCard(
        title = "ابزار ۲: درصد معکوس، تغییر و دوباره",
        subtitle = "پیداکردن کل از روی درصد، درصد رشد/کاهش و تغییرات متوالی را محاسبه کن."
    ) {
        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            PctExtraMode.entries.forEach { m ->
                FilterChip(
                    selected = mode == m,
                    onClick = {
                        mode = m
                        when (m) {
                            PctExtraMode.FIND_WHOLE -> { aInput = "30"; bInput = "25" }
                            PctExtraMode.CHANGE -> { aInput = "80"; bInput = "100" }
                            PctExtraMode.SUCCESSIVE -> { baseInput = "100"; aInput = "20"; bInput = "-10" }
                        }
                    },
                    label = { Text(m.labelFa) },
                    modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                )
            }
        }
        when (mode) {
            PctExtraMode.FIND_WHOLE -> {
                NumericInputField(value = aInput, onValueChange = { aInput = it }, label = "مقدار جزء", keyboardType = KeyboardType.Decimal, modifier = Modifier.fillMaxWidth())
                NumericInputField(value = bInput, onValueChange = { bInput = it }, label = "درصد (%)", keyboardType = KeyboardType.Decimal, modifier = Modifier.fillMaxWidth())
                val part = DigitParser.parseBigDecimal(aInput)
                val pct = DigitParser.parseBigDecimal(bInput)
                if (part != null && pct != null && pct > BigDecimal.ZERO) {
                    val whole = part.multiply(BigDecimal("100")).divide(pct, 2, RoundingMode.HALF_UP)
                    FormulaContainer(expression = "کل = {frac:${DecimalMath.formatClean(part)} × 100|${DecimalMath.formatClean(pct)}} = ${DecimalMath.formatClean(whole)}")
                    PercentChangeBarDiagram(part.toInt().coerceAtLeast(1), whole.toInt().coerceAtLeast(1), "مقایسه جزء با کل")
                }
            }
            PctExtraMode.CHANGE -> {
                NumericInputField(value = aInput, onValueChange = { aInput = it }, label = "مقدار اولیه", keyboardType = KeyboardType.Decimal, modifier = Modifier.fillMaxWidth())
                NumericInputField(value = bInput, onValueChange = { bInput = it }, label = "مقدار نهایی", keyboardType = KeyboardType.Decimal, modifier = Modifier.fillMaxWidth())
                val oldV = DigitParser.parseBigDecimal(aInput)
                val newV = DigitParser.parseBigDecimal(bInput)
                if (oldV != null && newV != null && oldV > BigDecimal.ZERO) {
                    val chg = newV.subtract(oldV).multiply(BigDecimal("100")).divide(oldV, 2, RoundingMode.HALF_UP)
                    FormulaContainer(expression = "{frac:${DecimalMath.formatClean(newV)} − ${DecimalMath.formatClean(oldV)}|${DecimalMath.formatClean(oldV)}} × 100% = ${DecimalMath.formatClean(chg)}%")
                    PercentChangeBarDiagram(oldV.toInt().coerceAtLeast(1), newV.toInt().coerceAtLeast(0))
                }
            }
            PctExtraMode.SUCCESSIVE -> {
                NumericInputField(value = baseInput, onValueChange = { baseInput = it }, label = "مقدار پایه", keyboardType = KeyboardType.Decimal, modifier = Modifier.fillMaxWidth())
                Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                    NumericInputField(value = aInput, onValueChange = { aInput = it }, label = "تغییر اول (%)", keyboardType = KeyboardType.Number, modifier = Modifier.weight(1f))
                    NumericInputField(value = bInput, onValueChange = { bInput = it }, label = "تغییر دوم (%)", keyboardType = KeyboardType.Number, modifier = Modifier.weight(1f))
                }
                val base = DigitParser.parseBigDecimal(baseInput)
                val p1 = DigitParser.parseBigDecimal(aInput)
                val p2 = DigitParser.parseBigDecimal(bInput)
                if (base != null && p1 != null && p2 != null && base > BigDecimal.ZERO) {
                    val f1 = BigDecimal("100").add(p1).divide(BigDecimal("100"), 4, RoundingMode.HALF_UP)
                    val f2 = BigDecimal("100").add(p2).divide(BigDecimal("100"), 4, RoundingMode.HALF_UP)
                    val step1 = base.multiply(f1)
                    val finalV = step1.multiply(f2).setScale(2, RoundingMode.HALF_UP)
                    FormulaContainer(expression = "${DecimalMath.formatClean(base)} → ${DecimalMath.formatClean(step1.setScale(2, RoundingMode.HALF_UP))} → ${DecimalMath.formatClean(finalV)}")
                    PercentChangeBarDiagram(base.toInt().coerceAtLeast(1), finalV.toInt().coerceAtLeast(0), "اثر تغییر متوالی")
                }
            }
        }
    }
}

@Composable
private fun PercentagePieChartToolCard() {
    var s1 by remember { mutableIntStateOf(40) }
    var s2 by remember { mutableIntStateOf(35) }
    val s3 = (100 - s1 - s2).coerceAtLeast(0)
    val style = LocalNumberStyle.current

    ExtraToolShellCard(
        title = "ابزار ۳: سازندهٔ نمودار دایره‌ای",
        subtitle = "سهم دو بخش اول را جابه‌جا کن تا زاویه مرکزی هر قطاع (از ۳۶۰ درجه) فوراً رسم شود."
    ) {
        Text("ورزش: ${NumberFormatter.formatInt(s1, style)}٪", style = MaterialTheme.typography.labelLarge)
        Slider(value = s1.toFloat(), onValueChange = { s1 = it.toInt().coerceIn(5, 85 - s2) }, valueRange = 5f..85f)
        Text("مطالعه: ${NumberFormatter.formatInt(s2, style)}٪", style = MaterialTheme.typography.labelLarge)
        Slider(value = s2.toFloat(), onValueChange = { s2 = it.toInt().coerceIn(5, 95 - s1) }, valueRange = 5f..85f)

        val deg1 = (s1 * 3.6).roundToInt()
        FormulaContainer(expression = "$s1% × 3.6° = ${deg1}°")
        PercentPieChartDiagram(
            slices = listOf("ورزش" to s1, "مطالعه" to s2, "هنر" to s3),
            label = "مجموع سه بخش = ۱۰۰٪ (۳۶۰°)"
        )
    }
}

@Composable
private fun ExtraToolShellCard(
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
            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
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
