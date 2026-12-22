package com.r.m.f.r.feature.learning.content

import com.r.m.f.r.feature.learning.EducationalLevel
import com.r.m.f.r.feature.learning.EducationalModule
import com.r.m.f.r.feature.learning.LearningModuleId
import com.r.m.f.r.feature.learning.LessonItem
import com.r.m.f.r.feature.learning.LessonMiniCheck
import com.r.m.f.r.feature.learning.VisualSpec
import com.r.m.f.r.feature.learning.WorkedExample

object LinesAnglesTrianglesContent {

    val module: EducationalModule = EducationalModule(
        id = LearningModuleId.LINES_ANGLES_TRIANGLES,
        title = "خط‌ها، زاویه‌ها و مثلث‌ها",
        description = "آموزش جامع مفاهیم پایه هندسه، زاویه‌های متمم، مکمل و متقابل به رأس، خطوط موازی و مورب، طبقه‌بندی و زاویهٔ خارجی مثلث، نامساوی مثلثی و پایهٔ فیثاغورس.",
        topicCategory = "هندسه",
        educationalLevel = EducationalLevel.ELEMENTARY_AND_LOWER_SECONDARY,
        curriculumNote = "مکمل بخش‌های فرمول شکل‌ها و چندضلعی‌ها؛ با نمودارهای برداری دقیق و زاویه‌سنج تعاملی.",
        keywords = listOf("خط", "پاره‌خط", "نیم‌خط", "زاویه", "متمم", "مکمل", "متقابل به رأس", "موازی", "مورب", "مثلث", "فیثاغورس"),
        learningObjectives = listOf(
            "تشخیص دقیق انواع خط (خط، نیم‌خط، پاره‌خط) و انواع زاویه (تند، راست، باز، نیم‌صفحه)",
            "محاسبهٔ زاویه‌های متمم، مکمل، متقابل به رأس و زوایای خطوط موازی با خط مورب",
            "طبقه‌بندی مثلث‌ها بر اساس ضلع و زاویه و به‌کارگیری مجموع زوایا، زاویهٔ خارجی و نامساوی مثلثی",
            "استفاده از رابطهٔ فیثاغورس در مثلث‌های قائم‌الزاویه و تشخیص سه‌تایی‌های فیثاغورسی"
        ),
        rememberNotes = listOf(
            "مجموع دو زاویهٔ متمم برابر 90° و مجموع دو زاویهٔ مکمل برابر 180° است.",
            "زاویه‌های متقابل به رأس همواره برابرند؛ دو زاویهٔ داخلی هم‌طرف بین دو خط موازی مکمل‌اند.",
            "مجموع سه زاویهٔ داخلی هر مثلث 180° است و زاویهٔ خارجی با مجموع دو زاویهٔ داخلی غیرمجاور برابر است.",
            "در مثلث قائم‌الزاویه: {pow:a|2} + {pow:b|2} = {pow:c|2} که در آن c وتر (روبه‌رو به زاویهٔ 90°) است."
        ),
        lessons = listOf(
            LessonItem(
                id = "lat_l1",
                title = "۱. نقطه، خط، نیم‌خط و پاره‌خط",
                explanation = "خط از دو طرف بی‌نهایت ادامه دارد. نیم‌خط از یک نقطه شروع می‌شود و فقط از یک طرف بی‌نهایت می‌رود. پاره‌خط بین دو نقطه محدود است و طول مشخصی دارد.",
                formula = "پاره‌خط AB دارای دو سر و طول معین است",
                visual = VisualSpec.AngleDiagramSpec(degrees = 180, label = "امتداد دوطرفه روی خط راست"),
                keyPoint = "تنها پاره‌خط دارای طول قابل اندازه‌گیری است.",
                gradeLabel = "چهارم و پنجم",
                commonMistake = "اندازه‌گیری طول خط یا نیم‌خط؛ آن‌ها بی‌نهایت ادامه دارند و طول محدود ندارند.",
                realLifeUse = "مسیر مستقیم بین دو ایستگاه مترو نمونهٔ پاره‌خط و پرتو نور چراغ‌قوه نمونهٔ نیم‌خط است.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "lat_mc1",
                        prompt = "کدام مورد دارای یک نقطهٔ شروع است و از یک طرف بی‌نهایت ادامه دارد؟",
                        options = listOf("نیم‌خط", "پاره‌خط", "خط", "نقطه"),
                        correctOptionIndex = 0,
                        explanation = "نیم‌خط فقط از یک سر محدود و از سر دیگر بی‌نهایت است."
                    )
                )
            ),
            LessonItem(
                id = "lat_l2",
                title = "۲. زاویه و انواع آن",
                explanation = "از برخورد دو نیم‌خط در یک نقطه (رأس) زاویه ساخته می‌شود. زاویهٔ تند کمتر از 90°، زاویهٔ راست دقیقاً 90°، زاویهٔ باز بین 90° و 180° و نیم‌صفحه برابر 180° است.",
                formula = "0° < تند < 90°  |  راست = 90°  |  90° < باز < 180°",
                visual = VisualSpec.AngleDiagramSpec(degrees = 60, label = "زاویهٔ تند 60°"),
                keyPoint = "علامت مربع کوچک در گوشهٔ زاویه نشانهٔ زاویهٔ راست (90°) است.",
                gradeLabel = "چهارم تا ششم",
                commonMistake = "فکر کردن اینکه بلندتر شدن ضلع‌های زاویه اندازهٔ زاویه را بزرگ‌تر می‌کند.",
                realLifeUse = "گوشه‌های کتاب (90°)، عقربه‌های ساعت و شیب سقف ساختمان‌ها.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "lat_mc2",
                        prompt = "زاویهٔ 135° در کدام دسته قرار می‌گیرد؟",
                        mathExpression = "135°",
                        options = listOf("باز (منفرجه)", "تند (حاده)", "راست (قائمه)", "نیم‌صفحه"),
                        correctOptionIndex = 0,
                        explanation = "چون 90° < 135° < 180° است، زاویه باز (منفرجه) است."
                    )
                )
            ),
            LessonItem(
                id = "lat_l3",
                title = "۳. زوایای مجاور و متقابل به رأس",
                explanation = "دو زاویه با رأس و یک ضلع مشترک «مجاور» هستند. از تقاطع دو خط راست، دو جفت زاویهٔ روبه‌رو ساخته می‌شود که «متقابل به رأس» نام دارند و همواره با هم مساوی‌اند.",
                formula = "∠1 = ∠3  |  ∠2 = ∠4  |  ∠1 + ∠2 = 180°",
                visual = VisualSpec.AngleDiagramSpec(degrees = 120, label = "دو زاویهٔ مجاور روی یک خط (120° و 60°)"),
                keyPoint = "هر دو زاویهٔ مجاور ساخته‌شده از تقاطع دو خط راست مکمل یکدیگرند.",
                gradeLabel = "هفتم",
                commonMistake = "مساوی دانستن دو زاویهٔ مجاور در تقاطع دو خط مایل.",
                realLifeUse = "قیچی بازشده، تقاطع چهارراه و چارچوب ضربدری میز.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "lat_mc3",
                        prompt = "دو خط متقاطع زاویهٔ 42° ساخته‌اند. زاویهٔ متقابل به رأس آن چند درجه است؟",
                        mathExpression = "42°",
                        options = listOf("42°", "138°", "48°", "84°"),
                        correctOptionIndex = 0,
                        explanation = "زاویه‌های متقابل به رأس همیشه با هم برابرند."
                    )
                )
            ),
            LessonItem(
                id = "lat_l4",
                title = "۴. زاویه‌های متمم",
                explanation = "دو زاویه که مجموع اندازه‌هایشان دقیقاً برابر 90° (یک زاویهٔ راست) باشد، «متمم» یکدیگر نام دارند. برای یافتن متمم، زاویه را از 90° کم می‌کنیم.",
                formula = "متمم α = 90° − α",
                visual = VisualSpec.AngleDiagramSpec(degrees = 35, label = "زاویهٔ 35° (متمم آن 55° است)"),
                keyPoint = "فقط زاویه‌های تند (کوچک‌تر از 90°) دارای متمم مثبت هستند.",
                gradeLabel = "ششم و هفتم",
                commonMistake = "اشتباه گرفتن متمم (90°) با مکمل (180°).",
                realLifeUse = "تقسیم یک گوشهٔ عمودی قاب عکس به دو بخش 45° و 45°.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "lat_mc4",
                        prompt = "متمم زاویهٔ 28° چند درجه است؟",
                        mathExpression = "90° − 28°",
                        options = listOf("62°", "152°", "72°", "52°"),
                        correctOptionIndex = 0,
                        explanation = "90° − 28° = 62°."
                    )
                )
            ),
            LessonItem(
                id = "lat_l5",
                title = "۵. زاویه‌های مکمل",
                explanation = "دو زاویه که مجموع اندازه‌هایشان برابر 180° (یک نیم‌صفحه) باشد، «مکمل» یکدیگر نامیده می‌شوند. تفاضل مکمل و متمم هر زاویهٔ تند همیشه دقیقاً 90° است.",
                formula = "مکمل α = 180° − α",
                visual = VisualSpec.AngleDiagramSpec(degrees = 125, label = "زاویهٔ 125° و مکمل آن 55°"),
                keyPoint = "مکمل زاویهٔ تند باز است، مکمل زاویهٔ راست راست است و مکمل زاویهٔ باز تند است.",
                gradeLabel = "ششم و هفتم",
                commonMistake = "نوشتن مکمل 110° به‌صورت 90° − 110° به جای 180° − 110° = 70°.",
                realLifeUse = "باز شدن لولای در یا ایجاد خط مستقیم با کنار هم قرار دادن دو نقاله.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "lat_mc5",
                        prompt = "مکمل زاویهٔ 115° کدام است؟",
                        mathExpression = "180° − 115°",
                        options = listOf("65°", "75°", "55°", "25°"),
                        correctOptionIndex = 0,
                        explanation = "180° − 115° = 65°."
                    )
                )
            ),
            LessonItem(
                id = "lat_l6",
                title = "۶. خطوط موازی و خط مورب",
                explanation = "وقتی یک خط مورب دو خط موازی را قطع می‌کند، هشت زاویه ساخته می‌شود که همهٔ زاویه‌های تند با هم برابرند و همهٔ زاویه‌های باز با هم برابرند. هر زاویهٔ تند مکمل هر زاویهٔ باز است.",
                formula = "متناظر = برابر  |  متبادل داخلی = برابر  |  هم‌طرف: مجموع 180°",
                visual = VisualSpec.ParallelTransversalSpec(acuteDegrees = 55, label = "خطوط موازی و مورب: زاویه 55° و 125°"),
                keyPoint = "زاویه‌های هم‌نام در جایگاه مشابه روی دو خط موازی «متناظر» و با هم برابرند.",
                gradeLabel = "هشتم",
                commonMistake = "برابر فرض کردن دو زاویهٔ داخلی هم‌طرف به جای جمع آن‌ها برابر 180°.",
                realLifeUse = "خط‌کشی خیابان‌ها، ریل راه‌آهن و پله‌های نردبان.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "lat_mc6",
                        prompt = "در دو خط موازی و مورب، اگر یک زاویهٔ تند 65° باشد، هر زاویهٔ باز چند درجه است؟",
                        mathExpression = "180° − 65°",
                        options = listOf("115°", "65°", "25°", "125°"),
                        correctOptionIndex = 0,
                        explanation = "زاویهٔ تند و باز مکمل هم هستند: 180° − 65° = 115°."
                    )
                )
            ),
            LessonItem(
                id = "lat_l7",
                title = "۷. طبقه‌بندی مثلث‌ها بر اساس ضلع‌ها",
                explanation = "مثلثی که سه ضلع برابر دارد «متساوی‌الاضلاع»، دو ضلع برابر دارد «متساوی‌الساقین» و سه ضلع نابرابر دارد «مختلف‌الاضلاع» نامیده می‌شود.",
                formula = "متساوی‌الاضلاع: a = b = c  |  هر زاویه = 60°",
                visual = VisualSpec.TriangleDiagramSpec(60, 60, 60, label = "مثلث متساوی‌الاضلاع (سه ضلع و سه زاویه برابر)"),
                keyPoint = "هر مثلث متساوی‌الاضلاع نوع خاصی از مثلث متساوی‌الساقین است.",
                gradeLabel = "چهارم تا ششم",
                commonMistake = "فکر کردن اینکه طول ضلع‌ها اندازهٔ زاویهٔ 60° مثلث متساوی‌الاضلاع را عوض می‌کند.",
                realLifeUse = "تابلوهای هشدار ترافیکی و خرپاهای پل‌های فلزی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "lat_mc7",
                        prompt = "مثلثی با ضلع‌های 7، 7 و 10 سانتی‌متر چه نام دارد؟",
                        options = listOf("متساوی‌الساقین", "متساوی‌الاضلاع", "مختلف‌الاضلاع", "نیم‌صفحه"),
                        correctOptionIndex = 0,
                        explanation = "چون دقیقاً دو ضلع با هم برابرند، متساوی‌الساقین است."
                    )
                )
            ),
            LessonItem(
                id = "lat_l8",
                title = "۸. طبقه‌بندی مثلث‌ها بر اساس زاویه‌ها",
                explanation = "اگر هر سه زاویهٔ مثلث تند باشد «حاده‌الزاویه»، اگر یک زاویهٔ 90° داشته باشد «قائم‌الزاویه» و اگر یک زاویهٔ باز داشته باشد «منفرجه‌الزاویه» است.",
                formula = "راست = 90°  |  حاده: همه < 90°  |  منفرجه: یکی > 90°",
                visual = VisualSpec.TriangleDiagramSpec(40, 30, 110, label = "مثلث منفرجه‌الزاویه با یک زاویه 110°"),
                keyPoint = "یک مثلث حداکثر می‌تواند یک زاویهٔ راست یا یک زاویهٔ باز داشته باشد.",
                gradeLabel = "پنجم و ششم",
                commonMistake = "نام‌گذاری مثلثی با زاویه‌های 30° و 40° به‌عنوان حاده‌الزاویه بدون محاسبهٔ زاویهٔ سوم (110°).",
                realLifeUse = "گونیا و اسکلت مثلثی سقف‌های شیروانی.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "lat_mc8",
                        prompt = "مثلثی با دو زاویهٔ 35° و 55° چه نوع مثلثی است؟",
                        mathExpression = "180° − (35° + 55°) = 90°",
                        options = listOf("قائم‌الزاویه", "حاده‌الزاویه", "منفرجه‌الزاویه", "متساوی‌الاضلاع"),
                        correctOptionIndex = 0,
                        explanation = "زاویهٔ سوم دقیقاً 90° می‌شود، پس مثلث قائم‌الزاویه است."
                    )
                )
            ),
            LessonItem(
                id = "lat_l9",
                title = "۹. مجموع زوایای داخلی مثلث",
                explanation = "در هر مثلثی (کوچک یا بزرگ، تند یا باز)، مجموع سه زاویهٔ داخلی همیشه دقیقاً برابر 180° است. با دانستن دو زاویه، زاویهٔ سوم فوراً به دست می‌آید.",
                formula = "∠A + ∠B + ∠C = 180°",
                visual = VisualSpec.TriangleDiagramSpec(50, 70, 60, label = "50° + 70° + 60° = 180°"),
                keyPoint = "در مثلث قائم‌الزاویه مجموع دو زاویهٔ حاده همیشه برابر 90° است.",
                gradeLabel = "پنجم تا هفتم",
                commonMistake = "کم کردن مجموع دو زاویه از 360° به جای 180°.",
                realLifeUse = "مثلث‌بندی در نقشه‌برداری و طراحی معماری.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "lat_mc9",
                        prompt = "دو زاویهٔ مثلثی 48° و 72° هستند. زاویهٔ سوم چند درجه است؟",
                        mathExpression = "180° − (48° + 72°)",
                        options = listOf("60°", "70°", "50°", "80°"),
                        correctOptionIndex = 0,
                        explanation = "48 + 72 = 120 و 180 − 120 = 60°."
                    )
                )
            ),
            LessonItem(
                id = "lat_l10",
                title = "۱۰. زاویه‌ها در مثلث متساوی‌الساقین",
                explanation = "در مثلث متساوی‌الساقین، دو زاویهٔ روبه‌رو به ساق‌های برابر (زاویه‌های قاعده) با هم مساوی‌اند. اگر زاویهٔ رأس داده شود، دو زاویهٔ قاعده از تقسیم باقیمانده بر 2 به دست می‌آیند.",
                formula = "زاویهٔ قاعده = {frac:180° − زاویهٔ رأس|2}",
                visual = VisualSpec.TriangleDiagramSpec(70, 40, 70, label = "متساوی‌الساقین: دو زاویه قاعده برابر 70°"),
                keyPoint = "اگر زاویهٔ رأس 60° باشد، هر دو زاویهٔ قاعده هم 60° می‌شوند (متساوی‌الاضلاع).",
                gradeLabel = "هفتم و هشتم",
                commonMistake = "کم کردن زاویهٔ قاعده فقط یک بار از 180° به جای ضرب کردن آن در 2.",
                realLifeUse = "چتر، بادبادک و پاهای یک سه‌پایهٔ دوربین.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "lat_mc10",
                        prompt = "اگر زاویهٔ رأس مثلث متساوی‌الساقین 80° باشد، هر زاویهٔ قاعده چند درجه است؟",
                        mathExpression = "{frac:180° − 80°|2}",
                        options = listOf("50°", "100°", "40°", "60°"),
                        correctOptionIndex = 0,
                        explanation = "(180° − 80°) ÷ 2 = 100° ÷ 2 = 50°."
                    )
                )
            ),
            LessonItem(
                id = "lat_l11",
                title = "۱۱. زاویهٔ خارجی مثلث",
                explanation = "با امتداد دادن یکی از ضلع‌های مثلث، زاویه‌ای در بیرون ساخته می‌شود که «زاویهٔ خارجی» نام دارد و برابر با مجموع دو زاویهٔ داخلی غیرمجاور به آن است.",
                formula = "∠خارجی = ∠A + ∠B",
                visual = VisualSpec.TriangleDiagramSpec(50, 60, 70, showExterior = true, label = "زاویه خارجی برابر 50° + 60° = 110°"),
                keyPoint = "زاویهٔ خارجی همواره از هر کدام از دو زاویهٔ داخلی غیرمجاورش بزرگ‌تر است.",
                gradeLabel = "هشتم",
                commonMistake = "جمع زدن زاویهٔ داخلی مجاور با یکی از زاویه‌های دیگر برای یافتن زاویهٔ خارجی.",
                realLifeUse = "محاسبهٔ زاویهٔ گردش مسیر در نقشه‌های هندسی و رباتیک.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "lat_mc11",
                        prompt = "دو زاویهٔ داخلی غیرمجاور مثلثی 45° و 65° هستند. زاویهٔ خارجی چند درجه است؟",
                        mathExpression = "45° + 65°",
                        options = listOf("110°", "70°", "100°", "120°"),
                        correctOptionIndex = 0,
                        explanation = "زاویهٔ خارجی برابر 45° + 65° = 110° است."
                    )
                )
            ),
            LessonItem(
                id = "lat_l12",
                title = "۱۲. نامساوی مثلثی (شرط تشکیل مثلث)",
                explanation = "سه پاره‌خط زمانی می‌توانند یک مثلث بسازند که مجموع طول هر دو ضلع از ضلع سوم اکیداً بزرگ‌تر باشد. کافی است مجموع دو ضلع کوچک‌تر را با بزرگ‌ترین ضلع مقایسه کنیم.",
                formula = "a + b > c  (c بزرگ‌ترین ضلع است)",
                visual = VisualSpec.TriangleDiagramSpec(55, 65, 60, label = "شرط تشکیل مثلث: جمع دو ضلع کوچک‌تر > ضلع بزرگ‌تر"),
                keyPoint = "اگر a + b = c باشد، سه پاره‌خط روی یک خط راست می‌افتند و مثلث ساخته نمی‌شود.",
                gradeLabel = "هشتم",
                commonMistake = "قبول کردن اعدادی مثل 2، 3 و 5 به‌عنوان ضلع‌های مثلث؛ چون 2 + 3 = 5 نه بزرگ‌تر.",
                realLifeUse = "یافتن کوتاه‌ترین مسیر (مستقیم) در مقایسه با مسیر شکسته.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "lat_mc12",
                        prompt = "با کدام سه عدد می‌توان یک مثلث ساخت؟",
                        options = listOf("4 ، 5 ، 7", "2 ، 3 ، 6", "3 ، 4 ، 7", "1 ، 2 ، 4"),
                        correctOptionIndex = 0,
                        explanation = "در 4، 5، 7 داریم 4 + 5 = 9 > 7، پس مثلث تشکیل می‌شود."
                    )
                )
            ),
            LessonItem(
                id = "lat_l13",
                title = "۱۳. آشنایی با رابطهٔ فیثاغورس",
                explanation = "در هر مثلث قائم‌الزاویه، ضلع روبه‌رو به زاویهٔ راست «وتر» و بلندترین ضلع است. مربع طول وتر برابر با مجموع مربع طول دو ضلع زاویهٔ راست است.",
                formula = "{pow:a|2} + {pow:b|2} = {pow:c|2}  ⇒  c = {sqrt:{pow:a|2} + {pow:b|2}}",
                visual = VisualSpec.RightTrianglePythagorasSpec(legA = 3, legB = 4, hypLabel = "5", label = "مثلث طلایی 3، 4، 5"),
                keyPoint = "سه‌تایی‌های معروف: (3, 4, 5)، (6, 8, 10)، (5, 12, 13) و (9, 12, 15).",
                gradeLabel = "هشتم",
                commonMistake = "جمع کردن مستقیم طول دو ضلع (3 + 4 = 7) به جای جمع مربع‌های آن‌ها (9 + 16 = 25).",
                realLifeUse = "یافتن طول نردبان، قطر صفحه‌نمایش و فاصلهٔ مستقیم دو نقطه.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "lat_mc13",
                        prompt = "اگر دو ضلع زاویهٔ راست مثلثی 6 و 8 باشند، طول وتر چند است؟",
                        mathExpression = "{sqrt:{pow:6|2} + {pow:8|2}}",
                        options = listOf("10", "14", "12", "9"),
                        correctOptionIndex = 0,
                        explanation = "36 + 64 = 100 و جذر 100 برابر 10 است."
                    )
                )
            ),
            LessonItem(
                id = "lat_l14",
                title = "۱۴. حل معادله با روابط زاویه‌ها",
                explanation = "با ترکیب هندسه و جبر می‌توانیم زاویه‌های مجهول را بیابیم. مثلاً اگر دو زاویه با نسبت 2x و x مکمل هم باشند، معادلهٔ 3x = 180° را حل می‌کنیم.",
                formula = "2x + x = 180°  ⇒  3x = 180°  ⇒  x = 60°",
                visual = VisualSpec.AngleDiagramSpec(degrees = 120, label = "2x = 120° و x = 60° (مکمل)"),
                keyPoint = "همیشه پس از یافتن x بررسی کنید سؤال مقدار x را خواسته یا اندازهٔ زاویهٔ کامل را.",
                gradeLabel = "هشتم و نهم",
                commonMistake = "توقف روی جواب x = 60° وقتی سؤال مقدار زاویهٔ 2x = 120° را پرسیده است.",
                realLifeUse = "تقسیم زاویه‌ای یک دایره یا قطعهٔ چوب برای ساخت سازه‌های متقارن.",
                miniChecks = listOf(
                    LessonMiniCheck(
                        id = "lat_mc14",
                        prompt = "اگر دو زاویه با اندازه‌های x و 2x متمم هم باشند، زاویهٔ کوچک‌تر چند درجه است؟",
                        mathExpression = "x + 2x = 90°",
                        options = listOf("30°", "60°", "45°", "20°"),
                        correctOptionIndex = 0,
                        explanation = "3x = 90° ⇒ x = 30°."
                    )
                )
            )
        ),
        workedExamples = listOf(
            WorkedExample(
                id = "lat_e1",
                title = "متمم و مکمل یک زاویه",
                problem = "متمم و مکمل زاویهٔ 35° را محاسبه کنید.",
                steps = listOf(
                    "متمم: 90° − 35° = 55°.",
                    "مکمل: 180° − 35° = 145°."
                ),
                finalAnswer = "متمم 55° و مکمل 145°"
            ),
            WorkedExample(
                id = "lat_e2",
                title = "زاویهٔ سوم و نوع مثلث",
                problem = "اگر دو زاویهٔ مثلثی 48° و 72° باشند، زاویهٔ سوم و نوع مثلث چیست؟",
                steps = listOf(
                    "∠C = 180° − (48° + 72°) = 180° − 120° = 60°.",
                    "هر سه زاویه کمتر از 90° هستند، پس مثلث حاده‌الزاویه است."
                ),
                finalAnswer = "60° (حاده‌الزاویه)",
                visual = VisualSpec.TriangleDiagramSpec(48, 72, 60)
            ),
            WorkedExample(
                id = "lat_e3",
                title = "زاویهٔ خارجی مثلث",
                problem = "دو زاویهٔ داخلی غیرمجاور مثلثی 50° و 65° هستند. زاویهٔ خارجی چند درجه است؟",
                steps = listOf(
                    "زاویهٔ خارجی = مجموع دو زاویهٔ داخلی غیرمجاور.",
                    "50° + 65° = 115°."
                ),
                finalAnswer = "115°",
                visual = VisualSpec.TriangleDiagramSpec(50, 65, 65, showExterior = true)
            ),
            WorkedExample(
                id = "lat_e4",
                title = "خطوط موازی و مورب",
                problem = "در دو خط موازی و خط مورب، یک زاویه 62° است. زاویهٔ داخلی هم‌طرف آن چند درجه است؟",
                steps = listOf(
                    "دو زاویهٔ داخلی هم‌طرف مکمل یکدیگرند.",
                    "180° − 62° = 118°."
                ),
                finalAnswer = "118°",
                visual = VisualSpec.ParallelTransversalSpec(62)
            ),
            WorkedExample(
                id = "lat_e5",
                title = "مثلث متساوی‌الساقین",
                problem = "اگر زاویهٔ رأس مثلث متساوی‌الساقین 44° باشد، هر زاویهٔ قاعده چند درجه است؟",
                steps = listOf(
                    "مجموع دو زاویهٔ قاعده: 180° − 44° = 136°.",
                    "هر زاویهٔ قاعده: 136° ÷ 2 = 68°."
                ),
                finalAnswer = "68°"
            ),
            WorkedExample(
                id = "lat_e6",
                title = "تشخیص تشکیل مثلث",
                problem = "آیا با ضلع‌های 5، 8 و 12 می‌توان مثلث ساخت؟",
                steps = listOf(
                    "دو ضلع کوچک‌تر 5 و 8 هستند.",
                    "5 + 8 = 13 و چون 13 > 12 است، بله، مثلث ساخته می‌شود."
                ),
                finalAnswer = "بله، ممکن است"
            ),
            WorkedExample(
                id = "lat_e7",
                title = "محاسبهٔ وتر با فیثاغورس",
                problem = "در مثلث قائم‌الزاویه با ضلع‌های 5 و 12، طول وتر چند است؟",
                steps = listOf(
                    "{pow:c|2} = {pow:5|2} + {pow:12|2} = 25 + 144 = 169.",
                    "c = {sqrt:169} = 13."
                ),
                finalAnswer = "13",
                visual = VisualSpec.RightTrianglePythagorasSpec(5, 12, "13")
            ),
            WorkedExample(
                id = "lat_e8",
                title = "یافتن ضلع قائم از روی وتر",
                problem = "وتر مثلث قائم‌الزاویه 10 و یک ضلع قائم آن 6 است. ضلع دیگر چند است؟",
                steps = listOf(
                    "{pow:a|2} = {pow:10|2} − {pow:6|2} = 100 − 36 = 64.",
                    "a = {sqrt:64} = 8."
                ),
                finalAnswer = "8"
            )
        ),
        questions = emptyList()
    )
}
