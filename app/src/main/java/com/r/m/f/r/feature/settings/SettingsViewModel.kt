package com.r.m.f.r.feature.settings

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.r.m.f.r.core.settings.AppSettings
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
    val settings: StateFlow<AppSettings> = repository.settings

    private val _showResetConfirm = MutableStateFlow(false)
    val showResetConfirm: StateFlow<Boolean> = _showResetConfirm.asStateFlow()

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

    fun showAboutDialog() {
        _showAbout.value = true
    }

    fun hideAboutDialog() {
        _showAbout.value = false
    }
}
