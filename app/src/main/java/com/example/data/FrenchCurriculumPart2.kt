package com.example.data

internal object FrenchCurriculumPart2 {

    val units: List<CefrUnit> = listOf(
        // ==================== B2 UNIT 10: CONCESSION & FORMAL LETTERS ====================
        CefrUnit(
            id = "fr_b2_cert",
            unitNumber = 10,
            courseId = "french",
            cefrLevel = "B2",
            examBadge = "DELF B2",
            syllabusDomain = "B2 Persuasion • Concession (Bien que) & Lettre Formelle",
            title = "Unit 10 • Concession (Bien que) & Formal DELF B2 Letters",
            subtitle = "Mastering 'bien que + subjonctif', en revanche & civic formal letter structure",
            certificationGoal = "Pass DELF B2 Production Écrite (250-word Formal Letter to Mayor/Director)",
            canDoOutcomes = listOf(
                "Construct elegant concessions with 'bien que + subjonctif' and 'malgré + noun'",
                "Format a French formal letter with exact opening & closing formulas",
                "Argue persuasively for civic or workplace proposals"
            ),
            xpReward = 140L,
            examBlueprint = CurriculumBuilders.delfB2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Mastering Concession: bien que + Subjonctif",
                    syllabusTag = "DELF B2 • ARGUMENTATIVE NUANCE",
                    conceptExplanation = "At DELF B2, acknowledging the opposing side BEFORE defending your thesis proves intellectual maturity. Use 'bien que + Subjunctive' (before a clause) or 'malgré + Noun' (NEVER say 'malgré que'!).",
                    tableHeaders = listOf("Structure", "Followed By", "DELF B2 Example"),
                    tableRows = listOf(
                        ConceptTableRow("Bien que", "Clause in SUBJUNCTIVE", "Bien que cette mesure soit coûteuse, elle reste utile."),
                        ConceptTableRow("Malgré", "Noun phrase ONLY", "Malgré le coût initial, le projet est rentable."),
                        ConceptTableRow("En revanche", "Contrast pivot", "Les transports sont rapides ; en revanche, ils coûtent cher.")
                    ),
                    workedExamples = listOf(
                        "Bien que cette mesure soit coûteuse, elle reste utile." to "Although this measure is costly, it remains useful.",
                        "Nous visons une croissance durable." to "We aim for sustainable growth."
                    ),
                    commonMistake = "Bien que cette mesure est coûteuse (using Indicative after 'bien que'!)",
                    examCorrectForm = "Bien que cette mesure soit coûteuse ('bien que' ALWAYS takes Subjunctive!)",
                    checkQuestion = "Which mood ALWAYS follows 'bien que' in DELF B2 French?",
                    checkOptions = listOf("Subjunctive (soit / puisse / fasse)", "Future (sera)", "Infinitive (être)", "Imperative"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Exact! Pairing 'bien que' with clean Subjunctive is a guaranteed DELF B2 score booster."
                ),
                TeachingSlide(
                    title = "2. The Official DELF B2 Formal Letter (Lettre Formelle)",
                    syllabusTag = "DELF B2 • PRODUCTION ÉCRITE",
                    conceptExplanation = "DELF B2 Production Écrite frequently asks for a 250-word formal letter to a mayor ('Monsieur le Maire') or company director. Memorize the exact sociolinguistic frame!",
                    tableHeaders = listOf("Letter Part", "Required Formal French", "Role"),
                    tableRows = listOf(
                        ConceptTableRow("Salutation", "Madame, Monsieur, / Monsieur le Maire,", "Respectful opener"),
                        ConceptTableRow("Purpose", "Je me permets de vous écrire afin de...", "Polite formal framing"),
                        ConceptTableRow("Request", "Je vous serais reconnaissant(e) de bien vouloir...", "Diplomatic request"),
                        ConceptTableRow("Closing ★", "Je vous prie d'agréer, Madame, Monsieur, l'expression de mes salutations distinguées.", "Mandatory French formal sign-off!")
                    ),
                    workedExamples = listOf(
                        "Je me permets de vous écrire afin de proposer une piste cyclable." to "I am taking the liberty of writing to you in order to propose a bike lane.",
                        "Je vous prie d'agréer, Monsieur le Maire, l'expression de mes salutations distinguées." to "Please accept, Mr. Mayor, the expression of my highest regards."
                    ),
                    commonMistake = "Closing a formal letter to the Mayor with 'Cordialement' or 'Amitiés'",
                    examCorrectForm = "'Je vous prie d'agréer, Monsieur le Maire, mes salutations distinguées.'",
                    checkQuestion = "Which opening phrase fits a formal DELF B2 letter to a city mayor?",
                    checkOptions = listOf("Je me permets de vous écrire afin de...", "Salut le maire, ça va ?", "Je veux que tu fasses...", "Coucou Monsieur !"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Impeccable register! 'Je me permets de vous écrire...' nails DELF B2 sociolinguistics."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Concession With 'Bien que + Subjunctive'", "Use 'bien que' + subjunctive (soit, fasse, puisse) to acknowledge a counter-argument gracefully.", "Bien que cette mesure soit coûteuse, elle reste utile.", "Although this measure is costly, it remains useful."),
                GrammarRuleNote("Contrast With 'En revanche'", "Use 'en revanche' (on the other hand) for crisp, polished B2 transitions.", "Les transports sont rapides ; en revanche, ils coûtent cher.", "Transit is fast; on the other hand, it is expensive.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_b2_cert", "B2", "DELF B2", 110L, "Bien que & Formal Letters"),
            flashcards = listOf(
                FlashcardItem("fr14", "bien que", "although (+ subjunctive)", "byahn kuh", "B2", "Conjunction", "Bien que cette mesure soit coûteuse, elle reste utile.", "Although this measure is costly, it remains useful.", "Signature DELF B2 grammatical structure."),
                FlashcardItem("fr15", "durable", "sustainable / lasting", "dyoo-RAH-bluh", "B2", "Adjective", "Nous visons une croissance durable.", "We aim for sustainable growth.", "Frequent DELF B2 ecology & economy topic."),
                FlashcardItem("fr16", "en revanche", "on the other hand", "ahn ruh-VAHNSH", "B2", "Connector", "Les transports sont rapides ; en revanche, ils coûtent cher.", "Transit is fast; on the other hand, it is expensive.", "More idiomatic than 'd'un autre côté'."),
                FlashcardItem("frb5", "je me permets de", "I take the liberty of", "zhuh muh pehr-MEH duh", "B2", "Formal Opener", "Je me permets de vous solliciter à ce sujet.", "I take the liberty of contacting you on this subject.", "Gold-standard DELF B2 formal letter phrase.")
            ),
            quizQuestions = listOf(
                QuizQuestion("frq5", "Which mood follows 'bien que' in DELF B2?", "Grammar Mastery", listOf("Subjunctive (soit)", "Future (sera)", "Infinitive (être)", "Imperative"), 0, "'bien que' always governs the subjunctive.", "B2"),
                QuizQuestion("frbq5", "Which word can ONLY be followed by a noun (never a conjugated verb)?", "Concession Rule", listOf("malgré", "bien que", "quoique", "pendant que"), 0, "Use 'malgré + noun' ('malgré la pluie'), never 'malgré que'.", "B2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frs5", "We aim for sustainable growth.", listOf("Nous", "visons", "une", "croissance", "durable"), listOf("billet", "hier"), "B2")
            ),
            speakingPhrases = listOf(
                "Bien que cette mesure soit coûteuse elle reste indispensable" to "Although this measure is costly it remains indispensable",
                "Nous visons une croissance durable pour toute la ville" to "We aim for sustainable growth for the whole city"
            ),
            listeningPrompts = listOf(
                ListeningItem("frl4", "Bien que cette transition soit exigeante, nous visons un avenir durable.", "What is the speaker's main goal?", listOf("A sustainable future despite a demanding transition", "Avoiding all change", "Buying a train ticket", "Taking a vacation"), 0, "Although this transition is demanding, we aim for a sustainable future.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DELF B2 • Compréhension écrite (Civic Letter)",
                passageTitle = "Piétonnisation du centre historique",
                passageText = "Monsieur le Maire, bien que le projet de piétonnisation suscite quelques inquiétudes chez les commerçants, les études menées à Strasbourg prouvent qu'il dynamise les ventes locales tout en réduisant la pollution.",
                question = "How does the writer counter merchants' worries?",
                options = listOf("By citing Strasbourg studies showing pedestrian zones boost local sales and cut pollution", "By promising free parking inside shops", "By cancelling the pedestrian zone", "By agreeing that sales always drop"),
                correctIndex = 0,
                explanation = "'les études menées à Strasbourg prouvent qu'il dynamise les ventes locales tout en réduisant la pollution'."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DELF B2 • Production écrite (Formal Letter Excerpt)",
                scenarioPrompt = "Write a concise formal letter opening & argument to the Mayor advocating for more bike lanes.",
                requiredPoints = listOf("Formal salutation ('Monsieur le Maire,') + 'Je me permets de vous écrire...'", "Include one 'bien que + subjonctif' concession", "Close with 'Veuillez agréer...'"),
                modelAnswer = "Monsieur le Maire, je me permets de vous écrire afin de soutenir la création de nouvelles pistes cyclables. Bien que ces travaux soient coûteux à court terme, ils favorisent une mobilité durable. Je vous prie d'agréer, Monsieur le Maire, mes salutations distinguées.",
                wordTarget = "45–65 words"
            )
        ),

        // ==================== B2 UNIT 11: CAUSE, PURPOSE & PLUS-QUE-PARFAIT ====================
        CefrUnit(
            id = "fr_b2_argument",
            unitNumber = 11,
            courseId = "french",
            cefrLevel = "B2",
            examBadge = "DELF B2",
            syllabusDomain = "B2 Logic • Cause, Purpose (afin que) & Plus-que-parfait",
            title = "Unit 11 • Cause, Purpose & Plus-que-parfait Sequencing",
            subtitle = "grâce à vs à cause de, afin que + subjonctif & past-before-past precision",
            certificationGoal = "Build watertight cause-and-effect chains for DELF B2 essays & oral defense",
            canDoOutcomes = listOf(
                "Distinguish positive cause ('grâce à') vs negative cause ('à cause de')",
                "Express purpose with 'afin de + infinitive' (same subject) vs 'afin que + subjunctive' (two subjects)",
                "Sequence earlier past events accurately using the Plus-que-parfait ('avait fait / était parti')"
            ),
            xpReward = 145L,
            examBlueprint = CurriculumBuilders.delfB2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Precision Cause & Purpose Connectors",
                    syllabusTag = "DELF B2 • LOGICAL ARTICULATION",
                    conceptExplanation = "DELF B2 expects precision when expressing WHY and FOR WHAT PURPOSE! Use 'grâce à' ONLY for positive causes and 'à cause de' for negative ones. For purpose, check the subjects: same subject → 'afin de + infinitive'; DIFFERENT subjects → 'afin que + Subjunctive'!",
                    tableHeaders = listOf("Relation", "Connector", "DELF B2 Example"),
                    tableRows = listOf(
                        ConceptTableRow("Positive Cause", "grâce à (+ noun)", "Grâce à cette réforme, le taux a baissé."),
                        ConceptTableRow("Negative Cause", "à cause de (+ noun)", "À cause de la sécheresse, la récolte diminue."),
                        ConceptTableRow("Same Subject Purpose", "afin de + inf.", "Nous agissons afin de protéger les océans."),
                        ConceptTableRow("2-Subject Purpose ★", "afin que + Subj.", "J'explique clairement afin que vous compreniez.")
                    ),
                    workedExamples = listOf(
                        "Grâce à cet investissement, le réseau est devenu plus fiable." to "Thanks to this investment, the network became more reliable.",
                        "Il faut agir maintenant afin que les générations futures puissent en profiter." to "We must act now so that future generations can benefit from it."
                    ),
                    commonMistake = "Saying 'Grâce à l'accident, je suis arrivé en retard' (using positive 'grâce à' for bad news!)",
                    examCorrectForm = "'À cause de l'accident...' ('grâce à' = thanks to, 'à cause de' = because of [negative]!)",
                    checkQuestion = "Two different subjects ('nous' and 'les citoyens'): 'Nous informons le public ___ les citoyens comprennent.'",
                    checkOptions = listOf("afin que", "afin de", "grâce à", "malgré"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Exact! Two distinct subjects require 'afin que' (or 'pour que') + Subjunctive."
                ),
                TeachingSlide(
                    title = "2. Plus-que-parfait: The Past Before the Past",
                    syllabusTag = "DELF B2 • TENSE HARMONY",
                    conceptExplanation = "Need to explain what had ALREADY happened before another past event? Use the Plus-que-parfait: Imparfait of avoir/être ('j'avais / j'étais') + Past Participle!",
                    tableHeaders = listOf("Earlier Action (Plus-que-parfait)", "Later Action (Passé Composé)", "Meaning"),
                    tableRows = listOf(
                        ConceptTableRow("J'avais déjà lu le rapport", "quand la réunion a commencé.", "I had already read the report when the meeting started."),
                        ConceptTableRow("Elle était partie tôt", "donc elle n'a pas vu le message.", "She had left early so she didn't see the message.")
                    ),
                    workedExamples = listOf(
                        "Les experts avaient déjà alerté les autorités avant la crise." to "The experts had already warned the authorities before the crisis.",
                        "Si j'avais su, j'aurais réagi autrement." to "If I had known, I would have reacted differently."
                    ),
                    commonMistake = "Using Passé Composé for both actions and losing the timeline",
                    examCorrectForm = "Use 'avais/étais + participle' for the earlier background action!",
                    checkQuestion = "Complete the Plus-que-parfait: 'Quand je suis arrivé, le train ___ déjà parti.'",
                    checkOptions = listOf("était", "avait", "est", "a"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Bravo! 'partir' takes 'être', and Imparfait of 'être' is 'était' -> 'était déjà parti'."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("grâce à vs à cause de", "'grâce à' = positive result ('thanks to'); 'à cause de' = negative result ('due to').", "Grâce au recyclage, les déchets diminuent.", "Thanks to recycling, waste decreases."),
                GrammarRuleNote("3rd Si-Clause (Past Regret)", "Si + Plus-que-parfait -> Conditionnel Passé ('Si j'avais étudié, j'aurais réussi').", "S'ils avaient anticipé, la crise aurait été évitée.", "If they had anticipated, the crisis would have been avoided.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_b2_argument", "B2", "DELF B2", 115L, "Cause, Purpose & Past Tense"),
            flashcards = listOf(
                FlashcardItem("fra1", "grâce à", "thanks to (positive)", "grahs ah", "B2", "Preposition", "Grâce à la coopération, le projet a réussi.", "Thanks to cooperation, the project succeeded.", "Only for positive outcomes!"),
                FlashcardItem("fra2", "afin que (+ subjonctif)", "so that / in order that", "ah-fahn kuh", "B2", "Conjunction", "Nous agissons afin que chacun soit entendu.", "We act so that everyone is heard.", "Formal upgrade over 'pour que'."),
                FlashcardItem("fra3", "avait déjà (+ part.)", "had already...", "ah-veh day-ZHAH", "B2", "Plus-que-parfait", "L'équipe avait déjà préparé une alternative.", "The team had already prepared an alternative.", "Shows mastery of past chronology."),
                FlashcardItem("fra4", "par conséquent", "consequently / therefore", "pahr kohn-say-KAHN", "B2", "Connector", "Les coûts baissent ; par conséquent, l'accès s'élargit.", "Costs fall; consequently, access widens.", "High-precision DELF B2 consequence linker.")
            ),
            quizQuestions = listOf(
                QuizQuestion("fraq3", "Choose the right positive causal phrase:", "___ son travail régulier, elle a obtenu le DELF B2.", listOf("Grâce à", "À cause de", "Afin que", "Malgré"), 0, "Passing an exam is positive -> 'Grâce à'.", "B2"),
                QuizQuestion("fraq4", "Select the accurate Plus-que-parfait:", "Il a reconnu qu'il ___ une erreur.", listOf("avait fait", "a fait", "fera", "faisait"), 0, "The mistake happened BEFORE he admitted it -> 'avait fait'.", "B2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("fras1", "Thanks to this reform, costs are falling.", listOf("Grâce", "à", "cette", "réforme", "les", "coûts", "baissent"), listOf("cause", "malgré"), "B2")
            ),
            speakingPhrases = listOf(
                "Il faut agir maintenant afin que les jeunes puissent en profiter" to "We must act now so that young people can benefit from it",
                "Grâce à cette réforme les transports sont devenus plus fiables" to "Thanks to this reform public transit became more reliable"
            ),
            listeningPrompts = listOf(
                ListeningItem("fral1", "Grâce aux nouveaux trains régionaux, le trafic routier a diminué de quinze pour cent ; par conséquent, la qualité de l'air s'est nettement améliorée.", "What resulted from the new regional trains?", listOf("Road traffic dropped 15% and air quality improved", "Air quality got worse", "Regional trains were cancelled", "Traffic doubled"), 0, "Thanks to the new regional trains, road traffic dropped 15%; consequently, air quality markedly improved.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DELF B2 • Compréhension écrite (Science Brief)",
                passageTitle = "Anticiper les vagues de chaleur urbaines",
                passageText = "Plusieurs métropoles avaient déjà planté des milliers d'arbres avant l'été record. Grâce à ces îlots de fraîcheur, les températures de rue ont baissé afin que les habitants vulnérables soient mieux protégés.",
                question = "Why did cities create green cooling islands?",
                options = listOf("To lower street temperatures so vulnerable residents are better protected", "To increase traffic speeds", "Because they had no trees left to cut", "To raise summer temperatures"),
                correctIndex = 0,
                explanation = "'afin que les habitants vulnérables soient mieux protégés'."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DELF B2 • Cause & Consequence Paragraph",
                scenarioPrompt = "Write 3–4 B2 sentences explaining why urban green spaces improve public health.",
                requiredPoints = listOf("Use 'Grâce à'", "Use 'afin que + subjonctif'", "Use 'par conséquent'"),
                modelAnswer = "Grâce à la création de parcs urbains, la pollution diminue sensiblement dans les quartiers denses. Les municipalités aménagent ces espaces afin que chaque habitant puisse respirer un air plus sain. Par conséquent, la santé publique s'améliore durablement.",
                wordTarget = "40–55 words"
            )
        ),

        // ==================== B2 UNIT 12: REPORTED SPEECH, PASSIVE & JURY DEBATE ====================
        CefrUnit(
            id = "fr_b2_media",
            unitNumber = 12,
            courseId = "french",
            cefrLevel = "B2",
            examBadge = "DELF B2",
            syllabusDomain = "B2 Capstone • Reported Speech, Passive & Live Jury Debate",
            title = "Unit 12 • Reported Speech, Passive & DELF B2 Jury Defense",
            subtitle = "Concordance des temps, journalistic passive & defending your thesis live",
            certificationGoal = "Ace DELF B2 Production Orale 20-minute monologue & live examiner debate",
            canDoOutcomes = listOf(
                "Shift tenses accurately in indirect speech (Concordance des temps)",
                "Use French passive & 'se faire / on' journalistic structures naturally",
                "Defend your thesis calmly against DELF B2 jury counter-arguments"
            ),
            xpReward = 150L,
            examBlueprint = CurriculumBuilders.delfB2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Reported Speech (Concordance des temps)",
                    syllabusTag = "DELF B2 • INDIRECT REPORTING",
                    conceptExplanation = "When the reporting verb is in the PAST ('Il a déclaré que...'), French automatically shifts the tense inside the quote one step back — just like English!",
                    tableHeaders = listOf("Direct Quote", "Reported After 'Il a dit que...'", "Shift Rule"),
                    tableRows = listOf(
                        ConceptTableRow("« Je suis prêt. » (Présent)", "...qu'il était prêt.", "Présent → Imparfait"),
                        ConceptTableRow("« J'ai fini. » (Passé Comp.)", "...qu'il avait fini.", "Passé Comp. → Plus-que-parfait"),
                        ConceptTableRow("« Je viendrai. » (Futur)", "...qu'il viendrait.", "Futur → Conditionnel")
                    ),
                    workedExamples = listOf(
                        "La directrice a affirmé que la réforme entrerait en vigueur en mai." to "The director stated that the reform would take effect in May.",
                        "Le journaliste a rapporté que les citoyens avaient voté massivement." to "The journalist reported that citizens had voted in huge numbers."
                    ),
                    commonMistake = "Il a dit qu'il viendra demain (forgetting Futur -> Conditionnel after past verb!)",
                    examCorrectForm = "Il a dit qu'il viendrait le lendemain (Futur -> Conditionnel!)",
                    checkQuestion = "Shift 'Je partirai bientôt' after 'Elle a annoncé que...':",
                    checkOptions = listOf("...qu'elle partirait bientôt.", "...qu'elle part bientôt.", "...qu'elle est partie bientôt.", "...qu'elle partira hier."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Impeccable! After a past reporting verb, Futur Simple ('partirai') shifts to Conditionnel ('partirait')."
                ),
                TeachingSlide(
                    title = "2. Winning the DELF B2 Production Orale Debate",
                    syllabusTag = "DELF B2 • LIVE JURY DEFENSE",
                    conceptExplanation = "After your 5–7 minute monologue in DELF B2 Speaking, the two examiners challenge your position for 10 minutes! Use diplomatic concession-and-pivot formulas to stay in full control.",
                    tableHeaders = listOf("Jury Situation", "DELF B2 Power Response", "Meaning"),
                    tableRows = listOf(
                        ConceptTableRow("Partial agreement", "Je comprends votre point de vue, toutefois...", "I see your point, however..."),
                        ConceptTableRow("Clarifying", "Ce que je veux souligner, c'est que...", "What I want to stress is that..."),
                        ConceptTableRow("Countering", "Certes, mais il ne faut pas oublier que...", "Admittedly, yet we mustn't forget...")
                    ),
                    workedExamples = listOf(
                        "Certes, le coût est élevé, mais il ne faut pas oublier les bénéfices à long terme." to "Admittedly the cost is high, yet we must not forget long-term benefits.",
                        "Je comprends votre argument ; toutefois, les résultats prouvent le contraire." to "I understand your argument; however, the results prove the opposite."
                    ),
                    commonMistake = "Freezing or just saying 'Oui, vous avez raison' when the examiner challenges you",
                    examCorrectForm = "Stand your ground politely with 'Certes, mais...' or 'Toutefois...'",
                    checkQuestion = "Which phrase politely concedes a jury point before pivoting back to your thesis?",
                    checkOptions = listOf("Certes, mais il ne faut pas oublier que...", "Non, jamais !", "Je ne sais pas.", "Bonjour Monsieur."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Textbook DELF B2! Examiners actively look for 'Certes... mais...' in the live debate."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Concordance des temps Summary", "Past reporting verb shifts: Présent -> Imparfait, Passé Composé -> Plus-que-parfait, Futur -> Conditionnel.", "Il a confirmé que le projet aboutirait.", "He confirmed that the project would succeed."),
                GrammarRuleNote("Diplomatic Debate Pivot 'Certes... toutefois'", "Shows nuanced B2 interaction skills during the jury Q&A.", "Certes, cette idée séduit ; toutefois, elle manque de moyens.", "Admittedly this idea appeals; however, it lacks resources.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_b2_media", "B2", "DELF B2", 120L, "Reported Speech & Debate"),
            flashcards = listOf(
                FlashcardItem("frm1", "certes", "admittedly / certainly", "sehrt", "B2", "Adverb", "Certes, la transition prend du temps, mais elle paie.", "Admittedly the transition takes time, yet it pays off.", "Favorite DELF B2 debate concession word."),
                FlashcardItem("frm2", "toutefois", "however / nevertheless", "toot-FWAH", "B2", "Connector", "L'offre est attractive ; toutefois, elle reste limitée.", "The offer is attractive; however, it remains limited.", "Polished B2/C1 contrast marker."),
                FlashcardItem("frm3", "souligner", "to emphasize / highlight", "soo-lee-NYAY", "B2", "Verb", "Ce que je tiens à souligner, c'est l'équité.", "What I want to emphasize is fairness.", "Strong DELF B2 oral framing verb."),
                FlashcardItem("frm4", "entrer en vigueur", "to come into force / take effect", "ahn-tray ahn vee-GUHR", "B2", "Formal Phrase", "La loi est entrée en vigueur en janvier.", "The law came into force in January.", "Common in DELF B2 press readings.")
            ),
            quizQuestions = listOf(
                QuizQuestion("frmq1", "Complete the Concordance des temps: 'Le ministre a affirmé que le budget ___ augmenté.'", "Reported Speech", listOf("serait", "sera", "est", "soit"), 0, "After past 'a affirmé', future passive 'sera' shifts to conditional 'serait'.", "B2"),
                QuizQuestion("frmq2", "Which word smoothly opens a partial concession in a DELF B2 debate?", "Oral Interaction", listOf("Certes,", "Bonjour,", "Demain,", "Beaucoup,"), 0, "'Certes, ... mais ...' concedes one facet before reinforcing your thesis.", "B2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frms1", "I understand your point of view, however I disagree.", listOf("Je", "comprends", "votre", "point", "de", "vue", "toutefois", "je", "nuance"), listOf("hier", "café"), "B2")
            ),
            speakingPhrases = listOf(
                "Je comprends votre point de vue toutefois les résultats prouvent le contraire" to "I understand your point of view however the results prove the opposite",
                "Certes le coût est élevé mais les bénéfices durables l'emportent" to "Admittedly the cost is high yet the lasting benefits prevail"
            ),
            listeningPrompts = listOf(
                ListeningItem("frml1", "La ministre a déclaré que la nouvelle charte entrerait en vigueur dès septembre ; toutefois, plusieurs syndicats ont souligné qu'elle manquait de financement.", "What concern did the unions raise?", listOf("That the new charter lacked sufficient funding", "That it was cancelled completely", "That September was too warm", "They had no comment"), 0, "The minister stated that the new charter would take effect in September; however, several unions emphasized it lacked funding.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DELF B2 • Compréhension écrite (Press Report)",
                passageTitle = "Semaine de quatre jours : bilan mitigé",
                passageText = "Plusieurs entreprises pilotes ont affirmé que la semaine de quatre jours augmenterait la productivité. Certes, la satisfaction des salariés a grimpé ; toutefois, certains services clients ont dû réorganiser leurs horaires.",
                question = "What challenge appeared alongside higher employee satisfaction?",
                options = listOf("Some customer service teams had to reorganize their schedules", "Employee satisfaction collapsed", "No company tried the pilot", "Productivity dropped to zero"),
                correctIndex = 0,
                explanation = "'toutefois, certains services clients ont dû réorganiser leurs horaires'."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DELF B2 • Jury Rebuttal Capstone",
                scenarioPrompt = "Respond diplomatically to an examiner who says the 4-day workweek is too hard for small companies.",
                requiredPoints = listOf("Acknowledge their view ('Certes / Je comprends votre point de vue')", "Pivot ('toutefois')", "Highlight a balanced solution ('Ce que je tiens à souligner...')"),
                modelAnswer = "Je comprends votre point de vue ; certes, la semaine de quatre jours pose des défis d'organisation aux petites entreprises. Toutefois, ce que je tiens à souligner, c'est qu'une mise en place progressive par roulement permettrait d'améliorer à la fois le bien-être et la productivité.",
                wordTarget = "45–60 words"
            )
        ),

        // ==================== C1 UNIT 13: DALF C1 SYNTHÈSE & CONNECTORS ====================
        CefrUnit(
            id = "fr_c1_dalf",
            unitNumber = 13,
            courseId = "french",
            cefrLevel = "C1",
            examBadge = "DALF C1",
            syllabusDomain = "C1 Synthesis • DALF C1 Synthèse de Documents",
            title = "Unit 13 • DALF C1 Synthèse & Objective Connectors",
            subtitle = "Neutral multi-document reformulation, néanmoins & force est de constater",
            certificationGoal = "Pass DALF C1 Production Écrite Part 1 (220-word Objective Synthèse)",
            canDoOutcomes = listOf(
                "Synthesize multiple source texts neutrally with ZERO personal opinion or copying",
                "Deploy high-register C1 connectors (néanmoins, dès lors, au détriment de, force est de constater)",
                "Identify overarching problematics ('un enjeu majeur') across conflicting dossiers"
            ),
            xpReward = 175L,
            examBlueprint = CurriculumBuilders.dalfC1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. The Golden Rules of the DALF C1 Synthèse",
                    syllabusTag = "DALF C1 • SYNTHÈSE DE DOCUMENTS",
                    conceptExplanation = "The DALF C1 Synthèse is uniquely French! You read 2–3 articles and merge their shared ideas into ONE 220-word objective summary. Three ironclad rules: 1) NEVER use 'je' or give your opinion, 2) NEVER copy source phrases verbatim — reformulate!, 3) Organize by THEMES, not 'Text 1 says..., Text 2 says...'.",
                    tableHeaders = listOf("Rule", "✗ Fails DALF C1", "✓ Scores 20+/25"),
                    tableRows = listOf(
                        ConceptTableRow("Objectivity", "À mon avis, l'auteur a tort...", "Force est de constater que ce sujet suscite débat..."),
                        ConceptTableRow("Structure", "Texte 1 dit A. Texte 2 dit B.", "Thematic plan merging all texts together"),
                        ConceptTableRow("Word Count", "350 words (penalty!)", "200–240 words strictly respected")
                    ),
                    workedExamples = listOf(
                        "Force est de constater que le numérique transforme l'éducation." to "It must be acknowledged that digital tech transforms education.",
                        "La transition énergétique constitue un enjeu majeur." to "The energy transition constitutes a major challenge."
                    ),
                    commonMistake = "Inserting 'Je pense que...' inside the DALF C1 Synthèse",
                    examCorrectForm = "Save personal opinions strictly for Part 2 (Essai Argumenté) — keep Synthèse 100% neutral!",
                    checkQuestion = "Which rule is strictly enforced in the DALF C1 'Synthèse de documents'?",
                    checkOptions = listOf("Remain strictly objective with zero personal opinion and no verbatim copying", "Share personal anecdotes with 'Je'", "Summarize each text separately in order", "Write over 500 words"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Exact! Thematic, neutral reformulation within ~220 words is the secret to DALF C1."
                ),
                TeachingSlide(
                    title = "2. C1 Precision Connectors & Lexical Upgrades",
                    syllabusTag = "DALF C1 • ACADEMIC COHESION",
                    conceptExplanation = "Upgrade B2 vocabulary to crisp C1 collocations that pack dense meaning into very few words — critical for respecting the tight 220-word Synthèse limit!",
                    tableHeaders = listOf("C1 Expression", "Meaning", "Model Sentence"),
                    tableRows = listOf(
                        ConceptTableRow("néanmoins", "nevertheless", "La méthode est rigoureuse ; néanmoins, elle a des limites."),
                        ConceptTableRow("au détriment de", "at the expense of", "La vitesse ne doit pas primer au détriment de la qualité."),
                        ConceptTableRow("faute de", "for lack of", "Faute de moyens, la réforme progresse lentement."),
                        ConceptTableRow("dès lors", "consequently / from then on", "Dès lors, une régulation s'impose.")
                    ),
                    workedExamples = listOf(
                        "La vitesse ne doit pas primer au détriment de la qualité." to "Speed must not prevail at the expense of quality.",
                        "Faute de financements pérennes, plusieurs initiatives stagnent." to "For lack of sustained funding, several initiatives stagnate."
                    ),
                    commonMistake = "Using wordy phrases when a 2-word C1 connector is clearer",
                    examCorrectForm = "'Faute de moyens' (3 words!) replaces 'Parce qu'il n'y a pas assez d'argent' (7 words!)",
                    checkQuestion = "What does 'au détriment de' express in C1 academic French?",
                    checkOptions = listOf("At the expense of / harming something else", "In celebration of", "Next to the train station", "At the beginning of"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Parfait! 'au détriment de' is a powerhouse DALF C1 phrase."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Objective Synthesis Connectors", "Link viewpoints cleanly using 'néanmoins', 'dès lors', and 'force est de constater'.", "Force est de constater que cette évolution suscite un débat.", "It must be noted that this evolution sparks debate."),
                GrammarRuleNote("Concise Cause With 'faute de'", "'faute de + bare noun' (no article!) expresses 'for lack of' with C1 concision.", "Faute de temps, le dossier a été reporté.", "For lack of time, the dossier was postponed.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_c1_dalf", "C1", "DALF C1", 140L, "Synthèse & Connectors"),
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
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DALF C1 • Compréhension écrite (Synthesis Extract)",
                passageTitle = "Villes intelligentes et vie privée",
                passageText = "Si les capteurs urbains optimisent la gestion énergétique, force est de constater que la collecte massive de données soulève un enjeu majeur : l'efficacité technique ne saurait prévaloir au détriment des libertés individuelles.",
                question = "What tension does this extract synthesize?",
                options = listOf("Energy optimization via smart sensors vs protecting individual privacy", "Smart sensors waste energy", "Cities have banned all sensors", "Individual liberties are irrelevant"),
                correctIndex = 0,
                explanation = "It balances urban energy efficiency against protecting personal freedoms ('au détriment des libertés individuelles')."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DALF C1 • Objective Synthèse Mini-Paragraph",
                scenarioPrompt = "Write a 3-sentence 100% objective synthesis on automation in the workplace (NO 'je'!).",
                requiredPoints = listOf("Stay strictly neutral (no 'je / à mon avis')", "Use 'Force est de constater' or 'un enjeu majeur'", "Include 'néanmoins' or 'au détriment de'"),
                modelAnswer = "Force est de constater que l'automatisation constitue un enjeu majeur pour l'industrie contemporaine. Si elle accroît nettement la productivité, elle ne doit néanmoins pas s'opérer au détriment de l'accompagnement humain et de la formation continue.",
                wordTarget = "35–50 words"
            )
        ),

        // ==================== C1 UNIT 14: ESSAI ARGUMENTÉ & ARTICULATION ====================
        CefrUnit(
            id = "fr_c1_essay",
            unitNumber = 14,
            courseId = "french",
            cefrLevel = "C1",
            examBadge = "DALF C1",
            syllabusDomain = "C1 Rhetoric • Essai Argumenté & Subtle Articulation",
            title = "Unit 14 • Essai Argumenté & French Dialectical Plan",
            subtitle = "Thesis-antithesis-synthesis architecture, nominalization & persuasive nuance",
            certificationGoal = "Score 20+/25 on DALF C1 Production Écrite Part 2 (250-word Essai Argumenté)",
            canDoOutcomes = listOf(
                "Structure a classic French dialectical essay (Problématique → Thèse → Nuance → Dépassement)",
                "Replace heavy clauses with crisp French nominalizations & participle clauses",
                "Conclude with an intellectually opening 'ouverture' rather than repeating the intro"
            ),
            xpReward = 180L,
            examBlueprint = CurriculumBuilders.dalfC1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. The French Dialectical Essay Blueprint",
                    syllabusTag = "DALF C1 • ESSAI ARGUMENTÉ",
                    conceptExplanation = "Unlike English essays that declare one rigid side in Sentence 1, French DALF C1 essays pose a central question ('la problématique'), examine a thesis, introduce a nuanced limit, and resolve the tension at a higher level ('le dépassement').",
                    tableHeaders = listOf("Essay Section", "French Academic Formula", "Goal"),
                    tableRows = listOf(
                        ConceptTableRow("Hook + Problématique", "Dès lors, dans quelle mesure... ?", "Pose the core dilemma"),
                        ConceptTableRow("Thesis", "Il est indéniable que...", "Establish strong first pillar"),
                        ConceptTableRow("Nuance / Limit", "Pour autant, il convient de nuancer...", "Show critical depth"),
                        ConceptTableRow("Ouverture", "En définitive, l'avenir dépendra de...", "Broaden perspective cleanly")
                    ),
                    workedExamples = listOf(
                        "Dans quelle mesure la croissance économique est-elle compatible avec l'écologie ?" to "To what extent is economic growth compatible with ecology?",
                        "Pour autant, il convient de nuancer cet optimisme." to "Even so, it is appropriate to nuance this optimism."
                    ),
                    commonMistake = "Writing 'Premièrement... Deuxièmement... En conclusion je suis d'accord' (too B1!)",
                    examCorrectForm = "Frame a 'problématique' with 'Dans quelle mesure...' and synthesize with 'Pour autant...'",
                    checkQuestion = "Which phrase frames a classic French DALF C1 'problématique'?",
                    checkOptions = listOf("Dans quelle mesure ... ?", "Est-ce que tu aimes ... ?", "Qui a dit ... ?", "Où est ... ?"),
                    checkCorrectIndex = 0,
                    checkFeedback = "100% French academic gold! 'Dans quelle mesure...' invites nuanced C1 analysis."
                ),
                TeachingSlide(
                    title = "2. C1 Nominalization & Participe Présent",
                    syllabusTag = "DALF C1 • STYLISTIC DENSITY",
                    conceptExplanation = "Pack causal explanations into elegant Participe Présent ('étant donné que', 'permettant de') and abstract nouns ('l'essor de', 'la mise en œuvre de') to sound like a Le Monde editorialist!",
                    tableHeaders = listOf("B1/B2 Clause", "C1 Upgrade", "Meaning"),
                    tableRows = listOf(
                        ConceptTableRow("Parce que le numérique grandit", "Avec l'essor du numérique", "With the rise of digital tech"),
                        ConceptTableRow("qui permet de réduire", "permettant de réduire", "enabling to reduce"),
                        ConceptTableRow("quand on applique la loi", "lors de la mise en œuvre de la loi", "during implementation of the law")
                    ),
                    workedExamples = listOf(
                        "L'essor de l'intelligence artificielle redéfinit la mise en œuvre des politiques publiques." to "The rise of AI is redefining the implementation of public policies.",
                        "C'est une stratégie permettant de concilier innovation et sobriété." to "It is a strategy enabling one to reconcile innovation and sobriety."
                    ),
                    commonMistake = "Overusing 'qui + verb' five times in a single paragraph",
                    examCorrectForm = "Swap select 'qui + verb' clauses for sleek Participe Présent ('permettant de', 'favorisant')",
                    checkQuestion = "What does the C1 noun phrase 'la mise en œuvre' mean?",
                    checkOptions = listOf("The implementation / putting into practice", "A museum painting", "A work break", "A canceled contract"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Spot on! 'la mise en œuvre' is one of the highest-utility C1 French academic phrases."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Pour autant (Even So / Yet)", "Frequently used in negative or nuanced sentences to prevent overgeneralization.", "La technique progresse ; pour autant, elle ne résout pas tout.", "Technology advances; even so, it does not solve everything."),
                GrammarRuleNote("Il convient de + Infinitif", "Elegant C1 impersonal upgrade over basic 'il faut'.", "Il convient de repenser nos modèles urbains.", "It is appropriate to rethink our urban models.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_c1_essay", "C1", "DALF C1", 145L, "Essai Argumenté & Nuance"),
            flashcards = listOf(
                FlashcardItem("fre1", "dans quelle mesure", "to what extent", "dahn kel muh-ZYOOR", "C1", "Problématique", "Dans quelle mesure le télétravail redéfinit-il la ville ?", "To what extent does remote work redefine the city?", "Essential DALF C1 essay question frame."),
                FlashcardItem("fre2", "pour autant", "even so / for all that", "poor oh-TAHN", "C1", "Connector", "L'outil est puissant ; pour autant, il reste perfectible.", "The tool is powerful; even so, it remains improvable.", "Refined C1 nuance marker."),
                FlashcardItem("fre3", "la mise en œuvre", "the implementation", "lah meez ahn UH-vruh", "C1", "Noun Phrase", "La mise en œuvre de ce plan exige de la rigueur.", "Implementing this plan requires rigor.", "Appears in almost every DALF C1 policy prompt."),
                FlashcardItem("fre4", "l'essor", "the rapid rise / boom", "leh-SOHR", "C1", "Noun (m)", "Avec l'essor des plateformes, les usages évoluent.", "With the rise of platforms, habits evolve.", "Crisp C1 journalistic noun.")
            ),
            quizQuestions = listOf(
                QuizQuestion("freq1", "Choose the polished C1 upgrade for 'il faut nuancer':", "Academic Register", listOf("Il convient de nuancer", "On doit faire nuance", "Tu dois nuancer", "Il est nuancer"), 0, "'Il convient de + infinitif' is an idiomatic C1 academic opener.", "C1"),
                QuizQuestion("freq2", "What does 'l'essor des énergies renouvelables' refer to?", "C1 Vocabulary", listOf("The rapid growth/boom of renewable energies", "The decline of energy", "A power outage", "A legal ban"), 0, "'l'essor' means rapid rise or expansion.", "C1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("fres1", "It is appropriate to nuance this observation.", listOf("Il", "convient", "de", "nuancer", "ce", "constat"), listOf("faut", "hier"), "C1")
            ),
            speakingPhrases = listOf(
                "Dans quelle mesure l'essor du numérique transforme-t-il nos échanges" to "To what extent does the rise of digital tech transform our exchanges",
                "Il convient de nuancer cet optimisme lors de la mise en œuvre" to "It is appropriate to nuance this optimism during implementation"
            ),
            listeningPrompts = listOf(
                ListeningItem("frel1", "L'essor des cours en ligne démocratise l'accès au savoir ; pour autant, il convient de veiller à la qualité de l'accompagnement pédagogique.", "What nuance does the speaker add to online learning?", listOf("While it democratizes access, teaching support quality must be safeguarded", "Online courses should be abolished", "No one uses online courses", "Quality is already guaranteed everywhere"), 0, "The rise of online courses democratizes access to knowledge; even so, one must ensure the quality of pedagogical support.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DALF C1 • Compréhension écrite (Dialectical Editorial)",
                passageTitle = "L'architecture durable au banc d'essai",
                passageText = "Si l'essor des matériaux biosourcés ouvre des perspectives enthousiasmantes, leur mise en œuvre à grande échelle se heurte encore aux coûts de filière. Pour autant, les pionniers démontrent qu'innovation et sobriété peuvent converger.",
                question = "What obstacle slows down large-scale bio-based construction?",
                options = listOf("Supply-chain costs ('coûts de filière')", "Lack of architectural interest", "Total legal prohibition", "Absence of pioneers"),
                correctIndex = 0,
                explanation = "'leur mise en œuvre à grande échelle se heurte encore aux coûts de filière'."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DALF C1 • Essai Argumenté Intro & Pivot",
                scenarioPrompt = "Write a 3–4 sentence DALF C1 introduction + nuanced pivot on online higher education.",
                requiredPoints = listOf("Pose a problématique with 'Dans quelle mesure...'", "Use 'l'essor de' or 'la mise en œuvre'", "Include 'Pour autant, il convient de...'"),
                modelAnswer = "Avec l'essor des plateformes universitaires, dans quelle mesure l'enseignement à distance peut-il compléter le campus traditionnel ? Il est indéniable qu'il démocratise l'accès aux études. Pour autant, il convient de garantir un véritable dialogue humain lors de sa mise en œuvre.",
                wordTarget = "45–60 words"
            )
        ),

        // ==================== C1 UNIT 15: EXPOSÉ STRUCTURÉ & RADIO LECTURES ====================
        CefrUnit(
            id = "fr_c1_oral",
            unitNumber = 15,
            courseId = "french",
            cefrLevel = "C1",
            examBadge = "DALF C1",
            syllabusDomain = "C1 Capstone • Exposé Structuré & Fast Academic Radio",
            title = "Unit 15 • DALF C1 Exposé Structuré & Jury Q&A",
            subtitle = "10-minute structured oral exposé, radio lecture synthesis & live defense",
            certificationGoal = "Pass DALF C1 Production Orale (Exposé + Entretien) & Compréhension Orale",
            canDoOutcomes = listOf(
                "Deliver an engaging, clearly signposted DALF C1 oral exposé from a 2-text dossier",
                "Track implicit irony and complex argumentation in fast France Inter-style broadcasts",
                "Handle probing C1 jury follow-up questions effortlessly"
            ),
            xpReward = 185L,
            examBlueprint = CurriculumBuilders.dalfC1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Signposting Your DALF C1 Oral Exposé",
                    syllabusTag = "DALF C1 • PRODUCTION ORALE",
                    conceptExplanation = "In DALF C1 Production Orale, you have 60 minutes to prepare a 10-minute structured exposé synthesizing a dossier and defending a clear thesis. Signposting tells the jury exactly where you are at every turn!",
                    tableHeaders = listOf("Exposé Phase", "Signpost Formula", "Impact"),
                    tableRows = listOf(
                        ConceptTableRow("Announce Plan", "Mon exposé s'articulera autour de deux axes majeurs.", "Instant academic command"),
                        ConceptTableRow("Transition", "Ce constat m'amène naturellement à mon second volet.", "Seamless flow"),
                        ConceptTableRow("Nuance", "Il serait toutefois réducteur de penser que...", "Avoids simplistic claims"),
                        ConceptTableRow("Close & Invite", "Je reste à votre disposition pour approfondir ces pistes.", "Executive polish")
                    ),
                    workedExamples = listOf(
                        "Mon exposé s'articulera autour de deux axes complémentaires." to "My presentation will be structured around two complementary pillars.",
                        "Il serait toutefois réducteur de limiter ce débat à sa dimension financière." to "It would however be reductive to limit this debate to its financial dimension."
                    ),
                    commonMistake = "Jumping between points without clear oral transitions",
                    examCorrectForm = "Always bridge sections aloud: 'Ce constat m'amène à mon second volet...'",
                    checkQuestion = "Which phrase tells the DALF C1 jury how your exposé is organized?",
                    checkOptions = listOf("Mon exposé s'articulera autour de deux axes majeurs.", "Je vais lire mes notes maintenant.", "Voilà un petit texte.", "Merci, au revoir."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Impeccable! That exact signpost immediately signals C1 organizational mastery."
                ),
                TeachingSlide(
                    title = "2. Decoding Fast C1 Radio Conferences",
                    syllabusTag = "DALF C1 • COMPRÉHENSION ORALE",
                    conceptExplanation = "DALF C1 Listening features authentic 8-minute radio interviews (France Culture / France Inter). Listen specifically for attitude verbs — 'déplorer' (deplore), 'saluer' (welcome/praise), 'remettre en cause' (call into question) — to nail tricky stance questions!",
                    tableHeaders = listOf("Attitude Verb", "Speaker's Stance", "Audio Clue"),
                    tableRows = listOf(
                        ConceptTableRow("saluer", "Strongly positive", "L'économiste salue cette avancée."),
                        ConceptTableRow("déplorer", "Critical / regretful", "Elle déplore un manque de vision."),
                        ConceptTableRow("remettre en cause", "Challenging / questioning", "L'étude remet en cause ce postulat.")
                    ),
                    workedExamples = listOf(
                        "La chercheuse déplore le sous-financement chronique de la recherche fondamentale." to "The researcher deplores the chronic underfunding of basic research.",
                        "Ce rapport remet en cause les modèles établis depuis trente ans." to "This report calls into question models established for thirty years."
                    ),
                    commonMistake = "Missing the speaker's true stance because they sound calm and polite",
                    examCorrectForm = "Track stance verbs ('déplorer', 'saluer', 'nuancer', 'remettre en cause')!",
                    checkQuestion = "If a radio guest 'remet en cause une hypothèse', what are they doing?",
                    checkOptions = listOf("Challenging / questioning the hypothesis", "Celebrating it warmly", "Repeating it unchanged", "Forgetting it"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Spot on! 'remettre en cause' = to challenge or call into question."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Stance Verbs in C1 Listening", "Distinguish 'saluer' (praise), 'déplorer' (lament), 'nuancer' (qualify), and 'remettre en cause' (challenge).", "L'invité salue l'initiative tout en déplorant sa lenteur.", "The guest praises the initiative while deploring its slowness."),
                GrammarRuleNote("Avoiding Simplification ('réducteur')", "'Il serait réducteur de...' is a favorite C1 academic critique.", "Il serait réducteur d'opposer tradition et modernité.", "It would be reductive to pit tradition against modernity.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_c1_oral", "C1", "DALF C1", 150L, "Exposé & Radio Analysis"),
            flashcards = listOf(
                FlashcardItem("fro1", "s'articuler autour de", "to be structured around", "sahr-tee-kyoo-LAY", "C1", "Exposé Verb", "Ma réflexion s'articule autour de deux axes.", "My reflection is structured around two axes.", "Canonical DALF C1 oral plan announcement."),
                FlashcardItem("fro2", "remettre en cause", "to call into question / challenge", "ruh-meh-trahn KOHZ", "C1", "Stance Verb", "Cette découverte remet en cause nos certitudes.", "This discovery calls our certainties into question.", "High-frequency C1 radio & reading idiom."),
                FlashcardItem("fro3", "déplorer", "to deplore / deeply regret", "day-ploh-RAY", "C1", "Stance Verb", "Les auteurs déplorent un manque de concertation.", "The authors deplore a lack of consultation.", "Signals critical stance in C1 comprehension."),
                FlashcardItem("fro4", "réducteur / réductrice", "reductive / oversimplifying", "ray-dyook-TUHR", "C1", "Adjective", "Cette vision binaire paraît réductrice.", "This binary view seems reductive.", "Elevates both oral defense and essays.")
            ),
            quizQuestions = listOf(
                QuizQuestion("froq1", "What stance does a speaker hold when they 'déplorent une situation'?", "C1 Listening Stance", listOf("Critical and regretful", "Enthusiastic and joyful", "Completely indifferent", "Surprised and amused"), 0, "'déplorer' expresses formal regret or criticism.", "C1"),
                QuizQuestion("froq2", "Choose the natural DALF C1 exposé transition:", "Ce constat m'amène à mon second ___.", listOf("volet", "billet", "café", "retard"), 0, "'volet' (or 'axe') means a major pillar/part of an academic exposé.", "C1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("fros1", "This study calls our certainties into question.", listOf("Cette", "étude", "remet", "en", "cause", "nos", "certitudes"), listOf("salue", "hier"), "C1")
            ),
            speakingPhrases = listOf(
                "Mon exposé s'articulera autour de deux axes complémentaires" to "My presentation will be structured around two complementary pillars",
                "Il serait réducteur de limiter ce débat à son seul aspect économique" to "It would be reductive to limit this debate solely to its economic aspect"
            ),
            listeningPrompts = listOf(
                ListeningItem("frol1", "Sur France Culture aujourd'hui, la sociologue salue l'engagement civique des jeunes générations tout en déplorant que les médias en offrent parfois une image réductrice.", "What is the sociologist's dual stance?", listOf("She praises youth civic engagement while criticizing reductive media portrayals", "She thinks young people are apathetic", "She praises every media stereotype", "She refuses to discuss youth"), 0, "On France Culture today, the sociologist praises young generations' civic engagement while deploring that media sometimes give a reductive image of it.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DALF C1 • Compréhension écrite (Sociology Review)",
                passageTitle = "Repenser la notion de réussite",
                passageText = "De nouvelles enquêtes remettent en cause la définition purement salariale de la réussite professionnelle. Sans nier l'importance de la sécurité matérielle, il serait réducteur d'ignorer la quête de sens qui anime désormais les diplômés.",
                question = "What do recent surveys challenge?",
                options = listOf("Defining career success purely by salary", "The existence of salaries altogether", "The value of university degrees", "Material security as a real factor"),
                correctIndex = 0,
                explanation = "'remettent en cause la définition purement salariale de la réussite professionnelle'."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DALF C1 • Exposé Opening Script",
                scenarioPrompt = "Write a 3-sentence DALF C1 oral exposé opener on 'Redefining Success Beyond Salary'.",
                requiredPoints = listOf("Use 'remettre en cause'", "Announce your 2-pillar plan ('s'articulera autour de...')", "Include 'réducteur' or 'déplorer'"),
                modelAnswer = "Les évolutions récentes du travail remettent en cause une vision purement matérielle de la réussite. Il serait en effet réducteur d'ignorer l'aspiration à l'utilité sociale. Mon exposé s'articulera autour de deux axes : d'abord les causes de ce basculement, puis ses effets sur les organisations.",
                wordTarget = "45–60 words"
            )
        ),

        // ==================== C2 UNIT 16: NUANCED CONCESSION & STYLISTIC PRECISION ====================
        CefrUnit(
            id = "fr_c2_dalf",
            unitNumber = 16,
            courseId = "french",
            cefrLevel = "C2",
            examBadge = "DALF C2",
            syllabusDomain = "C2 Mastery • Quand bien même & Stylistic Register",
            title = "Unit 16 • Nuanced Concession & DALF C2 Stylistics",
            subtitle = "Quand bien même + conditionnel, quoique, à l'aune de & editorial polish",
            certificationGoal = "Pass DALF C2 (Highest Official French Mastery Diploma — Maîtrise)",
            canDoOutcomes = listOf(
                "Wield elevated hypothetical concessions ('quand bien même + conditionnel', 'quoique + subjonctif')",
                "Command literary & journalistic idioms ('à l'aune de', 'l'écueil', 'esquisser')",
                "Pivot smoothly across academic, journalistic, and executive registers"
            ),
            xpReward = 210L,
            examBlueprint = CurriculumBuilders.dalfC2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Elevated Concessions: Quand bien même & Quoique",
                    syllabusTag = "DALF C2 • SYNTACTIC MASTERY",
                    conceptExplanation = "At DALF C2, go beyond 'bien que'! Pair 'quand bien même' with the CONDITIONAL mood for hypothetical concessions ('even if... were to...'), and use 'quoique + Subjunctive' for sleek literary contrast.",
                    tableHeaders = listOf("C2 Conjunction", "Required Mood", "DALF C2 Model"),
                    tableRows = listOf(
                        ConceptTableRow("Quand bien même", "CONDITIONNEL ★", "Quand bien même ce modèle séduirait, sa viabilité reste incertaine."),
                        ConceptTableRow("Quoique", "SUBJONCTIF", "Quoique l'analyse soit brillante, elle omet un biais."),
                        ConceptTableRow("À l'aune de", "+ Noun phrase", "Il convient de juger cette loi à l'aune des réalités locales.")
                    ),
                    workedExamples = listOf(
                        "Quand bien même les coûts baisseraient, l'adhésion citoyenne reste clé." to "Even if costs were to fall, citizen buy-in remains key.",
                        "Il convient de nuancer ce constat à l'aune des réalités locales." to "This observation should be nuanced in light of local realities."
                    ),
                    commonMistake = "Putting the Indicative after 'quand bien même' ('Quand bien même les coûts baissent')",
                    examCorrectForm = "'Quand bien même les coûts baisseraient' (ALWAYS Conditionnel!)",
                    checkQuestion = "Which mood follows 'quand bien même' in DALF C2 French?",
                    checkOptions = listOf("Conditionnel (serait / baisseraient)", "Impératif", "Infinitif", "Passé simple"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Maîtrise absolue! 'Quand bien même + Conditionnel' is an unmistakable DALF C2 signature."
                ),
                TeachingSlide(
                    title = "2. Precision Vocabulary: Avoiding Clichés at C2",
                    syllabusTag = "DALF C2 • LEXICAL FINESSE",
                    conceptExplanation = "DALF C2 examiners grade stylistic elegance: swapping tired verbs like 'montrer / dire / problème' for razor-sharp equivalents ('esquisser', 'l'écueil', 'corroborer') turns good French into unforgettable prose.",
                    tableHeaders = listOf("Basic Word", "DALF C2 Upgrade", "Meaning"),
                    tableRows = listOf(
                        ConceptTableRow("montrer / tracer", "esquisser", "to sketch out / outline subtly"),
                        ConceptTableRow("un piège / danger", "un écueil", "a pitfall / stumbling block"),
                        ConceptTableRow("mesuré par", "à l'aune de", "measured against / in light of"),
                        ConceptTableRow("confirmer", "corroborer", "to corroborate / substantiate")
                    ),
                    workedExamples = listOf(
                        "L'auteur esquisse une piste de réflexion originale." to "The author sketches out an original line of thought.",
                        "L'écueil principal réside dans une simplification excessive." to "The main pitfall lies in excessive simplification."
                    ),
                    commonMistake = "Repeating 'le problème est que...' throughout a 700-word DALF C2 essay",
                    examCorrectForm = "Vary with 'l'écueil principal réside dans...', 'la pierre d'achoppement...'",
                    checkQuestion = "In a DALF C2 editorial, what does 'un écueil' figuratively mean?",
                    checkOptions = listOf("A major pitfall or stumbling block", "A sunny beach", "A welcome bonus", "A daily schedule"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Spot on! Literally a reef, figuratively a hidden danger or pitfall."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Nuanced Concession With 'Quand bien même'", "Governs the conditional mood for elevated hypothetical concession.", "Quand bien même ce modèle séduirait, sa viabilité reste incertaine.", "Even if this model were appealing, its viability remains uncertain."),
                GrammarRuleNote("Stylistic Precision ('à l'aune de')", "Means 'in light of / measured by the standard of' — prized in DALF C2 writing & speaking.", "On juge cette politique à l'aune de ses effets concrets.", "This policy is judged in light of its concrete effects.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_c2_dalf", "C2", "DALF C2", 170L, "Concession & Stylistics"),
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
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DALF C2 • Compréhension & Production (Editorial)",
                passageTitle = "L'illusion des solutions universelles",
                passageText = "Quand bien même un modèle économique aurait fait ses preuves ailleurs, l'écueil majeur consiste à le transposer sans l'évaluer à l'aune des équilibres culturels et territoriaux propres à chaque société.",
                question = "What pitfall does the author warn against?",
                options = listOf("Transplanting a proven model without adapting it to local cultural and territorial balances", "Testing any economic model anywhere", "Ignoring foreign studies altogether", "Evaluating local realities"),
                correctIndex = 0,
                explanation = "'l'écueil majeur consiste à le transposer sans l'évaluer à l'aune des équilibres culturels et territoriaux'."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DALF C2 • Stylistic Editorial Paragraph",
                scenarioPrompt = "Write 2–3 C2 sentences critiquing one-size-fits-all global policies.",
                requiredPoints = listOf("Use 'Quand bien même + conditionnel'", "Use 'l'écueil' or 'esquisser'", "Include 'à l'aune de'"),
                modelAnswer = "Quand bien même une réforme globale esquisserait des objectifs louables, l'écueil principal réside dans une application uniforme. Toute politique publique gagne en effet à être calibrée à l'aune des réalités territoriales.",
                wordTarget = "35–45 words"
            )
        ),

        // ==================== C2 UNIT 17: IMPLICIT IRONY & LITERARY SUBTEXT ====================
        CefrUnit(
            id = "fr_c2_rhetoric",
            unitNumber = 17,
            courseId = "french",
            cefrLevel = "C2",
            examBadge = "DALF C2",
            syllabusDomain = "C2 Subtext • Irony, Understatement & Literary Discourse",
            title = "Unit 17 • Implicit Irony, Subtext & Literary Prose",
            subtitle = "Decoding French litotes, antiphrasis, ne explétif & nuanced rhetorical stance",
            certificationGoal = "Decode subtle irony & implicit critique in DALF C2 press and radio dossiers",
            canDoOutcomes = listOf(
                "Detect French irony, litotes ('ce n'est pas sans risque'), and polite skepticism instantly",
                "Recognize literary 'ne explétif' and inverted conditionals ('Fût-ce...', 'Dût-on...')",
                "Craft razor-sharp, persuasive French commentary with zero heaviness"
            ),
            xpReward = 220L,
            examBlueprint = CurriculumBuilders.dalfC2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Reading Between the Lines: Litotes & Irony",
                    syllabusTag = "DALF C2 • PRAGMATIC SUBTEXT",
                    conceptExplanation = "French intellectual culture adores understatement (la litote) and dry irony! Saying 'Il n'est pas interdit de penser que...' actually means 'It is VERY reasonable to think...'; saying 'Peu s'en faut' means 'Almost!'.",
                    tableHeaders = listOf("French Subtext", "Surface Literal", "True C2 Meaning"),
                    tableRows = listOf(
                        ConceptTableRow("Ce n'est pas sans risque", "It is not without risk", "It carries serious risk!"),
                        ConceptTableRow("On ne saurait ignorer", "One could not ignore", "We absolutely MUST recognize"),
                        ConceptTableRow("Force est d'admettre", "Force is to admit", "We have no choice but to admit"),
                        ConceptTableRow("Gageons que...", "Let us wager that...", "Let's bet / we can expect that...")
                    ),
                    workedExamples = listOf(
                        "On ne saurait ignorer les fractures territoriales que révèle cette étude." to "One cannot ignore the territorial divides revealed by this study.",
                        "Ce choix n'est pas sans conséquence sur la cohésion sociale." to "This choice carries major consequences for social cohesion."
                    ),
                    commonMistake = "Misreading 'On ne saurait...' as 'One wouldn't know how to'",
                    examCorrectForm = "'On ne saurait + infinitive' = formal literary 'One cannot possibly...'",
                    checkQuestion = "What does the formal C2 litote 'On ne saurait nier son importance' mean?",
                    checkOptions = listOf("Its importance cannot possibly be denied (it is undeniable)", "Nobody knows why it matters", "It is completely unimportant", "People should deny it"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Brillant! Literary 'ne saurait' (without 'pas'!) is pure C2 French elegance."
                ),
                TeachingSlide(
                    title = "2. Formal Literary Markers: Ne Explétif & Inversion",
                    syllabusTag = "DALF C2 • HIGH-REGISTER SYNTAX",
                    conceptExplanation = "In DALF C2 readings, you will spot the 'ne explétif' — a tiny 'ne' (with NO 'pas'!) that does NOT make the sentence negative, used after 'avant que', 'craindre que', and 'plus... que' for literary polish.",
                    tableHeaders = listOf("Literary Trigger", "Example With Ne Explétif", "Meaning (Positive!)"),
                    tableRows = listOf(
                        ConceptTableRow("craindre que", "Je crains qu'il ne soit trop tard.", "I fear it may be too late."),
                        ConceptTableRow("avant que", "Agissons avant que la crise ne s'aggrave.", "Let's act before the crisis worsens."),
                        ConceptTableRow("à moins que", "À moins qu'un accord ne voie le jour...", "Unless an agreement emerges...")
                    ),
                    workedExamples = listOf(
                        "Il est à craindre que cet équilibre fragile ne se rompe." to "It is to be feared that this fragile balance may break.",
                        "Agissons avant que les inégalités ne se creusent davantage." to "Let us act before inequalities widen further."
                    ),
                    commonMistake = "Thinking 'Je crains qu'il ne vienne' means 'I fear he will NOT come'",
                    examCorrectForm = "No 'pas' = positive meaning! ('I fear he WILL come' — to negate, add 'pas': 'ne vienne pas')",
                    checkQuestion = "What does 'Je crains que le délai ne soit trop court' mean?",
                    checkOptions = listOf("I fear the deadline IS too short", "I fear the deadline is NOT short enough", "I hope the deadline is short", "The deadline was already extended"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Mastery! The lone 'ne' is purely stylistic (ne explétif) — the clause is positive."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Ne Explétif Is NOT Negative", "Without 'pas', the lone 'ne' after craindre que / avant que / à moins que adds pure stylistic elegance.", "À moins qu'une réforme ne soit engagée...", "Unless a reform is launched..."),
                GrammarRuleNote("Literary 'On ne saurait'", "Uses conditional of 'savoir' + lone 'ne' to express 'one cannot possibly'.", "On ne saurait réduire la culture à une marchandise.", "One cannot reduce culture to a commodity.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_c2_rhetoric", "C2", "DALF C2", 175L, "Irony & Literary Subtext"),
            flashcards = listOf(
                FlashcardItem("frr1", "on ne saurait (+ inf.)", "one cannot possibly", "ohn nuh soh-REH", "C2", "Literary Modal", "On ne saurait négliger ce facteur décisif.", "One cannot possibly neglect this decisive factor.", "Drop 'pas' — pure DALF C2 polish."),
                FlashcardItem("frr2", "il est à craindre que", "it is to be feared that", "eel eh tah KRAHN-druh kuh", "C2", "Formal Phrase", "Il est à craindre que le fossé ne se creuse.", "It is to be feared that the gap may widen.", "Pairs with subjunctive + ne explétif."),
                FlashcardItem("frr3", "à moins que (+ subjonctif)", "unless", "ah mwahn kuh", "C2", "Conjunction", "À moins qu'un consensus ne se dégage...", "Unless a consensus emerges...", "Governs Subjunctive + optional ne explétif."),
                FlashcardItem("frr4", "se creuser (un fossé)", "to widen (a gap)", "suh kruh-ZAY", "C2", "Metaphor", "Sans action publique, les écarts risquent de se creuser.", "Without public action, gaps risk widening.", "Frequent in DALF C2 socioeconomic dossiers.")
            ),
            quizQuestions = listOf(
                QuizQuestion("frrq1", "Translate accurately: 'Agissons avant que la situation ne se dégrade.'", "Ne Explétif", listOf("Let's act before the situation worsens", "Let's act before the situation fails to worsen", "The situation will never worsen", "We acted after it worsened"), 0, "The lone 'ne' after 'avant que' is expletive, not negative.", "C2"),
                QuizQuestion("frrq2", "Which sentence correctly uses literary 'on ne saurait'?", "C2 Register", listOf("On ne saurait ignorer cet avertissement.", "On ne saurait pas ignorer.", "On saurait ne ignorer.", "On ne sait ignorer."), 0, "'ne saurait' omits 'pas' + infinitive.", "C2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frrs1", "One cannot reduce culture to a commodity.", listOf("On", "ne", "saurait", "réduire", "la", "culture", "à", "une", "marchandise"), listOf("pas", "hier"), "C2")
            ),
            speakingPhrases = listOf(
                "On ne saurait réduire la culture à une simple marchandise" to "One cannot reduce culture to a mere commodity",
                "Il est à craindre que ce fossé ne se creuse davantage" to "It is to be feared that this gap may widen further"
            ),
            listeningPrompts = listOf(
                ListeningItem("frrl1", "On ne saurait sous-estimer l'apport de la recherche publique ; il est à craindre que sa fragilisation ne compromette notre souveraineté scientifique.", "What does the commentator warn about?", listOf("Weakening public research could jeopardize scientific sovereignty", "Public research is unimportant", "Scientific sovereignty is already guaranteed", "Private labs are banned"), 0, "One cannot underestimate the contribution of public research; it is to be feared that weakening it could jeopardize our scientific sovereignty.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DALF C2 • Literary & Editorial Subtext",
                passageTitle = "Éloge de la lenteur intellectuelle",
                passageText = "À l'ère de la réaction instantanée, il n'est pas interdit de penser que la précipitation nuit à la nuance. On ne saurait bâtir une pensée féconde sans ménager des espaces de recul, à moins que l'on ne se résigne au vacarme permanent.",
                question = "What is the author advocating through the litotes 'il n'est pas interdit de penser'?",
                options = listOf("Creating deliberate space for slow reflection rather than instant reaction", "Banning all public commentary", "Speeding up intellectual reactions", "Resigning to constant noise"),
                correctIndex = 0,
                explanation = "The understatement strongly argues for slow reflection and distance ('des espaces de recul')."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DALF C2 • Rhetorical Commentary",
                scenarioPrompt = "Write 2–3 C2 sentences defending slow, deep reading using 'on ne saurait' and 'à moins que / avant que + ne explétif'.",
                requiredPoints = listOf("Use 'On ne saurait + infinitif'", "Use 'à moins que' or 'avant que' with Subjunctive + ne explétif", "Maintain poised, editorial elegance"),
                modelAnswer = "On ne saurait résumer l'apprentissage à la simple consommation de résumés rapides. Il est à craindre que la lecture approfondie ne s'efface, à moins que l'école ne réhabilite pleinement le goût du temps long.",
                wordTarget = "35–45 words"
            )
        ),

        // ==================== C2 UNIT 18: INTEGRATED DALF C2 CAPSTONE ====================
        CefrUnit(
            id = "fr_c2_mastery",
            unitNumber = 18,
            courseId = "french",
            cefrLevel = "C2",
            examBadge = "DALF C2",
            syllabusDomain = "C2 Capstone • Integrated Dossier Synthesis & Jury Defense",
            title = "Unit 18 • Integrated DALF C2 Dossier & Jury Mastery",
            subtitle = "700-word executive dossier production, 15m monologue & high-level jury debate",
            certificationGoal = "Achieve full DALF C2 (Diplôme Approfondi de Langue Française — Maîtrise)",
            canDoOutcomes = listOf(
                "Execute the unique 2-part integrated DALF C2 format (Written Dossier + Oral Dossier)",
                "Adopt any mandated editorial persona (editorialist, policy advisor, keynote speaker)",
                "Lead a lively 15-minute C2 jury debate with elegance, humor, and precision"
            ),
            xpReward = 250L,
            examBlueprint = CurriculumBuilders.dalfC2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Mastering the Integrated DALF C2 Exam Pattern",
                    syllabusTag = "DALF C2 • OFFICIAL ARCHITECTURE",
                    conceptExplanation = "DALF C2 has ONLY TWO massive integrated tests (50 pts each): 1) Written Comprehension & Production (3h30 — read a 2,000-word dossier and write a 700-word article/speech/report), and 2) Oral Comprehension & Production (listen twice to a 15m radio recording, prep 1h, deliver a summary + monologue + live jury debate!).",
                    tableHeaders = listOf("DALF C2 Test", "Duration & Score", "Winning Key"),
                    tableRows = listOf(
                        ConceptTableRow("Écrit Intégré", "3h30 • 50 points", "Adopt the exact persona (editorial, report, manifesto) + cite dossier organically"),
                        ConceptTableRow("Oral Intégré", "1h prep + 30m • 50 points", "Part 1: Neutral summary (5–10m) • Part 2: Personal stance (10m) • Part 3: Jury debate (10m)")
                    ),
                    workedExamples = listOf(
                        "À la lumière des documents analysés, une troisième voie se dessine." to "In light of the analyzed documents, a third path emerges.",
                        "Permettez-moi d'éclairer ce paradoxe sous un angle complémentaire." to "Allow me to illuminate this paradox from a complementary angle."
                    ),
                    commonMistake = "Forgetting to adopt the requested genre/persona in the 700-word written task",
                    examCorrectForm = "Match title, tone, and address to the prompt (e.g., 'Chers lecteurs' for an editorial vs 'Mesdames, Messieurs' for a keynote!)",
                    checkQuestion = "What are the three steps of the DALF C2 Oral Exam after listening to the 15-minute broadcast?",
                    checkOptions = listOf("Neutral account of the audio -> Personal argumentative stance -> Live jury debate", "Reading aloud a poem -> Spelling words -> Dictation", "Grammar worksheet -> Fill in blanks -> Translation", "Small talk only"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Exact! Compte rendu neutre -> Point de vue argumenté -> Débat avec le jury."
                ),
                TeachingSlide(
                    title = "2. Commanding the C2 Jury Debate With Poise",
                    syllabusTag = "DALF C2 • EXECUTIVE INTERACTION",
                    conceptExplanation = "At C2, the jury tests whether you can think on your feet like an educated Francophone intellectual — reframing tough questions gracefully and weaving subtle metaphors naturally.",
                    tableHeaders = listOf("Jury Challenge", "C2 Master Response", "Nuance"),
                    tableRows = listOf(
                        ConceptTableRow("Tough question", "Votre question touche précisément au cœur du paradoxe.", "Welcomes complexity"),
                        ConceptTableRow("Reframing", "Encore faut-il distinguer entre X et Y.", "C2 analytical sharpness"),
                        ConceptTableRow("Synthesizing", "Tout l'enjeu consiste dès lors à concilier...", "Executive synthesis")
                    ),
                    workedExamples = listOf(
                        "Votre objection touche précisément au cœur du paradoxe." to "Your objection touches precisely the heart of the paradox.",
                        "Encore faut-il distinguer l'efficacité immédiate de la légitimité durable." to "Yet one must distinguish immediate efficiency from lasting legitimacy."
                    ),
                    commonMistake = "Getting flustered or repeating the exact same argument louder",
                    examCorrectForm = "Validate the nuance ('Votre question touche au cœur du paradoxe') and elevate the frame with 'Encore faut-il distinguer...'",
                    checkQuestion = "What does the inverted C2 opener 'Encore faut-il distinguer...' accomplish?",
                    checkOptions = listOf("Introduces a vital, sharp distinction ('Still, one must distinguish...')", "Asks the jury to repeat a word", "Ends the conversation abruptly", "Expresses complete confusion"),
                    checkCorrectIndex = 0,
                    checkFeedback = "C2 perfection! 'Encore faut-il + infinitif' is an iconic marker of top-tier French argumentation."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Encore faut-il + Infinitif", "High-register inversion expressing 'still, one must first...' — beloved by DALF C2 juries.", "Encore faut-il définir des critères transparents.", "Still, one must define transparent criteria."),
                GrammarRuleNote("Se dessiner (To Emerge)", "Elegant figurative verb for trends, solutions, or consensuses.", "Une nouvelle approche se dessine progressivement.", "A new approach is gradually emerging.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_c2_mastery", "C2", "DALF C2", 190L, "Integrated DALF C2 Mastery"),
            flashcards = listOf(
                FlashcardItem("frmx1", "encore faut-il (+ inf.)", "still, one must...", "ahn-KOHR foh-teel", "C2", "Inversion", "Encore faut-il évaluer l'impact social réel.", "Still, one must assess the real social impact.", "Signature DALF C2 analytical pivot."),
                FlashcardItem("frmx2", "se dessiner", "to emerge / take shape", "suh deh-see-NAY", "C2", "Figurative Verb", "Un nouvel équilibre se dessine à l'horizon.", "A new balance is taking shape on the horizon.", "Polished journalistic & academic verb."),
                FlashcardItem("frmx3", "concilier", "to reconcile / balance", "kohn-see-LYAY", "C2", "Verb", "Tout l'enjeu consiste à concilier progrès et éthique.", "The whole challenge lies in reconciling progress and ethics.", "Classic DALF C2 thesis synthesis verb."),
                FlashcardItem("frmx4", "au cœur du paradoxe", "at the heart of the paradox", "oh kuhr dyoo pah-rah-DOKS", "C2", "Debate Phrase", "Votre remarque touche au cœur du paradoxe.", "Your remark touches the heart of the paradox.", "Executive poise for DALF C2 jury debate.")
            ),
            quizQuestions = listOf(
                QuizQuestion("frmxq1", "Complete the inverted C2 analytical caution:", "___ distinguer l'urgence de l'essentiel.", listOf("Encore faut-il", "Il faut encore que", "Déjà il faut", "Toujours faut"), 0, "'Encore faut-il + infinitif' is a hallmark C2 French structure.", "C2"),
                QuizQuestion("frmxq2", "Which verb best expresses 'reconciling two competing goals' in DALF C2?", "Tout l'enjeu consiste à ___ liberté et sécurité.", listOf("concilier", "manger", "oublier", "répéter"), 0, "'concilier' is the exact French verb for harmonizing two tensions.", "C2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frmxs1", "The whole challenge lies in reconciling progress and ethics.", listOf("Tout", "l'enjeu", "consiste", "à", "concilier", "progrès", "et", "éthique"), listOf("hier", "billet"), "C2")
            ),
            speakingPhrases = listOf(
                "Votre question touche précisément au cœur du paradoxe" to "Your question touches precisely the heart of the paradox",
                "Tout l'enjeu consiste dès lors à concilier innovation et éthique" to "The whole challenge therefore lies in reconciling innovation and ethics"
            ),
            listeningPrompts = listOf(
                ListeningItem("frmxl1", "À la lumière de cette enquête, une troisième voie se dessine : encore faut-il concilier l'audace technologique avec une gouvernance démocratique exigeante.", "What third path does the speaker outline?", listOf("Combining technological boldness with demanding democratic governance", "Abandoning all technology", "Removing democratic governance", "Repeating old failed methods"), 0, "In light of this investigation, a third path emerges: still, one must reconcile technological boldness with demanding democratic governance.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DALF C2 • Capstone Integrated Synthesis",
                passageTitle = "Gouverner l'innovation au XXIe siècle",
                passageText = "Si deux camps s'opposent bruyamment entre techno-enthousiasme et rejet systématique, une voie médiane se dessine. Encore faut-il dépasser les slogans pour concilier souveraineté numérique, sobriété écologique et contrôle citoyen.",
                question = "What does the author recommend to move past polarized slogans?",
                options = listOf("A middle path reconciling digital sovereignty, ecological sobriety, and citizen oversight", "Choosing pure rejection of technology", "Adopting uncritical techno-enthusiasm", "Increasing public slogans"),
                correctIndex = 0,
                explanation = "'concilier souveraineté numérique, sobriété écologique et contrôle citoyen'."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DALF C2 • Executive Capstone Closing",
                scenarioPrompt = "Write a 3-sentence DALF C2 keynote conclusion synthesizing innovation and human responsibility.",
                requiredPoints = listOf("Use 'Encore faut-il + infinitif'", "Use 'concilier' or 'se dessiner'", "Deliver an unforgettable, authoritative C2 finish"),
                modelAnswer = "À la lumière de ces débats, une conviction claire se dessine : le progrès technique n'est jamais une fatalité. Encore faut-il assumer nos choix collectifs afin de concilier audace scientifique et dignité humaine. C'est à cette aune que se mesurera notre réussite.",
                wordTarget = "40–55 words"
            )
        )
    )
}
