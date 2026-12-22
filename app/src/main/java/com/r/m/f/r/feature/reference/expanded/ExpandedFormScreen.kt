package com.r.m.f.r.feature.reference.expanded

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.ViewWeek
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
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
import com.r.m.f.r.core.math.Batch3MathEngine
import com.r.m.f.r.core.math.ExpandedFormResult
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.MathFontFamily
import com.r.m.f.r.feature.learning.components.SharedDynamicPracticeList
import com.r.m.f.r.feature.reference.ShowStepsToggleChip

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ExpandedFormScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    var inputText by rememberSaveable { mutableStateOf("4056") }
    var submittedText by rememberSaveable { mutableStateOf("4056") }

    val result = Batch3MathEngine.expandWholeNumber(submittedText)
    val errorText = (result as? ExpandedFormResult.Error)?.messageFa
    val success = result as? ExpandedFormResult.Success

    val samples = listOf("7", "4056", "12345", "100200")
    val tabs = listOf("محاسبه‌گر", "تمرین")
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var showSteps by rememberSaveable { mutableStateOf(true) }

    EducationalPageScaffold(
        title = stringResource(R.string.expanded_title),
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
                        modifier = Modifier.testTag("expanded_tab_$index")
                    )
                }
            }
            Box(modifier = Modifier.fillMaxSize()) {
                when (selectedTab) {
                    0 -> LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("expanded_list"),
                        contentPadding = PaddingValues(Spacing.md),
                        verticalArrangement = Arrangement.spacedBy(Spacing.md)
                    ) {
            item(key = "header") {
                EducationalSectionHeader(
                    title = stringResource(R.string.expanded_title),
                    subtitle = stringResource(R.string.expanded_subtitle),
                    icon = Icons.Rounded.ViewWeek
                )
            }

            item(key = "input_card") {
                EducationalContentCard {
                    NumericInputField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        label = NumberFormatter.formatDigits(stringResource(R.string.expanded_input_label), numberStyle),
                        keyboardType = KeyboardType.Number,
                        isError = errorText != null,
                        supportingText = errorText,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("expanded_input_field")
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                    ) {
                        Button(
                            onClick = { submittedText = inputText },
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = Spacing.minTouchTarget)
                                .testTag("expanded_calculate_button")
                        ) {
                            Text(
                                text = stringResource(R.string.expanded_calculate_button),
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                            )
                        }
                        OutlinedButton(
                            onClick = {
                                inputText = ""
                                submittedText = ""
                            },
                            modifier = Modifier
                                .heightIn(min = Spacing.minTouchTarget)
                                .testTag("expanded_clear_button")
                        ) {
                            Text(stringResource(R.string.expanded_clear_button))
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        samples.forEach { sample ->
                            FilterChip(
                                selected = submittedText == sample,
                                onClick = {
                                    inputText = sample
                                    submittedText = sample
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
                                    .testTag("expanded_sample_$sample")
                            )
                        }
                    }
                }
            }

            success?.let { res ->
                item(key = "summary_result") {
                    EducationalResultCard(
                        label = stringResource(R.string.expanded_result_label),
                        result = res.normalizedNumber,
                        subtitle = res.expression,
                        modifier = Modifier.testTag("expanded_result_card")
                    )
                }

                item(key = "places_header") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.expanded_places_title),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        ShowStepsToggleChip(
                            showSteps = showSteps,
                            onToggle = { showSteps = !showSteps },
                            testTag = "expanded_show_steps_toggle"
                        )
                    }
                }

                if (showSteps) {
                    itemsIndexed(res.terms, key = { idx, t -> "${idx}_${t.powerOfTen}" }) { _, term ->
                        val isZero = term.isZero
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium,
                            color = if (isZero) {
                                MaterialTheme.colorScheme.surfaceContainerLow
                            } else {
                                MaterialTheme.colorScheme.surface
                            },
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = Spacing.md, vertical = Spacing.sm),
                                horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = if (isZero) {
                                        MaterialTheme.colorScheme.surfaceVariant
                                    } else {
                                        MaterialTheme.colorScheme.primaryContainer
                                    }
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    ) {
                                        MathExpressionText(
                                            expression = term.digit.toString(),
                                            color = if (isZero) {
                                                MaterialTheme.colorScheme.onSurfaceVariant
                                            } else {
                                                MaterialTheme.colorScheme.onPrimaryContainer
                                            },
                                            style = MaterialTheme.typography.titleMedium.copy(
                                                fontFamily = MathFontFamily,
                                                fontWeight = FontWeight.Bold
                                            )
                                        )
                                    }
                                }

                                Text(
                                    text = NumberFormatter.formatDigits(term.placeNameFa, numberStyle),
                                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                    color = if (isZero) {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    } else {
                                        MaterialTheme.colorScheme.onSurface
                                    },
                                    modifier = Modifier.weight(1f)
                                )

                                MathExpressionText(
                                    expression = if (isZero) "0 (بدون اثر در جمع)" else term.expandedValue,
                                    color = if (isZero) {
                                        MaterialTheme.colorScheme.onSurfaceVariant
                                    } else {
                                        MaterialTheme.colorScheme.primary
                                    },
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontFamily = if (isZero) MaterialTheme.typography.bodyMedium.fontFamily else MathFontFamily,
                                        fontWeight = if (isZero) FontWeight.Normal else FontWeight.Bold
                                    )
                                )
                            }
                        }
                    }
                }
            }

            item(key = "tip") {
                EducationalHintCard(
                    title = stringResource(R.string.expanded_tip_title),
                    text = stringResource(R.string.expanded_tip_body),
                    icon = Icons.Rounded.Lightbulb,
                    useSecondaryTone = true
                )
            }
        }
                    else -> SharedDynamicPracticeList(
                        moduleKey = ExpandedFormPracticeTemplates.MODULE_KEY,
                        templates = ExpandedFormPracticeTemplates.templates,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}
