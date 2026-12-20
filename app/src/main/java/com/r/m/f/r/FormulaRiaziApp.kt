package com.r.m.f.r

import android.app.Application
import android.content.res.Configuration
import com.r.m.f.r.core.settings.SettingsRepository

class FormulaRiaziApp : Application() {

    override fun onCreate() {
        super.onCreate()
        // Capture unmodified Android system accessibility font scale once.
        systemBaseFontScale = resources.configuration.fontScale
        // Initialize DataStore settings early so night mode is applied before first frame.
        SettingsRepository.getInstance(this)
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        if (newConfig.fontScale > 0f) {
            systemBaseFontScale = newConfig.fontScale
        }
    }

    companion object {
        @Volatile
        var systemBaseFontScale: Float = 1.0f
            internal set
    }
}
