package com.r.m.f.r.domain.math

import java.math.BigDecimal
import java.math.BigInteger

/**
 * Parses Persian, Arabic, and English digits consistently regardless of display preference.
 */
object DigitParser {

    fun normalizeNumberInput(raw: String): String {
        val trimmed = raw.trim()
        if (trimmed.isEmpty()) return ""
        return buildString(trimmed.length) {
            for (ch in trimmed) {
                when (ch) {
                    in '\u06F0'..'\u06F9' -> append(('0'.code + (ch.code - '\u06F0'.code)).toChar())
                    in '\u0660'..'\u0669' -> append(('0'.code + (ch.code - '\u0660'.code)).toChar())
                    '\u066B', ',' -> append('.') // Arabic decimal separator / comma as dot when single
                    '\u2212', '\u2013', '\u2014' -> append('-')
                    ' ', '\u200C', '\u066C' -> Unit // Ignore spaces / thousands separators
                    else -> append(ch)
                }
            }
        }
    }

    fun parseBigInteger(raw: String): BigInteger? {
        val normalized = normalizeNumberInput(raw)
        if (normalized.isEmpty()) return null
        return runCatching { BigInteger(normalized) }.getOrNull()
    }

    fun parseBigDecimal(raw: String): BigDecimal? {
        val normalized = normalizeNumberInput(raw)
        if (normalized.isEmpty()) return null
        if (normalized.count { it == '.' } > 1) return null
        return runCatching { BigDecimal(normalized) }.getOrNull()
    }
}
