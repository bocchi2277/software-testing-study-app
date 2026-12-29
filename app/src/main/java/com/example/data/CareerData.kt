package com.example.data

data class WeekPlan(val n: Int, val title: String, val topics: List<String>, val goal: String)
data class StageItem(val id: String, val text: String)
data class CareerStage(val id: String, val title: String, val why: String, val items: List<StageItem>)
data class PortfolioIdea(val title: String, val desc: String)
data class InterviewQa(
    val id: String,
    val category: String,
    val q: String,
    val a: String
)
data class NextCert(val name: String, val desc: String)
data class ExamFact(val key: String, val value: String)
data class BookingStep(val id: String, val text: String)

object CareerData {
    val DAILY_TIPS: List<String> = listOf(
        "راجع مصطلحات الـ Glossary 10 دقائق يومياً: أسئلة كثيرة تُحسم بالتعريف الدقيق.",
        "لا تحفظ فقط، اشرح المبدأ بصوت عالٍ كأنك تعلّمه لزميل (طريقة فاينمان).",
        "أسئلة K3 (الحسابات) هي أسهل نقاط تُكسب إن تدربت عليها. حلّ 3 منها يومياً.",
        "المراجعة المتباعدة أقوى من القراءة المتكررة: استخدم البطاقات يومياً.",
        "بعد كل سؤال خاطئ، اكتب لماذا أخطأت: معلومة ناقصة أم قراءة متسرعة؟",
        "جرّب تطبيق ما تعلمته على موقع حقيقي: اكتب حالات اختبار لصفحة تسجيل الدخول.",
        "النوم الجيد قبل الامتحان أهم من ساعة مراجعة إضافية.",
        "ابدأ الجلسة بأصعب موضوع عندما يكون تركيزك في أعلى مستوى.",
        "اقرأ المنهج الرسمي مرة كاملة: الامتحان مبني عليه حرفياً.",
        "كل 25 دقيقة تركيز تتبعها 5 دقائق راحة بلا هاتف."
    )

    val WEEKS: List<WeekPlan> = listOf(
        WeekPlan(1, "أساسيات الاختبار", listOf("1.1", "1.2", "1.3", "1.4", "1.5"), "أنهِ الفصل 1 + 15 بطاقة + 10 أسئلة من الفصل 1"),
        WeekPlan(2, "دورة التطوير وStatic testing", listOf("2.1", "2.2", "2.3", "3.1", "3.2"), "افهم المستويات والأنواع جيداً + 20 سؤالاً"),
        WeekPlan(3, "تقنيات Black-box (1)", listOf("4.1", "4.2.1", "4.2.2"), "طبّق EP وBVA على 5 أمثلة من موقع حقيقي"),
        WeekPlan(4, "تقنيات Black-box (2) و White-box", listOf("4.2.3", "4.2.4", "4.3"), "ارسم 3 جداول قرار ومخطط حالات + حل أسئلة الـ coverage"),
        WeekPlan(5, "الخبرة والتعاون والأدوات", listOf("4.4", "4.5", "6.1", "6.2"), "اكتب 3 user stories بمعايير قبول + جلسة استكشافية 60 دقيقة"),
        WeekPlan(6, "إدارة الاختبار (1)", listOf("5.1", "5.2", "5.3"), "تدرب على حسابات التقدير والمخاطر"),
        WeekPlan(7, "إدارة الاختبار (2) + مراجعة", listOf("5.4", "5.5"), "اكتب 3 Defect reports + راجع كل أخطائك السابقة"),
        WeekPlan(8, "مراجعة شاملة ومحاكاة الامتحان", emptyList(), "4 محاكاة امتحان بنتيجة ≥ 80% ثم احجز الامتحان")
    )

    val STAGES: List<CareerStage> = listOf(
        CareerStage(
            id = "s1",
            title = "1. الأساس النظري",
            why = "اللغة المشتركة للمهنة وبوابة أغلب الوظائف.",
            items = listOf(
                StageItem("s1a", "إنهاء منهج CTFL v4.0 كاملاً"),
                StageItem("s1b", "اجتياز محاكاة الامتحان 3 مرات متتالية بنتيجة ≥ 80%"),
                StageItem("s1c", "اجتياز امتحان ISTQB CTFL الفعلي")
            )
        ),
        CareerStage(
            id = "s2",
            title = "2. أساسيات تقنية",
            why = "المختبر الجيد يفهم كيف يعمل النظام الذي يختبره.",
            items = listOf(
                StageItem("s2a", "SQL: SELECT, JOIN, GROUP BY, WHERE"),
                StageItem("s2b", "Git: commit, branch, merge, pull request"),
                StageItem("s2c", "HTTP وREST وأكواد الحالة (200, 400, 401, 404, 500)"),
                StageItem("s2d", "استخدام Chrome DevTools (Network, Console, Elements)"),
                StageItem("s2e", "أساسيات Linux/Command line")
            )
        ),
        CareerStage(
            id = "s3",
            title = "3. الاختبار اليدوي العملي وAgile",
            why = "المهارة الأكثر طلباً في وظائف المبتدئين مع العمل اليومي داخل فرق Scrum.",
            items = listOf(
                StageItem("s3a", "كتابة 30 Test cases حقيقية لموقع تدريبي"),
                StageItem("s3b", "كتابة 10 Defect reports (حقيقية أو من مواقع التدريب)"),
                StageItem("s3c", "إجراء 3 جلسات استكشافية مع Test charter"),
                StageItem("s3d", "كتابة Test plan بسيط وTest summary report"),
                StageItem("s3e", "مراجعة متطلبات (Requirements review) وإيجاد ثغرات"),
                StageItem("s3f", "إدارة التذاكر والعيوب على Jira والمشاركة في أحداث Scrum")
            )
        ),
        CareerStage(
            id = "s4",
            title = "4. اختبار الـ API",
            why = "أغلب الأنظمة الحديثة تعتمد على APIs والاختبار عندها أسرع وأكثر ثباتاً.",
            items = listOf(
                StageItem("s4a", "إنشاء Collection في Postman بـ 15 طلباً"),
                StageItem("s4b", "كتابة Assertions بـ JavaScript وتشغيلها بـ Collection Runner"),
                StageItem("s4c", "اختبار حالات سلبية: توكن منتهٍ وبيانات ناقصة وأكواد 400/401/403"),
                StageItem("s4d", "تجهيز Environments ومتغيرات ديناميكية وتشغيلها بـ Newman")
            )
        ),
        CareerStage(
            id = "s5",
            title = "5. الأتمتة والموبايل",
            why = "ترفع قيمتك الوظيفية وراتبك بشكل ملحوظ في الويب والموبايل.",
            items = listOf(
                StageItem("s5a", "تعلم لغة واحدة جيداً: JavaScript/TypeScript أو Python أو Java"),
                StageItem("s5b", "أتمتة 10 سيناريوهات ويب بـ Playwright أو Selenium"),
                StageItem("s5c", "تطبيق Page Object Model وتقليل Flaky tests"),
                StageItem("s5d", "تشغيل الاختبارات على CI (GitHub Actions)"),
                StageItem("s5e", "أتمتة اختبارات API أو تدفقات الموبايل بـ Maestro / Appium")
            )
        ),
        CareerStage(
            id = "s6",
            title = "6. التخصص والتوظيف",
            why = "ابنِ ملفاً يثبت مهاراتك وليس شهاداتك فقط.",
            items = listOf(
                StageItem("s6a", "اختيار تخصص: أداء، أمان، جوال (CT-MAT)، Accessibility، أو SDET"),
                StageItem("s6b", "نشر Portfolio على GitHub (3 مشاريع على الأقل)"),
                StageItem("s6c", "تحديث LinkedIn وCV بصيغة ATS"),
                StageItem("s6d", "التقدم لـ 30 وظيفة/تدريب وتسجيل التعلم من كل رفض"),
                StageItem("s6e", "التحضير لمقابلات: حل 25 سؤالاً في المحاكي التفاعلي بصوت عالٍ")
            )
        )
    )

    val PORTFOLIO: List<PortfolioIdea> = listOf(
        PortfolioIdea("خطة اختبار كاملة لموقع تجارة إلكترونية", "Test plan، Test cases، Defect reports، وTest summary على Sauce Demo أو Practice Software Testing."),
        PortfolioIdea("مجموعة Postman موثقة", "Collection مع Assertions وEnvironments وتقرير تشغيل لـ Restful-booker."),
        PortfolioIdea("إطار أتمتة بـ Playwright + POM", "10 اختبارات على الأقل مع تقارير وتشغيل CI على GitHub Actions."),
        PortfolioIdea("ملف اختبار تطبيق موبايل (CT-MAT + Maestro)", "قائمة فحص المقاطعات والشبكات لتطبيق أندرويد + سيناريو Maestro YAML جاهز للتنفيذ."),
        PortfolioIdea("جلسات استكشافية موثقة", "3 Charters ونتائجها وdefects مكتشفة بلقطات شاشة."),
        PortfolioIdea("تقرير Accessibility وأداء", "فحص موقع حقيقي بـ Lighthouse وWAVE مع توصيات.")
    )

    val INTERVIEW_CATEGORIES: List<String> = listOf(
        "الكل",
        "الأساسيات",
        "السيناريوهات",
        "API والبيانات",
        "Agile و Jira",
        "الأتمتة والموبايل"
    )

    val INTERVIEW: List<InterviewQa> = listOf(
        InterviewQa(
            id = "iv_ver_val",
            category = "الأساسيات",
            q = "ما الفرق بين Verification وValidation؟",
            a = "Verification (Static غالباً): هل نبني المنتج صحيحاً وفق المواصفات والمتطلبات؟ مثل Reviews. Validation (Dynamic غالباً): هل بنينا المنتج الصحيح الذي يلبي حاجة المستخدم الفعلية في بيئة التشغيل؟"
        ),
        InterviewQa(
            id = "iv_sev_prio",
            category = "الأساسيات",
            q = "ما الفرق بين Severity وPriority؟ أعطني مثالاً من الواقع.",
            a = "Severity تقيس الأثر التقني للـ defect على النظام (يحددها المختبر)، بينما Priority تحدد أولوية وإلحاح الإصلاح زمنياً (يحددها Product Owner). مثال Low Severity / High Priority: خطأ إملائي في اسم الشركة على الصفحة الرئيسية. مثال High Severity / Low Priority: انهيار في تقرير مالي سنوي نادر الاستخدام."
        ),
        InterviewQa(
            id = "iv_bug_life",
            category = "الأساسيات",
            q = "اشرح دورة حياة الـ defect (Bug Lifecycle).",
            a = "New ← Assigned / Open ← Fixed ← Ready for Retest ← Retest ← Closed. مع حالات بديلة مثل: Reopened (إذا استمر العطل بعد الإصلاح)، Rejected / Not a Bug، Duplicate (مكرر)، وDeferred (مؤجل لإصدار لاحق)."
        ),
        InterviewQa(
            id = "iv_smoke_sanity_reg",
            category = "الأساسيات",
            q = "ما الفرق بين Smoke وSanity وRegression Testing؟",
            a = "Smoke: فحص سريع وسطحي لأهم الوظائف الحرجة لتقرير قبول البناء (Build Verification). Sanity: فحص مركّز وضيق على وحدة محددة بعد إصلاح عيب للتأكد أن الإصلاح يعمل. Regression: إعادة اختبار شاملة لضمان أن التعديلات الجديدة لم تكسر وظائف كانت تعمل."
        ),
        InterviewQa(
            id = "iv_techniques",
            category = "الأساسيات",
            q = "ما أنواع تقنيات تصميم الاختبار التي تعرفها؟ ومتى تستخدم كل منها؟",
            a = "Black-box (من المواصفات): Equivalence Partitioning، Boundary Value Analysis، Decision Table، State Transition. White-box (من الكود): Statement Coverage وBranch Coverage. Experience-based (عند نقص الوثائق أو لضيق الوقت): Error Guessing، Exploratory Testing، وChecklist-based."
        ),
        InterviewQa(
            id = "iv_case_vs_scenario",
            category = "الأساسيات",
            q = "ما الفرق بين Test Scenario وTest Case؟",
            a = "Test Scenario وصف عالي المستوى لـ«ماذا نختبر» (مثل: التحقق من إتمام الدفع ببطاقة صالحة). أما Test Case فهو توثيق تفصيلي لـ«كيف نختبر» يضم Preconditions، Test Data، خطوات مرقمة، وExpected Result قابلة للتحقق."
        ),
        InterviewQa(
            id = "iv_login",
            category = "السيناريوهات",
            q = "كيف تختبر صفحة تسجيل دخول (Login Page) بشكل شامل؟",
            a = "1) إيجابي: بريد وكلمة مرور صحيحان + تذكّرني. 2) سلبي: كلمة مرور خاطئة، بريد غير مسجل، حقول فارغة، مسافات زائدة. 3) حدود BVA: أقل وأقصى طول لكلمة المرور. 4) أمان: إخفاء كلمة المرور، SQL Injection، قفل مؤقت بعد محاولات فاشلة، عدم كشف وجود الحساب في رسالة الخطأ. 5) استخدامية وتوافق: تنقل Tab، رسائل واضحة، Chrome/Safari/موبايل."
        ),
        InterviewQa(
            id = "iv_dev_reject",
            category = "السيناريوهات",
            q = "ماذا تفعل إذا رفض المطور الـ defect وقال «Works on my machine» أو «ليس عيباً»؟",
            a = "أتجنب الجدل الشخصي وأركّز على الأدلة: أتحقق من البيئة والإصدار والبيانات، وأراجع المتطلب أو Acceptance Criteria معاً، وأشاركه فيديو/سجل Network/Console أو أعيد الإنتاج أمامه. إن بقي خلاف في تفسير المتطلب أرفعه بهدوء لـ Product Owner لاتخاذ قرار."
        ),
        InterviewQa(
            id = "iv_prioritize",
            category = "السيناريوهات",
            q = "تبقى ساعتان على الإطلاق ولديك 50 Test Case؛ كيف تقرر ماذا تختبر؟",
            a = "أطبّق Risk-Based Testing: أبدأ فوراً بـ Smoke للوظائف الحرجة للإيرادات والأمان (تسجيل الدخول، الدفع، الصلاحيات)، ثم الأجزاء التي تغيّرت في هذا الإصدار. ما يتبقى دون اختبار أوثّقه بشفافية في تقرير مختصر للـ PO والمدير مع توضيح المخاطر قبل قرار الإطلاق."
        ),
        InterviewQa(
            id = "iv_leakage",
            category = "السيناريوهات",
            q = "ما هو Defect Leakage؟ وماذا تفعل لو هرب عيب خطير للإنتاج؟",
            a = "Defect Leakage هو نسبة العيوب التي وصلت إلى الإنتاج مقسومة على إجمالي العيوب المكتشفة (في الاختبار + الإنتاج). لو هرب عيب: 1) أساعد في التحقق من Hotfix فوراً، 2) أجري Root Cause Analysis بلا لوم لمعرفة لماذا لم يُكتشف، 3) أضيف Test Case أو Regression آلي يغطي السيناريو مستقبلاً."
        ),
        InterviewQa(
            id = "iv_star_bug",
            category = "السيناريوهات",
            q = "حدّثني عن أصعب أو أهم defect اكتشفته (بصيغة STAR).",
            a = "نظّم إجابتك بـ STAR: Situation (وصف الميزة والسياق)، Task (هدف الاختبار)، Action (كيف فكرت خارج النص المعتاد: مثل اختبار Race Condition أو التلاعب بـ Payload في Network)، Result (ما الضرر المالي/الأمني الذي منعته وكيف حُسِّن الاختبار بعده)."
        ),
        InterviewQa(
            id = "iv_http_methods",
            category = "API والبيانات",
            q = "ما الفروق العملية بين طلبات HTTP: GET وPOST وPUT وPATCH وDELETE؟",
            a = "GET لقراءة البيانات (Idempotent ولا يغيّر الحالة). POST لإنشاء مورد جديد أو تنفيذ إجراء (غير Idempotent). PUT لاستبدال المورد كاملاً. PATCH لتحديث حقول جزئية فقط. DELETE لحذف المورد. عند الاختبار نتحقق أن كل دالة تُرجع الكود الصحيح وتحترم الصلاحيات."
        ),
        InterviewQa(
            id = "iv_status_codes",
            category = "API والبيانات",
            q = "ما أهم Status Codes في REST API وما الفرق بين 401 و403؟",
            a = "200 OK (نجاح)، 201 Created (تم الإنشاء)، 204 No Content (نجاح بلا جسم رد مثل الحذف)، 400 Bad Request (طلب أو صيغة خاطئة)، 404 Not Found، 422 Unprocessable Entity (فشل Validation)، 500 Internal Server Error (خطأ خادم). الفرق الجوهري: 401 Unauthorized تعني المستخدم غير معروف/التوكن مفقود أو منتهٍ، بينما 403 Forbidden تعني هويته معروفة لكنه لا يملك صلاحية الوصول."
        ),
        InterviewQa(
            id = "iv_postman_scripts",
            category = "API والبيانات",
            q = "كيف تستخدم Postman Environments وTest Scripts لأتمتة فحص API؟",
            a = "أحفظ القيم المتغيرة مثل baseUrl وauthToken في Environments (Dev / Staging) بدل كتابتها يدوياً، وأستخرج التوكن تلقائياً عبر pm.environment.set من استجابة تسجيل الدخول. ثم أكتب Assertions في تبويب Tests بـ JavaScript مثل التحقق من pm.response.to.have.status(200) وزمن الاستجابة وبنية JSON وأشغّلها بـ Collection Runner أو Newman على CI."
        ),
        InterviewQa(
            id = "iv_api_negative",
            category = "API والبيانات",
            q = "ما الحالات السلبية (Negative Cases) التي تختبرها لأي Endpoint جديد؟",
            a = "إرسال حقول إلزامية فارغة أو مفقودة، أنواع بيانات خاطئة (String بدل Int)، قيم حدودية، توكن غير صالح أو منتهٍ (401)، مستخدم يحاول تعديل بيانات مستخدم آخر IDOR (403)، معرف غير موجود (404)، تكرار سجل فريد (409)، ومحاولة حقن قيم ضخمة أو أحرف خاصة."
        ),
        InterviewQa(
            id = "iv_sql",
            category = "API والبيانات",
            q = "اكتب استعلام SQL يعرض أكثر 5 عملاء طلباً في جدول orders.",
            a = "SELECT customer_id, COUNT(*) AS orders_count FROM orders GROUP BY customer_id ORDER BY orders_count DESC LIMIT 5;\nوللفحص السريع لبيانات عملاء بلا طلبات نستخدم LEFT JOIN مع جدول customers."
        ),
        InterviewQa(
            id = "iv_scrum_qa",
            category = "Agile و Jira",
            q = "ما دور مهندس الجودة في أحداث Scrum الأربعة؟",
            a = "1) Sprint Planning: مراجعة وضوح Acceptance Criteria واكتشاف الغموض وتقدير جهد الاختبار (Shift-left). 2) Daily Standup: مشاركة التقدم وتنبيه الفريق مبكراً لأي عائق أو بيئة متوقفة. 3) Sprint Review: التأكد من استيفاء DoD قبل العرض. 4) Retrospective: اقتراح تحسينات لخفض العيوب المتكررة وتحسين التعاون."
        ),
        InterviewQa(
            id = "iv_jira_workflow",
            category = "Agile و Jira",
            q = "كيف تُنظّم العمل على Jira وتُفرّق بين Story وTask وBug وSub-task؟",
            a = "Story ميزة بقيمة للمستخدم؛ Sub-task مهام فرعية داخل الـ Story (مثل تنفيذ الواجهة أو كتابة حالات الاختبار)؛ Task عمل تقني عام؛ Bug عيب وظيفي يُربط غالباً بالـ Story الأصلية ويُحدَّد له Affects Version وSeverity وPriority لمتابعته في Bug Triage عبر حالات التذكرة من Ready for QA إلى Done أو Reopened."
        ),
        InterviewQa(
            id = "iv_dor_dod",
            category = "Agile و Jira",
            q = "ما الفرق بين Definition of Ready (DoR) وDefinition of Done (DoD)؟",
            a = "DoR شروط دخول الـ User Story إلى الـ Sprint (متطلبات واضحة، Acceptance Criteria قابلة للاختبار، وتوفر التصميم والاعتماديات). أما DoD فهي معايير اكتمال العنصر ليكون قابلاً للإصدار (كود مُراجع، Unit & Integration tests ناجحة، لا عيوب حرجة مفتوحة، وموافق عليه من QA)."
        ),
        InterviewQa(
            id = "iv_shift_left",
            category = "Agile و Jira",
            q = "كيف تطبّق مبدأ Shift-Left عملياً في بيئة Agile؟",
            a = "أحضر جلسات Refinement وThree Amigos (PO + Dev + QA) قبل بدء البرمجة لصياغة سيناريوهات Given/When/Then، أراجع التصاميم وعقود API (Swagger/OpenAPI)، وأطلب من المطورين تشغيل Unit وSmoke tests قبل تسليم البناء للـ QA."
        ),
        InterviewQa(
            id = "iv_pyramid",
            category = "الأتمتة والموبايل",
            q = "اشرح Test Pyramid ولماذا لا نؤتمت كل شيء عبر الواجهة (UI)؟",
            a = "الهرم يضم قاعدة كبيرة من Unit Tests (سريعة ورخيصة)، تليها طبقة API / Integration Tests (متوسطة التكلفة ومستقرة)، وفي القمة عدد محدود من UI E2E Tests لأنها أبطأ في التنفيذ وأكثر عرضة للكسر عند تغيير التصميم."
        ),
        InterviewQa(
            id = "iv_no_automate",
            category = "الأتمتة والموبايل",
            q = "متى يجب عدم أتمتة الاختبار؟",
            a = "الاختبارات التي تُنفذ مرة واحدة، الميزات التي تتغير واجهتها يومياً قبل الاستقرار، الاختبار الاستكشافي وتجربة المستخدم (Usability)، أو عندما تكون تكلفة البناء والصيانة أعلى من قيمة التكرار المتوقعة."
        ),
        InterviewQa(
            id = "iv_pom_flaky",
            category = "الأتمتة والموبايل",
            q = "ما هو Page Object Model (POM)؟ وكيف تعالج Flaky Tests في الأتمتة؟",
            a = "POM نمط يفصل محددات (Locators) ودوال كل صفحة في كلاس مستقل عن ملفات الاختبار لتقليل التكرار وتسهيل الصيانة. أما Flaky Tests فأعالجها باستبدال sleep الثابت بـ Explicit/Auto Waits، استخدام data-testid مستقرة، وعزل بيانات كل اختبار لئلا يعتمد على حالة اختبار قبله."
        ),
        InterviewQa(
            id = "iv_mobile_ctmat",
            category = "الأتمتة والموبايل",
            q = "ما التحديات الخاصة باختبار تطبيقات الموبايل (CT-MAT) مقارنة بالويب؟",
            a = "تنوع الشاشات وإصدارات Android/iOS (Fragmentation)، اختبارات المقاطعة (Interrupts: مكالمات، إشعارات، تدوير الشاشة، تصغير التطبيق)، تبديل الشبكة وضعف الإنترنت (Offline/3G/Wi-Fi)، الأذونات (الكاميرا والموقع عند الرفض المتكرر)، واستهلاك البطارية والذاكرة. كما نختبر على Real Devices للأداء والحساسات بجانب المحاكيات."
        ),
        InterviewQa(
            id = "iv_maestro_appium",
            category = "الأتمتة والموبايل",
            q = "ما الفرق العملي بين Maestro وAppium في أتمتة اختبارات الموبايل؟",
            a = "Appium يعتمد على WebDriver ويدعم لغات برمجة متعددة (Java/JS/Python) وهو مرن للمشاريع الكبيرة والمعقدة لكنه أبطأ في الإعداد. أما Maestro فأداة حديثة تكتب تدفقات UI بصيغة YAML بسيطة وسريعة الإعداد ومقاومة للـ Flakiness عبر انتظار استقرار الواجهة تلقائياً."
        )
    )

    val CERTS: List<NextCert> = listOf(
        NextCert("CTFL — Foundation Level v4.0", "نقطة البداية، وتغطي بالفعل أساسيات الاختبار في Agile."),
        NextCert("CT-MAT — Mobile Application Testing", "شهادة متخصصة في اختبار تطبيقات الموبايل: التحديات، الأنواع، الأدوات، والأتمتة."),
        NextCert("CTAL-AT — Advanced Agile Tester v2.0", "بديل الترقية المتقدم لـ Agile (بدلاً من CTFL-AT التي ستتوقف تدريجياً في 2027)."),
        NextCert("CTAL-TA — Test Analyst v4.0", "تحليل وتصميم الاختبار المتقدم."),
        NextCert("CTAL-TAE — Test Automation Engineer", "هندسة الأتمتة."),
        NextCert("CTAL-TM — Test Manager v3.0", "إدارة الاختبار (لاحقاً بعد خبرة)."),
        NextCert("CT-SEC / CT-PT / CT-AI", "أمان، أداء، وذكاء اصطناعي: حسب التخصص (راجع istqb.org للتوفر والمتطلبات).")
    )

    val CV_TIPS: List<String> = listOf(
        "اجعل CV صفحة واحدة، وضع المهارات التقنية (SQL، Postman، Playwright/Maestro، Jira) والشهادة أعلاه.",
        "اكتب الإنجازات بأرقام: «كتبت 40 Test cases واكتشفت 12 defects» أقوى من «أجريت اختبارات».",
        "ضع رابط GitHub وLinkedIn واجعلهما متسقين مع CV.",
        "استخدم كلمات من إعلان الوظيفة (ATS): Test cases, Bug reports, API testing, Postman, Agile, Scrum, Jira.",
        "للمبتدئين: المشاريع التدريبية والتطوع في اختبار تطبيقات مفتوحة المصدر تُحسب خبرة."
    )

    val EXAM_FACTS: List<ExamFact> = listOf(
        ExamFact("عدد الأسئلة", "40 سؤال اختيار من متعدد (اختيار واحد صحيح)"),
        ExamFact("الزمن", "60 دقيقة (و+25% أي 75 دقيقة لغير الناطقين بالإنجليزية كلغة أم، تحقق مع مزود الامتحان)"),
        ExamFact("درجة النجاح", "65% أي 26 إجابة صحيحة من 40"),
        ExamFact("الدرجات", "كل سؤال بدرجة واحدة، لا خصم على الخطأ"),
        ExamFact("مستويات الأسئلة", "K1 Remember (تذكّر)، K2 Understand (فهم)، K3 Apply (تطبيق: حسابات وتقنيات)"),
        ExamFact("الصلاحية", "شهادة CTFL صالحة مدى الحياة (حسب سياسة ISTQB الحالية)")
    )

    val BOOKING_STEPS: List<BookingStep> = listOf(
        BookingStep("b1", "حمّل منهج CTFL v4.0 الرسمي واقرأه كاملاً مرة واحدة على الأقل"),
        BookingStep("b2", "في مصر: سجّل عبر الهيئة المصرية ESTB ومركز SECC (estb.org.eg)، أو راجع مزود بلدك على istqb.org"),
        BookingStep("b3", "قارن الأسعار والصيغة (في المركز أو عن بعد Online Proctored)"),
        BookingStep("b4", "أنهِ 4 محاكاة امتحان بنتيجة ≥ 80% قبل الحجز"),
        BookingStep("b5", "احجز موعداً قبل 2–3 أسابيع من اليوم المستهدف وسجّله هنا"),
        BookingStep("b6", "جهّز الهوية، وجرّب كاميرا/مايك/إنترنت إن كان الامتحان عن بعد"),
        BookingStep("b7", "نم جيداً وراجع المصطلحات فقط ليلة الامتحان")
    )

    val EXAM_TIPS: List<String> = listOf(
        "وزّع الوقت: دقيقة ونصف لكل سؤال، تخطَّ الصعب وارجع له.",
        "اقرأ السؤال كاملاً وانتبه لكلمات NOT / EXCEPT / MOST / BEST.",
        "استبعد الخيارات الخاطئة أولاً (غالباً خياران خاطئان بوضوح).",
        "لا يوجد خصم على الخطأ: أجب عن جميع الأسئلة.",
        "أسئلة K3 (الحسابات): EP، BVA، Decision table، State transition، Coverage، Three-point. تدرب عليها كثيراً.",
        "اعتمد على تعريفات المنهج لا على خبرتك العملية إن تعارضت.",
        "استخدم Glossary الرسمي، فبعض الأسئلة تعتمد على المصطلح بدقة."
    )

    val TEMPLATES: Map<String, String> = mapOf(
        "tc" to """ID: TC-LOGIN-001
Title: Login succeeds with valid credentials
Priority: High | Traces to: REQ-12
Preconditions: An active registered user exists
Test data: email=user@test.com, password=Valid#123
Steps:
1. Open /login
2. Enter the email and the password
3. Click "Login"
Expected result: User is redirected to /dashboard and the user name appears in the header""",
        "bug" to """Title: Checkout: "Pay now" does nothing when a coupon is applied
Environment: Build 2.4.1 (staging), Chrome 126, Windows 11
Preconditions: Logged in, cart has 1 item
Steps to reproduce:
1. Add any item to the cart
2. Apply coupon SAVE10
3. Click "Pay now"
Actual result: Nothing happens; console shows a 500 error from /api/pay
Expected result: Payment page opens (per REQ-31)
Reproducibility: 3 of 3 attempts; works without the coupon
Severity: High | Priority: High
Attachments: screen recording, console log""",
        "charter" to """Charter: Explore checkout
With: expired and invalid coupons, different currencies
To discover: pricing and rounding errors
Time-box: 60 minutes
Notes: (areas covered, questions, bugs found, ideas for next session)""",
        "plan" to """Test Plan — [Project name]
1. Objectives & scope (in / out of scope)
2. Test approach: levels, types, techniques, automation
3. Entry criteria: build deployed, test data ready, smoke passed
4. Exit criteria: all critical tests executed, no open Sev-1/2, coverage >= 90% of requirements
5. Environment & tools
6. Roles & schedule
7. Risks & mitigation (Likelihood x Impact)
8. Deliverables: test cases, defect reports, summary report""",
        "summary" to """Test Summary Report — [Release x.y]
Period: [from] – [to]
Scope tested / not tested:
Results: planned N, executed N, passed N, failed N, blocked N
Defects: total N | open by severity: Critical 0, High 1, Medium 3, Low 5
Deviations from plan:
Residual risks:
Recommendation: Go / No-go with conditions""",
        "story" to """As a registered customer
I want to reset my password by email
So that I can regain access to my account

Acceptance criteria (Given / When / Then):
- Given a registered email, When I request a reset, Then I receive a link valid for 30 minutes
- Given an expired link, When I open it, Then I see an error and a button to request a new link
- Given a weak new password, When I submit, Then the system rejects it and explains the rules""",
        "api" to """// Postman Tests Tab (POST /auth/login or /booking)
pm.test("Status code is 200 OK", function () {
    pm.response.to.have.status(200);
});

pm.test("Response time < 500ms", function () {
    pm.expect(pm.response.responseTime).to.be.below(500);
});

const jsonData = pm.response.json();
pm.test("Token exists and save to environment", function () {
    pm.expect(jsonData).to.have.property("token");
    pm.environment.set("authToken", jsonData.token);
});""",
        "agile_jira" to """Jira Sprint QA Checklist & Bug Triage
Story: [PROJ-104] Checkout discount validation
Linked QA Sub-tasks:
- [ ] Review Acceptance Criteria during Sprint Planning (DoR check)
- [ ] Prepare positive/negative/boundary Test Cases
- [ ] Run API + UI verification on Staging build
- [ ] Triage bugs in Daily: Set Severity, Priority, Affects Version, Fix Version
- [ ] Confirm Definition of Done (No open Sev-1/2, regression green)""",
        "mobile" to """# Maestro Mobile Flow (login_flow.yaml)
appId: com.example.shop
---
- launchApp
- assertVisible: "Login"
- tapOn: "Email"
- inputText: "qa.user@test.com"
- tapOn: "Password"
- inputText: "Valid#123"
- tapOn: "Sign In"
- assertVisible: "Welcome"
# Interrupt check: rotate, airplane mode, deny permission twice"""
    )
}
