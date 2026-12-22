package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.LessonMiniCheck
import com.r.m.f.r.feature.learning.PracticeQuestion
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object FractionsContent {
    val module = EducationalModule(
        id = LearningModuleId.FRACTIONS,
        title = "کسرها",
        description = "آموزش تصویری مفهوم کسر، نمایش روی محور، کسر از مقدار، هم‌مخرج‌کردن، مقایسه، چهار عمل اصلی، عدد مخلوط و مسئله‌های کلامی.",
        topicCategory = "اعداد و عملیات",
        educationalLevel = EducationalLevel.ELEMENTARY_AND_LOWER_SECONDARY,
        curriculumNote = "این مبحث در دوره دبستان (آشنایی و چهار عمل کسر) و دوره متوسطه اول (اعداد گویا و کسرهای منفی) به‌صورت پلکانی پوشش داده می‌شود.",
        keywords = listOf("کسر", "صورت", "مخرج", "کسر مساوی", "ساده کردن کسر", "عدد مخلوط", "جمع کسر", "تفریق کسر", "ضرب کسر", "تقسیم کسر", "مقایسه کسر", "محور کسر", "کسر از مقدار"),
        learningObjectives = listOf(
            "درک نقش صورت و مخرج در نمایش بخش‌هایی از یک واحد",
            "نمایش کسر روی محور اعداد و تفسیر کسر به‌عنوان تقسیم",
            "محاسبه کسر از یک مقدار و حل مسئله‌های کلامی کسر",
            "تشخیص کسرهای مساوی، ساده‌کردن و انجام دقیق چهار عمل اصلی روی کسرها"
        ),
        rememberNotes = listOf(
            "مخرج کسر هیچ‌گاه نمی‌تواند صفر باشد.",
            "برای جمع و تفریق کسرها، ابتدا آن‌ها را هم‌مخرج می‌کنیم؛ مخرج‌ها هرگز با هم جمع نمی‌شوند!",
            "در ضرب کسرها صورت در صورت و مخرج در مخرج ضرب می‌شود.",
            "در تقسیم کسرها، کسر اول را در معکوس کسر دوم ضرب می‌کنیم.",
            "کسر از یک مقدار یعنی ضرب کسر در آن مقدار (اول تقسیم بر مخرج، بعد ضرب در صورت)."
        ),
        lessons = listOf(
            LessonItem(
                id = "frac_1",
                title = "۱. مفهوم کسر",
                gradeLabel = "پایه ۳",
                explanation = "وقتی یک واحد کامل (مثلاً یک کیک یا نوار کاغذی) را به قسمت‌های کاملاً مساوی تقسیم کنیم و چند قسمت آن را برداریم، برای نشان‌دادن آن از کسر استفاده می‌کنیم.",
                formula = "{frac:3|5}",
                visual = VisualSpec.FractionBarSpec(3, 5, "۳ قسمت از ۵ قسمت مساوی"),
                keyPoint = "همهٔ قسمت‌های یک واحد در کسر باید دقیقاً هم‌اندازه باشند.",
                commonMistake = "استفاده از کسر برای قسمت‌های نابرابر یک شکل (مثلاً برش‌های کوچک و بزرگ پیتزا).",
                realLifeUse = "تقسیم کیک، پیتزا یا نوار پارچه بین چند دوست به سهم‌های مساوی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_1_mc1",
                        prompt = "اگر یک نوار به ۵ بخش مساوی تقسیم شود و ۳ بخش آن رنگی باشد، کسر رنگی چیست؟",
                        options = listOf("3/5", "5/3", "3/2", "2/5"),
                        correctOptionIndex = 0,
                        explanation = "تعداد بخش‌های رنگی (۳) در صورت و کل بخش‌های مساوی (۵) در مخرج قرار می‌گیرد."
                    )
                )
            ),
            LessonItem(
                id = "frac_2",
                title = "۲. صورت و مخرج",
                gradeLabel = "پایه ۳",
                explanation = "در هر کسر، عدد پایین را مخرج می‌گویند که تعداد کل قسمت‌های مساوی واحد است؛ عدد بالا را صورت می‌گویند که تعداد قسمت‌های انتخاب‌شده را نشان می‌دهد. مخرج هیچ‌وقت صفر نمی‌شود.",
                formula = "{frac:صورت|مخرج}  (مخرج ≠ 0)",
                visual = VisualSpec.FractionBarSpec(4, 6, "صورت = ۴ ، مخرج = ۶"),
                keyPoint = "مخرج صفر بی‌معنی است چون نمی‌توان چیزی را به صفر قسمت مساوی تقسیم کرد.",
                commonMistake = "جابه‌جا نوشتن صورت و مخرج هنگام خواندن جملهٔ «۳ از ۵».",
                realLifeUse = "نمایش نمرهٔ امتحان یا تعداد صفحه‌های خوانده‌شده از یک کتاب.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_2_mc1",
                        prompt = "در کسر 4/7، عدد ۷ چه نام دارد؟",
                        mathExpression = "{frac:4|7}",
                        options = listOf("صورت", "مخرج", "عدد صحیح", "باقیمانده"),
                        correctOptionIndex = 1,
                        explanation = "عدد پایین خط کسری (۷) مخرج است."
                    )
                )
            ),
            LessonItem(
                id = "frac_3",
                title = "۳. نمایش کسر با شکل",
                gradeLabel = "پایه ۳ و ۴",
                explanation = "یک نوار مستطیلی را به تعداد مخرج، به خانه‌های هم‌اندازه تقسیم می‌کنیم و به تعداد صورت، رنگ می‌زنیم. با شکل می‌توانیم بزرگی کسر را فوراً ببینیم.",
                formula = "{frac:2|4} = {frac:1|2}",
                visual = VisualSpec.FractionBarSpec(2, 4, "دو چهارم مساوی یک نیم"),
                keyPoint = "نیم یک نوار را می‌توان با کسرهای متفاوت مثل دو چهارم یا سه ششم نشان داد.",
                commonMistake = "شمارش فقط خانه‌های رنگی به‌جای کل خانه‌های شکل برای مخرج.",
                realLifeUse = "خواندن نشانگر پر بودن مخزن آب یا شارژ باتری گوشی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_3_mc1",
                        prompt = "اگر نصف یک نوار چهارخانه رنگ شود، چه کسری از شکل سفید می‌ماند؟",
                        options = listOf("1/4", "2/4", "3/4", "4/4"),
                        correctOptionIndex = 1,
                        explanation = "دو خانه رنگی و دو خانه سفید باقی می‌ماند، یعنی 2/4."
                    )
                )
            ),
            LessonItem(
                id = "frac_4",
                title = "۴. کسرهای مساوی",
                gradeLabel = "پایه ۴",
                explanation = "اگر صورت و مخرج یک کسر را در یک عدد غیرصفر ضرب یا تقسیم کنیم، مقدار کسر عوض نمی‌شود و یک کسر مساوی به‌دست می‌آید.",
                formula = "{frac:1|2} = {frac:2|4} = {frac:3|6}",
                visual = VisualSpec.FractionCompareSpec(1, 2, 2, 4, "="),
                keyPoint = "جمع یا تفریق یک عدد با صورت و مخرج کسر مساوی نمی‌سازد!",
                commonMistake = "اضافه کردن ۲ به صورت و مخرج و فرض کردن اینکه کسر مساوی ساخته شده است.",
                realLifeUse = "برش ریزتر همان نصف پیتزا به دو یا چهار تکه بدون تغییر مقدار.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_4_mc1",
                        prompt = "کدام کسر با 2/3 مساوی است؟",
                        mathExpression = "{frac:2|3} = ?",
                        options = listOf("4/5", "6/9", "3/2", "4/9"),
                        correctOptionIndex = 1,
                        explanation = "با ضرب صورت و مخرج 2/3 در ۳، کسر 6/9 به دست می‌آید."
                    )
                )
            ),
            LessonItem(
                id = "frac_5",
                title = "۵. ساده‌کردن کسر",
                gradeLabel = "پایه ۴ و ۵",
                explanation = "برای ساده‌کردن کسر، صورت و مخرج را بر بزرگ‌ترین شمارنده مشترک (ب.م.م) تقسیم می‌کنیم تا دیگر شمارنده مشترک بزرگ‌تر از ۱ نداشته باشند.",
                formula = "{frac:12|18} = {frac:12 ÷ 6|18 ÷ 6} = {frac:2|3}",
                visual = VisualSpec.FractionCompareSpec(12, 18, 2, 3, "="),
                keyPoint = "وقتی ب.م.م صورت و مخرج برابر ۱ باشد، کسر در ساده‌ترین شکل است.",
                commonMistake = "تقسیم فقط صورت بر عدد مشترک و فراموش‌کردن مخرج.",
                realLifeUse = "ساده‌کردن نسبت مواد اولیه در دستور پخت غذا.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_5_mc1",
                        prompt = "ساده‌ترین شکل کسر 8/12 کدام است؟",
                        mathExpression = "{frac:8|12}",
                        options = listOf("2/3", "4/6", "3/4", "1/2"),
                        correctOptionIndex = 0,
                        explanation = "ب.م.م (۸، ۱۲) = ۴ است؛ پس 8/12 برابر 2/3 می‌شود."
                    )
                )
            ),
            LessonItem(
                id = "frac_6",
                title = "۶. کسرهای کوچک‌تر و بزرگ‌تر از واحد",
                gradeLabel = "پایه ۴",
                explanation = "اگر صورت کوچک‌تر از مخرج باشد، کسر از ۱ کوچک‌تر است. اگر صورت مساوی مخرج باشد، برابر ۱ است. اگر صورت بزرگ‌تر از مخرج باشد، کسر از ۱ بزرگ‌تر است.",
                formula = "{frac:3|5} < 1  |  {frac:4|4} = 1  |  {frac:7|4} > 1",
                visual = VisualSpec.FractionBarSpec(7, 4, "۷ چهارم = یک واحد کامل + ۳ چهارم"),
                keyPoint = "برای نشان‌دادن کسر بزرگ‌تر از واحد به بیش از یک نوار کامل نیاز داریم.",
                commonMistake = "تصور اینکه کسر بزرگ‌تر از ۱ وجود ندارد یا همیشه صورت باید کوچک‌تر از مخرج باشد.",
                realLifeUse = "اندازه‌گیری ۷ چهارم لیوان آرد برای پخت یک کیک بزرگ.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_6_mc1",
                        prompt = "کدام کسر از ۱ بزرگ‌تر است؟",
                        options = listOf("3/5", "4/4", "7/5", "1/9"),
                        correctOptionIndex = 2,
                        explanation = "در 7/5 صورت (۷) بزرگ‌تر از مخرج (۵) است، پس کسر از ۱ بزرگ‌تر است."
                    )
                )
            ),
            LessonItem(
                id = "frac_7",
                title = "۷. مقایسه کسرها",
                gradeLabel = "پایه ۴ و ۵",
                explanation = "در کسرهای هم‌مخرج، کسری بزرگ‌تر است که صورت بزرگ‌تری دارد. اگر مخرج‌ها متفاوت باشند، ابتدا با کمک ک.م.م آن‌ها را هم‌مخرج می‌کنیم و بعد صورت‌ها را مقایسه می‌کنیم.",
                formula = "{frac:2|3} = {frac:10|15} > {frac:9|15} = {frac:3|5}",
                visual = VisualSpec.FractionCompareSpec(2, 3, 3, 5, ">"),
                keyPoint = "در کسرهای هم‌صورت، کسری بزرگ‌تر است که مخرج کوچک‌تری دارد.",
                commonMistake = "مقایسهٔ مستقیم مخرج‌ها و فرض اینکه چون ۵ از ۳ بزرگ‌تر است، ۳ پنجم از ۲ سوم بزرگ‌تر است.",
                realLifeUse = "مقایسه اینکه کدام تخفیف یا سهم بیشتر است: دو سوم یا سه پنجم.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_7_mc1",
                        prompt = "کدام کسر بزرگ‌تر است؟",
                        mathExpression = "{frac:1|3}  ؟  {frac:1|5}",
                        options = listOf("1/3", "1/5", "مساوی‌اند", "قابل مقایسه نیست"),
                        correctOptionIndex = 0,
                        explanation = "وقتی صورت‌ها برابر باشند، مخرج کوچک‌تر یعنی برش‌های بزرگ‌تر؛ پس 1/3 > 1/5."
                    )
                )
            ),
            LessonItem(
                id = "frac_8",
                title = "۸. جمع کسرها",
                gradeLabel = "پایه ۴ و ۵",
                explanation = "برای جمع دو کسر، ابتدا مخرج‌ها را مشترک (هم‌مخرج) می‌کنیم؛ سپس فقط صورت‌ها را جمع می‌کنیم و مخرج مشترک را ثابت نگه می‌داریم.",
                formula = "{frac:1|4} + {frac:2|3} = {frac:3|12} + {frac:8|12} = {frac:11|12}",
                visual = VisualSpec.FractionBarSpec(11, 12, "۳ دوازدهم + ۸ دوازدهم = ۱۱ دوازدهم"),
                keyPoint = "مخرج مشترک یعنی واحدهای یکسان؛ فقط وقتی اندازهٔ برش‌ها یکی شد می‌توانیم آن‌ها را جمع بزنیم.",
                commonMistake = "جمع کردن صورت با صورت و مخرج با مخرج (مثلاً نوشتن 1/2 + 1/3 = 2/5).",
                realLifeUse = "جمع‌کردن زمان مطالعه در دو بازه: یک‌ربع ساعت و نیم ساعت.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_8_mc1",
                        prompt = "حاصل جمع زیر کدام است؟",
                        mathExpression = "{frac:1|2} + {frac:1|4}",
                        options = listOf("2/6", "3/4", "1/6", "2/4"),
                        correctOptionIndex = 1,
                        explanation = "کسر 1/2 را به 2/4 تبدیل می‌کنیم و سپس 2/4 + 1/4 = 3/4."
                    )
                )
            ),
            LessonItem(
                id = "frac_9",
                title = "۹. تفریق کسرها",
                gradeLabel = "پایه ۴ و ۵",
                explanation = "مانند جمع، ابتدا کسرها را هم‌مخرج می‌کنیم، سپس صورت کسر دوم را از صورت کسر اول کم می‌کنیم. این قانون برای کسرهای منفی هم برقرار است.",
                formula = "{frac:5|6} − {frac:1|4} = {frac:10|12} − {frac:3|12} = {frac:7|12}",
                visual = VisualSpec.FractionBarSpec(7, 12, "۱۰ دوازدهم منهای ۳ دوازدهم = ۷ دوازدهم"),
                keyPoint = "پس از تفریق بررسی کن که پاسخ را می‌توانی ساده کنی یا نه.",
                commonMistake = "کم کردن مخرج‌ها از هم هنگام تفریق.",
                realLifeUse = "محاسبهٔ مقدار آب باقی‌مانده در پارچ پس از مصرف بخشی از آن.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_9_mc1",
                        prompt = "حاصل تفریق زیر چیست؟",
                        mathExpression = "{frac:3|4} − {frac:1|4}",
                        options = listOf("1/2", "2/0", "4/4", "1/4"),
                        correctOptionIndex = 0,
                        explanation = "3/4 − 1/4 = 2/4 که با ساده‌کردن برابر 1/2 است."
                    )
                )
            ),
            LessonItem(
                id = "frac_10",
                title = "۱۰. ضرب کسرها",
                gradeLabel = "پایه ۵",
                explanation = "در ضرب کسرها نیازی به هم‌مخرج‌کردن نیست. صورت‌ها را در هم و مخرج‌ها را در هم ضرب می‌کنیم و در پایان اگر ممکن بود ساده می‌کنیم.",
                formula = "{frac:2|3} × {frac:3|5} = {frac:6|15} = {frac:2|5}",
                visual = VisualSpec.FractionBarSpec(2, 5, "دو سومِ سه پنجم = دو پنجم"),
                keyPoint = "قبل از ضرب می‌توانی صورت و مخرج را به‌صورت ضربدری ساده کنی تا عددها کوچک بمانند.",
                commonMistake = "تلاش برای هم‌مخرج کردن پیش از ضرب و دست‌نخورده گذاشتن مخرج.",
                realLifeUse = "محاسبهٔ نصف یک سوم لیوان شیر در دستور آشپزی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_10_mc1",
                        prompt = "حاصل ضرب زیر را پیدا کنید:",
                        mathExpression = "{frac:2|5} × {frac:5|6}",
                        options = listOf("1/3", "7/11", "10/11", "1/6"),
                        correctOptionIndex = 0,
                        explanation = "10/30 پس از ساده‌کردن برابر 1/3 می‌شود."
                    )
                )
            ),
            LessonItem(
                id = "frac_11",
                title = "۱۱. تقسیم کسرها",
                gradeLabel = "پایه ۵ و ۶",
                explanation = "برای تقسیم کسر اول بر کسر دوم (غیرصفر)، کسر اول را ثابت می‌گذاریم و در معکوس کسر دوم (جایگزینی صورت و مخرج) ضرب می‌کنیم.",
                formula = "{frac:3|4} ÷ {frac:2|5} = {frac:3|4} × {frac:5|2} = {frac:15|8}",
                visual = VisualSpec.FractionBarSpec(15, 8, "پاسخ: پانزده هشتم = یک واحد و هفت هشتم"),
                keyPoint = "تقسیم بر یک کسر یعنی «چند تا از آن کسر در کسر اول جای می‌گیرد؟»",
                commonMistake = "معکوس کردن کسر اول به‌جای کسر دوم یا معکوس کردن هر دو کسر.",
                realLifeUse = "فهمیدن اینکه از ۳ متر روبان چند تکهٔ نیم‌متری به دست می‌آید.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_11_mc1",
                        prompt = "حاصل تقسیم زیر کدام است؟",
                        mathExpression = "{frac:1|2} ÷ {frac:1|4}",
                        options = listOf("2", "1/8", "1/2", "4"),
                        correctOptionIndex = 0,
                        explanation = "1/2 × 4/1 = 4/2 = 2 (دو ربع در یک نیم جا می‌شود)."
                    )
                )
            ),
            LessonItem(
                id = "frac_12",
                title = "۱۲. تبدیل عدد مخلوط و کسر",
                gradeLabel = "پایه ۴ و ۵",
                explanation = "عدد مخلوط از یک بخش صحیح و یک کسر کوچک‌تر از واحد ساخته می‌شود. برای تبدیل عدد مخلوط به کسر: صحیح × مخرج + صورت روی همان مخرج. برای تبدیل برعکس، صورت را بر مخرج تقسیم می‌کنیم.",
                formula = "{mixed:2|1|3} = {frac:2 × 3 + 1|3} = {frac:7|3}",
                visual = VisualSpec.FractionBarSpec(7, 3, "۲ واحد کامل و یک سوم = ۷ سوم"),
                keyPoint = "در تبدیل کسر به عدد مخلوط، خارج‌قسمت بخش صحیح و باقیمانده صورت کسر جدید است.",
                commonMistake = "عوض کردن مخرج هنگام تبدیل عدد مخلوط به کسر.",
                realLifeUse = "بیان زمان مثل ۲ ساعت و نیم یا خرید ۱ کیلو و نیم میوه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_12_mc1",
                        prompt = "عدد مخلوط زیر معادل کدام کسر است؟",
                        mathExpression = "{mixed:1|3|4}",
                        options = listOf("7/4", "4/3", "3/4", "5/4"),
                        correctOptionIndex = 0,
                        explanation = "(1 × 4 + 3) / 4 = 7/4."
                    )
                )
            ),
            LessonItem(
                id = "frac_13",
                title = "۱۳. نمایش کسر روی محور اعداد",
                gradeLabel = "پایه ۳ تا ۵",
                explanation = "برای نشان‌دادن کسر روی محور اعداد، فاصلهٔ بین هر دو عدد صحیح متوالی را به تعداد مخرج تقسیم می‌کنیم و از صفر به تعداد صورت به سمت راست حرکت می‌کنیم.",
                formula = "{frac:5|4} = {mixed:1|1|4}",
                visual = VisualSpec.FractionNumberLineSpec(5, 4, 2, "پنج چهارم: یک خط کوچک بعد از ۱"),
                keyPoint = "هر چه نقطه روی محور به سمت راست‌تر باشد، مقدار کسر بزرگ‌تر است.",
                commonMistake = "شمارش خط‌های تقسیم‌بندی به‌جای فاصله‌های بین دو عدد صحیح.",
                realLifeUse = "خواندن خط‌کش اینچی یا نشانگر دقیق روی دماسنج و ترازو.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_13_mc1",
                        prompt = "کسر 5/3 بین کدام دو عدد صحیح متوالی روی محور قرار دارد؟",
                        mathExpression = "{frac:5|3}",
                        options = listOf("0 و 1", "1 و 2", "2 و 3", "3 و 4"),
                        correctOptionIndex = 1,
                        explanation = "5/3 برابر 1 و 2/3 است، پس بین ۱ و ۲ قرار دارد."
                    )
                )
            ),
            LessonItem(
                id = "frac_14",
                title = "۱۴. کسر به‌عنوان تقسیم",
                gradeLabel = "پایه ۴ تا ۶",
                explanation = "هر کسر دقیقاً نمایش دیگری برای عمل تقسیم صورت بر مخرج است. اگر ۳ نان را بین ۴ نفر مساوی تقسیم کنیم، سهم هر نفر سه چهارم نان است.",
                formula = "3 ÷ 4 = {frac:3|4}",
                visual = VisualSpec.FractionBarSpec(3, 4, "تقسیم مساوی ۳ واحد بین ۴ نفر = ۳ چهارم برای هر نفر"),
                keyPoint = "صورت نقش مقسوم و مخرج نقش مقسوم‌علیه را بازی می‌کند.",
                commonMistake = "برعکس نوشتن تقسیم (نوشتن 3 ÷ 4 به‌صورت 4/3).",
                realLifeUse = "تقسیم مساوی هزینه‌ی سفر یا تعداد شیرینی بین اعضای خانواده.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_14_mc1",
                        prompt = "اگر ۲ کیک را بین ۵ نفر مساوی تقسیم کنیم، سهم هر نفر چیست؟",
                        options = listOf("2/5", "5/2", "1/5", "2/7"),
                        correctOptionIndex = 0,
                        explanation = "2 ÷ 5 = 2/5 کیک برای هر نفر."
                    )
                )
            ),
            LessonItem(
                id = "frac_15",
                title = "۱۵. کسر از یک مقدار",
                gradeLabel = "پایه ۴ تا ۶",
                explanation = "برای محاسبهٔ کسر از یک مقدار، ابتدا کل مقدار را بر مخرج تقسیم می‌کنیم تا یک قسمت به دست آید، سپس نتیجه را در صورت ضرب می‌کنیم.",
                formula = "{frac:2|3} × 24 = (24 ÷ 3) × 2 = 16",
                visual = VisualSpec.FractionOfAmountSpec(2, 3, 24, "دو سوم از ۲۴"),
                keyPoint = "واژهٔ «از» یا «ِ» در مسئله‌های کسری معمولاً نشانهٔ ضرب است.",
                commonMistake = "تقسیم کردن عدد بر صورت و ضرب در مخرج.",
                realLifeUse = "پیدا کردن اینکه سه‌چهارم کلاس ۲۸ نفری یعنی چند دانش‌آموز.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_15_mc1",
                        prompt = "سه پنجمِ عدد ۲۰ چند می‌شود؟",
                        mathExpression = "{frac:3|5} × 20",
                        options = listOf("12", "15", "4", "8"),
                        correctOptionIndex = 0,
                        explanation = "20 ÷ 5 = 4 و 4 × 3 = 12."
                    )
                )
            ),
            LessonItem(
                id = "frac_16",
                title = "۱۶. حل مسئله‌های کلامی کسر",
                gradeLabel = "پایه ۵ و ۶",
                explanation = "در مسئله‌های کلامی کسر، ابتدا کل واحد را مشخص کن، سپس ببین چه کسری مصرف شده و چه کسری باقی مانده است؛ در پایان پاسخ را در قالب واحد مسئله و ساده‌ترین شکل بنویس.",
                formula = "باقی‌مانده = 1 − {frac:3|5} = {frac:2|5}",
                visual = VisualSpec.FractionOfAmountSpec(2, 5, 50, "اگر سه‌پنجم مسیر پیموده شده باشد، دوپنجم باقی مانده"),
                keyPoint = "اگر سؤال «چند تا باقی مانده؟» بپرسد، باید کسر مکمل تا ۱ را محاسبه کنی.",
                commonMistake = "متوقف شدن در گام اول و نوشتن مقدار مصرف‌شده به‌جای مقدار باقی‌مانده.",
                realLifeUse = "محاسبهٔ مسافت باقی‌مانده از سفر یا پول باقی‌مانده پس از خرید.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "frac_16_mc1",
                        prompt = "مینا یک‌سوم کتاب ۶۰ صفحه‌ای را خوانده است. چند صفحه باقی مانده؟",
                        options = listOf("20", "40", "30", "45"),
                        correctOptionIndex = 1,
                        explanation = "یک‌سوم = ۲۰ صفحه خوانده‌شده؛ پس 60 − 20 = 40 صفحه باقی مانده است."
                    )
                )
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "frac_ex_1",
                title = "جمع دو کسر غیرهم‌مخرج",
                problem = "حاصل {frac:1|3} + {frac:1|6} را به‌دست آورید و ساده کنید.",
                steps = listOf(
                    "ک.م.م مخرج‌های ۳ و ۶ برابر ۶ است.",
                    "کسر 1/3 را با ضرب صورت و مخرج در ۲ به 2/6 تبدیل می‌کنیم.",
                    "صورت‌ها را جمع می‌کنیم: (2 + 1) / 6 = 3/6.",
                    "صورت و مخرج را بر ۳ تقسیم می‌کنیم: 1/2."
                ),
                finalAnswer = "1/2",
                visual = VisualSpec.FractionBarSpec(1, 2, "پاسخ نهایی: نصف یک واحد")
            ),
            WorkedExample(
                id = "frac_ex_2",
                title = "مقایسه دو کسر با مخرج‌های متفاوت",
                problem = "بین {frac:3|4} و {frac:5|6} کدام بزرگ‌تر است؟",
                steps = listOf(
                    "ک.م.م (۴، ۶) = ۱۲.",
                    "3/4 = 9/12 و 5/6 = 10/12.",
                    "چون ۹ از ۱۰ کوچک‌تر است، پس 3/4 < 5/6."
                ),
                finalAnswer = "3/4 < 5/6",
                visual = VisualSpec.FractionCompareSpec(3, 4, 5, 6, "<")
            ),
            WorkedExample(
                id = "frac_ex_3",
                title = "تقسیم کسرها",
                problem = "حاصل {frac:2|5} ÷ {frac:4|15} را حساب کنید.",
                steps = listOf(
                    "کسر اول را در معکوس کسر دوم ضرب می‌کنیم: 2/5 × 15/4.",
                    "ضرب صورت و مخرج: 30/20.",
                    "ب.م.م (۳۰، ۲۰) = ۱۰ است؛ پس ساده‌شده برابر 3/2 است."
                ),
                finalAnswer = "3/2"
            ),
            WorkedExample(
                id = "frac_ex_4",
                title = "تبدیل کسر به عدد مخلوط",
                problem = "کسر {frac:11|4} را به عدد مخلوط تبدیل کنید.",
                steps = listOf(
                    "۱۱ را بر ۴ تقسیم می‌کنیم: خارج‌قسمت ۲ و باقیمانده ۳ می‌شود.",
                    "بخش صحیح برابر ۲ و بخش کسری 3/4 است."
                ),
                finalAnswer = "2 + 3/4"
            ),
            WorkedExample(
                id = "frac_ex_5",
                title = "کسر از یک مقدار",
                problem = "مقدار {frac:3|8} از ۴۰ هزار تومان چند هزار تومان است؟",
                steps = listOf(
                    "یک قسمت: 40 ÷ 8 = 5 هزار تومان.",
                    "سه قسمت: 5 × 3 = 15 هزار تومان."
                ),
                finalAnswer = "15",
                visual = VisualSpec.FractionOfAmountSpec(3, 8, 40, "سه هشتم از ۴۰")
            ),
            WorkedExample(
                id = "frac_ex_6",
                title = "نمایش کسر بزرگ‌تر از واحد روی محور",
                problem = "جایگاه کسر {frac:7|4} روی محور اعداد کجاست؟",
                steps = listOf(
                    "تبدیل به عدد مخلوط: 7 ÷ 4 = 1 با باقیمانده 3.",
                    "پس 7/4 بین ۱ و ۲، روی سومین علامت پس از ۱ قرار می‌گیرد."
                ),
                finalAnswer = "1 + 3/4",
                visual = VisualSpec.FractionNumberLineSpec(7, 4, 2, "هفت چهارم روی محور")
            ),
            WorkedExample(
                id = "frac_ex_7",
                title = "کسر به‌عنوان تقسیم مساوی",
                problem = "اگر ۵ پیتزا را بین ۳ گروه مساوی تقسیم کنیم، سهم هر گروه چقدر است؟",
                steps = listOf(
                    "تقسیم ۵ بر ۳ به‌صورت کسر 5/3 نوشته می‌شود.",
                    "به‌صورت عدد مخلوط: هر گروه ۱ پیتزای کامل و 2/3 پیتزای دیگر دریافت می‌کند."
                ),
                finalAnswer = "1 + 2/3"
            ),
            WorkedExample(
                id = "frac_ex_8",
                title = "مسئلهٔ کلامی دو مرحله‌ای",
                problem = "کلاس ۲۴ نفری است. {frac:1|4} دانش‌آموزان با سرویس و {frac:1|3} با خودروی شخصی می‌آیند. چند نفر پیاده می‌آیند؟",
                steps = listOf(
                    "سرویس: 24 ÷ 4 = 6 نفر.",
                    "خودروی شخصی: 24 ÷ 3 = 8 نفر.",
                    "باقی‌مانده (پیاده): 24 − (6 + 8) = 10 نفر."
                ),
                finalAnswer = "10"
            )
        ),
        questions = listOf(
            PracticeQuestion(
                id = "frac_q_1",
                prompt = "شکل ساده‌شده کسر زیر کدام است؟",
                mathExpression = "{frac:12|18}",
                options = listOf("2/3", "3/4", "4/9", "6/12"),
                correctOptionIndex = 0,
                explanation = "ب.م.م اعداد ۱۲ و ۱۸ برابر ۶ است. با تقسیم صورت و مخرج بر ۶، به کسر ساده 2/3 می‌رسیم."
            ),
            PracticeQuestion(
                id = "frac_q_2",
                prompt = "حاصل جمع زیر کدام است؟",
                mathExpression = "{frac:1|4} + {frac:1|2}",
                options = listOf("2/6", "3/4", "1/8", "2/4"),
                correctOptionIndex = 1,
                explanation = "ابتدا 1/2 را به صورت 2/4 هم‌مخرج می‌کنیم؛ سپس صورت‌ها را جمع می‌زنیم: 1/4 + 2/4 = 3/4."
            ),
            PracticeQuestion(
                id = "frac_q_3",
                prompt = "کدام گزینه با کسر زیر مساوی است؟",
                mathExpression = "{frac:3|5} = ?",
                options = listOf("6/15", "9/10", "9/15", "5/3"),
                correctOptionIndex = 2,
                explanation = "اگر صورت و مخرج 3/5 را در ۳ ضرب کنیم، کسر مساوی 9/15 به‌دست می‌آید."
            ),
            PracticeQuestion(
                id = "frac_q_4",
                prompt = "حاصل تقسیم زیر کدام است؟",
                mathExpression = "{frac:3|4} ÷ {frac:1|2}",
                options = listOf("3/8", "3/2", "2/3", "1/2"),
                correctOptionIndex = 1,
                explanation = "3/4 × 2/1 = 6/4 که پس از ساده‌کردن برابر 3/2 است."
            ),
            PracticeQuestion(
                id = "frac_q_5",
                prompt = "کسر بزرگ‌تر از واحد زیر به‌صورت عدد مخلوط کدام است؟",
                mathExpression = "{frac:9|4}",
                options = listOf("2 + 1/4", "3 + 1/4", "1 + 5/4", "2 + 3/4"),
                correctOptionIndex = 0,
                explanation = "تقسیم ۹ بر ۴ برابر ۲ با باقیمانده ۱ است؛ پس 9/4 مساوی ۲ واحد و 1/4 است."
            ),
            PracticeQuestion(
                id = "frac_q_6",
                prompt = "سه پنجم عدد ۳۵ چند است؟",
                mathExpression = "{frac:3|5} × 35",
                options = listOf("15", "21", "18", "25"),
                correctOptionIndex = 1,
                explanation = "35 ÷ 5 = 7 و 7 × 3 = 21."
            )
        )
    )
}
