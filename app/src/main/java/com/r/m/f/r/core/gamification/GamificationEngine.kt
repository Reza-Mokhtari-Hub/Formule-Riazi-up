package com.r.m.f.r.core.gamification

import android.content.Context
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.XpCalculator
import com.r.m.f.r.feature.home.SectionCatalog
import com.r.m.f.r.feature.learning.practice.Phase8PracticeTemplates
import java.util.Calendar
import java.util.TimeZone
import kotlin.math.abs
import kotlin.random.Random

/**
 * 10 cheerful Persian level titles mapped from XpCalculator level progression.
 */
object LevelTitles {
    val titles: List<String> = listOf(
        "نوآموز کنجکاو",
        "کاوشگر عددها",
        "دوستدار ریاضی",
        "معماگشای جوان",
        "ستارهٔ محاسبه",
        "معمار الگوها",
        "قهرمان استدلال",
        "نابغهٔ هندسه",
        "فرمانروای فرمول",
        "استاد بزرگ ریاضی"
    )

    fun titleForLevel(level: Int): String =
        titles[(level - 1).coerceIn(0, titles.lastIndex)]
}

/**
 * Pure local calendar date (DST and midnight safe).
 */
data class LocalDay(val year: Int, val month: Int, val day: Int) {
    /** Canonical integer key YYYYMMDD for storage & comparison. */
    val key: Int get() = year * 10000 + month * 100 + day

    fun toDaysSinceEpoch(): Long {
        // Howard Hinnant civil-from-days inverse (exact proleptic Gregorian day count, no DST).
        var y = year.toLong()
        val m = month.toLong()
        val d = day.toLong()
        y -= if (m <= 2) 1 else 0
        val era = (if (y >= 0) y else y - 399) / 400
        val yoe = y - era * 400
        val doy = (153 * (m + if (m > 2) -3 else 9) + 2) / 5 + d - 1
        val doe = yoe * 365 + yoe / 4 - yoe / 100 + doy
        return era * 146097 + doe - 719468
    }

    companion object {
        fun fromEpochMs(epochMs: Long, timeZone: TimeZone = TimeZone.getDefault()): LocalDay {
            val cal = Calendar.getInstance(timeZone).apply { timeInMillis = epochMs }
            return LocalDay(
                year = cal.get(Calendar.YEAR),
                month = cal.get(Calendar.MONTH) + 1,
                day = cal.get(Calendar.DAY_OF_MONTH)
            )
        }

        fun fromKey(key: Int): LocalDay? {
            if (key <= 0) return null
            val y = key / 10000
            val m = (key / 100) % 100
            val d = key % 100
            return if (m in 1..12 && d in 1..31) LocalDay(y, m, d) else null
        }

        fun daysBetween(older: LocalDay, newer: LocalDay): Long =
            newer.toDaysSinceEpoch() - older.toDaysSinceEpoch()
    }
}

/**
 * Offline Gregorian-to-Jalali (Solar Hijri) converter. Zero dependencies.
 */
object JalaliCalendar {
    private val monthNames = listOf(
        "فروردین", "اردیبهشت", "خرداد", "تیر", "مرداد", "شهریور",
        "مهر", "آبان", "آذر", "دی", "بهمن", "اسفند"
    )

    data class JalaliDate(val year: Int, val month: Int, val day: Int) {
        val monthName: String get() = monthNames[(month - 1).coerceIn(0, 11)]
        fun formatShort(): String = "$day $monthName $year"
    }

    fun fromGregorian(day: LocalDay): JalaliDate {
        val gy = day.year
        val gm = day.month
        val gd = day.day
        val gDaysInMonth = intArrayOf(0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334)
        val gy2 = if (gm > 2) gy + 1 else gy
        var days = 355666 + (365 * gy) + ((gy2 + 3) / 4) - ((gy2 + 99) / 100) + ((gy2 + 399) / 400) + gd + gDaysInMonth[gm - 1]
        var jy = -1595 + (33 * (days / 12053))
        days %= 12053
        jy += 4 * (days / 1461)
        days %= 1461
        if (days > 365) {
            jy += (days - 1) / 365
            days = (days - 1) % 365
        }
        val jm: Int
        val jd: Int
        if (days < 186) {
            jm = 1 + (days / 31)
            jd = 1 + (days % 31)
        } else {
            jm = 7 + ((days - 186) / 30)
            jd = 1 + ((days - 186) % 30)
        }
        return JalaliDate(jy, jm, jd)
    }
}

data class StreakState(
    val currentStreak: Int = 0,
    val bestStreak: Int = 0,
    val lastActiveDayKey: Int = 0,
    val shieldAvailable: Boolean = true,
    val lastShieldUsedDayKey: Int = 0
)

/**
 * Pure local-date streak engine with a weekly streak shield (protects 1 missed day per 7 days).
 */
object StreakEngine {
    const val SHIELD_COOLDOWN_DAYS = 7L

    fun recordActivity(previous: StreakState, today: LocalDay): StreakState {
        val last = LocalDay.fromKey(previous.lastActiveDayKey)
        // Recharge shield if at least 7 days passed since last use.
        val shieldReady = previous.shieldAvailable ||
            (LocalDay.fromKey(previous.lastShieldUsedDayKey)?.let { LocalDay.daysBetween(it, today) >= SHIELD_COOLDOWN_DAYS } ?: true)

        if (last == null) {
            return StreakState(
                currentStreak = 1,
                bestStreak = maxOf(previous.bestStreak, 1),
                lastActiveDayKey = today.key,
                shieldAvailable = shieldReady,
                lastShieldUsedDayKey = previous.lastShieldUsedDayKey
            )
        }

        val diff = LocalDay.daysBetween(last, today)
        return when {
            diff <= 0L -> previous.copy(shieldAvailable = shieldReady) // Same day or clock rollback
            diff == 1L -> {
                val next = previous.currentStreak + 1
                previous.copy(
                    currentStreak = next,
                    bestStreak = maxOf(previous.bestStreak, next),
                    lastActiveDayKey = today.key,
                    shieldAvailable = shieldReady
                )
            }
            diff == 2L && shieldReady -> {
                // Weekly shield saves the missed day!
                val next = previous.currentStreak + 1
                previous.copy(
                    currentStreak = next,
                    bestStreak = maxOf(previous.bestStreak, next),
                    lastActiveDayKey = today.key,
                    shieldAvailable = false,
                    lastShieldUsedDayKey = today.key
                )
            }
            else -> {
                previous.copy(
                    currentStreak = 1,
                    bestStreak = maxOf(previous.bestStreak, 1),
                    lastActiveDayKey = today.key,
                    shieldAvailable = shieldReady
                )
            }
        }
    }
}

data class DailyGoalProgress(
    val goalTarget: Int,
    val completedToday: Int
) {
    val fraction: Float
        get() = (completedToday.toFloat() / goalTarget.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
    val isMet: Boolean get() = completedToday >= goalTarget.coerceAtLeast(1)
    val messageFa: String
        get() = when {
            completedToday <= 0 -> "امروز شروع کن؛ حتی یک فعالیت هم عالیه!"
            isMet -> "آفرین! هدف امروزت کامل شد!"
            else -> "فقط ${goalTarget - completedToday} فعالیت تا کامل شدن هدف امروز!"
        }
}

enum class BadgeSymbol {
    STAR, FLAME, CROWN, SHIELD, BOOK, ROCKET, DIAMOND, HEART, TROPHY, COMPASS, SPARK, AWARD
}

data class MathBadge(
    val id: String,
    val title: String,
    val description: String,
    val category: String,
    val symbol: BadgeSymbol,
    val isUnlocked: (GamificationSnapshot) -> Boolean
)

data class GamificationSnapshot(
    val totalXp: Int = 0,
    val level: Int = 1,
    val streak: StreakState = StreakState(),
    val todayCompletedActivities: Int = 0,
    val lessonsStudied: Int = 0,
    val practiceAnswered: Int = 0,
    val quizzesCompleted: Int = 0,
    val gamesPlayed: Int = 0,
    val gameHighScoresCount: Int = 0,
    val dailyChallengesDone: Int = 0,
    val favoritesCount: Int = 0,
    val primeEasyPlayed: Boolean = false,
    val primeHardWon: Boolean = false,
    val timesTablePlayed: Boolean = false,
    val memoryMatchPlayed: Boolean = false,
    val numberPuzzlePlayed: Boolean = false,
    val coordShooterPlayed: Boolean = false,
    val patternRiddlePlayed: Boolean = false,
    val exploredModulesCount: Int = 0
)

/**
 * 32 original badges persisted locally for "گنجینهٔ من".
 */
object BadgeCatalog {
    val allBadges: List<MathBadge> = listOf(
        // XP & Levels (6)
        MathBadge("xp_50", "اولین جرقه", "۵۰ امتیاز تجربه به دست بیاور", "امتیاز", BadgeSymbol.SPARK) { it.totalXp >= 50 },
        MathBadge("xp_200", "جمع‌آورندهٔ ستاره", "۲۰۰ امتیاز تجربه جمع کن", "امتیاز", BadgeSymbol.STAR) { it.totalXp >= 200 },
        MathBadge("xp_500", "پرانرژی", "۵۰۰ امتیاز تجربه جمع کن", "امتیاز", BadgeSymbol.ROCKET) { it.totalXp >= 500 },
        MathBadge("xp_1000", "باشگاه هزارتایی", "۱۰۰۰ امتیاز تجربه جمع کن", "امتیاز", BadgeSymbol.DIAMOND) { it.totalXp >= 1000 },
        MathBadge("lvl_3", "سطح ۳", "به سطح ۳ برس", "امتیاز", BadgeSymbol.AWARD) { it.level >= 3 },
        MathBadge("lvl_5", "سطح ۵", "به سطح ۵ برس", "امتیاز", BadgeSymbol.CROWN) { it.level >= 5 },
        // Streaks (5)
        MathBadge("str_1", "شروع درخشان", "اولین روز فعالیت پیوسته", "پیوستگی", BadgeSymbol.FLAME) { it.streak.bestStreak >= 1 },
        MathBadge("str_3", "سه روز پشت هم", "پیوستگی ۳ روزه بساز", "پیوستگی", BadgeSymbol.FLAME) { it.streak.bestStreak >= 3 },
        MathBadge("str_7", "هفتهٔ طلایی", "پیوستگی ۷ روزه بساز", "پیوستگی", BadgeSymbol.TROPHY) { it.streak.bestStreak >= 7 },
        MathBadge("str_14", "دو هفتهٔ عالی", "پیوستگی ۱۴ روزه بساز", "پیوستگی", BadgeSymbol.SHIELD) { it.streak.bestStreak >= 14 },
        MathBadge("str_30", "استاد استمرار", "پیوستگی ۳۰ روزه بساز", "پیوستگی", BadgeSymbol.CROWN) { it.streak.bestStreak >= 30 },
        // Lessons & Practice (7)
        MathBadge("les_1", "اولین درس", "۱ درس را کامل مطالعه کن", "یادگیری", BadgeSymbol.BOOK) { it.lessonsStudied >= 1 },
        MathBadge("les_5", "کتاب‌خوان ریاضی", "۵ درس را کامل مطالعه کن", "یادگیری", BadgeSymbol.BOOK) { it.lessonsStudied >= 5 },
        MathBadge("les_15", "کاشف فصل‌ها", "۱۵ درس را کامل مطالعه کن", "یادگیری", BadgeSymbol.COMPASS) { it.lessonsStudied >= 15 },
        MathBadge("les_30", "دانش‌آموز پرتلاش", "۳۰ درس را کامل مطالعه کن", "یادگیری", BadgeSymbol.AWARD) { it.lessonsStudied >= 30 },
        MathBadge("pr_10", "دست‌گرمی تمرین", "به ۱۰ سؤال تمرینی پاسخ بده", "یادگیری", BadgeSymbol.STAR) { it.practiceAnswered >= 10 },
        MathBadge("pr_50", "قهرمان تمرین", "به ۵۰ سؤال تمرینی پاسخ بده", "یادگیری", BadgeSymbol.TROPHY) { it.practiceAnswered >= 50 },
        MathBadge("quiz_1", "اولین آزمون", "یک آزمون را کامل کن", "یادگیری", BadgeSymbol.SHIELD) { it.quizzesCompleted >= 1 },
        // Daily Challenge & Favorites & Exploration (5)
        MathBadge("dc_1", "چالش روزانه", "اولین چالش روزانه را کامل کن", "چالش", BadgeSymbol.ROCKET) { it.dailyChallengesDone >= 1 },
        MathBadge("dc_3", "شجاعِ روزانه", "۳ چالش روزانه را کامل کن", "چالش", BadgeSymbol.STAR) { it.dailyChallengesDone >= 3 },
        MathBadge("dc_7", "قهرمان هفته", "۷ چالش روزانه را کامل کن", "چالش", BadgeSymbol.CROWN) { it.dailyChallengesDone >= 7 },
        MathBadge("fav_3", "گردآورندهٔ فرمول", "۳ فرمول را در دفترچه ستاره‌دار کن", "ابزار", BadgeSymbol.HEART) { it.favoritesCount >= 3 },
        MathBadge("exp_5", "جهانگرد ریاضی", "۵ بخش مختلف را کشف کن", "ابزار", BadgeSymbol.COMPASS) { it.exploredModulesCount >= 5 },
        // Games (9)
        MathBadge("gm_1", "اولین بازی", "یک بازی ریاضی را تجربه کن", "بازی", BadgeSymbol.SPARK) { it.gamesPlayed >= 1 },
        MathBadge("gm_5", "دوستدار بازی", "۵ بار بازی ریاضی انجام بده", "بازی", BadgeSymbol.HEART) { it.gamesPlayed >= 5 },
        MathBadge("gm_15", "قهرمان سالن بازی", "۱۵ بار بازی ریاضی انجام بده", "بازی", BadgeSymbol.TROPHY) { it.gamesPlayed >= 15 },
        MathBadge("gm_tt", "استاد ضرب", "بازی سریع جدول ضرب را انجام بده", "بازی", BadgeSymbol.STAR) { it.timesTablePlayed },
        MathBadge("gm_mem", "حافظهٔ تیز", "بازی حافظه کسر و درصد را انجام بده", "بازی", BadgeSymbol.DIAMOND) { it.memoryMatchPlayed },
        MathBadge("gm_puz", "معمار عددها", "معمای ساخت عدد هدف را انجام بده", "بازی", BadgeSymbol.AWARD) { it.numberPuzzlePlayed },
        MathBadge("gm_crd", "تیرانداز مختصات", "بازی مختصات را انجام بده", "بازی", BadgeSymbol.COMPASS) { it.coordShooterPlayed },
        MathBadge("gm_pat", "کاشف الگو", "معمای الگوها را انجام بده", "بازی", BadgeSymbol.ROCKET) { it.patternRiddlePlayed },
        MathBadge("gm_pr", "شکارچی اول", "بازی عدد اول یا مرکب را انجام بده", "بازی", BadgeSymbol.SHIELD) { it.primeEasyPlayed || it.primeHardWon }
    )

    fun unlockedBadges(snapshot: GamificationSnapshot): List<MathBadge> =
        allBadges.filter { it.isUnlocked(snapshot) }
}

/**
 * Deterministic Daily Challenge generator: 5 mixed questions from student's grade using date seed.
 */
object DailyChallengeEngine {
    const val QUESTION_COUNT = 5

    fun generateForDate(day: LocalDay, studentGrade: Int): List<GeneratedQuestion> {
        val seed = day.key.toLong() * 31L + studentGrade.coerceIn(1, 9)
        val rng = Random(seed)
        val gradeSections = SectionCatalog.allSections.filter {
            studentGrade in it.grades && SectionCatalog.learningModuleIdFor(it.id) != null
        }.ifEmpty {
            SectionCatalog.allSections.filter { SectionCatalog.learningModuleIdFor(it.id) != null }
        }
        val poolTemplates = gradeSections.flatMap { sec ->
            val modId = SectionCatalog.learningModuleIdFor(sec.id) ?: return@flatMap emptyList()
            Phase8PracticeTemplates.templatesFor(modId)
        }
        if (poolTemplates.isEmpty()) return emptyList()
        val picked = mutableListOf<GeneratedQuestion>()
        val usedFingerprints = mutableSetOf<String>()
        var attempts = 0
        while (picked.size < QUESTION_COUNT && attempts < 120) {
            attempts++
            val t = poolTemplates[rng.nextInt(poolTemplates.size)]
            val q = t.generator(rng)
            if (usedFingerprints.add("${q.templateId}_${q.semanticFingerprint}")) {
                picked.add(q)
            }
        }
        return picked
    }
}

/**
 * Offline SharedPreferences repository for gamification, streaks, daily goal, daily challenge, and game stats.
 */
class GamificationRepository(context: Context) {
    private val prefs = context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getStreak(): StreakState = StreakState(
        currentStreak = prefs.getInt(KEY_STREAK_CURRENT, 0),
        bestStreak = prefs.getInt(KEY_STREAK_BEST, 0),
        lastActiveDayKey = prefs.getInt(KEY_STREAK_LAST_DAY, 0),
        shieldAvailable = prefs.getBoolean(KEY_SHIELD_AVAIL, true),
        lastShieldUsedDayKey = prefs.getInt(KEY_SHIELD_USED_DAY, 0)
    )

    fun recordDailyActivity(nowMs: Long = System.currentTimeMillis()): StreakState {
        val today = LocalDay.fromEpochMs(nowMs)
        val next = StreakEngine.recordActivity(getStreak(), today)
        val prevDay = prefs.getInt(KEY_TODAY_KEY, 0)
        val prevCount = if (prevDay == today.key) prefs.getInt(KEY_TODAY_COUNT, 0) else 0
        prefs.edit()
            .putInt(KEY_STREAK_CURRENT, next.currentStreak)
            .putInt(KEY_STREAK_BEST, next.bestStreak)
            .putInt(KEY_STREAK_LAST_DAY, next.lastActiveDayKey)
            .putBoolean(KEY_SHIELD_AVAIL, next.shieldAvailable)
            .putInt(KEY_SHIELD_USED_DAY, next.lastShieldUsedDayKey)
            .putInt(KEY_TODAY_KEY, today.key)
            .putInt(KEY_TODAY_COUNT, prevCount + 1)
            .apply()
        return next
    }

    fun getTodayActivityCount(nowMs: Long = System.currentTimeMillis()): Int {
        val today = LocalDay.fromEpochMs(nowMs)
        return if (prefs.getInt(KEY_TODAY_KEY, 0) == today.key) prefs.getInt(KEY_TODAY_COUNT, 0) else 0
    }

    fun getBonusXp(): Int = prefs.getInt(KEY_BONUS_XP, 0)

    fun addBonusXp(amount: Int): Int {
        if (amount <= 0) return getBonusXp()
        val next = getBonusXp() + amount
        prefs.edit().putInt(KEY_BONUS_XP, next).apply()
        return next
    }

    fun isDailyChallengeCompletedToday(nowMs: Long = System.currentTimeMillis()): Boolean {
        val today = LocalDay.fromEpochMs(nowMs)
        return prefs.getInt(KEY_DAILY_CHALLENGE_DAY, 0) == today.key
    }

    fun markDailyChallengeCompleted(correctCount: Int, nowMs: Long = System.currentTimeMillis()) {
        val today = LocalDay.fromEpochMs(nowMs)
        if (prefs.getInt(KEY_DAILY_CHALLENGE_DAY, 0) != today.key) {
            val done = prefs.getInt(KEY_DAILY_CHALLENGE_TOTAL, 0) + 1
            prefs.edit()
                .putInt(KEY_DAILY_CHALLENGE_DAY, today.key)
                .putInt(KEY_DAILY_CHALLENGE_TOTAL, done)
                .putInt(KEY_DAILY_CHALLENGE_BEST, maxOf(prefs.getInt(KEY_DAILY_CHALLENGE_BEST, 0), correctCount))
                .apply()
            addBonusXp(correctCount * 15 + 25)
            recordDailyActivity(nowMs)
        }
    }

    fun recordGameResult(gameKey: String, score: Int, isHardWin: Boolean = false) {
        val prevHigh = prefs.getInt("high_score_$gameKey", 0)
        val totalGames = prefs.getInt(KEY_GAMES_PLAYED, 0) + 1
        val editor = prefs.edit()
            .putInt(KEY_GAMES_PLAYED, totalGames)
            .putBoolean("played_$gameKey", true)
        if (score > prevHigh) {
            editor.putInt("high_score_$gameKey", score)
        }
        if (gameKey == "prime" && isHardWin) {
            editor.putBoolean(KEY_PRIME_HARD_WON, true)
        }
        editor.apply()
        if (score > 0) addBonusXp((score.coerceAtMost(50) / 2).coerceAtLeast(5))
        recordDailyActivity()
    }

    fun getGameHighScore(gameKey: String): Int = prefs.getInt("high_score_$gameKey", 0)

    fun buildSnapshot(
        baseXpFromHistory: Int,
        lessonsStudied: Int,
        practiceAnswered: Int,
        quizzesCompleted: Int,
        favoritesCount: Int,
        exploredModulesCount: Int,
        nowMs: Long = System.currentTimeMillis()
    ): GamificationSnapshot {
        val totalXp = baseXpFromHistory + getBonusXp()
        val level = XpCalculator.levelProgress(totalXp).level
        val gameKeys = listOf("times_table", "memory_match", "number_puzzle", "coord_shooter", "pattern_riddle", "prime")
        val highScoresCount = gameKeys.count { getGameHighScore(it) > 0 }
        return GamificationSnapshot(
            totalXp = totalXp,
            level = level,
            streak = getStreak(),
            todayCompletedActivities = getTodayActivityCount(nowMs),
            lessonsStudied = lessonsStudied,
            practiceAnswered = practiceAnswered,
            quizzesCompleted = quizzesCompleted,
            gamesPlayed = prefs.getInt(KEY_GAMES_PLAYED, 0),
            gameHighScoresCount = highScoresCount,
            dailyChallengesDone = prefs.getInt(KEY_DAILY_CHALLENGE_TOTAL, 0),
            favoritesCount = favoritesCount,
            primeEasyPlayed = prefs.getBoolean("played_prime", false),
            primeHardWon = prefs.getBoolean(KEY_PRIME_HARD_WON, false),
            timesTablePlayed = prefs.getBoolean("played_times_table", false),
            memoryMatchPlayed = prefs.getBoolean("played_memory_match", false),
            numberPuzzlePlayed = prefs.getBoolean("played_number_puzzle", false),
            coordShooterPlayed = prefs.getBoolean("played_coord_shooter", false),
            patternRiddlePlayed = prefs.getBoolean("played_pattern_riddle", false),
            exploredModulesCount = exploredModulesCount
        )
    }

    fun formatDistanceScore(a: Int, b: Int): Int = abs(a - b)

    companion object {
        private const val PREFS_NAME = "formula_gamification_prefs"
        private const val KEY_STREAK_CURRENT = "streak_current"
        private const val KEY_STREAK_BEST = "streak_best"
        private const val KEY_STREAK_LAST_DAY = "streak_last_day"
        private const val KEY_SHIELD_AVAIL = "shield_available"
        private const val KEY_SHIELD_USED_DAY = "shield_used_day"
        private const val KEY_TODAY_KEY = "today_day_key"
        private const val KEY_TODAY_COUNT = "today_activity_count"
        private const val KEY_BONUS_XP = "bonus_xp"
        private const val KEY_DAILY_CHALLENGE_DAY = "dc_last_day"
        private const val KEY_DAILY_CHALLENGE_TOTAL = "dc_total_done"
        private const val KEY_DAILY_CHALLENGE_BEST = "dc_best_score"
        private const val KEY_GAMES_PLAYED = "games_played_total"
        private const val KEY_PRIME_HARD_WON = "prime_hard_won"
    }
}
