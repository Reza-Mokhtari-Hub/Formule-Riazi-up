package com.r.m.f.r.core.settings

/**
 * Formats displayed numerals according to the user's NumberStyle preference
 * without altering mathematical operators or signs.
 */
object NumberFormatter {

    fun formatDigits(text: String, style: NumberStyle): String = when (style) {
        NumberStyle.PERSIAN -> toPersianDigits(text)
        NumberStyle.ENGLISH -> toEnglishDigits(text)
    }

    fun formatInt(value: Int, style: NumberStyle): String =
        formatDigits(value.toString(), style)

    fun toPersianDigits(text: String): String = buildString(text.length) {
        for (ch in text) {
            when (ch) {
                in '0'..'9' -> append(('\u06F0'.code + (ch.code - '0'.code)).toChar())
                in '\u0660'..'\u0669' -> append(('\u06F0'.code + (ch.code - '\u0660'.code)).toChar())
                else -> append(ch)
            }
        }
    }

    fun toEnglishDigits(text: String): String = buildString(text.length) {
        for (ch in text) {
            when (ch) {
                in '\u06F0'..'\u06F9' -> append(('0'.code + (ch.code - '\u06F0'.code)).toChar())
                in '\u0660'..'\u0669' -> append(('0'.code + (ch.code - '\u0660'.code)).toChar())
                else -> append(ch)
            }
        }
    }
}
