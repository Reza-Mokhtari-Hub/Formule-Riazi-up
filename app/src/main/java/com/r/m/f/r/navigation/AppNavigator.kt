package com.r.m.f.r.navigation

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.widget.Toast
import com.r.m.f.r.R
import com.r.m.f.r.feature.home.SectionId
import com.r.m.f.r.feature.learning.LearningModuleActivity
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.games.GamesHubActivity
import com.r.m.f.r.feature.notebook.FormulaNotebookActivity
import com.r.m.f.r.feature.practice.MistakeNotebookActivity
import com.r.m.f.r.feature.reference.ReferenceSectionActivity
import com.r.m.f.r.feature.reference.ReferenceSectionId
import com.r.m.f.r.feature.settings.SettingsActivity
import com.r.m.f.r.feature.treasure.TreasureActivity

/**
 * Type-safe navigation router from the Compose Home screen to:
 * - 16 Compose reference/calculator sections (LEVEL_1..LEVEL_16 -> ReferenceSectionActivity)
 * - 12 Compose learning modules (LEVEL_17..LEVEL_28 -> LearningModuleActivity)
 * - Settings (SettingsActivity)
 * - Mistake Notebook (MistakeNotebookActivity)
 */
object AppNavigator {

    fun referenceSectionIdFor(sectionId: SectionId): ReferenceSectionId? =
        ReferenceSectionId.fromSectionId(sectionId)

    fun learningModuleIdFor(sectionId: SectionId): LearningModuleId? = when (sectionId) {
        SectionId.LEVEL_17 -> LearningModuleId.FRACTIONS
        SectionId.LEVEL_18 -> LearningModuleId.DECIMALS
        SectionId.LEVEL_19 -> LearningModuleId.RATIO
        SectionId.LEVEL_20 -> LearningModuleId.PERCENTAGE
        SectionId.LEVEL_21 -> LearningModuleId.POWERS_ROOTS
        SectionId.LEVEL_22 -> LearningModuleId.INTEGERS_RATIONALS
        SectionId.LEVEL_23 -> LearningModuleId.ALGEBRA_EQUATIONS
        SectionId.LEVEL_24 -> LearningModuleId.PATTERNS_SEQUENCES
        SectionId.LEVEL_25 -> LearningModuleId.LINES_ANGLES_TRIANGLES
        SectionId.LEVEL_26 -> LearningModuleId.COORDINATE_GRAPHS
        SectionId.LEVEL_27 -> LearningModuleId.STATISTICS_PROBABILITY
        SectionId.LEVEL_28 -> LearningModuleId.SETS_NUMBER_SYSTEMS
        SectionId.LEVEL_29 -> LearningModuleId.PRIMARY_COUNTING_100
        SectionId.LEVEL_30 -> LearningModuleId.PRIMARY_ADD_SUB
        SectionId.LEVEL_31 -> LearningModuleId.PRIMARY_MULT_DIV
        SectionId.LEVEL_32 -> LearningModuleId.PRIMARY_CLOCK_TIME_CALENDAR
        SectionId.LEVEL_33 -> LearningModuleId.PRIMARY_MONEY_SHOPPING
        SectionId.LEVEL_34 -> LearningModuleId.PRIMARY_SHAPES_SYMMETRY
        SectionId.LEVEL_35 -> LearningModuleId.PRIMARY_MEASUREMENT_UNITS
        SectionId.LEVEL_36 -> LearningModuleId.PRIMARY_PERIMETER_AREA_VOLUME
        SectionId.LEVEL_37 -> LearningModuleId.PRIMARY_ROUNDING_ESTIMATION
        SectionId.LEVEL_38 -> LearningModuleId.PRIMARY_CHARTS_DATA
        SectionId.LEVEL_39 -> LearningModuleId.PRIMARY_PATTERNS
        SectionId.LEVEL_40 -> LearningModuleId.PRIMARY_PROBLEM_SOLVING
        SectionId.LEVEL_41 -> LearningModuleId.MIDDLE_VECTORS
        SectionId.LEVEL_42 -> LearningModuleId.MIDDLE_CONGRUENCE_SIMILARITY
        SectionId.LEVEL_43 -> LearningModuleId.MIDDLE_POLYGONS_ANGLES
        SectionId.LEVEL_44 -> LearningModuleId.MIDDLE_CIRCLE_ANGLES
        SectionId.LEVEL_45 -> LearningModuleId.MIDDLE_SOLID_VOLUME_SURFACE
        SectionId.LEVEL_46 -> LearningModuleId.MIDDLE_ALGEBRA_IDENTITIES
        SectionId.LEVEL_47 -> LearningModuleId.MIDDLE_ALGEBRAIC_FRACTIONS
        SectionId.LEVEL_48 -> LearningModuleId.MIDDLE_INEQUALITIES_INTERVALS
        SectionId.LEVEL_49 -> LearningModuleId.MIDDLE_LINEAR_SYSTEMS
        SectionId.LEVEL_50 -> LearningModuleId.MIDDLE_ROOTS_RATIONAL_POWERS
        SectionId.LEVEL_51 -> LearningModuleId.MIDDLE_IRRATIONAL_REALS
        SectionId.LEVEL_52 -> LearningModuleId.MIDDLE_GEOMETRIC_PROOF
        SectionId.LEVEL_53 -> LearningModuleId.MIDDLE_FUNCTIONS_GRAPHS
        SectionId.LEVEL_54 -> LearningModuleId.PRIMARY_FRACTIONS_BEGINNERS
        SectionId.LEVEL_55 -> LearningModuleId.PRIMARY_VOLUME_UNIT_CUBES
        SectionId.LEVEL_56 -> LearningModuleId.MIDDLE_PROBLEM_SOLVING_REASONING
        SectionId.LEVEL_57 -> LearningModuleId.MIDDLE_TRANSFORMATIONS
        SectionId.LEVEL_58 -> LearningModuleId.MIDDLE_COUNTING_PROB_EXT
        else -> null
    }

    fun targetActivityFor(sectionId: SectionId): Class<out Activity> = when {
        sectionId == SectionId.LEVEL_59 -> FormulaNotebookActivity::class.java
        referenceSectionIdFor(sectionId) != null -> ReferenceSectionActivity::class.java
        learningModuleIdFor(sectionId) != null -> LearningModuleActivity::class.java
        else -> error("Unmapped SectionId: $sectionId")
    }

    fun createSectionIntent(
        context: Context,
        sectionId: SectionId,
        startLessonId: String? = null
    ): Intent? {
        if (sectionId == SectionId.LEVEL_59) {
            return Intent(context, FormulaNotebookActivity::class.java)
        }
        referenceSectionIdFor(sectionId)?.let { refId ->
            return ReferenceSectionActivity.createIntent(context, refId)
        }
        learningModuleIdFor(sectionId)?.let { moduleId ->
            return LearningModuleActivity.createIntent(context, moduleId, startLessonId)
        }
        return null
    }

    fun openSection(
        context: Context,
        sectionId: SectionId,
        startLessonId: String? = null
    ): Boolean {
        val intent = createSectionIntent(context, sectionId, startLessonId) ?: run {
            showLaunchError(context)
            return false
        }
        return startSafely(context, intent)
    }

    fun openSettings(context: Context): Boolean =
        startSafely(context, Intent(context, SettingsActivity::class.java))

    fun openMistakeNotebook(context: Context): Boolean =
        startSafely(context, MistakeNotebookActivity.createIntent(context))

    fun openFormulaNotebook(context: Context): Boolean =
        startSafely(context, Intent(context, FormulaNotebookActivity::class.java))

    fun openTreasure(context: Context): Boolean =
        startSafely(context, Intent(context, TreasureActivity::class.java))

    fun openGamesHub(context: Context, initialGameKey: String? = null): Boolean =
        startSafely(context, GamesHubActivity.createIntent(context, initialGameKey))

    private fun startSafely(context: Context, intent: Intent): Boolean {
        return try {
            context.startActivity(intent)
            true
        } catch (_: ActivityNotFoundException) {
            showLaunchError(context)
            false
        }
    }

    private fun showLaunchError(context: Context) {
        Toast.makeText(
            context,
            context.getString(R.string.section_launch_error),
            Toast.LENGTH_SHORT
        ).show()
    }
}
