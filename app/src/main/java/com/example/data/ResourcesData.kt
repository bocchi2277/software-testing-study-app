package com.example.data

data class StudyResource(
    val id: String,
    val cat: String,
    val title: String,
    val url: String,
    val desc: String,
    val level: String,
    val lang: String,
    val ch: List<Int> = emptyList(),
    val top: Boolean = false,
    val topics: List<String> = emptyList()
) {
    /** مصدر عام (موسوم بثلاثة فصول أو أكثر): لا يُعرض داخل صفحات الفصول، ويبقى في شاشة «المصادر». */
    val isGeneral: Boolean get() = ch.size >= ResourcesData.GENERAL_MIN_CHAPTERS
}

object ResourcesData {
    /** عدد الفصول الذي يُعدّ عنده المصدر «عاماً» وليس خاصاً بفصل. */
    const val GENERAL_MIN_CHAPTERS = 3

    /** ترتيب الفئات داخل صفحات الفصول لضمان التنوع: ملخصات/مستودعات، ثم تعلّم، ثم فيديو، ثم أدوات. */
    private fun catRank(cat: String): Int = when (cat) {
        "ملخصات ومستودعات" -> 0
        "تعلّم" -> 1
        "فيديو" -> 2
        else -> 3
    }

    private fun topicMatchRank(resource: StudyResource, topicId: String): Int = when {
        topicId in resource.topics -> 0
        resource.topics.isEmpty() -> 1
        else -> 2
    }

    private fun langRank(resource: StudyResource): Int = if (resource.lang == "ar") 0 else 1

    /**
     * مصادر الفصل وحده: تُستبعد المصادر العامة (الموسومة بثلاثة فصول أو أكثر).
     * الترتيب: توازن بين العربية والإنجليزية، ثم الملخصات والمستودعات والتعلّم والفيديو والأدوات.
     */
    fun forChapter(chapter: Int, limit: Int = 10): List<StudyResource> =
        RESOURCES
            .filter { chapter in it.ch && !it.isGeneral }
            .sortedWith(
                compareBy(
                    { langRank(it) },
                    { catRank(it.cat) },
                    { it.ch.size }
                )
            )
            .take(limit)

    /**
     * مصادر الموضوع داخل الفصل: تعرض المصادر الموسومة برمز الموضوع أولاً، مع تقديم المصادر العربية
     * والملخصات/المستودعات المتنوعة واستبعاد المصادر العامة للمنهج كله.
     */
    fun forTopic(chapter: Int, topicId: String, limit: Int = 8): List<StudyResource> =
        RESOURCES
            .filter { chapter in it.ch && !it.isGeneral }
            .sortedWith(
                compareBy(
                    { topicMatchRank(it, topicId) },
                    { langRank(it) },
                    { catRank(it.cat) },
                    { it.ch.size }
                )
            )
            .take(limit)

    val RES_CATS: List<String> = listOf(
        "رسمي",
        "ملخصات ومستودعات",
        "تعلّم",
        "فيديو",
        "أتمتة",
        "API وقواعد بيانات",
        "أداء وأمان",
        "تدريب عملي",
        "أساسيات تقنية",
        "مجتمع ووظائف"
    )

    val RESOURCES: List<StudyResource> = listOf(
        // رسمي
        StudyResource("istqb-ctfl", "رسمي", "ISTQB — CTFL v4.0 (المنهج والعينات A–D)", "https://istqb.org/certifications/certified-tester-foundation-level-ctfl-v4-0/", "الصفحة الرسمية للشهادة: المنهج v4.0.1 ونماذج الامتحان الرسمية A وB وC وD بالإجابات. ابدأ بتحميل المنهج وقراءته.", "مبتدئ", "en", listOf(1, 2, 3, 4, 5, 6), true),
        StudyResource("istqb-glossary", "رسمي", "ISTQB Glossary", "https://glossary.istqb.org", "القاموس الرسمي لكل مصطلحات الامتحان.", "مبتدئ", "en", top = true),
        StudyResource("istqb-home", "رسمي", "ISTQB.org — الموقع الرئيسي", "https://istqb.org/", "دليل الهيئات الوطنية ومزودي الامتحان وبقية الشهادات.", "مبتدئ", "en"),
        StudyResource("astqb", "رسمي", "ASTQB", "https://astqb.org", "الهيئة الأمريكية: توفر موارد وعينات أسئلة إضافية متوافقة مع v4.0.", "مبتدئ", "en"),
        StudyResource("estb-egypt", "رسمي", "ESTB — صفحة امتحان CTFL v4.0 الرسمية (مصر)", "https://estb.org.eg/English/Exams/CTFL-V4.0/Pages/default.aspx", "الصفحة الرسمية المباشرة لامتحان CTFL v4.0 في الهيئة المصرية (واجهة الموقع بالإنجليزية): الجدول والرسوم والتسجيل.", "مبتدئ", "ar", top = true),
        StudyResource("secc-egypt", "رسمي", "SECC — بوابة التدريب والامتحانات المعتمدة", "https://secc.org.eg/English/TrainingsAndExams/Pages/default.aspx", "صفحة الامتحانات والتدريب الرسمية بمركز SECC المعتمد في مصر (واجهة الموقع بالإنجليزية).", "مبتدئ", "ar"),
        StudyResource("ukstqb", "رسمي", "TM SQUARE: حل عينات ISTQB CTFL v4.0 (Set A & B)", "https://www.youtube.com/playlist?list=PLj5VKaW115t2hy1sRroUin0h8TVG0uP7r", "قائمة شروحات فيديو مفصلة بالإنجليزية لحل أسئلة عينات ISTQB CTFL v4.0 الرسمية مرتبة حسب كل فصل.", "متوسط", "en", listOf(1, 2, 3, 4, 5, 6)),

        // ملخصات ومستودعات (GitHub Repos, Mind Maps, Cheat Sheets)
        StudyResource("gh-mitesh-prep", "ملخصات ومستودعات", "GitHub: ISTQB CTFL 4.0 Exam Prep (ملخص كل فصل)", "https://github.com/Mitesh411/ISTQB-CTFL-4.0-EXAM-PREP", "مستودع GitHub منسّق ونشط (49+ نجمة) يضم ملف `Chapter-wise-Summary.md` وملخصات الفصول 1–6 واختبارات ومفكرة مراجعة.", "مبتدئ", "en", listOf(1, 2, 3, 4, 5, 6), true),
        StudyResource("gh-bloomikko", "ملخصات ومستودعات", "GitHub: ملاحظات وزتونة CTFL v4.0 المركزة", "https://github.com/bloomikko/ISTQB-CTFL-V4.0", "مستودع GitHub (18+ نجمة) لملاحظات مختصرة وتعريفات مركزة (22KB) للمراجعة السريعة قبل امتحان v4.0.", "مبتدئ", "en", listOf(1, 2, 3, 4, 5, 6), true),
        StudyResource("gh-iti-prep-plan", "ملخصات ومستودعات", "GitHub: خطة تحضير ISTQB CTFL v4.0 (مهندس ITI)", "https://github.com/AhmedAlyElGhannam/ISTQB-CTFL-Preparation-Plan", "مستودع من إعداد مهندس ITI يضم خطة زمنية عملية وملاحظات ومجلدات أسئلة وعينات CTFL v4.0 بالإنجليزية.", "مبتدئ", "en", listOf(1, 2, 3, 4, 5, 6)),
        StudyResource("gh-mogomaa-v4", "ملخصات ومستودعات", "ملخص ويب تفاعلي لمنهج CTFL v4.0 (GitHub Pages)", "https://mogomaa2025.github.io/istqb-Foundation-Level-V4-Summary-Web-App/", "ملخص ويب مجاني بالإنجليزية من مستودع GitHub يقسّم دروس منهج CTFL v4.0 الستة بصفحات سريعة التصفح.", "مبتدئ", "en", listOf(1, 2, 3, 4, 5, 6)),
        StudyResource("gh-anki-ctfl", "ملخصات ومستودعات", "GitHub: بطاقات Anki وعينات A–D لمنهج CTFL v4.0", "https://github.com/syafiqhadzir/anki-ctfl-v4.0", "حزمة بطاقات Anki مفتوحة المصدر (`.apkg`) بالإضافة إلى ملفات PDF للعينات الرسمية A–D بإصدار v4.0.", "مبتدئ", "en", listOf(1, 2, 3, 4, 5, 6)),
        StudyResource("istqb-mindmaps", "ملخصات ومستودعات", "خرائط ذهنية رسمية لمفاهيم ISTQB", "https://glossary.istqb.org/app/en/mind-maps/", "خرائط ذهنية رسمية من ISTQB تربط الكلمات المفتاحية لعمليات الاختبار والتقنيات والإدارة.", "مبتدئ", "en", listOf(1, 2, 3, 4, 5, 6), true),
        StudyResource("gh-awesome-testing", "ملخصات ومستودعات", "GitHub: TheJambo / awesome-testing", "https://github.com/TheJambo/awesome-testing", "أشهر مستودع مجمع (2,400+ نجمة، محدث باستمرار) يضم كتباً ومدونات وأدوات اختبار يدوي وأتمتة.", "مبتدئ", "en", top = true),
        StudyResource("gh-keploy-awesome", "ملخصات ومستودعات", "GitHub: keploy / awesome-testing", "https://github.com/keploy/awesome-testing", "مستودع GitHub يجمع قائمة مختصرة لأكثر من 100 أداة في اختبار البرمجيات والـ API والأمان.", "متوسط", "en"),
        StudyResource("gh-awesome-courses", "ملخصات ومستودعات", "GitHub: awesome-testing-courses", "https://github.com/upgundecha/awesome-testing-courses", "مستودع GitHub (480+ نجمة) يجمع دورات وورش عمل مجانية في اختبار البرمجيات والأتمتة.", "مبتدئ", "en"),
        StudyResource("gh-topics-istqb", "ملخصات ومستودعات", "GitHub Topics: istqb (كل مستودعات الشهادة)", "https://github.com/topics/istqb", "تصفح عشرات المستودعات المفتوحة على GitHub: ملخصات، بنوك أسئلة، وتطبيقات تدريب v4.0.", "مبتدئ", "en", listOf(1, 2, 3, 4, 5, 6)),
        StudyResource("gh-ar-qa", "ملخصات ومستودعات", "GitHub: الدليل العربي الشامل لضمان الجودة (QA)", "https://github.com/arthurspk/guiadoconhecimento/blob/main/i18n/ar/areas/tecnologia/qa-testes.md", "صفحة عربية مفصلة على GitHub (48KB) تضم 300+ رابط منسّق بالعربي لمصادر الاختبار اليدوي والأتمتة والأداء.", "مبتدئ", "ar", listOf(1, 5), top = true, topics = listOf("1.1", "5.5")),
        StudyResource("gh-ar-eqraatech", "ملخصات ومستودعات", "GitHub: اقرأ تك — هندسة البرمجيات بالعربي", "https://github.com/Eqraatech/Software-Engineering-In-Arabic", "مستودع عربي عام لهندسة البرمجيات (730+ نجمة) يشرح الـ APIs وDevOps وقواعد البيانات ومقابلات البرمجة بالرسوم.", "مبتدئ", "ar"),
        StudyResource("ta-templates-tc", "ملخصات ومستودعات", "Testing بالعربي — قالب Test Case جاهز", "https://testing-arabic.com/resources/test-case-template/", "قالب عربي مجاني جاهز لكتابة حالات الاختبار بحقولها الأساسية وقابل للاستخدام المباشر.", "مبتدئ", "ar", listOf(4), topics = listOf("4.1")),
        StudyResource("ta-templates-plan", "ملخصات ومستودعات", "Testing بالعربي — قالب خطة الاختبار (Test Plan)", "https://testing-arabic.com/resources/test-plan-template/", "قالب عربي مجاني لبناء خطة اختبار وفق معايير المنهج ونطاق المشروع ومعايير الدخول والخروج.", "متوسط", "ar", listOf(5), topics = listOf("5.1")),
        StudyResource("ta-templates-bug", "ملخصات ومستودعات", "Testing بالعربي — قالب تقرير العيوب (Bug Report)", "https://testing-arabic.com/resources/bug-report-template/", "قالب عربي مجاني لتوثيق العيوب بوضوح: خطوات التكرار، المتوقع والفعلي، البيئة، والأدلة.", "مبتدئ", "ar", listOf(5), topics = listOf("5.5")),
        StudyResource("gh-ch1-notes", "ملخصات ومستودعات", "GitHub: ملاحظات الفصل 1 المباشرة (Mitesh411 v4.0)", "https://github.com/Mitesh411/ISTQB-CTFL-4.0-EXAM-PREP/blob/main/Notes/ChapterOne.md", "ملف Markdown مباشر من مستودع CTFL 4.0 يغطي مبادئ وأنشطة الفصل الأول والأدوار بالإنجليزية.", "مبتدئ", "en", listOf(1), topics = listOf("1.3", "1.4")),
        StudyResource("gh-ch4-tech", "ملخصات ومستودعات", "GitHub: ملاحظات تقنيات الفصل 4 المباشرة (Mitesh411 v4.0)", "https://github.com/Mitesh411/ISTQB-CTFL-4.0-EXAM-PREP/blob/main/Notes/ChapterFour.md", "ملف Markdown مباشر يشرح تقنيات الصندوق الأسود والأبيض والخبرة والتعاون للفصل الرابع v4.0.", "متوسط", "en", listOf(4), topics = listOf("4.2.1", "4.2.2", "4.2.3")),

        // تعلّم (عربي وإنجليزي)
        StudyResource("maharatech-istqb", "تعلّم", "مهارة-تك (ITI): دورة ISTQB v4.0 المباشرة", "https://maharatech.gov.eg/course/view.php?id=2372", "رابط الدورة المباشر على منصة ITI بالعربية (د. أماني شوشة): منهج CTFL v4.0 مجاني بالكامل بعد إنشاء حساب.", "مبتدئ", "ar", listOf(1, 2, 3, 4, 5, 6), true),
        StudyResource("testing-arabic", "تعلّم", "Testing بالعربي — دورة ISTQB CTFL v4.0 الكاملة", "https://testing-arabic.com/courses/istqb-ctfl/", "دورة عربية مجانية بدون تسجيل: دروس فصول CTFL v4.0 الستة مع جلسة أسئلة سنوات.", "مبتدئ", "ar", listOf(1, 2, 3, 4, 5, 6), true),
        StudyResource("ta-qa-session", "تعلّم", "Testing بالعربي — جلسة حل أسئلة ISTQB CTFL", "https://testing-arabic.com/lessons/ctfl-questions-session/", "جلسة عربية مجانية بدون تسجيل لمراجعة أنماط أسئلة الامتحان وطريقة تحليل الاختيارات.", "متوسط", "ar", listOf(1, 2, 3, 4, 5, 6)),
        StudyResource("qacart-shift-left", "تعلّم", "QAcart — مقال Shift-Left Testing بالعربي", "https://qacart.com/blog/shift-left-testing", "مقال عربي مجاني على مدونة QAcart يشرح نقل الاختبار مبكراً في دورة التطوير (تنبيه: الدورات الكاملة على المنصة مدفوعة).", "مبتدئ", "ar", listOf(2), true, topics = listOf("2.1")),
        StudyResource("qacart-close-code", "تعلّم", "QAcart — لماذا يجب أن يقترب المختبر من الكود؟", "https://qacart.com/blog/testers-should-be-close-to-the-code", "مقال عربي مجاني يشرح قيمة قراءة الكود والمشاركة المبكرة في المراجعات وفحص التكامل.", "متوسط", "ar", listOf(3), topics = listOf("3.1", "3.2")),
        StudyResource("qacart-auto-best", "تعلّم", "QAcart — أفضل الممارسات في أتمتة الاختبار", "https://qacart.com/blog/test-automation-best-practices", "مقال عربي مجاني يشرح متى تؤتمت وكيف تبني اختبارات مستقرة قبل اختيار الأداة.", "متوسط", "ar", listOf(6), topics = listOf("6.1", "6.2")),
        StudyResource("hsoub-qa-ar", "تعلّم", "أكاديمية حسوب — اختبار البرمجيات وأنواع الاختبارات (TDD)", "https://academy.hsoub.com/programming/php/%D8%A7%D8%AE%D8%AA%D8%A8%D8%A7%D8%B1-%D8%A8%D8%B1%D8%A7%D9%85%D8%AC-php-%D8%A8%D8%A7%D8%B3%D8%AA%D8%AE%D8%AF%D8%A7%D9%85-codeception-r470/", "مقال عربي عملي يشرح Unit وIntegration وFunctional Testing ومنهجية TDD بالأمثلة.", "متوسط", "ar", listOf(2), topics = listOf("2.2")),
        StudyResource("ta-ch1", "تعلّم", "Testing بالعربي — الفصل 1: أساسيات الاختبار", "https://testing-arabic.com/lessons/fundamentals-of-testing/", "شرح عربي مجاني لمفهوم الاختبار والمبادئ السبعة وأنشطة الاختبار وTestware.", "مبتدئ", "ar", listOf(1), topics = listOf("1.1", "1.2", "1.3", "1.4")),
        StudyResource("ta-qa-qc", "تعلّم", "Testing بالعربي — الفرق بين QA وQC والاختبار", "https://testing-arabic.com/lessons/qa-vs-qc/", "درس عربي مبسط يوضح الفروق العملية والامتحانية بين Quality Assurance وQuality Control وTesting.", "مبتدئ", "ar", listOf(1), topics = listOf("1.1")),
        StudyResource("ta-stlc", "تعلّم", "Testing بالعربي — دورة حياة الاختبار STLC", "https://testing-arabic.com/articles/stlc/", "مقال عربي مفصل لمراحل STLC من تحليل المتطلبات حتى إغلاق دورة الاختبار.", "مبتدئ", "ar", listOf(1), topics = listOf("1.4")),
        StudyResource("ta-ch2", "تعلّم", "Testing بالعربي — الفصل 2: الاختبار عبر SDLC", "https://testing-arabic.com/lessons/testing-throughout-the-sdlc/", "شرح عربي مجاني للعلاقة بين الاختبار ونماذج التطوير ومستويات الاختبار وأنواعه.", "مبتدئ", "ar", listOf(2), topics = listOf("2.1", "2.2", "2.3")),
        StudyResource("ta-func-nonfunc", "تعلّم", "Testing بالعربي — الاختبار الوظيفي وغير الوظيفي", "https://testing-arabic.com/lessons/functional-vs-non-functional-testing/", "مقارنة عربية واضحة بين Functional وNon-functional Testing بأمثلة عملية.", "مبتدئ", "ar", listOf(2), topics = listOf("2.2")),
        StudyResource("ta-smoke-reg", "تعلّم", "Testing بالعربي — Smoke وSanity وRegression", "https://testing-arabic.com/articles/smoke-sanity-regression/", "مقال عربي يشرح الفروق بين Smoke وSanity وRegression ومتى تستخدم كل منها.", "مبتدئ", "ar", listOf(2), topics = listOf("2.2", "2.3")),
        StudyResource("ta-ch3", "تعلّم", "Testing بالعربي — الفصل 3: الاختبار الساكن", "https://testing-arabic.com/lessons/static-testing/", "شرح عربي مجاني لأساسيات Static Testing وعملية المراجعة الرسمية وأنواعها وأدوارها.", "مبتدئ", "ar", listOf(3), topics = listOf("3.1", "3.2")),
        StudyResource("ta-req-analysis", "تعلّم", "Testing بالعربي — قراءة الـ SRS واستخراج Test Cases", "https://testing-arabic.com/articles/Requirements-Analysis/", "دليل عربي تطبيقي لتحليل المتطلبات واكتشاف غموضها وثغراتها قبل كتابة الكود.", "مبتدئ", "ar", listOf(3), topics = listOf("3.2")),
        StudyResource("ta-ch4", "تعلّم", "Testing بالعربي — الفصل 4: تحليل الاختبار وتصميمه", "https://testing-arabic.com/lessons/test-analysis-and-design/", "شرح عربي مجاني لتقنيات الصندوق الأسود والأبيض والخبرة ومعايير القبول.", "متوسط", "ar", listOf(4), topics = listOf("4.1", "4.2.1", "4.2.2", "4.2.3", "4.2.4", "4.3")),
        StudyResource("ta-tech-article", "تعلّم", "Testing بالعربي — أمثلة EP وBVA وDecision Table", "https://testing-arabic.com/articles/test-design-techniques/", "مقال عربي تطبيقي بأمثلة محلولة لتقسيم التكافؤ والقيم الحدية وجداول القرار.", "متوسط", "ar", listOf(4), topics = listOf("4.2.1", "4.2.2", "4.2.3")),
        StudyResource("ta-write-tc", "تعلّم", "Testing بالعربي — كيف تكتب Test Cases احترافية", "https://testing-arabic.com/lessons/how-to-write-test-cases/", "درس عربي عملي لصياغة حالات الاختبار والخطوات والنتائج المتوقعة.", "مبتدئ", "ar", listOf(4), topics = listOf("4.1")),
        StudyResource("ta-exploratory", "تعلّم", "Testing بالعربي — الاختبار الاستكشافي وأفضل ممارساته", "https://testing-arabic.com/articles/exploratory-testing-importance-and-best-practices/", "مقال عربي يشرح تطبيق Exploratory Testing وجلسات الـ Charter بفعالية.", "متوسط", "ar", listOf(4), topics = listOf("4.4")),
        StudyResource("ta-ch5", "تعلّم", "Testing بالعربي — الفصل 5: إدارة أنشطة الاختبار", "https://testing-arabic.com/lessons/managing-the-test-activities/", "شرح عربي مجاني لتخطيط الاختبار والمخاطر والتقدير والمراقبة وإدارة العيوب.", "متوسط", "ar", listOf(5), topics = listOf("5.1", "5.2", "5.3", "5.5")),
        StudyResource("ta-test-plan", "تعلّم", "Testing بالعربي — دليل كتابة خطة الاختبار", "https://testing-arabic.com/lessons/test-plan-guide/", "درس عربي عملي لعناصر خطة الاختبار والنطاق والجدول والمخاطر ومعايير القبول.", "متوسط", "ar", listOf(5), topics = listOf("5.1")),
        StudyResource("ta-risk-based", "تعلّم", "Testing بالعربي — دليل Risk-Based Testing", "https://testing-arabic.com/articles/risk-based-testing/", "مقال عربي يشرح تحديد الأولويات عند ضيق الوقت بناءً على احتمال العطل وأثره.", "متوسط", "ar", listOf(5), topics = listOf("5.2")),
        StudyResource("ta-exit-criteria", "تعلّم", "Testing بالعربي — متى نوقف الاختبار؟ (Exit Criteria)", "https://testing-arabic.com/lessons/when-to-stop-testing/", "شرح عربي واضح لمعايير الدخول والخروج وقرار الإطلاق.", "مبتدئ", "ar", listOf(5), topics = listOf("5.1")),
        StudyResource("ta-bug-report", "تعلّم", "Testing بالعربي — كيف تكتب Bug Report باحتراف", "https://testing-arabic.com/lessons/how-to-write-a-bug-report/", "درس عربي تطبيقي لكتابة تقارير العيوب وتجنب الأخطاء الشائعة مع المطورين.", "مبتدئ", "ar", listOf(5), topics = listOf("5.5")),
        StudyResource("ta-sev-prio", "تعلّم", "Testing بالعربي — الفرق بين Severity وPriority", "https://testing-arabic.com/lessons/severity-vs-priority/", "أمثلة عربية واضحة للتمييز بين خطورة العطل التقنية وأولوية إصلاحه.", "مبتدئ", "ar", listOf(5), topics = listOf("5.5")),
        StudyResource("ta-ch6", "تعلّم", "Testing بالعربي — الفصل 6: أدوات دعم الاختبار", "https://testing-arabic.com/lessons/test-tools/", "شرح عربي مجاني لتصنيف أدوات الاختبار وفوائد ومخاطر الأتمتة.", "مبتدئ", "ar", listOf(6), topics = listOf("6.1", "6.2")),
        StudyResource("utest-academy", "تعلّم", "uTest Academy", "https://www.utest.com/academy", "منهج تفاعلي مجاني في اصطياد الـ defects وكتابة التقارير واستخدام أدوات التصوير والسجلات (يتطلب إنشاء حساب مجاني وتسجيل الدخول على منصة uTest أولاً).", "مبتدئ", "en", top = true),
        StudyResource("guru99", "تعلّم", "Guru99 — Software Testing", "https://www.guru99.com/software-testing.html", "دروس مبسطة من الصفر مع أمثلة. تنبيه: قد تستخدم بعض صفحاته مسميات v3.1.", "مبتدئ", "en", listOf(1, 2, 4), true),
        StudyResource("sth", "تعلّم", "Software Testing Help", "https://www.softwaretestinghelp.com", "شروحات كاملة وأسئلة مقابلات وأدوات.", "مبتدئ", "en", listOf(1, 2, 4, 5)),
        StudyResource("stm", "تعلّم", "Software Testing Material", "https://www.softwaretestingmaterial.com", "ملخصات وأسئلة ISTQB ومقابلات.", "مبتدئ", "en", listOf(1, 2, 4, 5)),
        StudyResource("tp", "تعلّم", "Tutorialspoint — Software Testing", "https://www.tutorialspoint.com/software_testing/index.htm", "مرجع سريع مرتب.", "مبتدئ", "en", listOf(1, 2)),
        StudyResource("bs-guide", "تعلّم", "BrowserStack Guide", "https://www.browserstack.com/guide", "أدلة عملية في الاختبار والأتمتة وTest types.", "متوسط", "en", listOf(2, 6)),
        StudyResource("lt-hub", "تعلّم", "TestMu AI (LambdaTest سابقاً) — Learning Hub", "https://www.testmuai.com/learning-hub/", "دروس ومقالات مجانية في الاختبار والأتمتة (انتقلت المنصة من علامة LambdaTest إلى TestMu AI).", "متوسط", "en", listOf(2, 6)),
        StudyResource("testrail-blog", "تعلّم", "TestRail Blog", "https://www.testrail.com/blog/", "مقالات في إدارة الاختبار والـ QA والتخطيط وإدارة المخاطر.", "متوسط", "en", listOf(5), topics = listOf("5.1", "5.2")),
        StudyResource("fowler-test", "تعلّم", "Martin Fowler — Testing", "https://martinfowler.com/testing/", "مفاهيم هندسية عميقة مثل Test Pyramid.", "متقدم", "en", listOf(2, 5, 6)),
        StudyResource("fowler-pyramid", "تعلّم", "The Practical Test Pyramid", "https://martinfowler.com/articles/practical-test-pyramid.html", "أفضل شرح لـ Test pyramid عملياً وتوزيع الاختبارات في الفصل 5 و6.", "متوسط", "en", listOf(5, 6), topics = listOf("5.1")),
        StudyResource("google-blog", "تعلّم", "Google Testing Blog", "https://testing.googleblog.com", "كيف تختبر الشركات الكبرى.", "متقدم", "en"),
        StudyResource("bbst", "تعلّم", "BBST® Open Course Materials (Cem Kaner)", "https://bbst.courses", "شرائح وفيديوهات BBST المفتوحة بترخيص Creative Commons للتعلّم الذاتي العميق.", "متقدم", "en", listOf(4), topics = listOf("4.4")),
        StudyResource("satisfice", "تعلّم", "Satisfice (James Bach) — RST", "https://www.satisfice.com", "Rapid Software Testing وHeuristic Test Strategy Model لـ Exploratory testing.", "متقدم", "en", listOf(4), topics = listOf("4.4")),
        StudyResource("eviltester", "تعلّم", "EvilTester (Alan Richardson)", "https://www.eviltester.com", "مقالات ودورات مجانية وكتب وأدوات في الاختبار اليدوي والأتمتة.", "متوسط", "en"),
        StudyResource("roadmap-qa", "تعلّم", "roadmap.sh — QA Roadmap", "https://roadmap.sh/qa", "خريطة طريق بصرية كاملة لمهندس الجودة.", "مبتدئ", "en", top = true),
        StudyResource("devto-testing", "تعلّم", "DEV — وسم Testing", "https://dev.to/t/testing", "مقالات عملية من مطورين ومختبرين.", "متوسط", "en"),

        // فيديو (عربي وإنجليزي)
        StudyResource("yt-ar", "فيديو", "QAcart: أتقن اختبار البرمجيات من الصفر (7 ساعات)", "https://www.youtube.com/watch?v=Hc5jPPxBPGc", "كورس عربي مجاني كامل لمدة 7 ساعات على يوتيوب يشرح الأساسيات والـ SDLC وكتابة الاختبارات والتقارير.", "مبتدئ", "ar", top = true),
        StudyResource("yt-ar-qa", "فيديو", "QAcart: قائمة Manual Testing Bootcamp بالعربي", "https://www.youtube.com/playlist?list=PLJ2FoWouEU2zpjd0_ukTWM46D7tAXQ_Ln", "سلسلة دروس عربية منظمة للمبتدئين: مدخل إلى مجال الجودة ودورة حياة التطوير ومفاهيم الاختبار.", "مبتدئ", "ar"),
        StudyResource("nezam-v4-guide", "فيديو", "نظام Nezam: كيف تنجح في شهادة ISTQB v4.0؟", "https://www.youtube.com/watch?v=e2s67mKZnuk", "فيديو إرشادي بالعربي من طارق رشدي لخطة دراسة منهج v4.0 وطريقة الاستعداد للامتحان (ملاحظة: موقع الأكاديمية القديم توقف).", "مبتدئ", "ar", listOf(1, 2, 3, 4, 5, 6)),
        StudyResource("nezam-playlist", "فيديو", "نظام Nezam: قائمة شرح ISTQB Foundation Level", "https://www.youtube.com/playlist?list=PLbJF4g421wqlj59-GxzJpxXy5OZUvg43Y", "قائمة شروحات عربية مفصلة على يوتيوب (تنبيه: تعتمد ترقيم منهج 2018؛ قارن الفروق مع v4.0).", "مبتدئ", "ar", listOf(1, 2, 3, 4, 5, 6)),
        StudyResource("yt-ar-ch1", "فيديو", "Mina Magdy: الفصل 1 — ما هو الاختبار؟ (CTFL v4.0)", "https://www.youtube.com/watch?v=kGLQNprizgw", "شرح عربي مخصص لمنهج ISTQB CTFL v4.0 يغطي القسم 1.1 والفرق بين Verification وValidation.", "مبتدئ", "ar", listOf(1), topics = listOf("1.1", "1.2")),
        StudyResource("yt-ar-ch1-p", "فيديو", "Mina Magdy: المبادئ السبعة 1.3 (CTFL v4.0)", "https://www.youtube.com/watch?v=K2rfNtGG5Ek", "شرح عربي للمبادئ السبعة للاختبار وفق تحديثات منهج v4.0 وأمثلته.", "مبتدئ", "ar", listOf(1), topics = listOf("1.3")),
        StudyResource("yt-ar-ch1-act", "فيديو", "Mina Magdy: أنشطة الاختبار 1.4.1 (CTFL v4.0)", "https://www.youtube.com/watch?v=sZiBrE6mQ98", "شرح عربي لأنشطة الاختبار السبعة وTestware والتتبع وفق CTFL v4.0.", "مبتدئ", "ar", listOf(1), topics = listOf("1.4")),
        StudyResource("yt-ar-ch2", "فيديو", "فيديو عربي: الفصل 2 — SDLC وSTLC ومستويات الاختبار", "https://www.youtube.com/watch?v=CQ_XEs4pFpA", "شرح عربي لدورة حياة التطوير والاختبار والمستويات والفرق بين Confirmation وRegression.", "مبتدئ", "ar", listOf(2), topics = listOf("2.1", "2.2", "2.3")),
        StudyResource("yt-ar-smoke", "فيديو", "Abdelnaem QA: Smoke وSanity وRegression بمثال عملي", "https://www.youtube.com/watch?v=KMbs6CEiDnc", "شرح عربي مبسط بمثال متجر إلكتروني للتمييز بين Smoke وSanity وRegression.", "مبتدئ", "ar", listOf(2), topics = listOf("2.2", "2.3")),
        StudyResource("yt-ar-ch3", "فيديو", "Software Quality Academy: شرح Static Testing بالعربي", "https://www.youtube.com/watch?v=rY-yqIylRYk", "شرح عربي للاختبار الساكن وأهمية المراجعات المبكرة وتحليل الشيفرة دون تشغيل.", "مبتدئ", "ar", listOf(3), topics = listOf("3.1", "3.2")),
        StudyResource("yt-ar-ch3-rev", "فيديو", "رانيا مختار: ورشة مراجعة المتطلبات (Requirements Review)", "https://www.youtube.com/watch?v=4dKkFpQ88oI", "جلسة تطبيقية بالعربي على فحص المتطلبات واكتشاف الثغرات قبل التنفيذ.", "مبتدئ", "ar", listOf(3), topics = listOf("3.2")),
        StudyResource("yt-ar-ch4-ep", "فيديو", "Abdelnaem QA: شرح Equivalence Partitioning بالعربي", "https://www.youtube.com/watch?v=csjof0xHF80", "شرح عملي بالعربي لتقسيم التكافؤ وكيفية اختيار الحالات الفعالة بدل التكرار العشوائي.", "متوسط", "ar", listOf(4), topics = listOf("4.2.1")),
        StudyResource("yt-ar-ch4-bva", "فيديو", "Abdelnaem QA: شرح Boundary Value Analysis بمثال عملي", "https://www.youtube.com/watch?v=27EujNlzy5c", "تطبيق عربي واضح لاختبار القيم الحدية على حقول الإدخال (تنبيه: راجع 2-value vs 3-value في v4.0).", "متوسط", "ar", listOf(4), topics = listOf("4.2.2")),
        StudyResource("yt-ar-ch4-dt", "فيديو", "Software Quality Academy: شرح Decision Table بالعربي", "https://www.youtube.com/watch?v=U9Pme02tsyY", "شرح جدول القرار بالأمثلة (تنبيه: عنوان السلسلة وفق 2018، والمفهوم مطابق لـ v4.0).", "متوسط", "ar", listOf(4), topics = listOf("4.2.3")),
        StudyResource("yt-ar-ch4-st", "فيديو", "Software Quality Academy: شرح State Transition بالعربي", "https://www.youtube.com/watch?v=h7DQ7zqgL2Y", "شرح مخطط وجدول انتقال الحالات لحساب التغطية وعدد الاختبارات.", "متوسط", "ar", listOf(4), topics = listOf("4.2.4")),
        StudyResource("yt-ar-ch4-exp", "فيديو", "Software Quality Academy: كيف تطبق Exploratory Testing؟", "https://www.youtube.com/watch?v=ngL84GKWbt8", "فيديو عربي عملي يشرح الاختبار الاستكشافي ومتى يضيف قيمة حقيقية.", "متوسط", "ar", listOf(4), topics = listOf("4.4")),
        StudyResource("yt-ar-ch5", "فيديو", "Software Quality Academy: شرح Test Planning بالعربي", "https://www.youtube.com/watch?v=XCR8iRSHec4", "شرح عربي لإعداد خطة الاختبار وتقدير الجهد وتنظيم عمل الفريق.", "متوسط", "ar", listOf(5), topics = listOf("5.1")),
        StudyResource("yt-ar-bug", "فيديو", "Abdelnaem QA: كيف تكتب Bug Report احترافي؟", "https://www.youtube.com/watch?v=3qYSm_7WZ4k", "شرح عربي تطبيقي لكتابة تقرير عيب واضح ومكتمل من الصفر.", "مبتدئ", "ar", listOf(5), topics = listOf("5.5")),
        StudyResource("yt-ar-ch6", "فيديو", "QAcart: مقدمة دورة اختبار الـ API وأدوات Postman", "https://www.youtube.com/watch?v=pPLFGdZoLdo", "فيديو عربي مجاني يشرح دور أدوات اختبار الـ API وكيفية البدء عملياً.", "مبتدئ", "ar", listOf(6), topics = listOf("6.1")),
        StudyResource("yt-v4", "فيديو", "TM SQUARE: كورس ISTQB CTFL v4.0 الكامل (قائمة تشغيل)", "https://www.youtube.com/playlist?list=PLj5VKaW115t0LT-7DICjHkGuxdTEqFI91", "سلسلة دروس إنجليزية شاملة ومحدثة تشرح جميع أقسام منهج CTFL v4.0 وحلول الأسئلة.", "مبتدئ", "en", listOf(1, 2, 3, 4, 5, 6)),
        StudyResource("yt-fcc", "فيديو", "freeCodeCamp — كورس اختبار البرمجيات بـ Playwright وE2E", "https://www.youtube.com/watch?v=jydYq7oAtD8", "دورة عملية كاملة من freeCodeCamp.org بالإنجليزية تغطي هرم الاختبارات وPlaywright وAPI وAccessibility.", "مبتدئ", "en"),
        StudyResource("yt-bva", "فيديو", "Software Testing 101: شرح Equivalence Partitioning (v4.0)", "https://www.youtube.com/watch?v=ZwlDZpD5vmo", "شرح إنجليزي بأمثلة عملية لتقنية تقسيم التكافؤ وفق منهج CTFL v4.0.", "متوسط", "en", listOf(4), topics = listOf("4.2.1", "4.2.2")),
        StudyResource("yt-dt", "فيديو", "TM SQUARE: شرح Decision Table Testing (CTFL v4.0)", "https://www.youtube.com/watch?v=pLiMDdcjPCA", "تدريب عملي بالإنجليزية على بناء جدول القرار وحساب تغطية القواعد لمنهج v4.0.", "متوسط", "en", listOf(4), topics = listOf("4.2.3", "4.2.4")),

        // أتمتة
        StudyResource("tau", "أتمتة", "Test Automation University", "https://testautomationu.applitools.com/", "كورسات أتمتة مجانية بالكامل بمشاركة خبراء الصناعة على منصة Applitools.", "مبتدئ", "en", listOf(6), true, topics = listOf("6.1")),
        StudyResource("playwright", "أتمتة", "Playwright", "https://playwright.dev", "أتمتة الويب الحديثة، سريعة ومستقرة. موصى بها للبداية.", "متوسط", "en", listOf(6), true, topics = listOf("6.1")),
        StudyResource("selenium", "أتمتة", "Selenium", "https://www.selenium.dev/documentation/", "الأشهر في إعلانات الوظائف.", "متوسط", "en", listOf(6), topics = listOf("6.1")),
        StudyResource("cypress", "أتمتة", "Cypress", "https://docs.cypress.io", "اختبار الويب لمطوري JavaScript.", "متوسط", "en", listOf(6), topics = listOf("6.1")),
        StudyResource("appium", "أتمتة", "Appium", "https://appium.io", "أتمتة تطبيقات الجوال.", "متقدم", "en", listOf(6), topics = listOf("6.1")),
        StudyResource("cucumber", "أتمتة", "Cucumber / Gherkin", "https://cucumber.io/docs/", "BDD وصيغة Given-When-Then في Acceptance criteria (الفصل 4 و6).", "متوسط", "en", listOf(4, 6), topics = listOf("4.5")),
        StudyResource("gh-actions", "أتمتة", "GitHub Actions", "https://docs.github.com/en/actions", "شغّل اختباراتك تلقائياً مع كل push (CI).", "متوسط", "en", listOf(6), topics = listOf("6.1")),
        StudyResource("katalon", "أتمتة", "Katalon Academy", "https://academy.katalon.com", "دروس مجانية في الأتمتة بأدوات low-code.", "مبتدئ", "en", listOf(6), topics = listOf("6.1")),
        StudyResource("selectorshub", "أتمتة", "SelectorsHub", "https://selectorshub.com", "إضافة متصفح لاستخراج واختبار محددات Playwright وXPath وCSS (بما فيها Shadow DOM وiframes).", "متوسط", "en", listOf(6), topics = listOf("6.1")),
        StudyResource("ta-maestro", "أتمتة", "Testing بالعربي — أتمتة الموبايل بـ Maestro", "https://testing-arabic.com/courses/maestro-mobile-automation/", "دورة عربية مجانية لبناء اختبارات UI سريعة لتطبيقات Android وiOS بأداة Maestro.", "متوسط", "ar", listOf(6), topics = listOf("6.1")),
        StudyResource("qacart-maestro", "أتمتة", "QAcart — كيف يعمل Maestro مقارنة بـ Appium؟", "https://qacart.com/blog/maestro-vs-appium-behind-the-scenes", "مقال عربي مجاني يشرح معمارية Maestro وسبب استقرار اختباراته على الموبايل.", "متوسط", "ar", listOf(6), topics = listOf("6.1")),

        // API وقواعد بيانات
        StudyResource("postman", "API وقواعد بيانات", "Postman Learning Center", "https://learning.postman.com", "اختبار الـ API: Collections، Tests، Environments.", "مبتدئ", "en", top = true),
        StudyResource("api-challenges", "API وقواعد بيانات", "API Challenges (EvilTester)", "https://apichallenges.com/", "تحديات تفاعلية لتعلّم اختبار REST API خطوة بخطوة.", "متوسط", "en"),
        StudyResource("jsonph", "API وقواعد بيانات", "JSONPlaceholder", "https://jsonplaceholder.typicode.com", "API وهمي مجاني للتجربة.", "مبتدئ", "en"),
        StudyResource("reqres", "API وقواعد بيانات", "ReqRes", "https://reqres.in", "API جاهز للتجربة (ديمو عام بدون مفتاح + حساب مجاني لـ 250 طلباً يومياً).", "مبتدئ", "en"),
        StudyResource("booker", "API وقواعد بيانات", "Restful-booker", "https://restful-booker.herokuapp.com", "API للحجوزات فيه defects مقصودة للتدريب.", "متوسط", "en"),
        StudyResource("petstore", "API وقواعد بيانات", "Swagger Petstore", "https://petstore.swagger.io", "تعلّم قراءة OpenAPI وتجربة endpoints.", "مبتدئ", "en"),
        StudyResource("sqlbolt", "API وقواعد بيانات", "SQLBolt", "https://sqlbolt.com", "دروس SQL تفاعلية قصيرة. المختبر يحتاجها يومياً.", "مبتدئ", "en", top = true),
        StudyResource("mdn-http", "API وقواعد بيانات", "MDN — HTTP", "https://developer.mozilla.org/en-US/docs/Web/HTTP", "افهم الطلبات والاستجابات وأكواد الحالة والـ headers.", "مبتدئ", "en"),
        StudyResource("ta-postman", "API وقواعد بيانات", "Testing بالعربي — دليل اختبار الـ APIs بـ Postman", "https://testing-arabic.com/courses/postman-course/", "دورة عربية مجانية لاختبار واجهات البرمجة والـ Collections وTests عبر Postman.", "مبتدئ", "ar", top = true),
        StudyResource("yt-ar-postman-sahl", "API وقواعد بيانات", "أكاديمية سهل: شرح Postman من الصفر على API حقيقي", "https://www.youtube.com/watch?v=TA03IT9tn10", "تطبيق عربي عملي لإرسال الطلبات وفحص الاستجابات في Postman.", "مبتدئ", "ar", listOf(6), topics = listOf("6.1")),
        StudyResource("yt-ar-api-200", "API وقواعد بيانات", "Abdelnaem QA: اختبار الـ API بالعربي (لماذا 200 لا يكفي)", "https://www.youtube.com/watch?v=kO7MxfZr4_A", "شرح عربي تطبيقي لسيناريوهات فحص الـ JSON وحالات الفشل والتفويض في API Testing.", "متوسط", "ar"),

        // أداء وأمان
        StudyResource("jmeter", "أداء وأمان", "Apache JMeter", "https://jmeter.apache.org", "Performance testing وLoad testing.", "متوسط", "en", listOf(2), topics = listOf("2.2")),
        StudyResource("k6", "أداء وأمان", "Grafana k6", "https://grafana.com/docs/k6/latest/", "اختبار أداء حديث مكتوب بـ JavaScript.", "متقدم", "en", listOf(2), topics = listOf("2.2")),
        StudyResource("lighthouse", "أداء وأمان", "Lighthouse", "https://developer.chrome.com/docs/lighthouse/overview", "قياس الأداء وإمكانية الوصول وSEO.", "مبتدئ", "en", listOf(2), topics = listOf("2.2")),
        StudyResource("owasp-wstg", "أداء وأمان", "OWASP Web Security Testing Guide", "https://owasp.org/projects/web-security-testing-guide", "المرجع الأشهر لاختبار أمان الويب.", "متقدم", "en", listOf(2), topics = listOf("2.2")),
        StudyResource("juice", "أداء وأمان", "OWASP Juice Shop", "https://owasp.org/projects/juice-shop", "متجر ضعيف متعمداً للتدرب على الأمان.", "متقدم", "en"),
        StudyResource("wave", "أداء وأمان", "WAVE — Web Accessibility Evaluation", "https://wave.webaim.org", "فحص إمكانية الوصول (Accessibility).", "مبتدئ", "en", listOf(2), topics = listOf("2.2")),
        StudyResource("devtools", "أداء وأمان", "Chrome DevTools", "https://developer.chrome.com/docs/devtools", "الأداة الأولى للمختبر: Network وConsole وElements.", "مبتدئ", "en", top = true),

        // تدريب عملي
        StudyResource("sqadojo", "تدريب عملي", "SQA Dojo — محاكاة وأسئلة CTFL v4.0", "https://sqadojo.com", "امتحان محاكاة بـ 40 سؤالاً موزوناً وموقّتاً + تدريبات K1/K2/K3 وقاموس 580+ مصطلح مجاناً.", "مبتدئ", "en", listOf(1, 2, 3, 4, 5, 6), true),
        StudyResource("istqb-expand", "تدريب عملي", "ISTQB ExpandTesting — اختبارات مجانية", "https://istqb.expandtesting.com", "بنك اختبارات مجاني لـ Foundation وAgile بدون تسجيل.", "مبتدئ", "en", listOf(1, 2, 3, 4, 5, 6)),
        StudyResource("academybugs", "تدريب عملي", "AcademyBugs", "https://academybugs.com/find-bugs/", "موقع فيه 25 defects مزروعة: ابحث عنها ووثّقها بتقرير defect مكتمل.", "مبتدئ", "en", top = true),
        StudyResource("saucedemo", "تدريب عملي", "Sauce Demo", "https://www.saucedemo.com", "موقع تجارة تجريبي بمستخدمين مختلفين (منهم مستخدم به مشاكل).", "مبتدئ", "en", top = true),
        StudyResource("the-internet", "تدريب عملي", "The Internet (Herokuapp)", "https://the-internet.herokuapp.com", "حالات جاهزة: alerts وiframes وuploads.", "مبتدئ", "en"),
        StudyResource("pst", "تدريب عملي", "Practice Software Testing", "https://practicesoftwaretesting.com", "متجر كامل لتدريب الاختبار والأتمتة وAPI.", "متوسط", "en", top = true),
        StudyResource("qa-practice", "تدريب عملي", "QA Practice", "https://qa-practice.razvanvancea.ro", "نماذج وصفحات وتحديات متجر للتدرب على الاختبار اليدوي والأتمتة (الرابط الجديد المعتمد للموقع).", "مبتدئ", "en"),
        StudyResource("expand-practice", "تدريب عملي", "Practice ExpandTesting", "https://practice.expandtesting.com", "موقع تدريب غني على واجهة المستخدم وREST API.", "مبتدئ", "en"),
        StudyResource("testpages", "تدريب عملي", "TestPages (EvilTester)", "https://testpages.eviltester.com", "صفحات تجريبية متنوعة لتجربة سيناريوهات الاختبار والأتمتة.", "متوسط", "en"),
        StudyResource("autoex", "تدريب عملي", "Automation Exercise", "https://automationexercise.com", "موقع تجارة إلكترونية للتدريب.", "مبتدئ", "en"),
        StudyResource("demoqa", "تدريب عملي", "DEMOQA", "https://demoqa.com", "عناصر واجهة متنوعة للتدرب على المحددات (Locators).", "مبتدئ", "en"),
        StudyResource("uitp", "تدريب عملي", "UI Testing Playground (GitHub & Live)", "https://github.com/inflectra/ui-test-automation-playground", "مستودع GitHub الرسمي لتحديات الأتمتة الصعبة (Dynamic IDs وتأخير التحميل) — يحوي رابط الموقع المباشر عبر HTTP وملف Docker للتشغيل المحلي لأن HTTPS على الدومين يواجه خطأ شهادة حالياً.", "متوسط", "en"),
        StudyResource("pta", "تدريب عملي", "Practice Test Automation", "https://practicetestautomation.com", "صفحات تدريب وشروحات بسيطة.", "مبتدئ", "en"),
        StudyResource("bugmagnet", "تدريب عملي", "Bug Magnet (إضافة متصفح)", "https://bugmagnet.org", "إضافة مفتوحة المصدر لـ Chrome/Firefox تحقن قيم حدودية وحالات خاصة في الحقول بالزر الأيمن.", "مبتدئ", "en", listOf(4), topics = listOf("4.2.1", "4.2.2")),
        StudyResource("ta-debug-hunt", "تدريب عملي", "Testing بالعربي — Debug Hunt (اصطياد الأخطاء)", "https://testing-arabic.com/debug-hunt/", "لعبة/تمرين تفاعلي بالعربي لاكتشاف العيوب البرمجية عملياً قبل وصولها للإنتاج.", "مبتدئ", "ar", listOf(5), true, topics = listOf("5.5")),
        StudyResource("ta-jira", "تدريب عملي", "Testing بالعربي — دورة Jira من الصفر للاحتراف", "https://testing-arabic.com/courses/jira/", "دورة عربية مجانية لإدارة المهام وتتبع العيوب وسير العمل داخل فرق QA.", "مبتدئ", "ar"),

        // أساسيات تقنية
        StudyResource("git-branching", "أساسيات تقنية", "Learn Git Branching", "https://learngitbranching.js.org", "تعلم Git بصرياً وتفاعلياً.", "مبتدئ", "en"),
        StudyResource("javascript-info", "أساسيات تقنية", "javascript.info", "https://javascript.info", "أفضل مرجع مجاني لتعلم JavaScript (لأتمتة Playwright/Cypress).", "متوسط", "en"),
        StudyResource("python-tut", "أساسيات تقنية", "Python Tutorial (الرسمي)", "https://docs.python.org/3/tutorial/", "للأتمتة بـ Python/Selenium/pytest.", "متوسط", "en"),
        StudyResource("ta-scrum", "أساسيات تقنية", "Testing بالعربي — أساسيات Scrum بالعربي", "https://testing-arabic.com/courses/scrum/", "شرح عربي مجاني لإطار Scrum والأدوار والاجتماعات وعلاقة المختبر بالـ Sprint.", "مبتدئ", "ar", listOf(2), topics = listOf("2.1")),

        // مجتمع ووظائف
        StudyResource("mot", "مجتمع ووظائف", "Ministry of Testing", "https://www.ministryoftesting.com", "أكبر مجتمع للمختبرين: منتدى The Club ومقالات مجانية مع دورات وفعاليات Pro مدفوعة.", "مبتدئ", "en", top = true),
        StudyResource("testtribe", "مجتمع ووظائف", "The Test Tribe", "https://www.thetesttribe.com/", "مجتمع كبير للمختبرين: فعاليات مجانية ومجتمع Discord.", "مبتدئ", "en"),
        StudyResource("stw", "مجتمع ووظائف", "Software Testing Weekly", "https://softwaretestingweekly.com", "نشرة أسبوعية مجانية بخلاصة مقالات وأدوات المجال.", "مبتدئ", "en"),
        StudyResource("reddit", "مجتمع ووظائف", "r/softwaretesting", "https://www.reddit.com/r/softwaretesting/", "نقاشات ونصائح وظيفية.", "مبتدئ", "en"),
        StudyResource("linkedin-jobs", "مجتمع ووظائف", "وظائف QA على LinkedIn", "https://www.linkedin.com/jobs/search/?keywords=QA%20engineer", "اقرأ متطلبات الوظائف الحقيقية وابنِ خطتك عليها.", "مبتدئ", "en"),
        StudyResource("linkedin-ar", "مجتمع ووظائف", "وظائف Software Tester (المنطقة العربية)", "https://www.linkedin.com/jobs/search/?keywords=software%20tester&location=Middle%20East", "فرص في الشرق الأوسط وشمال أفريقيا.", "مبتدئ", "ar"),

        // مصادر خاصة بفصول المنهج ومواضيعه (CTFL v4.0)
        // الفصل 1
        StudyResource("g99-principles", "تعلّم", "Guru99 — 7 Principles of Software Testing", "https://www.guru99.com/software-testing-seven-principles.html", "المبادئ السبعة بأمثلة. تنبيه v3.1: يسمّي المبدأ الخامس Pesticide paradox، وفي v4.0 اسمه Tests wear out.", "مبتدئ", "en", listOf(1), topics = listOf("1.3")),
        StudyResource("g99-vv", "تعلّم", "Guru99 — Verification vs Validation", "https://www.guru99.com/verification-v-s-validation-in-a-software-testing.html", "الفرق بين Verification وValidation بأمثلة، وهو من أكثر المفاهيم وروداً في أسئلة الفصل 1.", "مبتدئ", "en", listOf(1), topics = listOf("1.1")),
        StudyResource("g99-stlc", "تعلّم", "Guru99 — Software Testing Life Cycle", "https://www.guru99.com/software-testing-life-cycle.html", "شرح مراحل STLC. تنبيه v3.1: تقسيمه يختلف عن أنشطة v4.0 (Planning وAnalysis وDesign وImplementation وExecution وCompletion)، فاعتمد تسميات المنهج في الامتحان.", "مبتدئ", "en", listOf(1), topics = listOf("1.4")),
        StudyResource("g99-condition", "تعلّم", "Guru99 — Test Condition vs Test Scenario", "https://www.guru99.com/test-scenario-vs-test-condition.html", "يوضّح الفرق بين Test condition وTest scenario وTest case.", "مبتدئ", "en", listOf(1, 4), topics = listOf("1.4")),
        StudyResource("yt-ch1", "فيديو", "YouTube (v4.0): الفصل 1 — Fundamentals of Testing", "https://www.youtube.com/watch?v=3PiBB69mz9g", "شرح إنجليزي مباشر للفصل الأول من CTFL v4.0: أساسيات الاختبار والمبادئ السبعة والأنشطة.", "مبتدئ", "en", listOf(1)),

        // الفصل 2
        StudyResource("ibm-shift-left", "تعلّم", "IBM — What is Shift-Left Testing?", "https://www.ibm.com/think/topics/shift-left-testing", "شرح عملي لمفهوم Shift-left والاختبار المبكر في دورة التطوير وDevOps (القسم 2.1).", "مبتدئ", "en", listOf(2), topics = listOf("2.1")),
        StudyResource("g99-levels", "تعلّم", "Guru99 — Levels of Testing", "https://www.guru99.com/levels-of-testing.html", "شرح مستويات الاختبار. تنبيه v3.1: يعرض 4 مستويات، بينما CTFL v4.0 يفصل Integration إلى Component integration وSystem integration (5 مستويات).", "مبتدئ", "en", listOf(2), topics = listOf("2.2")),
        StudyResource("yt-ch2", "فيديو", "YouTube (v4.0): الفصل 2 — Testing Throughout the SDLC", "https://www.youtube.com/watch?v=Wq32xCWr_F4", "شرح إنجليزي مباشر للفصل الثاني من CTFL v4.0: دورة التطوير والمستويات وأنواع الاختبار.", "مبتدئ", "en", listOf(2)),

        // الفصل 3
        StudyResource("google-code-review", "تعلّم", "Google Engineering Practices — Code Review", "https://google.github.io/eng-practices/review/", "دليل جوجل العملي لمراجعة الشيفرة: معايير المراجع، أسلوب الملاحظات البناء، والتعامل مع التغييرات الصغيرة.", "متوسط", "en", listOf(3), topics = listOf("3.2")),
        StudyResource("atlassian-reviews", "تعلّم", "Atlassian — Code Reviews Guide", "https://www.atlassian.com/agile/software-development/code-reviews", "شرح عملي لآلية المراجعات الفعالة وثقافة التعلم داخل الفرق الرشيقة.", "مبتدئ", "en", listOf(3), topics = listOf("3.2")),
        StudyResource("eslint-docs", "أتمتة", "ESLint Docs — أداة Static Analysis عملية", "https://eslint.org/docs/latest/", "مثال حي لأداة تحليل ساكن (Static analysis) تفحص القواعد والأنماط في الكود دون تشغيله.", "متوسط", "en", listOf(3), topics = listOf("3.1")),
        StudyResource("g99-static", "تعلّم", "Guru99 — What is Static Testing?", "https://www.guru99.com/testing-review.html", "شرح Static testing وأنواع الـ reviews وأدوار المشاركين فيها. تنبيه: قارن أسماء الأدوار بترقيم v4.0.", "مبتدئ", "en", listOf(3), topics = listOf("3.2")),
        StudyResource("g99-static-dyn", "تعلّم", "Guru99 — Static vs Dynamic Testing", "https://www.guru99.com/static-dynamic-testing.html", "مقارنة مباشرة بين Static وDynamic testing، وهي نقطة متكررة في الامتحان.", "مبتدئ", "en", listOf(3), topics = listOf("3.1")),
        StudyResource("ss-ch3-v4", "تعلّم", "شرائح الفصل 3 بترقيم v4.0 (SlideShare)", "https://www.slideshare.net/slideshow/chapter-3-static-testing-review-v4-0/269918583", "شرائح تتبع أقسام v4.0 (3.1 و3.2) من طرف ثالث وليست رسمية، فطابقها مع المنهج.", "مبتدئ", "en", listOf(3)),
        StudyResource("uio-ch3-qa", "تعلّم", "أسئلة الفصل 3 بإجاباتها (جامعة أوسلو)", "https://www.uio.no/studier/emner/matnat/ifi/IN3240/v26/ukeoppgaver/chapter3withanswers.pdf", "تمارين على Reviews وStatic analysis بإجاباتها من مقرر جامعي. تنبيه: قد تتبع بعض الصياغات إصدار v3.1.", "متوسط", "en", listOf(3)),
        StudyResource("yt-ch3", "فيديو", "YouTube (v4.0): الفصل 3 — Static Testing", "https://www.youtube.com/watch?v=jY3AAqHgyJ0", "شرح إنجليزي مباشر للفصل الثالث من CTFL v4.0: عملية المراجعة وأدوار المشاركين وأنواعها.", "مبتدئ", "en", listOf(3)),

        // الفصل 4
        StudyResource("ss-ch4-v4", "تعلّم", "شرائح الفصل 4 بترقيم v4.0 (SlideShare)", "https://www.slideshare.net/slideshow/chapter-4-test-analysis-design-techniques-v4-0/269918643", "شرائح تتبع تقنيات v4.0 (Black-box وWhite-box وExperience-based وCollaboration) من طرف ثالث وليست رسمية.", "مبتدئ", "en", listOf(4)),
        StudyResource("g99-ep-bva", "تعلّم", "Guru99 — Equivalence Partitioning & BVA", "https://www.guru99.com/equivalence-partitioning-boundary-value-analysis.html", "أمثلة محلولة لتقسيم التكافؤ والقيم الحدية. تنبيه v3.1: راجع الفرق بين 2-value و3-value BVA في v4.0.", "مبتدئ", "en", listOf(4), topics = listOf("4.2.1", "4.2.2")),
        StudyResource("g99-decision-table", "تعلّم", "Guru99 — Decision Table Testing", "https://www.guru99.com/decision-table-testing.html", "أمثلة بناء جدول القرار وتغطية الشروط والنتائج لتقنية Decision Table.", "مبتدئ", "en", listOf(4), topics = listOf("4.2.3")),
        StudyResource("g99-white-box", "تعلّم", "Guru99 — White-Box Testing", "https://www.guru99.com/white-box-testing.html", "شرح تقنيات الصندوق الأبيض. تنبيه v3.1: يركّز CTFL v4.0 على Statement وBranch coverage تحديداً.", "متوسط", "en", listOf(4), topics = listOf("4.3")),
        StudyResource("atlassian-coverage", "تعلّم", "Atlassian — Code Coverage Guide", "https://www.atlassian.com/continuous-delivery/software-testing/code-coverage", "دليل عملي لقياس تغطية الشيفرة (Statement وBranch وFunction) في CI/CD.", "متوسط", "en", listOf(4), topics = listOf("4.3")),
        StudyResource("g99-exploratory", "تعلّم", "Guru99 — Exploratory Testing", "https://www.guru99.com/exploratory-testing.html", "شرح الاختبار الاستكشافي وتطبيقه مع جلسات Test Charter.", "مبتدئ", "en", listOf(4), topics = listOf("4.4")),
        StudyResource("yt-ch4", "فيديو", "YouTube (v4.0): الفصل 4 — Test Analysis and Design", "https://www.youtube.com/watch?v=QPqyYyjixvI", "شرح إنجليزي مباشر للفصل الرابع من CTFL v4.0 وتقنيات تصميم الاختبار.", "مبتدئ", "en", listOf(4)),

        // الفصل 5
        StudyResource("g99-estimation", "تعلّم", "Guru99 — Test Estimation Techniques", "https://www.guru99.com/an-expert-view-on-test-estimation.html", "تقنيات التقدير ومنها Three-point estimation وWideband Delphi. تنبيه: راجع التسميات الرسمية الأربع في القسم 5.1.4 لـ v4.0.", "متوسط", "en", listOf(5), topics = listOf("5.1")),
        StudyResource("testlio-est", "تعلّم", "Testlio — Test Estimation Techniques", "https://www.testlio.com/blog/test-estimation-techniques", "مثال محلول على صيغة Three-point estimation: E = (O + 4M + P) / 6، وهي نفسها (a + 4m + b) / 6 في المنهج.", "متوسط", "en", listOf(5), topics = listOf("5.1")),
        StudyResource("ss-ch5-v4", "تعلّم", "شرائح الفصل 5 بترقيم v4.0 (SlideShare)", "https://www.slideshare.net/slideshow/chapter-5-managing-test-activities-v4-0/269918691", "شرائح تتبع أقسام v4.0 من طرف ثالث وليست رسمية: Test plan وEstimation وRisk وDefect management.", "مبتدئ", "en", listOf(5)),
        StudyResource("sth-bug-report", "تعلّم", "Software Testing Help — How to Write a Bug Report", "https://www.softwaretestinghelp.com/how-to-write-good-bug-report/", "دليل عملي مفصل لكتابة Defect report احترافي بخطوات إعادة الإنتاج والبيئة والأدلة.", "مبتدئ", "en", listOf(5), topics = listOf("5.5")),
        StudyResource("g99-defect-cycle", "تعلّم", "Guru99 — Defect Life Cycle", "https://www.guru99.com/defect-life-cycle.html", "شرح دورة حياة العيب من التسجيل حتى الإغلاق وإعادة الفتح.", "مبتدئ", "en", listOf(5), topics = listOf("5.5")),
        StudyResource("yt-ch5", "فيديو", "YouTube (v4.0): الفصل 5 — Managing the Test Activities", "https://www.youtube.com/watch?v=slAMHeFrRe4", "شرح إنجليزي مباشر للفصل الخامس من CTFL v4.0: التخطيط والمخاطر والتقدير والعيوب.", "مبتدئ", "en", listOf(5)),

        // الفصل 6
        StudyResource("yt-ch6", "فيديو", "YouTube (v4.0): الفصل 6 — Test Tools", "https://www.youtube.com/watch?v=ns7d2WUf62Y", "شرح إنجليزي مباشر للفصل السادس من CTFL v4.0: أنواع الأدوات وفوائد الأتمتة ومخاطرها.", "مبتدئ", "en", listOf(6)),
    )
}
