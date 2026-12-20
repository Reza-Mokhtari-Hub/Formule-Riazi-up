package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.PracticeQuestion
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object FractionsContent {
    val module = EducationalModule(
        id = LearningModuleId.FRACTIONS,
        title = "کسرها",
        description = "آموزش تصویری مفهوم کسر، هم‌مخرج‌کردن، مقایسه، چهار عمل اصلی و تبدیل عدد مخلوط.",
        topicCategory = "اعداد و عملیات",
        educationalLevel = EducationalLevel.ELEMENTARY_AND_LOWER_SECONDARY,
        curriculumNote = "این مبحث در دوره دبستان (آشنایی و چهار عمل کسر) و دوره متوسطه اول (اعداد گویا و کسرهای منفی) به‌صورت پلکانی پوشش داده می‌شود.",
        keywords = listOf("کسر", "صورت", "مخرج", "کسر مساوی", "ساده کردن کسر", "عدد مخلوط", "جمع کسر", "تفریق کسر", "ضرب کسر", "تقسیم کسر", "مقایسه کسر"),
        learningObjectives = listOf(
            "درک نقش صورت و مخرج در نمایش بخش‌هایی از یک واحد",
            "تشخیص کسرهای مساوی و ساده‌کردن کسر با کمک ب.م.م",
            "مقایسه و انجام دقیق چهار عمل اصلی روی کسرها",
            "تبدیل عدد مخلوط به کسر بزرگ‌تر از واحد و برعکس"
        ),
        rememberNotes = listOf(
            "مخرج کسر هیچ‌گاه نمی‌تواند صفر باشد.",
            "برای جمع و تفریق کسرها، ابتدا آن‌ها را هم‌مخرج می‌کنیم؛ مخرج‌ها هرگز با هم جمع نمی‌شوند!",
            "در ضرب کسرها صورت در صورت و مخرج در مخرج ضرب می‌شود.",
            "در تقسیم کسرها، کسر اول را در معکوس کسر دوم ضرب می‌کنیم.",
            "در کسرهای منفی، می‌توانیم علامت منفی را در صورت قرار دهیم تا محاسبه ساده‌تر شود."
        ),
        lessons = listOf(
            LessonItem(
                id = "frac_1",
                title = "۱. مفهوم کسر",
                explanation = "وقتی یک واحد کامل (مثلاً یک کیک یا نوار کاغذی) را به قسمت‌های کاملاً مساوی تقسیم کنیم و چند قسمت آن را برداریم، برای نشان‌دادن آن از کسر استفاده می‌کنیم.",
                visual = VisualSpec.FractionBarSpec(3, 5, "۳ قسمت از ۵ قسمت مساوی")
            ),
            LessonItem(
                id = "frac_2",
                title = "۲. صورت و مخرج",
                explanation = "در هر کسر، عدد پایین را مخرج می‌گویند که تعداد کل قسمت‌های مساوی واحد است؛ عدد بالا را صورت می‌گویند که تعداد قسمت‌های انتخاب‌شده را نشان می‌دهد. مخرج هیچ‌وقت صفر نمی‌شود.",
                formula = "numerator / denominator  (denominator ≠ 0)"
            ),
            LessonItem(
                id = "frac_3",
                title = "۳. نمایش کسر با شکل",
                explanation = "یک نوار مستطیلی را به تعداد مخرج، به خانه‌های هم‌اندازه تقسیم می‌کنیم و به تعداد صورت، رنگ می‌زنیم. با شکل می‌توانیم بزرگی کسر را فوراً ببینیم.",
                visual = VisualSpec.FractionBarSpec(2, 4, "دو چهارم = یک نیم")
            ),
            LessonItem(
                id = "frac_4",
                title = "۴. کسرهای مساوی",
                explanation = "اگر صورت و مخرج یک کسر را در یک عدد غیرصفر ضرب یا تقسیم کنیم، مقدار کسر عوض نمی‌شود و یک کسر مساوی به‌دست می‌آید.",
                formula = "1/2 = 2/4 = 3/6",
                visual = VisualSpec.FractionCompareSpec(1, 2, 2, 4, "=")
            ),
            LessonItem(
                id = "frac_5",
                title = "۵. ساده‌کردن کسر",
                explanation = "برای ساده‌کردن کسر، صورت و مخرج را بر بزرگ‌ترین شمارنده مشترک (ب.م.م) تقسیم می‌کنیم تا دیگر شمارنده مشترک بزرگ‌تر از ۱ نداشته باشند.",
                formula = "12/18 = (12÷6)/(18÷6) = 2/3"
            ),
            LessonItem(
                id = "frac_6",
                title = "۶. کسرهای کوچک‌تر و بزرگ‌تر از واحد",
                explanation = "اگر صورت کوچک‌تر از مخرج باشد، کسر از ۱ کوچک‌تر است (مانند 3/5). اگر صورت مساوی مخرج باشد، برابر ۱ است (4/4). اگر صورت بزرگ‌تر از مخرج باشد، کسر از ۱ بزرگ‌تر است (7/4).",
                visual = VisualSpec.FractionBarSpec(7, 4, "۷ چهارم = یک واحد کامل + ۳ چهارم")
            ),
            LessonItem(
                id = "frac_7",
                title = "۷. مقایسه کسرها",
                explanation = "در کسرهای هم‌مخرج، کسری بزرگ‌تر است که صورت بزرگ‌تری دارد. اگر مخرج‌ها متفاوت باشند، ابتدا با کمک ک.م.م آن‌ها را هم‌مخرج می‌کنیم و بعد صورت‌ها را مقایسه می‌کنیم.",
                visual = VisualSpec.FractionCompareSpec(2, 3, 3, 5, ">")
            ),
            LessonItem(
                id = "frac_8",
                title = "۸. جمع کسرها",
                explanation = "برای جمع دو کسر، ابتدا مخرج‌ها را مشترک (هم‌مخرج) می‌کنیم؛ سپس فقط صورت‌ها را جمع می‌کنیم و مخرج مشترک را ثابت نگه می‌داریم.",
                formula = "1/4 + 2/3 = 3/12 + 8/12 = 11/12"
            ),
            LessonItem(
                id = "frac_9",
                title = "۹. تفریق کسرها",
                explanation = "مانند جمع، ابتدا کسرها را هم‌مخرج می‌کنیم، سپس صورت کسر دوم را از صورت کسر اول کم می‌کنیم. این قانون برای کسرهای منفی هم برقرار است.",
                formula = "5/6 - 1/4 = 10/12 - 3/12 = 7/12"
            ),
            LessonItem(
                id = "frac_10",
                title = "۱۰. ضرب کسرها",
                explanation = "در ضرب کسرها نیازی به هم‌مخرج‌کردن نیست. صورت‌ها را در هم و مخرج‌ها را در هم ضرب می‌کنیم و در پایان اگر ممکن بود ساده می‌کنیم.",
                formula = "2/3 × 3/5 = 6/15 = 2/5"
            ),
            LessonItem(
                id = "frac_11",
                title = "۱۱. تقسیم کسرها",
                explanation = "برای تقسیم کسر اول بر کسر دوم (غیرصفر)، کسر اول را ثابت می‌گذاریم و در معکوس کسر دوم (جایگزینی صورت و مخرج) ضرب می‌کنیم.",
                formula = "3/4 ÷ 2/5 = 3/4 × 5/2 = 15/8"
            ),
            LessonItem(
                id = "frac_12",
                title = "۱۲. تبدیل عدد مخلوط و کسر نامتعارفی",
                explanation = "عدد مخلوط از یک بخش صحیح و یک کسر کوچک‌تر از واحد ساخته می‌شود. برای تبدیل عدد مخلوط به کسر: (صحیح × مخرج + صورت) روی همان مخرج. برای تبدیل برعکس، صورت را بر مخرج تقسیم می‌کنیم.",
                formula = "2 + 1/3 = (2×3 + 1)/3 = 7/3"
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "frac_ex_1",
                title = "جمع دو کسر غیرهم‌مخرج",
                problem = "حاصل 1/3 + 1/6 را به‌دست آورید و ساده کنید.",
                steps = listOf(
                    "ک.م.م مخرج‌های 3 و 6 برابر 6 است.",
                    "کسر 1/3 را با ضرب صورت و مخرج در 2 به 2/6 تبدیل می‌کنیم.",
                    "صورت‌ها را جمع می‌کنیم: (2 + 1)/6 = 3/6.",
                    "صورت و مخرج را بر 3 تقسیم می‌کنیم: 1/2."
                ),
                finalAnswer = "1/2",
                visual = VisualSpec.FractionBarSpec(1, 2, "پاسخ نهایی: نصف یک واحد")
            ),
            WorkedExample(
                id = "frac_ex_2",
                title = "مقایسه دو کسر با مخرج‌های متفاوت",
                problem = "بین 3/4 و 5/6 کدام بزرگ‌تر است؟",
                steps = listOf(
                    "ک.م.م (4, 6) = 12.",
                    "3/4 = 9/12 و 5/6 = 10/12.",
                    "چون 9 < 10 است، پس 3/4 < 5/6."
                ),
                finalAnswer = "3/4 < 5/6",
                visual = VisualSpec.FractionCompareSpec(3, 4, 5, 6, "<")
            ),
            WorkedExample(
                id = "frac_ex_3",
                title = "تقسیم کسرها",
                problem = "حاصل 2/5 ÷ 4/15 را حساب کنید.",
                steps = listOf(
                    "کسر اول را در معکوس کسر دوم ضرب می‌کنیم: 2/5 × 15/4.",
                    "ضرب صورت و مخرج: (2 × 15) / (5 × 4) = 30/20.",
                    "ب.م.م (30, 20) = 10 است؛ پس ساده‌شده برابر 3/2 است."
                ),
                finalAnswer = "3/2"
            ),
            WorkedExample(
                id = "frac_ex_4",
                title = "تبدیل کسر به عدد مخلوط",
                problem = "کسر 11/4 را به عدد مخلوط تبدیل کنید.",
                steps = listOf(
                    "11 را بر 4 تقسیم می‌کنیم: خارج‌قسمت 2 و باقیمانده 3 می‌شود.",
                    "بخش صحیح برابر 2 و بخش کسری 3/4 است."
                ),
                finalAnswer = "2 + 3/4"
            )
        ),
        questions = listOf(
            PracticeQuestion(
                id = "frac_q_1",
                prompt = "شکل ساده‌شده کسر زیر کدام است؟",
                mathExpression = "12/18",
                options = listOf("2/3", "3/4", "4/9", "6/12"),
                correctOptionIndex = 0,
                explanation = "ب.م.م اعداد 12 و 18 برابر 6 است. با تقسیم صورت و مخرج بر 6، به کسر ساده 2/3 می‌رسیم."
            ),
            PracticeQuestion(
                id = "frac_q_2",
                prompt = "حاصل جمع زیر کدام است؟",
                mathExpression = "1/4 + 1/2",
                options = listOf("2/6", "3/4", "1/8", "2/4"),
                correctOptionIndex = 1,
                explanation = "ابتدا 1/2 را به صورت 2/4 هم‌مخرج می‌کنیم؛ سپس صورت‌ها را جمع می‌زنیم: 1/4 + 2/4 = 3/4. هیچ‌وقت مخرج‌ها را با هم جمع نمی‌کنیم."
            ),
            PracticeQuestion(
                id = "frac_q_3",
                prompt = "کدام گزینه با کسر 3/5 مساوی است؟",
                mathExpression = "3/5 = ?",
                options = listOf("6/15", "9/10", "9/15", "5/3"),
                correctOptionIndex = 2,
                explanation = "اگر صورت و مخرج 3/5 را در 3 ضرب کنیم، کسر مساوی 9/15 به‌دست می‌آید."
            ),
            PracticeQuestion(
                id = "frac_q_4",
                prompt = "حاصل تقسیم زیر کدام است؟",
                mathExpression = "3/4 ÷ 1/2",
                options = listOf("3/8", "3/2", "2/3", "1/2"),
                correctOptionIndex = 1,
                explanation = "برای تقسیم، 3/4 را در معکوس 1/2 (یعنی 2/1) ضرب می‌کنیم: 6/4 که پس از ساده‌کردن برابر 3/2 است."
            ),
            PracticeQuestion(
                id = "frac_q_5",
                prompt = "کسر بزرگ‌تر از واحد 9/4 به‌صورت عدد مخلوط کدام است؟",
                mathExpression = "9/4",
                options = listOf("2 + 1/4", "3 + 1/4", "1 + 5/4", "2 + 3/4"),
                correctOptionIndex = 0,
                explanation = "تقسیم 9 بر 4 برابر 2 با باقیمانده 1 است؛ بنابراین 9/4 مساوی 2 واحد کامل و 1/4 است."
            ),
            PracticeQuestion(
                id = "frac_q_6",
                prompt = "حاصل جمع با کسر منفی کدام است؟",
                mathExpression = "-1/3 + 5/6",
                options = listOf("4/9", "1/2", "-1/2", "7/6"),
                correctOptionIndex = 1,
                explanation = "هم‌مخرج با 6: -2/6 + 5/6 = 3/6. با ساده‌کردن بر 3، حاصل 1/2 می‌شود."
            )
        )
    )
}
