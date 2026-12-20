package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.PracticeQuestion
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object PercentageContent {
    val module = EducationalModule(
        id = LearningModuleId.PERCENTAGE,
        title = "درصد",
        description = "درک تصویری مفهوم درصد با جدول ۱۰۰ تایی، ارتباط با کسر و اعشار، افزایش و کاهش درصدی.",
        topicCategory = "نسبت و درصد",
        educationalLevel = EducationalLevel.ELEMENTARY_AND_LOWER_SECONDARY,
        curriculumNote = "درصد در دوره دبستان معرفی و با کاربردهایی مانند تخفیف و سود همراه می‌شود و در متوسطه اول در آمار و مسائل کاربردی استفاده می‌شود.",
        keywords = listOf("درصد", "تخفیف", "افزایش درصدی", "کاهش درصدی", "تبدیل به درصد", "صد خانه", "نسبت به کل"),
        learningObjectives = listOf(
            "درک درصد به‌عنوان نسبتی با مخرج 100 روی شبکه صدتایی",
            "تبدیل روان بین درصد، کسر و عدد اعشاری",
            "محاسبه درصد یک مقدار و درصد جزء نسبت به کل",
            "حل مسائل افزایش و کاهش درصدی مانند تخفیف فروشگاه"
        ),
        rememberNotes = listOf(
            "درصد (%) همیشه یعنی «از هر 100 تا»؛ بنابراین 25% = 25/100 = 0.25 = 1/4.",
            "100% یک عدد برابر خودش است و 50% دقیقاً نصف آن عدد است.",
            "در کاهش درصدی، مقدار درصد را از عدد اصلی کم می‌کنیم؛ در افزایش درصدی، به آن اضافه می‌کنیم."
        ),
        lessons = listOf(
            LessonItem(
                id = "pct_1",
                title = "۱. مفهوم درصد",
                explanation = "واژه «درصد» یعنی «به ازای هر ۱۰۰». اگر یک مربع را به ۱۰۰ خانه مساوی تقسیم کنیم و ۲۵ خانه آن را رنگ بزنیم، ۲۵ درصد (%) از شکل رنگ شده است.",
                visual = VisualSpec.PercentageGridSpec(25, "۲۵ خانه از ۱۰۰ خانه = 25%")
            ),
            LessonItem(
                id = "pct_2",
                title = "۲. ارتباط درصد با کسر",
                explanation = "هر درصد در واقع یک کسر با مخرج 100 است که پس از نوشتن می‌توانیم آن را ساده کنیم.",
                formula = "50% = 50/100 = 1/2"
            ),
            LessonItem(
                id = "pct_3",
                title = "۳. ارتباط درصد با عدد اعشاری",
                explanation = "برای تبدیل درصد به اعشار، آن را بر 100 تقسیم می‌کنیم (ممیز دو رقم به چپ حرکت می‌کند).",
                formula = "35% = 0.35  ,  8% = 0.08"
            ),
            LessonItem(
                id = "pct_4",
                title = "۴. تبدیل کسر به درصد",
                explanation = "اگر بتوانیم مخرج کسر را به 100 برسانیم، صورت جدید همان درصد است؛ در غیر این صورت، کسر را در 100 ضرب می‌کنیم.",
                formula = "3/5 = 60/100 = 60%"
            ),
            LessonItem(
                id = "pct_5",
                title = "۵. تبدیل اعشار به درصد",
                explanation = "برای تبدیل عدد اعشاری به درصد، آن را در 100 ضرب می‌کنیم (ممیز دو رقم به راست می‌رود).",
                formula = "0.6 = 0.6 × 100 = 60%"
            ),
            LessonItem(
                id = "pct_6",
                title = "۶. محاسبه درصد یک عدد",
                explanation = "برای پیدا کردن P% از یک عدد، آن عدد را در P ضرب و بر 100 تقسیم می‌کنیم. مثلاً 10% هر عدد یعنی تقسیم آن بر 10.",
                formula = "20% × 150 = (20 × 150) ÷ 100 = 30",
                visual = VisualSpec.PercentageGridSpec(20, "۲۰% یعنی یک‌پنجم کل")
            ),
            LessonItem(
                id = "pct_7",
                title = "۷. درصد یک مقدار نسبت به مقدار دیگر",
                explanation = "برای فهمیدن این‌که جزء چند درصد از کل است، نسبت جزء به کل را می‌نویسیم و سپس در 100 ضرب می‌کنیم.",
                formula = "(part ÷ whole) × 100%"
            ),
            LessonItem(
                id = "pct_8",
                title = "۸. افزایش درصدی",
                explanation = "ابتدا مقدار افزایش را با ضرب در درصد حساب می‌کنیم، سپس آن را با مقدار اولیه جمع می‌زنیم.",
                formula = "final = base + (base × P ÷ 100)"
            ),
            LessonItem(
                id = "pct_9",
                title = "۹. کاهش درصدی",
                explanation = "مانند تخفیف: ابتدا مقدار کاهش را پیدا می‌کنیم و سپس از مقدار اولیه کم می‌کنیم.",
                formula = "final = base - (base × P ÷ 100)"
            ),
            LessonItem(
                id = "pct_10",
                title = "۱۰. مسائل ساده کاربردی",
                explanation = "تخفیف کتاب، نمره آزمون از ۲۰ به درصد، و مقایسه پیشرفت یادگیری همگی نمونه‌های واقعی استفاده از درصد هستند.",
                visual = VisualSpec.PercentageGridSpec(75, "۷۵% معادل سه چهارم کل")
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "pct_ex_1",
                title = "تبدیل کسر به درصد",
                problem = "کسر 2/5 چند درصد است؟",
                steps = listOf(
                    "برای رساندن مخرج 5 به 100، صورت و مخرج را در 20 ضرب می‌کنیم.",
                    "(2 × 20) / (5 × 20) = 40/100.",
                    "پس برابر 40% است."
                ),
                finalAnswer = "40%",
                visual = VisualSpec.PercentageGridSpec(40, "40% از کل")
            ),
            WorkedExample(
                id = "pct_ex_2",
                title = "محاسبه درصد یک عدد",
                problem = "25% از 80 چقدر است؟",
                steps = listOf(
                    "25% = 25/100 = 1/4.",
                    "مقدار: (25 × 80) ÷ 100 = 2000 ÷ 100 = 20."
                ),
                finalAnswer = "20"
            ),
            WorkedExample(
                id = "pct_ex_3",
                title = "تخفیف (کاهش درصدی)",
                problem = "کتابی 120 هزار تومان قیمت دارد و 10% تخفیف می‌خورد. قیمت نهایی چقدر است؟",
                steps = listOf(
                    "مقدار تخفیف: 10% از 120 = 12 هزار تومان.",
                    "قیمت نهایی: 120 - 12 = 108 هزار تومان."
                ),
                finalAnswer = "108"
            ),
            WorkedExample(
                id = "pct_ex_4",
                title = "افزایش درصدی",
                problem = "تعداد کتاب‌های یک قفسه 50 عدد است و 20% بیشتر می‌شود. تعداد جدید چند کتاب است؟",
                steps = listOf(
                    "مقدار افزایش: (20 × 50) ÷ 100 = 10 کتاب.",
                    "تعداد جدید: 50 + 10 = 60 کتاب."
                ),
                finalAnswer = "60"
            )
        ),
        questions = listOf(
            PracticeQuestion(
                id = "pct_q_1",
                prompt = "کسر ساده معادل 25% کدام است؟",
                mathExpression = "25%",
                options = listOf("1/2", "1/4", "1/5", "2/5"),
                correctOptionIndex = 1,
                explanation = "25% برابر 25/100 است. با تقسیم صورت و مخرج بر 25 به کسر ساده 1/4 می‌رسیم."
            ),
            PracticeQuestion(
                id = "pct_q_2",
                prompt = "عدد اعشاری 0.7 چند درصد است؟",
                mathExpression = "0.7",
                options = listOf("7%", "70%", "0.7%", "17%"),
                correctOptionIndex = 1,
                explanation = "برای تبدیل اعشار به درصد آن را در 100 ضرب می‌کنیم: 0.7 × 100 = 70%."
            ),
            PracticeQuestion(
                id = "pct_q_3",
                prompt = "20% از عدد 200 برابر چند است؟",
                mathExpression = "20% × 200",
                options = listOf("20", "40", "50", "80"),
                correctOptionIndex = 1,
                explanation = "(20 × 200) ÷ 100 = 4000 ÷ 100 = 40."
            ),
            PracticeQuestion(
                id = "pct_q_4",
                prompt = "دانش‌آموزی 15 نمره از 20 گرفته است. نمره او چند درصد است؟",
                mathExpression = "15/20",
                options = listOf("65%", "70%", "75%", "80%"),
                correctOptionIndex = 2,
                explanation = "با ضرب صورت و مخرج 15/20 در 5، کسر 75/100 به‌دست می‌آید یعنی 75%."
            ),
            PracticeQuestion(
                id = "pct_q_5",
                prompt = "کالایی به قیمت 100 هزار تومان با 15% تخفیف، چند هزار تومان فروخته می‌شود؟",
                mathExpression = "100 - 15%",
                options = listOf("75", "85", "90", "115"),
                correctOptionIndex = 1,
                explanation = "15% از 100 برابر 15 است؛ پس قیمت نهایی 100 - 15 = 85 هزار تومان است."
            ),
            PracticeQuestion(
                id = "pct_q_6",
                prompt = "اگر عدد 60 به میزان 50% افزایش یابد، به چه عددی می‌رسد؟",
                mathExpression = "60 + 50%",
                options = listOf("75", "80", "90", "110"),
                correctOptionIndex = 2,
                explanation = "50% از 60 برابر نصف آن یعنی 30 است. بنابراین مقدار نهایی 60 + 30 = 90 می‌شود."
            )
        )
    )
}
