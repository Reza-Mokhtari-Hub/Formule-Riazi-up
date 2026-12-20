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
import com.r.m.f.r.domain.math.DecimalMath
import com.r.m.f.r.domain.math.DecimalOp
import com.r.m.f.r.domain.math.DecimalOperationResult
import com.r.m.f.r.domain.math.DigitParser
import com.r.m.f.r.domain.math.MathResult
import com.r.m.f.r.feature.learning.components.DecimalNumberLineDiagram
import com.r.m.f.r.feature.learning.components.DecimalPlaceValueTable
import com.r.m.f.r.feature.learning.components.StepExplanationBox
import kotlin.math.floor

@Composable
fun DecimalsToolCard(modifier: Modifier = Modifier) {
    var firstInput by remember { mutableStateOf("1.45") }
    var secondInput by remember { mutableStateOf("0.8") }
    var selectedOp by remember { mutableStateOf(DecimalOp.ADD) }
    var roundPlaces by remember { mutableStateOf(1) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var opResult by remember { mutableStateOf<DecimalOperationResult?>(null) }
    var previewNumber by remember { mutableStateOf<String>("1.45") }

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
                text = "آزمایشگاه اعداد اعشاری",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "محاسبه دقیق دهدهی (بدون خطای ممیز شناور)، جدول ارزش مکانی و گرد کردن.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                DecimalOp.entries.forEach { op ->
                    FilterChip(
                        selected = selectedOp == op,
                        onClick = { selectedOp = op },
                        label = { Text(op.labelFa) },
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
                        label = { Text("عدد اول") },
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Ltr),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = secondInput,
                        onValueChange = { secondInput = it },
                        label = { Text("عدد دوم") },
                        singleLine = true,
                        textStyle = MaterialTheme.typography.bodyLarge.copy(textDirection = TextDirection.Ltr),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                Button(
                    onClick = {
                        val a = DigitParser.parseBigDecimal(firstInput)
                        val b = DigitParser.parseBigDecimal(secondInput)
                        when {
                            a == null -> errorMessage = "عدد اول معتبر نیست."
                            b == null -> errorMessage = "عدد دوم معتبر نیست."
                            else -> {
                                when (val res = DecimalMath.calculate(a, b, selectedOp)) {
                                    is MathResult.Error -> {
                                        errorMessage = res.messageFa
                                        opResult = null
                                    }
                                    is MathResult.Success -> {
                                        errorMessage = null
                                        opResult = res.value
                                        previewNumber = if (selectedOp == DecimalOp.COMPARE) {
                                            DecimalMath.formatClean(a)
                                        } else {
                                            res.value.display
                                        }
                                    }
                                }
                            }
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = Spacing.minTouchTarget)
                ) {
                    Text("محاسبه")
                }

                FilterChip(
                    selected = false,
                    onClick = {
                        val a = DigitParser.parseBigDecimal(firstInput)
                        if (a == null) {
                            errorMessage = "برای گرد کردن، عدد اول را درست وارد کنید."
                        } else {
                            errorMessage = null
                            val res = DecimalMath.roundTo(a, roundPlaces)
                            opResult = res
                            previewNumber = res.display
                            roundPlaces = (roundPlaces + 1) % 4
                        }
                    },
                    label = { Text("گرد کردن تا $roundPlaces") },
                    modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                )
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

            opResult?.let { res ->
                FormulaContainer(expression = res.display)
                StepExplanationBox(steps = res.steps)
            }

            DigitParser.parseBigDecimal(previewNumber)?.let { parsedPreview ->
                DecimalPlaceValueTable(
                    numberString = previewNumber,
                    highlightZeroNote = true
                )
                val asDouble = parsedPreview.toDouble()
                if (asDouble.isFinite() && kotlin.math.abs(asDouble) <= 1_000_000.0) {
                    val start = floor(asDouble).toInt()
                    DecimalNumberLineDiagram(value = asDouble, start = start, end = start + 2)
                }
            }
        }
    }
}
