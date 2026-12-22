package com.r.m.f.r.core.settings

import android.content.Context
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatDelegate
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.IOException

private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "formula_riazi_settings"
)

/**
 * Pure key-value codec shared between the startup SharedPreferences mirror
 * and Preferences DataStore so cold start reads never block the Main thread.
 */
internal object SettingsCodec {
    const val KEY_THEME_MODE_NAME = "theme_mode"
    const val KEY_FONT_SCALE_NAME = "font_scale"
    const val KEY_NUMBER_STYLE_NAME = "number_style"
    const val KEY_DECIMAL_SEP_NAME = "decimal_separator"
    const val KEY_SOUND_ENABLED_NAME = "sound_enabled"
    const val KEY_HAPTICS_ENABLED_NAME = "haptics_enabled"
    const val KEY_DAILY_GOAL_NAME = "daily_goal"
    const val KEY_LARGE_BUTTONS_NAME = "large_buttons_mode"
    const val KEY_STUDENT_GRADE_NAME = "student_grade"
    const val KEY_STUDENT_NICKNAME_NAME = "student_nickname"
    const val KEY_ONBOARDING_DONE_NAME = "onboarding_completed"
    const val KEY_LAST_SECTION_ID_NAME = "last_opened_section_id"
    const val KEY_LAST_LESSON_ID_NAME = "last_opened_lesson_id"

    fun decode(
        themeKey: String?,
        fontKey: String?,
        numberKey: String?,
        decimalSepKey: String? = null,
        soundEnabled: Boolean? = null,
        hapticsEnabled: Boolean? = null,
        dailyGoal: Int? = null,
        largeButtonsMode: Boolean? = null,
        studentGrade: Int? = null,
        studentNickname: String? = null,
        onboardingCompleted: Boolean? = null,
        lastOpenedSectionId: String? = null,
        lastOpenedLessonId: String? = null
    ): AppSettings = AppSettings(
        themeMode = ThemeMode.fromKey(themeKey),
        fontScale = FontScaleOption.fromKey(fontKey),
        numberStyle = NumberStyle.fromKey(numberKey),
        decimalSeparator = DecimalSeparator.fromKey(decimalSepKey),
        soundEnabled = soundEnabled ?: true,
        hapticsEnabled = hapticsEnabled ?: true,
        dailyGoal = (dailyGoal ?: 2).coerceIn(1, 3),
        largeButtonsMode = largeButtonsMode ?: false,
        studentGrade = (studentGrade ?: 4).coerceIn(1, 9),
        studentNickname = studentNickname?.trim().orEmpty().take(24),
        onboardingCompleted = onboardingCompleted ?: false,
        lastOpenedSectionId = lastOpenedSectionId?.takeIf { it.isNotBlank() },
        lastOpenedLessonId = lastOpenedLessonId?.takeIf { it.isNotBlank() }
    )
}

/**
 * Single offline source of truth for app settings & local student profile backed by
 * Preferences DataStore, paired with a lightweight SharedPreferences mirror for instant startup.
 */
class SettingsRepository private constructor(context: Context) {

    private val appContext = context.applicationContext
    private val dataStore = appContext.settingsDataStore
    private val startupMirror: SharedPreferences =
        appContext.getSharedPreferences(STARTUP_MIRROR_PREFS, Context.MODE_PRIVATE)
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private val _settings = MutableStateFlow(readMirrorSnapshot())
    val settings: StateFlow<AppSettings> = _settings.asStateFlow()

    private val _isLoaded = MutableStateFlow(false)
    val isLoaded: StateFlow<Boolean> = _isLoaded.asStateFlow()

    val currentSettings: AppSettings
        get() = _settings.value

    private val rawSettingsFlow = dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences()) else throw exception
        }
        .map { prefs ->
            SettingsCodec.decode(
                themeKey = prefs[KEY_THEME_MODE],
                fontKey = prefs[KEY_FONT_SCALE],
                numberKey = prefs[KEY_NUMBER_STYLE],
                decimalSepKey = prefs[KEY_DECIMAL_SEP],
                soundEnabled = prefs[KEY_SOUND_ENABLED],
                hapticsEnabled = prefs[KEY_HAPTICS_ENABLED],
                dailyGoal = prefs[KEY_DAILY_GOAL],
                largeButtonsMode = prefs[KEY_LARGE_BUTTONS],
                studentGrade = prefs[KEY_STUDENT_GRADE],
                studentNickname = prefs[KEY_STUDENT_NICKNAME],
                onboardingCompleted = prefs[KEY_ONBOARDING_DONE],
                lastOpenedSectionId = prefs[KEY_LAST_SECTION_ID],
                lastOpenedLessonId = prefs[KEY_LAST_LESSON_ID]
            )
        }

    init {
        applyNightMode(_settings.value.themeMode)

        scope.launch {
            rawSettingsFlow.collect { updated ->
                val themeChanged = _settings.value.themeMode != updated.themeMode
                _settings.value = updated
                writeMirrorSnapshot(updated)
                if (themeChanged) {
                    withContext(Dispatchers.Main.immediate) {
                        applyNightMode(updated.themeMode)
                    }
                }
                if (!_isLoaded.value) {
                    _isLoaded.value = true
                }
            }
        }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        updateLocalAndMirror(_settings.value.copy(themeMode = mode))
        applyNightMode(mode)
        dataStore.edit { it[KEY_THEME_MODE] = mode.key }
    }

    suspend fun setFontScale(option: FontScaleOption) {
        updateLocalAndMirror(_settings.value.copy(fontScale = option))
        dataStore.edit { it[KEY_FONT_SCALE] = option.key }
    }

    suspend fun setNumberStyle(style: NumberStyle) {
        updateLocalAndMirror(_settings.value.copy(numberStyle = style))
        dataStore.edit { it[KEY_NUMBER_STYLE] = style.key }
    }

    suspend fun setDecimalSeparator(separator: DecimalSeparator) {
        updateLocalAndMirror(_settings.value.copy(decimalSeparator = separator))
        dataStore.edit { it[KEY_DECIMAL_SEP] = separator.key }
    }

    suspend fun setSoundEnabled(enabled: Boolean) {
        updateLocalAndMirror(_settings.value.copy(soundEnabled = enabled))
        dataStore.edit { it[KEY_SOUND_ENABLED] = enabled }
    }

    suspend fun setHapticsEnabled(enabled: Boolean) {
        updateLocalAndMirror(_settings.value.copy(hapticsEnabled = enabled))
        dataStore.edit { it[KEY_HAPTICS_ENABLED] = enabled }
    }

    suspend fun setDailyGoal(goal: Int) {
        val safe = goal.coerceIn(1, 3)
        updateLocalAndMirror(_settings.value.copy(dailyGoal = safe))
        dataStore.edit { it[KEY_DAILY_GOAL] = safe }
    }

    suspend fun setLargeButtonsMode(enabled: Boolean) {
        updateLocalAndMirror(_settings.value.copy(largeButtonsMode = enabled))
        dataStore.edit { it[KEY_LARGE_BUTTONS] = enabled }
    }

    suspend fun setStudentGrade(grade: Int) {
        val safe = grade.coerceIn(1, 9)
        updateLocalAndMirror(_settings.value.copy(studentGrade = safe))
        dataStore.edit { it[KEY_STUDENT_GRADE] = safe }
    }

    suspend fun setStudentNickname(nickname: String) {
        val safe = nickname.trim().take(24)
        updateLocalAndMirror(_settings.value.copy(studentNickname = safe))
        dataStore.edit { it[KEY_STUDENT_NICKNAME] = safe }
    }

    suspend fun completeOnboarding(grade: Int, nickname: String, dailyGoal: Int) {
        val safeGrade = grade.coerceIn(1, 9)
        val safeNick = nickname.trim().take(24)
        val safeGoal = dailyGoal.coerceIn(1, 3)
        updateLocalAndMirror(
            _settings.value.copy(
                studentGrade = safeGrade,
                studentNickname = safeNick,
                dailyGoal = safeGoal,
                onboardingCompleted = true
            )
        )
        dataStore.edit { prefs ->
            prefs[KEY_STUDENT_GRADE] = safeGrade
            prefs[KEY_STUDENT_NICKNAME] = safeNick
            prefs[KEY_DAILY_GOAL] = safeGoal
            prefs[KEY_ONBOARDING_DONE] = true
        }
    }

    suspend fun skipOnboarding() {
        updateLocalAndMirror(_settings.value.copy(onboardingCompleted = true))
        dataStore.edit { it[KEY_ONBOARDING_DONE] = true }
    }

    suspend fun recordLastOpened(sectionIdWire: String, lessonId: String? = null) {
        updateLocalAndMirror(
            _settings.value.copy(
                lastOpenedSectionId = sectionIdWire,
                lastOpenedLessonId = lessonId
            )
        )
        dataStore.edit { prefs ->
            prefs[KEY_LAST_SECTION_ID] = sectionIdWire
            if (lessonId.isNullOrBlank()) {
                prefs.remove(KEY_LAST_LESSON_ID)
            } else {
                prefs[KEY_LAST_LESSON_ID] = lessonId
            }
        }
    }

    suspend fun clearLastOpened() {
        updateLocalAndMirror(_settings.value.copy(lastOpenedSectionId = null, lastOpenedLessonId = null))
        dataStore.edit { prefs ->
            prefs.remove(KEY_LAST_SECTION_ID)
            prefs.remove(KEY_LAST_LESSON_ID)
        }
    }

    suspend fun resetToDefaults() {
        val keepProfile = _settings.value
        val defaults = AppSettings(
            studentGrade = keepProfile.studentGrade,
            studentNickname = keepProfile.studentNickname,
            onboardingCompleted = keepProfile.onboardingCompleted,
            lastOpenedSectionId = keepProfile.lastOpenedSectionId,
            lastOpenedLessonId = keepProfile.lastOpenedLessonId
        )
        updateLocalAndMirror(defaults)
        applyNightMode(defaults.themeMode)
        dataStore.edit { prefs ->
            prefs[KEY_THEME_MODE] = defaults.themeMode.key
            prefs[KEY_FONT_SCALE] = defaults.fontScale.key
            prefs[KEY_NUMBER_STYLE] = defaults.numberStyle.key
            prefs[KEY_DECIMAL_SEP] = defaults.decimalSeparator.key
            prefs[KEY_SOUND_ENABLED] = defaults.soundEnabled
            prefs[KEY_HAPTICS_ENABLED] = defaults.hapticsEnabled
            prefs[KEY_DAILY_GOAL] = defaults.dailyGoal
            prefs[KEY_LARGE_BUTTONS] = defaults.largeButtonsMode
        }
    }

    private fun updateLocalAndMirror(updated: AppSettings) {
        _settings.value = updated
        writeMirrorSnapshot(updated)
    }

    private fun readMirrorSnapshot(): AppSettings =
        SettingsCodec.decode(
            themeKey = startupMirror.getString(SettingsCodec.KEY_THEME_MODE_NAME, null),
            fontKey = startupMirror.getString(SettingsCodec.KEY_FONT_SCALE_NAME, null),
            numberKey = startupMirror.getString(SettingsCodec.KEY_NUMBER_STYLE_NAME, null),
            decimalSepKey = startupMirror.getString(SettingsCodec.KEY_DECIMAL_SEP_NAME, null),
            soundEnabled = if (startupMirror.contains(SettingsCodec.KEY_SOUND_ENABLED_NAME)) {
                startupMirror.getBoolean(SettingsCodec.KEY_SOUND_ENABLED_NAME, true)
            } else null,
            hapticsEnabled = if (startupMirror.contains(SettingsCodec.KEY_HAPTICS_ENABLED_NAME)) {
                startupMirror.getBoolean(SettingsCodec.KEY_HAPTICS_ENABLED_NAME, true)
            } else null,
            dailyGoal = if (startupMirror.contains(SettingsCodec.KEY_DAILY_GOAL_NAME)) {
                startupMirror.getInt(SettingsCodec.KEY_DAILY_GOAL_NAME, 2)
            } else null,
            largeButtonsMode = if (startupMirror.contains(SettingsCodec.KEY_LARGE_BUTTONS_NAME)) {
                startupMirror.getBoolean(SettingsCodec.KEY_LARGE_BUTTONS_NAME, false)
            } else null,
            studentGrade = if (startupMirror.contains(SettingsCodec.KEY_STUDENT_GRADE_NAME)) {
                startupMirror.getInt(SettingsCodec.KEY_STUDENT_GRADE_NAME, 4)
            } else null,
            studentNickname = startupMirror.getString(SettingsCodec.KEY_STUDENT_NICKNAME_NAME, null),
            onboardingCompleted = if (startupMirror.contains(SettingsCodec.KEY_ONBOARDING_DONE_NAME)) {
                startupMirror.getBoolean(SettingsCodec.KEY_ONBOARDING_DONE_NAME, false)
            } else null,
            lastOpenedSectionId = startupMirror.getString(SettingsCodec.KEY_LAST_SECTION_ID_NAME, null),
            lastOpenedLessonId = startupMirror.getString(SettingsCodec.KEY_LAST_LESSON_ID_NAME, null)
        )

    private fun writeMirrorSnapshot(settings: AppSettings) {
        startupMirror.edit()
            .putString(SettingsCodec.KEY_THEME_MODE_NAME, settings.themeMode.key)
            .putString(SettingsCodec.KEY_FONT_SCALE_NAME, settings.fontScale.key)
            .putString(SettingsCodec.KEY_NUMBER_STYLE_NAME, settings.numberStyle.key)
            .putString(SettingsCodec.KEY_DECIMAL_SEP_NAME, settings.decimalSeparator.key)
            .putBoolean(SettingsCodec.KEY_SOUND_ENABLED_NAME, settings.soundEnabled)
            .putBoolean(SettingsCodec.KEY_HAPTICS_ENABLED_NAME, settings.hapticsEnabled)
            .putInt(SettingsCodec.KEY_DAILY_GOAL_NAME, settings.dailyGoal)
            .putBoolean(SettingsCodec.KEY_LARGE_BUTTONS_NAME, settings.largeButtonsMode)
            .putInt(SettingsCodec.KEY_STUDENT_GRADE_NAME, settings.studentGrade)
            .putString(SettingsCodec.KEY_STUDENT_NICKNAME_NAME, settings.studentNickname)
            .putBoolean(SettingsCodec.KEY_ONBOARDING_DONE_NAME, settings.onboardingCompleted)
            .putString(SettingsCodec.KEY_LAST_SECTION_ID_NAME, settings.lastOpenedSectionId)
            .putString(SettingsCodec.KEY_LAST_LESSON_ID_NAME, settings.lastOpenedLessonId)
            .apply()
    }

    private fun applyNightMode(mode: ThemeMode) {
        val target = mode.toNightMode()
        if (AppCompatDelegate.getDefaultNightMode() != target) {
            AppCompatDelegate.setDefaultNightMode(target)
        }
    }

    companion object {
        internal const val STARTUP_MIRROR_PREFS = "formula_riazi_startup_prefs"
        private val KEY_THEME_MODE = stringPreferencesKey(SettingsCodec.KEY_THEME_MODE_NAME)
        private val KEY_FONT_SCALE = stringPreferencesKey(SettingsCodec.KEY_FONT_SCALE_NAME)
        private val KEY_NUMBER_STYLE = stringPreferencesKey(SettingsCodec.KEY_NUMBER_STYLE_NAME)
        private val KEY_DECIMAL_SEP = stringPreferencesKey(SettingsCodec.KEY_DECIMAL_SEP_NAME)
        private val KEY_SOUND_ENABLED = booleanPreferencesKey(SettingsCodec.KEY_SOUND_ENABLED_NAME)
        private val KEY_HAPTICS_ENABLED = booleanPreferencesKey(SettingsCodec.KEY_HAPTICS_ENABLED_NAME)
        private val KEY_DAILY_GOAL = intPreferencesKey(SettingsCodec.KEY_DAILY_GOAL_NAME)
        private val KEY_LARGE_BUTTONS = booleanPreferencesKey(SettingsCodec.KEY_LARGE_BUTTONS_NAME)
        private val KEY_STUDENT_GRADE = intPreferencesKey(SettingsCodec.KEY_STUDENT_GRADE_NAME)
        private val KEY_STUDENT_NICKNAME = stringPreferencesKey(SettingsCodec.KEY_STUDENT_NICKNAME_NAME)
        private val KEY_ONBOARDING_DONE = booleanPreferencesKey(SettingsCodec.KEY_ONBOARDING_DONE_NAME)
        private val KEY_LAST_SECTION_ID = stringPreferencesKey(SettingsCodec.KEY_LAST_SECTION_ID_NAME)
        private val KEY_LAST_LESSON_ID = stringPreferencesKey(SettingsCodec.KEY_LAST_LESSON_ID_NAME)

        @Volatile
        private var instance: SettingsRepository? = null

        fun getInstance(context: Context): SettingsRepository {
            return instance ?: synchronized(this) {
                instance ?: SettingsRepository(context).also { instance = it }
            }
        }
    }
}
