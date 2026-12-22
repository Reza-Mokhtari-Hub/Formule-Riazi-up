package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.LessonMiniCheck
import com.r.m.f.r.feature.learning.PracticeQuestion
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object RatioContent {
    val module = EducationalModule(
        id = LearningModuleId.RATIO,
        title = "نسبت و تناسب",
        description = "مقایسه دو مقدار، نسبت‌های هم‌ارز، تقسیم به نسبت، مقیاس و نقشه، تناسب مستقیم و معکوس، نرخ واحد و سرعت.",
        topicCategory = "نسبت و درصد",
        educationalLevel = EducationalLevel.ELEMENTARY_AND_LOWER_SECONDARY,
        curriculumNote = "نسبت و تناسب در پایهٔ پنجم و ششم معرفی می‌شود و با مقیاس نقشه، تناسب معکوس و نرخ سرعت در متوسطه اول گسترش می‌یابد.",
        keywords = listOf("نسبت", "تناسب", "جدول تناسب", "تناسب مستقیم", "تناسب معکوس", "مقیاس", "نقشه", "تقسیم به نسبت", "نرخ", "سرعت"),
        learningObjectives = listOf(
            "بیان و ساده‌کردن نسبت دو کمیت هم‌واحد و ساخت نسبت‌های هم‌ارز",
            "حل تناسب مستقیم و تقسیم یک مقدار به نسبت معلوم",
            "محاسبهٔ فاصلهٔ واقعی با مقیاس نقشه و تشخیص تناسب معکوس",
            "یافتن نرخ واحد و حل مسئله‌های سرعت ثابت"
        ),
        rememberNotes = listOf(
            "ترتیب نوشتن نسبت مهم است: نسبت ۲ به ۳ (۲:۳) با نسبت ۳ به ۲ (۳:۲) متفاوت است.",
            "در تناسب مستقیم، حاصل‌ضرب طرفین با وسطین برابر است؛ اما در تناسب معکوس، حاصل‌ضرب هر ستون ثابت می‌ماند.",
            "پیش از نوشتن نسبت دو مقدار دارای واحد (مثل سانتی‌متر و متر)، حتماً آن‌ها را هم‌واحد کنید."
        ),
        lessons = listOf(
            LessonItem(
                id = "rat_1",
                title = "۱. مفهوم نسبت",
                explanation = "نسبت نشان می‌دهد یک مقدار در مقایسه با مقدار دیگر چند برابر است. مثلاً اگر در کلاسی ۲ مداد آبی و ۳ مداد قرمز باشد، نسبت آبی به قرمز ۲ به ۳ است.",
                formula = "2 : 3 = {frac:2|3}",
                visual = VisualSpec.RatioBarSpec(2, 3, "آبی", "قرمز"),
                keyPoint = "همیشه اول مقدار نام‌بردهٔ اول و سپس مقدار دوم را می‌نویسیم.",
                gradeLabel = "پایهٔ پنجم",
                commonMistake = "جابه‌جاکردن ترتیب اعداد؛ نسبت قرمز به آبی ۳:۲ است نه ۲:۳.",
                realLifeUse = "مقایسهٔ تعداد دختران به پسران یا نسبت آب به شربت در یک لیوان.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "rat_1_mc1",
                        prompt = "اگر ۴ توپ سبز و ۵ توپ زرد باشد، نسبت «زرد به سبز» کدام است؟",
                        options = listOf("5 : 4", "4 : 5", "4 : 9", "5 : 9"),
                        correctOptionIndex = 0,
                        explanation = "چون اول «زرد» (۵) و سپس «سبز» (۴) آمده است، نسبت برابر ۵:۴ است."
                    )
                )
            ),
            LessonItem(
                id = "rat_2",
                title = "۲. مقایسه دو مقدار و هم‌واحدکردن",
                explanation = "برخلاف تفریق که «اختلاف» را می‌سنجد، نسبت «چند برابر بودن» دو کمیت را نشان می‌دهد. اگر دو مقدار واحد متفاوت دارند، ابتدا هر دو را به یک واحد تبدیل می‌کنیم.",
                formula = "20 سانتی‌متر : 1 متر = 20 : 100 = 1 : 5",
                visual = VisualSpec.RatioBarSpec(1, 5, "۲۰ سانتی‌متر", "۱۰۰ سانتی‌متر"),
                keyPoint = "۱ متر = ۱۰۰ سانتی‌متر، ۱ ساعت = ۶۰ دقیقه، ۱ کیلوگرم = ۱۰۰۰ گرم.",
                gradeLabel = "پایهٔ پنجم",
                commonMistake = "نوشتن نسبت ۲۰:۱ بدون تبدیل متر به سانتی‌متر.",
                realLifeUse = "مقایسهٔ زمان مطالعهٔ یک درس (دقیقه) با کل زمان روز (ساعت).",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "rat_2_mc1",
                        prompt = "نسبت ۱۵ دقیقه به ۱ ساعت پس از هم‌واحدکردن کدام است؟",
                        options = listOf("15 : 1", "1 : 4", "4 : 1", "1 : 3"),
                        correctOptionIndex = 1,
                        explanation = "۱ ساعت برابر ۶۰ دقیقه است؛ نسبت ۱۵:۶۰ با تقسیم بر ۱۵ به ۱:۴ ساده می‌شود."
                    )
                )
            ),
            LessonItem(
                id = "rat_3",
                title = "۳. سه روش نمایش نسبت",
                explanation = "یک نسبت را می‌توان به سه شکل نمایش داد: کلامی (۲ به ۳)، با دونقطه (۲:۳) و به‌صورت کسر. هر سه نمایش یک معنی واحد دارند.",
                formula = "2 به 3  =  2 : 3  =  {frac:2|3}",
                visual = VisualSpec.RatioBarSpec(2, 3, "صورت (۲)", "مخرج (۳)"),
                keyPoint = "تبدیل نسبت به کسر، ساده و مقایسه کردن را بسیار آسان می‌کند.",
                gradeLabel = "پایهٔ پنجم",
                commonMistake = "فراموش‌کردن اینکه مخرج (مقدار دوم نسبت) نمی‌تواند صفر باشد.",
                realLifeUse = "نوشتن نسبت تصویر صفحه‌نمایش (۱۶:۹) یا دستور تهیهٔ غذا.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "rat_3_mc1",
                        prompt = "نمایش کسری نسبت ۷ به ۹ کدام است؟",
                        options = listOf("9/7", "7/9", "7/16", "2/9"),
                        correctOptionIndex = 1,
                        explanation = "عدد اول در صورت (۷) و عدد دوم در مخرج (۹) قرار می‌گیرد."
                    )
                )
            ),
            LessonItem(
                id = "rat_4",
                title = "۴. ساده‌کردن نسبت",
                explanation = "برای ساده‌کردن یک نسبت، هر دو عدد را بر ب.م.م آن‌ها تقسیم می‌کنیم تا دو عدد نسبت به هم اول شوند و شکل ساده‌تر به‌دست آید.",
                formula = "12 : 18 = {frac:12 ÷ 6|18 ÷ 6} = 2 : 3",
                visual = VisualSpec.RatioBarSpec(2, 3, "۱۲ ÷ ۶", "۱۸ ÷ ۶"),
                keyPoint = "ب.م.م بزرگ‌ترین عددی است که هر دو طرف نسبت بر آن بخش‌پذیرند.",
                gradeLabel = "پایهٔ پنجم",
                commonMistake = "تقسیم‌کردن فقط یکی از دو طرف یا کم‌کردن یک عدد ثابت از دو طرف.",
                realLifeUse = "خلاصه‌کردن نسبت رأی‌های موافق به مخالف در نظرسنجی مدرسه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "rat_4_mc1",
                        prompt = "ساده‌ترین شکل نسبت ۱۸ : ۲۴ کدام است؟",
                        options = listOf("9 : 12", "3 : 4", "4 : 3", "6 : 8"),
                        correctOptionIndex = 1,
                        explanation = "ب.م.م ۱۸ و ۲۴ برابر ۶ است؛ ۱۸÷۶=۳ و ۲۴÷۶=۴ یعنی ۳:۴."
                    )
                )
            ),
            LessonItem(
                id = "rat_5",
                title = "۵. نسبت‌های هم‌ارز (مساوی)",
                explanation = "با ضرب یا تقسیم هم‌زمان هر دو طرف نسبت در یک عدد غیرصفر، یک نسبت هم‌ارز ساخته می‌شود که همان رابطه را نشان می‌دهد.",
                formula = "2 : 3 = 4 : 6 = 6 : 9 = {frac:2 × k|3 × k}",
                visual = VisualSpec.ProportionTableSpec(
                    topHeader = "ضریب",
                    bottomHeader = "نسبت هم‌ارز",
                    columns = listOf("×1" to "2:3", "×2" to "4:6", "×3" to "6:9", "×4" to "8:12")
                ),
                keyPoint = "جمع یا تفریق یک عدد ثابت به دو طرف، نسبت مساوی نمی‌سازد.",
                gradeLabel = "پایهٔ ششم",
                commonMistake = "تصور اینکه ۲:۳ با (۲+۲):(۳+۲) = ۴:۵ برابر است.",
                realLifeUse = "دو برابر یا سه برابر کردن مقدار مواد یک دستور کیک بدون تغییر طعم.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "rat_5_mc1",
                        prompt = "کدام نسبت با ۳ : ۵ هم‌ارز است؟",
                        options = listOf("6 : 8", "9 : 15", "5 : 3", "6 : 15"),
                        correctOptionIndex = 1,
                        explanation = "هر دو طرف نسبت ۳:۵ در ۳ ضرب شده‌اند: (۳×۳):(۵×۳) = ۹:۱۵."
                    )
                )
            ),
            LessonItem(
                id = "rat_6",
                title = "۶. جدول تناسب مستقیم",
                explanation = "جدول تناسب کمک می‌کند رابطهٔ دو کمیت را منظم ببینیم. اگر ردیف اول در عددی ضرب شود، ردیف دوم هم دقیقاً در همان عدد ضرب می‌شود.",
                formula = "{frac:1|15} = {frac:2|30} = {frac:3|45} = {frac:4|60}",
                visual = VisualSpec.ProportionTableSpec(
                    topHeader = "تعداد دفتر",
                    bottomHeader = "قیمت (هزار تومان)",
                    columns = listOf("1" to "15", "2" to "30", "3" to "45", "4" to "60")
                ),
                keyPoint = "در تمام ستون‌های جدول تناسب مستقیم، نسبت پایین به بالا ثابت است.",
                gradeLabel = "پایهٔ ششم",
                commonMistake = "جمع زدن با عدد ثابت به‌جای ضرب یا تقسیم در نسبت ثابت.",
                realLifeUse = "محاسبهٔ سریع قیمت چند کیلوگرم میوه در فروشگاه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "rat_6_mc1",
                        prompt = "اگر هر ۱ دفتر ۱۲ هزار تومان باشد، در جدول تناسب قیمت ۵ دفتر چقدر است؟",
                        options = listOf("48", "55", "60", "72"),
                        correctOptionIndex = 2,
                        explanation = "۵ × ۱۲ = ۶۰ هزار تومان."
                    )
                )
            ),
            LessonItem(
                id = "rat_7",
                title = "۷. تناسب مستقیم و طرفین و وسطین",
                explanation = "وقتی دو کمیت هم‌جهت و با ضریب ثابت تغییر کنند، تناسب مستقیم برقرار است. تساوی دو نسبت زمانی درست است که حاصل‌ضرب طرفین با وسطین برابر باشد.",
                formula = "{frac:a|b} = {frac:c|d}  ←  a × d = b × c",
                visual = VisualSpec.ProportionTableSpec(
                    topHeader = "طرفین و وسطین",
                    bottomHeader = "بررسی",
                    columns = listOf("2/3" to "4/6", "2×6" to "12", "3×4" to "12", "نتیجه" to "مساوی")
                ),
                keyPoint = "طرفین (صورت اول و مخرج دوم) را ضرب کرده و با ضرب وسطین مقایسه می‌کنیم.",
                gradeLabel = "پایهٔ ششم",
                commonMistake = "ضرب‌کردن صورت در صورت و مخرج در مخرج به‌جای ضرب ضربدری.",
                realLifeUse = "بررسی اینکه آیا بستهٔ بزرگ‌تر از نظر قیمت به‌صرفه‌تر است یا نه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "rat_7_mc1",
                        prompt = "آیا دو نسبت ۳/۴ و ۶/۸ یک تناسب می‌سازند؟",
                        options = listOf("بله، چون ۳×۸ = ۴×۶", "خیر، چون ۳≠۶", "خیر، چون ۴≠۸", "نامشخص"),
                        correctOptionIndex = 0,
                        explanation = "حاصل‌ضرب طرفین (۲۴) با وسطین (۲۴) برابر است."
                    )
                )
            ),
            LessonItem(
                id = "rat_8",
                title = "۸. پیداکردن مقدار مجهول",
                explanation = "برای یافتن مقدار مجهول در یک تناسب مستقیم، دو عدد روی قطر معلوم را در هم ضرب می‌کنیم و بر عدد روبه‌روی مجهول تقسیم می‌کنیم.",
                formula = "{frac:a|b} = {frac:c|x}  ←  x = {frac:b × c|a}",
                visual = VisualSpec.ProportionTableSpec(
                    topHeader = "تعداد مداد",
                    bottomHeader = "قیمت",
                    columns = listOf("3" to "18", "5" to "x = 30")
                ),
                keyPoint = "اگر نسبت ساده باشد، از ضریب ستونی هم می‌توان سریع‌تر به جواب رسید.",
                gradeLabel = "پایهٔ ششم",
                commonMistake = "تقسیم بر عدد اشتباه به‌جای عدد روبه‌روی مجهول.",
                realLifeUse = "تعیین مقدار بنزین لازم برای مسافرت با توجه به مصرف هر ۱۰۰ کیلومتر.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "rat_8_mc1",
                        prompt = "در تناسب ۴/۱۰ = ۶/x مقدار x کدام است؟",
                        options = listOf("12", "15", "18", "24"),
                        correctOptionIndex = 1,
                        explanation = "x = (۱۰ × ۶) ÷ ۴ = ۶۰ ÷ ۴ = ۱۵."
                    )
                )
            ),
            LessonItem(
                id = "rat_9",
                title = "۹. تقسیم یک مقدار به نسبت معلوم",
                explanation = "وقتی می‌خواهیم کل را به نسبت دو عدد تقسیم کنیم، ابتدا مجموع سهم‌ها را می‌یابیم، سپس ارزش یک سهم را محاسبه کرده و در سهم هر نفر ضرب می‌کنیم.",
                formula = "ارزش هر سهم = {frac:کل|a + b}  ،  سهم اول = a × {frac:کل|a + b}",
                visual = VisualSpec.RatioBarSpec(2, 3, "علی (۲ سهم)", "رضا (۳ سهم)"),
                keyPoint = "در پایان، جمع سهم‌ها باید دقیقاً برابر مقدار کل شود.",
                gradeLabel = "پایهٔ ششم",
                commonMistake = "تقسیم مستقیم کل بر یکی از اعداد نسبت به‌جای مجموع دو عدد.",
                realLifeUse = "تقسیم سود یک کار گروهی بین دو همکار بر اساس ساعت کارشان.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "rat_9_mc1",
                        prompt = "اگر ۵۰ هزار تومان به نسبت ۲:۳ تقسیم شود، سهم کوچک‌تر چند است؟",
                        options = listOf("10", "20", "25", "30"),
                        correctOptionIndex = 1,
                        explanation = "مجموع سهم‌ها ۵ است؛ هر سهم ۱۰ و سهم کوچک‌تر ۲×۱۰ = ۲۰ هزار تومان است."
                    )
                )
            ),
            LessonItem(
                id = "rat_10",
                title = "۱۰. نسبت جزء به کل",
                explanation = "گاهی سؤال نسبت یک بخش را به «کل» می‌خواهد نه به بخش دیگر. برای این کار، ابتدا مجموع بخش‌ها را حساب می‌کنیم و سپس جزء را به کل نسبت می‌دهیم.",
                formula = "نسبت جزء اول به کل = {frac:a|a + b}",
                visual = VisualSpec.RatioBarSpec(3, 8, "بخش مورد نظر (۳)", "کل (۳+۵ = ۸)"),
                keyPoint = "نسبت جزء به کل به‌سادگی به درصد هم تبدیل می‌شود.",
                gradeLabel = "پایهٔ ششم",
                commonMistake = "نوشتن نسبت جزء به جزء (۳:۵) به‌جای جزء به کل (۳:۸).",
                realLifeUse = "محاسبهٔ سهم رنگ آبی از کل رنگ‌های ترکیبی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "rat_10_mc1",
                        prompt = "نسبت دختر به پسر در کلاسی ۲:۳ است. نسبت دختر به کل کلاس کدام است؟",
                        options = listOf("2 : 3", "3 : 5", "2 : 5", "5 : 2"),
                        correctOptionIndex = 2,
                        explanation = "کل کلاس ۲ + ۳ = ۵ سهم دارد؛ پس نسبت دختر به کل برابر ۲:۵ است."
                    )
                )
            ),
            LessonItem(
                id = "rat_11",
                title = "۱۱. مقیاس و نقشه",
                explanation = "مقیاس نقشه نسبت «طول روی نقشه» به «طول واقعی» (با یکای یکسان) است. با ضرب طول روی نقشه در عامل مقیاس، فاصلهٔ واقعی به دست می‌آید.",
                formula = "مقیاس = {frac:فاصله روی نقشه|فاصله واقعی}",
                visual = VisualSpec.ScaleMapDiagramSpec(mapCm = 4, realMeters = 200, scalePerCm = 50, label = "مثال: هر ۱ سانتی‌متر = ۵۰ متر"),
                keyPoint = "برای نوشتن مقیاس کسری مانند ۱ به ۵۰۰۰، هر دو عدد باید بر حسب سانتی‌متر باشند.",
                gradeLabel = "پایهٔ هفتم",
                commonMistake = "فراموش‌کردن تبدیل سانتی‌متر به متر یا کیلومتر هنگام تفسیر مقیاس.",
                realLifeUse = "خواندن نقشهٔ شهر، پلان معماری خانه و مدل‌های مهندسی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "rat_11_mc1",
                        prompt = "اگر هر ۱ سانتی‌متر نقشه برابر ۲۰ متر واقعی باشد، ۶ سانتی‌متر چند متر است؟",
                        options = listOf("80", "100", "120", "200"),
                        correctOptionIndex = 2,
                        explanation = "۶ × ۲۰ = ۱۲۰ متر واقعی."
                    )
                )
            ),
            LessonItem(
                id = "rat_12",
                title = "۱۲. تناسب معکوس",
                explanation = "در تناسب معکوس، اگر یک کمیت دو برابر شود، کمیت دیگر نصف می‌شود و حاصل‌ضرب دو کمیت همیشه ثابت می‌ماند؛ مانند تعداد کارگر و زمان انجام یک کار ثابت.",
                formula = "x × y = مقدار ثابت  ←  {sub:x|1} × {sub:y|1} = {sub:x|2} × {sub:y|2}",
                visual = VisualSpec.InverseProportionBarSpec(workers1 = 2, days1 = 6, workers2 = 4, days2 = 3, label = "تعداد کارگر × تعداد روز = ۱۲"),
                keyPoint = "قبل از نوشتن طرفین و وسطین بپرس: «اگر اولی بیشتر شود، دومی بیشتر می‌شود یا کمتر؟»",
                gradeLabel = "پایهٔ هفتم",
                commonMistake = "استفاده از تناسب مستقیم برای مسئلهٔ تعداد کارگر و روزهای کار.",
                realLifeUse = "زمان رسیدن به مقصد با سرعت‌های مختلف یا تعداد لوله‌های پرکردن استخر.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "rat_12_mc1",
                        prompt = "۳ نقاش دیواری را در ۸ روز رنگ می‌کنند. ۴ نقاش همان دیوار را در چند روز تمام می‌کنند؟",
                        options = listOf("6", "9", "10", "12"),
                        correctOptionIndex = 0,
                        explanation = "حجم کار ثابت: ۳ × ۸ = ۲۴؛ پس ۲۴ ÷ ۴ = ۶ روز."
                    )
                )
            ),
            LessonItem(
                id = "rat_13",
                title = "۱۳. نرخ واحد و سرعت ثابت",
                explanation = "نرخ نسبت دو کمیت با واحدهای متفاوت است (مانند کیلومتر بر ساعت). با یافتن نرخ واحد، می‌توانیم هر مقدار دلخواه را به‌سرعت حساب کنیم.",
                formula = "سرعت = {frac:مسافت|زمان}  ،  مسافت = سرعت × زمان",
                visual = VisualSpec.ProportionTableSpec(
                    topHeader = "زمان (ساعت)",
                    bottomHeader = "مسافت (کیلومتر)",
                    columns = listOf("1" to "80", "2" to "160", "3" to "240", "4" to "320")
                ),
                keyPoint = "در سرعت ثابت، مسافت با زمان تناسب مستقیم دارد و زمان با سرعت تناسب معکوس دارد.",
                gradeLabel = "پایهٔ هفتم",
                commonMistake = "تقسیم زمان بر مسافت هنگام محاسبهٔ سرعت.",
                realLifeUse = "تخمین زمان رسیدن در سفر، مصرف سوخت و سرعت چاپگر.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "rat_13_mc1",
                        prompt = "قطاری در ۳ ساعت ۲۷۰ کیلومتر می‌رود. سرعت ثابت آن چند کیلومتر بر ساعت است؟",
                        options = listOf("80", "85", "90", "95"),
                        correctOptionIndex = 2,
                        explanation = "سرعت = ۲۷۰ ÷ ۳ = ۹۰ کیلومتر بر ساعت."
                    )
                )
            ),
            LessonItem(
                id = "rat_14",
                title = "۱۴. مسئله‌های کلامی ترکیبی نسبت",
                explanation = "در مسئله‌های ترکیبی مانند محیط مستطیل یا زوایای مثلث، ابتدا رابطهٔ کل را می‌نویسیم (مثلاً نصف محیط = طول + عرض یا مجموع زوایای مثلث = ۱۸۰°) و سپس به نسبت معلوم تقسیم می‌کنیم.",
                formula = "طول + عرض = {frac:محیط|2}  ،  مجموع زوایای مثلث = 180°",
                visual = VisualSpec.RatioBarSpec(2, 3, "زاویه ۲ سهم", "زاویه ۳ سهم"),
                keyPoint = "هرگاه کلمهٔ «مجموع» و «نسبت» با هم بیایند، روش ارزش هر سهم سریع‌ترین راه است.",
                gradeLabel = "پایهٔ هشتم",
                commonMistake = "تقسیم کل محیط بر مجموع نسبت طول و عرض بدون نصف کردن محیط.",
                realLifeUse = "طراحی زمین بازی با ابعاد مشخص، مخلوط‌های غذایی و نسبت رنگ‌ها.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "rat_14_mc1",
                        prompt = "نسبت زوایای مثلثی ۱:۲:۳ است. بزرگ‌ترین زاویه چند درجه است؟",
                        options = listOf("60°", "90°", "100°", "120°"),
                        correctOptionIndex = 1,
                        explanation = "مجموع سهم‌ها ۶ است؛ هر سهم ۱۸۰÷۶ = ۳۰° و بزرگ‌ترین زاویه ۳×۳۰° = ۹۰°."
                    )
                )
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "rat_ex_1",
                title = "ساده‌کردن یک نسبت",
                problem = "نسبت ۲۴ به ۳۶ را ساده کنید.",
                steps = listOf(
                    "ب.م.م ۲۴ و ۳۶ برابر ۱۲ است.",
                    "هر دو طرف را بر ۱۲ تقسیم می‌کنیم: ۲۴÷۱۲ = ۲ و ۳۶÷۱۲ = ۳."
                ),
                finalAnswer = "2 : 3",
                visual = VisualSpec.RatioBarSpec(2, 3, "بخش اول", "بخش دوم")
            ),
            WorkedExample(
                id = "rat_ex_2",
                title = "یافتن قیمت در خرید",
                problem = "قیمت ۳ مداد ۱۸ هزار تومان است. قیمت ۵ مداد هم‌نوع چقدر است؟",
                steps = listOf(
                    "قیمت ۱ مداد: ۱۸ ÷ ۳ = ۶ هزار تومان.",
                    "قیمت ۵ مداد: ۵ × ۶ = ۳۰ هزار تومان."
                ),
                finalAnswer = "30"
            ),
            WorkedExample(
                id = "rat_ex_3",
                title = "مواد لازم آشپزی",
                problem = "برای تهیه شربت برای ۲ نفر، ۳ قاشق شکر لازم است. برای ۶ نفر چند قاشق شکر می‌خواهیم؟",
                steps = listOf(
                    "تعداد نفرات ۳ برابر شده است (۶ ÷ ۲ = ۳).",
                    "پس مقدار شکر نیز ۳ برابر می‌شود: ۳ × ۳ = ۹ قاشق."
                ),
                finalAnswer = "9"
            ),
            WorkedExample(
                id = "rat_ex_4",
                title = "حل تناسب با طرفین و وسطین",
                problem = "مقدار مجهول x را در تناسب ۴/۱۰ = ۶/x بیابید.",
                steps = listOf(
                    "ضرب طرفین و وسطین: ۴ × x = ۱۰ × ۶ = ۶۰.",
                    "هر دو طرف را بر ۴ تقسیم می‌کنیم: x = ۶۰ ÷ ۴ = ۱۵."
                ),
                finalAnswer = "15"
            ),
            WorkedExample(
                id = "rat_ex_5",
                title = "تقسیم مبلغ به نسبت معلوم",
                problem = "مبلغ ۹۰ هزار تومان را به نسبت ۲ به ۷ تقسیم کنید. سهم هر بخش چقدر است؟",
                steps = listOf(
                    "مجموع سهم‌ها: ۲ + ۷ = ۹.",
                    "ارزش هر سهم: ۹۰ ÷ ۹ = ۱۰ هزار تومان.",
                    "سهم اول: ۲×۱۰ = ۲۰ و سهم دوم: ۷×۱۰ = ۷۰ هزار تومان."
                ),
                finalAnswer = "20 و 70"
            ),
            WorkedExample(
                id = "rat_ex_6",
                title = "محاسبهٔ فاصلهٔ واقعی از مقیاس نقشه",
                problem = "روی نقشه‌ای هر ۱ سانتی‌متر برابر ۵۰ متر است. طول ۵ سانتی‌متر چند متر واقعی است؟",
                steps = listOf(
                    "تناسب: ۱ / ۵۰ = ۵ / x.",
                    "فاصلهٔ واقعی: ۵ × ۵۰ = ۲۵۰ متر."
                ),
                finalAnswer = "250 متر",
                visual = VisualSpec.ScaleMapDiagramSpec(5, 250, 50, "مقیاس نقشه")
            ),
            WorkedExample(
                id = "rat_ex_7",
                title = "تناسب معکوس کارگران",
                problem = "۶ کارگر کاری را در ۴ روز تمام می‌کنند. اگر تعداد کارگران ۸ نفر شود، کار در چند روز تمام می‌شود؟",
                steps = listOf(
                    "این رابطه معکوس است؛ حجم کار ثابت = ۶ × ۴ = ۲۴.",
                    "زمان جدید = ۲۴ ÷ ۸ = ۳ روز."
                ),
                finalAnswer = "3 روز",
                visual = VisualSpec.InverseProportionBarSpec(6, 4, 8, 3)
            ),
            WorkedExample(
                id = "rat_ex_8",
                title = "یافتن ابعاد مستطیل با نسبت و محیط",
                problem = "محیط مستطیلی ۴۰ سانتی‌متر و نسبت طول به عرض آن ۳:۲ است. طول مستطیل چند است؟",
                steps = listOf(
                    "نصف محیط (طول + عرض) = ۴۰ ÷ ۲ = ۲۰ سانتی‌متر.",
                    "مجموع سهم‌ها = ۳ + ۲ = ۵؛ هر سهم = ۲۰ ÷ ۵ = ۴.",
                    "طول = ۳ × ۴ = ۱۲ سانتی‌متر."
                ),
                finalAnswer = "12"
            )
        ),
        questions = listOf(
            PracticeQuestion(
                id = "rat_q_1",
                prompt = "ساده‌ترین شکل نسبت زیر کدام است؟",
                mathExpression = "15 : 25",
                options = listOf("3 : 5", "5 : 3", "1 : 2", "10 : 20"),
                correctOptionIndex = 0,
                explanation = "ب.م.م (۱۵, ۲۵) برابر ۵ است. با تقسیم هر دو عدد بر ۵، نسبت ساده ۳:۵ به‌دست می‌آید."
            ),
            PracticeQuestion(
                id = "rat_q_2",
                prompt = "اگر ۲ دفترچه ۲۰ هزار تومان باشد، قیمت ۷ دفترچه چقدر است؟",
                mathExpression = "{frac:2|20} = {frac:7|x}",
                options = listOf("50", "60", "70", "80"),
                correctOptionIndex = 2,
                explanation = "قیمت هر دفترچه ۱۰ هزار تومان است؛ پس ۷ دفترچه ۷۰ هزار تومان می‌شود."
            ),
            PracticeQuestion(
                id = "rat_q_3",
                prompt = "کدام گزینه با نسبت ۳ : ۴ مساوی است؟",
                mathExpression = "3 : 4 = ?",
                options = listOf("6 : 7", "9 : 12", "4 : 3", "6 : 12"),
                correctOptionIndex = 1,
                explanation = "با ضرب هر دو طرف نسبت ۳:۴ در ۳، نسبت مساوی ۹:۱۲ به‌دست می‌آید."
            ),
            PracticeQuestion(
                id = "rat_q_4",
                prompt = "مقدار x در تناسب زیر کدام است؟",
                mathExpression = "{frac:5|8} = {frac:15|x}",
                options = listOf("18", "20", "24", "30"),
                correctOptionIndex = 2,
                explanation = "صورت ۳ برابر شده است؛ پس مخرج هم ۳ برابر می‌شود: ۸ × ۳ = ۲۴."
            ),
            PracticeQuestion(
                id = "rat_q_5",
                prompt = "نسبت ۵۰ سانتی‌متر به ۱ متر پس از هم‌واحدکردن و ساده‌سازی کدام است؟",
                mathExpression = "50 : 100",
                options = listOf("50 : 1", "1 : 2", "2 : 1", "1 : 5"),
                correctOptionIndex = 1,
                explanation = "۱ متر برابر ۱۰۰ سانتی‌متر است. نسبت ۵۰:۱۰۰ با تقسیم بر ۵۰ به ۱:۲ ساده می‌شود."
            ),
            PracticeQuestion(
                id = "rat_q_6",
                prompt = "در یک باغ به ازای هر ۳ درخت سیب، ۲ درخت گلابی هست. اگر ۱۲ درخت سیب باشد، چند درخت گلابی داریم؟",
                mathExpression = "{frac:3|2} = {frac:12|x}",
                options = listOf("6", "8", "9", "10"),
                correctOptionIndex = 1,
                explanation = "۱۲ ÷ ۳ = ۴ برابر شده است؛ پس تعداد گلابی‌ها ۲ × ۴ = ۸ است."
            )
        )
    )
}
