package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.LessonMiniCheck
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object CoordinateGraphsContent {

    val module: EducationalModule = EducationalModule(
        id = LearningModuleId.COORDINATE_GRAPHS,
        title = "صفحه مختصات و نمودارها",
        description = "آموزش محورهای مختصات، چهار ناحیه، زوج مرتب، تقارن و انتقال نقاط، فاصله، جدول مقادیر، نمودار خطی، شیب و خط گذرنده از دو نقطه.",
        topicCategory = "مختصات، آمار و مجموعه‌ها",
        educationalLevel = EducationalLevel.LOWER_SECONDARY,
        curriculumNote = "مناسب پایه‌های هفتم تا نهم با صفحهٔ مختصات لمسی و رسم‌کنندهٔ خط.",
        keywords = listOf("مختصات", "زوج مرتب", "شیب خط", "نمودار خطی", "ناحیه", "مبدأ", "تقارن", "انتقال", "عرض از مبدأ"),
        learningObjectives = listOf(
            "خواندن و نمایش دقیق زوج مرتب (x, y) و تشخیص ناحیه یا محور هر نقطه",
            "یافتن قرینهٔ نقطه نسبت به محورهای مختصات و مبدأ و انجام انتقال افقی/عمودی",
            "ساخت جدول مقادیر، رسم خط y = m×x + b و تشخیص خط‌های موازی",
            "محاسبهٔ شیب و معادلهٔ خط گذرنده از دو نقطه و عرض از مبدأ"
        ),
        rememberNotes = listOf(
            "در زوج مرتب (x, y)، عدد اول طول (حرکت افقی) و عدد دوم عرض (حرکت عمودی) است.",
            "نشانه‌ها: ناحیه I (+,+)، ناحیه II (−,+)، ناحیه III (−,−) و ناحیه IV (+,−).",
            "فرمول شیب خط گذرنده از دو نقطه: m = {frac:{sub:y|2} − {sub:y|1}|{sub:x|2} − {sub:x|1}}.",
            "دو خط موازی دارای شیب‌های برابر و عرض از مبدأهای متفاوت هستند."
        ),
        lessons = listOf(
            LessonItem(
                id = "cg_l1",
                title = "۱. محورهای افقی و عمودی و مبدأ",
                explanation = "صفحهٔ مختصات از دو محور عمود بر هم تشکیل شده است: محور افقی (x یا طول‌ها) و محور عمودی (y یا عرض‌ها). محل برخورد این دو محور «مبدأ مختصات» با مختصات (0, 0) است.",
                formula = "مبدأ = (0, 0)",
                visual = VisualSpec.CoordinatePointSpec(listOf(0 to 0), "مبدأ مختصات در تقاطع دو محور"),
                keyPoint = "سمت راست و بالا جهت‌های مثبت؛ سمت چپ و پایین جهت‌های منفی هستند.",
                gradeLabel = "ششم و هفتم",
                commonMistake = "جابه‌جا گرفتن محور افقی (x) با محور عمودی (y).",
                realLifeUse = "نقشه‌های شهری، دستگاه موقعیت‌یاب و صفحه‌نمایش رایانه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "cg_mc1",
                        prompt = "مختصات محل تقاطع محورهای طول و عرض چیست؟",
                        options = listOf("(0, 0)", "(1, 0)", "(0, 1)", "(1, 1)"),
                        correctOptionIndex = 0,
                        explanation = "دو محور در مبدأ مختصات (0, 0) یکدیگر را قطع می‌کنند."
                    )
                )
            ),
            LessonItem(
                id = "cg_l2",
                title = "۲. زوج مرتب و ترتیب طول و عرض",
                explanation = "جایگاه هر نقطه با یک زوج مرتب (x, y) مشخص می‌شود. ابتدا به اندازهٔ x روی محور افقی و سپس به اندازهٔ y در جهت عمودی حرکت می‌کنیم.",
                formula = "(x, y) ≠ (y, x)  (وقتی x ≠ y)",
                visual = VisualSpec.CoordinatePointSpec(listOf(3 to 1, 1 to 3), "مقایسهٔ (3, 1) با (1, 3)"),
                keyPoint = "ترتیب اعداد بسیار مهم است؛ نقطهٔ (3, 1) با (1, 3) کاملاً متفاوت است.",
                gradeLabel = "ششم و هفتم",
                commonMistake = "خواندن مقدار عمودی قبل از مقدار افقی.",
                realLifeUse = "یافتن ردیف و شمارهٔ صندلی در سالن یا مهره‌ها در صفحهٔ شطرنج.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "cg_mc2",
                        prompt = "در نقطهٔ (−2, 5)، طول (x) کدام عدد است؟",
                        mathExpression = "(−2, 5)",
                        options = listOf("−2", "5", "3", "−5"),
                        correctOptionIndex = 0,
                        explanation = "مؤلفهٔ اول زوج مرتب طول (x) است، پس −2."
                    )
                )
            ),
            LessonItem(
                id = "cg_l3",
                title = "۳. چهار ناحیهٔ صفحه مختصات",
                explanation = "دو محور مختصات صفحه را به چهار ناحیه تقسیم می‌کنند که از بالا-راست در خلاف جهت عقربه‌های ساعت شماره‌گذاری می‌شوند: I، II، III و IV.",
                formula = "I:(+,+) | II:(−,+) | III:(−,−) | IV:(+,−)",
                visual = VisualSpec.CoordinatePointSpec(listOf(2 to 3, -3 to 2, -2 to -2, 3 to -1), "یک نقطه در هر یک از ۴ ناحیه"),
                keyPoint = "نقطه‌هایی که روی محورها هستند در هیچ‌یک از چهار ناحیه قرار ندارند.",
                gradeLabel = "هفتم",
                commonMistake = "شماره‌گذاری ناحیه‌ها در جهت عقربه‌های ساعت.",
                realLifeUse = "تحلیل سود و زیان در کسب‌وکار و نمایش موقعیت در نمودارهای علمی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "cg_mc3",
                        prompt = "نقطهٔ (−4, −3) در کدام ناحیه قرار دارد؟",
                        mathExpression = "(−4, −3)",
                        options = listOf("ناحیه سوم", "ناحیه اول", "ناحیه دوم", "ناحیه چهارم"),
                        correctOptionIndex = 0,
                        explanation = "وقتی هم x و هم y منفی باشند نقطه در ناحیه سوم (III) است."
                    )
                )
            ),
            LessonItem(
                id = "cg_l4",
                title = "۴. نقطه‌های روی محور x و محور y",
                explanation = "هر نقطه‌ای که روی محور افقی (x) باشد عرض صفر دارد: (x, 0). هر نقطه‌ای که روی محور عمودی (y) باشد طول صفر دارد: (0, y).",
                formula = "محور x: y = 0  |  محور y: x = 0",
                visual = VisualSpec.CoordinatePointSpec(listOf(4 to 0, 0 to 3, -3 to 0), "نقطه‌های قرارگرفته روی دو محور"),
                keyPoint = "نقطهٔ (0, 5) روی محور y قرار دارد، نه روی محور x.",
                gradeLabel = "هفتم",
                commonMistake = "فکر کردن اینکه نقطهٔ (0, 5) روی محور x قرار می‌گیرد.",
                realLifeUse = "یافتن مقدار اولیهٔ نمودار در زمان صفر (t = 0).",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "cg_mc4",
                        prompt = "نقطهٔ (0, −4) روی کدام محور قرار دارد؟",
                        mathExpression = "(0, −4)",
                        options = listOf("محور عمودی (y)", "محور افقی (x)", "ناحیه سوم", "ناحیه چهارم"),
                        correctOptionIndex = 0,
                        explanation = "چون طول x = 0 است، نقطه روی محور عمودی y است."
                    )
                )
            ),
            LessonItem(
                id = "cg_l5",
                title = "۵. تقارن نقطه نسبت به محورها",
                explanation = "در تقارن نسبت به محور x فقط علامت y عوض می‌شود: (x, −y). در تقارن نسبت به محور y فقط علامت x عوض می‌شود: (−x, y).",
                formula = "محور x: (x, −y)  |  محور y: (−x, y)",
                visual = VisualSpec.CoordinatePointSpec(listOf(3 to 2, -3 to 2, 3 to -2), "قرینهٔ (3, 2) نسبت به محورهای x و y"),
                keyPoint = "فاصلهٔ یک نقطه و قرینه‌اش تا محور تقارن دقیقاً برابر است.",
                gradeLabel = "هفتم و هشتم",
                commonMistake = "عوض کردن علامت x هنگام تقارن نسبت به محور x.",
                realLifeUse = "طراحی گرافیک، آینه‌کاری و انیمیشن‌سازی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "cg_mc5",
                        prompt = "قرینهٔ نقطهٔ (2, −5) نسبت به محور x چیست؟",
                        mathExpression = "(2, −5) ⇄ ?",
                        options = listOf("(2, 5)", "(−2, −5)", "(−2, 5)", "(−5, 2)"),
                        correctOptionIndex = 0,
                        explanation = "در تقارن نسبت به محور x فقط علامت عرض (y) تغییر می‌کند."
                    )
                )
            ),
            LessonItem(
                id = "cg_l6",
                title = "۶. تقارن نسبت به مبدأ مختصات",
                explanation = "قرینهٔ نقطهٔ (x, y) نسبت به مبدأ (0, 0) با عوض کردن علامت هر دو مؤلفه به دست می‌آید: (−x, −y). این کار معادل یک دوران 180° دور مبدأ است.",
                formula = "(x, y) ⇄ (−x, −y) نسبت به مبدأ",
                visual = VisualSpec.CoordinatePointSpec(listOf(2 to 3, -2 to -3), "قرینهٔ (2, 3) نسبت به مبدأ: (−2, −3)"),
                keyPoint = "تقارن نسبت به مبدأ مثل انجام دو تقارن پشت‌سرهم نسبت به محور x و محور y است.",
                gradeLabel = "هشتم",
                commonMistake = "جابه‌جا کردن جای x و y در تقارن نسبت به مبدأ.",
                realLifeUse = "بررسی تقارن مرکزی در لوگوها و چرخ‌دنده‌ها.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "cg_mc6",
                        prompt = "قرینهٔ نقطهٔ (−3, 4) نسبت به مبدأ کدام است؟",
                        mathExpression = "(−3, 4) ⇄ ?",
                        options = listOf("(3, −4)", "(−3, −4)", "(3, 4)", "(4, −3)"),
                        correctOptionIndex = 0,
                        explanation = "هر دو علامت قرینه می‌شوند: (3, −4)."
                    )
                )
            ),
            LessonItem(
                id = "cg_l7",
                title = "۷. انتقال نقطه در صفحهٔ مختصات",
                explanation = "برای حرکت به راست مقدار x زیاد و به چپ مقدار x کم می‌شود. برای حرکت به بالا مقدار y زیاد و به پایین مقدار y کم می‌شود.",
                formula = "راست (+a) · چپ (−a) · بالا (+b) · پایین (−b)",
                visual = VisualSpec.CoordinatePointSpec(listOf(-2 to 1, 2 to 3), "انتقال 4 واحد راست و 2 واحد بالا"),
                keyPoint = "تغییر افقی فقط روی x و تغییر عمودی فقط روی y اثر می‌گذارد.",
                gradeLabel = "هفتم",
                commonMistake = "اضافه کردن حرکت عمودی به x و افقی به y.",
                realLifeUse = "حرکت شخصیت‌ها در بازی‌های رایانه‌ای و جابه‌جایی مکان‌نما.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "cg_mc7",
                        prompt = "اگر نقطهٔ (1, −2) را 3 واحد به راست و 4 واحد به بالا ببریم به کجا می‌رسد؟",
                        mathExpression = "(1 + 3, −2 + 4)",
                        options = listOf("(4, 2)", "(−2, 2)", "(4, −6)", "(2, 4)"),
                        correctOptionIndex = 0,
                        explanation = "x: 1 + 3 = 4 و y: −2 + 4 = 2."
                    )
                )
            ),
            LessonItem(
                id = "cg_l8",
                title = "۸. فاصلهٔ دو نقطه روی خط افقی یا عمودی",
                explanation = "اگر دو نقطه عرض یکسان داشته باشند روی یک خط افقی‌اند و فاصله برابر قدرمطلق تفاضل طول‌هاست. اگر طول یکسان داشته باشند فاصله برابر قدرمطلق تفاضل عرض‌هاست.",
                formula = "افقی: {abs:{sub:x|2} − {sub:x|1}}  |  عمودی: {abs:{sub:y|2} − {sub:y|1}}",
                visual = VisualSpec.CoordinatePointSpec(listOf(-2 to 2, 3 to 2), "فاصله افقی برابر 5 واحد"),
                keyPoint = "فاصله همیشه عددی غیرمنفی است.",
                gradeLabel = "هفتم و هشتم",
                commonMistake = "گزارش فاصله به‌صورت عدد منفی.",
                realLifeUse = "اندازه‌گیری فاصلهٔ بین دو خیابان موازی یا دو طبقهٔ ساختمان.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "cg_mc8",
                        prompt = "فاصلهٔ دو نقطهٔ (−3, 2) و (4, 2) چند واحد است؟",
                        mathExpression = "{abs:4 − (−3)}",
                        options = listOf("7", "1", "−7", "4"),
                        correctOptionIndex = 0,
                        explanation = "4 − (−3) = 4 + 3 = 7 واحد."
                    )
                )
            ),
            LessonItem(
                id = "cg_l9",
                title = "۹. جدول مقادیر و عضویت روی خط",
                explanation = "برای ساخت جدول مقادیر معادله‌ای مثل y = 2x + 1، چند مقدار ساده برای x می‌گذاریم و y متناظر را حساب می‌کنیم. اگر مختصات نقطه‌ای معادله را برقرار کند، روی خط قرار دارد.",
                formula = "y = 2x + 1  ⇒  (0, 1) , (1, 3) , (2, 5)",
                visual = VisualSpec.ProportionTableSpec(
                    topHeader = "x",
                    bottomHeader = "y",
                    columns = listOf("0" to "1", "1" to "3", "2" to "5", "3" to "7")
                ),
                keyPoint = "برای رسم یک خط راست دانستن حداقل دو نقطهٔ مختلف کافی است.",
                gradeLabel = "هشتم",
                commonMistake = "محاسبهٔ نادرست y برای x منفی.",
                realLifeUse = "نمایش هزینه بر حسب ساعت کار در یک جدول تعرفه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "cg_mc9",
                        prompt = "در رابطهٔ y = 3x − 1، اگر x = 2 باشد مقدار y چند است؟",
                        mathExpression = "3(2) − 1",
                        options = listOf("5", "7", "6", "4"),
                        correctOptionIndex = 0,
                        explanation = "3 × 2 − 1 = 5."
                    )
                )
            ),
            LessonItem(
                id = "cg_l10",
                title = "۱۰. نمودار خطی و عرض از مبدأ",
                explanation = "نمودار معادلهٔ y = m×x + b یک خط راست است. عدد b «عرض از مبدأ» نام دارد و نشان می‌دهد خط محور عمودی y را در نقطهٔ (0, b) قطع می‌کند.",
                formula = "y = m×x + b  ⇒  عرض از مبدأ = (0, b)",
                visual = VisualSpec.LinearGraphSpec(slopeNum = 1, slopeDen = 1, intercept = 2, highlightPoints = listOf(0 to 2, 2 to 4), label = "خط y = x + 2 با عرض از مبدأ 2"),
                keyPoint = "اگر b = 0 باشد، خط دقیقاً از مبدأ مختصات (0, 0) می‌گذرد.",
                gradeLabel = "هشتم و نهم",
                commonMistake = "اشتباه گرفتن شیب (ضریب x) با عرض از مبدأ (عدد ثابت).",
                realLifeUse = "نمایش ورودی ثابت تاکسی (b) به همراه کرایهٔ هر کیلومتر (m).",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "cg_mc10",
                        prompt = "خط y = 2x − 3 محور y را در چه عرضی قطع می‌کند؟",
                        mathExpression = "x = 0  ⇒  y = ?",
                        options = listOf("−3", "2", "3", "−2"),
                        correctOptionIndex = 0,
                        explanation = "با قرار دادن x = 0 مقدار y = −3 می‌شود."
                    )
                )
            ),
            LessonItem(
                id = "cg_l11",
                title = "۱۱. مفهوم شیب خط و جهت حرکت",
                explanation = "شیب خط میزان تیزی و جهت آن را از چپ به راست نشان می‌دهد: شیب مثبت یعنی خط صعودی، شیب منفی یعنی خط نزولی و شیب صفر یعنی خط کاملاً افقی.",
                formula = "m > 0 صعودی  |  m < 0 نزولی  |  m = 0 افقی",
                visual = VisualSpec.LinearGraphSpec(slopeNum = -1, slopeDen = 1, intercept = 1, highlightPoints = listOf(0 to 1, 2 to -1), label = "خط نزولی با شیب منفی m = −1"),
                keyPoint = "هرچه قدرمطلق شیب بزرگ‌تر باشد، خط پرشیب‌تر (نزدیک‌تر به عمودی) است.",
                gradeLabel = "هشتم و نهم",
                commonMistake = "خواندن شیب خط از راست به چپ و برعکس تشخیص دادن صعودی یا نزولی.",
                realLifeUse = "شیب جاده‌های کوهستانی، رمپ‌های ویلچر و سرعت در نمودار مکان-زمان.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "cg_mc11",
                        prompt = "خط با معادلهٔ y = −3x + 4 از چپ به راست چگونه حرکت می‌کند؟",
                        mathExpression = "m = −3",
                        options = listOf("نزولی (رو به پایین)", "صعودی (رو به بالا)", "کاملاً افقی", "کاملاً عمودی"),
                        correctOptionIndex = 0,
                        explanation = "چون شیب −3 منفی است، خط نزولی است."
                    )
                )
            ),
            LessonItem(
                id = "cg_l12",
                title = "۱۲. محاسبهٔ شیب خط از روی دو نقطه",
                explanation = "شیب خط گذرنده از دو نقطه برابر تغییر عمودی (تفاوت yها) تقسیم بر تغییر افقی (تفاوت xها) است.",
                formula = "m = {frac:{sub:y|2} − {sub:y|1}|{sub:x|2} − {sub:x|1}}",
                visual = VisualSpec.LinearGraphSpec(slopeNum = 2, slopeDen = 1, intercept = -1, highlightPoints = listOf(1 to 1, 2 to 3), label = "شیب خط از (1, 1) تا (2, 3) برابر 2"),
                keyPoint = "حتماً ترتیب نقطه‌ها را در صورت و مخرج یکسان نگه دارید.",
                gradeLabel = "نهم",
                commonMistake = "نوشتن تغییر x در صورت و تغییر y در مخرج کسر شیب.",
                realLifeUse = "محاسبهٔ سرعت متوسط از روی دو نقطهٔ نمودار مسافت-زمان.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "cg_mc12",
                        prompt = "شیب خط گذرنده از (1, 2) و (3, 8) چند است؟",
                        mathExpression = "{frac:8 − 2|3 − 1}",
                        options = listOf("3", "2", "6", "4"),
                        correctOptionIndex = 0,
                        explanation = "(8 − 2) ÷ (3 − 1) = 6 ÷ 2 = 3."
                    )
                )
            ),
            LessonItem(
                id = "cg_l13",
                title = "۱۳. خط‌های افقی، عمودی و موازی",
                explanation = "خط افقی شکل y = c دارد و شیب آن صفر است. خط عمودی شکل x = c دارد و شیب آن تعریف‌نشده است. دو خط موازی همیشه شیب یکسان دارند.",
                formula = "افقی: m = 0  |  عمودی: m تعریف‌نشده  |  موازی: {sub:m|1} = {sub:m|2}",
                visual = VisualSpec.LinearGraphSpec(slopeNum = 0, slopeDen = 1, intercept = 2, highlightPoints = listOf(-2 to 2, 2 to 2), label = "خط افقی y = 2 با شیب 0"),
                keyPoint = "در خط عمودی مخرج شیب صفر می‌شود، به همین دلیل شیب تعریف‌نشده است.",
                gradeLabel = "نهم",
                commonMistake = "نوشتن شیب خط عمودی برابر صفر به جای تعریف‌نشده.",
                realLifeUse = "بررسی موازی بودن مسیرها یا ثابت بودن دما در نمودار.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "cg_mc13",
                        prompt = "کدام خط با خط y = 3x + 2 موازی است؟",
                        mathExpression = "m = 3",
                        options = listOf("y = 3x − 5", "y = −3x + 2", "y = 2x + 3", "y = x + 2"),
                        correctOptionIndex = 0,
                        explanation = "خط موازی باید همان شیب 3 را داشته باشد."
                    )
                )
            ),
            LessonItem(
                id = "cg_l14",
                title = "۱۴. یافتن معادلهٔ خط گذرنده از دو نقطه",
                explanation = "ابتدا با دو نقطه شیب m را حساب می‌کنیم، سپس مختصات یکی از نقطه‌ها را در y = m×x + b می‌گذاریم تا عرض از مبدأ b به دست آید.",
                formula = "b = {sub:y|1} − m×{sub:x|1}  ⇒  y = m×x + b",
                visual = VisualSpec.LinearGraphSpec(slopeNum = 1, slopeDen = 1, intercept = 1, highlightPoints = listOf(1 to 2, 3 to 4), label = "خط گذرنده از (1, 2) و (3, 4): y = x + 1"),
                keyPoint = "در پایان، نقطهٔ دوم را در معادلهٔ نهایی امتحان کنید تا از درستی آن مطمئن شوید.",
                gradeLabel = "نهم",
                commonMistake = "فراموش کردن محاسبهٔ b و نوشتن معادله فقط به شکل y = m×x.",
                realLifeUse = "پیش‌بینی روند رشد یا قیمت بر اساس دو اندازهٔ ثبت‌شده.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "cg_mc14",
                        prompt = "معادلهٔ خط گذرنده از (0, 2) و (2, 6) کدام است؟",
                        mathExpression = "m = {frac:6 − 2|2 − 0} = 2",
                        options = listOf("y = 2x + 2", "y = 2x + 6", "y = 4x + 2", "y = x + 2"),
                        correctOptionIndex = 0,
                        explanation = "شیب برابر 2 و عرض از مبدأ 2 است، پس y = 2x + 2."
                    )
                )
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "cg_e1",
                title = "تشخیص ناحیهٔ یک نقطه",
                problem = "نقطهٔ A(−4, 3) در کدام ناحیه قرار دارد؟",
                steps = listOf(
                    "طول x = −4 منفی است (چپ محور y).",
                    "عرض y = 3 مثبت است (بالای محور x).",
                    "پس در ناحیهٔ دوم است."
                ),
                finalAnswer = "ناحیه دوم",
                visual = VisualSpec.CoordinatePointSpec(listOf(-4 to 3), "نقطهٔ (−4, 3)")
            ),
            WorkedExample(
                id = "cg_e2",
                title = "قرینه نسبت به محورها و مبدأ",
                problem = "قرینهٔ نقطهٔ (3, −2) را نسبت به محور x، محور y و مبدأ بیابید.",
                steps = listOf(
                    "نسبت به محور x: (3, 2).",
                    "نسبت به محور y: (−3, −2).",
                    "نسبت به مبدأ: (−3, 2)."
                ),
                finalAnswer = "(3, 2) | (−3, −2) | (−3, 2)"
            ),
            WorkedExample(
                id = "cg_e3",
                title = "انتقال نقطه",
                problem = "نقطهٔ (−1, 2) پس از 4 واحد حرکت به راست و 5 واحد به پایین کجا می‌رود؟",
                steps = listOf(
                    "طول جدید: −1 + 4 = 3.",
                    "عرض جدید: 2 − 5 = −3."
                ),
                finalAnswer = "(3, −3)"
            ),
            WorkedExample(
                id = "cg_e4",
                title = "فاصلهٔ دو نقطه",
                problem = "فاصلهٔ دو نقطهٔ (−2, 4) و (5, 4) را بیابید.",
                steps = listOf(
                    "عرض‌ها برابرند پس خط افقی است.",
                    "فاصله = {abs:5 − (−2)} = 7."
                ),
                finalAnswer = "7 واحد"
            ),
            WorkedExample(
                id = "cg_e5",
                title = "ساخت جدول مقادیر",
                problem = "سه نقطه از خط y = 2x − 1 را به دست آورید.",
                steps = listOf(
                    "x = 0 ⇒ y = −1 ← (0, −1).",
                    "x = 1 ⇒ y = 1 ← (1, 1).",
                    "x = 2 ⇒ y = 3 ← (2, 3)."
                ),
                finalAnswer = "(0, −1) , (1, 1) , (2, 3)",
                visual = VisualSpec.LinearGraphSpec(2, 1, -1, listOf(0 to -1, 1 to 1, 2 to 3))
            ),
            WorkedExample(
                id = "cg_e6",
                title = "محاسبهٔ شیب خط",
                problem = "شیب خط گذرنده از نقاط (1, 2) و (3, 8) را بیابید.",
                steps = listOf(
                    "تغییر عرض: 8 − 2 = 6.",
                    "تغییر طول: 3 − 1 = 2.",
                    "m = {frac:6|2} = 3."
                ),
                finalAnswer = "m = 3"
            ),
            WorkedExample(
                id = "cg_e7",
                title = "معادلهٔ خط از روی دو نقطه",
                problem = "معادلهٔ خط گذرنده از (1, 4) و (3, 10) را بنویسید.",
                steps = listOf(
                    "m = {frac:10 − 4|3 − 1} = {frac:6|2} = 3.",
                    "جایگذاری (1, 4): 4 = 3(1) + b ⇒ b = 1.",
                    "معادله: y = 3x + 1."
                ),
                finalAnswer = "y = 3x + 1"
            ),
            WorkedExample(
                id = "cg_e8",
                title = "بررسی موازی بودن دو خط",
                problem = "آیا دو خط y = −2x + 5 و y = −2x − 3 موازی‌اند؟",
                steps = listOf(
                    "شیب خط اول −2 و شیب خط دوم −2 است.",
                    "عرض از مبدأها متفاوت‌اند (5 ≠ −3).",
                    "پس دو خط موازی و بدون نقطهٔ تقاطع هستند."
                ),
                finalAnswer = "بله، موازی هستند"
            )
        ),
        questions = emptyList()
    )
}
