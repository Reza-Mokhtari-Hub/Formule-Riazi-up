package com.r.m.f.r.core.feedback

import android.content.Context
import android.content.Intent
import android.media.AudioManager
import android.media.ToneGenerator
import android.provider.Settings
import android.view.HapticFeedbackConstants
import android.view.View

/**
 * Offline synthesized sound engine (correct, wrong, win, click).
 * Honors AppSettings.soundEnabled and always fails silently if audio is unavailable.
 */
object SoundSynthEngine {
    enum class SoundCue { CORRECT, WRONG, WIN, CLICK }

    fun play(cue: SoundCue, enabled: Boolean) {
        if (!enabled) return
        try {
            val toneGen = ToneGenerator(AudioManager.STREAM_MUSIC, 42)
            val (tone, durationMs) = when (cue) {
                SoundCue.CORRECT -> ToneGenerator.TONE_PROP_ACK to 110
                SoundCue.WRONG -> ToneGenerator.TONE_PROP_NACK to 140
                SoundCue.WIN -> ToneGenerator.TONE_PROP_BEEP2 to 220
                SoundCue.CLICK -> ToneGenerator.TONE_PROP_BEEP to 45
            }
            toneGen.startTone(tone, durationMs)
            // Release shortly after playback finishes on a background thread without leaking.
            Thread {
                try {
                    Thread.sleep(durationMs + 80L)
                    toneGen.release()
                } catch (_: Throwable) {
                }
            }.start()
        } catch (_: Throwable) {
            // Silently ignore on devices without audio focus or hardware synthesizer.
        }
    }
}

/**
 * Permission-free haptics honoring AppSettings.hapticsEnabled.
 */
object HapticFeedbackHelper {
    fun tap(view: View, enabled: Boolean) {
        if (!enabled) return
        try {
            view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP)
        } catch (_: Throwable) {
        }
    }

    fun success(view: View, enabled: Boolean) {
        if (!enabled) return
        try {
            view.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
        } catch (_: Throwable) {
        }
    }

    fun wrong(view: View, enabled: Boolean) {
        if (!enabled) return
        try {
            view.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS)
        } catch (_: Throwable) {
        }
    }
}

/**
 * Checks Android system "remove animations" / reduced-motion preference.
 */
object ReducedMotionUtil {
    fun isReducedMotionEnabled(context: Context): Boolean {
        return try {
            val scale = Settings.Global.getFloat(
                context.contentResolver,
                Settings.Global.ANIMATOR_DURATION_SCALE,
                1f
            )
            scale == 0f
        } catch (_: Throwable) {
            false
        }
    }
}

/**
 * Plain-text sharing helper (no permissions). Myket link kept in one single constant.
 */
object ShareHelper {
    const val MYKET_URL = "https://myket.ir/app/com.r.m.f.r"

    fun shareText(context: Context, message: String, chooserTitle: String = "اشتراک‌گذاری") {
        try {
            val fullText = "$message\n\nاپلیکیشن «فرمول ریاضی»:\n$MYKET_URL"
            val intent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, fullText)
            }
            context.startActivity(Intent.createChooser(intent, chooserTitle))
        } catch (_: Throwable) {
        }
    }
}
