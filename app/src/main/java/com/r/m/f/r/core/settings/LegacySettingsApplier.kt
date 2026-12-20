package com.r.m.f.r.core.settings

import android.content.Context
import android.content.res.Configuration
import com.r.m.f.r.FormulaRiaziApp

/**
 * Shared helper for legacy Java/XML Activities so theme and app-level font scale
 * stay synchronized across Compose and XML screens without double-scaling.
 */
object LegacySettingsApplier {

    @JvmStatic
    fun currentFontScaleFactor(context: Context): Float {
        return SettingsRepository.getInstance(context).currentSettings.fontScale.factor
    }

    @JvmStatic
    fun currentFontScaleOption(context: Context): FontScaleOption {
        return SettingsRepository.getInstance(context).currentSettings.fontScale
    }

    @JvmStatic
    fun currentThemeMode(context: Context): ThemeMode {
        return SettingsRepository.getInstance(context).currentSettings.themeMode
    }

    /**
     * Wraps an Activity's base context with an app-level font scale multiplier
     * applied on top of the unmodified system accessibility fontScale.
     * Because the base system scale comes from FormulaRiaziApp's unmodified
     * Configuration, recreating the Activity never multiplies fontScale twice.
     */
    @JvmStatic
    fun wrapBaseContext(baseContext: Context): Context {
        val factor = runCatching {
            SettingsRepository.getInstance(baseContext).currentSettings.fontScale.factor
        }.getOrDefault(1.0f)

        val systemBaseScale = FormulaRiaziApp.systemBaseFontScale
            .takeIf { it > 0f }
            ?: baseContext.resources.configuration.fontScale

        val config = Configuration(baseContext.resources.configuration)
        config.fontScale = (systemBaseScale * factor).coerceIn(0.70f, 2.60f)
        return baseContext.createConfigurationContext(config)
    }

    @JvmStatic
    fun applyThemeModeIfNeeded(context: Context) {
        val mode = SettingsRepository.getInstance(context).currentSettings.themeMode
        val nightMode = mode.toNightMode()
        if (androidx.appcompat.app.AppCompatDelegate.getDefaultNightMode() != nightMode) {
            androidx.appcompat.app.AppCompatDelegate.setDefaultNightMode(nightMode)
        }
    }
}
