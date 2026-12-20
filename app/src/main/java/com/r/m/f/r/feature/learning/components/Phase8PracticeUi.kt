package com.r.m.f.r.feature.learning.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.School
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.FormulaContainer
import com.r.m.f.r.core.components.MathExpressionText
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.practice.DataStorePracticeHistoryBackend
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.ModulePracticeStats
import com.r.m.f.r.core.practice.PracticeEngine
import com.r.m.f.r.core.practice.PracticeSessionCache
import com.r.m.f.r.core.practice.PracticeSessionOutcome
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.core.theme.LocalSemanticColors
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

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
                        imageVector = Icons.Rounded.School,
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
fun PoolExhaustedBanner(
    seenCount: Int,
    hasDifficultyFilter: Boolean,
    onSwitchToAllDifficulties: () -> Unit,
    onResetHistory: () -> Unit,
    modifier: Modifier = Modifier
) {
    val numberStyle = LocalNumberStyle.current
    val semantic = LocalSemanticColors.current

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("pool_exhausted_banner"),
        shape = MaterialTheme.shapes.medium,
        color = semantic.infoContainer,
        border = BorderStroke(1.dp, semantic.onInfoContainer.copy(alpha = 0.25f))
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Info,
                    contentDescription = null,
                    tint = semantic.onInfoContainer,
                    modifier = Modifier.size(20.dp)
                )
                Text(
                    text = "همه سؤال‌های غیرتکراری این سطح تمام شدند",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = semantic.onInfoContainer
                )
            }
            Text(
                text = NumberFormatter.formatDigits(
                    "تاکنون $seenCount سؤال منحصربه‌فرد در این بخش دیده‌اید و برای جلوگیری از تکرار، سؤال تکراری نمایش داده نمی‌شود.",
                    numberStyle
                ),
                style = MaterialTheme.typography.bodySmall,
                color = semantic.onInfoContainer
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs)
            ) {
                if (hasDifficultyFilter) {
                    FilledTonalButton(
                        onClick = onSwitchToAllDifficulties,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = Spacing.minTouchTarget)
                    ) {
                        Text("همه سطوح")
                    }
                }
                OutlinedButton(
                    onClick = onResetHistory,
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = Spacing.minTouchTarget)
                        .testTag("exhausted_reset_history_button")
                ) {
                    Text("شروع دوباره (پاک‌کردن تاریخچه)")
                }
            }
        }
    }
}

/**
 * Self-contained non-repeating dynamic practice screen body using [PracticeEngine] and
 * [DataStorePracticeHistoryBackend], reusable across Reference and Learning modules.
 */
@Composable
fun SharedDynamicPracticeList(
    moduleKey: String,
    templates: List<QuestionTemplate>,
    modifier: Modifier = Modifier,
    headerContent: (@Composable () -> Unit)? = null
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val history = remember(context) { DataStorePracticeHistoryBackend.getInstance(context) }

    val cached = remember(moduleKey) { PracticeSessionCache.getPractice(moduleKey) }
    var difficultyFilter by remember(moduleKey) { mutableStateOf(cached?.difficultyFilter) }
    var practiceQuestions by remember(moduleKey) { mutableStateOf(cached?.outcome?.questions.orEmpty()) }
    var isPoolExhausted by remember(moduleKey) { mutableStateOf(cached?.outcome?.isPoolExhausted ?: false) }
    var selectedAnswers by remember(moduleKey) { mutableStateOf(cached?.selectedAnswers.orEmpty()) }
    var practiceStats by remember(moduleKey) { mutableStateOf<ModulePracticeStats?>(null) }
    var isGenerating by remember(moduleKey) { mutableStateOf(false) }

    fun loadFreshPractice(filter: DifficultyLevel? = difficultyFilter) {
        if (templates.isEmpty()) return
        scope.launch {
            isGenerating = true
            val outcome = withContext(Dispatchers.Default) {
                PracticeEngine.generateSessionOutcome(
                    moduleKey = moduleKey,
                    templates = templates,
                    history = history,
                    count = PracticeEngine.DEFAULT_PRACTICE_COUNT,
                    difficultyFilter = filter
                )
            }
            practiceQuestions = outcome.questions
            isPoolExhausted = outcome.isPoolExhausted
            selectedAnswers = emptyMap()
            PracticeSessionCache.putPractice(
                moduleKey,
                PracticeSessionCache.CachedPractice(
                    difficultyFilter = filter,
                    outcome = outcome,
                    selectedAnswers = emptyMap()
                )
            )
            practiceStats = history.getStats(moduleKey)
            isGenerating = false
        }
    }

    LaunchedEffect(moduleKey) {
        practiceStats = history.getStats(moduleKey)
        if (practiceQuestions.isEmpty() && !isPoolExhausted) {
            loadFreshPractice(difficultyFilter)
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("shared_practice_list_$moduleKey"),
        contentPadding = PaddingValues(Spacing.md),
        verticalArrangement = Arrangement.spacedBy(Spacing.sm)
    ) {
        if (headerContent != null) {
            item(key = "header") {
                headerContent()
            }
        }
        item(key = "controls") {
            Phase8PracticeControlsCard(
                selectedDifficulty = difficultyFilter,
                stats = practiceStats,
                isGenerating = isGenerating,
                onDifficultyChange = { next ->
                    difficultyFilter = next
                    loadFreshPractice(next)
                },
                onGenerateFresh = { loadFreshPractice(difficultyFilter) },
                onClearHistory = {
                    scope.launch {
                        history.clearModuleHistory(moduleKey)
                        PracticeSessionCache.clearPractice(moduleKey)
                        practiceStats = history.getStats(moduleKey)
                        isPoolExhausted = false
                        loadFreshPractice(difficultyFilter)
                    }
                }
            )
        }
        if (isPoolExhausted) {
            item(key = "exhausted") {
                PoolExhaustedBanner(
                    seenCount = practiceStats?.seenCount ?: 0,
                    hasDifficultyFilter = difficultyFilter != null,
                    onSwitchToAllDifficulties = {
                        difficultyFilter = null
                        loadFreshPractice(null)
                    },
                    onResetHistory = {
                        scope.launch {
                            history.clearModuleHistory(moduleKey)
                            PracticeSessionCache.clearPractice(moduleKey)
                            practiceStats = history.getStats(moduleKey)
                            isPoolExhausted = false
                            loadFreshPractice(difficultyFilter)
                        }
                    }
                )
            }
        }
        itemsIndexed(practiceQuestions, key = { _, q -> q.id }) { index, q ->
            GeneratedQuestionCard(
                index = index,
                question = q,
                savedSelectedOption = selectedAnswers[q.id],
                onOptionSelected = { optIdx, isCorrect ->
                    selectedAnswers = selectedAnswers + (q.id to optIdx)
                    PracticeSessionCache.recordPracticeAnswer(moduleKey, q.id, optIdx)
                    scope.launch {
                        history.recordAnswer(moduleKey, isCorrect)
                        practiceStats = history.getStats(moduleKey)
                    }
                }
            )
        }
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
    onAnswered: (Boolean) -> Unit = {},
    savedSelectedOption: Int? = null,
    onOptionSelected: ((Int, Boolean) -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var selectedOption by remember(question.id, savedSelectedOption) { mutableStateOf(savedSelectedOption) }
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
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    question.learningObjective?.let { obj ->
                        Surface(
                            shape = MaterialTheme.shapes.extraSmall,
                            color = MaterialTheme.colorScheme.primaryContainer
                        ) {
                            Text(
                                text = obj,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                            )
                        }
                    }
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
                                val right = optIdx == question.correctOptionIndex
                                onOptionSelected?.invoke(optIdx, right) ?: onAnswered(right)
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
