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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.FormulaContainer
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.domain.math.FractionCalculation
import com.r.m.f.r.domain.math.FractionMath
import com.r.m.f.r.domain.math.FractionOp
import com.r.m.f.r.domain.math.MathResult
import com.r.m.f.r.domain.math.Rational
import com.r.m.f.r.feature.learning.components.FractionBarDiagram
import com.r.m.f.r.feature.learning.components.FractionCompareDiagram
import com.r.m.f.r.feature.learning.components.StepExplanationBox

@Composable
fun FractionsToolCard(modifier: Modifier = Modifier) {
    var numA by remember { mutableStateOf("1") }
    var denA by remember { mutableStateOf("2") }
    var numB by remember { mutableStateOf("1") }
    var denB by remember { mutableStateOf("3") }
    var selectedOp by remember { mutableStateOf(FractionOp.ADD) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var calcResult by remember { mutableStateOf<FractionCalculation?>(null) }
    var pairResult by remember { mutableStateOf<Pair<Rational, Rational>?>(null) }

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
                text = "آزمایشگاه کسرها",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "دو کسر وارد کنید تا عملیات دقیق، شکل تصویری و مراحل حل را ببینید (از ارقام فارسی یا انگلیسی می‌توانید استفاده کنید).",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                FractionOp.entries.forEach { op ->
                    FilterChip(
                        selected = selectedOp == op,
                        onClick = { selectedOp = op },
                        label = { Text(op.labelFa) },
                        modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
            ) {
                FractionInputColumn(
                    title = "کسر اول",
                    numerator = numA,
                    denominator = denA,
                    onNumeratorChange = { numA = it },
                    onDenominatorChange = { denA = it },
                    modifier = Modifier.weight(1f)
                )
                FractionInputColumn(
                    title = "کسر دوم",
                    numerator = numB,
                    denominator = denB,
                    onNumeratorChange = { numB = it },
                    onDenominatorChange = { denB = it },
                    modifier = Modifier.weight(1f)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                Button(
                    onClick = {
                        val a = FractionMath.parse(numA, denA)
                        val b = FractionMath.parse(numB, denB)
                        when {
                            a is MathResult.Error -> {
                                errorMessage = "کسر اول: ${a.messageFa}"
                                calcResult = null
                            }
                            b is MathResult.Error -> {
                                errorMessage = "کسر دوم: ${b.messageFa}"
                                calcResult = null
                            }
                            a is MathResult.Success && b is MathResult.Success -> {
                                when (val res = FractionMath.calculate(a.value, b.value, selectedOp)) {
                                    is MathResult.Error -> {
                                        errorMessage = res.messageFa
                                        calcResult = null
                                    }
                                    is MathResult.Success -> {
                                        errorMessage = null
                                        calcResult = res.value
                                        pairResult = a.value.simplified() to b.value.simplified()
                                    }
                                }
                            }
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = Spacing.minTouchTarget)
                ) {
                    Text("محاسبه و توضیح")
                }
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

            calcResult?.let { res ->
                val pair = pairResult
                if (selectedOp == FractionOp.COMPARE && pair != null && res.comparisonSymbol != null) {
                    FormulaContainer(
                        expression = "${pair.first.toDisplayString()}  ${res.comparisonSymbol}  ${pair.second.toDisplayString()}"
                    )
                    val maxCompareDen = java.math.BigInteger.valueOf(20)
                    if (
                        pair.first.denominator > java.math.BigInteger.ZERO &&
                        pair.first.denominator <= maxCompareDen &&
                        pair.second.denominator > java.math.BigInteger.ZERO &&
                        pair.second.denominator <= maxCompareDen &&
                        pair.first.numerator.abs() <= pair.first.denominator.multiply(java.math.BigInteger.valueOf(3)) &&
                        pair.second.numerator.abs() <= pair.second.denominator.multiply(java.math.BigInteger.valueOf(3))
                    ) {
                        FractionCompareDiagram(
                            leftNum = pair.first.numerator.toInt(),
                            leftDen = pair.first.denominator.toInt(),
                            rightNum = pair.second.numerator.toInt(),
                            rightDen = pair.second.denominator.toInt(),
                            operator = res.comparisonSymbol
                        )
                    }
                } else {
                    FormulaContainer(expression = res.result.toDisplayString())
                    res.mixedNumber?.let { mixed ->
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "صورت مخلوط:",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            MathExpressionText(
                                expression = mixed.toDisplayString(),
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    val maxBarDen = java.math.BigInteger.valueOf(16)
                    if (
                        res.result.denominator > java.math.BigInteger.ZERO &&
                        res.result.denominator <= maxBarDen &&
                        res.result.numerator.abs() <= res.result.denominator.multiply(java.math.BigInteger.valueOf(3))
                    ) {
                        FractionBarDiagram(
                            numerator = res.result.numerator.toInt(),
                            denominator = res.result.denominator.toInt(),
                            label = "نمایش تصویری نتیجه"
                        )
                    }
                }
                StepExplanationBox(steps = res.steps)
            }
        }
    }
}

@Composable
private fun FractionInputColumn(
    title: String,
    numerator: String,
    denominator: String,
    onNumeratorChange: (String) -> Unit,
    onDenominatorChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
            OutlinedTextField(
                value = numerator,
                onValueChange = onNumeratorChange,
                label = { Text("صورت") },
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Ltr),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = denominator,
                onValueChange = onDenominatorChange,
                label = { Text("مخرج") },
                singleLine = true,
                textStyle = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Ltr),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
