package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.LessonMiniCheck
import com.r.m.f.r.feature.learning.PracticeQuestion
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object PrimaryP3MultDivContent {

    val module = EducationalModule(
        id = LearningModuleId.PRIMARY_MULT_DIV,
        title = "ضرب، تقسیم و جدول ضرب",
        description = "آرایهٔ نقطه‌ای، جدول ضرب با کشف الگوها، ضرب ستونی، تقسیم مساوی، باقیمانده، تقسیم چکشی، خانوادهٔ حقایق و ترتیب عملیات.",
        topicCategory = "اعداد و عملیات",
        educationalLevel = EducationalLevel.PRIMARY,
        curriculumNote = "مناسب پایه‌های دوم تا پنجم دبستان",
        keywords = listOf(
            "ضرب", "تقسیم", "جدول ضرب", "آرایه", "باقیمانده",
            "تقسیم چکشی", "ضرب ستونی", "خانواده حقایق", "ترتیب عملیات", "دبستان"
        ),
        learningObjectives = listOf(
            "درک مفهوم ضرب به‌عنوان جمع تکراری و آرایهٔ نقطه‌ای",
            "تسلط بر جدول ضرب و کشف الگوهای جالب آن",
            "انجام ضرب ستونی و تقسیم مساوی (با و بدون باقیمانده)",
            "استفاده از خانوادهٔ حقایق ضرب و تقسیم و رعایت ترتیب عملیات"
        ),
        rememberNotes = listOf(
            "ضرب در ۰ همیشه ۰ و ضرب در ۱ خود عدد است.",
            "باقیماندهٔ تقسیم همیشه باید کوچک‌تر از مقسوم‌علیه باشد.",
            "رابطهٔ کنترل تقسیم: (مقسوم‌علیه × خارج‌قسمت) + باقیمانده = مقسوم.",
            "در ترتیب عملیات: اول پرانتز، بعد ضرب و تقسیم، آخر جمع و تفریق."
        ),
        lessons = listOf(
            LessonItem(
                id = "p3_l1",
                title = "مفهوم ضرب و جمع تکراری",
                explanation = "وقتی چند گروه هم‌اندازه داشته باشیم، به‌جای جمع‌زدن پشت‌سرهم، از ضرب استفاده می‌کنیم.",
                formula = "4 + 4 + 4 = 3 × 4 = 12",
                visual = VisualSpec.DotArraySpec(rows = 3, cols = 4, highlightGroups = true, label = "۳ دستهٔ ۴تایی = ۱۲"),
                keyPoint = "عدد اول تعداد دسته‌ها و عدد دوم اندازهٔ هر دسته است.",
                gradeLabel = "پایه دوم و سوم",
                commonMistake = "جمع‌زدن دو عدد (۳ + ۴ = ۷) به‌جای ضرب‌کردن آن‌ها.",
                realLifeUse = "شمردن تعداد کیک‌ها در ۳ سینی که در هر کدام ۴ کیک است.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p3_l1_m1",
                        prompt = "جمع ۵ + ۵ + ۵ + ۵ به‌صورت ضرب چیست؟",
                        options = listOf("۴ × ۵", "۳ × ۵", "۵ × ۵", "۴ + ۵"),
                        correctOptionIndex = 0,
                        explanation = "عدد ۵ چهار بار تکرار شده است."
                    )
                )
            ),
            LessonItem(
                id = "p3_l2",
                title = "آرایهٔ نقطه‌ای و خاصیت جابه‌جایی ضرب",
                explanation = "اگر یک آرایهٔ ۳ در ۵ را بچرخانیم، تبدیل به ۵ در ۳ می‌شود اما تعداد کل نقطه‌ها تغییر نمی‌کند.",
                formula = "3 × 5 = 5 × 3 = 15",
                visual = VisualSpec.DotArraySpec(rows = 3, cols = 5, highlightGroups = false, label = "۳ × ۵ همان ۵ × ۳ است"),
                keyPoint = "با یادگرفتن ۳ × ۷، حاصل ۷ × ۳ را هم می‌دانی!",
                gradeLabel = "پایه سوم",
                commonMistake = "فکر کردن اینکه ۴ × ۷ و ۷ × ۴ دو جواب متفاوت دارند.",
                realLifeUse = "شمردن تعداد کاشی‌های یک دیوار یا صندلی‌های سالن.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p3_l2_m1",
                        prompt = "اگر ۶ × ۴ = ۲۴ باشد، ۴ × ۶ چند است؟",
                        options = listOf("۲۴", "۲۰", "۱۰", "۲۸"),
                        correctOptionIndex = 0,
                        explanation = "جابه‌جایی دو عدد حاصل ضرب را عوض نمی‌کند."
                    )
                )
            ),
            LessonItem(
                id = "p3_l3",
                title = "الگوهای جدول ضرب (۲، ۵، ۱۰ و ۰ و ۱)",
                explanation = "حاصل ضرب در ۲ همیشه زوج است، ضرب در ۵ به ۰ یا ۵ ختم می‌شود، و ضرب در ۱۰ یک صفر سمت راست می‌گذارد.",
                formula = "a × 1 = a  |  a × 0 = 0  |  a × 10 = 10a",
                visual = VisualSpec.FrogHopLineSpec(start = 0, step = 5, hops = 4, maxVal = 25, label = "مضرب‌های ۵: ۵، ۱۰، ۱۵، ۲۰"),
                keyPoint = "هر عددی ضربدر صفر شود برابر صفر است.",
                gradeLabel = "پایه سوم",
                commonMistake = "نوشتن ۸ به‌جای ۰ برای حاصل ۸ × ۰.",
                realLifeUse = "حساب کردن پول با سکه‌های پنج‌تومانی یا ده‌تومانی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p3_l3_m1",
                        prompt = "حاصل ۹ × ۰ چند است؟",
                        options = listOf("۰", "۹", "۱", "۹۰"),
                        correctOptionIndex = 0,
                        explanation = "صفر دستهٔ نه‌تایی یعنی هیچ!"
                    )
                )
            ),
            LessonItem(
                id = "p3_l4",
                title = "ترفند جدول ضرب ۹ و ۶، ۷، ۸",
                explanation = "در ضرب ۹، جمع رقم‌های جواب همیشه ۹ است! مثلاً ۴ × ۹ = ۳۶ و ۳ + ۶ = ۹. همچنین دهگان جواب یکی کمتر از عدد ضرب‌شده است.",
                formula = "9 × 7 = 63  (6 + 3 = 9)",
                visual = VisualSpec.DotArraySpec(rows = 3, cols = 9, highlightGroups = true, label = "۳ × ۹ = ۲۷ (دهگان ۲، یکان ۷)"),
                keyPoint = "اگر ۷ × ۸ را فراموش کردی، ۷ × ۴ = ۲۸ را دوبرابر کن → ۵۶.",
                gradeLabel = "پایه سوم",
                commonMistake = "اشتباه نوشتن ۵۴ برای ۶ × ۸ به‌جای ۴۸.",
                realLifeUse = "سریع حساب‌کردن بدون ماشین‌حساب در کلاس و خرید.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p3_l4_m1",
                        prompt = "حاصل ۹ × ۶ چند است؟",
                        options = listOf("۵۴", "۵۶", "۴۵", "۶۳"),
                        correctOptionIndex = 0,
                        explanation = "یک واحد کمتر از ۶ می‌شود ۵؛ جمع ۵ و ۴ برابر ۹ است → ۵۴."
                    )
                )
            ),
            LessonItem(
                id = "p3_l5",
                title = "ضرب در ۱۰ و ۱۰۰ و مضرب‌های ده",
                explanation = "برای ضرب در ۱۰ یک صفر و برای ضرب در ۱۰۰ دو صفر اضافه می‌کنیم. برای ۳ × ۴۰ اول ۳ × ۴ = ۱۲ را حساب کن و صفر را بگذار.",
                formula = "3 × 40 = 120  |  6 × 200 = 1200",
                visual = VisualSpec.TenBlocksSpec(hundreds = 1, tens = 2, ones = 0, label = "۳ دستهٔ چهارتایی ده‌تایی = ۱۲۰"),
                keyPoint = "تعداد صفرهای انتهایی را فراموش نکن.",
                gradeLabel = "پایه سوم و چهارم",
                commonMistake = "برای ۳۰ × ۴۰ فقط یک صفر گذاشتن به‌جای دو صفر (۱۲۰۰).",
                realLifeUse = "محاسبهٔ تعداد دقیقه‌ها در ۱۰ ساعت یا طول ۱۰ میز یک‌متری.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p3_l5_m1",
                        prompt = "حاصل ۵ × ۳۰ چند است؟",
                        options = listOf("۱۵۰", "۱۵", "۱۳۰", "۳۵۰"),
                        correctOptionIndex = 0,
                        explanation = "۵ × ۳ = ۱۵ و یک صفر می‌گذاریم: ۱۵۰."
                    )
                )
            ),
            LessonItem(
                id = "p3_l6",
                title = "ضرب ستونی یک‌رقمی در دورقمی",
                explanation = "عدد دورقمی را به دهگان و یکان باز می‌کنیم؛ اول یکان و بعد دهگان را ضرب می‌کنیم و انتقال را یادمان می‌ماند.",
                formula = "24 × 3 = (20 × 3) + (4 × 3) = 72",
                visual = VisualSpec.ObjectGroupCountSpec(count = 24, groupSize = 10, itemKind = "square", label = "۲۴ = ۲۰ + ۴"),
                keyPoint = "ضرب گسترده بهترین راه برای یادگیری ضرب ستونی است.",
                gradeLabel = "پایه چهارم",
                commonMistake = "ضرب‌نکردن رقم انتقال یا جمع‌زدن آن قبل از ضرب.",
                realLifeUse = "حساب کردن قیمت ۴ دفتر ۲۵ هزارتومانی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p3_l6_m1",
                        prompt = "حاصل ۳۲ × ۴ چند است؟",
                        options = listOf("۱۲۸", "۱۲۴", "۹۶", "۱۳۸"),
                        correctOptionIndex = 0,
                        explanation = "(۳۰×۴) + (۲×۴) = ۱۲۰ + ۸ = ۱۲۸."
                    )
                )
            ),
            LessonItem(
                id = "p3_l7",
                title = "مفهوم تقسیم مساوی",
                explanation = "تقسیم یعنی پخش‌کردن یک مقدار به‌طور مساوی بین چند دسته تا سهم هر دسته پیدا شود.",
                formula = "12 ÷ 3 = 4",
                visual = VisualSpec.EqualSharingSpec(total = 12, groups = 3, label = "۱۲ تا بین ۳ دسته → هر دسته ۴ تا"),
                keyPoint = "تقسیم عمل برعکس ضرب است: ۱۲ ÷ ۳ = ۴ چون ۴ × ۳ = ۱۲.",
                gradeLabel = "پایه سوم",
                commonMistake = "نوشتن ترتیب برعکس در تقسیم (۳ ÷ ۱۲ به‌جای ۱۲ ÷ ۳).",
                realLifeUse = "تقسیم‌کردن مساوی شکلات‌ها یا مهره‌های بازی بین دوستان.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p3_l7_m1",
                        prompt = "اگر ۲۰ مداد بین ۴ نفر مساوی پخش شود، به هر نفر چند مداد می‌رسد؟",
                        options = listOf("۵", "۴", "۶", "۱۶"),
                        correctOptionIndex = 0,
                        explanation = "۲۰ ÷ ۴ = ۵ چون ۵ × ۴ = ۲۰."
                    )
                )
            ),
            LessonItem(
                id = "p3_l8",
                title = "تقسیم با باقیمانده",
                explanation = "بعضی وقت‌ها همهٔ اشیا کامل تقسیم نمی‌شوند و چند دانه اضافه می‌آید که به آن باقیمانده می‌گوییم.",
                formula = "14 ÷ 4 = 3  (باقیمانده 2)",
                visual = VisualSpec.EqualSharingSpec(total = 14, groups = 4, label = "هر دسته ۳ تا و ۲ تا باقیمانده"),
                keyPoint = "باقیمانده همیشه از مقسوم‌علیه کوچک‌تر است.",
                gradeLabel = "پایه سوم و چهارم",
                commonMistake = "قبول کردن باقیماندهٔ ۵ هنگام تقسیم بر ۴ (باید یک دستهٔ دیگر بسازی!).",
                realLifeUse = "چیدن کتاب‌ها در جعبه‌های ۶تایی و دیدن کتاب‌های اضافه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p3_l8_m1",
                        prompt = "باقیماندهٔ تقسیم ۱۷ بر ۵ چند است؟",
                        options = listOf("۲", "۳", "۱", "۰"),
                        correctOptionIndex = 0,
                        explanation = "۳ × ۵ = ۱۵ و ۱۷ − ۱۵ = ۲."
                    )
                )
            ),
            LessonItem(
                id = "p3_l9",
                title = "خانوادهٔ حقایق ضرب و تقسیم",
                explanation = "با سه عدد مثل ۴، ۶ و ۲۴ می‌توانیم ۲ ضرب و ۲ تقسیم بنویسیم که به آن خانوادهٔ حقایق می‌گویند.",
                formula = "4 × 6 = 24  |  6 × 4 = 24  |  24 ÷ 4 = 6  |  24 ÷ 6 = 4",
                visual = VisualSpec.DotArraySpec(rows = 4, cols = 6, highlightGroups = false, label = "خانوادهٔ ۴، ۶ و ۲۴"),
                keyPoint = "این خانواده به ما کمک می‌کند جای خالی را سریع پر کنیم.",
                gradeLabel = "پایه سوم",
                commonMistake = "ساختن تقسیم از عدد کوچک بر عدد بزرگ مثل ۴ ÷ ۲۴.",
                realLifeUse = "یافتن تعداد ردیف‌ها وقتی تعداد کل و اندازهٔ هر ردیف را می‌دانیم.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p3_l9_m1",
                        prompt = "کدام تساوی عضو خانوادهٔ ۳، ۸ و ۲۴ نیست؟",
                        options = listOf("۲۴ ÷ ۶ = ۴", "۳ × ۸ = ۲۴", "۸ × ۳ = ۲۴", "۲۴ ÷ ۳ = ۸"),
                        correctOptionIndex = 0,
                        explanation = "۲۴ ÷ ۶ = ۴ مربوط به خانوادهٔ ۴، ۶ و ۲۴ است."
                    )
                )
            ),
            LessonItem(
                id = "p3_l10",
                title = "تقسیم چکشی (فرایندی) گام‌به‌گام",
                explanation = "در تقسیم چکشی، رقم‌به‌رقم از چپ (بزرگ‌ترین جایگاه) تقسیم می‌کنیم، ضرب می‌کنیم، کم می‌کنیم و رقم بعدی را پایین می‌آوریم.",
                formula = "84 ÷ 4 = 21",
                visual = VisualSpec.EqualSharingSpec(total = 21, groups = 3, label = "بخش‌به‌بخش تقسیم می‌کنیم"),
                keyPoint = "همیشه پس از کم‌کردن چک کن باقیمانده از مقسوم‌علیه کوچک‌تر باشد.",
                gradeLabel = "پایه چهارم",
                commonMistake = "فراموش‌کردن نوشتن صفر در خارج‌قسمت وقتی رقم پایین‌شده کوچک‌تر است.",
                realLifeUse = "تقسیم یک مبلغ یا مسافت بین چند روز.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p3_l10_m1",
                        prompt = "حاصل ۷۲ ÷ ۳ چیست؟",
                        options = listOf("۲۴", "۲۳", "۱۴", "۳۲"),
                        correctOptionIndex = 0,
                        explanation = "۶۰ ÷ ۳ = ۲۰ و ۱۲ ÷ ۳ = ۴ → ۲۴."
                    )
                )
            ),
            LessonItem(
                id = "p3_l11",
                title = "ترتیب عملیات در عبارت‌های ساده",
                explanation = "در یک عبارت که هم جمع/تفریق و هم ضرب/تقسیم دارد، اول داخل پرانتز، بعد ضرب و تقسیم و در آخر جمع و تفریق انجام می‌شود.",
                formula = "3 + 4 × 5 = 3 + 20 = 23",
                visual = VisualSpec.DotArraySpec(rows = 4, cols = 5, highlightGroups = true, label = "اول ۴ × ۵ = ۲۰ را حساب کن، بعد + ۳"),
                keyPoint = "پرانتز همیشه اولویت اول را دارد.",
                gradeLabel = "پایه چهارم و پنجم",
                commonMistake = "انجام از چپ به راست بدون توجه به ضرب (۳ + ۴ = ۷ و ۷ × ۵ = ۳۵ اشتباه است!).",
                realLifeUse = "حساب کردن صورت‌حساب خرید چند قلم متفاوت.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p3_l11_m1",
                        prompt = "حاصل ۲ + ۶ × ۳ چند است؟",
                        options = listOf("۲۰", "۲۴", "۱۱", "۱۸"),
                        correctOptionIndex = 0,
                        explanation = "اول ضرب: ۶ × ۳ = ۱۸، سپس ۱۸ + ۲ = ۲۰."
                    )
                )
            ),
            LessonItem(
                id = "p3_l12",
                title = "مسئله‌های ترکیبی ضرب و تقسیم",
                explanation = "برای مسئله‌های دوقسمتی، اول مقدار کل یا سهم هر بسته را پیدا کن و سپس گام دوم را بنویس.",
                formula = "(4 × 6) ÷ 3 = 24 ÷ 3 = 8",
                visual = VisualSpec.EqualSharingSpec(total = 24, groups = 3, label = "اول کل = ۲۴، بعد تقسیم بر ۳ = ۸"),
                keyPoint = "کنترل با ضرب به تو اطمینان می‌دهد که جواب بی‌نقص است.",
                gradeLabel = "پایه چهارم و پنجم",
                commonMistake = "رها کردن مسئله بعد از پایان مرحلهٔ اول.",
                realLifeUse = "تقسیم‌کردن بسته‌های آبمیوه بین تیم‌های یک مسابقه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "p3_l12_m1",
                        prompt = "۵ جعبهٔ ۶تایی خودکار داریم. اگر بین ۳ کلاس مساوی پخش کنیم به هر کلاس چند خودکار می‌رسد؟",
                        options = listOf("۱۰", "۳۰", "۸", "۱۵"),
                        correctOptionIndex = 0,
                        explanation = "۵ × ۶ = ۳۰ و ۳۰ ÷ ۳ = ۱۰."
                    )
                )
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "p3_e1",
                title = "ضرب با آرایه",
                problem = "در ۴ ردیف، هر ردیف ۷ صندلی است. چند صندلی داریم؟",
                steps = listOf("۴ دستهٔ ۷تایی = ۴ × ۷.", "۴ × ۷ = ۲۸."),
                finalAnswer = "28",
                visual = VisualSpec.DotArraySpec(rows = 4, cols = 7, highlightGroups = true)
            ),
            WorkedExample(
                id = "p3_e2",
                title = "ضرب گسترده",
                problem = "حاصل ۴۶ × ۳ را پیدا کن.",
                steps = listOf("۴۰ × ۳ = ۱۲۰.", "۶ × ۳ = ۱۸.", "جمع: ۱۲۰ + ۱۸ = ۱۳۸."),
                finalAnswer = "138"
            ),
            WorkedExample(
                id = "p3_e3",
                title = "تقسیم با باقیمانده",
                problem = "۱۹ توپ را بین ۴ سبد مساوی پخش کن.",
                steps = listOf("بزرگ‌ترین مضرب ۴ کوچک‌تر از ۱۹ برابر ۱۶ است.", "۱۶ ÷ ۴ = ۴ در هر سبد.", "باقیمانده: ۱۹ − ۱۶ = ۳."),
                finalAnswer = "4 (باقیمانده 3)",
                visual = VisualSpec.EqualSharingSpec(total = 19, groups = 4)
            ),
            WorkedExample(
                id = "p3_e4",
                title = "تقسیم چکشی",
                problem = "حاصل ۹۶ ÷ ۴ را به‌صورت مرحله‌ای حساب کن.",
                steps = listOf("۹ ÷ ۴ = ۲ (باقیمانده ۱).", "۶ را پایین می‌آوریم → ۱۶.", "۱۶ ÷ ۴ = ۴، پس خارج‌قسمت ۲۴ است."),
                finalAnswer = "24"
            ),
            WorkedExample(
                id = "p3_e5",
                title = "ترتیب عملیات",
                problem = "حاصل (۵ + ۳) × ۴ − ۶ چیست؟",
                steps = listOf("پرانتز: ۵ + ۳ = ۸.", "ضرب: ۸ × ۴ = ۳۲.", "تفریق: ۳۲ − ۶ = ۲۶."),
                finalAnswer = "26"
            ),
            WorkedExample(
                id = "p3_e6",
                title = "ترتیب عملیات بدون پرانتز",
                problem = "حاصل ۲۰ − ۱۲ ÷ ۴ چیست؟",
                steps = listOf("اول تقسیم: ۱۲ ÷ ۴ = ۳.", "بعد تفریق: ۲۰ − ۳ = ۱۷."),
                finalAnswer = "17"
            ),
            WorkedExample(
                id = "p3_e7",
                title = "کنترل تقسیم",
                problem = "آیا ۳۷ ÷ ۵ = ۷ با باقیمانده ۲ درست است؟",
                steps = listOf("مقسوم‌علیه × خارج‌قسمت = ۵ × ۷ = ۳۵.", "به اضافهٔ باقیمانده: ۳۵ + ۲ = ۳۷.", "باقیمانده ۲ < ۵ پس کاملاً درست است."),
                finalAnswer = "درست است"
            ),
            WorkedExample(
                id = "p3_e8",
                title = "خانوادهٔ حقایق",
                problem = "تمام تساوی‌های خانوادهٔ ۵، ۹ و ۴۵ را بنویس.",
                steps = listOf("ضرب‌ها: ۵×۹=۴۵ و ۹×۵=۴۵.", "تقسیم‌ها: ۴۵÷۵=۹ و ۴۵÷۹=۵."),
                finalAnswer = "45 ÷ 9 = 5"
            )
        ),
        questions = listOf(
            PracticeQuestion(
                id = "p3_q1",
                prompt = "حاصل ۷ × ۸ چند است؟",
                options = listOf("۵۶", "۵۴", "۴۸", "۶۴"),
                correctOptionIndex = 0,
                explanation = "۷ × ۸ = ۵۶."
            ),
            PracticeQuestion(
                id = "p3_q2",
                prompt = "باقیماندهٔ تقسیم ۲۳ بر ۴ چند است؟",
                options = listOf("۳", "۲", "۱", "۰"),
                correctOptionIndex = 0,
                explanation = "۴ × ۵ = ۲۰ و ۲۳ − ۲۰ = ۳."
            ),
            PracticeQuestion(
                id = "p3_q3",
                prompt = "حاصل ۴ + ۳ × ۶ چیست؟",
                options = listOf("۲۲", "۴۲", "۱۳", "۲۴"),
                correctOptionIndex = 0,
                explanation = "اول ۳ × ۶ = ۱۸ و سپس ۴ + ۱۸ = ۲۲."
            ),
            PracticeQuestion(
                id = "p3_q4",
                prompt = "حاصل ۸۵ ÷ ۵ کدام است؟",
                options = listOf("۱۷", "۱۵", "۱۶", "۱۸"),
                correctOptionIndex = 0,
                explanation = "۵۰÷۵=۱۰ و ۳۵÷۵=۷ → ۱۷."
            )
        )
    )
}
