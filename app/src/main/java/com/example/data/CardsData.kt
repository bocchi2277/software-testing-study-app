package com.example.data

import com.example.model.IstqbFlashcard

data class CardDef(
    val id: String,
    val term: String,
    val def: String,
    val ch: Int
)

data class PracticalTerm(
    val id: String,
    val term: String,
    val def: String,
    val example: String,
    val track: String = "سوق العمل"
)

object CardsData {
    private val raw: List<Triple<String, String, Int>> = listOf(
        Triple("Error (Mistake)", "خطأ بشري يؤدي إلى defect في work product.", 1),
        Triple("Defect (Bug / Fault)", "عيب أو خلل في work product قد يسبب failure عند التنفيذ.", 1),
        Triple("Failure", "ظهور سلوك غير متوافق مع المتوقع أثناء تشغيل النظام.", 1),
        Triple("Root cause", "السبب الأساسي الذي أدى إلى حدوث الـ Defect أو الـ Error.", 1),
        Triple("Debugging", "نشاط تطوير يحلل سبب الـ failure ويصلح الـ defect.", 1),
        Triple("Verification", "هل بنينا المنتج صحيحاً؟ (مطابقة المواصفات).", 1),
        Triple("Validation", "هل بنينا المنتج الصحيح؟ (يلبي حاجة المستخدم).", 1),
        Triple("Quality Assurance (QA)", "نشاط وقائي موجّه للعملية لتحسين الجودة ومنع الـ defects.", 1),
        Triple("Quality Control (QC)", "أنشطة موجهة للمنتج مثل الاختبار لاكتشاف الـ defects.", 1),
        Triple("Test basis", "الوثائق والمعلومات التي تُبنى عليها Test cases.", 1),
        Triple("Test condition", "جانب قابل للاختبار مستخرج من test basis.", 1),
        Triple("Test case", "مدخلات وشروط مسبقة ونتائج متوقعة لتحقيق هدف اختبار.", 1),
        Triple("Test procedure", "ترتيب تنفيذ Test cases وخطواته.", 1),
        Triple("Test suite", "مجموعة Test cases تُنفَّذ معاً.", 1),
        Triple("Test oracle", "مصدر يحدد النتيجة المتوقعة للاختبار.", 1),
        Triple("Testware", "كل مخرجات أنشطة الاختبار: خطط، حالات، بيانات، سكربتات، تقارير.", 1),
        Triple("Traceability", "ربط test basis بالاختبارات والنتائج لدعم الـ coverage وتحليل الأثر.", 1),
        Triple("Shift-left", "نقل أنشطة الاختبار لمراحل مبكرة من دورة التطوير.", 1),
        Triple("Tests wear out (Pesticide paradox)", "تكرار نفس الاختبارات يقلل قدرتها على اكتشاف defects جديدة.", 1),
        Triple("Defect clustering", "تتركز معظم الـ defects في عدد قليل من المكونات.", 1),
        Triple("Component (Unit) testing", "اختبار components الفردية منعزلة، غالباً يقوم به المطور.", 2),
        Triple("Integration testing", "اختبار التفاعل بين المكونات أو الأنظمة.", 2),
        Triple("System testing", "اختبار النظام ككل، وظيفياً وغير وظيفياً.", 2),
        Triple("Acceptance testing", "تحقق من أن النظام جاهز للنشر ويلبي احتياجات المستخدم/الأعمال.", 2),
        Triple("Alpha / Beta testing", "Alpha عند موقع المطور، وBeta لدى مستخدمين فعليين في بيئتهم.", 2),
        Triple("Functional testing", "تقييم الوظائف: ماذا يفعل النظام.", 2),
        Triple("Non-functional testing", "تقييم خصائص الجودة: أداء، أمان، استخدامية، توافق، موثوقية.", 2),
        Triple("Smoke testing", "فحص سريع لأهم الوظائف قبل الاختبار العميق.", 2),
        Triple("Confirmation testing", "إعادة الحالة الفاشلة للتأكد أن الـ defect أُصلح.", 2),
        Triple("Regression testing", "اكتشاف آثار جانبية لتغيير على ما كان يعمل.", 2),
        Triple("Maintenance testing", "اختبار بعد تعديل أو ترحيل أو إيقاف نظام قيد التشغيل.", 2),
        Triple("Impact analysis", "تقييم أثر التغيير لتحديد ما يجب إعادة اختباره.", 2),
        Triple("TDD / ATDD / BDD", "منهجيات Test-first: من الوحدة، من Acceptance criteria، ومن السلوك.", 2),
        Triple("Static testing", "فحص work products دون تنفيذ: Reviews وStatic analysis.", 3),
        Triple("Static analysis", "تحليل الكود بأدوات دون تنفيذه.", 3),
        Triple("Inspection", "أكثر أنواع المراجعة رسمية: أدوار ومقاييس وقوائم فحص.", 3),
        Triple("Walkthrough", "مراجعة يقودها المؤلف لشرح المنتج وجمع الملاحظات.", 3),
        Triple("Technical review", "مراجعة يجريها خبراء تقنيون للوصول إلى إجماع.", 3),
        Triple("Black-box testing", "اختبار مبني على المواصفات دون النظر للبنية الداخلية.", 4),
        Triple("White-box testing", "اختبار مبني على البنية الداخلية للكود.", 4),
        Triple("Equivalence partitioning", "تقسيم المدخلات لأقسام تتصرف بنفس الطريقة واختبار عنصر من كل قسم.", 4),
        Triple("Boundary value analysis", "اختبار قيم حدود الأقسام وما يجاورها.", 4),
        Triple("Decision table testing", "تغطية تركيبات الشروط ونتائجها.", 4),
        Triple("State transition testing", "اختبار الحالات والانتقالات والأحداث والشروط.", 4),
        Triple("Statement coverage", "نسبة الأوامر التنفيذية التي نُفذت.", 4),
        Triple("Branch coverage", "نسبة الفروع (True/False لكل قرار) التي نُفذت.", 4),
        Triple("Error guessing", "توقع الأخطاء بناءً على خبرة المختبر.", 4),
        Triple("Exploratory testing", "تعلم وتصميم وتنفيذ متزامن، غالباً بـ test charter.", 4),
        Triple("Checklist-based testing", "اختبار مبني على قائمة بنود مشتقة من الخبرة.", 4),
        Triple("User story", "وصف قصير لمتطلب من منظور المستخدم: Card, Conversation, Confirmation.", 4),
        Triple("Acceptance criteria", "شروط يجب تحققها ليُقبل المنتج/الـ story.", 4),
        Triple("Test plan", "وثيقة تصف الأهداف والنطاق والنهج والموارد والجدول والمخاطر.", 5),
        Triple("Entry criteria", "شروط الجاهزية قبل بدء نشاط اختبار.", 5),
        Triple("Exit criteria (DoD)", "شروط يجوز عندها إنهاء نشاط الاختبار.", 5),
        Triple("Three-point estimation", "E = (a + 4m + b) ÷ 6.", 5),
        Triple("Wideband Delphi", "تقدير جماعي بالخبراء عبر جولات.", 5),
        Triple("Test pyramid", "الكثير من اختبارات الوحدة، أقل للتكامل، أقل للواجهة.", 5),
        Triple("Risk", "حدث مستقبلي غير مؤكد يهدد تحقيق هدف، ويُقيَّم مستوى مخاطرته باحتمال الحدوث والأثر (Likelihood × Impact).", 5),
        Triple("Project risk / Product risk", "مخاطر إدارة المشروع مقابل مخاطر جودة المنتج.", 5),
        Triple("Risk-based testing", "توجيه الجهد حسب مستوى المخاطر.", 5),
        Triple("Test progress report", "تقرير دوري يبين التقدم والعوائق والمقاييس.", 5),
        Triple("Test completion report", "ملخص نهائي: ما اختُبر وما تبقّى وLessons learned.", 5),
        Triple("Configuration management", "التحكم في النسخ وعناصر التهيئة وTraceability.", 5),
        Triple("Defect report", "وصف defect يحتوي خطوات إعادة الإنتاج والفعلي والمتوقع.", 5),
        Triple("Severity vs Priority", "Severity أثر تقني، Priority إلحاح إصلاح.", 5),
        Triple("Test automation", "تنفيذ الاختبارات بأدوات: مفيدة للتكرار، تحتاج صيانة.", 6),
        Triple("Static analysis tool", "أداة تفحص الكود بلا تنفيذ (مثل SonarQube).", 6),
        Triple("CI/CD", "دمج وبناء ونشر آلي مع تشغيل الاختبارات تلقائياً.", 6)
    )

    private fun slug(s: String): String =
        s.lowercase()
            .replace(Regex("[^a-z0-9]+"), "-")
            .replace(Regex("^-|-$"), "")

    val CARDS: List<CardDef> = raw.map { (term, def, ch) ->
        CardDef(id = slug(term), term = term, def = def, ch = ch)
    }

    val GLOSSARY_EXAMPLES: Map<String, String> = mapOf(
        "error-mistake" to "مبرمج نسي إشارة `=` في شرط الخصم `age > 18` بدل `>= 18`.",
        "defect-bug-fault" to "الشرط الخاطئ `age > 18` الموجود فعلياً داخل ملف الكود.",
        "failure" to "عميل عمره 18 عاماً لم يحصل على الخصم المتفق عليه عند الدفع.",
        "verification" to "مراجعة وثيقة المتطلبات أو تشغيل Static analysis للتأكد من تطابقها مع المعايير.",
        "validation" to "اختبار تدفق شراء كامل من عميل حقيقي للتأكد أنه سهل ويلبي هدف العمل.",
        "quality-assurance-qa" to "وضع قائمة مراجعة قبل دمج أي Pull Request لمنع تكرار الأخطاء.",
        "quality-control-qc" to "تنفيذ Test cases على نسخة Staging واكتشاف عيوب الواجهة والـ API.",
        "shift-left" to "مشاركة المختبر في مراجعة User Story قبل بدء البرمجة لكشف حالات منسية.",
        "smoke-testing" to "التحقق السريع بعد النشر من فتح التطبيق وتسجيل الدخول وعرض الصفحة الرئيسية فقط.",
        "confirmation-testing" to "إعادة خطوة الدفع بكوبون بعد إصلاح المطور لعطل 500 للتأكد أنه اختفى.",
        "regression-testing" to "بعد تعديل صفحة الدفع، نعيد اختبار السلة والخصومات وتأكيد الطلب.",
        "equivalence-partitioning" to "لحقل عمر يقبل 18–60: نختبر قيمة واحدة صالحة مثل 30، وأخرى أصغر (10)، وثالثة أكبر (70).",
        "boundary-value-analysis" to "لنفس نطاق 18–60 (بحدين): نختبر 17، 18، 60، 61 مباشرة عند الحواف.",
        "statement-coverage" to "تنفيذ كل سطر قابل للتنفيذ مرة واحدة؛ قد يكفي 100% هنا دون تغطية الفرع الكاذب `else`.",
        "branch-coverage" to "اختبار المسارين True وFalse لكل شرط `if`؛ 100% منها تضمن 100% Statement coverage.",
        "exploratory-testing" to "تخصيص 60 دقيقة لاختبار سلة التسوق بأكواد خصم منتهية ومكررة دون خطوات مسبقة.",
        "severity-vs-priority" to "خطأ إملائي في اسم الشركة: Severity منخفضة لكن Priority عالية في الصفحة الرئيسية.",
        "risk-based-testing" to "منح بوابة الدفع 60% من وقت الاختبار لأن احتمال وتعطلها المالي أعلى من صفحة «من نحن»."
    )

    val PRACTICAL_TERMS: List<PracticalTerm> = listOf(
        PracticalTerm(
            id = "p-rest-api",
            term = "REST API",
            def = "واجهة برمجة تعتمد على HTTP لتبادل البيانات (غالباً JSON) بين العميل والخادم.",
            example = "إرسال `GET /api/orders/12` يعيد تفاصيل الطلب بصيغة JSON وكود `200 OK`.",
            track = "API & Postman"
        ),
        PracticalTerm(
            id = "p-status-codes",
            term = "HTTP Status Codes",
            def = "أكواد ثلاثية الأرقام في رد الخادم تشير لنتيجة الطلب.",
            example = "`201` تم الإنشاء، `400` بيانات ناقصة، `401` غير مسجل، `403` ممنوع الصلاحية، `500` عطل خادم.",
            track = "API & Postman"
        ),
        PracticalTerm(
            id = "p-postman-collection",
            term = "Postman Collection & Environment",
            def = "مجلد يجمع طلبات API واختباراتها مع متغيرات قابلة للتبديل بين بيئات Dev وStaging.",
            example = "تغيير متغير `{{baseUrl}}` مرة واحدة لتشغيل نفس الـ 20 اختباراً على بيئة الاختبار.",
            track = "API & Postman"
        ),
        PracticalTerm(
            id = "p-bearer-token",
            term = "Bearer Token (JWT)",
            def = "رمز مصادقة يُرسل في ترويسة `Authorization` لإثبات هوية المستخدم في طلبات API.",
            example = "حذف التوكن أو إرسال توكن منتهٍ يجب أن يرجع `401 Unauthorized` لا بيانات العميل.",
            track = "API & Postman"
        ),
        PracticalTerm(
            id = "p-scrum-sprint",
            term = "Scrum Sprint",
            def = "فترة زمنية قصيرة ثابتة (غالباً أسبوعان) يطوّر فيها الفريق ويختبر جزءاً قابلاً للإطلاق.",
            example = "كل Story تدخل Sprint يجب اختبارها والتحقق من DoD قبل Sprint Review.",
            track = "Agile & Jira"
        ),
        PracticalTerm(
            id = "p-backlog",
            term = "Product & Sprint Backlog",
            def = "Product Backlog قائمة متطلبات المشروع المرتبة؛ Sprint Backlog مهام الـ Sprint الحالي فقط.",
            example = "في جلسة Refinement يراجع الـ QA عناصر Product Backlog لكشف الغموض قبل إضافتها للـ Sprint.",
            track = "Agile & Jira"
        ),
        PracticalTerm(
            id = "p-dor",
            term = "Definition of Ready (DoR)",
            def = "شروط جاهزية الـ User Story قبل بدء المطور والـ QA العمل عليها داخل الـ Sprint.",
            example = "لن تبدأ الـ Story إن غاب التصميم أو لم تُكتب Acceptance Criteria واضحة.",
            track = "Agile & Jira"
        ),
        PracticalTerm(
            id = "p-bug-triage",
            term = "Bug Triage",
            def = "اجتماع قصير بين QA وDev وPO لفرز العيوب المفتوحة وتحديد أولوية إصلاحها وإصدارها.",
            example = "تصنيف عيب صفحة الإعدادات كـ P3 لإصدار الأسبوع القادم وتقديم عيب الدفع كـ P1 فوراً.",
            track = "Agile & Jira"
        ),
        PracticalTerm(
            id = "p-flaky-test",
            term = "Flaky Test",
            def = "اختبار آلي ينجح أحياناً ويفشل أحياناً على نفس الكود دون سبب حقيقي في التطبيق.",
            example = "استخدام `sleep(2000)` بدل انتظار ظهور العنصر يسبب فشلاً متقطعاً عند بطء الشبكة.",
            track = "الأتمتة والموبايل"
        ),
        PracticalTerm(
            id = "p-locator",
            term = "Locator / Test ID",
            def = "محدِّد يُستخدم في الأتمتة للعثور على عنصر في الواجهة مثل زر أو حقل إدخال.",
            example = "الاعتماد على `data-testid=\"submit_btn\"` أثبت بكثير من XPath طويل يعتمد على الترتيب.",
            track = "الأتمتة والموبايل"
        ),
        PracticalTerm(
            id = "p-ctmat-interrupt",
            term = "Interrupt Testing (CT-MAT)",
            def = "اختبار تصرف تطبيق الموبايل عند مقاطعته بأحداث النظام أو المستخدم ثم العودة له.",
            example = "وصول مكالمة أو تدوير الشاشة أو رفض إذن الكاميرا أثناء رفع صورة في التطبيق.",
            track = "الأتمتة والموبايل"
        ),
        PracticalTerm(
            id = "p-maestro",
            term = "Maestro UI Flow",
            def = "أداة أتمتة موبايل حديثة تصف خطوات الاختبار بملفات YAML مقروءة وسريعة الإعداد.",
            example = "`tapOn: \"Sign In\"` متبوعاً بـ `assertVisible: \"Dashboard\"` مع انتظار تلقائي لاستقرار الشاشة.",
            track = "الأتمتة والموبايل"
        )
    )

    fun toDefaultFlashcards(): List<IstqbFlashcard> = CARDS.map { card ->
        val chapterName = SyllabusData.findChapter(card.ch)?.ar ?: "الفصل ${card.ch}"
        IstqbFlashcard(
            id = card.id,
            term = card.term,
            question = "ما المقصود بمصطلح ${card.term} وفق منهج ISTQB؟",
            answer = card.def,
            chapter = card.ch,
            hint = "الفصل ${card.ch}: $chapterName",
            source = "istqb"
        )
    }
}

