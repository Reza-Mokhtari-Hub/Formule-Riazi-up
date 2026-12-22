package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.LessonMiniCheck
import com.r.m.f.r.feature.learning.PracticeQuestion
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object DecimalsContent {
    val module = EducationalModule(
        id = LearningModuleId.DECIMALS,
        title = "اعداد اعشاری و تقریب",
        description = "آموزش ارزش مکانی اعشار، نمایش روی محور، مقایسه، تبدیل کسر و اعشار، چهار عمل، ضرب/تقسیم سریع در ۱۰ و ۱۰۰ و گرد کردن.",
        topicCategory = "اعداد و عملیات",
        educationalLevel = EducationalLevel.ELEMENTARY_AND_LOWER_SECONDARY,
        curriculumNote = "مفاهیم پایه و چهار عمل اعشار در دبستان تدریس می‌شوند و در متوسطه اول در چارچوب عددهای گویا و تقریب ادامه می‌یابند.",
        keywords = listOf("اعشار", "عدد اعشاری", "ارزش مکانی", "دهم", "صدم", "هزارم", "محور اعداد", "گرد کردن", "تقریب", "مقایسه اعشار", "تبدیل کسر به اعشار", "ممیز"),
        learningObjectives = listOf(
            "شناخت جایگاه دهم، صدم و هزارم و نقش ممیز",
            "مقایسه و مرتب‌سازی دقیق اعداد اعشاری",
            "انجام دقیق چهار عمل اصلی و ضرب/تقسیم در توان‌های ۱۰",
            "تبدیل متقابل کسر و اعشار و گرد کردن عدد به جایگاه دلخواه"
        ),
        rememberNotes = listOf(
            "صفرهای انتهای بخش اعشاری مقدار عدد را عوض نمی‌کنند؛ مثلاً 2.50 = 2.5.",
            "در عدد صحیح، حذف صفرهای سمت راست مجاز نیست چون ارزش مکانی تغییر می‌کند (40 ≠ 4).",
            "برای جمع و تفریق اعشار، ممیزها باید دقیقاً زیر هم باشند.",
            "برای گرد کردن، اگر رقم بعدی ۵ یا بیشتر بود، یک واحد به جایگاه هدف اضافه می‌شود."
        ),
        lessons = listOf(
            LessonItem(
                id = "dec_1",
                title = "۱. مفهوم عدد اعشاری",
                gradeLabel = "پایه ۴",
                explanation = "عدد اعشاری نمایشی از یک عدد کامل و بخشی کوچک‌تر از یک واحد است که با ممیز از هم جدا می‌شوند. مثلاً ۳٫۴ یعنی ۳ واحد کامل و ۴ دهم.",
                formula = "3.4 = 3 + {frac:4|10}",
                visual = VisualSpec.DecimalPlaceSpec("3.4"),
                keyPoint = "بخش سمت چپ ممیز کامل و بخش سمت راست ممیز کمتر از یک واحد است.",
                commonMistake = "خواندن ۳٫۱۴ به‌صورت «سه و چهارده» به‌جای «سه و چهارده صدم».",
                realLifeUse = "نشان دادن قیمت کالا، قد یا وزن روی ترازوی دیجیتال.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "dec_1_mc1",
                        prompt = "عدد 2.7 معادل کدام عبارت است؟",
                        mathExpression = "2.7",
                        options = listOf("2 + 7/10", "2 + 7/100", "27", "2/7"),
                        correctOptionIndex = 0,
                        explanation = "رقم ۷ بلافاصله پس از ممیز در جایگاه دهم است."
                    )
                )
            ),
            LessonItem(
                id = "dec_2",
                title = "۲. ارزش مکانی ارقام",
                gradeLabel = "پایه ۴ و ۵",
                explanation = "سمت چپ ممیز جایگاه‌های صحیح (یکان، دهگان، صدگان…) قرار دارند و سمت راست ممیز جایگاه‌های اعشاری (دهم، صدم، هزارم…). هرچه به راست برویم، ارزش رقم ده برابر کوچک‌تر می‌شود.",
                formula = "24.375 = 20 + 4 + {frac:3|10} + {frac:7|100} + {frac:5|1000}",
                visual = VisualSpec.DecimalPlaceSpec("24.375"),
                keyPoint = "جایگاه دهم بلافاصله بعد از ممیز است، نه یکان!",
                commonMistake = "اشتباه گرفتن اولین رقم پس از ممیز با جایگاه صدم یا یکان.",
                realLifeUse = "ثبت زمان مسابقات دوومیدانی تا صدم و هزارم ثانیه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "dec_2_mc1",
                        prompt = "در عدد 14.382، رقم ۸ در چه جایگاهی است؟",
                        mathExpression = "14.382",
                        options = listOf("دهم", "صدم", "هزارم", "دهگان"),
                        correctOptionIndex = 1,
                        explanation = "دومین رقم بعد از ممیز جایگاه صدم است."
                    )
                )
            ),
            LessonItem(
                id = "dec_3",
                title = "۳. دهم، صدم و هزارم و صفر انتهایی",
                gradeLabel = "پایه ۴ و ۵",
                explanation = "یک دهم برابر یک بر ده، یک صدم برابر یک بر صد و یک هزارم برابر یک بر هزار است. گذاشتن صفر در انتهای بخش اعشاری مقدار را تغییر نمی‌دهد.",
                formula = "0.5 = 0.50 = 0.500",
                visual = VisualSpec.DecimalPlaceSpec("1.50", highlightZeroNote = true),
                keyPoint = "صفر بین ممیز و رقم (مثل 0.05) بسیار مهم است و قابل حذف نیست!",
                commonMistake = "حذف صفر در عدد صحیح (۴۰) یا صفر میانی (۰٫۰۵).",
                realLifeUse = "نوشتن مبلغ ۱٫۵۰ متر پارچه به همان اندازهٔ ۱٫۵ متر.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "dec_3_mc1",
                        prompt = "کدام جفت عدد مقدار دقیقاً برابر دارند؟",
                        options = listOf("0.4 و 0.04", "2.3 و 2.30", "30 و 3", "1.05 و 1.50"),
                        correctOptionIndex = 1,
                        explanation = "صفر انتهای بخش اعشار مقدار عدد را عوض نمی‌کند."
                    )
                )
            ),
            LessonItem(
                id = "dec_4",
                title = "۴. نمایش اعشار روی محور اعداد",
                gradeLabel = "پایه ۴ و ۵",
                explanation = "اگر فاصله بین دو عدد صحیح متوالی (مثل ۰ تا ۱) را به ۱۰ قسمت مساوی تقسیم کنیم، هر علامت کوچک یک دهم (۰٫۱) را نشان می‌دهد.",
                formula = "1.3 = 1 + {frac:3|10}",
                visual = VisualSpec.DecimalNumberLineSpec(value = 1.3, start = 0, end = 2),
                keyPoint = "برای پیداکردن صدم‌ها، هر فاصلهٔ دهمی دوباره به ۱۰ بخش کوچک‌تر تقسیم می‌شود.",
                commonMistake = "گذاشتن ۰٫۱۳ سمت راست ۰٫۲ روی محور اعداد.",
                realLifeUse = "خواندن درجه‌های خط‌کش سانتی‌متری (میلی‌مترها دهم سانتی‌مترند).",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "dec_4_mc1",
                        prompt = "چه عددی دقیقاً وسط ۱٫۴ و ۱٫۶ روی محور قرار دارد؟",
                        options = listOf("1.5", "1.45", "1.55", "1.2"),
                        correctOptionIndex = 0,
                        explanation = "یک خانه بعد از ۱٫۴ و یک خانه قبل از ۱٫۶ عدد ۱٫۵ است."
                    )
                )
            ),
            LessonItem(
                id = "dec_5",
                title = "۵. مقایسه اعداد اعشاری",
                gradeLabel = "پایه ۴ و ۵",
                explanation = "ابتدا بخش صحیح را مقایسه می‌کنیم. اگر برابر بودند، به‌ترتیب دهم، صدم و هزارم را می‌سنجیم. تعداد ارقام اعشار به‌تنهایی معیار بزرگی نیست.",
                formula = "0.8 = 0.80 > 0.75",
                visual = VisualSpec.DecimalNumberLineSpec(value = 0.8, start = 0, end = 1),
                keyPoint = "قبل از مقایسه همیشه با صفر انتهایی طول اعشار را برابر کن.",
                commonMistake = "فرض کردن اینکه ۰٫۷۵ از ۰٫۸ بزرگ‌تر است چون ۷۵ از ۸ بیشتر است.",
                realLifeUse = "مقایسهٔ رکورد سرعت دوندگان یا قیمت دو بستهٔ مشابه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "dec_5_mc1",
                        prompt = "کدام عدد بزرگ‌تر است؟",
                        mathExpression = "0.6  ؟  0.58",
                        options = listOf("0.6", "0.58", "مساوی‌اند", "قابل مقایسه نیست"),
                        correctOptionIndex = 0,
                        explanation = "0.6 همان 0.60 است که از 0.58 بزرگ‌تر است."
                    )
                )
            ),
            LessonItem(
                id = "dec_6",
                title = "۶. مرتب‌سازی اعداد اعشاری",
                gradeLabel = "پایه ۵",
                explanation = "برای مرتب‌کردن چند عدد اعشاری، با اضافه‌کردن صفر در انتهای بخش اعشار، تعداد ارقام پس از ممیز همه را برابر می‌کنیم تا ترتیب از کوچک به بزرگ کاملاً روشن شود.",
                formula = "0.30 < 0.35 < 0.40",
                visual = VisualSpec.DecimalNumberLineSpec(value = 0.35, start = 0, end = 1),
                keyPoint = "در اعداد منفی اعشاری، هر عدد که به صفر نزدیک‌تر است بزرگ‌تر است.",
                commonMistake = "مرتب‌کردن فقط بر اساس تعداد رقم‌های بعد از ممیز.",
                realLifeUse = "رتبه‌بندی معدل‌ها یا زمان شناگران در جدول مسابقه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "dec_6_mc1",
                        prompt = "کوچک‌ترین عدد در گروه {2.5 , 2.45 , 2.405} کدام است؟",
                        options = listOf("2.5", "2.45", "2.405", "همه برابرند"),
                        correctOptionIndex = 2,
                        explanation = "2.405 < 2.450 < 2.500."
                    )
                )
            ),
            LessonItem(
                id = "dec_7",
                title = "۷. تبدیل کسر به اعشار",
                gradeLabel = "پایه ۵ و ۶",
                explanation = "کافی است صورت را بر مخرج تقسیم کنیم؛ یا اگر ممکن است کسر را به مخرج ۱۰، ۱۰۰ یا ۱۰۰۰ برسانیم تا مستقیم به اعشار تبدیل شود.",
                formula = "{frac:3|4} = {frac:75|100} = 0.75",
                visual = VisualSpec.FractionBarSpec(3, 4, "سه چهارم برابر ۷۵ صدم"),
                keyPoint = "کسرهای پرکاربرد را به خاطر بسپار: نیم = ۰٫۵، ربع = ۰٫۲۵، سه‌چهارم = ۰٫۷۵.",
                commonMistake = "نوشتن کسر 3/4 به‌صورت 3.4 یا 0.34.",
                realLifeUse = "تبدیل سهم‌های کسری به مقدار قابل وارد کردن در ماشین‌حساب.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "dec_7_mc1",
                        prompt = "کسر 1/4 به‌صورت اعشاری کدام است؟",
                        mathExpression = "{frac:1|4}",
                        options = listOf("0.25", "0.14", "0.4", "1.4"),
                        correctOptionIndex = 0,
                        explanation = "1/4 = 25/100 = 0.25."
                    )
                )
            ),
            LessonItem(
                id = "dec_8",
                title = "۸. جمع اعداد اعشاری",
                gradeLabel = "پایه ۴ و ۵",
                explanation = "عددها را طوری می‌نویسیم که ممیزها دقیقاً زیر هم قرار گیرند؛ اگر تعداد ارقام اعشار برابر نبود، انتها را با صفر پر می‌کنیم و سپس مانند اعداد صحیح جمع می‌زنیم.",
                formula = "2.40 + 1.35 = 3.75",
                visual = VisualSpec.DecimalPlaceSpec("3.75"),
                keyPoint = "هر عدد صحیح مثل ۵ را می‌توانی به‌صورت ۵٫۰۰ زیر ممیزهای دیگر بنویسی.",
                commonMistake = "هم‌تراز کردن رقم آخر سمت راست به‌جای هم‌تراز کردن ممیزها.",
                realLifeUse = "جمع قیمت چند قلم خرید از فروشگاه در فاکتور.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "dec_8_mc1",
                        prompt = "حاصل جمع زیر کدام است؟",
                        mathExpression = "1.5 + 0.25",
                        options = listOf("1.75", "1.30", "0.40", "2.00"),
                        correctOptionIndex = 0,
                        explanation = "1.50 + 0.25 = 1.75."
                    )
                )
            ),
            LessonItem(
                id = "dec_9",
                title = "۹. تفریق اعداد اعشاری",
                gradeLabel = "پایه ۴ و ۵",
                explanation = "ممیزها را زیر هم می‌گذاریم، جایگاه‌های خالی بعد از ممیز را صفر می‌گذاریم و از راست به چپ تفریق می‌کنیم.",
                formula = "5.00 − 1.25 = 3.75",
                visual = VisualSpec.DecimalPlaceSpec("3.75"),
                keyPoint = "صفرهای کمکی در انتهای عدد بالا از خطای قرض‌گرفتن جلوگیری می‌کنند.",
                commonMistake = "نوشتن 5.0 − 1.25 = 4.25 به‌علت پایین آوردن مستقیم ۲۵.",
                realLifeUse = "محاسبهٔ باقی‌ماندهٔ طول روبان یا باقیماندهٔ پول بعد از خرید.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "dec_9_mc1",
                        prompt = "حاصل تفریق زیر کدام است؟",
                        mathExpression = "4.0 − 1.5",
                        options = listOf("2.5", "3.5", "3.0", "2.0"),
                        correctOptionIndex = 0,
                        explanation = "4.0 − 1.5 = 2.5."
                    )
                )
            ),
            LessonItem(
                id = "dec_10",
                title = "۱۰. ضرب اعداد اعشاری",
                gradeLabel = "پایه ۵",
                explanation = "ابتدا عددها را بدون ممیز ضرب می‌کنیم. سپس تعداد کل ارقام اعشار هر دو عامل را جمع زده و در پاسخ از سمت راست به همان اندازه جدا می‌کنیم.",
                formula = "1.2 × 0.3 = 0.36",
                visual = VisualSpec.DecimalPlaceSpec("0.36"),
                keyPoint = "ضرب در عدد کوچک‌تر از ۱ (مثل ۰٫۵) عدد را کوچک‌تر می‌کند!",
                commonMistake = "قرار دادن ممیز فقط زیر ممیز عامل‌ها به‌جای جمع تعداد ارقام اعشار.",
                realLifeUse = "محاسبهٔ قیمت ۲٫۵ کیلوگرم میوه به نرخ هر کیلو.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "dec_10_mc1",
                        prompt = "حاصل ضرب زیر چند می‌شود؟",
                        mathExpression = "0.4 × 0.2",
                        options = listOf("0.08", "0.8", "8", "0.6"),
                        correctOptionIndex = 0,
                        explanation = "4 × 2 = 8 و مجموع ارقام اعشار ۲ است؛ پس 0.08."
                    )
                )
            ),
            LessonItem(
                id = "dec_11",
                title = "۱۱. تقسیم اعداد اعشاری",
                gradeLabel = "پایه ۵ و ۶",
                explanation = "برای سادگی، مقسوم و مقسوم‌علیه را در یک توان مناسب از ۱۰ (مثل ۱۰ یا ۱۰۰) ضرب می‌کنیم تا مقسوم‌علیه عدد صحیح شود و سپس تقسیم می‌کنیم.",
                formula = "4.8 ÷ 0.4 = {frac:4.8 × 10|0.4 × 10} = 48 ÷ 4 = 12",
                visual = VisualSpec.DecimalNumberLineSpec(value = 1.2, start = 0, end = 2),
                keyPoint = "ضرب صورت و مخرج کسر تقسیم در یک عدد غیرصفر، حاصل را عوض نمی‌کند.",
                commonMistake = "برداشتن ممیز از مقسوم‌علیه بدون جابه‌جا کردن ممیز در مقسوم.",
                realLifeUse = "بریدن طناب ۴٫۸ متری به قطعه‌های ۰٫۴ متری.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "dec_11_mc1",
                        prompt = "حاصل تقسیم زیر کدام است؟",
                        mathExpression = "3.6 ÷ 0.6",
                        options = listOf("6", "0.6", "60", "3"),
                        correctOptionIndex = 0,
                        explanation = "36 ÷ 6 = 6."
                    )
                )
            ),
            LessonItem(
                id = "dec_12",
                title = "۱۲. گرد کردن و تقریب",
                gradeLabel = "پایه ۴ و ۵",
                explanation = "برای گرد کردن به جایگاه دلخواه، رقم سمت راست آن را می‌بینیم: اگر ۰ تا ۴ بود، جایگاه ثابت می‌ماند؛ اگر ۵ تا ۹ بود، یک واحد به جایگاه اضافه می‌شود.",
                formula = "3.47 ≈ 3.5",
                visual = VisualSpec.DecimalRoundingSpec("3.47", "3.5", "دهم", 7),
                keyPoint = "ارقام بعد از جایگاه گردشده در اعداد اعشاری حذف می‌شوند.",
                commonMistake = "نگاه کردن به آخرین رقم عدد به‌جای رقم بلافاصله بعد از جایگاه هدف.",
                realLifeUse = "تخمین سریع جمع خرید در فروشگاه پیش از رفتن به صندوق.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "dec_12_mc1",
                        prompt = "عدد 6.83 تا جایگاه دهم کدام است؟",
                        mathExpression = "6.83 ≈ ?",
                        options = listOf("6.8", "6.9", "7.0", "6.80"),
                        correctOptionIndex = 0,
                        explanation = "رقم بعد از دهم (صدم) ۳ است که از ۵ کمتر است؛ پس ۶٫۸ می‌ماند."
                    )
                )
            ),
            LessonItem(
                id = "dec_13",
                title = "۱۳. ضرب و تقسیم سریع در ۱۰، ۱۰۰ و ۱۰۰۰",
                gradeLabel = "پایه ۵",
                explanation = "در ضرب در ۱۰، ۱۰۰ یا ۱۰۰۰ ممیز به ترتیب ۱، ۲ یا ۳ رقم به راست می‌رود. در تقسیم بر آن‌ها، ممیز به همان تعداد به چپ حرکت می‌کند.",
                formula = "2.45 × 10 = 24.5  |  24.5 ÷ 100 = 0.245",
                visual = VisualSpec.DecimalPlaceSpec("24.50"),
                keyPoint = "اگر رقم کافی برای جابه‌جایی ممیز نبود، جای خالی را با صفر پر کن.",
                commonMistake = "جابه‌جایی ممیز به سمت اشتباه (چپ در ضرب یا راست در تقسیم).",
                realLifeUse = "تبدیل سریع متر به سانتی‌متر (×۱۰۰) و گرم به کیلوگرم (÷۱۰۰۰).",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "dec_13_mc1",
                        prompt = "حاصل عبارت زیر کدام است؟",
                        mathExpression = "0.75 × 100",
                        options = listOf("75", "7.5", "0.0075", "750"),
                        correctOptionIndex = 0,
                        explanation = "با دو خانه حرکت ممیز به راست، ۷۵ به دست می‌آید."
                    )
                )
            ),
            LessonItem(
                id = "dec_14",
                title = "۱۴. تبدیل اعشار به کسر و مسئله‌های روزمره",
                gradeLabel = "پایه ۵ و ۶",
                explanation = "برای تبدیل عدد اعشاری به کسر، عدد را بدون ممیز در صورت و توان مناسب ۱۰ (۱۰، ۱۰۰، ۱۰۰۰) را در مخرج می‌گذاریم و در صورت امکان ساده می‌کنیم.",
                formula = "0.35 = {frac:35|100} = {frac:7|20}",
                visual = VisualSpec.DecimalRoundingSpec("1.25", "1 + 1/4", "ساده‌شده", 5),
                keyPoint = "تعداد صفرهای مخرج برابر تعداد ارقام بعد از ممیز است.",
                commonMistake = "نوشتن ۱۰ به‌جای ۱۰۰ در مخرج عدد دو رقمی اعشاری مثل ۰٫۳۵.",
                realLifeUse = "تبدیل اندازهٔ ۰٫۲۵ کیلوگرم یا ۱٫۵ لیتر به زبان کسری روزمره.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "dec_14_mc1",
                        prompt = "کدام کسر ساده برابر 0.6 است؟",
                        mathExpression = "0.6 = ?",
                        options = listOf("3/5", "6/100", "2/3", "1/6"),
                        correctOptionIndex = 0,
                        explanation = "0.6 = 6/10 = 3/5."
                    )
                )
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "dec_ex_1",
                title = "مقایسه دو عدد اعشاری با طول متفاوت",
                problem = "بین 2.4 و 2.38 کدام عدد بزرگ‌تر است؟",
                steps = listOf(
                    "بخش صحیح هر دو عدد برابر ۲ است.",
                    "برای مقایسه آسان، به انتهای ۲٫۴ صفر اضافه می‌کنیم: ۲٫۴۰.",
                    "مقایسه صدم‌ها: ۲٫۴۰ > ۲٫۳۸، پس ۲٫۴ بزرگ‌تر است."
                ),
                finalAnswer = "2.4 > 2.38"
            ),
            WorkedExample(
                id = "dec_ex_2",
                title = "جمع دقیق اعداد اعشاری",
                problem = "حاصل 12.6 + 3.45 را محاسبه کنید.",
                steps = listOf(
                    "هم‌تراز کردن ممیزها: ۱۲٫۶۰ و ۳٫۴۵.",
                    "جمع صدم‌ها: ۰ + ۵ = ۵؛ دهم‌ها: ۶ + ۴ = ۱۰ (۰ نوشته و ۱ منتقل می‌شود).",
                    "جمع بخش صحیح: ۱۲ + ۳ + ۱ = ۱۶."
                ),
                finalAnswer = "16.05"
            ),
            WorkedExample(
                id = "dec_ex_3",
                title = "ضرب دو عدد اعشاری",
                problem = "حاصل 0.25 × 0.4 را بیابید.",
                steps = listOf(
                    "بدون ممیز ضرب می‌کنیم: ۲۵ × ۴ = ۱۰۰.",
                    "مجموع ارقام اعشار: ۲ + ۱ = ۳ رقم.",
                    "سه رقم از راست جدا می‌کنیم: ۰٫۱۰۰ که همان ۰٫۱ است."
                ),
                finalAnswer = "0.1"
            ),
            WorkedExample(
                id = "dec_ex_4",
                title = "گرد کردن تا رقم صدم",
                problem = "عدد 7.368 را تا صدم گرد کنید.",
                steps = listOf(
                    "رقم جایگاه صدم ۶ است و رقم بعد از آن (هزارم) ۸ است.",
                    "چون ۸ ≥ ۵ است، یک واحد به ۶ اضافه می‌شود و برابر ۷ می‌گردد."
                ),
                finalAnswer = "7.37",
                visual = VisualSpec.DecimalRoundingSpec("7.368", "7.37", "صدم", 8)
            ),
            WorkedExample(
                id = "dec_ex_5",
                title = "تقسیم عدد اعشاری بر اعشاری",
                problem = "حاصل 6.3 ÷ 0.7 را حساب کنید.",
                steps = listOf(
                    "هر دو عدد را در ۱۰ ضرب می‌کنیم: ۶۳ ÷ ۷.",
                    "حاصل تقسیم برابر ۹ است."
                ),
                finalAnswer = "9"
            ),
            WorkedExample(
                id = "dec_ex_6",
                title = "تبدیل کسر به اعشار",
                problem = "کسر {frac:5|8} را به عدد اعشاری تبدیل کنید.",
                steps = listOf(
                    "صورت و مخرج را در ۱۲۵ ضرب می‌کنیم تا مخرج ۱۰۰۰ شود.",
                    "5 × 125 = 625، پس کسر برابر 625/1000 = 0.625 است."
                ),
                finalAnswer = "0.625"
            ),
            WorkedExample(
                id = "dec_ex_7",
                title = "ضرب و تقسیم سریع در ۱۰۰",
                problem = "حاصل 3.08 × 100 و 45.2 ÷ 100 را بیابید.",
                steps = listOf(
                    "در ضرب در ۱۰۰ ممیز دو خانه به راست می‌رود: ۳۰۸.",
                    "در تقسیم بر ۱۰۰ ممیز دو خانه به چپ می‌رود: ۰٫۴۵۲."
                ),
                finalAnswer = "308 و 0.452"
            ),
            WorkedExample(
                id = "dec_ex_8",
                title = "تبدیل اعشار به ساده‌ترین کسر",
                problem = "عدد 0.45 را به ساده‌ترین کسر تبدیل کنید.",
                steps = listOf(
                    "عدد دو رقم اعشار دارد، پس 45/100 می‌نویسیم.",
                    "صورت و مخرج را بر ب.م.م (۵) تقسیم می‌کنیم: 9/20."
                ),
                finalAnswer = "9/20"
            )
        ),
        questions = listOf(
            PracticeQuestion(
                id = "dec_q_1",
                prompt = "کدام عدد بزرگ‌تر است؟",
                mathExpression = "0.6  ؟  0.59",
                options = listOf("0.59", "0.6", "مساوی‌اند", "قابل مقایسه نیستند"),
                correctOptionIndex = 1,
                explanation = "با اضافه‌کردن صفر به ۰٫۶، آن را به ۰٫۶۰ تبدیل می‌کنیم. پس ۰٫۶ > ۰٫۵۹."
            ),
            PracticeQuestion(
                id = "dec_q_2",
                prompt = "در عدد 14.382، رقم ۸ در چه جایگاهی قرار دارد؟",
                mathExpression = "14.382",
                options = listOf("دهم", "صدم", "هزارم", "دهگان"),
                correctOptionIndex = 1,
                explanation = "دومین رقم پس از ممیز (۸) صدم است."
            ),
            PracticeQuestion(
                id = "dec_q_3",
                prompt = "حاصل تفریق زیر کدام است؟",
                mathExpression = "5.0 − 1.35",
                options = listOf("4.35", "3.65", "3.75", "4.65"),
                correctOptionIndex = 1,
                explanation = "5.00 − 1.35 = 3.65."
            ),
            PracticeQuestion(
                id = "dec_q_4",
                prompt = "حاصل ضرب زیر کدام است؟",
                mathExpression = "1.5 × 0.2",
                options = listOf("3", "0.3", "0.03", "1.7"),
                correctOptionIndex = 1,
                explanation = "15 × 2 = 30؛ دو رقم اعشار جدا می‌کنیم: 0.30 = 0.3."
            ),
            PracticeQuestion(
                id = "dec_q_5",
                prompt = "کسر زیر به‌صورت اعشاری کدام است؟",
                mathExpression = "{frac:3|4}",
                options = listOf("0.34", "0.75", "0.25", "1.25"),
                correctOptionIndex = 1,
                explanation = "3/4 = 75/100 = 0.75."
            ),
            PracticeQuestion(
                id = "dec_q_6",
                prompt = "حاصل گرد کردن 4.246 تا جایگاه دهم کدام است؟",
                mathExpression = "4.246",
                options = listOf("4.2", "4.3", "4.25", "4.0"),
                correctOptionIndex = 0,
                explanation = "رقم صدم برابر ۴ است (کمتر از ۵)؛ پس ۴٫۲ می‌ماند."
            )
        )
    )
}
