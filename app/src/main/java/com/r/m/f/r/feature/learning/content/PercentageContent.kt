package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.LessonMiniCheck
import com.r.m.f.r.feature.learning.PracticeQuestion
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object PercentageContent {
    val module = EducationalModule(
        id = LearningModuleId.PERCENTAGE,
        title = "درصد",
        description = "مفهوم درصد، تبدیل با کسر و اعشار، درصد از مقدار، پیداکردن کل، تخفیف، مالیات و سود، درصد تغییر، درصد دوباره و نمودار دایره‌ای.",
        topicCategory = "نسبت و درصد",
        educationalLevel = EducationalLevel.ELEMENTARY_AND_LOWER_SECONDARY,
        curriculumNote = "درصد در دوره دبستان با شبکهٔ صدتایی و تخفیف معرفی می‌شود و در متوسطه اول با سود، مالیات، درصد تغییر و نمودار دایره‌ای تکمیل می‌گردد.",
        keywords = listOf("درصد", "تخفیف", "مالیات", "سود", "افزایش درصدی", "کاهش درصدی", "درصد تغییر", "درصد دوباره", "نمودار دایره‌ای", "پیداکردن کل"),
        learningObjectives = listOf(
            "تبدیل روان بین درصد، کسر ساده و عدد اعشاری",
            "محاسبهٔ درصد از یک مقدار و یافتن کل از روی درصد",
            "حل مسئله‌های تخفیف، مالیات، سود و درصد تغییر",
            "تحلیل درصد دوباره (تغییرات متوالی) و رسم نمودار دایره‌ای"
        ),
        rememberNotes = listOf(
            "درصد (٪) همیشه یعنی «از هر ۱۰۰ تا»؛ بنابراین ۲۵٪ = ۱/۴ = ۰/۲۵.",
            "در درصد دوباره (مثلاً ۱۰٪ افزایش و سپس ۱۰٪ کاهش)، تغییر دوم روی مقدار جدید حساب می‌شود و به عدد اولیه برنمی‌گردد.",
            "در نمودار دایره‌ای، هر ۱ درصد برابر ۳/۶ درجه است و کل دایره ۳۶۰ درجه (۱۰۰٪) می‌شود."
        ),
        lessons = listOf(
            LessonItem(
                id = "pct_1",
                title = "۱. مفهوم درصد",
                explanation = "واژهٔ «درصد» یعنی «به ازای هر ۱۰۰». اگر یک مربع را به ۱۰۰ خانه مساوی تقسیم کنیم و ۲۵ خانه آن را رنگ بزنیم، ۲۵ درصد از شکل رنگ شده است.",
                formula = "25% = {frac:25|100}",
                visual = VisualSpec.PercentageGridSpec(25, "۲۵ خانه از ۱۰۰ خانه = ۲۵٪"),
                keyPoint = "۱۰۰٪ یعنی تمام کل، ۵۰٪ نصف و ۰٪ هیچ.",
                gradeLabel = "پایهٔ پنجم",
                commonMistake = "خواندن ۲۵٪ به‌عنوان عدد ۲۵ به‌جای ۲۵ صدم (۰/۲۵).",
                realLifeUse = "نشان‌دادن شارژ باتری گوشی یا پیشرفت دانلود فایل.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "pct_1_mc1",
                        prompt = "اگر ۶۰ خانه از جدول صدتایی رنگی باشد، چند درصد سفید مانده است؟",
                        options = listOf("40%", "50%", "60%", "100%"),
                        correctOptionIndex = 0,
                        explanation = "۱۰۰ − ۶۰ = ۴۰ خانه یعنی ۴۰٪."
                    )
                )
            ),
            LessonItem(
                id = "pct_2",
                title = "۲. تبدیل درصد به کسر ساده",
                explanation = "هر درصد در واقع یک کسر با مخرج ۱۰۰ است. پس از نوشتن کسر با مخرج ۱۰۰، صورت و مخرج را بر ب.م.م تقسیم و ساده می‌کنیم.",
                formula = "50% = {frac:50|100} = {frac:1|2}",
                visual = VisualSpec.PercentageGridSpec(50, "۵۰٪ = نصف کل = ۱/۲"),
                keyPoint = "درصدهای معروف: ۲۵٪ = ۱/۴، ۲۰٪ = ۱/۵، ۱۰٪ = ۱/۱۰، ۷۵٪ = ۳/۴.",
                gradeLabel = "پایهٔ پنجم",
                commonMistake = "رها کردن کسر به‌صورت ساده‌نشده وقتی سؤال ساده‌ترین شکل را خواسته است.",
                realLifeUse = "تبدیل تخفیف ۲۵ درصدی به مفهوم سادهٔ «یک‌چهارم قیمت».",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "pct_2_mc1",
                        prompt = "ساده‌ترین کسر معادل ۲۰٪ کدام است؟",
                        options = listOf("1/2", "1/4", "1/5", "2/5"),
                        correctOptionIndex = 2,
                        explanation = "۲۰/۱۰۰ با تقسیم صورت و مخرج بر ۲۰ برابر ۱/۵ می‌شود."
                    )
                )
            ),
            LessonItem(
                id = "pct_3",
                title = "۳. تبدیل درصد به عدد اعشاری",
                explanation = "برای تبدیل درصد به اعشار، آن را بر ۱۰۰ تقسیم می‌کنیم؛ یعنی ممیز دو خانه به سمت چپ حرکت می‌کند.",
                formula = "35% = {frac:35|100} = 0.35  ،  8% = 0.08",
                visual = VisualSpec.PercentageGridSpec(35, "۳۵٪ = ۰/۳۵"),
                keyPoint = "برای درصدهای تک‌رقمی مثل ۸٪، گذاشتن صفر بعد از ممیز ضروری است (۰/۰۸).",
                gradeLabel = "پایهٔ ششم",
                commonMistake = "نوشتن ۸٪ به‌صورت ۰/۸ که در واقع ۸۰٪ است.",
                realLifeUse = "استفاده از ضریب اعشاری هنگام محاسبهٔ سریع با ماشین‌حساب.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "pct_3_mc1",
                        prompt = "معادل اعشاری ۵٪ کدام است؟",
                        options = listOf("0.5", "0.05", "0.005", "5.0"),
                        correctOptionIndex = 1,
                        explanation = "۵ ÷ ۱۰۰ = ۰/۰۵."
                    )
                )
            ),
            LessonItem(
                id = "pct_4",
                title = "۴. تبدیل کسر به درصد",
                explanation = "اگر بتوانیم مخرج کسر را به ۱۰۰ برسانیم، صورت جدید همان درصد است؛ در غیر این صورت، کسر را در ۱۰۰ ضرب می‌کنیم.",
                formula = "{frac:3|5} = {frac:3 × 20|5 × 20} = {frac:60|100} = 60%",
                visual = VisualSpec.PercentageGridSpec(60, "۳/۵ = ۶۰٪"),
                keyPoint = "برای تبدیل نمره از ۲۰ به درصد کافی است نمره را در ۵ ضرب کنیم.",
                gradeLabel = "پایهٔ ششم",
                commonMistake = "نوشتن صورت کسر به‌عنوان درصد بدون رساندن مخرج به ۱۰۰.",
                realLifeUse = "تبدیل نمرهٔ آزمون (مثل ۱۶ از ۲۰) به درصد قبولی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "pct_4_mc1",
                        prompt = "کسر ۳/۴ معادل چند درصد است؟",
                        options = listOf("34%", "60%", "75%", "80%"),
                        correctOptionIndex = 2,
                        explanation = "۳/۴ × ۱۰۰ = ۷۵٪."
                    )
                )
            ),
            LessonItem(
                id = "pct_5",
                title = "۵. تبدیل اعشار به درصد",
                explanation = "برای تبدیل عدد اعشاری به درصد، آن را در ۱۰۰ ضرب می‌کنیم؛ یعنی ممیز دو خانه به سمت راست منتقل می‌شود.",
                formula = "0.6 = 0.6 × 100 = 60%  ،  0.04 = 4%",
                visual = VisualSpec.PercentageGridSpec(60, "۰/۶ = ۰/۶۰ = ۶۰٪"),
                keyPoint = "اگر بعد از ممیز فقط یک رقم باشد، قبل از حرکت دو خانه یک صفر اضافه می‌کنیم.",
                gradeLabel = "پایهٔ ششم",
                commonMistake = "نوشتن ۰/۶ برابر ۶٪ به‌جای ۶۰٪.",
                realLifeUse = "تبدیل نرخ‌های اعشاری بانکی و آماری به درصد قابل فهم.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "pct_5_mc1",
                        prompt = "عدد اعشاری ۰/۰۹ چند درصد است؟",
                        options = listOf("0.9%", "9%", "90%", "900%"),
                        correctOptionIndex = 1,
                        explanation = "۰/۰۹ × ۱۰۰ = ۹٪."
                    )
                )
            ),
            LessonItem(
                id = "pct_6",
                title = "۶. درصد از یک مقدار و میان‌برهای ذهنی",
                explanation = "برای یافتن P درصد از یک عدد، آن عدد را در P ضرب و بر ۱۰۰ تقسیم می‌کنیم. ۱۰٪ یعنی تقسیم بر ۱۰، ۲۵٪ تقسیم بر ۴ و ۵۰٪ نصف عدد است.",
                formula = "20% × 150 = {frac:20 × 150|100} = 30",
                visual = VisualSpec.PercentageGridSpec(20, "۲۰٪ یعنی یک‌پنجم مقدار کل"),
                keyPoint = "برای یافتن ۱۵٪ به‌صورت ذهنی، ۱۰٪ را با نصف آن (۵٪) جمع کن.",
                gradeLabel = "پایهٔ ششم",
                commonMistake = "جمع‌کردن عدد درصد با مقدار کل به‌جای ضرب در آن.",
                realLifeUse = "محاسبهٔ سریع انعام، تخفیف فروشگاه یا سهم پس‌انداز ماهانه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "pct_6_mc1",
                        prompt = "۲۵٪ از ۱۲۰ برابر چند است؟",
                        options = listOf("25", "30", "40", "60"),
                        correctOptionIndex = 1,
                        explanation = "۲۵٪ یک‌چهارم است؛ ۱۲۰ ÷ ۴ = ۳۰."
                    )
                )
            ),
            LessonItem(
                id = "pct_7",
                title = "۷. درصد یک مقدار نسبت به کل",
                explanation = "برای فهمیدن اینکه یک بخش چند درصد از کل را تشکیل می‌دهد، کسر جزء بر کل را می‌نویسیم و در ۱۰۰٪ ضرب می‌کنیم.",
                formula = "درصد = {frac:مقدار جزء|مقدار کل} × 100%",
                visual = VisualSpec.PercentageGridSpec(75, "۷۵٪ یعنی سه چهارم از کل"),
                keyPoint = "مقدار کل همیشه در مخرج قرار می‌گیرد.",
                gradeLabel = "پایهٔ ششم",
                commonMistake = "قراردادن جزء در مخرج به‌جای کل.",
                realLifeUse = "محاسبهٔ درصد پاسخ‌های درست در آزمون یا حضور دانش‌آموزان در کلاس.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "pct_7_mc1",
                        prompt = "عدد ۱۸ چند درصد از ۶۰ است؟",
                        options = listOf("20%", "25%", "30%", "35%"),
                        correctOptionIndex = 2,
                        explanation = "(۱۸ ÷ ۶۰) × ۱۰۰٪ = ۳۰٪."
                    )
                )
            ),
            LessonItem(
                id = "pct_8",
                title = "۸. پیداکردن کل از روی درصد",
                explanation = "وقتی مقدار یک بخش و درصد آن را داریم، برای یافتن کل، مقدار جزء را بر درصد تقسیم کرده و در ۱۰۰ ضرب می‌کنیم.",
                formula = "کل = {frac:مقدار جزء × 100|درصد}",
                visual = VisualSpec.PercentChangeBarSpec(oldValue = 20, newValue = 100, label = "اگر ۲۰ معادل ۲۰٪ باشد، کل برابر ۱۰۰ است"),
                keyPoint = "همیشه پاسخ را چک کن: آیا P٪ از کل به‌دست‌آمده برابر جزء است؟",
                gradeLabel = "پایهٔ هفتم",
                commonMistake = "گرفتن P درصد از مقدار جزء به‌جای تقسیم بر P/۱۰۰.",
                realLifeUse = "یافتن تعداد کل کتاب‌های کتابخانه وقتی می‌دانیم ۳۰٪ آن ۱۲۰ جلد است.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "pct_8_mc1",
                        prompt = "اگر ۲۰٪ یک عدد برابر ۱۵ باشد، خود عدد کدام است؟",
                        options = listOf("45", "60", "75", "90"),
                        correctOptionIndex = 2,
                        explanation = "کل = (۱۵ × ۱۰۰) ÷ ۲۰ = ۷۵."
                    )
                )
            ),
            LessonItem(
                id = "pct_9",
                title = "۹. تخفیف و قیمت نهایی",
                explanation = "در تخفیف (کاهش درصدی)، ابتدا مقدار تخفیف را حساب می‌کنیم و از قیمت اولیه کم می‌کنیم؛ یا مستقیم در (۱۰۰٪ − درصد تخفیف) ضرب می‌کنیم.",
                formula = "قیمت نهایی = پایه − {frac:پایه × P|100} = پایه × {frac:100 − P|100}",
                visual = VisualSpec.PercentChangeBarSpec(200, 160, "مثال: ۲۰٪ تخفیف روی ۲۰۰ هزار تومان"),
                keyPoint = "تخفیف ۲۰٪ یعنی فقط ۸۰٪ قیمت اصلی پرداخت می‌شود.",
                gradeLabel = "پایهٔ ششم",
                commonMistake = "ارائهٔ مقدار تخفیف (۴۰) به‌جای قیمت نهایی (۱۶۰).",
                realLifeUse = "خرید در حراجی‌ها و مقایسهٔ تخفیف فروشگاه‌های مختلف.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "pct_9_mc1",
                        prompt = "کفشی با قیمت ۱۰۰ هزار تومان و ۱۵٪ تخفیف، چند هزار تومان می‌شود؟",
                        options = listOf("15", "75", "85", "115"),
                        correctOptionIndex = 2,
                        explanation = "۱۰۰ − ۱۵ = ۸۵ هزار تومان."
                    )
                )
            ),
            LessonItem(
                id = "pct_10",
                title = "۱۰. مالیات و سود (افزایش درصدی)",
                explanation = "مالیات و سود هر دو افزایش درصدی هستند؛ مقدار درصد را روی قیمت پایه حساب کرده و به آن اضافه می‌کنیم.",
                formula = "مبلغ نهایی = پایه + {frac:پایه × P|100} = پایه × {frac:100 + P|100}",
                visual = VisualSpec.PercentChangeBarSpec(100, 110, "مثال: ۱۰٪ مالیات روی ۱۰۰ هزار تومان"),
                keyPoint = "مالیات ۱۰٪ یعنی پرداخت ۱۱۰٪ مبلغ فاکتور.",
                gradeLabel = "پایهٔ هفتم",
                commonMistake = "کم‌کردن مالیات به‌جای جمع‌زدن آن با مبلغ فاکتور.",
                realLifeUse = "خواندن فاکتور خرید با مالیات بر ارزش افزوده و حساب سود فروش.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "pct_10_mc1",
                        prompt = "جنسی ۲۰۰ هزار تومان خریداری شده و با ۲۵٪ سود فروخته می‌شود. قیمت فروش چقدر است؟",
                        options = listOf("225", "240", "250", "275"),
                        correctOptionIndex = 2,
                        explanation = "۲۵٪ از ۲۰۰ برابر ۵۰ است؛ قیمت فروش ۲۰۰ + ۵۰ = ۲۵۰."
                    )
                )
            ),
            LessonItem(
                id = "pct_11",
                title = "۱۱. درصد تغییر (افزایش و کاهش)",
                explanation = "برای یافتن درصد تغییر، مقدار اختلاف (جدید منهای قدیم) را بر مقدار «اولیه» تقسیم و در ۱۰۰٪ ضرب می‌کنیم.",
                formula = "درصد تغییر = {frac:جدید − اولیه|اولیه} × 100%",
                visual = VisualSpec.PercentChangeBarSpec(40, 50, "رشد از ۴۰ به ۵۰ = +۲۵٪"),
                keyPoint = "در مخرج همیشه مقدار اولیه (قبل از تغییر) قرار می‌گیرد.",
                gradeLabel = "پایهٔ هفتم",
                commonMistake = "تقسیم اختلاف بر مقدار نهایی به‌جای مقدار اولیه.",
                realLifeUse = "سنجش میزان رشد نمرات، تغییرات قیمت و رشد جمعیت.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "pct_11_mc1",
                        prompt = "اگر قیمتی از ۵۰ به ۶۰ برسد، چند درصد افزایش داشته است؟",
                        options = listOf("10%", "16%", "20%", "25%"),
                        correctOptionIndex = 2,
                        explanation = "(۶۰ − ۵۰) ÷ ۵۰ × ۱۰۰٪ = ۲۰٪."
                    )
                )
            ),
            LessonItem(
                id = "pct_12",
                title = "۱۲. درصد دوباره (تغییرات متوالی)",
                explanation = "اگر عددی دو بار پشت سر هم درصد بگیرد (مثلاً تخفیف دوباره یا افزایش و سپس کاهش)، درصد دوم حتماً روی «مقدار جدید» اعمال می‌شود نه مقدار اولیه.",
                formula = "مقدار نهایی = پایه × {frac:100 + a|100} × {frac:100 − b|100}",
                visual = VisualSpec.PercentChangeBarSpec(100, 99, "ابتدا +۱۰٪ (۱۱۰)، سپس −۱۰٪ (۹۹)"),
                keyPoint = "افزایش ۱۰٪ و سپس کاهش ۱۰٪ باعث کاهش خالص ۱٪ می‌شود (۱۰۰ → ۱۱۰ → ۹۹).",
                gradeLabel = "پایهٔ هشتم",
                commonMistake = "جمع و تفریق سادهٔ دو درصد (+۱۰٪ − ۱۰٪ = ۰٪).",
                realLifeUse = "تخفیف‌های ترکیبی فروشگاه‌ها (مثل ۲۰٪ تخفیف روی کالای حراج‌شده).",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "pct_12_mc1",
                        prompt = "قیمت ۱۰۰ ابتدا ۲۰٪ افزایش و سپس ۲۰٪ کاهش می‌یابد. قیمت نهایی چند است؟",
                        options = listOf("92", "96", "100", "104"),
                        correctOptionIndex = 1,
                        explanation = "۱۰۰ → ۱۲۰ → ۱۲۰ − ۲۴ = ۹۶."
                    )
                )
            ),
            LessonItem(
                id = "pct_13",
                title = "۱۳. نمودار دایره‌ای و زاویه مرکزی",
                explanation = "در نمودار دایره‌ای، کل دایره ۳۶۰ درجه و معادل ۱۰۰٪ است. بنابراین برای تبدیل هر درصد به زاویه مرکزی قطاع، آن را در ۳/۶ ضرب می‌کنیم.",
                formula = "زاویه قطاع = {frac:درصد|100} × 360° = درصد × 3.6°",
                visual = VisualSpec.PercentPieChartSpec(
                    slices = listOf("ورزش" to 40, "مطالعه" to 35, "هنر" to 25),
                    label = "توزیع علاقه‌مندی دانش‌آموزان (مجموع ۱۰۰٪)"
                ),
                keyPoint = "۵۰٪ برابر نیم‌دایره (۱۸۰°) و ۲۵٪ برابر ربع‌دایره (۹۰°) است.",
                gradeLabel = "پایهٔ هفتم",
                commonMistake = "نوشتن همان عدد درصد به‌جای زاویه بر حسب درجه.",
                realLifeUse = "نمایش سهم هزینه‌های خانواده یا نتایج نظرسنجی در گزارش‌ها.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "pct_13_mc1",
                        prompt = "زاویه مرکزی قطاع مربوط به ۲۵٪ در نمودار دایره‌ای چند درجه است؟",
                        options = listOf("45°", "72°", "90°", "120°"),
                        correctOptionIndex = 2,
                        explanation = "۲۵ × ۳/۶ = ۹۰ درجه (ربع دایره)."
                    )
                )
            ),
            LessonItem(
                id = "pct_14",
                title = "۱۴. قیمت قبل از تخفیف و درصدهای بالای ۱۰۰٪",
                explanation = "اگر قیمت بعد از P٪ تخفیف را داشته باشیم، آن مبلغ برابر (۱۰۰ − P)٪ قیمت اولیه است. همچنین درصد بالای ۱۰۰٪ مقداری بزرگ‌تر از کل اولیه را نشان می‌دهد.",
                formula = "قیمت اولیه = {frac:قیمت پرداختی × 100|100 − P}",
                visual = VisualSpec.PercentChangeBarSpec(80, 100, "پس از ۲۰٪ تخفیف: ۸۰ معادل ۸۰٪ قیمت اولیه است"),
                keyPoint = "برای بازگشت از قیمت تخفیف‌خورده به قیمت اصلی، درصد را روی قیمت پرداختی اضافه نکن.",
                gradeLabel = "پایهٔ هشتم",
                commonMistake = "جمع‌زدن ۲۰٪ از قیمت نهایی برای رسیدن به قیمت اصلی.",
                realLifeUse = "بررسی صحت قیمت اولیه روی برچسب حراج و مقایسهٔ فروش بیش از هدف.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "pct_14_mc1",
                        prompt = "کالایی پس از ۲۰٪ تخفیف به قیمت ۸۰ هزار تومان فروخته شد. قیمت اولیه چند بوده است؟",
                        options = listOf("96", "100", "104", "120"),
                        correctOptionIndex = 1,
                        explanation = "۸۰ معادل ۸۰٪ قیمت اولیه است؛ پس قیمت اولیه ۱۰۰ هزار تومان بوده است."
                    )
                )
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "pct_ex_1",
                title = "تبدیل کسر به درصد",
                problem = "کسر ۲/۵ چند درصد است؟",
                steps = listOf(
                    "مخرج ۵ را برای رسیدن به ۱۰۰ در ۲۰ ضرب می‌کنیم.",
                    "(۲ × ۲۰) / (۵ × ۲۰) = ۴۰/۱۰۰ = ۴۰٪."
                ),
                finalAnswer = "40%",
                visual = VisualSpec.PercentageGridSpec(40, "۴۰٪ از کل")
            ),
            WorkedExample(
                id = "pct_ex_2",
                title = "محاسبه درصد یک عدد",
                problem = "۲۵٪ از ۸۰ چقدر است؟",
                steps = listOf(
                    "۲۵٪ = ۱/۴.",
                    "مقدار: ۸۰ ÷ ۴ = ۲۰."
                ),
                finalAnswer = "20"
            ),
            WorkedExample(
                id = "pct_ex_3",
                title = "تخفیف (کاهش درصدی)",
                problem = "کتابی ۱۲۰ هزار تومان قیمت دارد و ۱۰٪ تخفیف می‌خورد. قیمت نهایی چقدر است؟",
                steps = listOf(
                    "مقدار تخفیف: ۱۰٪ از ۱۲۰ = ۱۲ هزار تومان.",
                    "قیمت نهایی: ۱۲۰ − ۱۲ = ۱۰۸ هزار تومان."
                ),
                finalAnswer = "108",
                visual = VisualSpec.PercentChangeBarSpec(120, 108)
            ),
            WorkedExample(
                id = "pct_ex_4",
                title = "مالیات (افزایش درصدی)",
                problem = "مبلغ فاکتور ۲۰۰ هزار تومان است و ۱۰٪ مالیات اضافه می‌شود. مبلغ نهایی چند است؟",
                steps = listOf(
                    "مالیات: ۱۰٪ از ۲۰۰ = ۲۰ هزار تومان.",
                    "مبلغ نهایی: ۲۰۰ + ۲۰ = ۲۲۰ هزار تومان."
                ),
                finalAnswer = "220"
            ),
            WorkedExample(
                id = "pct_ex_5",
                title = "پیداکردن کل از روی درصد",
                problem = "اگر ۲۵٪ یک عدد برابر ۳۰ باشد، کل عدد کدام است؟",
                steps = listOf(
                    "۲۵٪ یعنی یک‌چهارم کل.",
                    "کل = (۳۰ × ۱۰۰) ÷ ۲۵ = ۱۲۰."
                ),
                finalAnswer = "120"
            ),
            WorkedExample(
                id = "pct_ex_6",
                title = "درصد تغییر",
                problem = "تعداد کتاب‌های کتابخانه از ۸۰ به ۱۰۰ جلد رسیده است. رشد چند درصد است؟",
                steps = listOf(
                    "میزان رشد: ۱۰۰ − ۸۰ = ۲۰ جلد.",
                    "درصد رشد: (۲۰ ÷ ۸۰) × ۱۰۰٪ = ۲۵٪."
                ),
                finalAnswer = "25%"
            ),
            WorkedExample(
                id = "pct_ex_7",
                title = "درصد دوباره (تغییر متوالی)",
                problem = "قیمت ۱۰۰ هزار تومانی ابتدا ۲۰٪ افزایش و سپس ۱۰٪ کاهش می‌یابد. قیمت نهایی چند است؟",
                steps = listOf(
                    "بعد از افزایش ۲۰٪: ۱۰۰ + ۲۰ = ۱۲۰.",
                    "کاهش ۱۰٪ از ۱۲۰ برابر ۱۲ است.",
                    "قیمت نهایی: ۱۲۰ − ۱۲ = ۱۰۸ هزار تومان."
                ),
                finalAnswer = "108"
            ),
            WorkedExample(
                id = "pct_ex_8",
                title = "زاویه در نمودار دایره‌ای",
                problem = "سهم ورزش در نمودار دایره‌ای ۴۰٪ است. زاویه مرکزی این بخش چند درجه است؟",
                steps = listOf(
                    "هر ۱٪ معادل ۳/۶ درجه است.",
                    "زاویه = ۴۰ × ۳/۶ = ۱۴۴ درجه."
                ),
                finalAnswer = "144°",
                visual = VisualSpec.PercentPieChartSpec(listOf("ورزش" to 40, "سایر" to 60))
            )
        ),
        questions = listOf(
            PracticeQuestion(
                id = "pct_q_1",
                prompt = "کسر ساده معادل ۲۵٪ کدام است؟",
                mathExpression = "25%",
                options = listOf("1/2", "1/4", "1/5", "2/5"),
                correctOptionIndex = 1,
                explanation = "۲۵٪ برابر ۲۵/۱۰۰ است که به کسر ۱/۴ ساده می‌شود."
            ),
            PracticeQuestion(
                id = "pct_q_2",
                prompt = "عدد اعشاری ۰/۷ چند درصد است؟",
                mathExpression = "0.7",
                options = listOf("7%", "70%", "0.7%", "17%"),
                correctOptionIndex = 1,
                explanation = "۰/۷ × ۱۰۰ = ۷۰٪."
            ),
            PracticeQuestion(
                id = "pct_q_3",
                prompt = "۲۰٪ از عدد ۲۰۰ برابر چند است؟",
                mathExpression = "20% × 200",
                options = listOf("20", "40", "50", "80"),
                correctOptionIndex = 1,
                explanation = "(۲۰ × ۲۰۰) ÷ ۱۰۰ = ۴۰."
            ),
            PracticeQuestion(
                id = "pct_q_4",
                prompt = "دانش‌آموزی ۱۵ نمره از ۲۰ گرفته است. نمره او چند درصد است؟",
                mathExpression = "{frac:15|20}",
                options = listOf("65%", "70%", "75%", "80%"),
                correctOptionIndex = 2,
                explanation = "۱۵/۲۰ = ۷۵/۱۰۰ = ۷۵٪."
            ),
            PracticeQuestion(
                id = "pct_q_5",
                prompt = "کالایی به قیمت ۱۰۰ هزار تومان با ۱۵٪ تخفیف، چند هزار تومان فروخته می‌شود؟",
                mathExpression = "100 − 15%",
                options = listOf("75", "85", "90", "115"),
                correctOptionIndex = 1,
                explanation = "۱۰۰ − ۱۵ = ۸۵ هزار تومان."
            ),
            PracticeQuestion(
                id = "pct_q_6",
                prompt = "اگر عدد ۶۰ به میزان ۵۰٪ افزایش یابد، به چه عددی می‌رسد؟",
                mathExpression = "60 + 50%",
                options = listOf("75", "80", "90", "110"),
                correctOptionIndex = 2,
                explanation = "۵۰٪ از ۶۰ برابر ۳۰ است؛ ۶۰ + ۳۰ = ۹۰."
            )
        )
    )
}
