package com.example.data

internal object GermanCurriculumPart1 {

    val units: List<CefrUnit> = listOf(
        // ==================== A1 UNIT 1: VERY BASICS ====================
        CefrUnit(
            id = "de_a1_foundations",
            unitNumber = 1,
            courseId = "german",
            cefrLevel = "A1",
            examBadge = "Goethe-Zertifikat A1",
            syllabusDomain = "Foundations • Sounds, Alphabet, Numbers & Core Verbs",
            title = "Unit 1 • Alphabet, Umlauts, Numbers & Sein/Haben",
            subtitle = "Master German sounds (ä/ö/ü/ß/ei/ie), pronouns & verb foundations from zero",
            certificationGoal = "Goethe A1 Sprechen Teil 1: Spell your name, state numbers & introduce yourself",
            canDoOutcomes = listOf(
                "Pronounce German umlauts (ä, ö, ü), ß, and key vowel pairs (ei vs ie) accurately",
                "Spell your name & email aloud for Goethe A1 Sprechen Teil 1",
                "Conjugate the two backbone verbs 'sein' (to be) and 'haben' (to have)"
            ),
            xpReward = 55L,
            examBlueprint = CurriculumBuilders.goetheA1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. German Sounds, Umlauts & Spelling",
                    syllabusTag = "GOETHE A1 • PHONETICS & SPRECHEN TEIL 1",
                    conceptExplanation = "German spelling is highly phonetic! Learn four special letters (ä, ö, ü, ß) and two golden vowel rules: 'ei' always sounds like English 'eye' (mein), while 'ie' sounds like long 'ee' (wie). Also, 'w' sounds like English 'v', and 'v' usually sounds like 'f'.",
                    tableHeaders = listOf("Letter / Pair", "Sound Rule", "Exam Example"),
                    tableRows = listOf(
                        ConceptTableRow("ei vs ie", "ei = 'eye' • ie = 'ee'", "mein (my) • wie (how)"),
                        ConceptTableRow("ä / ö / ü", "eh / rounded eh / rounded ee", "spät • schön • müde"),
                        ConceptTableRow("ß (Eszett)", "Sharp double 'ss'", "Ich heiße • Straße"),
                        ConceptTableRow("w / v / z", "w='v', v='f', z='ts'", "Wasser • vier • zehn")
                    ),
                    workedExamples = listOf(
                        "Hallo! Ich heiße Anna und komme aus Indien." to "Hello! My name is Anna and I come from India.",
                        "Meine Telefonnummer ist null-eins-sieben-zwei." to "My phone number is 0-1-7-2."
                    ),
                    commonMistake = "Pronouncing 'wie' like 'why' or 'Wasser' with an English W",
                    examCorrectForm = "'wie' = 'vee' (long ee), 'Wasser' = 'VAH-ser'",
                    checkQuestion = "How is the German vowel pair 'ie' in 'wie' and 'vier' pronounced?",
                    checkOptions = listOf("Like long 'ee' (vee / feer)", "Like English 'eye'", "Silent", "Like 'oo'"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Spot on! Look at the second letter: i-E sounds like 'ee', while e-I sounds like 'eye'."
                ),
                TeachingSlide(
                    title = "2. Pronouns & The Backbone Verbs: sein & haben",
                    syllabusTag = "GOETHE A1 • CORE VERB CONJUGATION",
                    conceptExplanation = "Before building any sentence, master 'sein' (to be) and 'haben' (to have). Always remember German has two 'you' forms: informal 'du' (friends/family) and formal 'Sie' (always capitalized — required with Goethe A1 examiners and strangers).",
                    tableHeaders = listOf("Pronoun", "sein (to be)", "haben (to have)"),
                    tableRows = listOf(
                        ConceptTableRow("ich (I)", "ich bin", "ich habe"),
                        ConceptTableRow("du (you, informal)", "du bist", "du hast"),
                        ConceptTableRow("er / sie / es", "er ist", "er hat"),
                        ConceptTableRow("wir / Sie (formal)", "wir/Sie sind", "wir/Sie haben")
                    ),
                    workedExamples = listOf(
                        "Ich bin zwanzig Jahre alt und ich habe einen Bruder." to "I am twenty years old and I have one brother.",
                        "Sind Sie Herr Weber?" to "Are you Mr. Weber? (formal)"
                    ),
                    commonMistake = "Ich habe 25 Jahre alt (copying French/Spanish)",
                    examCorrectForm = "Ich bin 25 Jahre alt (German uses 'sein' for age!)",
                    checkQuestion = "Which sentence correctly states your age in Goethe A1?",
                    checkOptions = listOf("Ich bin fünfundzwanzig Jahre alt.", "Ich habe fünfundzwanzig Jahre alt.", "Ich sind fünfundzwanzig Jahre.", "Du ist fünfundzwanzig."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Correct! German uses 'sein' (ich bin) for age, professions, and nationalities."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Pronunciation Anchor: ei vs ie", "Remember: pronounce the SECOND vowel's English name! ei -> 'eye', ie -> 'ee'.", "Ich heiße Marie und wohne in Wien.", "My name is Marie and I live in Vienna."),
                GrammarRuleNote("Verb-Second (V2) Golden Rule", "In every standard German statement, the conjugated verb MUST sit in Position 2.", "Heute bin ich in Berlin.", "Today I am in Berlin.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_a1_foundations", "A1", "Goethe A1", 50L, "Sounds, Numbers & Sein/Haben"),
            flashcards = listOf(
                FlashcardItem("def1", "Ich heiße...", "My name is...", "ikh HY-seh", "A1", "Phrase", "Hallo, ich heiße Priya.", "Hello, my name is Priya.", "Always use 'Ich heiße' or 'Mein Name ist' in A1 Sprechen Teil 1."),
                FlashcardItem("def2", "sein (ich bin)", "to be (I am)", "zine / ikh bin", "A1", "Verb", "Ich bin Studentin und komme aus Mumbai.", "I am a student and come from Mumbai.", "Irregular backbone verb used for age, jobs & origin."),
                FlashcardItem("def3", "haben (ich habe)", "to have (I have)", "HAH-ben", "A1", "Verb", "Ich habe eine Frage.", "I have a question.", "Essential for possession & later Perfekt tense."),
                FlashcardItem("def4", "buchstabieren", "to spell", "bookh-shtah-BEE-ren", "A1", "Verb", "Können Sie Ihren Namen bitte buchstabieren?", "Can you please spell your name?", "Examiners ALWAYS ask you to spell your surname in Goethe A1!"),
                FlashcardItem("def5", "die Telefonnummer", "the phone number", "dee teh-leh-FOHN-noom-mer", "A1", "Noun (f)", "Wie ist Ihre Telefonnummer?", "What is your phone number?", "Tested in both A1 Hören Teil 1 and Sprechen Teil 1.")
            ),
            quizQuestions = listOf(
                QuizQuestion("defq1", "Choose the correct conjugation of 'sein' with formal 'Sie':", "Woher ___ Sie?", listOf("sind", "bist", "ist", "bin"), 0, "Formal 'Sie' always uses 'sind' (same as 'wir').", "A1"),
                QuizQuestion("defq2", "What does the Goethe A1 examiner ask when saying 'Buchstabieren Sie bitte Ihren Nachnamen'?", "Sprechen Teil 1", listOf("Please spell your last name", "Please write your address", "Please count to ten", "Please close the door"), 0, "'buchstabieren' means to spell letter-by-letter.", "A1"),
                QuizQuestion("defq3", "Select the correct form of 'haben' for 'du':", "___ du Zeit?", listOf("Hast", "Habst", "Hat", "Haben"), 0, "'haben' drops the 'b' in 'du hast' and 'er/sie/es hat'.", "A1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("defs1", "Hello, I am Maria and I come from Delhi.", listOf("Hallo", "ich", "bin", "Maria", "und", "komme", "aus", "Delhi"), listOf("bist", "haben"), "A1"),
                SentenceChallenge("defs2", "I have a question.", listOf("Ich", "habe", "eine", "Frage"), listOf("bin", "hast"), "A1")
            ),
            speakingPhrases = listOf(
                "Hallo ich heiße Lukas und ich bin Student" to "Hello my name is Lukas and I am a student",
                "Ich komme aus Indien und ich wohne in Berlin" to "I come from India and I live in Berlin",
                "Können Sie das bitte buchstabieren?" to "Can you please spell that?"
            ),
            listeningPrompts = listOf(
                ListeningItem("defl1", "Guten Tag! Mein Name ist Jonas Weber, W-E-B-E-R. Ich bin vierundzwanzig Jahre alt und komme aus Österreich.", "How old is Jonas Weber and where is he from?", listOf("24 years old, from Austria", "42 years old, from Germany", "14 years old, from Switzerland", "20 years old, from France"), 0, "Good day! My name is Jonas Weber, W-E-B-E-R. I am 24 years old and come from Austria."),
                ListeningItem("defl2", "Entschuldigung, wie ist Ihre Telefonnummer? Null-eins-sieben-fünf, drei-zwei-neun.", "What information is being exchanged?", listOf("A phone number", "A train platform", "A meal price", "A birthday date"), 0, "Excuse me, what is your phone number? 0-1-7-5, 3-2-9.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe A1 • Lesen Teil 1 (Personal Profile)",
                passageTitle = "Willkommen im Deutschkurs!",
                passageText = "Hallo! Ich heiße Sara Klein. Ich bin 28 Jahre alt und wohne in München. Ich bin Ärztin von Beruf. Ich spreche Deutsch, Englisch und ein bisschen Französisch. Meine E-Mail ist sara.klein@mail.de.",
                question = "What is Sara Klein's profession and where does she live?",
                options = listOf("She is a doctor living in Munich", "She is a teacher living in Berlin", "She is a student living in Vienna", "She is an engineer living in Hamburg"),
                correctIndex = 0,
                explanation = "'Ich bin Ärztin von Beruf' = I am a doctor by profession; 'wohne in München' = live in Munich."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe A1 • Schreiben Teil 1 (Form & Self-Intro)",
                scenarioPrompt = "Introduce yourself in 3–4 short German sentences for a language school registration card.",
                requiredPoints = listOf("State your name (Ich heiße...)", "State your age or origin (Ich bin... / Ich komme aus...)", "Mention one language you speak (Ich spreche...)"),
                modelAnswer = "Hallo! Ich heiße Aarav Sharma. Ich bin 26 Jahre alt und komme aus Indien. Ich wohne jetzt in Berlin und spreche Englisch, Hindi und ein bisschen Deutsch.",
                wordTarget = "25–35 words"
            )
        ),

        // ==================== A1 UNIT 2: ARTICLES, REGULAR VERBS & TRANSIT ====================
        CefrUnit(
            id = "de_a1_core",
            unitNumber = 2,
            courseId = "german",
            cefrLevel = "A1",
            examBadge = "Goethe-Zertifikat A1",
            syllabusDomain = "A1 Survival • Noun Genders, Regular Verbs & Transit",
            title = "Unit 2 • Gender (der/die/das), Café & Transit",
            subtitle = "Articles, regular verb endings (-e/-st/-t/-en), formal Sie & buying tickets",
            certificationGoal = "Pass Goethe A1 Hören & Sprechen role-plays in cafés and stations",
            canDoOutcomes = listOf(
                "Identify masculine (der), feminine (die), and neuter (das) noun patterns",
                "Conjugate regular present-tense verbs cleanly for every subject",
                "Order food, ask directions, and buy train tickets politely with 'Sie'"
            ),
            xpReward = 60L,
            examBlueprint = CurriculumBuilders.goetheA1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Three Genders: der, die, das (With Shortcuts!)",
                    syllabusTag = "GOETHE A1 • NOUN ARTICLES",
                    conceptExplanation = "Every German noun is capitalized and has a grammatical gender: masculine (der), feminine (die), or neuter (das). Plural is ALWAYS 'die'. Use suffix shortcuts to predict gender reliably on exams!",
                    tableHeaders = listOf("Article", "Indefinite", "Reliable Suffixes"),
                    tableRows = listOf(
                        ConceptTableRow("der (Masc.)", "ein", "-er, -ig, -ling, days/months"),
                        ConceptTableRow("die (Fem.)", "eine", "-ung, -heit, -keit, -ion, -e (90%)"),
                        ConceptTableRow("das (Neut.)", "ein", "-chen, -lein, -ment, -um"),
                        ConceptTableRow("die (Plural)", "— (keine)", "All plural nouns take 'die'")
                    ),
                    workedExamples = listOf(
                        "Wo ist der Bahnhof, bitte?" to "Where is the train station, please?",
                        "Die Rechnung, bitte! Ich brauche eine Fahrkarte." to "The bill, please! I need a ticket."
                    ),
                    commonMistake = "Learning 'Bahnhof' without its article 'der'",
                    examCorrectForm = "Always learn noun + article together: 'der Bahnhof', 'die Rechnung'",
                    checkQuestion = "Which definite article does 'Rechnung' (ending in -ung) ALWAYS take?",
                    checkOptions = listOf("die Rechnung", "der Rechnung", "das Rechnung", "dem Rechnung"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Yes! 100% of German nouns ending in -ung are feminine ('die')."
                ),
                TeachingSlide(
                    title = "2. Regular Verb Conjugation (e-st-t-en Pattern)",
                    syllabusTag = "GOETHE A1 • PRESENT TENSE",
                    conceptExplanation = "To conjugate regular verbs like 'brauchen' (to need) or 'verstehen' (to understand), drop '-en' to find the stem ('brauch-'), then attach the magic endings: e - st - t - en - t - en.",
                    tableHeaders = listOf("Subject", "Ending", "brauchen (to need)"),
                    tableRows = listOf(
                        ConceptTableRow("ich", "-e", "ich brauche"),
                        ConceptTableRow("du", "-st", "du brauchst"),
                        ConceptTableRow("er / sie / es", "-t", "er braucht"),
                        ConceptTableRow("wir / Sie", "-en", "wir/Sie brauchen")
                    ),
                    workedExamples = listOf(
                        "Ich brauche eine Fahrkarte nach Berlin." to "I need a ticket to Berlin.",
                        "Entschuldigung, ich verstehe nicht." to "Excuse me, I do not understand."
                    ),
                    commonMistake = "Saying 'Ich brauchen eine Fahrkarte'",
                    examCorrectForm = "'ich' ALWAYS takes '-e': 'Ich brauche eine Fahrkarte.'",
                    checkQuestion = "Fill the blank: 'Entschuldigung, ich ___ Sie nicht.' (verstehen)",
                    checkOptions = listOf("verstehe", "verstehst", "verstehen", "versteht"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Great! Stem 'versteh-' + '-e' for 'ich' = 'ich verstehe'."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Always Pair Nouns With Gender", "Every German noun has a fixed gender: der (m), die (f), das (n). Nouns ending in -ung are always feminine.", "Wo ist der Bahnhof? • Die Rechnung, bitte!", "Where is the train station? • The bill, please!"),
                GrammarRuleNote("Formal 'Sie' in Goethe A1 Exams", "Address examiners and strangers with capitalized 'Sie' and the '-en' verb ending.", "Guten Morgen, wie geht es Ihnen?", "Good morning, how are you? (formal)")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_a1_core", "A1", "Goethe A1", 55L, "Gender, Café & Transit"),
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
                "Guten Morgen ich brauche eine Fahrkarte nach Berlin" to "Good morning, I need a ticket to Berlin",
                "Wo ist der Bahnhof bitte" to "Where is the train station, please?",
                "Die Rechnung bitte" to "The bill, please!"
            ),
            listeningPrompts = listOf(
                ListeningItem("del1", "Entschuldigung, wo ist der Bahnhof? Ich brauche eine Fahrkarte nach Berlin.", "What is the speaker looking for?", listOf("A hotel room", "The train station & a ticket", "A restaurant bill", "A doctor"), 1, "Excuse me, where is the train station? I need a ticket to Berlin."),
                ListeningItem("del2", "Guten Morgen! Ich möchte einen Kaffee und ein Wasser, bitte.", "What did the speaker order?", listOf("Tea and bread", "Coffee and water", "Juice and cake", "Only water"), 1, "Good morning! I would like a coffee and a water, please.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe A1 • Lesen Teil 2 (Station Notice)",
                passageTitle = "Information Hauptbahnhof",
                passageText = "Liebe Reisende: Der Fahrkartenschalter ist von 06:00 bis 22:00 Uhr geöffnet. Am Sonntag schließt der Schalter um 20:00 Uhr. Fahrkarten nach Berlin kosten heute nur 29 Euro am Automaten.",
                question = "When does the ticket counter close on Sunday?",
                options = listOf("At 8:00 PM (20:00)", "At 10:00 PM (22:00)", "At 6:00 AM (06:00)", "It is closed all day"),
                correctIndex = 0,
                explanation = "'Am Sonntag schließt der Schalter um 20:00 Uhr' = On Sunday the counter closes at 20:00 (8 PM)."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe A1 • Schreiben Teil 2 (Short Message)",
                scenarioPrompt = "Write a short message to a tourist office in Berlin asking for hotel & station info.",
                requiredPoints = listOf("Formal greeting (Sehr geehrte Damen und Herren)", "Say when you arrive in Berlin", "Ask where the central station / hotel is", "Polite closing (Mit freundlichen Grüßen)"),
                modelAnswer = "Sehr geehrte Damen und Herren, ich komme am Montag nach Berlin. Ich brauche ein Zimmer für drei Nächte. Wo ist der Hauptbahnhof? Vielen Dank! Mit freundlichen Grüßen, Nina.",
                wordTarget = "30–40 words"
            )
        ),

        // ==================== A1 UNIT 3: ACCUSATIVE, TIME & SEPARABLE VERBS ====================
        CefrUnit(
            id = "de_a1_daily",
            unitNumber = 3,
            courseId = "german",
            cefrLevel = "A1",
            examBadge = "Goethe-Zertifikat A1",
            syllabusDomain = "A1 Everyday • Accusative Case, Time & Separable Verbs",
            title = "Unit 3 • Accusative (den/einen), Time & Separable Verbs",
            subtitle = "Direct objects, telling time, daily routine & separable prefixes (aufstehen/einkaufen)",
            certificationGoal = "Master Goethe A1 Lesen & Schreiben daily schedules and requests",
            canDoOutcomes = listOf(
                "Transform masculine 'der/ein' into Accusative 'den/einen' for direct objects",
                "Use separable verbs correctly by placing the prefix at the very end",
                "Discuss daily schedules, clock times, and shopping needs accurately"
            ),
            xpReward = 65L,
            examBlueprint = CurriculumBuilders.goetheA1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. The Accusative Case: Only Masculine Changes!",
                    syllabusTag = "GOETHE A1 • ACCUSATIVE OBJECTS",
                    conceptExplanation = "Whenever a noun receives the action of a verb (direct object — e.g., I drink a coffee, I buy a ticket), use the Accusative case. Great news: feminine (die/eine) and neuter (das/ein) DO NOT CHANGE! Only masculine changes: der → den, ein → einen, kein → keinen.",
                    tableHeaders = listOf("Gender", "Nominative (Subject)", "Accusative (Object)"),
                    tableRows = listOf(
                        ConceptTableRow("Masculine ★", "der / ein Kaffee", "den / einen Kaffee"),
                        ConceptTableRow("Feminine", "die / eine Suppe", "die / eine Suppe"),
                        ConceptTableRow("Neuter", "das / ein Wasser", "das / ein Wasser"),
                        ConceptTableRow("Plural", "die Äpfel", "die Äpfel")
                    ),
                    workedExamples = listOf(
                        "Ich trinke einen Kaffee und esse einen Apfel." to "I drink a coffee and eat an apple.",
                        "Ich habe keinen Termin am Freitag." to "I have no appointment on Friday."
                    ),
                    commonMistake = "Ich möchte ein Kaffee, bitte (missing -en on masculine object!)",
                    examCorrectForm = "Ich möchte einen Kaffee, bitte (der Kaffee -> einen Kaffee)",
                    checkQuestion = "'der Salat' is masculine. Complete: 'Ich esse ___ Salat.'",
                    checkOptions = listOf("einen", "ein", "eine", "der"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Exactly! Direct object + masculine = 'einen' ('Ich esse einen Salat')."
                ),
                TeachingSlide(
                    title = "2. Separable Verbs (Trennbare Verben)",
                    syllabusTag = "GOETHE A1 • DAILY ROUTINE SYNTAX",
                    conceptExplanation = "Many everyday German verbs have a detachable prefix (auf-, ein-, an-, ab-). In a normal present-tense sentence, the verb stem stays in Position 2, and the prefix flies to the VERY END of the sentence!",
                    tableHeaders = listOf("Infinitive", "Meaning", "In a Sentence"),
                    tableRows = listOf(
                        ConceptTableRow("aufstehen", "to wake/get up", "Ich stehe um sieben Uhr auf."),
                        ConceptTableRow("einkaufen", "to go shopping", "Wir kaufen im Supermarkt ein."),
                        ConceptTableRow("anrufen", "to call (phone)", "Sie ruft ihre Mutter an."),
                        ConceptTableRow("abfahren", "to depart", "Der Zug fährt um acht ab.")
                    ),
                    workedExamples = listOf(
                        "Ich stehe jeden Tag um sieben Uhr auf." to "I get up every day at seven o'clock.",
                        "Am Samstag kaufe ich im Supermarkt ein." to "On Saturday I shop at the supermarket."
                    ),
                    commonMistake = "Ich aufstehe um 7 Uhr",
                    examCorrectForm = "Ich stehe um 7 Uhr auf (Prefix goes to the end!)",
                    checkQuestion = "Put 'einkaufen' (to shop) into a present-tense sentence:",
                    checkOptions = listOf("Ich kaufe heute ein.", "Ich einkaufe heute.", "Ein kaufe ich heute.", "Ich kaufe ein heute."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Perfect! Conjugated 'kaufe' in Position 2, prefix 'ein' at the very end."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Accusative Masculine Rule", "Only masculine articles change in the Accusative: der -> den, ein -> einen, kein -> keinen.", "Ich suche den Ausgang.", "I am looking for the exit."),
                GrammarRuleNote("Time Prepositions: um / am / im", "Use 'um' for clock times (um 8 Uhr), 'am' for days (am Montag), and 'im' for months/seasons (im Juli).", "Der Kurs beginnt am Montag um 9 Uhr.", "The course begins on Monday at 9 o'clock.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_a1_daily", "A1", "Goethe A1", 60L, "Accusative & Daily Routine"),
            flashcards = listOf(
                FlashcardItem("dea1", "aufstehen", "to get up", "OWF-shtay-en", "A1", "Separable Verb", "Ich stehe um sieben Uhr auf.", "I get up at seven o'clock.", "Prefix 'auf' moves to the end in main clauses."),
                FlashcardItem("dea2", "einkaufen", "to shop / buy groceries", "INE-kow-fen", "A1", "Separable Verb", "Wir kaufen am Samstag ein.", "We shop on Saturday.", "High-frequency A1 daily routine verb."),
                FlashcardItem("dea3", "anrufen", "to call on the phone", "AHN-roo-fen", "A1", "Separable Verb", "Ich rufe dich morgen an.", "I will call you tomorrow.", "Takes Accusative ('dich / den Arzt')."),
                FlashcardItem("dea4", "der Supermarkt", "the supermarket", "dehr ZOO-per-markt", "A1", "Noun (m)", "Ich suche den Supermarkt.", "I am looking for the supermarket.", "Masculine noun -> 'den Supermarkt' in Accusative."),
                FlashcardItem("dea5", "um sieben Uhr", "at seven o'clock", "oom ZEE-ben oor", "A1", "Time Phrase", "Der Bus fährt um sieben Uhr ab.", "The bus departs at seven o'clock.", "Always pair clock times with 'um'.")
            ),
            quizQuestions = listOf(
                QuizQuestion("deaq1", "Choose the correct Accusative article for masculine 'der Apfel':", "Ich kaufe ___ Apfel.", listOf("einen", "ein", "eine", "der"), 0, "Direct object of 'kaufen' is Accusative; masculine 'ein' becomes 'einen'.", "A1"),
                QuizQuestion("deaq2", "Which preposition pairs with days of the week ('Montag')?", "___ Montag habe ich Zeit.", listOf("Am", "Um", "Im", "Nach"), 0, "Use 'am' + days/parts of day, 'um' + clock times, 'im' + months.", "A1"),
                QuizQuestion("deaq3", "Where does the prefix go for 'abfahren'?", "Der Zug ___ um neun Uhr ___.", listOf("fährt ... ab", "ab ... fährt", "abfährt ... —", "fahren ... ab"), 0, "Separable prefix 'ab' goes to the final position.", "A1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("deas1", "I get up at seven o'clock.", listOf("Ich", "stehe", "um", "sieben", "Uhr", "auf"), listOf("am", "aufstehe"), "A1"),
                SentenceChallenge("deas2", "I am buying an apple.", listOf("Ich", "kaufe", "einen", "Apfel"), listOf("ein", "der"), "A1")
            ),
            speakingPhrases = listOf(
                "Ich stehe jeden Morgen um sieben Uhr auf" to "I get up every morning at seven o'clock",
                "Ich möchte einen Kaffee und einen Apfel bitte" to "I would like a coffee and an apple please"
            ),
            listeningPrompts = listOf(
                ListeningItem("deal1", "Hallo Ben, hier ist Lea. Ich kaufe heute um siebzehn Uhr im Supermarkt ein. Rufst du mich später an?", "When is Lea going shopping?", listOf("At 5:00 PM (17:00)", "At 7:00 AM", "Tomorrow morning", "On Sunday"), 0, "Hi Ben, this is Lea. I am shopping at the supermarket today at 17:00. Will you call me later?")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe A1 • Lesen Teil 3 (Supermarket Sign)",
                passageTitle = "Öffnungszeiten Bäckerei Sonnenschein",
                passageText = "Montag bis Freitag: 06:30 – 18:30 Uhr. Samstag: 07:00 – 14:00 Uhr. Sonntag: geschlossen. Frisches Brot und Kaffee zum Mitnehmen!",
                question = "Can you buy bread at this bakery on Saturday at 15:00?",
                options = listOf("No, it closes at 14:00 on Saturday", "Yes, it is open until 18:30", "Yes, it is open all weekend", "No, it is closed all Saturday"),
                correctIndex = 0,
                explanation = "On Saturday ('Samstag') it is only open from 07:00 to 14:00."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe A1 • Schreiben Teil 2 (Friend Invitation)",
                scenarioPrompt = "Write a short invitation to your friend Tim for a Saturday coffee.",
                requiredPoints = listOf("Greet Tim informally (Lieber Tim)", "Invite him for coffee on Saturday", "Give the exact time (um ... Uhr)", "Sign off warmly (Viele Grüße)"),
                modelAnswer = "Lieber Tim, hast du am Samstag Zeit? Ich möchte einen Kaffee trinken. Wir treffen uns um 15 Uhr am Bahnhof. Ruf mich bitte an! Viele Grüße, Alex.",
                wordTarget = "30 words"
            )
        ),

        // ==================== A2 UNIT 4: MODAL VERBS & APPOINTMENTS ====================
        CefrUnit(
            id = "de_a2_daily",
            unitNumber = 4,
            courseId = "german",
            cefrLevel = "A2",
            examBadge = "Goethe-Zertifikat A2",
            syllabusDomain = "A2 Logistics • Modal Verbs (Satzklammer) & Transit",
            title = "Unit 4 • Modal Verbs (Satzklammer) & Appointments",
            subtitle = "können/müssen/möchten verb bracket, clinic scheduling & train delays",
            certificationGoal = "Pass Goethe A2 Schreiben Teil 2 appointment emails & Hören announcements",
            canDoOutcomes = listOf(
                "Build accurate modal verb brackets (Satzklammer) with infinitive at the end",
                "Reschedule doctor or office appointments politely via email and phone",
                "Decode rapid train/flight delay announcements in Goethe A2 Hören"
            ),
            xpReward = 80L,
            examBlueprint = CurriculumBuilders.goetheA2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. The Modal Verb Bracket (Satzklammer)",
                    syllabusTag = "GOETHE A2 • CORE SYNTAX",
                    conceptExplanation = "German modal verbs (können = can, müssen = must, möchten = would like, dürfen = may) create a 'sentence bracket'. Conjugate the modal in Position 2, place everything else in the middle, and push the main verb in its infinitive (-en) form to the VERY END!",
                    tableHeaders = listOf("Modal Verb", "ich / er / sie", "Example Bracket"),
                    tableRows = listOf(
                        ConceptTableRow("können (can)", "kann (no -t!)", "Wir können morgen einen Termin vereinbaren."),
                        ConceptTableRow("müssen (must)", "muss", "Ich muss heute länger arbeiten."),
                        ConceptTableRow("möchten (would like)", "möchte", "Ich möchte den Termin verschieben."),
                        ConceptTableRow("dürfen (may)", "darf", "Darf ich hier fotografieren?")
                    ),
                    workedExamples = listOf(
                        "Können wir morgen einen Termin vereinbaren?" to "Can we schedule an appointment tomorrow?",
                        "Ich muss leider meinen Termin verschieben." to "Unfortunately I have to reschedule my appointment."
                    ),
                    commonMistake = "Ich möchte vereinbaren einen Termin (English word order!)",
                    examCorrectForm = "Ich möchte einen Termin vereinbaren (Infinitive at the end!)",
                    checkQuestion = "Notice the irregular rule: What is 'er + können'?",
                    checkOptions = listOf("er kann", "er könnt", "er kannt", "er können"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Yes! With modal verbs, 'ich' and 'er/sie/es' are IDENTICAL (ich kann = er kann, ich muss = er muss)."
                ),
                TeachingSlide(
                    title = "2. Goethe A2 Transit & Clinic Vocabulary",
                    syllabusTag = "GOETHE A2 • HÖREN & SCHREIBEN",
                    conceptExplanation = "Goethe A2 Listening & Writing repeatedly test real-world German logistics: platform announcements (Gleis, Verspätung, pünktlich) and polite appointment emails covering all 3 bullet points.",
                    tableHeaders = listOf("German Term", "Meaning", "Exam Context"),
                    tableRows = listOf(
                        ConceptTableRow("der Termin", "appointment", "einen Termin vereinbaren / absagen"),
                        ConceptTableRow("verspätet", "delayed", "Der Zug ist 20 Minuten verspätet."),
                        ConceptTableRow("pünktlich", "on time", "Bitte kommen Sie pünktlich."),
                        ConceptTableRow("empfehlen", "to recommend", "Welches Hotel können Sie empfehlen?")
                    ),
                    workedExamples = listOf(
                        "Der Zug nach München ist zwanzig Minuten verspätet." to "The train to Munich is twenty minutes delayed.",
                        "Welches Buch können Sie empfehlen?" to "Which book can you recommend?"
                    ),
                    commonMistake = "Forgetting one of the 3 required bullet points in A2 Schreiben",
                    examCorrectForm = "Always include: 1) Apology/reason, 2) New proposed time, 3) Question/closing",
                    checkQuestion = "Which sentence puts the infinitive in the right A2 position?",
                    checkOptions = listOf("Ich muss morgen zum Arzt gehen.", "Ich muss gehen morgen zum Arzt.", "Morgen ich muss gehen zum Arzt.", "Ich gehen muss zum Arzt."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Spot on! Conjugated 'muss' in Pos. 2, infinitive 'gehen' at the very end."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("The Modal Verb Bracket (Satzklammer)", "Place the conjugated modal verb in Position 2 and push the main infinitive to the very end.", "Wir können morgen einen Termin vereinbaren.", "We can schedule an appointment tomorrow."),
                GrammarRuleNote("Transit Announcements Vocabulary", "Goethe A2 listening tests frequently feature Gleis (platform), verspätet (delayed), and pünktlich (on time).", "Der Zug nach München ist zwanzig Minuten verspätet.", "The train to Munich is twenty minutes delayed.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_a2_daily", "A2", "Goethe A2", 65L, "Modals & Appointments"),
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
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe A2 • Lesen Teil 1 (Clinic Email)",
                passageTitle = "Terminbestätigung Praxis Dr. Hof",
                passageText = "Sehr geehrter Herr Patel, Ihr Termin am Donnerstag um 10:30 Uhr ist bestätigt. Bitte bringen Sie Ihre Krankenkassenkarte mit und kommen Sie 10 Minuten früher. Falls Sie nicht kommen können, sagen Sie bitte 24 Stunden vorher ab.",
                question = "When should Mr. Patel arrive at the clinic?",
                options = listOf("At 10:20 AM (10 minutes early)", "At 10:40 AM", "24 hours early", "On Friday morning"),
                correctIndex = 0,
                explanation = "The appointment is at 10:30 and the clinic asks him to arrive 10 minutes earlier ('10 Minuten früher')."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe A2 • Schreiben Teil 2 (Formal Reschedule Email)",
                scenarioPrompt = "You cannot make your Thursday doctor's appointment because you have to work. Write a formal email to Dr. Hof.",
                requiredPoints = listOf("Apologize and explain why you cannot come", "Ask to reschedule to Friday afternoon", "Ask for confirmation politely"),
                modelAnswer = "Sehr geehrte Frau Dr. Hof, es tut mir leid, aber ich kann am Donnerstag nicht kommen, weil ich lange arbeiten muss. Können wir den Termin auf Freitagnachmittag verschieben? Bitte geben Sie mir kurz Bescheid. Mit freundlichen Grüßen, Rohan.",
                wordTarget = "35–45 words"
            )
        ),

        // ==================== A2 UNIT 5: PERFEKT TENSE (PAST) ====================
        CefrUnit(
            id = "de_a2_past",
            unitNumber = 5,
            courseId = "german",
            cefrLevel = "A2",
            examBadge = "Goethe-Zertifikat A2",
            syllabusDomain = "A2 Narration • Perfekt Tense (haben vs sein)",
            title = "Unit 5 • Perfekt Tense & Narrating Past Events",
            subtitle = "Past participles (ge-...-t/-en), movement verbs with 'sein' & weekend stories",
            certificationGoal = "Narrate past trips, workdays & experiences fluently in Goethe A2",
            canDoOutcomes = listOf(
                "Form regular (ge- + stem + -t) and irregular (ge- + ... + -en) past participles",
                "Choose between auxiliary 'haben' and 'sein' (movement / change of state)",
                "Tell coherent past-tense stories in Goethe A2 Sprechen & Schreiben"
            ),
            xpReward = 85L,
            examBlueprint = CurriculumBuilders.goetheA2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Building the Spoken Past (Perfekt)",
                    syllabusTag = "GOETHE A2 • PERFEKT FORMULA",
                    conceptExplanation = "In spoken German and A2 emails, the past tense is the 'Perfekt'. Just like modal verbs, it forms a bracket: conjugated 'haben' or 'sein' in Position 2 + Past Participle (Partizip II) at the VERY END!",
                    tableHeaders = listOf("Verb Type", "Formula", "Example"),
                    tableRows = listOf(
                        ConceptTableRow("Regular", "ge- + stem + -t", "lernen → Ich habe Deutsch gelernt."),
                        ConceptTableRow("Irregular", "ge- + stem + -en", "trinken → Er hat Kaffee getrunken."),
                        ConceptTableRow("Verbs in -ieren", "NO ge-! stem + -t", "studieren → Sie hat in Bonn studiert."),
                        ConceptTableRow("Inseparable (be-/ver-)", "NO ge-!", "besuchen → Wir haben Berlin besucht.")
                    ),
                    workedExamples = listOf(
                        "Gestern habe ich meine Freunde in Köln besucht." to "Yesterday I visited my friends in Cologne.",
                        "Wir haben am Wochenende viel Deutsch gelernt." to "We studied a lot of German on the weekend."
                    ),
                    commonMistake = "Ich habe Berlin gebesucht (never add 'ge-' to be-/ver-/-ieren verbs!)",
                    examCorrectForm = "Ich habe Berlin besucht • Ich habe Informatik studiert",
                    checkQuestion = "What is the correct Partizip II of 'studieren' (ends in -ieren)?",
                    checkOptions = listOf("studiert", "gestudiert", "studierten", "gestudieren"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Right! Verbs ending in -ieren (studieren, telefonieren, reservieren) NEVER take 'ge-'."
                ),
                TeachingSlide(
                    title = "2. When to Use 'sein' Instead of 'haben'",
                    syllabusTag = "GOETHE A2 • AUXILIARY SELECTION",
                    conceptExplanation = "90% of verbs use 'haben' in Perfekt. Use 'sein' ONLY when a verb shows movement from Point A to Point B (gehen, fahren, fliegen, kommen), a change of state (aufwachen, einschlafen), or with 'sein' & 'bleiben' (to stay).",
                    tableHeaders = listOf("Verb", "Auxiliary", "Perfekt Sentence"),
                    tableRows = listOf(
                        ConceptTableRow("fahren (to travel/drive)", "sein", "Ich bin nach Hamburg gefahren."),
                        ConceptTableRow("fliegen (to fly)", "sein", "Wir sind nach Wien geflogen."),
                        ConceptTableRow("bleiben (to stay)", "sein", "Sie ist zu Hause geblieben."),
                        ConceptTableRow("kochen / kaufen", "haben", "Er hat Pasta gekocht.")
                    ),
                    workedExamples = listOf(
                        "Letzte Woche bin ich mit dem Zug nach München gefahren." to "Last week I traveled by train to Munich.",
                        "Am Sonntag sind wir zu Hause geblieben." to "On Sunday we stayed at home."
                    ),
                    commonMistake = "Ich habe nach Berlin gefahren",
                    examCorrectForm = "Ich bin nach Berlin gefahren (Movement from A to B uses 'sein'!)",
                    checkQuestion = "Complete with the correct auxiliary: 'Gestern ___ ich ins Kino gegangen.'",
                    checkOptions = listOf("bin", "habe", "hat", "bist"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Awesome! 'gehen' (to go) shows movement from A to B, so it takes 'sein' -> 'ich bin gegangen'."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("No 'ge-' Rule", "Verbs ending in -ieren (studiert, reserviert) and verbs starting with be-, ver-, er-, ent- (besucht, verstanden) NEVER add 'ge-'.", "Ich habe ein Zimmer reserviert.", "I reserved a room."),
                GrammarRuleNote("Movement = 'sein'", "Use 'bin/bist/ist/sind' with gehen, fahren, fliegen, kommen, laufen, and bleiben.", "Wir sind gestern angekommen.", "We arrived yesterday.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_a2_past", "A2", "Goethe A2", 70L, "Perfekt Past Tense"),
            flashcards = listOf(
                FlashcardItem("dep1", "gefahren (sein)", "traveled / drove", "geh-FAH-ren", "A2", "Participle", "Ich bin mit dem Zug nach Berlin gefahren.", "I traveled to Berlin by train.", "Uses 'sein' because it expresses A-to-B movement."),
                FlashcardItem("dep2", "besucht (haben)", "visited", "beh-ZOOKHT", "A2", "Participle", "Wir haben das Museum besucht.", "We visited the museum.", "Prefix 'be-' is inseparable -> NO 'ge-'."),
                FlashcardItem("dep3", "geblieben (sein)", "stayed", "geh-BLEE-ben", "A2", "Participle", "Am Sonntag bin ich zu Hause geblieben.", "On Sunday I stayed at home.", "Famous exception: 'bleiben' always takes 'sein'."),
                FlashcardItem("dep4", "reserviert (haben)", "reserved", "reh-zehr-VEERT", "A2", "Participle", "Er hat einen Tisch für zwei reserviert.", "He reserved a table for two.", "All -ieren verbs drop 'ge-' in Perfekt."),
                FlashcardItem("dep5", "letztes Wochenende", "last weekend", "LETS-tes VOKH-en-en-deh", "A2", "Time Phrase", "Letztes Wochenende sind wir gewandert.", "Last weekend we went hiking.", "Classic Goethe A2 speaking prompt starter.")
            ),
            quizQuestions = listOf(
                QuizQuestion("depq1", "Select the correct Perfekt sentence for 'I flew to Vienna':", "Movement Verb Rule", listOf("Ich bin nach Wien geflogen.", "Ich habe nach Wien geflogen.", "Ich bin nach Wien fliegen.", "Ich habe nach Wien gefliegt."), 0, "'fliegen' denotes movement from A to B and takes 'sein' + irregular participle 'geflogen'.", "A2"),
                QuizQuestion("depq2", "Which participle is grammatically correct for 'besuchen'?", "Wir haben Oma ___.", listOf("besucht", "gebesucht", "besuchen", "gebesuchen"), 0, "Inseparable prefix 'be-' never takes 'ge-'.", "A2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("deps1", "Yesterday I traveled to Munich.", listOf("Gestern", "bin", "ich", "nach", "München", "gefahren"), listOf("habe", "gefahrt"), "A2")
            ),
            speakingPhrases = listOf(
                "Letztes Wochenende bin ich nach München gefahren" to "Last weekend I traveled to Munich",
                "Gestern habe ich das Museum besucht" to "Yesterday I visited the museum"
            ),
            listeningPrompts = listOf(
                ListeningItem("depl1", "Hallo Julia! Letztes Wochenende bin ich nach Hamburg gefahren. Ich habe den Hafen besucht und leckeren Fisch gegessen.", "What did the speaker do in Hamburg?", listOf("Visited the harbor and ate fish", "Stayed home sick", "Worked at the airport", "Took a German exam"), 0, "Hi Julia! Last weekend I went to Hamburg. I visited the harbor and ate delicious fish.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe A2 • Lesen Teil 2 (Travel Blog)",
                passageTitle = "Mein Wochenende in Wien",
                passageText = "Am Freitag bin ich mit dem Nachtzug nach Wien gefahren. Am Samstag habe ich das Schloss Schönbrunn besucht und im Café Sachertorte gegessen. Am Sonntag hat es leider geregnet, deshalb bin ich im Museum geblieben.",
                question = "Why did the writer stay in the museum on Sunday?",
                options = listOf("Because it rained", "Because the train was late", "Because the palace was closed", "Because they lost their ticket"),
                correctIndex = 0,
                explanation = "'Am Sonntag hat es leider geregnet, deshalb bin ich im Museum geblieben' = It rained, therefore I stayed in the museum."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe A2 • Schreiben Teil 1 (SMS/Email About Past Weekend)",
                scenarioPrompt = "Reply to your friend who asked about your weekend trip.",
                requiredPoints = listOf("Say where you went (bin ... gefahren)", "Mention one activity you did (habe ... besucht/gegessen)", "Ask your friend about their weekend"),
                modelAnswer = "Hallo Max! Letztes Wochenende bin ich nach Dresden gefahren. Ich habe die Altstadt besucht und viele Fotos gemacht. Es war super! Was hast du am Wochenende gemacht? Liebe Grüße, Maya.",
                wordTarget = "35 words"
            )
        ),

        // ==================== A2 UNIT 6: DATIVE CASE & HOUSING ====================
        CefrUnit(
            id = "de_a2_dative",
            unitNumber = 6,
            courseId = "german",
            cefrLevel = "A2",
            examBadge = "Goethe-Zertifikat A2",
            syllabusDomain = "A2 City & Home • Dative Case & Two-Way Prepositions",
            title = "Unit 6 • Dative Case, Prepositions & Housing",
            subtitle = "dem/der/den, Wechselpräpositionen (in/auf/an), directions & apartments",
            certificationGoal = "Describe locations, navigate cities & handle housing ads for Goethe A2",
            canDoOutcomes = listOf(
                "Apply Dative articles (dem, der, dem, den + -n) after mit, bei, nach, zu, aus, von",
                "Distinguish location (Wo? -> Dative) vs movement (Wohin? -> Accusative)",
                "Read German apartment listings and give clear street directions"
            ),
            xpReward = 90L,
            examBlueprint = CurriculumBuilders.goetheA2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. The Dative Case & Always-Dative Prepositions",
                    syllabusTag = "GOETHE A2 • DATIVE MASTERY",
                    conceptExplanation = "The Dative case marks the indirect recipient ('to/for whom') and ALWAYS follows 7 high-frequency prepositions: aus, bei, mit, nach, seit, von, zu. Notice the crisp pattern: Masculine & Neuter become 'dem', Feminine becomes 'der', Plural becomes 'den' (+ -n on the noun!).",
                    tableHeaders = listOf("Gender", "Nominative", "Dative (mit / zu / bei)"),
                    tableRows = listOf(
                        ConceptTableRow("Masculine", "der Bus", "mit dem Bus"),
                        ConceptTableRow("Neuter", "das Auto", "mit dem Auto"),
                        ConceptTableRow("Feminine", "die U-Bahn", "mit der U-Bahn"),
                        ConceptTableRow("Plural", "die Freunde", "mit den Freunden")
                    ),
                    workedExamples = listOf(
                        "Ich fahre jeden Morgen mit der U-Bahn zur Arbeit." to "Every morning I go to work by subway.",
                        "Seit einem Jahr wohne ich in dieser Wohnung." to "For one year I have lived in this apartment."
                    ),
                    commonMistake = "Ich fahre mit die U-Bahn (forgetting Dative after 'mit'!)",
                    examCorrectForm = "Ich fahre mit der U-Bahn (mit + feminine die -> der)",
                    checkQuestion = "'der Zug' is masculine. Complete: 'Wir fahren mit ___ Zug.'",
                    checkOptions = listOf("dem", "den", "der", "das"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Spot on! 'mit' ALWAYS triggers Dative; masculine 'der' becomes 'dem'."
                ),
                TeachingSlide(
                    title = "2. Two-Way Prepositions: Wo? (Dative) vs Wohin? (Accusative)",
                    syllabusTag = "GOETHE A2 • WECHSELPRÄPOSITIONEN",
                    conceptExplanation = "Prepositions of space (in, auf, an, neben, zwischen, vor, hinter) change case based on motion! Ask 'WO?' (Where is it resting?) → Dative. Ask 'WOHIN?' (Where is it moving to?) → Accusative.",
                    tableHeaders = listOf("Question", "Case", "Housing Example"),
                    tableRows = listOf(
                        ConceptTableRow("Wo? (Static)", "Dative", "Das Sofa steht in dem (im) Wohnzimmer."),
                        ConceptTableRow("Wohin? (Motion)", "Accusative", "Ich stelle das Sofa in das (ins) Wohnzimmer."),
                        ConceptTableRow("Wo? (Static)", "Dative", "Die Lampe hängt über dem Tisch."),
                        ConceptTableRow("Wohin? (Motion)", "Accusative", "Ich gehe in den Park.")
                    ),
                    workedExamples = listOf(
                        "Die Küche ist neben dem Wohnzimmer." to "The kitchen is next to the living room.",
                        "Ich gehe heute Abend ins Kino." to "I am going into the cinema tonight."
                    ),
                    commonMistake = "Ich bin in das Büro (being inside = static Wo?, not motion!)",
                    examCorrectForm = "Ich bin im Büro (in + dem = im, Dative for static location)",
                    checkQuestion = "Ask 'Wo?' (static): 'Das Buch liegt auf ___ Tisch.' (der Tisch)",
                    checkOptions = listOf("dem", "den", "der", "das"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Correct! The book is resting there (Wo?), so 'auf' takes Dative -> 'auf dem Tisch'."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Dative Preposition Song", "Always use Dative after: aus, außer, bei, mit, nach, seit, von, zu.", "Ich wohne bei meinen Eltern.", "I live with my parents."),
                GrammarRuleNote("Handy Contractions", "in + dem = im • in + das = ins • zu + dem = zum • zu + der = zur.", "Ich gehe zur Apotheke.", "I am going to the pharmacy.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_a2_dative", "A2", "Goethe A2", 75L, "Dative & Housing"),
            flashcards = listOf(
                FlashcardItem("ded1", "die Wohnung", "the apartment", "dee VOH-noong", "A2", "Noun (f)", "Die Wohnung hat drei Zimmer und einen Balkon.", "The apartment has three rooms and a balcony.", "Core Goethe A2 Lesen & Schreiben topic."),
                FlashcardItem("ded2", "die Miete", "the rent", "dee MEE-teh", "A2", "Noun (f)", "Wie hoch ist die Warmmiete?", "How high is the rent including utilities?", "'Warmmiete' includes heating; 'Kaltmiete' does not."),
                FlashcardItem("ded3", "mit der U-Bahn", "by subway", "mit dehr OO-bahn", "A2", "Dative Phrase", "Ich fahre mit der U-Bahn zur Arbeit.", "I commute to work by subway.", "'mit' always governs Dative ('die' -> 'der')."),
                FlashcardItem("ded4", "neben dem", "next to the (m/n)", "NAY-ben dehm", "A2", "Preposition", "Die Apotheke ist neben dem Bahnhof.", "The pharmacy is next to the station.", "Static location (Wo?) -> Dative."),
                FlashcardItem("ded5", "seit einem Jahr", "for one year (and still)", "zite EYE-nem yahr", "A2", "Time Phrase", "Ich lerne seit einem Jahr Deutsch.", "I have been learning German for a year.", "'seit' uses Present tense + Dative in German!")
            ),
            quizQuestions = listOf(
                QuizQuestion("dedq1", "Complete with the right Dative article ('die Arbeit' = fem.):", "Ich gehe zu ___ Arbeit.", listOf("der (zur)", "dem (zum)", "den", "das"), 0, "'zu' always takes Dative; feminine 'die' becomes 'der' (contracted to 'zur').", "A2"),
                QuizQuestion("dedq2", "Static location (Wo?): 'Die Katze schläft auf ___ Sofa.' (das Sofa)", "Wechselpräposition", listOf("dem", "das", "den", "der"), 0, "Static position takes Dative; neuter 'das' becomes 'dem'.", "A2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("deds1", "I commute to work by subway.", listOf("Ich", "fahre", "mit", "der", "U-Bahn", "zur", "Arbeit"), listOf("die", "dem"), "A2")
            ),
            speakingPhrases = listOf(
                "Ich fahre jeden Tag mit der U-Bahn zur Arbeit" to "I go to work every day by subway",
                "Die Wohnung ist hell und liegt neben dem Park" to "The apartment is bright and is located next to the park"
            ),
            listeningPrompts = listOf(
                ListeningItem("dedl1", "Hallo, ich rufe wegen der Zweizimmerwohnung an. Ist der Balkon ruhig und wie hoch ist die Warmmiete?", "What is the caller asking about?", listOf("A two-room apartment's balcony and total rent", "A train ticket refund", "A restaurant reservation", "A broken bicycle"), 0, "Hello, I am calling about the two-room apartment. Is the balcony quiet and how high is the rent with utilities?")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe A2 • Lesen Teil 3 (Housing Ad)",
                passageTitle = "Helle 2-Zimmer-Wohnung im Zentrum",
                passageText = "58 qm, 2. Stock mit Aufzug, großer Balkon, Einbauküche vorhanden. Kaltmiete: 750 €, Nebenkosten: 180 €. Nur 3 Minuten zu Fuß zur U-Bahn. Haustiere sind leider nicht erlaubt.",
                question = "How much is the total monthly rent including utilities (Nebenkosten)?",
                options = listOf("930 €", "750 €", "580 €", "180 €"),
                correctIndex = 0,
                explanation = "750 € (Kaltmiete) + 180 € (Nebenkosten) = 930 € total monthly rent."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe A2 • Schreiben Teil 2 (Apartment Inquiry)",
                scenarioPrompt = "You saw a 2-room apartment ad online. Write to the landlord Herr Bauer.",
                requiredPoints = listOf("State your interest in the 2-room apartment", "Introduce yourself briefly (job / since when in the city)", "Ask for a viewing appointment (Besichtigungstermin)"),
                modelAnswer = "Sehr geehrter Herr Bauer, ich interessiere mich sehr für Ihre 2-Zimmer-Wohnung. Ich arbeite seit einem Jahr als Ingenieur in München. Wann kann ich die Wohnung besichtigen? Mit freundlichen Grüßen, Vikram.",
                wordTarget = "35–45 words"
            )
        ),

        // ==================== B1 UNIT 7: SUBORDINATE CLAUSES & CAREER ====================
        CefrUnit(
            id = "de_b1_exam",
            unitNumber = 7,
            courseId = "german",
            cefrLevel = "B1",
            examBadge = "Goethe / telc B1",
            syllabusDomain = "B1 Core • Subordinate Clauses (weil/obwohl/dass) & Opinions",
            title = "Unit 7 • Subordinate Clauses & Career Debate",
            subtitle = "Conjunctions (weil, obwohl, dass), verb-final order & B1 opinion markers",
            certificationGoal = "Pass modular Goethe / telc B1 Schreiben & Sprechen argumentation",
            canDoOutcomes = listOf(
                "Construct error-free subordinate clauses with verb-final order (weil, obwohl, dass, wenn)",
                "Apply Verb-Second inversion after introductory phrases ('Meiner Meinung nach ist...')",
                "Present balanced workplace pros and cons in Goethe B1 Speaking & Writing"
            ),
            xpReward = 110L,
            examBlueprint = CurriculumBuilders.goetheB1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. The Verb-Final Rule (Nebensätze)",
                    syllabusTag = "GOETHE B1 • SUBORDINATE CLAUSES",
                    conceptExplanation = "At B1, examiners grade you directly on complex sentences! Subordinating conjunctions — weil (because), obwohl (although), dass (that), wenn (if/when) — ALWAYS send the conjugated verb to the VERY END of the clause, preceded by a comma.",
                    tableHeaders = listOf("Conjunction", "Function", "Verb-Final Example"),
                    tableRows = listOf(
                        ConceptTableRow("weil", "Reason (because)", "Ich lerne Deutsch, weil ich in Berlin arbeiten möchte."),
                        ConceptTableRow("obwohl", "Contrast (although)", "Ich lerne jeden Tag, obwohl ich wenig Zeit habe."),
                        ConceptTableRow("dass", "Indirect fact (that)", "Ich finde, dass Homeoffice praktisch ist."),
                        ConceptTableRow("wenn", "Condition (if/when)", "Wenn ich Zeit habe, lese ich Nachrichten.")
                    ),
                    workedExamples = listOf(
                        "Ich lerne jeden Tag, obwohl ich wenig Zeit habe." to "I study every day, although I have little time.",
                        "Ich glaube, dass diese Stelle perfekt für mich ist." to "I believe that this job is perfect for me."
                    ),
                    commonMistake = "...obwohl ich habe wenig Zeit (verb in middle!)",
                    examCorrectForm = "...obwohl ich wenig Zeit habe (conjugated verb MUST be last!)",
                    checkQuestion = "Where must the verb 'ist' sit in: 'Ich finde, dass Flexibilität wichtig ___'?",
                    checkOptions = listOf("At the very end (...wichtig ist.)", "Right after 'dass'", "Before 'Flexibilität'", "Omitted"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Spot on! 'dass' kicks the conjugated verb 'ist' straight to the final spot."
                ),
                TeachingSlide(
                    title = "2. B1 Discourse Markers & Verb-Second Inversion",
                    syllabusTag = "GOETHE B1 • SPRECHEN & SCHREIBEN",
                    conceptExplanation = "When you open a sentence with an opinion phrase like 'Meiner Meinung nach' (In my opinion), that entire phrase fills Position 1. Because the verb MUST remain in Position 2, the subject jumps AFTER the verb!",
                    tableHeaders = listOf("Pos. 1 (Opener)", "Pos. 2 (Verb)", "Pos. 3 (Subject + Rest)"),
                    tableRows = listOf(
                        ConceptTableRow("Meiner Meinung nach", "ist", "Remote-Arbeit sehr sinnvoll."),
                        ConceptTableRow("Ein großer Vorteil", "ist", "die zeitliche Flexibilität."),
                        ConceptTableRow("Allerdings", "darf", "man den Teamkontakt nicht vergessen.")
                    ),
                    workedExamples = listOf(
                        "Meiner Meinung nach ist Remote-Arbeit sinnvoll." to "In my opinion, remote work makes sense.",
                        "Sie bewirbt sich um eine Stelle in Hamburg." to "She is applying for a position in Hamburg."
                    ),
                    commonMistake = "Meiner Meinung nach, Remote-Arbeit ist sinnvoll (English comma + subject first!)",
                    examCorrectForm = "Meiner Meinung nach ist Remote-Arbeit sinnvoll (NO comma, verb immediately in Pos. 2!)",
                    checkQuestion = "Choose the exam-accurate B1 inversion:",
                    checkOptions = listOf("Meiner Meinung nach hat Homeoffice Vorteile.", "Meiner Meinung nach, Homeoffice hat Vorteile.", "Homeoffice meiner Meinung nach hat Vorteile.", "Meiner Meinung nach Vorteile hat Homeoffice."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Flawless! Verb 'hat' comes right after 'Meiner Meinung nach'."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Verb-Final Order With 'weil' & 'obwohl'", "Subordinating conjunctions (weil, obwohl, dass) kick the conjugated verb to the end of the clause.", "Ich lerne jeden Tag, obwohl ich wenig Zeit habe.", "I study every day, although I have little time."),
                GrammarRuleNote("High-Scoring Opinion Framing", "Starting with 'Meiner Meinung nach' fills Position 1, so the conjugated verb MUST come immediately in Position 2.", "Meiner Meinung nach ist Remote-Arbeit sinnvoll.", "In my opinion, remote work makes sense.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_b1_exam", "B1", "Goethe B1", 85L, "Subordinate Clauses & Opinions"),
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
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe B1 • Lesen Teil 4 (Opinion Forum)",
                passageTitle = "Diskussion: Ist Homeoffice die Zukunft?",
                passageText = "Tobias (34): Seit zwei Jahren arbeite ich drei Tage pro Woche im Homeoffice. Ein großer Vorteil ist, dass ich täglich zwei Stunden Pendelzeit spare. Obwohl mir der kurze Kaffee mit Kollegen manchmal fehlt, bin ich zu Hause produktiver.",
                question = "Is Tobias generally FOR or AGAINST working from home?",
                options = listOf("For it — he saves commuting time and is more productive", "Against it — he feels too lonely", "Against it — his boss forbids it", "Undecided — he has never tried it"),
                correctIndex = 0,
                explanation = "Despite missing coffee chats ('obwohl...'), he highlights saving 2 hours and being more productive."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe B1 • Schreiben Teil 2 (Discussion Forum Post)",
                scenarioPrompt = "Write a B1 forum comment giving your opinion on working from home (Homeoffice).",
                requiredPoints = listOf("State your opinion clearly ('Meiner Meinung nach...')", "Give 1 advantage using 'weil' or 'dass'", "Mention 1 drawback using 'obwohl'"),
                modelAnswer = "Meiner Meinung nach ist Homeoffice eine tolle Lösung für moderne Teams. Ein großer Vorteil ist, dass man keine Zeit im Verkehr verliert. Obwohl man seine Kollegen seltener persönlich sieht, kann man sich sehr gut konzentrieren.",
                wordTarget = "60–80 words"
            )
        ),

        // ==================== B1 UNIT 8: RELATIVE CLAUSES & KONJUNKTIV II ====================
        CefrUnit(
            id = "de_b1_complex",
            unitNumber = 8,
            courseId = "german",
            cefrLevel = "B1",
            examBadge = "Goethe / telc B1",
            syllabusDomain = "B1 Intermediate • Relative Clauses & Konjunktiv II",
            title = "Unit 8 • Relative Clauses & Polite Hypotheticals (Konjunktiv II)",
            subtitle = "Linking nouns with der/die/das/denen & polite requests (würde/hätte/wäre/könnte)",
            certificationGoal = "Elevate B1 speaking & writing with relative clauses and hypothetical reasoning",
            canDoOutcomes = listOf(
                "Connect two sentences seamlessly with relative pronouns (der/die/das/den/dem)",
                "Form polite requests and hypothetical wishes with Konjunktiv II (würde, hätte, wäre, könnte)",
                "Pass Goethe B1 Schreiben Teil 3 polite apology emails"
            ),
            xpReward = 115L,
            examBlueprint = CurriculumBuilders.goetheB1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Relative Clauses (Relativsätze)",
                    syllabusTag = "GOETHE B1 • COMPLEX SENTENCE LINKING",
                    conceptExplanation = "A relative clause describes a noun ('the colleague who...', 'the book that...'). Its pronoun matches the noun's GENDER & NUMBER, while its CASE depends on its job inside the relative clause — and the verb goes to the VERY END!",
                    tableHeaders = listOf("Noun Gender", "Subject (Nom.)", "Direct Object (Acc.)", "Indirect (Dat.)"),
                    tableRows = listOf(
                        ConceptTableRow("Masculine (der)", "der", "den", "dem"),
                        ConceptTableRow("Feminine (die)", "die", "die", "der"),
                        ConceptTableRow("Neuter (das)", "das", "das", "dem"),
                        ConceptTableRow("Plural (die)", "die", "die", "denen ★")
                    ),
                    workedExamples = listOf(
                        "Das ist der Kollege, der mir immer hilft." to "That is the colleague who always helps me.",
                        "Das Buch, das ich lese, ist sehr spannend." to "The book that I am reading is very exciting."
                    ),
                    commonMistake = "Das Buch, was ich lese... (avoid 'was' after specific nouns!)",
                    examCorrectForm = "Das Buch, das ich lese... (match 'das Buch' -> 'das')",
                    checkQuestion = "Choose the relative pronoun for masculine object ('der Film'): 'Der Film, ___ wir gesehen haben, war toll.'",
                    checkOptions = listOf("den", "der", "dem", "das"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Excellent! 'we saw [the film]' -> Accusative masculine = 'den'."
                ),
                TeachingSlide(
                    title = "2. Konjunktiv II: Polite Requests & Hypotheticals",
                    syllabusTag = "GOETHE B1 • KONJUNKTIV II",
                    conceptExplanation = "Use Konjunktiv II for polite requests ('Könnten Sie...?'), wishes ('Wenn ich mehr Zeit hätte...'), and advice ('Ich würde...'). Memorize the top 4 forms: wäre (would be), hätte (would have), könnte (could), and würde + infinitive.",
                    tableHeaders = listOf("Base Verb", "Konjunktiv II", "B1 Exam Example"),
                    tableRows = listOf(
                        ConceptTableRow("sein", "wäre", "Es wäre schön, wenn du kommst."),
                        ConceptTableRow("haben", "hätte", "Ich hätte gern eine Auskunft."),
                        ConceptTableRow("können", "könnte", "Könnten Sie das bitte wiederholen?"),
                        ConceptTableRow("all other verbs", "würde + inf.", "An deiner Stelle würde ich warten.")
                    ),
                    workedExamples = listOf(
                        "Könnten Sie mir bitte weiterhelfen?" to "Could you please help me further?",
                        "Wenn ich mehr Zeit hätte, würde ich mehr reisen." to "If I had more time, I would travel more."
                    ),
                    commonMistake = "Wenn ich mehr Zeit würde haben... (don't use 'würde' with haben/sein!)",
                    examCorrectForm = "Wenn ich mehr Zeit hätte... (use 'hätte' & 'wäre' directly!)",
                    checkQuestion = "Give polite advice in B1 Speaking: 'An deiner Stelle ___ ich einen Kurs machen.'",
                    checkOptions = listOf("würde", "wäre", "bin", "habe"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Right! 'An deiner Stelle würde ich...' is a favorite B1 Sprechen Teil 1 advice phrase."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Relative Clause Commas & Verb-Final", "Always wrap relative clauses in commas and send their conjugated verb to the end.", "Die Freunde, denen ich helfe, kommen aus Köln.", "The friends whom I help come from Cologne."),
                GrammarRuleNote("Polite Konjunktiv II", "Prefer 'hätte', 'wäre', 'könnte' over 'würde + haben/sein/können'.", "Es wäre sehr freundlich, wenn Sie antworten könnten.", "It would be very kind if you could reply.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_b1_complex", "B1", "Goethe B1", 90L, "Relative Clauses & Konjunktiv II"),
            flashcards = listOf(
                FlashcardItem("dec1", "an deiner Stelle", "in your place / if I were you", "ahn DY-ner SHTEL-eh", "B1", "Expression", "An deiner Stelle würde ich mich bewerben.", "If I were you, I would apply.", "High-scoring phrase for B1 advice & problem-solving."),
                FlashcardItem("dec2", "es wäre schön", "it would be nice", "ehs VAY-reh shurn", "B1", "Konjunktiv II", "Es wäre schön, wenn wir uns treffen könnten.", "It would be nice if we could meet.", "Polite B1 invitation & negotiation opener."),
                FlashcardItem("dec3", "könnten Sie", "could you (formal)", "KURN-ten zee", "B1", "Polite Modal", "Könnten Sie mir bitte den Weg erklären?", "Could you please explain the way to me?", "Much more polite than 'Können Sie' in exams."),
                FlashcardItem("dec4", "die Auskunft", "the information / inquiry", "dee OWS-koonft", "B1", "Noun (f)", "Ich hätte gern eine Auskunft über den Kurs.", "I would like some information about the course.", "Frequent in B1 formal emails and phone calls."),
                FlashcardItem("dec5", "denen", "to whom / for whom (plural dat.)", "DAY-nen", "B1", "Rel. Pronoun", "Die Kollegen, mit denen ich arbeite, sind nett.", "The colleagues with whom I work are nice.", "Plural dative relative pronoun adds -en.")
            ),
            quizQuestions = listOf(
                QuizQuestion("decq1", "Select the natural B1 Konjunktiv II form for 'If I were in Berlin':", "Wenn ich in Berlin ___...", listOf("wäre", "würde sein", "bin", "warst"), 0, "Always use 'wäre' directly instead of 'würde sein'.", "B1"),
                QuizQuestion("decq2", "Choose the plural Dative relative pronoun after 'mit':", "Die Freunde, mit ___ ich reise, sind lustig.", listOf("denen", "den", "die", "dem"), 0, "Plural Dative relative pronoun is uniquely 'denen'.", "B1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("decs1", "If I were you, I would apply.", listOf("An", "deiner", "Stelle", "würde", "ich", "mich", "bewerben"), listOf("wäre", "bin"), "B1")
            ),
            speakingPhrases = listOf(
                "An deiner Stelle würde ich mich auf diese Stelle bewerben" to "In your place I would apply for this position",
                "Könnten Sie mir bitte eine Auskunft über den Kurs geben" to "Could you please give me information about the course"
            ),
            listeningPrompts = listOf(
                ListeningItem("decl1", "Wenn ich mehr Urlaub hätte, würde ich eine Reise durch Süddeutschland machen, die ich schon lange plane.", "What would the speaker do with more vacation?", listOf("Take a long-planned trip through Southern Germany", "Quit their job", "Move to France", "Buy a new car"), 0, "If I had more vacation, I would take a trip through Southern Germany that I have planned for a long time.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe B1 • Lesen Teil 3 (Course Inquiry)",
                passageTitle = "Sprachschule Alster • Intensivkurs",
                passageText = "Unser B1-Kurs richtet sich an Berufstätige, die ihre Grammatik schnell verbessern möchten. Falls Sie eine Prüfung ablegen wollen, könnten wir einen persönlichen Beratungstermin vereinbaren.",
                question = "Who is this B1 course designed for?",
                options = listOf("Working professionals wanting to improve grammar quickly", "Children under 10", "Absolute A1 beginners only", "Retirees looking for travel"),
                correctIndex = 0,
                explanation = "'Berufstätige, die ihre Grammatik schnell verbessern möchten' = working professionals wanting to improve grammar fast."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe B1 • Schreiben Teil 3 (Polite Formal Apology)",
                scenarioPrompt = "You missed a meeting with your course advisor Frau Klein. Write a polite formal apology using Konjunktiv II.",
                requiredPoints = listOf("Apologize politely and explain the reason", "Use at least one Konjunktiv II request ('Könnten wir... / Es wäre schön...')", "Propose a new time"),
                modelAnswer = "Sehr geehrte Frau Klein, es tut mir sehr leid, dass ich den Termin verpasst habe, weil mein Zug ausgefallen ist. Könnten wir nächste Woche einen neuen Termin vereinbaren? Es wäre toll, wenn Dienstag um 14 Uhr passen würde. Mit freundlichen Grüßen, Sam.",
                wordTarget = "45–55 words"
            )
        ),

        // ==================== B1 UNIT 9: PASSIVE VOICE & B1 PRESENTATION ====================
        CefrUnit(
            id = "de_b1_media",
            unitNumber = 9,
            courseId = "german",
            cefrLevel = "B1",
            examBadge = "Goethe / telc B1",
            syllabusDomain = "B1 Capstone • Passive Voice & 5-Part Presentation",
            title = "Unit 9 • Passive Voice & B1 Oral Presentation Mastery",
            subtitle = "Vorgangspassiv (werden + Partizip II), formal complaints & Sprechen Teil 2",
            certificationGoal = "Deliver the official 5-slide Goethe B1 presentation & pass B1 certification",
            canDoOutcomes = listOf(
                "Build Present & Past Passive sentences (wird/wurde + Partizip II)",
                "Structure a 3-minute Goethe B1 Sprechen Teil 2 presentation seamlessly",
                "Handle consumer complaints and formal media articles confidently"
            ),
            xpReward = 125L,
            examBlueprint = CurriculumBuilders.goetheB1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. The German Passive Voice (Vorgangspassiv)",
                    syllabusTag = "GOETHE B1 • PASSIVE ARCHITECTURE",
                    conceptExplanation = "Use the passive when the ACTION matters more than who performs it (news, rules, processes). Formula: conjugated 'werden' in Position 2 + Past Participle (Partizip II) at the VERY END! Add the agent with 'von' (+ Dative).",
                    tableHeaders = listOf("Tense", "Auxiliary (werden)", "Passive Example"),
                    tableRows = listOf(
                        ConceptTableRow("Present", "wird / werden", "Hier wird Deutsch gesprochen."),
                        ConceptTableRow("Past (Präteritum)", "wurde / wurden", "Das Gebäude wurde 1990 gebaut."),
                        ConceptTableRow("With Modal", "muss ... werden", "Das Formular muss ausgefüllt werden."),
                        ConceptTableRow("Agent (by whom)", "von + Dative", "Der Brief wird vom Chef unterschrieben.")
                    ),
                    workedExamples = listOf(
                        "In Deutschland wird viel recycelt." to "In Germany, a lot is recycled.",
                        "Das Projekt wurde erfolgreich abgeschlossen." to "The project was completed successfully."
                    ),
                    commonMistake = "Das Auto ist repariert von dem Mechaniker (using 'sein' for action!)",
                    examCorrectForm = "Das Auto wird vom Mechaniker repariert ('werden' for active process)",
                    checkQuestion = "Complete the passive sentence: 'Das Paket ___ morgen geliefert.'",
                    checkOptions = listOf("wird", "ist", "hat", "werde"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Right! 3rd-person singular of 'werden' is 'wird' + 'geliefert' at the end."
                ),
                TeachingSlide(
                    title = "2. The Official Goethe B1 Presentation Blueprint",
                    syllabusTag = "GOETHE B1 • SPRECHEN TEIL 2",
                    conceptExplanation = "In Goethe B1 Sprechen Teil 2, you give a 3-minute monologue using 5 fixed slides. Memorize one clean transition phrase per slide so you NEVER freeze in front of the examiners!",
                    tableHeaders = listOf("Exam Slide", "Goal", "Power Transition Phrase"),
                    tableRows = listOf(
                        ConceptTableRow("1. Intro", "Name the topic", "Mein Thema lautet heute..."),
                        ConceptTableRow("2. Experience", "Personal story", "Ich selbst habe die Erfahrung gemacht, dass..."),
                        ConceptTableRow("3. Home Country", "Cultural context", "In meinem Heimatland ist es üblich, dass..."),
                        ConceptTableRow("4. Pros & Cons", "Balanced view", "Einerseits..., andererseits..."),
                        ConceptTableRow("5. Conclusion", "Wrap & thank", "Zusammenfassend lässt sich sagen... Vielen Dank!")
                    ),
                    workedExamples = listOf(
                        "Mein Thema lautet heute: Digitale Medien im Alltag." to "My topic today is: Digital media in everyday life.",
                        "In meinem Heimatland wird viel über Bildung diskutiert." to "In my home country, education is discussed a lot."
                    ),
                    commonMistake = "Jumping straight into pros/cons without introducing the topic or closing",
                    examCorrectForm = "Follow all 5 slides in order and finish with 'Vielen Dank für Ihre Aufmerksamkeit!'",
                    checkQuestion = "Which phrase cleanly opens your Goethe B1 Sprechen Teil 2 presentation?",
                    checkOptions = listOf("Mein Thema lautet heute...", "Die Rechnung bitte!", "Ich stehe um sieben auf.", "Auf Wiedersehen!"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Gold standard! Examiners immediately hear confident B1 discourse control."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Passive = werden + Partizip II", "Present passive uses wird/werden; past passive uses wurde/wurden.", "Der Vertrag wurde gestern unterschrieben.", "The contract was signed yesterday."),
                GrammarRuleNote("B1 Closing Formula", "Always finish your oral presentation with 'Vielen Dank für Ihre Aufmerksamkeit! Haben Sie noch Fragen?'", "Vielen Dank für Ihre Aufmerksamkeit!", "Thank you very much for your attention!")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("de_b1_media", "B1", "Goethe B1", 95L, "Passive & B1 Presentation"),
            flashcards = listOf(
                FlashcardItem("dem1", "wird ... gesprochen", "is spoken (Passive)", "veert geh-SHPROKH-en", "B1", "Passive", "In der Schweiz wird auch Deutsch gesprochen.", "German is also spoken in Switzerland.", "Classic Present Passive structure."),
                FlashcardItem("dem2", "wurde ... gebaut", "was built (Past Passive)", "VOOR-deh geh-BOWT", "B1", "Passive", "Der Bahnhof wurde letztes Jahr renoviert.", "The station was renovated last year.", "Use 'wurde + Partizip II' in reports & news."),
                FlashcardItem("dem3", "Mein Thema lautet", "My topic is titled", "mine TAY-mah LOW-tet", "B1", "Presentation", "Mein Thema lautet: Gesund leben in der Stadt.", "My topic is: Living healthily in the city.", "Slide 1 opener for Goethe B1 Sprechen Teil 2."),
                FlashcardItem("dem4", "in meinem Heimatland", "in my home country", "in MY-nem HY-maht-lahnt", "B1", "Presentation", "In meinem Heimatland wird viel Tee getrunken.", "In my home country a lot of tea is drunk.", "Slide 3 mandatory cultural comparison."),
                FlashcardItem("dem5", "die Aufmerksamkeit", "the attention", "dee OWF-mehrk-zahm-kite", "B1", "Noun (f)", "Vielen Dank für Ihre Aufmerksamkeit!", "Thank you very much for your attention!", "Polished closing line for B1/B2/C1 talks.")
            ),
            quizQuestions = listOf(
                QuizQuestion("demq1", "Complete the past passive sentence:", "Das neue Gesetz ___ im Januar verabschiedet.", listOf("wurde", "hatte", "bin", "werden"), 0, "Past passive singular is 'wurde' + Partizip II.", "B1"),
                QuizQuestion("demq2", "How do you politely end a Goethe B1 oral presentation?", "Sprechen Teil 2", listOf("Vielen Dank für Ihre Aufmerksamkeit! Haben Sie Fragen?", "Ich habe keine Lust mehr.", "Das war's, tschüss.", "Wo ist der Ausgang?"), 0, "Inviting examiner questions shows strong B1 pragmatic competence.", "B1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("dems1", "In my home country a lot of tea is drunk.", listOf("In", "meinem", "Heimatland", "wird", "viel", "Tee", "getrunken"), listOf("ist", "trinken"), "B1")
            ),
            speakingPhrases = listOf(
                "Mein Thema lautet heute digitale Medien im Alltag" to "My topic today is digital media in everyday life",
                "Vielen Dank für Ihre Aufmerksamkeit haben Sie noch Fragen" to "Thank you very much for your attention do you have any questions"
            ),
            listeningPrompts = listOf(
                ListeningItem("deml1", "In unserer Stadt wurde letztes Jahr ein neues Fahrradnetz gebaut. Viele Bürger sind zufrieden, weil die Wege jetzt sicherer sind.", "What was built in the city last year?", listOf("A new bicycle network", "A new airport", "A shopping mall", "An underground tunnel"), 0, "Last year a new bicycle network was built in our city. Many citizens are satisfied because the paths are safer now.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "Goethe B1 • Lesen Teil 2 (News Report)",
                passageTitle = "Mehr Solarstrom auf deutschen Dächern",
                passageText = "Im vergangenen Jahr wurden in Deutschland über eine Million neue Solaranlagen installiert. Experten betonen, dass der Umstieg durch staatliche Förderung beschleunigt wurde. Dennoch müssen die Stromnetze weiter ausgebaut werden.",
                question = "What still needs to happen according to the article?",
                options = listOf("The power grids must be expanded further", "Solar installations must be stopped", "Subsidies were cancelled", "No new panels were installed"),
                correctIndex = 0,
                explanation = "'Dennoch müssen die Stromnetze weiter ausgebaut werden' = Nevertheless the power grids must be further expanded."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "Goethe B1 • Sprechen/Schreiben Capstone Mini-Outline",
                scenarioPrompt = "Draft a short 4-sentence B1 presentation script on 'Smartphones in School'.",
                requiredPoints = listOf("Open with 'Mein Thema lautet...'", "Use one passive sentence ('wird ... genutzt/verboten')", "Contrast one pro and one con", "Close with 'Vielen Dank für Ihre Aufmerksamkeit!'"),
                modelAnswer = "Mein Thema lautet heute: Smartphones in der Schule. In meinem Heimatland wird das Handy im Unterricht oft verboten. Einerseits hilft es bei der Recherche, andererseits lenkt es ab. Vielen Dank für Ihre Aufmerksamkeit!",
                wordTarget = "40–55 words"
            )
        )
    )
}
