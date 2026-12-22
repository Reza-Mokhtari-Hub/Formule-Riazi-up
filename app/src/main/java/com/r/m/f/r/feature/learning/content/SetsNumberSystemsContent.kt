package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.LessonMiniCheck
import com.r.m.f.r.feature.learning.PracticeQuestion
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object SetsNumberSystemsContent {

    val module = EducationalModule(
        id = LearningModuleId.SETS_NUMBER_SYSTEMS,
        title = "مجموعه‌ها و اعداد",
        description = "آموزش جامع مفهوم مجموعه، عضویت، مجموعه تهی و متناهی، زیرمجموعه، اجتماع، اشتراک، تفاضل، نمودار ون و سلسله‌مراتب اعداد N تا R مطابق قرارداد کتاب‌های درسی ایران.",
        topicCategory = "مجموعه‌ها و نظریه اعداد",
        educationalLevel = EducationalLevel.LOWER_SECONDARY,
        curriculumNote = "قرارداد کتاب درسی ایران: اعداد طبیعی N = {1, 2, 3, …} (بدون صفر) و اعداد حسابی W = {0, 1, 2, 3, …} (شامل صفر).",
        keywords = listOf("مجموعه", "عضویت", "زیرمجموعه", "اجتماع", "اشتراک", "تفاضل", "نمودار ون", "تهی", "طبیعی", "حسابی", "صحیح", "گویا", "گنگ", "حقیقی"),
        learningObjectives = listOf(
            "تشخیص عضویت (∈ و ∉)، برابری مجموعه‌ها، نبود تکرار و محاسبه تعداد عضوها.",
            "تشخیص مجموعه تهی، تک‌عضوی، متناهی، نامتناهی و یافتن تعداد زیرمجموعه‌ها.",
            "انجام عملیات اجتماع، اشتراک و تفاضل مجموعه‌ها با کمک نمودار ون و اصل شمول.",
            "طبقه‌بندی دقیق اعداد در N، W، Z، Q، I و R."
        ),
        rememberNotes = listOf(
            "در مجموعه، تکرار و ترتیب نوشتن عضوها هیچ تغییری در مجموعه ایجاد نمی‌کند.",
            "مجموعه تهی (∅) زیرمجموعه همه مجموعه‌ها است؛ اما با {0} و {∅} متفاوت است.",
            "طبق قرارداد ایران: 0 عضو W است ولی عضو N نیست (0 ∉ N).",
            "اعداد گویا (Q) و گنگ (I) هیچ عضو مشترکی ندارند و اجتماع آن‌ها برابر R است."
        ),
        lessons = listOf(
            LessonItem(
                id = "sn_l1",
                title = "مفهوم مجموعه و نمادگذاری",
                explanation = "مجموعه دسته‌ای مشخص و خوش‌تعریف از اشیا یا اعداد است که هر کدام را یک «عضو» می‌نامیم. مجموعه‌ها را با حروف بزرگ نام‌گذاری کرده و عضوها را داخل آکولاد { } می‌نویسیم.",
                formula = "A = {1, 2, 3, 4}",
                visual = VisualSpec.VennDiagramSpec(
                    onlyA = listOf("1", "2", "3", "4"),
                    both = emptyList(),
                    onlyB = emptyList(),
                    label = "نمایش تصویری یک مجموعه ۴عضوی"
                ),
                keyPoint = "عبارت‌های سلیقه‌ای مثل «اعداد زیبا» یا «شهرهای خوب» مجموعه نیستند چون مشخص و خوش‌تعریف نیستند.",
                gradeLabel = "نهم",
                commonMistake = "استفاده از عبارت‌های مبهم و سلیقه‌ای به‌عنوان یک مجموعه ریاضی.",
                realLifeUse = "دسته‌بندی کتاب‌های یک کتابخانه بر اساس موضوع یا پایه‌های تحصیلی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sn_l1_m1",
                        prompt = "کدام عبارت یک مجموعهٔ ریاضی مشخص و خوش‌تعریف است؟",
                        options = listOf("اعداد زوج بین 1 و 10", "بهترین فیلم‌های سال", "دانش‌آموزان باهوش", "غذاهای خوشمزه"),
                        correctOptionIndex = 0,
                        explanation = "اعداد زوج بین 1 و 10 کاملاً مشخص هستند: {2, 4, 6, 8}."
                    )
                )
            ),
            LessonItem(
                id = "sn_l2",
                title = "عضویت و عدم عضویت (∈ و ∉)",
                explanation = "اگر عددی داخل یک مجموعه باشد با نماد ∈ (عضوِ) و اگر نباشد با نماد ∉ (عضو نیستِ) نشان می‌دهیم. نماد عضویت همیشه بین یک عضو و یک مجموعه قرار می‌گیرد.",
                formula = "3 ∈ {1, 3, 5}   ,   4 ∉ {1, 3, 5}",
                visual = VisualSpec.VennDiagramSpec(
                    onlyA = listOf("1", "3", "5"),
                    both = emptyList(),
                    onlyB = listOf("4"),
                    label = "3 داخل A است و 4 بیرون A"
                ),
                keyPoint = "برای مقایسه دو عضو با یک مجموعه از ∈ و برای مقایسه دو مجموعه از ⊆ استفاده می‌کنیم.",
                gradeLabel = "نهم",
                commonMistake = "اشتباه گرفتن نماد عضویت (∈) با نماد زیرمجموعه (⊆).",
                realLifeUse = "بررسی اینکه یک دانش‌آموز در فهرست اعضای گروه آزمایشگاه ثبت شده است یا نه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sn_l2_m1",
                        prompt = "برای مجموعه B = {2, 4, 6, 8} کدام گزاره درست است؟",
                        options = listOf("6 ∈ B", "5 ∈ B", "2 ∉ B", "8 ∉ B"),
                        correctOptionIndex = 0,
                        explanation = "عدد 6 درون مجموعه B وجود دارد؛ پس 6 ∈ B."
                    )
                )
            ),
            LessonItem(
                id = "sn_l3",
                title = "مجموعه تهی، تک‌عضوی و برابر",
                explanation = "مجموعه‌ای که هیچ عضوی ندارد «تهی» نامیده می‌شود و با ∅ یا { } نمایش داده می‌شود. مجموعه‌ای که فقط یک عضو دارد تک‌عضوی است. دو مجموعه وقتی برابرند که دقیقاً عضوهای یکسانی داشته باشند.",
                formula = "∅ = { }   ≠   {0}",
                visual = VisualSpec.VennDiagramSpec(
                    onlyA = emptyList(),
                    both = emptyList(),
                    onlyB = listOf("0"),
                    label = "مقایسه مجموعه تهی (∅) با {0}"
                ),
                keyPoint = "مجموعه {0} تهی نیست بلکه یک عضو دارد که عدد صفر است.",
                gradeLabel = "نهم",
                commonMistake = "نوشتن {∅} به‌جای تهی؛ این مجموعه یک‌عضوی است و عضوش نماد ∅ است.",
                realLifeUse = "جواب معادله‌هایی که در مجموعه اعداد طبیعی هیچ پاسخی ندارند.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sn_l3_m1",
                        prompt = "کدام مجموعه دقیقاً برابر تهی (∅) است؟",
                        options = listOf("اعداد طبیعی بین 4 و 5", "{0}", "{∅}", "اعداد طبیعی کمتر از 2"),
                        correctOptionIndex = 0,
                        explanation = "هیچ عدد طبیعی بین 4 و 5 وجود ندارد؛ بنابراین این مجموعه تهی است."
                    )
                )
            ),
            LessonItem(
                id = "sn_l4",
                title = "نبود تکرار، نبود ترتیب و تعداد عضوها",
                explanation = "در یک مجموعه، ترتیب نوشتن عضوها مهم نیست و عضوهای تکراری فقط یک بار شمرده می‌شوند. تعداد عضوهای متمایز مجموعه A را با n(A) نشان می‌دهیم.",
                formula = "{2, 5, 2, 5} = {5, 2}   →   n = 2",
                visual = VisualSpec.BarChartSpec(
                    bars = listOf("نوشته‌شده" to 5, "متمایز" to 2),
                    label = "حذف تکرار در مجموعه {2, 5, 2, 5, 2}"
                ),
                keyPoint = "تعداد عضوهای مجموعه تهی برابر صفر است: n(∅) = 0.",
                gradeLabel = "نهم",
                commonMistake = "شمردن عضوهای تکراری هنگام محاسبه n(A).",
                realLifeUse = "تهیه فهرست مهمان‌های منحصربه‌فرد از روی چند لیست تکراری.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sn_l4_m1",
                        prompt = "تعداد عضوهای واقعی مجموعه {1, 3, 1, 7, 3, 1} چند است؟",
                        options = listOf("3", "6", "4", "2"),
                        correctOptionIndex = 0,
                        explanation = "عضوهای متمایز {1, 3, 7} هستند؛ پس n = 3."
                    )
                )
            ),
            LessonItem(
                id = "sn_l5",
                title = "مجموعه‌های متناهی و نامتناهی",
                explanation = "اگر بتوانیم عضوهای یک مجموعه را کامل بشماریم و شمارش پایان یابد، مجموعه «متناهی» است؛ در غیر این صورت «نامتناهی» نام دارد. مجموعه تهی متناهی است.",
                formula = "{1, 2, …, 100}   ≠   {1, 2, 3, …}",
                visual = VisualSpec.IntegerNumberLineSpec(value = 3, highlightOpposite = false),
                keyPoint = "سه نقطه (...) در انتهای مجموعه معمولاً نشان‌دهنده نامتناهی بودن آن است.",
                gradeLabel = "نهم",
                commonMistake = "نامتناهی فرض کردن مجموعه‌های خیلی بزرگ مثل تعداد دانه‌های شن یک ساحل.",
                realLifeUse = "تمایز میان تعداد شمارنده‌های یک عدد (متناهی) و مضرب‌های آن (نامتناهی).",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sn_l5_m1",
                        prompt = "کدام مجموعه نامتناهی است؟",
                        options = listOf("مضرب‌های طبیعی عدد 5", "شمارنده‌های عدد 12", "روزهای هفته", "اعداد طبیعی یک‌رقمی"),
                        correctOptionIndex = 0,
                        explanation = "مضرب‌های 5 یعنی {5, 10, 15, …} بی‌پایان هستند."
                    )
                )
            ),
            LessonItem(
                id = "sn_l6",
                title = "زیرمجموعه و فرمول {pow:2|n}",
                explanation = "اگر تمام عضوهای A درون B نیز باشند، می‌گوییم A زیرمجموعه B است (A ⊆ B). یک مجموعه nعضوی دقیقاً {pow:2|n} زیرمجموعه دارد که شامل خودش و مجموعه تهی است.",
                formula = "A ⊆ B   ,   N = {pow:2|n}",
                visual = VisualSpec.VennDiagramSpec(
                    onlyA = emptyList(),
                    both = listOf("2", "4"),
                    onlyB = listOf("6", "8"),
                    label = "مجموعه {2, 4} زیرمجموعه {2, 4, 6, 8} است"
                ),
                keyPoint = "تعداد زیرمجموعه‌های سره (غیر از خود مجموعه) برابر {pow:2|n} − 1 است.",
                gradeLabel = "نهم",
                commonMistake = "فراموش‌کردن مجموعه تهی (∅) یا خود مجموعه هنگام شمارش زیرمجموعه‌ها.",
                realLifeUse = "شمارش تمام ترکیب‌های ممکن برای انتخاب از بین چند ماده افزودنی پیتزا.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sn_l6_m1",
                        prompt = "یک مجموعه 3عضوی دقیقاً چند زیرمجموعه دارد؟",
                        options = listOf("8", "6", "9", "7"),
                        correctOptionIndex = 0,
                        explanation = "{pow:2|3} = 8 زیرمجموعه (شامل تهی و خود مجموعه)."
                    )
                )
            ),
            LessonItem(
                id = "sn_l7",
                title = "اجتماع دو مجموعه (A ∪ B)",
                explanation = "اجتماع دو مجموعه یعنی گرد آوردن تمام عضوهایی که در A یا در B یا در هر دو هستند، بدون تکرار. این عمل شبیه ترکیب کامل دو فهرست در یک فهرست واحد است.",
                formula = "A ∪ B = {x | x ∈ A یا x ∈ B}",
                visual = VisualSpec.SetOperationVennSpec(
                    onlyA = listOf("1", "2"),
                    both = listOf("3"),
                    onlyB = listOf("4", "5"),
                    operation = "UNION",
                    label = "ناحیه پررنگ: A ∪ B = {1, 2, 3, 4, 5}"
                ),
                keyPoint = "اجتماع خاصیت جابه‌جایی دارد: A ∪ B = B ∪ A و A ∪ ∅ = A.",
                gradeLabel = "نهم",
                commonMistake = "نوشتن دو بار عضوهای مشترک هنگام نوشتن اجتماع.",
                realLifeUse = "یافتن همه دانش‌آموزانی که در حداقل یکی از کلاس‌های شطرنج یا رباتیک ثبت‌نام کرده‌اند.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sn_l7_m1",
                        prompt = "اگر A = {1, 2, 3} و B = {3, 4} باشند، A ∪ B کدام است؟",
                        options = listOf("{1, 2, 3, 4}", "{3}", "{1, 2}", "{1, 2, 3, 3, 4}"),
                        correctOptionIndex = 0,
                        explanation = "تمام عضوها بدون تکرار جمع می‌شوند: {1, 2, 3, 4}."
                    )
                )
            ),
            LessonItem(
                id = "sn_l8",
                title = "اشتراک دو مجموعه (A ∩ B)",
                explanation = "اشتراک دو مجموعه شامل تنها عضوهایی است که هم‌زمان در هر دو مجموعه حضور دارند. اگر دو مجموعه هیچ عضو مشترکی نداشته باشند، به آن‌ها «جدا از هم» می‌گوییم و اشتراکشان ∅ است.",
                formula = "A ∩ B = {x | x ∈ A و x ∈ B}",
                visual = VisualSpec.SetOperationVennSpec(
                    onlyA = listOf("1", "2"),
                    both = listOf("3", "4"),
                    onlyB = listOf("5", "6"),
                    operation = "INTER",
                    label = "ناحیه پررنگ: A ∩ B = {3, 4}"
                ),
                keyPoint = "برای هر مجموعه A داریم A ∩ ∅ = ∅ و A ∩ A = A.",
                gradeLabel = "نهم",
                commonMistake = "جایگزین‌کردن اجتماع به‌جای اشتراک به‌دلیل شباهت ظاهری نمادهای ∪ و ∩.",
                realLifeUse = "پیدا کردن مشتریانی که هم کتاب‌های ریاضی و هم کتاب‌های فیزیک خریداری کرده‌اند.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sn_l8_m1",
                        prompt = "اگر دو مجموعه A و B جدا از هم باشند، اشتراک آن‌ها کدام است؟",
                        options = listOf("∅", "A ∪ B", "A", "{0}"),
                        correctOptionIndex = 0,
                        explanation = "مجموعه‌های جدا از هم هیچ عضو مشترکی ندارند؛ پس A ∩ B = ∅."
                    )
                )
            ),
            LessonItem(
                id = "sn_l9",
                title = "تفاضل دو مجموعه (A − B و B − A)",
                explanation = "تفاضل A − B یعنی عضوهایی که در A هستند اما در B نیستند. برخلاف اجتماع و اشتراک، تفاضل جابه‌جایی ندارد و در کل A − B با B − A برابر نیست.",
                formula = "A − B = A − (A ∩ B)",
                visual = VisualSpec.SetOperationVennSpec(
                    onlyA = listOf("1", "2"),
                    both = listOf("3"),
                    onlyB = listOf("4", "5"),
                    operation = "DIFF_AB",
                    label = "ناحیه پررنگ: A − B = {1, 2}"
                ),
                keyPoint = "اگر A زیرمجموعه B باشد، آنگاه A − B = ∅ است.",
                gradeLabel = "نهم",
                commonMistake = "نوشتن عضوهای فقط متعلق به B هنگام محاسبه A − B.",
                realLifeUse = "فهرست دانش‌آموزانی که در امتحان میان‌ترم شرکت کرده‌اند ولی در جبرانی نه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sn_l9_m1",
                        prompt = "برای A = {2, 4, 6} و B = {4, 8} حاصل A − B چیست؟",
                        options = listOf("{2, 6}", "{8}", "{4}", "{2, 6, 8}"),
                        correctOptionIndex = 0,
                        explanation = "عضو 4 مشترک است و از A حذف می‌شود؛ باقی‌مانده: {2, 6}."
                    )
                )
            ),
            LessonItem(
                id = "sn_l10",
                title = "نمودار ون و اصل شمول و طرد",
                explanation = "در مسائل شمارشی با دو مجموعه، اگر n(A) و n(B) را جمع کنیم، ناحیه مشترک دو بار شمرده می‌شود. پس برای یافتن تعداد کل، یک بار اشتراک را کم می‌کنیم.",
                formula = "n(A ∪ B) = n(A) + n(B) − n(A ∩ B)",
                visual = VisualSpec.VennDiagramSpec(
                    onlyA = listOf("8 نفر"),
                    both = listOf("4 نفر"),
                    onlyB = listOf("6 نفر"),
                    label = "نفرهای مشترک نباید دوبار شمرده شوند"
                ),
                keyPoint = "تعداد عضوهای فقط A برابر است با n(A) − n(A ∩ B).",
                gradeLabel = "نهم",
                commonMistake = "جمع‌کردن ساده n(A) + n(B) بدون کم‌کردن اشتراک دو مجموعه.",
                realLifeUse = "شمارش دقیق نفراتی که حداقل یکی از دو زبان انگلیسی یا فرانسه را می‌دانند.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sn_l10_m1",
                        prompt = "اگر n(A) = 12، n(B) = 10 و n(A ∩ B) = 4 باشد، n(A ∪ B) چند است؟",
                        options = listOf("18", "22", "26", "14"),
                        correctOptionIndex = 0,
                        explanation = "12 + 10 − 4 = 18."
                    )
                )
            ),
            LessonItem(
                id = "sn_l11",
                title = "اعداد طبیعی (N) و حسابی (W)",
                explanation = "مطابق قرارداد کتاب‌های درسی ایران، اعداد طبیعی (شمارشی) از 1 شروع می‌شوند: N = {1, 2, 3, …}. با اضافه کردن صفر به آن، اعداد حسابی به دست می‌آیند: W = {0, 1, 2, 3, …}.",
                formula = "N = {1, 2, 3, …}   ⊂   W = {0, 1, 2, 3, …}",
                visual = VisualSpec.NumberSystemNestedSpec(
                    highlightValue = "0",
                    highlightSystem = "W",
                    label = "قرارداد ایران: صفر عضو W است ولی عضو N نیست"
                ),
                keyPoint = "تفاوت W و N تنها یک عدد است: W − N = {0}.",
                gradeLabel = "نهم",
                commonMistake = "قرار دادن صفر داخل مجموعه اعداد طبیعی (N) برخلاف قرارداد کتاب درسی ایران.",
                realLifeUse = "شمارش اقلام (طبیعی) و نمایش موجودی خالی یا امتیاز صفر (حسابی).",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sn_l11_m1",
                        prompt = "طبق قرارداد کتاب درسی ایران، حاصل W − N کدام است؟",
                        options = listOf("{0}", "∅", "{1}", "W"),
                        correctOptionIndex = 0,
                        explanation = "تمام اعداد طبیعی در حسابی هستند و فقط صفر در N نیست: W − N = {0}."
                    )
                )
            ),
            LessonItem(
                id = "sn_l12",
                title = "اعداد صحیح (Z)",
                explanation = "با اضافه کردن قرینه اعداد طبیعی (اعداد منفی صحیح) به مجموعه W، مجموعه اعداد صحیح ساخته می‌شود. این مجموعه برای نمایش جهت‌های مخالف روی محور اعداد کاربرد دارد.",
                formula = "Z = {…, −2, −1, 0, 1, 2, …}",
                visual = VisualSpec.NumberSystemNestedSpec(
                    highlightValue = "−7",
                    highlightSystem = "Z",
                    label = "اعداد صحیح منفی داخل Z قرار دارند"
                ),
                keyPoint = "تفاضل Z − W همان مجموعه اعداد صحیح منفی است.",
                gradeLabel = "نهم",
                commonMistake = "قرار دادن کسرهایی مانند {frac:−1|2} داخل مجموعه اعداد صحیح Z.",
                realLifeUse = "بیان دمای زیر صفر، عمق دریا و بدهی در حسابداری.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sn_l12_m1",
                        prompt = "کوچک‌ترین مجموعه عددی شامل عدد −9 کدام است؟",
                        options = listOf("Z", "N", "W", "I"),
                        correctOptionIndex = 0,
                        explanation = "−9 عددی منفی و بدون بخش اعشاری است؛ پس کوچک‌ترین مجموعه شامل آن Z است."
                    )
                )
            ),
            LessonItem(
                id = "sn_l13",
                title = "اعداد گویا (Q)",
                explanation = "هر عددی که بتوان آن را به‌صورت کسر {frac:a|b} با صورت و مخرج صحیح (و مخرج غیرصفر) نوشت، گویا است. تمام اعداد صحیح، اعشاری‌های مختوم و اعشاری‌های متناوب گویا هستند.",
                formula = "Q = {{frac:a|b} | a, b ∈ Z , b ≠ 0}",
                visual = VisualSpec.NumberSystemNestedSpec(
                    highlightValue = "{frac:3|4}",
                    highlightSystem = "Q",
                    label = "کسرها و اعشاری‌های مختوم در Q هستند"
                ),
                keyPoint = "هر عدد صحیح a را می‌توان به‌صورت {frac:a|1} نوشت؛ پس Z ⊂ Q.",
                gradeLabel = "نهم",
                commonMistake = "گویا پنداشتن کسری که مخرج آن صفر است؛ تقسیم بر صفر تعریف نشده است.",
                realLifeUse = "اندازه‌گیری دقیق کسرها، قیمت‌ها و درصدها.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sn_l13_m1",
                        prompt = "عدد 0.333… (اعشاری متناوب) در کدام مجموعه قرار دارد؟",
                        options = listOf("Q", "I", "Z", "W"),
                        correctOptionIndex = 0,
                        explanation = "0.333… برابر کسر {frac:1|3} است؛ پس عددی گویا است."
                    )
                )
            ),
            LessonItem(
                id = "sn_l14",
                title = "اعداد گنگ (I) و حقیقی (R)",
                explanation = "اعدادی که نمایش اعشاری آن‌ها نامختوم و غیرمتناوب است (مثل {sqrt:2} و π) گنگ نام دارند و به‌صورت کسر دو عدد صحیح نوشته نمی‌شوند. اجتماع اعداد گویا و گنگ، مجموعه اعداد حقیقی (R) را می‌سازد.",
                formula = "N ⊂ W ⊂ Z ⊂ Q ⊂ R   ,   Q ∪ I = R   ,   Q ∩ I = ∅",
                visual = VisualSpec.NumberSystemNestedSpec(
                    highlightValue = "{sqrt:2}",
                    highlightSystem = "I",
                    label = "سلسله‌مراتب کامل اعداد حقیقی"
                ),
                keyPoint = "هر رادیکالی گنگ نیست؛ مثلاً {sqrt:9} = 3 یک عدد طبیعی است.",
                gradeLabel = "نهم",
                commonMistake = "گنگ فرض کردن عدد {frac:22|7} یا 3.14؛ این‌ها فقط تقریب‌های گویای عدد π هستند.",
                realLifeUse = "محاسبه قطر مربع ({sqrt:2}) و محیط دایره (π) در مهندسی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "sn_l14_m1",
                        prompt = "کدام گزینه یک عدد گنگ (اصم) است؟",
                        options = listOf("{sqrt:5}", "{sqrt:16}", "3.14", "{frac:22|7}"),
                        correctOptionIndex = 0,
                        explanation = "عدد 5 مربع کامل نیست؛ پس {sqrt:5} گنگ است."
                    )
                )
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "sn_ex1",
                title = "مثال ۱: اجتماع و اشتراک با نمودار ون",
                problem = "برای A = {1, 2, 3, 4} و B = {3, 4, 5, 6}، مجموعه‌های A ∪ B و A ∩ B را بیابید.",
                steps = listOf(
                    "عضوهای مشترک دو مجموعه 3 و 4 هستند: A ∩ B = {3, 4}.",
                    "تمام عضوها را بدون تکرار می‌نویسیم: A ∪ B = {1, 2, 3, 4, 5, 6}."
                ),
                finalAnswer = "A ∩ B = {3, 4}",
                visual = VisualSpec.SetOperationVennSpec(
                    onlyA = listOf("1", "2"),
                    both = listOf("3", "4"),
                    onlyB = listOf("5", "6"),
                    operation = "INTER",
                    label = "بخش مشترک دو مجموعه"
                )
            ),
            WorkedExample(
                id = "sn_ex2",
                title = "مثال ۲: تفاضل دو مجموعه",
                problem = "با توجه به A = {2, 4, 6, 8} و B = {4, 8, 10}، حاصل A − B و B − A را بیابید.",
                steps = listOf(
                    "A − B یعنی عضوهای A که در B نیستند: {2, 6}.",
                    "B − A یعنی عضوهای B که در A نیستند: {10}."
                ),
                finalAnswer = "A − B = {2, 6}",
                visual = VisualSpec.SetOperationVennSpec(
                    onlyA = listOf("2", "6"),
                    both = listOf("4", "8"),
                    onlyB = listOf("10"),
                    operation = "DIFF_AB",
                    label = "بخش اختصاصی A"
                )
            ),
            WorkedExample(
                id = "sn_ex3",
                title = "مثال ۳: اصل شمول و طرد در یک کلاس",
                problem = "در یک کلاس 14 نفر فوتبال، 11 نفر بسکتبال و 5 نفر هر دو ورزش را دوست دارند. کل دانش‌آموزان علاقه‌مند به حداقل یکی از این دو ورزش چند نفرند؟",
                steps = listOf(
                    "n(A ∪ B) = n(A) + n(B) − n(A ∩ B).",
                    "n(A ∪ B) = 14 + 11 − 5 = 20."
                ),
                finalAnswer = "20 نفر"
            ),
            WorkedExample(
                id = "sn_ex4",
                title = "مثال ۴: شمارش زیرمجموعه‌ها",
                problem = "مجموعه A = {2, 3, 5, 7} چند زیرمجموعه دارد؟",
                steps = listOf(
                    "تعداد عضوها برابر n = 4 است.",
                    "تعداد زیرمجموعه‌ها = {pow:2|4} = 16."
                ),
                finalAnswer = "16"
            ),
            WorkedExample(
                id = "sn_ex5",
                title = "مثال ۵: طبقه‌بندی {sqrt:25} و −4",
                problem = "کوچک‌ترین مجموعه عددی شامل {sqrt:25} و عدد −4 را مشخص کنید.",
                steps = listOf(
                    "{sqrt:25} = 5 یک عدد طبیعی است؛ پس کوچک‌ترین مجموعه آن N است.",
                    "عدد −4 منفی و صحیح است؛ پس کوچک‌ترین مجموعه آن Z است."
                ),
                finalAnswer = "N و Z",
                visual = VisualSpec.NumberSystemNestedSpec(
                    highlightValue = "{sqrt:25} = 5",
                    highlightSystem = "N",
                    label = "ساده‌سازی پیش از طبقه‌بندی"
                )
            ),
            WorkedExample(
                id = "sn_ex6",
                title = "مثال ۶: تشخیص عدد گنگ از گویا",
                problem = "از بین {sqrt:10}، 0.75، {frac:22|7} و {sqrt:36} کدام‌ها گنگ هستند؟",
                steps = listOf(
                    "{sqrt:36} = 6 طبیعی و گویا است.",
                    "0.75 = {frac:3|4} و {frac:22|7} کسری و گویا هستند.",
                    "عدد 10 مربع کامل نیست؛ پس تنها {sqrt:10} گنگ است."
                ),
                finalAnswer = "{sqrt:10}"
            ),
            WorkedExample(
                id = "sn_ex7",
                title = "مثال ۷: حذف عضوهای تکراری",
                problem = "تعداد عضوهای واقعی مجموعه C = {1, 2, 1, 3, 2, 3, 4} را حساب کنید.",
                steps = listOf(
                    "عضوهای تکراری را حذف می‌کنیم: C = {1, 2, 3, 4}.",
                    "پس n(C) = 4."
                ),
                finalAnswer = "4"
            ),
            WorkedExample(
                id = "sn_ex8",
                title = "مثال ۸: تفاوت W و N",
                problem = "حاصل عبارت (W − N) ∪ (Q ∩ I) چیست؟",
                steps = listOf(
                    "طبق قرارداد ایران W − N = {0}.",
                    "هیچ عددی هم‌زمان گویا و گنگ نیست: Q ∩ I = ∅.",
                    "اجتماع {0} ∪ ∅ = {0}."
                ),
                finalAnswer = "{0}"
            )
        ),
        questions = listOf(
            PracticeQuestion(
                id = "sn_q1",
                prompt = "کوچک‌ترین مجموعه عددی شامل عدد 0 طبق قرارداد کتاب درسی ایران کدام است؟",
                options = listOf("W (حسابی)", "N (طبیعی)", "I (گنگ)", "∅"),
                correctOptionIndex = 0,
                explanation = "N = {1, 2, 3, …} و W = {0, 1, 2, …}؛ پس صفر عضو W است."
            ),
            PracticeQuestion(
                id = "sn_q2",
                prompt = "اگر n(A) = 8، n(B) = 7 و n(A ∩ B) = 3 باشد، n(A ∪ B) کدام است؟",
                options = listOf("12", "15", "18", "10"),
                correctOptionIndex = 0,
                explanation = "8 + 7 − 3 = 12."
            )
        )
    )
}
