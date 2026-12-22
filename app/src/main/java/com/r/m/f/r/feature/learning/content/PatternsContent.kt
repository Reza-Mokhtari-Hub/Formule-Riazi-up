package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.LessonMiniCheck
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object PatternsContent {

    val module: EducationalModule = EducationalModule(
        id = LearningModuleId.PATTERNS_SEQUENCES,
        title = "الگوها و دنباله‌ها",
        description = "کشف قانون الگوهای شکلی و عددی، دنباله‌های حسابی (افزایشی/کاهشی) و هندسی (ضربی)، یافتن جملهٔ عمومی، جای خالی و تشخیص عدد نادرست.",
        topicCategory = "جبر و الگوها",
        educationalLevel = EducationalLevel.ELEMENTARY_AND_LOWER_SECONDARY,
        curriculumNote = "مناسب پایه‌های چهارم تا نهم با نمایش‌های شکلی، جدول شماره مرحله و قوس‌های اختلاف.",
        keywords = listOf("الگو", "دنباله", "جمله عمومی", "الگوی شکلی", "افزایشی", "کاهشی", "ضربی", "اعداد مثلثی", "مربع کامل"),
        learningObjectives = listOf(
            "تشخیص و بیان قانون رشد در الگوهای شکلی و عددی",
            "یافتن جملهٔ بعدی، جملهٔ گمشده و تشخیص عدد نادرست در دنباله‌ها",
            "ساخت رابطهٔ جملهٔ عمومی (بر حسب n) و محاسبهٔ جمله‌های دور",
            "تمیز دادن الگوی حسابی، ضربی، مربع کامل، مثلثی و اختلاف‌های فزاینده"
        ),
        rememberNotes = listOf(
            "برای کشف قانون، اول اختلاف دو جملهٔ متوالی را بسنجید؛ اگر ثابت نبود نسبت آن‌ها را بررسی کنید.",
            "فرمول جملهٔ nام در الگوی افزایشی یا کاهشی ثابت: {sub:a|n} = {sub:a|1} + (n − 1) × d.",
            "الگوی ضربی (هندسی) بسیار سریع‌تر از الگوی افزایشی (حسابی) رشد می‌کند.",
            "برای ساخت جملهٔ عمومی خطی، ضریب n همان اختلاف ثابت است و عدد ثابت از امتحان n = 1 به دست می‌آید."
        ),
        lessons = listOf(
            LessonItem(
                id = "ps_l1",
                title = "۱. مفهوم الگو و کشف قانون",
                explanation = "الگو رابطه‌ای منظم و تکرارشونده میان اعداد یا شکل‌هاست. اگر قانون تغییر دو جملهٔ متوالی را پیدا کنیم، می‌توانیم هر جملهٔ بعدی را با اطمینان پیش‌بینی کنیم.",
                formula = "2 , 5 , 8 , 11 , …  (+3)",
                visual = VisualSpec.SequenceDifferenceSpec(
                    terms = listOf(2, 5, 8, 11, 14),
                    differences = listOf(3, 3, 3, 3),
                    label = "اختلاف ثابت +3 میان جمله‌های متوالی"
                ),
                keyPoint = "برای مطمئن شدن از قانون، حداقل سه جفت جملهٔ متوالی را بررسی کنید.",
                gradeLabel = "چهارم و پنجم",
                commonMistake = "حدس زدن قانون فقط با دیدن دو عدد اول، بدون آزمایش بقیهٔ جمله‌ها.",
                realLifeUse = "تشخیص روزهای تعطیل روی تقویم، شمارهٔ صفحات کتاب و ریتم موسیقی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ps_mc1",
                        prompt = "جملهٔ بعدی در دنبالهٔ 3 , 7 , 11 , 15 , … کدام است؟",
                        mathExpression = "3, 7, 11, 15, ?",
                        options = listOf("19", "18", "20", "17"),
                        correctOptionIndex = 0,
                        explanation = "هر مرحله 4 واحد اضافه می‌شود: 15 + 4 = 19."
                    )
                )
            ),
            LessonItem(
                id = "ps_l2",
                title = "۲. الگوهای شکلی ساده (افزایش ثابت)",
                explanation = "در الگوهای شکلی، تعداد کاشی‌ها یا مهره‌ها از یک شکل به شکل بعد بر اساس یک قاعدهٔ دیداری زیاد می‌شود. تبدیل شکل به جدول اعداد کشف قانون را آسان می‌کند.",
                formula = "شکل 1 ← 2 | شکل 2 ← 4 | شکل 3 ← 6 | n ← 2n",
                visual = VisualSpec.PatternSequenceSpec(listOf(2, 4, 6, 8), "افزایش منظم ۲ مهره در هر شکل"),
                keyPoint = "همیشه بخشی از شکل را که ثابت می‌ماند از بخشی که هر بار اضافه می‌شود جدا کنید.",
                gradeLabel = "پنجم و ششم",
                commonMistake = "شمردن نادرست کاشی‌های گوشه‌ای مشترک بین ردیف و ستون.",
                realLifeUse = "چیدمان صندلی‌ها دور میزهای متصل در سالن غذاخوری یا کاشی‌کاری.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ps_mc2",
                        prompt = "اگر شکل 1 دارای 3 مهره، شکل 2 دارای 5 مهره و شکل 3 دارای 7 مهره باشد، شکل 4 چند مهره دارد؟",
                        mathExpression = "3, 5, 7, ?",
                        options = listOf("9", "8", "10", "11"),
                        correctOptionIndex = 0,
                        explanation = "هر شکل 2 مهره اضافه می‌کند: 7 + 2 = 9."
                    )
                )
            ),
            LessonItem(
                id = "ps_l3",
                title = "۳. الگوهای شکلی زاویه‌ای (حرف L)",
                explanation = "در الگوی L، در هر مرحله یک کاشی به بازوی افقی و یک کاشی به بازوی عمودی اضافه می‌شود. پس تعداد کل کاشی‌های شکل nام برابر 2n − 1 است.",
                formula = "1 , 3 , 5 , 7 , …  ⇒  2n − 1",
                visual = VisualSpec.FiguralPatternSpec(
                    stageCounts = listOf(1, 3, 5, 7),
                    shapeKind = "L",
                    label = "الگوی شکلی L با افزایش ۲ تایی"
                ),
                keyPoint = "مجموع اولین اعداد فرد متوالی همیشه یک عدد مربع کامل است: 1 + 3 + 5 = 9.",
                gradeLabel = "ششم و هفتم",
                commonMistake = "نوشتن رابطهٔ 2n به جای 2n − 1 به دلیل دوباره شمردن کاشی گوشه.",
                realLifeUse = "طراحی حاشیه‌های پله‌ای و برآورد تعداد آجرهای گوشهٔ ساختمان.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ps_mc3",
                        prompt = "در الگوی شکلی L با فرمول 2n − 1، شکل ششم چند کاشی دارد؟",
                        mathExpression = "2(6) − 1",
                        options = listOf("11", "12", "13", "10"),
                        correctOptionIndex = 0,
                        explanation = "2 × 6 − 1 = 12 − 1 = 11."
                    )
                )
            ),
            LessonItem(
                id = "ps_l4",
                title = "۴. الگوی افزایشی ثابت (حسابی)",
                explanation = "اگر اختلاف هر دو جملهٔ متوالی عددی ثابت و مثبت (d > 0) باشد، به آن دنبالهٔ افزایشی یا حسابی می‌گوییم.",
                formula = "{sub:a|n} = {sub:a|1} + (n − 1) × d",
                visual = VisualSpec.SequenceDifferenceSpec(
                    terms = listOf(4, 9, 14, 19, 24),
                    differences = listOf(5, 5, 5, 5),
                    label = "دنباله حسابی با گام +5"
                ),
                keyPoint = "برای رفتن از جملهٔ اول به جملهٔ nام فقط (n − 1) بار گام d برداشته می‌شود.",
                gradeLabel = "ششم و هفتم",
                commonMistake = "ضرب کردن n به جای (n − 1) در اختلاف ثابت d.",
                realLifeUse = "افزایش منظم پس‌انداز هفتگی با مبلغ ثابت.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ps_mc4",
                        prompt = "جملهٔ پنجم دنباله‌ای که از 4 شروع شده و 5 تا 5 تا زیاد می‌شود کدام است؟",
                        mathExpression = "4 + (5 − 1) × 5",
                        options = listOf("24", "29", "20", "25"),
                        correctOptionIndex = 0,
                        explanation = "4 + 4 × 5 = 24."
                    )
                )
            ),
            LessonItem(
                id = "ps_l5",
                title = "۵. الگوی کاهشی و رسیدن به اعداد منفی",
                explanation = "در الگوی کاهشی، اختلاف ثابت منفی است (d < 0). اگر کاهش ادامه پیدا کند، دنباله پس از عبور از صفر وارد اعداد صحیح منفی می‌شود.",
                formula = "12 , 8 , 4 , 0 , −4 , …  (−4)",
                visual = VisualSpec.SequenceDifferenceSpec(
                    terms = listOf(12, 8, 4, 0, -4),
                    differences = listOf(-4, -4, -4, -4),
                    label = "دنباله کاهشی با عبور از صفر"
                ),
                keyPoint = "وقتی عدد کوچک‌تر از عدد قبلی است، حتماً علامت d را منفی بنویسید.",
                gradeLabel = "هفتم",
                commonMistake = "متوقف شدن در صفر و اشتباه در حساب کردن 0 − 4 = −4.",
                realLifeUse = "افت دمای هوا در شب به ازای هر ساعت یا کاهش شارژ باتری.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ps_mc5",
                        prompt = "عدد بعدی در الگوی 10 , 6 , 2 , … چیست؟",
                        mathExpression = "10, 6, 2, ?",
                        options = listOf("−2", "−4", "0", "2"),
                        correctOptionIndex = 0,
                        explanation = "هر مرحله 4 تا کم می‌شود: 2 − 4 = −2."
                    )
                )
            ),
            LessonItem(
                id = "ps_l6",
                title = "۶. الگوی ضربی (دنبالهٔ هندسی)",
                explanation = "در الگوی ضربی، هر جمله از ضرب جملهٔ قبل در یک عدد ثابت (نسبت ثابت) به دست می‌آید. در نتیجه نسبت هر جمله به جملهٔ قبلش همواره یکسان است.",
                formula = "2 , 6 , 18 , 54 , …  (×3)  ⇒  {sub:a|n} = {sub:a|1} × {pow:r|n−1}",
                visual = VisualSpec.SequenceDifferenceSpec(
                    terms = listOf(2, 6, 18, 54),
                    differences = listOf(3, 3, 3),
                    isGeometric = true,
                    label = "نسبت ضربی ثابت ×3"
                ),
                keyPoint = "در الگوی ضربی اگر نسبت بین 0 و 1 باشد (مثل نصف شدن)، جمله‌ها کوچک‌تر می‌شوند.",
                gradeLabel = "هفتم و هشتم",
                commonMistake = "اشتباه گرفتن الگوی ضربی 2, 4, 8 با جمع ثابت (+2) و نوشتن 10 به جای 16.",
                realLifeUse = "تقسیم سلولی، انتشار یک پیام در شبکه و محاسبهٔ سود مرکب.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ps_mc6",
                        prompt = "جملهٔ چهارم الگوی ضربی 3 , 6 , 12 , … کدام است؟",
                        mathExpression = "3, 6, 12, ?",
                        options = listOf("24", "18", "15", "36"),
                        correctOptionIndex = 0,
                        explanation = "هر جمله 2 برابر می‌شود: 12 × 2 = 24."
                    )
                )
            ),
            LessonItem(
                id = "ps_l7",
                title = "۷. کشف فرمول جملهٔ عمومی از جدول",
                explanation = "برای نوشتن فرمول خطی بر حسب شمارهٔ مرحله (n)، ابتدا مقدار افزایش ثابت را به‌عنوان ضریب n می‌گذاریم. سپس با امتحان n = 1 مقدار ثابتِ جمع یا کم‌شده را پیدا می‌کنیم.",
                formula = "5 , 8 , 11 , 14  ⇒  d = 3  ⇒  3(1) + 2 = 5  ⇒  3n + 2",
                visual = VisualSpec.ProportionTableSpec(
                    topHeader = "شماره (n)",
                    bottomHeader = "مقدار",
                    columns = listOf("1" to "5", "2" to "8", "3" to "11", "4" to "14")
                ),
                keyPoint = "همیشه فرمول ساخته‌شده را با جملهٔ دوم یا سوم نیز دوباره آزمایش کنید.",
                gradeLabel = "هفتم و هشتم",
                commonMistake = "نوشتن جملهٔ اول به جای عدد ثابت در فرمول (مثل 3n + 5 به جای 3n + 2).",
                realLifeUse = "پیش‌بینی تعداد مصالح یا هزینه برای مرحلهٔ پنجاهم بدون نوشتن همهٔ مراحل.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ps_mc7",
                        prompt = "جملهٔ nام دنبالهٔ 7 , 9 , 11 , 13 , … کدام است؟",
                        mathExpression = "7, 9, 11, 13, …",
                        options = listOf("2n + 5", "2n + 7", "5n + 2", "3n + 4"),
                        correctOptionIndex = 0,
                        explanation = "اختلاف 2 است پس 2n + c. برای n=1: 2+5=7، پس 2n + 5."
                    )
                )
            ),
            LessonItem(
                id = "ps_l8",
                title = "۸. یافتن جمله‌های دور با جملهٔ عمومی",
                explanation = "وقتی فرمول جملهٔ عمومی را داریم، برای یافتن مثلاً جملهٔ بیستم کافی است عدد 20 را به جای n قرار دهیم و عبارت را حساب کنیم.",
                formula = "3n + 4 ,  n = 12  ⇒  3(12) + 4 = 40",
                visual = VisualSpec.EquationStepsSpec(
                    steps = listOf(
                        "2n + 3" to "جمله عمومی",
                        "2(15) + 3" to "جایگذاری n = 15",
                        "30 + 3 = 33" to "جمله پانزدهم"
                    ),
                    label = "محاسبه مستقیم جمله دور"
                ),
                keyPoint = "فرمول جملهٔ عمومی مانند یک ماشین ورودی-خروجی برای همهٔ مراحل است.",
                gradeLabel = "هفتم و هشتم",
                commonMistake = "شمارش اشتباه دستی به جای جایگذاری دقیق در فرمول.",
                realLifeUse = "برآورد تعداد صندلی در ردیف سی‌ام ورزشگاه یا هزینهٔ اشتراک در ماه دوازدهم.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ps_mc8",
                        prompt = "در الگوی 4n − 1 مقدار جملهٔ دهم چند است؟",
                        mathExpression = "4(10) − 1",
                        options = listOf("39", "41", "36", "40"),
                        correctOptionIndex = 0,
                        explanation = "4 × 10 − 1 = 39."
                    )
                )
            ),
            LessonItem(
                id = "ps_l9",
                title = "۹. پیدا کردن شمارهٔ مرحله (n) از روی مقدار",
                explanation = "اگر مقدار یک جمله مشخص باشد و بخواهیم بفهمیم «چندمین جمله» است، جملهٔ عمومی را برابر آن عدد قرار می‌دهیم و یک معادلهٔ ساده برای n حل می‌کنیم.",
                formula = "3n + 2 = 29  ⇒  3n = 27  ⇒  n = 9",
                visual = VisualSpec.EquationStepsSpec(
                    steps = listOf(
                        "3n + 2 = 29" to "تشکیل معادله",
                        "3n = 27" to "کم کردن 2",
                        "n = 9" to "شماره جمله"
                    ),
                    label = "حل معکوس برای یافتن شماره جمله"
                ),
                keyPoint = "شمارهٔ جمله (n) باید یک عدد طبیعی (1, 2, 3, …) باشد؛ اگر کسری شد آن عدد در الگو نیست.",
                gradeLabel = "هشتم",
                commonMistake = "فراموش کردن جمع 1 در فرمول ({frac:{sub:a|n} − {sub:a|1}|d} + 1).",
                realLifeUse = "محاسبهٔ اینکه پس از چند هفته پس‌انداز به مبلغ هدف می‌رسیم.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ps_mc9",
                        prompt = "در دنبالهٔ 2 , 5 , 8 , 11 , … عدد 26 چندمین جمله است؟",
                        mathExpression = "2 + (n − 1)×3 = 26",
                        options = listOf("جمله 9ام", "جمله 8ام", "جمله 10ام", "جمله 7ام"),
                        correctOptionIndex = 0,
                        explanation = "(26 − 2) ÷ 3 + 1 = 24 ÷ 3 + 1 = 9."
                    )
                )
            ),
            LessonItem(
                id = "ps_l10",
                title = "۱۰. یافتن جملهٔ گمشده در میانه و ابتدا",
                explanation = "برای پر کردن جای خالی در یک دنباله، از جمله‌های شناخته‌شده اختلاف یا نسبت را محاسبه می‌کنیم. در الگوی حسابی، جملهٔ میانی میانگین دو همسایهٔ خود است.",
                formula = "6 , __ , 14  ⇒  {frac:6 + 14|2} = 10",
                visual = VisualSpec.SequenceDifferenceSpec(
                    terms = listOf(6, 10, 14, 18),
                    differences = listOf(4, 4, 4),
                    label = "یافتن جمله میانی با اختلاف برابر"
                ),
                keyPoint = "اگر جای خالی جملهٔ اول باشد، اختلاف ثابت را از جملهٔ دوم کم می‌کنیم.",
                gradeLabel = "پنجم تا هفتم",
                commonMistake = "تقسیم اختلاف فاصلهٔ دو عدد بر 1 به جای تقسیم بر تعداد گام‌های بین آن‌ها.",
                realLifeUse = "بازسازی دادهٔ ثبت‌نشده در جدول اندازه‌گیری‌های منظم.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ps_mc10",
                        prompt = "عدد گمشده در دنبالهٔ افزایشی 5 , __ , 17 , 23 چیست؟",
                        mathExpression = "5, __, 17, 23",
                        options = listOf("11", "10", "12", "9"),
                        correctOptionIndex = 0,
                        explanation = "اختلاف ثابت 23 − 17 = 6 است، پس 5 + 6 = 11."
                    )
                )
            ),
            LessonItem(
                id = "ps_l11",
                title = "۱۱. تشخیص عدد نادرست (خطایابی در الگو)",
                explanation = "گاهی در یک دنباله فقط یک عدد با قانون بقیه هماهنگ نیست. با نوشتن اختلاف‌ها در زیر جمله‌ها، دو اختلاف ناسازگار کنار هم عدد اشتباه را نشان می‌دهند.",
                formula = "4 , 7 , 11 , 13 , 16  ⇒  عدد نادرست 11 است (باید 10 باشد)",
                visual = VisualSpec.SequenceDifferenceSpec(
                    terms = listOf(4, 7, 11, 13, 16),
                    differences = listOf(3, 4, 2, 3),
                    label = "دو اختلاف ناهماهنگ کنار عدد 11"
                ),
                keyPoint = "قانون واقعی را از اکثریت اختلاف‌های یکسان تشخیص دهید.",
                gradeLabel = "ششم و هفتم",
                commonMistake = "تغییر دادن چند عدد در دنباله به جای اصلاح همان یک عدد ناهماهنگ.",
                realLifeUse = "شناسایی خطای تایپی یا خطای اندازه‌گیری در داده‌های آزمایشگاهی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ps_mc11",
                        prompt = "کدام عدد در الگوی 2 , 6 , 10 , 15 , 18 اشتباه است؟",
                        mathExpression = "2, 6, 10, 15, 18",
                        options = listOf("15", "10", "18", "6"),
                        correctOptionIndex = 0,
                        explanation = "اختلاف ثابت 4 است، پس به جای 15 باید 14 قرار گیرد."
                    )
                )
            ),
            LessonItem(
                id = "ps_l12",
                title = "۱۲. اعداد مربع کامل و اعداد مثلثی",
                explanation = "اعداد مربع کامل ({pow:n|2}) به‌صورت مربع‌های منظم چیده می‌شوند (1, 4, 9, 16). اعداد مثلثی مانند پلکان ساخته می‌شوند و هر شکل یک ردیف بیشتر از شکل قبل دارد.",
                formula = "مثلثی: {frac:n(n + 1)|2}  |  مربعی: {pow:n|2}",
                visual = VisualSpec.FiguralPatternSpec(
                    stageCounts = listOf(1, 3, 6, 10),
                    shapeKind = "STAIR",
                    label = "الگوی پلکانی اعداد مثلثی: 1، 3، 6، 10"
                ),
                keyPoint = "اختلاف اعداد مربع متوالی، اعداد فرد متوالی است (3, 5, 7, 9).",
                gradeLabel = "ششم و هفتم",
                commonMistake = "اشتباه گرفتن عدد چهارم مثلثی (10) با عدد چهارم مربعی (16).",
                realLifeUse = "شمارش دست‌دادن‌ها در یک گروه، چیدن قوطی‌ها به شکل هرم و شبکهٔ شطرنجی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ps_mc12",
                        prompt = "پنجمین عدد مثلثی کدام است؟",
                        mathExpression = "{frac:5 × 6|2}",
                        options = listOf("15", "14", "20", "16"),
                        correctOptionIndex = 0,
                        explanation = "1 + 2 + 3 + 4 + 5 = 15."
                    )
                )
            ),
            LessonItem(
                id = "ps_l13",
                title = "۱۳. الگوها با اختلاف‌های متغیر (سطح دوم)",
                explanation = "در برخی دنباله‌ها اختلاف‌ها ثابت نیستند اما خودِ اختلاف‌ها الگوی منظمی می‌سازند؛ مثلاً هر بار 1 واحد یا 2 واحد بیشتر می‌شوند.",
                formula = "2 , 3 , 5 , 8 , 12 , …  (+1 , +2 , +3 , +4)",
                visual = VisualSpec.SequenceDifferenceSpec(
                    terms = listOf(2, 3, 5, 8, 12),
                    differences = listOf(1, 2, 3, 4),
                    label = "اختلاف‌ها هر بار 1 واحد رشد می‌کنند"
                ),
                keyPoint = "اگر اختلاف اول منظم نبود، اختلاف‌های دوم (اختلافِ اختلاف‌ها) را بنویسید.",
                gradeLabel = "هفتم تا نهم",
                commonMistake = "تکرار کردن آخرین اختلاف (مثل +4) به جای اضافه کردن 1 واحد (+5).",
                realLifeUse = "مدل‌سازی حرکت شتاب‌دار و رشد پلکانی مراحل بازی‌ها.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ps_mc13",
                        prompt = "در دنبالهٔ 1 , 2 , 4 , 7 , 11 , … عدد بعدی چیست؟",
                        mathExpression = "+1, +2, +3, +4, ?",
                        options = listOf("16", "15", "14", "17"),
                        correctOptionIndex = 0,
                        explanation = "اختلاف بعدی +5 است، پس 11 + 5 = 16."
                    )
                )
            ),
            LessonItem(
                id = "ps_l14",
                title = "۱۴. مقایسه رشد افزایشی با ضربی و مجموع جمله‌ها",
                explanation = "حتی اگر دو دنباله از یک عدد شروع شوند، دنبالهٔ ضربی (مثل ×2) در چند مرحله از دنبالهٔ افزایشی پیشی می‌گیرد. برای مجموع چند جملهٔ اول نیز آن‌ها را دسته‌بندی جفتی می‌کنیم.",
                formula = "1 + 2 + 3 + … + n = {frac:n(n + 1)|2}",
                visual = VisualSpec.FiguralPatternSpec(
                    stageCounts = listOf(1, 4, 9, 16),
                    shapeKind = "SQ",
                    label = "رشد سریع‌تر الگوی مربعی در برابر خطی"
                ),
                keyPoint = "مجموع 4 جملهٔ اول یک الگوی افزایشی با دو برابر میانگین جمله‌های اول و آخر برابر است.",
                gradeLabel = "هشتم و نهم",
                commonMistake = "تصور اینکه افزایش ثابت بزرگ (مثل +10) همیشه از دو برابر شدن سریع‌تر است.",
                realLifeUse = "مقایسهٔ سود ساده با سود مرکب در پس‌انداز بلندمدت.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ps_mc14",
                        prompt = "مجموع ۴ جملهٔ اول دنبالهٔ 2 , 5 , 8 , 11 چند است؟",
                        mathExpression = "2 + 5 + 8 + 11",
                        options = listOf("26", "24", "28", "22"),
                        correctOptionIndex = 0,
                        explanation = "(2 + 11) × 2 = 13 × 2 = 26."
                    )
                )
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "ps_e1",
                title = "یافتن جملهٔ هشتم حسابی",
                problem = "جملهٔ هشتم دنبالهٔ 4 , 7 , 10 , 13 , … را پیدا کنید.",
                steps = listOf(
                    "اختلاف ثابت d = 7 − 4 = 3 و جملهٔ اول {sub:a|1} = 4 است.",
                    "{sub:a|8} = 4 + (8 − 1) × 3 = 4 + 21 = 25."
                ),
                finalAnswer = "25"
            ),
            WorkedExample(
                id = "ps_e2",
                title = "الگوی ضربی (هندسی)",
                problem = "دو جملهٔ بعدی دنبالهٔ 2 , 6 , 18 , … چیست؟",
                steps = listOf(
                    "نسبت دو جملهٔ متوالی: 6 ÷ 2 = 3 و 18 ÷ 6 = 3.",
                    "جملهٔ چهارم: 18 × 3 = 54 و جملهٔ پنجم: 54 × 3 = 162."
                ),
                finalAnswer = "54 و 162"
            ),
            WorkedExample(
                id = "ps_e3",
                title = "تشخیص قانون از جدول",
                problem = "اگر مرحله 1 سه مهره، مرحله 2 پنج مهره و مرحله 3 هفت مهره باشد، مرحله 10 چند مهره دارد؟",
                steps = listOf(
                    "هر مرحله 2 مهره زیاد می‌شود پس ضریب n برابر 2 است.",
                    "برای n = 1 داریم 2(1) + 1 = 3؛ پس فرمول 2n + 1 است.",
                    "مرحله 10: 2(10) + 1 = 21."
                ),
                finalAnswer = "21",
                visual = VisualSpec.PatternSequenceSpec(listOf(3, 5, 7, 9), "رشد ۲ مهره‌ای")
            ),
            WorkedExample(
                id = "ps_e4",
                title = "الگوی شکلی T",
                problem = "در الگوی شکلی T که تعداد کاشی‌هایش 4 , 6 , 8 , … است، شکل دوازدهم چند کاشی دارد؟",
                steps = listOf(
                    "اختلاف ثابت 2 است پس فرمول 2n + 2 می‌شود.",
                    "برای n = 12: 2(12) + 2 = 26."
                ),
                finalAnswer = "26",
                visual = VisualSpec.FiguralPatternSpec(listOf(4, 6, 8, 10), "T", "الگوی شکلی T")
            ),
            WorkedExample(
                id = "ps_e5",
                title = "یافتن شمارهٔ جمله",
                problem = "عدد 47 چندمین جملهٔ دنبالهٔ 5 , 8 , 11 , … است؟",
                steps = listOf(
                    "d = 3 و {sub:a|1} = 5.",
                    "5 + (n − 1) × 3 = 47 ⇒ (n − 1) × 3 = 42.",
                    "n − 1 = 14 ⇒ n = 15."
                ),
                finalAnswer = "جمله 15ام"
            ),
            WorkedExample(
                id = "ps_e6",
                title = "تشخیص عدد اشتباه",
                problem = "در دنبالهٔ 3 , 8 , 13 , 19 , 23 کدام عدد نادرست است و چه باید باشد؟",
                steps = listOf(
                    "اختلاف‌ها: +5 , +5 , +6 , +4.",
                    "قانون واقعی +5 است؛ جملهٔ چهارم باید 13 + 5 = 18 باشد."
                ),
                finalAnswer = "19 نادرست است (صحیح: 18)"
            ),
            WorkedExample(
                id = "ps_e7",
                title = "دنباله با اختلاف فزاینده",
                problem = "دو جملهٔ بعدی دنبالهٔ 3 , 5 , 8 , 12 , … کدام‌اند؟",
                steps = listOf(
                    "اختلاف‌ها به ترتیب +2 , +3 , +4 هستند.",
                    "اختلاف بعدی +5 است: 12 + 5 = 17.",
                    "اختلاف بعد +6 است: 17 + 6 = 23."
                ),
                finalAnswer = "17 و 23"
            ),
            WorkedExample(
                id = "ps_e8",
                title = "مجموع اعداد متوالی",
                problem = "مجموع اعداد 1 تا 10 را بدون جمع یکی‌یکی بیابید.",
                steps = listOf(
                    "فرمول مثلثی: {frac:n(n + 1)|2}.",
                    "برای n = 10: {frac:10 × 11|2} = 55."
                ),
                finalAnswer = "55"
            )
        ),
        questions = emptyList()
    )
}
