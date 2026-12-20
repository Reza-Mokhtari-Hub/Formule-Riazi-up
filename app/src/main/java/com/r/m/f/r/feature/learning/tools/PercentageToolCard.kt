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
import com.r.m.f.r.domain.math.PercentageMath
import com.r.m.f.r.feature.learning.components.PercentageGridDiagram
import com.r.m.f.r.feature.learning.components.StepExplanationBox

private enum class PercentMode(val labelFa: String, val firstLabel: String, val secondLabel: String) {
    PERCENT_OF("درصد یک عدد", "درصد (%)", "عدد کل"),
    WHAT_PERCENT("نسبت درصدی", "جزء", "کل"),
    INCREASE("افزایش درصدی", "درصد افزایش", "مقدار اولیه"),
    DECREASE("کاهش درصدی", "درصد کاهش", "مقدار اولیه")
}

@Composable
fun PercentageToolCard(modifier: Modifier = Modifier) {
    var mode by remember { mutableStateOf(PercentMode.PERCENT_OF) }
    var firstInput by remember { mutableStateOf("25") }
    var secondInput by remember { mutableStateOf("200") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var displayResult by remember { mutableStateOf<String?>(null) }
    var visualPercent by remember { mutableStateOf(25f) }
    var steps by remember { mutableStateOf<List<String>>(emptyList()) }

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
                text = "آزمایشگاه تصویری درصد",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                PercentMode.entries.forEach { opt ->
                    FilterChip(
                        selected = mode == opt,
                        onClick = {
                            mode = opt
                            errorMessage = null
                            displayResult = null
                            steps = emptyList()
                        },
                        label = { Text(opt.labelFa) },
                        modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                    )
                }
            }

            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                ) {
                    OutlinedTextField(
                        value = firstInput,
                        onValueChange = { firstInput = it },
                        label = { Text(mode.firstLabel) },
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Ltr),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = secondInput,
                        onValueChange = { secondInput = it },
                        label = { Text(mode.secondLabel) },
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Ltr),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Button(
                onClick = {
                    val a = DigitParser.parseBigDecimal(firstInput)
                    val b = DigitParser.parseBigDecimal(secondInput)
                    if (a == null || b == null) {
                        errorMessage = "لطفاً مقادیر عددی معتبر وارد کنید."
                        return@Button
                    }
                    errorMessage = null
                    when (mode) {
                        PercentMode.PERCENT_OF -> {
                            val res = PercentageMath.percentOf(a, b)
                            displayResult = res.display
                            visualPercent = res.visualPercent
                            steps = res.steps
                        }
                        PercentMode.WHAT_PERCENT -> when (val res = PercentageMath.whatPercentOf(a, b)) {
                            is MathResult.Error -> errorMessage = res.messageFa
                            is MathResult.Success -> {
                                displayResult = res.value.display
                                visualPercent = res.value.visualPercent
                                steps = res.value.steps
                            }
                        }
                        PercentMode.INCREASE -> {
                            val res = PercentageMath.increaseByPercent(b, a)
                            displayResult = res.display
                            visualPercent = res.visualPercent
                            steps = res.steps
                        }
                        PercentMode.DECREASE -> {
                            val res = PercentageMath.decreaseByPercent(b, a)
                            displayResult = res.display
                            visualPercent = res.visualPercent
                            steps = res.steps
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = Spacing.minTouchTarget)
            ) {
                Text("محاسبه و نمایش شبکه ۱۰۰ تایی")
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

            displayResult?.let { FormulaContainer(expression = it) }
            PercentageGridDiagram(
                percent = visualPercent,
                label = "نمایش درصدی روی شبکه ۱۰۰ خانه"
            )
            if (steps.isNotEmpty()) StepExplanationBox(steps = steps)
        }
    }
}
