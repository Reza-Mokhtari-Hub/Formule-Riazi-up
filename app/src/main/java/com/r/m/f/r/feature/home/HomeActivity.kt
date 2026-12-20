package com.r.m.f.r.feature.home

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.r.m.f.r.R
import com.r.m.f.r.core.settings.SettingsRepository
import com.r.m.f.r.core.theme.FormulaRiaziTheme
import com.r.m.f.r.navigation.LegacyNavigator

class HomeActivity : ComponentActivity() {

    private val viewModel: HomeViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val settingsRepository = SettingsRepository.getInstance(this)

        setContent {
            val appSettings by settingsRepository.settings.collectAsStateWithLifecycle()
            FormulaRiaziTheme(appSettings = appSettings) {
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()
                val versionName = stringResource(R.string.versionName)

                BackHandler {
                    when {
                        uiState.isAboutVisible -> viewModel.hideAbout()
                        uiState.isExitDialogVisible -> viewModel.hideExitDialog()
                        uiState.isSearching -> viewModel.clearSearch()
                        else -> viewModel.showExitDialog()
                    }
                }

                HomeScreen(
                    uiState = uiState,
                    versionName = versionName,
                    onSearchQueryChange = viewModel::onSearchQueryChange,
                    onClearSearch = viewModel::clearSearch,
                    onSectionClick = { sectionId ->
                        LegacyNavigator.openSection(this@HomeActivity, sectionId)
                    },
                    onOpenSettings = {
                        LegacyNavigator.openSettings(this@HomeActivity)
                    },
                    onShowAbout = viewModel::showAbout,
                    onDismissAbout = viewModel::hideAbout,
                    onConfirmExit = { finish() },
                    onDismissExit = viewModel::hideExitDialog
                )
            }
        }
    }
}
