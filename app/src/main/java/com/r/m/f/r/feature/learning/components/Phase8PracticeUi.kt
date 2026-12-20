package com.r.m.f.r.feature.learning.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.FormulaContainer
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.ModulePracticeStats
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors

@Composable
fun Phase8PracticeControlsCard(
    selectedDifficulty: DifficultyLevel?,
    stats: ModulePracticeStats?,
    isGenerating: Boolean,
    onDifficultyChange: (DifficultyLevel?) -> Unit,
    onGenerateFresh: () -> Unit,
    onClearHistory: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    var showConfirmClear by remember { mutableStateOf(false) }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "تمرین‌های هوشمند و غیرتکراری",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = semantic.primaryText
                    )
                }
            }

            if (stats != null) {
                val accuracy = if (stats.totalAnswered == 0) 0
                else (stats.totalCorrect * 100) / stats.totalAnswered
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
                ) {
                    MiniStatChip(
                        label = "دیده‌شده",
                        value = NumberFormatter.formatInt(stats.seenCount, numberStyle),
                        modifier = Modifier.weight(1f)
                    )
                    MiniStatChip(
                        label = "پاسخ‌داده‌شده",
                        value = NumberFormatter.formatInt(stats.totalAnswered, numberStyle),
                        modifier = Modifier.weight(1f)
                    )
                    MiniStatChip(
                        label = "دقت",
                        value = NumberFormatter.formatDigits("$accuracy٪", numberStyle),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Row(
                modifier = Modifier.horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                FilterChip(
                    selected = selectedDifficulty == null,
                    onClick = { onDifficultyChange(null) },
                    label = { Text("همه سطوح") },
                    modifier = Modifier
                        .heightIn(min = Spacing.minTouchTarget)
                        .testTag("difficulty_all")
                )
                DifficultyLevel.entries.forEach { level ->
                    FilterChip(
                        selected = selectedDifficulty == level,
                        onClick = { onDifficultyChange(level) },
                        label = { Text(level.labelFa) },
                        modifier = Modifier
                            .heightIn(min = Spacing.minTouchTarget)
                            .testTag("difficulty_${level.name.lowercase()}")
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                Button(
                    onClick = onGenerateFresh,
                    enabled = !isGenerating,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = Spacing.minTouchTarget)
                        .testTag("generate_fresh_questions_button")
                ) {
                    if (isGenerating) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    } else {
                        Icon(
                            imageVector = Icons.Rounded.Refresh,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Text(
                        text = "سؤال‌های جدید",
                        modifier = Modifier.padding(start = 6.dp)
                    )
                }
                OutlinedButton(
                    onClick = { showConfirmClear = true },
                    enabled = !isGenerating,
                    modifier = Modifier
                        .heightIn(min = Spacing.minTouchTarget)
                        .testTag("reset_history_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.DeleteOutline,
                        contentDescription = "پاک‌کردن تاریخچه",
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }

    if (showConfirmClear) {
        AlertDialog(
            onDismissRequest = { showConfirmClear = false },
            title = { Text("پاک‌کردن تاریخچه تمرین‌ها") },
            text = { Text("تمام سؤال‌های دیده‌شده و آمار این بخش پاک می‌شوند تا دوباره از ابتدا تمرین کنید.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showConfirmClear = false
                        onClearHistory()
                    }
                ) { Text("پاک کن") }
            },
            dismissButton = {
                TextButton(onClick = { showConfirmClear = false }) { Text("انصراف") }
            }
        )
    }
}

@Composable
private fun MiniStatChip(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = MaterialTheme.shapes.small,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 6.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
fun GeneratedQuestionCard(
    index: Int,
    question: GeneratedQuestion,
    onAnswered: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedOption by remember(question.id) { mutableStateOf<Int?>(null) }
    val numberStyle = LocalNumberStyle.current
    val answered = selectedOption != null
    val isCorrect = selectedOption == question.correctOptionIndex
    val semantic = LocalSemanticColors.current

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "تمرین ${NumberFormatter.formatInt(index + 1, numberStyle)}",
                    style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    color = semantic.primaryText
                )
                Surface(
                    shape = MaterialTheme.shapes.extraSmall,
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Text(
                        text = question.difficulty.labelFa,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            }

            Text(
                text = NumberFormatter.formatDigits(question.prompt, numberStyle),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            question.mathExpression?.let { FormulaContainer(expression = it) }
            question.visual?.let { RenderVisualSpec(it) }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                question.options.forEachIndexed { optIdx, option ->
                    val isSelected = selectedOption == optIdx
                    val isRightOpt = optIdx == question.correctOptionIndex
                    val border = when {
                        !answered -> BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        isRightOpt -> BorderStroke(2.dp, semantic.success)
                        isSelected -> BorderStroke(2.dp, MaterialTheme.colorScheme.error)
                        else -> BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    }
                    val container = when {
                        !answered -> MaterialTheme.colorScheme.surfaceContainerLow
                        isRightOpt -> semantic.successContainer
                        isSelected -> MaterialTheme.colorScheme.errorContainer
                        else -> MaterialTheme.colorScheme.surfaceContainerLow
                    }
                    val contentInk = when {
                        !answered -> MaterialTheme.colorScheme.onSurface
                        isRightOpt -> semantic.onSuccessContainer
                        isSelected -> MaterialTheme.colorScheme.onErrorContainer
                        else -> MaterialTheme.colorScheme.onSurface
                    }

                    OutlinedCard(
                        onClick = {
                            if (!answered) {
                                selectedOption = optIdx
                                onAnswered(optIdx == question.correctOptionIndex)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = Spacing.minTouchTarget),
                        shape = MaterialTheme.shapes.small,
                        border = border,
                        colors = CardDefaults.outlinedCardColors(containerColor = container)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = Spacing.md, vertical = Spacing.sm),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            MathExpressionText(
                                expression = option,
                                color = contentInk,
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium)
                            )
                            if (answered && (isRightOpt || isSelected)) {
                                Icon(
                                    imageVector = if (isRightOpt) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                                    contentDescription = if (isRightOpt) "پاسخ درست" else "پاسخ نادرست",
                                    tint = contentInk,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }

            if (answered) {
                val feedbackContainer = if (isCorrect) semantic.successContainer else MaterialTheme.colorScheme.errorContainer
                val feedbackInk = if (isCorrect) semantic.onSuccessContainer else MaterialTheme.colorScheme.onErrorContainer
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.small,
                    color = feedbackContainer
                ) {
                    Column(
                        modifier = Modifier.padding(Spacing.sm),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = if (isCorrect) "آفرین! پاسخ درست است." else "نیاز به مرور دارد:",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = feedbackInk
                        )
                        Text(
                            text = NumberFormatter.formatDigits(question.explanation, numberStyle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = feedbackInk
                        )
                        if (question.steps.isNotEmpty()) {
                            StepExplanationBox(steps = question.steps)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun Phase8QuizHeaderCard(
    questions: List<GeneratedQuestion>,
    answers: Map<String, Int>,
    submitted: Boolean,
    stats: ModulePracticeStats?,
    isGenerating: Boolean,
    onSubmitQuiz: () -> Unit,
    onStartNewQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val total = questions.size.coerceAtLeast(1)
    val answeredCount = answers.size
    val score = questions.count { answers[it.id] == it.correctOptionIndex }

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.Quiz,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "آزمون کوتاه پایان بخش",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = semantic.primaryText
                )
            }

            if (stats != null && stats.bestQuizTotal > 0) {
                Text(
                    text = NumberFormatter.formatDigits(
                        "بهترین امتیاز ثبت‌شده: ${stats.bestQuizScore} از ${stats.bestQuizTotal}",
                        numberStyle
                    ),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            if (!submitted) {
                Text(
                    text = NumberFormatter.formatDigits(
                        "پاسخ‌داده‌شده: $answeredCount از ${questions.size} سؤال",
                        numberStyle
                    ),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                LinearProgressIndicator(
                    progress = { (answeredCount.toFloat() / total.toFloat()).coerceIn(0f, 1f) },
                    modifier = Modifier.fillMaxWidth()
                )
                Button(
                    onClick = onSubmitQuiz,
                    enabled = answeredCount == questions.size && questions.isNotEmpty() && !isGenerating,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = Spacing.minTouchTarget)
                        .testTag("submit_quiz_button")
                ) {
                    Text("ثبت و نمایش نتیجه آزمون")
                }
            } else {
                val ratio = score.toFloat() / total.toFloat()
                val isStrong = ratio >= 0.7f
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.small,
                    color = if (isStrong) semantic.successContainer else MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Column(
                        modifier = Modifier.padding(Spacing.sm),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = NumberFormatter.formatDigits("امتیاز شما: $score از ${questions.size}", numberStyle),
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = if (isStrong) semantic.onSuccessContainer else MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Text(
                            text = when {
                                score == questions.size -> "عالی! به تمام مفاهیم این بخش تسلط دارید."
                                isStrong -> "خیلی خوب! پاسخ‌های اشتباه را در زیر مرور کنید."
                                else -> "نیاز به مرور بیشتری دارید؛ توضیحات هر سؤال را مطالعه کنید و دوباره امتحان دهید."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = if (isStrong) semantic.onSuccessContainer else MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }
                FilledTonalButton(
                    onClick = onStartNewQuiz,
                    enabled = !isGenerating,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = Spacing.minTouchTarget)
                        .testTag("new_quiz_button")
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Text("شروع آزمون جدید", modifier = Modifier.padding(start = 6.dp))
                }
            }
        }
    }
}

@Composable
fun QuizQuestionCard(
    index: Int,
    question: GeneratedQuestion,
    selectedOption: Int?,
    submitted: Boolean,
    onSelectOption: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current
    val isCorrect = selectedOption == question.correctOptionIndex

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.sm)
        ) {
            Text(
                text = NumberFormatter.formatDigits("سؤال ${index + 1}: ${question.prompt}", numberStyle),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            question.mathExpression?.let { FormulaContainer(expression = it) }
            question.visual?.let { RenderVisualSpec(it) }

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                question.options.forEachIndexed { optIdx, option ->
                    val isSelected = selectedOption == optIdx
                    val isRightOpt = optIdx == question.correctOptionIndex
                    val border = when {
                        !submitted && isSelected -> BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
                        !submitted -> BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        isRightOpt -> BorderStroke(2.dp, semantic.success)
                        isSelected -> BorderStroke(2.dp, MaterialTheme.colorScheme.error)
                        else -> BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    }
                    val container = when {
                        !submitted && isSelected -> MaterialTheme.colorScheme.primaryContainer
                        !submitted -> MaterialTheme.colorScheme.surfaceContainerLow
                        isRightOpt -> semantic.successContainer
                        isSelected -> MaterialTheme.colorScheme.errorContainer
                        else -> MaterialTheme.colorScheme.surfaceContainerLow
                    }
                    val ink = when {
                        !submitted && isSelected -> MaterialTheme.colorScheme.onPrimaryContainer
                        !submitted -> MaterialTheme.colorScheme.onSurface
                        isRightOpt -> semantic.onSuccessContainer
                        isSelected -> MaterialTheme.colorScheme.onErrorContainer
                        else -> MaterialTheme.colorScheme.onSurface
                    }

                    OutlinedCard(
                        onClick = { if (!submitted) onSelectOption(optIdx) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = Spacing.minTouchTarget),
                        shape = MaterialTheme.shapes.small,
                        border = border,
                        colors = CardDefaults.outlinedCardColors(containerColor = container)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = Spacing.md, vertical = Spacing.sm),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            MathExpressionText(
                                expression = option,
                                color = ink,
                                style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium)
                            )
                            if (submitted && (isRightOpt || isSelected)) {
                                Icon(
                                    imageVector = if (isRightOpt) Icons.Rounded.CheckCircle else Icons.Rounded.ErrorOutline,
                                    contentDescription = if (isRightOpt) "پاسخ درست" else "پاسخ نادرست",
                                    tint = ink,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                }
            }

            if (submitted) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.small,
                    color = if (isCorrect) semantic.successContainer else MaterialTheme.colorScheme.errorContainer
                ) {
                    Text(
                        text = NumberFormatter.formatDigits(question.explanation, numberStyle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (isCorrect) semantic.onSuccessContainer else MaterialTheme.colorScheme.onErrorContainer,
                        modifier = Modifier.padding(Spacing.sm)
                    )
                }
            }
        }
    }
}
