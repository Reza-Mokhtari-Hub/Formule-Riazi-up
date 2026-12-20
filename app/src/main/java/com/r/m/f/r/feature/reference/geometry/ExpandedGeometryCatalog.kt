package com.r.m.f.r.feature.reference.geometry

import com.r.m.f.r.core.math.ExplorerShapeId
import com.r.m.f.r.core.theme.CategorySwatches
import com.r.m.f.r.core.theme.TonalSwatch

enum class GeometryGroup(val titleFa: String) {
    TRIANGLES("مثلث‌ها و فیثاغورس"),
    QUADRILATERALS("چهارضلعی‌ها"),
    POLYGONS("چندضلعی‌ها"),
    CIRCLES("دایره، کمان و قطاع"),
    SOLIDS_3D("اجسام سه‌بعدی"),
    COMPOSITE("شکل‌های مرکب")
}

data class RichGeometryFormula(
    val labelFa: String,
    val persianFormula: String,
    val symbolicFormula: String,
    val unitTag: String,
    val swatch: TonalSwatch = CategorySwatches.Rose
)

data class RichGeometryShapeSpec(
    val id: String,
    val nameFa: String,
    val nameEn: String,
    val group: GeometryGroup,
    val isThreeDimensional: Boolean,
    val dimensionLabel: String,
    val swatch: TonalSwatch,
    val definitionFa: String,
    val propertiesFa: List<String>,
    val legendItems: List<Pair<String, String>>,
    val formulas: List<RichGeometryFormula>,
    val solvedExampleFa: String,
    val commonMistakeFa: String,
    val extraNoteFa: String? = null,
    val explorerShapeId: ExplorerShapeId? = null
)

object ExpandedGeometryCatalog {

    val allShapes: List<RichGeometryShapeSpec> = listOf(
        // ==================== 1. TRIANGLES ====================
        RichGeometryShapeSpec(
            id = "triangle_general",
            nameFa = "مثلث (حالت کلی)",
            nameEn = "Triangle",
            group = GeometryGroup.TRIANGLES,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Plum,
            definitionFa = "بسته‌ترین چندضلعی با ۳ ضلع، ۳ رأس و ۳ زاویه که مجموع زوایای داخلی آن همیشه ۱۸۰ درجه است.",
            propertiesFa = listOf(
                "مجموع هر دو ضلع باید از ضلع سوم بزرگ‌تر باشد (نامساوی مثلثی: a + b > c).",
                "زاویه خارجی هر رأس برابر مجموع دو زاویه داخلی غیرمجاور است."
            ),
            legendItems = listOf("a, b, c" to "سه ضلع", "b" to "قاعده", "h" to "ارتفاع عمود بر قاعده"),
            formulas = listOf(
                RichGeometryFormula("محیط", "مجموع سه ضلع", "P = a + b + c", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت", "(قاعده × ارتفاع) ÷ 2", "A = (b × h) / 2", "سطح (cm²)", CategorySwatches.Teal)
            ),
            solvedExampleFa = "مثلثی با قاعده 10 cm و ارتفاع 6 cm و اضلاع 7 و 8 و 10: محیط = 7 + 8 + 10 = 25 cm و مساحت = (10 × 6) ÷ 2 = 30 cm².",
            commonMistakeFa = "فراموش کردن تقسیم بر ۲ در مساحت مثلث یا ضرب کردن ضلع مایل به‌جای ارتفاع عمود.",
            explorerShapeId = ExplorerShapeId.TRIANGLE_BASE_HEIGHT
        ),
        RichGeometryShapeSpec(
            id = "triangle_equilateral",
            nameFa = "مثلث متساوی‌الاضلاع",
            nameEn = "Equilateral Triangle",
            group = GeometryGroup.TRIANGLES,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Plum,
            definitionFa = "مثلثی که هر سه ضلع آن برابر و هر سه زاویه داخلی آن دقیقاً ۶۰ درجه است.",
            propertiesFa = listOf(
                "۳ محور تقارن دارد.",
                "ارتفاع، میانه و نیم‌ساز بر هم منطبق‌اند."
            ),
            legendItems = listOf("a" to "طول ضلع", "h" to "ارتفاع = (a√3)/2"),
            formulas = listOf(
                RichGeometryFormula("محیط", "3 × ضلع", "P = 3 × a", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("ارتفاع (نهم)", "(√3 ÷ 2) × ضلع", "h = (a × √3) / 2", "طول (cm)", CategorySwatches.Amber),
                RichGeometryFormula("مساحت دقیق", "(√3 ÷ 4) × ضلع²", "A = (a² × √3) / 4", "سطح (cm²)", CategorySwatches.Teal)
            ),
            solvedExampleFa = "با ضلع a = 6 cm: محیط = 18 cm، ارتفاع = 3√3 ≈ 5.2 cm و مساحت = 9√3 ≈ 15.59 cm².",
            commonMistakeFa = "استفاده از فرمول a² بدون ضریب √3/4."
        ),
        RichGeometryShapeSpec(
            id = "triangle_isosceles",
            nameFa = "مثلث متساوی‌الساقین",
            nameEn = "Isosceles Triangle",
            group = GeometryGroup.TRIANGLES,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Plum,
            definitionFa = "مثلثی که حداقل دو ضلع مساوی (ساق‌ها) و دو زاویه برابر در پای قاعده دارد.",
            propertiesFa = listOf(
                "ارتفاع وارد بر قاعده، قاعده را نصف می‌کند و نیم‌ساز زاویه رأس است.",
                "حداقل ۱ محور تقارن دارد."
            ),
            legendItems = listOf("a" to "ساق مساوی", "b" to "قاعده", "h" to "ارتفاع بر قاعده"),
            formulas = listOf(
                RichGeometryFormula("محیط", "2 × ساق + قاعده", "P = 2a + b", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("ارتفاع با فیثاغورس", "√(ساق² − نصف‌قاعده²)", "h = √(a² − (b/2)²)", "طول (cm)", CategorySwatches.Amber),
                RichGeometryFormula("مساحت", "(قاعده × ارتفاع) ÷ 2", "A = (b × h) / 2", "سطح (cm²)", CategorySwatches.Teal)
            ),
            solvedExampleFa = "ساق 5 cm و قاعده 6 cm: نصف قاعده 3 cm است، پس با فیثاغورس h = √(5² − 3²) = 4 cm و مساحت = (6 × 4)/2 = 12 cm².",
            commonMistakeFa = "نوشتن a² − b² به‌جای کم کردن (b/2)²."
        ),
        RichGeometryShapeSpec(
            id = "triangle_right",
            nameFa = "مثلث قائم‌الزاویه و فیثاغورس",
            nameEn = "Right Triangle",
            group = GeometryGroup.TRIANGLES,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Rose,
            definitionFa = "مثلثی که یک زاویه ۹۰ درجه دارد؛ بلندترین ضلعِ روبه‌روی زاویه ۹۰° «وتر» نام دارد.",
            propertiesFa = listOf(
                "رابطه فیثاغورس: مربع وتر برابر مجموع مربعات دو ضلع قائمه است.",
                "دو ضلع قائمه بر هم عمودند و مستقیماً قاعده و ارتفاع محسوب می‌شوند."
            ),
            legendItems = listOf("a, b" to "دو ضلع قائمه", "c" to "وتر (روبه‌روی 90°)"),
            formulas = listOf(
                RichGeometryFormula("قضیه فیثاغورس", "وتر² = قائمه اول² + قائمه دوم²", "c² = a² + b²  ⇒  c = √(a² + b²)", "طول (cm)", CategorySwatches.Amber),
                RichGeometryFormula("محیط", "مجموع دو قائمه و وتر", "P = a + b + c", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت", "نصف حاصل‌ضرب دو ضلع قائمه", "A = (a × b) / 2", "سطح (cm²)", CategorySwatches.Teal)
            ),
            solvedExampleFa = "اگر دو ضلع قائمه 6 cm و 8 cm باشند: وتر c = √(36 + 64) = 10 cm، محیط = 24 cm و مساحت = (6 × 8)/2 = 24 cm².",
            commonMistakeFa = "پیدا کردن ضلع قائمه با جمع کردن c² + a² به‌جای تفریق c² − a².",
            explorerShapeId = ExplorerShapeId.RIGHT_TRIANGLE
        ),
        RichGeometryShapeSpec(
            id = "triangle_heron",
            nameFa = "فرمول هرون (مثلث با سه ضلع — تکمیلی)",
            nameEn = "Heron's Formula (Supplementary)",
            group = GeometryGroup.TRIANGLES,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی (تکمیلی)",
            swatch = CategorySwatches.Teal,
            definitionFa = "روشی تکمیلی برای به دست آوردن مساحت هر مثلث وقتی فقط طول سه ضلع مشخص باشد و ارتفاع نداشته باشیم.",
            propertiesFa = listOf(
                "ابتدا شرط تشکیل مثلث (a + b > c و ...) بررسی می‌شود.",
                "s برابر نصف محیط مثلث است."
            ),
            legendItems = listOf("a, b, c" to "سه ضلع", "s" to "نصف محیط = (a+b+c)/2"),
            formulas = listOf(
                RichGeometryFormula("نصف محیط", "(a + b + c) ÷ 2", "s = (a + b + c) / 2", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت هرون", "جذر s(s−a)(s−b)(s−c)", "A = √(s(s − a)(s − b)(s − c))", "سطح (cm²)", CategorySwatches.Teal)
            ),
            solvedExampleFa = "اضلاع 13، 14، 15 cm: محیط = 42 پس s = 21. مساحت = √(21 × 8 × 7 × 6) = √7056 = 84 cm².",
            commonMistakeFa = "قرار دادن کل محیط (2s) به‌جای نصف محیط (s) داخل فرمول.",
            extraNoteFa = "این مبحث به‌صورت تکمیلی و فراتر از کتاب درسی عادی برای دانش‌آموزان علاقه‌مند ارائه شده است.",
            explorerShapeId = ExplorerShapeId.TRIANGLE_THREE_SIDES
        ),

        // ==================== 2. QUADRILATERALS ====================
        RichGeometryShapeSpec(
            id = "square",
            nameFa = "مربع",
            nameEn = "Square",
            group = GeometryGroup.QUADRILATERALS,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Amber,
            definitionFa = "چهارضلعی منتظم با ۴ ضلع مساوی و ۴ زاویه قائمه (۹۰°).",
            propertiesFa = listOf(
                "قطرها مساوی، عمود بر هم و منصف یکدیگرند.",
                "هر مربع هم یک مستطیل است و هم یک لوزی؛ ۴ محور تقارن دارد."
            ),
            legendItems = listOf("a" to "ضلع مربع", "d" to "قطر = a√2"),
            formulas = listOf(
                RichGeometryFormula("محیط", "4 × ضلع", "P = 4 × a", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت (با ضلع)", "ضلع × ضلع", "A = a²", "سطح (cm²)", CategorySwatches.Teal),
                RichGeometryFormula("مساحت (با قطر)", "قطر² ÷ 2", "A = d² / 2", "سطح (cm²)", CategorySwatches.Plum)
            ),
            solvedExampleFa = "اگر قطر مربع 10 cm باشد: مساحت = 10² ÷ 2 = 50 cm². اگر ضلع 7 cm باشد: محیط 28 cm و مساحت 49 cm².",
            commonMistakeFa = "اشتباه گرفتن محیط مربع (4a) با مساحت (a²).",
            explorerShapeId = ExplorerShapeId.SQUARE
        ),
        RichGeometryShapeSpec(
            id = "rectangle",
            nameFa = "مستطیل",
            nameEn = "Rectangle",
            group = GeometryGroup.QUADRILATERALS,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Amber,
            definitionFa = "چهارضلعی با ۴ زاویه ۹۰ درجه که اضلاع روبه‌رو در آن مساوی و موازی هستند.",
            propertiesFa = listOf(
                "قطرها با هم برابرند و یکدیگر را نصف می‌کنند (اما عموماً بر هم عمود نیستند).",
                "۲ محور تقارن دارد."
            ),
            legendItems = listOf("l" to "طول", "w" to "عرض", "d" to "قطر = √(l² + w²)"),
            formulas = listOf(
                RichGeometryFormula("محیط", "2 × (طول + عرض)", "P = 2(l + w)", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت", "طول × عرض", "A = l × w", "سطح (cm²)", CategorySwatches.Teal),
                RichGeometryFormula("قطر (نهم)", "√(طول² + عرض²)", "d = √(l² + w²)", "طول (cm)", CategorySwatches.Amber)
            ),
            solvedExampleFa = "طول 9 cm و عرض 4 cm: محیط = 2×(9+4) = 26 cm و مساحت = 9×4 = 36 cm².",
            commonMistakeFa = "حساب کردن (طول + عرض) بدون ضرب در ۲ برای محیط.",
            explorerShapeId = ExplorerShapeId.RECTANGLE
        ),
        RichGeometryShapeSpec(
            id = "parallelogram",
            nameFa = "متوازی‌الاضلاع",
            nameEn = "Parallelogram",
            group = GeometryGroup.QUADRILATERALS,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Teal,
            definitionFa = "چهارضلعی که هر دو جفت ضلع روبه‌رو در آن با هم موازی و مساوی‌اند.",
            propertiesFa = listOf(
                "زاویه‌های روبه‌رو مساوی و زاویه‌های مجاور مکمل (مجموع ۱۸۰°) هستند.",
                "قطرها یکدیگر را نصف می‌کنند؛ در حالت کلی محور تقارن ندارد."
            ),
            legendItems = listOf("b" to "قاعده", "a" to "ضلع مجاور (مایل)", "h" to "ارتفاع عمود"),
            formulas = listOf(
                RichGeometryFormula("محیط", "2 × (قاعده + ضلع مایل)", "P = 2(a + b)", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت", "قاعده × ارتفاع عمود", "A = b × h", "سطح (cm²)", CategorySwatches.Teal)
            ),
            solvedExampleFa = "قاعده 12 cm، ضلع مایل 7 cm و ارتفاع عمود 5 cm: محیط = 2×(12+7) = 38 cm و مساحت = 12×5 = 60 cm².",
            commonMistakeFa = "ضرب کردن قاعده در ضلع مایل به‌جای ارتفاع عمود!",
            explorerShapeId = ExplorerShapeId.PARALLELOGRAM
        ),
        RichGeometryShapeSpec(
            id = "rhombus",
            nameFa = "لوزی",
            nameEn = "Rhombus",
            group = GeometryGroup.QUADRILATERALS,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Coral,
            definitionFa = "متوازی‌الاضلاعی که هر چهار ضلع آن هم‌اندازه باشند.",
            propertiesFa = listOf(
                "قطرها بر هم عمودند، یکدیگر را نصف می‌کنند و نیم‌ساز زوایا هستند.",
                "۲ محور تقارن (در امتداد قطرها) دارد."
            ),
            legendItems = listOf("a" to "ضلع", "D" to "قطر بزرگ", "d" to "قطر کوچک", "h" to "ارتفاع"),
            formulas = listOf(
                RichGeometryFormula("محیط", "4 × ضلع", "P = 4 × a", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت با قطرها", "(قطر بزرگ × قطر کوچک) ÷ 2", "A = (D × d) / 2", "سطح (cm²)", CategorySwatches.Teal),
                RichGeometryFormula("مساحت با قاعده و ارتفاع", "ضلع × ارتفاع", "A = a × h", "سطح (cm²)", CategorySwatches.Amber)
            ),
            solvedExampleFa = "لوزی با قطرهای 12 cm و 16 cm: مساحت = (16×12)/2 = 96 cm². با فیثاغورس هر ضلع = √(8²+6²) = 10 cm پس محیط = 40 cm.",
            commonMistakeFa = "فراموش کردن تقسیم بر ۲ در فرمول قطر بزرگ × قطر کوچک.",
            explorerShapeId = ExplorerShapeId.RHOMBUS_DIAGONALS
        ),
        RichGeometryShapeSpec(
            id = "trapezoid",
            nameFa = "ذوزنقه (معمولی، متساوی‌الساقین، قائم‌الزاویه)",
            nameEn = "Trapezoid",
            group = GeometryGroup.QUADRILATERALS,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Plum,
            definitionFa = "چهارضلعی که حداقل یک جفت ضلع موازی (به نام قاعده‌های بزرگ و کوچک) داشته باشد.",
            propertiesFa = listOf(
                "در ذوزنقه متساوی‌الساقین دو ساق و دو قطر برابرند و ۱ محور تقارن دارد.",
                "در ذوزنقه قائم‌الزاویه یکی از ساق‌ها بر هر دو قاعده عمود است و نقش ارتفاع را دارد."
            ),
            legendItems = listOf("B" to "قاعده بزرگ", "b" to "قاعده کوچک", "h" to "ارتفاع", "c, d" to "ساق‌ها"),
            formulas = listOf(
                RichGeometryFormula("محیط", "مجموع چهار ضلع", "P = B + b + c + d", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت", "((قاعده بزرگ + قاعده کوچک) ÷ 2) × ارتفاع", "A = ((B + b) / 2) × h", "سطح (cm²)", CategorySwatches.Teal)
            ),
            solvedExampleFa = "قاعده‌ها 10 و 6 cm، ارتفاع 4 cm و دو ساق 5 و 5 cm: محیط = 26 cm و مساحت = ((10+6)/2)×4 = 32 cm².",
            commonMistakeFa = "فراموش کردن پرانتز (B + b) پیش از ضرب در ارتفاع.",
            explorerShapeId = ExplorerShapeId.TRAPEZOID
        ),
        RichGeometryShapeSpec(
            id = "kite",
            nameFa = "کایت (بادبادکی)",
            nameEn = "Kite",
            group = GeometryGroup.QUADRILATERALS,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Coral,
            definitionFa = "چهارضلعی محدبی با دو جفت ضلع مجاورِ هم‌اندازه که یک محور تقارن دارد.",
            propertiesFa = listOf(
                "قطرها بر هم عمود هستند و محور تقارن (قطر اصلی) قطر دیگر را نصف می‌کند.",
                "یک جفت زاویه روبه‌رو با هم مساوی‌اند."
            ),
            legendItems = listOf("a, b" to "دو جفت ضلع مجاور", "D, d" to "دو قطر عمود بر هم"),
            formulas = listOf(
                RichGeometryFormula("محیط", "2 × (ضلع کوتاه + ضلع بلند)", "P = 2(a + b)", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت", "(قطر اول × قطر دوم) ÷ 2", "A = (D × d) / 2", "سطح (cm²)", CategorySwatches.Teal)
            ),
            solvedExampleFa = "قطرها 10 cm و 6 cm، ضلع‌ها 4 cm و 7 cm: محیط = 22 cm و مساحت = (10×6)/2 = 30 cm².",
            commonMistakeFa = "اشتباه گرفتن کایت با متوازی‌الاضلاع (در کایت اضلاع مساوی مجاور هم‌اند نه روبه‌رو).",
            explorerShapeId = ExplorerShapeId.KITE
        ),

        // ==================== 3. POLYGONS ====================
        RichGeometryShapeSpec(
            id = "regular_polygon",
            nameFa = "چندضلعی‌های منتظم (پنج‌ضلعی تا nضلعی)",
            nameEn = "Regular Polygons (Pentagon .. n-gon)",
            group = GeometryGroup.POLYGONS,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Teal,
            definitionFa = "چندضلعی محدبی که تمام n ضلع و تمام n زاویه داخلی آن با هم برابر باشند (مثل پنج‌ضلعی، شش‌ضلعی، هشت‌ضلعی و ده‌ضلعی منتظم).",
            propertiesFa = listOf(
                "تعداد کل قطرهای هر n ضلعی برابر n(n − 3) ÷ 2 است.",
                "مجموع زوایای خارجی همیشه 360° است.",
                "n محور تقارن دارد."
            ),
            legendItems = listOf("n" to "تعداد اضلاع", "a" to "طول هر ضلع", "r_in" to "آپوتم (فاصله مرکز تا ضلع)"),
            formulas = listOf(
                RichGeometryFormula("محیط منتظم", "تعداد اضلاع × طول ضلع", "P = n × a", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت با آپوتم", "(محیط × آپوتم) ÷ 2", "A = (P × apothem) / 2", "سطح (cm²)", CategorySwatches.Teal),
                RichGeometryFormula("مجموع زوایای داخلی", "(n − 2) × 180°", "Σ = (n − 2) × 180°", "زاویه (°)", CategorySwatches.Amber)
            ),
            solvedExampleFa = "شش‌ضلعی منتظم با ضلع 4 cm: محیط = 24 cm، هر زاویه داخلی = 120°، تعداد قطرها = 6×3/2 = 9 و آپوتم = 2√3 ≈ 3.46 cm، مساحت ≈ 41.57 cm².",
            commonMistakeFa = "تقسیم نکردن فرمول قطرها بر ۲ یا فراموش کردن زاویه خارجی 360°/n.",
            explorerShapeId = ExplorerShapeId.REGULAR_POLYGON
        ),

        // ==================== 4. CIRCLES, ARCS & SECTORS ====================
        RichGeometryShapeSpec(
            id = "circle",
            nameFa = "دایره کامل",
            nameEn = "Circle",
            group = GeometryGroup.CIRCLES,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Rose,
            definitionFa = "مجموعه تمام نقاط صفحه که از یک نقطه ثابت (مرکز) فاصله یکسانی به اندازه شعاع r دارند.",
            propertiesFa = listOf(
                "قطر بزرگ‌ترین وتر دایره و برابر دو برابر شعاع است (d = 2r).",
                "عدد پی (π ≈ 3.14) نسبت ثابت محیط هر دایره به قطر آن است."
            ),
            legendItems = listOf("r" to "شعاع", "d" to "قطر = 2r", "π" to "≈ 3.14"),
            formulas = listOf(
                RichGeometryFormula("محیط دایره", "قطر × 3.14", "C = πd = 2πr", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت دایره", "شعاع × شعاع × 3.14", "A = πr²", "سطح (cm²)", CategorySwatches.Teal)
            ),
            solvedExampleFa = "دایره به شعاع 5 cm (π ≈ 3.14): قطر = 10 cm، محیط = 31.4 cm و مساحت = 3.14 × 25 = 78.5 cm².",
            commonMistakeFa = "ضرب کردن شعاع در ۲ به‌جای مجذور کردن (r²) در محاسبه مساحت!",
            explorerShapeId = ExplorerShapeId.CIRCLE
        ),
        RichGeometryShapeSpec(
            id = "semicircle",
            nameFa = "نیم‌دایره",
            nameEn = "Semicircle",
            group = GeometryGroup.CIRCLES,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Rose,
            definitionFa = "نصف یک دایره که از یک کمان ۱۸۰ درجه‌ای و یک قطر مستقیم در پایین تشکیل می‌شود.",
            propertiesFa = listOf(
                "طول کمان نصف محیط دایره است (πr)، اما محیط شکل بسته شامل قطر (2r) هم هست!"
            ),
            legendItems = listOf("r" to "شعاع", "d = 2r" to "قطر مستقیم پایین"),
            formulas = listOf(
                RichGeometryFormula("طول کمان", "شعاع × 3.14", "L_arc = πr", "طول (cm)", CategorySwatches.Amber),
                RichGeometryFormula("محیط شکل بسته", "کمان + قطر", "P = πr + 2r", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت", "نصف مساحت دایره", "A = (πr²) / 2", "سطح (cm²)", CategorySwatches.Teal)
            ),
            solvedExampleFa = "نیم‌دایره به شعاع 4 cm: کمان = 3.14 × 4 = 12.56 cm، محیط بسته = 12.56 + 8 = 20.56 cm، مساحت = 25.12 cm².",
            commonMistakeFa = "فراموش کردن جمع قطر (2r) در محاسبه محیط نیم‌دایره.",
            explorerShapeId = ExplorerShapeId.SEMICIRCLE
        ),
        RichGeometryShapeSpec(
            id = "quarter_circle",
            nameFa = "ربع‌دایره",
            nameEn = "Quarter Circle",
            group = GeometryGroup.CIRCLES,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Rose,
            definitionFa = "یک‌چهارم دایره با زاویه مرکزی ۹۰ درجه و دو ضلع شعاع عمود بر هم.",
            propertiesFa = listOf(
                "برای محیط شکل بسته، طول کمان (ربع محیط دایره) با دو شعاع (2r) جمع می‌شود."
            ),
            legendItems = listOf("r" to "دو شعاع عمود", "90°" to "زاویه مرکزی"),
            formulas = listOf(
                RichGeometryFormula("طول کمان", "(3.14 × r) ÷ 2", "L_arc = (πr) / 2", "طول (cm)", CategorySwatches.Amber),
                RichGeometryFormula("محیط بسته", "کمان + دو شعاع", "P = (πr / 2) + 2r", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت", "یک‌چهارم مساحت دایره", "A = (πr²) / 4", "سطح (cm²)", CategorySwatches.Teal)
            ),
            solvedExampleFa = "ربع‌دایره به شعاع 4 cm: کمان = 6.28 cm، محیط = 6.28 + 8 = 14.28 cm، مساحت = 12.56 cm².",
            commonMistakeFa = "نوشتن + r به‌جای + 2r در محیط ربع‌دایره.",
            explorerShapeId = ExplorerShapeId.QUARTER_CIRCLE
        ),
        RichGeometryShapeSpec(
            id = "sector_arc",
            nameFa = "قطاع و کمان دایره",
            nameEn = "Circular Sector & Arc",
            group = GeometryGroup.CIRCLES,
            isThreeDimensional = false,
            dimensionLabel = "دوبعدی",
            swatch = CategorySwatches.Coral,
            definitionFa = "برشی پیتزا‌مانند از دایره که بین دو شعاع و یک کمان با زاویه مرکزی θ درجه محصور است.",
            propertiesFa = listOf(
                "سهم کمان و مساحت قطاع دقیقاً برابر نسبت θ به 360° است."
            ),
            legendItems = listOf("r" to "شعاع", "θ°" to "زاویه مرکزی (درجه)"),
            formulas = listOf(
                RichGeometryFormula("طول کمان", "(زاویه ÷ 360) × محیط دایره", "L = (θ / 360) × 2πr", "طول (cm)", CategorySwatches.Amber),
                RichGeometryFormula("محیط قطاع بسته", "کمان + دو شعاع", "P = L + 2r", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت قطاع", "(زاویه ÷ 360) × مساحت دایره", "A = (θ / 360) × πr²", "سطح (cm²)", CategorySwatches.Teal)
            ),
            solvedExampleFa = "قطاع با شعاع 6 cm و زاویه 60° (یعنی 1/6 دایره): کمان = 2×3.14×6 / 6 = 6.28 cm، محیط = 18.28 cm و مساحت = 3.14×36 / 6 = 18.84 cm².",
            commonMistakeFa = "فراموش کردن دو شعاع در محیط قطاع بسته.",
            explorerShapeId = ExplorerShapeId.SECTOR
        ),

        // ==================== 5. 3D SOLIDS ====================
        RichGeometryShapeSpec(
            id = "cube",
            nameFa = "مکعب",
            nameEn = "Cube",
            group = GeometryGroup.SOLIDS_3D,
            isThreeDimensional = true,
            dimensionLabel = "سه‌بعدی",
            swatch = CategorySwatches.Teal,
            definitionFa = "منشور چهارضلعی منتظمی با ۶ وجه مربعی هم‌نهشت، ۱۲ یال برابر و ۸ رأس.",
            propertiesFa = listOf(
                "تمام اضلاع (یال‌ها) برابرند: طول = عرض = ارتفاع = a.",
                "۴ وجه جانبی و ۲ قاعده دارد."
            ),
            legendItems = listOf("a" to "طول یال مکعب"),
            formulas = listOf(
                RichGeometryFormula("مساحت جانبی", "4 × مربع یال", "S_lat = 4a²", "سطح (cm²)", CategorySwatches.Amber),
                RichGeometryFormula("مساحت کل", "6 × مربع یال", "S_total = 6a²", "سطح (cm²)", CategorySwatches.Rose),
                RichGeometryFormula("حجم مکعب", "یال × یال × یال", "V = a³", "حجم (cm³)", CategorySwatches.Plum)
            ),
            solvedExampleFa = "مکعب به یال 4 cm: مساحت جانبی = 64 cm²، مساحت کل = 96 cm² و حجم = 64 cm³.",
            commonMistakeFa = "اشتباه گرفتن واحد مساحت کل (cm²) و حجم (cm³) حتی وقتی عدد هر دو 216 (برای a=6) شود!",
            explorerShapeId = ExplorerShapeId.CUBE
        ),
        RichGeometryShapeSpec(
            id = "cuboid",
            nameFa = "مکعب‌مستطیل",
            nameEn = "Cuboid",
            group = GeometryGroup.SOLIDS_3D,
            isThreeDimensional = true,
            dimensionLabel = "سه‌بعدی",
            swatch = CategorySwatches.Teal,
            definitionFa = "منشوری با ۶ وجه مستطیلی که وجه‌های روبه‌رو در آن مساوی و موازی هستند.",
            propertiesFa = listOf(
                "۶ وجه، ۱۲ یال و ۸ رأس دارد.",
                "مساحت جانبی برابر محیط قاعده ضربدر ارتفاع است."
            ),
            legendItems = listOf("l" to "طول", "w" to "عرض", "h" to "ارتفاع"),
            formulas = listOf(
                RichGeometryFormula("مساحت جانبی", "محیط قاعده × ارتفاع", "S_lat = 2h(l + w)", "سطح (cm²)", CategorySwatches.Amber),
                RichGeometryFormula("مساحت کل", "2 × (طول×عرض + طول×ارتفاع + عرض×ارتفاع)", "S_total = 2(lw + lh + wh)", "سطح (cm²)", CategorySwatches.Rose),
                RichGeometryFormula("حجم", "طول × عرض × ارتفاع", "V = l × w × h", "حجم (cm³)", CategorySwatches.Plum)
            ),
            solvedExampleFa = "ابعاد 5، 3، 2 cm: جانبی = 2×2×(5+3) = 32 cm²، کل = 2(15+10+6) = 62 cm²، حجم = 30 cm³.",
            commonMistakeFa = "فراموش کردن ضرب در ۲ در مساحت کل.",
            explorerShapeId = ExplorerShapeId.CUBOID
        ),
        RichGeometryShapeSpec(
            id = "right_prism",
            nameFa = "منشور قائم (مثلثی / پنج‌ضلعی / ...)",
            nameEn = "Right Prism",
            group = GeometryGroup.SOLIDS_3D,
            isThreeDimensional = true,
            dimensionLabel = "سه‌بعدی",
            swatch = CategorySwatches.Amber,
            definitionFa = "جسمی با دو قاعده هم‌نهشت و موازی (مثلث یا هر چندضلعی) و وجه‌های جانبی مستطیلی عمود بر قاعده‌ها.",
            propertiesFa = listOf(
                "برای یک منشور nضلعی: تعداد وجه‌ها n+2، تعداد یال‌ها 3n و تعداد رأس‌ها 2n است.",
                "فرمول حجم و مساحت جانبی برای همه منشورهای قائم یکسان است."
            ),
            legendItems = listOf("A_base" to "مساحت یک قاعده", "P_base" to "محیط قاعده", "H" to "ارتفاع منشور"),
            formulas = listOf(
                RichGeometryFormula("مساحت جانبی", "محیط قاعده × ارتفاع منشور", "S_lat = P_base × H", "سطح (cm²)", CategorySwatches.Amber),
                RichGeometryFormula("مساحت کل", "مساحت جانبی + 2 × مساحت قاعده", "S_total = S_lat + 2·A_base", "سطح (cm²)", CategorySwatches.Rose),
                RichGeometryFormula("حجم منشور", "مساحت قاعده × ارتفاع منشور", "V = A_base × H", "حجم (cm³)", CategorySwatches.Plum)
            ),
            solvedExampleFa = "منشور مثلثی با قاعده مثلثِ مساحت 12 cm² و محیط 16 cm و ارتفاع منشور 10 cm: جانبی = 160 cm²، کل = 184 cm² و حجم = 120 cm³.",
            commonMistakeFa = "ضرب کردن فقط یک قاعده در مساحت کل به‌جای دو قاعده."
        ),
        RichGeometryShapeSpec(
            id = "cylinder",
            nameFa = "استوانه",
            nameEn = "Cylinder",
            group = GeometryGroup.SOLIDS_3D,
            isThreeDimensional = true,
            dimensionLabel = "سه‌بعدی",
            swatch = CategorySwatches.Rose,
            definitionFa = "جسمی با دو قاعده دایره‌ای موازی و هم‌اندازه و یک سطح جانبی خمیده.",
            propertiesFa = listOf(
                "اگر سطح جانبی استوانه را باز کنیم یک مستطیل به ابعاد (محیط دایره قاعده × ارتفاع) به دست می‌آید."
            ),
            legendItems = listOf("r" to "شعاع قاعده", "h" to "ارتفاع استوانه"),
            formulas = listOf(
                RichGeometryFormula("مساحت جانبی", "محیط قاعده × ارتفاع", "S_lat = 2πrh", "سطح (cm²)", CategorySwatches.Amber),
                RichGeometryFormula("مساحت کل", "جانبی + دو قاعده دایره‌ای", "S_total = 2πr(r + h)", "سطح (cm²)", CategorySwatches.Rose),
                RichGeometryFormula("حجم استوانه", "مساحت قاعده × ارتفاع", "V = πr²h", "حجم (cm³)", CategorySwatches.Plum)
            ),
            solvedExampleFa = "شعاع 3 cm و ارتفاع 10 cm (π ≈ 3.14): جانبی = 188.4 cm²، دو قاعده = 56.52 cm²، کل = 244.92 cm² و حجم = 282.6 cm³.",
            commonMistakeFa = "جمع زدن محیط × ارتفاع به‌عنوان حجم (حجم نیاز به r² دارد).",
            explorerShapeId = ExplorerShapeId.CYLINDER
        ),
        RichGeometryShapeSpec(
            id = "cone",
            nameFa = "مخروط",
            nameEn = "Cone",
            group = GeometryGroup.SOLIDS_3D,
            isThreeDimensional = true,
            dimensionLabel = "سه‌بعدی",
            swatch = CategorySwatches.Coral,
            definitionFa = "جسمی با یک قاعده دایره‌ای و یک رأس که سطح جانبی آن به صورت مخروطی به رأس متصل است.",
            propertiesFa = listOf(
                "رابطه فیثاغورس در مخروط: l² = r² + h² (که l یال مایل و h ارتفاع عمودی است).",
                "حجم مخروط دقیقاً یک‌سوم حجم استوانه هم‌قاعده و هم‌ارتفاع است."
            ),
            legendItems = listOf("r" to "شعاع قاعده", "h" to "ارتفاع عمودی", "l" to "مولد مایل √(r²+h²)"),
            formulas = listOf(
                RichGeometryFormula("مولد جانبی (l)", "√(شعاع² + ارتفاع²)", "l = √(r² + h²)", "طول (cm)", CategorySwatches.Amber),
                RichGeometryFormula("مساحت جانبی", "3.14 × شعاع × مولد", "S_lat = πrl", "سطح (cm²)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت کل", "جانبی + مساحت قاعده", "S_total = πr(r + l)", "سطح (cm²)", CategorySwatches.Teal),
                RichGeometryFormula("حجم مخروط", "یک‌سوم مساحت قاعده × ارتفاع", "V = (1/3)πr²h", "حجم (cm³)", CategorySwatches.Plum)
            ),
            solvedExampleFa = "مخروط با شعاع 3 cm و ارتفاع عمودی 4 cm: مولد l = √(3²+4²) = 5 cm، جانبی = 15π ≈ 47.1 cm²، کل = 24π ≈ 75.36 cm² و حجم = 12π ≈ 37.68 cm³.",
            commonMistakeFa = "فراموش کردن ضریب 1/3 در حجم مخروط یا اشتباه گرفتن h با l.",
            explorerShapeId = ExplorerShapeId.CONE
        ),
        RichGeometryShapeSpec(
            id = "sphere",
            nameFa = "کره",
            nameEn = "Sphere",
            group = GeometryGroup.SOLIDS_3D,
            isThreeDimensional = true,
            dimensionLabel = "سه‌بعدی",
            swatch = CategorySwatches.Rose,
            definitionFa = "مجموعه نقاط فضا که فاصله آن‌ها تا مرکز کره برابر شعاع r است؛ بدون وجه تخت، یال یا رأس.",
            propertiesFa = listOf(
                "هر مقطع کره با صفحه گذرنده از مرکز یک «دایره عظیمه» با همان شعاع r است.",
                "کره محیط خطی ندارد بلکه دارای «مساحت رویه» و «حجم» است."
            ),
            legendItems = listOf("r" to "شعاع کره", "π" to "≈ 3.14"),
            formulas = listOf(
                RichGeometryFormula("مساحت رویه کره", "4 × 3.14 × شعاع²", "S = 4πr²", "سطح (cm²)", CategorySwatches.Rose),
                RichGeometryFormula("حجم کره", "(4/3) × 3.14 × شعاع³", "V = (4/3)πr³", "حجم (cm³)", CategorySwatches.Plum)
            ),
            solvedExampleFa = "کره با شعاع 3 cm (π ≈ 3.14): مساحت رویه = 4×3.14×9 = 113.04 cm² و حجم = (4/3)×3.14×27 = 113.04 cm³.",
            commonMistakeFa = "نوشتن r² به‌جای r³ در حجم کره.",
            explorerShapeId = ExplorerShapeId.SPHERE
        ),
        RichGeometryShapeSpec(
            id = "hemisphere",
            nameFa = "نیم‌کره (سطح خمیده در مقابل مساحت کل)",
            nameEn = "Hemisphere",
            group = GeometryGroup.SOLIDS_3D,
            isThreeDimensional = true,
            dimensionLabel = "سه‌بعدی",
            swatch = CategorySwatches.Plum,
            definitionFa = "نصف یک کره که بر اثر برش با یک صفحه گذرنده از مرکز به دست می‌آید.",
            propertiesFa = listOf(
                "مساحت سطح خمیده بیرونی برابر 2πr² (نصف کره) است.",
                "برای نیم‌کره توپر، سطح برشِ دایره‌ای (πr²) هم اضافه شده و مساحت کل 3πr² می‌شود!"
            ),
            legendItems = listOf("r" to "شعاع", "2πr²" to "رویه خمیده", "πr²" to "قاعده تخت"),
            formulas = listOf(
                RichGeometryFormula("مساحت رویه خمیده", "2 × 3.14 × شعاع²", "S_curved = 2πr²", "سطح (cm²)", CategorySwatches.Amber),
                RichGeometryFormula("مساحت کل نیم‌کره توپر", "3 × 3.14 × شعاع²", "S_total = 3πr²", "سطح (cm²)", CategorySwatches.Rose),
                RichGeometryFormula("حجم نیم‌کره", "(2/3) × 3.14 × شعاع³", "V = (2/3)πr³", "حجم (cm³)", CategorySwatches.Plum)
            ),
            solvedExampleFa = "شعاع 3 cm: رویه خمیده = 18π = 56.52 cm²، مساحت کل توپر = 27π = 84.78 cm² و حجم = 18π = 56.52 cm³.",
            commonMistakeFa = "گرفتن 2πr² به‌عنوان مساحت کل نیم‌کره توپر!",
            explorerShapeId = ExplorerShapeId.HEMISPHERE
        ),
        RichGeometryShapeSpec(
            id = "pyramid",
            nameFa = "هرم (قاعده مثلثی / مربعی / منتظم)",
            nameEn = "Pyramid",
            group = GeometryGroup.SOLIDS_3D,
            isThreeDimensional = true,
            dimensionLabel = "سه‌بعدی",
            swatch = CategorySwatches.Amber,
            definitionFa = "جسمی با یک قاعده چندضلعی و وجه‌های جانبی مثلثی که همگی در یک رأس مشترک به هم می‌رسند.",
            propertiesFa = listOf(
                "هرم با قاعده nضلعی: n+1 وجه، 2n یال و n+1 رأس دارد.",
                "حجم هرم یک‌سوم منشور هم‌قاعده و هم‌ارتفاع است."
            ),
            legendItems = listOf("A_base" to "مساحت قاعده", "h" to "ارتفاع عمودی هرم", "l" to "ارتفاع وجه مثلثی"),
            formulas = listOf(
                RichGeometryFormula("مساحت جانبی (هرم منتظم)", "(محیط قاعده × ارتفاع وجه) ÷ 2", "S_lat = (P_base × l) / 2", "سطح (cm²)", CategorySwatches.Amber),
                RichGeometryFormula("مساحت کل هرم", "مساحت قاعده + مساحت جانبی", "S_total = A_base + S_lat", "سطح (cm²)", CategorySwatches.Rose),
                RichGeometryFormula("حجم هر هرم", "یک‌سوم مساحت قاعده × ارتفاع عمودی", "V = (1/3) × A_base × h", "حجم (cm³)", CategorySwatches.Plum)
            ),
            solvedExampleFa = "هرم مربع‌القاعده با ضلع قاعده 6 cm و ارتفاع عمودی 4 cm: ارتفاع هر مثلث جانبی √(3²+4²)=5 cm پس جانبی = 4×(6×5/2) = 60 cm²، کل = 36+60 = 96 cm²، حجم = (36×4)/3 = 48 cm³.",
            commonMistakeFa = "ضرب کردن ارتفاع عمودی هرم (h) در مساحت مثلث‌های جانبی به‌جای ارتفاع مایل وجه (l).",
            explorerShapeId = ExplorerShapeId.SQUARE_PYRAMID
        ),

        // ==================== 6. COMPOSITE SHAPES ====================
        RichGeometryShapeSpec(
            id = "composite_l",
            nameFa = "شکل مرکب L (حذف مستطیل از گوشه)",
            nameEn = "L-Shape Composite",
            group = GeometryGroup.COMPOSITE,
            isThreeDimensional = false,
            dimensionLabel = "شکل مرکب",
            swatch = CategorySwatches.Teal,
            definitionFa = "شکلی که از ترکیب دو مستطیل یا حذف یک مستطیل کوچک از گوشه یک مستطیل بزرگ‌تر ساخته می‌شود.",
            propertiesFa = listOf(
                "اضلاع پله‌ای داخل برش اگر به لبه بیرونی منتقل شوند دقیقاً ضلع‌های کامل W و H را می‌سازند!",
                "در نتیجه محیط شکل L مساوی محیط مستطیل کامل بیرونی است، ولی مساحت آن کمتر است."
            ),
            legendItems = listOf("W, H" to "ابعاد کل", "w, h" to "ابعاد گوشه بریده‌شده"),
            formulas = listOf(
                RichGeometryFormula("محیط شکل L", "2 × (عرض کل + ارتفاع کل)", "P = 2(W + H)", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت شکل L", "مساحت مستطیل بزرگ − مستطیل برش", "A = (W × H) − (w × h)", "سطح (cm²)", CategorySwatches.Teal)
            ),
            solvedExampleFa = "مستطیل 10×8 با برش گوشه‌ای 4×3: محیط = 2×(10+8) = 36 cm (بدون تغییر!) و مساحت = 80 − 12 = 68 cm².",
            commonMistakeFa = "تضاد ذهنی که چون گوشه‌ای بریده شده، حتماً محیط هم کم شده است!",
            explorerShapeId = ExplorerShapeId.COMPOSITE_L_SHAPE
        ),
        RichGeometryShapeSpec(
            id = "composite_rect_semi",
            nameFa = "شکل مرکب (مستطیل + نیم‌دایره / مثلث)",
            nameEn = "Rectangle + Semicircle / Triangle",
            group = GeometryGroup.COMPOSITE,
            isThreeDimensional = false,
            dimensionLabel = "شکل مرکب",
            swatch = CategorySwatches.Coral,
            definitionFa = "شکل‌هایی مانند پیست دو یا نمای پنجره که از اتصال مستقیم دو شکل بدون هم‌پوشانی ساخته شده‌اند.",
            propertiesFa = listOf(
                "مساحت کل = جمع مساحت اجزای جداگانه (یا مساحت کل منهای بخش خالی).",
                "قاعده طلایی محیط: خط اتصال داخلی بین دو شکل جزئی از محیط نیست!"
            ),
            legendItems = listOf("l, w" to "طول و عرض مستطیل", "r = w/2" to "شعاع نیم‌دایره متصل"),
            formulas = listOf(
                RichGeometryFormula("محیط بیرونی (مرز تنها)", "دو طول + یک عرض + کمان نیم‌دایره", "P = 2l + w + π(w / 2)", "طول (cm)", CategorySwatches.Rose),
                RichGeometryFormula("مساحت کل", "مساحت مستطیل + مساحت نیم‌دایره", "A = (l × w) + (π(w/2)²) / 2", "سطح (cm²)", CategorySwatches.Teal)
            ),
            solvedExampleFa = "مستطیل 8×6 متصل به نیم‌دایره روی ضلع 6 (پس r=3): ضلع 6 داخلی حذف می‌شود؛ محیط = 8+8+6 + 3×3.14 = 31.42 cm و مساحت = 48 + 14.13 = 62.13 cm².",
            commonMistakeFa = "جمع کردن محیط مستطیل + محیط نیم‌دایره و دوبار شمردن ضلع مشترک وسط!",
            explorerShapeId = ExplorerShapeId.COMPOSITE_RECT_SEMICIRCLE
        )
    )
}
