package com.r.m.f.r.core.math

import java.math.BigDecimal
import java.math.MathContext
import java.math.RoundingMode
import kotlin.math.abs
import kotlin.random.Random

// -----------------------------------------------------------------------------
// LEVEL_13: Number Comparison (exact BigDecimal — zero Double usage)
// -----------------------------------------------------------------------------
enum class ComparisonRelation(val symbol: String, val labelFa: String) {
    GREATER(">", "بزرگ‌تر است از"),
    LESS("<", "کوچک‌تر است از"),
    EQUAL("=", "مساوی است با")
}

sealed class NumberComparisonResult {
    data class Success(
        val firstValue: BigDecimal,
        val secondValue: BigDecimal,
        val firstDisplay: String,
        val secondDisplay: String,
        val relation: ComparisonRelation,
        val absoluteDifference: String
    ) : NumberComparisonResult() {
        val ltrExpression: String
            get() = "$firstDisplay ${relation.symbol} $secondDisplay"
    }

    data class Error(val messageFa: String) : NumberComparisonResult()
}

// -----------------------------------------------------------------------------
// LEVEL_14: Timed Prime/Composite Game (balanced random, safe lifecycle state)
// -----------------------------------------------------------------------------
enum class GamePhase { READY, PLAYING, PAUSED, FINISHED }

data class AnswerFeedback(
    val questionNumber: Int,
    val wasCorrect: Boolean,
    val wasPrime: Boolean,
    val proofFactorPair: FactorPair? = null
)

data class PrimeGameState(
    val phase: GamePhase = GamePhase.READY,
    val remainingSeconds: Int = PrimeQuizEngine.GAME_DURATION_SECONDS,
    val score: Int = 0,
    val totalQuestions: Int = 0,
    val correctCount: Int = 0,
    val currentNumber: Int = 2,
    val currentQuestionId: Int = 0,
    val answeredQuestionId: Int = -1,
    val lastFeedback: AnswerFeedback? = null,
    val isEasyMode: Boolean = false
) {
    val wrongCount: Int get() = (totalQuestions - correctCount).coerceAtLeast(0)
    val accuracyPercent: Int
        get() = if (totalQuestions == 0) 0 else ((correctCount * 100.0) / totalQuestions).toInt()
}

object PrimeQuizEngine {
    const val GAME_DURATION_SECONDS = 60
    const val MIN_NUMBER = 2
    const val MAX_NUMBER = 500
    const val CORRECT_ANSWER_POINTS = 1
    const val WRONG_ANSWER_PENALTY = 2

    val primesInRange: List<Int> = (MIN_NUMBER..MAX_NUMBER).filter { NumberTheoryEngine.isPrime(it.toLong()) }
    val compositesInRange: List<Int> = (4..MAX_NUMBER).filter { NumberTheoryEngine.isComposite(it.toLong()) }

    /**
     * Picks a balanced random number (50% prime, 50% composite) from [2..500],
     * avoiding immediate repetition of the previous number when possible.
     */
    fun nextQuestionNumber(previousNumber: Int? = null, random: Random = Random.Default): Int {
        val pickPrime = random.nextBoolean()
        val pool = if (pickPrime) primesInRange else compositesInRange
        var candidate = pool[random.nextInt(pool.size)]
        if (pool.size > 1 && candidate == previousNumber) {
            var attempts = 0
            while (candidate == previousNumber && attempts < 8) {
                candidate = pool[random.nextInt(pool.size)]
                attempts++
            }
        }
        return candidate
    }

    fun startNewGame(
        random: Random = Random.Default,
        easyMode: Boolean = false
    ): PrimeGameState {
        return PrimeGameState(
            phase = GamePhase.PLAYING,
            remainingSeconds = GAME_DURATION_SECONDS,
            score = 0,
            totalQuestions = 0,
            correctCount = 0,
            currentNumber = if (easyMode) nextEasyNumber(null, random) else nextQuestionNumber(previousNumber = null, random = random),
            currentQuestionId = 1,
            answeredQuestionId = -1,
            lastFeedback = null,
            isEasyMode = easyMode
        )
    }

    private val easyPrimes: List<Int> = primesInRange.filter { it <= 50 }
    private val easyComposites: List<Int> = compositesInRange.filter { it <= 50 }

    private fun nextEasyNumber(previousNumber: Int?, random: Random): Int {
        val pool = if (random.nextBoolean()) easyPrimes else easyComposites
        var candidate = pool[random.nextInt(pool.size)]
        if (pool.size > 1 && candidate == previousNumber) {
            repeat(6) {
                if (candidate == previousNumber) candidate = pool[random.nextInt(pool.size)]
            }
        }
        return candidate
    }

    fun pauseGame(state: PrimeGameState): PrimeGameState =
        if (state.phase == GamePhase.PLAYING) state.copy(phase = GamePhase.PAUSED) else state

    fun resumeGame(state: PrimeGameState): PrimeGameState =
        if (state.phase == GamePhase.PAUSED && state.remainingSeconds > 0) {
            state.copy(phase = GamePhase.PLAYING)
        } else {
            state
        }

    fun tickSecond(state: PrimeGameState): PrimeGameState {
        if (state.phase != GamePhase.PLAYING) return state
        val nextSec = (state.remainingSeconds - 1).coerceAtLeast(0)
        return if (nextSec == 0) {
            state.copy(remainingSeconds = 0, phase = GamePhase.FINISHED)
        } else {
            state.copy(remainingSeconds = nextSec)
        }
    }

    fun submitAnswer(
        state: PrimeGameState,
        questionId: Int,
        chosenPrime: Boolean,
        random: Random = Random.Default
    ): PrimeGameState {
        if (state.phase != GamePhase.PLAYING) return state
        if (state.remainingSeconds <= 0) return state.copy(phase = GamePhase.FINISHED)
        // Guard against double-tap / stale submission for the same question
        if (questionId != state.currentQuestionId || state.answeredQuestionId == questionId) return state

        val current = state.currentNumber
        val actuallyPrime = NumberTheoryEngine.isPrime(current.toLong())
        val isCorrect = chosenPrime == actuallyPrime
        val penalty = if (state.isEasyMode) 0 else WRONG_ANSWER_PENALTY
        val newScore = if (isCorrect) {
            state.score + CORRECT_ANSWER_POINTS
        } else {
            (state.score - penalty).coerceAtLeast(0)
        }
        val newCorrect = if (isCorrect) state.correctCount + 1 else state.correctCount
        val proof = if (!actuallyPrime) NumberTheoryEngine.findFirstNontrivialFactorPair(current.toLong()) else null

        val nextNumber = if (state.isEasyMode) {
            nextEasyNumber(previousNumber = current, random = random)
        } else {
            nextQuestionNumber(previousNumber = current, random = random)
        }
        return state.copy(
            score = newScore,
            totalQuestions = state.totalQuestions + 1,
            correctCount = newCorrect,
            currentNumber = nextNumber,
            currentQuestionId = state.currentQuestionId + 1,
            answeredQuestionId = questionId,
            lastFeedback = AnswerFeedback(
                questionNumber = current,
                wasCorrect = isCorrect,
                wasPrime = actuallyPrime,
                proofFactorPair = proof
            )
        )
    }
}

// -----------------------------------------------------------------------------
// LEVEL_15: Standard Scientific Notation (a × 10ⁿ, 1 ≤ |a| < 10, BigDecimal)
// -----------------------------------------------------------------------------
sealed class ScientificNotationResult {
    data class Success(
        val originalNormalized: String,
        val coefficient: BigDecimal,
        val coefficientDisplay: String,
        val exponent: Int,
        val isZero: Boolean,
        val formattedSuperscript: String,
        val formattedCaret: String,
        val significantDigitsUsed: Int?,
        val shiftSteps: Int,
        val explanationFa: String
    ) : ScientificNotationResult()

    data class Error(val messageFa: String) : ScientificNotationResult()
}

// -----------------------------------------------------------------------------
// LEVEL_16: Safe Algebraic Expression Evaluator (BigDecimal, no eval)
// -----------------------------------------------------------------------------
sealed class AlgebraicEvalResult {
    data class Success(
        val originalExpression: String,
        val substitutedExpression: String,
        val numericResult: BigDecimal,
        val resultDisplay: String,
        val variablesUsed: Map<String, BigDecimal>,
        val stepsFa: List<String>
    ) : AlgebraicEvalResult()

    data class Error(val messageFa: String) : AlgebraicEvalResult()
}

/**
 * Pure Kotlin math engines supporting Batch 4 sections (LEVEL_13..LEVEL_16).
 */
object Batch4MathEngine {

    const val MAX_COMPARE_LENGTH = 60
    const val MAX_SCIENTIFIC_LENGTH = 80
    const val MAX_SIG_DIGITS = 30
    const val MAX_EXPRESSION_LENGTH = 200
    const val MAX_PARSER_DEPTH = 64

    private val DIVISION_CONTEXT = MathContext(34, RoundingMode.HALF_UP)

    fun toSignedSuperscript(exponent: Int): String {
        val absSuper = NumberTheoryEngine.toSuperscript(abs(exponent))
        return if (exponent < 0) "\u207B$absSuper" else absSuper
    }

    // -------------------------------------------------------------------------
    // LEVEL_13: Exact BigDecimal Comparison
    // -------------------------------------------------------------------------
    fun compareNumbers(firstRaw: String, secondRaw: String): NumberComparisonResult {
        val normA = NumberTheoryEngine.normalizeNumericInput(firstRaw)
        val normB = NumberTheoryEngine.normalizeNumericInput(secondRaw)
        if (normA.isEmpty() || normB.isEmpty()) {
            return NumberComparisonResult.Error("لطفاً هر دو عدد را وارد کنید.")
        }
        val lowA = normA.lowercase()
        val lowB = normB.lowercase()
        if (lowA.contains("nan") || lowA.contains("inf") || lowB.contains("nan") || lowB.contains("inf")) {
            return NumberComparisonResult.Error("مقدار واردشده یک عدد حقیقی معتبر نیست.")
        }
        if (normA.length > MAX_COMPARE_LENGTH || normB.length > MAX_COMPARE_LENGTH) {
            return NumberComparisonResult.Error("تعداد نویسه‌های هر عدد نباید بیشتر از 60 باشد.")
        }

        val a = NumberTheoryEngine.parseBigDecimalStrict(firstRaw)
            ?: return NumberComparisonResult.Error("عدد اول معتبر نیست. فقط عدد صحیح یا اعشاری وارد کنید.")
        val b = NumberTheoryEngine.parseBigDecimalStrict(secondRaw)
            ?: return NumberComparisonResult.Error("عدد دوم معتبر نیست. فقط عدد صحیح یا اعشاری وارد کنید.")

        val relation = when {
            a.compareTo(b) > 0 -> ComparisonRelation.GREATER
            a.compareTo(b) < 0 -> ComparisonRelation.LESS
            else -> ComparisonRelation.EQUAL
        }
        val diff = a.subtract(b).abs()

        return NumberComparisonResult.Success(
            firstValue = a,
            secondValue = b,
            firstDisplay = NumberTheoryEngine.formatCleanDecimal(a),
            secondDisplay = NumberTheoryEngine.formatCleanDecimal(b),
            relation = relation,
            absoluteDifference = NumberTheoryEngine.formatCleanDecimal(diff)
        )
    }

    // -------------------------------------------------------------------------
    // LEVEL_15: Standard Scientific Notation (NO toEngineeringString!)
    // -------------------------------------------------------------------------
    fun toScientificNotation(rawInput: String, sigDigitsRaw: String = ""): ScientificNotationResult {
        val norm = NumberTheoryEngine.normalizeNumericInput(rawInput)
        if (norm.isEmpty()) {
            return ScientificNotationResult.Error("لطفاً یک عدد وارد کنید.")
        }
        val lowered = norm.lowercase()
        if (lowered.contains("nan") || lowered.contains("inf")) {
            return ScientificNotationResult.Error("مقدار واردشده یک عدد حقیقی معتبر نیست.")
        }
        if (norm.length > MAX_SCIENTIFIC_LENGTH) {
            return ScientificNotationResult.Error("تعداد نویسه‌های عدد بیش از حد مجاز است (حداکثر 80 نویسه).")
        }

        val parsed = NumberTheoryEngine.parseBigDecimalStrict(rawInput)
            ?: return ScientificNotationResult.Error("ورودی نامعتبر است. لطفاً یک عدد صحیح یا اعشاری معتبر وارد کنید.")

        val normSig = NumberTheoryEngine.normalizeNumericInput(sigDigitsRaw)
        val sigDigits: Int? = if (normSig.isEmpty()) {
            null
        } else {
            val s = NumberTheoryEngine.parseSignedLong(normSig)
                ?: return ScientificNotationResult.Error("تعداد ارقام معنادار باید یک عدد صحیح مثبت باشد.")
            if (s < 1L || s > MAX_SIG_DIGITS.toLong()) {
                return ScientificNotationResult.Error("تعداد ارقام معنادار باید بین 1 تا 30 باشد.")
            }
            s.toInt()
        }

        if (parsed.compareTo(BigDecimal.ZERO) == 0) {
            return ScientificNotationResult.Success(
                originalNormalized = "0",
                coefficient = BigDecimal.ZERO,
                coefficientDisplay = "0",
                exponent = 0,
                isZero = true,
                formattedSuperscript = "0",
                formattedCaret = "0",
                significantDigitsUsed = sigDigits,
                shiftSteps = 0,
                explanationFa = "عدد صفر را نمی‌توان به شکل a × 10ⁿ با 1 ≤ |a| < 10 نوشت؛ بنابراین نمایش استاندارد آن همان 0 است."
            )
        }

        val working = if (sigDigits != null) {
            parsed.round(MathContext(sigDigits, RoundingMode.HALF_UP))
        } else {
            parsed
        }
        val stripped = working.stripTrailingZeros()
        val exponent = stripped.precision() - stripped.scale() - 1
        val coefficient = stripped.movePointLeft(exponent).stripTrailingZeros()
        val coeffDisplay = NumberTheoryEngine.formatCleanDecimal(coefficient)
        val superExpr = "$coeffDisplay × 10${toSignedSuperscript(exponent)}"
        val caretExpr = "$coeffDisplay × 10^$exponent"
        val steps = abs(exponent)

        val explanation = when {
            exponent > 0 ->
                "ممیز $steps رقم به سمت چپ جابه‌جا شد تا ضریب در بازهٔ 1 تا 10 قرار گیرد؛ بنابراین توان 10 برابر +$exponent است."
            exponent < 0 ->
                "ممیز $steps رقم به سمت راست جابه‌جا شد تا ضریب در بازهٔ 1 تا 10 قرار گیرد؛ بنابراین توان 10 برابر $exponent است."
            else ->
                "قدر مطلق این عدد از قبل در بازهٔ 1 تا 10 قرار دارد؛ بنابراین ممیز جابه‌جا نشد و توان 10 برابر 0 است."
        }

        return ScientificNotationResult.Success(
            originalNormalized = NumberTheoryEngine.formatCleanDecimal(parsed),
            coefficient = coefficient,
            coefficientDisplay = coeffDisplay,
            exponent = exponent,
            isZero = false,
            formattedSuperscript = superExpr,
            formattedCaret = caretExpr,
            significantDigitsUsed = sigDigits,
            shiftSteps = steps,
            explanationFa = explanation
        )
    }

    // -------------------------------------------------------------------------
    // LEVEL_16: Safe Algebraic Expression Evaluator (NO eval, NO silent skip)
    // -------------------------------------------------------------------------
    fun evaluateAlgebraicExpression(
        expressionRaw: String,
        variablesRaw: String
    ): AlgebraicEvalResult {
        val exprNorm = normalizeAlgebraicInput(expressionRaw)
        if (exprNorm.isEmpty()) {
            return AlgebraicEvalResult.Error("لطفاً یک عبارت جبری وارد کنید.")
        }
        if (exprNorm.length > MAX_EXPRESSION_LENGTH) {
            return AlgebraicEvalResult.Error("طول عبارت بیش از حد مجاز است (حداکثر 200 نویسه).")
        }

        val variables = when (val parsedVars = parseVariables(variablesRaw)) {
            is VarParseResult.Success -> parsedVars.values
            is VarParseResult.Error -> return AlgebraicEvalResult.Error(parsedVars.messageFa)
        }

        val tokens = when (val lex = tokenize(exprNorm)) {
            is LexResult.Success -> lex.tokens
            is LexResult.Error -> return AlgebraicEvalResult.Error(lex.messageFa)
        }
        if (tokens.isEmpty()) {
            return AlgebraicEvalResult.Error("لطفاً یک عبارت جبری معتبر وارد کنید.")
        }

        val parser = AlgebraicParser(tokens, variables)
        val value = when (val eval = parser.parse()) {
            is ParseOutcome.Success -> eval.value
            is ParseOutcome.Error -> return AlgebraicEvalResult.Error(eval.messageFa)
        }

        val substituted = buildSubstitutedExpression(tokens, variables)
        val cleanResult = NumberTheoryEngine.formatCleanDecimal(value)
        val steps = buildList {
            if (parser.usedVariables.isNotEmpty()) {
                val bindings = parser.usedVariables.entries.joinToString(" , ") { (k, v) ->
                    "$k = ${NumberTheoryEngine.formatCleanDecimal(v)}"
                }
                add("مقادیر متغیرها: $bindings")
                add("جایگذاری در عبارت: $substituted")
            } else {
                add("عبارت عددی: $substituted")
            }
            add("نتیجهٔ نهایی: $cleanResult")
        }

        return AlgebraicEvalResult.Success(
            originalExpression = exprNorm,
            substitutedExpression = substituted,
            numericResult = value,
            resultDisplay = cleanResult,
            variablesUsed = parser.usedVariables,
            stepsFa = steps
        )
    }

    private fun normalizeAlgebraicInput(raw: String): String {
        val cleaned = NumberTheoryEngine.normalizeNumericInput(raw)
        return buildString(cleaned.length) {
            for (ch in cleaned) {
                when (ch) {
                    '×', '·' -> append('*')
                    '÷' -> append('/')
                    '،' -> append(',')
                    else -> append(ch)
                }
            }
        }.trim()
    }

    private sealed class VarParseResult {
        data class Success(val values: Map<String, BigDecimal>) : VarParseResult()
        data class Error(val messageFa: String) : VarParseResult()
    }

    private fun parseVariables(raw: String): VarParseResult {
        val norm = normalizeAlgebraicInput(raw).replace(" ", "")
        if (norm.isEmpty()) return VarParseResult.Success(emptyMap())

        val map = LinkedHashMap<String, BigDecimal>()
        val entries = norm.split(',')
        for (entry in entries) {
            if (entry.isEmpty()) {
                return VarParseResult.Error("تعریف متغیرها ناقص است (کاما اضافی وجود دارد).")
            }
            val eqIndex = entry.indexOf('=')
            if (eqIndex <= 0 || eqIndex != entry.lastIndexOf('=') || eqIndex == entry.lastIndex) {
                return VarParseResult.Error("قالب مقداردهی «$entry» نادرست است. مثال صحیح: a=1, b=5")
            }
            val name = entry.substring(0, eqIndex)
            val valStr = entry.substring(eqIndex + 1)
            if (!Regex("""^[A-Za-z_][A-Za-z0-9_]*$""").matches(name)) {
                return VarParseResult.Error("نام متغیر «$name» مجاز نیست. از حروف انگلیسی مثل a، b یا x استفاده کنید.")
            }
            val num = NumberTheoryEngine.parseBigDecimalStrict(valStr)
                ?: return VarParseResult.Error("مقدار متغیر «$name» باید یک عدد معتبر باشد.")
            map[name] = num
        }
        return VarParseResult.Success(map)
    }

    private sealed class Token {
        data class NumberLit(val value: BigDecimal, val raw: String) : Token()
        data class Ident(val name: String) : Token()
        data class Op(val symbol: Char) : Token()
        data object LParen : Token()
        data object RParen : Token()
    }

    private sealed class LexResult {
        data class Success(val tokens: List<Token>) : LexResult()
        data class Error(val messageFa: String) : LexResult()
    }

    private fun tokenize(expr: String): LexResult {
        val tokens = ArrayList<Token>()
        var i = 0
        while (i < expr.length) {
            val ch = expr[i]
            when {
                ch.isWhitespace() -> i++
                ch == '+' || ch == '-' || ch == '*' || ch == '/' -> {
                    tokens.add(Token.Op(ch))
                    i++
                }
                ch == '(' -> {
                    tokens.add(Token.LParen)
                    i++
                }
                ch == ')' -> {
                    tokens.add(Token.RParen)
                    i++
                }
                ch in '0'..'9' || ch == '.' -> {
                    val start = i
                    var dotCount = 0
                    while (i < expr.length && (expr[i] in '0'..'9' || expr[i] == '.')) {
                        if (expr[i] == '.') dotCount++
                        i++
                    }
                    val rawNum = expr.substring(start, i)
                    if (dotCount > 1 || rawNum == ".") {
                        return LexResult.Error("عدد اعشاری «$rawNum» نامعتبر است.")
                    }
                    val bd = runCatching { BigDecimal(rawNum) }.getOrNull()
                        ?: return LexResult.Error("عدد «$rawNum» نامعتبر است.")
                    tokens.add(Token.NumberLit(bd, rawNum))
                }
                (ch in 'A'..'Z') || (ch in 'a'..'z') || ch == '_' -> {
                    val start = i
                    while (i < expr.length && (
                        expr[i] in 'A'..'Z' ||
                            expr[i] in 'a'..'z' ||
                            expr[i] in '0'..'9' ||
                            expr[i] == '_'
                        )
                    ) {
                        i++
                    }
                    tokens.add(Token.Ident(expr.substring(start, i)))
                }
                else -> {
                    return LexResult.Error("نویسهٔ غیرمجاز «$ch» در عبارت وجود دارد. فقط اعداد، متغیرهای انگلیسی، + - * / و پرانتز مجازند.")
                }
            }
        }
        return LexResult.Success(tokens)
    }

    private fun buildSubstitutedExpression(
        tokens: List<Token>,
        variables: Map<String, BigDecimal>
    ): String {
        val sb = StringBuilder()
        tokens.forEachIndexed { idx, token ->
            val prev = tokens.getOrNull(idx - 1)
            val needsSpace = when {
                idx == 0 -> false
                prev is Token.LParen || token is Token.RParen -> false
                token is Token.Op && prev is Token.Op -> true
                token is Token.Op && (token.symbol == '+' || token.symbol == '-') && prev is Token.LParen -> false
                else -> true
            }
            if (needsSpace) sb.append(' ')
            when (token) {
                is Token.NumberLit -> sb.append(token.raw)
                is Token.Ident -> {
                    val v = variables[token.name]
                    if (v != null) {
                        val clean = NumberTheoryEngine.formatCleanDecimal(v)
                        if (v.signum() < 0) sb.append("($clean)") else sb.append(clean)
                    } else {
                        sb.append(token.name)
                    }
                }
                is Token.Op -> sb.append(if (token.symbol == '*') '×' else if (token.symbol == '/') '÷' else token.symbol)
                Token.LParen -> sb.append('(')
                Token.RParen -> sb.append(')')
            }
        }
        return sb.toString()
    }

    private sealed class ParseOutcome {
        data class Success(val value: BigDecimal) : ParseOutcome()
        data class Error(val messageFa: String) : ParseOutcome()
    }

    private class ParserException(messageFa: String) : RuntimeException(messageFa)

    private class AlgebraicParser(
        private val tokens: List<Token>,
        private val variables: Map<String, BigDecimal>
    ) {
        private var pos = 0
        private var depth = 0
        val usedVariables = LinkedHashMap<String, BigDecimal>()

        fun parse(): ParseOutcome {
            return try {
                val result = parseExpression()
                if (pos < tokens.size) {
                    val extra = tokens[pos]
                    when {
                        extra is Token.Ident || extra is Token.LParen ->
                            throw ParserException("عبارت نامعتبر است. برای ضرب بین عدد، متغیر یا پرانتز از علامت * استفاده کنید (مثلاً 2*a).")
                        extra is Token.RParen ->
                            throw ParserException("پرانتز بسته اضافی در عبارت وجود دارد.")
                        else ->
                            throw ParserException("ساختار عبارت کامل یا معتبر نیست.")
                    }
                }
                ParseOutcome.Success(result)
            } catch (e: ParserException) {
                ParseOutcome.Error(e.message ?: "عبارت نامعتبر است.")
            } catch (_: ArithmeticException) {
                ParseOutcome.Error("خطای محاسباتی در تقسیم رخ داد.")
            }
        }

        private fun peek(): Token? = tokens.getOrNull(pos)

        private fun consume(): Token = tokens[pos++]

        private fun parseExpression(): BigDecimal {
            var left = parseTerm()
            while (true) {
                val t = peek()
                if (t is Token.Op && (t.symbol == '+' || t.symbol == '-')) {
                    consume()
                    val right = parseTerm()
                    left = if (t.symbol == '+') left.add(right) else left.subtract(right)
                } else {
                    break
                }
            }
            return left
        }

        private fun parseTerm(): BigDecimal {
            var left = parseUnary()
            while (true) {
                val t = peek()
                if (t is Token.Op && (t.symbol == '*' || t.symbol == '/')) {
                    consume()
                    val right = parseUnary()
                    left = if (t.symbol == '*') {
                        left.multiply(right, DIVISION_CONTEXT)
                    } else {
                        if (right.compareTo(BigDecimal.ZERO) == 0) {
                            throw ParserException("خطا: تقسیم بر صفر مجاز نیست.")
                        }
                        left.divide(right, DIVISION_CONTEXT)
                    }
                } else {
                    break
                }
            }
            return left
        }

        private fun parseUnary(): BigDecimal {
            val t = peek()
            if (t is Token.Op && (t.symbol == '+' || t.symbol == '-')) {
                if (++depth > MAX_PARSER_DEPTH) {
                    throw ParserException("عمق پرانتزها یا عملگرها بیش از حد مجاز است.")
                }
                consume()
                val operand = parseUnary()
                depth--
                return if (t.symbol == '-') operand.negate() else operand
            }
            return parsePrimary()
        }

        private fun parsePrimary(): BigDecimal {
            val t = peek() ?: throw ParserException("عبارت ناقص است؛ بعد از عملگر باید عدد یا متغیر بیاید.")
            return when (t) {
                is Token.NumberLit -> {
                    consume()
                    t.value
                }
                is Token.Ident -> {
                    consume()
                    val bound = variables[t.name]
                        ?: throw ParserException("مقدار متغیر «${t.name}» تعریف نشده است. آن را در کادر متغیرها وارد کنید (مثلاً ${t.name}=2).")
                    usedVariables[t.name] = bound
                    bound
                }
                Token.LParen -> {
                    if (++depth > MAX_PARSER_DEPTH) {
                        throw ParserException("عمق پرانتزها بیش از حد مجاز است.")
                    }
                    consume()
                    if (peek() is Token.RParen) {
                        throw ParserException("پرانتز خالی () مجاز نیست.")
                    }
                    val inner = parseExpression()
                    if (peek() !is Token.RParen) {
                        throw ParserException("پرانتز باز بسته نشده است.")
                    }
                    consume()
                    depth--
                    inner
                }
                Token.RParen -> throw ParserException("پرانتز بسته بدون پرانتز باز مجاز نیست.")
                is Token.Op -> throw ParserException("قرارگیری نامعتبر عملگر «${t.symbol}» در عبارت.")
            }
        }
    }
}
