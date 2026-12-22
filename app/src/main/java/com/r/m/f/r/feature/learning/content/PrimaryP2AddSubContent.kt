package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.LessonMiniCheck
import com.r.m.f.r.feature.learning.PracticeQuestion
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object PrimaryP2AddSubContent {

    val module = EducationalModule(
        id = LearningModuleId.PRIMARY_ADD_SUB,
        title = "جمع و تفریق",
        description = "جمع و تفریق روی محور، روش ده‌تاسازی، محاسبهٔ ستونی با انتقال و قرض‌گرفتن، ترفندهای ذهنی و مسئله‌های کلامی.",
        topicCategory = "اعداد و عملیات",
        educationalLevel = EducationalLevel.PRIMARY,
        curriculumNote = "مناسب پایه‌های اول تا سوم دبستان",
        keywords = listOf(
            "جمع", "تفریق", "جمع ستونی", "انتقال", "قرض گرفتن",
            "محاسبه ذهنی", "محور اعداد", "دبستان", "مسئله کلامی", "ده‌تاسازی"
        ),
        learningObjectives = listOf(
            "انجام جمع و تفریق روی محور اعداد و با بسته‌های ده‌تایی",
            "تسلط بر جمع ستونی با انتقال (به‌دست‌آوردن) و تفریق با قرض",
            "استفاده از ترفند ده‌تاسازی و جمع دو برابرها برای محاسبهٔ ذهنی",
            "حل مسئله‌های کلامی و وارسی پاسخ با عمل معکوس"
        ),
        rememberNotes = listOf(
            "در جمع، جابه‌جایی دو عدد حاصل را عوض نمی‌کند: ۶ + ۳ = ۳ + ۶.",
            "جمع و تفریق عکس هم هستند؛ با آن‌ها پاسخ را کنترل کن.",
            "در جمع ستونی، همیشه از یکان (سمت راست) شروع می‌کنیم.",
            "وقتی ۱۰ یکی جمع شود، تبدیل به ۱ ده‌تایی می‌شود."
        ),
        lessons = listOf(
            LessonItem(
                id = "p2_l1",
                title = "جمع یعنی اضافه کردن",
                explanation = "وقتی دو گروه را روی هم می‌ریزیم تا تعداد کل را پیدا کنیم، جمع می‌زنیم.",
                formula = "5 + 3 = 8",
                visual = VisualSpec.FrogHopLineSpec(start = 5, step = 1, hops = 3, maxVal = 10, label = "از ۵ سه قدم جلو برو → ۸"),
                keyPoint = "از عدد بزرگ‌تر شروع کن و به اندازهٔ عدد کوچک‌تر بشمار.",
                gradeLabel = "پایه اول",
                commonMistake = "شمردن دوبارهٔ عدد شروع به‌عنوان گام اول.",
                realLifeUse = "شمردن کل توپ‌های قرمز و آبی در سبد بازی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p2_l1_m1",
                        prompt = "حاصل ۶ + ۴ چند است؟",
                        options = listOf("۱۰", "۹", "۱۱", "۸"),
                        correctOptionIndex = 0,
                        explanation = "از ۶ چهار گام جلو می‌رویم: ۷، ۸، ۹، ۱۰."
                    )
                )
            ),
            LessonItem(
                id = "p2_l2",
                title = "تفریق یعنی کم کردن و پیدا کردن تفاوت",
                explanation = "در تفریق، تعدادی از یک گروه برمی‌داریم یا فاصلهٔ دو عدد را روی محور حساب می‌کنیم.",
                formula = "9 - 4 = 5",
                visual = VisualSpec.FrogHopLineSpec(start = 9, step = -1, hops = 4, maxVal = 10, label = "از ۹ چهار قدم عقب برگرد → ۵"),
                keyPoint = "در تفریق جای دو عدد را نمی‌توانیم عوض کنیم.",
                gradeLabel = "پایه اول",
                commonMistake = "نوشتن ۴ − ۹ به‌جای ۹ − ۴ در مسئله.",
                realLifeUse = "پیدا کردن باقی‌ماندهٔ آبمیوه یا تعداد مدادهای باقی‌مانده.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p2_l2_m1",
                        prompt = "اگر ۱۱ − ۵ را حساب کنیم چه می‌شود؟",
                        options = listOf("۶", "۵", "۷", "۴"),
                        correctOptionIndex = 0,
                        explanation = "۶ + ۵ = ۱۱ پس ۱۱ − ۵ = ۶."
                    )
                )
            ),
            LessonItem(
                id = "p2_l3",
                title = "دوست‌های ۱۰ (ساختن عدد ۱۰)",
                explanation = "حفظ‌کردن جفت‌هایی که جمعشان ۱۰ می‌شود، جمع‌زدن را بسیار سریع می‌کند: ۱ و ۹، ۲ و ۸، ۳ و ۷، ۴ و ۶، ۵ و ۵.",
                formula = "7 + 3 = 10  |  8 + 2 = 10",
                visual = VisualSpec.ObjectGroupCountSpec(count = 10, groupSize = 5, itemKind = "square", label = "۵ + ۵ = ۱۰"),
                keyPoint = "همیشه دنبال دوست‌های ۱۰ بگرد!",
                gradeLabel = "پایه اول",
                commonMistake = "اشتباه گرفتن دوست ۷ (که ۳ است) با ۴.",
                realLifeUse = "سریع حساب‌کردن تعداد سکه یا کارت در بازی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p2_l3_m1",
                        prompt = "چه عددی با ۶ جمع شود تا ۱۰ بسازد؟",
                        options = listOf("۴", "۵", "۳", "۶"),
                        correctOptionIndex = 0,
                        explanation = "۶ + ۴ = ۱۰."
                    )
                )
            ),
            LessonItem(
                id = "p2_l4",
                title = "ترفند ده‌تاسازی برای جمع‌های بزرگ‌تر",
                explanation = "برای ۸ + ۵، اول ۲ تا از ۵ می‌گیریم تا ۸ تبدیل به ۱۰ شود؛ بعد ۳ تای باقی را اضافه می‌کنیم.",
                formula = "8 + 5 = (8 + 2) + 3 = 13",
                visual = VisualSpec.FrogHopLineSpec(start = 8, step = 1, hops = 5, maxVal = 15, label = "اول تا ۱۰ (۲ پرش)، بعد ۳ پرش دیگر"),
                keyPoint = "عبور از ۱۰ با شکستن عدد دوم خیلی آسان است.",
                gradeLabel = "پایه دوم",
                commonMistake = "فراموش‌کردن کم‌کردن قسمتی که برای رسیدن به ۱۰ استفاده شد.",
                realLifeUse = "محاسبهٔ ذهنی جمع قیمت دو خرید کوچک.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p2_l4_m1",
                        prompt = "۹ + ۶ با ده‌تاسازی برابر چند است؟",
                        options = listOf("۱۵", "۱۴", "۱۶", "۱۳"),
                        correctOptionIndex = 0,
                        explanation = "(۹ + ۱) + ۵ = ۱۰ + ۵ = ۱۵."
                    )
                )
            ),
            LessonItem(
                id = "p2_l5",
                title = "جمع و تفریق با صفر و خاصیت جابه‌جایی",
                explanation = "صفر هیچ عددی را عوض نمی‌کند. همچنین در جمع، ترتیب اعداد مهم نیست.",
                formula = "a + 0 = a  |  a + b = b + a",
                visual = VisualSpec.TenBlocksSpec(tens = 2, ones = 5, label = "۲۵ + ۰ = ۲۵"),
                keyPoint = "اگر ۳ + ۹ را دیدی، از ۹ شروع کن و ۳ تا بشمار.",
                gradeLabel = "پایه اول",
                commonMistake = "تصور کردن این‌که ۰ + ۷ برابر ۰ می‌شود.",
                realLifeUse = "جمع‌زدن امتیاز دو دست بازی وقتی در یک دست امتیازی نداشتی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p2_l5_m1",
                        prompt = "اگر ۸ + ۱۲ = ۲۰ باشد، ۱۲ + ۸ چند است؟",
                        options = listOf("۲۰", "۱۸", "۲۲", "۴"),
                        correctOptionIndex = 0,
                        explanation = "در جمع، جابه‌جایی حاصل را عوض نمی‌کند."
                    )
                )
            ),
            LessonItem(
                id = "p2_l6",
                title = "جمع ستونی بدون انتقال",
                explanation = "یکان را زیر یکان و دهگان را زیر دهگان می‌نویسیم؛ اول یکان‌ها و بعد دهگان‌ها را جمع می‌زنیم.",
                formula = "32 + 25 = 57",
                visual = VisualSpec.ColumnArithmeticSpec(top = 32, bottom = 25, operator = "+", showCarryBorrow = false, label = "جمع ستونی بدون انتقال"),
                keyPoint = "تراز نوشتن ستون‌ها جلوی بیشتر اشتباه‌ها را می‌گیرد.",
                gradeLabel = "پایه دوم",
                commonMistake = "جمع‌کردن یکان عدد اول با دهگان عدد دوم.",
                realLifeUse = "جمع‌زدن دو قبض یا هزینهٔ دو خرید.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p2_l6_m1",
                        prompt = "حاصل ۴۳ + ۲۴ چند است؟",
                        options = listOf("۶۷", "۶۶", "۷۷", "۵۷"),
                        correctOptionIndex = 0,
                        explanation = "یکان: ۳+۴=۷؛ دهگان: ۴+۲=۶؛ پاسخ: ۶۷."
                    )
                )
            ),
            LessonItem(
                id = "p2_l7",
                title = "جمع ستونی با انتقال (به‌دست‌آوردن)",
                explanation = "هرگاه جمع یکان‌ها ۱۰ یا بیشتر شود، یکان نتیجه را می‌نویسیم و ۱ ده‌تایی را به ستون دهگان منتقل می‌کنیم.",
                formula = "38 + 27 = 65",
                visual = VisualSpec.ColumnArithmeticSpec(top = 38, bottom = 27, operator = "+", showCarryBorrow = true, label = "۸+۷=۱۵ → ۵ را بنویس، ۱ ده‌تایی منتقل کن"),
                keyPoint = "رقم انتقال‌یافته را بالای دهگان یادداشت کن تا یادت نرود.",
                gradeLabel = "پایه دوم",
                commonMistake = "نوشتن ۱۵ در جایگاه یکان و فراموش‌کردن انتقال ۱ به دهگان.",
                realLifeUse = "جمع‌زدن صفحه‌های خوانده‌شدهٔ کتاب در دو هفته.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p2_l7_m1",
                        prompt = "حاصل ۴۶ + ۲۹ چند است؟",
                        options = listOf("۷۵", "۶۵", "۷۴", "۶۱۵"),
                        correctOptionIndex = 0,
                        explanation = "۶+۹=۱۵ (۵ و انتقال ۱)، ۴+۲+۱=۷ پس ۷۵."
                    )
                )
            ),
            LessonItem(
                id = "p2_l8",
                title = "تفریق ستونی بدون قرض",
                explanation = "عدد بزرگ‌تر را بالا می‌نویسیم، سپس یکان پایین را از یکان بالا و دهگان پایین را از دهگان بالا کم می‌کنیم.",
                formula = "68 - 25 = 43",
                visual = VisualSpec.ColumnArithmeticSpec(top = 68, bottom = 25, operator = "-", showCarryBorrow = false, label = "تفریق ستونی ساده"),
                keyPoint = "پاسخ را با جمع‌زدن دو عدد پایین کنترل کن: ۴۳ + ۲۵ = ۶۸.",
                gradeLabel = "پایه دوم",
                commonMistake = "تفریق کردن از سمت چپ و جا انداختن یکان.",
                realLifeUse = "حساب کردن تعداد صندلی‌های خالی در یک کلاس.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p2_l8_m1",
                        prompt = "حاصل ۷۹ − ۳۴ چیست؟",
                        options = listOf("۴۵", "۴۴", "۵۵", "۳۵"),
                        correctOptionIndex = 0,
                        explanation = "۹−۴=۵ و ۷−۳=۴ → ۴۵."
                    )
                )
            ),
            LessonItem(
                id = "p2_l9",
                title = "تفریق ستونی با قرض‌گرفتن",
                explanation = "وقتی یکان بالا از یکان پایین کوچک‌تر باشد، ۱ ده‌تایی از دهگان می‌گیریم (تبدیل به ۱۰ یکی می‌کنیم) و سپس کم می‌کنیم.",
                formula = "52 - 28 = 24",
                visual = VisualSpec.ColumnArithmeticSpec(top = 52, bottom = 28, operator = "-", showCarryBorrow = true, label = "از ۵ ده‌تایی یکی قرض می‌گیریم → ۱۲−۸=۴"),
                keyPoint = "فراموش نکن که از دهگانِ قرض‌داده، یکی کم کنی!",
                gradeLabel = "پایه دوم و سوم",
                commonMistake = "کم‌کردن ۲ از ۸ به‌جای قرض‌گرفتن از دهگان.",
                realLifeUse = "دریافت باقی‌مانده پول از فروشنده.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p2_l9_m1",
                        prompt = "حاصل ۶۳ − ۲۷ چند است؟",
                        options = listOf("۳۶", "۴۴", "۴۶", "۳۴"),
                        correctOptionIndex = 0,
                        explanation = "از ۶ قرض می‌گیریم: ۱۳−۷=۶ و ۵−۲=۳ → ۳۶."
                    )
                )
            ),
            LessonItem(
                id = "p2_l10",
                title = "جمع و تفریق سه‌رقمی",
                explanation = "دقیقاً مثل دورقمی عمل می‌کنیم؛ یکان، دهگان و بعد صدگان. هر ۱۰ ده‌تایی هم ۱ صدتایی می‌سازد.",
                formula = "245 + 138 = 383",
                visual = VisualSpec.ColumnArithmeticSpec(top = 245, bottom = 138, operator = "+", showCarryBorrow = true, label = "جمع سه‌رقمی با انتقال"),
                keyPoint = "برای اطمینان از صفرهای وسط مراقب قرض‌گرفتن باش.",
                gradeLabel = "پایه سوم",
                commonMistake = "جاانداختن عدد ۱ منتقل‌شده بین دهگان و صدگان.",
                realLifeUse = "جمع‌زدن مسافت دو روز سفر به کیلومتر.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p2_l10_m1",
                        prompt = "حاصل ۳۲۰ + ۱۵۵ کدام است؟",
                        options = listOf("۴۷۵", "۴۶۵", "۴۸۵", "۳۷۵"),
                        correctOptionIndex = 0,
                        explanation = "۰+۵=۵، ۲+۵=۷، ۳+۱=۴ → ۴۷۵."
                    )
                )
            ),
            LessonItem(
                id = "p2_l11",
                title = "ترفندهای ذهنی (+۹ و −۹)",
                explanation = "برای جمع با ۹، اول ۱۰ اضافه کن و بعد ۱ کم کن. برای کم کردن ۹، اول ۱۰ کم کن و بعد ۱ اضافه کن.",
                formula = "34 + 9 = 34 + 10 - 1 = 43",
                visual = VisualSpec.FrogHopLineSpec(start = 24, step = 10, hops = 1, maxVal = 36, label = "اول +۱۰ بعد −۱"),
                keyPoint = "همین ترفند برای +۱۹ یا +۹۹ هم کار می‌کند.",
                gradeLabel = "پایه سوم",
                commonMistake = "در −۹ بعد از کم‌کردن ۱۰، دوباره ۱ کم‌کردن به‌جای اضافه‌کردن.",
                realLifeUse = "سریع حساب‌کردن قیمت‌هایی مثل ۹۹ یا ۲۹.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p2_l11_m1",
                        prompt = "حاصل ۴۷ + ۹ با ترفند ذهنی چیست؟",
                        options = listOf("۵۶", "۵۸", "۵۵", "۴۸"),
                        correctOptionIndex = 0,
                        explanation = "۴۷ + ۱۰ = ۵۷، سپس ۵۷ − ۱ = ۵۶."
                    )
                )
            ),
            LessonItem(
                id = "p2_l12",
                title = "حل مسئلهٔ کلامی و پیدا کردن عدد گم‌شده",
                explanation = "اول سؤال را دقیق بخوان، مشخص کن آیا چیزی اضافه می‌شود (جمع) یا کم می‌شود (تفریق)، و در پایان پاسخ را کنترل کن.",
                formula = "14 + ? = 22  →  ? = 22 - 14 = 8",
                visual = VisualSpec.TenBlocksSpec(tens = 2, ones = 2, label = "کل ۲۲ تاست؛ ۱۴ تا کم شود ۸ تا می‌ماند"),
                keyPoint = "با قراردادن جواب داخل جای خالی، درست بودن آن را بسنج.",
                gradeLabel = "پایه دوم و سوم",
                commonMistake = "فقط جمع‌زدن عددهای داخل متن بدون خواندن سؤال.",
                realLifeUse = "برنامه‌ریزی برای پس‌انداز پول خرید یک کتاب.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p2_l12_m1",
                        prompt = "در اتوبوس ۲۶ نفر بودند. در ایستگاه ۹ نفر پیاده شدند. چند نفر ماندند؟",
                        options = listOf("۱۷", "۳۵", "۱۶", "۱۸"),
                        correctOptionIndex = 0,
                        explanation = "۲۶ − ۹ = ۱۷ نفر."
                    )
                )
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "p2_e1",
                title = "جمع با انتقال",
                problem = "حاصل ۵۷ + ۲۶ را به‌صورت ستونی حساب کن.",
                steps = listOf("یکان: ۷ + ۶ = ۱۳ (۳ را می‌نویسیم، ۱ منتقل می‌شود).", "دهگان: ۵ + ۲ + ۱ = ۸."),
                finalAnswer = "83",
                visual = VisualSpec.ColumnArithmeticSpec(top = 57, bottom = 26, operator = "+", showCarryBorrow = true)
            ),
            WorkedExample(
                id = "p2_e2",
                title = "تفریق با قرض",
                problem = "حاصل ۷۴ − ۳۸ چند است؟",
                steps = listOf("۴ از ۸ کوچک‌تر است؛ ۱ ده‌تایی از ۷ قرض می‌گیریم.", "۱۴ − ۸ = ۶.", "۶ − ۳ = ۳."),
                finalAnswer = "36",
                visual = VisualSpec.ColumnArithmeticSpec(top = 74, bottom = 38, operator = "-", showCarryBorrow = true)
            ),
            WorkedExample(
                id = "p2_e3",
                title = "ترفند ده‌تاسازی",
                problem = "حاصل ۷ + ۶ را ذهنی پیدا کن.",
                steps = listOf("۳ تا از ۶ به ۷ می‌دهیم تا ۱۰ شود.", "۳ تا از ۶ باقی می‌ماند: ۱۰ + ۳ = ۱۳."),
                finalAnswer = "13"
            ),
            WorkedExample(
                id = "p2_e4",
                title = "عدد گم‌شده",
                problem = "در عبارت ? + ۲۵ = ۴۱ جای خالی چیست؟",
                steps = listOf("از عمل معکوس استفاده می‌کنیم: ۴۱ − ۲۵.", "۴۱ − ۲۵ = ۱۶."),
                finalAnswer = "16"
            ),
            WorkedExample(
                id = "p2_e5",
                title = "جمع سه‌رقمی",
                problem = "مجموع ۲۳۸ و ۱۵۶ چند است؟",
                steps = listOf("یکان: ۸+۶=۱۴ (۴ و انتقال ۱).", "دهگان: ۳+۵+۱=۹.", "صدگان: ۲+۱=۳."),
                finalAnswer = "394"
            ),
            WorkedExample(
                id = "p2_e6",
                title = "تفریق از ۱۰۰",
                problem = "حاصل ۱۰۰ − ۳۷ چیست؟",
                steps = listOf("۳۷ + ۳ = ۴۰.", "۴۰ + ۶۰ = ۱۰۰.", "پس تفاوت برابر ۶۳ است."),
                finalAnswer = "63"
            ),
            WorkedExample(
                id = "p2_e7",
                title = "مسئلهٔ کلامی",
                problem = "سارا ۴۵ برچسب داشت. ۱۸ برچسب به دوستش داد و ۱۲ برچسب خرید. الان چند برچسب دارد؟",
                steps = listOf("۴۵ − ۱۸ = ۲۷.", "۲۷ + ۱۲ = ۳۹."),
                finalAnswer = "39"
            ),
            WorkedExample(
                id = "p2_e8",
                title = "کنترل با عمل معکوس",
                problem = "پاسخ ۹۲ − ۴۷ = ۴۵ را کنترل کن.",
                steps = listOf("۴۵ + ۴۷ را حساب می‌کنیم.", "۵+۷=۱۲ و ۴۰+۴۰+۱۲=۹۲.", "چون برابر ۹۲ شد درست است."),
                finalAnswer = "درست است"
            )
        ),
        questions = listOf(
            PracticeQuestion(
                id = "p2_q1",
                prompt = "حاصل ۳۸ + ۱۴ چیست؟",
                options = listOf("۵۲", "۴۲", "۵۱", "۴۱۲"),
                correctOptionIndex = 0,
                explanation = "۸+۴=۱۲ (۲ و انتقال ۱)، ۳+۱+۱=۵ → ۵۲."
            ),
            PracticeQuestion(
                id = "p2_q2",
                prompt = "حاصل ۶۱ − ۲۹ چیست؟",
                options = listOf("۳۲", "۴۲", "۳۸", "۲۹"),
                correctOptionIndex = 0,
                explanation = "با قرض گرفتن: ۱۱−۹=۲ و ۵−۲=۳ → ۳۲."
            ),
            PracticeQuestion(
                id = "p2_q3",
                prompt = "با ترفند ذهنی، حاصل ۵۶ + ۹ چند است؟",
                options = listOf("۶۵", "۶۶", "۶۴", "۵۹"),
                correctOptionIndex = 0,
                explanation = "۵۶ + ۱۰ − ۱ = ۶۵."
            ),
            PracticeQuestion(
                id = "p2_q4",
                prompt = "حاصل ۱۲۰ + ۲۴۵ چند است؟",
                options = listOf("۳۶۵", "۳۵۵", "۳۷۵", "۲۶۵"),
                correctOptionIndex = 0,
                explanation = "۱۰۰+۲۰۰=۳۰۰ و ۲۰+۴۵=۶۵ → ۳۶۵."
            )
        )
    )
}
