package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.LessonMiniCheck
import com.r.m.f.r.feature.learning.PracticeQuestion
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object PrimaryP1CountingContent {

    val module = EducationalModule(
        id = LearningModuleId.PRIMARY_COUNTING_100,
        title = "شمارش و اعداد تا ۱۰۰",
        description = "شمارش اشیا، دسته‌های ده‌تایی، ارزش مکانی، مقایسه اعداد، زوج و فرد و پرش‌های چندتایی روی محور.",
        topicCategory = "اعداد و عملیات",
        educationalLevel = EducationalLevel.PRIMARY,
        curriculumNote = "مناسب پایه‌های اول و دوم دبستان",
        keywords = listOf(
            "شمارش", "اعداد تا ۱۰۰", "یکان", "دهگان", "ارزش مکانی",
            "دبستان", "مقایسه اعداد", "زوج و فرد", "شمارش چندتایی", "محور اعداد"
        ),
        learningObjectives = listOf(
            "شمارش دقیق اشیا تا ۱۰۰ با دسته‌بندی ده‌تایی",
            "تشخیص رقم یکان و دهگان و ساخت عدد با مکعب‌های ده‌تایی",
            "مقایسه و مرتب‌سازی اعداد دورقمی با علامت‌های >، < و =",
            "تشخیص اعداد زوج و فرد و شمارش پرشی ۲، ۵ و ۱۰تایی"
        ),
        rememberNotes = listOf(
            "هر ۱۰ تا یکی برابر با ۱ بستهٔ ده‌تایی است.",
            "در عدد دورقمی، رقم سمت چپ دهگان و رقم سمت راست یکان است.",
            "عددی که یکان آن ۰، ۲، ۴، ۶ یا ۸ باشد زوج است.",
            "برای مقایسهٔ دو عدد دورقمی، اول دهگان‌ها را مقایسه می‌کنیم."
        ),
        lessons = listOf(
            LessonItem(
                id = "p1_l1",
                title = "شمارش یکی‌یکی از ۱ تا ۲۰",
                explanation = "برای شمارش درست، هر شکل را یک بار لمس می‌کنیم و به ترتیب می‌شماریم. آخرین عددی که می‌گوییم تعداد کل است.",
                formula = "1 , 2 , 3 , ... , 10 , 11 , ... , 20",
                visual = VisualSpec.ObjectGroupCountSpec(count = 14, groupSize = 10, itemKind = "star", label = "۱ دستهٔ ده‌تایی و ۴ ستاره"),
                keyPoint = "هیچ شکلی را دوبار نشمار و هیچ شکلی را جا ننداز.",
                gradeLabel = "پایه اول",
                commonMistake = "شمردن یک شکل دوبار باعث می‌شود عدد آخر بیشتر از تعداد واقعی شود.",
                realLifeUse = "شمردن مدادهای داخل جامدادی یا تعداد سیب‌های داخل سبد.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p1_l1_m1",
                        prompt = "اگر یک دستهٔ ۱۰تایی و ۵ ستارهٔ آزاد داشته باشیم، چند ستاره داریم؟",
                        options = listOf("۱۵", "۱۴", "۱۶", "۵۱"),
                        correctOptionIndex = 0,
                        explanation = "۱۰ به اضافهٔ ۵ برابر ۱۵ است."
                    )
                )
            ),
            LessonItem(
                id = "p1_l2",
                title = "دسته‌های ده‌تایی و عدد ۱۰ تا ۱۰۰",
                explanation = "وقتی اشیا زیاد شوند، هر ۱۰ تا را در یک بسته می‌گذاریم. به این ترتیب شمارش سریع و آسان می‌شود.",
                formula = "10 + 10 + 10 = 30",
                visual = VisualSpec.ObjectGroupCountSpec(count = 40, groupSize = 10, itemKind = "circle", label = "۴ بستهٔ ده‌تایی برابر ۴۰"),
                keyPoint = "ده بستهٔ ده‌تایی برابر ۱۰۰ است.",
                gradeLabel = "پایه اول",
                commonMistake = "عدد ۴ بستهٔ ده‌تایی را ۴ ننویس؛ باید ۴۰ بنویسی.",
                realLifeUse = "بسته‌بندی تخم‌مرغ‌ها و شمارش بسته‌های دستمال یا دفتر.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p1_l2_m1",
                        prompt = "۶ بستهٔ ده‌تایی چند دانه است؟",
                        options = listOf("۶۰", "۶", "۱۶", "۶۶"),
                        correctOptionIndex = 0,
                        explanation = "شش تا ده‌تایی برابر ۶۰ می‌شود."
                    )
                )
            ),
            LessonItem(
                id = "p1_l3",
                title = "آشنایی با یکان و دهگان",
                explanation = "هر عدد دورقمی از دو جایگاه ساخته شده است: دهگان (سمت چپ) و یکان (سمت راست).",
                formula = "47 = 40 + 7",
                visual = VisualSpec.TenBlocksSpec(tens = 4, ones = 7, label = "۴ میلهٔ ده‌تایی و ۷ مکعب یکی"),
                keyPoint = "رقم ۴ در عدد ۴۷ یعنی ۴۰، نه ۴.",
                gradeLabel = "پایه اول",
                commonMistake = "جابه‌جا نوشتن یکان و دهگان عدد را عوض می‌کند (۳۵ با ۵۳ فرق دارد).",
                realLifeUse = "نوشتن شمارهٔ پلاک خانه یا قیمت کالاها.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p1_l3_m1",
                        prompt = "در عدد ۶۳، رقم دهگان کدام است؟",
                        options = listOf("۶", "۳", "۹", "۳۰"),
                        correctOptionIndex = 0,
                        explanation = "رقم سمت چپ دهگان است که در اینجا ۶ (یعنی ۶۰) است."
                    )
                )
            ),
            LessonItem(
                id = "p1_l4",
                title = "صفر و نقش آن در عددهای دورقمی",
                explanation = "صفر نشان می‌دهد در یک جایگاه چیزی نداریم. در عدد ۳۰، سه ده‌تایی و صفر یکی داریم.",
                formula = "30 = 30 + 0",
                visual = VisualSpec.TenBlocksSpec(tens = 3, ones = 0, label = "۳ ده‌تایی و ۰ یکی"),
                keyPoint = "اگر صفر سمت راست را ننویسیم، ۳۰ تبدیل به ۳ می‌شود.",
                gradeLabel = "پایه اول",
                commonMistake = "فراموش‌کردن صفر در یکان عددهای ده‌تایی مثل ۲۰ یا ۵۰.",
                realLifeUse = "نمایش ساعت دقیق یا امتیاز صفر در شروع بازی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p1_l4_m1",
                        prompt = "۵ ده‌تایی و ۰ یکی چه عددی است؟",
                        options = listOf("۵۰", "۵", "۱۵", "۵۵"),
                        correctOptionIndex = 0,
                        explanation = "۵ در دهگان و ۰ در یکان عدد ۵۰ را می‌سازد."
                    )
                )
            ),
            LessonItem(
                id = "p1_l5",
                title = "شمارش پرشی ۲تایی",
                explanation = "در شمارش ۲تایی هر بار ۲ تا جلو می‌رویم. این کار شمارش جفت‌ها را خیلی سریع می‌کند.",
                formula = "2 , 4 , 6 , 8 , 10 , 12",
                visual = VisualSpec.FrogHopLineSpec(start = 0, step = 2, hops = 5, maxVal = 12, label = "پرش قورباغه ۲ تا ۲ تا"),
                keyPoint = "هر پرش به اندازهٔ ۲ واحد جلو می‌رود.",
                gradeLabel = "پایه اول",
                commonMistake = "پرش ۳تایی به‌جای ۲تایی هنگام عجله کردن.",
                realLifeUse = "شمردن تعداد جوراب‌ها یا کفش‌های جفت‌شده.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p1_l5_m1",
                        prompt = "عدد بعدی در الگوی ۲، ۴، ۶، ۸ کدام است؟",
                        options = listOf("۱۰", "۹", "۱۱", "۱۲"),
                        correctOptionIndex = 0,
                        explanation = "۸ + ۲ = ۱۰ است."
                    )
                )
            ),
            LessonItem(
                id = "p1_l6",
                title = "شمارش پرشی ۵تایی و ۱۰تایی",
                explanation = "در شمارش ۵تایی یکان اعداد همیشه ۰ یا ۵ است. در شمارش ۱۰تایی یکان همیشه ثابت می‌ماند.",
                formula = "5 , 10 , 15 , 20 , 25 , 30",
                visual = VisualSpec.FrogHopLineSpec(start = 0, step = 5, hops = 5, maxVal = 30, label = "پرش‌های ۵تایی روی محور"),
                keyPoint = "از ۱۳ شروع کنی و ۱۰ تا ۱۰ تا بروی: ۱۳، ۲۳، ۳۳، ۴۳.",
                gradeLabel = "پایه دوم",
                commonMistake = "در شمارش ۱۰تایی از ۱۷ اشتباهاً ۲۰ گفتن به‌جای ۲۷.",
                realLifeUse = "خواندن دقیقه‌ها روی ساعت عقربه‌ای (هر عدد ۵ دقیقه است).",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p1_l6_m1",
                        prompt = "اگر از ۲۴ ده تا جلو برویم، به کدام عدد می‌رسیم؟",
                        options = listOf("۳۴", "۳۵", "۲۵", "۴۴"),
                        correctOptionIndex = 0,
                        explanation = "فقط دهگان یکی زیاد می‌شود: ۲۴ + ۱۰ = ۳۴."
                    )
                )
            ),
            LessonItem(
                id = "p1_l7",
                title = "اعداد زوج و فرد",
                explanation = "اگر بتوانیم اشیا را دو تا دو تا جفت کنیم و چیزی نماند، عدد زوج است. اگر یک دانه تنها بماند، فرد است.",
                formula = "0 , 2 , 4 , 6 , 8  |  1 , 3 , 5 , 7 , 9",
                visual = VisualSpec.ObjectGroupCountSpec(count = 7, groupSize = 2, itemKind = "circle", label = "۷ را جفت کنیم ۱ دانه می‌ماند: فرد"),
                keyPoint = "برای تشخیص زوج یا فرد بودن، فقط به رقم یکان نگاه کن.",
                gradeLabel = "پایه دوم",
                commonMistake = "نگاه کردن به دهگان به‌جای یکان در عددهایی مثل ۲۳.",
                realLifeUse = "تقسیم‌کردن بازیکنان به دو تیم هم‌تعداد.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p1_l7_m1",
                        prompt = "کدام عدد زوج است؟",
                        options = listOf("۲۸", "۱۵", "۳۱", "۴۷"),
                        correctOptionIndex = 0,
                        explanation = "یکان ۲۸ برابر ۸ است، پس ۲۸ زوج است."
                    )
                )
            ),
            LessonItem(
                id = "p1_l8",
                title = "مقایسه اعداد با علامت‌های < و >",
                explanation = "دهان علامت همیشه به سمت عدد بزرگ‌تر باز می‌شود. اول دهگان را مقایسه کن و اگر برابر بود به یکان برو.",
                formula = "54 > 39  |  26 < 29",
                visual = VisualSpec.TenBlocksSpec(tens = 5, ones = 4, label = "۵۴ بیشتر از ۳۹ است چون ۵ دهگان > ۳ دهگان"),
                keyPoint = "دهگان بزرگ‌تر همیشه عدد بزرگ‌تر می‌سازد.",
                gradeLabel = "پایه دوم",
                commonMistake = "مقایسهٔ یکان قبل از دهگان (فکر کردن ۲۹ از ۳۱ بزرگ‌تر است).",
                realLifeUse = "مقایسهٔ امتیاز دو تیم یا مقایسهٔ قیمت دو اسباب‌بازی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p1_l8_m1",
                        prompt = "کدام عبارت درست است؟",
                        options = listOf("۴۲ > ۳۹", "۲۸ > ۸۲", "۵۱ < ۴۹", "۶۰ = ۶"),
                        correctOptionIndex = 0,
                        explanation = "دهگان ۴۲ بیشتر از دهگان ۳۹ است."
                    )
                )
            ),
            LessonItem(
                id = "p1_l9",
                title = "عدد قبل، عدد بعد و عدد وسط",
                explanation = "عدد قبل یکی کمتر و عدد بعد یکی بیشتر است. روی محور اعداد، عدد قبل در چپ و عدد بعد در راست قرار دارد.",
                formula = "49 < 50 < 51",
                visual = VisualSpec.FrogHopLineSpec(start = 18, step = 1, hops = 2, maxVal = 22, label = "۱۸ قبل از ۱۹ و ۲۰ بعد از ۱۹"),
                keyPoint = "بعد از ۳۹ دهگان بالا می‌رود و به ۴۰ می‌رسیم.",
                gradeLabel = "پایه اول",
                commonMistake = "بعد از ۲۹ نوشتن ۲۱۰ به‌جای ۳۰.",
                realLifeUse = "پیدا کردن شمارهٔ صفحهٔ قبل و بعد در کتاب داستان.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p1_l9_m1",
                        prompt = "عدد بلافاصله بعد از ۶۹ کدام است؟",
                        options = listOf("۷۰", "۶۸", "۶۰", "۷۱"),
                        correctOptionIndex = 0,
                        explanation = "۶۹ + ۱ = ۷۰."
                    )
                )
            ),
            LessonItem(
                id = "p1_l10",
                title = "مرتب‌کردن اعداد از کوچک به بزرگ",
                explanation = "برای مرتب‌کردن چند عدد، اول کوچک‌ترین دهگان را پیدا کن. اگر دو عدد دهگان یکسان دارند، یکان آن‌ها را بسنج.",
                formula = "19 < 25 < 28 < 43",
                visual = VisualSpec.ObjectGroupCountSpec(count = 25, groupSize = 10, itemKind = "square", label = "مرتب‌سازی بر اساس تعداد ده‌تایی‌ها"),
                keyPoint = "هر عددی که مرتب کردی را علامت بزن تا دوباره ننویسی.",
                gradeLabel = "پایه دوم",
                commonMistake = "نوشتن ترتیب برعکس (بزرگ به کوچک) وقتی سؤال کوچک به بزرگ خواسته است.",
                realLifeUse = "چیدن کتاب‌ها یا قد دانش‌آموزان در صف.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p1_l10_m1",
                        prompt = "کدام گزینه از کوچک به بزرگ مرتب شده است؟",
                        options = listOf("۱۸، ۲۴، ۴۲", "۴۲، ۲۴، ۱۸", "۲۴، ۱۸، ۴۲", "۱۸، ۴۲، ۲۴"),
                        correctOptionIndex = 0,
                        explanation = "۱۸ < ۲۴ < ۴۲."
                    )
                )
            ),
            LessonItem(
                id = "p1_l11",
                title = "شکل گستردهٔ اعداد دورقمی",
                explanation = "شکل گسترده یعنی عدد را به شکل جمع دهگان و یکان بنویسیم تا ارزش هر رقم را واضح ببینیم.",
                formula = "78 = 70 + 8",
                visual = VisualSpec.TenBlocksSpec(tens = 7, ones = 8, label = "۷۰ + ۸ = ۷۸"),
                keyPoint = "جمع ۷۰ و ۸ دوباره همان عدد ۷۸ را می‌دهد.",
                gradeLabel = "پایه دوم",
                commonMistake = "نوشتن ۷ + ۸ به‌جای ۷۰ + ۸.",
                realLifeUse = "پرداخت پول با اسکناس‌های ده‌تایی و یکی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p1_l11_m1",
                        prompt = "شکل گستردهٔ عدد ۸۴ کدام است؟",
                        options = listOf("۸۰ + ۴", "۸ + ۴", "۴۰ + ۸", "۸۰ + ۴۰"),
                        correctOptionIndex = 0,
                        explanation = "۸ دهگان برابر ۸۰ و ۴ یکان برابر ۴ است."
                    )
                )
            ),
            LessonItem(
                id = "p1_l12",
                title = "شناخت عدد ۱۰۰ و الگوی جدول صدتایی",
                explanation = "جدول صدتایی ۱۰ ردیف ده‌تایی دارد. حرکت به راست یکی اضافه می‌کند و حرکت به پایین ۱۰ تا اضافه می‌کند.",
                formula = "99 + 1 = 100",
                visual = VisualSpec.TenBlocksSpec(hundreds = 1, tens = 0, ones = 0, label = "۱۰ دستهٔ ده‌تایی = ۱ بستهٔ صدتایی"),
                keyPoint = "زیر عدد ۳۴ در جدول صدتایی، عدد ۴۴ قرار دارد.",
                gradeLabel = "پایه دوم",
                commonMistake = "اشتباه گرفتن عدد کنار هم (۱ تفاوت) با عدد زیر هم (۱۰ تفاوت).",
                realLifeUse = "نگاه کردن به تقویم ماهانه و پیدا کردن هفتهٔ بعد.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p1_l12_m1",
                        prompt = "در جدول صدتایی، درست زیر عدد ۵۶ چه عددی است؟",
                        options = listOf("۶۶", "۵۷", "۵۵", "۴۶"),
                        correctOptionIndex = 0,
                        explanation = "هر ردیف پایین‌تر ۱۰ واحد بزرگ‌تر است: ۵۶ + ۱۰ = ۶۶."
                    )
                )
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "p1_e1",
                title = "شمارش با بسته ده‌تایی",
                problem = "مینا ۳ بستهٔ ۱۰تایی مهره و ۶ مهرهٔ آزاد دارد. او چند مهره دارد؟",
                steps = listOf("۳ بستهٔ ده‌تایی = ۳۰.", "۶ مهرهٔ آزاد اضافه می‌کنیم: ۳۰ + ۶ = ۳۶."),
                finalAnswer = "36",
                visual = VisualSpec.ObjectGroupCountSpec(count = 36, groupSize = 10, itemKind = "circle", label = "۳۶ مهره")
            ),
            WorkedExample(
                id = "p1_e2",
                title = "مقایسه دو عدد",
                problem = "بین ۴۷ و ۳۹ کدام عدد بزرگ‌تر است؟",
                steps = listOf("دهگان ۴۷ برابر ۴ و دهگان ۳۹ برابر ۳ است.", "چون ۴ > ۳ پس ۴۷ بزرگ‌تر است."),
                finalAnswer = "47 > 39"
            ),
            WorkedExample(
                id = "p1_e3",
                title = "شکل گسترده",
                problem = "عدد ۹۵ را به شکل گسترده بنویس.",
                steps = listOf("رقم ۹ در دهگان یعنی ۹۰.", "رقم ۵ در یکان یعنی ۵.", "جمع می‌کنیم: ۹۰ + ۵."),
                finalAnswer = "90 + 5"
            ),
            WorkedExample(
                id = "p1_e4",
                title = "الگوی پرشی ۵تایی",
                problem = "دو عدد بعدی در الگوی ۱۵، ۲۰، ۲۵ را پیدا کن.",
                steps = listOf("هر بار ۵ تا اضافه می‌شود.", "۲۵ + ۵ = ۳۰.", "۳۰ + ۵ = ۳۵."),
                finalAnswer = "30 , 35"
            ),
            WorkedExample(
                id = "p1_e5",
                title = "تشخیص زوج و فرد",
                problem = "آیا عدد ۶۴ زوج است یا فرد؟",
                steps = listOf("به رقم یکان نگاه می‌کنیم: ۴.", "۴ یک عدد زوج است، پس کل عدد زوج است."),
                finalAnswer = "زوج"
            ),
            WorkedExample(
                id = "p1_e6",
                title = "ساخت عدد با شرط",
                problem = "بزرگ‌ترین عدد دورقمی با رقم‌های ۳ و ۸ چیست؟",
                steps = listOf("برای بزرگ‌تر شدن عدد، رقم بزرگ‌تر را در دهگان می‌گذاریم.", "دهگان = ۸ و یکان = ۳."),
                finalAnswer = "83"
            ),
            WorkedExample(
                id = "p1_e7",
                title = "عدد قبل و بعد",
                problem = "عدد قبل و بعد از ۴۰ کدام‌اند؟",
                steps = listOf("۴۰ − ۱ = ۳۹ (عدد قبل).", "۴۰ + ۱ = ۴۱ (عدد بعد)."),
                finalAnswer = "39 , 41"
            ),
            WorkedExample(
                id = "p1_e8",
                title = "جدول صدتایی",
                problem = "از عدد ۲۷ دو خانه به راست و یک خانه به پایین برو.",
                steps = listOf("دو خانه به راست: ۲۷ + ۲ = ۲۹.", "یک خانه به پایین: ۲۹ + ۱۰ = ۳۹."),
                finalAnswer = "39"
            )
        ),
        questions = listOf(
            PracticeQuestion(
                id = "p1_q1",
                prompt = "۵ دستهٔ ده‌تایی و ۳ یکی چه عددی را می‌سازد؟",
                options = listOf("۵۳", "۳۵", "۵۰۳", "۸"),
                correctOptionIndex = 0,
                explanation = "۵۰ + ۳ = ۵۳ است."
            ),
            PracticeQuestion(
                id = "p1_q2",
                prompt = "کدام عدد فرد است؟",
                options = listOf("۴۱", "۲۲", "۳۶", "۹۰"),
                correctOptionIndex = 0,
                explanation = "یکان ۴۱ عدد ۱ است، پس فرد است."
            ),
            PracticeQuestion(
                id = "p1_q3",
                prompt = "عدد بلافاصله قبل از ۵۰ کدام است؟",
                options = listOf("۴۹", "۵۱", "۴۰", "۴۸"),
                correctOptionIndex = 0,
                explanation = "۵۰ − ۱ = ۴۹."
            ),
            PracticeQuestion(
                id = "p1_q4",
                prompt = "عدد بعدی در الگوی ۱۰، ۲۰، ۳۰، ۴۰ چیست؟",
                options = listOf("۵۰", "۴۱", "۴۵", "۶۰"),
                correctOptionIndex = 0,
                explanation = "هر بار ۱۰ واحد اضافه می‌شود."
            )
        )
    )
}
