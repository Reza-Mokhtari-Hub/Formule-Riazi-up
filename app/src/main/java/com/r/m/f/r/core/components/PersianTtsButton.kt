package com.r.m.f.r.core.components

import android.speech.tts.TextToSpeech
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import java.util.Locale

/**
 * Optional zero-permission Persian read-aloud button using Android TextToSpeech.
 * Falls back gracefully with a short Persian label when no Persian voice engine is installed.
 */
@Composable
fun PersianTtsButton(
    textToRead: String,
    modifier: Modifier = Modifier,
    buttonLabel: String = "بخوان",
    testTag: String = "tts_read_button"
) {
    val context = LocalContext.current
    var isReady by remember { mutableStateOf(false) }
    var isPersianAvailable by remember { mutableStateOf(false) }
    var statusNote by remember { mutableStateOf<String?>(null) }

    val ttsRef = remember(context) { arrayOfNulls<TextToSpeech>(1) }

    DisposableEffect(context) {
        val engine = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val tts = ttsRef[0]
                if (tts != null) {
                    val faIrLocale = Locale.forLanguageTag("fa-IR")
                    val faLocale = Locale.forLanguageTag("fa")
                    val faIr = tts.isLanguageAvailable(faIrLocale)
                    val fa = if (faIr >= TextToSpeech.LANG_AVAILABLE) {
                        tts.language = faIrLocale
                        true
                    } else {
                        val faOnly = tts.isLanguageAvailable(faLocale)
                        if (faOnly >= TextToSpeech.LANG_AVAILABLE) {
                            tts.language = faLocale
                            true
                        } else {
                            false
                        }
                    }
                    isPersianAvailable = fa
                    isReady = true
                }
            } else {
                isReady = true
                isPersianAvailable = false
            }
        }
        ttsRef[0] = engine
        onDispose {
            runCatching { engine.stop() }
            runCatching { engine.shutdown() }
            ttsRef[0] = null
        }
    }

    val cleanText = remember(textToRead) {
        textToRead
            .replace(Regex("\\{frac:([^|]+)\\|([^}]+)\\}"), "$1 بر $2")
            .replace(Regex("\\{mixed:([^|]+)\\|([^|]+)\\|([^}]+)\\}"), "$1 و $2 بر $3")
            .replace(Regex("\\{pow:([^|]+)\\|([^}]+)\\}"), "$1 به توان $2")
            .replace(Regex("\\{sqrt:([^}]+)\\}"), "رادیکال $1")
            .replace(Regex("\\{[^}]+\\}"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        FilledTonalButton(
            onClick = {
                val tts = ttsRef[0]
                if (isReady && isPersianAvailable && tts != null) {
                    statusNote = null
                    tts.speak(cleanText, TextToSpeech.QUEUE_FLUSH, null, "fr_tts_${cleanText.hashCode()}")
                } else {
                    statusNote = "صدای فارسی نصب نیست"
                }
            },
            modifier = Modifier
                .heightIn(min = 56.dp)
                .testTag(testTag)
                .semantics { contentDescription = "خواندن متن درس به فارسی" }
        ) {
            Icon(
                imageVector = if (isPersianAvailable || !isReady) {
                    Icons.AutoMirrored.Rounded.VolumeUp
                } else {
                    Icons.AutoMirrored.Rounded.VolumeOff
                },
                contentDescription = null,
                modifier = Modifier.size(22.dp)
            )
            Text(
                text = buttonLabel,
                style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                modifier = Modifier.padding(start = 6.dp)
            )
        }
        statusNote?.let { note ->
            Text(
                text = note,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
