package com.r.m.f.r.feature.reference.polygons

data class PolygonPropertyEntry(
    val sides: Int,
    val nameFa: String,
    val nameEn: String,
    val interiorSumDeg: Int,
    val regularEachInteriorText: String,
    val regularEachExteriorText: String,
    val diagonalsCount: Int,
    val regularSymmetryAxes: Int
)

data class QuadrilateralRuleSpec(
    val id: String,
    val nameFa: String,
    val nameEn: String,
    val definitionFa: String,
    val includesFa: String,
    val keyProperties: List<String>,
    val symmetryAxes: String,
    val noteFa: String? = null
)

data class SolidPropertyEntry(
    val id: String,
    val nameFa: String,
    val nameEn: String,
    val isPolyhedron: Boolean,
    val facesCount: Int?,
    val edgesCount: Int?,
    val verticesCount: Int?,
    val curvedSurfacesCount: Int,
    val flatFacesCount: Int,
    val baseShapeFa: String,
    val netDescriptionFa: String,
    val crossSectionsFa: String,
    val eulerCheckText: String
)

data class ShapeComparisonPair(
    val id: String,
    val titleFa: String,
    val leftNameFa: String,
    val rightNameFa: String,
    val similarities: List<String>,
    val differences: List<Pair<String, String>>,
    val keyTakeawayFa: String
)

data class IdentifiableShapeProfile(
    val id: String,
    val nameFa: String,
    val is3D: Boolean,
    val hasCurvedSurface: Boolean,
    val allSidesEqual: Boolean?,
    val hasRightAngles: Boolean?,
    val twoPairsParallel: Boolean?,
    val isRegularPolygon: Boolean?,
    val summaryFa: String
)

object ShapePropertiesCatalog {

    val polygonsList: List<PolygonPropertyEntry> = listOf(
        PolygonPropertyEntry(3, "مثلث", "Triangle", 180, "60°", "120°", 0, 3),
        PolygonPropertyEntry(4, "چهارضلعی (مربع در حالت منتظم)", "Quadrilateral", 360, "90°", "90°", 2, 4),
        PolygonPropertyEntry(5, "پنج‌ضلعی", "Pentagon", 540, "108°", "72°", 5, 5),
        PolygonPropertyEntry(6, "شش‌ضلعی", "Hexagon", 720, "120°", "60°", 9, 6),
        PolygonPropertyEntry(7, "هفت‌ضلعی", "Heptagon", 900, "≈ 128.57° (900/7°)", "≈ 51.43° (360/7°)", 14, 7),
        PolygonPropertyEntry(8, "هشت‌ضلعی", "Octagon", 1080, "135°", "45°", 20, 8),
        PolygonPropertyEntry(9, "نه‌ضلعی", "Nonagon", 1260, "140°", "40°", 27, 9),
        PolygonPropertyEntry(10, "ده‌ضلعی", "Decagon", 1440, "144°", "36°", 35, 10),
        PolygonPropertyEntry(12, "دوازده‌ضلعی", "Dodecagon", 1800, "150°", "30°", 54, 12)
    )

    val quadrilateralHierarchy: List<QuadrilateralRuleSpec> = listOf(
        QuadrilateralRuleSpec(
            id = "trapezoid",
            nameFa = "ذوزنقه",
            nameEn = "Trapezoid",
            definitionFa = "چهارضلعی با حداقل یک جفت ضلع موازی (قاعده‌ها).",
            includesFa = "در تعریف فراگیر هندسه، متوازی‌الاضلاع حالت خاصی از ذوزنقه با دو جفت ضلع موازی است.",
            keyProperties = listOf(
                "مجموع دو زاویه مجاور به هر ساق برابر 180° است.",
                "نوع متساوی‌الساقین آن ساق‌های برابر و ۱ محور تقارن دارد."
            ),
            symmetryAxes = "معمولی: ۰ | متساوی‌الساقین: ۱",
            noteFa = "در برخی کتاب‌ها «دقیقاً یک جفت ضلع موازی» به کار می‌رود؛ آگاه بودن از هر دو دیدگاه از اشتباه جلوگیری می‌کند."
        ),
        QuadrilateralRuleSpec(
            id = "parallelogram",
            nameFa = "متوازی‌الاضلاع",
            nameEn = "Parallelogram",
            definitionFa = "چهارضلعی که هر دو جفت ضلع روبه‌رو در آن موازی هستند.",
            includesFa = "زیرمجموعه‌های آن: مستطیل، لوزی و مربع.",
            keyProperties = listOf(
                "اضلاع روبه‌رو هم‌اندازه‌اند.",
                "زاویه‌های روبه‌رو مساوی و زاویه‌های مجاور مکمل (180°) هستند.",
                "قطرها یکدیگر را نصف می‌کنند."
            ),
            symmetryAxes = "حالت کلی: ۰ (اما مرکز تقارن دارد)"
        ),
        QuadrilateralRuleSpec(
            id = "rectangle",
            nameFa = "مستطیل",
            nameEn = "Rectangle",
            definitionFa = "متوازی‌الاضلاعی که تمام زوایای آن 90° (قائمه) هستند.",
            includesFa = "هر مربع یک مستطیل است (مستطیلِ متساوی‌الاضلاع)، اما هر مستطیل مربع نیست.",
            keyProperties = listOf(
                "همه ویژگی‌های متوازی‌الاضلاع را دارد.",
                "قطرها هم‌اندازه هستند و یکدیگر را نصف می‌کنند."
            ),
            symmetryAxes = "۲ محور تقارن (در حالت غیرمربع)"
        ),
        QuadrilateralRuleSpec(
            id = "rhombus",
            nameFa = "لوزی",
            nameEn = "Rhombus",
            definitionFa = "متوازی‌الاضلاعی که هر چهار ضلع آن مساوی هستند.",
            includesFa = "هر مربع یک لوزی است (لوزیِ قائم‌الزاویه) و هر لوزی یک کایت نیز هست.",
            keyProperties = listOf(
                "قطرها بر هم عمودند و یکدیگر را نصف می‌کنند.",
                "قطرها نیم‌ساز زوایای لوزی هستند."
            ),
            symmetryAxes = "۲ محور تقارن (روی دو قطر)"
        ),
        QuadrilateralRuleSpec(
            id = "square",
            nameFa = "مربع",
            nameEn = "Square",
            definitionFa = "چهارضلعی منتظم؛ هم ۴ ضلع برابر دارد (لوزی) و هم ۴ زاویه 90° دارد (مستطیل).",
            includesFa = "تلاقی کامل مستطیل و لوزی! تمام خواص متوازی‌الاضلاع، مستطیل، لوزی و کایت در مربع جمع است.",
            keyProperties = listOf(
                "قطرها هم مساوی‌اند و هم عمودمنصف یکدیگرند.",
                "زاویه بین قطر و ضلع همیشه 45° است."
            ),
            symmetryAxes = "۴ محور تقارن"
        ),
        QuadrilateralRuleSpec(
            id = "kite",
            nameFa = "کایت (بادبادکی)",
            nameEn = "Kite",
            definitionFa = "چهارضلعی با دو جفت ضلع مجاورِ برابر.",
            includesFa = "لوزی و مربع حالت‌های خاصی از کایت هستند که هر چهار ضلع برابر دارند.",
            keyProperties = listOf(
                "قطرها بر هم عمودند.",
                "فقط یک قطر، قطر دیگر را نصف می‌کند (در حالت غیرلوزی)."
            ),
            symmetryAxes = "۱ محور تقارن (قطر اصلی)"
        )
    )

    val solidsList: List<SolidPropertyEntry> = listOf(
        SolidPropertyEntry(
            id = "cube",
            nameFa = "مکعب",
            nameEn = "Cube",
            isPolyhedron = true,
            facesCount = 6,
            edgesCount = 12,
            verticesCount = 8,
            curvedSurfacesCount = 0,
            flatFacesCount = 6,
            baseShapeFa = "مربع",
            netDescriptionFa = "۶ مربع هم‌نهشت (مثلاً به‌شکل صلیب T یا چیدمان ۱-۴-۱)",
            crossSectionsFa = "مربع، مستطیل، مثلث و حتی شش‌ضلعی منتظم در برش مورب",
            eulerCheckText = "V − E + F = 8 − 12 + 6 = 2"
        ),
        SolidPropertyEntry(
            id = "cuboid",
            nameFa = "مکعب‌مستطیل",
            nameEn = "Cuboid",
            isPolyhedron = true,
            facesCount = 6,
            edgesCount = 12,
            verticesCount = 8,
            curvedSurfacesCount = 0,
            flatFacesCount = 6,
            baseShapeFa = "مستطیل",
            netDescriptionFa = "۶ مستطیل (سه جفت روبه‌روی مساوی)",
            crossSectionsFa = "مستطیل، مربع یا مثلث بسته به زاویه برش",
            eulerCheckText = "V − E + F = 8 − 12 + 6 = 2"
        ),
        SolidPropertyEntry(
            id = "tri_prism",
            nameFa = "منشور مثلثی",
            nameEn = "Triangular Prism",
            isPolyhedron = true,
            facesCount = 5,
            edgesCount = 9,
            verticesCount = 6,
            curvedSurfacesCount = 0,
            flatFacesCount = 5,
            baseShapeFa = "مثلث (۲ قاعده) + ۳ مستطیل جانبی",
            netDescriptionFa = "۳ مستطیل کنار هم + ۲ مثلث در بالا و پایین",
            crossSectionsFa = "برش موازی قاعده: مثلث هم‌نهشت؛ برش موازی یال جانبی: مستطیل",
            eulerCheckText = "V − E + F = 6 − 9 + 5 = 2"
        ),
        SolidPropertyEntry(
            id = "hex_prism",
            nameFa = "منشور شش‌ضلعی",
            nameEn = "Hexagonal Prism",
            isPolyhedron = true,
            facesCount = 8,
            edgesCount = 18,
            verticesCount = 12,
            curvedSurfacesCount = 0,
            flatFacesCount = 8,
            baseShapeFa = "شش‌ضلعی (۲ قاعده) + ۶ مستطیل جانبی",
            netDescriptionFa = "۶ مستطیل نواری + ۲ شش‌ضلعی در دو سر",
            crossSectionsFa = "برش موازی قاعده: شش‌ضلعی؛ برش طولی: مستطیل",
            eulerCheckText = "V − E + F = 12 − 18 + 8 = 2"
        ),
        SolidPropertyEntry(
            id = "tetrahedron",
            nameFa = "هرم مثلث‌القاعده (چهاروجهی)",
            nameEn = "Triangular Pyramid",
            isPolyhedron = true,
            facesCount = 4,
            edgesCount = 6,
            verticesCount = 4,
            curvedSurfacesCount = 0,
            flatFacesCount = 4,
            baseShapeFa = "مثلث (تمام ۴ وجه مثلثی‌اند)",
            netDescriptionFa = "۱ مثلث قاعده + ۳ مثلث جانبی چسبیده به اضلاع آن",
            crossSectionsFa = "مثلث مشابه با قاعده (کوچک‌تر در نزدیکی رأس)",
            eulerCheckText = "V − E + F = 4 − 6 + 4 = 2"
        ),
        SolidPropertyEntry(
            id = "square_pyramid",
            nameFa = "هرم مربع‌القاعده",
            nameEn = "Square Pyramid",
            isPolyhedron = true,
            facesCount = 5,
            edgesCount = 8,
            verticesCount = 5,
            curvedSurfacesCount = 0,
            flatFacesCount = 5,
            baseShapeFa = "مربع (۱ قاعده) + ۴ مثلث جانبی",
            netDescriptionFa = "ستاره‌ای با ۱ مربع در مرکز و ۴ مثلث در چهار سمت",
            crossSectionsFa = "موازی قاعده: مربع کوچک‌تر؛ گذرنده از رأس عمود بر قاعده: مثلث",
            eulerCheckText = "V − E + F = 5 − 8 + 5 = 2"
        ),
        SolidPropertyEntry(
            id = "cylinder",
            nameFa = "استوانه",
            nameEn = "Cylinder",
            isPolyhedron = false,
            facesCount = null,
            edgesCount = null,
            verticesCount = 0,
            curvedSurfacesCount = 1,
            flatFacesCount = 2,
            baseShapeFa = "دایره (۲ قاعده تخت دایره‌ای + ۱ سطح خمیده)",
            netDescriptionFa = "۱ مستطیل به ابعاد (2πr × h) + ۲ دایره به شعاع r",
            crossSectionsFa = "موازی قاعده: دایره؛ عمود بر قاعده: مستطیل؛ مورب: بیضی",
            eulerCheckText = "چندوجهی نیست (دارای سطح خمیده؛ رابطه اویلر برای چندوجهی‌های محدب است)"
        ),
        SolidPropertyEntry(
            id = "cone",
            nameFa = "مخروط",
            nameEn = "Cone",
            isPolyhedron = false,
            facesCount = null,
            edgesCount = null,
            verticesCount = 1,
            curvedSurfacesCount = 1,
            flatFacesCount = 1,
            baseShapeFa = "دایره (۱ قاعده تخت + ۱ سطح خمیده + ۱ رأس تیز)",
            netDescriptionFa = "۱ دایره قاعده + ۱ قطاع دایره‌ای به شعاع l (مولد)",
            crossSectionsFa = "موازی قاعده: دایره؛ گذرنده از رأس: مثلث؛ مورب بسته: بیضی",
            eulerCheckText = "چندوجهی نیست (دارای سطح خمیده)"
        ),
        SolidPropertyEntry(
            id = "sphere",
            nameFa = "کره",
            nameEn = "Sphere",
            isPolyhedron = false,
            facesCount = null,
            edgesCount = null,
            verticesCount = 0,
            curvedSurfacesCount = 1,
            flatFacesCount = 0,
            baseShapeFa = "بدون قاعده تخت؛ کاملاً خمیده، ۰ یال و ۰ رأس",
            netDescriptionFa = "کره گسترده مسطحِ دقیقِ بدون کشیدگی ندارد (نقشه‌برداری همیشه اعوجاج دارد).",
            crossSectionsFa = "هر برش صفحه‌ای از کره یک دایره می‌سازد!",
            eulerCheckText = "چندوجهی نیست"
        )
    )

    val comparisons: List<ShapeComparisonPair> = listOf(
        ShapeComparisonPair(
            id = "cmp_sq_rect",
            titleFa = "مربع در مقابل مستطیل",
            leftNameFa = "مربع",
            rightNameFa = "مستطیل",
            similarities = listOf(
                "هر دو چهارضلعی با ۴ زاویه 90° هستند.",
                "در هر دو اضلاع روبه‌رو موازی‌اند و قطرها برابر و منصف یکدیگرند."
            ),
            differences = listOf(
                "طول اضلاع" to "مربع: همه ۴ ضلع مساوی | مستطیل: فقط اضلاع روبه‌رو مساوی (در حالت کلی)",
                "عمود بودن قطرها" to "مربع: قطرها بر هم عمودند | مستطیل: عموماً عمود نیستند",
                "محور تقارن" to "مربع: ۴ محور تقارن | مستطیل غیرمربع: ۲ محور تقارن"
            ),
            keyTakeawayFa = "هر مربع یک مستطیل است، اما هر مستطیل مربع نیست."
        ),
        ShapeComparisonPair(
            id = "cmp_rhom_para",
            titleFa = "لوزی در مقابل متوازی‌الاضلاع",
            leftNameFa = "لوزی",
            rightNameFa = "متوازی‌الاضلاع",
            similarities = listOf(
                "هر دو دو جفت ضلع موازی و زاویه‌های روبه‌روی مساوی دارند.",
                "قطرها یکدیگر را نصف می‌کنند."
            ),
            differences = listOf(
                "تساوی اضلاع" to "لوزی: هر ۴ ضلع برابر | متوازی‌الاضلاع کلی: فقط اضلاع روبه‌رو برابر",
                "زاویه بین قطرها" to "لوزی: قطرها همیشه بر هم عمودند | متوازی‌الاضلاع کلی: عموماً عمود نیستند",
                "محور تقارن" to "لوزی: ۲ محور تقارن | متوازی‌الاضلاع کلی: ۰ محور تقارن"
            ),
            keyTakeawayFa = "لوزی متوازی‌الاضلاعِ متساوی‌الاضلاع است."
        ),
        ShapeComparisonPair(
            id = "cmp_prism_pyr",
            titleFa = "منشور در مقابل هرم",
            leftNameFa = "منشور",
            rightNameFa = "هرم",
            similarities = listOf(
                "هر دو چندوجهی با قاعده‌های چندضلعی هستند.",
                "برای هر دو رابطه اویلر (V − E + F = 2) برقرار است."
            ),
            differences = listOf(
                "تعداد قاعده" to "منشور: ۲ قاعده موازی و هم‌نهشت | هرم: ۱ قاعده و ۱ رأس مقابل",
                "شکل وجه‌های جانبی" to "منشور قائم: مستطیل | هرم: مثلث",
                "حجم" to "منشور: A_base × H | هرم: (1/3) × A_base × h"
            ),
            keyTakeawayFa = "حجم هرم یک‌سوم منشور هم‌قاعده و هم‌ارتفاع است."
        ),
        ShapeComparisonPair(
            id = "cmp_cyl_cone",
            titleFa = "استوانه در مقابل مخروط",
            leftNameFa = "استوانه",
            rightNameFa = "مخروط",
            similarities = listOf(
                "هر دو جسم سه‌بعدی با قاعده دایره‌ای و ۱ سطح جانبی خمیده هستند.",
                "چندوجهی نیستند."
            ),
            differences = listOf(
                "تعداد قاعده و رأس" to "استوانه: ۲ قاعده و ۰ رأس | مخروط: ۱ قاعده و ۱ رأس",
                "گسترده جانبی" to "استوانه: مستطیل | مخروط: قطاع دایره",
                "حجم" to "استوانه: πr²h | مخروط: (1/3)πr²h"
            ),
            keyTakeawayFa = "استوانه مانند «منشور دایره‌ای» و مخروط مانند «هرم دایره‌ای» عمل می‌کند."
        ),
        ShapeComparisonPair(
            id = "cmp_circle_semi",
            titleFa = "دایره در مقابل نیم‌دایره",
            leftNameFa = "دایره کامل",
            rightNameFa = "نیم‌دایره",
            similarities = listOf(
                "هر دو با شعاع r و عدد پی (π ≈ 3.14) تعریف می‌شوند.",
                "مساحت نیم‌دایره دقیقاً نصف مساحت دایره است."
            ),
            differences = listOf(
                "مرز مستقیم" to "دایره: بدون ضلع صاف | نیم‌دایره: دارای ۱ قطر صاف به طول 2r",
                "محیط" to "دایره: 2πr | نیم‌دایره بسته: πr + 2r (نه فقط πr!)"
            ),
            keyTakeawayFa = "مساحت نصف می‌شود ولی محیط نیم‌دایره بسته شامل قطر هم هست."
        ),
        ShapeComparisonPair(
            id = "cmp_reg_irreg",
            titleFa = "چندضلعی منتظم در مقابل نامنتظم",
            leftNameFa = "منتظم",
            rightNameFa = "نامنتظم",
            similarities = listOf(
                "هر دو دارای مجموع زوایای داخلی یکسان ((n−2)×180°) و مجموع زوایای خارجی 360° (در حالت محدب) هستند."
            ),
            differences = listOf(
                "اضلاع و زوایا" to "منتظم: همه اضلاع برابر و همه زوایا برابر | نامنتظم: حداقل یک ضلع یا زاویه متفاوت",
                "فرمول محیط" to "منتظم: P = n × a | نامنتظم: جمع تک‌تک اضلاع",
                "تحدب" to "منتظم همیشه محدب است | نامنتظم می‌تواند محدب یا مقعر باشد"
            ),
            keyTakeawayFa = "صرفاً برابر بودن اضلاع کافی نیست (مثلاً لوزی منتظم نیست مگر زاویه‌هایش هم 90° باشند)."
        )
    )

    val identifiableProfiles: List<IdentifiableShapeProfile> = listOf(
        IdentifiableShapeProfile("id_square", "مربع", is3D = false, hasCurvedSurface = false, allSidesEqual = true, hasRightAngles = true, twoPairsParallel = true, isRegularPolygon = true, summaryFa = "۴ ضلع برابر، ۴ زاویه ۹۰° و ۴ محور تقارن"),
        IdentifiableShapeProfile("id_rect", "مستطیل (غیرمربع)", is3D = false, hasCurvedSurface = false, allSidesEqual = false, hasRightAngles = true, twoPairsParallel = true, isRegularPolygon = false, summaryFa = "۴ زاویه ۹۰°، اضلاع روبه‌رو برابر و قطرهای مساوی"),
        IdentifiableShapeProfile("id_rhombus", "لوزی (غیرمربع)", is3D = false, hasCurvedSurface = false, allSidesEqual = true, hasRightAngles = false, twoPairsParallel = true, isRegularPolygon = false, summaryFa = "۴ ضلع مساوی، قطرهای عمود بر هم و دو جفت ضلع موازی"),
        IdentifiableShapeProfile("id_para", "متوازی‌الاضلاع", is3D = false, hasCurvedSurface = false, allSidesEqual = false, hasRightAngles = false, twoPairsParallel = true, isRegularPolygon = false, summaryFa = "دو جفت ضلع موازی و زاویه‌های روبه‌روی مساوی"),
        IdentifiableShapeProfile("id_eq_tri", "مثلث متساوی‌الاضلاع", is3D = false, hasCurvedSurface = false, allSidesEqual = true, hasRightAngles = false, twoPairsParallel = false, isRegularPolygon = true, summaryFa = "۳ ضلع برابر، ۳ زاویه ۶۰° و ۳ محور تقارن"),
        IdentifiableShapeProfile("id_right_tri", "مثلث قائم‌الزاویه", is3D = false, hasCurvedSurface = false, allSidesEqual = false, hasRightAngles = true, twoPairsParallel = false, isRegularPolygon = false, summaryFa = "۳ ضلع و یک زاویه ۹۰° با رابطه فیثاغورس"),
        IdentifiableShapeProfile("id_circle", "دایره", is3D = false, hasCurvedSurface = true, allSidesEqual = null, hasRightAngles = false, twoPairsParallel = false, isRegularPolygon = false, summaryFa = "منحنی بسته بدون رأس و ضلع صاف، مساحت πr²"),
        IdentifiableShapeProfile("id_cube", "مکعب", is3D = true, hasCurvedSurface = false, allSidesEqual = true, hasRightAngles = true, twoPairsParallel = true, isRegularPolygon = null, summaryFa = "۶ وجه مربعی برابر، ۱۲ یال و ۸ رأس"),
        IdentifiableShapeProfile("id_cyl", "استوانه", is3D = true, hasCurvedSurface = true, allSidesEqual = null, hasRightAngles = false, twoPairsParallel = false, isRegularPolygon = null, summaryFa = "۲ قاعده دایره‌ای موازی + ۱ سطح خمیده، ۰ رأس"),
        IdentifiableShapeProfile("id_cone", "مخروط", is3D = true, hasCurvedSurface = true, allSidesEqual = null, hasRightAngles = false, twoPairsParallel = false, isRegularPolygon = null, summaryFa = "۱ قاعده دایره‌ای + ۱ سطح خمیده + ۱ رأس"),
        IdentifiableShapeProfile("id_pyr", "هرم مربع‌القاعده", is3D = true, hasCurvedSurface = false, allSidesEqual = false, hasRightAngles = true, twoPairsParallel = false, isRegularPolygon = null, summaryFa = "۱ قاعده مربع، ۴ وجه مثلثی، ۸ یال و ۵ رأس"),
        IdentifiableShapeProfile("id_sphere", "کره", is3D = true, hasCurvedSurface = true, allSidesEqual = null, hasRightAngles = false, twoPairsParallel = false, isRegularPolygon = null, summaryFa = "سطح کاملاً خمیده، ۰ وجه تخت، ۰ یال و ۰ رأس")
    )
}
