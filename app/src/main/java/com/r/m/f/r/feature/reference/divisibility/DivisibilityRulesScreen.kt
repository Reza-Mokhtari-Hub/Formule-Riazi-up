package com.r.m.f.r.feature.reference.divisibility

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Percent
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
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
import com.r.m.f.r.core.components.DivisibilityRuleCard
import com.r.m.f.r.core.components.EducationalContentCard
import com.r.m.f.r.core.components.EducationalHintCard
import com.r.m.f.r.core.components.EducationalPageScaffold
import com.r.m.f.r.core.components.EducationalResultCard
import com.r.m.f.r.core.components.EducationalSectionHeader
import com.r.m.f.r.core.components.NumericInputField
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.feature.learning.components.SharedDynamicPracticeList
import com.r.m.f.r.feature.learning.components.StepExplanationBox

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DivisibilityRulesScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val rules = DivisibilityCatalog.allRules
    val numberStyle = LocalNumberStyle.current
    val tabs = listOf("قوانین و بررسی", "تمرین")
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var highlightedDivisor by rememberSaveable { mutableStateOf<Int?>(null) }
    var checkInput by rememberSaveable { mutableStateOf("252") }
    var checkDivisor by rememberSaveable { mutableIntStateOf(7) }

    EducationalPageScaffold(
        title = stringResource(R.string.divisibility_title),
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
                        modifier = Modifier.testTag("divisibility_tab_$index")
                    )
                }
            }

            Box(modifier = Modifier.fillMaxSize()) {
                when (selectedTab) {
                    0 -> BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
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
                                    badgeText = NumberFormatter.formatDigits("${rules.size} قانون", numberStyle)
                                )
                            }

                            item(key = "interactive_checker") {
                                DivisibilityInteractiveCheckerCard(
                                    input = checkInput,
                                    onInputChange = { checkInput = it },
                                    selectedDivisor = checkDivisor,
                                    onDivisorSelect = { checkDivisor = it }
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
                                                checkDivisor = rule.divisor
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
                                            DivisibilityEnhancedRuleItem(
                                                rule = rule,
                                                highlighted = highlightedDivisor == rule.divisor,
                                                modifier = Modifier.weight(1f)
                                            )
                                        }
                                        if (pair.size == 1) {
                                            Column(modifier = Modifier.weight(1f)) {}
                                        }
                                    }
                                }
                            } else {
                                items(rules, key = { it.divisor }) { rule ->
                                    DivisibilityEnhancedRuleItem(
                                        rule = rule,
                                        highlighted = highlightedDivisor == rule.divisor
                                    )
                                }
                            }

                            item(key = "combined_tip") {
                                EducationalHintCard(
                                    title = "قانون‌های ترکیبی مهم",
                                    text = "اگر دو عدد نسبت به هم اول باشند، بخش‌پذیری بر هر دو یعنی بخش‌پذیری بر حاصل‌ضربشان: 6 = 2×3، 12 = 3×4، 14 = 2×7، 15 = 3×5 و 18 = 2×9. (مثلاً برای 12 از 2 و 6 استفاده نکنید چون نسبت به هم اول نیستند!)",
                                    icon = Icons.Rounded.Lightbulb,
                                    useSecondaryTone = true,
                                    modifier = Modifier.padding(top = Spacing.xs)
                                )
                            }
                        }
                    }

                    1 -> SharedDynamicPracticeList(
                        moduleKey = DivisibilityPracticeTemplates.MODULE_KEY,
                        templates = DivisibilityPracticeTemplates.templates
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DivisibilityInteractiveCheckerCard(
    input: String,
    onInputChange: (String) -> Unit,
    selectedDivisor: Int,
    onDivisorSelect: (Int) -> Unit
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val parsed = NumberTheoryEngine.normalizeNumericInput(input).replace('−', '-').toLongOrNull()

    EducationalContentCard(modifier = Modifier.testTag("divisibility_checker_card")) {
        Text(
            text = "بررسی‌کننده گام‌به‌گام بخش‌پذیری",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = semantic.primaryText
        )
        NumericInputField(
            value = input,
            onValueChange = onInputChange,
            label = "یک عدد صحیح وارد کنید (مثلاً 252 یا 1331)",
            keyboardType = KeyboardType.Number,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("divisibility_checker_input")
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            DivisibilityRulesEngine.supportedDivisors.forEach { d ->
                FilterChip(
                    selected = selectedDivisor == d,
                    onClick = { onDivisorSelect(d) },
                    label = { Text(NumberFormatter.formatInt(d, numberStyle)) },
                    modifier = Modifier.heightIn(min = Spacing.minTouchTarget)
                )
            }
        }
        if (parsed != null) {
            val res = DivisibilityRulesEngine.check(parsed, selectedDivisor)
            EducationalResultCard(
                label = if (res.isDivisible) "نتیجه: بخش‌پذیر است ✓" else "نتیجه: بخش‌پذیر نیست ✗",
                result = NumberFormatter.formatDigits(
                    if (res.isDivisible) "$parsed ÷ $selectedDivisor = ${kotlin.math.abs(parsed) / selectedDivisor}"
                    else "$parsed ÷ $selectedDivisor (باقی‌مانده ${kotlin.math.abs(parsed) % selectedDivisor})",
                    numberStyle
                ),
                subtitle = res.summaryFa
            )
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.small,
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
            ) {
                Box(modifier = Modifier.padding(Spacing.sm)) {
                    StepExplanationBox(steps = res.steps)
                }
            }
        } else {
            Text(
                text = "لطفاً یک عدد صحیح معتبر وارد کنید.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

@Composable
private fun DivisibilityEnhancedRuleItem(
    rule: DivisibilityRuleSpec,
    highlighted: Boolean,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        DivisibilityRuleCard(
            divisor = rule.divisor,
            heading = stringResource(R.string.divisibility_rule_heading, rule.divisor.toString()),
            explanation = rule.explanation,
            keyCriterion = rule.keyCriterion,
            swatch = rule.swatch,
            highlighted = highlighted,
            modifier = Modifier.testTag("divisibility_card_${rule.divisor}")
        )
        if (rule.isChallenge || rule.commonMistake.isNotBlank() || rule.combinedParts.isNotEmpty()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (rule.isChallenge) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.tertiaryContainer
                    ) {
                        Text(
                            text = "چالشی",
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
                if (rule.combinedParts.isNotEmpty()) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ) {
                        Text(
                            text = NumberFormatter.formatDigits(
                                "ترکیبی: ${rule.combinedParts.joinToString(" × ")}",
                                numberStyle
                            ),
                            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
            }
            if (rule.commonMistake.isNotBlank()) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.small,
                    color = MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.45f)
                ) {
                    Text(
                        text = NumberFormatter.formatDigits("اشتباه رایج: ${rule.commonMistake}", numberStyle),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(horizontal = Spacing.sm, vertical = 5.dp)
                    )
                }
            }
        }
    }
}
