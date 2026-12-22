package com.r.m.f.r.feature.reference.composite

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
import androidx.compose.material.icons.rounded.GridView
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
import com.r.m.f.r.core.components.MathFormulaContainer
import com.r.m.f.r.core.components.NumericInputField
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.FactorPair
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
fun CompositeNumbersScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val scope = rememberCoroutineScope()

    var startInput by rememberSaveable { mutableStateOf("1") }
    var endInput by rememberSaveable { mutableStateOf("40") }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by rememberSaveable { mutableStateOf<String?>(null) }
    var wasReversed by rememberSaveable { mutableStateOf(false) }
    var results by remember { mutableStateOf<List<Long>>(emptyList()) }
    var hasSearched by remember { mutableStateOf(false) }
    var selectedNumber by remember { mutableStateOf<Long?>(null) }
    var selectedFactorPair by remember { mutableStateOf<FactorPair?>(null) }
    var searchJob by remember { mutableStateOf<Job?>(null) }

    fun executeSearch(rawStart: String, rawEnd: String) {
        searchJob?.cancel()
        selectedNumber = null
        selectedFactorPair = null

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
                        NumberTheoryEngine.findCompositeNumbersInRange(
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

    val tabs = listOf("اعداد مرکب", "تمرین")
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }

    EducationalPageScaffold(
        title = stringResource(R.string.composite_title),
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
                        modifier = Modifier.testTag("composite_tab_$index")
                    )
                }
            }
            Box(modifier = Modifier.fillMaxSize()) {
                when (selectedTab) {
                    0 -> LazyVerticalGrid(
                        columns = GridCells.Adaptive(minSize = 68.dp),
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("composite_grid"),
                        contentPadding = PaddingValues(Spacing.md),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(Spacing.xs)
                    ) {
            item(key = "header", span = { GridItemSpan(maxLineSpan) }) {
                EducationalSectionHeader(
                    title = stringResource(R.string.composite_title),
                    subtitle = stringResource(R.string.composite_subtitle),
                    icon = Icons.Rounded.GridView
                )
            }

            item(key = "inputs", span = { GridItemSpan(maxLineSpan) }) {
                EducationalContentCard(modifier = Modifier.padding(top = Spacing.xs)) {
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
                                .testTag("composite_start_input")
                        )
                        NumericInputField(
                            value = endInput,
                            onValueChange = { endInput = it },
                            label = stringResource(R.string.range_end_label),
                            keyboardType = KeyboardType.Number,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("composite_end_input")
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
                            modifier = Modifier.testTag("composite_error_text")
                        )
                    }

                    Button(
                        onClick = { executeSearch(startInput, endInput) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = Spacing.minTouchTarget)
                            .testTag("composite_find_button")
                    ) {
                        Text(
                            text = stringResource(R.string.composite_find_button),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }

                    if (isLoading) {
                        LinearProgressIndicator(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("composite_progress")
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
                            text = stringResource(R.string.composite_tap_hint),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f)
                        )
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = "${NumberFormatter.formatInt(results.size, numberStyle)} عدد",
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                selectedNumber?.let { chosen ->
                    selectedFactorPair?.let { pair ->
                        item(key = "factor_proof", span = { GridItemSpan(maxLineSpan) }) {
                            EducationalContentCard(
                                containerColor = semantic.infoContainer,
                                borderColor = semantic.info.copy(alpha = 0.4f),
                                modifier = Modifier.testTag("composite_proof_card")
                            ) {
                                Text(
                                    text = "چرا ${NumberFormatter.formatDigits(chosen.toString(), numberStyle)} عدد مرکب است؟",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                                    color = semantic.onInfoContainer
                                )
                                MathFormulaContainer(
                                    expression = "$chosen = ${pair.first} × ${pair.second}",
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    contentColor = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "چون غیر از 1 و خودش، بر ${NumberFormatter.formatDigits(pair.first.toString(), numberStyle)} و ${NumberFormatter.formatDigits(pair.second.toString(), numberStyle)} نیز بخش‌پذیر است.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = semantic.onInfoContainer
                                )
                            }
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
                                    text = stringResource(R.string.composite_empty_message),
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                } else {
                    items(results, key = { it }) { number ->
                        val isSelected = selectedNumber == number
                        val bgColor by animateColorAsState(
                            targetValue = if (isSelected) {
                                MaterialTheme.colorScheme.primary
                            } else {
                                MaterialTheme.colorScheme.surface
                            },
                            label = "composite_chip_bg"
                        )
                        val fgColor = if (isSelected) {
                            MaterialTheme.colorScheme.onPrimary
                        } else {
                            MaterialTheme.colorScheme.onSurface
                        }
                        Surface(
                            onClick = {
                                selectedNumber = number
                                selectedFactorPair = NumberTheoryEngine.findFirstNontrivialFactorPair(number)
                            },
                            shape = RoundedCornerShape(12.dp),
                            color = bgColor,
                            border = BorderStroke(
                                width = if (isSelected) 2.dp else 1.dp,
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.outlineVariant
                                }
                            ),
                            modifier = Modifier
                                .heightIn(min = Spacing.minTouchTarget)
                                .testTag("composite_item_$number")
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 10.dp)
                            ) {
                                MathExpressionText(
                                    expression = number.toString(),
                                    color = fgColor,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontFamily = MathFontFamily,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold
                                    )
                                )
                            }
                        }
                    }
                }
            }

            item(key = "info_card", span = { GridItemSpan(maxLineSpan) }) {
                EducationalHintCard(
                    title = stringResource(R.string.composite_tip_title),
                    text = stringResource(R.string.composite_tip_body),
                    icon = Icons.Rounded.Lightbulb,
                    useSecondaryTone = true,
                    modifier = Modifier.padding(top = Spacing.xs)
                )
            }
        }
                    else -> SharedDynamicPracticeList(
                        moduleKey = CompositeNumbersPracticeTemplates.MODULE_KEY,
                        templates = CompositeNumbersPracticeTemplates.templates,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}
