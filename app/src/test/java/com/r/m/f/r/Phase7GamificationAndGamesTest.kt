package com.r.m.f.r

import com.r.m.f.r.core.gamification.BadgeCatalog
import com.r.m.f.r.core.gamification.DailyChallengeEngine
import com.r.m.f.r.core.gamification.DailyGoalProgress
import com.r.m.f.r.core.gamification.GamificationSnapshot
import com.r.m.f.r.core.gamification.JalaliCalendar
import com.r.m.f.r.core.gamification.LevelTitles
import com.r.m.f.r.core.gamification.LocalDay
import com.r.m.f.r.core.gamification.StreakEngine
import com.r.m.f.r.core.gamification.StreakState
import com.r.m.f.r.core.math.NumberTheoryEngine
import com.r.m.f.r.core.math.PrimeQuizEngine
import com.r.m.f.r.core.practice.XpCalculator
import com.r.m.f.r.feature.games.CoordTarget
import com.r.m.f.r.feature.games.CoordinateShooterEngine
import com.r.m.f.r.feature.games.GameDifficulty
import com.r.m.f.r.feature.games.MemoryMatchEngine
import com.r.m.f.r.feature.games.NumberPuzzleEngine
import com.r.m.f.r.feature.games.PatternRiddleEngine
import com.r.m.f.r.feature.games.TimesTableGameEngine
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class Phase7GamificationAndGamesTest {

    @Test
    fun levelTitlesAndXpProgressionCoverAll10Titles() {
        assertEquals(10, LevelTitles.titles.size)
        assertEquals("نوآموز کنجکاو", LevelTitles.titleForLevel(1))
        assertEquals("استاد بزرگ ریاضی", LevelTitles.titleForLevel(10))
        assertEquals("استاد بزرگ ریاضی", LevelTitles.titleForLevel(99))
        assertEquals(1, XpCalculator.levelProgress(0).level)
        assertTrue(XpCalculator.levelProgress(500).level >= 2)
    }

    @Test
    fun jalaliCalendarConvertsKnownDatesAccurately() {
        val nowruz1403 = JalaliCalendar.fromGregorian(LocalDay(2024, 3, 20))
        assertEquals(1403, nowruz1403.year)
        assertEquals(1, nowruz1403.month)
        assertEquals(1, nowruz1403.day)
        assertEquals("فروردین", nowruz1403.monthName)

        val nowruz1404 = JalaliCalendar.fromGregorian(LocalDay(2025, 3, 21))
        assertEquals(1404, nowruz1404.year)
        assertEquals(1, nowruz1404.month)
        assertEquals(1, nowruz1404.day)
    }

    @Test
    fun streakEngineHandlesMidnightShieldCooldownAndReset() {
        val d1 = LocalDay(2025, 3, 8)
        val d2 = LocalDay(2025, 3, 9) // DST day boundary in many timezones
        val d4 = LocalDay(2025, 3, 11) // 2-day gap -> shield saves!
        val d6 = LocalDay(2025, 3, 13) // 2-day gap while shield is on cooldown -> resets!
        val d11 = LocalDay(2025, 3, 18) // 7 days after d4 -> shield recharged!

        var st = StreakEngine.recordActivity(StreakState(), d1)
        assertEquals(1, st.currentStreak)
        assertTrue(st.shieldAvailable)

        // Same day repeats don't inflate streak
        st = StreakEngine.recordActivity(st, d1)
        assertEquals(1, st.currentStreak)

        // Consecutive day increments streak
        st = StreakEngine.recordActivity(st, d2)
        assertEquals(2, st.currentStreak)

        // Missed 1 day (diff=2) consumes weekly shield and preserves/increments streak
        st = StreakEngine.recordActivity(st, d4)
        assertEquals(3, st.currentStreak)
        assertFalse(st.shieldAvailable)

        // Missed 1 day while shield is on cooldown resets streak to 1 (best stays 3)
        st = StreakEngine.recordActivity(st, d6)
        assertEquals(1, st.currentStreak)
        assertEquals(3, st.bestStreak)
        assertFalse(st.shieldAvailable)

        // After 7 days cooldown passes, shield recharges
        st = StreakEngine.recordActivity(st, d11)
        assertTrue(st.shieldAvailable)
    }

    @Test
    fun badgeCatalogHasAtLeast30BadgesAndUnlocksProperly() {
        assertTrue("Expected >= 30 badges, got ${BadgeCatalog.allBadges.size}", BadgeCatalog.allBadges.size >= 30)
        assertEquals(BadgeCatalog.allBadges.size, BadgeCatalog.allBadges.map { it.id }.toSet().size)

        val emptyUnlocked = BadgeCatalog.unlockedBadges(GamificationSnapshot())
        assertTrue(emptyUnlocked.isEmpty())

        val rich = GamificationSnapshot(
            totalXp = 600,
            level = 4,
            streak = StreakState(currentStreak = 7, bestStreak = 7),
            lessonsStudied = 15,
            practiceAnswered = 50,
            quizzesCompleted = 2,
            gamesPlayed = 5,
            dailyChallengesDone = 3,
            favoritesCount = 3,
            timesTablePlayed = true,
            memoryMatchPlayed = true
        )
        val unlockedIds = BadgeCatalog.unlockedBadges(rich).map { it.id }.toSet()
        assertTrue("xp_500" in unlockedIds)
        assertTrue("str_7" in unlockedIds)
        assertTrue("dc_3" in unlockedIds)
        assertTrue("fav_3" in unlockedIds)
        assertTrue("gm_tt" in unlockedIds)
    }

    @Test
    fun dailyGoalAndDeterministicDailyChallengeWorkCorrectly() {
        val goal = DailyGoalProgress(goalTarget = 3, completedToday = 2)
        assertFalse(goal.isMet)
        assertEquals(2f / 3f, goal.fraction, 0.001f)
        assertTrue(DailyGoalProgress(3, 3).isMet)

        val day1 = LocalDay(2025, 10, 12)
        val day2 = LocalDay(2025, 10, 13)
        val setA = DailyChallengeEngine.generateForDate(day1, studentGrade = 5)
        val setB = DailyChallengeEngine.generateForDate(day1, studentGrade = 5)
        val setC = DailyChallengeEngine.generateForDate(day2, studentGrade = 5)

        assertEquals(DailyChallengeEngine.QUESTION_COUNT, setA.size)
        assertEquals(setA.map { it.prompt }, setB.map { it.prompt })
        assertNotEquals(setA.map { "${it.templateId}_${it.semanticFingerprint}" }, setC.map { "${it.templateId}_${it.semanticFingerprint}" })
    }

    @Test
    fun primeGameEasyModeHasNoPenaltyAndSmallerRange() {
        val rng = Random(42)
        val easy = PrimeQuizEngine.startNewGame(random = rng, easyMode = true)
        assertTrue(easy.isEasyMode)
        assertTrue("Easy number must be in 2..50", easy.currentNumber in 2..50)

        val wrongEasy = PrimeQuizEngine.submitAnswer(
            state = easy,
            questionId = easy.currentQuestionId,
            chosenPrime = !NumberTheoryEngine.isPrime(easy.currentNumber.toLong()),
            random = rng
        )
        assertEquals(0, wrongEasy.score)
        assertTrue(wrongEasy.currentNumber in 2..50)

        // Hard mode keeps -2 penalty on positive score
        var hard = PrimeQuizEngine.startNewGame(random = rng, easyMode = false)
        hard = PrimeQuizEngine.submitAnswer(
            state = hard,
            questionId = hard.currentQuestionId,
            chosenPrime = NumberTheoryEngine.isPrime(hard.currentNumber.toLong()),
            random = rng
        )
        val afterRight = hard.score
        assertTrue(afterRight > 0)
        hard = PrimeQuizEngine.submitAnswer(
            state = hard,
            questionId = hard.currentQuestionId,
            chosenPrime = !NumberTheoryEngine.isPrime(hard.currentNumber.toLong()),
            random = rng
        )
        assertEquals((afterRight - PrimeQuizEngine.WRONG_ANSWER_PENALTY).coerceAtLeast(0), hard.score)
    }

    @Test
    fun allFiveNewGameEnginesProduceValidResults() {
        val rng = Random(77)

        // 1. Times Table
        val tq = TimesTableGameEngine.nextQuestion(setOf(3, 4, 7), GameDifficulty.EASY, rng)
        assertEquals(4, tq.choices.size)
        assertTrue(tq.answer in tq.choices)
        assertEquals(0, TimesTableGameEngine.pointsDelta(false, GameDifficulty.EASY, relaxed = false))
        assertEquals(0, TimesTableGameEngine.pointsDelta(false, GameDifficulty.HARD, relaxed = true))
        assertTrue(TimesTableGameEngine.pointsDelta(false, GameDifficulty.HARD, relaxed = false) < 0)

        // 2. Memory Match
        val deckEasy = MemoryMatchEngine.createDeck(GameDifficulty.EASY, rng)
        assertEquals(8, deckEasy.size)
        assertEquals(4, deckEasy.map { it.pairId }.toSet().size)
        val deckHard = MemoryMatchEngine.createDeck(GameDifficulty.HARD, rng)
        assertEquals(16, deckHard.size)

        // 3. Number Puzzle
        val puz = NumberPuzzleEngine.generate(GameDifficulty.EASY, rng)
        assertEquals(puz.target, puz.numbers.sum())
        assertEquals(14, NumberPuzzleEngine.evaluatePair(9, "+", 5))
        assertEquals(20, NumberPuzzleEngine.evaluatePair(4, "×", 5))

        // 4. Coordinate Shooter
        val tEasy = CoordinateShooterEngine.nextTarget(GameDifficulty.EASY, rng)
        assertTrue(tEasy.x in 0..4 && tEasy.y in 0..4)
        assertTrue(CoordinateShooterEngine.isHit(CoordTarget(2, 3), 2, 3))
        assertEquals(3, CoordinateShooterEngine.distance(CoordTarget(2, 3), 0, 2))

        // 5. Pattern Riddle
        val rid = PatternRiddleEngine.nextRiddle(GameDifficulty.HARD, rng)
        assertEquals(4, rid.terms.size)
        assertEquals(4, rid.choices.size)
        assertTrue(rid.answer in rid.choices)
    }
}
