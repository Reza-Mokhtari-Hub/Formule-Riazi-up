package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.math.abs
import kotlin.random.Random

private fun p79(
    mod: String, id: String, sk: String, d: DifficultyLevel, fp: String,
    p: String, ex: String?, ch: Pair<List<String>, Int>, st: String, v: VisualSpec? = null
) = GeneratedQuestion("${id}_${fp.hashCode()}", id, mod, sk, d, fp, p, ex, ch.first, ch.second, listOf(st), st, v)

private fun tList(mod: String, block: MutableList<QuestionTemplate>.((String, String, DifficultyLevel, (Random) -> GeneratedQuestion) -> Unit) -> Unit): List<QuestionTemplate> =
    buildList { block { id, sk, d, g -> add(QuestionTemplate(id, mod, sk, d, g)) } }

object PrimaryP7ToP9Templates {

    val p7Templates: List<QuestionTemplate> = tList("primary_measurement_units") { addT ->
        val m = "primary_measurement_units"
        val E = DifficultyLevel.EASY; val M = DifficultyLevel.MEDIUM; val H = DifficultyLevel.HARD
        fun num(id: String, sk: String, d: DifficultyLevel, fp: String, p: String, ex: String?, ans: Int, off: List<Int>, st: String, r: Random, v: VisualSpec? = null) =
            p79(m, id, sk, d, fp, p, ex, ChoiceBuilder.buildNumericChoices(ans, off, r), st, v)

        addT("p7_t01", "cm_mm", E) { r -> val v = r.nextInt(2, 50); num("p7_t01", "cm_mm", E, "a:$v", "$v سانتی‌متر چند میلی‌متر است؟", "$v × 10", v*10, listOf(10,-10,5,v), "هر سانتی‌متر ۱۰ میلی‌متر است.", r, VisualSpec.RulerMeasureSpec(v.coerceAtMost(12).toDouble(), 12)) }
        addT("p7_t02", "mm_cm", E) { r -> val v = r.nextInt(2, 40); num("p7_t02", "mm_cm", E, "b:$v", "${v*10} میلی‌متر چند سانتی‌متر است؟", "${v*10} ÷ 10", v, listOf(1,-1,5,10), "تقسیم بر ۱۰.", r) }
        addT("p7_t03", "m_cm", E) { r -> val v = r.nextInt(1, 25); num("p7_t03", "m_cm", E, "c:$v", "$v متر چند سانتی‌متر است؟", "$v × 100", v*100, listOf(100,-100,10,50), "هر متر ۱۰۰ سانتی‌متر است.", r) }
        addT("p7_t04", "cm_m", E) { r -> val v = r.nextInt(1, 30); num("p7_t04", "cm_m", E, "d:$v", "${v*100} سانتی‌متر چند متر است؟", "${v*100} ÷ 100", v, listOf(1,-1,10,2), "تقسیم بر ۱۰۰.", r) }
        addT("p7_t05", "km_m", E) { r -> val v = r.nextInt(1, 20); num("p7_t05", "km_m", E, "e:$v", "$v کیلومتر چند متر است؟", "$v × 1000", v*1000, listOf(1000,-1000,100,500), "هر کیلومتر ۱۰۰۰ متر است.", r) }
        addT("p7_t06", "m_km", E) { r -> val v = r.nextInt(1, 30); num("p7_t06", "m_km", E, "f:$v", "${v*1000} متر چند کیلومتر است؟", "${v*1000} ÷ 1000", v, listOf(1,-1,10,2), "تقسیم بر ۱۰۰۰.", r) }
        addT("p7_t07", "kg_g", E) { r -> val v = r.nextInt(1, 25); num("p7_t07", "kg_g", E, "g:$v", "$v کیلوگرم چند گرم است؟", "$v × 1000", v*1000, listOf(1000,-1000,100,500), "هر کیلوگرم ۱۰۰۰ گرم است.", r) }
        addT("p7_t08", "g_kg", E) { r -> val v = r.nextInt(1, 30); num("p7_t08", "g_kg", E, "h:$v", "${v*1000} گرم چند کیلوگرم است؟", "${v*1000} ÷ 1000", v, listOf(1,-1,10,2), "تقسیم بر ۱۰۰۰.", r) }
        addT("p7_t09", "ton_kg", E) { r -> val v = r.nextInt(1, 20); num("p7_t09", "ton_kg", E, "i:$v", "$v تن چند کیلوگرم است؟", "$v × 1000", v*1000, listOf(1000,-1000,100,500), "هر تن ۱۰۰۰ کیلوگرم است.", r) }
        addT("p7_t10", "l_ml", E) { r -> val v = r.nextInt(1, 20); num("p7_t10", "l_ml", E, "j:$v", "$v لیتر چند میلی‌لیتر است؟", "$v × 1000", v*1000, listOf(1000,-1000,100,500), "هر لیتر ۱۰۰۰ میلی‌لیتر است.", r) }
        addT("p7_t11", "ml_l", E) { r -> val v = r.nextInt(1, 25); num("p7_t11", "ml_l", E, "k:$v", "${v*1000} میلی‌لیتر چند لیتر است؟", "${v*1000} ÷ 1000", v, listOf(1,-1,10,2), "تقسیم بر ۱۰۰۰.", r) }
        addT("p7_t12", "half_kg", E) { r -> val w = r.nextInt(1, 9); num("p7_t12", "half_kg", E, "l:$w", "$w٫۵ کیلوگرم چند گرم است؟", null, w*1000+500, listOf(500,-500,100,1000), "ضرب در ۱۰۰۰.", r) }
        addT("p7_t13", "half_m", E) { r -> val w = r.nextInt(1, 10); num("p7_t13", "half_m", E, "m:$w", "$w٫۵ متر چند سانتی‌متر است؟", null, w*100+50, listOf(50,-50,10,100), "ضرب در ۱۰۰.", r) }
        addT("p7_t14", "ruler", E) { r -> val s = r.nextInt(1, 5); val len = r.nextInt(2, 8); num("p7_t14", "ruler", E, "n:$s:$len", "مداد از عدد $s تا ${s+len} روی خط‌کش است. طولش؟", "${s+len} − $s", len, listOf(1,-1,s,2), "طول = انتها منهای ابتدا.", r, VisualSpec.RulerMeasureSpec(len.toDouble(), 12)) }
        addT("p7_t15", "best_u", E) { r ->
            val items = listOf("فاصله دو شهر" to "کیلومتر", "طول مداد" to "سانتی‌متر", "وزن سیب" to "گرم", "وزن کامیون" to "تن", "آب استخر" to "لیتر")
            val (o, u) = items[r.nextInt(items.size)]
            p79(m, "p7_t15", "best_u", E, "o:$o", "واحد مناسب برای «$o»؟", null, ChoiceBuilder.buildChoices(u, items.map { it.second }.filter { it != u }.shuffled(r).take(3), r), "واحد مناسب برابر $u است.")
        }
        addT("p7_t16", "water_temp", E) { r -> val f = r.nextBoolean(); num("p7_t16", "water_temp", E, "p:$f", if (f) "دمای انجماد آب (سلسیوس)؟" else "دمای جوش آب (سلسیوس)؟", null, if (f) 0 else 100, listOf(10,-10,50,37), "انجماد ۰ و جوش ۱۰۰.", r) }
        addT("p7_t17", "m_cm_sum", M) { r -> val a = r.nextInt(1, 8); val b = r.nextInt(5, 95); num("p7_t17", "m_cm_sum", M, "a:$a:$b", "$a متر و $b سانتی‌متر چند سانتی‌متر است؟", null, a*100+b, listOf(10,-10,100,-50), "${a*100}+$b=${a*100+b}.", r) }
        addT("p7_t18", "kg_g_sum", M) { r -> val a = r.nextInt(1, 9); val b = r.nextInt(50, 950); num("p7_t18", "kg_g_sum", M, "b:$a:$b", "$a کیلوگرم و $b گرم چند گرم است؟", null, a*1000+b, listOf(100,-100,50,1000), "${a*1000}+$b=${a*1000+b}.", r) }
        addT("p7_t19", "km_cm", M) { r -> val k = r.nextInt(1, 9); num("p7_t19", "km_cm", M, "c:$k", "$k کیلومتر چند سانتی‌متر است؟", null, k*100000, listOf(10000,-10000,100000,50000), "ضرب در ۱۰۰۰۰۰.", r) }
        addT("p7_t20", "m_mm", M) { r -> val k = r.nextInt(1, 15); num("p7_t20", "m_mm", M, "d:$k", "$k متر چند میلی‌متر است؟", null, k*1000, listOf(100,-100,500,1000), "ضرب در ۱۰۰۰.", r) }
        addT("p7_t21", "add_m_cm", M) { r -> val m1 = r.nextInt(1, 6); val c1 = r.nextInt(20, 80); val c2 = r.nextInt(30, 90); num("p7_t21", "add_m_cm", M, "e:$m1:$c1:$c2", "«$m1 متر و $c1 سانتی‌متر» + «$c2 سانتی‌متر»؟", null, m1*100+c1+c2, listOf(10,-10,100,-50), "${m1*100+c1}+$c2=${m1*100+c1+c2}.", r) }
        addT("p7_t22", "sub_kg_g", M) { r -> val kg = r.nextInt(2, 8); val g = r.nextInt(150, 850); num("p7_t22", "sub_kg_g", M, "f:$kg:$g", "از $kg کیلوگرم آرد $g گرم کم شود چند گرم می‌ماند؟", null, kg*1000-g, listOf(100,-100,500,-200), "${kg*1000}−$g=${kg*1000-g}.", r) }
        addT("p7_t23", "cups_250", M) { r -> val q = r.nextInt(2, 10); num("p7_t23", "cups_250", M, "g:$q", "$q لیوان ۲۵۰ میلی‌لیتری چند میلی‌لیتر است؟", null, q*250, listOf(250,-250,100,500), "$q × ۲۵۰ = ${q*250}.", r) }
        addT("p7_t24", "fill_500", M) { r -> val l = r.nextInt(2, 10); num("p7_t24", "fill_500", M, "h:$l", "$l لیتر چند لیوان ۵۰۰ میلی‌لیتری است؟", null, l*2, listOf(1,-1,2,4), "${l*1000}÷۵۰۰=${l*2}.", r) }
        addT("p7_t25", "temp_drop", M) { r -> val t = r.nextInt(2, 20); val d = r.nextInt(3, 18); num("p7_t25", "temp_drop", M, "i:$t:$d", "دما $t° بود و $d° کم شد. دمای جدید؟", "$t − $d", t-d, listOf(1,-1,2,-2), "$t − $d = ${t-d}.", r) }
        addT("p7_t26", "cmp_m_cm", M) { r ->
            val mt = r.nextInt(1, 8); val cm = r.nextInt(mt*100-40, mt*100+40)
            val ans = when { mt*100 > cm -> "$mt متر"; mt*100 < cm -> "$cm سانتی‌متر"; else -> "مساوی" }
            p79(m, "p7_t26", "cmp_m_cm", M, "j:$mt:$cm", "کدام بزرگ‌تر است: $mt متر یا $cm سانتی‌متر؟", null, ChoiceBuilder.buildChoices(ans, listOf("$mt متر", "$cm سانتی‌متر", "مساوی", "نامشخص").filter { it != ans }, r), "$mt متر = ${mt*100} سانتی‌متر.")
        }
        addT("p7_t27", "dec_m", M) { r -> val w = r.nextInt(1, 9); val d = r.nextInt(1, 9); num("p7_t27", "dec_m", M, "k:$w:$d", "$w٫$d متر چند سانتی‌متر است؟", null, w*100+d*10, listOf(10,-10,5,100), "ضرب در ۱۰۰.", r) }
        addT("p7_t28", "dec_kg", M) { r -> val w = r.nextInt(1, 9); val d = r.nextInt(1, 9); num("p7_t28", "dec_kg", M, "l:$w:$d", "$w٫$d کیلوگرم چند گرم است؟", null, w*1000+d*100, listOf(100,-100,50,1000), "ضرب در ۱۰۰۰.", r) }
        addT("p7_t29", "ton_and_kg", M) { r -> val t = r.nextInt(1, 6); val kg = r.nextInt(100, 900); num("p7_t29", "ton_and_kg", M, "m:$t:$kg", "$t تن و $kg کیلوگرم چند کیلوگرم است؟", null, t*1000+kg, listOf(100,-100,500,1000), "${t*1000}+$kg.", r) }
        addT("p7_t30", "dec_cm_mm", M) { r -> val w = r.nextInt(1, 12); val d = r.nextInt(1, 9); num("p7_t30", "dec_cm_mm", M, "n:$w:$d", "$w٫$d سانتی‌متر چند میلی‌متر است؟", null, w*10+d, listOf(1,-1,10,-10), "ضرب در ۱۰.", r) }
        addT("p7_t31", "km_mm", H) { r -> val k = r.nextInt(1, 5); num("p7_t31", "km_mm", H, "a:$k", "$k کیلومتر چند میلی‌متر است؟", null, k*1000000, listOf(100000,-100000,500000,1000000), "ضرب در یک میلیون.", r) }
        addT("p7_t32", "cut_ribbon", H) { r -> val mt = r.nextInt(2, 9); val p = listOf(20,25,50)[r.nextInt(3)]; num("p7_t32", "cut_ribbon", H, "b:$mt:$p", "روبان $mt متری با قطعات $p سانتی‌متری چند قطعه می‌شود؟", null, mt*100/p, listOf(1,-1,2,-2), "${mt*100}÷$p=${mt*100/p}.", r) }
        addT("p7_t33", "sum_2kg", H) { r -> val k1 = r.nextInt(1,5); val g1 = r.nextInt(300,900); val k2 = r.nextInt(1,5); val g2 = r.nextInt(300,900); num("p7_t33", "sum_2kg", H, "c:$k1:$g1:$k2:$g2", "«$k1 کیلو و $g1 گرم» + «$k2 کیلو و $g2 گرم»؟", null, (k1+k2)*1000+g1+g2, listOf(100,-100,1000,-1000), "جمع بر حسب گرم.", r) }
        addT("p7_t34", "l_cm3", H) { r -> val l = r.nextInt(2, 15); num("p7_t34", "l_cm3", H, "d:$l", "$l لیتر چند سانتی‌متر مکعب است؟", null, l*1000, listOf(100,-100,500,1000), "هر لیتر ۱۰۰۰ سانتی‌متر مکعب.", r) }
        addT("p7_t35", "m3_l", H) { r -> val v = r.nextInt(1, 12); num("p7_t35", "m3_l", H, "e:$v", "$v متر مکعب چند لیتر است؟", null, v*1000, listOf(100,-100,500,1000), "هر متر مکعب ۱۰۰۰ لیتر.", r) }
        addT("p7_t36", "temp_diff", H) { r -> val hi = r.nextInt(2, 18); val lo = -r.nextInt(2, 15); num("p7_t36", "temp_diff", H, "f:$hi:$lo", "اختلاف دمای $hi° و $lo°؟", "$hi − ($lo)", hi-lo, listOf(2,-2,1,4), "$hi − ($lo) = ${hi-lo}.", r) }
        addT("p7_t37", "perim_mix", H) { r -> val l = r.nextInt(2, 6); val w = r.nextInt(50, 150); num("p7_t37", "perim_mix", H, "g:$l:$w", "محیط مستطیل $l متر در $w سانتی‌متر به سانتی‌متر؟", null, 2*(l*100+w), listOf(100,-100,50,-50), "۲×(${l*100}+$w).", r) }
        addT("p7_t38", "glasses", H) { r -> val l = r.nextInt(2, 6); val g = listOf(150,200,250,300)[r.nextInt(4)]; num("p7_t38", "glasses", H, "h:$l:$g", "با $l لیتر چند لیوان کامل $g میلی‌لیتری پر می‌شود؟", null, l*1000/g, listOf(1,-1,2,-2), "${l*1000}÷$g.", r) }
        addT("p7_t39", "scale", H) { r -> val sc = r.nextInt(2, 10)*100; val mp = r.nextInt(3, 12); num("p7_t39", "scale", H, "i:$sc:$mp", "در مقیاس ۱ به $sc، $mp سانتی‌متر روی نقشه چند متر است؟", null, sc*mp/100, listOf(mp,-mp,10,5), "${sc*mp} سانتی‌متر = ${sc*mp/100} متر.", r) }
        addT("p7_t40", "boxes_w", H) { r -> val n = r.nextInt(4, 10); val w = r.nextInt(250, 800); num("p7_t40", "boxes_w", H, "j:$n:$w", "$n بسته $w گرمی جمعاً چند گرم است؟", "$n × $w", n*w, listOf(w,-w,100,-100), "$n×$w=${n*w}.", r) }
    }

    val p8Templates: List<QuestionTemplate> = tList("primary_perimeter_area_volume") { addT ->
        val m = "primary_perimeter_area_volume"
        val E = DifficultyLevel.EASY; val M = DifficultyLevel.MEDIUM; val H = DifficultyLevel.HARD
        fun num(id: String, sk: String, d: DifficultyLevel, fp: String, p: String, ex: String?, ans: Int, off: List<Int>, st: String, r: Random, v: VisualSpec? = null) =
            p79(m, id, sk, d, fp, p, ex, ChoiceBuilder.buildNumericChoices(ans, off, r), st, v)

        addT("p8_t01", "p_sq", E) { r -> val a = r.nextInt(2,25); num("p8_t01", "p_sq", E, "a:$a", "محیط مربع به ضلع $a؟", "4×$a", 4*a, listOf(a,-a,2,-2), "۴×$a=${4*a}.", r) }
        addT("p8_t02", "a_sq", E) { r -> val a = r.nextInt(2,16); num("p8_t02", "a_sq", E, "b:$a", "مساحت مربع به ضلع $a؟", "$a×$a", a*a, listOf(a,-a,4,-2), "$a×$a=${a*a}.", r, VisualSpec.RectangleGridAreaSpec(a.coerceAtMost(8), a.coerceAtMost(8), false)) }
        addT("p8_t03", "p_rec", E) { r -> val w = r.nextInt(3,18); val h = r.nextInt(2,12); num("p8_t03", "p_rec", E, "c:$w:$h", "محیط مستطیل $w×$h؟", "2×($w+$h)", 2*(w+h), listOf(w+h,2,-2,-4), "۲×(${w+h}).", r, VisualSpec.RectangleGridAreaSpec(w.coerceAtMost(9), h.coerceAtMost(6), true)) }
        addT("p8_t04", "a_rec", E) { r -> val w = r.nextInt(3,15); val h = r.nextInt(2,12); num("p8_t04", "a_rec", E, "d:$w:$h", "مساحت مستطیل $w×$h؟", "$w×$h", w*h, listOf(w,h,-w,2), "$w×$h=${w*h}.", r) }
        addT("p8_t05", "p_tri", E) { r -> val a = r.nextInt(3,15); val b = r.nextInt(3,15); val c = r.nextInt(abs(a-b)+1, a+b); num("p8_t05", "p_tri", E, "e:$a:$b:$c", "محیط مثلث با اضلاع $a، $b و $c؟", "$a+$b+$c", a+b+c, listOf(2,-2,1,-1), "جمع سه ضلع.", r) }
        addT("p8_t06", "s_sq", E) { r -> val a = r.nextInt(2,20); num("p8_t06", "s_sq", E, "f:$a", "محیط مربع ${4*a} است. ضلعش؟", "${4*a}÷4", a, listOf(1,-1,2,4), "${4*a}÷۴=$a.", r) }
        addT("p8_t07", "p_hex", E) { r -> val a = r.nextInt(2,15); num("p8_t07", "p_hex", E, "g:$a", "محیط شش‌ضلعی منتظم به ضلع $a؟", "6×$a", 6*a, listOf(a,-a,2,-2), "۶×$a.", r) }
        addT("p8_t08", "p_pent", E) { r -> val a = r.nextInt(2,18); num("p8_t08", "p_pent", E, "h:$a", "محیط پنج‌ضلعی منتظم به ضلع $a؟", "5×$a", 5*a, listOf(a,-a,2,-2), "۵×$a.", r) }
        addT("p8_t09", "a_tri", E) { r -> val b = r.nextInt(2,12)*2; val h = r.nextInt(2,12); num("p8_t09", "a_tri", E, "i:$b:$h", "مساحت مثلث با قاعده $b و ارتفاع $h؟", "{frac:$b×$h|2}", b*h/2, listOf(b*h/2,-h,h,2), "قاعده×ارتفاع÷۲.", r) }
        addT("p8_t10", "a_par", E) { r -> val b = r.nextInt(3,15); val h = r.nextInt(2,10); num("p8_t10", "a_par", E, "j:$b:$h", "مساحت متوازی‌الاضلاع با قاعده $b و ارتفاع $h؟", "$b×$h", b*h, listOf(b,h,-2,2), "قاعده×ارتفاع.", r) }
        addT("p8_t11", "v_cube", E) { r -> val a = r.nextInt(2,8); num("p8_t11", "v_cube", E, "k:$a", "حجم مکعب به ضلع $a؟", "{pow:$a|3}", a*a*a, listOf(a*a,-a,2,6), "$a×$a×$a.", r, VisualSpec.SolidShapeSpec("cube", a, a, a)) }
        addT("p8_t12", "v_box", E) { r -> val a = r.nextInt(2,8); val b = r.nextInt(2,7); val c = r.nextInt(2,6); num("p8_t12", "v_box", E, "l:$a:$b:$c", "حجم مکعب‌مستطیل $a×$b×$c؟", "$a×$b×$c", a*b*c, listOf(a*b,-a,b,4), "ضرب سه بعد.", r) }
        addT("p8_t13", "p_eq", E) { r -> val a = r.nextInt(2,25); num("p8_t13", "p_eq", E, "m:$a", "محیط مثلث متساوی‌الاضلاع به ضلع $a؟", "3×$a", 3*a, listOf(a,-a,1,-1), "۳×$a.", r) }
        addT("p8_t14", "side_rec", E) { r -> val w = r.nextInt(3,12); val h = r.nextInt(2,10); num("p8_t14", "side_rec", E, "n:$w:$h", "مساحت مستطیل ${w*h} و طول $w است. عرض؟", "${w*h}÷$w", h, listOf(1,-1,2,-2), "${w*h}÷$w=$h.", r) }
        addT("p8_t15", "c_per", E) { r -> val rad = r.nextInt(2,15); num("p8_t15", "c_per", E, "o:$rad", "با π≈۳، محیط دایره به شعاع $rad؟", "6×$rad", 6*rad, listOf(3*rad,-3,6,3), "۲×۳×$rad.", r) }
        addT("p8_t16", "c_area", E) { r -> val rad = r.nextInt(2,10); num("p8_t16", "c_area", E, "p:$rad", "با π≈۳، مساحت دایره به شعاع $rad؟", "3×{pow:$rad|2}", 3*rad*rad, listOf(3*rad,6*rad,-3,3), "۳×${rad*rad}.", r) }
        addT("p8_t17", "sfpr", M) { r -> val w = r.nextInt(4,15); val h = r.nextInt(2,10); val p = 2*(w+h); num("p8_t17", "sfpr", M, "a:$w:$h", "محیط مستطیل $p و طول $w است. عرض؟", null, h, listOf(1,-1,2,3), "نصف محیط − $w.", r) }
        addT("p8_t18", "afps", M) { r -> val a = r.nextInt(2,14); num("p8_t18", "afps", M, "b:$a", "محیط مربع ${4*a} است. مساحت؟", null, a*a, listOf(a,-a,4,-4), "ضلع $a ← مساحت ${a*a}.", r) }
        addT("p8_t19", "trap", M) { r -> val a = r.nextInt(3,12); val b = r.nextInt(a+2,18); val h = r.nextInt(2,6)*2; num("p8_t19", "trap", M, "c:$a:$b:$h", "مساحت ذوزنقه با قاعده‌های $a و $b و ارتفاع $h؟", null, (a+b)*h/2, listOf((a+b)/2,h,-h,4), "(${a+b})×$h÷۲.", r) }
        addT("p8_t20", "rhom", M) { r -> val p = r.nextInt(2,10)*2; val q = r.nextInt(3,12); num("p8_t20", "rhom", M, "d:$p:$q", "مساحت لوزی با قطرهای $p و $q؟", null, p*q/2, listOf(p*q/2,q,-q,2), "$p×$q÷۲.", r) }
        addT("p8_t21", "hvol", M) { r -> val l = r.nextInt(2,8); val w = r.nextInt(2,6); val h = r.nextInt(2,9); num("p8_t21", "hvol", M, "e:$l:$w:$h", "حجم جعبه ${l*w*h}، طول $l و عرض $w؛ ارتفاع؟", null, h, listOf(1,-1,2,-2), "${l*w*h}÷${l*w}.", r) }
        addT("p8_t22", "s_cube", M) { r -> val a = r.nextInt(2,9); num("p8_t22", "s_cube", M, "f:$a", "مساحت کل مکعب به ضلع $a؟", "6×{pow:$a|2}", 6*a*a, listOf(a*a,-a*a,6,-6), "۶×${a*a}.", r) }
        addT("p8_t23", "scale_a", M) { r -> val k = r.nextInt(2,7); num("p8_t23", "scale_a", M, "g:$k", "اگر ضلع مربع $k برابر شود، مساحت چند برابر می‌شود؟", "{pow:$k|2}", k*k, listOf(k,2*k,1,-1), "توان ۲.", r) }
        addT("p8_t24", "scale_v", M) { r -> val k = r.nextInt(2,6); num("p8_t24", "scale_v", M, "h:$k", "اگر ضلع مکعب $k برابر شود، حجم چند برابر می‌شود؟", "{pow:$k|3}", k*k*k, listOf(k*k,k,3*k,-1), "توان ۳.", r) }
        addT("p8_t25", "fence", M) { r -> val w = r.nextInt(4,14); val h = r.nextInt(3,10); val c = r.nextInt(2,6)*1000; num("p8_t25", "fence", M, "i:$w:$h:$c", "هزینه نرده دور باغچه $w×$h با متری $c تومان؟", null, 2*(w+h)*c, listOf(c,-c,2*c,-2*c), "محیط × $c.", r) }
        addT("p8_t26", "tiles", M) { r -> val a = r.nextInt(2,6)*2; val b = r.nextInt(2,6)*2; num("p8_t26", "tiles", M, "j:$a:$b", "کف اتاق $a×$b با کاشی ۲×۲؛ تعداد کاشی؟", null, a*b/4, listOf(1,-1,2,4), "${a*b}÷۴.", r) }
        addT("p8_t27", "frame", M) { r -> val ow = r.nextInt(8,16); val oh = r.nextInt(6,12); num("p8_t27", "frame", M, "k:$ow:$oh", "مساحت حاشیه قاب $ow×$oh دور عکس ${(ow-2)}×${(oh-2)}؟", null, ow*oh-(ow-2)*(oh-2), listOf(4,-4,2,8), "تفاضل دو مساحت.", r) }
        addT("p8_t28", "lshape", M) { r -> val w1 = r.nextInt(4,10); val h1 = r.nextInt(3,8); val w2 = r.nextInt(2,6); val h2 = r.nextInt(2,5); num("p8_t28", "lshape", M, "l:$w1:$h1:$w2:$h2", "مساحت دو مستطیل $w1×$h1 و $w2×$h2 کنار هم؟", null, w1*h1+w2*h2, listOf(w2,-w2,4,-4), "جمع دو مساحت.", r) }
        addT("p8_t29", "vcyl", M) { r -> val rad = r.nextInt(2,6); val h = r.nextInt(3,10); num("p8_t29", "vcyl", M, "m:$rad:$h", "با π≈۳ حجم استوانه r=$rad و h=$h؟", null, 3*rad*rad*h, listOf(3*rad*h,-3*h,3*h,6*h), "۳×${rad*rad}×$h.", r) }
        addT("p8_t30", "isosc_p", M) { r -> val leg = r.nextInt(5,16); val b = r.nextInt(3,leg); num("p8_t30", "isosc_p", M, "n:$leg:$b", "محیط مثلث متساوی‌الساقین با ساق $leg و قاعده $b؟", null, 2*leg+b, listOf(leg,-leg,2,-2), "۲×$leg+$b.", r) }
        addT("p8_t31", "max_a", H) { r -> val s = r.nextInt(3,12); num("p8_t31", "max_a", H, "a:$s", "بیشترین مساحت مستطیل با محیط ${4*s}؟", null, s*s, listOf(1,-1,4,-4), "مربع به ضلع $s.", r) }
        addT("p8_t32", "s_box", H) { r -> val a = r.nextInt(2,7); val b = r.nextInt(2,7); val c = r.nextInt(2,7); num("p8_t32", "s_box", H, "b:$a:$b:$c", "مساحت کل مکعب‌مستطیل $a×$b×$c؟", null, 2*(a*b+b*c+a*c), listOf(a*b,-2*c,2*c,4), "۲(a·b+b·c+a·c).", r) }
        addT("p8_t33", "tank_l", H) { r -> val l = r.nextInt(2,6)*10; val w = r.nextInt(2,5)*10; val h = r.nextInt(2,5)*10; num("p8_t33", "tank_l", H, "c:$l:$w:$h", "گنجایش آکواریوم $l×$w×$h سانتی‌متر به لیتر؟", null, l*w*h/1000, listOf(1,-1,2,10), "تقسیم حجم بر ۱۰۰۰.", r) }
        addT("p8_t34", "paint2", H) { r -> val n = r.nextInt(3,8); num("p8_t34", "paint2", H, "d:$n", "مکعب $n×$n×$n رنگ‌شده؛ چند مکعبک ۲ وجه رنگی دارد؟", null, 12*(n-2), listOf(8,-8,12,-12), "۱۲×($n−۲).", r) }
        addT("p8_t35", "paint0", H) { r -> val n = r.nextInt(3,8); val k = n-2; num("p8_t35", "paint0", H, "e:$n", "مکعب $n×$n×$n رنگ‌شده؛ چند مکعبک بی‌رنگ است؟", null, k*k*k, listOf(1,-1,k*k,8), "{pow:$k|3}.", r) }
        addT("p8_t36", "ring", H) { r -> val ri = r.nextInt(2,6); val ro = ri+r.nextInt(1,4); num("p8_t36", "ring", H, "f:$ri:$ro", "با π≈۳ مساحت حلقه بین شعاع $ri و $ro؟", null, 3*(ro*ro-ri*ri), listOf(3*ri,-3,6,3*ro), "۳×(${ro*ro}−${ri*ri}).", r) }
        addT("p8_t37", "path", H) { r -> val l = r.nextInt(8,16); val w = r.nextInt(6,12); num("p8_t37", "path", H, "g:$l:$w", "دور باغچه $l×$w راه ۱ متری می‌کشیم. مساحت راه؟", null, (l+2)*(w+2)-l*w, listOf(4,-4,2,-2), "تفاضل دو مستطیل.", r) }
        addT("p8_t38", "semi_p", H) { r -> val rad = r.nextInt(2,12); num("p8_t38", "semi_p", H, "h:$rad", "با π≈۳ محیط نیم‌دایره به شعاع $rad؟", null, 5*rad, listOf(2*rad,-rad,rad,-2*rad), "۳r+۲r=۵r.", r) }
        addT("p8_t39", "cubes_in", H) { r -> val a = r.nextInt(2,6); val b = r.nextInt(2,6); val c = r.nextInt(2,6); num("p8_t39", "cubes_in", H, "i:$a:$b:$c", "در جعبه ${a*2}×${b*2}×${c*2} چند مکعب ۲×۲×۲ جا می‌شود؟", null, a*b*c, listOf(1,-1,2,4), "$a×$b×$c.", r) }
        addT("p8_t40", "tri_h", H) { r -> val b0 = r.nextInt(4,14); val h = r.nextInt(3,12); val b = if (b0*h%2==0) b0 else b0+1; num("p8_t40", "tri_h", H, "j:$b:$h", "مساحت مثلث ${b*h/2} و قاعده $b؛ ارتفاع؟", null, h, listOf(1,-1,2,3), "۲×مساحت÷قاعده.", r) }
    }

    val p9Templates: List<QuestionTemplate> = tList("primary_rounding_estimation") { addT ->
        val m = "primary_rounding_estimation"
        val E = DifficultyLevel.EASY; val M = DifficultyLevel.MEDIUM; val H = DifficultyLevel.HARD
        fun num(id: String, sk: String, d: DifficultyLevel, fp: String, p: String, ex: String?, ans: Int, off: List<Int>, st: String, r: Random) =
            p79(m, id, sk, d, fp, p, ex, ChoiceBuilder.buildNumericChoices(ans, off, r), st)

        addT("p9_t01", "r10l", E) { r -> val n = r.nextInt(1,9)*10+r.nextInt(1,5); num("p9_t01", "r10l", E, "a:$n", "$n را به نزدیک‌ترین ۱۰ گرد کن.", null, n/10*10, listOf(10,-10,5,20), "یکان کمتر از ۵.", r) }
        addT("p9_t02", "r10h", E) { r -> val n = r.nextInt(1,9)*10+r.nextInt(5,10); num("p9_t02", "r10h", E, "b:$n", "$n را به نزدیک‌ترین ۱۰ گرد کن.", null, (n/10+1)*10, listOf(-10,10,-5,20), "یکان ۵ یا بیشتر.", r) }
        addT("p9_t03", "r100", E) { r -> val n = r.nextInt(110,990); num("p9_t03", "r100", E, "c:$n", "$n را به نزدیک‌ترین ۱۰۰ گرد کن.", null, (n+50)/100*100, listOf(100,-100,50,-50), "دهگان ملاک است.", r) }
        addT("p9_t04", "r1k", E) { r -> val n = r.nextInt(1100,9900); num("p9_t04", "r1k", E, "d:$n", "$n را به نزدیک‌ترین ۱۰۰۰ گرد کن.", null, (n+500)/1000*1000, listOf(1000,-1000,500,-500), "صدگان ملاک است.", r) }
        addT("p9_t05", "dec_dig", E) { r -> val t = r.nextInt(2,9); val o = r.nextInt(0,10); p79(m, "p9_t05", "dec_dig", E, "e:$t:$o", "برای گرد کردن ${t*10+o} به دهگان به چه رقمی نگاه می‌کنیم؟", null, ChoiceBuilder.buildChoices("یکان ($o)", listOf("دهگان ($t)", "صدگان (۰)", "هر دو"), r), "رقم سمت راست مرتبه هدف.") }
        addT("p9_t06", "up_dn", E) { r -> val n = r.nextInt(11,99); val ans = if (n%10>=5) "بالا" else "پایین"; p79(m, "p9_t06", "up_dn", E, "f:$n", "عدد $n به دهگان به بالا گرد می‌شود یا پایین؟", null, ChoiceBuilder.buildChoices(ans, listOf("بالا", "پایین", "تغییر نمی‌کند", "نامشخص").filter { it != ans }, r), "یکان برابر ${n%10}.") }
        addT("p9_t07", "ea10", E) { r -> val a = r.nextInt(12,89); val b = r.nextInt(12,89); num("p9_t07", "ea10", E, "g:$a:$b", "جمع تقریبی $a+$b به ۱۰؟", null, ((a+5)/10+(b+5)/10)*10, listOf(10,-10,20,-20), "جمع دو گردشده.", r) }
        addT("p9_t08", "es10", E) { r -> val a = r.nextInt(51,98); val b = r.nextInt(12,48); num("p9_t08", "es10", E, "h:$a:$b", "تفاضل تقریبی $a−$b به ۱۰؟", null, ((a+5)/10-(b+5)/10)*10, listOf(10,-10,20,-20), "تفاضل دو گردشده.", r) }
        addT("p9_t09", "ea100", E) { r -> val a = r.nextInt(120,890); val b = r.nextInt(120,890); num("p9_t09", "ea100", E, "i:$a:$b", "جمع تقریبی $a+$b به ۱۰۰؟", null, ((a+50)/100+(b+50)/100)*100, listOf(100,-100,200,-200), "جمع به ۱۰۰.", r) }
        addT("p9_t10", "rdi", E) { r -> val w = r.nextInt(1,20); val d = r.nextInt(1,10); num("p9_t10", "rdi", E, "j:$w:$d", "$w٫$d را به عدد صحیح گرد کن.", null, if (d>=5) w+1 else w, listOf(1,-1,2,-2), "دهم برابر $d.", r) }
        addT("p9_t11", "tr10", E) { r -> val n = r.nextInt(12,99); num("p9_t11", "tr10", E, "k:$n", "قطع کردن $n تا دهگان؟", null, n/10*10, listOf(10,-10,5,20), "یکان صفر می‌شود.", r) }
        addT("p9_t12", "tr100", E) { r -> val n = r.nextInt(110,999); num("p9_t12", "tr100", E, "l:$n", "قطع کردن $n تا صدگان؟", null, n/100*100, listOf(100,-100,50,-50), "دهگان و یکان صفر.", r) }
        addT("p9_t13", "half5", E) { r -> val k = r.nextInt(1,12); num("p9_t13", "half5", E, "m:$k", "${k*10+5} به نزدیک‌ترین ۱۰؟", null, (k+1)*10, listOf(-10,10,-5,-15), "۵ به بالا گرد می‌شود.", r) }
        addT("p9_t14", "r103", E) { r -> val n = r.nextInt(110,995); num("p9_t14", "r103", E, "n:$n", "$n به نزدیک‌ترین دهگان؟", null, (n+5)/10*10, listOf(10,-10,100,-20), "نگاه به یکان.", r) }
        addT("p9_t15", "btt", E) { r -> val k = r.nextInt(2,9); val n = k*10+r.nextInt(1,9); p79(m, "p9_t15", "btt", E, "o:$n", "$n بین کدام دو دهگان متوالی است؟", null, ChoiceBuilder.buildChoices("${k*10} و ${(k+1)*10}", listOf("${(k-1)*10} و ${k*10}", "${(k+1)*10} و ${(k+2)*10}", "${k*10} و ${(k+2)*10}"), r), "${k*10}<$n<${(k+1)*10}.") }
        addT("p9_t16", "err", E) { r -> val n = r.nextInt(12,98); val rd = (n+5)/10*10; num("p9_t16", "err", E, "p:$n", "اختلاف $n با گردشده‌اش ($rd)؟", null, abs(rd-n), listOf(1,2,3,-1), "|$rd−$n|=${abs(rd-n)}.", r) }
        addT("p9_t17", "em10", M) { r -> val a = r.nextInt(12,69); val b = r.nextInt(12,49); num("p9_t17", "em10", M, "a:$a:$b", "ضرب تقریبی $a×$b به ۱۰؟", null, ((a+5)/10*10)*((b+5)/10*10), listOf(100,-100,200,-200), "ضرب گردشده‌ها.", r) }
        addT("p9_t18", "es100", M) { r -> val a = r.nextInt(510,990); val b = r.nextInt(110,480); num("p9_t18", "es100", M, "b:$a:$b", "تفاضل تقریبی $a−$b به ۱۰۰؟", null, ((a+50)/100-(b+50)/100)*100, listOf(100,-100,200,-200), "تفاضل به ۱۰۰.", r) }
        addT("p9_t19", "ediv", M) { r -> val d = r.nextInt(3,9); val q = r.nextInt(3,12); val near = d*q+r.nextInt(-2,3); num("p9_t19", "ediv", M, "c:$near:$d", "خارج‌قسمت تقریبی $near÷$d؟", null, q, listOf(1,-1,2,-2), "مضرب نزدیک ${d*q}.", r) }
        addT("p9_t20", "r1004", M) { r -> val n = r.nextInt(1110,9890); num("p9_t20", "r1004", M, "d:$n", "$n به نزدیک‌ترین صدگان؟", null, (n+50)/100*100, listOf(100,-100,1000,-200), "دهگان ملاک است.", r) }
        addT("p9_t21", "r10k", M) { r -> val n = r.nextInt(12000,89000); num("p9_t21", "r10k", M, "e:$n", "$n به نزدیک‌ترین ده‌هزار؟", null, (n+5000)/10000*10000, listOf(10000,-10000,5000,-5000), "هزارگان ملاک است.", r) }
        addT("p9_t22", "rdt", M) { r -> val w = r.nextInt(1,20); val t = r.nextInt(1,9); val h = r.nextInt(1,10); val rt = if (h>=5) t+1 else t; val rw = if (rt==10) w+1 else w; val ft = if (rt==10) 0 else rt; val ans = "$rw٫$ft"; p79(m, "p9_t22", "rdt", M, "f:$w:$t:$h", "$w٫$t$h تا یک رقم اعشار؟", null, ChoiceBuilder.buildChoices(ans, listOf("$w٫${(ft+1)%10}", "$w٫${(ft+9)%10}", "${rw+1}٫$ft").filter { it != ans }, r), "صدم=$h.") }
        addT("p9_t23", "mbr", M) { r -> val k = r.nextInt(2,10); num("p9_t23", "mbr", M, "g:$k", "بزرگ‌ترین عددی که به ۱۰ برابر ${k*10} می‌شود؟", null, k*10+4, listOf(1,-1,5,-5), "۴ واحد بیشتر.", r) }
        addT("p9_t24", "mibr", M) { r -> val k = r.nextInt(2,10); num("p9_t24", "mibr", M, "h:$k", "کوچک‌ترین عددی که به ۱۰ برابر ${k*10} می‌شود؟", null, k*10-5, listOf(1,-1,4,-5), "۵ واحد کمتر.", r) }
        addT("p9_t25", "mb100", M) { r -> val k = r.nextInt(2,10); num("p9_t25", "mb100", M, "i:$k", "بزرگ‌ترین عددی که به ۱۰۰ برابر ${k*100} می‌شود؟", null, k*100+49, listOf(1,-1,50,-50), "۴۹ واحد بیشتر.", r) }
        addT("p9_t26", "mi100", M) { r -> val k = r.nextInt(2,10); num("p9_t26", "mi100", M, "j:$k", "کوچک‌ترین عددی که به ۱۰۰ برابر ${k*100} می‌شود؟", null, k*100-50, listOf(1,-1,49,-10), "۵۰ واحد کمتر.", r) }
        addT("p9_t27", "ea3", M) { r -> val a = r.nextInt(12,58); val b = r.nextInt(12,58); val c = r.nextInt(12,58); num("p9_t27", "ea3", M, "k:$a:$b:$c", "جمع تقریبی $a+$b+$c به ۱۰؟", null, ((a+5)/10+(b+5)/10+(c+5)/10)*10, listOf(10,-10,20,-20), "جمع سه گردشده.", r) }
        addT("p9_t28", "oue", M) { r -> val a = r.nextInt(2,8)*10+r.nextInt(6,10); val b = r.nextInt(2,8)*10+r.nextInt(6,10); p79(m, "p9_t28", "oue", M, "l:$a:$b", "$a و $b هر دو به بالا گرد شدند. نتیجه؟", null, ChoiceBuilder.buildChoices("بیش‌برآورد", listOf("کم‌برآورد", "دقیقاً برابر", "صفر"), r), "نتیجه بزرگ‌تر از واقعی است.") }
        addT("p9_t29", "ept", M) { r -> val a = r.nextInt(3,15)*1000+r.nextInt(100,900); val b = r.nextInt(3,15)*1000+r.nextInt(100,900); num("p9_t29", "ept", M, "m:$a:$b", "قیمت تقریبی $a و $b به هزار؟", null, ((a+500)/1000+(b+500)/1000)*1000, listOf(1000,-1000,2000,-2000), "جمع دو هزارگرد.", r) }
        addT("p9_t30", "irc", M) { r -> val a = r.nextInt(3,9)*10+1; val b = r.nextInt(3,9)*10+2; val e = ((a/10)*(b/10))*100; num("p9_t30", "irc", M, "n:$a:$b", "کدام برآورد برای $a×$b منطقی‌تر است؟", null, e, listOf(-e/2, e, 1000), "${(a/10)*10}×${(b/10)*10}.", r) }
        addT("p9_t31", "rtd", H) { r -> val n = r.nextInt(2,9)*100+r.nextInt(51,99); num("p9_t31", "rtd", H, "a:$n", "اختلاف گرد کردن و قطع کردن $n تا صدگان؟", null, 100, listOf(50,-50,10,-10), "اختلاف برابر ۱۰۰.", r) }
        addT("p9_t32", "cnr", H) { r -> val k = r.nextInt(2,10); num("p9_t32", "cnr", H, "b:$k", "چند عدد صحیح به دهگان برابر ${k*10} می‌شوند؟", null, 10, listOf(1,-1,2,-2), "از ${k*10-5} تا ${k*10+4}.", r) }
        addT("p9_t33", "me", H) { r -> val p = r.nextInt(1,4); val pl = when(p){1->"۱۰" to 5; 2->"۱۰۰" to 50; else->"۱۰۰۰" to 500}; num("p9_t33", "me", H, "c:$p", "بیشترین خطای گرد کردن تا ${pl.first}؟", null, pl.second, listOf(pl.second,-pl.second/2,1,2), "نصف مرتبه.", r) }
        addT("p9_t34", "sbr", H) { r -> val a = r.nextInt(12,39)*100+r.nextInt(10,99); val b = r.nextInt(12,39)*100+r.nextInt(10,99); val up = ((a+999)/1000+(b+999)/1000)*1000; num("p9_t34", "sbr", H, "d:$a:$b", "با گرد کردن رو به بالا تا هزار، پول لازم برای $a و $b؟", null, up, listOf(1000,-1000,2000,-2000), "جمع برآوردهای بالا.", r) }
        addT("p9_t35", "em100", H) { r -> val a = r.nextInt(120,480); val b = r.nextInt(12,48); val ans = ((a+50)/100*100)*((b+5)/10*10); num("p9_t35", "em100", H, "e:$a:$b", "$a به ۱۰۰ و $b به ۱۰ گرد و ضرب شود؟", null, ans, listOf(1000,-1000,500,-500), "حاصل ضرب گردشده‌ها.", r) }
        addT("p9_t36", "dbl", H) { r -> val n = r.nextInt(1,9)*1000+460+r.nextInt(1,35); val r100 = (n+50)/100*100; val r1000 = (r100+500)/1000*1000; num("p9_t36", "dbl", H, "f:$n", "$n اول به ۱۰۰، بعد به ۱۰۰۰ گرد شود؟", null, r1000, listOf(-1000,-500,500,1000), "اول $r100 سپس $r1000.", r) }
        addT("p9_t37", "mem", H) { r -> val n = r.nextInt(1,9)*100+r.nextInt(60,99); p79(m, "p9_t37", "mem", H, "g:$n", "برای $n تا صدگان کدام تقریب دقیق‌تر است؟", null, ChoiceBuilder.buildChoices("گرد کردن", listOf("قطع کردن", "یکسانند", "نامشخص"), r), "دهگان بزرگ‌تر از ۵ است.") }
        addT("p9_t38", "eed", H) { r -> val a = r.nextInt(21,89); val b = r.nextInt(21,89); val d = abs(((a+5)/10+(b+5)/10)*10-(a+b)); num("p9_t38", "eed", H, "h:$a:$b", "اختلاف جمع دقیق $a+$b و برآورد به دهگان؟", null, d, listOf(1,2,3,-1), "اختلاف برابر $d.", r) }
        addT("p9_t39", "rhu", H) { r -> val n = r.nextInt(1,9)*100+50; num("p9_t39", "rhu", H, "i:$n", "$n به نزدیک‌ترین ۱۰۰؟", null, (n/100+1)*100, listOf(-100,100,-50,-150), "دقیقاً وسط به بالا می‌رود.", r) }
        addT("p9_t40", "ear", H) { r -> val a = r.nextInt(12,39); val b = r.nextInt(12,29); val ans = ((a+5)/10*10)*((b+5)/10*10); num("p9_t40", "ear", H, "j:$a:$b", "مساحت تقریبی $a×$b با گرد کردن به دهگان؟", null, ans, listOf(100,-100,200,-200), "ضرب گردشده‌ها.", r) }
    }
}
