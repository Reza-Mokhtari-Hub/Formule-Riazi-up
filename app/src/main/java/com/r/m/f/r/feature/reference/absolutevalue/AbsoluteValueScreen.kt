package com.r.m.f.r.feature.reference.absolutevalue

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Exposure
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.r.m.f.r.R
import com.r.m.f.r.core.components.EducationalContentCard
import com.r.m.f.r.core.components.EducationalHintCard
import com.r.m.f.r.core.components.EducationalPageScaffold
import com.r.m.f.r.core.components.EducationalResultCard
import com.r.m.f.r.core.components.EducationalSectionHeader
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.components.MathFormulaContainer
import com.r.m.f.r.core.components.NumericInputField
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.AbsoluteValueResult
import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.MathFontFamily
import com.r.m.f.r.feature.learning.components.SharedDynamicPracticeList
import com.r.m.f.r.feature.reference.ReferenceStepsSummaryCard
import com.r.m.f.r.feature.reference.ShowStepsToggleChip

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AbsoluteValueScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    var inputText by rememberSaveable { mutableStateOf("-7") }
    var submittedText by rememberSaveable { mutableStateOf("-7") }
    var resultState by rememberSaveable(stateSaver = AbsResultKeySaver) {
        mutableStateOf(submittedText)
    }

    val calculation = NumberTheoryEngine.calculateAbsoluteValue(resultState)
    val errorText = if (calculation is AbsoluteValueResult.Error) calculation.messageFa else null
    val success = calculation as? AbsoluteValueResult.Success

    val exampleValues = listOf("-7", "5", "0", "-3.5")
    val tabs = listOf("محاسبه‌گر", "تمرین")
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var showSteps by rememberSaveable { mutableStateOf(true) }

    EducationalPageScaffold(
        title = stringResource(R.string.abs_title),
        onBackClick = onBackClick,
        modifier = modifier
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            TabRow(
                selectedTabIndex = selectedTab.coerceIn(0, tabs.lastIndex),
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title, maxLines = 1) },
                        modifier = Modifier.testTag("abs_tab_$index")
                    )
                }
            }
            Box(modifier = Modifier.fillMaxSize()) {
                when (selectedTab) {
                    0 -> LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("abs_list"),
                        contentPadding = PaddingValues(Spacing.md),
                        verticalArrangement = Arrangement.spacedBy(Spacing.md)
                    ) {
            item(key = "header") {
                EducationalSectionHeader(
                    title = stringResource(R.string.abs_title),
                    subtitle = stringResource(R.string.abs_subtitle),
                    icon = Icons.Rounded.Exposure
                )
            }

            item(key = "input_card") {
                EducationalContentCard {
                    NumericInputField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        label = stringResource(R.string.abs_input_label),
                        keyboardType = KeyboardType.Decimal,
                        isError = errorText != null,
                        supportingText = errorText,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("abs_input_field")
                    )

                    Button(
                        onClick = {
                            submittedText = inputText
                            resultState = inputText
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = Spacing.minTouchTarget)
                            .testTag("abs_calculate_button")
                    ) {
                        Text(
                            text = stringResource(R.string.abs_calculate_button),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        exampleValues.forEach { sample ->
                            FilterChip(
                                selected = NumberTheoryEngine.normalizeNumericInput(resultState) == sample,
                                onClick = {
                                    inputText = sample
                                    submittedText = sample
                                    resultState = sample
                                },
                                label = {
                                    MathExpressionText(
                                        expression = "|$sample|",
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
                                    .testTag("abs_sample_$sample")
                            )
                        }
                    }
                }
            }

            item(key = "number_line_card") {
                EducationalContentCard {
                    Text(
                        text = "نمایش فاصله روی محور اعداد",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.medium,
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        AbsoluteValueNumberLine(
                            inputValue = success?.value?.let { if (success.isNegative) it.negate() else it },
                            inputDisplay = success?.inputFormatted,
                            distanceDisplay = success?.resultFormatted,
                            isNegative = success?.isNegative == true,
                            isZero = success?.isZero == true,
                            modifier = Modifier.padding(vertical = Spacing.xs)
                        )
                    }

                    success?.let { res ->
                        EducationalResultCard(
                            label = stringResource(R.string.abs_result_label),
                            result = res.resultFormatted,
                            subtitle = "|${res.inputFormatted}| = ${res.resultFormatted}",
                            modifier = Modifier.testTag("abs_result_card")
                        )

                        val reason = when {
                            res.isZero -> "عدد 0 دقیقاً روی مبدأ محور قرار دارد؛ پس فاصلهٔ آن تا صفر برابر 0 است."
                            res.isNegative -> "عدد ${NumberFormatter.formatDigits(res.inputFormatted, numberStyle)} در سمت چپ صفر قرار دارد، اما فاصلهٔ آن تا صفر برابر ${NumberFormatter.formatDigits(res.resultFormatted, numberStyle)} واحد است."
                            else -> "عدد ${NumberFormatter.formatDigits(res.inputFormatted, numberStyle)} در سمت راست صفر قرار دارد و فاصلهٔ آن تا صفر برابر ${NumberFormatter.formatDigits(res.resultFormatted, numberStyle)} واحد است."
                        }
                        ShowStepsToggleChip(
                            showSteps = showSteps,
                            onToggle = { showSteps = !showSteps },
                            testTag = "abs_show_steps_toggle"
                        )
                        ReferenceStepsSummaryCard(
                            visible = showSteps,
                            title = "گام‌های محاسبه قدر مطلق",
                            steps = listOf(
                                "علامت و جایگاه عدد ${res.inputFormatted} را نسبت به صفر روی محور مشخص می‌کنیم.",
                                reason,
                                "نتیجه: |${res.inputFormatted}| = ${res.resultFormatted}."
                            )
                        )
                    }
                }
            }

            item(key = "worked_examples") {
                EducationalContentCard {
                    Text(
                        text = stringResource(R.string.abs_examples_title),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    MathFormulaContainer(expression = "|-7| = 7")
                    MathFormulaContainer(expression = "|5| = 5")
                    MathFormulaContainer(expression = "|0| = 0")
                }
            }

            item(key = "tip") {
                EducationalHintCard(
                    title = stringResource(R.string.abs_tip_title),
                    text = stringResource(R.string.abs_tip_body),
                    icon = Icons.Rounded.Lightbulb,
                    useSecondaryTone = true
                )
            }
        }
                    else -> SharedDynamicPracticeList(
                        moduleKey = AbsoluteValuePracticeTemplates.MODULE_KEY,
                        templates = AbsoluteValuePracticeTemplates.templates,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}

private val AbsResultKeySaver = androidx.compose.runtime.saveable.autoSaver<String>()
