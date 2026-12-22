package com.r.m.f.r.feature.reference.comparison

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.CompareArrows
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
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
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
import com.r.m.f.r.core.math.ComparisonRelation
import com.r.m.f.r.core.math.NumberComparisonResult
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.core.theme.MathFontFamily
import com.r.m.f.r.feature.learning.components.SharedDynamicPracticeList
import com.r.m.f.r.feature.reference.ReferenceStepsSummaryCard
import com.r.m.f.r.feature.reference.ShowStepsToggleChip

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun NumberComparisonScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current

    var firstInput by rememberSaveable { mutableStateOf("12.5") }
    var secondInput by rememberSaveable { mutableStateOf("12.05") }
    var submittedFirst by rememberSaveable { mutableStateOf("12.5") }
    var submittedSecond by rememberSaveable { mutableStateOf("12.05") }

    val result = Batch4MathEngine.compareNumbers(submittedFirst, submittedSecond)
    val errorText = (result as? NumberComparisonResult.Error)?.messageFa
    val success = result as? NumberComparisonResult.Success

    val quickSamples = listOf(
        "-2" to "-7",
        "2.5" to "2.50",
        "0.09" to "0.1",
        "12" to "5"
    )
    val tabs = listOf("محاسبه‌گر", "تمرین")
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var showSteps by rememberSaveable { mutableStateOf(true) }

    EducationalPageScaffold(
        title = stringResource(R.string.compare_title),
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
                        modifier = Modifier.testTag("compare_tab_$index")
                    )
                }
            }
            Box(modifier = Modifier.fillMaxSize()) {
                when (selectedTab) {
                    0 -> LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("compare_list"),
                        contentPadding = PaddingValues(Spacing.md),
                        verticalArrangement = Arrangement.spacedBy(Spacing.md)
                    ) {
            item(key = "header") {
                EducationalSectionHeader(
                    title = stringResource(R.string.compare_title),
                    subtitle = stringResource(R.string.compare_subtitle),
                    icon = Icons.AutoMirrored.Rounded.CompareArrows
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
                            label = stringResource(R.string.compare_first_label),
                            keyboardType = KeyboardType.Decimal,
                            isError = errorText != null,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("compare_first_input")
                        )
                        NumericInputField(
                            value = secondInput,
                            onValueChange = { secondInput = it },
                            label = stringResource(R.string.compare_second_label),
                            keyboardType = KeyboardType.Decimal,
                            isError = errorText != null,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("compare_second_input")
                        )
                    }

                    errorText?.let { err ->
                        Text(
                            text = err,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.testTag("compare_error_text")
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
                            .testTag("compare_calculate_button")
                    ) {
                        Text(
                            text = stringResource(R.string.compare_button),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        quickSamples.forEach { (a, b) ->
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
                                        expression = "$a , $b",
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
                                    .testTag("compare_sample_${a}_$b")
                            )
                        }
                    }
                }
            }

            success?.let { res ->
                item(key = "result") {
                    val badgeContainer = when (res.relation) {
                        ComparisonRelation.GREATER -> semantic.successContainer
                        ComparisonRelation.LESS -> semantic.infoContainer
                        ComparisonRelation.EQUAL -> MaterialTheme.colorScheme.secondaryContainer
                    }
                    val badgeContent = when (res.relation) {
                        ComparisonRelation.GREATER -> semantic.onSuccessContainer
                        ComparisonRelation.LESS -> semantic.onInfoContainer
                        ComparisonRelation.EQUAL -> MaterialTheme.colorScheme.onSecondaryContainer
                    }

                    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                        EducationalContentCard(
                            modifier = Modifier.testTag("compare_result_card"),
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)
                        ) {
                            Text(
                                text = "عبارت مقایسه (چپ به راست)",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.SemiBold),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = TextAlign.Center
                            )

                            // Strictly isolated LTR block so "5 > 3" and "-2 > -7" never flip in RTL
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = MaterialTheme.shapes.medium,
                                    color = MaterialTheme.colorScheme.surface,
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = Spacing.sm, vertical = Spacing.md),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceEvenly
                                    ) {
                                        Text(
                                            text = NumberFormatter.formatDigits(res.firstDisplay, numberStyle),
                                            style = MaterialTheme.typography.headlineSmall.copy(
                                                fontFamily = MathFontFamily,
                                                fontWeight = FontWeight.Bold
                                            ),
                                            color = MaterialTheme.colorScheme.onSurface,
                                            textAlign = TextAlign.Center,
                                            modifier = Modifier.weight(1f)
                                        )

                                        Surface(
                                            shape = RoundedCornerShape(14.dp),
                                            color = badgeContainer,
                                            border = BorderStroke(1.dp, badgeContent.copy(alpha = 0.25f))
                                        ) {
                                            Text(
                                                text = res.relation.symbol,
                                                style = MaterialTheme.typography.headlineLarge.copy(
                                                    fontFamily = MathFontFamily,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    fontSize = 34.sp
                                                ),
                                                color = badgeContent,
                                                modifier = Modifier
                                                    .padding(horizontal = 18.dp, vertical = 6.dp)
                                                    .testTag("compare_symbol")
                                            )
                                        }

                                        Text(
                                            text = NumberFormatter.formatDigits(res.secondDisplay, numberStyle),
                                            style = MaterialTheme.typography.headlineSmall.copy(
                                                fontFamily = MathFontFamily,
                                                fontWeight = FontWeight.Bold
                                            ),
                                            color = MaterialTheme.colorScheme.onSurface,
                                            textAlign = TextAlign.Center,
                                            modifier = Modifier.weight(1f)
                                        )
                                    }
                                }
                            }

                            Text(
                                text = "عدد اول (${NumberFormatter.formatDigits(res.firstDisplay, numberStyle)}) ${res.relation.labelFa} عدد دوم (${NumberFormatter.formatDigits(res.secondDisplay, numberStyle)}).",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        EducationalResultCard(
                            label = "اختلاف دو عدد",
                            result = res.absoluteDifference,
                            subtitle = "|${res.firstDisplay} - (${res.secondDisplay})| = ${res.absoluteDifference}",
                            modifier = Modifier.testTag("compare_diff_card")
                        )

                        ShowStepsToggleChip(
                            showSteps = showSteps,
                            onToggle = { showSteps = !showSteps },
                            testTag = "compare_show_steps_toggle"
                        )
                        val cmpSteps = buildList {
                            add("دو عدد ${res.firstDisplay} و ${res.secondDisplay} را از نظر علامت بررسی می‌کنیم.")
                            if (res.firstValue.signum() != res.secondValue.signum()) {
                                add("عدد مثبت همیشه از صفر و عدد منفی بزرگ‌تر است و صفر از عدد منفی بزرگ‌تر است.")
                            } else if (res.firstValue.signum() < 0) {
                                add("برای دو عدد منفی، عددی که به صفر نزدیک‌تر است (قدر مطلق کوچک‌تر) بزرگ‌تر است.")
                            } else {
                                add("بخش صحیح و سپس ارقام اعشاری (دهم، صدم، ...) را از چپ به راست مقایسه می‌کنیم.")
                            }
                            add("نتیجه: ${res.firstDisplay} ${res.relation.symbol} ${res.secondDisplay} و اختلاف مطلق برابر ${res.absoluteDifference}.")
                        }
                        ReferenceStepsSummaryCard(
                            visible = showSteps,
                            title = "گام‌های مقایسه دو عدد",
                            steps = cmpSteps
                        )
                    }
                }
            }

            item(key = "tip") {
                EducationalHintCard(
                    title = stringResource(R.string.compare_tip_title),
                    text = stringResource(R.string.compare_tip_body),
                    icon = Icons.Rounded.Lightbulb,
                    useSecondaryTone = true
                )
            }
        }
                    else -> SharedDynamicPracticeList(
                        moduleKey = NumberComparisonPracticeTemplates.MODULE_KEY,
                        templates = NumberComparisonPracticeTemplates.templates,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}
