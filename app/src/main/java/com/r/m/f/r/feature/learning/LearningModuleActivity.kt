package com.r.m.f.r.feature.learning

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.r.m.f.r.core.components.InvalidSectionRouteScreen
import com.r.m.f.r.core.settings.SettingsRepository
import com.r.m.f.r.core.theme.FormulaRiaziTheme
import com.r.m.f.r.feature.home.HomeActivity
import com.r.m.f.r.feature.home.SectionId

class LearningModuleActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val moduleId = LearningModuleId.fromWireId(intent.getStringExtra(EXTRA_MODULE_ID))
        val startLessonId = intent.getStringExtra(EXTRA_START_LESSON_ID)
        val settingsRepo = SettingsRepository.getInstance(this)

        setContent {
            val appSettings by settingsRepo.settings.collectAsStateWithLifecycle()
            LaunchedEffect(moduleId, startLessonId) {
                if (moduleId != null) {
                    val sectionId = sectionIdFor(moduleId)
                    settingsRepo.recordLastOpened(sectionId.name, startLessonId)
                }
            }
            FormulaRiaziTheme(appSettings = appSettings) {
                if (moduleId == null) {
                    BackHandler { returnSafelyToHome() }
                    InvalidSectionRouteScreen(onReturnHome = ::returnSafelyToHome)
                } else {
                    val module = LearningContentRepository.getModule(moduleId)
                    LearningModuleScreen(
                        module = module,
                        initialLessonId = startLessonId,
                        onLessonOpened = { lessonId ->
                            settingsRepo.recordLastOpened(sectionIdFor(moduleId).name, lessonId)
                        },
                        onBackClick = { finish() }
                    )
                }
            }
        }
    }

    private fun sectionIdFor(moduleId: LearningModuleId): SectionId = when (moduleId) {
        LearningModuleId.FRACTIONS -> SectionId.LEVEL_17
        LearningModuleId.DECIMALS -> SectionId.LEVEL_18
        LearningModuleId.RATIO -> SectionId.LEVEL_19
        LearningModuleId.PERCENTAGE -> SectionId.LEVEL_20
        LearningModuleId.POWERS_ROOTS -> SectionId.LEVEL_21
        LearningModuleId.INTEGERS_RATIONALS -> SectionId.LEVEL_22
        LearningModuleId.ALGEBRA_EQUATIONS -> SectionId.LEVEL_23
        LearningModuleId.PATTERNS_SEQUENCES -> SectionId.LEVEL_24
        LearningModuleId.LINES_ANGLES_TRIANGLES -> SectionId.LEVEL_25
        LearningModuleId.COORDINATE_GRAPHS -> SectionId.LEVEL_26
        LearningModuleId.STATISTICS_PROBABILITY -> SectionId.LEVEL_27
        LearningModuleId.SETS_NUMBER_SYSTEMS -> SectionId.LEVEL_28
        LearningModuleId.PRIMARY_COUNTING_100 -> SectionId.LEVEL_29
        LearningModuleId.PRIMARY_ADD_SUB -> SectionId.LEVEL_30
        LearningModuleId.PRIMARY_MULT_DIV -> SectionId.LEVEL_31
        LearningModuleId.PRIMARY_CLOCK_TIME_CALENDAR -> SectionId.LEVEL_32
        LearningModuleId.PRIMARY_MONEY_SHOPPING -> SectionId.LEVEL_33
        LearningModuleId.PRIMARY_SHAPES_SYMMETRY -> SectionId.LEVEL_34
        LearningModuleId.PRIMARY_MEASUREMENT_UNITS -> SectionId.LEVEL_35
        LearningModuleId.PRIMARY_PERIMETER_AREA_VOLUME -> SectionId.LEVEL_36
        LearningModuleId.PRIMARY_ROUNDING_ESTIMATION -> SectionId.LEVEL_37
        LearningModuleId.PRIMARY_CHARTS_DATA -> SectionId.LEVEL_38
        LearningModuleId.PRIMARY_PATTERNS -> SectionId.LEVEL_39
        LearningModuleId.PRIMARY_PROBLEM_SOLVING -> SectionId.LEVEL_40
        LearningModuleId.MIDDLE_VECTORS -> SectionId.LEVEL_41
        LearningModuleId.MIDDLE_CONGRUENCE_SIMILARITY -> SectionId.LEVEL_42
        LearningModuleId.MIDDLE_POLYGONS_ANGLES -> SectionId.LEVEL_43
        LearningModuleId.MIDDLE_CIRCLE_ANGLES -> SectionId.LEVEL_44
        LearningModuleId.MIDDLE_SOLID_VOLUME_SURFACE -> SectionId.LEVEL_45
        LearningModuleId.MIDDLE_ALGEBRA_IDENTITIES -> SectionId.LEVEL_46
        LearningModuleId.MIDDLE_ALGEBRAIC_FRACTIONS -> SectionId.LEVEL_47
        LearningModuleId.MIDDLE_INEQUALITIES_INTERVALS -> SectionId.LEVEL_48
        LearningModuleId.MIDDLE_LINEAR_SYSTEMS -> SectionId.LEVEL_49
        LearningModuleId.MIDDLE_ROOTS_RATIONAL_POWERS -> SectionId.LEVEL_50
        LearningModuleId.MIDDLE_IRRATIONAL_REALS -> SectionId.LEVEL_51
        LearningModuleId.MIDDLE_GEOMETRIC_PROOF -> SectionId.LEVEL_52
        LearningModuleId.MIDDLE_FUNCTIONS_GRAPHS -> SectionId.LEVEL_53
        LearningModuleId.PRIMARY_FRACTIONS_BEGINNERS -> SectionId.LEVEL_54
        LearningModuleId.PRIMARY_VOLUME_UNIT_CUBES -> SectionId.LEVEL_55
        LearningModuleId.MIDDLE_PROBLEM_SOLVING_REASONING -> SectionId.LEVEL_56
        LearningModuleId.MIDDLE_TRANSFORMATIONS -> SectionId.LEVEL_57
        LearningModuleId.MIDDLE_COUNTING_PROB_EXT -> SectionId.LEVEL_58
    }

    private fun returnSafelyToHome() {
        if (isTaskRoot) {
            startActivity(Intent(this, HomeActivity::class.java))
        }
        finish()
    }

    companion object {
        const val EXTRA_MODULE_ID = "extra_learning_module_id"
        const val EXTRA_START_LESSON_ID = "extra_start_lesson_id"

        fun createIntent(
            context: Context,
            moduleId: LearningModuleId,
            startLessonId: String? = null
        ): Intent = Intent(context, LearningModuleActivity::class.java).apply {
            putExtra(EXTRA_MODULE_ID, moduleId.wireId)
            if (!startLessonId.isNullOrBlank()) {
                putExtra(EXTRA_START_LESSON_ID, startLessonId)
            }
        }
    }
}
