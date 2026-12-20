package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.math.Phase8GeometryStatsSetsMath
import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.random.Random

object Phase8TemplatesM25M26 {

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
    // LEVEL_25: LINES_ANGLES_TRIANGLES — 30 parametric templates
    // =========================================================================
    val linesAnglesTrianglesTemplates: List<QuestionTemplate> = buildList {
        val m = "lines_angles_triangles"
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, m, skill, diff, gen))
        }

        addT("lat_01", "angle_type", DifficultyLevel.EASY) { r ->
            val deg = r.nextInt(15, 86)
            q("lat_01", m, "angle_type", DifficultyLevel.EASY, "at_a:$deg", "زاویهٔ $deg° چه نوع زاویه‌ای است؟", "$deg°",
                ChoiceBuilder.buildChoices("تند (حاده)", listOf("راست (قائمه)", "باز (منفرجه)", "نیم‌صفحه"), r),
                listOf("زاویهٔ بین 0° و 90° تند است."), "$deg° < 90° پس تند است.",
                VisualSpec.AngleDiagramSpec(deg, "$deg°"))
        }
        addT("lat_02", "angle_type", DifficultyLevel.EASY) { r ->
            val deg = r.nextInt(95, 175)
            q("lat_02", m, "angle_type", DifficultyLevel.EASY, "at_o:$deg", "زاویهٔ $deg° چه نوع زاویه‌ای است؟", "$deg°",
                ChoiceBuilder.buildChoices("باز (منفرجه)", listOf("تند (حاده)", "راست (قائمه)", "نیم‌صفحه"), r),
                listOf("زاویهٔ بین 90° و 180° باز است."), "90° < $deg° < 180° پس باز است.",
                VisualSpec.AngleDiagramSpec(deg, "$deg°"))
        }
        addT("lat_03", "angle_type", DifficultyLevel.EASY) { r ->
            val deg = if (r.nextBoolean()) 90 else 180
            val ans = if (deg == 90) "راست (قائمه)" else "نیم‌صفحه"
            q("lat_03", m, "angle_type", DifficultyLevel.EASY, "at_sp:$deg", "زاویهٔ $deg° چه نام دارد؟", "$deg°",
                ChoiceBuilder.buildChoices(ans, listOf("تند (حاده)", "باز (منفرجه)", "راست (قائمه)", "نیم‌صفحه"), r),
                listOf(if (deg == 90) "90° راست است." else "180° نیم‌صفحه است."), "پاسخ: $ans.",
                VisualSpec.AngleDiagramSpec(deg, "$deg°"))
        }
        addT("lat_04", "complement", DifficultyLevel.EASY) { r ->
            val deg = r.nextInt(10, 80)
            val comp = (90 - deg).toLong()
            q("lat_04", m, "complement", DifficultyLevel.EASY, "comp:$deg", "متمم زاویهٔ $deg° چند درجه است؟",
                "90° − $deg° = ?", ChoiceBuilder.buildNumericChoices(comp, listOf(-5L, 5L, 10L, -10L, (180 - deg - comp).toLong()), r) { "$it°" },
                listOf("مجموع دو زاویه متمم برابر 90° است."), "90° − $deg° = $comp°.")
        }
        addT("lat_05", "supplement", DifficultyLevel.EASY) { r ->
            val deg = r.nextInt(20, 160)
            val supp = (180 - deg).toLong()
            q("lat_05", m, "supplement", DifficultyLevel.EASY, "supp:$deg", "مکمل زاویهٔ $deg° چند درجه است؟",
                "180° − $deg° = ?", ChoiceBuilder.buildNumericChoices(supp, listOf(-10L, 10L, 5L, -5L, 20L), r) { "$it°" },
                listOf("مجموع دو زاویه مکمل برابر 180° است."), "180° − $deg° = $supp°.")
        }
        addT("lat_06", "vertical", DifficultyLevel.EASY) { r ->
            val deg = r.nextInt(25, 155)
            q("lat_06", m, "vertical", DifficultyLevel.EASY, "vert:$deg",
                "دو خط متقاطع زاویهٔ $deg° ساخته‌اند. زاویهٔ متقابل به رأس آن چند درجه است؟", null,
                ChoiceBuilder.buildNumericChoices(deg.toLong(), listOf((180 - deg - deg).toLong(), 10L, -10L, 5L, -5L), r) { "$it°" },
                listOf("زاویه‌های متقابل به رأس همیشه با هم برابرند."), "پاسخ برابر $deg° است.")
        }
        addT("lat_07", "vertical", DifficultyLevel.MEDIUM) { r ->
            val deg = r.nextInt(30, 150)
            val adj = (180 - deg).toLong()
            q("lat_07", m, "vertical", DifficultyLevel.MEDIUM, "vert_adj:$deg",
                "در تقاطع دو خط، یکی از زاویه‌ها $deg° است. زاویهٔ مجاور آن چند درجه است؟", null,
                ChoiceBuilder.buildNumericChoices(adj, listOf(-10L, 10L, 5L, -5L, (deg - adj).toLong()), r) { "$it°" },
                listOf("دو زاویه مجاور روی یک خط راست مکمل‌اند."), "180° − $deg° = $adj°.")
        }
        addT("lat_08", "parallel", DifficultyLevel.MEDIUM) { r ->
            val deg = r.nextInt(35, 145)
            q("lat_08", m, "parallel", DifficultyLevel.MEDIUM, "par_corr:$deg",
                "خط موربی دو خط موازی را قطع کرده و زاویه‌ای $deg° ساخته است. زاویهٔ متناظر آن چند درجه است؟", null,
                ChoiceBuilder.buildNumericChoices(deg.toLong(), listOf((180 - deg - deg).toLong(), 10L, -10L, 15L), r) { "$it°" },
                listOf("زاویه‌های متناظر در خطوط موازی برابرند."), "پاسخ برابر $deg° است.")
        }
        addT("lat_09", "parallel", DifficultyLevel.MEDIUM) { r ->
            val deg = r.nextInt(35, 145)
            q("lat_09", m, "parallel", DifficultyLevel.MEDIUM, "par_alt:$deg",
                "در دو خط موازی و یک خط مورب، زاویهٔ متبادل داخلی زاویهٔ $deg° چند درجه است؟", null,
                ChoiceBuilder.buildNumericChoices(deg.toLong(), listOf((180 - deg - deg).toLong(), 10L, -10L, 5L), r) { "$it°" },
                listOf("زاویه‌های متبادل داخلی در خطوط موازی مساوی‌اند."), "پاسخ $deg° است.")
        }
        addT("lat_10", "parallel", DifficultyLevel.HARD) { r ->
            val deg = r.nextInt(40, 140)
            val ans = (180 - deg).toLong()
            q("lat_10", m, "parallel", DifficultyLevel.HARD, "par_same:$deg",
                "در دو خط موازی و خط مورب، اگر یک زاویه داخلی $deg° باشد، زاویهٔ داخلی هم‌طرف آن چند است؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(-10L, 10L, 5L, -5L, (deg - ans).toLong()), r) { "$it°" },
                listOf("دو زاویه داخلی هم‌طرف مکمل یکدیگرند."), "180° − $deg° = $ans°.")
        }
        addT("lat_11", "triangle_angle", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(30, 80)
            val b = r.nextInt(30, 80)
            val c = (180 - a - b).toLong()
            q("lat_11", m, "triangle_angle", DifficultyLevel.EASY, "tri_c:${minOf(a, b)}:${maxOf(a, b)}",
                "دو زاویهٔ مثلثی $a° و $b° هستند. زاویهٔ سوم چند درجه است؟", "180° − ($a° + $b°)",
                ChoiceBuilder.buildNumericChoices(c, listOf(-5L, 5L, 10L, -10L, 2L), r) { "$it°" },
                listOf("مجموع زوایای داخلی مثلث 180° است."), "180° − ${a + b}° = $c°.")
        }
        addT("lat_12", "triangle_type", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(25, 70)
            val b = 90 - a
            q("lat_12", m, "triangle_type", DifficultyLevel.EASY, "tri_rt:$a",
                "مثلثی با زاویه‌های $a°، $b° و 90° چه نوع مثلثی است؟", null,
                ChoiceBuilder.buildChoices("قائم‌الزاویه", listOf("حاده‌الزاویه", "منفرجه‌الزاویه", "متساوی‌الاضلاع"), r),
                listOf("یک زاویهٔ مثلث دقیقاً 90° است."), "به دلیل داشتن زاویه راست، قائم‌الزاویه است.")
        }
        addT("lat_13", "triangle_type", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(15, 45)
            val b = r.nextInt(15, 40)
            val c = 180 - a - b
            q("lat_13", m, "triangle_type", DifficultyLevel.MEDIUM, "tri_ob:$a:$b",
                "مثلثی با زاویه‌های $a° و $b° چه نوع مثلثی است؟", "∠C = $c°",
                ChoiceBuilder.buildChoices("منفرجه‌الزاویه", listOf("حاده‌الزاویه", "قائم‌الزاویه", "متساوی‌الاضلاع"), r),
                listOf("زاویه سوم $c° > 90° است."), "چون یک زاویه باز دارد، منفرجه‌الزاویه است.")
        }
        addT("lat_14", "triangle_type", DifficultyLevel.EASY) { r ->
            val s = r.nextInt(3, 15)
            q("lat_14", m, "triangle_type", DifficultyLevel.EASY, "tri_eq:$s",
                "مثلثی با ضلع‌های $s، $s و $s سانتی‌متر چه نام دارد؟", null,
                ChoiceBuilder.buildChoices("متساوی‌الاضلاع", listOf("متساوی‌الساقین", "مختلف‌الاضلاع", "قائم‌الزاویه"), r),
                listOf("هر سه ضلع برابرند."), "این مثلث متساوی‌الاضلاع است.")
        }
        addT("lat_15", "triangle_type", DifficultyLevel.EASY) { r ->
            val s = r.nextInt(5, 14)
            val base = r.nextInt(3, s * 2 - 2).let { if (it == s) it + 1 else it }
            q("lat_15", m, "triangle_type", DifficultyLevel.EASY, "tri_iso:$s:$base",
                "مثلثی با ضلع‌های $s، $s و $base چه نوع مثلثی است؟", null,
                ChoiceBuilder.buildChoices("متساوی‌الساقین", listOf("متساوی‌الاضلاع", "مختلف‌الاضلاع", "راست"), r),
                listOf("دقیقاً دو ضلع با هم برابرند."), "این مثلث متساوی‌الساقین است.")
        }
        addT("lat_16", "triangle_iso", DifficultyLevel.MEDIUM) { r ->
            val apex = r.nextInt(20, 120) / 2 * 2
            val baseAngle = ((180 - apex) / 2).toLong()
            q("lat_16", m, "triangle_iso", DifficultyLevel.MEDIUM, "iso_b:$apex",
                "زاویهٔ رأس یک مثلث متساوی‌الساقین $apex° است. هر زاویهٔ قاعده چند درجه است؟", null,
                ChoiceBuilder.buildNumericChoices(baseAngle, listOf(-5L, 5L, 10L, -10L, 2L), r) { "$it°" },
                listOf("(180° − $apex°) ÷ 2 = $baseAngle°."), "هر دو زاویه قاعده برابر $baseAngle° هستند.")
        }
        addT("lat_17", "triangle_ext", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(30, 80)
            val b = r.nextInt(30, 80)
            val ext = (a + b).toLong()
            q("lat_17", m, "triangle_ext", DifficultyLevel.MEDIUM, "ext:${minOf(a, b)}:${maxOf(a, b)}",
                "دو زاویه داخلی غیرمجاور مثلثی $a° و $b° هستند. زاویهٔ خارجی چند درجه است؟", "$a° + $b° = ?",
                ChoiceBuilder.buildNumericChoices(ext, listOf(-5L, 5L, 10L, -10L, (180 - ext).let { if (it == 0L) 8L else it }), r) { "$it°" },
                listOf("زاویه خارجی = مجموع دو زاویه داخلی غیرمجاور."), "پاسخ برابر $ext° است.")
        }
        addT("lat_18", "triangle_ext", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(30, 75)
            val b = r.nextInt(30, 75)
            val ext = a + b
            q("lat_18", m, "triangle_ext", DifficultyLevel.HARD, "ext_in:$ext:$a",
                "زاویهٔ خارجی مثلثی $ext° و یکی از دو زاویه داخلی غیرمجاور $a° است. دیگری چند درجه است؟",
                "$ext° − $a° = ?", ChoiceBuilder.buildNumericChoices(b.toLong(), listOf(-5L, 5L, 10L, -10L, 2L), r) { "$it°" },
                listOf("زاویه مجهول = $ext° − $a° = $b°."), "پاسخ برابر $b° است.")
        }
        addT("lat_19", "line_concept", DifficultyLevel.EASY) { r ->
            val idx = r.nextInt(0, 3)
            val defs = listOf(
                Triple("خط", "از دو طرف بی‌نهایت ادامه دارد", "دارای طول محدود است"),
                Triple("نیم‌خط", "از یک نقطه شروع شده و از یک طرف بی‌نهایت ادامه دارد", "از دو طرف بی‌نهایت ادامه دارد"),
                Triple("پاره‌خط", "بین دو نقطه ابتدا و انتها محدود است و طول معین دارد", "نقطه شروع ندارد")
            )
            val d = defs[idx]
            q("lat_19", m, "line_concept", DifficultyLevel.EASY, "lc:$idx",
                "کدام ویژگی دربارهٔ «${d.first}» درست است؟", null,
                ChoiceBuilder.buildChoices(d.second, listOf(d.third, "هیچ زاویه‌ای نمی‌سازد", "همیشه عمودی است"), r),
                listOf(d.second), "تعریف ${d.first}: ${d.second}.")
        }
        addT("lat_20", "comp_supp_eq", DifficultyLevel.HARD) { r ->
            val x = r.nextInt(15, 75)
            val ans = (180 - x) - (90 - x)
            q("lat_20", m, "comp_supp_eq", DifficultyLevel.HARD, "cs_diff:$x",
                "تفاضل مکمل و متمم زاویهٔ $x° همیشه چند درجه است؟", null,
                ChoiceBuilder.buildChoices("90°", listOf("180°", "$x°", "${2 * x}°"), r),
                listOf("(180 − $x) − (90 − $x) = $ans°."), "مکمل هر زاویه حاده همیشه 90° از متمم آن بیشتر است.")
        }
        addT("lat_21", "triangle_angle", DifficultyLevel.MEDIUM) { r ->
            val x = r.nextInt(15, 55)
            val other = (90 - x).toLong()
            q("lat_21", m, "triangle_angle", DifficultyLevel.MEDIUM, "rt_oth:$x",
                "در مثلث قائم‌الزاویه، اگر یک زاویهٔ حاده $x° باشد، زاویهٔ حاده دیگر چند درجه است؟", null,
                ChoiceBuilder.buildNumericChoices(other, listOf(-5L, 5L, 10L, -10L, 2L), r) { "$it°" },
                listOf("مجموع دو زاویه حاده در مثلث قائم‌الزاویه 90° است."), "90° − $x° = $other°.")
        }
        addT("lat_22", "triangle_ineq", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(3, 10)
            val b = r.nextInt(3, 10)
            val validC = maxOf(a, b)
            val badC = a + b + r.nextInt(1, 5)
            q("lat_22", m, "triangle_ineq", DifficultyLevel.HARD, "ineq:$a:$b",
                "با دو ضلع $a و $b، کدام عدد می‌تواند ضلع سوم یک مثلث باشد؟", null,
                ChoiceBuilder.buildChoices("$validC", listOf("$badC", "${a + b}", "${a + b + 3}"), r),
                listOf("مجموع هر دو ضلع مثلث باید از ضلع سوم بیشتر باشد."), "ضلع $validC شرط $a + $b > $validC را برقرار می‌کند.")
        }
        addT("lat_23", "angle_eq", DifficultyLevel.HARD) { r ->
            val x = r.nextInt(15, 40)
            q("lat_23", m, "angle_eq", DifficultyLevel.HARD, "aeq:$x",
                "اگر دو زاویه 2x و x روی یک نیم‌صفحه (مکمل هم) باشند، مقدار 2x چیست؟", "3x = 180°",
                ChoiceBuilder.buildChoices("120°", listOf("60°", "90°", "150°"), r),
                listOf("x = 60° پس 2x = 120°."), "زاویهٔ بزرگ‌تر 120° است.")
        }
        addT("lat_24", "angle_eq", DifficultyLevel.HARD) { r ->
            val k = r.nextInt(2, 5)
            val x = 90.0 / (k + 1)
            val deg = r.nextInt(10, 40)
            val supp = (180 - 2 * deg).toLong()
            q("lat_24", m, "angle_eq", DifficultyLevel.HARD, "iso_apex:$deg",
                "در مثلث متساوی‌الساقین هر زاویه قاعده $deg° است. زاویه رأس چند درجه است؟", null,
                ChoiceBuilder.buildNumericChoices(supp, listOf(-5L, 5L, 10L, -10L, 2L), r) { "$it°" },
                listOf("180° − 2×$deg° = $supp°."), "زاویه رأس برابر $supp° است.")
        }
        addT("lat_25", "triangle_sides", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(4, 10)
            val b = a + 1
            val c = a + 2
            q("lat_25", m, "triangle_sides", DifficultyLevel.MEDIUM, "ts_diff:$a",
                "مثلثی با ضلع‌های $a، $b و $c چه نوع مثلثی است؟", null,
                ChoiceBuilder.buildChoices("مختلف‌الاضلاع", listOf("متساوی‌الاضلاع", "متساوی‌الساقین", "نیم‌صفحه"), r),
                listOf("هر سه ضلع اندازه متفاوت دارند."), "این مثلث مختلف‌الاضلاع است.")
        }
        addT("lat_26", "triangle_eq_angle", DifficultyLevel.EASY) { r ->
            val side = r.nextInt(3, 20)
            q("lat_26", m, "triangle_eq_angle", DifficultyLevel.EASY, "eqa:$side",
                "در مثلث متساوی‌الاضلاع به ضلع $side، هر زاویه داخلی چند درجه است؟", null,
                ChoiceBuilder.buildChoices("60°", listOf("45°", "90°", "$side°"), r),
                listOf("180° ÷ 3 = 60°."), "زاویه داخلی مثلث متساوی‌الاضلاع مستقل از طول ضلع و همیشه 60° است.")
        }
        addT("lat_27", "angle_sum", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(15, 65)
            val b = r.nextInt(15, 65)
            val ans = (90 - a - b).let { if (it <= 0) 180 - a - b else it }.toLong()
            val target = if (a + b < 90) 90 else 180
            q("lat_27", m, "angle_sum", DifficultyLevel.MEDIUM, "asum:$a:$b",
                "سه زاویه مجموعاً $target° دارند. اگر دوتا $a° و $b° باشند، سومی چند درجه است؟",
                "$target° − ($a° + $b°)", ChoiceBuilder.buildNumericChoices(ans, listOf(-5L, 5L, 10L, -10L), r) { "$it°" },
                listOf("$target° − ${a + b}° = $ans°."), "پاسخ برابر $ans° است.")
        }
        addT("lat_28", "parallel", DifficultyLevel.HARD) { r ->
            val deg = r.nextInt(30, 80)
            val ans = (180 - deg).toLong()
            q("lat_28", m, "parallel", DifficultyLevel.HARD, "par_ext:$deg",
                "یک خط مورب با دو خط موازی زاویه تند $deg° ساخته است. هر زاویه باز آن شکل چند درجه است؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(-10L, 10L, 5L, -5L), r) { "$it°" },
                listOf("زاویه تند و باز روی یک خط مکمل‌اند."), "180° − $deg° = $ans°.")
        }
        addT("lat_29", "angle_type", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(20, 60)
            val b = r.nextInt(20, 60)
            val sum = a + b
            val kind = Phase8GeometryStatsSetsMath.classifyAngle(sum).labelFa
            q("lat_29", m, "angle_type", DifficultyLevel.MEDIUM, "sum_k:$a:$b",
                "مجموع دو زاویه $a° و $b° چه نوع زاویه‌ای می‌سازد؟", "$a° + $b° = $sum°",
                ChoiceBuilder.buildChoices(kind, listOf("تند (حاده)", "راست (قائمه)", "باز (منفرجه)", "نیم‌صفحه"), r),
                listOf("مجموع برابر $sum° است."), "زاویهٔ $sum° از نوع $kind است.",
                VisualSpec.AngleDiagramSpec(sum, "$sum°"))
        }
        addT("lat_30", "triangle_type", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(45, 70)
            val b = r.nextInt(45, 70)
            val c = 180 - a - b
            q("lat_30", m, "triangle_type", DifficultyLevel.HARD, "ac_t:$a:$b",
                "مثلثی با زاویه‌های $a°، $b° و $c° از نظر زاویه چه نوع است؟", null,
                ChoiceBuilder.buildChoices("حاده‌الزاویه", listOf("قائم‌الزاویه", "منفرجه‌الزاویه", "متساوی‌الاضلاع"), r),
                listOf("هر سه زاویه کمتر از 90° هستند."), "این مثلث حاده‌الزاویه است.")
        }
    }

    // =========================================================================
    // LEVEL_26: COORDINATE_GRAPHS — 30 parametric templates
    // =========================================================================
    val coordinateGraphsTemplates: List<QuestionTemplate> = buildList {
        val m = "coordinate_graphs"
        fun addT(id: String, skill: String, diff: DifficultyLevel, gen: (Random) -> GeneratedQuestion) {
            add(QuestionTemplate(id, m, skill, diff, gen))
        }

        addT("cg_01", "quadrant", DifficultyLevel.EASY) { r ->
            val x = r.nextInt(1, 9)
            val y = r.nextInt(1, 9)
            q("cg_01", m, "quadrant", DifficultyLevel.EASY, "q1:$x:$y", "نقطهٔ ($x, $y) در کدام ناحیه است؟", "($x, $y)",
                ChoiceBuilder.buildChoices("ناحیه اول", listOf("ناحیه دوم", "ناحیه سوم", "ناحیه چهارم"), r),
                listOf("طول و عرض هر دو مثبت‌اند."), "نقطه (+,+) در ناحیه اول است.",
                VisualSpec.CoordinatePointSpec(listOf(x to y), "($x, $y)"))
        }
        addT("cg_02", "quadrant", DifficultyLevel.EASY) { r ->
            val x = -r.nextInt(1, 9)
            val y = r.nextInt(1, 9)
            q("cg_02", m, "quadrant", DifficultyLevel.EASY, "q2:$x:$y", "نقطهٔ ($x, $y) در کدام ناحیه است؟", "($x, $y)",
                ChoiceBuilder.buildChoices("ناحیه دوم", listOf("ناحیه اول", "ناحیه سوم", "ناحیه چهارم"), r),
                listOf("طول منفی و عرض مثبت است."), "نقطه (−,+) در ناحیه دوم است.")
        }
        addT("cg_03", "quadrant", DifficultyLevel.EASY) { r ->
            val x = -r.nextInt(1, 9)
            val y = -r.nextInt(1, 9)
            q("cg_03", m, "quadrant", DifficultyLevel.EASY, "q3:$x:$y", "نقطهٔ ($x, $y) در کدام ناحیه قرار دارد؟", "($x, $y)",
                ChoiceBuilder.buildChoices("ناحیه سوم", listOf("ناحیه اول", "ناحیه دوم", "ناحیه چهارم"), r),
                listOf("هر دو مختصه منفی‌اند."), "نقطه (−,−) در ناحیه سوم است.")
        }
        addT("cg_04", "quadrant", DifficultyLevel.EASY) { r ->
            val x = r.nextInt(1, 9)
            val y = -r.nextInt(1, 9)
            q("cg_04", m, "quadrant", DifficultyLevel.EASY, "q4:$x:$y", "نقطهٔ ($x, $y) در کدام ناحیه است؟", "($x, $y)",
                ChoiceBuilder.buildChoices("ناحیه چهارم", listOf("ناحیه اول", "ناحیه دوم", "ناحیه سوم"), r),
                listOf("طول مثبت و عرض منفی است."), "نقطه (+,−) در ناحیه چهارم است.")
        }
        addT("cg_05", "axis", DifficultyLevel.EASY) { r ->
            val x = r.nextInt(-8, 9).let { if (it == 0) 3 else it }
            q("cg_05", m, "axis", DifficultyLevel.EASY, "ax:$x", "نقطهٔ ($x, 0) روی کدام محور قرار دارد؟", "($x, 0)",
                ChoiceBuilder.buildChoices("روی محور افقی (x)", listOf("روی محور عمودی (y)", "ناحیه اول", "مبدأ مختصات"), r),
                listOf("وقتی y = 0 است نقطه روی محور افقی قرار دارد."), "پاسخ: محور x.")
        }
        addT("cg_06", "axis", DifficultyLevel.EASY) { r ->
            val y = r.nextInt(-8, 9).let { if (it == 0) 4 else it }
            q("cg_06", m, "axis", DifficultyLevel.EASY, "ay:$y", "نقطهٔ (0, $y) روی کدام محور قرار دارد؟", "(0, $y)",
                ChoiceBuilder.buildChoices("روی محور عمودی (y)", listOf("روی محور افقی (x)", "ناحیه دوم", "مبدأ مختصات"), r),
                listOf("وقتی x = 0 است نقطه روی محور عمودی قرار دارد."), "پاسخ: محور y.")
        }
        addT("cg_07", "read_coord", DifficultyLevel.EASY) { r ->
            val x = r.nextInt(-8, 9)
            val y = r.nextInt(-8, 9)
            q("cg_07", m, "read_coord", DifficultyLevel.EASY, "rx:$x:$y", "در زوج مرتب ($x, $y)، طول (مؤلفه افقی) کدام است؟",
                "($x, $y)", ChoiceBuilder.buildNumericChoices(x.toLong(), listOf((y - x).let { if (it == 0) 2 else it }.toLong(), 1L, -1L, 2L), r),
                listOf("عدد اول زوج مرتب طول (x) است."), "طول نقطه برابر $x است.")
        }
        addT("cg_08", "read_coord", DifficultyLevel.EASY) { r ->
            val x = r.nextInt(-8, 9)
            val y = r.nextInt(-8, 9)
            q("cg_08", m, "read_coord", DifficultyLevel.EASY, "ry:$x:$y", "در زوج مرتب ($x, $y)، عرض (مؤلفه عمودی) کدام است؟",
                "($x, $y)", ChoiceBuilder.buildNumericChoices(y.toLong(), listOf((x - y).let { if (it == 0) 2 else it }.toLong(), 1L, -1L, 2L), r),
                listOf("عدد دوم زوج مرتب عرض (y) است."), "عرض نقطه برابر $y است.")
        }
        addT("cg_09", "symmetry", DifficultyLevel.MEDIUM) { r ->
            val x = r.nextInt(-6, 7).let { if (it == 0) 2 else it }
            val y = r.nextInt(-6, 7).let { if (it == 0) 3 else it }
            q("cg_09", m, "symmetry", DifficultyLevel.MEDIUM, "symx:$x:$y",
                "قرینهٔ نقطه ($x, $y) نسبت به محور x کدام است؟", null,
                ChoiceBuilder.buildChoices("($x, ${-y})", listOf("(${-x}, $y)", "(${-x}, ${-y})", "($y, $x)"), r),
                listOf("در تقارن نسبت به محور x، علامت y عوض می‌شود."), "پاسخ: ($x, ${-y}).")
        }
        addT("cg_10", "symmetry", DifficultyLevel.MEDIUM) { r ->
            val x = r.nextInt(-6, 7).let { if (it == 0) 2 else it }
            val y = r.nextInt(-6, 7).let { if (it == 0) 3 else it }
            q("cg_10", m, "symmetry", DifficultyLevel.MEDIUM, "symy:$x:$y",
                "قرینهٔ نقطه ($x, $y) نسبت به محور y کدام است؟", null,
                ChoiceBuilder.buildChoices("(${-x}, $y)", listOf("($x, ${-y})", "(${-x}, ${-y})", "($y, $x)"), r),
                listOf("در تقارن نسبت به محور y، علامت x عوض می‌شود."), "پاسخ: (${-x}, $y).")
        }
        addT("cg_11", "symmetry", DifficultyLevel.HARD) { r ->
            val x = r.nextInt(-6, 7).let { if (it == 0) 3 else it }
            val y = r.nextInt(-6, 7).let { if (it == 0) -2 else it }
            q("cg_11", m, "symmetry", DifficultyLevel.HARD, "symo:$x:$y",
                "قرینهٔ نقطه ($x, $y) نسبت به مبدأ مختصات کدام است؟", null,
                ChoiceBuilder.buildChoices("(${-x}, ${-y})", listOf("($x, ${-y})", "(${-x}, $y)", "($y, $x)"), r),
                listOf("در تقارن نسبت به مبدأ، علامت هر دو مؤلفه عوض می‌شود."), "پاسخ: (${-x}, ${-y}).")
        }
        addT("cg_12", "table", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(2, 6)
            val b = r.nextInt(0, 7)
            val x = r.nextInt(1, 7)
            val y = (k * x + b).toLong()
            q("cg_12", m, "table", DifficultyLevel.EASY, "tbl:$k:$b:$x",
                "در رابطهٔ y = ${k}x + $b، به ازای x = $x مقدار y چند است؟", "x = $x",
                ChoiceBuilder.buildNumericChoices(y, listOf(-k.toLong(), k.toLong(), 1L, -1L), r),
                listOf("y = $k($x) + $b = $y."), "مقدار y برابر $y است.")
        }
        addT("cg_13", "table", DifficultyLevel.MEDIUM) { r ->
            val k = r.nextInt(2, 6)
            val b = r.nextInt(1, 8)
            val x = r.nextInt(1, 6)
            val y = k * x + b
            q("cg_13", m, "table", DifficultyLevel.MEDIUM, "tbl_x:$k:$b:$x",
                "اگر نقطه ($x, ?) روی خط y = ${k}x + $b باشد، عدد گمشده چیست؟", null,
                ChoiceBuilder.buildNumericChoices(y.toLong(), listOf(-2L, 2L, 1L, -1L), r),
                listOf("y = $k×$x + $b = $y."), "مقدار عرض برابر $y است.")
        }
        addT("cg_14", "slope", DifficultyLevel.MEDIUM) { r ->
            val x1 = r.nextInt(-3, 4)
            val y1 = r.nextInt(-3, 4)
            val dx = r.nextInt(1, 5)
            val slope = r.nextInt(-3, 5).let { if (it == 0) 2 else it }
            val x2 = x1 + dx
            val y2 = y1 + dx * slope
            q("cg_14", m, "slope", DifficultyLevel.MEDIUM, "slp:$x1:$y1:$x2:$y2",
                "شیب خط گذرنده از نقاط ($x1, $y1) و ($x2, $y2) چند است؟", "m = (y₂−y₁)/(x₂−x₁)",
                ChoiceBuilder.buildNumericChoices(slope.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("(${y2} − $y1) ÷ (${x2} − $x1) = ${dx * slope} ÷ $dx = $slope."), "شیب خط برابر $slope است.")
        }
        addT("cg_15", "slope", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(-5, 6).let { if (it == 0) 3 else it }
            val b = r.nextInt(-6, 7)
            val bPart = if (b >= 0) "+ $b" else "− ${-b}"
            q("cg_15", m, "slope", DifficultyLevel.EASY, "slp_eq:$k:$b",
                "شیب خط با معادلهٔ y = ${k}x $bPart چند است؟", "y = mx + b",
                ChoiceBuilder.buildNumericChoices(k.toLong(), listOf((b - k).let { if (it == 0) 2 else it }.toLong(), 1L, -1L, -2L * k), r),
                listOf("در معادله y = mx + b، ضریب x همان شیب خط است."), "شیب این خط $k است.")
        }
        addT("cg_16", "intercept", DifficultyLevel.MEDIUM) { r ->
            val k = r.nextInt(-4, 5).let { if (it == 0) 2 else it }
            val b = r.nextInt(-7, 8)
            val bPart = if (b >= 0) "+ $b" else "− ${-b}"
            q("cg_16", m, "intercept", DifficultyLevel.MEDIUM, "int:$k:$b",
                "خط y = ${k}x $bPart محور y را در چه عرضی قطع می‌کند؟", "x = 0",
                ChoiceBuilder.buildNumericChoices(b.toLong(), listOf((k - b).let { if (it == 0) 2 else it }.toLong(), 1L, -1L, 2L), r),
                listOf("در محل برخورد با محور y، مقدار x صفر است: y = $b."), "عرض از مبدأ برابر $b است.")
        }
        addT("cg_17", "slope_sign", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(1, 6) * if (r.nextBoolean()) 1 else -1
            val ans = if (k > 0) "صعودی (رو به بالا)" else "نزولی (رو به پایین)"
            q("cg_17", m, "slope_sign", DifficultyLevel.EASY, "ss:$k",
                "اگر شیب خطی برابر $k باشد، جهت حرکت خط (از چپ به راست) چگونه است؟", "m = $k",
                ChoiceBuilder.buildChoices(ans, listOf("صعودی (رو به بالا)", "نزولی (رو به پایین)", "افقی ثابت", "عمودی"), r),
                listOf("شیب مثبت یعنی صعودی و شیب منفی یعنی نزولی."), "این خط $ans است.")
        }
        addT("cg_18", "on_line", DifficultyLevel.MEDIUM) { r ->
            val k = r.nextInt(2, 5)
            val b = r.nextInt(-3, 5)
            val x = r.nextInt(1, 5)
            val y = k * x + b
            val bPart = if (b >= 0) "+ $b" else "− ${-b}"
            q("cg_18", m, "on_line", DifficultyLevel.MEDIUM, "onl:$k:$b:$x",
                "کدام نقطه روی خط y = ${k}x $bPart قرار دارد؟", null,
                ChoiceBuilder.buildChoices("($x, $y)", listOf("($x, ${y + 1})", "($x, ${y - 2})", "(${x + 1}, $y)"), r),
                listOf("با قرار دادن x = $x مقدار y = $y به دست می‌آید."), "نقطه ($x, $y) روی خط است.")
        }
        addT("cg_19", "distance", DifficultyLevel.HARD) { r ->
            val x1 = r.nextInt(-5, 2)
            val x2 = x1 + r.nextInt(3, 8)
            val y = r.nextInt(-4, 5)
            val dist = (x2 - x1).toLong()
            q("cg_19", m, "distance", DifficultyLevel.HARD, "dx:$x1:$x2:$y",
                "فاصله دو نقطه ($x1, $y) و ($x2, $y) چند واحد است؟", null,
                ChoiceBuilder.buildNumericChoices(dist, listOf(-1L, 1L, 2L, -2L), r) { "$it واحد" },
                listOf("عرض‌ها برابرند، پس فاصله = |$x2 − ($x1)| = $dist."), "فاصله برابر $dist واحد است.")
        }
        addT("cg_20", "distance", DifficultyLevel.HARD) { r ->
            val y1 = r.nextInt(-5, 2)
            val y2 = y1 + r.nextInt(3, 8)
            val x = r.nextInt(-4, 5)
            val dist = (y2 - y1).toLong()
            q("cg_20", m, "distance", DifficultyLevel.HARD, "dy:$x:$y1:$y2",
                "فاصله دو نقطه ($x, $y1) و ($x, $y2) چند واحد است؟", null,
                ChoiceBuilder.buildNumericChoices(dist, listOf(-1L, 1L, 2L, -2L), r) { "$it واحد" },
                listOf("طول‌ها برابرند، پس فاصله = |$y2 − ($y1)| = $dist."), "فاصله برابر $dist واحد است.")
        }
        addT("cg_21", "origin", DifficultyLevel.EASY) { r ->
            val x = r.nextInt(1, 5)
            q("cg_21", m, "origin", DifficultyLevel.EASY, "orig:$x",
                "مختصات مبدأ مختصات کدام زوج مرتب است؟", null,
                ChoiceBuilder.buildChoices("(0, 0)", listOf("($x, 0)", "(0, $x)", "(1, 1)"), r),
                listOf("محل تقاطع دو محور در (0, 0) است."), "مبدأ همیشه (0, 0) است.")
        }
        addT("cg_22", "move", DifficultyLevel.MEDIUM) { r ->
            val x = r.nextInt(-3, 4)
            val y = r.nextInt(-3, 4)
            val right = r.nextInt(1, 5)
            val up = r.nextInt(1, 5)
            q("cg_22", m, "move", DifficultyLevel.MEDIUM, "mv:$x:$y:$right:$up",
                "از نقطه ($x, $y) به اندازه $right واحد به راست و $up واحد به بالا برویم به کجا می‌رسیم؟", null,
                ChoiceBuilder.buildChoices("(${x + right}, ${y + up})",
                    listOf("(${x - right}, ${y + up})", "(${x + right}, ${y - up})", "(${x + up}, ${y + right})"), r),
                listOf("راست: +$right به x، بالا: +$up به y."), "مختصات جدید (${x + right}, ${y + up}) است.")
        }
        addT("cg_23", "slope", DifficultyLevel.HARD) { r ->
            val x = r.nextInt(-4, 5)
            val y1 = r.nextInt(-3, 3)
            val y2 = y1 + r.nextInt(2, 6)
            q("cg_23", m, "slope", DifficultyLevel.HARD, "vslp:$x:$y1:$y2",
                "شیب خط عمودی گذرنده از ($x, $y1) و ($x, $y2) چیست؟", null,
                ChoiceBuilder.buildChoices("تعریف‌نشده", listOf("0", "1", "${y2 - y1}"), r),
                listOf("مخرج برابر x₂ − x₁ = 0 می‌شود."), "شیب خط عمودی تعریف‌نشده است.")
        }
        addT("cg_24", "slope", DifficultyLevel.MEDIUM) { r ->
            val y = r.nextInt(-4, 5)
            val x1 = r.nextInt(-3, 2)
            val x2 = x1 + r.nextInt(2, 6)
            q("cg_24", m, "slope", DifficultyLevel.MEDIUM, "hslp:$x1:$x2:$y",
                "شیب خط افقی گذرنده از ($x1, $y) و ($x2, $y) چیست؟", null,
                ChoiceBuilder.buildChoices("0", listOf("تعریف‌نشده", "1", "$y"), r),
                listOf("تغییر عرض برابر 0 است: 0 ÷ (${x2 - x1}) = 0."), "شیب خط افقی همیشه صفر است.")
        }
        addT("cg_25", "table", DifficultyLevel.HARD) { r ->
            val k = r.nextInt(2, 5)
            val x = r.nextInt(2, 8)
            val b = r.nextInt(1, 6)
            val y = k * x + b
            q("cg_25", m, "table", DifficultyLevel.HARD, "inv_t:$k:$b:$x",
                "در خط y = ${k}x + $b، برای چه مقدار x، حاصل y = $y می‌شود؟", null,
                ChoiceBuilder.buildNumericChoices(x.toLong(), listOf(-1L, 1L, 2L, -2L), r),
                listOf("${k}x = ${y - b} ⇒ x = $x."), "پاسخ برابر x = $x است.")
        }
        addT("cg_26", "parallel_lines", DifficultyLevel.HARD) { r ->
            val k = r.nextInt(1, 6)
            val b1 = r.nextInt(1, 5)
            val b2 = b1 + r.nextInt(1, 4)
            q("cg_26", m, "parallel_lines", DifficultyLevel.HARD, "pll:$k:$b1",
                "کدام خط با خط y = ${k}x + $b1 موازی است؟", null,
                ChoiceBuilder.buildChoices("y = ${k}x + $b2", listOf("y = ${k + 1}x + $b1", "y = ${-k}x + $b1", "y = x + $b2"), r),
                listOf("دو خط موازی شیب برابر دارند."), "هر دو شیب $k دارند.")
        }
        addT("cg_27", "read_coord", DifficultyLevel.MEDIUM) { r ->
            val y = r.nextInt(2, 9)
            q("cg_27", m, "read_coord", DifficultyLevel.MEDIUM, "eq_pair:$y",
                "در کدام ناحیه هر دو مؤلفه x و y همواره منفی هستند؟", null,
                ChoiceBuilder.buildChoices("ناحیه سوم", listOf("ناحیه اول", "ناحیه دوم", "ناحیه چهارم"), r),
                listOf("در پایین-چپ صفحه مختصات، x < 0 و y < 0."), "پاسخ: ناحیه سوم.")
        }
        addT("cg_28", "origin_line", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(2, 7)
            q("cg_28", m, "origin_line", DifficultyLevel.EASY, "ol:$k",
                "کدام خط از مبدأ مختصات (0, 0) می‌گذرد؟", null,
                ChoiceBuilder.buildChoices("y = ${k}x", listOf("y = ${k}x + 1", "y = ${k}x − 2", "y = $k"), r),
                listOf("با قرار دادن x = 0 باید y = 0 شود."), "خط y = ${k}x از مبدأ می‌گذرد.")
        }
        addT("cg_29", "table", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(2, 6)
            val x = r.nextInt(2, 7)
            q("cg_29", m, "table", DifficultyLevel.EASY, "prop:$k:$x",
                "در جدول y = ${k}x، اگر x = $x باشد مقدار y چیست؟", "y = ${k}x",
                ChoiceBuilder.buildNumericChoices((k * x).toLong(), listOf(-k.toLong(), k.toLong(), 1L, -1L), r),
                listOf("$k × $x = ${k * x}."), "مقدار y برابر ${k * x} است.")
        }
        addT("cg_30", "quadrant", DifficultyLevel.MEDIUM) { r ->
            val x = r.nextInt(1, 7)
            val y = -r.nextInt(1, 7)
            q("cg_30", m, "quadrant", DifficultyLevel.MEDIUM, "q4m:$x:$y",
                "نقطه‌ای با طول مثبت ($x) و عرض منفی ($y) در کدام ناحیه است؟", "($x, $y)",
                ChoiceBuilder.buildChoices("ناحیه چهارم", listOf("ناحیه اول", "ناحیه دوم", "ناحیه سوم"), r),
                listOf("سمت راست محور y و پایین محور x."), "ناحیه چهارم.",
                VisualSpec.CoordinatePointSpec(listOf(x to y), "($x, $y)"))
        }
    }
}
