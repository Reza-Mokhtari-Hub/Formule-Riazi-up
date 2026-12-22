package com.r.m.f.r.feature.reference.scientific

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Superscript
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Box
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
import com.r.m.f.r.core.components.NumericInputField
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.Batch4MathEngine
import com.r.m.f.r.core.math.ScientificNotationResult
import com.r.m.f.r.core.theme.MathFontFamily
import com.r.m.f.r.feature.learning.components.SharedDynamicPracticeList
import com.r.m.f.r.feature.reference.ReferenceStepsSummaryCard
import com.r.m.f.r.feature.reference.ShowStepsToggleChip

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ScientificNotationScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var inputText by rememberSaveable { mutableStateOf("12345.6") }
    var sigInput by rememberSaveable { mutableStateOf("") }
    var submittedInput by rememberSaveable { mutableStateOf("12345.6") }
    var submittedSig by rememberSaveable { mutableStateOf("") }

    val result = Batch4MathEngine.toScientificNotation(submittedInput, submittedSig)
    val errorText = (result as? ScientificNotationResult.Error)?.messageFa
    val success = result as? ScientificNotationResult.Success

    val quickSamples = listOf("12345.6", "0.0042", "-890000", "0", "7.5")
    val tabs = listOf("محاسبه‌گر", "تمرین")
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var showSteps by rememberSaveable { mutableStateOf(true) }

    EducationalPageScaffold(
        title = stringResource(R.string.scientific_title),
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
                        modifier = Modifier.testTag("scientific_tab_$index")
                    )
                }
            }
            Box(modifier = Modifier.fillMaxSize()) {
                when (selectedTab) {
                    0 -> LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("scientific_list"),
                        contentPadding = PaddingValues(Spacing.md),
                        verticalArrangement = Arrangement.spacedBy(Spacing.md)
                    ) {
            item(key = "header") {
                EducationalSectionHeader(
                    title = stringResource(R.string.scientific_title),
                    subtitle = stringResource(R.string.scientific_subtitle),
                    icon = Icons.Rounded.Superscript
                )
            }

            item(key = "inputs") {
                EducationalContentCard {
                    NumericInputField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        label = stringResource(R.string.scientific_input_label),
                        keyboardType = KeyboardType.Decimal,
                        isError = errorText != null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("scientific_input")
                    )

                    NumericInputField(
                        value = sigInput,
                        onValueChange = { sigInput = it },
                        label = stringResource(R.string.scientific_sig_label),
                        keyboardType = KeyboardType.Number,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("scientific_sig_input")
                    )

                    errorText?.let { err ->
                        Text(
                            text = err,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.testTag("scientific_error_text")
                        )
                    }

                    Button(
                        onClick = {
                            submittedInput = inputText
                            submittedSig = sigInput
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = Spacing.minTouchTarget)
                            .testTag("scientific_calculate_button")
                    ) {
                        Text(
                            text = stringResource(R.string.scientific_button),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        quickSamples.forEach { sample ->
                            FilterChip(
                                selected = submittedInput == sample && submittedSig.isEmpty(),
                                onClick = {
                                    inputText = sample
                                    sigInput = ""
                                    submittedInput = sample
                                    submittedSig = ""
                                },
                                label = {
                                    MathExpressionText(
                                        expression = sample,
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
                                    .testTag("scientific_sample_$sample")
                            )
                        }
                    }
                }
            }

            success?.let { res ->
                item(key = "result") {
                    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                        EducationalResultCard(
                            label = stringResource(R.string.scientific_result_label),
                            result = res.formattedSuperscript,
                            subtitle = if (res.isZero) "0 = 0" else "${res.originalNormalized} = ${res.formattedCaret}",
                            modifier = Modifier.testTag("scientific_result_card")
                        )

                        if (!res.isZero) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                            ) {
                                EducationalResultCard(
                                    label = stringResource(R.string.scientific_coeff_label),
                                    result = res.coefficientDisplay,
                                    subtitle = "1 ≤ |a| < 10",
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("scientific_coeff_card")
                                )
                                EducationalResultCard(
                                    label = stringResource(R.string.scientific_exp_label),
                                    result = res.exponent.toString(),
                                    subtitle = "10${Batch4MathEngine.toSignedSuperscript(res.exponent)}",
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("scientific_exp_card")
                                )
                            }
                        }

                        ShowStepsToggleChip(
                            showSteps = showSteps,
                            onToggle = { showSteps = !showSteps },
                            testTag = "scientific_show_steps_toggle"
                        )

                        ReferenceStepsSummaryCard(
                            visible = showSteps,
                            title = "گام‌های تبدیل به نماد علمی",
                            steps = if (res.isZero) {
                                listOf("عدد صفر در نماد علمی همان 0 نمایش داده می‌شود.")
                            } else {
                                listOf(
                                    "ممیز عدد ${res.originalNormalized} را جابه‌جا می‌کنیم تا قدر مطلق ضریب بین 1 و 10 قرار گیرد: ${res.coefficientDisplay}.",
                                    res.explanationFa,
                                    "نتیجه نهایی: ${res.formattedSuperscript}."
                                )
                            }
                        )
                    }
                }
            }

            item(key = "tip") {
                EducationalHintCard(
                    title = stringResource(R.string.scientific_tip_title),
                    text = stringResource(R.string.scientific_tip_body),
                    icon = Icons.Rounded.Lightbulb,
                    useSecondaryTone = true
                )
            }
        }
                    else -> SharedDynamicPracticeList(
                        moduleKey = ScientificNotationPracticeTemplates.MODULE_KEY,
                        templates = ScientificNotationPracticeTemplates.templates,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}
