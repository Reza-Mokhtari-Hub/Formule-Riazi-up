package com.r.m.f.r.feature.home

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.r.m.f.r.BuildConfig
import com.r.m.f.r.core.practice.DataStorePracticeHistoryBackend
import com.r.m.f.r.core.settings.SettingsRepository
import com.r.m.f.r.core.theme.FormulaRiaziTheme
import com.r.m.f.r.feature.onboarding.OnboardingScreen
import com.r.m.f.r.navigation.AppNavigator
import kotlinx.coroutines.launch

class HomeActivity : ComponentActivity() {

    private val viewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        val settingsRepository = SettingsRepository.getInstance(this)
        splashScreen.setKeepOnScreenCondition { false }

        enableEdgeToEdge()

        setContent {
            val appSettings by settingsRepository.settings.collectAsStateWithLifecycle()
            val isLoaded by settingsRepository.isLoaded.collectAsStateWithLifecycle()
            val historyBackend = remember { DataStorePracticeHistoryBackend.getInstance(this) }
            val lifecycleOwner = LocalLifecycleOwner.current
            val scope = rememberCoroutineScope()
            var showLoadingSplash by rememberSaveable { mutableStateOf(true) }

            LaunchedEffect(appSettings) {
                viewModel.syncProfile(appSettings)
            }

            LaunchedEffect(Unit) {
                viewModel.refreshProgressSummary(historyBackend)
            }

            DisposableEffect(lifecycleOwner) {
                val observer = LifecycleEventObserver { _, event ->
                    if (event == Lifecycle.Event.ON_RESUME) {
                        viewModel.refreshProgressSummary(historyBackend)
                    }
                }
                lifecycleOwner.lifecycle.addObserver(observer)
                onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
            }

            FormulaRiaziTheme(appSettings = appSettings) {
                Box(modifier = Modifier.fillMaxSize()) {
                    if (isLoaded && !appSettings.onboardingCompleted) {
                        OnboardingScreen(
                            initialGrade = appSettings.studentGrade,
                            initialNickname = appSettings.studentNickname,
                            initialDailyGoal = appSettings.dailyGoal,
                            onComplete = { grade, nickname, goal ->
                                scope.launch {
                                    settingsRepository.completeOnboarding(grade, nickname, goal)
                                    viewModel.onGradeFilterChange(GradeFilter.MyGrade)
                                }
                            },
                            onSkip = {
                                scope.launch {
                                    settingsRepository.skipOnboarding()
                                }
                            }
                        )
                    } else if (isLoaded) {
                        val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                        val versionName = BuildConfig.VERSION_NAME

                        BackHandler(enabled = !showLoadingSplash) {
                            when {
                                uiState.isAboutVisible -> viewModel.hideAbout()
                                uiState.isExitDialogVisible -> viewModel.hideExitDialog()
                                uiState.isSearching -> viewModel.clearSearch()
                                uiState.hasActiveFilter -> viewModel.clearAllFilters()
                                else -> viewModel.showExitDialog()
                            }
                        }

                        HomeScreen(
                            uiState = uiState,
                            versionName = versionName,
                            onSearchQueryChange = viewModel::onSearchQueryChange,
                            onClearSearch = viewModel::clearSearch,
                            onGradeFilterChange = viewModel::onGradeFilterChange,
                            onCategoryFilterChange = viewModel::onCategoryFilterChange,
                            onClearAllFilters = viewModel::clearAllFilters,
                            onSectionClick = { sectionId ->
                                scope.launch {
                                    settingsRepository.recordLastOpened(sectionId.name, null)
                                }
                                AppNavigator.openSection(this@HomeActivity, sectionId)
                            },
                            onLessonHitClick = { hit ->
                                scope.launch {
                                    settingsRepository.recordLastOpened(hit.sectionId.name, hit.lessonId)
                                }
                                AppNavigator.openSection(this@HomeActivity, hit.sectionId, hit.lessonId)
                            },
                            onContinueClick = {
                                val section = uiState.lastOpenedSection ?: return@HomeScreen
                                AppNavigator.openSection(this@HomeActivity, section.id, uiState.lastOpenedLessonId)
                            },
                            onOpenMistakeNotebook = {
                                AppNavigator.openMistakeNotebook(this@HomeActivity)
                            },
                            onOpenSettings = {
                                AppNavigator.openSettings(this@HomeActivity)
                            },
                            onShowAbout = viewModel::showAbout,
                            onDismissAbout = viewModel::hideAbout,
                            onConfirmExit = { finish() },
                            onDismissExit = viewModel::hideExitDialog
                        )
                    }

                    AnimatedVisibility(
                        visible = showLoadingSplash,
                        exit = fadeOut(animationSpec = tween(durationMillis = 420))
                    ) {
                        AppLoadingSplashScreen(
                            versionName = BuildConfig.VERSION_NAME,
                            isReadyToProceed = isLoaded,
                            onFinished = { showLoadingSplash = false }
                        )
                    }
                }
            }
        }
    }
}
