package com.r.m.f.r.feature.home

/**
 * Normalizes Persian/Arabic text for forgiving section-catalog search:
 * - Unifies Arabic ی/ك variants (ي, ى, ك) to Persian ی/ک
 * - Converts ZWNJ (نیم‌فاصله) and punctuation separators to single ASCII spaces
 * - Removes Arabic diacritics (تشكیل)
 * - Normalizes Persian/Arabic digits to ASCII digits
 * - Collapses repeated whitespace and trims
 */
object SearchNormalizer {

    private val diacriticsRegex = Regex("[\\u064B-\\u065F\\u0670]")
    private val whitespaceRegex = Regex("\\s+")
    private val zeroWidthRegex = Regex("[\\u200B\\u200D\\uFEFF]")

    fun normalize(input: String): String {
        if (input.isBlank()) return ""
        val cleaned = buildString(input.length) {
            for (ch in input) {
                when (ch) {
                    '\u064A', '\u0649', '\u06CC' -> append('\u06CC') // ي، ى → ی
                    '\u0643', '\u06A9' -> append('\u06A9')           // ك → ک
                    '\u200C' -> append(' ')                          // نیم‌فاصله → فاصله
                    in '\u06F0'..'\u06F9' -> append(('0'.code + (ch.code - '\u06F0'.code)).toChar())
                    in '\u0660'..'\u0669' -> append(('0'.code + (ch.code - '\u0660'.code)).toChar())
                    else -> append(ch)
                }
            }
        }
        return cleaned
            .replace(zeroWidthRegex, "")
            .replace(diacriticsRegex, "")
            .lowercase()
            .replace(whitespaceRegex, " ")
            .trim()
    }

    /**
     * Also returns a compact (space-stripped) comparison key so queries like
     * "قدرمطلق" and "قدر مطلق" or "بخشپذیری" and "بخش پذیری" match seamlessly.
     */
    fun matches(query: String, candidates: List<String>): Boolean {
        val normalizedQuery = normalize(query)
        if (normalizedQuery.isEmpty()) return true
        val compactQuery = normalizedQuery.replace(" ", "")
        return candidates.any { raw ->
            val candidate = normalize(raw)
            candidate.contains(normalizedQuery) || candidate.replace(" ", "").contains(compactQuery)
        }
    }

    fun toPersianDigits(value: Int): String {
        val ascii = value.toString()
        return buildString(ascii.length) {
            for (ch in ascii) {
                if (ch in '0'..'9') {
                    append(('\u06F0'.code + (ch.code - '0'.code)).toChar())
                } else {
                    append(ch)
                }
            }
        }
    }
}
