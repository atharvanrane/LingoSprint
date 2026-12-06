package com.example.data

object CurriculumCatalog {

    val allCefrLevels = listOf("A1", "A2", "B1", "B2", "C1", "C2")

    val starterGermanWords = listOf(
        "Hallo", "Guten Tag", "Danke", "Bitte", "Ja", "Nein", "Wasser", "Kaffee", "Ich heiße"
    )

    val starterFrenchWords = listOf(
        "Bonjour", "Merci", "S'il vous plaît", "Oui", "Non", "Eau", "Café", "Je m'appelle"
    )

    private fun buildUnitLessons(
        unitId: String,
        cefrLevel: String,
        examBadge: String,
        baseXp: Long,
        topicTag: String
    ): List<CourseLessonNode> = listOf(
        CourseLessonNode(
            lessonId = "${unitId}_l1",
            unitId = unitId,
            orderIndex = 1,
            title = "Core Lesson: $topicTag",
            subtitle = "Mixed grammar, audio, matching & sentence builder",
            nodeType = LessonNodeType.GUIDED_COURSE,
            mode = PracticeMode.COURSE_LESSON,
            xpReward = baseXp,
            estimatedMinutes = 4
        ),
        CourseLessonNode(
            lessonId = "${unitId}_l2",
            unitId = unitId,
            orderIndex = 2,
            title = "$cefrLevel Listening Exam",
            subtitle = "Official-style audio comprehension (1.0x & 0.7x)",
            nodeType = LessonNodeType.LISTENING_LAB,
            mode = PracticeMode.LISTENING_LAB,
            xpReward = baseXp + 10L,
            estimatedMinutes = 3
        ),
        CourseLessonNode(
            lessonId = "${unitId}_l3",
            unitId = unitId,
            orderIndex = 3,
            title = "$cefrLevel Oral Exam Speaking",
            subtitle = "Live mic pronunciation scoring for $examBadge",
            nodeType = LessonNodeType.SPEAKING_LAB,
            mode = PracticeMode.SPEAKING_DRILL,
            xpReward = baseXp + 15L,
            estimatedMinutes = 3
        ),
        CourseLessonNode(
            lessonId = "${unitId}_l4",
            unitId = unitId,
            orderIndex = 4,
            title = "Grammar & Syntax Sprint",
            subtitle = "Build exam-accurate $cefrLevel structures fast",
            nodeType = LessonNodeType.GRAMMAR_SPRINT,
            mode = PracticeMode.SENTENCE_SPRINT,
            xpReward = baseXp + 15L,
            estimatedMinutes = 4
        ),
        CourseLessonNode(
            lessonId = "${unitId}_cert",
            unitId = unitId,
            orderIndex = 5,
            title = "$examBadge Mock Exam",
            subtitle = "Certification checkpoint to unlock $cefrLevel mastery",
            nodeType = LessonNodeType.CERT_CHECKPOINT,
            mode = PracticeMode.EXAM_QUIZ,
            xpReward = baseXp + 35L,
            estimatedMinutes = 5
        )
    )

    val germanUnits: List<CefrUnit> = listOf(
        CefrUnit(
            id = "de_a1_core",
            unitNumber = 1,
            courseId = "german",
            cefrLevel = "A1",
            examBadge = "Goethe-Zertifikat A1",
            title = "Unit 1 • Survival Transit & Polite Introductions",
            subtitle = "Noun genders (der/die/das), formal Sie, ordering & buying tickets",
            certificationGoal = "Pass Goethe A1: Start Deutsch 1 (60% overall threshold)",
            xpReward = 60L,
            examBlueprint = ExamBlueprint(
                officialExamName = "Goethe-Zertifikat A1: Start Deutsch 1",
                totalDurationMinutes = 80,
                passThresholdPercent = 60,
                examModules = listOf("Hören (20m)", "Lesen (25m)", "Schreiben (20m)", "Sprechen (15m)"),
                examStrategyTip = "In Sprechen Teil 1, state your name, age, city, and languages clearly using formal 'Sie' with the examiner."
            ),
            grammarNotes = listOf(
                GrammarRuleNote(
                    title = "Always Pair Nouns With Gender",
                    ruleSummary = "Every German noun has a fixed gender: masculine (der), feminine (die), or neuter (das). Nouns ending in -ung (die Rechnung) are always feminine.",
                    exampleTarget = "Wo ist der Bahnhof? • Die Rechnung, bitte!",
                    exampleEnglish = "Where is the train station? • The bill, please!"
                ),
                GrammarRuleNote(
                    title = "Formal 'Sie' in Goethe A1 Exams",
                    ruleSummary = "Address examiners and strangers with 'Sie' (capitalized) and use the -en verb ending (wie geht es Ihnen / können Sie).",
                    exampleTarget = "Guten Morgen, wie geht es Ihnen?",
                    exampleEnglish = "Good morning, how are you? (formal)"
                )
            ),
            lessons = buildUnitLessons("de_a1_core", "A1", "Goethe A1", 50L, "Transit & Introductions"),
            flashcards = listOf(
                FlashcardItem("de1", "Guten Morgen", "Good morning", "GOO-ten MOR-gen", "A1", "Phrase", "Guten Morgen, wie geht es Ihnen?", "Good morning, how are you? (formal)", "Use formal 'Ihnen' in Goethe A1 speaking intros."),
                FlashcardItem("de2", "der Bahnhof", "the train station", "dehr BAHN-hohf", "A1", "Noun (m)", "Wo ist der Bahnhof, bitte?", "Where is the train station, please?", "Always memorize German nouns with der/die/das."),
                FlashcardItem("de3", "die Fahrkarte", "the ticket", "dee FAHR-kar-teh", "A1", "Noun (f)", "Ich brauche eine Fahrkarte nach Berlin.", "I need a ticket to Berlin.", "Core Goethe A1 travel & transit exam keyword."),
                FlashcardItem("de4", "verstehen", "to understand", "fer-SHTAY-en", "A1", "Verb", "Entschuldigung, ich verstehe nicht.", "Excuse me, I do not understand.", "Regular conjugation: ich verstehe, du verstehst."),
                FlashcardItem("de5", "die Rechnung", "the bill / check", "dee REKH-noong", "A1", "Noun (f)", "Die Rechnung, bitte!", "The bill, please!", "Words ending in -ung are always feminine (die).")
            ),
            quizQuestions = listOf(
                QuizQuestion("deq1", "Select the correct article & noun for 'the bill' (Goethe A1 rule):", "___ Rechnung", listOf("der Rechnung", "die Rechnung", "das Rechnung", "den Rechnung"), 1, "All German nouns ending in -ung take the feminine article 'die'.", "A1"),
                QuizQuestion("deq2", "How do you ask politely 'Where is the train station?'", "Travel Exam Prompt", listOf("Wer ist der Bahnhof?", "Wo ist der Bahnhof, bitte?", "Wann ist der Bahnhof?", "Was ist eine Fahrkarte?"), 1, "'Wo' means 'where', while 'wer' means 'who'.", "A1"),
                QuizQuestion("deq3", "Choose the formal Goethe A1 greeting:", "Speaking Part 1", listOf("Wie geht es Ihnen?", "Tschüss, Alter!", "Gib mir Wasser", "Keine Ahnung"), 0, "'Ihnen' is the formal dative form required in A1 exam dialogs.", "A1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("des1", "I need a ticket to Berlin.", listOf("Ich", "brauche", "eine", "Fahrkarte", "nach", "Berlin"), listOf("der", "trinke"), "A1"),
                SentenceChallenge("des2", "Where is the train station, please?", listOf("Wo", "ist", "der", "Bahnhof", "bitte"), listOf("die", "wann"), "A1")
            ),
            speakingPhrases = listOf(
                "Guten Morgen, ich brauche eine Fahrkarte nach Berlin" to "Good morning, I need a ticket to Berlin",
                "Wo ist der Bahnhof, bitte?" to "Where is the train station, please?",
                "Die Rechnung, bitte!" to "The bill, please!"
            ),
            listeningPrompts = listOf(
                ListeningItem("del1", "Entschuldigung, wo ist der Bahnhof? Ich brauche eine Fahrkarte nach Berlin.", "What is the speaker looking for?", listOf("A hotel room", "The train station & a ticket", "A restaurant bill", "A doctor"), 1, "Excuse me, where is the train station? I need a ticket to Berlin."),
                ListeningItem("del2", "Guten Morgen! Ich möchte einen Kaffee und ein Wasser, bitte.", "What did the speaker order?", listOf("Tea and bread", "Coffee and water", "Juice and cake", "Only water"), 1, "Good morning! I would like a coffee and a water, please.")
            )
        ),
        CefrUnit(
            id = "de_a2_daily",
            unitNumber = 2,
            courseId = "german",
            cefrLevel = "A2",
            examBadge = "Goethe-Zertifikat A2",
            title = "Unit 2 • Appointments, Delays & Modal Verbs",
            subtitle = "Satzklammer (verb bracket), Perfekt tense & clinic/travel logistics",
            certificationGoal = "Pass Goethe-Zertifikat A2 (60% written + oral)",
            xpReward = 80L,
            examBlueprint = ExamBlueprint(
                officialExamName = "Goethe-Zertifikat A2",
                totalDurationMinutes = 105,
                passThresholdPercent = 60,
                examModules = listOf("Lesen (30m)", "Hören (30m)", "Schreiben (30m)", "Sprechen (15m)"),
                examStrategyTip = "In Schreiben Teil 2, cover ALL three bullet points in your email (reason, reschedule time, polite closing)."
            ),
            grammarNotes = listOf(
                GrammarRuleNote(
                    title = "The Modal Verb Bracket (Satzklammer)",
                    ruleSummary = "With modal verbs (können, möchten, müssen), place the conjugated modal in Position 2 and push the main infinitive to the very end of the sentence.",
                    exampleTarget = "Wir können morgen einen Termin vereinbaren.",
                    exampleEnglish = "We can schedule an appointment tomorrow."
                ),
                GrammarRuleNote(
                    title = "Transit Announcements Vocabulary",
                    ruleSummary = "Goethe A2 listening tests frequently feature Gleis (platform), verspätet (delayed), and pünktlich (on time).",
                    exampleTarget = "Der Zug nach München ist zwanzig Minuten verspätet.",
                    exampleEnglish = "The train to Munich is twenty minutes delayed."
                )
            ),
            lessons = buildUnitLessons("de_a2_daily", "A2", "Goethe A2", 65L, "Appointments & Modals"),
            flashcards = listOf(
                FlashcardItem("de6", "der Termin", "the appointment", "dehr tehr-MEEN", "A2", "Noun (m)", "Ich möchte einen Termin vereinbaren.", "I would like to schedule an appointment.", "High-frequency Goethe A2 email & phone prompt."),
                FlashcardItem("de7", "vereinbaren", "to arrange / schedule", "fer-INE-bah-ren", "A2", "Verb", "Können wir morgen einen Termin vereinbaren?", "Can we arrange an appointment tomorrow?", "Modal verbs send the infinitive to the end of the clause."),
                FlashcardItem("de8", "pünktlich", "punctual / on time", "POONKT-likh", "A2", "Adjective", "Der Zug kommt leider nicht pünktlich.", "Unfortunately the train is not arriving on time.", "Common in A2 listening train announcements."),
                FlashcardItem("de9", "verspätet", "delayed", "fer-SHPAY-tet", "A2", "Adjective", "Mein Flug ist zwanzig Minuten verspätet.", "My flight is delayed twenty minutes.", "Listen for 'Verspätung' in exam audio clips."),
                FlashcardItem("de10", "empfehlen", "to recommend", "emp-FAY-len", "A2", "Verb", "Welches Buch können Sie empfehlen?", "Which book can you recommend?", "Stem-changing verb: du empfiehlst, er empfiehlt.")
            ),
            quizQuestions = listOf(
                QuizQuestion("deq4", "Where does the infinitive go with a modal verb ('können')?", "Wir ___ morgen einen Termin ___.", listOf("können ... vereinbaren", "vereinbaren ... können", "kann ... vereinbart", "können ... vereinbart"), 0, "Modal verb stays in Position 2; the infinitive goes to the very end.", "A2"),
                QuizQuestion("deq5", "What does 'Der Zug ist 15 Minuten verspätet' mean?", "A2 Listening Drill", listOf("The train left early", "The train is 15 minutes delayed", "The train costs 15 euros", "The train is cancelled"), 1, "'verspätet' means delayed.", "A2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("des3", "I would like to schedule an appointment.", listOf("Ich", "möchte", "einen", "Termin", "vereinbaren"), listOf("pünktlich", "bin"), "A2")
            ),
            speakingPhrases = listOf(
                "Ich möchte morgen einen Termin vereinbaren" to "I would like to schedule an appointment tomorrow",
                "Der Zug kommt leider nicht pünktlich" to "Unfortunately the train is not arriving on time"
            ),
            listeningPrompts = listOf(
                ListeningItem("del3", "Achtung am Gleis vier: Der Zug nach München ist zwanzig Minuten verspätet.", "What is the train announcement saying?", listOf("Platform 4 is closed", "The train to Munich is 20 minutes delayed", "The train arrived early", "Tickets are half price"), 1, "Attention at platform four: The train to Munich is twenty minutes delayed.")
            )
        ),
        CefrUnit(
            id = "de_b1_exam",
            unitNumber = 3,
            courseId = "german",
            cefrLevel = "B1",
            examBadge = "Goethe / telc B1",
            title = "Unit 3 • Subordinate Clauses & Career Debate",
            subtitle = "Conjunctions (weil, obwohl), verb-final order & structured opinion markers",
            certificationGoal = "Pass modular Goethe / telc Zertifikat B1 (60% per module)",
            xpReward = 110L,
            examBlueprint = ExamBlueprint(
                officialExamName = "Goethe / telc Zertifikat B1",
                totalDurationMinutes = 180,
                passThresholdPercent = 60,
                examModules = listOf("Lesen (65m)", "Hören (40m)", "Schreiben (60m)", "Sprechen (15m)"),
                examStrategyTip = "Structure your B1 Sprechen Teil 2 presentation: Intro -> Personal Experience -> Home Country -> Pros & Cons -> Conclusion."
            ),
            grammarNotes = listOf(
                GrammarRuleNote(
                    title = "Verb-Final Order With 'weil' & 'obwohl'",
                    ruleSummary = "Subordinating conjunctions (weil, obwohl, dass) kick the conjugated verb all the way to the end of the subordinate clause.",
                    exampleTarget = "Ich lerne jeden Tag, obwohl ich wenig Zeit habe.",
                    exampleEnglish = "I study every day, although I have little time."
                ),
                GrammarRuleNote(
                    title = "High-Scoring Opinion Framing",
                    ruleSummary = "Starting a sentence with 'Meiner Meinung nach' fills Position 1, so the conjugated verb MUST come immediately in Position 2.",
                    exampleTarget = "Meiner Meinung nach ist Remote-Arbeit sinnvoll.",
                    exampleEnglish = "In my opinion, remote work makes sense."
                )
            ),
            lessons = buildUnitLessons("de_b1_exam", "B1", "Goethe B1", 85L, "Opinions & Clauses"),
            flashcards = listOf(
                FlashcardItem("de11", "obwohl", "although", "op-VOHL", "B1", "Conjunction", "Ich lerne jeden Tag, obwohl ich wenig Zeit habe.", "I study every day although I have little time.", "'obwohl' kicks the conjugated verb to the end of the clause."),
                FlashcardItem("de12", "die Erfahrung", "the experience", "dee ehr-FAH-roong", "B1", "Noun (f)", "Ich habe viel Erfahrung im Projektmanagement.", "I have lots of experience in project management.", "Essential for telc B1 job & presentation tasks."),
                FlashcardItem("de13", "der Vorteil", "the advantage", "dehr FOR-tile", "B1", "Noun (m)", "Ein großer Vorteil ist die Flexibilität.", "A major advantage is flexibility.", "Pair with 'der Nachteil' (disadvantage) in B1 speaking."),
                FlashcardItem("de14", "meiner Meinung nach", "in my opinion", "MY-ner MY-noong nahkh", "B1", "Expression", "Meiner Meinung nach ist Remote-Arbeit sinnvoll.", "In my opinion, remote work makes sense.", "Triggers verb-second inversion right after 'nach'."),
                FlashcardItem("de15", "sich bewerben", "to apply (for a job)", "zikh beh-VEHR-ben", "B1", "Reflexive Verb", "Sie bewirbt sich um eine Stelle in Hamburg.", "She is applying for a position in Hamburg.", "Uses preposition 'um' + Accusative.")
            ),
            quizQuestions = listOf(
                QuizQuestion("deq6", "Complete the B1 subordinate clause correctly:", "Ich lerne Deutsch, obwohl es schwer ___.", listOf("ist", "bin", "sein", "warst"), 0, "Subordinating conjunction 'obwohl' sends the conjugated verb 'ist' to the final position.", "B1"),
                QuizQuestion("deq7", "Which expression introduces your viewpoint in Goethe B1 Speaking?", "Exam Discourse Marker", listOf("Meiner Meinung nach", "Guten Appetit", "Alles Gute", "Bis bald"), 0, "'Meiner Meinung nach' scores high marks for structured B1 argumentation.", "B1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("des4", "In my opinion, a big advantage is flexibility.", listOf("Meiner", "Meinung", "nach", "ist", "Flexibilität", "ein", "Vorteil"), listOf("obwohl", "Nachteil"), "B1")
            ),
            speakingPhrases = listOf(
                "Meiner Meinung nach ist ein großer Vorteil die Flexibilität" to "In my opinion a major advantage is flexibility",
                "Ich lerne jeden Tag obwohl ich wenig Zeit habe" to "I study every day although I have little time"
            ),
            listeningPrompts = listOf(
                ListeningItem("del4", "Meiner Meinung nach hat das Arbeiten im Homeoffice viele Vorteile, obwohl man seine Kollegen seltener sieht.", "What is the speaker's stance?", listOf("Remote work has no benefits", "Remote work has many advantages despite seeing colleagues less", "They dislike their colleagues", "They want to move cities"), 1, "In my opinion working from home has many advantages, although you see your colleagues less often.")
            )
        ),
        CefrUnit(
            id = "de_b2_cert",
            unitNumber = 4,
            courseId = "german",
            cefrLevel = "B2",
            examBadge = "Goethe-Zertifikat B2",
            title = "Unit 4 • Policy Debate & Formal Writing",
            subtitle = "Konjunktiv II recommendations, contrast markers & structured essays",
            certificationGoal = "Pass modular Goethe-Zertifikat B2 (Work & University)",
            xpReward = 140L,
            examBlueprint = ExamBlueprint(
                officialExamName = "Goethe-Zertifikat B2",
                totalDurationMinutes = 195,
                passThresholdPercent = 60,
                examModules = listOf("Lesen (65m)", "Hören (40m)", "Schreiben (75m)", "Sprechen (15m)"),
                examStrategyTip = "In Schreiben Teil 1 (Forum Post), explicitly weigh two alternatives and link paragraphs with 'Im Gegensatz zu' or 'Darüber hinaus'."
            ),
            grammarNotes = listOf(
                GrammarRuleNote(
                    title = "Formal Recommendations With 'Man sollte'",
                    ruleSummary = "Use impersonal 'man sollte + infinitive' to present objective, B2/C1-ready recommendations in Goethe B2 essays.",
                    exampleTarget = "Man sollte alle Faktoren berücksichtigen.",
                    exampleEnglish = "One should take all factors into account."
                ),
                GrammarRuleNote(
                    title = "Contrasting Arguments ('Im Gegensatz zu')",
                    ruleSummary = "'Im Gegensatz zu' (+ Dative) cleanly contrasts past vs present or competing viewpoints.",
                    exampleTarget = "Im Gegensatz zu früher reisen wir öfter.",
                    exampleEnglish = "In contrast to earlier times, we travel more often."
                )
            ),
            lessons = buildUnitLessons("de_b2_cert", "B2", "Goethe B2", 110L, "Debate & Formal Writing"),
            flashcards = listOf(
                FlashcardItem("de16", "nachhaltig", "sustainable", "NAHKH-hal-tikh", "B2", "Adjective", "Wir müssen nachhaltige Lösungen entwickeln.", "We must develop sustainable solutions.", "Top Goethe B2 reading & essay theme."),
                FlashcardItem("de17", "berücksichtigen", "to take into account", "beh-ROOK-zikh-ti-gen", "B2", "Verb", "Man sollte alle Faktoren berücksichtigen.", "One should take all factors into account.", "Elevates B2 formal writing scores immediately."),
                FlashcardItem("de18", "im Gegensatz zu", "in contrast to", "im GAY-gen-zahts tsoo", "B2", "Prepositional", "Im Gegensatz zu früher reisen wir öfter.", "In contrast to before, we travel more often.", "Takes Dative case.")
            ),
            quizQuestions = listOf(
                QuizQuestion("deq8", "Choose the strongest B2 academic verb for 'consider / take into account':", "Man sollte alle Risiken ___.", listOf("berücksichtigen", "essen", "schlafen", "laufen"), 0, "'berücksichtigen' is a B2/C1 academic staple.", "B2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("des5", "We must develop sustainable solutions.", listOf("Wir", "müssen", "nachhaltige", "Lösungen", "entwickeln"), listOf("gestern", "warum"), "B2")
            ),
            speakingPhrases = listOf(
                "Man sollte alle Faktoren berücksichtigen" to "One should take all factors into account"
            ),
            listeningPrompts = listOf(
                ListeningItem("del5", "Im Gegensatz zu früher müssen Unternehmen heute nachhaltige Lösungen berücksichtigen.", "What must companies do today?", listOf("Ignore modern trends", "Take sustainable solutions into account", "Stop hiring", "Close offices"), 1, "In contrast to earlier times, companies today must take sustainable solutions into account.")
            )
        ),
        CefrUnit(
            id = "de_c1_cert",
            unitNumber = 5,
            courseId = "german",
            cefrLevel = "C1",
            examBadge = "Goethe C1 / TestDaF",
            title = "Unit 5 • University Rhetoric & Nominalization",
            subtitle = "Nominalstil, Funktionsverbgefüge, passive voice & TestDaF data analysis",
            certificationGoal = "Pass Goethe-Zertifikat C1 & TestDaF (TDN 4/5 University Entry)",
            xpReward = 175L,
            examBlueprint = ExamBlueprint(
                officialExamName = "Goethe-Zertifikat C1 / TestDaF",
                totalDurationMinutes = 205,
                passThresholdPercent = 60,
                examModules = listOf("Lesen (65m)", "Hören (40m)", "Schreiben (75m)", "Sprechen (25m)"),
                examStrategyTip = "Use Nominalstil (noun phrases + Genitive) and Funktionsverbgefüge ('in Betracht ziehen', 'zur Verfügung stellen') to hit C1 lexical criteria."
            ),
            grammarNotes = listOf(
                GrammarRuleNote(
                    title = "Funktionsverbgefüge (Academic Verb-Noun Pairs)",
                    ruleSummary = "C1/TestDaF examiners reward fixed formal expressions such as 'in Betracht ziehen' (to consider) and 'einen Beitrag leisten' (to make a contribution).",
                    exampleTarget = "Wir müssen alternative Ansätze in Betracht ziehen.",
                    exampleEnglish = "We must take alternative approaches into consideration."
                ),
                GrammarRuleNote(
                    title = "Nominalization & Genitive Prepositions",
                    ruleSummary = "Convert subordinate clauses into concise academic noun phrases using 'infolge' (as a result of), 'aufgrund' (due to), and 'trotz' (despite) + Genitive.",
                    exampleTarget = "Aufgrund des demografischen Wandels steigt der Fachkräftebedarf.",
                    exampleEnglish = "Due to demographic change, demand for skilled workers is rising."
                )
            ),
            lessons = buildUnitLessons("de_c1_cert", "C1", "Goethe C1", 140L, "Academic Nominalstil"),
            flashcards = listOf(
                FlashcardItem("de19", "in Betracht ziehen", "to take into consideration", "in beh-TRAHKHT TSEE-en", "C1", "Funktionsverb", "Man sollte sämtliche Nebenwirkungen in Betracht ziehen.", "One should take all side effects into consideration.", "Signature Goethe C1 & TestDaF formal collocation."),
                FlashcardItem("de20", "aufgrund (+ Genitiv)", "due to / on account of", "OWF-groont", "C1", "Preposition", "Aufgrund der steigenden Kosten wird das Projekt angepasst.", "Due to rising costs, the project is being adjusted.", "Replaces verbose 'weil'-clauses with concise C1 Nominalstil."),
                FlashcardItem("de21", "die Rahmenbedingungen", "framework conditions", "dee RAH-men-beh-ding-oong-en", "C1", "Noun (pl)", "Die wirtschaftlichen Rahmenbedingungen haben sich verändert.", "The economic framework conditions have changed.", "High-frequency C1 business & policy vocabulary."),
                FlashcardItem("de22", "differenziert", "nuanced / differentiated", "dif-feh-ren-TSEERT", "C1", "Adjective", "Das Thema muss differenziert betrachtet werden.", "The topic must be viewed in a nuanced way.", "Essential for C1 Speaking & Writing balanced synthesis.")
            ),
            quizQuestions = listOf(
                QuizQuestion("deq9", "Which preposition governs the Genitive case in academic C1 German?", "___ des Klimawandels steigen die Temperaturen.", listOf("Aufgrund", "Mit", "Nach", "Für"), 0, "'Aufgrund' governs the Genitive ('des Klimawandels') and elevates academic tone.", "C1"),
                QuizQuestion("deq10", "Complete the C1 Funktionsverbgefüge meaning 'to consider':", "Wir ziehen diese Lösung in ___.", listOf("Betracht", "Antwort", "Fragezeichen", "Pause"), 0, "'in Betracht ziehen' is a canonical C1/TestDaF formal expression.", "C1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("des6", "One should consider this solution.", listOf("Man", "sollte", "diese", "Lösung", "in", "Betracht", "ziehen"), listOf("aufgrund", "gestern"), "C1")
            ),
            speakingPhrases = listOf(
                "Das Thema muss differenziert betrachtet werden" to "The topic must be examined in a nuanced way",
                "Wir sollten alternative Ansätze in Betracht ziehen" to "We should take alternative approaches into consideration"
            ),
            listeningPrompts = listOf(
                ListeningItem("del6", "Aufgrund der veränderten wirtschaftlichen Rahmenbedingungen müssen Hochschulen neue digitale Konzepte in Betracht ziehen.", "What are universities urged to do?", listOf("Close campuses permanently", "Consider new digital concepts due to changing economic conditions", "Lower admission standards", "Cancel lectures"), 1, "Due to changed economic framework conditions, universities must consider new digital concepts.")
            )
        ),
        CefrUnit(
            id = "de_c2_gds",
            unitNumber = 6,
            courseId = "german",
            cefrLevel = "C2",
            examBadge = "Goethe C2 (GDS)",
            title = "Unit 6 • C2 Mastery, Subjunctive I & Rhetoric",
            subtitle = "Indirect speech (Konjunktiv I), idioms, literary precision & executive debate",
            certificationGoal = "Pass Goethe-Zertifikat C2: Großes Deutsches Sprachdiplom",
            xpReward = 220L,
            examBlueprint = ExamBlueprint(
                officialExamName = "Goethe-Zertifikat C2: Großes Deutsches Sprachdiplom",
                totalDurationMinutes = 205,
                passThresholdPercent = 60,
                examModules = listOf("Lesen (80m)", "Hören (35m)", "Schreiben (80m)", "Sprechen (15m)"),
                examStrategyTip = "In C2 Schreiben & Sprechen, maintain objective journalistic distance with Konjunktiv I ('er behauptet, es sei...') and extended participial attributes."
            ),
            grammarNotes = listOf(
                GrammarRuleNote(
                    title = "Konjunktiv I for Objective Indirect Speech",
                    ruleSummary = "Use Konjunktiv I (sei, habe, werde, komme) to report claims neutrally without endorsing them — mandatory for C2 journalism & academia.",
                    exampleTarget = "Die Studie legt nahe, dass die Reform unausweichlich sei.",
                    exampleEnglish = "The study suggests that the reform is inevitable (reported)."
                ),
                GrammarRuleNote(
                    title = "Extended Participial Attributes",
                    ruleSummary = "Pack entire relative clauses cleanly before a noun for razor-sharp C2 elegance.",
                    exampleTarget = "Die seit Jahren kontrovers diskutierte Maßnahme tritt in Kraft.",
                    exampleEnglish = "The measure that has been controversially debated for years takes effect."
                )
            ),
            lessons = buildUnitLessons("de_c2_gds", "C2", "Goethe C2 GDS", 170L, "Konjunktiv I & Rhetoric"),
            flashcards = listOf(
                FlashcardItem("de23", "unausweichlich", "inevitable / inescapable", "oon-ows-VYKH-likh", "C2", "Adjective", "Ein tiefgreifender Strukturwandel gilt als unausweichlich.", "A profound structural transformation is considered inevitable.", "High-register C2 editorial adjective."),
                FlashcardItem("de24", "nahelegen", "to suggest / imply strongly", "NAH-eh-lay-gen", "C2", "Verb", "Die Befunde legen nahe, dass rasches Handeln geboten sei.", "The findings suggest that swift action is called for.", "Pairs naturally with Konjunktiv I indirect speech."),
                FlashcardItem("de25", "in Kauf nehmen", "to accept a downside willingly", "in KOWF NAY-men", "C2", "Idiom", "Für langfristige Stabilität muss man Übergangsphasen in Kauf nehmen.", "For long-term stability one must accept transition phases.", "Native-level idiomatic command rewarded in C2 GDS."),
                FlashcardItem("de26", "vielschichtig", "multifaceted / complex", "FEEL-shikh-tikh", "C2", "Adjective", "Es handelt sich um ein äußerst vielschichtiges Phänomen.", "It is an extraordinarily multifaceted phenomenon.", "Precision descriptor for C2 oral defense.")
            ),
            quizQuestions = listOf(
                QuizQuestion("deq11", "Select the accurate Konjunktiv I indirect-speech form (Goethe C2):", "Der Experte betont, die Lage ___ äußerst vielschichtig.", listOf("sei", "bist", "wäre gewesen", "bin"), 0, "Konjunktiv I of 'sein' (3rd person singular) is 'sei', marking objective reported speech.", "C2"),
                QuizQuestion("deq12", "What does the C2 idiom 'etwas in Kauf nehmen' express?", "Lexical Precision", listOf("To buy something on sale", "To accept an inevitable drawback for a larger goal", "To refuse an offer", "To cancel a contract"), 1, "'in Kauf nehmen' means accepting an unavoidable downside as part of a trade-off.", "C2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("des7", "The findings suggest that action is necessary.", listOf("Die", "Befunde", "legen", "nahe", "dass", "Handeln", "geboten", "sei"), listOf("bin", "warum"), "C2")
            ),
            speakingPhrases = listOf(
                "Es handelt sich um ein äußerst vielschichtiges Phänomen" to "It is an extraordinarily multifaceted phenomenon",
                "Die Befunde legen nahe dass rasches Handeln geboten sei" to "The findings suggest that swift action is required"
            ),
            listeningPrompts = listOf(
                ListeningItem("del7", "Wenngleich die Reform kurzfristig Hürden mit sich bringe, legen aktuelle Studien nahe, dass dieser Wandel langfristig unausweichlich sei.", "How does the commentator frame the reform?", listOf("As completely unnecessary", "As having short-term hurdles yet being inevitable long term", "As already repealed", "As purely local"), 1, "Although the reform brings short-term hurdles, recent studies suggest this shift is inevitable in the long run.")
            )
        )
    )

    val frenchUnits: List<CefrUnit> = listOf(
        CefrUnit(
            id = "fr_a1_core",
            unitNumber = 1,
            courseId = "french",
            cefrLevel = "A1",
            examBadge = "DELF A1",
            title = "Unit 1 • Parisian Café, Transit & Politeness",
            subtitle = "Conditional 'Je voudrais', negation (ne...pas) & gender essentials",
            certificationGoal = "Pass DELF A1 (50/100 overall, min 5/25 per section)",
            xpReward = 60L,
            examBlueprint = ExamBlueprint(
                officialExamName = "DELF A1 (France Éducation international)",
                totalDurationMinutes = 80,
                passThresholdPercent = 50,
                examModules = listOf("Compréhension orale (20m)", "Compréhension écrite (30m)", "Production écrite (30m)", "Production orale (7m)"),
                examStrategyTip = "In DELF A1 Production Orale role-play, always open with 'Bonjour' and use 'Je voudrais' + 's'il vous plaît' for full sociolinguistic points."
            ),
            grammarNotes = listOf(
                GrammarRuleNote(
                    title = "Polite Conditional 'Je voudrais'",
                    ruleSummary = "Never order with 'Je veux' (too blunt). DELF A1 examiners look for 'Je voudrais' + 's'il vous plaît'.",
                    exampleTarget = "Je voudrais un café et un croissant, s'il vous plaît.",
                    exampleEnglish = "I would like a coffee and a croissant, please."
                ),
                GrammarRuleNote(
                    title = "Wrapping Verbs in Negation (ne ... pas)",
                    ruleSummary = "Place 'ne' directly before the conjugated verb and 'pas' right after it.",
                    exampleTarget = "Excusez-moi, je ne comprends pas.",
                    exampleEnglish = "Excuse me, I do not understand."
                )
            ),
            lessons = buildUnitLessons("fr_a1_core", "A1", "DELF A1", 50L, "Café & Transit"),
            flashcards = listOf(
                FlashcardItem("fr1", "Je voudrais", "I would like", "zhuh voo-DREH", "A1", "Polite Verb", "Je voudrais un café et un croissant, s'il vous plaît.", "I would like a coffee and a croissant, please.", "Always prefer 'Je voudrais' over 'Je veux' in DELF A1."),
                FlashcardItem("fr2", "la gare", "the train station", "lah GAHR", "A1", "Noun (f)", "Où est la gare, s'il vous plaît ?", "Where is the train station, please?", "Feminine noun: la gare / une gare."),
                FlashcardItem("fr3", "le billet", "the ticket", "luh bee-YEH", "A1", "Noun (m)", "J'achète un billet pour Lyon.", "I am buying a ticket for Lyon.", "Final 't' is silent in 'billet'."),
                FlashcardItem("fr4", "comprendre", "to understand", "kohm-PRAHN-druh", "A1", "Verb", "Excusez-moi, je ne comprends pas.", "Excuse me, I don't understand.", "Negation wraps the verb: ne ... pas."),
                FlashcardItem("fr5", "l'addition", "the bill / check", "lah-dee-SYOHN", "A1", "Noun (f)", "L'addition, s'il vous plaît !", "The check, please!", "Essential DELF A1 role-play expression.")
            ),
            quizQuestions = listOf(
                QuizQuestion("frq1", "Which is the polite DELF A1 way to order at a café?", "Role-Play Prompt", listOf("Je voudrais un café", "Donne-moi un café", "Tu veux café", "Café maintenant"), 0, "'Je voudrais' (conditional of vouloir) is the polite gold standard.", "A1"),
                QuizQuestion("frq2", "How do you say 'I do not understand' in French?", "Negation Rule", listOf("Je comprends ne pas", "Je ne comprends pas", "Ne je comprends pas", "Je pas comprends"), 1, "Place 'ne' before the conjugated verb and 'pas' right after it.", "A1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frs1", "I would like a ticket for Lyon.", listOf("Je", "voudrais", "un", "billet", "pour", "Lyon"), listOf("la", "mange"), "A1"),
                SentenceChallenge("frs2", "Excuse me, where is the train station?", listOf("Excusez-moi", "où", "est", "la", "gare"), listOf("le", "qui"), "A1")
            ),
            speakingPhrases = listOf(
                "Je voudrais un café et un croissant s'il vous plaît" to "I would like a coffee and a croissant please",
                "Excusez-moi où est la gare" to "Excuse me where is the train station"
            ),
            listeningPrompts = listOf(
                ListeningItem("frl1", "Bonjour ! Je voudrais un billet pour Lyon et un café, s'il vous plaît.", "What does the speaker want?", listOf("A ticket to Lyon and a coffee", "A hotel in Paris", "The restaurant bill", "Directions to a museum"), 0, "Hello! I would like a ticket for Lyon and a coffee, please.")
            )
        ),
        CefrUnit(
            id = "fr_a2_daily",
            unitNumber = 2,
            courseId = "french",
            cefrLevel = "A2",
            examBadge = "DELF A2",
            title = "Unit 2 • Passé Composé & Scheduling Plans",
            subtitle = "Narrating past events, appointments & handling travel delays",
            certificationGoal = "Pass DELF A2 (50/100 overall, min 5/25 per section)",
            xpReward = 80L,
            examBlueprint = ExamBlueprint(
                officialExamName = "DELF A2",
                totalDurationMinutes = 100,
                passThresholdPercent = 50,
                examModules = listOf("Compréhension orale (25m)", "Compréhension écrite (30m)", "Production écrite (45m)", "Production orale (8m)"),
                examStrategyTip = "In DELF A2 Production Écrite, combine at least 3 Passé Composé verbs with 1 Futur Proche ('je vais...') to show tense control."
            ),
            grammarNotes = listOf(
                GrammarRuleNote(
                    title = "Building the Passé Composé",
                    ruleSummary = "Combine conjugated 'avoir' (j'ai, nous avons) + the past participle (-er -> -é, -ir -> -i) to describe completed actions.",
                    exampleTarget = "Hier, j'ai visité le musée du Louvre.",
                    exampleEnglish = "Yesterday, I visited the Louvre museum."
                ),
                GrammarRuleNote(
                    title = "Time & Delay Expressions",
                    ruleSummary = "Use 'en retard' (late), 'à l'heure' (on time), and 'déplacer un rendez-vous' (reschedule an appointment).",
                    exampleTarget = "Désolé, le train est en retard.",
                    exampleEnglish = "Sorry, the train is late."
                )
            ),
            lessons = buildUnitLessons("fr_a2_daily", "A2", "DELF A2", 65L, "Past Tense & Plans"),
            flashcards = listOf(
                FlashcardItem("fr6", "le rendez-vous", "the appointment / meeting", "luh rahn-day-VOO", "A2", "Noun (m)", "J'ai un rendez-vous chez le médecin demain.", "I have a doctor's appointment tomorrow.", "Key DELF A2 scheduling vocabulary."),
                FlashcardItem("fr7", "hier", "yesterday", "YAIR", "A2", "Adverb", "Hier, j'ai visité le musée du Louvre.", "Yesterday, I visited the Louvre museum.", "Signals passé composé in DELF A2 writing."),
                FlashcardItem("fr8", "en retard", "late", "ahn ruh-TAHR", "A2", "Expression", "Désolé, le train est en retard.", "Sorry, the train is late.", "Opposite: 'à l'heure' (on time)."),
                FlashcardItem("fr9", "choisir", "to choose", "shwah-ZEER", "A2", "Verb", "Nous avons choisi un appartement lumineux.", "We chose a bright apartment.", "Regular -ir verb; past participle: choisi.")
            ),
            quizQuestions = listOf(
                QuizQuestion("frq3", "Select the correct Passé Composé sentence for 'Yesterday I visited Paris':", "DELF A2 Grammar", listOf("Hier, j'ai visité Paris", "Hier, je visite Paris", "Hier, je visiterai Paris", "Hier, j'ai visiter Paris"), 0, "Passé composé uses avoir + past participle ('visité').", "A2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frs3", "Sorry, the train is late.", listOf("Désolé", "le", "train", "est", "en", "retard"), listOf("hier", "billet"), "A2")
            ),
            speakingPhrases = listOf(
                "Hier j'ai visité le musée du Louvre" to "Yesterday I visited the Louvre museum",
                "Désolé le train est en retard" to "Sorry the train is late"
            ),
            listeningPrompts = listOf(
                ListeningItem("frl2", "Bonjour, je suis désolé, mon train est en retard. Pouvons-nous déplacer notre rendez-vous ?", "Why is the speaker calling?", listOf("To cancel a vacation", "Their train is late and they want to move the appointment", "To order dinner", "To book a flight"), 1, "Hello, I'm sorry, my train is late. Can we move our appointment?")
            )
        ),
        CefrUnit(
            id = "fr_b1_exam",
            unitNumber = 3,
            courseId = "french",
            cefrLevel = "B1",
            examBadge = "DELF B1",
            title = "Unit 3 • Connectors, Opinions & Subjunctive",
            subtitle = "Expressing necessity (il faut que) & balanced DELF B1 arguments",
            certificationGoal = "Pass DELF B1 (Citizenship & Independent Fluency)",
            xpReward = 110L,
            examBlueprint = ExamBlueprint(
                officialExamName = "DELF B1",
                totalDurationMinutes = 115,
                passThresholdPercent = 50,
                examModules = listOf("Compréhension orale (25m)", "Compréhension écrite (45m)", "Production écrite (45m)", "Production orale (15m)"),
                examStrategyTip = "In DELF B1 Production Orale Part 3 (Point de Vue), open with a thesis, give 2 structured arguments with 'cependant', and conclude clearly."
            ),
            grammarNotes = listOf(
                GrammarRuleNote(
                    title = "Necessity Triggers the Subjunctive",
                    ruleSummary = "'Il faut que' always introduces the subjunctive mood (que nous protégions, qu'il soit) — a major B1 scoring criterion.",
                    exampleTarget = "Il faut que nous protégions l'environnement.",
                    exampleEnglish = "It is necessary that we protect the environment."
                ),
                GrammarRuleNote(
                    title = "Logical Connectors ('cependant')",
                    ruleSummary = "Replace basic 'mais' with 'cependant' (however) to boost cohesion points in DELF B1 writing.",
                    exampleTarget = "Le projet est ambitieux ; cependant, il est réalisable.",
                    exampleEnglish = "The project is ambitious; however, it is feasible."
                )
            ),
            lessons = buildUnitLessons("fr_b1_exam", "B1", "DELF B1", 85L, "Opinions & Subjunctive"),
            flashcards = listOf(
                FlashcardItem("fr10", "cependant", "however", "suh-pahn-DAHN", "B1", "Connector", "Le projet est ambitieux ; cependant, il est réalisable.", "The project is ambitious; however, it is feasible.", "High-value DELF B1 essay transition."),
                FlashcardItem("fr11", "il faut que", "it is necessary that", "eel foh kuh", "B1", "Expression", "Il faut que nous protégions l'environnement.", "We must protect the environment.", "Always triggers the French subjunctive mood!"),
                FlashcardItem("fr12", "à mon avis", "in my opinion", "ah mohn ah-VEE", "B1", "Discourse", "À mon avis, apprendre deux langues est un atout.", "In my opinion, learning two languages is an asset.", "Essential for DELF B1 oral defense."),
                FlashcardItem("fr13", "un avantage", "an advantage", "uhn ah-vahn-TAHZH", "B1", "Noun (m)", "Le télétravail présente un grand avantage.", "Remote work presents a big advantage.", "Pair with 'un inconvénient' (drawback).")
            ),
            quizQuestions = listOf(
                QuizQuestion("frq4", "Which connector cleanly contrasts two arguments in DELF B1 writing?", "Essay Cohesion", listOf("cependant", "bonjour", "hier", "beaucoup"), 0, "'cependant' (however) raises coherence scores in DELF B1.", "B1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frs4", "In my opinion, remote work has a big advantage.", listOf("À", "mon", "avis", "le", "télétravail", "a", "un", "avantage"), listOf("retard", "gare"), "B1")
            ),
            speakingPhrases = listOf(
                "À mon avis le télétravail présente un grand avantage" to "In my opinion remote work presents a big advantage"
            ),
            listeningPrompts = listOf(
                ListeningItem("frl3", "À mon avis, le télétravail est très pratique ; cependant, il faut garder le contact avec son équipe.", "What nuance does the speaker make?", listOf("Remote work is practical, however staying in touch with the team matters", "Remote work should be banned", "They only work weekends", "Teams never meet"), 0, "In my opinion, remote work is very practical; however, you must keep in touch with your team.")
            )
        ),
        CefrUnit(
            id = "fr_b2_cert",
            unitNumber = 4,
            courseId = "french",
            cefrLevel = "B2",
            examBadge = "DELF B2",
            title = "Unit 4 • Concession & Formal Persuasion",
            subtitle = "Mastering 'bien que' + subjunctive, nuance & civic argumentation",
            certificationGoal = "Pass DELF B2 (French University Undergraduate Entry)",
            xpReward = 140L,
            examBlueprint = ExamBlueprint(
                officialExamName = "DELF B2",
                totalDurationMinutes = 150,
                passThresholdPercent = 50,
                examModules = listOf("Compréhension orale (30m)", "Compréhension écrite (60m)", "Production écrite (60m)", "Production orale (20m)"),
                examStrategyTip = "In DELF B2 Lettre Formelle, include formal salutations ('Madame, Monsieur' / 'Veuillez agréer...') and at least one concession with 'bien que'."
            ),
            grammarNotes = listOf(
                GrammarRuleNote(
                    title = "Concession With 'Bien que + Subjunctive'",
                    ruleSummary = "Use 'bien que' followed by the subjunctive (soit, fasse, puisse) to acknowledge a counter-argument gracefully.",
                    exampleTarget = "Bien que cette mesure soit coûteuse, elle reste utile.",
                    exampleEnglish = "Although this measure is costly, it remains useful."
                ),
                GrammarRuleNote(
                    title = "Contrast With 'En revanche'",
                    ruleSummary = "Use 'en revanche' (on the other hand) for crisp, polished B2 transitions.",
                    exampleTarget = "Les transports sont rapides ; en revanche, ils coûtent cher.",
                    exampleEnglish = "Transit is fast; on the other hand, it is expensive."
                )
            ),
            lessons = buildUnitLessons("fr_b2_cert", "B2", "DELF B2", 110L, "Persuasion & Nuance"),
            flashcards = listOf(
                FlashcardItem("fr14", "bien que", "although (+ subjunctive)", "byahn kuh", "B2", "Conjunction", "Bien que cette mesure soit coûteuse, elle reste utile.", "Although this measure is costly, it remains useful.", "Signature DELF B2 grammatical structure."),
                FlashcardItem("fr15", "durable", "sustainable / lasting", "dyoo-RAH-bluh", "B2", "Adjective", "Nous visons une croissance durable.", "We aim for sustainable growth.", "Frequent DELF B2 ecology & economy topic."),
                FlashcardItem("fr16", "en revanche", "on the other hand", "ahn ruh-VAHNSH", "B2", "Connector", "Les transports sont rapides ; en revanche, ils coûtent cher.", "Transit is fast; on the other hand, it is expensive.", "More idiomatic than 'd'un autre côté'.")
            ),
            quizQuestions = listOf(
                QuizQuestion("frq5", "Which mood follows 'bien que' in DELF B2?", "Grammar Mastery", listOf("Subjunctive (soit)", "Future (sera)", "Infinitive (être)", "Imperative"), 0, "'bien que' always governs the subjunctive.", "B2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frs5", "We aim for sustainable growth.", listOf("Nous", "visons", "une", "croissance", "durable"), listOf("billet", "hier"), "B2")
            ),
            speakingPhrases = listOf(
                "Nous visons une croissance durable" to "We aim for sustainable growth"
            ),
            listeningPrompts = listOf(
                ListeningItem("frl4", "Bien que cette transition soit exigeante, nous visons un avenir durable.", "What is the speaker's main goal?", listOf("A sustainable future despite a demanding transition", "Avoiding all change", "Buying a train ticket", "Taking a vacation"), 0, "Although this transition is demanding, we aim for a sustainable future.")
            )
        ),
        CefrUnit(
            id = "fr_c1_dalf",
            unitNumber = 5,
            courseId = "french",
            cefrLevel = "C1",
            examBadge = "DALF C1",
            title = "Unit 5 • DALF C1 Synthèse & Academic Debate",
            subtitle = "Document synthesis, neutral paraphrasing & advanced connectors",
            certificationGoal = "Pass DALF C1 (Graduate Studies & Executive Fluency)",
            xpReward = 175L,
            examBlueprint = ExamBlueprint(
                officialExamName = "DALF C1 (Diplôme Approfondi de Langue Française)",
                totalDurationMinutes = 240,
                passThresholdPercent = 50,
                examModules = listOf("Compréhension orale (40m)", "Compréhension écrite (50m)", "Production écrite: Synthèse + Essai (150m)", "Production orale (30m)"),
                examStrategyTip = "In the DALF C1 Synthèse de documents, NEVER insert personal opinions or copy source sentences verbatim — synthesize objectively in 220 words."
            ),
            grammarNotes = listOf(
                GrammarRuleNote(
                    title = "Objective Synthesis Connectors",
                    ruleSummary = "Link multi-document viewpoints cleanly using 'néanmoins' (nevertheless), 'dès lors' (consequently), and 'force est de constater' (it must be noted).",
                    exampleTarget = "Force est de constater que cette évolution suscite un débat.",
                    exampleEnglish = "It must be noted that this evolution sparks debate."
                ),
                GrammarRuleNote(
                    title = "Cause & Consequence Without Repetition",
                    ruleSummary = "Use 'faute de' (for lack of) and 'au détriment de' (at the expense of) to keep synthesis essays crisp and idiomatic.",
                    exampleTarget = "Faute de moyens, la réforme progresse lentement.",
                    exampleEnglish = "For lack of resources, the reform progresses slowly."
                )
            ),
            lessons = buildUnitLessons("fr_c1_dalf", "C1", "DALF C1", 140L, "Synthèse & Connectors"),
            flashcards = listOf(
                FlashcardItem("fr17", "néanmoins", "nevertheless / nonetheless", "nay-ahn-MWAHN", "C1", "Connector", "La méthode est rigoureuse ; néanmoins, elle comporte des limites.", "The method is rigorous; nevertheless, it has limits.", "Core DALF C1 argumentative hinge."),
                FlashcardItem("fr18", "force est de constater", "it must be acknowledged that", "fors eh duh kohn-stah-TAY", "C1", "Academic Phrase", "Force est de constater que le numérique transforme l'éducation.", "It must be acknowledged that digital tech transforms education.", "Gold-standard DALF C1 exposé opener."),
                FlashcardItem("fr19", "au détriment de", "at the expense of", "oh day-tree-MAHN duh", "C1", "Prepositional", "La vitesse ne doit pas primer au détriment de la qualité.", "Speed must not prevail at the expense of quality.", "High-precision C1 lexical collocation."),
                FlashcardItem("fr20", "un enjeu majeur", "a major stake / challenge", "uhn ahn-ZHUH mah-ZHUR", "C1", "Noun Phrase", "La transition énergétique constitue un enjeu majeur.", "The energy transition constitutes a major challenge.", "Indispensable for DALF C1 introductions.")
            ),
            quizQuestions = listOf(
                QuizQuestion("frq6", "Which rule is strictly enforced in the DALF C1 'Synthèse de documents'?", "DALF C1 Format", listOf("Remain strictly objective without personal opinion or copying", "Write a personal diary entry", "Quote entire paragraphs word-for-word", "Ignore half the documents"), 0, "A DALF C1 Synthèse demands neutral reformulation of all provided texts with zero personal opinion.", "C1"),
                QuizQuestion("frq7", "Complete the C1 expression meaning 'at the expense of':", "Il ne faut pas agir au ___ de la sécurité.", listOf("détriment", "billet", "retard", "café"), 0, "'au détriment de' is an essential C1/C2 academic phrase.", "C1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frs6", "The energy transition is a major challenge.", listOf("La", "transition", "énergétique", "constitue", "un", "enjeu", "majeur"), listOf("hier", "café"), "C1")
            ),
            speakingPhrases = listOf(
                "Force est de constater que le numérique transforme l'éducation" to "It must be noted that digital tech transforms education",
                "La transition énergétique constitue un enjeu majeur" to "The energy transition constitutes a major challenge"
            ),
            listeningPrompts = listOf(
                ListeningItem("frl5", "Force est de constater que l'automatisation accroît la productivité ; néanmoins, elle ne doit pas s'effectuer au détriment de l'humain.", "What warning does the speaker give?", listOf("Automation reduces productivity", "Automation boosts productivity but must not come at the expense of people", "People should stop using computers", "Productivity does not matter"), 1, "It must be noted that automation boosts productivity; nevertheless, it must not happen at the expense of humans.")
            )
        ),
        CefrUnit(
            id = "fr_c2_dalf",
            unitNumber = 6,
            courseId = "french",
            cefrLevel = "C2",
            examBadge = "DALF C2",
            title = "Unit 6 • DALF C2 Rhetoric & Mastery",
            subtitle = "Stylistic subtlety, implicit irony, literary precision & executive defense",
            certificationGoal = "Pass DALF C2 (Highest Official French Mastery Diploma)",
            xpReward = 220L,
            examBlueprint = ExamBlueprint(
                officialExamName = "DALF C2 (Maîtrise / Mastery)",
                totalDurationMinutes = 240,
                passThresholdPercent = 50,
                examModules = listOf("Compréhension & Production écrites (210m)", "Compréhension & Production orales (30m + 60m prep)"),
                examStrategyTip = "DALF C2 merges comprehension and production into 2 integrated dossiers (700+ word structured piece + 15m oral monologue & live jury debate)."
            ),
            grammarNotes = listOf(
                GrammarRuleNote(
                    title = "Nuanced Concession With 'Quoique' & 'Quand bien même'",
                    ruleSummary = "Use 'quoique + subjunctive' or 'quand bien même + conditional' for subtle, near-native rhetorical control.",
                    exampleTarget = "Quand bien même ce modèle séduirait, sa viabilité reste incertaine.",
                    exampleEnglish = "Even if this model were appealing, its viability remains uncertain."
                ),
                GrammarRuleNote(
                    title = "Stylistic Precision & Register Mastery",
                    ruleSummary = "DALF C2 tests your ability to pivot seamlessly between journalistic editorial, academic policy, and persuasive speech.",
                    exampleTarget = "Il convient de nuancer ce constat à l'aune des réalités locales.",
                    exampleEnglish = "This observation should be nuanced in light of local realities."
                )
            ),
            lessons = buildUnitLessons("fr_c2_dalf", "C2", "DALF C2", 170L, "Rhetoric & Stylistics"),
            flashcards = listOf(
                FlashcardItem("fr21", "à l'aune de", "in light of / measured against", "ah LOHN duh", "C2", "Idiomatic Prep", "On juge cette politique à l'aune de ses effets concrets.", "This policy is judged in light of its concrete effects.", "Distinguished DALF C2 literary & journalistic idiom."),
                FlashcardItem("fr22", "quand bien même", "even if / even though (+ cond.)", "kahn byahn MEHM", "C2", "Conjunction", "Quand bien même les coûts baisseraient, l'adhésion reste clé.", "Even if costs fell, public buy-in remains key.", "Elevated C2 hypothetical concession."),
                FlashcardItem("fr23", "esquisser", "to sketch out / outline subtly", "eh-skee-SAY", "C2", "Verb", "L'auteur esquisse une piste de réflexion originale.", "The author sketches out an original line of thought.", "Elegant substitute for basic 'montrer' or 'dire'."),
                FlashcardItem("fr24", "l'écueil", "the pitfall / stumbling block", "lay-KUY", "C2", "Noun (m)", "L'écueil principal réside dans une simplification excessive.", "The main pitfall lies in excessive simplification.", "Frequent DALF C2 editorial & oral debate noun.")
            ),
            quizQuestions = listOf(
                QuizQuestion("frq8", "Which mood follows 'quand bien même' in DALF C2 French?", "C2 Syntax", listOf("Conditional (serait / baisseraient)", "Imperative", "Passé simple", "Infinitive"), 0, "'Quand bien même' governs the conditional mood to express an elevated hypothetical concession.", "C2"),
                QuizQuestion("frq9", "What does the C2 noun 'un écueil' refer to in an editorial essay?", "C2 Lexical Nuance", listOf("A major pitfall or obstacle", "A small café", "A train schedule", "A welcoming speech"), 0, "'un écueil' (literally a reef) figuratively means a dangerous pitfall or trap.", "C2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frs7", "The main pitfall lies in excessive simplification.", listOf("L'écueil", "principal", "réside", "dans", "une", "simplification", "excessive"), listOf("gare", "hier"), "C2")
            ),
            speakingPhrases = listOf(
                "Il convient de nuancer ce constat à l'aune des réalités locales" to "This observation should be nuanced in light of local realities",
                "L'écueil principal réside dans une simplification excessive" to "The main pitfall lies in excessive simplification"
            ),
            listeningPrompts = listOf(
                ListeningItem("frl6", "Quand bien même ce projet esquisserait des perspectives prometteuses, l'écueil principal réside dans son déploiement à l'aune des réalités locales.", "What is the commentator's central critique?", listOf("The project has no ideas at all", "Despite promising prospects, the main pitfall lies in implementing it against local realities", "It was already completed last year", "It only applies to tourists"), 1, "Even though this project sketches promising prospects, the main pitfall lies in deploying it in light of local realities.")
            )
        )
    )

    fun unitsForCourse(courseId: String): List<CefrUnit> =
        if (courseId == "french") frenchUnits else germanUnits

    fun allUnits(): List<CefrUnit> = germanUnits + frenchUnits

    fun allLessonsForCourse(courseId: String): List<CourseLessonNode> =
        unitsForCourse(courseId).flatMap { it.lessons }

    fun findUnit(unitId: String): CefrUnit? = allUnits().firstOrNull { it.id == unitId }

    fun isUnitCleared(unit: CefrUnit, completedIds: Set<String>): Boolean {
        if (unit.id in completedIds) return true
        if ("${unit.id}_cert" in completedIds) return true
        val doneLessons = unit.lessons.count { it.lessonId in completedIds }
        return doneLessons >= unit.lessons.size
    }

    fun completedLessonCountForCourse(completedIds: List<String>, courseId: String): Int {
        val set = completedIds.toSet()
        return unitsForCourse(courseId).sumOf { unit ->
            if (unit.id in set) {
                unit.lessons.size
            } else {
                unit.lessons.count { it.lessonId in set }
            }
        }
    }

    fun nextLessonForCourse(account: UserAccount, courseId: String): Pair<CefrUnit, CourseLessonNode> {
        val completed = account.completedLessonIds.toSet()
        val units = unitsForCourse(courseId)
        for (unit in units) {
            if (unit.id in completed) continue
            val next = unit.lessons.firstOrNull { it.lessonId !in completed }
            if (next != null) return unit to next
        }
        val firstUnit = units.first()
        return firstUnit to firstUnit.lessons.first()
    }

    fun courseDisplayName(courseId: String): String =
        if (courseId == "french") "French (DELF / DALF)" else "German (Goethe / TestDaF)"

    fun computedCefrLevel(account: UserAccount, courseId: String): String {
        val units = unitsForCourse(courseId)
        val completed = account.completedLessonIds.toSet()
        return when {
            units.any { it.cefrLevel == "C2" && isUnitCleared(it, completed) } -> "C2"
            units.any { it.cefrLevel == "C1" && isUnitCleared(it, completed) } -> "C1"
            units.any { it.cefrLevel == "B2" && isUnitCleared(it, completed) } -> "B2"
            units.any { it.cefrLevel == "B1" && isUnitCleared(it, completed) } -> "B1"
            units.any { it.cefrLevel == "A2" && isUnitCleared(it, completed) } -> "A2"
            else -> "A1"
        }
    }

    val milestones: List<MilestonePrize> = listOf(
        MilestonePrize(
            id = "ms_first_sprint",
            title = "First Lesson Complete",
            requirement = "Complete 1 CEFR course lesson",
            energyReward = 3L,
            xpBonus = 50L,
            predicate = { it.completedLessonIds.isNotEmpty() || it.totalXp >= 50L }
        ),
        MilestonePrize(
            id = "ms_vocab_builder",
            title = "Lexicon Builder",
            requirement = "Master 15+ words in German or French",
            energyReward = 4L,
            xpBonus = 75L,
            predicate = { it.knownWordsGerman.size >= 15 || it.knownWordsFrench.size >= 15 }
        ),
        MilestonePrize(
            id = "ms_streak_spark",
            title = "Streak Igniter",
            requirement = "Reach a 3-day learning streak",
            energyReward = 5L,
            xpBonus = 100L,
            predicate = { it.streakDays >= 3L || it.longestStreak >= 3L }
        ),
        MilestonePrize(
            id = "ms_xp_champion",
            title = "CEFR Speedrunner",
            requirement = "Earn 300+ total XP",
            energyReward = 6L,
            xpBonus = 150L,
            predicate = { it.totalXp >= 300L }
        ),
        MilestonePrize(
            id = "ms_polyglot",
            title = "Bilingual Trailblazer",
            requirement = "Complete lessons in both German & French",
            energyReward = 8L,
            xpBonus = 200L,
            predicate = { acc ->
                acc.completedLessonIds.any { it.startsWith("de_") } &&
                    acc.completedLessonIds.any { it.startsWith("fr_") }
            }
        ),
        MilestonePrize(
            id = "ms_c_level_scholar",
            title = "C1/C2 Diploma Candidate",
            requirement = "Complete any C1 or C2 unit lesson",
            energyReward = 10L,
            xpBonus = 300L,
            predicate = { acc ->
                acc.completedLessonIds.any { it.contains("_c1_") || it.contains("_c2_") }
            }
        )
    )
}
