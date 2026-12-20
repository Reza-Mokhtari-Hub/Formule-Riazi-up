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
import com.r.m.f.r.feature.reference.ReferenceSectionActivity
import com.r.m.f.r.feature.reference.ReferenceSectionId
import com.r.m.f.r.feature.settings.SettingsActivity
import com.r.m.f.r.level1
import com.r.m.f.r.level2
import com.r.m.f.r.level3
import com.r.m.f.r.level4
import com.r.m.f.r.level5
import com.r.m.f.r.level6
import com.r.m.f.r.level7
import com.r.m.f.r.level8
import com.r.m.f.r.level9
import com.r.m.f.r.level10
import com.r.m.f.r.level11
import com.r.m.f.r.level12
import com.r.m.f.r.level13
import com.r.m.f.r.level14
import com.r.m.f.r.level15
import com.r.m.f.r.level16

/**
 * Explicit, safe navigation bridge from the Compose home screen to:
 * - All 16 migrated Compose reference screens (LEVEL_1..LEVEL_16) with preserved legacy Java/XML fallbacks
 * - 12 Compose learning modules (LEVEL_17..LEVEL_20 Phase 4 + LEVEL_21..LEVEL_28 Phase 8)
 * - Settings
 */
object LegacyNavigator {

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
        else -> null
    }

    /**
     * Returns the preserved legacy fallback Activity for original sections (level1..level16),
     * or LearningModuleActivity for Phase 4 sections.
     */
    fun fallbackActivityFor(sectionId: SectionId): Class<out Activity> = when (sectionId) {
        SectionId.LEVEL_1 -> level1::class.java
        SectionId.LEVEL_2 -> level2::class.java
        SectionId.LEVEL_3 -> level3::class.java
        SectionId.LEVEL_4 -> level4::class.java
        SectionId.LEVEL_5 -> level5::class.java
        SectionId.LEVEL_6 -> level6::class.java
        SectionId.LEVEL_7 -> level7::class.java
        SectionId.LEVEL_8 -> level8::class.java
        SectionId.LEVEL_9 -> level9::class.java
        SectionId.LEVEL_10 -> level10::class.java
        SectionId.LEVEL_11 -> level11::class.java
        SectionId.LEVEL_12 -> level12::class.java
        SectionId.LEVEL_13 -> level13::class.java
        SectionId.LEVEL_14 -> level14::class.java
        SectionId.LEVEL_15 -> level15::class.java
        SectionId.LEVEL_16 -> level16::class.java
        SectionId.LEVEL_17,
        SectionId.LEVEL_18,
        SectionId.LEVEL_19,
        SectionId.LEVEL_20,
        SectionId.LEVEL_21,
        SectionId.LEVEL_22,
        SectionId.LEVEL_23,
        SectionId.LEVEL_24,
        SectionId.LEVEL_25,
        SectionId.LEVEL_26,
        SectionId.LEVEL_27,
        SectionId.LEVEL_28 -> LearningModuleActivity::class.java
    }

    fun targetActivityFor(sectionId: SectionId): Class<out Activity> = when {
        referenceSectionIdFor(sectionId) != null -> ReferenceSectionActivity::class.java
        learningModuleIdFor(sectionId) != null -> LearningModuleActivity::class.java
        else -> fallbackActivityFor(sectionId)
    }

    fun openSection(context: Context, sectionId: SectionId): Boolean {
        val referenceId = referenceSectionIdFor(sectionId)
        if (referenceId != null) {
            val composeIntent = ReferenceSectionActivity.createIntent(context, referenceId)
            val openedCompose = try {
                context.startActivity(composeIntent)
                true
            } catch (_: RuntimeException) {
                false
            }
            if (openedCompose) return true
            return startSafely(context, Intent(context, fallbackActivityFor(sectionId)))
        }

        val moduleId = learningModuleIdFor(sectionId)
        val intent = if (moduleId != null) {
            LearningModuleActivity.createIntent(context, moduleId)
        } else {
            Intent(context, fallbackActivityFor(sectionId))
        }
        return startSafely(context, intent)
    }

    fun openSettings(context: Context): Boolean {
        return startSafely(context, Intent(context, SettingsActivity::class.java))
    }

    private fun startSafely(context: Context, intent: Intent): Boolean {
        return try {
            context.startActivity(intent)
            true
        } catch (_: ActivityNotFoundException) {
            Toast.makeText(
                context,
                context.getString(R.string.section_launch_error),
                Toast.LENGTH_SHORT
            ).show()
            false
        }
    }
}
