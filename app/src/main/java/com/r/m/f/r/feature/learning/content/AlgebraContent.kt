package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.LessonMiniCheck
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object AlgebraContent {

    val module: EducationalModule = EducationalModule(
        id = LearningModuleId.ALGEBRA_EQUATIONS,
        title = "عبارت‌های جبری و معادله",
        description = "آموزش جامع و گام‌به‌گام جمله‌های متشابه، خاصیت توزیع‌پذیری، مدل ترازوی معادله، حل معادلات چندمرحله‌ای، مجهول در دو طرف، مسائل کلامی و بررسی جواب.",
        topicCategory = "جبر و الگوها",
        educationalLevel = EducationalLevel.LOWER_SECONDARY,
        curriculumNote = "مکمل ماشین‌حساب عبارت جبری؛ همسو با برنامهٔ درسی پایه‌های ششم تا نهم با مدل کاشی و ترازو.",
        keywords = listOf("معادله", "مجهول", "عبارت جبری", "ضریب", "متغیر", "جملات متشابه", "توزیع‌پذیری", "ترازو", "ساده‌سازی", "جایگذاری"),
        learningObjectives = listOf(
            "تشخیص دقیق متغیر، ضریب، جملهٔ ثابت و دسته‌بندی جمله‌های متشابه",
            "بسط دادن پرانتز با خاصیت توزیع‌پذیری و ساده‌سازی عبارت‌های جبری چندجمله‌ای",
            "حل معادله‌های یک‌مرحله‌ای، دومرحله‌ای، پرانتزدار و دارای مجهول در دو طرف با مدل ترازو",
            "تبدیل مسائل کلامی واقعی به معادلهٔ جبری و بررسی درستی جواب با جایگذاری"
        ),
        rememberNotes = listOf(
            "فقط جمله‌های متشابه (متغیر و توان دقیقاً یکسان) با هم جمع یا تفریق می‌شوند: 3x + 5x = 8x.",
            "عدد پشت پرانتز باید در تک‌تک جمله‌های داخل پرانتز ضرب شود: k(a + b) = k×a + k×b.",
            "هر عملی که روی یک طرف معادله انجام می‌دهید، باید دقیقاً روی طرف دیگر نیز انجام شود.",
            "همیشه پاسخ نهایی را در معادلهٔ اولیه جایگذاری کنید تا دو طرف مساوی شوند."
        ),
        lessons = listOf(
            LessonItem(
                id = "ae_l1",
                title = "۱. متغیر، مجهول، ضریب و جمله ثابت",
                explanation = "در جبر برای نشان دادن عددی نامعلوم یا متغیر از حروفی مثل x یا y استفاده می‌کنیم. در جملهٔ 5x عدد 5 «ضریب» است و عددی مانند 3 که متغیر ندارد «جملهٔ ثابت» نامیده می‌شود.",
                formula = "5x + 3  ⇒  5(ضریب) · x(متغیر) · 3(ثابت)",
                visual = VisualSpec.AlgebraTilesSpec(xCount = 3, unitCount = 2, label = "مدل کاشی عبارت 3x + 2"),
                keyPoint = "اگر کنار متغیر عددی نوشته نشده باشد (مثل x)، ضریب آن برابر 1 است.",
                gradeLabel = "ششم و هفتم",
                commonMistake = "در عبارت x + 4 برخی ضریب x را صفر می‌پندارند، در حالی که ضریب واقعی آن 1 است.",
                realLifeUse = "محاسبهٔ هزینهٔ تاکسی بر اساس مسافت: هزینه = ورودی ثابت + نرخ × کیلومتر (a×x + b).",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ae_mc1",
                        prompt = "در عبارت 7x + 4 جملهٔ ثابت کدام است؟",
                        mathExpression = "7x + 4",
                        options = listOf("4", "7", "11", "x"),
                        correctOptionIndex = 0,
                        explanation = "جملهٔ ثابت عددی است که بدون متغیر آمده، یعنی 4."
                    )
                )
            ),
            LessonItem(
                id = "ae_l2",
                title = "۲. جمله‌های متشابه و ساده‌سازی",
                explanation = "دو جمله وقتی «متشابه» هستند که بخش حرفی و توان متغیر آن‌ها کاملاً یکسان باشد. برای ساده‌سازی کافی است ضرایب جمله‌های متشابه را با هم جمع یا تفریق کنیم.",
                formula = "4x + 7 + 2x − 3 = (4 + 2)x + (7 − 3) = 6x + 4",
                visual = VisualSpec.AlgebraTilesSpec(xCount = 4, unitCount = 3, negXCount = 1, negUnitCount = 1, label = "ترکیب کاشی‌های مثبت و منفی: 3x + 2"),
                keyPoint = "جمله‌های 3x و 3{pow:x|2} متشابه نیستند چون توان متغیر آن‌ها متفاوت است.",
                gradeLabel = "هفتم",
                commonMistake = "جمع کردن 5x + 3 و نوشتن 8x! عدد ثابت با جملهٔ دارای x جمع نمی‌شود.",
                realLifeUse = "شمارش کالاها در انبار: تعداد جعبه‌های یک‌شکل با هم جمع می‌شوند و با تکی‌ها قاطی نمی‌شوند.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ae_mc2",
                        prompt = "شکل ساده‌شدهٔ عبارت 6x + 5 − 2x − 1 چیست؟",
                        mathExpression = "6x + 5 − 2x − 1",
                        options = listOf("4x + 4", "8x + 6", "4x + 6", "8x + 4"),
                        correctOptionIndex = 0,
                        explanation = "(6 − 2)x + (5 − 1) = 4x + 4."
                    )
                )
            ),
            LessonItem(
                id = "ae_l3",
                title = "۳. ساده‌سازی عبارت‌های چندمتغیره",
                explanation = "وقتی چند متغیر مثل x و y در یک عبارت وجود دارد، هر گروه متغیر را جداگانه با جمله‌های هم‌نوع خود ترکیب می‌کنیم و در نهایت جمله‌های ثابت را می‌نویسیم.",
                formula = "3x + 2y + 4x − y + 5 = 7x + y + 5",
                visual = VisualSpec.EquationStepsSpec(
                    steps = listOf(
                        "3x + 2y + 4x − y" to "عبارت اولیه",
                        "(3x + 4x) + (2y − y)" to "دسته‌بندی متشابه‌ها",
                        "7x + y" to "حاصل ساده"
                    ),
                    label = "مراحل دسته‌بندی متغیرها"
                ),
                keyPoint = "همواره علامت پشت هر جمله (مثبت یا منفی) متعلق به همان جمله است.",
                gradeLabel = "هفتم و هشتم",
                commonMistake = "جا انداختن علامت منفی هنگام جابه‌جایی جملهٔ −y.",
                realLifeUse = "محاسبهٔ فاکتور خرید میوه وقتی قیمت سیب (x) و پرتقال (y) با هم فرق دارد.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ae_mc3",
                        prompt = "حاصل ساده‌شدهٔ 5x + 3y − 2x + y چیست؟",
                        mathExpression = "5x + 3y − 2x + y",
                        options = listOf("3x + 4y", "7x + 4y", "3x + 2y", "7x + 2y"),
                        correctOptionIndex = 0,
                        explanation = "5x − 2x = 3x و 3y + y = 4y، پس 3x + 4y."
                    )
                )
            ),
            LessonItem(
                id = "ae_l4",
                title = "۴. خاصیت توزیع‌پذیری (ضرب در پرانتز)",
                explanation = "اگر عددی پشت پرانتز ضرب شده باشد، آن عدد روی تک‌تک جمله‌های داخل پرانتز پخش (توزیع) می‌شود. سپس اگر جملهٔ متشابهی بیرون پرانتز بود با آن جمع می‌کنیم.",
                formula = "k(a + b) = k×a + k×b  |  3(2x + 5) = 6x + 15",
                visual = VisualSpec.AlgebraTilesSpec(xCount = 6, unitCount = 6, label = "بسط 3(2x + 2): سه دسته از (2x + 2) برابر 6x + 6"),
                keyPoint = "در توزیع یک عدد منفی، علامت تمام جمله‌های داخل پرانتز قرینه می‌شود.",
                gradeLabel = "هفتم و هشتم",
                commonMistake = "ضرب عدد بیرونی فقط در جملهٔ اول و فراموش کردن ضرب آن در عدد ثابت داخل پرانتز.",
                realLifeUse = "محاسبهٔ هزینهٔ چند بستهٔ یکسان که هر بسته شامل کتاب (x) و دفتر (5) است.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ae_mc4",
                        prompt = "بسط عبارت 4(2x − 3) کدام است؟",
                        mathExpression = "4(2x − 3)",
                        options = listOf("8x − 12", "8x − 3", "6x − 12", "8x + 12"),
                        correctOptionIndex = 0,
                        explanation = "4×2x = 8x و 4×(−3) = −12."
                    )
                )
            ),
            LessonItem(
                id = "ae_l5",
                title = "۵. مقداردهی عددی به عبارت جبری",
                explanation = "برای یافتن مقدار عددی یک عبارت جبری، عدد داده‌شده را به جای متغیر درون پرانتز می‌گذاریم و طبق اولویت عملیات (پرانتز، توان، ضرب و تقسیم، جمع و تفریق) حساب می‌کنیم.",
                formula = "x = −2  ⇒  3x + 5 = 3(−2) + 5 = −6 + 5 = −1",
                visual = VisualSpec.EquationStepsSpec(
                    steps = listOf(
                        "3x + 5" to "عبارت جبری",
                        "3(−2) + 5" to "جایگذاری x = −2",
                        "−6 + 5 = −1" to "محاسبه نهایی"
                    ),
                    label = "جایگذاری ایمن با پرانتز"
                ),
                keyPoint = "برای اعداد منفی حتماً مقدار جایگذاری‌شده را داخل پرانتز قرار دهید.",
                gradeLabel = "هفتم",
                commonMistake = "تبدیل کردن 3x برای x = −2 به 3 − 2 = 1 به جای ضرب 3 × (−2) = −6.",
                realLifeUse = "تبدیل دمای سلسیوس به فارنهایت با جایگذاری دما در یک فرمول جبری.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ae_mc5",
                        prompt = "اگر x = 4 باشد، مقدار 2x − 3 چند است؟",
                        mathExpression = "2x − 3 ,  x = 4",
                        options = listOf("5", "11", "2", "6"),
                        correctOptionIndex = 0,
                        explanation = "2 × 4 − 3 = 8 − 3 = 5."
                    )
                )
            ),
            LessonItem(
                id = "ae_l6",
                title = "۶. مفهوم تساوی و مدل ترازوی معادله",
                explanation = "یک معادله مانند ترازویی در حال تعادل است که علامت مساوی وسط آن قرار دارد. هر وزنه یا مقداری که به یک کفه اضافه یا از آن کم کنیم، باید دقیقاً با کفهٔ دیگر هم همین کار را انجام دهیم.",
                formula = "x + 5 = 12  ⇒  x + 5 − 5 = 12 − 5  ⇒  x = 7",
                visual = VisualSpec.BalanceEquationSpec("x + 5", "12", isBalanced = true),
                keyPoint = "اگر یک طرف را بدون تغییر طرف دیگر عوض کنیم، تعادل تساوی از بین می‌رود.",
                gradeLabel = "ششم و هفتم",
                commonMistake = "کم کردن عدد فقط از سمت چپ تساوی و نوشتن جواب نادرست.",
                realLifeUse = "اندازه‌گیری وزن کالاها در ترازوی دوکفه‌ای و حفظ تعادل در مسائل بودجه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ae_mc6",
                        prompt = "در معادلهٔ x + 6 = 15 برای یافتن x چه کاری می‌کنیم؟",
                        mathExpression = "x + 6 = 15",
                        options = listOf("کم کردن 6 از دو طرف", "جمع 6 با دو طرف", "تقسیم دو طرف بر 6", "کم کردن 6 فقط از چپ"),
                        correctOptionIndex = 0,
                        explanation = "عمل معکوس +6 تفریق 6 از هر دو کفهٔ ترازو است."
                    )
                )
            ),
            LessonItem(
                id = "ae_l7",
                title = "۷. حل معادلهٔ یک‌مرحله‌ای (جمع و تفریق)",
                explanation = "برای تنها کردن مجهول در معادله‌های جمعی و تفریقی، از عمل معکوس استفاده می‌کنیم: معکوس جمع «تفریق» و معکوس تفریق «جمع» است.",
                formula = "x − 8 = 11  ⇒  x = 11 + 8 = 19",
                visual = VisualSpec.BalanceEquationSpec("x − 8", "11", isBalanced = true),
                keyPoint = "عدد منتقل‌شده به طرف دیگر، همیشه با قرینهٔ علامت خود ظاهر می‌شود.",
                gradeLabel = "هفتم",
                commonMistake = "در معادلهٔ x − 8 = 11 اشتباهاً 11 − 8 = 3 نوشتن به جای 11 + 8 = 19.",
                realLifeUse = "یافتن موجودی قبلی حساب بعد از برداشت مبلغی مشخص.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ae_mc7",
                        prompt = "جواب معادلهٔ x − 9 = 14 کدام است؟",
                        mathExpression = "x − 9 = 14",
                        options = listOf("23", "5", "24", "13"),
                        correctOptionIndex = 0,
                        explanation = "9 را به دو طرف اضافه می‌کنیم: x = 14 + 9 = 23."
                    )
                )
            ),
            LessonItem(
                id = "ae_l8",
                title = "۸. حل معادلهٔ یک‌مرحله‌ای (ضرب و تقسیم)",
                explanation = "اگر مجهول در عددی ضرب شده باشد دو طرف را بر آن عدد تقسیم می‌کنیم، و اگر بر عددی تقسیم شده باشد دو طرف را در آن عدد ضرب می‌کنیم.",
                formula = "{frac:x|4} = 6  ⇒  x = 6 × 4 = 24",
                visual = VisualSpec.EquationStepsSpec(
                    steps = listOf(
                        "5x = 35" to "ضرب در 5",
                        "5x ÷ 5 = 35 ÷ 5" to "تقسیم دو طرف بر 5",
                        "x = 7" to "جواب نهایی"
                    ),
                    label = "حل معادلهٔ ضربی با عمل معکوس"
                ),
                keyPoint = "تقسیم دو طرف معادله بر صفر هرگز مجاز نیست.",
                gradeLabel = "هفتم",
                commonMistake = "در معادلهٔ {frac:x|4} = 6 تقسیم کردن 6 بر 4 به جای ضرب در 4.",
                realLifeUse = "محاسبهٔ قیمت یک عدد از روی قیمت کل یک بسته.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ae_mc8",
                        prompt = "اگر {frac:x|3} = 8 باشد، مقدار x چند است؟",
                        mathExpression = "{frac:x|3} = 8",
                        options = listOf("24", "11", "5", "21"),
                        correctOptionIndex = 0,
                        explanation = "دو طرف را در 3 ضرب می‌کنیم: x = 8 × 3 = 24."
                    )
                )
            ),
            LessonItem(
                id = "ae_l9",
                title = "۹. حل معادلهٔ دومرحله‌ای",
                explanation = "در معادله‌های شکل a×x + b = c ابتدا جمع یا تفریق عدد ثابت را از دو طرف حذف می‌کنیم، سپس دو طرف را بر ضریب مجهول (a) تقسیم می‌کنیم.",
                formula = "3x + 4 = 19  ⇒  3x = 15  ⇒  x = {frac:15|3} = 5",
                visual = VisualSpec.EquationStepsSpec(
                    steps = listOf(
                        "3x + 4 = 19" to "معادله اولیه",
                        "3x = 19 − 4 = 15" to "گام اول: حذف +4",
                        "x = 15 ÷ 3 = 5" to "گام دوم: تقسیم بر 3"
                    ),
                    label = "دو گام استاندارد تا جواب"
                ),
                keyPoint = "در حل معادله، ترتیب عملیات برعکس می‌شود: اول جمع و تفریق، بعد ضرب و تقسیم.",
                gradeLabel = "هفتم و هشتم",
                commonMistake = "تقسیم عدد 19 بر 3 قبل از کم کردن 4 از دو طرف.",
                realLifeUse = "پیدا کردن تعداد ساعت کار یا تعداد کلاس از روی صورت‌حساب کل با هزینهٔ پایه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ae_mc9",
                        prompt = "پاسخ معادلهٔ 4x − 5 = 19 چیست؟",
                        mathExpression = "4x − 5 = 19",
                        options = listOf("6", "4", "7", "3"),
                        correctOptionIndex = 0,
                        explanation = "4x = 19 + 5 = 24، سپس x = 24 ÷ 4 = 6."
                    )
                )
            ),
            LessonItem(
                id = "ae_l10",
                title = "۱۰. مجهول در دو طرف معادله",
                explanation = "وقتی مجهول در هر دو طرف مساوی ظاهر می‌شود (a×x + b = c×x + d)، ابتدا جمله‌های دارای متغیر را به یک طرف و اعداد ثابت را به طرف دیگر منتقل می‌کنیم.",
                formula = "5x + 2 = 2x + 14  ⇒  3x = 12  ⇒  x = 4",
                visual = VisualSpec.BalanceEquationSpec("5x + 2", "2x + 14", isBalanced = true),
                keyPoint = "برای جلوگیری از ضرایب منفی، مجهول با ضریب کوچک‌تر را از دو طرف کم کنید.",
                gradeLabel = "هشتم",
                commonMistake = "جمع کردن ضرایب دو طرف (5x + 2x = 7x) به جای تفریق 2x از دو طرف.",
                realLifeUse = "مقایسهٔ دو طرح اشتراک اینترنت برای یافتن مصرفی که هزینهٔ هر دو برابر می‌شود.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ae_mc10",
                        prompt = "جواب معادلهٔ 6x + 1 = 4x + 9 کدام است؟",
                        mathExpression = "6x + 1 = 4x + 9",
                        options = listOf("4", "5", "2", "3"),
                        correctOptionIndex = 0,
                        explanation = "2x = 8، پس x = 4."
                    )
                )
            ),
            LessonItem(
                id = "ae_l11",
                title = "۱۱. معادله‌های دارای پرانتز",
                explanation = "اگر معادله شامل پرانتز باشد، می‌توانیم ابتدا با خاصیت توزیع‌پذیری پرانتز را باز کنیم یا در حالت ساده (مثل k(x + b) = c) مستقیم دو طرف را بر k تقسیم کنیم.",
                formula = "3(x + 2) = 21  ⇒  x + 2 = 7  ⇒  x = 5",
                visual = VisualSpec.EquationStepsSpec(
                    steps = listOf(
                        "3(x + 2) = 21" to "معادله پرانتزدار",
                        "3x + 6 = 21" to "توزیع عدد 3",
                        "3x = 15  ⇒  x = 5" to "حل دومرحله‌ای"
                    ),
                    label = "دو راه حل: بسط یا تقسیم"
                ),
                keyPoint = "وقتی عدد بیرون پرانتز بر طرف مقابل بخش‌پذیر است، تقسیم مستقیم سریع‌تر و کم‌خطاتر است.",
                gradeLabel = "هشتم",
                commonMistake = "توزیع اشتباه 3(x + 2) به صورت 3x + 2.",
                realLifeUse = "محاسبهٔ طول ضلع مربع یا مستطیل از روی محیط P = 2(x + b).",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ae_mc11",
                        prompt = "جواب معادلهٔ 2(x − 3) = 10 چیست؟",
                        mathExpression = "2(x − 3) = 10",
                        options = listOf("8", "2", "5", "7"),
                        correctOptionIndex = 0,
                        explanation = "تقسیم بر 2: x − 3 = 5، سپس x = 8."
                    )
                )
            ),
            LessonItem(
                id = "ae_l12",
                title = "۱۲. بررسی درستی جواب معادله",
                explanation = "مطمئن‌ترین راه برای اطمینان از درستی حل، جایگذاری جواب به دست آمده در «معادلهٔ اصلی» است. اگر مقدار سمت چپ و سمت راست دقیقاً برابر شد، حل کاملاً درست است.",
                formula = "x = 6  ⇒  2(6) + 5 = 17  (سمت چپ = سمت راست ✓)",
                visual = VisualSpec.BalanceEquationSpec("2(6) + 5 = 17", "17", isBalanced = true),
                keyPoint = "همیشه در معادلهٔ اولیه جایگذاری کنید، نه در سطرهای میانی حل.",
                gradeLabel = "هفتم و هشتم",
                commonMistake = "بررسی کردن جواب فقط در آخرین سطر و ندیدن خطای علامت در گام اول.",
                realLifeUse = "کنترل صحت محاسبات مالی و مهندسی قبل از اجرای نهایی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ae_mc12",
                        prompt = "آیا x = 3 جواب معادلهٔ 4x − 1 = 15 است؟",
                        mathExpression = "4(3) − 1 ≟ 15",
                        options = listOf("خیر، چون حاصل 11 می‌شود", "بله، درست است", "فقط در اعداد منفی", "قابل بررسی نیست"),
                        correctOptionIndex = 0,
                        explanation = "4×3 − 1 = 11 که با 15 برابر نیست."
                    )
                )
            ),
            LessonItem(
                id = "ae_l13",
                title = "۱۳. ترجمهٔ جمله‌ها به معادله و مسائل کلامی",
                explanation = "در مسائل کلامی، ابتدا مقدار خواسته شده را با x نام‌گذاری می‌کنیم. سپس عبارت‌هایی مانند «دو برابر» (2x)، «بیشتر از» (+) و «کمتر از» (−) را به معادله تبدیل و حل می‌کنیم.",
                formula = "2x + 7 = 23  ⇒  2x = 16  ⇒  x = 8",
                visual = VisualSpec.EquationStepsSpec(
                    steps = listOf(
                        "عدد = x" to "نام‌گذاری مجهول",
                        "3x − 4 = 17" to "تشکیل معادله",
                        "3x = 21  ⇒  x = 7" to "حل و بررسی"
                    ),
                    label = "نقشه حل مسائل کلامی"
                ),
                keyPoint = "در عبارت «3 تا کمتر از دو برابر x»، ترتیب درست 2x − 3 است نه 3 − 2x.",
                gradeLabel = "هفتم و هشتم",
                commonMistake = "توقف بعد از پیدا کردن x در مسائلی که مقدار 2x یا مساحت را می‌خواهند.",
                realLifeUse = "حل مسائل سن، محیط زمین، تقسیم هزینه و برنامه‌ریزی پس‌انداز.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ae_mc13",
                        prompt = "معادلهٔ «سه برابر عددی منهای 4 برابر 20 است» کدام است؟",
                        mathExpression = "x → ?",
                        options = listOf("3x − 4 = 20", "4x − 3 = 20", "3x + 4 = 20", "3(x − 4) = 20"),
                        correctOptionIndex = 0,
                        explanation = "سه برابر عدد می‌شود 3x و منهای 4 می‌شود 3x − 4."
                    )
                )
            ),
            LessonItem(
                id = "ae_l14",
                title = "۱۴. معادله‌های کسری، بی‌جواب و بی‌نهایت جواب",
                explanation = "در معادله‌های دارای کسر با ضرب دو طرف در مخرج مشترک (ک.م.م) کسرها را حذف می‌کنیم. گاهی پس از ساده‌سازی همهٔ مجهول‌ها حذف می‌شوند: اگر تساوی درست ماند «بی‌نهایت جواب» و اگر نادرست بود «بی‌جواب» است.",
                formula = "{frac:x|2} + {frac:x|3} = 5  ⇒  3x + 2x = 30  ⇒  x = 6",
                visual = VisualSpec.BalanceEquationSpec("2x + 3", "2x + 7", isBalanced = false),
                keyPoint = "در معادلهٔ 2x + 5 = 2x + 5 هر عددی جایگزین x شود تساوی برقرار است (بی‌نهایت جواب).",
                gradeLabel = "هشتم و نهم",
                commonMistake = "در معادلهٔ 2x + 3 = 2x + 7 نوشتن x = 0 به جای «بدون جواب».",
                realLifeUse = "تشخیص اینکه دو طرح قیمت‌گذاری موازی هرگز هزینهٔ برابر پیدا نمی‌کنند.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "ae_mc14",
                        prompt = "معادلهٔ 3x + 2 = 3x + 9 چند جواب دارد؟",
                        mathExpression = "3x + 2 = 3x + 9",
                        options = listOf("هیچ جوابی ندارد", "دقیقاً یک جواب", "بی‌نهایت جواب", "دو جواب"),
                        correctOptionIndex = 0,
                        explanation = "با کم کردن 3x به تساوی نادرست 2 = 9 می‌رسیم، پس معادله بی‌جواب است."
                    )
                )
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "ae_e1",
                title = "تشخیص اجزای یک عبارت",
                problem = "در عبارت 7x − 3y + 5 ضرایب، متغیرها و جملهٔ ثابت را مشخص کنید.",
                steps = listOf(
                    "متغیرها: x و y.",
                    "ضریب x برابر 7 و ضریب y برابر −3 است.",
                    "جملهٔ ثابت (بدون متغیر) برابر +5 است."
                ),
                finalAnswer = "ضرایب: 7 و −3 | ثابت: 5"
            ),
            WorkedExample(
                id = "ae_e2",
                title = "ساده‌سازی با توزیع‌پذیری",
                problem = "عبارت 3(2x − 1) + 4x را ساده کنید.",
                steps = listOf(
                    "توزیع عدد 3 داخل پرانتز: 3×2x + 3×(−1) = 6x − 3.",
                    "جمع جمله‌های متشابه: (6x + 4x) − 3 = 10x − 3."
                ),
                finalAnswer = "10x − 3"
            ),
            WorkedExample(
                id = "ae_e3",
                title = "توزیع ضریب منفی",
                problem = "عبارت 5x − 2(x − 4) را بسط و ساده کنید.",
                steps = listOf(
                    "ضرب −2 در هر جملهٔ پرانتز: −2x + 8.",
                    "جمع با 5x: 5x − 2x + 8 = 3x + 8."
                ),
                finalAnswer = "3x + 8"
            ),
            WorkedExample(
                id = "ae_e4",
                title = "معادلهٔ دومرحله‌ای با ترازو",
                problem = "معادلهٔ 4x − 5 = 19 را حل و بررسی کنید.",
                steps = listOf(
                    "افزودن 5 به دو طرف: 4x = 24.",
                    "تقسیم دو طرف بر 4: x = 6.",
                    "بررسی در معادلهٔ اصلی: 4(6) − 5 = 24 − 5 = 19 ✓."
                ),
                finalAnswer = "x = 6",
                visual = VisualSpec.BalanceEquationSpec("4x − 5", "19")
            ),
            WorkedExample(
                id = "ae_e5",
                title = "مجهول در دو طرف",
                problem = "معادلهٔ 5x + 2 = 2x + 14 را حل کنید.",
                steps = listOf(
                    "کم کردن 2x از دو طرف: 3x + 2 = 14.",
                    "کم کردن 2 از دو طرف: 3x = 12.",
                    "تقسیم بر 3: x = 4.",
                    "بررسی: 5(4)+2 = 22 و 2(4)+14 = 22 ✓."
                ),
                finalAnswer = "x = 4"
            ),
            WorkedExample(
                id = "ae_e6",
                title = "معادله با پرانتز و کسر",
                problem = "معادلهٔ {frac:x|2} + 3 = 8 را حل کنید.",
                steps = listOf(
                    "کم کردن 3 از دو طرف: {frac:x|2} = 5.",
                    "ضرب دو طرف در 2: x = 10.",
                    "بررسی: 10 ÷ 2 + 3 = 8 ✓."
                ),
                finalAnswer = "x = 10"
            ),
            WorkedExample(
                id = "ae_e7",
                title = "مسئلهٔ کلامی مستطیل",
                problem = "طول مستطیلی 4 سانتی‌متر بیشتر از عرض آن است و محیطش 36 سانتی‌متر است. ابعاد را بیابید.",
                steps = listOf(
                    "عرض = x، طول = x + 4.",
                    "محیط: 2(x + x + 4) = 36 ⇒ 2x + 4 = 18.",
                    "2x = 14 ⇒ x = 7 (عرض) و طول = 11."
                ),
                finalAnswer = "عرض 7 و طول 11"
            ),
            WorkedExample(
                id = "ae_e8",
                title = "مسئلهٔ سن و بررسی جواب",
                problem = "مادر 24 سال از دخترش بزرگ‌تر است و مجموع سنشان 46 سال است. سن دختر چند سال است؟",
                steps = listOf(
                    "سن دختر = x، سن مادر = x + 24.",
                    "x + (x + 24) = 46 ⇒ 2x + 24 = 46.",
                    "2x = 22 ⇒ x = 11. بررسی: 11 + 35 = 46 ✓."
                ),
                finalAnswer = "11 سال"
            )
        ),
        questions = emptyList()
    )
}
