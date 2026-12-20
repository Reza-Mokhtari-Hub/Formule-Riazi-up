package com.r.m.f.r.feature.reference.divisibility

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Percent
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.r.m.f.r.R
import com.r.m.f.r.core.components.DivisibilityRuleCard
import com.r.m.f.r.core.components.EducationalHintCard
import com.r.m.f.r.core.components.EducationalPageScaffold
import com.r.m.f.r.core.components.EducationalSectionHeader
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DivisibilityRulesScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val rules = DivisibilityCatalog.rules
    val numberStyle = LocalNumberStyle.current
    var highlightedDivisor by rememberSaveable { mutableStateOf<Int?>(null) }

    EducationalPageScaffold(
        title = stringResource(R.string.divisibility_title),
        onBackClick = onBackClick,
        modifier = modifier
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useTwoColumns = maxWidth >= 680.dp
            val rows = if (useTwoColumns) rules.chunked(2) else emptyList()

            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("divisibility_list"),
                contentPadding = PaddingValues(Spacing.md),
                verticalArrangement = Arrangement.spacedBy(Spacing.sm)
            ) {
                item(key = "header") {
                    EducationalSectionHeader(
                        title = stringResource(R.string.divisibility_title),
                        subtitle = stringResource(R.string.divisibility_subtitle),
                        icon = Icons.Rounded.Percent,
                        badgeText = "8 قانون"
                    )
                }

                item(key = "quick_index") {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        FilterChip(
                            selected = highlightedDivisor == null,
                            onClick = { highlightedDivisor = null },
                            label = { Text(stringResource(R.string.divisibility_all_rules)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier
                                .heightIn(min = Spacing.minTouchTarget)
                                .testTag("divisibility_chip_all")
                        )
                        rules.forEach { rule ->
                            val isSelected = highlightedDivisor == rule.divisor
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    highlightedDivisor = if (isSelected) null else rule.divisor
                                },
                                label = {
                                    Text(NumberFormatter.formatInt(rule.divisor, numberStyle))
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                ),
                                modifier = Modifier
                                    .heightIn(min = Spacing.minTouchTarget)
                                    .testTag("divisibility_chip_${rule.divisor}")
                            )
                        }
                    }
                }

                if (useTwoColumns) {
                    items(rows, key = { row -> row.joinToString("_") { it.divisor.toString() } }) { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                        ) {
                            pair.forEach { rule ->
                                DivisibilityRuleCard(
                                    divisor = rule.divisor,
                                    heading = stringResource(R.string.divisibility_rule_heading, rule.divisor.toString()),
                                    explanation = rule.explanation,
                                    keyCriterion = rule.keyCriterion,
                                    swatch = rule.swatch,
                                    highlighted = highlightedDivisor == rule.divisor,
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("divisibility_card_${rule.divisor}")
                                )
                            }
                            if (pair.size == 1) {
                                Column(modifier = Modifier.weight(1f)) {}
                            }
                        }
                    }
                } else {
                    items(rules, key = { it.divisor }) { rule ->
                        DivisibilityRuleCard(
                            divisor = rule.divisor,
                            heading = stringResource(R.string.divisibility_rule_heading, rule.divisor.toString()),
                            explanation = rule.explanation,
                            keyCriterion = rule.keyCriterion,
                            swatch = rule.swatch,
                            highlighted = highlightedDivisor == rule.divisor,
                            modifier = Modifier.testTag("divisibility_card_${rule.divisor}")
                        )
                    }
                }

                item(key = "combined_tip") {
                    EducationalHintCard(
                        title = stringResource(R.string.divisibility_tip_title),
                        text = stringResource(R.string.divisibility_tip_body),
                        icon = Icons.Rounded.Lightbulb,
                        useSecondaryTone = true,
                        modifier = Modifier.padding(top = Spacing.xs)
                    )
                }
            }
        }
    }
}
