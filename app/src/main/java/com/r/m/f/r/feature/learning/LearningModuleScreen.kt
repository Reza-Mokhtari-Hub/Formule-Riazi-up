package com.r.m.f.r.feature.learning

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.r.m.f.r.core.components.FormulaTopBar
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.practice.DataStorePracticeHistoryBackend
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.ModulePracticeStats
import com.r.m.f.r.core.practice.PracticeEngine
import com.r.m.f.r.core.practice.PracticeSessionCache
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.feature.learning.components.GeneratedQuestionCard
import com.r.m.f.r.feature.learning.components.LessonCard
import com.r.m.f.r.feature.learning.components.Phase8PracticeControlsCard
import com.r.m.f.r.feature.learning.components.Phase8QuizHeaderCard
import com.r.m.f.r.feature.learning.components.PoolExhaustedBanner
import com.r.m.f.r.feature.learning.components.QuizQuestionCard
import com.r.m.f.r.feature.learning.components.RememberNotesCard
import com.r.m.f.r.feature.learning.components.WorkedExampleCard
import com.r.m.f.r.feature.learning.practice.Phase8PracticeTemplates
import com.r.m.f.r.feature.learning.tools.AlgebraEquationsToolCard
import com.r.m.f.r.feature.learning.tools.CoordinateGraphsToolCard
import com.r.m.f.r.feature.learning.tools.DecimalsToolCard
import com.r.m.f.r.feature.learning.tools.FractionsToolCard
import com.r.m.f.r.feature.learning.tools.IntegersRationalsToolCard
import com.r.m.f.r.feature.learning.tools.LinesAnglesTrianglesToolCard
import com.r.m.f.r.feature.learning.tools.PatternsSequencesToolCard
import com.r.m.f.r.feature.learning.tools.PercentageToolCard
import com.r.m.f.r.feature.learning.tools.PowersRootsToolCard
import com.r.m.f.r.feature.learning.tools.RatioToolCard
import com.r.m.f.r.feature.learning.tools.SetsNumberSystemsToolCard
import com.r.m.f.r.feature.learning.tools.StatisticsProbabilityToolCard
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun LearningModuleScreen(
    module: EducationalModule,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isPhase8 = module.id.isPhase8Module
    val tabs = if (isPhase8) {
        listOf("آموزش", "ابزار تعاملی", "تمرین", "آزمون")
    } else {
        listOf("آموزش", "ابزار تعاملی", "تمرین")
    }
    var selectedTab by rememberSaveable(module.id.wireId) { mutableIntStateOf(0) }

    // Unified persistent non-repeating practice & quiz state across all 12 LearningModules
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val history = remember(context) { DataStorePracticeHistoryBackend.getInstance(context) }
    val templates = remember(module.id) { Phase8PracticeTemplates.templatesFor(module.id) }
    val moduleKey = module.id.wireId

    val cachedPractice = remember(moduleKey) { PracticeSessionCache.getPractice(moduleKey) }
    val cachedQuiz = remember(moduleKey) { PracticeSessionCache.getQuiz(moduleKey) }

    var difficultyFilter by remember(moduleKey) { mutableStateOf(cachedPractice?.difficultyFilter) }
    var practiceQuestions by remember(moduleKey) {
        mutableStateOf(cachedPractice?.outcome?.questions.orEmpty())
    }
    var isPracticeExhausted by remember(moduleKey) {
        mutableStateOf(cachedPractice?.outcome?.isPoolExhausted ?: false)
    }
    var practiceAnswers by remember(moduleKey) {
        mutableStateOf(cachedPractice?.selectedAnswers.orEmpty())
    }

    var quizQuestions by remember(moduleKey) {
        mutableStateOf(cachedQuiz?.outcome?.questions.orEmpty())
    }
    var isQuizExhausted by remember(moduleKey) {
        mutableStateOf(cachedQuiz?.outcome?.isPoolExhausted ?: false)
    }
    var quizAnswers by remember(moduleKey) { mutableStateOf(cachedQuiz?.answers.orEmpty()) }
    var quizSubmitted by remember(moduleKey) { mutableStateOf(cachedQuiz?.submitted ?: false) }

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
            isPracticeExhausted = outcome.isPoolExhausted
            practiceAnswers = emptyMap()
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

    fun loadFreshQuiz() {
        if (!isPhase8 || templates.isEmpty()) return
        scope.launch {
            isGenerating = true
            val outcome = withContext(Dispatchers.Default) {
                PracticeEngine.generateSessionOutcome(
                    moduleKey = moduleKey,
                    templates = templates,
                    history = history,
                    count = PracticeEngine.DEFAULT_QUIZ_COUNT,
                    difficultyFilter = null
                )
            }
            quizQuestions = outcome.questions
            isQuizExhausted = outcome.isPoolExhausted
            quizAnswers = emptyMap()
            quizSubmitted = false
            PracticeSessionCache.putQuiz(
                moduleKey,
                PracticeSessionCache.CachedQuiz(
                    outcome = outcome,
                    answers = emptyMap(),
                    submitted = false
                )
            )
            practiceStats = history.getStats(moduleKey)
            isGenerating = false
        }
    }

    LaunchedEffect(moduleKey) {
        practiceStats = history.getStats(moduleKey)
        if (practiceQuestions.isEmpty() && !isPracticeExhausted) {
            loadFreshPractice(difficultyFilter)
        }
        if (isPhase8 && quizQuestions.isEmpty() && !isQuizExhausted) {
            loadFreshQuiz()
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = MaterialTheme.colorScheme.background,
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            FormulaTopBar(
                title = module.title,
                onBackClick = onBackClick
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxSize()
            ) {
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
                            modifier = Modifier.testTag("learning_tab_$index")
                        )
                    }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(Spacing.md),
                    verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                ) {
                    when (selectedTab) {
                        0 -> {
                            item(key = "intro") {
                                ModuleOverviewCard(module)
                            }
                            if (module.learningObjectives.isNotEmpty()) {
                                item(key = "objectives") {
                                    LearningObjectivesCard(module.learningObjectives)
                                }
                            }
                            if (module.lessons.isNotEmpty()) {
                                item(key = "lesson_progress") {
                                    ModuleContentSummaryBar(
                                        lessonCount = module.lessons.size,
                                        exampleCount = module.workedExamples.size,
                                        templateCount = templates.size
                                    )
                                }
                            }
                            items(module.lessons, key = { it.id }) { lesson ->
                                LessonCard(lesson)
                            }
                            item(key = "remember") {
                                RememberNotesCard(module.rememberNotes)
                            }
                            item(key = "examples_header") {
                                Text(
                                    text = "مثال‌های حل‌شده",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.padding(top = Spacing.xs)
                                )
                            }
                            items(module.workedExamples, key = { it.id }) { example ->
                                WorkedExampleCard(example)
                            }
                        }

                        1 -> {
                            item(key = "interactive_tool") {
                                when (module.id) {
                                    LearningModuleId.FRACTIONS -> FractionsToolCard()
                                    LearningModuleId.DECIMALS -> DecimalsToolCard()
                                    LearningModuleId.RATIO -> RatioToolCard()
                                    LearningModuleId.PERCENTAGE -> PercentageToolCard()
                                    LearningModuleId.POWERS_ROOTS -> PowersRootsToolCard()
                                    LearningModuleId.INTEGERS_RATIONALS -> IntegersRationalsToolCard()
                                    LearningModuleId.ALGEBRA_EQUATIONS -> AlgebraEquationsToolCard()
                                    LearningModuleId.PATTERNS_SEQUENCES -> PatternsSequencesToolCard()
                                    LearningModuleId.LINES_ANGLES_TRIANGLES -> LinesAnglesTrianglesToolCard()
                                    LearningModuleId.COORDINATE_GRAPHS -> CoordinateGraphsToolCard()
                                    LearningModuleId.STATISTICS_PROBABILITY -> StatisticsProbabilityToolCard()
                                    LearningModuleId.SETS_NUMBER_SYSTEMS -> SetsNumberSystemsToolCard()
                                }
                            }
                            item(key = "tool_remember") {
                                RememberNotesCard(module.rememberNotes)
                            }
                        }

                        2 -> {
                            item(key = "practice_controls") {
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
                                            isPracticeExhausted = false
                                            loadFreshPractice(difficultyFilter)
                                        }
                                    }
                                )
                            }
                            if (isPracticeExhausted) {
                                item(key = "practice_exhausted") {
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
                                                isPracticeExhausted = false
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
                                    savedSelectedOption = practiceAnswers[q.id],
                                    onOptionSelected = { optIdx, isCorrect ->
                                        practiceAnswers = practiceAnswers + (q.id to optIdx)
                                        PracticeSessionCache.recordPracticeAnswer(moduleKey, q.id, optIdx)
                                        scope.launch {
                                            history.recordAnswer(moduleKey, isCorrect)
                                            practiceStats = history.getStats(moduleKey)
                                        }
                                    }
                                )
                            }
                        }

                        3 -> {
                            if (isPhase8) {
                                item(key = "quiz_header") {
                                    Phase8QuizHeaderCard(
                                        questions = quizQuestions,
                                        answers = quizAnswers,
                                        submitted = quizSubmitted,
                                        stats = practiceStats,
                                        isGenerating = isGenerating,
                                        onSubmitQuiz = {
                                            quizSubmitted = true
                                            PracticeSessionCache.getQuiz(moduleKey)?.let { cached ->
                                                PracticeSessionCache.putQuiz(
                                                    moduleKey,
                                                    cached.copy(answers = quizAnswers, submitted = true)
                                                )
                                            }
                                            val score = quizQuestions.count { quizAnswers[it.id] == it.correctOptionIndex }
                                            scope.launch {
                                                history.recordQuizResult(moduleKey, score, quizQuestions.size)
                                                practiceStats = history.getStats(moduleKey)
                                            }
                                        },
                                        onStartNewQuiz = { loadFreshQuiz() }
                                    )
                                }
                                if (isQuizExhausted) {
                                    item(key = "quiz_exhausted") {
                                        PoolExhaustedBanner(
                                            seenCount = practiceStats?.seenCount ?: 0,
                                            hasDifficultyFilter = false,
                                            onSwitchToAllDifficulties = {},
                                            onResetHistory = {
                                                scope.launch {
                                                    history.clearModuleHistory(moduleKey)
                                                    PracticeSessionCache.clearQuiz(moduleKey)
                                                    practiceStats = history.getStats(moduleKey)
                                                    isQuizExhausted = false
                                                    loadFreshQuiz()
                                                }
                                            }
                                        )
                                    }
                                }
                                itemsIndexed(quizQuestions, key = { _, q -> "quiz_${q.id}" }) { index, q ->
                                    QuizQuestionCard(
                                        index = index,
                                        question = q,
                                        selectedOption = quizAnswers[q.id],
                                        submitted = quizSubmitted,
                                        onSelectOption = { opt ->
                                            val next = quizAnswers + (q.id to opt)
                                            quizAnswers = next
                                            PracticeSessionCache.getQuiz(moduleKey)?.let { cached ->
                                                PracticeSessionCache.putQuiz(
                                                    moduleKey,
                                                    cached.copy(answers = next)
                                                )
                                            }
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ModuleOverviewCard(module: EducationalModule) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.primaryContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(Spacing.xs)
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(Spacing.xs),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = MaterialTheme.colorScheme.primary
                ) {
                    Text(
                        text = module.educationalLevel.labelFa,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = module.topicCategory,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            Text(
                text = module.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = module.curriculumNote,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun LearningObjectivesCard(objectives: List<String>) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(Spacing.md),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "اهداف یادگیری این بخش",
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )
            objectives.forEach { obj ->
                Text(
                    text = "• $obj",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
private fun ModuleContentSummaryBar(
    lessonCount: Int,
    exampleCount: Int,
    templateCount: Int
) {
    val numberStyle = LocalNumberStyle.current
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = NumberFormatter.formatDigits(
                "$lessonCount درس  •  $exampleCount مثال حل‌شده  •  $templateCount الگوی تمرین غیرتکراری",
                numberStyle
            ),
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        LinearProgressIndicator(
            progress = { 1f },
            modifier = Modifier.fillMaxWidth()
        )
    }
}
