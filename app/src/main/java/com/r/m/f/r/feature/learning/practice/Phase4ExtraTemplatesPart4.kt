package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.math.Phase8GeometryStatsSetsMath
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.random.Random

object Phase4ExtraTemplatesPart4 {

    private fun q(
        tId: String,
        mod: String,
        skill: String,
        diff: DifficultyLevel,
        fp: String,
        prompt: String,
        expr: String?,
        choices: Pair<List<String>, Int>,
        steps: List<String>,
        explanation: String,
        visual: VisualSpec? = null
    ) = GeneratedQuestion(
        id = "${tId}_${fp.hashCode()}",
        templateId = tId,
        moduleKey = mod,
        skillTag = skill,
        difficulty = diff,
        semanticFingerprint = fp,
        prompt = prompt,
        mathExpression = expr,
        options = choices.first,
        correctOptionIndex = choices.second,
        steps = steps,
        explanation = explanation,
        visual = visual
    )

    // =========================================================================
    // LINES_ANGLES_TRIANGLES extra 10 templates: +4 EASY, +4 MEDIUM, +2 HARD -> 16/14/10 = 40
    // =========================================================================
    val extraLinesAnglesTrianglesTemplates: List<QuestionTemplate> = buildList {
        val m = "lines_angles_triangles"
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, m, skill, diff, gen))
        }

        // +4 EASY (total EASY = 12 + 4 = 16)
        addT("lat_31", "complement_check", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(12, 79)
            val b = 90 - a
            q(
                "lat_31", m, "complement_check", DifficultyLevel.EASY, "cc:$a",
                "دو زاویهٔ متمم را تشکیل می‌دهند. اگر یکی $a° باشد، دیگری چند درجه است؟",
                "$a° + ? = 90°",
                ChoiceBuilder.buildNumericChoices(b.toLong(), listOf(-5L, 5L, 10L, -10L, 2L), r) { "$it°" },
                listOf("متمم = 90° − $a° = $b°."),
                "مجموع دو زاویه متمم برابر 90° است.",
                VisualSpec.AngleDiagramSpec(a, "$a°")
            )
        }

        addT("lat_32", "supplement_check", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(25, 155)
            val b = 180 - a
            q(
                "lat_32", m, "supplement_check", DifficultyLevel.EASY, "sc:$a",
                "زاویهٔ مکمل زاویهٔ $a° چند درجه است؟",
                "$a° + ? = 180°",
                ChoiceBuilder.buildNumericChoices(b.toLong(), listOf(-10L, 10L, -5L, 5L, 4L), r) { "$it°" },
                listOf("مکمل = 180° − $a° = $b°."),
                "مجموع دو زاویه مکمل برابر 180° است."
            )
        }

        addT("lat_33", "classify_any_angle", DifficultyLevel.EASY) { r ->
            val deg = r.nextInt(10, 175)
            val kind = Phase8GeometryStatsSetsMath.classifyAngle(deg).labelFa
            q(
                "lat_33", m, "classify_any_angle", DifficultyLevel.EASY, "caa:$deg",
                "زاویهٔ $deg° از نظر اندازه چه نوع زاویه‌ای است؟",
                "$deg°",
                ChoiceBuilder.buildChoices(kind, listOf("تند (حاده)", "راست (قائمه)", "باز (منفرجه)", "نیم‌صفحه"), r),
                listOf("کمتر از 90° تند، برابر 90° راست و بین 90° تا 180° باز است."),
                "زاویهٔ $deg° از نوع $kind است.",
                VisualSpec.AngleDiagramSpec(deg, "$deg°")
            )
        }

        addT("lat_34", "triangle_angle_easy", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(35, 75)
            val b = r.nextInt(35, 75)
            val c = 180 - a - b
            q(
                "lat_34", m, "triangle_angle_easy", DifficultyLevel.EASY, "tae:$a:$b",
                "دو زاویهٔ داخلی مثلثی $a° و $b° هستند. اندازهٔ زاویهٔ سوم چند درجه است؟",
                "180° − $a° − $b°",
                ChoiceBuilder.buildNumericChoices(c.toLong(), listOf(-5L, 5L, 10L, -10L, 3L), r) { "$it°" },
                listOf("∠C = 180° − (${a + b}°) = $c°."),
                "پاسخ برابر $c° است.",
                VisualSpec.TriangleDiagramSpec(a, b, c)
            )
        }

        // +4 MEDIUM (total MEDIUM = 10 + 4 = 14)
        addT("lat_35", "parallel_visual", DifficultyLevel.MEDIUM) { r ->
            val acute = r.nextInt(30, 82)
            val obtuse = 180 - acute
            q(
                "lat_35", m, "parallel_visual", DifficultyLevel.MEDIUM, "pv:$acute",
                "یک خط مورب دو خط موازی را قطع کرده و زاویهٔ تند $acute° ساخته است. زاویهٔ باز هم‌طرف چند درجه است؟",
                "180° − $acute°",
                ChoiceBuilder.buildNumericChoices(obtuse.toLong(), listOf(-5L, 5L, 10L, -10L, 2L), r) { "$it°" },
                listOf("دو زاویه داخلی هم‌طرف مکمل یکدیگرند."),
                "180° − $acute° = $obtuse°.",
                VisualSpec.ParallelTransversalSpec(acute)
            )
        }

        addT("lat_36", "exterior_visual", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(25, 75)
            val b = r.nextInt(25, 75)
            val ext = a + b
            q(
                "lat_36", m, "exterior_visual", DifficultyLevel.MEDIUM, "ev:$a:$b",
                "دو زاویهٔ داخلی غیرمجاور مثلثی $a° و $b° هستند. زاویهٔ خارجی روبه‌رو به آن‌ها چند درجه است؟",
                "$a° + $b°",
                ChoiceBuilder.buildNumericChoices(ext.toLong(), listOf(-5L, 5L, 10L, -10L, 2L), r) { "$it°" },
                listOf("زاویه خارجی = مجموع دو زاویه داخلی غیرمجاور = $ext°."),
                "پاسخ برابر $ext° است.",
                VisualSpec.TriangleDiagramSpec(a, b, 180 - ext, showExterior = true)
            )
        }

        addT("lat_37", "iso_base_check", DifficultyLevel.MEDIUM) { r ->
            val base = r.nextInt(22, 82)
            val apex = 180 - 2 * base
            q(
                "lat_37", m, "iso_base_check", DifficultyLevel.MEDIUM, "ibc:$base",
                "در یک مثلث متساوی‌الساقین هر زاویهٔ قاعده $base° است. زاویهٔ رأس چند درجه است؟",
                "180° − 2 × $base°",
                ChoiceBuilder.buildNumericChoices(apex.toLong(), listOf(-4L, 4L, 10L, -10L, 2L), r) { "$it°" },
                listOf("مجموع دو زاویه قاعده = ${2 * base}°. پس رأس = $apex°."),
                "زاویهٔ رأس برابر $apex° است.",
                VisualSpec.TriangleDiagramSpec(base, apex, base)
            )
        }

        addT("lat_38", "pythagoras_hyp", DifficultyLevel.MEDIUM) { r ->
            val baseTriples = listOf(Triple(3, 4, 5), Triple(5, 12, 13), Triple(8, 15, 17), Triple(7, 24, 25))
            val t = baseTriples[r.nextInt(baseTriples.size)]
            val scale = r.nextInt(1, 5)
            val a = t.first * scale
            val b = t.second * scale
            val c = t.third * scale
            q(
                "lat_38", m, "pythagoras_hyp", DifficultyLevel.MEDIUM, "pyth_h:$a:$b",
                "در یک مثلث قائم‌الزاویه، طول دو ضلع قائم $a و $b است. طول وتر چند است؟",
                "{sqrt:{pow:$a|2} + {pow:$b|2}}",
                ChoiceBuilder.buildNumericChoices(c.toLong(), listOf(-1L, 1L, 2L, -2L, (a + b - c).toLong()), r),
                listOf("${a * a} + ${b * b} = ${c * c}.", "جذر ${c * c} برابر $c است."),
                "طول وتر برابر $c است.",
                VisualSpec.RightTrianglePythagorasSpec(a, b, "$c")
            )
        }

        // +2 HARD (total HARD = 8 + 2 = 10)
        addT("lat_39", "pythagoras_leg", DifficultyLevel.HARD) { r ->
            val baseTriples = listOf(Triple(3, 4, 5), Triple(5, 12, 13), Triple(8, 15, 17), Triple(7, 24, 25))
            val t = baseTriples[r.nextInt(baseTriples.size)]
            val scale = r.nextInt(1, 6)
            val a = t.first * scale
            val b = t.second * scale
            val c = t.third * scale
            q(
                "lat_39", m, "pythagoras_leg", DifficultyLevel.HARD, "pyth_l:$a:$c",
                "وتر مثلث قائم‌الزاویه $c و یکی از ضلع‌های قائم آن $a است. ضلع قائم دیگر چند است؟",
                "{sqrt:{pow:$c|2} − {pow:$a|2}}",
                ChoiceBuilder.buildNumericChoices(b.toLong(), listOf(-1L, 1L, 2L, -2L, (c - a - b).let { if (it == 0) 3 else it }.toLong()), r),
                listOf("${c * c} − ${a * a} = ${b * b}.", "جذر ${b * b} برابر $b است."),
                "ضلع قائم مجهول برابر $b است.",
                VisualSpec.RightTrianglePythagorasSpec(a, b, "$c")
            )
        }

        addT("lat_40", "angle_ratio_comp", DifficultyLevel.HARD) { r ->
            val k = r.nextInt(2, 6)
            val target = if (r.nextBoolean()) 90 else 180
            val denom = k + 1
            // Ensure clean integer division
            val adjustedTarget = if (target % denom == 0) target else 180
            val actualK = if (adjustedTarget % denom == 0) k else 2
            val x = adjustedTarget / (actualK + 1)
            val big = x * actualK
            val relation = if (adjustedTarget == 90) "متمم" else "مکمل"
            q(
                "lat_40", m, "angle_ratio_comp", DifficultyLevel.HARD, "arc:$actualK:$adjustedTarget",
                "دو زاویه با نسبت $actualK به 1 $relation یکدیگرند. زاویهٔ بزرگ‌تر چند درجه است؟",
                "${actualK}x + x = $adjustedTarget°",
                ChoiceBuilder.buildNumericChoices(big.toLong(), listOf((x - big).toLong(), -5L, 5L, 10L), r) { "$it°" },
                listOf("(${actualK + 1})x = $adjustedTarget° ⇒ x = $x°.", "زاویه بزرگ‌تر = $actualK × $x° = $big°."),
                "پاسخ برابر $big° است."
            )
        }
    }

    // =========================================================================
    // COORDINATE_GRAPHS extra 10 templates: +2 EASY, +4 MEDIUM, +4 HARD -> 16/14/10 = 40
    // =========================================================================
    val extraCoordinateGraphsTemplates: List<QuestionTemplate> = buildList {
        val m = "coordinate_graphs"
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, m, skill, diff, gen))
        }

        // +2 EASY (total EASY = 14 + 2 = 16)
        addT("cg_31", "quadrant_any", DifficultyLevel.EASY) { r ->
            val x = r.nextInt(-9, 10).let { if (it == 0) 3 else it }
            val y = r.nextInt(-9, 10).let { if (it == 0) -4 else it }
            val ans = when {
                x > 0 && y > 0 -> "ناحیه اول"
                x < 0 && y > 0 -> "ناحیه دوم"
                x < 0 && y < 0 -> "ناحیه سوم"
                else -> "ناحیه چهارم"
            }
            q(
                "cg_31", m, "quadrant_any", DifficultyLevel.EASY, "qa:$x:$y",
                "نقطهٔ ($x, $y) در کدام ناحیه از صفحهٔ مختصات قرار دارد؟",
                "($x, $y)",
                ChoiceBuilder.buildChoices(ans, listOf("ناحیه اول", "ناحیه دوم", "ناحیه سوم", "ناحیه چهارم"), r),
                listOf("با بررسی علامت طول ($x) و عرض ($y) ناحیه مشخص می‌شود."),
                "نقطهٔ ($x, $y) در $ans است.",
                VisualSpec.CoordinatePointSpec(listOf(x to y), "($x, $y)")
            )
        }

        addT("cg_32", "intercept_read", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(-5, 6).let { if (it == 0) 2 else it }
            val b = r.nextInt(-8, 9)
            val bStr = if (b >= 0) "+ $b" else "− ${-b}"
            q(
                "cg_32", m, "intercept_read", DifficultyLevel.EASY, "ir:$k:$b",
                "نقطهٔ تقاطع خط y = ${k}x $bStr با محور عرض‌ها (y) کدام است؟",
                "y = ${k}x $bStr",
                ChoiceBuilder.buildChoices("(0, $b)", listOf("($b, 0)", "(0, $k)", "($k, $b)"), r),
                listOf("در محور y مقدار x = 0 است، پس y = $b."),
                "خط محور y را در (0, $b) قطع می‌کند.",
                VisualSpec.LinearGraphSpec(k, 1, b.coerceIn(-4, 4), listOf(0 to b.coerceIn(-4, 4)))
            )
        }

        // +4 MEDIUM (total MEDIUM = 10 + 4 = 14)
        addT("cg_33", "sym_quad", DifficultyLevel.MEDIUM) { r ->
            val x = r.nextInt(-7, 8).let { if (it == 0) 2 else it }
            val y = r.nextInt(-7, 8).let { if (it == 0) 3 else it }
            val newQuad = when {
                -x > 0 && y > 0 -> "ناحیه اول"
                -x < 0 && y > 0 -> "ناحیه دوم"
                -x < 0 && y < 0 -> "ناحیه سوم"
                else -> "ناحیه چهارم"
            }
            q(
                "cg_33", m, "sym_quad", DifficultyLevel.MEDIUM, "sq:$x:$y",
                "قرینهٔ نقطهٔ ($x, $y) نسبت به محور y در کدام ناحیه قرار می‌گیرد؟",
                "($x, $y) → (${-x}, $y)",
                ChoiceBuilder.buildChoices(newQuad, listOf("ناحیه اول", "ناحیه دوم", "ناحیه سوم", "ناحیه چهارم"), r),
                listOf("قرینه نسبت به محور y برابر (${-x}, $y) است."),
                "نقطهٔ (${-x}, $y) در $newQuad قرار دارد.",
                VisualSpec.CoordinatePointSpec(listOf(x to y, -x to y), "قرینه نسبت به محور y")
            )
        }

        addT("cg_34", "table_neg", DifficultyLevel.MEDIUM) { r ->
            val k = r.nextInt(2, 6)
            val b = r.nextInt(-5, 8)
            val x = -r.nextInt(1, 7)
            val y = (k * x + b).toLong()
            val bStr = if (b >= 0) "+ $b" else "− ${-b}"
            q(
                "cg_34", m, "table_neg", DifficultyLevel.MEDIUM, "tneg:$k:$b:$x",
                "در معادلهٔ y = ${k}x $bStr، مقدار y به ازای x = $x چند است؟",
                "x = $x",
                ChoiceBuilder.buildNumericChoices(y, listOf(-k.toLong(), k.toLong(), 1L, -1L, 2L), r),
                listOf("$k × ($x) + ($b) = ${k * x} + ($b) = $y."),
                "مقدار عرض برابر $y است."
            )
        }

        addT("cg_35", "midpoint_x", DifficultyLevel.MEDIUM) { r ->
            val x1 = r.nextInt(-6, 5)
            val dx = r.nextInt(1, 6) * 2
            val x2 = x1 + dx
            val y = r.nextInt(-5, 6)
            val midX = (x1 + x2) / 2
            q(
                "cg_35", m, "midpoint_x", DifficultyLevel.MEDIUM, "mpx:$x1:$dx:$y",
                "نقطهٔ وسط پاره‌خط بین ($x1, $y) و ($x2, $y) کدام است؟",
                "({frac:$x1 + $x2|2}, $y)",
                ChoiceBuilder.buildChoices("($midX, $y)", listOf("(${midX + 1}, $y)", "(${midX - 1}, $y)", "($dx, $y)"), r),
                listOf("میانگین طول‌ها: ($x1 + $x2) ÷ 2 = $midX."),
                "نقطهٔ میانی ($midX, $y) است.",
                VisualSpec.CoordinatePointSpec(listOf(x1 to y, x2 to y, midX to y), "نقطهٔ وسط پاره‌خط")
            )
        }

        addT("cg_36", "move_left_down", DifficultyLevel.MEDIUM) { r ->
            val x = r.nextInt(-2, 7)
            val y = r.nextInt(-2, 7)
            val left = r.nextInt(1, 6)
            val down = r.nextInt(1, 6)
            q(
                "cg_36", m, "move_left_down", DifficultyLevel.MEDIUM, "mld:$x:$y:$left:$down",
                "اگر از نقطهٔ ($x, $y) به اندازهٔ $left واحد به چپ و $down واحد به پایین برویم به کجا می‌رسیم؟",
                "($x − $left, $y − $down)",
                ChoiceBuilder.buildChoices(
                    "(${x - left}, ${y - down})",
                    listOf("(${x + left}, ${y - down})", "(${x - left}, ${y + down})", "(${x - down}, ${y - left})"),
                    r
                ),
                listOf("چپ یعنی کم کردن از x و پایین یعنی کم کردن از y."),
                "مختصات جدید (${x - left}, ${y - down}) است."
            )
        }

        // +4 HARD (total HARD = 6 + 4 = 10)
        addT("cg_37", "slope_neg", DifficultyLevel.HARD) { r ->
            val x1 = r.nextInt(-4, 4)
            val y1 = r.nextInt(-2, 6)
            val dx = r.nextInt(1, 5)
            val slope = -r.nextInt(1, 5)
            val x2 = x1 + dx
            val y2 = y1 + dx * slope
            q(
                "cg_37", m, "slope_neg", DifficultyLevel.HARD, "slpn:$x1:$y1:$dx:$slope",
                "شیب خط گذرنده از ($x1, $y1) و ($x2, $y2) چند است؟",
                "m = {frac:$y2 − $y1|$x2 − $x1}",
                ChoiceBuilder.buildNumericChoices(slope.toLong(), listOf((-slope).toLong(), -1L, 1L, 2L, -2L), r),
                listOf("($y2 − $y1) ÷ ($x2 − $x1) = ${dx * slope} ÷ $dx = $slope."),
                "شیب خط برابر $slope است (نزولی)."
            )
        }

        addT("cg_38", "line_eq_two_pts", DifficultyLevel.HARD) { r ->
            val k = r.nextInt(1, 5) * if (r.nextBoolean()) 1 else -1
            val b = r.nextInt(-4, 6)
            val x1 = r.nextInt(0, 3)
            val x2 = x1 + r.nextInt(1, 4)
            val y1 = k * x1 + b
            val y2 = k * x2 + b
            val bStr = if (b >= 0) "+ $b" else "− ${-b}"
            val ans = "y = ${k}x $bStr"
            q(
                "cg_38", m, "line_eq_two_pts", DifficultyLevel.HARD, "leq:$k:$b:$x1:$x2",
                "معادلهٔ خط گذرنده از دو نقطهٔ ($x1, $y1) و ($x2, $y2) کدام است؟",
                "($x1, $y1) , ($x2, $y2)",
                ChoiceBuilder.buildChoices(
                    ans,
                    listOf("y = ${k}x ${if (b >= 0) "+ ${b + 1}" else "− ${-b + 1}"}", "y = ${k + 1}x $bStr", "y = ${-k}x $bStr"),
                    r
                ),
                listOf("شیب: ($y2 − $y1) ÷ ($x2 − $x1) = $k.", "عرض از مبدأ: $y1 − ($k × $x1) = $b."),
                "معادلهٔ خط برابر $ans است."
            )
        }

        addT("cg_39", "find_intercept_from_pt", DifficultyLevel.HARD) { r ->
            val k = r.nextInt(2, 6)
            val x = r.nextInt(1, 7)
            val b = r.nextInt(-5, 9)
            val y = k * x + b
            q(
                "cg_39", m, "find_intercept_from_pt", DifficultyLevel.HARD, "fip:$k:$x:$b",
                "خطی با شیب $k از نقطهٔ ($x, $y) می‌گذرد. عرض از مبدأ (b) آن چند است؟",
                "$y = $k($x) + b",
                ChoiceBuilder.buildNumericChoices(b.toLong(), listOf(-1L, 1L, 2L, -2L, k.toLong()), r),
                listOf("b = $y − ($k × $x) = $y − ${k * x} = $b."),
                "عرض از مبدأ برابر $b است."
            )
        }

        addT("cg_40", "midpoint_both", DifficultyLevel.HARD) { r ->
            val x1 = r.nextInt(-5, 5)
            val dx = r.nextInt(1, 5) * 2
            val x2 = x1 + dx
            val y1 = r.nextInt(-5, 5)
            val dy = r.nextInt(1, 5) * 2
            val y2 = y1 + dy
            val mx = (x1 + x2) / 2
            val my = (y1 + y2) / 2
            q(
                "cg_40", m, "midpoint_both", DifficultyLevel.HARD, "mpb:$x1:$dx:$y1:$dy",
                "مختصات نقطهٔ وسط پاره‌خط بین ($x1, $y1) و ($x2, $y2) چیست؟",
                "({frac:$x1 + $x2|2}, {frac:$y1 + $y2|2})",
                ChoiceBuilder.buildChoices(
                    "($mx, $my)",
                    listOf("(${mx + 1}, $my)", "($mx, ${my + 1})", "(${mx - 1}, ${my - 1})"),
                    r
                ),
                listOf("طول وسط = $mx و عرض وسط = $my."),
                "نقطهٔ میانی ($mx, $my) است."
            )
        }
    }
}
