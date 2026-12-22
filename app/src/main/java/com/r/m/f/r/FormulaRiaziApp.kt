package com.r.m.f.r

import android.app.Application
import com.r.m.f.r.core.settings.SettingsRepository

class FormulaRiaziApp : Application() {

    override fun onCreate() {
        super.onCreate()
        // Initialize settings non-blockingly so the SharedPreferences mirror
        // applies night mode immediately while DataStore hydrates asynchronously.
        SettingsRepository.getInstance(this)
    }
}
