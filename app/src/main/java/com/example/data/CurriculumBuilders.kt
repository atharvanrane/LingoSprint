package com.example.data

internal object CurriculumBuilders {

    /**
     * Generates the 5-step Teach -> Practice -> Certification Test progression for every CEFR unit.
     */
    fun buildTeachPracticeTestLessons(
        unitId: String,
        cefrLevel: String,
        examBadge: String,
        baseXp: Long,
        topicTag: String
    ): List<CourseLessonNode> = listOf(
        CourseLessonNode(
            lessonId = "${unitId}_teach",
            unitId = unitId,
            orderIndex = 1,
            title = "Teach: $topicTag",
            subtitle = "Interactive classroom — concepts, tables, native audio & checks",
            nodeType = LessonNodeType.TEACH_LESSON,
            mode = PracticeMode.TEACH_LESSON,
            xpReward = baseXp,
            estimatedMinutes = 5
        ),
        CourseLessonNode(
            lessonId = "${unitId}_l1",
            unitId = unitId,
            orderIndex = 2,
            title = "Practice: $topicTag Drills",
            subtitle = "Guided grammar drills, pair matching & sentence builder",
            nodeType = LessonNodeType.GUIDED_COURSE,
            mode = PracticeMode.COURSE_LESSON,
            xpReward = baseXp + 10L,
            estimatedMinutes = 4
        ),
        CourseLessonNode(
            lessonId = "${unitId}_l2",
            unitId = unitId,
            orderIndex = 3,
            title = "Practice: $cefrLevel Listening",
            subtitle = "Official-pattern audio clips (1.0x & 0.7x slow)",
            nodeType = LessonNodeType.LISTENING_LAB,
            mode = PracticeMode.LISTENING_LAB,
            xpReward = baseXp + 10L,
            estimatedMinutes = 4
        ),
        CourseLessonNode(
            lessonId = "${unitId}_l3",
            unitId = unitId,
            orderIndex = 4,
            title = "Practice: $cefrLevel Speaking",
            subtitle = "Model audio & live microphone pronunciation scoring",
            nodeType = LessonNodeType.SPEAKING_LAB,
            mode = PracticeMode.SPEAKING_DRILL,
            xpReward = baseXp + 15L,
            estimatedMinutes = 4
        ),
        CourseLessonNode(
            lessonId = "${unitId}_cert",
            unitId = unitId,
            orderIndex = 5,
            title = "Test: $examBadge Mock Exam",
            subtitle = "4-module certification simulation (Read • Listen • Write • Speak)",
            nodeType = LessonNodeType.CERT_CHECKPOINT,
            mode = PracticeMode.EXAM_QUIZ,
            xpReward = baseXp + 40L,
            estimatedMinutes = 7
        )
    )

    val goetheA1Blueprint = ExamBlueprint(
        officialExamName = "Goethe-Zertifikat A1: Start Deutsch 1",
        totalDurationMinutes = 80,
        passThresholdPercent = 60,
        examModules = listOf("Hören (20m)", "Lesen (25m)", "Schreiben (20m)", "Sprechen (15m)"),
        examStrategyTip = "In Start Deutsch 1, cover all bullet points simply and address examiners with formal 'Sie'. 60% overall passes."
    )

    val goetheA2Blueprint = ExamBlueprint(
        officialExamName = "Goethe-Zertifikat A2",
        totalDurationMinutes = 105,
        passThresholdPercent = 60,
        examModules = listOf("Lesen (30m)", "Hören (30m)", "Schreiben (30m)", "Sprechen (15m)"),
        examStrategyTip = "Show modal verb brackets (Satzklammer), Perfekt tense with haben/sein, and Dative prepositions across writing & speaking."
    )

    val goetheB1Blueprint = ExamBlueprint(
        officialExamName = "Goethe / telc Zertifikat B1",
        totalDurationMinutes = 180,
        passThresholdPercent = 60,
        examModules = listOf("Lesen (65m)", "Hören (40m)", "Schreiben (60m)", "Sprechen (15m)"),
        examStrategyTip = "Each B1 module is passed independently (60%). Use subordinate clauses (weil/obwohl/dass) and a 5-step presentation plan."
    )

    val goetheB2Blueprint = ExamBlueprint(
        officialExamName = "Goethe-Zertifikat B2",
        totalDurationMinutes = 195,
        passThresholdPercent = 60,
        examModules = listOf("Lesen (65m)", "Hören (40m)", "Schreiben (75m)", "Sprechen (15m)"),
        examStrategyTip = "Weigh pros and cons explicitly using two-part connectors (zwar...aber, einerseits...andererseits) and formal register."
    )

    val goetheC1Blueprint = ExamBlueprint(
        officialExamName = "Goethe-Zertifikat C1 / TestDaF",
        totalDurationMinutes = 205,
        passThresholdPercent = 60,
        examModules = listOf("Lesen (65m)", "Hören (40m)", "Schreiben (75m)", "Sprechen (25m)"),
        examStrategyTip = "Replace basic clauses with Nominalstil (Genitive noun phrases), Funktionsverbgefüge, and clear data/graph synthesis."
    )

    val goetheC2Blueprint = ExamBlueprint(
        officialExamName = "Goethe-Zertifikat C2: Großes Deutsches Sprachdiplom",
        totalDurationMinutes = 205,
        passThresholdPercent = 60,
        examModules = listOf("Lesen (80m)", "Hören (35m)", "Schreiben (80m)", "Sprechen (15m)"),
        examStrategyTip = "Maintain objective journalistic distance using Konjunktiv I, extended participial attributes, and razor-sharp register shifts."
    )

    val delfA1Blueprint = ExamBlueprint(
        officialExamName = "DELF A1 (France Éducation international)",
        totalDurationMinutes = 80,
        passThresholdPercent = 50,
        examModules = listOf("Compréhension orale (20m)", "Compréhension écrite (30m)", "Production écrite (30m)", "Production orale (7m)"),
        examStrategyTip = "Score 50/100 overall (minimum 5/25 per section). Always greet with 'Bonjour' and use 'Je voudrais' + 's'il vous plaît'."
    )

    val delfA2Blueprint = ExamBlueprint(
        officialExamName = "DELF A2",
        totalDurationMinutes = 100,
        passThresholdPercent = 50,
        examModules = listOf("Compréhension orale (25m)", "Compréhension écrite (30m)", "Production écrite (45m)", "Production orale (8m)"),
        examStrategyTip = "Contrast Passé Composé (completed events) with Imparfait (descriptions/habits) and use object pronouns to avoid repetition."
    )

    val delfB1Blueprint = ExamBlueprint(
        officialExamName = "DELF B1",
        totalDurationMinutes = 115,
        passThresholdPercent = 50,
        examModules = listOf("Compréhension orale (25m)", "Compréhension écrite (45m)", "Production écrite (45m)", "Production orale (15m)"),
        examStrategyTip = "In DELF B1 Point de Vue, state a clear thesis, link arguments with 'cependant' / 'en effet', and demonstrate Subjunctive & Conditional."
    )

    val delfB2Blueprint = ExamBlueprint(
        officialExamName = "DELF B2",
        totalDurationMinutes = 150,
        passThresholdPercent = 50,
        examModules = listOf("Compréhension orale (30m)", "Compréhension écrite (60m)", "Production écrite (60m)", "Production orale (20m)"),
        examStrategyTip = "Formal letters require exact salutations ('Madame, Monsieur' / 'Veuillez agréer...') plus concessions ('bien que + subjonctif')."
    )

    val dalfC1Blueprint = ExamBlueprint(
        officialExamName = "DALF C1 (Diplôme Approfondi de Langue Française)",
        totalDurationMinutes = 240,
        passThresholdPercent = 50,
        examModules = listOf("Compréhension orale (40m)", "Compréhension écrite (50m)", "Production écrite: Synthèse + Essai (150m)", "Production orale (30m)"),
        examStrategyTip = "Keep the Synthèse 100% objective (no personal opinion, no verbatim copying), then argue boldly with structured nuance in the Essai."
    )

    val dalfC2Blueprint = ExamBlueprint(
        officialExamName = "DALF C2 (Maîtrise / Mastery)",
        totalDurationMinutes = 240,
        passThresholdPercent = 50,
        examModules = listOf("Compréhension & Production écrites (210m)", "Compréhension & Production orales (30m + 60m prep)"),
        examStrategyTip = "DALF C2 merges comprehension and production into two integrated dossiers (700+ word formal piece & 15m monologue + jury debate)."
    )
}
