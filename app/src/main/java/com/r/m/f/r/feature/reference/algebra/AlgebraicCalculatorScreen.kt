package com.r.m.f.r.feature.reference.algebra

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Functions
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.r.m.f.r.R
import com.r.m.f.r.core.components.EducationalContentCard
import com.r.m.f.r.core.components.EducationalHintCard
import com.r.m.f.r.core.components.EducationalPageScaffold
import com.r.m.f.r.core.components.EducationalResultCard
import com.r.m.f.r.core.components.EducationalSectionHeader
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.AlgebraicEvalResult
import com.r.m.f.r.core.math.Batch4MathEngine
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.core.theme.MathFontFamily
import com.r.m.f.r.feature.reference.ShowStepsToggleChip

private data class AlgebraSample(val expr: String, val vars: String, val label: String)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AlgebraicCalculatorScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current

    var exprInput by rememberSaveable { mutableStateOf("2*a + 3*b - c") }
    var varsInput by rememberSaveable { mutableStateOf("a=1, b=5, c=4") }
    var submittedExpr by rememberSaveable { mutableStateOf("2*a + 3*b - c") }
    var submittedVars by rememberSaveable { mutableStateOf("a=1, b=5, c=4") }
    var hasSubmitted by rememberSaveable { mutableStateOf(true) }
    var showSteps by rememberSaveable { mutableStateOf(true) }

    val evalResult = if (hasSubmitted) {
        Batch4MathEngine.evaluateAlgebraicExpression(submittedExpr, submittedVars)
    } else {
        null
    }
    val errorText = (evalResult as? AlgebraicEvalResult.Error)?.messageFa
    val success = evalResult as? AlgebraicEvalResult.Success

    val samples = listOf(
        AlgebraSample("2*a + 3*b - c", "a=1, b=5, c=4", "2a+3b-c"),
        AlgebraSample("(x + 2) * (y - 3)", "x=4, y=8", "(x+2)(y-3)"),
        AlgebraSample("-a + b / 2", "a=3, b=10", "-a+b/2")
    )

    EducationalPageScaffold(
        title = stringResource(R.string.algebra_title),
        onBackClick = onBackClick,
        modifier = modifier
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("algebra_list"),
            contentPadding = PaddingValues(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            item(key = "header") {
                EducationalSectionHeader(
                    title = stringResource(R.string.algebra_title),
                    subtitle = stringResource(R.string.algebra_subtitle),
                    icon = Icons.Rounded.Functions
                )
            }

            item(key = "inputs") {
                EducationalContentCard {
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        OutlinedTextField(
                            value = exprInput,
                            onValueChange = { exprInput = it },
                            label = {
                                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                    Text(stringResource(R.string.algebra_expr_label))
                                }
                            },
                            isError = errorText != null,
                            singleLine = true,
                            textStyle = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = MathFontFamily,
                                fontWeight = FontWeight.SemiBold
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("algebra_expr_input")
                        )
                    }

                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                        OutlinedTextField(
                            value = varsInput,
                            onValueChange = { varsInput = it },
                            label = {
                                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                    Text(stringResource(R.string.algebra_vars_label))
                                }
                            },
                            singleLine = true,
                            textStyle = MaterialTheme.typography.titleMedium.copy(
                                fontFamily = MathFontFamily,
                                fontWeight = FontWeight.Medium
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("algebra_vars_input")
                        )
                    }

                    errorText?.let { err ->
                        Text(
                            text = err,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.testTag("algebra_error_text")
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                    ) {
                        Button(
                            onClick = {
                                submittedExpr = exprInput
                                submittedVars = varsInput
                                hasSubmitted = true
                            },
                            modifier = Modifier
                                .weight(1.4f)
                                .heightIn(min = Spacing.minTouchTarget)
                                .testTag("algebra_calculate_button")
                        ) {
                            Text(
                                text = stringResource(R.string.algebra_eval_button),
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                            )
                        }

                        OutlinedButton(
                            onClick = {
                                exprInput = ""
                                varsInput = ""
                                submittedExpr = ""
                                submittedVars = ""
                                hasSubmitted = false
                            },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = Spacing.minTouchTarget)
                                .testTag("algebra_clear_button")
                        ) {
                            Text(stringResource(R.string.algebra_clear_button))
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        samples.forEach { sample ->
                            FilterChip(
                                selected = hasSubmitted && submittedExpr == sample.expr && submittedVars == sample.vars,
                                onClick = {
                                    exprInput = sample.expr
                                    varsInput = sample.vars
                                    submittedExpr = sample.expr
                                    submittedVars = sample.vars
                                    hasSubmitted = true
                                },
                                label = {
                                    MathExpressionText(
                                        expression = sample.label,
                                        style = MaterialTheme.typography.labelLarge.copy(
                                            fontFamily = MathFontFamily,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                ),
                                modifier = Modifier
                                    .heightIn(min = Spacing.minTouchTarget)
                                    .testTag("algebra_sample_${sample.label}")
                            )
                        }
                    }
                }
            }

            success?.let { res ->
                item(key = "result") {
                    EducationalResultCard(
                        label = stringResource(R.string.algebra_result_label),
                        result = res.resultDisplay,
                        subtitle = "${res.substitutedExpression} = ${res.resultDisplay}",
                        modifier = Modifier.testTag("algebra_result_card")
                    )
                }

                item(key = "steps_header") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.algebra_steps_title),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        ShowStepsToggleChip(
                            showSteps = showSteps,
                            onToggle = { showSteps = !showSteps },
                            testTag = "algebra_show_steps_toggle"
                        )
                    }
                }

                if (showSteps) {
                    itemsIndexed(res.stepsFa) { index, step ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium,
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier.padding(Spacing.sm),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = semantic.infoContainer
                                ) {
                                    Text(
                                        text = NumberFormatter.formatInt(index + 1, numberStyle),
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                        color = semantic.onInfoContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                Text(
                                    text = NumberFormatter.formatDigits(step, numberStyle),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            item(key = "tip") {
                EducationalHintCard(
                    title = stringResource(R.string.algebra_tip_title),
                    text = stringResource(R.string.algebra_tip_body),
                    icon = Icons.Rounded.Lightbulb,
                    useSecondaryTone = true
                )
            }
        }
    }
}
