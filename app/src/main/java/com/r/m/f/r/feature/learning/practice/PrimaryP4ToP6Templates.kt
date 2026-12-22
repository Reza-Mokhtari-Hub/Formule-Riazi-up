package com.r.m.f.r.feature.learning.practice

import com.r.m.f.r.core.practice.ChoiceBuilder
import com.r.m.f.r.core.practice.DifficultyLevel
import com.r.m.f.r.core.practice.GeneratedQuestion
import com.r.m.f.r.core.practice.QuestionTemplate
import com.r.m.f.r.feature.learning.VisualSpec
import kotlin.random.Random

private fun p6q(
    mod: String, tId: String, skill: String, diff: DifficultyLevel, fp: String,
    prompt: String, expr: String?, choices: Pair<List<String>, Int>,
    steps: List<String>, exp: String, visual: VisualSpec? = null
) = GeneratedQuestion(
    id = "${tId}_${fp.hashCode()}",
    templateId = tId, moduleKey = mod, skillTag = skill, difficulty = diff,
    semanticFingerprint = fp, prompt = prompt, mathExpression = expr,
    options = choices.first, correctOptionIndex = choices.second,
    steps = steps, explanation = exp, visual = visual
)

object PrimaryP4ToP6Templates {

    // ==================== P4: Clock, Time & Calendar (40) ====================
    val p4Templates: List<QuestionTemplate> = buildList {
        val m = "primary_clock_time_calendar"
        fun addT(id: String, skill: String, d: DifficultyLevel, g: (Random) -> GeneratedQuestion) =
            add(QuestionTemplate(id, m, skill, d, g))
        val days = listOf("شنبه", "یکشنبه", "دوشنبه", "سه‌شنبه", "چهارشنبه", "پنج‌شنبه", "جمعه")
        val months31 = listOf("فروردین", "اردیبهشت", "خرداد", "تیر", "مرداد", "شهریور")
        val months30 = listOf("مهر", "آبان", "آذر", "دی", "بهمن")
        val allMonths = months31 + months30 + "اسفند"

        // EASY (16)
        addT("p4_t01", "read_exact_hour", DifficultyLevel.EASY) { r ->
            val h = r.nextInt(1, 13)
            p6q(m, "p4_t01", "read_exact_hour", DifficultyLevel.EASY, "h:$h",
                "عقربهٔ کوچک روی $h و بزرگ روی ۱۲ است. ساعت چند است؟", null,
                ChoiceBuilder.buildChoices("$h:00", listOf("12:${h.toString().padStart(2,'0')}", "${if(h==12)1 else h+1}:00", "${if(h==1)12 else h-1}:00", "$h:30"), r),
                listOf("بزرگ روی ۱۲ یعنی دقیقه صفر."), "ساعت دقیق $h:00 است.", VisualSpec.AnalogClockSpec(h, 0))
        }
        addT("p4_t02", "read_half_hour", DifficultyLevel.EASY) { r ->
            val h = r.nextInt(1, 13)
            p6q(m, "p4_t02", "read_half_hour", DifficultyLevel.EASY, "hh:$h",
                "عقربهٔ کوچک بین $h و ${if(h==12)1 else h+1} و بزرگ روی ۶ است. ساعت چیست؟", null,
                ChoiceBuilder.buildChoices("$h:30", listOf("$h:06", "$h:15", "$h:45", "${if(h==12)1 else h+1}:30"), r),
                listOf("عدد ۶ روی ساعت برابر ۳۰ دقیقه است."), "ساعت $h:30 است.", VisualSpec.AnalogClockSpec(h, 30))
        }
        addT("p4_t03", "minute_tick_mult5", DifficultyLevel.EASY) { r ->
            val num = r.nextInt(1, 12)
            val ans = num * 5
            p6q(m, "p4_t03", "minute_tick_mult5", DifficultyLevel.EASY, "mt:$num",
                "اگر عقربهٔ بزرگ روی عدد $num باشد چند دقیقه گذشته است؟", "$num × 5",
                ChoiceBuilder.buildNumericChoices(ans, listOf(5, -5, 10, -num), r),
                listOf("هر عدد برابر ۵ دقیقه: $num × 5 = $ans."), "$ans دقیقه.")
        }
        addT("p4_t04", "quarter_past", DifficultyLevel.EASY) { r ->
            val h = r.nextInt(1, 13)
            p6q(m, "p4_t04", "quarter_past", DifficultyLevel.EASY, "qp:$h",
                "ساعت $h و ربع به صورت عددی کدام است؟", null,
                ChoiceBuilder.buildChoices("$h:15", listOf("$h:45", "$h:30", "$h:03", "$h:05"), r),
                listOf("یک ربع برابر ۱۵ دقیقه است."), "$h:15.")
        }
        addT("p4_t05", "quarter_to", DifficultyLevel.EASY) { r ->
            val next = r.nextInt(2, 13)
            val prev = next - 1
            p6q(m, "p4_t05", "quarter_to", DifficultyLevel.EASY, "qt:$next",
                "یک ربع مانده به ساعت $next چه ساعتی است؟", null,
                ChoiceBuilder.buildChoices("$prev:45", listOf("$next:45", "$prev:15", "$next:15", "$prev:30"), r),
                listOf("۱۵ دقیقه مانده به $next یعنی $prev:45."), "$prev:45.", VisualSpec.AnalogClockSpec(prev, 45))
        }
        addT("p4_t06", "hours_to_minutes", DifficultyLevel.EASY) { r ->
            val h = r.nextInt(1, 9)
            val ans = h * 60
            p6q(m, "p4_t06", "hours_to_minutes", DifficultyLevel.EASY, "h2m:$h",
                "$h ساعت چند دقیقه است؟", "$h × 60",
                ChoiceBuilder.buildNumericChoices(ans, listOf(60, -60, 40, -20), r),
                listOf("هر ساعت ۶۰ دقیقه است."), "$ans دقیقه.")
        }
        addT("p4_t07", "minutes_to_seconds", DifficultyLevel.EASY) { r ->
            val mn = r.nextInt(1, 9)
            val ans = mn * 60
            p6q(m, "p4_t07", "minutes_to_seconds", DifficultyLevel.EASY, "m2s:$mn",
                "$mn دقیقه چند ثانیه است؟", "$mn × 60",
                ChoiceBuilder.buildNumericChoices(ans, listOf(60, -60, 40, 10), r),
                listOf("هر دقیقه ۶۰ ثانیه است."), "$ans ثانیه.")
        }
        addT("p4_t08", "week_days_count", DifficultyLevel.EASY) { r ->
            val w = r.nextInt(2, 10)
            p6q(m, "p4_t08", "week_days_count", DifficultyLevel.EASY, "wd:$w",
                "$w هفته چند روز دارد؟", "$w × 7",
                ChoiceBuilder.buildNumericChoices(w * 7, listOf(7, -7, 1, -1), r),
                listOf("هر هفته ۷ روز دارد."), "${w * 7} روز.")
        }
        addT("p4_t09", "day_after_k", DifficultyLevel.EASY) { r ->
            val start = r.nextInt(0, 7)
            val k = r.nextInt(1, 6)
            val ans = days[(start + k) % 7]
            val opts = days.filter { it != ans }.shuffled(r).take(3)
            p6q(m, "p4_t09", "day_after_k", DifficultyLevel.EASY, "da:$start:$k",
                "اگر امروز ${days[start]} باشد، $k روز دیگر چه روزی است؟", null,
                ChoiceBuilder.buildChoices(ans, opts, r),
                listOf("شمارش $k روز به جلو."), ans)
        }
        addT("p4_t10", "pm_to_24", DifficultyLevel.EASY) { r ->
            val h = r.nextInt(1, 12)
            val ans = h + 12
            p6q(m, "p4_t10", "pm_to_24", DifficultyLevel.EASY, "pm24:$h",
                "ساعت $h بعدازظهر در نمایش ۲۴ساعته چیست؟", "$h + 12",
                ChoiceBuilder.buildChoices("$ans:00", listOf("${ans-1}:00", "${ans+1}:00", "${h+10}:00", "$h:00"), r),
                listOf("بعدازظهر ۱۲ ساعت اضافه می‌شود."), "$ans:00.")
        }
        addT("p4_t11", "24_to_pm", DifficultyLevel.EASY) { r ->
            val h = r.nextInt(13, 24)
            val ans = h - 12
            p6q(m, "p4_t11", "24_to_pm", DifficultyLevel.EASY, "24pm:$h",
                "ساعت $h:00 برابر چه ساعتی در بعدازظهر/شب است؟", "$h − 12",
                ChoiceBuilder.buildChoices("$ans:00", listOf("${ans+1}:00", "${(ans-1).coerceAtLeast(1)}:00", "${h-10}:00", "$h:00"), r),
                listOf("۱۲ ساعت کم می‌کنیم."), "$ans:00.")
        }
        addT("p4_t12", "month_days", DifficultyLevel.EASY) { r ->
            val mo = allMonths[r.nextInt(allMonths.size)]
            val d = when (mo) { in months31 -> "۳۱"; in months30 -> "۳۰"; else -> "۲۹" }
            p6q(m, "p4_t12", "month_days", DifficultyLevel.EASY, "md:$mo",
                "در سال عادی، ماه $mo چند روز دارد؟", null,
                ChoiceBuilder.buildChoices(d, listOf("۳۱", "۳۰", "۲۹", "۲۸").filter { it != d }, r),
                listOf("۶ ماه اول ۳۱، ۵ ماه بعدی ۳۰ و اسفند ۲۹ روز."), "$d روز.")
        }
        addT("p4_t13", "add_exact_hours", DifficultyLevel.EASY) { r ->
            val start = r.nextInt(1, 10)
            val add = r.nextInt(1, 6)
            val end = ((start + add - 1) % 12) + 1
            p6q(m, "p4_t13", "add_exact_hours", DifficultyLevel.EASY, "aeh:$start:$add",
                "الان ساعت $start است؛ $add ساعت دیگر چه ساعتی است؟", null,
                ChoiceBuilder.buildChoices("$end:00", listOf("${if(end==12)1 else end+1}:00", "${if(end==1)12 else end-1}:00", "${if(end>=11)end-10 else end+2}:00"), r),
                listOf("$start + $add روی صفحه ۱۲ساعته = $end."), "$end:00.")
        }
        addT("p4_t14", "read_clock_5min", DifficultyLevel.EASY) { r ->
            val h = r.nextInt(1, 13)
            val mn = r.nextInt(1, 12) * 5
            val mStr = mn.toString().padStart(2, '0')
            p6q(m, "p4_t14", "read_clock_5min", DifficultyLevel.EASY, "rc5:$h:$mn",
                "روی ساعت مقابل عقربهٔ کوچک نزدیک $h و بزرگ روی ${mn/5} است. ساعت چیست؟", null,
                ChoiceBuilder.buildChoices("$h:$mStr", listOf("$h:${((mn+5)%60).toString().padStart(2,'0')}", "$h:${((mn+55)%60).toString().padStart(2,'0')}", "${if(h==12)1 else h+1}:$mStr"), r),
                listOf("${mn/5} × 5 = $mn دقیقه."), "$h:$mStr.", VisualSpec.AnalogClockSpec(h, mn))
        }
        addT("p4_t15", "half_hour_to_min", DifficultyLevel.EASY) { r ->
            val h = r.nextInt(1, 8)
            val ans = h * 60 + 30
            p6q(m, "p4_t15", "half_hour_to_min", DifficultyLevel.EASY, "hhm:$h",
                "$h ساعت و نیم چند دقیقه است؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(30, -30, 10, -20), r),
                listOf("$h × 60 + 30 = $ans."), "$ans دقیقه.")
        }
        addT("p4_t16", "days_in_days_per_24", DifficultyLevel.EASY) { r ->
            val d = r.nextInt(2, 7)
            val ans = d * 24
            p6q(m, "p4_t16", "days_in_days_per_24", DifficultyLevel.EASY, "d24:$d",
                "$d شبانه‌روز چند ساعت است؟", "$d × 24",
                ChoiceBuilder.buildNumericChoices(ans, listOf(12, -12, 24, 6), r),
                listOf("هر شبانه‌روز ۲۴ ساعت است."), "$ans ساعت.")
        }

        // MEDIUM (14)
        addT("p4_t17", "hm_to_minutes", DifficultyLevel.MEDIUM) { r ->
            val h = r.nextInt(1, 7)
            val mn = r.nextInt(5, 56)
            val ans = h * 60 + mn
            p6q(m, "p4_t17", "hm_to_minutes", DifficultyLevel.MEDIUM, "hmm:$h:$mn",
                "$h ساعت و $mn دقیقه چند دقیقه است؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(40, -10, 15, 60), r),
                listOf("${h*60} + $mn = $ans."), "$ans دقیقه.")
        }
        addT("p4_t18", "minutes_to_hm", DifficultyLevel.MEDIUM) { r ->
            val h = r.nextInt(1, 6)
            val mn = r.nextInt(5, 55)
            val total = h * 60 + mn
            p6q(m, "p4_t18", "minutes_to_hm", DifficultyLevel.MEDIUM, "m2hm:$total",
                "$total دقیقه برابر چند ساعت و چند دقیقه است؟", "$total ÷ 60",
                ChoiceBuilder.buildChoices("$h ساعت و $mn دقیقه", listOf("${h+1} ساعت و ${(mn+5)%60} دقیقه", "$h ساعت و ${(mn+10)%60} دقیقه", "${(h-1).coerceAtLeast(1)} ساعت و $mn دقیقه"), r),
                listOf("$total = $h × 60 + $mn."), "$h ساعت و $mn دقیقه.")
        }
        addT("p4_t19", "elapsed_same_hour", DifficultyLevel.MEDIUM) { r ->
            val h = r.nextInt(7, 19)
            val m1 = r.nextInt(5, 30)
            val dur = r.nextInt(10, 30)
            val m2 = m1 + dur
            p6q(m, "p4_t19", "elapsed_same_hour", DifficultyLevel.MEDIUM, "esh:$h:$m1:$dur",
                "از ساعت $h:${m1.toString().padStart(2,'0')} تا $h:${m2.toString().padStart(2,'0')} چند دقیقه گذشته؟", null,
                ChoiceBuilder.buildNumericChoices(dur, listOf(5, -5, 10, 2), r),
                listOf("$m2 − $m1 = $dur."), "$dur دقیقه.")
        }
        addT("p4_t20", "elapsed_cross_hour", DifficultyLevel.MEDIUM) { r ->
            val h = r.nextInt(7, 18)
            val m1 = r.nextInt(25, 56)
            val dur = r.nextInt(20, 65)
            val tot2 = h * 60 + m1 + dur
            val h2 = tot2 / 60
            val m2 = tot2 % 60
            p6q(m, "p4_t20", "elapsed_cross_hour", DifficultyLevel.MEDIUM, "ech:$h:$m1:$dur",
                "کلاس از $h:${m1.toString().padStart(2,'0')} تا $h2:${m2.toString().padStart(2,'0')} است. مدت کلاس چند دقیقه است؟", null,
                ChoiceBuilder.buildNumericChoices(dur, listOf(10, -10, 15, 40), r),
                listOf("تفاضل کل دقیقه‌ها برابر $dur است."), "$dur دقیقه.")
        }
        addT("p4_t21", "add_minutes_cross", DifficultyLevel.MEDIUM) { r ->
            val h = r.nextInt(8, 18)
            val m1 = r.nextInt(20, 55)
            val add = r.nextInt(20, 75)
            val tot = h * 60 + m1 + add
            val eh = tot / 60
            val em = tot % 60
            val ans = "$eh:${em.toString().padStart(2,'0')}"
            p6q(m, "p4_t21", "add_minutes_cross", DifficultyLevel.MEDIUM, "amc:$h:$m1:$add",
                "شروع برنامه $h:${m1.toString().padStart(2,'0')} و مدتش $add دقیقه است. پایان؟", null,
                ChoiceBuilder.buildChoices(ans, listOf("$eh:${((em+10)%60).toString().padStart(2,'0')}", "${eh+1}:${em.toString().padStart(2,'0')}", "$eh:${((em+50)%60).toString().padStart(2,'0')}"), r),
                listOf("تبدیل و جمع با پایه ۶۰."), ans)
        }
        addT("p4_t22", "days_to_weeks_rem", DifficultyLevel.MEDIUM) { r ->
            val w = r.nextInt(2, 9)
            val rem = r.nextInt(1, 7)
            val tot = w * 7 + rem
            p6q(m, "p4_t22", "days_to_weeks_rem", DifficultyLevel.MEDIUM, "d2w:$tot",
                "$tot روز چند هفته و چند روز است؟", "$tot ÷ 7",
                ChoiceBuilder.buildChoices("$w هفته و $rem روز", listOf("${w+1} هفته و $rem روز", "$w هفته و ${(rem%6)+1} روز", "${w-1} هفته و $rem روز"), r),
                listOf("$tot = $w × 7 + $rem."), "$w هفته و $rem روز.")
        }
        addT("p4_t23", "calendar_next_week", DifficultyLevel.MEDIUM) { r ->
            val d = r.nextInt(1, 16)
            val w = r.nextInt(1, 3)
            val ans = d + 7 * w
            p6q(m, "p4_t23", "calendar_next_week", DifficultyLevel.MEDIUM, "cnw:$d:$w",
                "اگر امروز ${d}م ماه باشد، $w هفته دیگر چندم ماه است؟", "$d + ${7*w}",
                ChoiceBuilder.buildNumericChoices(ans, listOf(7, -7, 1, -1), r),
                listOf("هر هفته ۷ روز دارد."), "${ans}م ماه.")
        }
        addT("p4_t24", "day_after_large_n", DifficultyLevel.MEDIUM) { r ->
            val start = r.nextInt(0, 7)
            val n = r.nextInt(10, 45)
            val ans = days[(start + n) % 7]
            p6q(m, "p4_t24", "day_after_large_n", DifficultyLevel.MEDIUM, "dal:$start:$n",
                "امروز ${days[start]} است؛ $n روز دیگر چه روزی است؟", null,
                ChoiceBuilder.buildChoices(ans, days.filter { it != ans }.shuffled(r).take(3), r),
                listOf("باقیمانده $n ÷ 7 برابر ${n%7} است."), ans)
        }
        addT("p4_t25", "quarter_sum", DifficultyLevel.MEDIUM) { r ->
            val q = r.nextInt(2, 11)
            val ans = q * 15
            p6q(m, "p4_t25", "quarter_sum", DifficultyLevel.MEDIUM, "qs:$q",
                "$q ربع ساعت چند دقیقه است؟", "$q × 15",
                ChoiceBuilder.buildNumericChoices(ans, listOf(15, -15, 30, 5), r),
                listOf("هر ربع ساعت ۱۵ دقیقه است."), "$ans دقیقه.")
        }
        addT("p4_t26", "two_months_sum", DifficultyLevel.MEDIUM) { r ->
            val i1 = r.nextInt(0, 6)
            val i2 = r.nextInt(6, 11)
            val ans = 61
            val m1 = months31[i1]
            val m2 = months30[i2 - 6]
            p6q(m, "p4_t26", "two_months_sum", DifficultyLevel.MEDIUM, "2m:$m1:$m2",
                "ماه $m1 و ماه $m2 روی هم چند روز دارند؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(-1, 1, -2, 2), r),
                listOf("۳۱ + ۳۰ = ۶۱ روز."), "۶۱ روز.")
        }
        addT("p4_t27", "min_to_sec_compound", DifficultyLevel.MEDIUM) { r ->
            val mn = r.nextInt(1, 6)
            val sec = r.nextInt(5, 55)
            val ans = mn * 60 + sec
            p6q(m, "p4_t27", "min_to_sec_compound", DifficultyLevel.MEDIUM, "msc:$mn:$sec",
                "$mn دقیقه و $sec ثانیه چند ثانیه است؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(40, -10, 15, 60), r),
                listOf("${mn*60} + $sec = $ans."), "$ans ثانیه.")
        }
        addT("p4_t28", "time_sub_hours_min", DifficultyLevel.MEDIUM) { r ->
            val h1 = r.nextInt(10, 20)
            val m1 = r.nextInt(10, 30)
            val dh = r.nextInt(1, 4)
            val dm = r.nextInt(25, 55)
            val diff = (h1 * 60 + m1) - (dh * 60 + dm)
            val eh = diff / 60
            val em = diff % 60
            val ans = "$eh:${em.toString().padStart(2,'0')}"
            p6q(m, "p4_t28", "time_sub_hours_min", DifficultyLevel.MEDIUM, "tshm:$h1:$m1:$dh:$dm",
                "سفر $dh ساعت و $dm دقیقه طول کشید و در $h1:${m1.toString().padStart(2,'0')} رسیدیم. زمان حرکت؟", null,
                ChoiceBuilder.buildChoices(ans, listOf("${eh+1}:${em.toString().padStart(2,'0')}", "$eh:${((em+10)%60).toString().padStart(2,'0')}", "$eh:${((em+40)%60).toString().padStart(2,'0')}"), r),
                listOf("تفریق زمان پایان منهای مدت سفر."), ans)
        }
        addT("p4_t29", "hours_since_midnight", DifficultyLevel.MEDIUM) { r ->
            val h = r.nextInt(1, 12)
            val add = r.nextInt(13, 22)
            val ans = (h + add) % 24
            p6q(m, "p4_t29", "hours_since_midnight", DifficultyLevel.MEDIUM, "hsm:$h:$add",
                "در ساعت ۲۴ساعته، $add ساعت پس از $h:00 چه ساعتی است؟", null,
                ChoiceBuilder.buildChoices("$ans:00", listOf("${(ans+1)%24}:00", "${(ans+23)%24}:00", "${(ans+2)%24}:00"), r),
                listOf("باقیمانده (${h+add}) ÷ ۲۴ = $ans."), "$ans:00.")
        }
        addT("p4_t30", "season_days", DifficultyLevel.MEDIUM) { r ->
            val seasons = listOf("بهار" to 93, "تابستان" to 93, "پاییز" to 90, "زمستان" to 89)
            val (s, d) = seasons[r.nextInt(seasons.size)]
            p6q(m, "p4_t30", "season_days", DifficultyLevel.MEDIUM, "sd:$s",
                "فصل $s در سال عادی چند روز دارد؟", null,
                ChoiceBuilder.buildNumericChoices(d, listOf(1, -1, 2, -2), r),
                listOf("بهار و تابستان ۹۳، پاییز ۹۰، زمستان عادی ۸۹."), "$d روز.")
        }

        // HARD (10)
        addT("p4_t31", "date_cross_month", DifficultyLevel.HARD) { r ->
            val d1 = r.nextInt(20, 30)
            val add = r.nextInt(8, 22)
            val rem = d1 + add - 31
            val m1 = r.nextInt(0, 5)
            val ans = "$rem ${months31[m1 + 1]}"
            p6q(m, "p4_t31", "date_cross_month", DifficultyLevel.HARD, "dcm:$m1:$d1:$add",
                "$add روز بعد از $d1 ${months31[m1]} چه تاریخی است؟", null,
                ChoiceBuilder.buildChoices(ans, listOf("${rem+1} ${months31[m1+1]}", "${(rem-1).coerceAtLeast(1)} ${months31[m1+1]}", "${rem+2} ${months31[m1+1]}"), r),
                listOf("${months31[m1]} ۳۱ روز دارد پس $d1 + $add − ۳۱ = $rem."), ans)
        }
        addT("p4_t32", "elapsed_with_break", DifficultyLevel.HARD) { r ->
            val h1 = r.nextInt(8, 14)
            val totalMin = r.nextInt(90, 180)
            val brk = r.nextInt(15, 35)
            val net = totalMin - brk
            val endTot = h1 * 60 + totalMin
            p6q(m, "p4_t32", "elapsed_with_break", DifficultyLevel.HARD, "ewb:$h1:$totalMin:$brk",
                "آزمون از $h1:00 تا ${endTot/60}:${(endTot%60).toString().padStart(2,'0')} با $brk دقیقه استراحت است. زمان خالص؟", null,
                ChoiceBuilder.buildNumericChoices(net, listOf(brk, -10, 10, -15), r),
                listOf("$totalMin − $brk = $net دقیقه."), "$net دقیقه.")
        }
        addT("p4_t33", "clock_angle_hour", DifficultyLevel.HARD) { r ->
            val h = r.nextInt(1, 7)
            val ans = h * 30
            p6q(m, "p4_t33", "clock_angle_hour", DifficultyLevel.HARD, "cah:$h",
                "در ساعت $h:00 زاویه کوچک بین دو عقربه چند درجه است؟", "$h × 30",
                ChoiceBuilder.buildNumericChoices(ans, listOf(30, -30, 15, -15), r),
                listOf("هر ساعت ۳۶۰÷۱۲ = ۳۰ درجه است."), "$ans درجه.", VisualSpec.AnalogClockSpec(h, 0))
        }
        addT("p4_t34", "leap_year_total", DifficultyLevel.HARD) { r ->
            val isLeap = r.nextBoolean()
            val d = if (isLeap) 366 else 365
            val txt = if (isLeap) "کبیسه" else "عادی"
            p6q(m, "p4_t34", "leap_year_total", DifficultyLevel.HARD, "ly:$isLeap",
                "یک سال شمسی $txt چند روز دارد؟", null,
                ChoiceBuilder.buildNumericChoices(d, listOf(1, -1, 5, -5), r),
                listOf("سال عادی ۳۶۵ و کبیسه ۳۶۶ روز."), "$d روز.")
        }
        addT("p4_t35", "sec_to_min_sec", DifficultyLevel.HARD) { r ->
            val mn = r.nextInt(2, 9)
            val sc = r.nextInt(5, 55)
            val tot = mn * 60 + sc
            p6q(m, "p4_t35", "sec_to_min_sec", DifficultyLevel.HARD, "sms:$tot",
                "$tot ثانیه چند دقیقه و چند ثانیه است؟", "$tot ÷ 60",
                ChoiceBuilder.buildChoices("$mn دقیقه و $sc ثانیه", listOf("${mn+1} دقیقه و $sc ثانیه", "$mn دقیقه و ${(sc+10)%60} ثانیه", "${mn-1} دقیقه و $sc ثانیه"), r),
                listOf("$tot = $mn × 60 + $sc."), "$mn دقیقه و $sc ثانیه.")
        }
        addT("p4_t36", "two_events_gap", DifficultyLevel.HARD) { r ->
            val h1 = r.nextInt(8, 12)
            val m1 = r.nextInt(10, 50)
            val h2 = h1 + r.nextInt(2, 5)
            val m2 = r.nextInt(10, 50)
            val diff = (h2 * 60 + m2) - (h1 * 60 + m1)
            val ans = "${diff/60} ساعت و ${diff%60} دقیقه"
            p6q(m, "p4_t36", "two_events_gap", DifficultyLevel.HARD, "teg:$h1:$m1:$h2:$m2",
                "فاصله بین $h1:${m1.toString().padStart(2,'0')} تا $h2:${m2.toString().padStart(2,'0')} چقدر است؟", null,
                ChoiceBuilder.buildChoices(ans, listOf("${diff/60 + 1} ساعت و ${diff%60} دقیقه", "${diff/60} ساعت و ${(diff%60 + 10)%60} دقیقه", "${(diff/60 - 1).coerceAtLeast(1)} ساعت و ${diff%60} دقیقه"), r),
                listOf("تفاضل کل دقیقه‌ها = $diff."), ans)
        }
        addT("p4_t37", "multi_round_duration", DifficultyLevel.HARD) { r ->
            val rounds = r.nextInt(3, 7)
            val dur = r.nextInt(12, 26)
            val tot = rounds * dur
            p6q(m, "p4_t37", "multi_round_duration", DifficultyLevel.HARD, "mrd:$rounds:$dur",
                "یک بازی $rounds دست $dur دقیقه‌ای دارد. کل زمان چند دقیقه است؟", "$rounds × $dur",
                ChoiceBuilder.buildNumericChoices(tot, listOf(dur, -dur, 10, -5), r),
                listOf("$rounds × $dur = $tot دقیقه."), "$tot دقیقه.")
        }
        addT("p4_t38", "half_day_mins", DifficultyLevel.HARD) { r ->
            val h = r.nextInt(1, 5)
            val ans = h * 3600
            p6q(m, "p4_t38", "half_day_mins", DifficultyLevel.HARD, "h2sec:$h",
                "$h ساعت چند ثانیه است؟", "$h × 3600",
                ChoiceBuilder.buildNumericChoices(ans, listOf(600, -600, 360, -300), r),
                listOf("هر ساعت ۶۰×۶۰ = ۳۶۰۰ ثانیه."), "$ans ثانیه.")
        }
        addT("p4_t39", "date_cross_30_month", DifficultyLevel.HARD) { r ->
            val d1 = r.nextInt(18, 29)
            val add = r.nextInt(10, 20)
            val rem = d1 + add - 30
            val idx = r.nextInt(0, 4)
            val ans = "$rem ${months30[idx + 1]}"
            p6q(m, "p4_t39", "date_cross_30_month", DifficultyLevel.HARD, "dc30:$idx:$d1:$add",
                "$add روز بعد از $d1 ${months30[idx]} چه تاریخی است؟", null,
                ChoiceBuilder.buildChoices(ans, listOf("${rem+1} ${months30[idx+1]}", "${(rem-1).coerceAtLeast(1)} ${months30[idx+1]}", "${rem+2} ${months30[idx+1]}"), r),
                listOf("${months30[idx]} ۳۰ روز دارد پس $d1 + $add − ۳۰ = $rem."), ans)
        }
        addT("p4_t40", "day_before_n", DifficultyLevel.HARD) { r ->
            val start = r.nextInt(0, 7)
            val n = r.nextInt(9, 40)
            val ans = days[((start - n) % 7 + 7) % 7]
            p6q(m, "p4_t40", "day_before_n", DifficultyLevel.HARD, "dbn:$start:$n",
                "اگر امروز ${days[start]} باشد، $n روز پیش چه روزی بوده؟", null,
                ChoiceBuilder.buildChoices(ans, days.filter { it != ans }.shuffled(r).take(3), r),
                listOf("باقیمانده $n ÷ 7 را عقب می‌شماریم."), ans)
        }
    }

    // ==================== P5: Money & Shopping (40) ====================
    val p5Templates: List<QuestionTemplate> = buildList {
        val m = "primary_money_shopping"
        fun addT(id: String, skill: String, d: DifficultyLevel, g: (Random) -> GeneratedQuestion) =
            add(QuestionTemplate(id, m, skill, d, g))
        val goods = listOf("مداد", "دفتر", "پاک‌کن", "خودکار", "کتاب", "خط‌کش")

        // EASY (16)
        addT("p5_t01", "sum_two_items", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(2, 15) * 1000
            val b = r.nextInt(2, 15) * 1000
            p6q(m, "p5_t01", "sum_two_items", DifficultyLevel.EASY, "s2:$a:$b",
                "قیمت یک ${goods[r.nextInt(goods.size)]} $a و دیگری $b تومان است. جمع قیمت؟", "$a + $b",
                ChoiceBuilder.buildNumericChoices(a + b, listOf(1000, -1000, 2000, -500), r),
                listOf("$a + $b = ${a+b} تومان."), "${a+b} تومان.")
        }
        addT("p5_t02", "simple_change", DifficultyLevel.EASY) { r ->
            val pay = r.nextInt(5, 25) * 1000
            val cost = r.nextInt(2, pay / 1000) * 1000
            val ch = pay - cost
            p6q(m, "p5_t02", "simple_change", DifficultyLevel.EASY, "sc:$pay:$cost",
                "خرید $cost تومان است و $pay تومان می‌دهیم. باقی‌مانده؟", "$pay − $cost",
                ChoiceBuilder.buildNumericChoices(ch, listOf(1000, -1000, 2000, 500), r),
                listOf("$pay − $cost = $ch تومان."), "$ch تومان.")
        }
        addT("p5_t03", "same_item_total", DifficultyLevel.EASY) { r ->
            val qty = r.nextInt(2, 8)
            val price = r.nextInt(1, 9) * 1000
            val ans = qty * price
            p6q(m, "p5_t03", "same_item_total", DifficultyLevel.EASY, "sit:$qty:$price",
                "قیمت هر دفتر $price تومان است. $qty دفتر چند تومان می‌شود؟", "$qty × $price",
                ChoiceBuilder.buildNumericChoices(ans, listOf(price, -price, 1000, 2000), r),
                listOf("$qty × $price = $ans."), "$ans تومان.")
        }
        addT("p5_t04", "sum_coins", DifficultyLevel.EASY) { r ->
            val n1 = r.nextInt(1, 5)
            val n2 = r.nextInt(1, 5)
            val tot = n1 * 500 + n2 * 1000
            val coins = List(n1) { 500 } + List(n2) { 1000 }
            p6q(m, "p5_t04", "sum_coins", DifficultyLevel.EASY, "coins:$n1:$n2",
                "جمع $n1 سکهٔ ۵۰۰ تومانی و $n2 اسکناس ۱۰۰۰ تومانی چقدر است؟", null,
                ChoiceBuilder.buildNumericChoices(tot, listOf(500, -500, 1000, 1500), r),
                listOf("${n1*500} + ${n2*1000} = $tot."), "$tot تومان.", VisualSpec.CoinBagSpec(coins))
        }
        addT("p5_t05", "unit_price_simple", DifficultyLevel.EASY) { r ->
            val qty = r.nextInt(2, 7)
            val unit = r.nextInt(2, 10) * 500
            val tot = qty * unit
            p6q(m, "p5_t05", "unit_price_simple", DifficultyLevel.EASY, "up:$qty:$unit",
                "$qty پاک‌کن روی هم $tot تومان است. قیمت یک پاک‌کن؟", "$tot ÷ $qty",
                ChoiceBuilder.buildNumericChoices(unit, listOf(500, -500, 1000, -1000), r),
                listOf("$tot ÷ $qty = $unit."), "$unit تومان.")
        }
        addT("p5_t06", "how_many_buy", DifficultyLevel.EASY) { r ->
            val unit = r.nextInt(2, 8) * 1000
            val qty = r.nextInt(2, 9)
            val budget = qty * unit
            p6q(m, "p5_t06", "how_many_buy", DifficultyLevel.EASY, "hmb:$unit:$qty",
                "با $budget تومان چند مداد $unit تومانی می‌توان خرید؟", "$budget ÷ $unit",
                ChoiceBuilder.buildNumericChoices(qty, listOf(1, -1, 2, -2), r),
                listOf("$budget ÷ $unit = $qty."), "$qty عدد.")
        }
        addT("p5_t07", "saving_days", DifficultyLevel.EASY) { r ->
            val per = r.nextInt(2, 10) * 500
            val daysN = r.nextInt(3, 8)
            val tot = per * daysN
            p6q(m, "p5_t07", "saving_days", DifficultyLevel.EASY, "sd:$per:$daysN",
                "هر روز $per تومان پس‌انداز کنی، بعد از $daysN روز چقدر داری؟", "$per × $daysN",
                ChoiceBuilder.buildNumericChoices(tot, listOf(per, -per, 500, 1000), r),
                listOf("$per × $daysN = $tot."), "$tot تومان.")
        }
        addT("p5_t08", "price_diff", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(5, 25) * 1000
            val b = r.nextInt(1, a / 1000 - 1) * 1000
            val diff = a - b
            p6q(m, "p5_t08", "price_diff", DifficultyLevel.EASY, "pd:$a:$b",
                "کتاب اول $a تومان و دوم $b تومان است. چقدر گران‌تر است؟", "$a − $b",
                ChoiceBuilder.buildNumericChoices(diff, listOf(1000, -1000, 2000, 500), r),
                listOf("$a − $b = $diff."), "$diff تومان.")
        }
        addT("p5_t09", "exchange_10k", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(1, 9)
            val ans = k * 2
            p6q(m, "p5_t09", "exchange_10k", DifficultyLevel.EASY, "ex10:$k",
                "$k اسکناس ۱۰ هزار تومانی برابر چند اسکناس ۵ هزار تومانی است؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(1, -1, 2, 3), r),
                listOf("هر ۱۰ هزار = ۲ تا ۵ هزار."), "$ans اسکناس.")
        }
        addT("p5_t10", "exchange_5k_to_1k", DifficultyLevel.EASY) { r ->
            val k = r.nextInt(1, 9)
            val ans = k * 5
            p6q(m, "p5_t10", "exchange_5k_to_1k", DifficultyLevel.EASY, "ex5:$k",
                "$k اسکناس ۵ هزار تومانی برابر چند اسکناس هزار تومانی است؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(5, -5, 2, -2), r),
                listOf("هر ۵ هزار = ۵ تا هزار."), "$ans اسکناس.")
        }
        addT("p5_t11", "half_price", DifficultyLevel.EASY) { r ->
            val orig = r.nextInt(4, 24) * 1000
            val ans = orig / 2
            p6q(m, "p5_t11", "half_price", DifficultyLevel.EASY, "hp:$orig",
                "قیمت اصلی $orig تومان است؛ با نصف قیمت چند می‌شود؟", "$orig ÷ 2",
                ChoiceBuilder.buildNumericChoices(ans, listOf(500, -500, 1000, 2000), r),
                listOf("نصف $orig برابر $ans."), "$ans تومان.")
        }
        addT("p5_t12", "needed_more_money", DifficultyLevel.EASY) { r ->
            val price = r.nextInt(10, 30) * 1000
            val have = r.nextInt(3, price / 1000 - 1) * 1000
            val need = price - have
            p6q(m, "p5_t12", "needed_more_money", DifficultyLevel.EASY, "nmm:$price:$have",
                "برای خرید یک توپ $price تومانی فقط $have تومان داریم. چقدر کم است؟", "$price − $have",
                ChoiceBuilder.buildNumericChoices(need, listOf(1000, -1000, 2000, 500), r),
                listOf("$price − $have = $need."), "$need تومان.")
        }
        addT("p5_t13", "sum_three_small", DifficultyLevel.EASY) { r ->
            val a = r.nextInt(1, 8) * 500
            val b = r.nextInt(1, 8) * 500
            val c = r.nextInt(1, 8) * 500
            val tot = a + b + c
            p6q(m, "p5_t13", "sum_three_small", DifficultyLevel.EASY, "s3:$a:$b:$c",
                "سه خوراکی با قیمت‌های $a، $b و $c تومان روی هم چند است؟", null,
                ChoiceBuilder.buildNumericChoices(tot, listOf(500, -500, 1000, -1000), r),
                listOf("$a + $b + $c = $tot."), "$tot تومان.")
        }
        addT("p5_t14", "enough_money", DifficultyLevel.EASY) { r ->
            val have = r.nextInt(5, 20) * 1000
            val cost = r.nextInt(4, 21) * 1000
            val ans = if (have >= cost) "بله، کافی است" else "خیر، کم می‌آید"
            p6q(m, "p5_t14", "enough_money", DifficultyLevel.EASY, "en:$have:$cost",
                "$have تومان داریم و خرید $cost تومان است. پولمان کافی است؟", null,
                ChoiceBuilder.buildChoices(ans, listOf("بله، کافی است", "خیر، کم می‌آید", "دقیقاً دو برابر است", "نامشخص").filter { it != ans }, r),
                listOf("مقایسه $have با $cost."), ans)
        }
        addT("p5_t15", "min_notes_10k_1k", DifficultyLevel.EASY) { r ->
            val t = r.nextInt(1, 6)
            val o = r.nextInt(1, 5)
            val amt = t * 10000 + o * 1000
            val ans = t + o
            p6q(m, "p5_t15", "min_notes_10k_1k", DifficultyLevel.EASY, "mn:$amt",
                "با اسکناس‌های ۱۰هزاری و هزاری، برای $amt تومان حداقل چند اسکناس لازم است؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(1, -1, 2, 3), r),
                listOf("$t تا ۱۰هزاری و $o تا هزاری = $ans اسکناس."), "$ans اسکناس.")
        }
        addT("p5_t16", "refund_simple", DifficultyLevel.EASY) { r ->
            val cost = r.nextInt(4, 18) * 1000
            val disc = r.nextInt(1, 3) * 1000
            val ans = cost - disc
            p6q(m, "p5_t16", "refund_simple", DifficultyLevel.EASY, "ref:$cost:$disc",
                "قیمت کالا $cost تومان است و $disc تومان تخفیف دارد. پرداختی؟", "$cost − $disc",
                ChoiceBuilder.buildNumericChoices(ans, listOf(500, -500, 1000, -1000), r),
                listOf("$cost − $disc = $ans."), "$ans تومان.")
        }

        // MEDIUM (14)
        addT("p5_t17", "change_after_two", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(3, 12) * 1000
            val b = r.nextInt(3, 12) * 1000
            val pay = ((a + b) / 10000 + 1) * 10000
            val ch = pay - a - b
            p6q(m, "p5_t17", "change_after_two", DifficultyLevel.MEDIUM, "cat:$a:$b:$pay",
                "دو کالا $a و $b تومان خریدیم و $pay تومان دادیم. باقی‌مانده؟", null,
                ChoiceBuilder.buildNumericChoices(ch, listOf(1000, -1000, 2000, 500), r),
                listOf("$pay − (${a+b}) = $ch."), "$ch تومان.")
        }
        addT("p5_t18", "mixed_cart", DifficultyLevel.MEDIUM) { r ->
            val q1 = r.nextInt(2, 5); val p1 = r.nextInt(1, 5) * 1000
            val q2 = r.nextInt(1, 4); val p2 = r.nextInt(2, 6) * 1000
            val tot = q1 * p1 + q2 * p2
            p6q(m, "p5_t18", "mixed_cart", DifficultyLevel.MEDIUM, "mc:$q1:$p1:$q2:$p2",
                "$q1 دفتر $p1 تومانی و $q2 مداد $p2 تومانی چقدر می‌شود؟", null,
                ChoiceBuilder.buildNumericChoices(tot, listOf(1000, -1000, p1, p2), r),
                listOf("${q1*p1} + ${q2*p2} = $tot."), "$tot تومان.")
        }
        addT("p5_t19", "change_with_500", DifficultyLevel.MEDIUM) { r ->
            val cost = r.nextInt(3, 18) * 500
            val pay = 10000
            val ch = pay - cost
            p6q(m, "p5_t19", "change_with_500", DifficultyLevel.MEDIUM, "cw5:$cost",
                "با اسکناس ۱۰هزاری خرید $cost تومانی می‌کنیم. باقی‌مانده؟", "$pay − $cost",
                ChoiceBuilder.buildNumericChoices(ch, listOf(500, -500, 1000, -1000), r),
                listOf("۱۰۰۰۰ − $cost = $ch."), "$ch تومان.")
        }
        addT("p5_t20", "best_buy_pack", DifficultyLevel.MEDIUM) { r ->
            val u1 = r.nextInt(3, 7) * 500
            val p1 = u1 * 2
            val p2 = u1 * 3 - 1000
            p6q(m, "p5_t20", "best_buy_pack", DifficultyLevel.MEDIUM, "bbp:$u1:$p2",
                "بستهٔ ۲تایی $p1 تومان و بستهٔ ۳تایی $p2 تومان است. کدام به‌صرفه‌تر است؟", null,
                ChoiceBuilder.buildChoices("بستهٔ ۳تایی", listOf("بستهٔ ۲تایی", "هر دو یکسانند", "نامشخص"), r),
                listOf("واحدی بسته ۳تایی کمتر از $u1 تومان است."), "بستهٔ ۳تایی به‌صرفه‌تر است.")
        }
        addT("p5_t21", "split_bill", DifficultyLevel.MEDIUM) { r ->
            val ppl = r.nextInt(2, 6)
            val each = r.nextInt(2, 12) * 1000
            val tot = ppl * each
            p6q(m, "p5_t21", "split_bill", DifficultyLevel.MEDIUM, "sb:$ppl:$each",
                "$ppl دوست صورت‌حساب $tot تومانی را مساوی تقسیم می‌کنند. سهم هر نفر؟", "$tot ÷ $ppl",
                ChoiceBuilder.buildNumericChoices(each, listOf(1000, -1000, 500, 2000), r),
                listOf("$tot ÷ $ppl = $each."), "$each تومان.")
        }
        addT("p5_t22", "savings_weeks_goal", DifficultyLevel.MEDIUM) { r ->
            val wk = r.nextInt(2, 8) * 1000
            val needW = r.nextInt(3, 10)
            val goal = wk * needW
            p6q(m, "p5_t22", "savings_weeks_goal", DifficultyLevel.MEDIUM, "swg:$wk:$needW",
                "هفته‌ای $wk تومان پس‌انداز می‌کنیم تا $goal تومان شود. چند هفته لازم است؟", "$goal ÷ $wk",
                ChoiceBuilder.buildNumericChoices(needW, listOf(1, -1, 2, -2), r),
                listOf("$goal ÷ $wk = $needW هفته."), "$needW هفته.")
        }
        addT("p5_t23", "total_after_discount_pct10", DifficultyLevel.MEDIUM) { r ->
            val price = r.nextInt(2, 20) * 5000
            val disc = price / 10
            val ans = price - disc
            p6q(m, "p5_t23", "total_after_discount_pct10", DifficultyLevel.MEDIUM, "d10:$price",
                "کالایی $price تومان با ۱۰ درصد تخفیف چند می‌شود؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(disc, -500, 500, 1000), r),
                listOf("تخفیف = $disc پس پرداختی = $ans."), "$ans تومان.")
        }
        addT("p5_t24", "leftover_after_max_buy", DifficultyLevel.MEDIUM) { r ->
            val unit = r.nextInt(3, 8) * 1000
            val qty = r.nextInt(2, 6)
            val rem = r.nextInt(1, unit / 1000) * 1000 - 500
            val budget = qty * unit + rem
            p6q(m, "p5_t24", "leftover_after_max_buy", DifficultyLevel.MEDIUM, "lmb:$unit:$qty:$rem",
                "با $budget تومان بیشترین تعداد کتاب $unit تومانی می‌خریم. چقدر می‌ماند؟", null,
                ChoiceBuilder.buildNumericChoices(rem, listOf(500, -500, 1000, unit), r),
                listOf("$qty × $unit = ${qty*unit}، باقی‌مانده $rem."), "$rem تومان.")
        }
        addT("p5_t25", "two_notes_combo", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(1, 5)
            val b = r.nextInt(1, 5)
            val tot = a * 20000 + b * 5000
            p6q(m, "p5_t25", "two_notes_combo", DifficultyLevel.MEDIUM, "tnc:$a:$b",
                "$a اسکناس ۲۰هزاری و $b اسکناس ۵هزاری جمعاً چند است؟", null,
                ChoiceBuilder.buildNumericChoices(tot, listOf(5000, -5000, 10000, -10000), r),
                listOf("${a*20000} + ${b*5000} = $tot."), "$tot تومان.")
        }
        addT("p5_t26", "profit_sell", DifficultyLevel.MEDIUM) { r ->
            val buy = r.nextInt(5, 20) * 1000
            val prof = r.nextInt(1, 8) * 1000
            val sell = buy + prof
            p6q(m, "p5_t26", "profit_sell", DifficultyLevel.MEDIUM, "ps:$buy:$sell",
                "مغازه‌دار کالایی را $buy تومان خرید و $sell تومان فروخت. سود؟", "$sell − $buy",
                ChoiceBuilder.buildNumericChoices(prof, listOf(1000, -1000, 500, 2000), r),
                listOf("$sell − $buy = $prof تومان."), "$prof تومان.")
        }
        addT("p5_t27", "price_per_kg", DifficultyLevel.MEDIUM) { r ->
            val kg = r.nextInt(2, 6)
            val unit = r.nextInt(8, 25) * 1000
            val tot = kg * unit
            p6q(m, "p5_t27", "price_per_kg", DifficultyLevel.MEDIUM, "pkg:$kg:$unit",
                "قیمت $kg کیلو میوه $tot تومان است. قیمت هر کیلو؟", "$tot ÷ $kg",
                ChoiceBuilder.buildNumericChoices(unit, listOf(1000, -1000, 2000, 500), r),
                listOf("$tot ÷ $kg = $unit."), "$unit تومان.")
        }
        addT("p5_t28", "half_kilo_cost", DifficultyLevel.MEDIUM) { r ->
            val per = r.nextInt(6, 30) * 2000
            val ans = per / 2
            p6q(m, "p5_t28", "half_kilo_cost", DifficultyLevel.MEDIUM, "hk:$per",
                "هر کیلو گردو $per تومان است. نیم کیلو چند است؟", "$per ÷ 2",
                ChoiceBuilder.buildNumericChoices(ans, listOf(1000, -1000, 2000, 500), r),
                listOf("نصف $per برابر $ans."), "$ans تومان.")
        }
        addT("p5_t29", "total_discount_two", DifficultyLevel.MEDIUM) { r ->
            val q = r.nextInt(2, 6)
            val p = r.nextInt(3, 10) * 1000
            val disc = r.nextInt(1, 3) * 1000
            val ans = q * p - disc
            p6q(m, "p5_t29", "total_discount_two", DifficultyLevel.MEDIUM, "td2:$q:$p:$disc",
                "$q کالا به قیمت $p تومان با تخفیف کلی $disc تومان چند است؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(disc, -1000, 1000, 500), r),
                listOf("${q*p} − $disc = $ans."), "$ans تومان.")
        }
        addT("p5_t30", "approx_sum_1k", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(3, 12) * 1000 + r.nextInt(100, 400)
            val b = r.nextInt(3, 12) * 1000 + r.nextInt(600, 900)
            val ans = ((a + 500) / 1000 + (b + 500) / 1000) * 1000
            p6q(m, "p5_t30", "approx_sum_1k", DifficultyLevel.MEDIUM, "ap:$a:$b",
                "با گرد کردن به نزدیک‌ترین هزار، جمع تقریبی $a و $b؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(1000, -1000, 2000, -2000), r),
                listOf("${(a+500)/1000*1000} + ${(b+500)/1000*1000} = $ans."), "$ans تومان.")
        }

        // HARD (10)
        addT("p5_t31", "discount_20_pct", DifficultyLevel.HARD) { r ->
            val p = r.nextInt(2, 16) * 5000
            val ans = p * 4 / 5
            p6q(m, "p5_t31", "discount_20_pct", DifficultyLevel.HARD, "d20:$p",
                "کالایی $p تومان است با ۲۰ درصد تخفیف. قیمت نهایی؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(p / 10, -1000, 1000, p / 5), r),
                listOf("۸۰ درصد $p = $ans."), "$ans تومان.")
        }
        addT("p5_t32", "change_with_three_items", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(2, 8) * 1500
            val b = r.nextInt(2, 8) * 1000
            val c = r.nextInt(2, 8) * 500
            val pay = ((a + b + c) / 10000 + 1) * 10000
            val ch = pay - a - b - c
            p6q(m, "p5_t32", "change_with_three_items", DifficultyLevel.HARD, "c3:$a:$b:$c",
                "سه قلم $a، $b و $c تومانی خریدیم و $pay تومان دادیم. باقی‌مانده؟", null,
                ChoiceBuilder.buildNumericChoices(ch, listOf(500, -500, 1000, -1000), r),
                listOf("$pay − ${a+b+c} = $ch."), "$ch تومان.")
        }
        addT("p5_t33", "buy_2_get_1_free", DifficultyLevel.HARD) { r ->
            val p = r.nextInt(3, 12) * 1000
            val sets = r.nextInt(1, 5)
            val totalItems = sets * 3
            val pay = sets * 2 * p
            p6q(m, "p5_t33", "buy_2_get_1_free", DifficultyLevel.HARD, "b2g1:$p:$sets",
                "در پیشنهاد «۲ تا بخر ۳ تا ببر»، هر کالا $p تومان است. برای $totalItems کالا چقدر می‌دهیم؟", null,
                ChoiceBuilder.buildNumericChoices(pay, listOf(p, -p, 2 * p, -500), r),
                listOf("فقط پول ${sets*2} کالا را می‌دهیم."), "$pay تومان.")
        }
        addT("p5_t34", "min_notes_combo", DifficultyLevel.HARD) { r ->
            val n50 = r.nextInt(1, 4)
            val n10 = r.nextInt(1, 4)
            val n5 = r.nextInt(0, 2)
            val amt = n50 * 50000 + n10 * 10000 + n5 * 5000
            val ans = n50 + n10 + n5
            p6q(m, "p5_t34", "min_notes_combo", DifficultyLevel.HARD, "mnc:$amt",
                "با اسکناس‌های ۵۰هزاری، ۱۰هزاری و ۵هزاری، حداقل چند اسکناس برای $amt تومان لازم است؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(1, -1, 2, 3), r),
                listOf("$n50 + $n10 + $n5 = $ans."), "$ans اسکناس.")
        }
        addT("p5_t35", "reverse_unit_from_change", DifficultyLevel.HARD) { r ->
            val pay = 50000
            val q = r.nextInt(2, 6)
            val unit = r.nextInt(2, 7) * 1000
            val ch = pay - q * unit
            p6q(m, "p5_t35", "reverse_unit_from_change", DifficultyLevel.HARD, "ruf:$q:$unit",
                "با ۵۰هزار تومان $q کتاب خریدیم و $ch تومان پس گرفتیم. قیمت هر کتاب؟", null,
                ChoiceBuilder.buildNumericChoices(unit, listOf(1000, -1000, 500, 2000), r),
                listOf("کل خرید = ${q*unit}، هر کتاب = $unit."), "$unit تومان.")
        }
        addT("p5_t36", "weighted_1_5_kg", DifficultyLevel.HARD) { r ->
            val per = r.nextInt(8, 26) * 2000
            val ans = per + per / 2
            p6q(m, "p5_t36", "weighted_1_5_kg", DifficultyLevel.HARD, "w15:$per",
                "هر کیلو پرتقال $per تومان است. ۱٫۵ کیلو چند تومان می‌شود؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(per / 2, -2000, 2000, -1000), r),
                listOf("$per + ${per/2} = $ans."), "$ans تومان.")
        }
        addT("p5_t37", "monthly_saving_expense", DifficultyLevel.HARD) { r ->
            val inc = r.nextInt(20, 50) * 1000
            val exp = r.nextInt(10, inc / 1000 - 2) * 1000
            val months = r.nextInt(2, 6)
            val ans = (inc - exp) * months
            p6q(m, "p5_t37", "monthly_saving_expense", DifficultyLevel.HARD, "mse:$inc:$exp:$months",
                "درآمد ماهانه $inc و خرج $exp تومان است. پس‌انداز در $months ماه؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(1000, -1000, inc - exp, 2000), r),
                listOf("ماهانه ${inc-exp} × $months = $ans."), "$ans تومان.")
        }
        addT("p5_t38", "equal_share_plus_tip", DifficultyLevel.HARD) { r ->
            val ppl = r.nextInt(2, 6)
            val food = r.nextInt(4, 15) * ppl * 1000
            val extra = ppl * 2000
            val ans = (food + extra) / ppl
            p6q(m, "p5_t38", "equal_share_plus_tip", DifficultyLevel.HARD, "esp:$ppl:$food",
                "صورت‌حساب $food و هزینه ارسال $extra تومان را $ppl نفر تقسیم می‌کنند. سهم هر نفر؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(1000, -1000, 2000, -2000), r),
                listOf("کل = ${food+extra}، سهم هر نفر = $ans."), "$ans تومان.")
        }
        addT("p5_t39", "compare_discount_vs_fixed", DifficultyLevel.HARD) { r ->
            val p = r.nextInt(4, 12) * 10000
            val disc10 = p / 10
            val diff = disc10 - 3000
            p6q(m, "p5_t39", "compare_discount_vs_fixed", DifficultyLevel.HARD, "cdvf:$p",
                "روی کالای $p تومانی، تخفیف ۱۰٪ چقدر بیشتر از تخفیف ۳۰۰۰ تومانی است؟", null,
                ChoiceBuilder.buildNumericChoices(diff, listOf(1000, -1000, 3000, 500), r),
                listOf("۱۰٪ برابر $disc10 پس تفاوت $diff."), "$diff تومان.")
        }
        addT("p5_t40", "budget_combo", DifficultyLevel.HARD) { r ->
            val total = r.nextInt(15, 35) * 1000
            val book = r.nextInt(6, 12) * 1000
            val pen = r.nextInt(1, 3) * 1000
            val ans = (total - book) / pen
            p6q(m, "p5_t40", "budget_combo", DifficultyLevel.HARD, "bc:$total:$book:$pen",
                "با $total تومان یک کتاب $book تومانی می‌خریم. با بقیه‌اش چند خودکار $pen تومانی می‌شود خرید؟", null,
                ChoiceBuilder.buildNumericChoices(ans, listOf(1, -1, 2, -2), r),
                listOf("باقی‌مانده ${total-book} ÷ $pen = $ans."), "$ans خودکار.")
        }
    }

    // ==================== P6: Shapes & Symmetry (40) ====================
    val p6Templates: List<QuestionTemplate> = buildList {
        val m = "primary_shapes_symmetry"
        fun addT(id: String, skill: String, d: DifficultyLevel, g: (Random) -> GeneratedQuestion) =
            add(QuestionTemplate(id, m, skill, d, g))
        val shapes = listOf(
            Triple("مثلث", 3, 3), Triple("مربع", 4, 4), Triple("پنج‌ضلعی", 5, 5),
            Triple("شش‌ضلعی", 6, 6), Triple("هفت‌ضلعی", 7, 7), Triple("هشت‌ضلعی", 8, 8)
        )

        // EASY (16)
        addT("p6_t01", "count_sides", DifficultyLevel.EASY) { r ->
            val (nm, s, _) = shapes[r.nextInt(shapes.size)]
            p6q(m, "p6_t01", "count_sides", DifficultyLevel.EASY, "cs:$nm",
                "یک $nm چند ضلع دارد؟", null,
                ChoiceBuilder.buildNumericChoices(s, listOf(1, -1, 2, -2), r),
                listOf("$nm دقیقاً $s ضلع دارد."), "$s ضلع.")
        }
        addT("p6_t02", "count_vertices", DifficultyLevel.EASY) { r ->
            val (nm, _, v) = shapes[r.nextInt(shapes.size)]
            p6q(m, "p6_t02", "count_vertices", DifficultyLevel.EASY, "cv:$nm",
                "یک $nm چند گوشه (رأس) دارد؟", null,
                ChoiceBuilder.buildNumericChoices(v, listOf(1, -1, 2, -2), r),
                listOf("تعداد گوشه‌ها برابر تعداد اضلاع است."), "$v گوشه.")
        }
        addT("p6_t03", "sym_square_rect_tri", DifficultyLevel.EASY) { r ->
            val items = listOf(
                Triple("مربع", 4, "square"), Triple("مستطیل غیرمربع", 2, "rectangle"),
                Triple("مثلث متساوی‌الاضلاع", 3, "triangle"), Triple("شش‌ضلعی منتظم", 6, "hexagon"),
                Triple("مثلث متساوی‌الساقین", 1, "triangle")
            )
            val (nm, sy, kind) = items[r.nextInt(items.size)]
            p6q(m, "p6_t03", "sym_square_rect_tri", DifficultyLevel.EASY, "sy:$nm",
                "$nm چند خط تقارن دارد؟", null,
                ChoiceBuilder.buildNumericChoices(sy, listOf(1, -1, 2, 3), r),
                listOf("$nm دارای $sy محور تقارن است."), "$sy خط تقارن.", VisualSpec.ShapeSymmetrySpec(kind, sy))
        }
        addT("p6_t04", "circle_symmetry", DifficultyLevel.EASY) { r ->
            val q = r.nextBoolean()
            val ans = if (q) "بی‌شمار" else "هر قطر آن"
            val prompt = if (q) "دایره چند خط تقارن دارد؟" else "هر خط تقارن دایره از چه بخشی می‌گذرد؟"
            val dist = if (q) listOf("۴", "۲", "۸") else listOf("فقط کنار دایره", "هیچ خطی ندارد", "فقط یک ضلع")
            p6q(m, "p6_t04", "circle_symmetry", DifficultyLevel.EASY, "cir:$q", prompt, null,
                ChoiceBuilder.buildChoices(ans, dist, r),
                listOf("هر قطر دایره محور تقارن آن است."), ans, VisualSpec.ShapeSymmetrySpec("circle", 4))
        }
        addT("p6_t05", "right_angle_count", DifficultyLevel.EASY) { r ->
            val pairs = listOf("مربع" to 4, "مستطیل" to 4, "مثلث قائم‌الزاویه" to 1, "مثلث متساوی‌الاضلاع" to 0)
            val (nm, c) = pairs[r.nextInt(pairs.size)]
            p6q(m, "p6_t05", "right_angle_count", DifficultyLevel.EASY, "ra:$nm",
                "$nm چند زاویهٔ قائمه (۹۰ درجه) دارد؟", null,
                ChoiceBuilder.buildNumericChoices(c, listOf(1, 2, 3, -1), r),
                listOf("$nm دارای $c زاویه راست است."), "$c زاویه.")
        }
        addT("p6_t06", "angle_type", DifficultyLevel.EASY) { r ->
            val deg = r.nextInt(10, 175)
            val ans = when { deg < 90 -> "تند"; deg == 90 -> "راست (قائمه)"; else -> "باز (منفرجه)" }
            p6q(m, "p6_t06", "angle_type", DifficultyLevel.EASY, "at:$deg",
                "زاویهٔ $deg درجه چه نوع زاویه‌ای است؟", null,
                ChoiceBuilder.buildChoices(ans, listOf("تند", "راست (قائمه)", "باز (منفرجه)", "نیم‌صفحه").filter { it != ans }, r),
                listOf("کمتر از ۹۰ تند، مساوی ۹۰ راست، بیشتر از ۹۰ باز."), ans, VisualSpec.AngleDiagramSpec(deg, "$deg°"))
        }
        addT("p6_t07", "3d_faces_cube", DifficultyLevel.EASY) { r ->
            val solids = listOf("مکعب" to 6, "مکعب‌مستطیل" to 6, "هرم مربعی" to 5, "منشور مثلثی" to 5)
            val (nm, f) = solids[r.nextInt(solids.size)]
            p6q(m, "p6_t07", "3d_faces_cube", DifficultyLevel.EASY, "f:$nm",
                "$nm چند وجه (سطح) دارد؟", null,
                ChoiceBuilder.buildNumericChoices(f, listOf(1, -1, 2, -2), r),
                listOf("$nm دقیقاً $f وجه دارد."), "$f وجه.")
        }
        addT("p6_t08", "3d_edges", DifficultyLevel.EASY) { r ->
            val solids = listOf("مکعب" to 12, "مکعب‌مستطیل" to 12, "هرم مربعی" to 8, "منشور مثلثی" to 9)
            val (nm, e) = solids[r.nextInt(solids.size)]
            p6q(m, "p6_t08", "3d_edges", DifficultyLevel.EASY, "e:$nm",
                "$nm چند یال دارد؟", null,
                ChoiceBuilder.buildNumericChoices(e, listOf(2, -2, 1, -1), r),
                listOf("$nm دارای $e یال است."), "$e یال.")
        }
        addT("p6_t09", "3d_vertices", DifficultyLevel.EASY) { r ->
            val solids = listOf("مکعب" to 8, "مکعب‌مستطیل" to 8, "هرم مربعی" to 5, "منشور مثلثی" to 6)
            val (nm, v) = solids[r.nextInt(solids.size)]
            p6q(m, "p6_t09", "3d_vertices", DifficultyLevel.EASY, "v:$nm",
                "$nm چند رأس دارد؟", null,
                ChoiceBuilder.buildNumericChoices(v, listOf(1, -1, 2, -2), r),
                listOf("$nm دارای $v رأس است."), "$v رأس.")
        }
        addT("p6_t10", "roll_slide", DifficultyLevel.EASY) { r ->
            val items = listOf("کره" to "غلت می‌خورد", "مکعب" to "می‌لغزد", "استوانه" to "هم می‌غلتد هم می‌لغزد", "مکعب‌مستطیل" to "می‌لغزد")
            val (nm, ans) = items[r.nextInt(items.size)]
            p6q(m, "p6_t10", "roll_slide", DifficultyLevel.EASY, "rs:$nm",
                "شکل فضایی $nm روی میز چگونه حرکت می‌کند؟", null,
                ChoiceBuilder.buildChoices(ans, listOf("غلت می‌خورد", "می‌لغزد", "هم می‌غلتد هم می‌لغزد", "حرکت نمی‌کند").filter { it != ans }, r),
                listOf("بستگی به سطح صاف یا منحنی دارد."), ans)
        }
        addT("p6_t11", "circle_diameter", DifficultyLevel.EASY) { r ->
            val rad = r.nextInt(2, 20)
            p6q(m, "p6_t11", "circle_diameter", DifficultyLevel.EASY, "cd:$rad",
                "اگر شعاع دایره $rad باشد، قطر آن چند است؟", "$rad × 2",
                ChoiceBuilder.buildNumericChoices(rad * 2, listOf(2, -2, rad, 1), r),
                listOf("قطر دو برابر شعاع است."), "${rad*2}.")
        }
        addT("p6_t12", "circle_radius", DifficultyLevel.EASY) { r ->
            val rad = r.nextInt(2, 25)
            val d = rad * 2
            p6q(m, "p6_t12", "circle_radius", DifficultyLevel.EASY, "cr:$d",
                "قطر دایره $d است. شعاع آن چند است؟", "$d ÷ 2",
                ChoiceBuilder.buildNumericChoices(rad, listOf(1, -1, 2, rad), r),
                listOf("شعاع نصف قطر است."), "$rad.")
        }
        addT("p6_t13", "shape_from_sides", DifficultyLevel.EASY) { r ->
            val (nm, s, _) = shapes[r.nextInt(shapes.size)]
            p6q(m, "p6_t13", "shape_from_sides", DifficultyLevel.EASY, "sfs:$s",
                "کدام شکل بسته $s ضلع دارد؟", null,
                ChoiceBuilder.buildChoices(nm, shapes.map { it.first }.filter { it != nm }.shuffled(r).take(3), r),
                listOf("$nm دقیقاً $s ضلع دارد."), nm)
        }
        addT("p6_t14", "parallel_pairs", DifficultyLevel.EASY) { r ->
            val pairs = listOf("مربع" to 2, "مستطیل" to 2, "ذوزنقه" to 1, "مثلث" to 0, "متوازی‌الاضلاع" to 2)
            val (nm, p) = pairs[r.nextInt(pairs.size)]
            p6q(m, "p6_t14", "parallel_pairs", DifficultyLevel.EASY, "pp:$nm",
                "$nm چند جفت ضلع موازی دارد؟", null,
                ChoiceBuilder.buildNumericChoices(p, listOf(1, 2, 3, -1), r),
                listOf("$nm دارای $p جفت ضلع موازی است."), "$p جفت.")
        }
        addT("p6_t15", "half_sym_count", DifficultyLevel.EASY) { r ->
            val half = r.nextInt(3, 18)
            p6q(m, "p6_t15", "half_sym_count", DifficultyLevel.EASY, "hs:$half",
                "نصف یک شکل متقارن $half خانه دارد. کل شکل چند خانه است؟", "$half × 2",
                ChoiceBuilder.buildNumericChoices(half * 2, listOf(2, -2, 1, half), r),
                listOf("دو نیمه متقارن مساوی‌اند."), "${half*2} خانه.")
        }
        addT("p6_t16", "quad_sides_equal", DifficultyLevel.EASY) { r ->
            val ans = if (r.nextBoolean()) "مربع و لوزی" else "مربع"
            val prompt = if (ans == "مربع") "کدام چهارضلعی هم ۴ ضلع مساوی و هم ۴ زاویه ۹۰° دارد؟" else "در کدام دو شکل همه اضلاع با هم مساوی‌اند؟"
            val dist = if (ans == "مربع") listOf("مستطیل", "لوزی", "ذوزنقه") else listOf("مستطیل و لوزی", "مربع و ذوزنقه", "متوازی‌الاضلاع و مستطیل")
            p6q(m, "p6_t16", "quad_sides_equal", DifficultyLevel.EASY, "qse:$ans", prompt, null,
                ChoiceBuilder.buildChoices(ans, dist, r),
                listOf("مربع همه خواص لوزی و مستطیل را دارد."), ans)
        }

        // MEDIUM (14)
        addT("p6_t17", "regular_poly_sym", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(3, 13)
            p6q(m, "p6_t17", "regular_poly_sym", DifficultyLevel.MEDIUM, "rps:$n",
                "یک $n-ضلعی منتظم چند خط تقارن دارد؟", null,
                ChoiceBuilder.buildNumericChoices(n, listOf(1, -1, 2, -2), r),
                listOf("هر چندضلعی منتظم دقیقاً n محور تقارن دارد."), "$n خط تقارن.")
        }
        addT("p6_t18", "parallelogram_sym", DifficultyLevel.MEDIUM) { r ->
            val q = r.nextBoolean()
            val ans = if (q) "صفر" else "مرکز تقارن دارد"
            val prompt = if (q) "متوازی‌الاضلاع غیرمستطیل چند خط تقارن دارد؟" else "ویژگی تقارن متوازی‌الاضلاع چیست؟"
            val dist = if (q) listOf("۲", "۴", "۱") else listOf("۴ خط تقارن دارد", "۳ خط تقارن دارد", "هیچ تقارنی ندارد")
            p6q(m, "p6_t18", "parallelogram_sym", DifficultyLevel.MEDIUM, "pgs:$q", prompt, null,
                ChoiceBuilder.buildChoices(ans, dist, r),
                listOf("متوازی‌الاضلاع خط تقارن ندارد ولی تقارن چرخشی ۱۸۰° دارد."), ans)
        }
        addT("p6_t19", "triangle_type_angles", DifficultyLevel.MEDIUM) { r ->
            val types = listOf(
                Triple(60, 60, "متساوی‌الاضلاع"),
                Triple(90, 45, "قائم‌الزاویه"),
                Triple(110, 35, "باز (منفرجه‌الزاویه)"),
                Triple(70, 50, "تند (حاده‌الزاویه)")
            )
            val (a, b, nm) = types[r.nextInt(types.size)]
            val c = 180 - a - b
            p6q(m, "p6_t19", "triangle_type_angles", DifficultyLevel.MEDIUM, "tta:$a:$b",
                "مثلث با زوایای $a°، $b° و $c° چه نوعی است؟", null,
                ChoiceBuilder.buildChoices(nm, types.map { it.third }.filter { it != nm }, r),
                listOf("بزرگ‌ترین زاویه نوع مثلث را تعیین می‌کند."), nm)
        }
        addT("p6_t20", "triangle_missing_angle", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(30, 85)
            val b = r.nextInt(30, 85)
            val c = 180 - a - b
            p6q(m, "p6_t20", "triangle_missing_angle", DifficultyLevel.MEDIUM, "tma:$a:$b",
                "دو زاویه مثلث $a° و $b° است. زاویه سوم؟", "180 − ($a + $b)",
                ChoiceBuilder.buildNumericChoices(c, listOf(10, -10, 5, -5), r),
                listOf("جمع زوایای مثلث ۱۸۰ درجه است."), "$c درجه.")
        }
        addT("p6_t21", "reflection_coord_x", DifficultyLevel.MEDIUM) { r ->
            val x = r.nextInt(1, 9)
            val y = r.nextInt(1, 9)
            p6q(m, "p6_t21", "reflection_coord_x", DifficultyLevel.MEDIUM, "rx:$x:$y",
                "قرینه نقطه ($x , $y) نسبت به محور افقی (x) چیست؟", null,
                ChoiceBuilder.buildChoices("($x , ${-y})", listOf("(${-x} , $y)", "(${-x} , ${-y})", "($y , $x)"), r),
                listOf("فقط علامت y عوض می‌شود."), "($x , ${-y}).")
        }
        addT("p6_t22", "reflection_coord_y", DifficultyLevel.MEDIUM) { r ->
            val x = r.nextInt(1, 9)
            val y = r.nextInt(1, 9)
            p6q(m, "p6_t22", "reflection_coord_y", DifficultyLevel.MEDIUM, "ry:$x:$y",
                "قرینه نقطه ($x , $y) نسبت به محور عمودی (y) چیست؟", null,
                ChoiceBuilder.buildChoices("(${-x} , $y)", listOf("($x , ${-y})", "(${-x} , ${-y})", "($y , $x)"), r),
                listOf("فقط علامت x عوض می‌شود."), "(${-x} , $y).")
        }
        addT("p6_t23", "quad_missing_angle", DifficultyLevel.MEDIUM) { r ->
            val a = r.nextInt(60, 110)
            val b = r.nextInt(60, 110)
            val c = r.nextInt(60, 110)
            val d = 360 - a - b - c
            p6q(m, "p6_t23", "quad_missing_angle", DifficultyLevel.MEDIUM, "qma:$a:$b:$c",
                "سه زاویه چهارضلعی $a°، $b° و $c° است. زاویه چهارم؟", null,
                ChoiceBuilder.buildNumericChoices(d, listOf(10, -10, 20, -20), r),
                listOf("جمع زوایای چهارضلعی ۳۶۰° است."), "$d°.")
        }
        addT("p6_t24", "rotation_order_regular", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(3, 10)
            p6q(m, "p6_t24", "rotation_order_regular", DifficultyLevel.MEDIUM, "ro:$n",
                "مرتبه تقارن چرخشی یک $n-ضلعی منتظم چند است؟", null,
                ChoiceBuilder.buildNumericChoices(n, listOf(1, -1, 2, -2), r),
                listOf("در یک دور کامل $n بار بر خودش منطبق می‌شود."), "$n.")
        }
        addT("p6_t25", "min_rotation_angle", DifficultyLevel.MEDIUM) { r ->
            val ns = listOf(3, 4, 5, 6, 8, 9, 10, 12)
            val n = ns[r.nextInt(ns.size)]
            val deg = 360 / n
            p6q(m, "p6_t25", "min_rotation_angle", DifficultyLevel.MEDIUM, "mra:$n",
                "کمترین زاویه چرخش تا $n-ضلعی منتظم روی خودش بیفتد؟", "360 ÷ $n",
                ChoiceBuilder.buildNumericChoices(deg, listOf(15, -15, 30, -10), r),
                listOf("۳۶۰ ÷ $n = $deg درجه."), "$deg°.")
        }
        addT("p6_t26", "net_to_solid", DifficultyLevel.MEDIUM) { r ->
            val nets = listOf(
                "۶ مربع هم‌اندازه" to "مکعب",
                "۲ دایره و ۱ مستطیل" to "استوانه",
                "۱ مربع و ۴ مثلث" to "هرم مربعی",
                "۲ مثلث و ۳ مستطیل" to "منشور مثلثی"
            )
            val (desc, solid) = nets[r.nextInt(nets.size)]
            p6q(m, "p6_t26", "net_to_solid", DifficultyLevel.MEDIUM, "nts:$solid",
                "گستردهٔ «$desc» متعلق به کدام شکل فضایی است؟", null,
                ChoiceBuilder.buildChoices(solid, nets.map { it.second }.filter { it != solid }, r),
                listOf("با تا کردن این گسترده $solid ساخته می‌شود."), solid)
        }
        addT("p6_t27", "rhombus_sym", DifficultyLevel.MEDIUM) { r ->
            val ans = "۲"
            val q = r.nextBoolean()
            val prompt = if (q) "لوزی غیرمربع چند خط تقارن دارد؟" else "در لوزی قطرها چه رابطه‌ای با هم دارند؟"
            val a = if (q) ans else "بر هم عمود و نصف‌کننده یکدیگر"
            val d = if (q) listOf("۴", "۱", "۰") else listOf("هم‌اندازه و موازی", "فقط هم‌اندازه", "هیچ رابطه‌ای ندارند")
            p6q(m, "p6_t27", "rhombus_sym", DifficultyLevel.MEDIUM, "rhs:$q", prompt, null,
                ChoiceBuilder.buildChoices(a, d, r),
                listOf("دو قطر لوزی خطوط تقارن آن و عمود بر همند."), a)
        }
        addT("p6_t28", "diagonals_quad", DifficultyLevel.MEDIUM) { r ->
            val items = listOf("مربع" to "مساوی و عمود", "مستطیل غیرمربع" to "مساوی ولی غیرعمود", "لوزی غیرمربع" to "عمود ولی غیرمساوی")
            val (nm, ans) = items[r.nextInt(items.size)]
            p6q(m, "p6_t28", "diagonals_quad", DifficultyLevel.MEDIUM, "dq:$nm",
                "قطرهای $nm چگونه هستند؟", null,
                ChoiceBuilder.buildChoices(ans, items.map { it.second }.filter { it != ans } + "نه مساوی نه عمود", r),
                listOf("ویژگی خاص قطرهای $nm."), ans)
        }
        addT("p6_t29", "total_edges_prism", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(3, 10)
            p6q(m, "p6_t29", "total_edges_prism", DifficultyLevel.MEDIUM, "tep:$n",
                "یک منشور با قاعدهٔ $n-ضلعی چند یال دارد؟", "3 × $n",
                ChoiceBuilder.buildNumericChoices(3 * n, listOf(n, -n, 2, -2), r),
                listOf("دو قاعده (۲n) و n یال جانبی = ۳n."), "${3*n} یال.")
        }
        addT("p6_t30", "total_faces_prism", DifficultyLevel.MEDIUM) { r ->
            val n = r.nextInt(3, 12)
            p6q(m, "p6_t30", "total_faces_prism", DifficultyLevel.MEDIUM, "tfp:$n",
                "یک منشور با قاعدهٔ $n-ضلعی چند وجه دارد؟", "$n + 2",
                ChoiceBuilder.buildNumericChoices(n + 2, listOf(1, -1, 2, -2), r),
                listOf("$n وجه جانبی و ۲ قاعده."), "${n+2} وجه.")
        }

        // HARD (10)
        addT("p6_t31", "euler_check", DifficultyLevel.HARD) { r ->
            val v = r.nextInt(4, 15)
            val f = r.nextInt(4, 15)
            val e = v + f - 2
            p6q(m, "p6_t31", "euler_check", DifficultyLevel.HARD, "eul:$v:$f",
                "یک چندوجهی محدب $v رأس و $f وجه دارد. طبق رابطه اویلر چند یال دارد؟", "V + F − 2",
                ChoiceBuilder.buildNumericChoices(e, listOf(2, -2, 1, -1), r),
                listOf("$v + $f − 2 = $e."), "$e یال.")
        }
        addT("p6_t32", "pyramid_edges", DifficultyLevel.HARD) { r ->
            val n = r.nextInt(3, 12)
            p6q(m, "p6_t32", "pyramid_edges", DifficultyLevel.HARD, "pye:$n",
                "هرم با قاعدهٔ $n-ضلعی چند یال دارد؟", "2 × $n",
                ChoiceBuilder.buildNumericChoices(2 * n, listOf(1, -1, n, 2), r),
                listOf("n یال قاعده + n یال جانبی = ۲n."), "${2*n} یال.")
        }
        addT("p6_t33", "pyramid_vertices", DifficultyLevel.HARD) { r ->
            val n = r.nextInt(3, 12)
            p6q(m, "p6_t33", "pyramid_vertices", DifficultyLevel.HARD, "pyv:$n",
                "هرم با قاعدهٔ $n-ضلعی چند رأس دارد؟", "$n + 1",
                ChoiceBuilder.buildNumericChoices(n + 1, listOf(1, -1, 2, -2), r),
                listOf("$n رأس قاعده + ۱ رأس بالا."), "${n+1} رأس.")
        }
        addT("p6_t34", "rotate_90_cw", DifficultyLevel.HARD) { r ->
            val x = r.nextInt(1, 9)
            val y = r.nextInt(1, 9)
            p6q(m, "p6_t34", "rotate_90_cw", DifficultyLevel.HARD, "r90:$x:$y",
                "چرخش ۹۰° ساعتگرد نقطه ($x , $y) حول مبدأ کدام است؟", null,
                ChoiceBuilder.buildChoices("($y , ${-x})", listOf("(${-y} , $x)", "(${-x} , ${-y})", "($x , ${-y})"), r),
                listOf("(x , y) ← (y , −x)."), "($y , ${-x}).")
        }
        addT("p6_t35", "rotate_180", DifficultyLevel.HARD) { r ->
            val x = r.nextInt(1, 9)
            val y = r.nextInt(1, 9)
            p6q(m, "p6_t35", "rotate_180", DifficultyLevel.HARD, "r180:$x:$y",
                "قرینه نقطه ($x , $y) نسبت به مبدأ مختصات (چرخش ۱۸۰°)؟", null,
                ChoiceBuilder.buildChoices("(${-x} , ${-y})", listOf("($x , ${-y})", "(${-x} , $y)", "($y , $x)"), r),
                listOf("علامت هر دو مؤلفه قرینه می‌شود."), "(${-x} , ${-y}).")
        }
        addT("p6_t36", "triangle_inequality_valid", DifficultyLevel.HARD) { r ->
            val a = r.nextInt(3, 10)
            val b = r.nextInt(3, 10)
            val valid = r.nextBoolean()
            val c = if (valid) r.nextInt(kotlin.math.abs(a - b) + 1, a + b) else a + b + r.nextInt(0, 4)
            val ans = if (valid) "بله، ممکن است" else "خیر، ممکن نیست"
            p6q(m, "p6_t36", "triangle_inequality_valid", DifficultyLevel.HARD, "ti:$a:$b:$c",
                "آیا با سه چوب به طول‌های $a، $b و $c می‌توان مثلث ساخت؟", null,
                ChoiceBuilder.buildChoices(ans, listOf("بله، ممکن است", "خیر، ممکن نیست", "فقط قائم‌الزاویه", "نامشخص").filter { it != ans }, r),
                listOf("جمع هر دو ضلع باید از ضلع سوم بزرگ‌تر باشد."), ans)
        }
        addT("p6_t37", "isosc_vertex_angle", DifficultyLevel.HARD) { r ->
            val base = r.nextInt(25, 80)
            val vert = 180 - 2 * base
            p6q(m, "p6_t37", "isosc_vertex_angle", DifficultyLevel.HARD, "iva:$base",
                "در مثلث متساوی‌الساقین هر زاویه قاعده $base° است. زاویه رأس؟", "180 − 2×$base",
                ChoiceBuilder.buildNumericChoices(vert, listOf(10, -10, 5, -5), r),
                listOf("۱۸۰ − ${2*base} = $vert°."), "$vert°.")
        }
        addT("p6_t38", "isosc_base_angle", DifficultyLevel.HARD) { r ->
            val vert = r.nextInt(15, 70) * 2
            val base = (180 - vert) / 2
            p6q(m, "p6_t38", "isosc_base_angle", DifficultyLevel.HARD, "iba:$vert",
                "زاویه رأس مثلث متساوی‌الساقین $vert° است. هر زاویه قاعده؟", "(180 − $vert) ÷ 2",
                ChoiceBuilder.buildNumericChoices(base, listOf(5, -5, 10, -10), r),
                listOf("(${180-vert}) ÷ ۲ = $base°."), "$base°.")
        }
        addT("p6_t39", "folded_rect_sym", DifficultyLevel.HARD) { r ->
            val folds = r.nextInt(1, 5)
            val parts = 1 shl folds
            p6q(m, "p6_t39", "folded_rect_sym", DifficultyLevel.HARD, "fr:$folds",
                "اگر کاغذی را $folds بار از وسط تا کنیم، چند لایه می‌شود؟", "{pow:2|$folds}",
                ChoiceBuilder.buildNumericChoices(parts, listOf(2, -2, 1, 4), r),
                listOf("با هر تا زدن تعداد لایه‌ها ۲ برابر می‌شود."), "$parts لایه.")
        }
        addT("p6_t40", "count_sym_word_letters", DifficultyLevel.HARD) { r ->
            val bank = listOf("ت" to "۱", "ش" to "۰", "م" to "۰", "ه" to "۱", "ح" to "۰", "ب" to "۰")
            val (ch, ans) = bank[r.nextInt(bank.size)]
            val shapes2 = listOf("لوزی" to "۲", "ذوزنقه متساوی‌الساقین" to "۱", "متوازی‌الاضلاع" to "۰", "مربع" to "۴")
            val (nm, sy) = shapes2[r.nextInt(shapes2.size)]
            p6q(m, "p6_t40", "count_sym_word_letters", DifficultyLevel.HARD, "csw:$nm:$ch",
                "تعداد محورهای تقارن $nm کدام است؟", null,
                ChoiceBuilder.buildChoices(sy, listOf("۰", "۱", "۲", "۳", "۴").filter { it != sy }.shuffled(r).take(3), r),
                listOf("$nm دقیقاً $sy محور تقارن دارد."), sy)
        }
    }
}
