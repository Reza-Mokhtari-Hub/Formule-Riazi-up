package com.r.m.f.r.feature.reference.divisors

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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Column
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
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.MathFontFamily
import com.r.m.f.r.feature.learning.components.SharedDynamicPracticeList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DivisorsScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val scope = rememberCoroutineScope()

    var inputText by rememberSaveable { mutableStateOf("12") }
    var targetNumber by remember { mutableStateOf<Long?>(null) }
    var divisors by remember { mutableStateOf<List<Long>>(emptyList()) }
    var factorPairs by remember { mutableStateOf<List<FactorPair>>(emptyList()) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by rememberSaveable { mutableStateOf<String?>(null) }
    var job by remember { mutableStateOf<Job?>(null) }

    fun calculate(raw: String) {
        job?.cancel()
        val parsed = NumberTheoryEngine.parsePositiveInteger(raw)
        if (parsed == null) {
            isLoading = false
            val norm = NumberTheoryEngine.normalizeNumericInput(raw)
            errorMessage = when {
                norm.isEmpty() -> "لطفاً یک عدد طبیعی وارد کنید."
                else -> "یک عدد صحیح مثبت بین 1 تا ${NumberFormatter.formatDigits(NumberTheoryEngine.MAX_DIVISOR_INPUT.toString(), numberStyle)} وارد کنید."
            }
            return
        }

        errorMessage = null
        isLoading = true
        job = scope.launch {
            val (divs, pairs) = withContext(Dispatchers.Default) {
                val d = NumberTheoryEngine.findDivisors(parsed) { isActive }
                val p = NumberTheoryEngine.findFactorPairs(parsed) { isActive }
                d to p
            }
            if (isActive) {
                targetNumber = parsed
                divisors = divs
                factorPairs = pairs
                isLoading = false
            }
        }
    }

    LaunchedEffect(Unit) {
        calculate(inputText)
    }

    DisposableEffect(Unit) {
        onDispose { job?.cancel() }
    }

    val quickSamples = listOf("12", "24", "36", "17", "100")
    val tabs = listOf("شمارنده‌ها", "تمرین")
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }

    EducationalPageScaffold(
        title = stringResource(R.string.divisors_title),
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
                        modifier = Modifier.testTag("divisors_tab_$index")
                    )
                }
            }
            Box(modifier = Modifier.fillMaxSize()) {
                when (selectedTab) {
                    0 -> LazyVerticalGrid(
                        columns = GridCells.Adaptive(minSize = 72.dp),
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("divisors_list"),
                        contentPadding = PaddingValues(Spacing.md),
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(Spacing.xs)
                    ) {
            item(key = "header", span = { GridItemSpan(maxLineSpan) }) {
                EducationalSectionHeader(
                    title = stringResource(R.string.divisors_title),
                    subtitle = stringResource(R.string.divisors_subtitle),
                    icon = Icons.Rounded.AccountTree
                )
            }

            item(key = "input_card", span = { GridItemSpan(maxLineSpan) }) {
                EducationalContentCard(modifier = Modifier.padding(top = Spacing.xs)) {
                    NumericInputField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        label = NumberFormatter.formatDigits(stringResource(R.string.divisors_input_label), numberStyle),
                        keyboardType = KeyboardType.Number,
                        isError = errorMessage != null,
                        supportingText = errorMessage,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("divisors_input_field")
                    )

                    Button(
                        onClick = { calculate(inputText) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = Spacing.minTouchTarget)
                            .testTag("divisors_find_button")
                    ) {
                        Text(
                            text = stringResource(R.string.divisors_find_button),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        quickSamples.forEach { sample ->
                            FilterChip(
                                selected = targetNumber?.toString() == sample,
                                onClick = {
                                    inputText = sample
                                    calculate(sample)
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
                                    .testTag("divisors_sample_$sample")
                            )
                        }
                    }

                    if (isLoading) {
                        LinearProgressIndicator(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("divisors_progress")
                        )
                    }
                }
            }

            targetNumber?.let { n ->
                item(key = "divisors_summary", span = { GridItemSpan(maxLineSpan) }) {
                    EducationalContentCard(modifier = Modifier.padding(top = Spacing.xs)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = stringResource(R.string.divisors_list_title),
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f)
                            )
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(
                                    text = "${NumberFormatter.formatInt(divisors.size, numberStyle)} شمارنده",
                                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }

                        if (divisors.size <= 24) {
                            MathFormulaContainer(
                                expression = divisors.joinToString(", ")
                            )
                        }

                        val classificationNote = when {
                            n == 1L -> "عدد 1 فقط یک شمارنده دارد (نه اول است و نه مرکب)."
                            divisors.size == 2 -> "چون عدد ${NumberFormatter.formatDigits(n.toString(), numberStyle)} دقیقاً 2 شمارنده دارد، یک عدد اول است."
                            else -> "چون عدد ${NumberFormatter.formatDigits(n.toString(), numberStyle)} بیش از 2 شمارنده دارد، یک عدد مرکب است."
                        }
                        Text(
                            text = NumberFormatter.formatDigits(classificationNote, numberStyle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Lazily rendered grid keeps even highly composite numbers (e.g., 1,344 divisors) fast
                items(divisors, key = { "d_$it" }) { d ->
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp)
                        ) {
                            MathExpressionText(
                                expression = d.toString(),
                                color = MaterialTheme.colorScheme.onSurface,
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontFamily = MathFontFamily,
                                    fontWeight = FontWeight.SemiBold
                                )
                            )
                        }
                    }
                }

                item(key = "pairs_header", span = { GridItemSpan(maxLineSpan) }) {
                    Text(
                        text = stringResource(R.string.divisors_pairs_title),
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(top = Spacing.sm)
                    )
                }

                items(
                    items = factorPairs,
                    key = { "p_${it.first}x${it.second}" },
                    span = { GridItemSpan(maxLineSpan) }
                ) { pair ->
                    MathFormulaContainer(
                        expression = "${pair.first} × ${pair.second} = $n",
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.onSurface,
                        borderColor = MaterialTheme.colorScheme.outlineVariant
                    )
                }
            }

            item(key = "tip", span = { GridItemSpan(maxLineSpan) }) {
                EducationalHintCard(
                    title = stringResource(R.string.divisors_tip_title),
                    text = stringResource(R.string.divisors_tip_body),
                    icon = Icons.Rounded.Lightbulb,
                    useSecondaryTone = true,
                    modifier = Modifier.padding(top = Spacing.xs)
                )
            }
        }
                    else -> SharedDynamicPracticeList(
                        moduleKey = DivisorsPracticeTemplates.MODULE_KEY,
                        templates = DivisorsPracticeTemplates.templates,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}
