package com.r.m.f.r.feature.learning.tools

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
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
import com.r.m.f.r.core.theme.LocalDecimalSeparator
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.domain.math.DecimalMath
import com.r.m.f.r.domain.math.DigitParser
import com.r.m.f.r.core.math.Rational
import com.r.m.f.r.feature.learning.components.FractionNumberLineDiagram
import com.r.m.f.r.feature.learning.components.FractionOfAmountDiagram
import java.math.BigDecimal
import java.math.RoundingMode

/**
 * Tools 2 & 3 for Fractions module so the module provides 3 interactive tools:
 * 1) FractionsToolCard (operations & comparison)
 * 2) FractionOfAmountToolCard (interactive fraction-of-amount explorer)
 * 3) FractionNumberLineToolCard (interactive number line + mixed conversion)
 */
@Composable
fun FractionExtraTools(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
    ) {
        FractionOfAmountToolCard()
        FractionNumberLineToolCard()
    }
}

@Composable
private fun FractionOfAmountToolCard() {
    var num by remember { mutableIntStateOf(3) }
    var den by remember { mutableIntStateOf(5) }
    var amountText by remember { mutableStateOf("60") }
    val total = DigitParser.parseBigInteger(amountText)?.toInt()?.coerceIn(1, 10_000) ?: 60
    val safeNum = num.coerceIn(1, den)
    val exact = Rational.of(safeNum.toLong() * total.toLong(), den.toLong())

    ToolShellCard(
        title = "ابزار ۲: کسر از یک مقدار",
        subtitle = "صورت، مخرج و مقدار کل را تغییر بده تا سهم دقیق و شکل آن را ببینی."
    ) {
        NumericInputField(
            value = amountText,
            onValueChange = { amountText = it },
            label = "مقدار کل",
            keyboardType = KeyboardType.Number,
            modifier = Modifier.fillMaxWidth().testTag("frac_amount_input")
        )
        Text("صورت: ${NumberFormatter.formatInt(safeNum, LocalNumberStyle.current)}", style = MaterialTheme.typography.labelLarge)
        Slider(value = safeNum.toFloat(), onValueChange = { num = it.toInt().coerceIn(1, den) }, valueRange = 1f..den.toFloat())
        Text("مخرج: ${NumberFormatter.formatInt(den, LocalNumberStyle.current)}", style = MaterialTheme.typography.labelLarge)
        Slider(value = den.toFloat(), onValueChange = { den = it.toInt().coerceIn(2, 12); if (num > den) num = den }, valueRange = 2f..12f)

        FormulaContainer(
            expression = "{frac:$safeNum|$den} × $total = {frac:${safeNum * total}|$den} = ${exact.toDisplayString()}"
        )
        FractionOfAmountDiagram(numerator = safeNum, denominator = den, totalAmount = total)
    }
}

@Composable
private fun FractionNumberLineToolCard() {
    var num by remember { mutableIntStateOf(5) }
    var den by remember { mutableIntStateOf(4) }
    val whole = num / den
    val rem = num % den
    val decimal = BigDecimal(num).divide(BigDecimal(den), 3, RoundingMode.HALF_UP)

    ToolShellCard(
        title = "ابزار ۳: محور کسر و عدد مخلوط",
        subtitle = "کسر را جابه‌جا کن و نمایش آن روی محور، عدد مخلوط و معادل اعشاری را هم‌زمان ببین."
    ) {
        Text("صورت: ${NumberFormatter.formatInt(num, LocalNumberStyle.current)}", style = MaterialTheme.typography.labelLarge)
        Slider(value = num.toFloat(), onValueChange = { num = it.toInt().coerceIn(0, den * 2) }, valueRange = 0f..(den * 2).toFloat())
        Text("مخرج: ${NumberFormatter.formatInt(den, LocalNumberStyle.current)}", style = MaterialTheme.typography.labelLarge)
        Slider(value = den.toFloat(), onValueChange = { den = it.toInt().coerceIn(2, 10); if (num > den * 2) num = den * 2 }, valueRange = 2f..10f)

        val mixedExpr = if (rem == 0) "$whole" else if (whole == 0) "{frac:$rem|$den}" else "{mixed:$whole|$rem|$den}"
        FormulaContainer(expression = "{frac:$num|$den} = $mixedExpr ≈ ${DecimalMath.formatClean(decimal)}")
        FractionNumberLineDiagram(numerator = num, denominator = den, maxWhole = 2)
    }
}

/**
 * Tools 2 & 3 for Decimals module so the module provides 3 interactive tools:
 * 1) DecimalsToolCard (exact calculator, place value, rounding, number line)
 * 2) DecimalToFractionToolCard (decimal ↔ simplified fraction converter)
 * 3) DecimalPowerOfTenToolCard (fast ×/÷ 10, 100, 1000 slider)
 */
@Composable
fun DecimalExtraTools(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
    ) {
        DecimalToFractionToolCard()
        DecimalPowerOfTenToolCard()
    }
}

@Composable
private fun DecimalToFractionToolCard() {
    var input by remember { mutableStateOf("0.75") }
    val parsed = DigitParser.parseBigDecimal(input)
    val style = LocalNumberStyle.current
    val sep = LocalDecimalSeparator.current

    ToolShellCard(
        title = "ابزار ۲: تبدیل اعشار به ساده‌ترین کسر",
        subtitle = "یک عدد اعشاری بنویس تا کسر اعشاری اولیه و شکل ساده‌شدهٔ آن را ببینی."
    ) {
        NumericInputField(
            value = input,
            onValueChange = { input = it },
            label = "عدد اعشاری",
            keyboardType = KeyboardType.Decimal,
            modifier = Modifier.fillMaxWidth().testTag("dec_to_frac_input")
        )
        if (parsed != null && parsed.scale() <= 6) {
            val scale = parsed.scale().coerceAtLeast(0)
            val den = BigDecimal.TEN.pow(scale).toBigInteger()
            val num = parsed.movePointRight(scale).toBigInteger()
            val simplified = Rational.of(num, den)
            val clean = DecimalMath.formatClean(parsed)
            FormulaContainer(
                expression = "$clean = {frac:$num|$den} = {frac:${simplified.numerator}|${simplified.denominator}}"
            )
            Text(
                text = "تعداد ارقام بعد از ممیز: ${NumberFormatter.formatInt(scale, style)} — نمایش فعلی: ${NumberFormatter.formatDecimal(clean, style, sep)}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            Text("لطفاً یک عدد اعشاری معتبر (حداکثر ۶ رقم اعشار) وارد کن.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
        }
    }
}

@Composable
private fun DecimalPowerOfTenToolCard() {
    var input by remember { mutableStateOf("3.45") }
    var isMultiply by remember { mutableStateOf(true) }
    var factor by remember { mutableIntStateOf(10) }
    val parsed = DigitParser.parseBigDecimal(input)

    ToolShellCard(
        title = "ابزار ۳: ضرب و تقسیم سریع در ۱۰، ۱۰۰ و ۱۰۰۰",
        subtitle = "حرکت ممیز به راست (ضرب) یا به چپ (تقسیم) را با یک لمس امتحان کن."
    ) {
        NumericInputField(
            value = input,
            onValueChange = { input = it },
            label = "عدد اعشاری",
            keyboardType = KeyboardType.Decimal,
            modifier = Modifier.fillMaxWidth().testTag("dec_pow10_input")
        )
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            FilterChip(
                selected = isMultiply,
                onClick = { isMultiply = true },
                label = { Text("ضرب (×)") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
            FilterChip(
                selected = !isMultiply,
                onClick = { isMultiply = false },
                label = { Text("تقسیم (÷)") },
                modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
            listOf(10, 100, 1000).forEach { f ->
                FilterChip(
                    selected = factor == f,
                    onClick = { factor = f },
                    label = { Text(NumberFormatter.formatInt(f, LocalNumberStyle.current)) },
                    modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                )
            }
        }
        if (parsed != null) {
            val res = if (isMultiply) parsed.multiply(BigDecimal(factor)) else parsed.divide(BigDecimal(factor))
            val opSym = if (isMultiply) "×" else "÷"
            FormulaContainer(
                expression = "${DecimalMath.formatClean(parsed)} $opSym $factor = ${DecimalMath.formatClean(res)}"
            )
            val zeros = factor.toString().length - 1
            val dir = if (isMultiply) "راست" else "چپ"
            Text(
                text = "ممیز ${NumberFormatter.formatInt(zeros, LocalNumberStyle.current)} خانه به سمت $dir حرکت کرد.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun ToolShellCard(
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
