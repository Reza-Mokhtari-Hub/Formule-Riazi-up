package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.LessonMiniCheck
import com.r.m.f.r.feature.learning.PracticeQuestion
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object StatisticsProbabilityContent {

    val module = EducationalModule(
        id = LearningModuleId.STATISTICS_PROBABILITY,
        title = "آمار و احتمال",
        description = "آموزش گام‌به‌گام گردآوری داده، جدول فراوانی، نمودارهای ستونی و دایره‌ای، میانگین، میانه، نما، دامنه تغییرات، فضای نمونه و احتمال نظری و تجربی.",
        topicCategory = "آمار و احتمال",
        educationalLevel = EducationalLevel.ELEMENTARY_AND_LOWER_SECONDARY,
        curriculumNote = "مناسب پایه‌های پنجم تا نهم (آمار توصیفی، نمایش داده‌ها و احتمال پایه).",
        keywords = listOf("آمار", "احتمال", "میانگین", "میانه", "نما", "مد", "فراوانی", "نمودار دایره‌ای", "نمودار ستونی", "فضای نمونه", "دامنه تغییرات", "تاس"),
        learningObjectives = listOf(
            "ساخت و خواندن جدول فراوانی، فراوانی نسبی، نمودار ستونی و نمودار دایره‌ای.",
            "محاسبه و مقایسه میانگین، میانه، نما و دامنه تغییرات برای داده‌های مختلف.",
            "یافتن میانگین وزن‌دار یا دادهٔ گمشده وقتی میانگین داده شده است.",
            "تشکیل فضای نمونه و مقایسهٔ احتمال نظری با احتمال تجربی در آزمایش‌های تصادفی."
        ),
        rememberNotes = listOf(
            "پیش از یافتن میانه، حتماً داده‌ها را از کوچک به بزرگ مرتب کنید.",
            "احتمال هر پیشامد همیشه عددی بین 0 و 1 (یا 0٪ تا 100٪) است.",
            "برای زاویه هر بخش نمودار دایره‌ای، فراوانی نسبی را در 360° ضرب کنید.",
            "مجموع احتمال رخ دادن و رخ ندادن یک پیشامد همیشه برابر 1 است."
        ),
        lessons = listOf(
            LessonItem(
                id = "sp_l1",
                title = "گردآوری داده و دسته‌بندی",
                explanation = "آمار با گردآوری داده‌ها از طریق پرسشنامه، مشاهده یا اندازه‌گیری آغاز می‌شود. داده‌ها ممکن است عددی (مثل قد و نمره) یا کیفی (مثل رنگ مورد علاقه) باشند و با دسته‌بندی منظم خواناتر می‌شوند.",
                formula = "n = n₁ + n₂ + … + nₖ",
                visual = VisualSpec.BarChartSpec(
                    bars = listOf("کتاب" to 8, "ورزش" to 12, "هنر" to 5),
                    label = "نتیجه یک نظرسنجی کلاسی"
                ),
                keyPoint = "تعداد کل داده‌ها همیشه برابر مجموع فراوانی همه دسته‌ها است.",
                gradeLabel = "پنجم",
                commonMistake = "شمردن یک پاسخ در دو دسته یا از قلم انداختن برخی داده‌های پرت در شمارش.",
                realLifeUse = "ثبت علایق دانش‌آموزان برای برنامه‌ریزی اردو یا فعالیت‌های ورزشی مدرسه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sp_l1_m1",
                        prompt = "کدام مورد یک دادهٔ عددی (کمّی) است؟",
                        options = listOf("تعداد کتاب‌های خوانده‌شده", "رنگ مورد علاقه", "نام فصل سال", "نوع میوه"),
                        correctOptionIndex = 0,
                        explanation = "تعداد کتاب‌ها با عدد اندازه‌گیری و جمع می‌شود؛ پس دادهٔ عددی است."
                    )
                )
            ),
            LessonItem(
                id = "sp_l2",
                title = "جدول فراوانی و چوب‌خط",
                explanation = "فراوانی هر داده یعنی تعداد دفعات تکرار آن. جدول فراوانی به ما کمک می‌کند بدون سردرگمی ببینیم هر مقدار چند بار تکرار شده و مجموع کل داده‌ها چند است.",
                formula = "Σ f = n",
                visual = VisualSpec.FrequencyTableSpec(
                    rows = listOf(
                        Triple("15", 3, 3),
                        Triple("18", 5, 8),
                        Triple("20", 2, 10)
                    ),
                    label = "جدول فراوانی نمرات ۱۰ دانش‌آموز"
                ),
                keyPoint = "ستون تجمعی از جمع تدریجی فراوانی‌ها از بالا به پایین ساخته می‌شود و در ردیف آخر برابر n است.",
                gradeLabel = "ششم",
                commonMistake = "نوشتن خود مقدار داده در ستون فراوانی به‌جای تعداد دفعات تکرار آن.",
                realLifeUse = "شمارش تعداد فروش هر سایز لباس در فروشگاه برای سفارش دوباره.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sp_l2_m1",
                        prompt = "اگر عدد 17 دقیقاً 4 بار در یک فهرست بیاید، فراوانی آن چند است؟",
                        options = listOf("4", "17", "21", "13"),
                        correctOptionIndex = 0,
                        explanation = "فراوانی یعنی تعداد تکرار؛ بنابراین فراوانی عدد 17 برابر 4 است."
                    )
                )
            ),
            LessonItem(
                id = "sp_l3",
                title = "فراوانی نسبی و درصد",
                explanation = "فراوانی نسبی نسبت فراوانی هر دسته به کل داده‌ها است. این نسبت را می‌توان به شکل کسر، اعشار یا درصد بیان کرد و برای مقایسه دو گروه با اندازه‌های متفاوت بسیار کاربردی است.",
                formula = "r = {frac:f|n}   ,   % = {frac:f|n} × 100",
                visual = VisualSpec.FrequencyTableSpec(
                    rows = listOf(
                        Triple("آبی", 6, 6),
                        Triple("سبز", 9, 15),
                        Triple("قرمز", 5, 20)
                    ),
                    label = "فراوانی نسبی رنگ‌ها از ۲۰ نفر"
                ),
                keyPoint = "مجموع فراوانی‌های نسبی همیشه برابر 1 (یا 100٪) است.",
                gradeLabel = "هفتم",
                commonMistake = "تقسیم فراوانی یک دسته بر فراوانی دستهٔ دیگر به‌جای تقسیم بر تعداد کل داده‌ها.",
                realLifeUse = "مقایسه درصد رضایت مشتریان دو شعبه که تعداد مشتری متفاوتی دارند.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sp_l3_m1",
                        prompt = "از بین 25 دانش‌آموز، 10 نفر دوچرخه‌سوارند. فراوانی نسبی آن‌ها چند درصد است؟",
                        options = listOf("40٪", "25٪", "10٪", "50٪"),
                        correctOptionIndex = 0,
                        explanation = "(10 ÷ 25) × 100 = 40٪."
                    )
                )
            ),
            LessonItem(
                id = "sp_l4",
                title = "نمودار ستونی و مقایسه دسته‌ها",
                explanation = "در نمودار ستونی، ارتفاع هر ستون متناسب با فراوانی آن دسته است. همه ستون‌ها عرض برابر و فاصله مساوی دارند تا مقایسه چشمی سریع و دقیق انجام شود.",
                formula = "n = f₁ + f₂ + f₃",
                visual = VisualSpec.BarChartSpec(
                    bars = listOf("شنبه" to 4, "یک‌شنبه" to 7, "دوشنبه" to 9, "سه‌شنبه" to 6),
                    label = "تعداد کتاب امانت‌گرفته‌شده در کتابخانه"
                ),
                keyPoint = "محور عمودی باید از صفر شروع شود تا اختلاف ارتفاع ستون‌ها واقعی بماند.",
                gradeLabel = "پنجم",
                commonMistake = "شروع محور عمودی از عددی غیر از صفر که باعث بزرگ‌نمایی اشتباه اختلاف‌ها می‌شود.",
                realLifeUse = "نمایش میزان بارندگی ماه‌های سال یا فروش هفتگی یک کتاب‌فروشی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sp_l4_m1",
                        prompt = "در نمودار ستونی بالا، مجموع کتاب‌های چهار روز چند تا است؟",
                        options = listOf("26", "24", "20", "28"),
                        correctOptionIndex = 0,
                        explanation = "4 + 7 + 9 + 6 = 26."
                    )
                )
            ),
            LessonItem(
                id = "sp_l5",
                title = "نمودار دایره‌ای و زاویه مرکزی",
                explanation = "نمودار دایره‌ای نشان می‌دهد هر بخش چه کسری از یک کل را تشکیل می‌دهد. چون کل دایره 360° است، زاویه هر بخش از ضرب فراوانی نسبی آن در 360° به دست می‌آید.",
                formula = "α = {frac:f|n} × 360°",
                visual = VisualSpec.PercentPieChartSpec(
                    slices = listOf("مسکن" to 40, "خوراک" to 30, "حمل‌ونقل" to 20, "سایر" to 10),
                    label = "تقسیم بودجه ماهانه یک خانواده"
                ),
                keyPoint = "مجموع زاویه‌های مرکزی همه بخش‌ها دقیقاً برابر 360° است.",
                gradeLabel = "هفتم",
                commonMistake = "قرار دادن خود درصد (مثلاً 25) به‌جای زاویه (90°) هنگام رسم بخش دایره.",
                realLifeUse = "نمایش سهم هر هزینه در بودجه ماهانه یا ترکیب منابع انرژی یک کشور.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sp_l5_m1",
                        prompt = "اگر بخشی 25٪ از کل نمودار دایره‌ای باشد، زاویه مرکزی آن چند درجه است؟",
                        options = listOf("90°", "25°", "60°", "180°"),
                        correctOptionIndex = 0,
                        explanation = "25٪ برابر یک‌چهارم است: 360° ÷ 4 = 90°."
                    )
                )
            ),
            LessonItem(
                id = "sp_l6",
                title = "میانگین (معدل داده‌ها)",
                explanation = "میانگین حاصل تقسیم مجموع داده‌ها بر تعداد آن‌ها است. میانگین نقطه تعادل داده‌ها را نشان می‌دهد و در صورت اضافه‌شدن یک مقدار ثابت به همه داده‌ها، دقیقاً همان مقدار زیاد می‌شود.",
                formula = "x̄ = {frac:x₁ + x₂ + … + xₙ|n}",
                visual = VisualSpec.BarChartSpec(
                    bars = listOf("داده ۱" to 10, "داده ۲" to 14, "داده ۳" to 18, "میانگین" to 14),
                    label = "میانگین نقطه تعادل داده‌ها"
                ),
                keyPoint = "اگر یک داده بسیار بزرگ یا بسیار کوچک (داده پرت) وجود داشته باشد، میانگین به‌شدت تغییر می‌کند.",
                gradeLabel = "ششم",
                commonMistake = "تقسیم مجموع داده‌ها بر تعداد دسته‌های مختلف به‌جای تعداد کل داده‌ها.",
                realLifeUse = "محاسبه معدل کارنامه تحصیلی یا میانگین مصرف روزانه برق خانه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sp_l6_m1",
                        prompt = "میانگین سه عدد 12، 15 و 18 کدام است؟",
                        options = listOf("15", "14", "16", "45"),
                        correctOptionIndex = 0,
                        explanation = "(12 + 15 + 18) ÷ 3 = 45 ÷ 3 = 15."
                    )
                )
            ),
            LessonItem(
                id = "sp_l7",
                title = "میانه (تعداد فرد و زوج)",
                explanation = "میانه عددی است که پس از مرتب‌سازی داده‌ها دقیقاً در وسط قرار می‌گیرد. اگر تعداد داده‌ها فرد باشد، داده وسط میانه است؛ اگر زوج باشد، میانگین دو داده وسط میانه می‌شود.",
                formula = "n زوج → {frac:a + b|2}",
                visual = VisualSpec.BarChartSpec(
                    bars = listOf("۱" to 4, "۲" to 7, "۳ (وسط)" to 9, "۴" to 12, "۵" to 15),
                    label = "داده‌های مرتب‌شده و مکان میانه"
                ),
                keyPoint = "میانه نسبت به داده‌های پرت بسیار مقاوم‌تر از میانگین است.",
                gradeLabel = "هشتم",
                commonMistake = "برداشتن عدد وسط بدون آنکه داده‌ها را از کوچک به بزرگ مرتب کرده باشیم.",
                realLifeUse = "گزارش «درآمد میانه» در اقتصاد، چون چند درآمد بسیار بالا آن را منحرف نمی‌کند.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sp_l7_m1",
                        prompt = "میانه داده‌های 12، 4، 8، 10 پس از مرتب‌سازی چیست؟",
                        options = listOf("9", "8", "10", "6"),
                        correctOptionIndex = 0,
                        explanation = "مرتب‌شده: 4، 8، 10، 12. میانگین دو عدد وسط = (8 + 10) ÷ 2 = 9."
                    )
                )
            ),
            LessonItem(
                id = "sp_l8",
                title = "نما (مد) و حالت‌های آن",
                explanation = "نما داده‌ای است که بیشترین فراوانی را دارد. یک مجموعه داده ممکن است یک نما، چند نما یا حتی هیچ نمایی نداشته باشد (وقتی همه داده‌ها با تکرار مساوی بیایند).",
                formula = "بیشترین فراوانی",
                visual = VisualSpec.BarChartSpec(
                    bars = listOf("12" to 2, "15" to 5, "18" to 2, "20" to 1),
                    label = "ستون بلندتر نشان‌دهنده نما (15) است"
                ),
                keyPoint = "برای داده‌های کیفی مثل «رنگ محبوب»، تنها شاخص قابل‌استفاده نما است.",
                gradeLabel = "هشتم",
                commonMistake = "گزارش‌دادن فراوانی نما (مثلاً 5 بار) به‌جای خود مقدار نما (عدد 15).",
                realLifeUse = "تشخیص پرفروش‌ترین سایز کفش برای شارژ بیشتر در انبار فروشگاه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sp_l8_m1",
                        prompt = "در داده‌های 3، 5، 7، 9، 11 وضعیت نما کدام است؟",
                        options = listOf("نما ندارد", "7", "3", "11"),
                        correctOptionIndex = 0,
                        explanation = "هیچ داده‌ای بیش از یک بار تکرار نشده است؛ پس نما ندارد."
                    )
                )
            ),
            LessonItem(
                id = "sp_l9",
                title = "دامنه تغییرات (پراکندگی)",
                explanation = "دامنه تغییرات اختلاف بیشترین و کمترین داده را اندازه می‌گیرد و یک معیار ساده برای سنجش پراکندگی داده‌ها است. هرچه دامنه کوچک‌تر باشد، داده‌ها به هم نزدیک‌ترند.",
                formula = "d = x₂ − x₁",
                visual = VisualSpec.IntegerNumberLineSpec(value = 6, highlightOpposite = true),
                keyPoint = "برای داده‌های دارای عدد منفی، تفریق کمترین داده با علامت آن انجام می‌شود.",
                gradeLabel = "هشتم",
                commonMistake = "تفریق اولین و آخرین داده فهرست نامرتب به‌جای کمترین و بیشترین داده.",
                realLifeUse = "بررسی اختلاف دمای کمینه و بیشینه یک شهر در طول شبانه‌روز.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sp_l9_m1",
                        prompt = "دامنه تغییرات دماهای −3، 1 و 8 درجه چند است؟",
                        options = listOf("11", "5", "9", "7"),
                        correctOptionIndex = 0,
                        explanation = "8 − (−3) = 8 + 3 = 11 درجه."
                    )
                )
            ),
            LessonItem(
                id = "sp_l10",
                title = "میانگین وزن‌دار و دادهٔ گمشده",
                explanation = "وقتی میانگین و تعداد داده‌ها را می‌دانیم، مجموع کل برابر حاصل‌ضرب میانگین در تعداد است. با کمک همین اصل می‌توان دادهٔ گمشده یا میانگین داده‌های دارای فراوانی را یافت.",
                formula = "S = n × x̄   ,   x̄ = {frac:f₁x₁ + f₂x₂|f₁ + f₂}",
                visual = VisualSpec.FrequencyTableSpec(
                    rows = listOf(
                        Triple("گروه الف", 4, 4),
                        Triple("گروه ب", 6, 10)
                    ),
                    label = "ترکیب دو گروه با تعداد نابرابر"
                ),
                keyPoint = "اگر دو کلاس تعداد دانش‌آموز متفاوتی داشته باشند، معدل کل برابر میانگین ساده دو معدل نیست.",
                gradeLabel = "نهم",
                commonMistake = "میانگین‌گرفتن ساده از دو میانگین بدون در نظر گرفتن تعداد داده‌های هر گروه.",
                realLifeUse = "محاسبه معدل دانشگاهی که هر درس ضریب (واحد) متفاوتی دارد.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sp_l10_m1",
                        prompt = "میانگین 4 عدد برابر 10 است. مجموع این 4 عدد چند است؟",
                        options = listOf("40", "14", "20", "2.5"),
                        correctOptionIndex = 0,
                        explanation = "مجموع = تعداد × میانگین = 4 × 10 = 40."
                    )
                )
            ),
            LessonItem(
                id = "sp_l11",
                title = "فضای نمونه و اصل شمارش",
                explanation = "مجموعهٔ تمام نتیجه های ممکن یک آزمایش تصادفی را فضای نمونه (S) می‌نامیم. وقتی چند انتخاب مستقل پشت سر هم داریم، با ضرب تعداد حالت‌ها کل حالت‌ها به دست می‌آید.",
                formula = "n(S) = m × k",
                visual = VisualSpec.BarChartSpec(
                    bars = listOf("۱ سکه" to 2, "۲ سکه" to 4, "۳ سکه" to 8, "۴ سکه" to 16),
                    label = "رشد تعداد حالت‌های فضای نمونه سکه‌ها"
                ),
                keyPoint = "برای n بار پرتاب سکه، تعداد حالت‌ها برابر {pow:2|n} است نه 2×n.",
                gradeLabel = "هشتم",
                commonMistake = "جمع‌کردن تعداد حالت‌ها در انتخاب‌های پیاپی به‌جای ضرب آن‌ها.",
                realLifeUse = "شمارش تعداد رمزهای ممکن با ارقام دلخواه یا ترکیب‌های لباس.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sp_l11_m1",
                        prompt = "با پرتاب هم‌زمان یک سکه و یک تاس، فضای نمونه چند عضو دارد؟",
                        options = listOf("12", "8", "6", "10"),
                        correctOptionIndex = 0,
                        explanation = "سکه 2 حالت و تاس 6 حالت دارد؛ پس 2 × 6 = 12."
                    )
                )
            ),
            LessonItem(
                id = "sp_l12",
                title = "احتمال نظری پیشامدها",
                explanation = "در آزمایشی که همه حالت‌های آن شانس برابر دارند، احتمال وقوع پیشامد A برابر است با نسبت تعداد حالت‌های مطلوب به تعداد کل حالت‌های فضای نمونه.",
                formula = "P(A) = {frac:n(A)|n(S)}",
                visual = VisualSpec.ProbabilitySpinnerSpec(
                    sectors = listOf("آبی" to 3, "صورتی" to 2, "زرد" to 1),
                    label = "گردونه ۶بخشی برای احتمال نظری"
                ),
                keyPoint = "نتیجه احتمال را معمولاً به‌صورت کسر ساده‌شده، عدد اعشاری یا درصد می‌نویسند.",
                gradeLabel = "هشتم",
                commonMistake = "تقسیم حالت‌های مطلوب بر حالت‌های نامطلوب به‌جای تقسیم بر کل حالت‌ها.",
                realLifeUse = "تخمین شانس برنده شدن در یک قرعه‌کشی عادلانه با تعداد مشخص بلیت.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sp_l12_m1",
                        prompt = "روی گردونه بالا (3 آبی، 2 صورتی، 1 زرد) احتمال توقف روی آبی کدام است؟",
                        options = listOf("{frac:1|2}", "{frac:1|3}", "{frac:2|3}", "{frac:1|6}"),
                        correctOptionIndex = 0,
                        explanation = "3 حالت مطلوب از 6 حالت کل داریم: 3/6 = 1/2."
                    )
                )
            ),
            LessonItem(
                id = "sp_l13",
                title = "احتمال تجربی و مقایسه با نظری",
                explanation = "وقتی آزمایشی را در عمل چندین بار انجام می‌دهیم، نسبت دفعات رخ دادن پیشامد به کل تکرارها «احتمال تجربی» است. با افزایش تعداد تکرارها، احتمال تجربی به احتمال نظری نزدیک‌تر می‌شود.",
                formula = "Pₜ = {frac:f|N}",
                visual = VisualSpec.BarChartSpec(
                    bars = listOf("۱۰ بار" to 70, "۵۰ بار" to 56, "۲۰۰ بار" to 52, "نظری" to 50),
                    label = "نزدیک‌شدن درصد شیر به ۵۰٪ با افزایش تکرار"
                ),
                keyPoint = "در تعداد تکرار کم ممکن است احتمال تجربی با نظری فاصله زیادی داشته باشد.",
                gradeLabel = "نهم",
                commonMistake = "تصور اینکه چون در ۴ پرتاب اول همه شیر آمده، در پرتاب پنجم حتماً خط می‌آید.",
                realLifeUse = "پیش‌بینی احتمال بارندگی یا کنترل کیفیت قطعات در یک کارخانه بر اساس نمونه‌گیری.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sp_l13_m1",
                        prompt = "تاسی 40 بار پرتاب شد و عدد 6 دقیقاً 10 بار آمد. احتمال تجربی آن کدام است؟",
                        options = listOf("{frac:1|4}", "{frac:1|6}", "{frac:1|2}", "{frac:1|10}"),
                        correctOptionIndex = 0,
                        explanation = "احتمال تجربی برابر 10/40 = 1/4 است (متفاوت از احتمال نظری 1/6)."
                    )
                )
            ),
            LessonItem(
                id = "sp_l14",
                title = "پیشامد متمم، حتمی و ناممکن",
                explanation = "پیشامد حتمی احتمال 1 و پیشامد ناممکن احتمال 0 دارد. احتمال عدم وقوع یک پیشامد (متمم آن) از تفریق احتمال وقوعش از عدد 1 به دست می‌آید.",
                formula = "P(A′) = 1 − P(A)",
                visual = VisualSpec.PercentageGridSpec(
                    percent = 30,
                    label = "وقوع ۳۰٪ و عدم وقوع (متمم) ۷۰٪"
                ),
                keyPoint = "گاهی محاسبهٔ احتمال متمم و کم‌کردن آن از 1 بسیار ساده‌تر از شمارش مستقیم است.",
                gradeLabel = "نهم",
                commonMistake = "دادن عدد منفی یا بزرگ‌تر از 1 به‌عنوان پاسخ یک احتمال.",
                realLifeUse = "محاسبه احتمال باریدن یا نباریدن باران در پیش‌بینی هواشناسی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sp_l14_m1",
                        prompt = "اگر احتمال بارش باران 35٪ باشد، احتمال نباریدن باران چند درصد است؟",
                        options = listOf("65٪", "35٪", "75٪", "55٪"),
                        correctOptionIndex = 0,
                        explanation = "100٪ − 35٪ = 65٪."
                    )
                )
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "sp_ex1",
                title = "مثال ۱: میانگین و دادهٔ گمشده",
                problem = "میانگین چهار نمره برابر 16 است. اگر سه نمره 14، 18 و 15 باشند، نمره چهارم چند است؟",
                steps = listOf(
                    "مجموع کل = 4 × 16 = 64.",
                    "مجموع سه نمره معلوم = 14 + 18 + 15 = 47.",
                    "نمره چهارم = 64 − 47 = 17."
                ),
                finalAnswer = "17"
            ),
            WorkedExample(
                id = "sp_ex2",
                title = "مثال ۲: میانه برای تعداد زوج",
                problem = "میانه داده‌های 19، 7، 11، 3، 15، 11 را پیدا کنید.",
                steps = listOf(
                    "ابتدا داده‌ها را مرتب می‌کنیم: 3، 7، 11، 11، 15، 19.",
                    "تعداد 6 (زوج) است؛ دو عدد وسط 11 و 11 هستند.",
                    "میانگین دو عدد وسط = (11 + 11) ÷ 2 = 11."
                ),
                finalAnswer = "11"
            ),
            WorkedExample(
                id = "sp_ex3",
                title = "مثال ۳: زاویه مرکزی در نمودار دایره‌ای",
                problem = "در کلاس 36نفری، 9 نفر عضو تیم والیبال هستند. زاویه بخش والیبال در نمودار دایره‌ای چقدر است؟",
                steps = listOf(
                    "فراوانی نسبی = 9/36 = 1/4.",
                    "زاویه مرکزی = (1/4) × 360° = 90°."
                ),
                finalAnswer = "90°",
                visual = VisualSpec.PercentPieChartSpec(
                    slices = listOf("والیبال" to 25, "سایر رشته‌ها" to 75),
                    label = "سهم تیم والیبال از کل کلاس"
                )
            ),
            WorkedExample(
                id = "sp_ex4",
                title = "مثال ۴: جدول فراوانی و نسبی",
                problem = "در یک آزمون 20نفره، 6 نفر نمره 20 گرفتند. فراوانی نسبی آن‌ها را به‌صورت درصد بیابید.",
                steps = listOf(
                    "فراوانی نسبی کسری = 6/20 = 3/10.",
                    "تبدیل به درصد = 0.3 × 100 = 30٪."
                ),
                finalAnswer = "30٪",
                visual = VisualSpec.FrequencyTableSpec(
                    rows = listOf(Triple("نمره 20", 6, 6), Triple("سایر نمرات", 14, 20)),
                    label = "توزیع نمرات 20نفره"
                )
            ),
            WorkedExample(
                id = "sp_ex5",
                title = "مثال ۵: میانگین وزن‌دار",
                problem = "معدل 10 دانش‌آموز اول 15 و معدل 15 دانش‌آموز دوم 18 است. معدل کل 25 نفر را بیابید.",
                steps = listOf(
                    "مجموع گروه اول = 10 × 15 = 150.",
                    "مجموع گروه دوم = 15 × 18 = 270.",
                    "معدل کل = (150 + 270) ÷ 25 = 420 ÷ 25 = 16.8."
                ),
                finalAnswer = "16.8"
            ),
            WorkedExample(
                id = "sp_ex6",
                title = "مثال ۶: دامنه تغییرات با عدد منفی",
                problem = "دمای پنج شهر برابر 4−، 0، 7، 2− و 11 درجه است. دامنه تغییرات چند است؟",
                steps = listOf(
                    "کمترین داده = 4− و بیشترین داده = 11.",
                    "دامنه تغییرات = 11 − (−4) = 15."
                ),
                finalAnswer = "15"
            ),
            WorkedExample(
                id = "sp_ex7",
                title = "مثال ۷: احتمال نظری روی گردونه",
                problem = "گردونه‌ای 8 قسمت برابر دارد که 3 قسمت آن سبز است. احتمال سبز نیامدن چیست؟",
                steps = listOf(
                    "احتمال سبز = 3/8.",
                    "احتمال متمم (سبز نیامدن) = 1 − 3/8 = 5/8."
                ),
                finalAnswer = "{frac:5|8}",
                visual = VisualSpec.ProbabilitySpinnerSpec(
                    sectors = listOf("سبز" to 3, "غیرسبز" to 5),
                    label = "احتمال متمم روی گردونه"
                )
            ),
            WorkedExample(
                id = "sp_ex8",
                title = "مثال ۸: فضای نمونه و مقایسه احتمال",
                problem = "در پرتاب دو سکه، احتمال آنکه دقیقاً یک سکه «شیر» بیاید کدام است؟",
                steps = listOf(
                    "فضای نمونه 4 حالت دارد: (ش،ش)، (ش،خ)، (خ،ش)، (خ،خ).",
                    "حالت‌های مطلوب 2 تا هستند: (ش،خ) و (خ،ش).",
                    "احتمال = 2/4 = 1/2."
                ),
                finalAnswer = "{frac:1|2}"
            )
        ),
        questions = listOf(
            PracticeQuestion(
                id = "sp_q1",
                prompt = "میانگین چهار عدد 6، 8، 10 و 12 چند است؟",
                options = listOf("9", "8", "10", "36"),
                correctOptionIndex = 0,
                explanation = "(6 + 8 + 10 + 12) ÷ 4 = 36 ÷ 4 = 9."
            ),
            PracticeQuestion(
                id = "sp_q2",
                prompt = "در پرتاب یک تاس سالم، احتمال آمدن عددی زوج کدام است؟",
                options = listOf("{frac:1|2}", "{frac:1|3}", "{frac:2|3}", "{frac:1|6}"),
                correctOptionIndex = 0,
                explanation = "3 عدد زوج از 6 حالت ممکن داریم: 3/6 = 1/2."
            )
        )
    )
}
