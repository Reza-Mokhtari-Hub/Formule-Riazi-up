package com.r.m.f.r.feature.reference.gcdlcm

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
import androidx.compose.material.icons.rounded.JoinInner
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import com.r.m.f.r.core.components.MathFormulaContainer
import com.r.m.f.r.core.components.NumericInputField
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.Batch3MathEngine
import com.r.m.f.r.core.math.GcdLcmResult
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.core.theme.MathFontFamily
import com.r.m.f.r.feature.learning.components.SharedDynamicPracticeList
import com.r.m.f.r.feature.reference.ShowStepsToggleChip

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GcdLcmScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current

    var firstInput by rememberSaveable { mutableStateOf("24") }
    var secondInput by rememberSaveable { mutableStateOf("18") }
    var submittedFirst by rememberSaveable { mutableStateOf("24") }
    var submittedSecond by rememberSaveable { mutableStateOf("18") }

    val result = Batch3MathEngine.calculateGcdLcm(submittedFirst, submittedSecond)
    val errorText = (result as? GcdLcmResult.Error)?.messageFa
    val success = result as? GcdLcmResult.Success

    val quickPairs = listOf("24" to "18", "8" to "15", "12" to "36", "0" to "14")
    val tabs = listOf("محاسبه‌گر", "تمرین")
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var showSteps by rememberSaveable { mutableStateOf(true) }

    EducationalPageScaffold(
        title = stringResource(R.string.gcd_lcm_title),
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
                        modifier = Modifier.testTag("gcd_lcm_tab_$index")
                    )
                }
            }
            Box(modifier = Modifier.fillMaxSize()) {
                when (selectedTab) {
                    0 -> LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("gcd_lcm_list"),
                        contentPadding = PaddingValues(Spacing.md),
                        verticalArrangement = Arrangement.spacedBy(Spacing.md)
                    ) {
            item(key = "header") {
                EducationalSectionHeader(
                    title = stringResource(R.string.gcd_lcm_title),
                    subtitle = stringResource(R.string.gcd_lcm_subtitle),
                    icon = Icons.Rounded.JoinInner
                )
            }

            item(key = "inputs") {
                EducationalContentCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                    ) {
                        NumericInputField(
                            value = firstInput,
                            onValueChange = { firstInput = it },
                            label = stringResource(R.string.gcd_lcm_first_label),
                            keyboardType = KeyboardType.Number,
                            isError = errorText != null,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("gcd_first_input")
                        )
                        NumericInputField(
                            value = secondInput,
                            onValueChange = { secondInput = it },
                            label = stringResource(R.string.gcd_lcm_second_label),
                            keyboardType = KeyboardType.Number,
                            isError = errorText != null,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("gcd_second_input")
                        )
                    }

                    errorText?.let { err ->
                        Text(
                            text = err,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.testTag("gcd_error_text")
                        )
                    }

                    Button(
                        onClick = {
                            submittedFirst = firstInput
                            submittedSecond = secondInput
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = Spacing.minTouchTarget)
                            .testTag("gcd_calculate_button")
                    ) {
                        Text(
                            text = stringResource(R.string.gcd_lcm_calculate_button),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        quickPairs.forEach { (a, b) ->
                            FilterChip(
                                selected = submittedFirst == a && submittedSecond == b,
                                onClick = {
                                    firstInput = a
                                    secondInput = b
                                    submittedFirst = a
                                    submittedSecond = b
                                },
                                label = {
                                    MathExpressionText(
                                        expression = "$a, $b",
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
                                    .testTag("gcd_sample_${a}_$b")
                            )
                        }
                    }
                }
            }

            success?.let { res ->
                item(key = "results") {
                    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                        EducationalResultCard(
                            label = stringResource(R.string.gcd_label),
                            result = res.gcd.toString(),
                            subtitle = "gcd(${res.firstInput}, ${res.secondInput}) = ${res.gcd}",
                            modifier = Modifier.testTag("gcd_result_card")
                        )
                        EducationalResultCard(
                            label = stringResource(R.string.lcm_label),
                            result = res.lcm.toString(),
                            subtitle = "lcm(${res.firstInput}, ${res.secondInput}) = ${res.lcm}",
                            modifier = Modifier.testTag("lcm_result_card")
                        )

                        if (res.areCoprime) {
                            EducationalHintCard(
                                text = "این دو عدد نسبت به هم اول هستند؛ زیرا تنها مقسوم‌علیه مشترک مثبت آن‌ها 1 است.",
                                useSecondaryTone = true
                            )
                        }
                        if (res.hasZeroInput) {
                            EducationalHintCard(
                                text = "طبق تعریف ریاضی، ک.م.م هر عدد با صفر برابر 0 است و ب.م.م یک عدد با صفر برابر قدر مطلق آن عدد است (و gcd(0, 0) = 0)."
                            )
                        }
                        if (res.hasNegativeInput) {
                            EducationalHintCard(
                                text = "برای اعداد منفی، ب.م.م و ک.م.م بر اساس قدر مطلق اعداد و به‌صورت غیرمنفی محاسبه می‌شوند."
                            )
                        }
                    }
                }

                if (res.steps.isNotEmpty()) {
                    item(key = "steps_header") {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = stringResource(R.string.gcd_lcm_steps_title),
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            ShowStepsToggleChip(
                                showSteps = showSteps,
                                onToggle = { showSteps = !showSteps },
                                testTag = "gcd_show_steps_toggle"
                            )
                        }
                    }

                    if (showSteps) {
                        itemsIndexed(res.steps) { index, step ->
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Column(
                                    modifier = Modifier.padding(Spacing.sm),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = semantic.infoContainer
                                        ) {
                                            Text(
                                                text = "مرحله ${NumberFormatter.formatInt(index + 1, numberStyle)}",
                                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                                color = semantic.onInfoContainer,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                        if (step.remainder.signum() == 0) {
                                            Text(
                                                text = "باقی‌مانده صفر شد ← ب.م.م = ${NumberFormatter.formatDigits(step.divisor.toString(), numberStyle)}",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = semantic.success
                                            )
                                        }
                                    }
                                    MathFormulaContainer(
                                        expression = "${step.dividend} = ${step.divisor} × ${step.quotient} + ${step.remainder}",
                                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                                        contentColor = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item(key = "tip") {
                EducationalHintCard(
                    title = stringResource(R.string.gcd_lcm_tip_title),
                    text = stringResource(R.string.gcd_lcm_tip_body),
                    icon = Icons.Rounded.Lightbulb,
                    useSecondaryTone = true
                )
            }
        }
                    else -> SharedDynamicPracticeList(
                        moduleKey = GcdLcmPracticeTemplates.MODULE_KEY,
                        templates = GcdLcmPracticeTemplates.templates,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}
