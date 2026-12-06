package com.example.data

internal object GermanCurriculumPart2 {

    val units: List<CefrUnit> = listOf(
        // ==================== B2 UNIT 10: POLICY DEBATE & FORUM ESSAYS ====================
        CefrUnit(
            id = "de_b2_cert",
            unitNumber = 10,
            courseId = "german",
            cefrLevel = "B2",
            examBadge = "Goethe-Zertifikat B2",
            syllabusDomain = "B2 Argumentation • Policy Debate & Formal Forum Essays",
            title = "Unit 10 • Policy Debate, Contrast & B2 Forum Essays",
            subtitle = "Man sollte recommendations, Im Gegensatz zu & weighing alternatives",
            certificationGoal = "Pass Goethe-Zertifikat B2 Schreiben Teil 1 (Structured Forum Post)",
            canDoOutcomes = listOf(
                "Weigh competing societal solutions using impersonal recommendations ('Man sollte...')",
                "Contrast eras and viewpoints cleanly with 'Im Gegensatz zu + Dative'",
                "Structure a 150-word Goethe B2 Schreiben Teil 1 forum essay"
            ),
            xpReward = 140L,
            examBlueprint = CurriculumBuilders.goetheB2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Objective Policy Framing ('Man sollte...')",
                    syllabusTag = "GOETHE B2 • SCHREIBEN TEIL 1",
                    conceptExplanation = "At B2, move beyond 'Ich finde gut...' to objective, analytical phrasing! Combine impersonal 'man sollte + infinitive' with academic verbs like 'berücksichtigen' (take into account) and 'entwickeln' (develop).",
                    tableHeaders = listOf("A2/B1 Basic", "B2 Exam Upgrade", "Meaning"),
                    tableRows = listOf(
                        ConceptTableRow("Ich denke...", "Man sollte bedenken, dass...", "One should consider that..."),
                        ConceptTableRow("alle Dinge sehen", "alle Faktoren berücksichtigen", "take all factors into account"),
                        ConceptTableRow("besser machen", "nachhaltige Lösungen entwickeln", "develop sustainable solutions"),
                        ConceptTableRow("aber früher...", "Im Gegensatz zu früher...", "In contrast to earlier times...")
                    ),
                    workedExamples = listOf(
                        "Man sollte alle wirtschaftlichen Faktoren berücksichtigen." to "One should take all economic factors into account.",
                        "Im Gegensatz zu früher reisen wir deutlich öfter." to "In contrast to earlier times, we travel significantly more often."
                    ),
                    commonMistake = "Im Gegensatz zu früher, wir reisen öfter (missing V2 inversion!)",
                    examCorrectForm = "Im Gegensatz zu früher reisen wir öfter (verb 'reisen' in Pos. 2!)",
                    checkQuestion = "Choose the strongest B2 academic verb for 'take into account':",
                    checkOptions = listOf("berücksichtigen", "anschauen", "nehmen", "machen"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Yes! 'berücksichtigen' immediately signals upper-intermediate B2/C1 lexical range."
                ),
                TeachingSlide(
                    title = "2. The 4-Part Goethe B2 Forum Essay Blueprint",
                    syllabusTag = "GOETHE B2 • ESSAY ARCHITECTURE",
                    conceptExplanation = "Goethe B2 Schreiben Teil 1 ALWAYS asks you to complete 4 specific tasks in ~150 words: 1) Express your opinion on the topic, 2) Give reasons why the trend is widespread, 3) Name alternatives, 4) Weigh advantages & disadvantages.",
                    tableHeaders = listOf("Task Step", "B2 Connector", "Model Opening"),
                    tableRows = listOf(
                        ConceptTableRow("1. Opinion", "Aus meiner Sicht", "Aus meiner Sicht ist Nachhaltigkeit zentral."),
                        ConceptTableRow("2. Cause", "Ein Grund dafür ist", "Ein Grund dafür ist der steigende Konsum."),
                        ConceptTableRow("3. Alternative", "Als Alternative bietet sich an", "Als Alternative bietet sich Carsharing an."),
                        ConceptTableRow("4. Pros/Cons", "Darüber hinaus", "Darüber hinaus spart man langfristig Kosten.")
                    ),
                    workedExamples = listOf(
                        "Wir müssen nachhaltige Lösungen entwickeln." to "We must develop sustainable solutions.",
                        "Darüber hinaus sollte man lokale Alternativen fördern." to "Furthermore, one should promote local alternatives."
                    ),
                    commonMistake = "Writing only about your opinion and skipping the 'alternatives' bullet point",
                    examCorrectForm = "Dedicate one crisp paragraph to each of the 4 official prompt points",
                    checkQuestion = "Which connector adds a strong supporting point in B2 writing?",
                    checkOptions = listOf("Darüber hinaus", "Tschüss", "Gestern", "Vielleicht nicht"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Excellent! 'Darüber hinaus' (furthermore / in addition) boosts B2 cohesion scores."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Formal Recommendations With 'Man sollte'", "Use impersonal 'man sollte + infinitive' to present objective, B2/C1-ready recommendations.", "Man sollte alle Faktoren berücksichtigen.", "One should take all factors into account."),
                GrammarRuleNote("Contrasting Arguments ('Im Gegensatz zu')", "'Im Gegensatz zu' (+ Dative) cleanly contrasts past vs present or competing viewpoints.", "Im Gegensatz zu früher reisen wir öfter.", "In contrast to earlier times, we travel more often.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_b2_cert", "B2", "Goethe B2", 110L, "Policy Debate & Essays"),
            flashcards = listOf(
                FlashcardItem("de16", "nachhaltig", "sustainable", "NAHKH-hal-tikh", "B2", "Adjective", "Wir müssen nachhaltige Lösungen entwickeln.", "We must develop sustainable solutions.", "Top Goethe B2 reading & essay theme."),
                FlashcardItem("de17", "berücksichtigen", "to take into account", "beh-ROOK-zikh-ti-gen", "B2", "Verb", "Man sollte alle Faktoren berücksichtigen.", "One should take all factors into account.", "Elevates B2 formal writing scores immediately."),
                FlashcardItem("de18", "im Gegensatz zu", "in contrast to", "im GAY-gen-zahts tsoo", "B2", "Prepositional", "Im Gegensatz zu früher reisen wir öfter.", "In contrast to before, we travel more often.", "Takes Dative case."),
                FlashcardItem("deb1", "darüber hinaus", "furthermore / moreover", "dah-ROO-ber hee-NOWS", "B2", "Connector", "Darüber hinaus senkt diese Maßnahme die Emissionen.", "Furthermore, this measure lowers emissions.", "Triggers Verb-Second inversion.")
            ),
            quizQuestions = listOf(
                QuizQuestion("deq8", "Choose the strongest B2 academic verb for 'consider / take into account':", "Man sollte alle Risiken ___.", listOf("berücksichtigen", "essen", "schlafen", "laufen"), 0, "'berücksichtigen' is a B2/C1 academic staple.", "B2"),
                QuizQuestion("debq2", "Which case follows 'im Gegensatz zu'?", "Im Gegensatz zu ___ alten System...", listOf("dem (Dative)", "den (Accusative)", "des (Genitive)", "der (Nominative)"), 0, "'zu' always governs Dative -> 'zu dem' (zum).", "B2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("des5", "We must develop sustainable solutions.", listOf("Wir", "müssen", "nachhaltige", "Lösungen", "entwickeln"), listOf("gestern", "warum"), "B2")
            ),
            speakingPhrases = listOf(
                "Man sollte alle Faktoren berücksichtigen" to "One should take all factors into account",
                "Im Gegensatz zu früher müssen wir nachhaltige Lösungen entwickeln" to "In contrast to earlier times we must develop sustainable solutions"
            ),
            listeningPrompts = listOf(
                ListeningItem("del5", "Im Gegensatz zu früher müssen Unternehmen heute nachhaltige Lösungen berücksichtigen.", "What must companies do today?", listOf("Ignore modern trends", "Take sustainable solutions into account", "Stop hiring", "Close offices"), 1, "In contrast to earlier times, companies today must take sustainable solutions into account.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe B2 • Lesen Teil 1 (Editorial Forum)",
                passageTitle = "Autofreie Innenstädte: Chance oder Risiko?",
                passageText = "Befürworter argumentieren, dass autofreie Zentren die Lebensqualität deutlich erhöhen. Im Gegensatz zu reinen Fahrverboten sollte man jedoch gleichzeitig den öffentlichen Nahverkehr ausbauen und die Bedürfnisse von Handwerkern berücksichtigen.",
                question = "What balanced condition does the text emphasize?",
                options = listOf("Public transit must be expanded and tradespeople's needs considered alongside car bans", "All public transit should be removed", "Only cars should enter city centers", "Quality of life drops without cars"),
                correctIndex = 0,
                explanation = "The text stresses expanding public transit and taking tradespeople's needs into account ('berücksichtigen')."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe B2 • Schreiben Teil 1 (Forum Essay)",
                scenarioPrompt = "Write a short B2 forum response on 'Car-Free City Centers'.",
                requiredPoints = listOf("State your position ('Aus meiner Sicht...')", "Contrast with the past ('Im Gegensatz zu früher...')", "Recommend a balanced alternative ('Man sollte ... berücksichtigen')"),
                modelAnswer = "Aus meiner Sicht sind autofreie Innenstädte ein wichtiger Schritt. Im Gegensatz zu früher legen Bürger heute mehr Wert auf saubere Luft. Darüber hinaus sollte man jedoch bezahlbaren Nahverkehr ausbauen und alle Berufsgruppen berücksichtigen.",
                wordTarget = "60–90 words"
            )
        ),

        // ==================== B2 UNIT 11: TWO-PART CONNECTORS & GENITIVE ====================
        CefrUnit(
            id = "de_b2_connectors",
            unitNumber = 11,
            courseId = "german",
            cefrLevel = "B2",
            examBadge = "Goethe-Zertifikat B2",
            syllabusDomain = "B2 Cohesion • Two-Part Connectors & Genitive Prepositions",
            title = "Unit 11 • Two-Part Connectors & Genitive Mastery",
            subtitle = "zwar...aber, sowohl...als auch, je...desto & trotz/während/wegen + Genitive",
            certificationGoal = "Score top marks on Goethe B2 Grammar Cohesion & Lesen Teil 3",
            canDoOutcomes = listOf(
                "Deploy two-part connectors (zwar...aber, sowohl...als auch, je...desto) cleanly",
                "Use Genitive prepositions (trotz, während, wegen, innerhalb) accurately",
                "Link nuanced cause, concession, and proportionality in B2 debate"
            ),
            xpReward = 145L,
            examBlueprint = CurriculumBuilders.goetheB2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Power Connectors (Zweiteilige Konnektoren)",
                    syllabusTag = "GOETHE B2 • HIGH-SCORE COHESION",
                    conceptExplanation = "Two-part connectors turn flat sentences into persuasive B2/C1 prose. Watch the special word order of 'je ... desto': the 'je' clause sends its verb to the END, while the 'desto' clause puts its verb RIGHT AFTER the comparative adjective!",
                    tableHeaders = listOf("Connector Pair", "Meaning", "B2 Model Sentence"),
                    tableRows = listOf(
                        ConceptTableRow("sowohl ... als auch", "both ... and", "Der Kurs bietet sowohl Theorie als auch Praxis."),
                        ConceptTableRow("zwar ... aber", "admittedly ... but", "Das Gerät ist zwar teuer, aber sehr langlebig."),
                        ConceptTableRow("weder ... noch", "neither ... nor", "Er hat weder angerufen noch geschrieben."),
                        ConceptTableRow("je ... desto ★", "the more ... the more", "Je früher wir beginnen, desto schneller sind wir fertig.")
                    ),
                    workedExamples = listOf(
                        "Je intensiver man übt, desto sicherer spricht man in der Prüfung." to "The more intensively one practices, the more confidently one speaks in the exam.",
                        "Das Projekt ist zwar anspruchsvoll, aber äußerst lohnend." to "The project is admittedly demanding, yet extremely rewarding."
                    ),
                    commonMistake = "Je mehr ich lerne, desto ich verstehe mehr",
                    examCorrectForm = "Je mehr ich lerne, desto mehr verstehe ich (desto + comparative + VERB!)",
                    checkQuestion = "Complete the proportional B2 structure: 'Je länger man wartet, ___ schwieriger wird es.'",
                    checkOptions = listOf("desto", "als auch", "aber", "noch"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Exact! 'je ... desto' (or 'je ... umso') expresses proportional cause and effect."
                ),
                TeachingSlide(
                    title = "2. Genitive Prepositions (trotz, während, wegen)",
                    syllabusTag = "GOETHE B2 • GENITIVE REGISTER",
                    conceptExplanation = "Spoken German often uses Dative after 'wegen/trotz', but Goethe B2/C1 exams reward the formal Genitive! Masculine & Neuter articles become 'des' (and singular nouns add -s/-es); Feminine & Plural become 'der'.",
                    tableHeaders = listOf("Preposition", "Meaning", "Genitive Example"),
                    tableRows = listOf(
                        ConceptTableRow("trotz", "despite", "Trotz des Regens fand das Fest statt."),
                        ConceptTableRow("während", "during", "Während der Prüfung darf man nicht sprechen."),
                        ConceptTableRow("wegen", "because of", "Wegen der hohen Kosten wurde gespart."),
                        ConceptTableRow("innerhalb", "within", "Innerhalb eines Monats erhalten Sie Antwort.")
                    ),
                    workedExamples = listOf(
                        "Trotz des Zeitdrucks blieb die Kandidatin ruhig." to "Despite the time pressure, the candidate stayed calm.",
                        "Wegen der Digitalisierung verändern sich viele Berufe." to "Because of digitalization, many professions are changing."
                    ),
                    commonMistake = "Trotz dem Wetter (casual Dative — avoid in formal B2 exams!)",
                    examCorrectForm = "Trotz des Wetters (Genitive: das Wetter -> des Wetters)",
                    checkQuestion = "Select the formal Genitive form ('der Stress' = masculine): 'Trotz ___ hat er bestanden.'",
                    checkOptions = listOf("des Stresses", "den Stress", "der Stress", "dem Stress"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Spot on! Masculine Genitive takes 'des' + '-es' ending -> 'des Stresses'."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Proportional 'je ... desto'", "'je' acts like a subordinating clause (verb last); 'desto' puts the verb immediately after the comparative.", "Je öfter man hört, desto besser versteht man.", "The more often one listens, the better one understands."),
                GrammarRuleNote("Genitive Masculine/Neuter -s", "Single-syllable masculine/neuter nouns add '-es' in Genitive (des Tages, des Wetters).", "Während des Kurses lernten wir viel.", "During the course we learned a lot.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_b2_connectors", "B2", "Goethe B2", 115L, "Connectors & Genitive"),
            flashcards = listOf(
                FlashcardItem("deb2", "zwar ... aber", "admittedly ... but", "tsvahr ... AH-ber", "B2", "Connector", "Die Reform ist zwar teuer, aber notwendig.", "The reform is admittedly expensive, yet necessary.", "Shows balanced concession in B2 Speaking/Writing."),
                FlashcardItem("deb3", "je ... desto", "the more ... the more", "yay ... DES-toh", "B2", "Connector", "Je früher wir starten, desto besser wird das Ergebnis.", "The earlier we start, the better the result will be.", "High-impact B2/C1 syntax marker."),
                FlashcardItem("deb4", "trotz (+ Genitiv)", "despite", "trots", "B2", "Preposition", "Trotz der Schwierigkeiten erreichten wir das Ziel.", "Despite the difficulties we reached the goal.", "Always use Genitive ('der/des') in exams."),
                FlashcardItem("deb5", "sowohl ... als auch", "both ... and", "zoh-VOHL ... ahls owkh", "B2", "Connector", "Wir fördern sowohl Bildung als auch Forschung.", "We promote both education and research.", "Clean alternative to repetitive 'und'.")
            ),
            quizQuestions = listOf(
                QuizQuestion("debq3", "Select the accurate 'je ... desto' syntax:", "Je mehr man liest, ___", listOf("desto größer wird der Wortschatz.", "desto der Wortschatz wird größer.", "aber größer wird der Wortschatz.", "desto wird größer der Wortschatz."), 0, "Pattern: desto + comparative ('größer') + conjugated verb ('wird') + subject.", "B2"),
                QuizQuestion("debq4", "Choose the Genitive form ('die Krise' = feminine):", "Während ___ hielten alle zusammen.", listOf("der Krise", "die Krise", "des Krises", "den Krisen"), 0, "Feminine singular Genitive uses 'der' with no noun ending.", "B2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("debs1", "Despite the rain, the festival took place.", listOf("Trotz", "des", "Regens", "fand", "das", "Fest", "statt"), listOf("dem", "weil"), "B2")
            ),
            speakingPhrases = listOf(
                "Je intensiver man übt desto sicherer spricht man in der Prüfung" to "The more intensively one practices the more confidently one speaks in the exam",
                "Das Projekt ist zwar anspruchsvoll aber äußerst lohnend" to "The project is admittedly demanding yet extremely rewarding"
            ),
            listeningPrompts = listOf(
                ListeningItem("debl1", "Trotz der steigenden Energiepreise investieren immer mehr Betriebe sowohl in Solartechnik als auch in Weiterbildung.", "What are companies investing in despite rising energy prices?", listOf("Both solar technology and staff training", "Only new office furniture", "Closing their factories", "Reducing solar technology"), 0, "Despite rising energy prices, more and more companies are investing in both solar tech and training.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe B2 • Lesen Teil 3 (Workplace Research)",
                passageTitle = "Lebenslanges Lernen im Beruf",
                passageText = "Während früher eine einzige Ausbildung oft für das gesamte Berufsleben ausreichte, erfordern moderne Branchen kontinuierliche Anpassung. Je schneller sich Technologien entwickeln, desto entscheidender wird die Bereitschaft zur Weiterbildung.",
                question = "What contrast does the author draw with earlier times?",
                options = listOf("One qualification used to suffice, whereas rapid tech change now demands continuous training", "Training is no longer needed today", "Technology used to change faster in the past", "Modern jobs require no qualifications"),
                correctIndex = 0,
                explanation = "'Während früher eine einzige Ausbildung ausreichte...' contrasts past stability with today's continuous learning."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe B2 • Schreiben Cohesion Drill",
                scenarioPrompt = "Write 3 cohesive sentences about lifelong learning using B2 connectors & Genitive.",
                requiredPoints = listOf("Use 'sowohl ... als auch' OR 'zwar ... aber'", "Use 'je ... desto'", "Use 'trotz' or 'wegen' + Genitive"),
                modelAnswer = "Weiterbildung ist zwar zeitintensiv, aber für die Karriere unverzichtbar. Je vielfältiger die eigenen Fähigkeiten sind, desto sicherer ist man auf dem Arbeitsmarkt. Trotz des vollen Alltags lohnen sich sowohl Online-Kurse als auch Fachseminare.",
                wordTarget = "40–55 words"
            )
        ),

        // ==================== B2 UNIT 12: SUBJECTIVE MODALS & EXECUTIVE EMAILS ====================
        CefrUnit(
            id = "de_b2_professional",
            unitNumber = 12,
            courseId = "german",
            cefrLevel = "B2",
            examBadge = "Goethe-Zertifikat B2",
            syllabusDomain = "B2 Capstone • Subjective Modals & Formal Business Requests",
            title = "Unit 12 • Subjective Modals & Executive Correspondence",
            subtitle = "Speculation (dürfte/müsste/soll), formal complaints (Schreiben Teil 2) & live debate",
            certificationGoal = "Pass Goethe B2 Schreiben Teil 2 (Formal Business Email) & Sprechen Teil 2",
            canDoOutcomes = listOf(
                "Express degrees of probability & rumor with subjective modals (dürfte, müsste, soll)",
                "Write diplomatic yet firm Goethe B2 Schreiben Teil 2 formal workplace emails",
                "Negotiate solutions diplomatically during Goethe B2 Sprechen Teil 2"
            ),
            xpReward = 150L,
            examBlueprint = CurriculumBuilders.goetheB2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Subjective Modal Verbs (Probability & Hearsay)",
                    syllabusTag = "GOETHE B2 • NUANCED EPISTEMIC MODALS",
                    conceptExplanation = "At B2, modal verbs gain a second superpower — expressing how SURE you are about a claim! 'muss' = almost certain, 'dürfte' = probably true, 'könnte' = possibly, and 'soll' = reportedly / people say.",
                    tableHeaders = listOf("Modal", "Certainty Level", "B2 Example"),
                    tableRows = listOf(
                        ConceptTableRow("muss", "95% certain", "Das muss ein Missverständnis sein."),
                        ConceptTableRow("dürfte", "75% probable", "Die Lösung dürfte die Kosten senken."),
                        ConceptTableRow("könnte", "50% possible", "Der Liefertermin könnte sich verzögern."),
                        ConceptTableRow("soll", "Hearsay ('is said to')", "Das neue System soll sehr stabil sein.")
                    ),
                    workedExamples = listOf(
                        "Diese Maßnahme dürfte sich positiv auswirken." to "This measure is likely to have a positive impact.",
                        "Das neue Programm soll deutlich schneller arbeiten." to "The new program is reportedly working much faster."
                    ),
                    commonMistake = "Thinking 'Das soll gut sein' means 'It must be good'",
                    examCorrectForm = "'Das soll gut sein' = 'People say it is good' (hearsay!)",
                    checkQuestion = "What does 'Die Änderung dürfte rund zwei Wochen dauern' express?",
                    checkOptions = listOf("It will probably take about two weeks", "It is forbidden to take two weeks", "It definitely failed", "It happened two weeks ago"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Yes! 'dürfte' is the go-to B2/C1 modal for careful probability ('is likely to')."
                ),
                TeachingSlide(
                    title = "2. Goethe B2 Schreiben Teil 2: Diplomatic Business Emails",
                    syllabusTag = "GOETHE B2 • FORMAL WORKPLACE WRITING",
                    conceptExplanation = "In Goethe B2 Schreiben Teil 2, you write a ~100-word formal email to a manager, client, or landlord (e.g., explaining a delay, requesting a change, or making a polite complaint). Tone and register are heavily graded!",
                    tableHeaders = listOf("Email Section", "Diplomatic Formula", "Purpose"),
                    tableRows = listOf(
                        ConceptTableRow("Opening", "Sehr geehrte Frau / Sehr geehrter Herr...", "Formal salutation"),
                        ConceptTableRow("Reason", "Hiermit möchte ich Sie darüber informieren, dass...", "Clear purpose"),
                        ConceptTableRow("Diplomacy", "Ich bitte um Ihr Verständnis für...", "Soften bad news"),
                        ConceptTableRow("Action", "Für eine kurze Rückmeldung wäre ich dankbar.", "Polite call to action")
                    ),
                    workedExamples = listOf(
                        "Ich bitte um Ihr Verständnis für die kurzfristige Änderung." to "I ask for your understanding regarding the short-notice change.",
                        "Für eine baldige Rückmeldung wäre ich Ihnen sehr dankbar." to "I would be very grateful to you for a prompt reply."
                    ),
                    commonMistake = "Writing 'Hallo Herr Müller, ich kann nicht kommen, sorry!' in B2 formal email",
                    examCorrectForm = "'Sehr geehrter Herr Müller, ich bitte um Ihr Verständnis... Mit freundlichen Grüßen'",
                    checkQuestion = "Which closing request matches Goethe B2 formal workplace register?",
                    checkOptions = listOf("Für eine kurze Rückmeldung wäre ich Ihnen sehr dankbar.", "Antwort mir schnell!", "Bis dann, Kumpel!", "Kein Problem, tschau."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Spot on! Konjunktiv II ('wäre') + formal 'Ihnen' = full B2 register points."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Hearsay 'sollen' vs Claim 'wollen'", "'Er soll reich sein' = people say he is rich. 'Er will reich sein' = he claims to be rich (doubtful).", "Der Kurs soll sehr effektiv sein.", "The course is said to be very effective."),
                GrammarRuleNote("Polite Business Closings", "Always end formal emails with 'Mit freundlichen Grüßen' (no comma after it in German!).", "Mit freundlichen Grüßen\nLena Bauer", "Kind regards,\nLena Bauer")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_b2_professional", "B2", "Goethe B2", 120L, "Modals & Formal Emails"),
            flashcards = listOf(
                FlashcardItem("deb6", "dürfte", "is likely to / probably", "DOORF-teh", "B2", "Subj. Modal", "Das Ergebnis dürfte morgen vorliegen.", "The result is likely to be available tomorrow.", "Essential B2/C1 careful estimation verb."),
                FlashcardItem("deb7", "das Verständnis", "the understanding", "dahs fer-SHTENT-nis", "B2", "Noun (n)", "Ich bitte um Ihr Verständnis.", "I ask for your understanding.", "Gold-standard B2 formal apology phrase."),
                FlashcardItem("deb8", "die Rückmeldung", "the reply / feedback", "dee ROOK-mel-doong", "B2", "Noun (f)", "Vielen Dank im Voraus für Ihre Rückmeldung.", "Many thanks in advance for your reply.", "Native workplace German staple."),
                FlashcardItem("deb9", "sich auswirken auf", "to have an impact on", "zikh OWS-veer-ken owf", "B2", "Reflexive Verb", "Dies dürfte sich positiv auf das Team auswirken.", "This is likely to have a positive impact on the team.", "Takes Accusative after 'auf'.")
            ),
            quizQuestions = listOf(
                QuizQuestion("debq5", "What does 'Der neue Zug soll über 300 km/h erreichen' imply?", "Subjective Modal", listOf("It is reportedly capable of reaching over 300 km/h", "It is forbidden to exceed 300 km/h", "It broke down yesterday", "It only runs on Sundays"), 0, "Subjective 'sollen' conveys reported information from another source.", "B2"),
                QuizQuestion("debq6", "Which punctuation is correct after 'Mit freundlichen Grüßen' in German?", "B2 Formal Letter", listOf("No comma at all", "An exclamation mark", "Three dots", "A semicolon"), 0, "Unlike English ('Kind regards,'), German uses NO comma after 'Mit freundlichen Grüßen'.", "B2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("debs2", "I ask for your understanding for the delay.", listOf("Ich", "bitte", "um", "Ihr", "Verständnis", "für", "die", "Verspätung"), listOf("dein", "weil"), "B2")
            ),
            speakingPhrases = listOf(
                "Ich bitte um Ihr Verständnis für diese kurzfristige Änderung" to "I ask for your understanding for this short-notice change",
                "Diese Maßnahme dürfte sich positiv auf das gesamte Team auswirken" to "This measure is likely to have a positive impact on the entire team"
            ),
            listeningPrompts = listOf(
                ListeningItem("debl2", "Guten Tag Frau König, ich rufe wegen unserer Präsentation an. Die neuen Daten dürften erst morgen eintreffen, daher bitte ich um Ihr Verständnis für eine kleine Verschiebung.", "Why is the speaker calling Frau König?", listOf("Data will likely arrive tomorrow, requesting a slight postponement", "To cancel the entire project permanently", "To resign from the company", "To book a flight"), 0, "Hello Ms. König, I'm calling about our presentation. The new data will probably arrive tomorrow, so I ask for your understanding for a slight postponement.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe B2 • Lesen Teil 4 (Internal Memo)",
                passageTitle = "Umstellung der IT-Systeme am Freitag",
                passageText = "Liebe Kolleginnen und Kollegen, am Freitag ab 16 Uhr wird die interne Software aktualisiert. Die Wartung dürfte etwa drei Stunden dauern. Wir bitten um Ihr Verständnis, dass E-Mails in dieser Zeit nicht abgerufen werden können.",
                question = "How long is the IT maintenance likely to last?",
                options = listOf("Approximately three hours starting at 4 PM Friday", "All weekend long", "Only 16 minutes", "It already finished yesterday"),
                correctIndex = 0,
                explanation = "'Die Wartung dürfte etwa drei Stunden dauern' = Maintenance is likely to last about three hours."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe B2 • Schreiben Teil 2 (Manager Request Email)",
                scenarioPrompt = "Write a formal email to your supervisor Herr Brandt explaining why your report will be 1 day late and proposing a solution.",
                requiredPoints = listOf("Formal salutation & clear reason", "Ask for understanding ('Ich bitte um Ihr Verständnis')", "Propose a clear delivery time & ask for feedback ('Rückmeldung')"),
                modelAnswer = "Sehr geehrter Herr Brandt, hiermit möchte ich Sie informieren, dass sich der Quartalsbericht um einen Tag verzögern dürfte, da noch externe Zahlen fehlen. Ich bitte um Ihr Verständnis und sende Ihnen das fertige Dokument morgen bis 12 Uhr. Für eine kurze Rückmeldung wäre ich dankbar. Mit freundlichen Grüßen, Ananya.",
                wordTarget = "55–75 words"
            )
        ),

        // ==================== C1 UNIT 13: ACADEMIC NOMINALSTIL & FUNKTIONSVERBEN ====================
        CefrUnit(
            id = "de_c1_cert",
            unitNumber = 13,
            courseId = "german",
            cefrLevel = "C1",
            examBadge = "Goethe C1 / TestDaF",
            syllabusDomain = "C1 Academic • Nominalstil & Funktionsverbgefüge",
            title = "Unit 13 • Academic Nominalstil & Funktionsverbgefüge",
            subtitle = "Converting clauses to Genitive noun phrases & formal verb-noun collocations",
            certificationGoal = "Pass Goethe-Zertifikat C1 & TestDaF TDN 4/5 Academic Writing",
            canDoOutcomes = listOf(
                "Transform verbose 'weil/obwohl/wenn' clauses into crisp C1 Nominalstil noun phrases",
                "Deploy fixed Funktionsverbgefüge (in Betracht ziehen, zur Verfügung stellen, einen Beitrag leisten)",
                "Write dense, university-grade analytical paragraphs"
            ),
            xpReward = 175L,
            examBlueprint = CurriculumBuilders.goetheC1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Nominalstil: Turning Clauses Into Academic Noun Phrases",
                    syllabusTag = "GOETHE C1 / TESTDAF • NOMINALIZATION",
                    conceptExplanation = "German universities and C1/TestDaF examiners LOVE 'Nominalstil' — packing entire subordinate clauses into compact prepositional noun phrases using 'aufgrund' (due to), 'infolge' (as a result of), and 'mithilfe' (with the help of) + Genitive!",
                    tableHeaders = listOf("B1 Verbal Style", "C1 Nominalstil", "Preposition Used"),
                    tableRows = listOf(
                        ConceptTableRow("Weil die Kosten steigen...", "Aufgrund der steigenden Kosten...", "aufgrund + Genitiv"),
                        ConceptTableRow("Obwohl die Zeit knapp ist...", "Trotz der knappen Zeit...", "trotz + Genitiv"),
                        ConceptTableRow("Wenn man neue Regeln einführt...", "Bei der Einführung neuer Regeln...", "bei + Dativ"),
                        ConceptTableRow("Nachdem die Studie endete...", "Nach Abschluss der Studie...", "nach + Dativ")
                    ),
                    workedExamples = listOf(
                        "Aufgrund des demografischen Wandels steigt der Fachkräftebedarf." to "Due to demographic change, demand for skilled workers is rising.",
                        "Das Thema muss differenziert betrachtet werden." to "The topic must be viewed in a nuanced way."
                    ),
                    commonMistake = "Overusing basic 'weil ... weil ... weil' in a C1/TestDaF essay",
                    examCorrectForm = "Mix verbal clauses with Nominalstil ('Aufgrund des Wandels...', 'Infolge der Reform...')",
                    checkQuestion = "Which preposition converts a 'weil'-clause into formal C1 Nominalstil?",
                    checkOptions = listOf("Aufgrund (+ Genitiv)", "Und", "Aber", "Sondern"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Spot on! 'Aufgrund + Genitiv' immediately elevates causal links to C1 academic style."
                ),
                TeachingSlide(
                    title = "2. Funktionsverbgefüge (Academic Verb-Noun Pairs)",
                    syllabusTag = "GOETHE C1 • LEXICAL PRECISION",
                    conceptExplanation = "A Funktionsverbgefüge pairs a fixed noun with a formal 'light verb' (ziehen, stellen, leisten, treffen). Memorizing the top pairs instantly unlocks C1 lexical range points!",
                    tableHeaders = listOf("Simple Verb", "C1 Funktionsverbgefüge", "Meaning"),
                    tableRows = listOf(
                        ConceptTableRow("überlegen", "in Betracht ziehen", "to take into consideration"),
                        ConceptTableRow("helfen / beitragen", "einen Beitrag leisten", "to make a contribution"),
                        ConceptTableRow("anbieten", "zur Verfügung stellen", "to make available"),
                        ConceptTableRow("entscheiden", "eine Entscheidung treffen", "to make a decision")
                    ),
                    workedExamples = listOf(
                        "Man sollte sämtliche Nebenwirkungen in Betracht ziehen." to "One should take all side effects into consideration.",
                        "Die Universität stellt digitale Ressourcen zur Verfügung." to "The university makes digital resources available."
                    ),
                    commonMistake = "Saying 'eine Entscheidung machen' (literal English translation!)",
                    examCorrectForm = "'eine Entscheidung treffen' • 'einen Beitrag leisten'",
                    checkQuestion = "Complete the C1 collocation: 'Jeder kann einen wichtigen Beitrag zum Klimaschutz ___.'",
                    checkOptions = listOf("leisten", "machen", "kaufen", "gehen"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Flawless! 'einen Beitrag leisten' is a must-know Goethe C1 & TestDaF pair."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Funktionsverbgefüge", "C1/TestDaF examiners reward fixed formal expressions such as 'in Betracht ziehen' and 'einen Beitrag leisten'.", "Wir müssen alternative Ansätze in Betracht ziehen.", "We must take alternative approaches into consideration."),
                GrammarRuleNote("Nominalization & Genitive Prepositions", "Convert subordinate clauses into concise noun phrases using 'infolge', 'aufgrund', and 'trotz' + Genitive.", "Aufgrund des demografischen Wandels steigt der Fachkräftebedarf.", "Due to demographic change, demand for skilled workers is rising.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_c1_cert", "C1", "Goethe C1", 140L, "Nominalstil & Funktionsverben"),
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
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe C1 • Lesen Teil 2 (University Policy Text)",
                passageTitle = "Digitale Lehre als Ergänzung zur Präsenzuniversität",
                passageText = "Infolge der rasanten Entwicklung digitaler Plattformen stehen Hochschulen vor neuen Rahmenbedingungen. Zwar leisten Online-Seminare einen wertvollen Beitrag zur Flexibilität, doch ziehen viele Fachbereiche hybride Modelle in Betracht, um den persönlichen Austausch zu bewahren.",
                question = "Why are many departments considering hybrid models?",
                options = listOf("To combine flexibility with preserving personal academic exchange", "To abolish all digital platforms", "To replace all professors", "Because students dislike flexibility"),
                correctIndex = 0,
                explanation = "'um den persönlichen Austausch zu bewahren' = in order to preserve personal exchange alongside flexibility."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe C1 / TestDaF • Nominalstil Paragraph",
                scenarioPrompt = "Write an analytical C1 paragraph on how universities should adapt to AI tools.",
                requiredPoints = listOf("Open with Nominalstil ('Aufgrund der...')", "Use one Funktionsverbgefüge ('in Betracht ziehen' or 'einen Beitrag leisten')", "Conclude with nuanced framing ('differenziert betrachtet werden')"),
                modelAnswer = "Aufgrund der schnellen Verbreitung künstlicher Intelligenz verändern sich die Rahmenbedingungen an Hochschulen grundlegend. Zwar können neue Werkzeuge einen Beitrag zur Effizienz leisten, doch müssen Prüfungsformen differenziert betrachtet und alternative Bewertungsmodelle in Betracht gezogen werden.",
                wordTarget = "45–65 words"
            )
        ),

        // ==================== C1 UNIT 14: TESTDAF GRAPH ANALYSIS & PARTICIPLES ====================
        CefrUnit(
            id = "de_c1_data",
            unitNumber = 14,
            courseId = "german",
            cefrLevel = "C1",
            examBadge = "Goethe C1 / TestDaF",
            syllabusDomain = "C1 TestDaF • Data/Graph Analysis & Participial Adjectives",
            title = "Unit 14 • TestDaF Graph Analysis & Participial Attributes",
            subtitle = "Describing statistics (steigen/sinken/verzeichnen), Partizip I/II & passive substitutes",
            certificationGoal = "Ace TestDaF Schriftlicher & Mündlicher Ausdruck Graph Descriptions (TDN 5)",
            canDoOutcomes = listOf(
                "Describe charts, trends, and percentages precisely using TestDaF statistical verbs",
                "Use Partizip I (ongoing) and Partizip II (completed) cleanly as adjectives",
                "Replace heavy passive clauses with sleek C1 passive substitutes ('lässt sich + inf.', '-bar')"
            ),
            xpReward = 180L,
            examBlueprint = CurriculumBuilders.goetheC1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. TestDaF Graph & Trend Vocabulary",
                    syllabusTag = "TESTDAF • GRAFIKBESCHREIBUNG",
                    conceptExplanation = "Every TestDaF Writing and Speaking exam includes a chart or table! Follow the 3-step formula: 1) Source & topic ('Die Grafik gibt Aufschluss über...'), 2) Key trends ('verzeichnen / ansteigen / zurückgehen'), 3) Extreme values ('den Spitzenplatz einnehmen').",
                    tableHeaders = listOf("Trend Direction", "C1 / TestDaF Expression", "Usage Example"),
                    tableRows = listOf(
                        ConceptTableRow("Intro", "gibt Aufschluss über", "Die Grafik gibt Aufschluss über Studierendenzahlen."),
                        ConceptTableRow("Rising ↑", "einen Anstieg verzeichnen", "Die Zahl verzeichnet einen deutlichen Anstieg."),
                        ConceptTableRow("Falling ↓", "kontinuierlich zurückgehen", "Der Anteil ging um zwölf Prozent zurück."),
                        ConceptTableRow("Stable →", "auf konstantem Niveau bleiben", "Die Quote blieb auf konstantem Niveau.")
                    ),
                    workedExamples = listOf(
                        "Die vorliegende Grafik gibt Aufschluss über die Entwicklung der Studienabschlüsse." to "The present graph provides insight into the trend in university degrees.",
                        "Zwischen 2018 und 2024 verzeichnete der Bereich einen Anstieg um 30 Prozent." to "Between 2018 and 2024 the sector recorded a 30 percent increase."
                    ),
                    commonMistake = "Die Grafik zeigt, dass die Zahlen gehen hoch (too informal for TestDaF!)",
                    examCorrectForm = "Die Grafik verdeutlicht, dass die Zahlen signifikant ansteigen",
                    checkQuestion = "Which phrase formally introduces a TestDaF chart?",
                    checkOptions = listOf("Die vorliegende Grafik gibt Aufschluss über...", "Das Bild hier hat Linien für...", "Hier sehen wir ein paar Zahlen.", "Ich male eine Grafik."),
                    checkCorrectIndex = 0,
                    checkFeedback = "TDN 5 level! 'gibt Aufschluss über' + Accusative is a classic TestDaF opener."
                ),
                TeachingSlide(
                    title = "2. Passive Substitutes (Passiversatzformen)",
                    syllabusTag = "GOETHE C1 • STYLISTIC VARIETY",
                    conceptExplanation = "Instead of repeating 'kann ... werden' five times, C1 writers use sleek passive substitutes: 'sich lassen + infinitive', 'sein + zu + infinitive', and adjectives ending in '-bar/-lich'.",
                    tableHeaders = listOf("Standard Passive", "C1 Passive Substitute", "Meaning"),
                    tableRows = listOf(
                        ConceptTableRow("kann gelöst werden", "lässt sich lösen", "can be solved"),
                        ConceptTableRow("kann beobachtet werden", "lässt sich beobachten", "can be observed"),
                        ConceptTableRow("muss gelöst werden", "ist zu lösen", "must be solved"),
                        ConceptTableRow("kann umgesetzt werden", "ist umsetzbar", "is feasible/implementable")
                    ),
                    workedExamples = listOf(
                        "Anhand der Daten lässt sich ein klarer Trend beobachten." to "Based on the data, a clear trend can be observed.",
                        "Diese Forderung ist kaum umsetzbar." to "This demand is barely feasible."
                    ),
                    commonMistake = "Repeating 'kann gemacht werden' in every sentence",
                    examCorrectForm = "Alternate 'lässt sich + Infinitiv', 'ist zu + Infinitiv', and '-bar' adjectives",
                    checkQuestion = "Rewrite 'Das Problem kann leicht gelöst werden' using a C1 passive substitute:",
                    checkOptions = listOf("Das Problem lässt sich leicht lösen.", "Das Problem löst sich leicht werden.", "Das Problem hat leicht lösen.", "Das Problem wird sich lösen."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Super clean! 'lässt sich + infinitive' directly replaces 'kann + Partizip II + werden'."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Partizip I vs Partizip II", "Partizip I (stem + -d: 'steigende Kosten') = active/ongoing; Partizip II ('gelöste Aufgaben') = passive/completed.", "Die steigende Nachfrage erfordert Innovation.", "The rising demand requires innovation."),
                GrammarRuleNote("sein + zu + Infinitiv", "Expresses obligation or possibility without 'müssen/können + werden'.", "Dieser Aspekt ist dringend zu klären.", "This aspect urgently needs to be clarified.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_c1_data", "C1", "TestDaF / C1", 145L, "Graph Analysis & Participles"),
            flashcards = listOf(
                FlashcardItem("dec6", "Aufschluss geben über", "to provide insight into", "OWF-shloos GAY-ben", "C1", "Academic Phrase", "Die Tabelle gibt Aufschluss über die Einkommensverteilung.", "The table provides insight into income distribution.", "Top TestDaF Grafikbeschreibung opener."),
                FlashcardItem("dec7", "verzeichnen", "to record / register (data)", "fer-TSYKH-nen", "C1", "Verb", "Der Sektor verzeichnet ein stetiges Wachstum.", "The sector records steady growth.", "Replaces basic 'haben' in statistical summaries."),
                FlashcardItem("dec8", "lässt sich beobachten", "can be observed", "lest zikh beh-OH-bahkh-ten", "C1", "Passive Sub.", "Ein deutlicher Rückgang lässt sich beobachten.", "A clear decline can be observed.", "C1 passive substitute for 'kann beobachtet werden'."),
                FlashcardItem("dec9", "umsetzbar", "feasible / implementable", "OOM-zets-bahr", "C1", "Adjective", "Der Vorschlag ist finanziell kaum umsetzbar.", "The proposal is barely feasible financially.", "'-bar' adjectives cleanly replace 'kann ... werden'.")
            ),
            quizQuestions = listOf(
                QuizQuestion("decq3", "Which C1 sentence means 'This trend can be clearly observed'?", "Passiversatzform", listOf("Dieser Trend lässt sich deutlich beobachten.", "Dieser Trend beobachten lässt sich.", "Dieser Trend ist beobachtet haben.", "Dieser Trend muss sich nicht."), 0, "'sich lassen + infinitive' replaces 'kann + Partizip II + werden'.", "C1"),
                QuizQuestion("decq4", "Choose the Partizip I (ongoing active) adjective for 'rising numbers':", "Die ___ Zahlen...", listOf("steigenden", "gestiegenen", "steigen", "steigt"), 0, "Partizip I adds '-d' + adjective ending ('steigend' -> 'steigenden').", "C1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("decs2", "A clear trend can be observed here.", listOf("Hier", "lässt", "sich", "ein", "klarer", "Trend", "beobachten"), listOf("werden", "kann"), "C1")
            ),
            speakingPhrases = listOf(
                "Die vorliegende Grafik gibt Aufschluss über den Anstieg der Studierendenzahlen" to "The present graph provides insight into the rise in student numbers",
                "Anhand dieser Daten lässt sich ein klarer Trend beobachten" to "Based on this data a clear trend can be observed"
            ),
            listeningPrompts = listOf(
                ListeningItem("decl2", "Anhand der aktuellen Hochschulstatistik lässt sich beobachten, dass die Einschreibungen in MINT-Fächern einen Anstieg um achtzehn Prozent verzeichnen.", "What trend does the university statistic show?", listOf("STEM enrollments rose by 18 percent", "STEM enrollments dropped by 18 percent", "Universities closed STEM departments", "No data was collected"), 0, "Based on current university statistics it can be observed that STEM enrollments recorded an 18 percent increase.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "TestDaF • Leseverstehen (Statistical Brief)",
                passageTitle = "Entwicklung erneuerbarer Energien 2015–2025",
                passageText = "Die Statistik gibt Aufschluss über den Strommix: Während der Kohleanteil kontinuierlich zurückging, verzeichnete die Windkraft einen Zuwachs um über 40 Prozent. Dennoch ist die Speicherfrage weiterhin zu lösen.",
                question = "What challenge remains unresolved according to the brief?",
                options = listOf("The energy storage issue still needs to be solved", "Wind power fell by 40 percent", "Coal usage doubled", "Statistics are unavailable"),
                correctIndex = 0,
                explanation = "'ist die Speicherfrage weiterhin zu lösen' ('sein + zu + Infinitiv') = the storage issue still must be solved."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "TestDaF • Grafikbeschreibung Mini-Task",
                scenarioPrompt = "Summarize a fictional chart showing remote-work adoption rising from 12% (2019) to 38% (2025).",
                requiredPoints = listOf("Introduce the chart ('Die Grafik gibt Aufschluss über...')", "State the trend ('verzeichnete einen Anstieg')", "Add one passive substitute ('lässt sich beobachten' or 'ist zu beachten')"),
                modelAnswer = "Die vorliegende Grafik gibt Aufschluss über die Verbreitung von Homeoffice zwischen 2019 und 2025. Im genannten Zeitraum verzeichnete der Anteil einen deutlichen Anstieg von 12 auf 38 Prozent. Anhand der Daten lässt sich ein nachhaltiger Strukturwandel beobachten.",
                wordTarget = "40–55 words"
            )
        ),

        // ==================== C1 UNIT 15: SCIENTIFIC ARGUMENTATION ====================
        CefrUnit(
            id = "de_c1_research",
            unitNumber = 15,
            courseId = "german",
            cefrLevel = "C1",
            examBadge = "Goethe C1 / TestDaF",
            syllabusDomain = "C1 Capstone • Scientific Hedging & Critical Synthesis",
            title = "Unit 15 • Scientific Argumentation & Seminar Debate",
            subtitle = "Hedging claims, counter-argument refutation & university lecture comprehension",
            certificationGoal = "Master Goethe C1 Sprechen & TestDaF academic argumentation",
            canDoOutcomes = listOf(
                "Hedge scientific findings objectively ('es lässt sich festhalten', 'demgegenüber steht')",
                "Refute counter-arguments diplomatically in C1 oral defenses",
                "Extract subtle academic stances from rapid C1 university lectures"
            ),
            xpReward = 185L,
            examBlueprint = CurriculumBuilders.goetheC1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Scientific Hedging & Counter-Argumentation",
                    syllabusTag = "GOETHE C1 • CRITICAL SYNTHESIS",
                    conceptExplanation = "At C1, black-and-white claims lose points. Academic German hedges conclusions carefully and weighs counter-arguments explicitly before refuting them with precision connectors.",
                    tableHeaders = listOf("Rhetorical Move", "C1 Expression", "Meaning"),
                    tableRows = listOf(
                        ConceptTableRow("Concede", "Es ist unbestritten, dass...", "It is indisputable that..."),
                        ConceptTableRow("Pivot", "Demgegenüber steht jedoch...", "Opposing this, however, stands..."),
                        ConceptTableRow("Synthesize", "Zusammenfassend lässt sich festhalten...", "In summary, it can be stated..."),
                        ConceptTableRow("Question", "Es stellt sich die Frage, inwiefern...", "The question arises to what extent...")
                    ),
                    workedExamples = listOf(
                        "Es stellt sich die Frage, inwiefern diese Studie übertragbar ist." to "The question arises to what extent this study is transferable.",
                        "Demgegenüber steht jedoch der hohe finanzielle Aufwand." to "Opposing this, however, stands the high financial cost."
                    ),
                    commonMistake = "Writing 'Das ist 100% falsch!' in an academic debate",
                    examCorrectForm = "'Dieser Sichtweise lässt sich entgegenhalten, dass...' (objective refutation!)",
                    checkQuestion = "Which connector asks 'to what extent' in C1 academic prose?",
                    checkOptions = listOf("inwiefern", "warum nicht", "wohin", "wann"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Exact! 'inwiefern' introduces nuanced C1 indirect questions (verb at the end!)."
                ),
                TeachingSlide(
                    title = "2. Mastering the C1 Seminar Presentation",
                    syllabusTag = "GOETHE C1 • SPRECHEN TEIL 1",
                    conceptExplanation = "In Goethe C1 Sprechen, you synthesize a complex issue, evaluate competing hypotheses, and handle spontaneous critical follow-up questions without losing fluency.",
                    tableHeaders = listOf("Stage", "Key Phrase", "Examiner Criterion"),
                    tableRows = listOf(
                        ConceptTableRow("Problem", "Im Mittelpunkt der Debatte steht...", "Clear framing"),
                        ConceptTableRow("Evidence", "Aktuelle Studien belegen, dass...", "Objective support"),
                        ConceptTableRow("Refutation", "Gegen dieses Argument spricht...", "Critical depth"),
                        ConceptTableRow("Verdict", "Unter Abwägung aller Aspekte...", "Executive synthesis")
                    ),
                    workedExamples = listOf(
                        "Unter Abwägung aller Aspekte überwiegen die langfristigen Chancen." to "Weighing all aspects, the long-term opportunities prevail.",
                        "Gegen dieses Argument spricht die mangelnde Skalierbarkeit." to "Speaking against this argument is the lack of scalability."
                    ),
                    commonMistake = "Listing points with 'Erstens, zweitens, drittens' without weighing them",
                    examCorrectForm = "Weigh arguments explicitly with 'überwiegen' (outweigh) and 'Abwägung' (weighing)",
                    checkQuestion = "What does 'überwiegen' mean in 'Die Vorteile überwiegen deutlich'?",
                    checkOptions = listOf("To outweigh / prevail", "To disappear", "To postpone", "To misunderstand"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Yes! 'überwiegen' is an indispensable C1 evaluative verb."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Indirect Question 'inwiefern'", "'inwiefern' functions as a subordinator and sends the conjugated verb to the very end.", "Es bleibt offen, inwiefern sich das Konzept bewährt.", "It remains open to what extent the concept proves itself."),
                GrammarRuleNote("Evaluating With 'überwiegen'", "Use 'überwiegen' to weigh pros against cons concisely.", "Letztlich überwiegen die gesellschaftlichen Vorteile.", "Ultimately, the societal advantages prevail.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_c1_research", "C1", "Goethe C1", 150L, "Scientific Argumentation"),
            flashcards = listOf(
                FlashcardItem("der1", "inwiefern", "to what extent", "in-VEE-fehrn", "C1", "Conjunction", "Es fragt sich, inwiefern dies nachhaltig ist.", "One wonders to what extent this is sustainable.", "Sends the conjugated verb to the end."),
                FlashcardItem("der2", "demgegenüber", "in contrast / opposing this", "daym-gay-gen-OO-ber", "C1", "Adverb", "Demgegenüber steht ein erhebliches Risiko.", "Opposing this stands a considerable risk.", "High-register B2/C1 argumentative pivot."),
                FlashcardItem("der3", "überwiegen", "to outweigh / prevail", "oo-ber-VEE-gen", "C1", "Verb", "Nach sorgfältiger Prüfung überwiegen die Chancen.", "After careful review, the opportunities prevail.", "Essential for C1 conclusions."),
                FlashcardItem("der4", "belegen", "to substantiate / prove", "beh-LAY-gen", "C1", "Verb", "Empirische Daten belegen diese Hypothese.", "Empirical data substantiate this hypothesis.", "Academic upgrade for 'zeigen'.")
            ),
            quizQuestions = listOf(
                QuizQuestion("derq1", "Complete the indirect question with verb-final order:", "Es ist unklar, inwiefern diese Methode ___.", listOf("funktioniert", "funktionieren", "funktioniert hat nicht", "hat"), 0, "'inwiefern' sends the conjugated verb 'funktioniert' to the final position.", "C1"),
                QuizQuestion("derq2", "Which verb formally means 'to substantiate with evidence'?", "Neue Studien ___ diesen Zusammenhang.", listOf("belegen", "essen", "kaufen", "warten"), 0, "'belegen' is the standard German academic verb for backing up a claim with data.", "C1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("ders1", "Empirical data substantiate this hypothesis.", listOf("Empirische", "Daten", "belegen", "diese", "Hypothese"), listOf("weil", "gestern"), "C1")
            ),
            speakingPhrases = listOf(
                "Unter Abwägung aller Aspekte überwiegen die langfristigen Chancen" to "Weighing all aspects the long-term opportunities prevail",
                "Es stellt sich die Frage inwiefern diese Studie übertragbar ist" to "The question arises to what extent this study is transferable"
            ),
            listeningPrompts = listOf(
                ListeningItem("derl1", "Es ist unbestritten, dass automatisierte Systeme Fehler reduzieren. Demgegenüber steht jedoch die Frage, inwiefern menschliche Kontrolle unverzichtbar bleibt.", "What tension does the lecturer highlight?", listOf("Automated systems cut errors, yet human oversight remains a key question", "Automated systems never work", "Human oversight is completely obsolete", "The lecture is about weather"), 0, "It is indisputable that automated systems reduce errors. Opposing this, however, stands the question to what extent human oversight remains indispensable.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe C1 • Lesen Teil 3 (Academic Critique)",
                passageTitle = "Grenzen quantitativer Bildungsstudien",
                passageText = "Empirische Vergleichsstudien belegen zwar messbare Leistungsunterschiede zwischen Schulformen. Demgegenüber lässt sich einwenden, dass soziale Kompetenzen und Kreativität kaum in Zahlen abbildbar sind.",
                question = "What limitation of quantitative education studies does the author point out?",
                options = listOf("Social skills and creativity can barely be captured in numbers", "They have too many qualitative interviews", "School types show zero measurable differences", "They cost nothing to run"),
                correctIndex = 0,
                explanation = "'dass soziale Kompetenzen und Kreativität kaum in Zahlen abbildbar sind'."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe C1 • Critical Synthesis Mini-Essay",
                scenarioPrompt = "Weigh standardized testing vs project-based assessment in 3–4 C1 sentences.",
                requiredPoints = listOf("Concede one point ('Es ist unbestritten, dass...')", "Pivot ('Demgegenüber steht...')", "Deliver a balanced verdict ('Unter Abwägung aller Aspekte...')"),
                modelAnswer = "Es ist unbestritten, dass standardisierte Prüfungen objektive Vergleichbarkeit belegen. Demgegenüber steht jedoch die Kritik, inwiefern sie komplexe Problemlösung abbilden. Unter Abwägung aller Aspekte überwiegen die Vorteile einer kombinierten Bewertung.",
                wordTarget = "40–55 words"
            )
        ),

        // ==================== C2 UNIT 16: KONJUNKTIV I & JOURNALISM ====================
        CefrUnit(
            id = "de_c2_gds",
            unitNumber = 16,
            courseId = "german",
            cefrLevel = "C2",
            examBadge = "Goethe C2 (GDS)",
            syllabusDomain = "C2 Journalism • Konjunktiv I Indirect Speech",
            title = "Unit 16 • Konjunktiv I Indirect Speech & Editorial Precision",
            subtitle = "Objective reporting (sei/habe/werde), distancing verbs & GDS journalistic prose",
            certificationGoal = "Pass Goethe-Zertifikat C2 (GDS) Lesen & Schreiben indirect reporting",
            canDoOutcomes = listOf(
                "Form Konjunktiv I (sei, habe, werde, komme) effortlessly for neutral indirect speech",
                "Apply the Ersatzregel (switching to Konjunktiv II when K-I matches Indicative)",
                "Distinguish objective reporting from personal endorsement in C2 press analysis"
            ),
            xpReward = 210L,
            examBlueprint = CurriculumBuilders.goetheC2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Konjunktiv I: Neutral Journalistic Distance",
                    syllabusTag = "GOETHE C2 GDS • INDIRECT SPEECH",
                    conceptExplanation = "At C2, reporting someone's claim in the normal indicative sounds like you agree with it! German journalism and academia require Konjunktiv I (stem + -e) to remain strictly neutral. 'sein' is completely unique: er/sie/es SEI.",
                    tableHeaders = listOf("Infinitive", "Indicative (3rd sg)", "Konjunktiv I (3rd sg)"),
                    tableRows = listOf(
                        ConceptTableRow("sein", "ist", "sei ★"),
                        ConceptTableRow("haben", "hat", "habe"),
                        ConceptTableRow("werden", "wird", "werde"),
                        ConceptTableRow("können / müssen", "kann / muss", "könne / müsse")
                    ),
                    workedExamples = listOf(
                        "Die Studie legt nahe, dass die Reform unausweichlich sei." to "The study suggests that the reform is inevitable (reported).",
                        "Die Ministerin betonte, man müsse rasch handeln." to "The minister stressed that one must act swiftly."
                    ),
                    commonMistake = "Using 'ist' when summarizing controversial claims in C2 Schreiben",
                    examCorrectForm = "Use 'sei / habe / könne' to mark objective distance",
                    checkQuestion = "What is the 3rd-person singular Konjunktiv I form of 'sein'?",
                    checkOptions = listOf("sei", "ist", "war", "sein"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Spot on! 'sei' (never 'seie') is the hallmark of C2 indirect speech."
                ),
                TeachingSlide(
                    title = "2. The Ersatzregel (Fallback to Konjunktiv II)",
                    syllabusTag = "GOETHE C2 GDS • PRECISION RULE",
                    conceptExplanation = "What if the Konjunktiv I form looks IDENTICAL to normal Present Indicative (especially plural 'sie haben' vs 'sie haben')? Apply the C2 Ersatzregel: automatically switch to Konjunktiv II ('sie hätten', 'sie kämen') so the reader STILL knows it is reported speech!",
                    tableHeaders = listOf("Subject + Verb", "Konj. I (= Ind.?)", "C2 Ersatzregel Form"),
                    tableRows = listOf(
                        ConceptTableRow("sie (pl) + haben", "haben (= Ind.!)", "sie hätten"),
                        ConceptTableRow("sie (pl) + kommen", "kommen (= Ind.!)", "sie kämen"),
                        ConceptTableRow("sie (pl) + sein", "seien (distinct!)", "sie seien (keep K-I!)")
                    ),
                    workedExamples = listOf(
                        "Die Autoren erklärten, sie hätten neue Beweise gefunden." to "The authors stated they had found new evidence.",
                        "Kritiker meinen, die Risiken seien unterschätzt worden." to "Critics opine that the risks were underestimated."
                    ),
                    commonMistake = "Writing 'Sie sagten, sie haben keine Zeit' (indistinguishable from indicative!)",
                    examCorrectForm = "'Sie sagten, sie hätten keine Zeit' (Ersatzregel -> Konjunktiv II!)",
                    checkQuestion = "Apply the Ersatzregel: 'Die Forscher betonen, sie ___ (haben) den Effekt geprüft.'",
                    checkOptions = listOf("hätten", "haben", "habt", "hat"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Master-level German! Because 'sie haben' matches Indicative, C2 switches to 'sie hätten'."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Konjunktiv I for Objective Indirect Speech", "Use sei, habe, werde, komme to report claims neutrally without endorsing them.", "Die Studie legt nahe, dass die Reform unausweichlich sei.", "The study suggests that the reform is inevitable (reported)."),
                GrammarRuleNote("Reporting Without 'dass'", "Omitting 'dass' keeps Verb-Second order with Konjunktiv I — even sleeker at C2!", "Er behauptet, die Lage sei stabil.", "He claims the situation is stable.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_c2_gds", "C2", "Goethe C2 GDS", 170L, "Konjunktiv I & Journalism"),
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
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe C2 GDS • Lesen Teil 1 (Editorial Analysis)",
                passageTitle = "Strukturwandel im Feuilleton",
                passageText = "Die Kommission betont, ein nachhaltiger Umbau sei ohne vorübergehende Reibungsverluste nicht zu haben; diese müsse man indes in Kauf nehmen, wolle man die Wettbewerbsfähigkeit dauerhaft sichern.",
                question = "Why does the author use 'sei' and 'müsse' in this sentence?",
                options = listOf("To report the commission's stance neutrally using Konjunktiv I", "To express a personal wish from the past", "Because it is an imperative command", "Because it is an informal dialogue"),
                correctIndex = 0,
                explanation = "Konjunktiv I ('sei', 'müsse') signals neutral reporting of the commission's viewpoint."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe C2 GDS • Indirect Reporting Paragraph",
                scenarioPrompt = "Neutrally summarize an economist's claim that AI transformation is inevitable and short-term friction must be accepted.",
                requiredPoints = listOf("Use Konjunktiv I ('sei / müsse')", "Include a reporting verb ('nahelegen / betonen')", "Use 'in Kauf nehmen' accurately"),
                modelAnswer = "Der Ökonom legt nahe, dass der technologische Wandel langfristig unausweichlich sei. Zwar bringe die Umstellung Übergangshürden mit sich, doch müsse man diese zugunsten dauerhafter Innovationskraft in Kauf nehmen.",
                wordTarget = "35–50 words"
            )
        ),

        // ==================== C2 UNIT 17: EXTENDED PARTICIPLES & IDIOMS ====================
        CefrUnit(
            id = "de_c2_idioms",
            unitNumber = 17,
            courseId = "german",
            cefrLevel = "C2",
            examBadge = "Goethe C2 (GDS)",
            syllabusDomain = "C2 Stylistics • Extended Participial Attributes & Idiomatic Nuance",
            title = "Unit 17 • Extended Participles, Idioms & Implicit Irony",
            subtitle = "Pre-nominal participial clauses, subtle register shifts & literary decoding",
            certificationGoal = "Decode dense Goethe C2 GDS literature & academic prose effortlessly",
            canDoOutcomes = listOf(
                "Read and construct extended participial attributes before nouns",
                "Decode irony, understatement, and native idiomatic expressions",
                "Condense verbose relative clauses into razor-sharp C2 noun phrases"
            ),
            xpReward = 220L,
            examBlueprint = CurriculumBuilders.goetheC2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Extended Participial Attributes (Erweiterte Partizipialattribute)",
                    syllabusTag = "GOETHE C2 GDS • HIGH-DENSITY SYNTAX",
                    conceptExplanation = "A hallmark of C2 German is packing an entire relative clause BETWEEN the article and the noun! To read one quickly, jump from the article straight to the final noun, then read the participle right before it.",
                    tableHeaders = listOf("Relative Clause", "C2 Extended Participle", "Structure"),
                    tableRows = listOf(
                        ConceptTableRow("die Maßnahme, die seit Jahren diskutiert wird", "die seit Jahren kontrovers diskutierte Maßnahme", "Art + Modifiers + Part. II + Noun"),
                        ConceptTableRow("der Text, der den Leser zum Nachdenken anregt", "der zum Nachdenken anregende Text", "Art + Modifiers + Part. I + Noun"),
                        ConceptTableRow("das Ziel, das kaum zu erreichen ist", "das kaum zu erreichende Ziel", "Gerundivum (zu + Part. I)")
                    ),
                    workedExamples = listOf(
                        "Die seit Jahren kontrovers diskutierte Maßnahme tritt heute in Kraft." to "The measure controversially debated for years takes effect today.",
                        "Das kaum zu überschätzende Potenzial liegt in der Grundlagenforschung." to "The potential that can hardly be overestimated lies in basic research."
                    ),
                    commonMistake = "Losing track of the noun's gender agreement across a long participial phrase",
                    examCorrectForm = "Check the noun at the end ('die Maßnahme') to lock the article & participle ending ('-e')",
                    checkQuestion = "What does the Gerundivum 'ein nicht zu unterschätzender Faktor' mean?",
                    checkOptions = listOf("A factor that must not be underestimated", "A factor that was already forgotten", "A factor that underestimates others", "A minor trivial detail"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Brilliant! 'zu + Partizip I' (Gerundivum) carries passive necessity/possibility ('that cannot/must not be...')."
                ),
                TeachingSlide(
                    title = "2. C2 Idioms & Reading Between the Lines",
                    syllabusTag = "GOETHE C2 GDS • PRAGMATIC SUBTEXT",
                    conceptExplanation = "Goethe C2 Lesen & Hören test implicit irony, skepticism, and idiomatic metaphors — where the literal words are NOT the real meaning.",
                    tableHeaders = listOf("C2 Idiom", "Literal Image", "True Figurative Meaning"),
                    tableRows = listOf(
                        ConceptTableRow("auf der Hand liegen", "to lie on the hand", "to be completely obvious"),
                        ConceptTableRow("den Rahmen sprengen", "to blow up the frame", "to exceed the scope/budget"),
                        ConceptTableRow("ins Gewicht fallen", "to fall into the weight", "to carry real weight / matter"),
                        ConceptTableRow("zu kurz greifen", "to reach too short", "to fall short / oversimplify")
                    ),
                    workedExamples = listOf(
                        "Diese Erklärung greift angesichts der Komplexität deutlich zu kurz." to "This explanation clearly falls short given the complexity.",
                        "Eine vollständige Aufzählung würde hier den Rahmen sprengen." to "A complete enumeration would exceed the scope here."
                    ),
                    commonMistake = "Translating 'zu kurz greifen' literally as 'grabbing something short'",
                    examCorrectForm = "'zu kurz greifen' = an argument is too superficial or misses key factors",
                    checkQuestion = "What does a critic mean by 'Dieser Ansatz greift zu kurz'?",
                    checkOptions = listOf("The approach oversimplifies and fails to address the full issue", "The approach is physically too short", "The approach is the best possible solution", "The approach took too long"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Precision C2 comprehension! 'zu kurz greifen' is a classic editorial critique."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Gerundivum (zu + Partizip I)", "Combines 'zu' + Partizip I before a noun to express 'must/can be done'.", "Eine nicht zu vernachlässigende Rolle spielt das Vertrauen.", "Trust plays a role that cannot be neglected."),
                GrammarRuleNote("High-Register Idioms", "Use 'auf der Hand liegen' and 'den Rahmen sprengen' naturally in C2 oral monologues.", "Die Folgen liegen auf der Hand.", "The consequences are obvious.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_c2_idioms", "C2", "Goethe C2 GDS", 175L, "Extended Participles & Idioms"),
            flashcards = listOf(
                FlashcardItem("dei1", "zu kurz greifen", "to fall short / oversimplify", "tsoo koorts GRY-fen", "C2", "Idiom", "Eine rein technische Lösung greift hier zu kurz.", "A purely technical solution falls short here.", "Frequent in C2 essays and literary reviews."),
                FlashcardItem("dei2", "den Rahmen sprengen", "to exceed the scope", "dayn RAH-men SHPRENG-en", "C2", "Idiom", "Alle Details aufzuführen würde den Rahmen sprengen.", "Listing all details would exceed the scope.", "Polished transition in C2 oral presentations."),
                FlashcardItem("dei3", "auf der Hand liegen", "to be obvious", "owf dehr hahnt LEE-gen", "C2", "Idiom", "Die Vorteile dieses Modells liegen auf der Hand.", "The advantages of this model are obvious.", "Refined alternative to 'klar sein'."),
                FlashcardItem("dei4", "nicht zu unterschätzen", "not to be underestimated", "nikht tsoo oon-ter-SHET-sen", "C2", "Gerundivum", "Ein nicht zu unterschätzender Aspekt ist die Motivation.", "An aspect not to be underestimated is motivation.", "Classic C2 pre-nominal Gerundivum.")
            ),
            quizQuestions = listOf(
                QuizQuestion("deiq1", "What does 'Eine detaillierte Analyse würde den Rahmen sprengen' mean?", "C2 Idiom", listOf("A detailed analysis would go beyond the scope of this talk", "The picture frame is broken", "Analysis is forbidden", "It is too short"), 0, "'den Rahmen sprengen' idiomatically means exceeding time/space/scope limits.", "C2"),
                QuizQuestion("deiq2", "Identify the Gerundivum meaning 'a question that must be clarified':", "Eine dringend ___ Frage", listOf("zu klärende", "geklärte", "klären", "geklärt"), 0, "Gerundivum = zu + Partizip I ('zu klärend-') + adjective ending '-e'.", "C2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("deis1", "A purely technical solution falls short here.", listOf("Eine", "rein", "technische", "Lösung", "greift", "hier", "zu", "kurz"), listOf("lang", "sprengt"), "C2")
            ),
            speakingPhrases = listOf(
                "Eine rein technische Lösung greift angesichts der Komplexität zu kurz" to "A purely technical solution falls short given the complexity",
                "Alle Einzelheiten zu nennen würde den Rahmen sprengen" to "Naming all details would exceed the scope"
            ),
            listeningPrompts = listOf(
                ListeningItem("deil1", "Die seit Monaten kontrovers diskutierte Reform mag zwar gut gemeint sein, doch greift sie nach Ansicht vieler Fachleute deutlich zu kurz.", "What is the experts' verdict on the reform?", listOf("Well-intentioned, yet it clearly falls short", "Completely perfect and uncontroversial", "Never discussed before", "Too expensive only for tourists"), 0, "The reform debated controversially for months may be well-intentioned, yet in many experts' view it clearly falls short.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe C2 GDS • Lesen Teil 2 (Literary/Cultural Essay)",
                passageTitle = "Beschleunigung und Aufmerksamkeit",
                passageText = "Die kaum zu überschätzende Wirkung ständiger Erreichbarkeit liegt auf der Hand. Wer jedoch lediglich individuelle Disziplin fordert, greift zu kurz, da strukturelle Arbeitskulturen ebenso ins Gewicht fallen.",
                question = "Why does calling only for individual discipline fall short?",
                options = listOf("Because structural workplace cultures carry equal weight", "Because no one owns a smartphone", "Because discipline is impossible", "Because the effect is negligible"),
                correctIndex = 0,
                explanation = "'da strukturelle Arbeitskulturen ebenso ins Gewicht fallen' = structural work cultures matter just as much."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe C2 GDS • Stylistic Transformation Task",
                scenarioPrompt = "Write 2–3 C2 sentences evaluating digital constant availability using an extended participle and an idiom.",
                requiredPoints = listOf("Use one extended participle or Gerundivum ('nicht zu unterschätzend-')", "Include 'zu kurz greifen' or 'auf der Hand liegen'", "Keep crisp, authoritative editorial register"),
                modelAnswer = "Die nicht zu unterschätzenden Folgen ständiger Erreichbarkeit liegen auf der Hand. Eine rein auf individuelle Selbstkontrolle setzende Antwort greift jedoch zu kurz, da unternehmerische Erwartungen maßgeblich ins Gewicht fallen.",
                wordTarget = "30–45 words"
            )
        ),

        // ==================== C2 UNIT 18: EXECUTIVE GDS RHETORIC CAPSTONE ====================
        CefrUnit(
            id = "de_c2_mastery",
            unitNumber = 18,
            courseId = "german",
            cefrLevel = "C2",
            examBadge = "Goethe C2 (GDS)",
            syllabusDomain = "C2 Capstone • Full GDS Executive Rhetoric & Synthesis",
            title = "Unit 18 • Executive Rhetoric & Full GDS Defense",
            subtitle = "Synthesizing conflicting sources, live jury rebuttal & flawless C2 register control",
            certificationGoal = "Achieve full Goethe-Zertifikat C2: Großes Deutsches Sprachdiplom mastery",
            canDoOutcomes = listOf(
                "Deliver an impromptu 5-minute C2 speech with executive poise and rhetorical cohesion",
                "Pivot smoothly across diplomatic rebuttal, academic synthesis, and journalistic irony",
                "Pass a full-spectrum Goethe C2 GDS simulation across all four modules"
            ),
            xpReward = 250L,
            examBlueprint = CurriculumBuilders.goetheC2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Executive Rebuttal & Oral Jury Defense",
                    syllabusTag = "GOETHE C2 GDS • SPRECHEN TEIL 2 DEBATE",
                    conceptExplanation = "In Goethe C2 Sprechen Teil 2, examiners actively challenge your thesis! Top-scoring candidates never get defensive — they absorb the objection gracefully, reframe the premise, and pivot back with surgical clarity.",
                    tableHeaders = listOf("Debate Move", "C2 Executive Phrase", "Effect"),
                    tableRows = listOf(
                        ConceptTableRow("Absorb", "Das ist ein bedenkenswerter Einwand, allerdings...", "Shows poise & active listening"),
                        ConceptTableRow("Reframe", "Man muss hier sauber trennen zwischen X und Y.", "Takes intellectual leadership"),
                        ConceptTableRow("Sharpen", "Im Kern geht es weniger um X als vielmehr um Y.", "C2 correlative precision"),
                        ConceptTableRow("Conclude", "Unter dem Strich bleibt festzuhalten, dass...", "Authoritative synthesis")
                    ),
                    workedExamples = listOf(
                        "Im Kern geht es weniger um Verbote als vielmehr um nachhaltige Anreize." to "At its core, it is less about bans than about sustainable incentives.",
                        "Das ist ein bedenkenswerter Einwand, allerdings greift er im Langfristvergleich zu kurz." to "That is a thought-provoking objection; however, it falls short in long-term comparison."
                    ),
                    commonMistake = "Saying 'Nein, das stimmt nicht!' bluntly during the C2 debate",
                    examCorrectForm = "'Das ist ein bedenkenswerter Einwand, allerdings...'",
                    checkQuestion = "Which C2 structure sharpens a debate contrast ('less about X than about Y')?",
                    checkOptions = listOf("weniger um X als vielmehr um Y", "nicht X und Y", "weil X aber Y", "entweder X ohne Y"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Pure C2 rhetoric! 'weniger ... als vielmehr ...' commands the room."
                ),
                TeachingSlide(
                    title = "2. Mastering Full-Spectrum C2 Register Control",
                    syllabusTag = "GOETHE C2 GDS • FULL EXAM READINESS",
                    conceptExplanation = "Passing the Großes Deutsches Sprachdiplom means your German works seamlessly across all four modules: Lesen (80m), Hören (35m), Schreiben (80m), and Sprechen (15m) — uniting precision grammar, idiomatic richness, and effortless clarity.",
                    tableHeaders = listOf("GDS Module", "Core Skill Tested", "Winning Strategy"),
                    tableRows = listOf(
                        ConceptTableRow("Lesen (80m)", "Implicit attitude & dense prose", "Track modal particles & Konjunktiv I"),
                        ConceptTableRow("Hören (35m)", "Fast radio interviews & nuance", "Listen for tone pivots ('indes', 'freilich')"),
                        ConceptTableRow("Schreiben (80m)", "Reformulation + 350w essay", "Vary Nominalstil, K-I & idioms cleanly"),
                        ConceptTableRow("Sprechen (15m)", "5m speech + 5m live debate", "Reframe counter-arguments calmly")
                    ),
                    workedExamples = listOf(
                        "Man muss hier sauber trennen zwischen kurzfristiger Rhetorik und struktureller Wirkung." to "Here one must cleanly separate short-term rhetoric from structural impact.",
                        "Unter dem Strich bleibt festzuhalten, dass Vertrauen die entscheidende Ressource ist." to "On the bottom line, it remains to be noted that trust is the decisive resource."
                    ),
                    commonMistake = "Overcomplicating sentences until verb agreement breaks down",
                    examCorrectForm = "Alternate dense C2 clauses with punchy, crystal-clear anchor sentences",
                    checkQuestion = "What does the C2 discourse particle 'indes' signal in a fast radio interview?",
                    checkOptions = listOf("A subtle contrast ('however / meanwhile')", "Agreement ('yes indeed')", "A time in the distant future", "An apology"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Spot on! 'indes' (or 'hingegen') signals a high-register contrast pivot."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Correlative 'weniger ... als vielmehr'", "Reframes debates with razor-sharp precision.", "Es geht weniger um Tempo als vielmehr um Qualität.", "It is less about speed than about quality."),
                GrammarRuleNote("High-Register Contrast Pivots", "Recognize 'indes', 'freilich', and 'wenngleich' in C2 Lesen & Hören.", "Wenngleich Risiken bestehen, überwiegt der Nutzen.", "Although risks exist, the benefit prevails.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_c2_mastery", "C2", "Goethe C2 GDS", 190L, "Executive GDS Mastery"),
            flashcards = listOf(
                FlashcardItem("demx1", "als vielmehr", "rather / than rather", "ahls FEEL-mehr", "C2", "Correlative", "Es geht weniger um Kosten als vielmehr um Vertrauen.", "It is less about costs than about trust.", "Signature C2 reframing structure."),
                FlashcardItem("demx2", "bedenkenswert", "worth considering / thought-provoking", "beh-DENG-kens-vehrt", "C2", "Adjective", "Ihr Einwand ist durchaus bedenkenswert.", "Your objection is certainly worth considering.", "Diplomatic C2 debate opener."),
                FlashcardItem("demx3", "indes", "however / meanwhile (formal)", "in-DES", "C2", "Adverb", "Die Wirkung bleibt indes umstritten.", "The effect, however, remains contested.", "Frequent in C2 print journalism & radio."),
                FlashcardItem("demx4", "unter dem Strich", "on the bottom line / all in all", "OON-ter daym shtrikh", "C2", "Idiom", "Unter dem Strich überwiegen die strukturellen Gewinne.", "All in all, the structural gains prevail.", "Crisp, authoritative C2 speech conclusion.")
            ),
            quizQuestions = listOf(
                QuizQuestion("demxq1", "Complete the C2 reframing structure:", "Im Kern geht es weniger um Prestige ___ um Substanz.", listOf("als vielmehr", "sondern auch", "trotzdem", "obwohl"), 0, "'weniger um X als vielmehr um Y' is a hallmark C2 debate frame.", "C2"),
                QuizQuestion("demxq2", "In C2 journalism, what does 'indes' convey?", "Lexical Nuance", listOf("A refined contrast ('however / yet')", "A strong command", "A direct quote", "A synonym for 'never'"), 0, "'indes' marks an elevated contrast.", "C2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("demxs1", "At its core it is less about speed than about quality.", listOf("Im", "Kern", "geht", "es", "weniger", "um", "Tempo", "als", "vielmehr", "um", "Qualität"), listOf("obwohl", "und"), "C2")
            ),
            speakingPhrases = listOf(
                "Das ist ein bedenkenswerter Einwand allerdings müssen wir hier sauber trennen" to "That is a thought-provoking objection however we must separate cleanly here",
                "Im Kern geht es weniger um Verbote als vielmehr um nachhaltige Anreize" to "At its core it is less about bans than about sustainable incentives"
            ),
            listeningPrompts = listOf(
                ListeningItem("demxl1", "Ihr Einwand ist durchaus bedenkenswert; im Kern geht es bei dieser Reform indes weniger um kurzfristige Einsparungen als vielmehr um langfristige Resilienz.", "How does the speaker reframe the reform?", listOf("As focused on long-term resilience rather than short-term savings", "As purely about immediate cost cutting", "As an already failed policy", "As unrelated to economics"), 0, "Your objection is certainly worth considering; at its core, however, this reform is less about short-term savings than about long-term resilience.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe C2 GDS • Capstone Reading Synthesis",
                passageTitle = "Vertrauen in algorithmische Entscheidungen",
                passageText = "Wenngleich lernende Systeme beachtliche Effizienzgewinne erzielen, bleibt indes offen, wer im Schadensfall Verantwortung trägt. Im Kern geht es weniger um technische Perfektion als vielmehr um demokratische Nachvollziehbarkeit.",
                question = "What is the author's central thesis?",
                options = listOf("Democratic accountability matters even more than pure technical perfection", "Technical perfection eliminates all responsibility questions", "Learning systems have zero efficiency gains", "Algorithms should never be discussed publicly"),
                correctIndex = 0,
                explanation = "'Im Kern geht es weniger um technische Perfektion als vielmehr um demokratische Nachvollziehbarkeit.'"
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe C2 GDS • Executive Synthesis Capstone",
                scenarioPrompt = "Write a concise C2 closing statement defending human oversight in AI governance.",
                requiredPoints = listOf("Acknowledge a counter-argument ('bedenkenswerter Einwand')", "Reframe using 'weniger ... als vielmehr ...'", "Close authoritatively ('Unter dem Strich...')"),
                modelAnswer = "Die Effizienz automatisierter Verfahren ist ein bedenkenswerter Einwand; im Kern geht es indes weniger um reine Geschwindigkeit als vielmehr um gesellschaftliche Legitimität. Unter dem Strich bleibt festzuhalten, dass menschliche Verantwortung unverzichtbar sei.",
                wordTarget = "35–50 words"
            )
        )
    )
}
