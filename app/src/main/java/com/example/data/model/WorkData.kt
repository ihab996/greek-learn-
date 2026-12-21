package com.example.data.model

object WorkData {
    val categories: List<WorkCategory> = listOf(
        WorkCategory("all", "الكل"),
        WorkCategory("materials", "المواد والمعادن"),
        WorkCategory("tools", "الأدوات والمعدات"),
        WorkCategory("actions", "العمل والتنفيذ"),
        WorkCategory("structure", "الهيكل والمخططات"),
        WorkCategory("workplace", "العمل والأجور"),
        WorkCategory("sentences", "جمل الموقع"),
        WorkCategory("safety", "السلامة المهنية"),
    )

    val items: List<WorkItem> = listOf(
        // 1. المواد والمعادن (Materials & Metals)
        WorkItem("w1", "materials", "το σίδερο", "تو سيذيرو", "الحديد", noteArabic = "يُستخدم يومياً في الموقع للإشارة لأسياخ الحديد"),
        WorkItem("w2", "materials", "ο οπλισμός", "أو أوبليزموس", "حديد التسليح", noteArabic = "مصطلح هندسي في المخططات الإنشائية"),
        WorkItem("w3", "materials", "ο χάλυβας", "أو خاليفاس", "الفولاذ / الصلب"),
        WorkItem("w4", "materials", "το μπετόν / το σκυρόδεμα", "تو بيتون / تو سكيروذما", "الخرسانة / الباطون"),
        WorkItem("w5", "materials", "ο συνδετήρας", "أو سينذيتيراس", "الكانة (الجمع: οι συνδετήρες — الكانات)", noteArabic = "أساور الحديد التي تربط أسياخ العمود أو الكمرة"),
        WorkItem("w6", "materials", "το δομικό πλέγμα", "تو ذوميكو بليغما", "شبكة الحديد الملحومة", noteArabic = "تُستخدم غالباً في الأسقف والأرضيات الخرسانية"),
        WorkItem("w7", "materials", "το σύρμα δεσίματος", "تو سيرما ذيسيماتوس", "سلك الربط", noteArabic = "يُسمّى في الموقع أيضاً: το σύρμα"),
        WorkItem("w8", "materials", "οι ράβδοι χάλυβα", "إي رافذي خاليفا", "أسياخ / قضبان الحديد"),
        WorkItem("w9", "materials", "η λαμαρίνα", "إي لامارينا", "الصاج / الألواح المعدنية"),
        WorkItem("w10", "materials", "ο σωλήνας", "أو سوليناس", "الأنبوب / الماسورة"),
        WorkItem("w11", "materials", "η γωνιά", "إي غونيا", "الزاوية الحديدية"),
        WorkItem("w12", "materials", "η σιδεροδοκός (Ι / Η)", "إي سيذيروذوكوس", "الكمرة الحديدية (آي بيم / إتش بيم)", noteArabic = "تُستخدم في الهياكل المعدنية والمستودعات"),
        WorkItem("w13", "materials", "οι αποστάτες", "إي أبوستاتيس", "البسكويت (فواصل الغطاء الخرساني)"),

        // 2. الأدوات والمعدات (Tools & Equipment)
        WorkItem("w14", "tools", "η τανάλια", "إي تاناليا", "الكماشة / الزردية", noteArabic = "أهم أداة يومية لربط الكانات وقص السلك"),
        WorkItem("w15", "tools", "ο κόφτης σιδήρων", "أو كوفتيس سيذيرون", "مقص الحديد اليدوي"),
        WorkItem("w16", "tools", "ο σιδηροκόφτης", "أو سيذيروكوفتيس", "ماكينة قطع الحديد الكهربائية"),
        WorkItem("w17", "tools", "ο κάμψης σιδήρων", "أو كامبسيس سيذيرون", "ماكينة ثني / عكف الحديد (الثناية)"),
        WorkItem("w18", "tools", "το μέτρο", "تو ميترو", "المتر / شريط القياس"),
        WorkItem("w19", "tools", "το αλφάδι", "تو ألفاذي", "ميزان الماء (الليفل)"),
        WorkItem("w20", "tools", "το σφυρί", "تو سفيري", "المطرقة / الشاكوش"),
        WorkItem("w21", "tools", "ο τροχός κοπής", "أو تروخوس كوبيس", "الصاروخ (جلاخة القطع)"),
        WorkItem("w22", "tools", "η ηλεκτροκόλληση", "إي إليكتروكوليسي", "ماكينة اللحام الكهربائي"),
        WorkItem("w23", "tools", "η σκαλωσιά", "إي سكالوشيا", "السقالة"),
        WorkItem("w24", "tools", "ο γερανός", "أو غيرانوس", "الرافعة / الونش"),
        WorkItem("w25", "tools", "το κράνος ασφαλείας", "تو كرانوس أسفالياس", "خوذة السلامة"),
        WorkItem("w26", "tools", "τα γάντια εργασίας", "تا غانديا إرغاسياس", "قفازات العمل"),
        WorkItem("w27", "tools", "τα παπούτσια ασφαλείας", "تا بابوتسيا أسفالياس", "حذاء السلامة"),
        WorkItem("w28", "tools", "η ζώνη ασφαλείας", "إي زوني أسفالياس", "حزام الأمان (للارتفاعات)"),

        // 3. العمل والتنفيذ (Actions & Rebar Work)
        WorkItem("w29", "actions", "κόβω το σίδερο", "كوفو تو سيذيرو", "أقطع الحديد"),
        WorkItem("w30", "actions", "λυγίζω / στραβώνω", "ليغيزو / سترافونو", "أثني / أعكف السيخ", noteArabic = "في الورش يُقال كثيراً «στραβώνω» للثني السريع"),
        WorkItem("w31", "actions", "δένω τα σίδερα", "ذينو تا سيذيرا", "أربط أسياخ الحديد"),
        WorkItem("w32", "actions", "κολλάω", "كولاو", "ألحم (لحام كهربائي)"),
        WorkItem("w33", "actions", "μετράω", "ميتراو", "أقيس"),
        WorkItem("w34", "actions", "τοποθετώ τον οπλισμό", "توبوثيتو تون أوبليزمو", "أركّب / أضع حديد التسليح"),
        WorkItem("w35", "actions", "μεταφέρω τα υλικά", "ميتافيرو تا إيليكا", "أنقل المواد"),
        WorkItem("w36", "actions", "ελέγχω το σχέδιο", "إيلينخو تو سخيذيو", "أراجع المخطط الهندسي"),
        WorkItem("w37", "actions", "ανεβάζω με τον γερανό", "أنيفازو مي تون غيرانو", "أرفع بالرافعة / الونش"),
        WorkItem("w38", "actions", "καθαρίζω το χώρο", "كاثاريزو تو خورو", "أنظف موقع العمل"),

        // 4. الهيكل والمخططات (Structure & Blueprints)
        WorkItem("w39", "structure", "το σχέδιο", "تو سخيذيو", "المخطط / الرسم الهندسي"),
        WorkItem("w40", "structure", "το εργοτάξιο", "تو إرغوتاكسـيو", "موقع البناء / الورشة الإنشائية"),
        WorkItem("w41", "structure", "τα θεμέλια", "تا ثيميليا", "الأساسات / القواعد"),
        WorkItem("w42", "structure", "η κολώνα / το υποστύλωμα", "إي كولونا / تو إيبوستيلوما", "العمود"),
        WorkItem("w43", "structure", "το δοκάρι", "تو ذوكاري", "الجسر / الكمرة"),
        WorkItem("w44", "structure", "η πλάκα", "إي بلاكا", "السقف / البلاطة الخرسانية"),
        WorkItem("w45", "structure", "το τοιχίο", "تو تيخيو", "جدار القص / الحائط الخرساني"),
        WorkItem("w46", "structure", "η σκάλα", "إي سكالا", "الدرج / السلم"),
        WorkItem("w47", "structure", "ο ξυλότυπος / το καλούπι", "أو كسيلوتيبوس / تو كالوبي", "الطوبار / الشدّة الخشبية"),
        WorkItem("w48", "structure", "η διάμετρος (Φ)", "إي ذياميتروس (في)", "القطر (مثلاً: Φ12 / Φ16)", noteArabic = "في اليونانية يُنطق الرمز Φ باسم «في» مثل Φ12 = في ذوذيكا"),
        WorkItem("w49", "structure", "το μήκος", "تو ميكوس", "الطول"),
        WorkItem("w50", "structure", "η απόσταση", "إي أبوستاسي", "المسافة / التباعد بين الكانات أو الأسياخ"),
        WorkItem("w51", "structure", "η επικάλυψη", "إي إيبيكاليبسي", "الغطاء الخرساني للحديد"),
        WorkItem("w52", "structure", "η αγκύρωση", "إي أنغيروسي", "التثبيت / التراكب / التشريك"),

        // 5. أدوار العمل والأجور (Workplace, Roles & Pay)
        WorkItem("w53", "workplace", "ο σιδεράς", "أو سيذيراس", "الحدّاد (حديد تسليح ومعمار)"),
        WorkItem("w54", "workplace", "ο ηλεκτροσυγκολλητής", "أو إليكتروسينغوليتيس", "اللحّام"),
        WorkItem("w55", "workplace", "ο εργοδηγός / ο υπεύθυνος", "أو إرغوذيغوس / أو إبيفثينوس", "المشرف / رئيس العمال / المعلم"),
        WorkItem("w56", "workplace", "ο μηχανικός", "أو ميخانيكوس", "المهندس"),
        WorkItem("w57", "workplace", "ο εργοδότης", "أو إرغوذوتيس", "صاحب العمل"),
        WorkItem("w58", "workplace", "ο συνάδελφος", "أو سيناذيلفوس", "زميل العمل"),
        WorkItem("w59", "workplace", "το μεροκάματο", "تو ميروكاماتو", "اليومية (الأجر اليومي)"),
        WorkItem("w60", "workplace", "ο μισθός", "أو ميسثوس", "الراتب الشهري"),
        WorkItem("w61", "workplace", "η υπερωρία", "إي إيبيروريا", "العمل الإضافي (أوفرتايم)"),
        WorkItem("w62", "workplace", "η βάρδια", "إي فارذيا", "الوردية / الشفت"),
        WorkItem("w63", "workplace", "το διάλειμμα", "تو ذياليما", "الاستراحة"),
        WorkItem("w64", "workplace", "η άδεια", "إي آذيا", "الإجازة"),

        // 6. جمل الموقع والتواصل (On-Site Sentences)
        WorkItem("w65", "sentences", "Πού είναι το σχέδιο;", "بو إيني تو سخيذيو؟", "أين المخطط الهندسي؟", isSentence = true),
        WorkItem("w66", "sentences", "Χρειαζόμαστε σίδερα Φ12.", "خريازوماستي سيذيرا في ذوذيكا.", "نحتاج حديد تسليح قطر 12 ملم.", isSentence = true),
        WorkItem("w67", "sentences", "Κόψε αυτά τα σίδερα στα τέσσερα μέτρα.", "كوبسي أفتا تا سيذيرا ستا تيسيرا ميترا.", "اقطع هذه الأسياخ بطول أربعة أمتار.", isSentence = true),
        WorkItem("w68", "sentences", "Δέσε καλά τους συνδετήρες.", "ذيسي كالا توس سينذيتيريس.", "اربط الكانات بإحكام.", isSentence = true),
        WorkItem("w69", "sentences", "Βάλε τους συνδετήρες κάθε είκοσι εκατοστά.", "فالي توس سينذيتيريس كاثي إيكوسي إيكاتوستا.", "ضع الكانات كل عشرين سنتيمتراً.", isSentence = true),
        WorkItem("w70", "sentences", "Μην ξεχάσεις τους αποστάτες.", "مين كسيخاسيس توس أبوستاتيس.", "لا تنسَ فواصل الغطاء الخرساني (البسكويت).", isSentence = true),
        WorkItem("w71", "sentences", "Φέρε μου το μέτρο και την τανάλια.", "فيري مو تو ميترو كي تين تاناليا.", "أحضر لي المتر والكماشة.", isSentence = true),
        WorkItem("w72", "sentences", "Αυτή η κολώνα θέλει ακόμα δύο σίδερα.", "أفتي إي كولونا ثيلي أكوما ذيو سيذيرا.", "هذا العمود يحتاج سيخين إضافيين.", isSentence = true),
        WorkItem("w73", "sentences", "Πρέπει να ελέγξουμε τις διαστάσεις.", "بريبي نا إيلينكسومي تيس ذياستاسيس.", "يجب أن نراجع المقاسات والأبعاد.", isSentence = true),
        WorkItem("w74", "sentences", "Είναι έτοιμη η κολώνα για έλεγχο.", "إيني إيتيمي إي كولونا يا إيلينخو.", "العمود جاهز للفحص والاستلام.", isSentence = true),
        WorkItem("w75", "sentences", "Κράτα το σίδερο γερά.", "كراتا تو سيذيرو غيرا.", "أمسك السيخ جيداً.", isSentence = true),
        WorkItem("w76", "sentences", "Εντάξει, κατάλαβα πώς να το κάνω.", "إنداكسي، كاتالافا بوس نا تو كانو.", "حسناً، فهمت كيف أعملها.", isSentence = true),
        WorkItem("w77", "sentences", "Μπορείς να μου το δείξεις ξανά;", "بوريس نا مو تو ذيكسيس كسانا؟", "هل يمكنك أن تريني إياها مرة أخرى؟", isSentence = true),
        WorkItem("w78", "sentences", "Τι ώρα ξεκινάμε αύριο;", "تي أورا كسيكينامي أفريو؟", "في أي ساعة نبدأ العمل غداً؟", isSentence = true),
        WorkItem("w79", "sentences", "Τελειώσαμε αυτό το κομμάτι.", "تيليوسامي أفتو تو كومّاتي.", "أنهينا هذا الجزء.", isSentence = true),

        // 7. السلامة المهنية (Safety)
        WorkItem("w80", "safety", "Φόρα το κράνος σου.", "فورا تو كرانوس سو.", "ارتدِ خوذتك.", isSentence = true),
        WorkItem("w81", "safety", "Φόρα τα γάντια και τα παπούτσια ασφαλείας.", "فورا تا غانديا كي تا بابوتسيا أسفالياس.", "ارتدِ القفازات وحذاء السلامة.", isSentence = true),
        WorkItem("w82", "safety", "Πρόσεχε, είναι επικίνδυνο!", "بروسيخي، إيني إبيكينذينو!", "انتبه، هذا خطر!", isSentence = true),
        WorkItem("w83", "safety", "Μην στέκεσαι κάτω από τον γερανό.", "مين ستيكيسي كاتو أبو تون غيرانو.", "لا تقف تحت الرافعة / الونش.", isSentence = true),
        WorkItem("w84", "safety", "Πρόσεχε το ρεύμα!", "بروسيخي تو ريفما!", "انتبه من الكهرباء!", isSentence = true),
        WorkItem("w85", "safety", "Βάλε τη ζώνη ασφαλείας.", "فالي تي زوني أسفالياس.", "ارتدِ حزام الأمان (في الأماكن المرتفعة).", isSentence = true),
        WorkItem("w86", "safety", "Χρειάζομαι βοήθεια εδώ.", "خريازومي فويثيا إيدو.", "أحتاج مساعدة هنا.", isSentence = true),
        WorkItem("w87", "safety", "Υπάρχει ατύχημα, φωνάξτε βοήθεια!", "إيبارخي أتيخيما، فوناكستي فويثيا!", "هناك حادث، اطلبوا المساعدة فوراً!", isSentence = true),
    )

    fun buildWorkQuizQuestions(): List<QuizQuestion> {
        val termPool = items.filter { !it.isSentence }
        val sentencePool = items.filter { it.isSentence }
        val selectedTerms = termPool.shuffled().take(5)
        val selectedSentences = sentencePool.shuffled().take(3)
        val allCombined = (selectedTerms + selectedSentences).shuffled()

        return allCombined.mapIndexed { idx, item ->
            val pool = if (item.isSentence) sentencePool else termPool
            val distractors = pool.filter { it.id != item.id }.shuffled().take(3)
            if (idx % 2 == 0) {
                val options = (listOf(QuizOption(item.arabic, true)) +
                    distractors.map { QuizOption(it.arabic, false) }).shuffled()
                QuizQuestion(
                    prompt = if (item.isSentence) "ما معنى هذه الجملة في موقع العمل؟" else "ما معنى هذا المصطلح في مجال الحدادة والمعمار؟",
                    target = item.greek,
                    isTargetGreek = true,
                    speakText = item.greek,
                    options = options,
                    explanation = "«${item.greek}» (${item.translit}) تعني: ${item.arabic}.",
                )
            } else {
                val options = (listOf(QuizOption(item.greek, true, isGreek = true)) +
                    distractors.map { QuizOption(it.greek, false, isGreek = true) }).shuffled()
                QuizQuestion(
                    prompt = if (item.isSentence) "كيف نقول هذه الجملة في موقع البناء؟" else "ما المقابل اليوناني لهذا المصطلح؟",
                    target = item.arabic,
                    isTargetGreek = false,
                    speakText = item.greek,
                    options = options,
                    explanation = "«${item.arabic}» باليونانية هي: ${item.greek} (${item.translit}).",
                )
            }
        }
    }
}
