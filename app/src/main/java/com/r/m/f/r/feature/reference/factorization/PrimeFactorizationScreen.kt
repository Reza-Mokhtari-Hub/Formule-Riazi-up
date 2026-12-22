package com.r.m.f.r.feature.reference.factorization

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
import androidx.compose.material.icons.rounded.AccountTree
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Box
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
import com.r.m.f.r.core.components.EducationalResultCard
import com.r.m.f.r.core.components.EducationalSectionHeader
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.components.MathFormulaContainer
import com.r.m.f.r.core.components.NumericInputField
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.math.PrimeFactorizationResult
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.core.theme.MathFontFamily
import com.r.m.f.r.feature.learning.components.SharedDynamicPracticeList
import com.r.m.f.r.feature.reference.ShowStepsToggleChip
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.math.BigInteger

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PrimeFactorizationScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val scope = rememberCoroutineScope()

    var inputText by rememberSaveable { mutableStateOf("72") }
    var activeJob by remember { mutableStateOf<Job?>(null) }
    var isCalculating by remember { mutableStateOf(false) }
    var errorMessage by rememberSaveable { mutableStateOf<String?>(null) }
    var factorizationResult by remember { mutableStateOf<PrimeFactorizationResult?>(null) }

    fun factorize(raw: String) {
        activeJob?.cancel()
        val norm = NumberTheoryEngine.normalizeNumericInput(raw)
        if (norm.isEmpty()) {
            isCalculating = false
            errorMessage = "لطفاً یک عدد طبیعی بزرگ‌تر از 1 وارد کنید."
            factorizationResult = null
            return
        }
        val parsed = NumberTheoryEngine.parseSignedBigInteger(raw)
        if (parsed == null) {
            isCalculating = false
            errorMessage = "لطفاً فقط یک عدد صحیح معتبر وارد کنید."
            factorizationResult = null
            return
        }
        if (parsed < BigInteger.valueOf(2L)) {
            isCalculating = false
            errorMessage = when {
                parsed == BigInteger.ONE -> "عدد 1 نه اول است و نه مرکب؛ بنابراین تجزیه به عوامل اول ندارد."
                parsed == BigInteger.ZERO -> "عدد 0 به عوامل اول تجزیه نمی‌شود."
                else -> "تجزیه به عوامل اول فقط برای اعداد طبیعی بزرگ‌تر یا مساوی 2 انجام می‌شود."
            }
            factorizationResult = null
            return
        }
        if (parsed > BigInteger.valueOf(NumberTheoryEngine.MAX_FACTORIZE_INPUT)) {
            isCalculating = false
            errorMessage = "برای حفظ سرعت و جلوگیری از کندی گوشی، حداکثر عدد مجاز 1000000000000 (10¹²) است."
            factorizationResult = null
            return
        }

        val target = parsed.toLong()
        errorMessage = null
        isCalculating = true
        activeJob = scope.launch {
            val computed = withContext(Dispatchers.Default) {
                NumberTheoryEngine.primeFactorize(target) { isActive }
            }
            if (isActive) {
                isCalculating = false
                if (computed != null) {
                    factorizationResult = computed
                } else {
                    errorMessage = "محاسبه لغو شد یا عدد خارج از محدودهٔ مجاز است."
                }
            }
        }
    }

    LaunchedEffect(Unit) {
        if (factorizationResult == null && errorMessage == null) {
            factorize(inputText)
        }
    }

    DisposableEffect(Unit) {
        onDispose { activeJob?.cancel() }
    }

    val quickSamples = listOf("12", "36", "72", "100", "97")
    val tabs = listOf("محاسبه‌گر", "تمرین")
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    var showSteps by rememberSaveable { mutableStateOf(true) }

    EducationalPageScaffold(
        title = stringResource(R.string.factor_title),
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
                        modifier = Modifier.testTag("factor_tab_$index")
                    )
                }
            }
            Box(modifier = Modifier.fillMaxSize()) {
                when (selectedTab) {
                    0 -> LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("factor_list"),
                        contentPadding = PaddingValues(Spacing.md),
                        verticalArrangement = Arrangement.spacedBy(Spacing.md)
                    ) {
            item(key = "header") {
                EducationalSectionHeader(
                    title = stringResource(R.string.factor_title),
                    subtitle = stringResource(R.string.factor_subtitle),
                    icon = Icons.Rounded.AccountTree
                )
            }

            item(key = "input") {
                EducationalContentCard {
                    NumericInputField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        label = stringResource(R.string.factor_input_label),
                        keyboardType = KeyboardType.Number,
                        isError = errorMessage != null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("factor_input")
                    )

                    errorMessage?.let { err ->
                        Text(
                            text = err,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.testTag("factor_error_text")
                        )
                    }

                    if (isCalculating) {
                        LinearProgressIndicator(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("factor_progress")
                        )
                    }

                    Button(
                        onClick = { factorize(inputText) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = Spacing.minTouchTarget)
                            .testTag("factor_calculate_button")
                    ) {
                        Text(
                            text = stringResource(R.string.factor_calculate_button),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        quickSamples.forEach { sample ->
                            FilterChip(
                                selected = factorizationResult?.original?.toString() == sample && errorMessage == null,
                                onClick = {
                                    inputText = sample
                                    factorize(sample)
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
                                    .testTag("factor_sample_$sample")
                            )
                        }
                    }
                }
            }

            factorizationResult?.let { res ->
                item(key = "results") {
                    Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                        EducationalResultCard(
                            label = stringResource(R.string.factor_flat_label),
                            result = res.flatExpression,
                            subtitle = "${res.original} = ${res.flatExpression}",
                            modifier = Modifier.testTag("factor_flat_card")
                        )
                        EducationalResultCard(
                            label = stringResource(R.string.factor_exp_label),
                            result = res.exponentialExpression,
                            subtitle = "${res.original} = ${res.exponentialExpression}",
                            modifier = Modifier.testTag("factor_exp_card")
                        )

                        if (res.isPrimeNumber) {
                            EducationalHintCard(
                                text = "عدد ${NumberFormatter.formatDigits(res.original.toString(), numberStyle)} یک عدد اول است؛ بنابراین تنها عامل اول آن خودش است.",
                                useSecondaryTone = true
                            )
                        }
                    }
                }

                item(key = "steps_header") {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = stringResource(R.string.factor_steps_title),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        ShowStepsToggleChip(
                            showSteps = showSteps,
                            onToggle = { showSteps = !showSteps },
                            testTag = "factor_show_steps_toggle"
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
                                    Text(
                                        text = "تقسیم بر عامل اول ${NumberFormatter.formatDigits(step.divisor.toString(), numberStyle)}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (step.quotient == 1L) semantic.success else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                MathFormulaContainer(
                                    expression = "${step.dividend} ÷ ${step.divisor} = ${step.quotient}",
                                    containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                                    contentColor = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }

            item(key = "tip") {
                EducationalHintCard(
                    title = stringResource(R.string.factor_tip_title),
                    text = stringResource(R.string.factor_tip_body),
                    icon = Icons.Rounded.Lightbulb,
                    useSecondaryTone = true
                )
            }
        }
                    else -> SharedDynamicPracticeList(
                        moduleKey = PrimeFactorizationPracticeTemplates.MODULE_KEY,
                        templates = PrimeFactorizationPracticeTemplates.templates,
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}
