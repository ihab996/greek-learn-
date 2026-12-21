package com.example.data.model

object VocabData {
    val categories: List<VocabCategory> = listOf(
        VocabCategory("all", "الكل"),
        VocabCategory("greetings", "التحيات"),
        VocabCategory("numbers", "الأرقام"),
        VocabCategory("food", "الطعام والشراب"),
        VocabCategory("travel", "السفر والاتجاهات"),
        VocabCategory("daily", "الحياة اليومية"),
    )

    val items: List<VocabItem> = listOf(
        // Greetings
        VocabItem("v1", "greetings", "Καλημέρα", "كاليميرا", "صباح الخير"),
        VocabItem("v2", "greetings", "Καλησπέρα", "كاليسبـيرا", "مساء الخير"),
        VocabItem("v3", "greetings", "Καληνύχτα", "كالينيختا", "تصبح على خير"),
        VocabItem("v4", "greetings", "Γεια σου", "يا سو", "مرحباً / إلى اللقاء (ودّي)"),
        VocabItem("v5", "greetings", "Τι κάνεις;", "تي كانيس؟", "كيف حالك؟"),
        VocabItem("v6", "greetings", "Ευχαριστώ", "إفخاريستو", "شكراً"),
        VocabItem("v7", "greetings", "Παρακαλώ", "باراكالو", "من فضلك / عفواً"),
        // Numbers
        VocabItem("v8", "numbers", "Ένα", "إينا", "واحد (1)"),
        VocabItem("v9", "numbers", "Δύο", "ذيو", "اثنان (2)"),
        VocabItem("v10", "numbers", "Τρία", "تريا", "ثلاثة (3)"),
        VocabItem("v11", "numbers", "Τέσσερα", "تيسيرا", "أربعة (4)"),
        VocabItem("v12", "numbers", "Πέντε", "بيندي", "خمسة (5)"),
        VocabItem("v13", "numbers", "Δέκα", "ذيكا", "عشرة (10)"),
        // Food & Drink
        VocabItem("v14", "food", "Νερό", "نيرو", "ماء"),
        VocabItem("v15", "food", "Καφές", "كافيس", "قهوة"),
        VocabItem("v16", "food", "Ψωμί", "بسومي", "خبز"),
        VocabItem("v17", "food", "Τυρί", "تيري", "جبن"),
        VocabItem("v18", "food", "Σαλάτα", "سالاتا", "سلطة"),
        VocabItem("v19", "food", "Λογαριασμός", "لوغاريازموس", "الحساب / الفاتورة"),
        // Travel
        VocabItem("v20", "travel", "Αεροδρόμιο", "إيروذروميو", "مطار"),
        VocabItem("v21", "travel", "Ξενοδοχείο", "كسينوذوخيو", "فندق"),
        VocabItem("v22", "travel", "Παραλία", "باراليا", "شاطئ"),
        VocabItem("v23", "travel", "Θάλασσα", "ثالاسا", "بحر"),
        VocabItem("v24", "travel", "Πού είναι...;", "بو إيني...؟", "أين يقع...؟"),
        VocabItem("v25", "travel", "Ευθεία", "إفثيا", "للأمام مباشرة"),
        VocabItem("v26", "travel", "Δεξιά / Αριστερά", "ذيكسيا / أريستيرا", "يميناً / يساراً"),
        // Daily Life
        VocabItem("v27", "daily", "Ναι / Όχι", "ني / أوخي", "نعم / لا"),
        VocabItem("v28", "daily", "Συγγνώμη", "سيغنومي", "آسف / عذراً"),
        VocabItem("v29", "daily", "Πόσο κάνει;", "بوسو كاني؟", "كم السعر؟"),
        VocabItem("v30", "daily", "Σπίτι", "سبيتي", "منزل"),
        VocabItem("v31", "daily", "Φίλος", "فيلوس", "صديق"),
        VocabItem("v32", "daily", "Δεν καταλαβαίνω", "ذين كاتالافينو", "لا أفهم"),
    )
}
