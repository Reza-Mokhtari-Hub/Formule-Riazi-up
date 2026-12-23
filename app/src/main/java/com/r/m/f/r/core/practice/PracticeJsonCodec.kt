package com.r.m.f.r.core.practice

import com.r.m.f.r.feature.learning.VisualSpec

/**
 * Dependency-free pure Kotlin JSON codec so session, skill mastery, adaptive state,
 * and mistake notebook persistence work identically on Android (API 21..36) and
 * pure JVM unit tests without `org.json` Android stub issues or extra dependencies.
 */
object PracticeJsonCodec {

    fun encodePracticeSession(session: SavedPracticeSession): String = obj(
        "moduleKey" to str(session.moduleKey),
        "difficultyMode" to str(session.difficultyMode.name),
        "activeLevel" to str(session.activeLevel.name),
        "isSmartReview" to bool(session.isSmartReview),
        "isPoolExhausted" to bool(session.isPoolExhausted),
        "questions" to arr(session.questions.map(::encodeQuestionJson)),
        "selectedAnswers" to intMapObj(session.selectedAnswers),
        "hintsRevealed" to intMapObj(session.hintsRevealed)
    )

    fun decodePracticeSession(raw: String?): SavedPracticeSession? {
        if (raw.isNullOrBlank()) return null
        val root = runCatching { JsonReader(raw).parseValue() as? Map<*, *> }.getOrNull() ?: return null
        val moduleKey = root["moduleKey"] as? String ?: return null
        val mode = parseEnum<DifficultyMode>(root["difficultyMode"] as? String) ?: DifficultyMode.ADAPTIVE
        val level = parseEnum<DifficultyLevel>(root["activeLevel"] as? String) ?: DifficultyLevel.MEDIUM
        val questions = (root["questions"] as? List<*>)
            ?.mapNotNull { decodeQuestionMap(it as? Map<*, *>) }
            .orEmpty()
        val selected = decodeIntMap(root["selectedAnswers"] as? Map<*, *>)
        val hints = decodeIntMap(root["hintsRevealed"] as? Map<*, *>)
        return SavedPracticeSession(
            moduleKey = moduleKey,
            difficultyMode = mode,
            activeLevel = level,
            questions = questions,
            selectedAnswers = selected,
            hintsRevealed = hints,
            isSmartReview = root["isSmartReview"] as? Boolean ?: false,
            isPoolExhausted = root["isPoolExhausted"] as? Boolean ?: false
        )
    }

    fun encodeQuizSession(session: SavedQuizSession): String = obj(
        "moduleKey" to str(session.moduleKey),
        "submitted" to bool(session.submitted),
        "isPoolExhausted" to bool(session.isPoolExhausted),
        "isSmartReview" to bool(session.isSmartReview),
        "questions" to arr(session.questions.map(::encodeQuestionJson)),
        "answers" to intMapObj(session.answers)
    )

    fun decodeQuizSession(raw: String?): SavedQuizSession? {
        if (raw.isNullOrBlank()) return null
        val root = runCatching { JsonReader(raw).parseValue() as? Map<*, *> }.getOrNull() ?: return null
        val moduleKey = root["moduleKey"] as? String ?: return null
        val questions = (root["questions"] as? List<*>)
            ?.mapNotNull { decodeQuestionMap(it as? Map<*, *>) }
            .orEmpty()
        val answers = decodeIntMap(root["answers"] as? Map<*, *>)
        return SavedQuizSession(
            moduleKey = moduleKey,
            questions = questions,
            answers = answers,
            submitted = root["submitted"] as? Boolean ?: false,
            isPoolExhausted = root["isPoolExhausted"] as? Boolean ?: false,
            isSmartReview = root["isSmartReview"] as? Boolean ?: false
        )
    }

    fun encodeSkillMasteryMap(skills: Map<String, SkillMasteryStats>): String = arr(
        skills.values.map { s ->
            obj(
                "skillTag" to str(s.skillTag),
                "attempts" to num(s.attempts),
                "correct" to num(s.correct),
                "leitnerBox" to num(s.leitnerBox),
                "lastPracticedEpochMs" to num(s.lastPracticedEpochMs)
            )
        }
    )

    fun decodeSkillMasteryMap(raw: String?): Map<String, SkillMasteryStats> {
        if (raw.isNullOrBlank()) return emptyMap()
        val list = runCatching { JsonReader(raw).parseValue() as? List<*> }.getOrNull() ?: return emptyMap()
        val result = LinkedHashMap<String, SkillMasteryStats>(list.size)
        for (item in list) {
            val map = item as? Map<*, *> ?: continue
            val tag = map["skillTag"] as? String ?: continue
            result[tag] = SkillMasteryStats(
                skillTag = tag,
                attempts = asInt(map["attempts"], 0),
                correct = asInt(map["correct"], 0),
                leitnerBox = asInt(map["leitnerBox"], 0).coerceIn(0, 5),
                lastPracticedEpochMs = asLong(map["lastPracticedEpochMs"], 0L)
            )
        }
        return result
    }

    fun encodeAdaptiveState(state: AdaptiveDifficultyState): String = obj(
        "mode" to str(state.mode.name),
        "currentLevel" to str(state.currentLevel.name),
        "consecutiveCorrect" to num(state.consecutiveCorrect),
        "consecutiveWrong" to num(state.consecutiveWrong)
    )

    fun decodeAdaptiveState(raw: String?): AdaptiveDifficultyState {
        if (raw.isNullOrBlank()) return AdaptiveDifficultyState()
        val map = runCatching { JsonReader(raw).parseValue() as? Map<*, *> }.getOrNull()
            ?: return AdaptiveDifficultyState()
        return AdaptiveDifficultyState(
            mode = parseEnum<DifficultyMode>(map["mode"] as? String) ?: DifficultyMode.ADAPTIVE,
            currentLevel = parseEnum<DifficultyLevel>(map["currentLevel"] as? String) ?: DifficultyLevel.MEDIUM,
            consecutiveCorrect = asInt(map["consecutiveCorrect"], 0),
            consecutiveWrong = asInt(map["consecutiveWrong"], 0)
        )
    }

    fun encodeMistakes(mistakes: List<MistakeEntry>): String = arr(
        mistakes.map { entry ->
            obj(
                "id" to str(entry.id),
                "moduleKey" to str(entry.moduleKey),
                "wrongOptionIndex" to num(entry.wrongOptionIndex),
                "recordedAtEpochMs" to num(entry.recordedAtEpochMs),
                "reviewAttempts" to num(entry.reviewAttempts),
                "question" to encodeQuestionJson(entry.question)
            )
        }
    )

    fun decodeMistakes(raw: String?): List<MistakeEntry> {
        if (raw.isNullOrBlank()) return emptyList()
        val list = runCatching { JsonReader(raw).parseValue() as? List<*> }.getOrNull() ?: return emptyList()
        return list.mapNotNull { item ->
            val map = item as? Map<*, *> ?: return@mapNotNull null
            val id = map["id"] as? String ?: return@mapNotNull null
            val moduleKey = map["moduleKey"] as? String ?: return@mapNotNull null
            val question = decodeQuestionMap(map["question"] as? Map<*, *>) ?: return@mapNotNull null
            MistakeEntry(
                id = id,
                moduleKey = moduleKey,
                question = question,
                wrongOptionIndex = asInt(map["wrongOptionIndex"], -1),
                recordedAtEpochMs = asLong(map["recordedAtEpochMs"], 0L),
                reviewAttempts = asInt(map["reviewAttempts"], 0)
            )
        }
    }

    private fun encodeQuestionJson(q: GeneratedQuestion): String = obj(
        "id" to str(q.id),
        "templateId" to str(q.templateId),
        "moduleKey" to str(q.moduleKey),
        "skillTag" to str(q.skillTag),
        "difficulty" to str(q.difficulty.name),
        "semanticFingerprint" to str(q.semanticFingerprint),
        "prompt" to str(q.prompt),
        "mathExpression" to nullableStr(q.mathExpression),
        "options" to arr(q.options.map(::str)),
        "correctOptionIndex" to num(q.correctOptionIndex),
        "steps" to arr(q.steps.map(::str)),
        "explanation" to str(q.explanation),
        "visual" to (q.visual?.let(::encodeVisualJson) ?: "null"),
        "learningObjective" to nullableStr(q.learningObjective)
    )

    private fun decodeQuestionMap(map: Map<*, *>?): GeneratedQuestion? {
        if (map == null) return null
        val id = map["id"] as? String ?: return null
        val templateId = map["templateId"] as? String ?: return null
        val moduleKey = map["moduleKey"] as? String ?: return null
        val skillTag = map["skillTag"] as? String ?: return null
        val difficulty = parseEnum<DifficultyLevel>(map["difficulty"] as? String) ?: DifficultyLevel.MEDIUM
        val fingerprint = map["semanticFingerprint"] as? String ?: return null
        val prompt = map["prompt"] as? String ?: return null
        val options = (map["options"] as? List<*>)?.mapNotNull { it as? String } ?: return null
        val correctIndex = asInt(map["correctOptionIndex"], -1)
        val steps = (map["steps"] as? List<*>)?.mapNotNull { it as? String }.orEmpty()
        val explanation = map["explanation"] as? String ?: return null
        val q = GeneratedQuestion(
            id = id,
            templateId = templateId,
            moduleKey = moduleKey,
            skillTag = skillTag,
            difficulty = difficulty,
            semanticFingerprint = fingerprint,
            prompt = prompt,
            mathExpression = map["mathExpression"] as? String,
            options = options,
            correctOptionIndex = correctIndex,
            steps = steps,
            explanation = explanation,
            visual = decodeVisualMap(map["visual"] as? Map<*, *>),
            learningObjective = map["learningObjective"] as? String
        )
        return q.takeIf { it.isValid() }
    }

    private fun encodeVisualJson(v: VisualSpec): String = when (v) {
        is VisualSpec.FractionBarSpec -> obj(
            "type" to str("FractionBarSpec"),
            "numerator" to num(v.numerator),
            "denominator" to num(v.denominator),
            "label" to str(v.label)
        )
        is VisualSpec.FractionCompareSpec -> obj(
            "type" to str("FractionCompareSpec"),
            "leftNum" to num(v.leftNum),
            "leftDen" to num(v.leftDen),
            "rightNum" to num(v.rightNum),
            "rightDen" to num(v.rightDen),
            "operator" to str(v.operator)
        )
        is VisualSpec.FractionNumberLineSpec -> obj(
            "type" to str("FractionNumberLineSpec"),
            "numerator" to num(v.numerator),
            "denominator" to num(v.denominator),
            "maxWhole" to num(v.maxWhole),
            "label" to str(v.label)
        )
        is VisualSpec.FractionOfAmountSpec -> obj(
            "type" to str("FractionOfAmountSpec"),
            "numerator" to num(v.numerator),
            "denominator" to num(v.denominator),
            "totalAmount" to num(v.totalAmount),
            "label" to str(v.label)
        )
        is VisualSpec.DecimalPlaceSpec -> obj(
            "type" to str("DecimalPlaceSpec"),
            "number" to str(v.number),
            "highlightZeroNote" to bool(v.highlightZeroNote)
        )
        is VisualSpec.DecimalNumberLineSpec -> obj(
            "type" to str("DecimalNumberLineSpec"),
            "value" to v.value.toString(),
            "start" to num(v.start),
            "end" to num(v.end)
        )
        is VisualSpec.DecimalRoundingSpec -> obj(
            "type" to str("DecimalRoundingSpec"),
            "original" to str(v.original),
            "rounded" to str(v.rounded),
            "targetPlaceLabel" to str(v.targetPlaceLabel),
            "decidingDigit" to num(v.decidingDigit)
        )
        is VisualSpec.RatioBarSpec -> obj(
            "type" to str("RatioBarSpec"),
            "left" to num(v.left),
            "right" to num(v.right),
            "leftLabel" to str(v.leftLabel),
            "rightLabel" to str(v.rightLabel)
        )
        is VisualSpec.ProportionTableSpec -> obj(
            "type" to str("ProportionTableSpec"),
            "topHeader" to str(v.topHeader),
            "bottomHeader" to str(v.bottomHeader),
            "columns" to arr(v.columns.map { pair -> arr(listOf(str(pair.first), str(pair.second))) })
        )
        is VisualSpec.InverseProportionBarSpec -> obj(
            "type" to str("InverseProportionBarSpec"),
            "workers1" to num(v.workers1),
            "days1" to num(v.days1),
            "workers2" to num(v.workers2),
            "days2" to num(v.days2),
            "label" to str(v.label)
        )
        is VisualSpec.ScaleMapDiagramSpec -> obj(
            "type" to str("ScaleMapDiagramSpec"),
            "mapCm" to num(v.mapCm),
            "realMeters" to num(v.realMeters),
            "scalePerCm" to num(v.scalePerCm),
            "label" to str(v.label)
        )
        is VisualSpec.PercentageGridSpec -> obj(
            "type" to str("PercentageGridSpec"),
            "percent" to num(v.percent),
            "label" to str(v.label)
        )
        is VisualSpec.PercentPieChartSpec -> obj(
            "type" to str("PercentPieChartSpec"),
            "slices" to arr(v.slices.map { s -> arr(listOf(str(s.first), num(s.second))) }),
            "label" to str(v.label)
        )
        is VisualSpec.PercentChangeBarSpec -> obj(
            "type" to str("PercentChangeBarSpec"),
            "oldValue" to num(v.oldValue),
            "newValue" to num(v.newValue),
            "label" to str(v.label)
        )
        is VisualSpec.SquareRootBracketSpec -> obj(
            "type" to str("SquareRootBracketSpec"),
            "radicand" to num(v.radicand),
            "lowerRoot" to num(v.lowerRoot),
            "upperRoot" to num(v.upperRoot)
        )
        is VisualSpec.IntegerNumberLineSpec -> obj(
            "type" to str("IntegerNumberLineSpec"),
            "value" to num(v.value),
            "highlightOpposite" to bool(v.highlightOpposite)
        )
        is VisualSpec.BalanceEquationSpec -> obj(
            "type" to str("BalanceEquationSpec"),
            "leftLabel" to str(v.leftLabel),
            "rightLabel" to str(v.rightLabel),
            "isBalanced" to bool(v.isBalanced)
        )
        is VisualSpec.PatternSequenceSpec -> obj(
            "type" to str("PatternSequenceSpec"),
            "counts" to arr(v.counts.map { num(it) }),
            "label" to str(v.label)
        )
        is VisualSpec.AlgebraTilesSpec -> obj(
            "type" to str("AlgebraTilesSpec"),
            "xCount" to num(v.xCount),
            "unitCount" to num(v.unitCount),
            "negXCount" to num(v.negXCount),
            "negUnitCount" to num(v.negUnitCount),
            "label" to str(v.label)
        )
        is VisualSpec.EquationStepsSpec -> obj(
            "type" to str("EquationStepsSpec"),
            "steps" to arr(v.steps.map { s -> arr(listOf(str(s.first), str(s.second))) }),
            "label" to str(v.label)
        )
        is VisualSpec.FiguralPatternSpec -> obj(
            "type" to str("FiguralPatternSpec"),
            "stageCounts" to arr(v.stageCounts.map { num(it) }),
            "shapeKind" to str(v.shapeKind),
            "label" to str(v.label)
        )
        is VisualSpec.SequenceDifferenceSpec -> obj(
            "type" to str("SequenceDifferenceSpec"),
            "terms" to arr(v.terms.map { num(it) }),
            "differences" to arr(v.differences.map { num(it) }),
            "isGeometric" to bool(v.isGeometric),
            "label" to str(v.label)
        )
        is VisualSpec.AngleDiagramSpec -> obj(
            "type" to str("AngleDiagramSpec"),
            "degrees" to num(v.degrees),
            "label" to str(v.label)
        )
        is VisualSpec.CoordinatePointSpec -> obj(
            "type" to str("CoordinatePointSpec"),
            "points" to arr(v.points.map { p -> arr(listOf(num(p.first), num(p.second))) }),
            "label" to str(v.label)
        )
        is VisualSpec.ParallelTransversalSpec -> obj(
            "type" to str("ParallelTransversalSpec"),
            "acuteDegrees" to num(v.acuteDegrees),
            "label" to str(v.label)
        )
        is VisualSpec.TriangleDiagramSpec -> obj(
            "type" to str("TriangleDiagramSpec"),
            "angleA" to num(v.angleA),
            "angleB" to num(v.angleB),
            "angleC" to num(v.angleC),
            "showExterior" to bool(v.showExterior),
            "label" to str(v.label)
        )
        is VisualSpec.RightTrianglePythagorasSpec -> obj(
            "type" to str("RightTrianglePythagorasSpec"),
            "legA" to num(v.legA),
            "legB" to num(v.legB),
            "hypLabel" to str(v.hypLabel),
            "label" to str(v.label)
        )
        is VisualSpec.LinearGraphSpec -> obj(
            "type" to str("LinearGraphSpec"),
            "slopeNum" to num(v.slopeNum),
            "slopeDen" to num(v.slopeDen),
            "intercept" to num(v.intercept),
            "highlightPoints" to arr(v.highlightPoints.map { p -> arr(listOf(num(p.first), num(p.second))) }),
            "label" to str(v.label)
        )
        is VisualSpec.BarChartSpec -> obj(
            "type" to str("BarChartSpec"),
            "bars" to arr(v.bars.map { b -> arr(listOf(str(b.first), num(b.second))) }),
            "label" to str(v.label)
        )
        is VisualSpec.VennDiagramSpec -> obj(
            "type" to str("VennDiagramSpec"),
            "onlyA" to arr(v.onlyA.map(::str)),
            "both" to arr(v.both.map(::str)),
            "onlyB" to arr(v.onlyB.map(::str)),
            "label" to str(v.label)
        )
        is VisualSpec.FrequencyTableSpec -> obj(
            "type" to str("FrequencyTableSpec"),
            "rows" to arr(v.rows.map { r -> arr(listOf(str(r.first), num(r.second), num(r.third))) }),
            "label" to str(v.label)
        )
        is VisualSpec.ProbabilitySpinnerSpec -> obj(
            "type" to str("ProbabilitySpinnerSpec"),
            "sectors" to arr(v.sectors.map { s -> arr(listOf(str(s.first), num(s.second))) }),
            "label" to str(v.label)
        )
        is VisualSpec.NumberSystemNestedSpec -> obj(
            "type" to str("NumberSystemNestedSpec"),
            "highlightValue" to str(v.highlightValue),
            "highlightSystem" to str(v.highlightSystem),
            "label" to str(v.label)
        )
        is VisualSpec.SetOperationVennSpec -> obj(
            "type" to str("SetOperationVennSpec"),
            "onlyA" to arr(v.onlyA.map(::str)),
            "both" to arr(v.both.map(::str)),
            "onlyB" to arr(v.onlyB.map(::str)),
            "operation" to str(v.operation),
            "label" to str(v.label)
        )
        is VisualSpec.ObjectGroupCountSpec -> obj(
            "type" to str("ObjectGroupCountSpec"),
            "count" to num(v.count),
            "groupSize" to num(v.groupSize),
            "itemKind" to str(v.itemKind),
            "label" to str(v.label)
        )
        is VisualSpec.TenBlocksSpec -> obj(
            "type" to str("TenBlocksSpec"),
            "hundreds" to num(v.hundreds),
            "tens" to num(v.tens),
            "ones" to num(v.ones),
            "label" to str(v.label)
        )
        is VisualSpec.FrogHopLineSpec -> obj(
            "type" to str("FrogHopLineSpec"),
            "start" to num(v.start),
            "step" to num(v.step),
            "hops" to num(v.hops),
            "maxVal" to num(v.maxVal),
            "label" to str(v.label)
        )
        is VisualSpec.ColumnArithmeticSpec -> obj(
            "type" to str("ColumnArithmeticSpec"),
            "top" to num(v.top),
            "bottom" to num(v.bottom),
            "operator" to str(v.operator),
            "showCarryBorrow" to bool(v.showCarryBorrow),
            "label" to str(v.label)
        )
        is VisualSpec.DotArraySpec -> obj(
            "type" to str("DotArraySpec"),
            "rows" to num(v.rows),
            "cols" to num(v.cols),
            "highlightGroups" to bool(v.highlightGroups),
            "label" to str(v.label)
        )
        is VisualSpec.EqualSharingSpec -> obj(
            "type" to str("EqualSharingSpec"),
            "total" to num(v.total),
            "groups" to num(v.groups),
            "label" to str(v.label)
        )
        is VisualSpec.AnalogClockSpec -> obj(
            "type" to str("AnalogClockSpec"),
            "hour" to num(v.hour),
            "minute" to num(v.minute),
            "label" to str(v.label)
        )
        is VisualSpec.CoinBagSpec -> obj(
            "type" to str("CoinBagSpec"),
            "amounts" to arr(v.amounts.map(::num)),
            "label" to str(v.label)
        )
        is VisualSpec.ShapeSymmetrySpec -> obj(
            "type" to str("ShapeSymmetrySpec"),
            "shapeKind" to str(v.shapeKind),
            "symmetryLines" to num(v.symmetryLines),
            "label" to str(v.label)
        )
        is VisualSpec.RulerMeasureSpec -> obj(
            "type" to str("RulerMeasureSpec"),
            "valueCm" to v.valueCm.toString(),
            "maxCm" to num(v.maxCm),
            "label" to str(v.label)
        )
        is VisualSpec.RectangleGridAreaSpec -> obj(
            "type" to str("RectangleGridAreaSpec"),
            "width" to num(v.width),
            "height" to num(v.height),
            "showPerimeter" to bool(v.showPerimeter),
            "label" to str(v.label)
        )
        is VisualSpec.VectorArrowSpec -> obj(
            "type" to str("VectorArrowSpec"),
            "dx" to num(v.dx),
            "dy" to num(v.dy),
            "startX" to num(v.startX),
            "startY" to num(v.startY),
            "label" to str(v.label)
        )
        is VisualSpec.CircleArcAngleSpec -> obj(
            "type" to str("CircleArcAngleSpec"),
            "centralDegrees" to num(v.centralDegrees),
            "showInscribed" to bool(v.showInscribed),
            "label" to str(v.label)
        )
        is VisualSpec.IntervalLineSpec -> obj(
            "type" to str("IntervalLineSpec"),
            "minBound" to num(v.minBound),
            "maxBound" to num(v.maxBound),
            "includeMin" to bool(v.includeMin),
            "includeMax" to bool(v.includeMax),
            "label" to str(v.label)
        )
        is VisualSpec.SolidShapeSpec -> obj(
            "type" to str("SolidShapeSpec"),
            "solidKind" to str(v.solidKind),
            "dimA" to num(v.dimA),
            "dimB" to num(v.dimB),
            "dimC" to num(v.dimC),
            "label" to str(v.label)
        )
        is VisualSpec.DualLineSystemSpec -> obj(
            "type" to str("DualLineSystemSpec"),
            "a1" to num(v.a1),
            "b1" to num(v.b1),
            "c1" to num(v.c1),
            "a2" to num(v.a2),
            "b2" to num(v.b2),
            "c2" to num(v.c2),
            "intersectX" to num(v.intersectX),
            "intersectY" to num(v.intersectY),
            "label" to str(v.label)
        )
        is VisualSpec.PizzaFractionSpec -> obj(
            "type" to str("PizzaFractionSpec"),
            "slices" to num(v.slices),
            "shaded" to num(v.shaded),
            "isBar" to bool(v.isBar),
            "label" to str(v.label)
        )
        is VisualSpec.UnitCubeCuboidSpec -> obj(
            "type" to str("UnitCubeCuboidSpec"),
            "length" to num(v.length),
            "width" to num(v.width),
            "height" to num(v.height),
            "label" to str(v.label)
        )
        is VisualSpec.TransformPlaneSpec -> obj(
            "type" to str("TransformPlaneSpec"),
            "transformKind" to str(v.transformKind),
            "px" to num(v.px),
            "py" to num(v.py),
            "qx" to num(v.qx),
            "qy" to num(v.qy),
            "label" to str(v.label)
        )
        is VisualSpec.TreeDiagramSpec -> obj(
            "type" to str("TreeDiagramSpec"),
            "branchA" to num(v.branchA),
            "branchB" to num(v.branchB),
            "labelA" to str(v.labelA),
            "labelB" to str(v.labelB),
            "caption" to str(v.caption)
        )
    }

    private fun decodeVisualMap(map: Map<*, *>?): VisualSpec? {
        if (map == null) return null
        return when (map["type"] as? String) {
            "FractionBarSpec" -> VisualSpec.FractionBarSpec(
                numerator = asInt(map["numerator"], 1),
                denominator = asInt(map["denominator"], 2),
                label = map["label"] as? String ?: ""
            )
            "FractionCompareSpec" -> VisualSpec.FractionCompareSpec(
                leftNum = asInt(map["leftNum"], 1),
                leftDen = asInt(map["leftDen"], 2),
                rightNum = asInt(map["rightNum"], 1),
                rightDen = asInt(map["rightDen"], 3),
                operator = map["operator"] as? String ?: ">"
            )
            "FractionNumberLineSpec" -> VisualSpec.FractionNumberLineSpec(
                numerator = asInt(map["numerator"], 1),
                denominator = asInt(map["denominator"], 2),
                maxWhole = asInt(map["maxWhole"], 2),
                label = map["label"] as? String ?: ""
            )
            "FractionOfAmountSpec" -> VisualSpec.FractionOfAmountSpec(
                numerator = asInt(map["numerator"], 1),
                denominator = asInt(map["denominator"], 2),
                totalAmount = asInt(map["totalAmount"], 10),
                label = map["label"] as? String ?: ""
            )
            "DecimalPlaceSpec" -> VisualSpec.DecimalPlaceSpec(
                number = map["number"] as? String ?: "0",
                highlightZeroNote = map["highlightZeroNote"] as? Boolean ?: false
            )
            "DecimalNumberLineSpec" -> VisualSpec.DecimalNumberLineSpec(
                value = asDouble(map["value"], 0.5),
                start = asInt(map["start"], 0),
                end = asInt(map["end"], 2)
            )
            "DecimalRoundingSpec" -> VisualSpec.DecimalRoundingSpec(
                original = map["original"] as? String ?: "0",
                rounded = map["rounded"] as? String ?: "0",
                targetPlaceLabel = map["targetPlaceLabel"] as? String ?: "یکان",
                decidingDigit = asInt(map["decidingDigit"], 0)
            )
            "RatioBarSpec" -> VisualSpec.RatioBarSpec(
                left = asInt(map["left"], 1),
                right = asInt(map["right"], 1),
                leftLabel = map["leftLabel"] as? String ?: "",
                rightLabel = map["rightLabel"] as? String ?: ""
            )
            "ProportionTableSpec" -> {
                val cols = (map["columns"] as? List<*>)?.mapNotNull { c ->
                    val pair = c as? List<*> ?: return@mapNotNull null
                    val a = pair.getOrNull(0) as? String ?: return@mapNotNull null
                    val b = pair.getOrNull(1) as? String ?: return@mapNotNull null
                    a to b
                }.orEmpty()
                VisualSpec.ProportionTableSpec(
                    topHeader = map["topHeader"] as? String ?: "",
                    bottomHeader = map["bottomHeader"] as? String ?: "",
                    columns = cols
                )
            }
            "InverseProportionBarSpec" -> VisualSpec.InverseProportionBarSpec(
                workers1 = asInt(map["workers1"], 2),
                days1 = asInt(map["days1"], 6),
                workers2 = asInt(map["workers2"], 4),
                days2 = asInt(map["days2"], 3),
                label = map["label"] as? String ?: ""
            )
            "ScaleMapDiagramSpec" -> VisualSpec.ScaleMapDiagramSpec(
                mapCm = asInt(map["mapCm"], 3),
                realMeters = asInt(map["realMeters"], 300),
                scalePerCm = asInt(map["scalePerCm"], 100),
                label = map["label"] as? String ?: ""
            )
            "PercentageGridSpec" -> VisualSpec.PercentageGridSpec(
                percent = asInt(map["percent"], 50),
                label = map["label"] as? String ?: ""
            )
            "PercentPieChartSpec" -> {
                val slices = (map["slices"] as? List<*>)?.mapNotNull { s ->
                    val pair = s as? List<*> ?: return@mapNotNull null
                    val lbl = pair.getOrNull(0) as? String ?: return@mapNotNull null
                    lbl to asInt(pair.getOrNull(1), 0)
                }.orEmpty()
                VisualSpec.PercentPieChartSpec(
                    slices = slices,
                    label = map["label"] as? String ?: ""
                )
            }
            "PercentChangeBarSpec" -> VisualSpec.PercentChangeBarSpec(
                oldValue = asInt(map["oldValue"], 100),
                newValue = asInt(map["newValue"], 120),
                label = map["label"] as? String ?: ""
            )
            "SquareRootBracketSpec" -> VisualSpec.SquareRootBracketSpec(
                radicand = asLong(map["radicand"], 2L),
                lowerRoot = asLong(map["lowerRoot"], 1L),
                upperRoot = asLong(map["upperRoot"], 2L)
            )
            "IntegerNumberLineSpec" -> VisualSpec.IntegerNumberLineSpec(
                value = asInt(map["value"], 0),
                highlightOpposite = map["highlightOpposite"] as? Boolean ?: true
            )
            "BalanceEquationSpec" -> VisualSpec.BalanceEquationSpec(
                leftLabel = map["leftLabel"] as? String ?: "",
                rightLabel = map["rightLabel"] as? String ?: "",
                isBalanced = map["isBalanced"] as? Boolean ?: true
            )
            "PatternSequenceSpec" -> VisualSpec.PatternSequenceSpec(
                counts = (map["counts"] as? List<*>)?.map { asInt(it, 1) }.orEmpty(),
                label = map["label"] as? String ?: ""
            )
            "AlgebraTilesSpec" -> VisualSpec.AlgebraTilesSpec(
                xCount = asInt(map["xCount"], 1),
                unitCount = asInt(map["unitCount"], 1),
                negXCount = asInt(map["negXCount"], 0),
                negUnitCount = asInt(map["negUnitCount"], 0),
                label = map["label"] as? String ?: ""
            )
            "EquationStepsSpec" -> {
                val steps = (map["steps"] as? List<*>)?.mapNotNull { s ->
                    val pair = s as? List<*> ?: return@mapNotNull null
                    val eq = pair.getOrNull(0) as? String ?: return@mapNotNull null
                    val note = pair.getOrNull(1) as? String ?: return@mapNotNull null
                    eq to note
                }.orEmpty()
                VisualSpec.EquationStepsSpec(
                    steps = steps,
                    label = map["label"] as? String ?: ""
                )
            }
            "FiguralPatternSpec" -> VisualSpec.FiguralPatternSpec(
                stageCounts = (map["stageCounts"] as? List<*>)?.map { asInt(it, 1) }.orEmpty(),
                shapeKind = map["shapeKind"] as? String ?: "L",
                label = map["label"] as? String ?: ""
            )
            "SequenceDifferenceSpec" -> VisualSpec.SequenceDifferenceSpec(
                terms = (map["terms"] as? List<*>)?.map { asInt(it, 0) }.orEmpty(),
                differences = (map["differences"] as? List<*>)?.map { asInt(it, 0) }.orEmpty(),
                isGeometric = map["isGeometric"] as? Boolean ?: false,
                label = map["label"] as? String ?: ""
            )
            "AngleDiagramSpec" -> VisualSpec.AngleDiagramSpec(
                degrees = asInt(map["degrees"], 45),
                label = map["label"] as? String ?: ""
            )
            "CoordinatePointSpec" -> VisualSpec.CoordinatePointSpec(
                points = (map["points"] as? List<*>)?.mapNotNull { p ->
                    val pair = p as? List<*> ?: return@mapNotNull null
                    asInt(pair.getOrNull(0), 0) to asInt(pair.getOrNull(1), 0)
                }.orEmpty(),
                label = map["label"] as? String ?: ""
            )
            "ParallelTransversalSpec" -> VisualSpec.ParallelTransversalSpec(
                acuteDegrees = asInt(map["acuteDegrees"], 60),
                label = map["label"] as? String ?: ""
            )
            "TriangleDiagramSpec" -> VisualSpec.TriangleDiagramSpec(
                angleA = asInt(map["angleA"], 60),
                angleB = asInt(map["angleB"], 60),
                angleC = asInt(map["angleC"], 60),
                showExterior = map["showExterior"] as? Boolean ?: false,
                label = map["label"] as? String ?: ""
            )
            "RightTrianglePythagorasSpec" -> VisualSpec.RightTrianglePythagorasSpec(
                legA = asInt(map["legA"], 3),
                legB = asInt(map["legB"], 4),
                hypLabel = map["hypLabel"] as? String ?: "5",
                label = map["label"] as? String ?: ""
            )
            "LinearGraphSpec" -> VisualSpec.LinearGraphSpec(
                slopeNum = asInt(map["slopeNum"], 1),
                slopeDen = asInt(map["slopeDen"], 1).let { if (it == 0) 1 else it },
                intercept = asInt(map["intercept"], 0),
                highlightPoints = (map["highlightPoints"] as? List<*>)?.mapNotNull { p ->
                    val pair = p as? List<*> ?: return@mapNotNull null
                    asInt(pair.getOrNull(0), 0) to asInt(pair.getOrNull(1), 0)
                }.orEmpty(),
                label = map["label"] as? String ?: ""
            )
            "BarChartSpec" -> VisualSpec.BarChartSpec(
                bars = (map["bars"] as? List<*>)?.mapNotNull { b ->
                    val pair = b as? List<*> ?: return@mapNotNull null
                    val label = pair.getOrNull(0) as? String ?: return@mapNotNull null
                    label to asInt(pair.getOrNull(1), 0)
                }.orEmpty(),
                label = map["label"] as? String ?: ""
            )
            "VennDiagramSpec" -> VisualSpec.VennDiagramSpec(
                onlyA = (map["onlyA"] as? List<*>)?.mapNotNull { it as? String }.orEmpty(),
                both = (map["both"] as? List<*>)?.mapNotNull { it as? String }.orEmpty(),
                onlyB = (map["onlyB"] as? List<*>)?.mapNotNull { it as? String }.orEmpty(),
                label = map["label"] as? String ?: ""
            )
            "FrequencyTableSpec" -> VisualSpec.FrequencyTableSpec(
                rows = (map["rows"] as? List<*>)?.mapNotNull { row ->
                    val triple = row as? List<*> ?: return@mapNotNull null
                    val lbl = triple.getOrNull(0) as? String ?: return@mapNotNull null
                    Triple(lbl, asInt(triple.getOrNull(1), 0), asInt(triple.getOrNull(2), 0))
                }.orEmpty(),
                label = map["label"] as? String ?: ""
            )
            "ProbabilitySpinnerSpec" -> VisualSpec.ProbabilitySpinnerSpec(
                sectors = (map["sectors"] as? List<*>)?.mapNotNull { sec ->
                    val pair = sec as? List<*> ?: return@mapNotNull null
                    val lbl = pair.getOrNull(0) as? String ?: return@mapNotNull null
                    lbl to asInt(pair.getOrNull(1), 1)
                }.orEmpty(),
                label = map["label"] as? String ?: ""
            )
            "NumberSystemNestedSpec" -> VisualSpec.NumberSystemNestedSpec(
                highlightValue = map["highlightValue"] as? String ?: "0",
                highlightSystem = map["highlightSystem"] as? String ?: "W",
                label = map["label"] as? String ?: ""
            )
            "SetOperationVennSpec" -> VisualSpec.SetOperationVennSpec(
                onlyA = (map["onlyA"] as? List<*>)?.mapNotNull { it as? String }.orEmpty(),
                both = (map["both"] as? List<*>)?.mapNotNull { it as? String }.orEmpty(),
                onlyB = (map["onlyB"] as? List<*>)?.mapNotNull { it as? String }.orEmpty(),
                operation = map["operation"] as? String ?: "UNION",
                label = map["label"] as? String ?: ""
            )
            "ObjectGroupCountSpec" -> VisualSpec.ObjectGroupCountSpec(
                count = asInt(map["count"], 10),
                groupSize = asInt(map["groupSize"], 10),
                itemKind = map["itemKind"] as? String ?: "star",
                label = map["label"] as? String ?: ""
            )
            "TenBlocksSpec" -> VisualSpec.TenBlocksSpec(
                hundreds = asInt(map["hundreds"], 0),
                tens = asInt(map["tens"], 0),
                ones = asInt(map["ones"], 0),
                label = map["label"] as? String ?: ""
            )
            "FrogHopLineSpec" -> VisualSpec.FrogHopLineSpec(
                start = asInt(map["start"], 0),
                step = asInt(map["step"], 2),
                hops = asInt(map["hops"], 3),
                maxVal = asInt(map["maxVal"], 30),
                label = map["label"] as? String ?: ""
            )
            "ColumnArithmeticSpec" -> VisualSpec.ColumnArithmeticSpec(
                top = asInt(map["top"], 0),
                bottom = asInt(map["bottom"], 0),
                operator = map["operator"] as? String ?: "+",
                showCarryBorrow = map["showCarryBorrow"] as? Boolean ?: true,
                label = map["label"] as? String ?: ""
            )
            "DotArraySpec" -> VisualSpec.DotArraySpec(
                rows = asInt(map["rows"], 2),
                cols = asInt(map["cols"], 3),
                highlightGroups = map["highlightGroups"] as? Boolean ?: false,
                label = map["label"] as? String ?: ""
            )
            "EqualSharingSpec" -> VisualSpec.EqualSharingSpec(
                total = asInt(map["total"], 6),
                groups = asInt(map["groups"], 2),
                label = map["label"] as? String ?: ""
            )
            "AnalogClockSpec" -> VisualSpec.AnalogClockSpec(
                hour = asInt(map["hour"], 3),
                minute = asInt(map["minute"], 0),
                label = map["label"] as? String ?: ""
            )
            "CoinBagSpec" -> VisualSpec.CoinBagSpec(
                amounts = (map["amounts"] as? List<*>)?.map { asInt(it, 0) }.orEmpty(),
                label = map["label"] as? String ?: ""
            )
            "ShapeSymmetrySpec" -> VisualSpec.ShapeSymmetrySpec(
                shapeKind = map["shapeKind"] as? String ?: "square",
                symmetryLines = asInt(map["symmetryLines"], 4),
                label = map["label"] as? String ?: ""
            )
            "RulerMeasureSpec" -> VisualSpec.RulerMeasureSpec(
                valueCm = asDouble(map["valueCm"], 5.0),
                maxCm = asInt(map["maxCm"], 12),
                label = map["label"] as? String ?: ""
            )
            "RectangleGridAreaSpec" -> VisualSpec.RectangleGridAreaSpec(
                width = asInt(map["width"], 4),
                height = asInt(map["height"], 3),
                showPerimeter = map["showPerimeter"] as? Boolean ?: true,
                label = map["label"] as? String ?: ""
            )
            "VectorArrowSpec" -> VisualSpec.VectorArrowSpec(
                dx = asInt(map["dx"], 3),
                dy = asInt(map["dy"], 2),
                startX = asInt(map["startX"], 0),
                startY = asInt(map["startY"], 0),
                label = map["label"] as? String ?: ""
            )
            "CircleArcAngleSpec" -> VisualSpec.CircleArcAngleSpec(
                centralDegrees = asInt(map["centralDegrees"], 80),
                showInscribed = map["showInscribed"] as? Boolean ?: true,
                label = map["label"] as? String ?: ""
            )
            "IntervalLineSpec" -> VisualSpec.IntervalLineSpec(
                minBound = asInt(map["minBound"], -2),
                maxBound = asInt(map["maxBound"], 4),
                includeMin = map["includeMin"] as? Boolean ?: true,
                includeMax = map["includeMax"] as? Boolean ?: false,
                label = map["label"] as? String ?: ""
            )
            "SolidShapeSpec" -> VisualSpec.SolidShapeSpec(
                solidKind = map["solidKind"] as? String ?: "cube",
                dimA = asInt(map["dimA"], 3),
                dimB = asInt(map["dimB"], 3),
                dimC = asInt(map["dimC"], 3),
                label = map["label"] as? String ?: ""
            )
            "DualLineSystemSpec" -> VisualSpec.DualLineSystemSpec(
                a1 = asInt(map["a1"], 1),
                b1 = asInt(map["b1"], 1),
                c1 = asInt(map["c1"], 5),
                a2 = asInt(map["a2"], 1),
                b2 = asInt(map["b2"], -1),
                c2 = asInt(map["c2"], 1),
                intersectX = asInt(map["intersectX"], 3),
                intersectY = asInt(map["intersectY"], 2),
                label = map["label"] as? String ?: ""
            )
            "PizzaFractionSpec" -> VisualSpec.PizzaFractionSpec(
                slices = asInt(map["slices"], 4),
                shaded = asInt(map["shaded"], 1),
                isBar = map["isBar"] as? Boolean ?: false,
                label = map["label"] as? String ?: ""
            )
            "UnitCubeCuboidSpec" -> VisualSpec.UnitCubeCuboidSpec(
                length = asInt(map["length"], 3),
                width = asInt(map["width"], 2),
                height = asInt(map["height"], 2),
                label = map["label"] as? String ?: ""
            )
            "TransformPlaneSpec" -> VisualSpec.TransformPlaneSpec(
                transformKind = map["transformKind"] as? String ?: "translation",
                px = asInt(map["px"], 1),
                py = asInt(map["py"], 2),
                qx = asInt(map["qx"], 3),
                qy = asInt(map["qy"], 3),
                label = map["label"] as? String ?: ""
            )
            "TreeDiagramSpec" -> VisualSpec.TreeDiagramSpec(
                branchA = asInt(map["branchA"], 2),
                branchB = asInt(map["branchB"], 3),
                labelA = map["labelA"] as? String ?: "مرحله ۱",
                labelB = map["labelB"] as? String ?: "مرحله ۲",
                caption = map["caption"] as? String ?: ""
            )
            else -> null
        }
    }

    private fun intMapObj(map: Map<String, Int>): String =
        obj(*map.entries.map { (k, v) -> k to num(v) }.toTypedArray())

    private fun decodeIntMap(map: Map<*, *>?): Map<String, Int> {
        if (map == null) return emptyMap()
        val out = LinkedHashMap<String, Int>(map.size)
        for ((k, v) in map) {
            val key = k as? String ?: continue
            out[key] = asInt(v, 0)
        }
        return out
    }

    private fun obj(vararg fields: Pair<String, String>): String =
        fields.joinToString(prefix = "{", postfix = "}", separator = ",") { (k, v) ->
            "${str(k)}:$v"
        }

    private fun arr(items: List<String>): String =
        items.joinToString(prefix = "[", postfix = "]", separator = ",")

    private fun nullableStr(value: String?): String = value?.let(::str) ?: "null"

    private fun str(value: String): String {
        val sb = StringBuilder(value.length + 4)
        sb.append('"')
        for (ch in value) {
            when (ch) {
                '"' -> sb.append("\\\"")
                '\\' -> sb.append("\\\\")
                '\b' -> sb.append("\\b")
                '\u000C' -> sb.append("\\f")
                '\n' -> sb.append("\\n")
                '\r' -> sb.append("\\r")
                '\t' -> sb.append("\\t")
                else -> {
                    if (ch < ' ') {
                        sb.append("\\u%04x".format(ch.code))
                    } else {
                        sb.append(ch)
                    }
                }
            }
        }
        sb.append('"')
        return sb.toString()
    }

    private fun bool(value: Boolean): String = if (value) "true" else "false"
    private fun num(value: Int): String = value.toString()
    private fun num(value: Long): String = value.toString()

    private inline fun <reified E : Enum<E>> parseEnum(raw: String?): E? =
        raw?.let { name -> enumValues<E>().firstOrNull { it.name == name } }

    private fun asInt(value: Any?, fallback: Int): Int = when (value) {
        is Number -> value.toInt()
        else -> fallback
    }

    private fun asLong(value: Any?, fallback: Long): Long = when (value) {
        is Number -> value.toLong()
        else -> fallback
    }

    private fun asDouble(value: Any?, fallback: Double): Double = when (value) {
        is Number -> value.toDouble()
        else -> fallback
    }

    private class JsonReader(private val input: String) {
        private var pos = 0

        fun parseValue(): Any? {
            skipWhitespace()
            if (pos >= input.length) error("Unexpected EOF")
            return when (val ch = input[pos]) {
                '{' -> parseObject()
                '[' -> parseArray()
                '"' -> parseString()
                't' -> expectLiteral("true", true)
                'f' -> expectLiteral("false", false)
                'n' -> expectLiteral("null", null)
                '-', in '0'..'9' -> parseNumber()
                else -> error("Unexpected char '$ch' at $pos")
            }
        }

        private fun parseObject(): Map<String, Any?> {
            pos++ // '{'
            skipWhitespace()
            val map = LinkedHashMap<String, Any?>()
            if (peek() == '}') {
                pos++
                return map
            }
            while (true) {
                skipWhitespace()
                val key = parseString()
                skipWhitespace()
                if (peek() != ':') error("Expected ':' at $pos")
                pos++
                val value = parseValue()
                map[key] = value
                skipWhitespace()
                when (peek()) {
                    ',' -> pos++
                    '}' -> {
                        pos++
                        return map
                    }
                    else -> error("Expected ',' or '}' at $pos")
                }
            }
        }

        private fun parseArray(): List<Any?> {
            pos++ // '['
            skipWhitespace()
            val list = ArrayList<Any?>()
            if (peek() == ']') {
                pos++
                return list
            }
            while (true) {
                list.add(parseValue())
                skipWhitespace()
                when (peek()) {
                    ',' -> pos++
                    ']' -> {
                        pos++
                        return list
                    }
                    else -> error("Expected ',' or ']' at $pos")
                }
            }
        }

        private fun parseString(): String {
            if (peek() != '"') error("Expected '\"' at $pos")
            pos++
            val sb = StringBuilder()
            while (pos < input.length) {
                val ch = input[pos++]
                when (ch) {
                    '"' -> return sb.toString()
                    '\\' -> {
                        if (pos >= input.length) error("Unterminated escape")
                        when (val esc = input[pos++]) {
                            '"' -> sb.append('"')
                            '\\' -> sb.append('\\')
                            '/' -> sb.append('/')
                            'b' -> sb.append('\b')
                            'f' -> sb.append('\u000C')
                            'n' -> sb.append('\n')
                            'r' -> sb.append('\r')
                            't' -> sb.append('\t')
                            'u' -> {
                                val hex = input.substring(pos, pos + 4)
                                sb.append(hex.toInt(16).toChar())
                                pos += 4
                            }
                            else -> error("Unknown escape '\\$esc'")
                        }
                    }
                    else -> sb.append(ch)
                }
            }
            error("Unterminated string")
        }

        private fun parseNumber(): Number {
            val start = pos
            if (input[pos] == '-') pos++
            while (pos < input.length && input[pos] in '0'..'9') pos++
            var isFloat = false
            if (pos < input.length && input[pos] == '.') {
                isFloat = true
                pos++
                while (pos < input.length && input[pos] in '0'..'9') pos++
            }
            if (pos < input.length && (input[pos] == 'e' || input[pos] == 'E')) {
                isFloat = true
                pos++
                if (pos < input.length && (input[pos] == '+' || input[pos] == '-')) pos++
                while (pos < input.length && input[pos] in '0'..'9') pos++
            }
            val token = input.substring(start, pos)
            return if (isFloat) token.toDouble() else token.toLong()
        }

        private fun <T> expectLiteral(literal: String, value: T): T {
            if (!input.startsWith(literal, pos)) error("Expected $literal at $pos")
            pos += literal.length
            return value
        }

        private fun peek(): Char = if (pos < input.length) input[pos] else '\u0000'

        private fun skipWhitespace() {
            while (pos < input.length && input[pos].isWhitespace()) pos++
        }
    }
}
