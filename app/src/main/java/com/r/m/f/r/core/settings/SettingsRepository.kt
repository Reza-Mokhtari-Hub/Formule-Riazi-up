package com.r.m.f.r.core.settings

import android.content.Context
import androidx.appcompat.app.AppCompatDelegate
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import java.io.IOException

private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "formula_riazi_settings"
)

/**
 * Single offline source of truth for app settings backed by Preferences DataStore.
 */
class SettingsRepository private constructor(context: Context) {

    private val appContext = context.applicationContext
    private val dataStore = appContext.settingsDataStore
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private val _settings = MutableStateFlow(AppSettings())
    val settings: StateFlow<AppSettings> = _settings.asStateFlow()

    val currentSettings: AppSettings
        get() = _settings.value

    private val rawSettingsFlow = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { prefs ->
            AppSettings(
                themeMode = ThemeMode.fromKey(prefs[KEY_THEME_MODE]),
                fontScale = FontScaleOption.fromKey(prefs[KEY_FONT_SCALE]),
                numberStyle = NumberStyle.fromKey(prefs[KEY_NUMBER_STYLE])
            )
        }

    init {
        // Load persisted preferences once synchronously during Application startup
        // to eliminate wrong-theme flash and keep legacy Activities in sync.
        val initial = runCatching {
            runBlocking(Dispatchers.IO) { rawSettingsFlow.first() }
        }.getOrDefault(AppSettings())
        _settings.value = initial
        applyNightMode(initial.themeMode)

        scope.launch {
            rawSettingsFlow.collect { updated ->
                _settings.value = updated
            }
        }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        _settings.value = _settings.value.copy(themeMode = mode)
        applyNightMode(mode)
        dataStore.edit { prefs ->
            prefs[KEY_THEME_MODE] = mode.key
        }
    }

    suspend fun setFontScale(option: FontScaleOption) {
        _settings.value = _settings.value.copy(fontScale = option)
        dataStore.edit { prefs ->
            prefs[KEY_FONT_SCALE] = option.key
        }
    }

    suspend fun setNumberStyle(style: NumberStyle) {
        _settings.value = _settings.value.copy(numberStyle = style)
        dataStore.edit { prefs ->
            prefs[KEY_NUMBER_STYLE] = style.key
        }
    }

    suspend fun resetToDefaults() {
        val defaults = AppSettings()
        _settings.value = defaults
        applyNightMode(defaults.themeMode)
        dataStore.edit { prefs ->
            prefs.clear()
        }
    }

    private fun applyNightMode(mode: ThemeMode) {
        val target = mode.toNightMode()
        if (AppCompatDelegate.getDefaultNightMode() != target) {
            AppCompatDelegate.setDefaultNightMode(target)
        }
    }

    companion object {
        private val KEY_THEME_MODE = stringPreferencesKey("theme_mode")
        private val KEY_FONT_SCALE = stringPreferencesKey("font_scale")
        private val KEY_NUMBER_STYLE = stringPreferencesKey("number_style")

        @Volatile
        private var instance: SettingsRepository? = null

        fun getInstance(context: Context): SettingsRepository {
            return instance ?: synchronized(this) {
                instance ?: SettingsRepository(context).also { instance = it }
            }
        }
    }
}
