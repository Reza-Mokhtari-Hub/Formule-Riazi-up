package com.r.m.f.r.feature.settings

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.r.m.f.r.R
import com.r.m.f.r.core.theme.FormulaRiaziTheme

class SettingsActivity : ComponentActivity() {

    private val viewModel: SettingsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            val settings by viewModel.settings.collectAsStateWithLifecycle()
            val showResetConfirm by viewModel.showResetConfirm.collectAsStateWithLifecycle()
            val showAbout by viewModel.showAbout.collectAsStateWithLifecycle()
            val versionName = stringResource(R.string.versionName)

            FormulaRiaziTheme(appSettings = settings) {
                SettingsScreen(
                    settings = settings,
                    versionName = versionName,
                    showResetConfirm = showResetConfirm,
                    showAbout = showAbout,
                    onBackClick = { finish() },
                    onThemeModeChange = viewModel::setThemeMode,
                    onFontScaleChange = viewModel::setFontScale,
                    onNumberStyleChange = viewModel::setNumberStyle,
                    onRequestReset = viewModel::requestReset,
                    onConfirmReset = viewModel::confirmReset,
                    onDismissReset = viewModel::dismissReset,
                    onShowAbout = viewModel::showAboutDialog,
                    onDismissAbout = viewModel::hideAboutDialog
                )
            }
        }
    }
}
