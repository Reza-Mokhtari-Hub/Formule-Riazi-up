package com.r.m.f.r.core.settings

import androidx.appcompat.app.AppCompatDelegate

enum class ThemeMode(val key: String) {
    SYSTEM("system"),
    LIGHT("light"),
    DARK("dark");

    fun toNightMode(): Int = when (this) {
        SYSTEM -> AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM
        LIGHT -> AppCompatDelegate.MODE_NIGHT_NO
        DARK -> AppCompatDelegate.MODE_NIGHT_YES
    }

    companion object {
        fun fromKey(key: String?): ThemeMode =
            entries.firstOrNull { it.key == key } ?: SYSTEM
    }
}

enum class FontScaleOption(val key: String, val factor: Float) {
    SMALL("small", 0.90f),
    NORMAL("normal", 1.00f),
    LARGE("large", 1.15f),
    EXTRA_LARGE("extra_large", 1.30f);

    companion object {
        fun fromKey(key: String?): FontScaleOption =
            entries.firstOrNull { it.key == key } ?: NORMAL
    }
}

enum class NumberStyle(val key: String) {
    PERSIAN("persian"),
    ENGLISH("english");

    companion object {
        fun fromKey(key: String?): NumberStyle =
            entries.firstOrNull { it.key == key } ?: PERSIAN
    }
}

data class AppSettings(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val fontScale: FontScaleOption = FontScaleOption.NORMAL,
    val numberStyle: NumberStyle = NumberStyle.PERSIAN
)
