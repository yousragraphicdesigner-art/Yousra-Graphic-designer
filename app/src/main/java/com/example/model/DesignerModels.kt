package com.example.model

enum class WhatsAppTarget(val packageName: String?, val arabicLabel: String) {
    AUTO(null, "تلقائي"),
    WHATSAPP("com.whatsapp", "واتساب"),
    WHATSAPP_BUSINESS("com.whatsapp.w4b", "واتساب أعمال");

    companion object {
        fun fromKey(key: String?): WhatsAppTarget =
            entries.firstOrNull { it.name == key } ?: AUTO
    }
}

data class WhatsAppInstallationStatus(
    val isWhatsAppInstalled: Boolean,
    val isBusinessInstalled: Boolean,
) {
    val hasAnyAppInstalled: Boolean
        get() = isWhatsAppInstalled || isBusinessInstalled
}

enum class CurrencyOption(val code: String, val symbol: String, val arabicName: String) {
    EGP("EGP", "جنيه مصري", "جنيه مصري"),
    SAR("SAR", "ر.س", "ريال سعودي"),
    USD("USD", "$", "دولار أمريكي");

    companion object {
        fun fromCode(code: String?): CurrencyOption =
            entries.firstOrNull { it.code == code } ?: EGP
    }
}

enum class PortfolioCategory(val arabicLabel: String) {
    DESIGNS("التصميمات"),
    SOCIAL_VIDEO("السوشيال والفيديو"),
    WEBSITES("المواقع والحماية"),
}

data class ServiceOverviewItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val category: PortfolioCategory,
    val linkedServiceCategory: ServiceCategory,
    val highlights: List<String>,
)

data class ToolItem(
    val shortCode: String,
    val name: String,
    val subtitle: String,
)

enum class ServiceCategory(val arabicLabel: String, val paymentNote: String) {
    ALL_DESIGNS("التصميمات والهوية", "السعر ثابت والدفع مقدم"),
    INSTAGRAM("باقات الإنستجرام", "الباقات شهرية والدفع مقدم"),
    SOCIAL_MEDIA("السوشيال ميديا", "الباقات شهرية والدفع مقدم"),
    ADS_MONTAGE("الفيديوهات والمونتاج", "الباقات شهرية والدفع مقدم"),
    MOTION_AI("الموشن و AI", "الباقات شهرية والدفع مقدم"),
    WEB_CREATION("إنشاء المواقع", "وقت التنفيذ من شهر لـ 4 شهور والدفع مقدم"),
    WEB_MAINTENANCE("متابعة المواقع", "الباقات شهرية والدفع مقدم"),
    WEB_SECURITY("حماية المواقع", "الدفع مقدم"),
}

data class PricePackage(
    val id: String,
    val title: String,
    val subGroup: String? = null,
    val category: ServiceCategory,
    val priceDisplay: String,
    val numericPriceEgp: Int? = null,
    val billingNote: String,
    val isPopular: Boolean = false,
    val deliverables: List<String>,
)

data class SocialChannel(
    val name: String,
    val handle: String,
    val url: String,
)

enum class AlbumGroup(val arabicLabel: String) {
    BRANDING("الشعارات والهوية"),
    SOCIAL("السوشيال والإنستجرام"),
    PRINT_APPAREL("المطبوعات والأزياء والأوت دور"),
    WEB_REVIEWS("المواقع والتقييمات"),
}

data class DesignSpecialtyItem(
    val name: String,
    val behanceUrl: String = DesignerProfileData.BEHANCE_URL,
)

data class WorkAlbumItem(
    val id: String,
    val title: String,
    val countBadge: String,
    val group: AlbumGroup,
    val description: String,
    val platformName: String,
    val platformUrl: String,
    val serviceTypeForOrder: String,
    val highlights: List<String>,
)

data class WorkSampleItem(
    val id: String,
    val title: String,
    val categoryLabel: String,
    val description: String,
    val platformName: String,
    val platformUrl: String,
    val serviceTypeForOrder: String,
    val highlights: List<String>,
)

object DesignerProfileData {
    const val DESIGNER_FULL_NAME = "يسرى أبو السعود"
    const val DESIGNER_BRAND_TITLE = "يسرى مصممة جرافيك"
    const val DESIGNER_ENGLISH_BRAND = "YOUSRA GRAPHIC DESIGNER"
    const val DESIGNER_ROLE_EN = "SENIOR GRAPHIC DESIGNER | CREATIVE ART DIRECTOR | VISUAL IDENTITY DESIGNER"
    const val DESIGNER_ROLE_AR = "مصممة جرافيك | مخرجة فنية إبداعية | مصممة هويات بصرية"
    const val EXPERIENCE_EN = "SINCE 2009 UNTIL NOW"
    const val EXPERIENCE_SPAN = "2009 - 2027"
    const val EXPERIENCE_AR = "خبرة تمتد منذ عام 2009 حتى الآن"
    const val SOCIAL_HANDLE = "Yousra.Graphic.Designer"
    const val SOCIAL_HUB_URL = "https://reach.link/yousra_artwork"
    const val BEHANCE_URL = "https://www.behance.net/yousraaboalsoud"
    const val WHATSAPP_E164_DIGITS = "201118161482"

    val aboutBullets = listOf(
        "مصممة جرافيك وهويات بصرية محترفة، أمتلك خبرة تمتد منذ عام 2009 في مجال التصميم الإبداعي والدعاية والإعلان، مع شغف بتحويل الأفكار والرؤى إلى أعمال بصرية مبتكرة تجمع بين الإبداع والاحترافية.",
        "أتخصص في تصميم الهويات البصرية والعلامات التجارية، والإعلانات والمطبوعات، وتصميم محتوى السوشيال ميديا، وإنتاج الفيديوهات الإعلانية والريلز والمونتاج، بالإضافة إلى التايبوجرافي والموشن جرافيك ورسم الشخصيات الكرتونية والأنيميشن.",
        "كما أمتلك مهارات في تصميم وتطوير المواقع الإلكترونية وحلول الأمن السيبراني، مما يمنحني رؤية متكاملة تجمع بين التصميم والتكنولوجيا والحلول الرقمية.",
        "أسعى دائماً إلى تقديم حلول إبداعية متكاملة، تساعد الأفراد والشركات على بناء هوية مميزة، وتعزيز حضورهم البصري والرقمي، وتحويل أفكارهم إلى تجارب احترافية ذات تأثير.",
        "القدرة على توجيه ومتابعة المصممين الأقل خبرة.",
    )

    val softwareTools = listOf(
        ToolItem("Ai", "Adobe Illustrator", "تصميم الشعارات والهويات البصرية والفيكتور"),
        ToolItem("Ps", "Adobe Photoshop", "تصميم السوشيال ميديا ومعالجة الصور والموك أب"),
        ToolItem("Ae", "Adobe After Effects", "تصميم الموشن جرافيك والخدع البصرية"),
        ToolItem("Pr", "Adobe Premiere Pro", "مونتاج الفيديوهات الإعلانية والريلز"),
        ToolItem("Id", "Adobe InDesign", "تصميم الكتيبات والبروشورات والمطبوعات"),
        ToolItem("Canva", "Canva", "قوالب السوشيال ميديا السريعة"),
        ToolItem("CapCut", "CapCut", "تحرير الفيديوهات القصيرة والريلز"),
    )

    val skillsList = listOf(
        "رسم كرتون وتحريك",
        "تايبوجراف عربي",
        "تصميم الفيديوهات",
        "مونتاج المطبوعات",
        "تحرير الصور وتعديلها",
        "تصميم السوشيال",
        "برامج الموشن جرافيك",
        "برامج التصميم Adobe",
        "تصميم المواقع الإلكترونية",
        "حماية المواقع الإلكترونية",
        "تطوير المواقع الإلكترونية",
        "حلول الأمن السيبراني",
        "مواقع التصميم أونلاين",
        "أدوات الذكاء الاصطناعي",
        "إنشاء الفيديوهات AI",
        "AI Automation",
    )

    val webTools = listOf(
        ToolItem("WP", "WordPress", "بناء وإدارة المواقع والمتاجر الإلكترونية"),
        ToolItem("H", "Hostinger", "إدارة الاستضافة والدومين ورفع المواقع"),
        ToolItem("CF", "Cloudflare", "تسريع المواقع وإخفاء IP والحماية من الهجمات"),
        ToolItem("GA", "Google Analytics", "تحليل زيارات الموقع وسلوك الجمهور"),
        ToolItem("LS", "Looker Studio", "تقارير الأداء الشهرية ولوحات البيانات"),
    )

    val aiTools = listOf(
        ToolItem("GPT", "ChatGPT", "صياغة الأفكار والمحتوى والأتمتة الذكية"),
        ToolItem("Gem", "Gemini", "تحليل البيانات وتوليد الأفكار الإبداعية"),
        ToolItem("CL", "Claude", "كتابة النصوص البرمجية وتنظيم المحتوى"),
        ToolItem("K/R", "Kling / Runway", "إنتاج وتحريك الفيديوهات بالذكاء الاصطناعي"),
        ToolItem("MJ", "Midjourney", "توليد المفاهيم الفنية والشخصيات الإبداعية"),
        ToolItem("Fi", "Freepik AI", "توليد الصور والخلفيات الاحترافية"),
        ToolItem("Fl", "Flow AI", "إنتاج مشاهد الأنيميشن والفيديوهات AI"),
    )

    val workTerms = listOf(
        "الدفع مقدم",
        "أقصى وقت للعمل شهر في الباقات",
        "يرجى الحجز مقدماً في كافة التصميمات مع تحديد موعد لبدء العمل وتسليمه",
        "أقصى عدد للتعديلات 3 مرات ثم يتم الحساب عليه",
        "يرجى ملء بريف التصميم وإرسال بيانات العمل كاملة",
        "مواعيد العمل من 10 صباحاً لـ 5 مساءً",
        "يوم الجمعة والسبت إجازة",
    )

    val websiteNotes = listOf(
        "تكاليف سنوية منفصلة: دومين واستضافة مقابل 5,000 جنيه في السنة، وأحياناً صيانة شهرية.",
        "جميع الخدمات تشمل التصميم بالأكواد فقط + تحميل الصور فقط، وأي تصميمات أخرى خارج السعر المذكور.",
        "تصميم الموقع المتفق عليه أي تعديل يعتبر اتفاق جديد بسعر جديد.",
    )

    val socialChannels = listOf(
        SocialChannel("Instagram", SOCIAL_HANDLE, "https://www.instagram.com/yousra.graphic.designer/"),
        SocialChannel("TikTok", "@yousra.graphic.designer1", "https://www.tiktok.com/@yousra.graphic.designer1"),
        SocialChannel("Behance", "yousraaboalsoud", "https://www.behance.net/yousraaboalsoud"),
        SocialChannel("Facebook", "yousra.graphic.designer1", "https://www.facebook.com/yousra.graphic.designer1/"),
    )

    val workAlbums = listOf(
        WorkAlbumItem(
            id = "album_logos",
            title = "تصميم اللوجوهات",
            countBadge = "12 شعار",
            group = AlbumGroup.BRANDING,
            description = "باقة شعارات متكاملة للأنشطة الهندسية والطبية والتجارية والموضة.",
            platformName = "Behance",
            platformUrl = "https://www.behance.net/yousraaboalsoud",
            serviceTypeForOrder = "لوجو + براندينج",
            highlights = listOf(
                "TC Electronics • CURC • From A2Z • Amaal Ghattas",
                "Hydro KSA • Bosy Sayed • JB Academy • Bawaba-KSA",
                "Sakhr Cables • Bawaba-UAE • Balloons • S",
            ),
        ),
        WorkAlbumItem(
            id = "album_typography",
            title = "تصميمات تايبوجراف",
            countBadge = "12 تصميم",
            group = AlbumGroup.BRANDING,
            description = "تشكيلات خط عربي وحر مخصصة للشعارات التجارية والأسماء الإبداعية.",
            platformName = "Behance",
            platformUrl = "https://www.behance.net/yousraaboalsoud",
            serviceTypeForOrder = "تصميم تايبو جراف",
            highlights = listOf(
                "كاكتوس ريان • أنهار للاستثمار • أشرف المراغي",
                "العراب • أها أها يا أمبيسا • سيزهر صبرك",
                "نغم كورال • كبدة الإمام • محا جروب",
            ),
        ),
        WorkAlbumItem(
            id = "album_branding",
            title = "تصميمات البراندينج",
            countBadge = "6 مشاريع",
            group = AlbumGroup.BRANDING,
            description = "بناء الهوية البصرية الكاملة مع دليل الألوان والخطوط وتطبيقات الموك أب.",
            platformName = "Behance",
            platformUrl = "https://www.behance.net/yousraaboalsoud",
            serviceTypeForOrder = "لوجو + براندينج",
            highlights = listOf(
                "Wesi Togo • Mutaz Ahmed • D-Art",
                "Dulce • Vines • WHJ Electrical Trading",
                "دليل استخدام الشعار والألوان والخطوط",
            ),
        ),
        WorkAlbumItem(
            id = "album_identity_trendify",
            title = "هوية تجارية بصرية كاملة",
            countBadge = "مشروع متكامل",
            group = AlbumGroup.BRANDING,
            description = "نموذج هوية تجارية متكاملة لمتجر Trendify Single Stop Shop من الواجهة حتى التغليف.",
            platformName = "Behance",
            platformUrl = "https://www.behance.net/yousraaboalsoud",
            serviceTypeForOrder = "الهوية التجارية كاملة",
            highlights = listOf(
                "لافتة الواجهة • الكروت الشخصية • الأعلام",
                "شنط الهدايا • بطاقات العروض • الشماعات",
                "تصاميم منشورات الموقع الجغرافي والسوشيال",
            ),
        ),
        WorkAlbumItem(
            id = "album_social",
            title = "تصميمات سوشيال ميديا",
            countBadge = "9 حملات",
            group = AlbumGroup.SOCIAL,
            description = "تصاميم إعلانية وبوستات تسويقية جذابة بمختلف القطاعات والشركات.",
            platformName = "Behance",
            platformUrl = BEHANCE_URL,
            serviceTypeForOrder = "باقات الإنستجرام / السوشيال",
            highlights = listOf(
                "Smart Home • Egy Electronics • دبي الجنوب",
                "أكاديمية التدريب البريطانية • PEA",
                "Ambesa • ويسي توجو • حملات العروض",
            ),
        ),
        WorkAlbumItem(
            id = "album_instagram",
            title = "تصميمات الإنستجرام",
            countBadge = "حسابات كاملة",
            group = AlbumGroup.SOCIAL,
            description = "إدارة وتنسيق مظهر الحساب (Grid & Feed) ببوستات وإستوريات موحدة الهوية.",
            platformName = "Behance",
            platformUrl = BEHANCE_URL,
            serviceTypeForOrder = "باقات الإنستجرام / السوشيال",
            highlights = listOf(
                "تنسيق حساب ويسي توجو السياحي wesy.tago",
                "تنسيق حساب cwe2026 Smart Home & CCTV",
                "بوستات كاروسيل وإستوري بتسلسل بصري احترافي",
            ),
        ),
        WorkAlbumItem(
            id = "album_portfolio",
            title = "تصميمات البورتوفوليو",
            countBadge = "6 بروفايلات",
            group = AlbumGroup.PRINT_APPAREL,
            description = "تصميم بروفايلات الشركات والكتيبات التعريفية والملفات الهندسية.",
            platformName = "Behance",
            platformUrl = BEHANCE_URL,
            serviceTypeForOrder = "الهوية التجارية كاملة",
            highlights = listOf(
                "هيدرو للأنشطة الهندسية • WM Design",
                "Bubbly Style & Kids • Friends Garments",
                "كريم رشدي • Shadow Fine Arts",
            ),
        ),
        WorkAlbumItem(
            id = "album_apparel",
            title = "تصميمات التيشرتات والهودي",
            countBadge = "9 تصاميم",
            group = AlbumGroup.PRINT_APPAREL,
            description = "تصاميم طباعة للملابس واليونيفورم الطبي والهوديز والملابس الرياضية.",
            platformName = "Behance",
            platformUrl = BEHANCE_URL,
            serviceTypeForOrder = "تصميم قماش وتيشرتات وهدايا",
            highlights = listOf(
                "يونيفورم وتيشرتات Dental Clinic",
                "هودي أنابيش بابوس • سويت شيرت فرولي",
                "تيشرتات Adventurers Club & Cherry Corvette",
            ),
        ),
        WorkAlbumItem(
            id = "album_print",
            title = "مطبوعات وتغليف",
            countBadge = "أعمال مطبوعة",
            group = AlbumGroup.PRINT_APPAREL,
            description = "نماذج منفذة ومطبوعة فعلياً تشمل أغلفة الكتب، عبوات التغليف، والملابس.",
            platformName = "Behance",
            platformUrl = BEHANCE_URL,
            serviceTypeForOrder = "الباكدجنج والمطبوعات",
            highlights = listOf(
                "غلاف رواية قصر الحب المطبوع",
                "داي لاين علبة تغليف Golobal MBA Welding",
                "طباعة هوديز Vines & Curvy • إعلانات EA FC24",
            ),
        ),
        WorkAlbumItem(
            id = "album_outdoor",
            title = "تصميم أوت دور ولافتات",
            countBadge = "لوحات طرق",
            group = AlbumGroup.PRINT_APPAREL,
            description = "تصميم لافتات الشوارع واللوحات الإعلانية الكبرى وواجهات المحلات.",
            platformName = "Behance",
            platformUrl = BEHANCE_URL,
            serviceTypeForOrder = "تصميم بانر واجهة",
            highlights = listOf(
                "لوحة طرق ولافتة صيدلية أرساني",
                "واجهة وبانر Step Gym 24 Hours",
                "ملفات جاهزة للطباعة الخارجية بمقاسات كبيرة",
            ),
        ),
        WorkAlbumItem(
            id = "album_websites",
            title = "تصميم المواقع الإلكترونية",
            countBadge = "مواقع حية",
            group = AlbumGroup.WEB_REVIEWS,
            description = "تصميم واجهات وتجارب مستخدم احترافية للمواقع والمتاجر الإلكترونية.",
            platformName = "Behance",
            platformUrl = BEHANCE_URL,
            serviceTypeForOrder = "إنشاء / متابعة / حماية موقع",
            highlights = listOf(
                "موقع السياحة Trust Way Travel",
                "متجر الدراجات Bescletta Quantum Cycle",
                "توافق كامل مع الجوال وأحدث تقنيات الحماية",
            ),
        ),
        WorkAlbumItem(
            id = "album_reviews",
            title = "تقييمات العملاء",
            countBadge = "آراء حقيقية",
            group = AlbumGroup.WEB_REVIEWS,
            description = "لقطات حقيقية لرضا عملائنا عن دقة التصميم وجودة التنفيذ وسرعة التسليم.",
            platformName = "Behance",
            platformUrl = BEHANCE_URL,
            serviceTypeForOrder = "لوجو + براندينج",
            highlights = listOf(
                "تقييمات العملاء بعد تسليم المشاريع الفعلية",
                "شهادات جودة في التصميمات والفيديوهات",
                "شراكات مستمرة مع العلامات التجارية",
            ),
        ),
    )

    val extraDesignSpecialties = listOf(
        DesignSpecialtyItem("تصميمات كتب ومجلات"),
        DesignSpecialtyItem("تصميمات كروت شخصية"),
        DesignSpecialtyItem("تصميم منتجات"),
        DesignSpecialtyItem("تصميم هايلايت"),
        DesignSpecialtyItem("تصميمات فيديوهات إعلانية"),
        DesignSpecialtyItem("فيديوهات الموشن جرافيك"),
        DesignSpecialtyItem("مونتاج فيديو احترافي"),
        DesignSpecialtyItem("فيديوهات الأنيميشن كرتون"),
        DesignSpecialtyItem("تصميم المواقع الإلكترونية"),
        DesignSpecialtyItem("رسم وأعمال يدوية"),
        DesignSpecialtyItem("تصميمات بروشور وفلاير"),
        DesignSpecialtyItem("تصميمات إستيكرات"),
        DesignSpecialtyItem("رسم كرتون وماكيت"),
        DesignSpecialtyItem("تصميم ليبل ملابس ومنتجات"),
        DesignSpecialtyItem("تصميمات القماش"),
        DesignSpecialtyItem("تصميم مجات وهدايا"),
        DesignSpecialtyItem("تصميم تابلوهات"),
        DesignSpecialtyItem("تصميمات شنط مكياج"),
        DesignSpecialtyItem("تصميم ريفيوهات"),
        DesignSpecialtyItem("الذكاء الاصطناعي"),
        DesignSpecialtyItem("تصميم أغلفة الفيديوهات"),
        DesignSpecialtyItem("فيديوهات سلايد شو وانترو"),
        DesignSpecialtyItem("تصميمات فوتوغرافية"),
        DesignSpecialtyItem("تصميمات البريزنتيشن والانفوجراف"),
        DesignSpecialtyItem("تصميم بطاقات رسمية"),
        DesignSpecialtyItem("تصميمات بطاقات المناسبات"),
        DesignSpecialtyItem("تصميم قسائم الشراء"),
        DesignSpecialtyItem("تصميمات أغلفة اليوتيوب"),
        DesignSpecialtyItem("مشاريع التخرج"),
        DesignSpecialtyItem("تصميم توتي باج"),
        DesignSpecialtyItem("تصميمات كوفرات الفيسبوك"),
        DesignSpecialtyItem("تصميمات إستوري الإنستجرام"),
    )

    val workSamples = listOf(
        WorkSampleItem(
            id = "sample_branding",
            title = "الشعارات والهويات البصرية والبراندينج",
            categoryLabel = "Behance • الهوية البصرية",
            description = "نماذج متكاملة من الشعارات العربية والإنجليزية، والهويات التجارية، والمطبوعات، وتصاميم الباكدجنج.",
            platformName = "Behance",
            platformUrl = "https://www.behance.net/yousraaboalsoud",
            serviceTypeForOrder = "لوجو + براندينج / الهوية التجارية",
            highlights = listOf("تصميم الشعارات والخط العربي", "البراندينج وتطبيقات الموك أب", "تصميم المطبوعات والباكدجنج"),
        ),
        WorkSampleItem(
            id = "sample_social",
            title = "تصميمات السوشيال ميديا والإنستجرام",
            categoryLabel = "Instagram • السوشيال ميديا",
            description = "نماذج حملات إعلانية، بوستات يومية، وإستوريات متناسقة الهوية البصرية لمختلف الأنشطة التجارية.",
            platformName = "Instagram",
            platformUrl = "https://www.instagram.com/yousra.graphic.designer/",
            serviceTypeForOrder = "باقات الإنستجرام / السوشيال ميديا",
            highlights = listOf("تصاميم بوستات وإعلانات احترافية", "تنسيق هويات الحسابات", "تصميمات الإستوري والبانرات"),
        ),
        WorkSampleItem(
            id = "sample_video_motion",
            title = "الفيديوهات الإعلانية والموشن والأنيميشن AI",
            categoryLabel = "TikTok • الفيديو و AI",
            description = "نماذج ريلز إعلانية، مونتاج، موشن جرافيك، وتحريك شخصيات كرتونية باستخدام الذكاء الاصطناعي.",
            platformName = "TikTok",
            platformUrl = "https://www.tiktok.com/@yousra.graphic.designer1",
            serviceTypeForOrder = "فيديوهات إعلانية وموشن و AI",
            highlights = listOf("فيديوهات إعلانية وريلز 30 ثانية", "موشن جرافيك وتحريك شخصيات", "فيديوهات أنيميشن بالذكاء الاصطناعي AI"),
        ),
        WorkSampleItem(
            id = "sample_campaigns",
            title = "أعمال الدعاية والإعلان والمواقع الإلكترونية",
            categoryLabel = "Facebook • دعاية ومواقع",
            description = "نماذج مطبوعات إعلانية، بانرات واجهات، وتجارب تصميم وتطوير المواقع والمتاجر الإلكترونية.",
            platformName = "Facebook",
            platformUrl = "https://www.facebook.com/yousra.graphic.designer1/",
            serviceTypeForOrder = "تصميم / إنشاء موقع إلكتروني",
            highlights = listOf("بروشورات وفلايرات وبانرات", "تصميم صفحات هبوط ومتاجر إلكترونية", "حلول الحماية والأمن السيبراني"),
        ),
    )

    val serviceOverviews = listOf(
        ServiceOverviewItem(
            id = "srv_all_designs",
            title = "كافة التصميمات والهوية البصرية",
            subtitle = "تصميم الشعارات، البراندينج، الهوية التجارية الكاملة، الباكدجنج والمطبوعات",
            category = PortfolioCategory.DESIGNS,
            linkedServiceCategory = ServiceCategory.ALL_DESIGNS,
            highlights = listOf(
                "لوجو + براندينج أو لوجو عربي وموك أب وألوان طباعة",
                "الهوية التجارية كاملة (تصميم مطبوعات)",
                "الباكدجنج، البروشور، الفلاير، والبانرات",
            ),
        ),
        ServiceOverviewItem(
            id = "srv_instagram",
            title = "باقات الإنستجرام المتكاملة (1 - 9)",
            subtitle = "إدارة وتصميم محتوى حسابات الإنستجرام بين البوستات والريلز والإستوري",
            category = PortfolioCategory.SOCIAL_VIDEO,
            linkedServiceCategory = ServiceCategory.INSTAGRAM,
            highlights = listOf(
                "9 باقات شهرية مرنة تناسب كل حجم عمل",
                "تصميمات سوشيال + فيديوهات 30 ثانية + إستوري",
                "تسليم منظم وفق جدول شهري محدد",
            ),
        ),
        ServiceOverviewItem(
            id = "srv_social_media",
            title = "باقات تصميمات السوشيال ميديا",
            subtitle = "تصميمات بوستات السوشيال ميديا الاحترافية المتوافقة مع هوية العلامة التجارية",
            category = PortfolioCategory.SOCIAL_VIDEO,
            linkedServiceCategory = ServiceCategory.SOCIAL_MEDIA,
            highlights = listOf(
                "باقات شهرية: 10 أو 20 أو 30 تصميم سوشيال",
                "تصميم بصري موحد وجاذب للجمهور",
                "تناسب الصفحات النشطة والمتاجر الإلكترونية",
            ),
        ),
        ServiceOverviewItem(
            id = "srv_ads_montage",
            title = "الفيديوهات الإعلانية والمونتاج",
            subtitle = "إنتاج الفيديوهات الإعلانية ومونتاج الريلز والمقاطع الاحترافية (30 ثانية)",
            category = PortfolioCategory.SOCIAL_VIDEO,
            linkedServiceCategory = ServiceCategory.ADS_MONTAGE,
            highlights = listOf(
                "باقات الفيديوهات الإعلانية الاحترافية",
                "باقات فيديوهات المونتاج والإخراج السريع",
                "إيقاع جذاب وصورة احترافية جاهزة للنشر",
            ),
        ),
        ServiceOverviewItem(
            id = "srv_motion_ai",
            title = "الموشن جرافيك والأنيميشن و AI",
            subtitle = "تحريك الشخصيات والموشن جرافيك وإنتاج فيديوهات الذكاء الاصطناعي الإبداعية",
            category = PortfolioCategory.SOCIAL_VIDEO,
            linkedServiceCategory = ServiceCategory.MOTION_AI,
            highlights = listOf(
                "فيديوهات موشن جرافيك بمختلف المدد الزمنية",
                "فيديوهات أنيميشن وموشن بتقنيات الذكاء الاصطناعي AI",
                "رسم الشخصيات الكرتونية والتحريك الإبداعي",
            ),
        ),
        ServiceOverviewItem(
            id = "srv_web_creation",
            title = "إنشاء المواقع والمتاجر الإلكترونية",
            subtitle = "تصميم وبرمجة صفحات الهبوط والمواقع التعريفية والمتاجر الإلكترونية المتكاملة",
            category = PortfolioCategory.WEBSITES,
            linkedServiceCategory = ServiceCategory.WEB_CREATION,
            highlights = listOf(
                "صفحة هبوط (Landing Page) أو موقع تعريفي متكامل",
                "متجر إلكتروني بسلة ودفع أونلاين وشحن وتوافق شامل",
                "أنظمة حجز وبرمجة خاصة حسب متطلبات المشروع",
            ),
        ),
        ServiceOverviewItem(
            id = "srv_web_maintenance",
            title = "متابعة وصيانة المواقع الإلكترونية",
            subtitle = "باقات شهرية لضمان استقرار وسرعة الموقع والنسخ الاحتياطي وتقارير الأداء",
            category = PortfolioCategory.WEBSITES,
            linkedServiceCategory = ServiceCategory.WEB_MAINTENANCE,
            highlights = listOf(
                "تحديث ووردبريس والإضافات والنسخ الاحتياطي الأسبوعي أو اليومي",
                "فحص الأمان وتحسين السرعة وتقارير الزيارات",
                "متابعة مستمرة والسيو الشهري للمتاجر والمواقع الكبيرة",
            ),
        ),
        ServiceOverviewItem(
            id = "srv_web_security",
            title = "حماية المواقع والأمن السيبراني",
            subtitle = "تأمين المواقع والمتاجر ضد الاختراق والفيروسات واختبارات فحص الثغرات",
            category = PortfolioCategory.WEBSITES,
            linkedServiceCategory = ServiceCategory.WEB_SECURITY,
            highlights = listOf(
                "شهادة SSL + Cloudflare + إضافات حماية ووردبريس",
                "حلول حماية متقدمة والنسخ الاحتياطي التلقائي اليومي",
                "إزالة الفيروسات واختبار الاختراق (Penetration Testing)",
            ),
        ),
    )

    val pricePackages = listOf(
        // 1. كافة التصميمات (السعر ثابت والدفع مقدم)
        PricePackage(
            id = "des_logo_brand",
            title = "لوجو + براندينج",
            subGroup = "الشعارات والهوية البصرية",
            category = ServiceCategory.ALL_DESIGNS,
            priceDisplay = "4,000 جنيه مصري",
            numericPriceEgp = 4000,
            billingNote = "السعر ثابت والدفع مقدم",
            isPopular = true,
            deliverables = listOf("تصميم الشعار الكامل مع البراندينج", "السعر ثابت والدفع مقدم"),
        ),
        PricePackage(
            id = "des_logo_mockup",
            title = "لوجو + موكب + ألوان طباعة",
            subGroup = "الشعارات والهوية البصرية",
            category = ServiceCategory.ALL_DESIGNS,
            priceDisplay = "2,500 جنيه مصري",
            numericPriceEgp = 2500,
            billingNote = "السعر ثابت والدفع مقدم",
            deliverables = listOf("تصميم شعار + عرض موك أب + ألوان الطباعة", "السعر ثابت والدفع مقدم"),
        ),
        PricePackage(
            id = "des_logo_arabic",
            title = "لوجو عربي",
            subGroup = "الشعارات والهوية البصرية",
            category = ServiceCategory.ALL_DESIGNS,
            priceDisplay = "2,000 جنيه مصري",
            numericPriceEgp = 2000,
            billingNote = "السعر ثابت والدفع مقدم",
            deliverables = listOf("تصميم لوجو خط عربي احترافي", "السعر ثابت والدفع مقدم"),
        ),
        PricePackage(
            id = "des_full_identity",
            title = "الهوية التجارية كاملة (تصميم مطبوعات)",
            subGroup = "الشعارات والهوية البصرية",
            category = ServiceCategory.ALL_DESIGNS,
            priceDisplay = "8,000 جنيه مصري",
            numericPriceEgp = 8000,
            billingNote = "السعر ثابت والدفع مقدم",
            isPopular = true,
            deliverables = listOf("تصميم الهوية التجارية الكاملة والمطبوعات", "السعر ثابت والدفع مقدم"),
        ),
        PricePackage(
            id = "des_packaging",
            title = "الباكدجنج (اعتماداً على المشروع)",
            subGroup = "المطبوعات والباكدجنج والبانرات",
            category = ServiceCategory.ALL_DESIGNS,
            priceDisplay = "بدايةً من 2,000 جنيه مصري",
            numericPriceEgp = 2000,
            billingNote = "اعتماداً على المشروع • الدفع مقدم",
            deliverables = listOf("تصميم عبوات وتغليف المنتجات", "السعر يبدأ من 2000 جنيه حسب المشروع"),
        ),
        PricePackage(
            id = "des_typography",
            title = "تصميم تايبو جراف",
            subGroup = "المطبوعات والباكدجنج والبانرات",
            category = ServiceCategory.ALL_DESIGNS,
            priceDisplay = "1,250 جنيه مصري",
            numericPriceEgp = 1250,
            billingNote = "السعر ثابت والدفع مقدم",
            deliverables = listOf("تصميم تايبوجرافي عربي فني", "السعر ثابت والدفع مقدم"),
        ),
        PricePackage(
            id = "des_brochure",
            title = "تصميم البروشور والفلاير",
            subGroup = "المطبوعات والباكدجنج والبانرات",
            category = ServiceCategory.ALL_DESIGNS,
            priceDisplay = "1,000 جنيه مصري",
            numericPriceEgp = 1000,
            billingNote = "السعر ثابت والدفع مقدم",
            deliverables = listOf("تصميم بروشور أو فلاير جاهز للطباعة", "السعر ثابت والدفع مقدم"),
        ),
        PricePackage(
            id = "des_website",
            title = "تصميم مواقع إلكترونية",
            subGroup = "المطبوعات والباكدجنج والبانرات",
            category = ServiceCategory.ALL_DESIGNS,
            priceDisplay = "3,500 جنيه مصري",
            numericPriceEgp = 3500,
            billingNote = "السعر ثابت والدفع مقدم",
            deliverables = listOf("تصميم واجهات مواقع إلكترونية", "السعر ثابت والدفع مقدم"),
        ),
        PricePackage(
            id = "des_facade_banner",
            title = "تصميم بانر واجهة",
            subGroup = "المطبوعات والباكدجنج والبانرات",
            category = ServiceCategory.ALL_DESIGNS,
            priceDisplay = "1,250 جنيه مصري",
            numericPriceEgp = 1250,
            billingNote = "السعر ثابت والدفع مقدم",
            deliverables = listOf("تصميم بانر واجهة للمحلات والشركات", "السعر ثابت والدفع مقدم"),
        ),
        PricePackage(
            id = "des_web_banner",
            title = "تصميم بانر إلكتروني",
            subGroup = "المطبوعات والباكدجنج والبانرات",
            category = ServiceCategory.ALL_DESIGNS,
            priceDisplay = "500 جنيه مصري",
            numericPriceEgp = 500,
            billingNote = "السعر ثابت والدفع مقدم",
            deliverables = listOf("تصميم بانر إلكتروني للمواقع والإعلانات", "السعر ثابت والدفع مقدم"),
        ),
        PricePackage(
            id = "des_apparel",
            title = "تصميم قماش وتيشرتات وهدايا",
            subGroup = "المطبوعات والباكدجنج والبانرات",
            category = ServiceCategory.ALL_DESIGNS,
            priceDisplay = "500 جنيه مصري",
            numericPriceEgp = 500,
            billingNote = "السعر ثابت والدفع مقدم",
            deliverables = listOf("تصميمات طباعة على القماش والتيشرتات والهدايا", "السعر ثابت والدفع مقدم"),
        ),

        // 2. باقات الإنستجرام (1 إلى 9)
        PricePackage(
            id = "ig_1",
            title = "باقة الإنستجرام (1)",
            subGroup = "المستوى الأساسي (1 - 3)",
            category = ServiceCategory.INSTAGRAM,
            priceDisplay = "1,500 جنيه مصري",
            numericPriceEgp = 1500,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("1 تصميم سوشيال", "1 تصميم فيديو إعلاني (30 ثانية)"),
        ),
        PricePackage(
            id = "ig_2",
            title = "باقة الإنستجرام (2)",
            subGroup = "المستوى الأساسي (1 - 3)",
            category = ServiceCategory.INSTAGRAM,
            priceDisplay = "2,500 جنيه مصري",
            numericPriceEgp = 2500,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("2 تصميم سوشيال", "2 تصميم فيديو إعلاني (30 ثانية)"),
        ),
        PricePackage(
            id = "ig_3",
            title = "باقة الإنستجرام (3)",
            subGroup = "المستوى الأساسي (1 - 3)",
            category = ServiceCategory.INSTAGRAM,
            priceDisplay = "3,000 جنيه مصري",
            numericPriceEgp = 3000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("5 تصميم سوشيال", "2 تصميم فيديو إعلاني (30 ثانية)"),
        ),
        PricePackage(
            id = "ig_4",
            title = "باقة الإنستجرام (4)",
            subGroup = "المستوى المتوسط (4 - 6)",
            category = ServiceCategory.INSTAGRAM,
            priceDisplay = "5,000 جنيه مصري",
            numericPriceEgp = 5000,
            billingNote = "باقة شهرية والدفع مقدم",
            isPopular = true,
            deliverables = listOf("8 تصميم سوشيال", "2 تصميم فيديو إعلاني (30 ثانية)", "1 تصميم إستوري"),
        ),
        PricePackage(
            id = "ig_5",
            title = "باقة الإنستجرام (5)",
            subGroup = "المستوى المتوسط (4 - 6)",
            category = ServiceCategory.INSTAGRAM,
            priceDisplay = "7,000 جنيه مصري",
            numericPriceEgp = 7000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("12 تصميم سوشيال", "4 تصميم فيديو إعلاني (30 ثانية)", "2 تصميم إستوري"),
        ),
        PricePackage(
            id = "ig_6",
            title = "باقة الإنستجرام (6)",
            subGroup = "المستوى المتوسط (4 - 6)",
            category = ServiceCategory.INSTAGRAM,
            priceDisplay = "9,000 جنيه مصري",
            numericPriceEgp = 9000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("20 تصميم سوشيال", "4 تصميم فيديو إعلاني (30 ثانية)", "2 تصميم إستوري"),
        ),
        PricePackage(
            id = "ig_7",
            title = "باقة الإنستجرام (7)",
            subGroup = "المستوى المتقدم (7 - 9)",
            category = ServiceCategory.INSTAGRAM,
            priceDisplay = "10,000 جنيه مصري",
            numericPriceEgp = 10000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("30 تصميم سوشيال", "4 تصميم فيديو إعلاني (30 ثانية)", "4 تصميم إستوري"),
        ),
        PricePackage(
            id = "ig_8",
            title = "باقة الإنستجرام (8)",
            subGroup = "المستوى المتقدم (7 - 9)",
            category = ServiceCategory.INSTAGRAM,
            priceDisplay = "12,000 جنيه مصري",
            numericPriceEgp = 12000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("30 تصميم سوشيال", "6 تصميم فيديو إعلاني (30 ثانية)", "6 تصميم إستوري"),
        ),
        PricePackage(
            id = "ig_9",
            title = "باقة الإنستجرام (9)",
            subGroup = "المستوى المتقدم (7 - 9)",
            category = ServiceCategory.INSTAGRAM,
            priceDisplay = "15,000 جنيه مصري",
            numericPriceEgp = 15000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("30 تصميم سوشيال", "8 تصميم فيديو إعلاني (30 ثانية)", "8 تصميم إستوري"),
        ),

        // 3. باقات السوشيال ميديا (1 إلى 3)
        PricePackage(
            id = "sm_1",
            title = "باقة السوشيال ميديا (1)",
            category = ServiceCategory.SOCIAL_MEDIA,
            priceDisplay = "4,000 جنيه مصري",
            numericPriceEgp = 4000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("10 تصميم سوشيال"),
        ),
        PricePackage(
            id = "sm_2",
            title = "باقة السوشيال ميديا (2)",
            category = ServiceCategory.SOCIAL_MEDIA,
            priceDisplay = "6,000 جنيه مصري",
            numericPriceEgp = 6000,
            billingNote = "باقة شهرية والدفع مقدم",
            isPopular = true,
            deliverables = listOf("20 تصميم سوشيال"),
        ),
        PricePackage(
            id = "sm_3",
            title = "باقة السوشيال ميديا (3)",
            category = ServiceCategory.SOCIAL_MEDIA,
            priceDisplay = "7,000 جنيه مصري",
            numericPriceEgp = 7000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("30 تصميم سوشيال"),
        ),

        // 4. باقات الفيديوهات الإعلانية والمونتاج
        PricePackage(
            id = "adv_1",
            title = "باقة الفيديوهات الإعلانية (1)",
            subGroup = "باقات الفيديوهات الإعلانية",
            category = ServiceCategory.ADS_MONTAGE,
            priceDisplay = "4,000 جنيه مصري",
            numericPriceEgp = 4000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("2 تصميم فيديو إعلاني (30 ثانية)"),
        ),
        PricePackage(
            id = "adv_2",
            title = "باقة الفيديوهات الإعلانية (2)",
            subGroup = "باقات الفيديوهات الإعلانية",
            category = ServiceCategory.ADS_MONTAGE,
            priceDisplay = "5,000 جنيه مصري",
            numericPriceEgp = 5000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("3 تصميم فيديو إعلاني (30 ثانية)"),
        ),
        PricePackage(
            id = "adv_3",
            title = "باقة الفيديوهات الإعلانية (3)",
            subGroup = "باقات الفيديوهات الإعلانية",
            category = ServiceCategory.ADS_MONTAGE,
            priceDisplay = "6,000 جنيه مصري",
            numericPriceEgp = 6000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("4 تصميم فيديو إعلاني (30 ثانية)"),
        ),
        PricePackage(
            id = "mon_1",
            title = "باقة فيديوهات المونتاج (1)",
            subGroup = "باقات فيديوهات المونتاج",
            category = ServiceCategory.ADS_MONTAGE,
            priceDisplay = "3,000 جنيه مصري",
            numericPriceEgp = 3000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("2 مونتاج فيديو (30 ثانية)"),
        ),
        PricePackage(
            id = "mon_2",
            title = "باقة فيديوهات المونتاج (2)",
            subGroup = "باقات فيديوهات المونتاج",
            category = ServiceCategory.ADS_MONTAGE,
            priceDisplay = "5,000 جنيه مصري",
            numericPriceEgp = 5000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("4 مونتاج فيديو (30 ثانية)"),
        ),
        PricePackage(
            id = "mon_3",
            title = "باقة فيديوهات المونتاج (3)",
            subGroup = "باقات فيديوهات المونتاج",
            category = ServiceCategory.ADS_MONTAGE,
            priceDisplay = "7,000 جنيه مصري",
            numericPriceEgp = 7000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("6 مونتاج فيديو (30 ثانية)"),
        ),

        // 5. باقات الفيديوهات الموشن والأنيميشن و AI
        PricePackage(
            id = "mot_1",
            title = "باقة الفيديوهات الموشن (1)",
            subGroup = "باقات الفيديوهات الموشن",
            category = ServiceCategory.MOTION_AI,
            priceDisplay = "1,500 جنيه مصري",
            numericPriceEgp = 1500,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("15 ثانية • تصميم فيديو موشن جرافيك"),
        ),
        PricePackage(
            id = "mot_2",
            title = "باقة الفيديوهات الموشن (2)",
            subGroup = "باقات الفيديوهات الموشن",
            category = ServiceCategory.MOTION_AI,
            priceDisplay = "2,500 جنيه مصري",
            numericPriceEgp = 2500,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("30 ثانية • تصميم فيديو موشن جرافيك"),
        ),
        PricePackage(
            id = "mot_3",
            title = "باقة الفيديوهات الموشن (3)",
            subGroup = "باقات الفيديوهات الموشن",
            category = ServiceCategory.MOTION_AI,
            priceDisplay = "4,500 جنيه مصري",
            numericPriceEgp = 4500,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("دقيقة كاملة • تصميم فيديو موشن جرافيك"),
        ),
        PricePackage(
            id = "ai_1",
            title = "باقة فيديوهات الأنيميشن و AI (1)",
            subGroup = "باقات الأنيميشن و AI",
            category = ServiceCategory.MOTION_AI,
            priceDisplay = "2,000 جنيه مصري",
            numericPriceEgp = 2000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("10 ثانية • تصميم فيديو موشن جرافيك AI"),
        ),
        PricePackage(
            id = "ai_2",
            title = "باقة فيديوهات الأنيميشن و AI (2)",
            subGroup = "باقات الأنيميشن و AI",
            category = ServiceCategory.MOTION_AI,
            priceDisplay = "3,500 جنيه مصري",
            numericPriceEgp = 3500,
            billingNote = "باقة شهرية والدفع مقدم",
            isPopular = true,
            deliverables = listOf("30 ثانية • تصميم فيديو موشن جرافيك AI"),
        ),
        PricePackage(
            id = "ai_3",
            title = "باقة فيديوهات الأنيميشن و AI (3)",
            subGroup = "باقات الأنيميشن و AI",
            category = ServiceCategory.MOTION_AI,
            priceDisplay = "5,000 جنيه مصري",
            numericPriceEgp = 5000,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf("دقيقة كاملة • تصميم فيديو موشن جرافيك AI"),
        ),

        // 6. باقات إنشاء المواقع الإلكترونية
        PricePackage(
            id = "web_1",
            title = "باقة (1): صفحة هبوط (Landing Page)",
            category = ServiceCategory.WEB_CREATION,
            priceDisplay = "8,000 جنيه مصري",
            numericPriceEgp = 8000,
            billingNote = "وقت التنفيذ من شهر لـ 4 شهور والدفع مقدم",
            deliverables = listOf("صفحة واحدة لخدمة أو عرض معين", "متوافق مع الكمبيوتر فقط"),
        ),
        PricePackage(
            id = "web_2",
            title = "باقة (2): موقع تعريفي بسيط",
            category = ServiceCategory.WEB_CREATION,
            priceDisplay = "25,000 جنيه مصري",
            numericPriceEgp = 25000,
            billingNote = "وقت التنفيذ من شهر لـ 4 شهور والدفع مقدم",
            deliverables = listOf(
                "4 صفحات (الصفحة الرئيسية وعن الشركة والخدمات والتواصل)",
                "متوافق مع الكمبيوتر والموبايل",
            ),
        ),
        PricePackage(
            id = "web_3",
            title = "باقة (3): متجر إلكتروني",
            category = ServiceCategory.WEB_CREATION,
            priceDisplay = "60,000 جنيه مصري أو أكثر",
            numericPriceEgp = 60000,
            billingNote = "وقت التنفيذ من شهر لـ 4 شهور والدفع مقدم",
            isPopular = true,
            deliverables = listOf(
                "منتجات وسلة ودفع أونلاين وشحن",
                "15 صفحة + 50 مقال",
                "متوافق مع الموبايل والتاب والكمبيوتر",
            ),
        ),
        PricePackage(
            id = "web_4",
            title = "باقة (4): موقع مخصص أو نظام حجز وبرمجة خاصة",
            category = ServiceCategory.WEB_CREATION,
            priceDisplay = "ابتداءً من 80,000 جنيه مصري",
            numericPriceEgp = 80000,
            billingNote = "وقت التنفيذ من شهر لـ 4 شهور والدفع مقدم",
            deliverables = listOf(
                "منتجات وسلة ودفع أونلاين وشحن",
                "25 صفحة + 100 مقال",
                "متوافق مع الموبايل والتاب والكمبيوتر",
            ),
        ),

        // 7. باقات متابعة المواقع الإلكترونية
        PricePackage(
            id = "maint_1",
            title = "باقة (1): متابعة أساسية",
            category = ServiceCategory.WEB_MAINTENANCE,
            priceDisplay = "3,500 جنيه في الشهر",
            numericPriceEgp = 3500,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf(
                "تحديث ووردبريس والقوالب والإضافات",
                "نسخ احتياطي أسبوعي",
                "مراقبة إن الموقع شغال ومش واقع",
                "حل المشاكل البسيطة",
            ),
        ),
        PricePackage(
            id = "maint_2",
            title = "باقة (2): متابعة متوسطة",
            category = ServiceCategory.WEB_MAINTENANCE,
            priceDisplay = "5,500 جنيه في الشهر",
            numericPriceEgp = 5500,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf(
                "كل اللي في الأساسية، مع نسخ احتياطي يومي",
                "فحص أمان دوري وإزالة الفيروسات لو ظهرت",
                "تحسين سرعة الموقع",
                "تقرير شهري بسيط عن الزيارات والأداء",
                "تعديلات صغيرة على المحتوى، زي إضافة صفحة أو تغيير صور",
            ),
        ),
        PricePackage(
            id = "maint_3",
            title = "باقة (3): متابعة متقدمة للمتاجر والمواقع الكبيرة",
            category = ServiceCategory.WEB_MAINTENANCE,
            priceDisplay = "15,500 جنيه في الشهر أو أكثر",
            numericPriceEgp = 15500,
            billingNote = "باقة شهرية والدفع مقدم",
            deliverables = listOf(
                "مراقبة على مدار الساعة واستجابة سريعة للأعطال",
                "متابعة المدفوعات والمخزون في المتجر",
                "سيو شهري ومتابعة ترتيب الموقع",
                "ساعات تطوير شهرية للتعديلات الأكبر",
            ),
        ),

        // 8. أسعار حماية المواقع الإلكترونية
        PricePackage(
            id = "sec_1",
            title = "باقة (1): حماية أساسية مع باقات الإنشاء",
            category = ServiceCategory.WEB_SECURITY,
            priceDisplay = "مجانية / ضمن باقة الإنشاء",
            billingNote = "الدفع مقدم",
            deliverables = listOf(
                "شهادة SSL، وغالباً بتيجي مجاناً مع الاستضافة",
                "إضافات حماية مجانية لووردبريس زي Wordfence أو Really Simple Security",
                "Cloudflare بالخطة المجانية، وفيها حماية من الهجمات البسيطة وإخفاء IP السيرفر",
            ),
        ),
        PricePackage(
            id = "sec_2",
            title = "باقة (2): حماية متوسطة",
            category = ServiceCategory.WEB_SECURITY,
            priceDisplay = "من 1,000 إلى 7,000 جنيه/سنة",
            billingNote = "الدفع مقدم",
            deliverables = listOf(
                "Wordfence Premium مقابل 9,000 جنيه مصري",
                "Cloudflare Pro مقابل 5,000 جنيه شهرياً",
                "نسخ احتياطي تلقائي يومي، بيكون مدمج في الاستضافة",
            ),
        ),
        PricePackage(
            id = "sec_3",
            title = "باقة (3): حماية متقدمة وتنظيف واختراق",
            category = ServiceCategory.WEB_SECURITY,
            priceDisplay = "من 30,000 جنيه في السنة وأكثر",
            numericPriceEgp = 30000,
            billingNote = "الدفع مقدم",
            deliverables = listOf(
                "خدمات زي Sucuri مقابل 30,000 جنيه في السنة أو أكثر",
                "مراقبة مستمرة وإزالة الفيروسات لو الموقع اتخترق",
            ),
        ),
        PricePackage(
            id = "sec_4",
            title = "باقة (4): خدمات الشركات المتخصصة في مصر",
            category = ServiceCategory.WEB_SECURITY,
            priceDisplay = "30,000 جنيه في السنة أو أكثر",
            numericPriceEgp = 30000,
            billingNote = "الدفع مقدم",
            deliverables = listOf(
                "فحص الثغرات واختبار الاختراق (Penetration Testing) مقابل 30,000 في السنة أو أكثر حسب حجم الموقع",
                "مناسب للمتاجر الكبيرة والأنظمة اللي فيها بيانات حساسة",
            ),
        ),
    )

    val quickOrderServiceTypes = listOf(
        "لوجو + براندينج",
        "الهوية التجارية كاملة",
        "باقات الإنستجرام / السوشيال",
        "فيديوهات إعلانية ومونتاج",
        "موشن جرافيك و AI",
        "إنشاء / متابعة / حماية موقع",
    )
}
