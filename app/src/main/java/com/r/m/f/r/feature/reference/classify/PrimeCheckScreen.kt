package com.r.m.f.r.feature.reference.classify

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Rule
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import com.r.m.f.r.core.math.Batch3MathEngine
import com.r.m.f.r.core.math.NumberKind
import com.r.m.f.r.core.math.PrimeClassificationResult
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import com.r.m.f.r.core.theme.MathFontFamily
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PrimeCheckScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val scope = rememberCoroutineScope()

    var inputText by rememberSaveable { mutableStateOf("17") }
    var classification by remember { mutableStateOf<PrimeClassificationResult?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    var job by remember { mutableStateOf<Job?>(null) }

    fun check(raw: String) {
        job?.cancel()
        isLoading = true
        job = scope.launch {
            val res = withContext(Dispatchers.Default) {
                Batch3MathEngine.classifyNumber(raw)
            }
            if (isActive) {
                classification = res
                isLoading = false
            }
        }
    }

    LaunchedEffect(Unit) {
        check(inputText)
    }

    DisposableEffect(Unit) {
        onDispose { job?.cancel() }
    }

    val errorText = (classification as? PrimeClassificationResult.Error)?.messageFa
    val success = classification as? PrimeClassificationResult.Success
    val samples = listOf("1", "2", "17", "24", "0", "-5")

    EducationalPageScaffold(
        title = stringResource(R.string.classify_title),
        onBackClick = onBackClick,
        modifier = modifier
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .testTag("classify_list"),
            contentPadding = PaddingValues(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.md)
        ) {
            item(key = "header") {
                EducationalSectionHeader(
                    title = stringResource(R.string.classify_title),
                    subtitle = stringResource(R.string.classify_subtitle),
                    icon = Icons.AutoMirrored.Rounded.Rule
                )
            }

            item(key = "input_card") {
                EducationalContentCard {
                    NumericInputField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        label = stringResource(R.string.classify_input_label),
                        keyboardType = KeyboardType.Number,
                        isError = errorText != null,
                        supportingText = errorText,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("classify_input_field")
                    )

                    Button(
                        onClick = { check(inputText) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = Spacing.minTouchTarget)
                            .testTag("classify_check_button")
                    ) {
                        Text(
                            text = stringResource(R.string.classify_check_button),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold)
                        )
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        samples.forEach { sample ->
                            FilterChip(
                                selected = success?.number?.toString() == sample,
                                onClick = {
                                    inputText = sample
                                    check(sample)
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
                                    .testTag("classify_sample_$sample")
                            )
                        }
                    }

                    if (isLoading) {
                        LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
                    }
                }
            }

            success?.let { res ->
                item(key = "classification_result") {
                    val (bg, fg, title, explanation, icon) = when (res.kind) {
                        NumberKind.PRIME -> ClassificationStyle(
                            bg = semantic.successContainer,
                            fg = semantic.onSuccessContainer,
                            title = "عدد اول است",
                            explanation = if (res.number == 2L) {
                                "عدد 2 تنها عدد اول زوج است و فقط بر 1 و 2 بخش‌پذیر است."
                            } else {
                                "عدد ${NumberFormatter.formatDigits(res.number.toString(), numberStyle)} دقیقاً دو شمارندهٔ مثبت دارد: 1 و خودش."
                            },
                            icon = Icons.Rounded.CheckCircle
                        )

                        NumberKind.COMPOSITE -> ClassificationStyle(
                            bg = MaterialTheme.colorScheme.primaryContainer,
                            fg = MaterialTheme.colorScheme.onPrimaryContainer,
                            title = "عدد مرکب است",
                            explanation = "عدد ${NumberFormatter.formatDigits(res.number.toString(), numberStyle)} بیش از دو شمارندهٔ مثبت دارد؛ بنابراین مرکب است.",
                            icon = Icons.Rounded.Info
                        )

                        NumberKind.NEITHER_ONE -> ClassificationStyle(
                            bg = MaterialTheme.colorScheme.secondaryContainer,
                            fg = MaterialTheme.colorScheme.onSecondaryContainer,
                            title = "نه اول است و نه مرکب",
                            explanation = "عدد 1 فقط یک شمارنده دارد (خودش)؛ بنابراین نه عدد اول محسوب می‌شود و نه عدد مرکب.",
                            icon = Icons.Rounded.Info
                        )

                        NumberKind.NEITHER_ZERO -> ClassificationStyle(
                            bg = MaterialTheme.colorScheme.secondaryContainer,
                            fg = MaterialTheme.colorScheme.onSecondaryContainer,
                            title = "نه اول است و نه مرکب",
                            explanation = "مفاهیم اول و مرکب برای اعداد طبیعی بزرگ‌تر از 1 تعریف می‌شوند؛ بنابراین صفر نه اول است و نه مرکب.",
                            icon = Icons.Rounded.Info
                        )

                        NumberKind.NEITHER_NEGATIVE -> ClassificationStyle(
                            bg = MaterialTheme.colorScheme.secondaryContainer,
                            fg = MaterialTheme.colorScheme.onSecondaryContainer,
                            title = "نه اول است و نه مرکب",
                            explanation = "اعداد منفی در مجموعهٔ اعداد طبیعی قرار ندارند؛ پس اول یا مرکب طبقه‌بندی نمی‌شوند.",
                            icon = Icons.Rounded.Info
                        )
                    }

                    EducationalContentCard(
                        containerColor = bg,
                        borderColor = fg.copy(alpha = 0.25f),
                        modifier = Modifier.testTag("classify_result_card")
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                        ) {
                            Icon(imageVector = icon, contentDescription = null, tint = fg)
                            Text(
                                text = "${stringResource(R.string.classify_result_label)}:",
                                style = MaterialTheme.typography.labelLarge,
                                color = fg
                            )
                        }
                        Text(
                            text = title,
                            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                            color = fg
                        )
                        Text(
                            text = explanation,
                            style = MaterialTheme.typography.bodyMedium,
                            color = fg
                        )
                        res.proofFactorPair?.let { pair ->
                            MathFormulaContainer(
                                expression = "${res.number} = ${pair.first} × ${pair.second}",
                                containerColor = MaterialTheme.colorScheme.surface,
                                contentColor = MaterialTheme.colorScheme.onSurface,
                                borderColor = MaterialTheme.colorScheme.outlineVariant,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }
                }
            }

            item(key = "tip") {
                EducationalHintCard(
                    title = stringResource(R.string.classify_tip_title),
                    text = stringResource(R.string.classify_tip_body),
                    icon = Icons.Rounded.Lightbulb,
                    useSecondaryTone = true
                )
            }
        }
    }
}

private data class ClassificationStyle(
    val bg: androidx.compose.ui.graphics.Color,
    val fg: androidx.compose.ui.graphics.Color,
    val title: String,
    val explanation: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)
