package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.PracticeQuestion
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object DecimalsContent {
    val module = EducationalModule(
        id = LearningModuleId.DECIMALS,
        title = "اعداد اعشاری و تقریب",
        description = "آموزش ارزش مکانی اعشار، نمایش روی محور، مقایسه، تبدیل کسر به اعشار، چهار عمل و گرد کردن.",
        topicCategory = "اعداد و عملیات",
        educationalLevel = EducationalLevel.ELEMENTARY_AND_LOWER_SECONDARY,
        curriculumNote = "مفاهیم پایه و چهار عمل اعشار در دبستان تدریس می‌شوند و در متوسطه اول در چارچوب عددهای گویا و تقریب ادامه می‌یابند.",
        keywords = listOf("اعشار", "عدد اعشاری", "ارزش مکانی", "دهم", "صدم", "هزارم", "محور اعداد", "گرد کردن", "تقریب", "مقایسه اعشار", "تبدیل کسر به اعشار"),
        learningObjectives = listOf(
            "شناخت جایگاه دهم، صدم و هزارم و نقش ممیز",
            "مقایسه و مرتب‌سازی دقیق اعداد اعشاری",
            "انجام دقیق چهار عمل اصلی روی اعداد اعشاری",
            "تبدیل کسر به اعشار و گرد کردن عدد به جایگاه دلخواه"
        ),
        rememberNotes = listOf(
            "صفرهای انتهای بخش اعشاری (سمت راست ممیز) مقدار عدد را عوض نمی‌کنند؛ مثلاً 2.50 = 2.5.",
            "در عدد صحیح، حذف صفرهای سمت راست مجاز نیست چون ارزش مکانی تغییر می‌کند (40 ≠ 4).",
            "برای جمع و تفریق اعشار، ممیزها باید دقیقاً زیر هم باشند.",
            "برای گرد کردن، به رقم بلافاصله بعد از جایگاه مورد نظر نگاه کنید: اگر ۵ یا بیشتر بود، یک واحد اضافه می‌شود."
        ),
        lessons = listOf(
            LessonItem(
                id = "dec_1",
                title = "۱. مفهوم عدد اعشاری",
                explanation = "عدد اعشاری نمایشی از یک عدد کامل و بخشی کوچک‌تر از یک واحد است که با ممیز (.) از هم جدا می‌شوند. مثلاً 3.4 یعنی 3 واحد کامل و 4 دهم.",
                visual = VisualSpec.DecimalPlaceSpec("3.4")
            ),
            LessonItem(
                id = "dec_2",
                title = "۲. ارزش مکانی ارقام",
                explanation = "سمت چپ ممیز جایگاه‌های صحیح (یکان، دهگان، صدگان...) قرار دارند و سمت راست ممیز جایگاه‌های اعشاری (دهم، صدم، هزارم...). هرچه به سمت راست برویم، ارزش رقم ده برابر کوچک‌تر می‌شود.",
                visual = VisualSpec.DecimalPlaceSpec("24.375")
            ),
            LessonItem(
                id = "dec_3",
                title = "۳. دهم، صدم و هزارم",
                explanation = "یک دهم برابر 1/10 است، یک صدم برابر 1/100 و یک هزارم برابر 1/1000. همچنین گذاشتن صفر در انتهای بخش اعشاری مقدار را تغییر نمی‌دهد.",
                formula = "0.5 = 0.50 = 0.500",
                visual = VisualSpec.DecimalPlaceSpec("1.50", highlightZeroNote = true)
            ),
            LessonItem(
                id = "dec_4",
                title = "۴. نمایش اعشار روی محور اعداد",
                explanation = "اگر فاصله بین دو عدد صحیح متوالی (مثل 0 تا 1) را به ۱۰ قسمت مساوی تقسیم کنیم، هر علامت کوچک یک دهم (0.1) را نشان می‌دهد.",
                visual = VisualSpec.DecimalNumberLineSpec(value = 1.3, start = 0, end = 2)
            ),
            LessonItem(
                id = "dec_5",
                title = "۵. مقایسه اعداد اعشاری",
                explanation = "ابتدا بخش صحیح را مقایسه می‌کنیم. اگر برابر بودند، به‌ترتیب دهم، صدم و هزارم را می‌سنجیم. تعداد ارقام اعشار به‌تنهایی معیار بزرگی نیست؛ مثلاً 0.8 از 0.75 بزرگ‌تر است.",
                formula = "0.8 = 0.80 > 0.75"
            ),
            LessonItem(
                id = "dec_6",
                title = "۶. مرتب‌سازی اعداد",
                explanation = "برای مرتب‌کردن چند عدد اعشاری، بهتر است با اضافه‌کردن صفر در انتهای بخش اعشار، تعداد ارقام پس از ممیز همه را برابر کنیم تا مقایسه اشتباه نشود.",
                formula = "0.30 < 0.35 < 0.40"
            ),
            LessonItem(
                id = "dec_7",
                title = "۷. تبدیل کسر به اعشار",
                explanation = "کافی است صورت را بر مخرج تقسیم کنیم؛ یا اگر ممکن است کسر را به مخرج 10، 100 یا 1000 برسانیم.",
                formula = "3/4 = 75/100 = 0.75"
            ),
            LessonItem(
                id = "dec_8",
                title = "۸. جمع اعداد اعشاری",
                explanation = "عددها را طوری می‌نویسیم که ممیزها دقیقاً زیر هم قرار گیرند؛ اگر تعداد ارقام اعشار برابر نبود، انتها را با صفر پر می‌کنیم و سپس مانند اعداد صحیح جمع می‌زنیم.",
                formula = "2.40 + 1.35 = 3.75"
            ),
            LessonItem(
                id = "dec_9",
                title = "۹. تفریق اعداد اعشاری",
                explanation = "ممیزها را زیر هم می‌گذاریم، جایگاه‌های خالی بعد از ممیز را صفر می‌گذاریم و از راست به چپ تفریق می‌کنیم.",
                formula = "5.00 - 1.25 = 3.75"
            ),
            LessonItem(
                id = "dec_10",
                title = "۱۰. ضرب اعداد اعشاری",
                explanation = "ابتدا عددها را بدون ممیز ضرب می‌کنیم. سپس تعداد کل ارقام اعشار هر دو عامل را جمع زده و در پاسخ از سمت راست به همان اندازه جدا می‌کنیم.",
                formula = "1.2 × 0.3 = 0.36"
            ),
            LessonItem(
                id = "dec_11",
                title = "۱۱. تقسیم اعداد اعشاری",
                explanation = "برای سادگی، مقسوم و مقسوم‌علیه را در یک توان مناسب از 10 (مثل 10 یا 100) ضرب می‌کنیم تا مقسوم‌علیه عدد صحیح شود و سپس تقسیم می‌کنیم.",
                formula = "4.8 ÷ 0.4 = 48 ÷ 4 = 12"
            ),
            LessonItem(
                id = "dec_12",
                title = "۱۲. گرد کردن و تقریب",
                explanation = "برای گرد کردن به جایگاه دلخواه، رقم سمت راست آن را می‌بینیم: اگر 0 تا 4 بود، جایگاه ثابت می‌ماند؛ اگر 5 تا 9 بود، یک واحد به جایگاه اضافه می‌شود.",
                formula = "3.47 ≈ 3.5 (تقریب تا دهم)"
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "dec_ex_1",
                title = "مقایسه دو عدد اعشاری با طول متفاوت",
                problem = "بین 2.4 و 2.38 کدام عدد بزرگ‌تر است؟",
                steps = listOf(
                    "بخش صحیح هر دو عدد برابر 2 است.",
                    "برای مقایسه آسان، به انتهای 2.4 صفر اضافه می‌کنیم: 2.40.",
                    "مقایسه صدم‌ها: 2.40 > 2.38، پس 2.4 بزرگ‌تر است."
                ),
                finalAnswer = "2.4 > 2.38"
            ),
            WorkedExample(
                id = "dec_ex_2",
                title = "جمع دقیق اعداد اعشاری",
                problem = "حاصل 12.6 + 3.45 را محاسبه کنید.",
                steps = listOf(
                    "هم‌تراز کردن ممیزها: 12.60 و 3.45.",
                    "جمع صدم‌ها: 0 + 5 = 5؛ دهم‌ها: 6 + 4 = 10 (0 نوشته و 1 منتقل می‌شود).",
                    "جمع بخش صحیح: 12 + 3 + 1 = 16."
                ),
                finalAnswer = "16.05"
            ),
            WorkedExample(
                id = "dec_ex_3",
                title = "ضرب دو عدد اعشاری",
                problem = "حاصل 0.25 × 0.4 را بیابید.",
                steps = listOf(
                    "بدون ممیز ضرب می‌کنیم: 25 × 4 = 100.",
                    "مجموع ارقام اعشار: 2 + 1 = 3 رقم.",
                    "سه رقم از راست جدا می‌کنیم: 0.100 که همان 0.1 است."
                ),
                finalAnswer = "0.1"
            ),
            WorkedExample(
                id = "dec_ex_4",
                title = "گرد کردن تا رقم صدم",
                problem = "عدد 7.368 را تا صدم گرد کنید.",
                steps = listOf(
                    "رقم جایگاه صدم 6 است و رقم بعد از آن (هزارم) 8 است.",
                    "چون 8 ≥ 5 است، یک واحد به 6 اضافه می‌شود و برابر 7 می‌گردد."
                ),
                finalAnswer = "7.37"
            )
        ),
        questions = listOf(
            PracticeQuestion(
                id = "dec_q_1",
                prompt = "کدام عدد بزرگ‌تر است؟",
                mathExpression = "0.6  ؟  0.59",
                options = listOf("0.59", "0.6", "مساوی‌اند", "قابل مقایسه نیستند"),
                correctOptionIndex = 1,
                explanation = "با اضافه‌کردن صفر به 0.6، آن را به 0.60 تبدیل می‌کنیم. چون 60 صدم از 59 صدم بزرگ‌تر است، پس 0.6 بزرگ‌تر است."
            ),
            PracticeQuestion(
                id = "dec_q_2",
                prompt = "در عدد 14.382، رقم 8 در چه جایگاهی قرار دارد؟",
                mathExpression = "14.382",
                options = listOf("دهم", "صدم", "هزارم", "دهگان"),
                correctOptionIndex = 1,
                explanation = "اولین رقم پس از ممیز (3) دهم، دومین رقم (8) صدم و سومین رقم (2) هزارم است."
            ),
            PracticeQuestion(
                id = "dec_q_3",
                prompt = "حاصل تفریق زیر کدام است؟",
                mathExpression = "5.0 - 1.35",
                options = listOf("4.35", "3.65", "3.75", "4.65"),
                correctOptionIndex = 1,
                explanation = "5.0 را به‌صورت 5.00 می‌نویسیم: 5.00 - 1.35 = 3.65."
            ),
            PracticeQuestion(
                id = "dec_q_4",
                prompt = "حاصل ضرب زیر کدام است؟",
                mathExpression = "1.5 × 0.2",
                options = listOf("3", "0.3", "0.03", "1.7"),
                correctOptionIndex = 1,
                explanation = "15 × 2 = 30. مجموع ارقام اعشار 2 رقم است؛ پس 0.30 = 0.3."
            ),
            PracticeQuestion(
                id = "dec_q_5",
                prompt = "کسر 3/4 به‌صورت اعشاری کدام است؟",
                mathExpression = "3/4",
                options = listOf("0.34", "0.75", "0.25", "1.25"),
                correctOptionIndex = 1,
                explanation = "با ضرب صورت و مخرج در 25، کسر 75/100 به‌دست می‌آید که برابر 0.75 است."
            ),
            PracticeQuestion(
                id = "dec_q_6",
                prompt = "حاصل گرد کردن 4.246 تا جایگاه دهم کدام است؟",
                mathExpression = "4.246",
                options = listOf("4.2", "4.3", "4.25", "4.0"),
                correctOptionIndex = 0,
                explanation = "رقم بعد از جایگاه دهم (یعنی جایگاه صدم) برابر 4 است. چون 4 < 5 است، رقم دهم ثابت می‌ماند و حاصل 4.2 می‌شود."
            )
        )
    )
}
