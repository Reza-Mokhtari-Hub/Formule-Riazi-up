package com.r.m.f.r.feature.learning.tools

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.FormulaContainer
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.domain.math.DigitParser
import com.r.m.f.r.domain.math.MathResult
import com.r.m.f.r.domain.math.RatioMath
import com.r.m.f.r.feature.learning.components.ProportionTableDiagram
import com.r.m.f.r.feature.learning.components.RatioBarDiagram
import com.r.m.f.r.feature.learning.components.StepExplanationBox

private enum class RatioToolMode(val labelFa: String) {
    SIMPLIFY("ساده‌کردن نسبت"),
    PROPORTION("پیدا کردن مجهول")
}

@Composable
fun RatioToolCard(modifier: Modifier = Modifier) {
    var mode by remember { mutableStateOf(RatioToolMode.SIMPLIFY) }
    var aInput by remember { mutableStateOf("12") }
    var bInput by remember { mutableStateOf("18") }
    var cInput by remember { mutableStateOf("6") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var formulaText by remember { mutableStateOf<String?>(null) }
    var steps by remember { mutableStateOf<List<String>>(emptyList()) }
    var barPair by remember { mutableStateOf<Pair<Int, Int>?>(2 to 3) }
    var tableCols by remember { mutableStateOf<List<Pair<String, String>>?>(null) }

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
                text = "آزمایشگاه نسبت و تناسب",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )

            Row(horizontalArrangement = Arrangement.spacedBy(Spacing.xs)) {
                RatioToolMode.entries.forEach { option ->
                    FilterChip(
                        selected = mode == option,
                        onClick = {
                            mode = option
                            errorMessage = null
                            formulaText = null
                            steps = emptyList()
                            tableCols = null
                        },
                        label = { Text(option.labelFa) },
                        modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                    )
                }
            }

            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                ) {
                    OutlinedTextField(
                        value = aInput,
                        onValueChange = { aInput = it },
                        label = { Text(if (mode == RatioToolMode.SIMPLIFY) "مقدار اول" else "a") },
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Ltr),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = bInput,
                        onValueChange = { bInput = it },
                        label = { Text(if (mode == RatioToolMode.SIMPLIFY) "مقدار دوم" else "b") },
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Ltr),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.weight(1f)
                    )
                    if (mode == RatioToolMode.PROPORTION) {
                        OutlinedTextField(
                            value = cInput,
                            onValueChange = { cInput = it },
                            label = { Text("c") },
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Ltr),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            Button(
                onClick = {
                    if (mode == RatioToolMode.SIMPLIFY) {
                        val a = DigitParser.parseBigInteger(aInput)
                        val b = DigitParser.parseBigInteger(bInput)
                        when {
                            a == null || b == null -> errorMessage = "برای ساده‌کردن نسبت، دو عدد صحیح وارد کنید."
                            else -> when (val res = RatioMath.simplify(a, b)) {
                                is MathResult.Error -> errorMessage = res.messageFa
                                is MathResult.Success -> {
                                    errorMessage = null
                                    formulaText = res.value.display
                                    steps = res.value.steps
                                    val maxBar = java.math.BigInteger.valueOf(50)
                                    val absL = res.value.left.abs()
                                    val absR = res.value.right.abs()
                                    barPair = if (
                                        absL > java.math.BigInteger.ZERO && absL <= maxBar &&
                                        absR > java.math.BigInteger.ZERO && absR <= maxBar
                                    ) {
                                        absL.toInt() to absR.toInt()
                                    } else {
                                        null
                                    }
                                    tableCols = null
                                }
                            }
                        }
                    } else {
                        val a = DigitParser.parseBigDecimal(aInput)
                        val b = DigitParser.parseBigDecimal(bInput)
                        val c = DigitParser.parseBigDecimal(cInput)
                        when {
                            a == null || b == null || c == null -> errorMessage = "سه مقدار عددی a، b و c را وارد کنید."
                            else -> when (val res = RatioMath.solveDirectProportion(a, b, c)) {
                                is MathResult.Error -> errorMessage = res.messageFa
                                is MathResult.Success -> {
                                    errorMessage = null
                                    formulaText = "x = ${res.value.displayX}"
                                    steps = res.value.steps
                                    barPair = null
                                    tableCols = listOf(
                                        DigitParser.normalizeNumberInput(aInput) to DigitParser.normalizeNumberInput(bInput),
                                        DigitParser.normalizeNumberInput(cInput) to res.value.displayX
                                    )
                                }
                            }
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = Spacing.minTouchTarget)
            ) {
                Text(if (mode == RatioToolMode.SIMPLIFY) "ساده کن" else "مقدار مجهول x را پیدا کن")
            }

            errorMessage?.let { msg ->
                Surface(
                    shape = MaterialTheme.shapes.small,
                    color = MaterialTheme.colorScheme.errorContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = msg,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(Spacing.sm)
                    )
                }
            }

            formulaText?.let { FormulaContainer(expression = it) }
            barPair?.let { (l, r) -> RatioBarDiagram(l, r, "مقدار اول", "مقدار دوم") }
            tableCols?.let { cols ->
                ProportionTableDiagram("ردیف اول", "ردیف دوم", cols)
            }
            if (steps.isNotEmpty()) StepExplanationBox(steps = steps)
        }
    }
}
