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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.r.m.f.r.core.components.FormulaTopBar
import com.r.m.f.r.core.design.Spacing
import com.r.m.f.r.core.practice.AdaptiveDifficultyEngine
import com.r.m.f.r.core.practice.AdaptiveDifficultyState
import com.r.m.f.r.core.practice.DataStorePracticeHistoryBackend
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.DifficultyMode
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.ModulePracticeStats
import com.r.m.f.r.core.practice.PracticeEngine
import com.r.m.f.r.core.practice.PracticePool
import com.r.m.f.r.core.practice.PracticeSessionCache
import com.r.m.f.r.core.practice.PracticeSessionOutcome
import com.r.m.f.r.core.practice.SavedPracticeSession
import com.r.m.f.r.core.practice.SavedQuizSession
import com.r.m.f.r.core.practice.SectionProgressCalculator
import com.r.m.f.r.core.settings.NumberFormatter
import com.r.m.f.r.core.theme.LocalNumberStyle
import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.learning.components.GeneratedQuestionCard
import com.r.m.f.r.feature.learning.components.LessonPathNodeCard
import com.r.m.f.r.feature.learning.components.LessonStepViewerCard
import com.r.m.f.r.feature.learning.components.Phase8PracticeControlsCard
import com.r.m.f.r.feature.learning.components.Phase8QuizHeaderCard
import com.r.m.f.r.feature.learning.components.PoolExhaustedBanner
import com.r.m.f.r.feature.learning.components.QuizQuestionCard
import com.r.m.f.r.feature.learning.components.RememberNotesCard
import com.r.m.f.r.feature.learning.components.WorkedExampleCard
import com.r.m.f.r.feature.learning.practice.Phase8PracticeTemplates
import com.r.m.f.r.feature.learning.tools.AlgebraEquationsToolCard
import com.r.m.f.r.feature.learning.tools.AlgebraExtraTools
import com.r.m.f.r.feature.learning.tools.CoordinateGraphsExtraTools
import com.r.m.f.r.feature.learning.tools.CoordinateGraphsToolCard
import com.r.m.f.r.feature.learning.tools.DecimalExtraTools
import com.r.m.f.r.feature.learning.tools.DecimalsToolCard
import com.r.m.f.r.feature.learning.tools.FractionExtraTools
import com.r.m.f.r.feature.learning.tools.FractionsToolCard
import com.r.m.f.r.feature.learning.tools.IntegersRationalsToolCard
import com.r.m.f.r.feature.learning.tools.LinesAnglesExtraTools
import com.r.m.f.r.feature.learning.tools.LinesAnglesTrianglesToolCard
import com.r.m.f.r.feature.learning.tools.PatternsExtraTools
import com.r.m.f.r.feature.learning.tools.PatternsSequencesToolCard
import com.r.m.f.r.feature.learning.tools.PercentageExtraTools
import com.r.m.f.r.feature.learning.tools.PercentageToolCard
import com.r.m.f.r.feature.learning.tools.PowersRootsToolCard
import com.r.m.f.r.feature.learning.tools.MiddleFnFunctionsTools
import com.r.m.f.r.feature.learning.tools.MiddleM10RootsTools
import com.r.m.f.r.feature.learning.tools.MiddleM11RealsTools
import com.r.m.f.r.feature.learning.tools.MiddleM12ProofTools
import com.r.m.f.r.feature.learning.tools.MiddleM1VectorsTools
import com.r.m.f.r.feature.learning.tools.MiddleM2CongruenceTools
import com.r.m.f.r.feature.learning.tools.MiddleM3PolygonsTools
import com.r.m.f.r.feature.learning.tools.MiddleM4CircleTools
import com.r.m.f.r.feature.learning.tools.MiddleM5SolidTools
import com.r.m.f.r.feature.learning.tools.MiddleM6IdentitiesTools
import com.r.m.f.r.feature.learning.tools.MiddleM7AlgebraicFractionsTools
import com.r.m.f.r.feature.learning.tools.MiddleM8InequalitiesTools
import com.r.m.f.r.feature.learning.tools.MiddleM9SystemsTools
import com.r.m.f.r.feature.learning.tools.PrimaryP10ChartsTools
import com.r.m.f.r.feature.learning.tools.PrimaryP11PatternsTools
import com.r.m.f.r.feature.learning.tools.PrimaryP12ProblemSolvingTools
import com.r.m.f.r.feature.learning.tools.PrimaryP1CountingTools
import com.r.m.f.r.feature.learning.tools.PrimaryP2AddSubTools
import com.r.m.f.r.feature.learning.tools.PrimaryP3MultDivTools
import com.r.m.f.r.feature.learning.tools.PrimaryP4ClockTools
import com.r.m.f.r.feature.learning.tools.PrimaryP5MoneyTools
import com.r.m.f.r.feature.learning.tools.PrimaryP6ShapesTools
import com.r.m.f.r.feature.learning.tools.PrimaryP7MeasurementTools
import com.r.m.f.r.feature.learning.tools.PrimaryP8AreaVolumeTools
import com.r.m.f.r.feature.learning.tools.PrimaryP9RoundingTools
import com.r.m.f.r.feature.learning.tools.RatioExtraTools
import com.r.m.f.r.feature.learning.tools.RatioToolCard
import com.r.m.f.r.feature.learning.tools.SetsNumberSystemsExtraTools
import com.r.m.f.r.feature.learning.tools.SetsNumberSystemsToolCard
import com.r.m.f.r.feature.learning.tools.StatisticsProbabilityExtraTools
import com.r.m.f.r.feature.learning.tools.StatisticsProbabilityToolCard
import com.r.m.f.r.feature.learning.tools.GapFillG1FractionsTools
import com.r.m.f.r.feature.learning.tools.GapFillG2VolumeTools
import com.r.m.f.r.feature.learning.tools.GapFillG3ReasoningTools
import com.r.m.f.r.feature.learning.tools.GapFillG4TransformationsTools
import com.r.m.f.r.feature.learning.tools.GapFillG5CountingTools
import com.r.m.f.r.navigation.AppNavigator
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun LearningModuleScreen(
    module: EducationalModule,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    initialLessonId: String? = null,
    onLessonOpened: (suspend (String?) -> Unit)? = null
) {
    val isPhase8 = module.id.isPhase8Module
    val tabs = if (isPhase8) {
        listOf("آموزش", "ابزار تعاملی", "تمرین", "آزمون")
    } else {
        listOf("آموزش", "ابزار تعاملی", "تمرین")
    }
    var selectedTab by rememberSaveable(module.id.wireId) { mutableIntStateOf(0) }
    var activeLessonId by rememberSaveable(module.id.wireId) {
        mutableStateOf(
            initialLessonId?.takeIf { id -> module.lessons.any { it.id == id } }
        )
    }

    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val history = remember(context) { DataStorePracticeHistoryBackend.getInstance(context) }
    val templates = remember(module.id) { Phase8PracticeTemplates.templatesFor(module.id) }
    val moduleKey = module.id.wireId
    val sectionId = remember(module.id) { sectionIdForModule(module.id) }

    val cachedPractice = remember(moduleKey) { PracticeSessionCache.getPractice(moduleKey) }
    val cachedQuiz = remember(moduleKey) { PracticeSessionCache.getQuiz(moduleKey) }

    var adaptiveState by remember(moduleKey) { mutableStateOf(AdaptiveDifficultyState()) }
    var practiceQuestions by remember(moduleKey) {
        mutableStateOf(cachedPractice?.outcome?.questions.orEmpty())
    }
    var isPracticeExhausted by remember(moduleKey) {
        mutableStateOf(cachedPractice?.outcome?.isPoolExhausted ?: false)
    }
    var isPracticeSmartReview by remember(moduleKey) {
        mutableStateOf(cachedPractice?.outcome?.isSmartReviewActive ?: false)
    }
    var practiceAnswers by remember(moduleKey) {
        mutableStateOf(cachedPractice?.selectedAnswers.orEmpty())
    }
    var practiceHints by remember(moduleKey) {
        mutableStateOf(cachedPractice?.hintsRevealed.orEmpty())
    }

    var quizQuestions by remember(moduleKey) {
        mutableStateOf(cachedQuiz?.outcome?.questions.orEmpty())
    }
    var isQuizExhausted by remember(moduleKey) {
        mutableStateOf(cachedQuiz?.outcome?.isPoolExhausted ?: false)
    }
    var isQuizSmartReview by remember(moduleKey) {
        mutableStateOf(cachedQuiz?.outcome?.isSmartReviewActive ?: false)
    }
    var quizAnswers by remember(moduleKey) { mutableStateOf(cachedQuiz?.answers.orEmpty()) }
    var quizSubmitted by remember(moduleKey) { mutableStateOf(cachedQuiz?.submitted ?: false) }

    var practiceStats by remember(moduleKey) { mutableStateOf<ModulePracticeStats?>(null) }
    var studiedLessonIds by remember(moduleKey) { mutableStateOf<Set<String>>(emptySet()) }
    var mistakeCount by remember(moduleKey) { mutableIntStateOf(0) }
    var totalXp by remember(moduleKey) { mutableIntStateOf(0) }
    var isGenerating by remember(moduleKey) { mutableStateOf(false) }

    suspend fun persistPracticeSession(
        mode: DifficultyMode,
        level: DifficultyLevel,
        qs: List<GeneratedQuestion>,
        answers: Map<String, Int>,
        hints: Map<String, Int>,
        exhausted: Boolean,
        smartReview: Boolean
    ) {
        val outcome = PracticeSessionOutcome(
            questions = qs,
            isPoolExhausted = exhausted,
            totalSeenInModule = practiceStats?.seenCount ?: 0,
            isSmartReviewActive = smartReview
        )
        PracticeSessionCache.putPractice(
            moduleKey,
            PracticeSessionCache.CachedPractice(
                difficultyFilter = mode.toManualFilterOrNull(),
                outcome = outcome,
                selectedAnswers = answers,
                hintsRevealed = hints,
                difficultyMode = mode
            )
        )
        history.savePracticeSession(
            SavedPracticeSession(
                moduleKey = moduleKey,
                difficultyMode = mode,
                activeLevel = level,
                questions = qs,
                selectedAnswers = answers,
                hintsRevealed = hints,
                isSmartReview = smartReview,
                isPoolExhausted = exhausted
            )
        )
    }

    suspend fun persistQuizSession(
        qs: List<GeneratedQuestion>,
        answers: Map<String, Int>,
        submitted: Boolean,
        exhausted: Boolean,
        smartReview: Boolean
    ) {
        val outcome = PracticeSessionOutcome(
            questions = qs,
            isPoolExhausted = exhausted,
            totalSeenInModule = practiceStats?.quizSeenCount ?: 0,
            isSmartReviewActive = smartReview
        )
        PracticeSessionCache.putQuiz(
            moduleKey,
            PracticeSessionCache.CachedQuiz(
                outcome = outcome,
                answers = answers,
                submitted = submitted
            )
        )
        history.saveQuizSession(
            SavedQuizSession(
                moduleKey = moduleKey,
                questions = qs,
                answers = answers,
                submitted = submitted,
                isSmartReview = smartReview,
                isPoolExhausted = exhausted
            )
        )
    }

    fun loadFreshPractice(stateOverride: AdaptiveDifficultyState? = null) {
        if (templates.isEmpty()) return
        scope.launch {
            isGenerating = true
            val effectiveAdaptive = stateOverride ?: history.getAdaptiveState(moduleKey)
            val targetFilter = AdaptiveDifficultyEngine.targetDifficultyFilter(effectiveAdaptive)
            val outcome = withContext(Dispatchers.Default) {
                PracticeEngine.generateSessionOutcome(
                    moduleKey = moduleKey,
                    templates = templates,
                    history = history,
                    count = PracticeEngine.DEFAULT_PRACTICE_COUNT,
                    difficultyFilter = targetFilter,
                    recordToHistory = false,
                    pool = PracticePool.PRACTICE,
                    enableSmartReview = true
                )
            }
            adaptiveState = effectiveAdaptive
            practiceQuestions = outcome.questions
            isPracticeExhausted = outcome.isPoolExhausted
            isPracticeSmartReview = outcome.isSmartReviewActive
            practiceAnswers = emptyMap()
            practiceHints = emptyMap()
            practiceStats = history.getStats(moduleKey)
            persistPracticeSession(
                mode = effectiveAdaptive.mode,
                level = effectiveAdaptive.currentLevel,
                qs = outcome.questions,
                answers = emptyMap(),
                hints = emptyMap(),
                exhausted = outcome.isPoolExhausted,
                smartReview = outcome.isSmartReviewActive
            )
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
                    difficultyFilter = null,
                    recordToHistory = false,
                    pool = PracticePool.QUIZ,
                    enableSmartReview = true
                )
            }
            quizQuestions = outcome.questions
            isQuizExhausted = outcome.isPoolExhausted
            isQuizSmartReview = outcome.isSmartReviewActive
            quizAnswers = emptyMap()
            quizSubmitted = false
            practiceStats = history.getStats(moduleKey)
            persistQuizSession(
                qs = outcome.questions,
                answers = emptyMap(),
                submitted = false,
                exhausted = outcome.isPoolExhausted,
                smartReview = outcome.isSmartReviewActive
            )
            isGenerating = false
        }
    }

    // Load metadata on entry WITHOUT eagerly generating practice/quiz questions
    LaunchedEffect(moduleKey) {
        adaptiveState = history.getAdaptiveState(moduleKey)
        practiceStats = history.getStats(moduleKey)
        studiedLessonIds = history.getStudiedLessonIds(moduleKey)
        mistakeCount = history.getMistakes().size
        totalXp = history.getTotalXp()
    }

    // Lazy restore / generation ONLY when the Practice (2) or Quiz (3) tab is actually opened
    LaunchedEffect(selectedTab, moduleKey) {
        when (selectedTab) {
            1 -> {
                history.recordToolUse(moduleKey)
                practiceStats = history.getStats(moduleKey)
            }

            2 -> {
                if (practiceQuestions.isEmpty()) {
                    val saved = history.getSavedPracticeSession(moduleKey)
                    if (saved != null && saved.questions.isNotEmpty()) {
                        practiceQuestions = saved.questions
                        practiceAnswers = saved.selectedAnswers
                        practiceHints = saved.hintsRevealed
                        isPracticeExhausted = saved.isPoolExhausted
                        isPracticeSmartReview = saved.isSmartReview
                        PracticeSessionCache.putPractice(
                            moduleKey,
                            PracticeSessionCache.CachedPractice(
                                difficultyFilter = saved.difficultyMode.toManualFilterOrNull(),
                                outcome = PracticeSessionOutcome(
                                    questions = saved.questions,
                                    isPoolExhausted = saved.isPoolExhausted,
                                    totalSeenInModule = practiceStats?.seenCount ?: 0,
                                    isSmartReviewActive = saved.isSmartReview
                                ),
                                selectedAnswers = saved.selectedAnswers,
                                hintsRevealed = saved.hintsRevealed,
                                difficultyMode = saved.difficultyMode
                            )
                        )
                    } else {
                        loadFreshPractice(adaptiveState)
                    }
                }
            }

            3 -> if (isPhase8 && quizQuestions.isEmpty()) {
                val savedQuiz = history.getSavedQuizSession(moduleKey)
                if (savedQuiz != null && savedQuiz.questions.isNotEmpty()) {
                    quizQuestions = savedQuiz.questions
                    quizAnswers = savedQuiz.answers
                    quizSubmitted = savedQuiz.submitted
                    isQuizExhausted = savedQuiz.isPoolExhausted
                    isQuizSmartReview = savedQuiz.isSmartReview
                    PracticeSessionCache.putQuiz(
                        moduleKey,
                        PracticeSessionCache.CachedQuiz(
                            outcome = PracticeSessionOutcome(
                                questions = savedQuiz.questions,
                                isPoolExhausted = savedQuiz.isPoolExhausted,
                                totalSeenInModule = practiceStats?.quizSeenCount ?: 0,
                                isSmartReviewActive = savedQuiz.isSmartReview
                            ),
                            answers = savedQuiz.answers,
                            submitted = savedQuiz.submitted
                        )
                    )
                } else {
                    loadFreshQuiz()
                }
            }
        }
    }

    val lifecycleOwner = LocalLifecycleOwner.current
    DisposableEffect(lifecycleOwner, moduleKey) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                scope.launch {
                    mistakeCount = history.getMistakes().size
                    totalXp = history.getTotalXp()
                    practiceStats = history.getStats(moduleKey)
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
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
                            val activeLessonIdx = activeLessonId?.let { id ->
                                module.lessons.indexOfFirst { it.id == id }.takeIf { it >= 0 }
                            }
                            if (activeLessonIdx != null) {
                                val activeLesson = module.lessons[activeLessonIdx]
                                val matchedExample = module.workedExamples.getOrNull(
                                    activeLessonIdx.coerceAtMost((module.workedExamples.size - 1).coerceAtLeast(0))
                                )
                                item(key = "active_lesson_step_${activeLesson.id}") {
                                    LessonStepViewerCard(
                                        lessonIndex = activeLessonIdx,
                                        lessonCount = module.lessons.size,
                                        lesson = activeLesson,
                                        workedExample = matchedExample,
                                        templates = templates,
                                        isStudied = activeLesson.id in studiedLessonIds,
                                        hasNextLesson = activeLessonIdx < module.lessons.lastIndex,
                                        onMarkStudied = { nextStudied ->
                                            scope.launch {
                                                history.toggleLessonStudied(moduleKey, activeLesson.id, nextStudied)
                                                studiedLessonIds = history.getStudiedLessonIds(moduleKey)
                                                practiceStats = history.getStats(moduleKey)
                                                totalXp = history.getTotalXp()
                                            }
                                        },
                                        onClose = {
                                            activeLessonId = null
                                            scope.launch { onLessonOpened?.invoke(null) }
                                        },
                                        onNextLesson = {
                                            val next = module.lessons.getOrNull(activeLessonIdx + 1)
                                            activeLessonId = next?.id
                                            scope.launch { onLessonOpened?.invoke(next?.id) }
                                        },
                                        enableReadAloud = module.id.isPrimaryKidsModule
                                    )
                                }
                            } else {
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
                                        val statsSnapshot = practiceStats ?: ModulePracticeStats(moduleKey)
                                        val progressFraction = SectionProgressCalculator.sectionProgress(
                                            sectionId = sectionId,
                                            stats = statsSnapshot
                                        )
                                        ModuleContentSummaryBar(
                                            lessonCount = module.lessons.size,
                                            studiedLessonCount = studiedLessonIds.size,
                                            exampleCount = module.workedExamples.size,
                                            templateCount = templates.size,
                                            progressFraction = progressFraction
                                        )
                                    }
                                }
                                itemsIndexed(module.lessons, key = { _, l -> l.id }) { idx, lesson ->
                                    LessonPathNodeCard(
                                        index = idx,
                                        lesson = lesson,
                                        isStudied = lesson.id in studiedLessonIds,
                                        onOpenLesson = {
                                            activeLessonId = lesson.id
                                            scope.launch { onLessonOpened?.invoke(lesson.id) }
                                        }
                                    )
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
                        }

                        1 -> {
                            item(key = "interactive_tool") {
                                when (module.id) {
                                    LearningModuleId.FRACTIONS -> Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                                        FractionsToolCard()
                                        FractionExtraTools()
                                    }
                                    LearningModuleId.DECIMALS -> Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                                        DecimalsToolCard()
                                        DecimalExtraTools()
                                    }
                                    LearningModuleId.RATIO -> Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                                        RatioToolCard()
                                        RatioExtraTools()
                                    }
                                    LearningModuleId.PERCENTAGE -> Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                                        PercentageToolCard()
                                        PercentageExtraTools()
                                    }
                                    LearningModuleId.POWERS_ROOTS -> PowersRootsToolCard()
                                    LearningModuleId.INTEGERS_RATIONALS -> IntegersRationalsToolCard()
                                    LearningModuleId.ALGEBRA_EQUATIONS -> Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                                        AlgebraEquationsToolCard()
                                        AlgebraExtraTools()
                                    }
                                    LearningModuleId.PATTERNS_SEQUENCES -> Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                                        PatternsSequencesToolCard()
                                        PatternsExtraTools()
                                    }
                                    LearningModuleId.LINES_ANGLES_TRIANGLES -> Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                                        LinesAnglesTrianglesToolCard()
                                        LinesAnglesExtraTools()
                                    }
                                    LearningModuleId.COORDINATE_GRAPHS -> Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                                        CoordinateGraphsToolCard()
                                        CoordinateGraphsExtraTools()
                                    }
                                    LearningModuleId.STATISTICS_PROBABILITY -> Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                                        StatisticsProbabilityToolCard()
                                        StatisticsProbabilityExtraTools()
                                    }
                                    LearningModuleId.SETS_NUMBER_SYSTEMS -> Column(verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                                        SetsNumberSystemsToolCard()
                                        SetsNumberSystemsExtraTools()
                                    }
                                    LearningModuleId.PRIMARY_COUNTING_100 -> PrimaryP1CountingTools()
                                    LearningModuleId.PRIMARY_ADD_SUB -> PrimaryP2AddSubTools()
                                    LearningModuleId.PRIMARY_MULT_DIV -> PrimaryP3MultDivTools()
                                    LearningModuleId.PRIMARY_CLOCK_TIME_CALENDAR -> PrimaryP4ClockTools()
                                    LearningModuleId.PRIMARY_MONEY_SHOPPING -> PrimaryP5MoneyTools()
                                    LearningModuleId.PRIMARY_SHAPES_SYMMETRY -> PrimaryP6ShapesTools()
                                    LearningModuleId.PRIMARY_MEASUREMENT_UNITS -> PrimaryP7MeasurementTools()
                                    LearningModuleId.PRIMARY_PERIMETER_AREA_VOLUME -> PrimaryP8AreaVolumeTools()
                                    LearningModuleId.PRIMARY_ROUNDING_ESTIMATION -> PrimaryP9RoundingTools()
                                    LearningModuleId.PRIMARY_CHARTS_DATA -> PrimaryP10ChartsTools()
                                    LearningModuleId.PRIMARY_PATTERNS -> PrimaryP11PatternsTools()
                                    LearningModuleId.PRIMARY_PROBLEM_SOLVING -> PrimaryP12ProblemSolvingTools()
                                    LearningModuleId.MIDDLE_VECTORS -> MiddleM1VectorsTools()
                                    LearningModuleId.MIDDLE_CONGRUENCE_SIMILARITY -> MiddleM2CongruenceTools()
                                    LearningModuleId.MIDDLE_POLYGONS_ANGLES -> MiddleM3PolygonsTools()
                                    LearningModuleId.MIDDLE_CIRCLE_ANGLES -> MiddleM4CircleTools()
                                    LearningModuleId.MIDDLE_SOLID_VOLUME_SURFACE -> MiddleM5SolidTools()
                                    LearningModuleId.MIDDLE_ALGEBRA_IDENTITIES -> MiddleM6IdentitiesTools()
                                    LearningModuleId.MIDDLE_ALGEBRAIC_FRACTIONS -> MiddleM7AlgebraicFractionsTools()
                                    LearningModuleId.MIDDLE_INEQUALITIES_INTERVALS -> MiddleM8InequalitiesTools()
                                    LearningModuleId.MIDDLE_LINEAR_SYSTEMS -> MiddleM9SystemsTools()
                                    LearningModuleId.MIDDLE_ROOTS_RATIONAL_POWERS -> MiddleM10RootsTools()
                                    LearningModuleId.MIDDLE_IRRATIONAL_REALS -> MiddleM11RealsTools()
                                    LearningModuleId.MIDDLE_GEOMETRIC_PROOF -> MiddleM12ProofTools()
                                    LearningModuleId.MIDDLE_FUNCTIONS_GRAPHS -> MiddleFnFunctionsTools()
                                    LearningModuleId.PRIMARY_FRACTIONS_BEGINNERS -> GapFillG1FractionsTools()
                                    LearningModuleId.PRIMARY_VOLUME_UNIT_CUBES -> GapFillG2VolumeTools()
                                    LearningModuleId.MIDDLE_PROBLEM_SOLVING_REASONING -> GapFillG3ReasoningTools()
                                    LearningModuleId.MIDDLE_TRANSFORMATIONS -> GapFillG4TransformationsTools()
                                    LearningModuleId.MIDDLE_COUNTING_PROB_EXT -> GapFillG5CountingTools()
                                }
                            }
                            item(key = "tool_remember") {
                                RememberNotesCard(module.rememberNotes)
                            }
                        }

                        2 -> {
                            item(key = "practice_controls") {
                                Phase8PracticeControlsCard(
                                    selectedDifficultyMode = adaptiveState.mode,
                                    adaptiveState = adaptiveState,
                                    stats = practiceStats,
                                    isGenerating = isGenerating,
                                    mistakeCount = mistakeCount,
                                    totalXp = totalXp,
                                    onDifficultyModeChange = { nextMode ->
                                        scope.launch {
                                            val updated = history.setDifficultyMode(moduleKey, nextMode)
                                            adaptiveState = updated
                                            loadFreshPractice(updated)
                                        }
                                    },
                                    onGenerateFresh = { loadFreshPractice(adaptiveState) },
                                    onClearHistory = {
                                        scope.launch {
                                            history.clearModuleHistory(moduleKey)
                                            PracticeSessionCache.clearPractice(moduleKey)
                                            adaptiveState = history.getAdaptiveState(moduleKey)
                                            practiceStats = history.getStats(moduleKey)
                                            isPracticeExhausted = false
                                            isPracticeSmartReview = false
                                            loadFreshPractice(adaptiveState)
                                        }
                                    },
                                    onOpenMistakeNotebook = { AppNavigator.openMistakeNotebook(context) }
                                )
                            }
                            if (isPracticeExhausted) {
                                item(key = "practice_exhausted") {
                                    PoolExhaustedBanner(
                                        seenCount = practiceStats?.seenCount ?: 0,
                                        hasDifficultyFilter = adaptiveState.mode != DifficultyMode.ALL,
                                        isSmartReviewActive = isPracticeSmartReview,
                                        onSwitchToAllDifficulties = {
                                            scope.launch {
                                                val updated = history.setDifficultyMode(moduleKey, DifficultyMode.ALL)
                                                adaptiveState = updated
                                                loadFreshPractice(updated)
                                            }
                                        },
                                        onResetHistory = {
                                            scope.launch {
                                                history.clearModuleHistory(moduleKey)
                                                PracticeSessionCache.clearPractice(moduleKey)
                                                adaptiveState = history.getAdaptiveState(moduleKey)
                                                practiceStats = history.getStats(moduleKey)
                                                isPracticeExhausted = false
                                                isPracticeSmartReview = false
                                                loadFreshPractice(adaptiveState)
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
                                    revealedHintStage = practiceHints[q.id] ?: 0,
                                    onHintStageChanged = { stage ->
                                        val nextHints = practiceHints + (q.id to stage)
                                        practiceHints = nextHints
                                        PracticeSessionCache.recordHintRevealed(moduleKey, q.id, stage)
                                        scope.launch {
                                            persistPracticeSession(
                                                mode = adaptiveState.mode,
                                                level = adaptiveState.currentLevel,
                                                qs = practiceQuestions,
                                                answers = practiceAnswers,
                                                hints = nextHints,
                                                exhausted = isPracticeExhausted,
                                                smartReview = isPracticeSmartReview
                                            )
                                        }
                                    },
                                    onOptionSelected = { optIdx, isCorrect ->
                                        val nextAnswers = practiceAnswers + (q.id to optIdx)
                                        practiceAnswers = nextAnswers
                                        PracticeSessionCache.recordPracticeAnswer(moduleKey, q.id, optIdx)
                                        val usedHints = practiceHints[q.id] ?: 0
                                        scope.launch {
                                            val result = history.recordQuestionAnswered(
                                                moduleKey = moduleKey,
                                                question = q,
                                                selectedOptionIndex = optIdx,
                                                isCorrect = isCorrect,
                                                hintsUsed = usedHints,
                                                pool = PracticePool.PRACTICE
                                            )
                                            adaptiveState = result.adaptiveState
                                            totalXp = result.totalXp
                                            practiceStats = history.getStats(moduleKey)
                                            mistakeCount = history.getMistakes().size
                                            persistPracticeSession(
                                                mode = result.adaptiveState.mode,
                                                level = result.adaptiveState.currentLevel,
                                                qs = practiceQuestions,
                                                answers = nextAnswers,
                                                hints = practiceHints,
                                                exhausted = isPracticeExhausted,
                                                smartReview = isPracticeSmartReview
                                            )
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
                                            scope.launch {
                                                val result = history.recordQuizSubmission(
                                                    moduleKey = moduleKey,
                                                    questions = quizQuestions,
                                                    answers = quizAnswers
                                                )
                                                totalXp = result.totalXp
                                                practiceStats = history.getStats(moduleKey)
                                                mistakeCount = history.getMistakes().size
                                                persistQuizSession(
                                                    qs = quizQuestions,
                                                    answers = quizAnswers,
                                                    submitted = true,
                                                    exhausted = isQuizExhausted,
                                                    smartReview = isQuizSmartReview
                                                )
                                            }
                                        },
                                        onStartNewQuiz = { loadFreshQuiz() }
                                    )
                                }
                                if (isQuizExhausted) {
                                    item(key = "quiz_exhausted") {
                                        PoolExhaustedBanner(
                                            seenCount = practiceStats?.quizSeenCount ?: 0,
                                            hasDifficultyFilter = false,
                                            isSmartReviewActive = isQuizSmartReview,
                                            onSwitchToAllDifficulties = {},
                                            onResetHistory = {
                                                scope.launch {
                                                    history.clearModuleHistory(moduleKey)
                                                    PracticeSessionCache.clearQuiz(moduleKey)
                                                    practiceStats = history.getStats(moduleKey)
                                                    isQuizExhausted = false
                                                    isQuizSmartReview = false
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
                                            scope.launch {
                                                persistQuizSession(
                                                    qs = quizQuestions,
                                                    answers = next,
                                                    submitted = quizSubmitted,
                                                    exhausted = isQuizExhausted,
                                                    smartReview = isQuizSmartReview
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

private fun sectionIdForModule(moduleId: LearningModuleId): SectionId = when (moduleId) {
    LearningModuleId.FRACTIONS -> SectionId.LEVEL_17
    LearningModuleId.DECIMALS -> SectionId.LEVEL_18
    LearningModuleId.RATIO -> SectionId.LEVEL_19
    LearningModuleId.PERCENTAGE -> SectionId.LEVEL_20
    LearningModuleId.POWERS_ROOTS -> SectionId.LEVEL_21
    LearningModuleId.INTEGERS_RATIONALS -> SectionId.LEVEL_22
    LearningModuleId.ALGEBRA_EQUATIONS -> SectionId.LEVEL_23
    LearningModuleId.PATTERNS_SEQUENCES -> SectionId.LEVEL_24
    LearningModuleId.LINES_ANGLES_TRIANGLES -> SectionId.LEVEL_25
    LearningModuleId.COORDINATE_GRAPHS -> SectionId.LEVEL_26
    LearningModuleId.STATISTICS_PROBABILITY -> SectionId.LEVEL_27
    LearningModuleId.SETS_NUMBER_SYSTEMS -> SectionId.LEVEL_28
    LearningModuleId.PRIMARY_COUNTING_100 -> SectionId.LEVEL_29
    LearningModuleId.PRIMARY_ADD_SUB -> SectionId.LEVEL_30
    LearningModuleId.PRIMARY_MULT_DIV -> SectionId.LEVEL_31
    LearningModuleId.PRIMARY_CLOCK_TIME_CALENDAR -> SectionId.LEVEL_32
    LearningModuleId.PRIMARY_MONEY_SHOPPING -> SectionId.LEVEL_33
    LearningModuleId.PRIMARY_SHAPES_SYMMETRY -> SectionId.LEVEL_34
    LearningModuleId.PRIMARY_MEASUREMENT_UNITS -> SectionId.LEVEL_35
    LearningModuleId.PRIMARY_PERIMETER_AREA_VOLUME -> SectionId.LEVEL_36
    LearningModuleId.PRIMARY_ROUNDING_ESTIMATION -> SectionId.LEVEL_37
    LearningModuleId.PRIMARY_CHARTS_DATA -> SectionId.LEVEL_38
    LearningModuleId.PRIMARY_PATTERNS -> SectionId.LEVEL_39
    LearningModuleId.PRIMARY_PROBLEM_SOLVING -> SectionId.LEVEL_40
    LearningModuleId.MIDDLE_VECTORS -> SectionId.LEVEL_41
    LearningModuleId.MIDDLE_CONGRUENCE_SIMILARITY -> SectionId.LEVEL_42
    LearningModuleId.MIDDLE_POLYGONS_ANGLES -> SectionId.LEVEL_43
    LearningModuleId.MIDDLE_CIRCLE_ANGLES -> SectionId.LEVEL_44
    LearningModuleId.MIDDLE_SOLID_VOLUME_SURFACE -> SectionId.LEVEL_45
    LearningModuleId.MIDDLE_ALGEBRA_IDENTITIES -> SectionId.LEVEL_46
    LearningModuleId.MIDDLE_ALGEBRAIC_FRACTIONS -> SectionId.LEVEL_47
    LearningModuleId.MIDDLE_INEQUALITIES_INTERVALS -> SectionId.LEVEL_48
    LearningModuleId.MIDDLE_LINEAR_SYSTEMS -> SectionId.LEVEL_49
    LearningModuleId.MIDDLE_ROOTS_RATIONAL_POWERS -> SectionId.LEVEL_50
    LearningModuleId.MIDDLE_IRRATIONAL_REALS -> SectionId.LEVEL_51
    LearningModuleId.MIDDLE_GEOMETRIC_PROOF -> SectionId.LEVEL_52
    LearningModuleId.MIDDLE_FUNCTIONS_GRAPHS -> SectionId.LEVEL_53
    LearningModuleId.PRIMARY_FRACTIONS_BEGINNERS -> SectionId.LEVEL_54
    LearningModuleId.PRIMARY_VOLUME_UNIT_CUBES -> SectionId.LEVEL_55
    LearningModuleId.MIDDLE_PROBLEM_SOLVING_REASONING -> SectionId.LEVEL_56
    LearningModuleId.MIDDLE_TRANSFORMATIONS -> SectionId.LEVEL_57
    LearningModuleId.MIDDLE_COUNTING_PROB_EXT -> SectionId.LEVEL_58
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
    studiedLessonCount: Int,
    exampleCount: Int,
    templateCount: Int,
    progressFraction: Float
) {
    val numberStyle = LocalNumberStyle.current
    val pct = SectionProgressCalculator.toPercent(progressFraction)
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = NumberFormatter.formatDigits(
                    "$studiedLessonCount از $lessonCount درس مطالعه‌شده  •  $exampleCount مثال  •  $templateCount الگو",
                    numberStyle
                ),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = NumberFormatter.formatDigits("$pct٪ پیشرفت", numberStyle),
                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                color = MaterialTheme.colorScheme.primary
            )
        }
        LinearProgressIndicator(
            progress = { progressFraction.coerceIn(0f, 1f) },
            modifier = Modifier
                .fillMaxWidth()
                .testTag("module_real_progress_bar")
        )
    }
}
