package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.PracticeQuestion
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object RatioContent {
    val module = EducationalModule(
        id = LearningModuleId.RATIO,
        title = "نسبت و تناسب",
        description = "مقایسه دو مقدار، ساده‌کردن نسبت، جدول تناسب مستقیم و یافتن مقدار مجهول با مثال‌های روزمره.",
        topicCategory = "نسبت و درصد",
        educationalLevel = EducationalLevel.ELEMENTARY_AND_LOWER_SECONDARY,
        curriculumNote = "نسبت و تناسب مستقیم از مباحث مهم دوره دبستان هستند و کاربردهای هندسی آن (مقیاس و تشابه) در متوسطه اول گسترش می‌یابد.",
        keywords = listOf("نسبت", "تناسب", "جدول تناسب", "تناسب مستقیم", "مجهول", "نسبت مساوی", "مقایسه", "ساده کردن نسبت"),
        learningObjectives = listOf(
            "بیان رابطه دو کمیت هم‌واحد به‌صورت نسبت",
            "ساده‌کردن نسبت‌ها و ساختن نسبت‌های مساوی",
            "استفاده از جدول تناسب مستقیم برای یافتن مقدار مجهول",
            "حل مسائل روزمره خرید، دستور آشپزی و مسافت"
        ),
        rememberNotes = listOf(
            "ترتیب نوشتن نسبت مهم است: نسبت 2 به 3 (2:3) با نسبت 3 به 2 (3:2) متفاوت است.",
            "در یک تناسب مستقیم، حاصل‌ضرب طرفین با حاصل‌ضرب وسطین برابر است.",
            "قبل از نوشتن نسبت دو مقدار دارای واحد (مثل متر و سانتی‌متر)، آن‌ها را هم‌واحد کنید."
        ),
        lessons = listOf(
            LessonItem(
                id = "rat_1",
                title = "۱. مفهوم نسبت",
                explanation = "نسبت نشان می‌دهد که یک مقدار چند برابر مقدار دیگر است یا چه سهمی در مقایسه با آن دارد. برای مثال، اگر در کلاسی ۲ مداد آبی و ۳ مداد قرمز باشد، نسبت آبی به قرمز ۲ به ۳ است.",
                visual = VisualSpec.RatioBarSpec(2, 3, "آبی", "قرمز")
            ),
            LessonItem(
                id = "rat_2",
                title = "۲. مقایسه دو مقدار",
                explanation = "در مقایسه دو کمیت با نسبت، برخلاف تفریق که «تفاوت» را می‌سنجد، ما «چند برابر بودن» را بررسی می‌کنیم. اگر دو مقدار واحد متفاوت دارند، ابتدا آن‌ها را هم‌واحد می‌کنیم.",
                formula = "20 cm : 1 m = 20 : 100 = 1 : 5"
            ),
            LessonItem(
                id = "rat_3",
                title = "۳. نمایش نسبت",
                explanation = "یک نسبت را می‌توان به سه شکل خواند یا نوشت: به‌صورت کلامی (۲ به ۳)، با دونقطه (2 : 3) یا به‌صورت کسر (2/3).",
                formula = "2 : 3  =  2/3"
            ),
            LessonItem(
                id = "rat_4",
                title = "۴. ساده‌کردن نسبت",
                explanation = "برای ساده‌کردن یک نسبت، هر دو عدد را بر ب.م.م آن‌ها تقسیم می‌کنیم تا ساده‌ترین شکل ممکن به‌دست آید.",
                formula = "12 : 18 = (12÷6) : (18÷6) = 2 : 3"
            ),
            LessonItem(
                id = "rat_5",
                title = "۵. نسبت‌های مساوی",
                explanation = "با ضرب یا تقسیم هر دو طرف نسبت در یک عدد غیرصفر، یک نسبت مساوی ساخته می‌شود.",
                formula = "2 : 3 = 4 : 6 = 6 : 9"
            ),
            LessonItem(
                id = "rat_6",
                title = "۶. جدول تناسب",
                explanation = "جدول تناسب کمک می‌کند رابطه‌ی دو کمیت را منظم ببینیم. در یک جدول تناسب مستقیم، اگر ردیف اول در یک عدد ضرب شود، ردیف دوم هم در همان عدد ضرب می‌شود.",
                visual = VisualSpec.ProportionTableSpec(
                    topHeader = "تعداد دفتر",
                    bottomHeader = "قیمت (هزار تومان)",
                    columns = listOf("1" to "15", "2" to "30", "3" to "45", "4" to "60")
                )
            ),
            LessonItem(
                id = "rat_7",
                title = "۷. تناسب مستقیم",
                explanation = "زمانی که دو کمیت با هم هم‌جهت تغییر کنند — یعنی اگر یکی دو برابر شود، دیگری هم دو برابر شود — میان آن‌ها تناسب مستقیم برقرار است.",
                formula = "a/b = c/d  →  a × d = b × c"
            ),
            LessonItem(
                id = "rat_8",
                title = "۸. پیدا کردن مقدار مجهول",
                explanation = "برای یافتن مقدار مجهول (x) در تناسب مستقیم، می‌توانیم از جدول تناسب یا ضرب طرفین و وسطین استفاده کنیم: دو عدد روی قطر معلوم را ضرب کرده و بر عدد روبه‌روی مجهول تقسیم می‌کنیم.",
                formula = "a/b = c/x  →  x = (b × c) ÷ a"
            ),
            LessonItem(
                id = "rat_9",
                title = "۹. مسئله‌های روزمره",
                explanation = "در خرید چند عدد کالا با قیمت واحد ثابت، مقدار مواد لازم برای تهیه غذا برای تعداد نفرات بیشتر، و حرکت با سرعت ثابت از تناسب مستقیم استفاده می‌کنیم."
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "rat_ex_1",
                title = "ساده‌کردن یک نسبت",
                problem = "نسبت 24 به 36 را ساده کنید.",
                steps = listOf(
                    "ب.م.م (24, 36) = 12.",
                    "هر دو طرف را بر 12 تقسیم می‌کنیم: 24÷12 = 2 و 36÷12 = 3."
                ),
                finalAnswer = "2 : 3",
                visual = VisualSpec.RatioBarSpec(2, 3, "بخش اول", "بخش دوم")
            ),
            WorkedExample(
                id = "rat_ex_2",
                title = "یافتن قیمت در خرید",
                problem = "قیمت 3 مداد 18 هزار تومان است. قیمت 5 مداد هم‌نوع چقدر است؟",
                steps = listOf(
                    "تناسب مستقیم می‌نویسیم: 3 / 18 = 5 / x.",
                    "ابتدا قیمت 1 مداد را پیدا می‌کنیم: 18 ÷ 3 = 6 هزار تومان.",
                    "قیمت 5 مداد: 5 × 6 = 30 هزار تومان."
                ),
                finalAnswer = "30"
            ),
            WorkedExample(
                id = "rat_ex_3",
                title = "مواد لازم آشپزی",
                problem = "برای تهیه شربت برای 2 نفر، 3 قاشق شکر لازم است. برای 6 نفر چند قاشق شکر می‌خواهیم؟",
                steps = listOf(
                    "تعداد نفرات از 2 به 6 رسیده است، یعنی 3 برابر شده است.",
                    "پس مقدار شکر هم 3 برابر می‌شود: 3 × 3 = 9 قاشق."
                ),
                finalAnswer = "9"
            ),
            WorkedExample(
                id = "rat_ex_4",
                title = "حل تناسب با طرفین و وسطین",
                problem = "مقدار مجهول x را در تناسب 4/10 = 6/x بیابید.",
                steps = listOf(
                    "ضرب طرفین و وسطین: 4 × x = 10 × 6 = 60.",
                    "هر دو طرف را بر 4 تقسیم می‌کنیم: x = 60 ÷ 4 = 15."
                ),
                finalAnswer = "15"
            )
        ),
        questions = listOf(
            PracticeQuestion(
                id = "rat_q_1",
                prompt = "ساده‌ترین شکل نسبت زیر کدام است؟",
                mathExpression = "15 : 25",
                options = listOf("3 : 5", "5 : 3", "1 : 2", "10 : 20"),
                correctOptionIndex = 0,
                explanation = "ب.م.م (15, 25) برابر 5 است. با تقسیم هر دو عدد بر 5، نسبت ساده 3 : 5 به‌دست می‌آید (ترتیب اعداد حفظ می‌شود)."
            ),
            PracticeQuestion(
                id = "rat_q_2",
                prompt = "اگر 2 دفترچه 20 هزار تومان باشد، قیمت 7 دفترچه چقدر است؟",
                mathExpression = "2/20 = 7/x",
                options = listOf("50", "60", "70", "80"),
                correctOptionIndex = 2,
                explanation = "قیمت هر دفترچه 20 ÷ 2 = 10 هزار تومان است؛ پس قیمت 7 دفترچه برابر 7 × 10 = 70 هزار تومان است."
            ),
            PracticeQuestion(
                id = "rat_q_3",
                prompt = "کدام گزینه با نسبت 3 : 4 مساوی است؟",
                mathExpression = "3 : 4 = ?",
                options = listOf("6 : 7", "9 : 12", "4 : 3", "6 : 12"),
                correctOptionIndex = 1,
                explanation = "با ضرب هر دو طرف نسبت 3 : 4 در عدد 3، نسبت مساوی 9 : 12 به‌دست می‌آید."
            ),
            PracticeQuestion(
                id = "rat_q_4",
                prompt = "مقدار x در تناسب زیر کدام است؟",
                mathExpression = "5/8 = 15/x",
                options = listOf("18", "20", "24", "30"),
                correctOptionIndex = 2,
                explanation = "چون صورت از 5 به 15 (سه برابر) رسیده است، مخرج هم سه برابر می‌شود: 8 × 3 = 24."
            ),
            PracticeQuestion(
                id = "rat_q_5",
                prompt = "نسبت 50 سانتی‌متر به 1 متر پس از هم‌واحدکردن و ساده‌سازی کدام است؟",
                mathExpression = "50 cm : 1 m",
                options = listOf("50 : 1", "1 : 2", "2 : 1", "1 : 5"),
                correctOptionIndex = 1,
                explanation = "ابتدا 1 متر را به 100 سانتی‌متر تبدیل می‌کنیم. نسبت 50 : 100 با تقسیم بر 50 به 1 : 2 ساده می‌شود."
            ),
            PracticeQuestion(
                id = "rat_q_6",
                prompt = "در یک باغ به ازای هر 3 درخت سیب، 2 درخت گلابی کاشته شده است. اگر 12 درخت سیب داشته باشیم، چند درخت گلابی داریم؟",
                mathExpression = "3/2 = 12/x",
                options = listOf("6", "8", "9", "10"),
                correctOptionIndex = 1,
                explanation = "12 ÷ 3 = 4 برابر شده است؛ پس تعداد درختان گلابی برابر 2 × 4 = 8 است."
            )
        )
    )
}
