package com.r.m.f.r.feature.settings

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.r.m.f.r.core.practice.DataStorePracticeHistoryBackend
import com.r.m.f.r.core.settings.AppSettings
import com.r.m.f.r.core.settings.DecimalSeparator
import com.r.m.f.r.core.settings.FontScaleOption
import com.r.m.f.r.core.settings.NumberStyle
import com.r.m.f.r.core.settings.SettingsRepository
import com.r.m.f.r.core.settings.ThemeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SettingsViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = SettingsRepository.getInstance(application)
    private val historyBackend = DataStorePracticeHistoryBackend.getInstance(application)
    val settings: StateFlow<AppSettings> = repository.settings

    private val _showResetConfirm = MutableStateFlow(false)
    val showResetConfirm: StateFlow<Boolean> = _showResetConfirm.asStateFlow()

    /**
     * Two-step progress reset state:
     * 0 = closed, 1 = first warning dialog, 2 = final confirmation dialog.
     */
    private val _progressResetStep = MutableStateFlow(0)
    val progressResetStep: StateFlow<Int> = _progressResetStep.asStateFlow()

    private val _progressResetCompleted = MutableStateFlow(false)
    val progressResetCompleted: StateFlow<Boolean> = _progressResetCompleted.asStateFlow()

    private val _showAbout = MutableStateFlow(false)
    val showAbout: StateFlow<Boolean> = _showAbout.asStateFlow()

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { repository.setThemeMode(mode) }
    }

    fun setFontScale(option: FontScaleOption) {
        viewModelScope.launch { repository.setFontScale(option) }
    }

    fun setNumberStyle(style: NumberStyle) {
        viewModelScope.launch { repository.setNumberStyle(style) }
    }

    fun setDecimalSeparator(separator: DecimalSeparator) {
        viewModelScope.launch { repository.setDecimalSeparator(separator) }
    }

    fun setSoundEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.setSoundEnabled(enabled) }
    }

    fun setHapticsEnabled(enabled: Boolean) {
        viewModelScope.launch { repository.setHapticsEnabled(enabled) }
    }

    fun setDailyGoal(goal: Int) {
        viewModelScope.launch { repository.setDailyGoal(goal) }
    }

    fun setLargeButtonsMode(enabled: Boolean) {
        viewModelScope.launch { repository.setLargeButtonsMode(enabled) }
    }

    fun setStudentGrade(grade: Int) {
        viewModelScope.launch { repository.setStudentGrade(grade) }
    }

    fun setStudentNickname(nickname: String) {
        viewModelScope.launch { repository.setStudentNickname(nickname) }
    }

    fun requestReset() {
        _showResetConfirm.value = true
    }

    fun dismissReset() {
        _showResetConfirm.value = false
    }

    fun confirmReset() {
        _showResetConfirm.value = false
        viewModelScope.launch { repository.resetToDefaults() }
    }

    fun requestProgressReset() {
        _progressResetCompleted.value = false
        _progressResetStep.value = 1
    }

    fun advanceProgressResetToFinalStep() {
        _progressResetStep.value = 2
    }

    fun dismissProgressReset() {
        _progressResetStep.value = 0
    }

    fun confirmProgressReset() {
        _progressResetStep.value = 0
        viewModelScope.launch {
            historyBackend.clearAllProgress()
            repository.clearLastOpened()
            _progressResetCompleted.value = true
        }
    }

    fun dismissProgressResetCompleted() {
        _progressResetCompleted.value = false
    }

    fun showAboutDialog() {
        _showAbout.value = true
    }

    fun hideAboutDialog() {
        _showAbout.value = false
    }
}
