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
 * Explicit, safe navigation bridge from the Compose home screen
 * to the 16 original Java educational Activities (level1..level16),
 * the 4 new Compose learning modules, and Settings.
 */
object LegacyNavigator {

    fun learningModuleIdFor(sectionId: SectionId): LearningModuleId? = when (sectionId) {
        SectionId.LEVEL_17 -> LearningModuleId.FRACTIONS
        SectionId.LEVEL_18 -> LearningModuleId.DECIMALS
        SectionId.LEVEL_19 -> LearningModuleId.RATIO
        SectionId.LEVEL_20 -> LearningModuleId.PERCENTAGE
        else -> null
    }

    fun targetActivityFor(sectionId: SectionId): Class<out Activity> = when (sectionId) {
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
        SectionId.LEVEL_20 -> LearningModuleActivity::class.java
    }

    fun openSection(context: Context, sectionId: SectionId): Boolean {
        val moduleId = learningModuleIdFor(sectionId)
        val intent = if (moduleId != null) {
            LearningModuleActivity.createIntent(context, moduleId)
        } else {
            Intent(context, targetActivityFor(sectionId))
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
