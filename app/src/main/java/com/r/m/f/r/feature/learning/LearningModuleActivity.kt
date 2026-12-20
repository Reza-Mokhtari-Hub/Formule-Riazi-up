package com.r.m.f.r.feature.learning

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.r.m.f.r.core.settings.SettingsRepository
import com.r.m.f.r.core.theme.FormulaRiaziTheme

class LearningModuleActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val moduleId = LearningModuleId.fromWireId(intent.getStringExtra(EXTRA_MODULE_ID))
        val module = LearningContentRepository.getModule(moduleId)
        val settingsRepo = SettingsRepository.getInstance(this)

        setContent {
            val appSettings by settingsRepo.settings.collectAsStateWithLifecycle()
            FormulaRiaziTheme(appSettings = appSettings) {
                LearningModuleScreen(
                    module = module,
                    onBackClick = { finish() }
                )
            }
        }
    }

    companion object {
        const val EXTRA_MODULE_ID = "extra_learning_module_id"

        fun createIntent(context: Context, moduleId: LearningModuleId): Intent =
            Intent(context, LearningModuleActivity::class.java).apply {
                putExtra(EXTRA_MODULE_ID, moduleId.wireId)
            }
    }
}
