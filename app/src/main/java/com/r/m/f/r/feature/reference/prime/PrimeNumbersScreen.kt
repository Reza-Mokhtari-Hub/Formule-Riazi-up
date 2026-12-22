package com.r.m.f.r.feature.reference.prime

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Diamond
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.SearchOff
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.r.m.f.r.R
import com.r.m.f.r.core.components.EducationalContentCard
import com.r.m.f.r.core.components.EducationalHintCard
import com.r.m.f.r.core.components.EducationalPageScaffold
import com.r.m.f.r.core.components.EducationalSectionHeader
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.components.NumericInputField
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.math.RangeValidationResult
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.core.theme.MathFontFamily
import com.r.m.f.r.feature.learning.components.SharedDynamicPracticeList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun PrimeNumbersScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val scope = rememberCoroutineScope()

    var startInput by rememberSaveable { mutableStateOf("1") }
    var endInput by rememberSaveable { mutableStateOf("100") }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by rememberSaveable { mutableStateOf<String?>(null) }
    var wasReversed by rememberSaveable { mutableStateOf(false) }
    var results by remember { mutableStateOf<List<Long>>(emptyList()) }
    var hasSearched by remember { mutableStateOf(false) }
    var selectedPrime by remember { mutableStateOf<Long?>(null) }
    var searchJob by remember { mutableStateOf<Job?>(null) }

    fun executeSearch(rawStart: String, rawEnd: String) {
        searchJob?.cancel()
        selectedPrime = null

        when (val validation = NumberTheoryEngine.validateRange(rawStart, rawEnd)) {
            is RangeValidationResult.Error -> {
                isLoading = false
                errorMessage = validation.messageFa
                wasReversed = false
            }

            is RangeValidationResult.Valid -> {
                errorMessage = null
                wasReversed = validation.wasReversed
                isLoading = true
                searchJob = scope.launch {
                    val computed = withContext(Dispatchers.Default) {
                        NumberTheoryEngine.findPrimesInRange(
                            start = validation.start,
                            end = validation.end,
                            isActiveCheck = { isActive }
                        )
                    }
                    if (isActive) {
                        results = computed
                        hasSearched = true
                        isLoading = false
                    }
                }
            }
        }
    }

    LaunchedEffect(Unit) {
        executeSearch(startInput, endInput)
    }

    DisposableEffect(Unit) {
        onDispose { searchJob?.cancel() }
    }

    val tabs = listOf("اعداد اول", "تمرین")
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }

    EducationalPageScaffold(
        title = stringResource(R.string.prime_title),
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
                        modifier = Modifier.testTag("prime_tab_$index")
                    )
                }
            }
            Box(modifier = Modifier.fillMaxSize()) {
                when (selectedTab) {
                    0 -> LazyVerticalGrid(
                        columns = GridCells.Adaptive(minSize = 68.dp),
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("prime_grid"),
                        contentPadding = PaddingValues(Spacing.md),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(Spacing.xs)
                    ) {
            item(key = "header", span = { GridItemSpan(maxLineSpan) }) {
                EducationalSectionHeader(
                    title = stringResource(R.string.prime_title),
                    subtitle = stringResource(R.string.prime_subtitle),
                    icon = Icons.Rounded.Diamond
                )
            }

            item(key = "golden_rules", span = { GridItemSpan(maxLineSpan) }) {
                EducationalHintCard(
                    title = stringResource(R.string.prime_tip_title),
                    text = stringResource(R.string.prime_tip_body),
                    icon = Icons.Rounded.Lightbulb,
                    modifier = Modifier.padding(top = Spacing.xs)
                )
            }

            item(key = "inputs", span = { GridItemSpan(maxLineSpan) }) {
                EducationalContentCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                    ) {
                        NumericInputField(
                            value = startInput,
                            onValueChange = { startInput = it },
                            label = stringResource(R.string.range_start_label),
                            keyboardType = KeyboardType.Number,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("prime_start_input")
                        )
                        NumericInputField(
                            value = endInput,
                            onValueChange = { endInput = it },
                            label = stringResource(R.string.range_end_label),
                            keyboardType = KeyboardType.Number,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("prime_end_input")
                        )
                    }

                    Text(
                        text = NumberFormatter.formatDigits(stringResource(R.string.range_max_note), numberStyle),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    errorMessage?.let { err ->
                        Text(
                            text = err,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.testTag("prime_error_text")
                        )
                    }

                    Button(
                        onClick = { executeSearch(startInput, endInput) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = Spacing.minTouchTarget)
                            .testTag("prime_find_button")
                    ) {
                        Text(
                            text = stringResource(R.string.prime_find_button),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }

                    if (isLoading) {
                        LinearProgressIndicator(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("prime_progress")
                        )
                    }

                    if (wasReversed && errorMessage == null) {
                        Text(
                            text = stringResource(R.string.range_reversed_notice),
                            style = MaterialTheme.typography.bodySmall,
                            color = semantic.info
                        )
                    }
                }
            }

            if (hasSearched && !isLoading) {
                item(key = "count_header", span = { GridItemSpan(maxLineSpan) }) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = Spacing.xs),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.prime_tap_hint),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f)
                        )
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = "${NumberFormatter.formatInt(results.size, numberStyle)} عدد اول",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                selectedPrime?.let { prime ->
                    item(key = "prime_explanation", span = { GridItemSpan(maxLineSpan) }) {
                        val explanation = if (prime == 2L) {
                            "عدد 2 تنها عدد اول زوج است؛ زیرا فقط بر 1 و 2 بخش‌پذیر است و تمام اعداد زوج بزرگ‌تر از 2 حداقل بر 2 نیز بخش‌پذیرند."
                        } else {
                            "عدد ${NumberFormatter.formatDigits(prime.toString(), numberStyle)} فرد است و دقیقاً دو شمارندهٔ مثبت دارد: 1 و خودش."
                        }
                        EducationalContentCard(
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.4f),
                            modifier = Modifier.testTag("prime_detail_card")
                        ) {
                            Text(
                                text = "توضیح عدد ${NumberFormatter.formatDigits(prime.toString(), numberStyle)}",
                                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            Text(
                                text = NumberFormatter.formatDigits(explanation, numberStyle),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }

                if (results.isEmpty()) {
                    item(key = "empty_state", span = { GridItemSpan(maxLineSpan) }) {
                        EducationalContentCard {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = Spacing.sm),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(Spacing.xs)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.SearchOff,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Text(
                                    text = stringResource(R.string.prime_empty_message),
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                } else {
                    items(results, key = { it }) { prime ->
                        val isSelected = selectedPrime == prime
                        val isEvenSpecial = prime == 2L
                        val bgColor by animateColorAsState(
                            targetValue = when {
                                isSelected -> MaterialTheme.colorScheme.primary
                                isEvenSpecial -> MaterialTheme.colorScheme.secondaryContainer
                                else -> MaterialTheme.colorScheme.surfaceContainerLow
                            },
                            label = "prime_chip_bg"
                        )
                        val fgColor = when {
                            isSelected -> MaterialTheme.colorScheme.onPrimary
                            isEvenSpecial -> MaterialTheme.colorScheme.onSecondaryContainer
                            else -> MaterialTheme.colorScheme.onSurface
                        }
                        Surface(
                            onClick = { selectedPrime = prime },
                            shape = RoundedCornerShape(12.dp),
                            color = bgColor,
                            border = BorderStroke(
                                width = if (isSelected || isEvenSpecial) 1.5.dp else 1.dp,
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.outlineVariant
                                }
                            ),
                            modifier = Modifier
                                .heightIn(min = Spacing.minTouchTarget)
                                .testTag("prime_item_$prime")
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 10.dp)
                            ) {
                                MathExpressionText(
                                    expression = prime.toString(),
                                    color = fgColor,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontFamily = MathFontFamily,
                                        fontWeight = if (isSelected || isEvenSpecial) FontWeight.Bold else FontWeight.SemiBold
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
                    else -> SharedDynamicPracticeList(
                        moduleKey = PrimeNumbersPracticeTemplates.MODULE_KEY,
                        templates = PrimeNumbersPracticeTemplates.templates,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}
