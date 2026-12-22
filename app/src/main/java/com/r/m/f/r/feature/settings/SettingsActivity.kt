package com.r.m.f.r.feature.settings

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.r.m.f.r.BuildConfig
import com.r.m.f.r.core.theme.FormulaRiaziTheme

class SettingsActivity : ComponentActivity() {

    private val viewModel: SettingsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val settings by viewModel.settings.collectAsStateWithLifecycle()
            val showResetConfirm by viewModel.showResetConfirm.collectAsStateWithLifecycle()
            val progressResetStep by viewModel.progressResetStep.collectAsStateWithLifecycle()
            val progressResetCompleted by viewModel.progressResetCompleted.collectAsStateWithLifecycle()
            val showAbout by viewModel.showAbout.collectAsStateWithLifecycle()
            val versionName = BuildConfig.VERSION_NAME

            FormulaRiaziTheme(appSettings = settings) {
                SettingsScreen(
                    settings = settings,
                    versionName = versionName,
                    showResetConfirm = showResetConfirm,
                    progressResetStep = progressResetStep,
                    progressResetCompleted = progressResetCompleted,
                    showAbout = showAbout,
                    onBackClick = { finish() },
                    onThemeModeChange = viewModel::setThemeMode,
                    onFontScaleChange = viewModel::setFontScale,
                    onNumberStyleChange = viewModel::setNumberStyle,
                    onDecimalSeparatorChange = viewModel::setDecimalSeparator,
                    onSoundEnabledChange = viewModel::setSoundEnabled,
                    onHapticsEnabledChange = viewModel::setHapticsEnabled,
                    onDailyGoalChange = viewModel::setDailyGoal,
                    onLargeButtonsModeChange = viewModel::setLargeButtonsMode,
                    onStudentGradeChange = viewModel::setStudentGrade,
                    onStudentNicknameChange = viewModel::setStudentNickname,
                    onRequestReset = viewModel::requestReset,
                    onConfirmReset = viewModel::confirmReset,
                    onDismissReset = viewModel::dismissReset,
                    onRequestProgressReset = viewModel::requestProgressReset,
                    onAdvanceProgressReset = viewModel::advanceProgressResetToFinalStep,
                    onConfirmProgressReset = viewModel::confirmProgressReset,
                    onDismissProgressReset = viewModel::dismissProgressReset,
                    onDismissProgressResetCompleted = viewModel::dismissProgressResetCompleted,
                    onShowAbout = viewModel::showAboutDialog,
                    onDismissAbout = viewModel::hideAboutDialog
                )
            }
        }
    }
}
