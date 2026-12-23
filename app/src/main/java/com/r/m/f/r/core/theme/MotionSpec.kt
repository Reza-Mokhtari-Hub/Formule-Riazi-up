package com.r.m.f.r.core.theme

import android.content.Context
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import com.r.m.f.r.core.feedback.ReducedMotionUtil

/**
 * Centralized Phase 8 motion design spec.
 * All helpers automatically collapse to snap / 0ms when reduced motion is active.
 */
object MotionSpec {
    const val DURATION_MICRO_MS = 120
    const val DURATION_STANDARD_MS = 220
    const val DURATION_EMPHASIS_MS = 320
    const val DURATION_CELEBRATION_MS = 900

    fun durationMs(baseMs: Int, context: Context): Int =
        if (ReducedMotionUtil.isReducedMotionEnabled(context)) 0 else baseMs

    fun <T> standardTween(
        context: Context,
        baseMs: Int = DURATION_STANDARD_MS
    ): FiniteAnimationSpec<T> =
        if (ReducedMotionUtil.isReducedMotionEnabled(context)) {
            snap()
        } else {
            tween(durationMillis = baseMs, easing = FastOutSlowInEasing)
        }

    fun <T> bouncySpring(context: Context): FiniteAnimationSpec<T> =
        if (ReducedMotionUtil.isReducedMotionEnabled(context)) {
            snap()
        } else {
            spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessMediumLow
            )
        }

    fun <T> gentleSpring(context: Context): FiniteAnimationSpec<T> =
        if (ReducedMotionUtil.isReducedMotionEnabled(context)) {
            snap()
        } else {
            spring(
                dampingRatio = Spring.DampingRatioNoBouncy,
                stiffness = Spring.StiffnessMedium
            )
        }
}
