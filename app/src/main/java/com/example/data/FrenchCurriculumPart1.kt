package com.example.data

internal object FrenchCurriculumPart1 {

    val units: List<CefrUnit> = listOf(
        // ==================== A1 UNIT 1: VERY BASICS ====================
        CefrUnit(
            id = "fr_a1_foundations",
            unitNumber = 1,
            courseId = "french",
            cefrLevel = "A1",
            examBadge = "DELF A1",
            syllabusDomain = "Foundations • Accents, Silent Letters, Numbers & Être/Avoir",
            title = "Unit 1 • Accents, Silent Letters, Numbers & Être/Avoir",
            subtitle = "French pronunciation (é/è/ç/nasals), liaisons, pronouns & core verbs from zero",
            certificationGoal = "DELF A1 Production Orale Part 1: Introduce yourself, spell your name & state age",
            canDoOutcomes = listOf(
                "Read French accents (é, è, ê, ç), nasal vowels, and silent final consonants accurately",
                "Greet formally ('vous') vs informally ('tu') and count/spell details aloud",
                "Conjugate 'être' (to be) and 'avoir' (to have) for age, profession & nationality"
            ),
            xpReward = 55L,
            examBlueprint = CurriculumBuilders.delfA1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. French Accents, Silent Endings & Liaisons",
                    syllabusTag = "DELF A1 • PHONETICS & PRONUNCIATION",
                    conceptExplanation = "French pronunciation follows consistent rules! Most final consonants (s, t, d, x, z, p) are SILENT ('vous' = voo, 'petit' = puh-tee). Accents change vowel sounds clearly, and 'ç' makes C sound like a soft 'S' ('français').",
                    tableHeaders = listOf("Symbol / Rule", "Sound Guide", "DELF A1 Example"),
                    tableRows = listOf(
                        ConceptTableRow("é (aigu)", "Crisp 'ay'", "café • enchanté (nice to meet you)"),
                        ConceptTableRow("è / ê", "Open 'eh'", "très (very) • être (to be)"),
                        ConceptTableRow("ç (cédille)", "Soft 's'", "français • ça va (how's it going)"),
                        ConceptTableRow("Final s / t / d", "Usually SILENT", "Paris (pah-ree) • salut (sah-lyoo)")
                    ),
                    workedExamples = listOf(
                        "Bonjour ! Je m'appelle Priya, enchantée !" to "Hello! My name is Priya, pleased to meet you!",
                        "Je parle anglais et un peu français." to "I speak English and a little French."
                    ),
                    commonMistake = "Pronouncing the final 's' in 'français' or 'vous'",
                    examCorrectForm = "Silent final S: 'frahn-SEH' • 'voo' (unless linked to a vowel!)",
                    checkQuestion = "What does the cedilla accent on 'ç' in 'français' do?",
                    checkOptions = listOf("Makes C sound like a soft 'S'", "Makes C silent", "Makes C sound like 'K'", "Changes the gender"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Exact! Without 'ç', C before A/O/U sounds like K; 'ç' keeps it soft like S."
                ),
                TeachingSlide(
                    title = "2. The Two Pillar Verbs: être (to be) & avoir (to have)",
                    syllabusTag = "DELF A1 • CORE CONJUGATION",
                    conceptExplanation = "Master 'être' and 'avoir' first! Crucial DELF A1 rule: French uses AVOIR (to have) — NEVER être — to state your age ('J'ai 25 ans' = literally 'I have 25 years').",
                    tableHeaders = listOf("Pronoun", "être (to be)", "avoir (to have)"),
                    tableRows = listOf(
                        ConceptTableRow("je / j'", "je suis", "j'ai"),
                        ConceptTableRow("tu (informal)", "tu es", "tu as"),
                        ConceptTableRow("il / elle / on", "il est", "il a"),
                        ConceptTableRow("nous / vous", "nous sommes / vous êtes", "nous avons / vous avez")
                    ),
                    workedExamples = listOf(
                        "Je suis indien et j'ai vingt-cinq ans." to "I am Indian and I am twenty-five years old.",
                        "Vous êtes étudiant à Paris ?" to "Are you a student in Paris? (formal)"
                    ),
                    commonMistake = "Je suis 25 ans (English literal translation — loses points on DELF A1!)",
                    examCorrectForm = "J'ai 25 ans (Always use 'avoir' + number + 'ans' for age!)",
                    checkQuestion = "How do you correctly say 'I am 22 years old' in DELF A1 French?",
                    checkOptions = listOf("J'ai vingt-deux ans.", "Je suis vingt-deux ans.", "Je ai vingt-deux.", "J'est vingt-deux ans."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Parfait! Remember 'je' + vowel contracts to 'j'ai', and age always uses 'avoir'."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Age Uses 'avoir' (Not 'être')", "Say 'J'ai 30 ans' (I have 30 years), never 'Je suis 30 ans'.", "J'ai vingt-quatre ans et je suis ingénieur.", "I am 24 years old and I am an engineer."),
                GrammarRuleNote("No Article Before Professions", "After 'être', omit 'un/une' before jobs: 'Je suis médecin' (not 'un médecin').", "Elle est professeure à Lyon.", "She is a teacher in Lyon.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_a1_foundations", "A1", "DELF A1", 50L, "Accents & Être/Avoir"),
            flashcards = listOf(
                FlashcardItem("frf1", "Enchanté(e)", "Pleased to meet you", "ahn-shahn-TAY", "A1", "Greeting", "Bonjour, je m'appelle Marc, enchanté !", "Hello, my name is Marc, nice to meet you!", "Polite DELF A1 Speaking Part 1 opener."),
                FlashcardItem("frf2", "être (je suis)", "to be (I am)", "EH-truh / zhuh swee", "A1", "Verb", "Je suis étudiante à Paris.", "I am a student in Paris.", "Omit 'un/une' directly before professions."),
                FlashcardItem("frf3", "avoir (j'ai)", "to have (I have)", "ah-VWAHR / zhay", "A1", "Verb", "J'ai vingt-cinq ans.", "I am twenty-five years old.", "Always used for age, hunger, thirst & Passé Composé."),
                FlashcardItem("frf4", "épeler", "to spell", "ay-puh-LAY", "A1", "Verb", "Pouvez-vous épeler votre nom ?", "Can you spell your surname?", "DELF A1 examiners frequently ask you to spell your name!"),
                FlashcardItem("frf5", "le numéro de téléphone", "the phone number", "luh nyoo-may-ROH", "A1", "Noun (m)", "Quel est votre numéro de téléphone ?", "What is your phone number?", "French phone numbers are read in pairs (06 12 34...).")
            ),
            quizQuestions = listOf(
                QuizQuestion("frfq1", "Select the correct sentence for 'I am 20 years old':", "DELF A1 Intro", listOf("J'ai vingt ans.", "Je suis vingt ans.", "J'ai vingt.", "Je suis vingt."), 0, "French uses 'avoir' + number + 'ans' for age.", "A1"),
                QuizQuestion("frfq2", "Choose the right form of 'être' with formal 'vous':", "Vous ___ français ?", listOf("êtes", "es", "sommes", "sont"), 0, "Conjugation: vous êtes (notice the liaison 'voo-zet').", "A1"),
                QuizQuestion("frfq3", "How do you say 'I am a doctor' in French?", "Profession Rule", listOf("Je suis médecin.", "Je suis un médecin.", "J'ai médecin.", "Je es médecin."), 0, "Omit the article 'un/une' directly after 'être' + profession.", "A1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frfs1", "Hello, I am 25 years old.", listOf("Bonjour", "j'ai", "vingt-cinq", "ans"), listOf("suis", "un"), "A1"),
                SentenceChallenge("frfs2", "I am a student in Paris.", listOf("Je", "suis", "étudiant", "à", "Paris"), listOf("j'ai", "un"), "A1")
            ),
            speakingPhrases = listOf(
                "Bonjour je m'appelle Claire et j'ai vingt-cinq ans" to "Hello my name is Claire and I am 25 years old",
                "Je suis étudiant et j'habite à Lyon" to "I am a student and I live in Lyon"
            ),
            listeningPrompts = listOf(
                ListeningItem("frfl1", "Bonjour ! Je m'appelle Lucas Bernard. J'ai vingt-huit ans, je suis médecin et j'habite à Marseille.", "What is Lucas's job and city?", listOf("Doctor in Marseille", "Teacher in Paris", "Student in Lyon", "Chef in Nice"), 0, "Hello! My name is Lucas Bernard. I am 28 years old, I am a doctor and I live in Marseille.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DELF A1 • Compréhension écrite (Club Card)",
                passageTitle = "Inscription Club de Sport",
                passageText = "Nom : Moreau. Prénom : Camille. Âge : 23 ans. Profession : architecte. Ville : Bordeaux. Langues parlées : français, anglais, espagnol.",
                question = "How many languages does Camille speak?",
                options = listOf("Three languages", "Two languages", "Only French", "Four languages"),
                correctIndex = 0,
                explanation = "'Langues parlées : français, anglais, espagnol' = 3 languages."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DELF A1 • Production écrite Exercice 1 (Self-Intro)",
                scenarioPrompt = "Write a 3-sentence introduction for a French cultural club.",
                requiredPoints = listOf("Greet and state your name ('Bonjour, je m'appelle...')", "State your age using 'j'ai ... ans'", "State your job/student status & city"),
                modelAnswer = "Bonjour ! Je m'appelle Rohan Verma. J'ai vingt-six ans et je suis ingénieur. J'habite à Paris et j'aime beaucoup la culture française.",
                wordTarget = "25–35 words"
            )
        ),

        // ==================== A1 UNIT 2: GENDER, CAFÉ & NEGATION ====================
        CefrUnit(
            id = "fr_a1_core",
            unitNumber = 2,
            courseId = "french",
            cefrLevel = "A1",
            examBadge = "DELF A1",
            syllabusDomain = "A1 Survival • Noun Gender, Politeness & Negation",
            title = "Unit 2 • Gender (le/la), Café Politeness & Negation",
            subtitle = "Articles, polite 'Je voudrais', wrapping negation (ne...pas) & transit",
            certificationGoal = "Pass DELF A1 Production Orale role-plays in cafés and train stations",
            canDoOutcomes = listOf(
                "Identify masculine (le/un) and feminine (la/une) nouns and vowel elision (l')",
                "Order food & buy tickets politely using 'Je voudrais' + 's'il vous plaît'",
                "Build accurate negative sentences with 'ne ... pas' around the conjugated verb"
            ),
            xpReward = 60L,
            examBlueprint = CurriculumBuilders.delfA1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Masculine vs Feminine Nouns & Polite Ordering",
                    syllabusTag = "DELF A1 • ARTICLES & POLITENESS",
                    conceptExplanation = "Every French noun is either masculine (le / un) or feminine (la / une). Before a vowel or silent H, both 'le' and 'la' shorten to l' (l'addition, l'eau). To earn full DELF A1 sociolinguistic points, NEVER order with 'Je veux' — always use conditional 'Je voudrais'!",
                    tableHeaders = listOf("Gender", "Definite (the)", "Indefinite (a/an)", "Example"),
                    tableRows = listOf(
                        ConceptTableRow("Masculine", "le", "un", "le billet / un café"),
                        ConceptTableRow("Feminine", "la", "une", "la gare / une baguette"),
                        ConceptTableRow("Vowel / H", "l'", "un / une", "l'addition / l'eau"),
                        ConceptTableRow("Plural", "les", "des", "les billets / des croissants")
                    ),
                    workedExamples = listOf(
                        "Je voudrais un café et un croissant, s'il vous plaît." to "I would like a coffee and a croissant, please.",
                        "Où est la gare, s'il vous plaît ?" to "Where is the train station, please?"
                    ),
                    commonMistake = "Saying 'Je veux un café' (sounds demanding/impolite in France!)",
                    examCorrectForm = "'Bonjour ! Je voudrais un café, s'il vous plaît.'",
                    checkQuestion = "Which phrase earns full politeness marks in DELF A1 role-play?",
                    checkOptions = listOf("Bonjour, je voudrais un billet, s'il vous plaît.", "Je veux billet maintenant.", "Donne un billet.", "Billet !"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Bravo! 'Bonjour' + 'Je voudrais' + 's'il vous plaît' is the DELF A1 politeness triad."
                ),
                TeachingSlide(
                    title = "2. The French Negation Sandwich (ne ... pas)",
                    syllabusTag = "DELF A1 • NEGATION",
                    conceptExplanation = "To make any French sentence negative, wrap the conjugated verb like a sandwich: put 'ne' (or n' before a vowel) RIGHT BEFORE the verb, and 'pas' RIGHT AFTER it!",
                    tableHeaders = listOf("Positive", "Negative Sandwich", "English"),
                    tableRows = listOf(
                        ConceptTableRow("Je comprends.", "Je ne comprends pas.", "I do not understand."),
                        ConceptTableRow("J'habite à Lyon.", "Je n'habite pas à Lyon.", "I do not live in Lyon."),
                        ConceptTableRow("C'est loin.", "Ce n'est pas loin.", "It is not far.")
                    ),
                    workedExamples = listOf(
                        "Excusez-moi, je ne comprends pas." to "Excuse me, I do not understand.",
                        "Non merci, je ne bois pas de café." to "No thank you, I do not drink coffee."
                    ),
                    commonMistake = "Je comprends ne pas (putting both words after the verb!)",
                    examCorrectForm = "Je ne comprends pas (ne + VERB + pas!)",
                    checkQuestion = "Make 'Je parle allemand' negative:",
                    checkOptions = listOf("Je ne parle pas allemand.", "Je parle ne pas allemand.", "Ne je parle pas allemand.", "Je pas parle allemand."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Exact! 'ne' before 'parle', 'pas' directly after 'parle'."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Polite Conditional 'Je voudrais'", "Never order with 'Je veux'. DELF A1 examiners look for 'Je voudrais' + 's'il vous plaît'.", "Je voudrais un café et un croissant, s'il vous plaît.", "I would like a coffee and a croissant, please."),
                GrammarRuleNote("Wrapping Verbs in Negation (ne ... pas)", "Place 'ne' (or n') directly before the conjugated verb and 'pas' right after it.", "Excusez-moi, je ne comprends pas.", "Excuse me, I do not understand.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_a1_core", "A1", "DELF A1", 55L, "Café, Gender & Negation"),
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
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DELF A1 • Compréhension écrite (Café Menu)",
                passageTitle = "Bistrot de la Gare",
                passageText = "Formule Matin : Un café + un croissant + un jus d'orange = 6,50 €. Servi de 7h00 à 11h00. Wi-Fi gratuit ! Fermé le dimanche.",
                question = "How much does the morning breakfast combo cost?",
                options = listOf("6.50 €", "7.00 €", "11.00 €", "It is free"),
                correctIndex = 0,
                explanation = "'Formule Matin ... = 6,50 €'."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DELF A1 • Production écrite (Hotel Request)",
                scenarioPrompt = "Write a short polite message to a hotel near the station asking for a room.",
                requiredPoints = listOf("Greet politely ('Bonjour')", "Use 'Je voudrais réserver une chambre'", "Mention for how many nights & say thank you"),
                modelAnswer = "Bonjour ! Je voudrais réserver une chambre pour deux nuits à partir de vendredi. Est-ce que l'hôtel est près de la gare ? Merci beaucoup !",
                wordTarget = "25–35 words"
            )
        ),

        // ==================== A1 UNIT 3: -ER VERBS, TIME & FUTUR PROCHE ====================
        CefrUnit(
            id = "fr_a1_daily",
            unitNumber = 3,
            courseId = "french",
            cefrLevel = "A1",
            examBadge = "DELF A1",
            syllabusDomain = "A1 Everyday • Regular -ER Verbs, Time & Futur Proche",
            title = "Unit 3 • Regular -ER Verbs, Time & Near Future (Aller)",
            subtitle = "Conjugating 80% of French verbs, telling time & future plans with 'aller + inf.'",
            certificationGoal = "Write DELF A1 postcards & talk about daily schedules and upcoming plans",
            canDoOutcomes = listOf(
                "Conjugate regular -ER verbs (-e, -es, -e, -ons, -ez, -ent) cleanly",
                "Express upcoming plans effortlessly with Futur Proche ('je vais + infinitive')",
                "Write a complete 40-word DELF A1 Production Écrite postcard or invitation"
            ),
            xpReward = 65L,
            examBlueprint = CurriculumBuilders.delfA1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Regular -ER Verbs (80% of All French Verbs!)",
                    syllabusTag = "DELF A1 • PRESENT TENSE ENGINE",
                    conceptExplanation = "Over 80% of French verbs end in -ER (parler, habiter, travailler, visiter, aimer). Drop '-er' to get the stem ('parl-'), and attach: -e, -es, -e, -ons, -ez, -ent. Secret pronunciation hack: '-e', '-es', '-e', and '-ent' are ALL SILENT — so 4 of 6 forms sound identical!",
                    tableHeaders = listOf("Subject", "Ending", "parler (to speak)"),
                    tableRows = listOf(
                        ConceptTableRow("je", "-e (silent)", "je parle"),
                        ConceptTableRow("tu", "-es (silent)", "tu parles"),
                        ConceptTableRow("il / elle / on", "-e (silent)", "il parle"),
                        ConceptTableRow("nous / vous / ils", "-ons / -ez / -ent (silent)", "parlons / parlez / parlent")
                    ),
                    workedExamples = listOf(
                        "Je travaille à Paris et j'aime voyager." to "I work in Paris and I love traveling.",
                        "Nous visitons le musée à dix heures." to "We are visiting the museum at ten o'clock."
                    ),
                    commonMistake = "Pronouncing '-ent' in 'ils parlent' as 'par-LENT'",
                    examCorrectForm = "Final '-ent' on verbs is 100% SILENT -> 'eel parl'",
                    checkQuestion = "Conjugate 'travailler' (to work) for 'nous':",
                    checkOptions = listOf("nous travaillons", "nous travailler", "nous travaillent", "nous travailles"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Super! 'nous' ALWAYS takes '-ons' on regular -ER verbs."
                ),
                TeachingSlide(
                    title = "2. Expressing the Future Instantly: Futur Proche",
                    syllabusTag = "DELF A1 • PLANS & INVITATIONS",
                    conceptExplanation = "Want to talk about tonight or next weekend in DELF A1? Use the Futur Proche formula: conjugated 'aller' (to go) + ANY infinitive verb! Example: 'Je vais visiter Nice' = 'I am going to visit Nice'.",
                    tableHeaders = listOf("Pronoun", "aller (to go)", "Futur Proche Example"),
                    tableRows = listOf(
                        ConceptTableRow("je", "vais", "Je vais étudier le français."),
                        ConceptTableRow("tu", "vas", "Tu vas venir samedi ?"),
                        ConceptTableRow("il / elle", "va", "Elle va prendre le train."),
                        ConceptTableRow("nous / vous", "allons / allez", "Nous allons dîner ensemble.")
                    ),
                    workedExamples = listOf(
                        "Samedi soir, nous allons dîner au restaurant." to "Saturday evening, we are going to dine at the restaurant.",
                        "Demain, je vais visiter la tour Eiffel." to "Tomorrow, I am going to visit the Eiffel Tower."
                    ),
                    commonMistake = "Je vais visite Paris (conjugating both verbs!)",
                    examCorrectForm = "Je vais visiter Paris (keep the second verb in its infinitive '-er'!)",
                    checkQuestion = "Translate 'Tomorrow I am going to visit Lyon':",
                    checkOptions = listOf("Demain, je vais visiter Lyon.", "Demain, je vais visite Lyon.", "Demain, je suis visiter Lyon.", "Demain, j'ai visiter Lyon."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Très bien! 'je vais' + infinitive 'visiter'."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Silent '-ent' Verb Ending", "Never pronounce '-ent' at the end of 'ils/elles' verbs ('ils mangent' = eel mahnzh).", "Ils parlent français très bien.", "They speak French very well."),
                GrammarRuleNote("Telling Time With 'à ... heures'", "Use 'à' for clock times: 'à huit heures' (at 8:00), 'à midi' (at noon).", "Le cours commence à neuf heures.", "The class begins at nine o'clock.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_a1_daily", "A1", "DELF A1", 60L, "-ER Verbs & Futur Proche"),
            flashcards = listOf(
                FlashcardItem("frd1", "travailler", "to work", "trah-vy-YAY", "A1", "Verb (-er)", "Je travaille du lundi au vendredi.", "I work from Monday to Friday.", "Regular -ER verb."),
                FlashcardItem("frd2", "je vais + infinitif", "I am going to...", "zhuh veh", "A1", "Futur Proche", "Demain, je vais visiter Nice.", "Tomorrow I am going to visit Nice.", "Easiest way to express future plans in DELF A1."),
                FlashcardItem("frd3", "à huit heures", "at eight o'clock", "ah weet uhr", "A1", "Time Phrase", "Le train part à huit heures.", "The train departs at 8:00.", "Always plural 'heures' except 'une heure'."),
                FlashcardItem("frd4", "le week-end prochain", "next weekend", "luh week-end proh-SHAHN", "A1", "Time Phrase", "Le week-end prochain, nous allons voyager.", "Next weekend we are going to travel.", "Triggers Futur Proche cleanly.")
            ),
            quizQuestions = listOf(
                QuizQuestion("frdq1", "Complete the Futur Proche: 'Ce soir, nous ___ regarder un film.'", "aller + infinitif", listOf("allons", "sommes", "avons", "allez"), 0, "'nous' takes 'allons' + infinitive 'regarder'.", "A1"),
                QuizQuestion("frdq2", "Which ending is right for 'vous' on 'habiter'?", "Vous ___ à Paris ?", listOf("habitez", "habite", "habitons", "habitent"), 0, "'vous' takes '-ez' on regular -ER verbs.", "A1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frds1", "Tomorrow I am going to visit Paris.", listOf("Demain", "je", "vais", "visiter", "Paris"), listOf("suis", "visite"), "A1")
            ),
            speakingPhrases = listOf(
                "Demain je vais visiter la tour Eiffel avec mes amis" to "Tomorrow I am going to visit the Eiffel Tower with my friends",
                "Le cours commence à neuf heures du matin" to "The class begins at nine in the morning"
            ),
            listeningPrompts = listOf(
                ListeningItem("frdl1", "Salut Paul ! Samedi soir à vingt heures, je vais fêter mon anniversaire au restaurant. Tu vas venir ?", "What is the speaker inviting Paul to?", listOf("A birthday dinner at a restaurant on Saturday at 8 PM", "A morning meeting on Monday", "A train trip to London", "A French exam"), 0, "Hi Paul! Saturday night at 8 PM, I'm going to celebrate my birthday at the restaurant. Are you going to come?")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DELF A1 • Compréhension écrite (Postcard)",
                passageTitle = "Carte postale de Nice",
                passageText = "Chère Sophie, je suis en vacances à Nice ! Il fait très beau. Demain matin à 10 heures, je vais visiter le vieux port et manger une glace. Je rentre dimanche soir. Bises, Léo.",
                question = "When is Léo returning home?",
                options = listOf("Sunday evening", "Tomorrow morning at 10", "Saturday night", "Next month"),
                correctIndex = 0,
                explanation = "'Je rentre dimanche soir' = I return Sunday evening."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DELF A1 • Production écrite Exercice 2 (Postcard, 40 words)",
                scenarioPrompt = "Write a 40-word postcard to your French friend from a vacation city.",
                requiredPoints = listOf("Say where you are and the weather", "Say what you are going to do tomorrow ('je vais...')", "Say when you return & sign warmly"),
                modelAnswer = "Chère Emma, je suis en vacances à Lyon ! La ville est magnifique et il fait chaud. Demain, je vais visiter le musée et manger dans un bouchon lyonnais. Je rentre lundi matin. À bientôt, Amitiés, Kabir.",
                wordTarget = "40 words"
            )
        ),

        // ==================== A2 UNIT 4: PASSÉ COMPOSÉ (AVOIR) ====================
        CefrUnit(
            id = "fr_a2_daily",
            unitNumber = 4,
            courseId = "french",
            cefrLevel = "A2",
            examBadge = "DELF A2",
            syllabusDomain = "A2 Narration • Passé Composé (Avoir) & Appointments",
            title = "Unit 4 • Passé Composé (Avoir) & Scheduling Plans",
            subtitle = "Narrating completed past actions, appointments & handling travel delays",
            certificationGoal = "Pass DELF A2 Production Écrite past-tense emails & scheduling dialogues",
            canDoOutcomes = listOf(
                "Form Passé Composé with 'avoir' + regular (-é/-i/-u) and key irregular participles",
                "Explain travel delays and reschedule meetings politely",
                "Combine Passé Composé with Futur Proche in DELF A2 emails"
            ),
            xpReward = 80L,
            examBlueprint = CurriculumBuilders.delfA2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Building the Passé Composé With 'avoir'",
                    syllabusTag = "DELF A2 • COMPLETED PAST ACTIONS",
                    conceptExplanation = "To tell someone what happened yesterday in DELF A2, use the Passé Composé: Present-tense 'avoir' (j'ai, tu as, nous avons...) + Past Participle! Regular participles are super tidy: -er → -é, -ir → -i, -re → -u.",
                    tableHeaders = listOf("Infinitive Type", "Participle Rule", "Passé Composé Example"),
                    tableRows = listOf(
                        ConceptTableRow("-er (visiter)", "→ -é (visité)", "Hier, j'ai visité le musée du Louvre."),
                        ConceptTableRow("-ir (choisir)", "→ -i (choisi)", "Nous avons choisi un appartement lumineux."),
                        ConceptTableRow("-re (attendre)", "→ -u (attendu)", "J'ai attendu le train vingt minutes."),
                        ConceptTableRow("Irregular (faire/prendre)", "fait / pris", "Il a pris un rendez-vous.")
                    ),
                    workedExamples = listOf(
                        "Hier, j'ai visité le musée du Louvre." to "Yesterday, I visited the Louvre museum.",
                        "Nous avons choisi un appartement lumineux." to "We chose a bright apartment."
                    ),
                    commonMistake = "Hier, j'ai visiter Paris (forgetting the accent '-é' on the participle!)",
                    examCorrectForm = "Hier, j'ai visité Paris ('-é' = past participle, '-er' = infinitive)",
                    checkQuestion = "Form the Passé Composé of 'choisir' for 'nous':",
                    checkOptions = listOf("Nous avons choisi", "Nous avons choisir", "Nous sommes choisi", "Nous choisissons"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Bravo! 'avoir' ('avons') + '-ir' participle ('choisi')."
                ),
                TeachingSlide(
                    title = "2. Time, Delays & Moving Appointments",
                    syllabusTag = "DELF A2 • REAL-WORLD LOGISTICS",
                    conceptExplanation = "DELF A2 audio & role-plays love real scheduling friction: trains running late ('en retard'), moving meetings ('déplacer un rendez-vous'), and proposing new slots.",
                    tableHeaders = listOf("French Expression", "English Meaning", "Exam Phrase"),
                    tableRows = listOf(
                        ConceptTableRow("en retard / à l'heure", "late / on time", "Désolé, le train est en retard."),
                        ConceptTableRow("le rendez-vous", "appointment", "J'ai un rendez-vous chez le médecin."),
                        ConceptTableRow("déplacer / annuler", "reschedule / cancel", "Pouvons-nous déplacer notre rendez-vous ?")
                    ),
                    workedExamples = listOf(
                        "Désolé, mon train est en retard de quinze minutes." to "Sorry, my train is fifteen minutes late.",
                        "Pouvons-nous déplacer notre rendez-vous à demain ?" to "Can we move our appointment to tomorrow?"
                    ),
                    commonMistake = "Saying 'je suis tard' for 'I am late'",
                    examCorrectForm = "'Je suis en retard' (NEVER 'je suis tard'!)",
                    checkQuestion = "How do you say 'The train is on time' in French?",
                    checkOptions = listOf("Le train est à l'heure.", "Le train est en retard.", "Le train est hier.", "Le train est tard."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Exact! 'à l'heure' = on time, 'en retard' = late."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Building the Passé Composé", "Combine conjugated 'avoir' + past participle (-er -> -é, -ir -> -i, -re -> -u) for completed events.", "Hier, j'ai visité le musée du Louvre.", "Yesterday, I visited the Louvre museum."),
                GrammarRuleNote("Time & Delay Expressions", "Use 'en retard' (late), 'à l'heure' (on time), and 'déplacer un rendez-vous' (reschedule).", "Désolé, le train est en retard.", "Sorry, the train is late.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_a2_daily", "A2", "DELF A2", 65L, "Passé Composé & Plans"),
            flashcards = listOf(
                FlashcardItem("fr6", "le rendez-vous", "the appointment / meeting", "luh rahn-day-VOO", "A2", "Noun (m)", "J'ai un rendez-vous chez le médecin demain.", "I have a doctor's appointment tomorrow.", "Key DELF A2 scheduling vocabulary."),
                FlashcardItem("fr7", "hier", "yesterday", "YAIR", "A2", "Adverb", "Hier, j'ai visité le musée du Louvre.", "Yesterday, I visited the Louvre museum.", "Signals passé composé in DELF A2 writing."),
                FlashcardItem("fr8", "en retard", "late", "ahn ruh-TAHR", "A2", "Expression", "Désolé, le train est en retard.", "Sorry, the train is late.", "Opposite: 'à l'heure' (on time)."),
                FlashcardItem("fr9", "choisir", "to choose", "shwah-ZEER", "A2", "Verb", "Nous avons choisi un appartement lumineux.", "We chose a bright apartment.", "Regular -ir verb; past participle: choisi.")
            ),
            quizQuestions = listOf(
                QuizQuestion("frq3", "Select the correct Passé Composé sentence for 'Yesterday I visited Paris':", "DELF A2 Grammar", listOf("Hier, j'ai visité Paris", "Hier, je visite Paris", "Hier, je visiterai Paris", "Hier, j'ai visiter Paris"), 0, "Passé composé uses avoir + past participle ('visité').", "A2"),
                QuizQuestion("fraq2", "How do you say 'I am late' in French?", "Logistics Phrase", listOf("Je suis en retard", "Je suis tard", "J'ai tard", "Je vais tard"), 0, "Always use 'être en retard' (never 'être tard').", "A2")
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
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DELF A2 • Compréhension écrite (Email)",
                passageTitle = "Changement d'horaire",
                passageText = "Bonjour Julien, j'ai réservé les billets de cinéma pour 19h30, mais mon bus a eu vingt minutes de retard. Pouvons-nous dîner après le film plutôt qu'avant ? Merci ! Thomas.",
                question = "What does Thomas propose because of his bus delay?",
                options = listOf("Having dinner after the movie instead of before", "Cancelling the movie tickets", "Taking a taxi tomorrow", "Going to a museum"),
                correctIndex = 0,
                explanation = "'dîner après le film plutôt qu'avant' = have dinner after the film rather than before."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DELF A2 • Production écrite (Past Trip Email, 60 words)",
                scenarioPrompt = "Tell your friend about a weekend visit you just did using Passé Composé + Futur Proche.",
                requiredPoints = listOf("Use at least 2 Passé Composé verbs ('j'ai visité / j'ai mangé')", "Share one impression", "Mention a future plan with 'je vais...'"),
                modelAnswer = "Salut Clara ! Hier, j'ai visité le musée d'Orsay avec mon frère et nous avons choisi un petit café près de la Seine. J'ai beaucoup aimé les tableaux ! La semaine prochaine, je vais visiter Versailles. À très vite, Meera.",
                wordTarget = "45–60 words"
            )
        ),

        // ==================== A2 UNIT 5: ÊTRE PAST & IMPARFAIT ====================
        CefrUnit(
            id = "fr_a2_imparfait",
            unitNumber = 5,
            courseId = "french",
            cefrLevel = "A2",
            examBadge = "DELF A2",
            syllabusDomain = "A2 Storytelling • Être Verbs & Imparfait vs Passé Composé",
            title = "Unit 5 • Être Verbs & Imparfait Descriptions",
            subtitle = "DR MRS VANDERTRAMP agreement, Imparfait background scenes & childhood habits",
            certificationGoal = "Contrast Passé Composé (events) vs Imparfait (scenes/habits) in DELF A2",
            canDoOutcomes = listOf(
                "Use 'être' with movement & reflexive verbs in Passé Composé with gender/number agreement",
                "Form the Imparfait cleanly (nous stem + -ais/-ais/-ait/-ions/-iez/-aient)",
                "Weave Imparfait descriptions with Passé Composé events in DELF A2 stories"
            ),
            xpReward = 85L,
            examBlueprint = CurriculumBuilders.delfA2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Passé Composé With 'être' (Movement & Agreement)",
                    syllabusTag = "DELF A2 • ÊTRE AUXILIARY",
                    conceptExplanation = "About 16 verbs of motion/change (aller, venir, arriver, partir, entrer, sortir, naître, mourir, rester...) PLUS all reflexive verbs ('se lever') use 'être' instead of 'avoir' — and the past participle agrees with the subject (+e feminine, +s plural)!",
                    tableHeaders = listOf("Subject", "aller (to go)", "Agreement Rule"),
                    tableRows = listOf(
                        ConceptTableRow("Il (masc. sg)", "Il est allé à Nice.", "Base participle"),
                        ConceptTableRow("Elle (fem. sg)", "Elle est allée à Nice.", "Add -e"),
                        ConceptTableRow("Nous (pl)", "Nous sommes allés à Nice.", "Add -s (or -es)"),
                        ConceptTableRow("Reflexive (se lever)", "Elle s'est levée tôt.", "Always uses être + agreement!")
                    ),
                    workedExamples = listOf(
                        "Elle est arrivée à la gare à huit heures." to "She arrived at the station at eight o'clock.",
                        "Nous sommes partis en vacances en juillet." to "We left on vacation in July."
                    ),
                    commonMistake = "J'ai allé à Paris (never use 'avoir' with 'aller'!)",
                    examCorrectForm = "Je suis allé(e) à Paris ('aller' uses 'être'!)",
                    checkQuestion = "Choose the right auxiliary & agreement for 'Sophie' (fem.): 'Sophie ___ à Lyon.' (partir)",
                    checkOptions = listOf("est partie", "a parti", "est parti", "a partie"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Parfait! 'partir' takes 'être' + feminine '-e' agreement -> 'est partie'."
                ),
                TeachingSlide(
                    title = "2. Imparfait vs Passé Composé (Background vs Action)",
                    syllabusTag = "DELF A2 • STORYTELLING MASTERY",
                    conceptExplanation = "Take the 'nous' present stem (nous parlons → parl-) and add -ais, -ais, -ait, -ions, -iez, -aient (only 'être' is irregular: ét-). Use IMPARFAIT for weather, descriptions, age, and 'used to' habits; use PASSÉ COMPOSÉ for sudden completed actions!",
                    tableHeaders = listOf("Use Case", "Tense", "Example"),
                    tableRows = listOf(
                        ConceptTableRow("Weather / Mood", "Imparfait", "Il faisait beau et j'étais content."),
                        ConceptTableRow("Past Habit ('used to')", "Imparfait", "Quand j'étais petit, je jouais au foot."),
                        ConceptTableRow("Sudden Event", "Passé Composé", "Soudain, il a commencé à pleuvoir.")
                    ),
                    workedExamples = listOf(
                        "Il faisait très beau quand nous sommes arrivés à la plage." to "The weather was lovely when we arrived at the beach.",
                        "Avant, j'habitais dans un petit village." to "Before, I used to live in a small village."
                    ),
                    commonMistake = "Using Passé Composé for weather ('Il a fait beau' instead of setting the scene)",
                    examCorrectForm = "'Il faisait beau' (Imparfait sets the backdrop!)",
                    checkQuestion = "Which sentence properly combines Imparfait (scene) + Passé Composé (event)?",
                    checkOptions = listOf("Il pleuvait quand je suis sorti.", "Il a plu quand je sortais.", "Il pleut quand je suis sorti.", "Il pleuvait quand je sors."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Cinema-quality French! 'Il pleuvait' (ongoing scene) interrupted by 'je suis sorti' (action)."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Only ONE Irregular Imparfait Stem", "'être' uses 'ét-' (j'étais, c'était). Every other verb in French uses the 'nous' present stem!", "C'était une journée inoubliable.", "It was an unforgettable day."),
                GrammarRuleNote("Agreement With 'être'", "Feminine subjects add '-e', plural subjects add '-s': 'Elles sont venues'.", "Marie est restée trois jours.", "Marie stayed three days.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_a2_imparfait", "A2", "DELF A2", 70L, "Être Past & Imparfait"),
            flashcards = listOf(
                FlashcardItem("fri1", "je suis allé(e)", "I went", "zhuh swee zah-LAY", "A2", "Passé Composé", "Je suis allé à Marseille en train.", "I went to Marseille by train.", "'aller' takes 'être' + gender agreement."),
                FlashcardItem("fri2", "c'était", "it was (description)", "say-TEH", "A2", "Imparfait", "Le voyage était magnifique !", "The trip was magnificent!", "Imparfait of 'être' for opinions & descriptions."),
                FlashcardItem("fri3", "il faisait beau", "the weather was nice", "eel fuh-zeh BOH", "A2", "Imparfait", "Il faisait beau quand nous sommes arrivés.", "The weather was nice when we arrived.", "Always use Imparfait for background weather."),
                FlashcardItem("fri4", "quand j'étais petit(e)", "when I was little", "kahn zhay-teh puh-TEE", "A2", "Story Opener", "Quand j'étais petit, j'habitais à la campagne.", "When I was little, I lived in the countryside.", "Classic DELF A2 oral monologue starter.")
            ),
            quizQuestions = listOf(
                QuizQuestion("friq1", "Choose the correct Imparfait form for weather description:", "Hier, il ___ très froid.", listOf("faisait", "fait", "fera", "faisons"), 0, "Imparfait describes background weather ('il faisait').", "A2"),
                QuizQuestion("friq2", "Select the accurate plural feminine agreement:", "Mes amies ___ tôt ce matin.", listOf("sont parties", "ont parti", "sont parti", "est partie"), 0, "'partir' takes 'être' + '-es' for feminine plural 'mes amies'.", "A2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("fris1", "The weather was nice when we arrived.", listOf("Il", "faisait", "beau", "quand", "nous", "sommes", "arrivés"), listOf("avons", "fait"), "A2")
            ),
            speakingPhrases = listOf(
                "Quand j'étais petit j'habitais près de la mer" to "When I was little I used to live near the sea",
                "Il faisait très beau quand nous sommes arrivés à Nice" to "The weather was lovely when we arrived in Nice"
            ),
            listeningPrompts = listOf(
                ListeningItem("fril1", "L'été dernier, nous sommes allés en Bretagne. Il faisait doux, la mer était calme et nous avons fait du vélo tous les matins.", "Where did they go and what did they do every morning?", listOf("Brittany, where they rode bikes every morning", "Paris, where it snowed", "Geneva, for work", "Lyon, to study"), 0, "Last summer we went to Brittany. The weather was mild, the sea was calm, and we cycled every morning.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DELF A2 • Compréhension écrite (Memoir)",
                passageTitle = "Souvenirs d'enfance",
                passageText = "Quand j'avais dix ans, j'allais chez mes grands-parents chaque été. Leur maison était ancienne mais très accueillante. Un jour, mon grand-père m'a appris à cuisiner des crêpes.",
                question = "Which tense marks the one-time event of learning to make crêpes?",
                options = listOf("Passé Composé ('m'a appris')", "Imparfait ('allais')", "Futur Proche", "Present tense"),
                correctIndex = 0,
                explanation = "Repeated habits use Imparfait ('j'allais'), while the single event uses Passé Composé ('m'a appris')."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DELF A2 • Production écrite (Memorable Day)",
                scenarioPrompt = "Describe a memorable past trip using both Imparfait (scene) and Passé Composé (events).",
                requiredPoints = listOf("Set the scene with Imparfait ('Il faisait...', 'C'était...')", "Use one 'être' Passé Composé verb ('je suis allé(e) / nous sommes arrivés')", "Describe what you did"),
                modelAnswer = "L'année dernière, je suis allé en Provence avec ma famille. Il faisait très chaud et les villages étaient magnifiques ! Nous sommes arrivés samedi matin et nous avons visité un marché traditionnel. C'était inoubliable !",
                wordTarget = "45–60 words"
            )
        ),

        // ==================== A2 UNIT 6: OBJECT PRONOUNS & COMPARISONS ====================
        CefrUnit(
            id = "fr_a2_pronouns",
            unitNumber = 6,
            courseId = "french",
            cefrLevel = "A2",
            examBadge = "DELF A2",
            syllabusDomain = "A2 Fluency • Object Pronouns (le/la/lui/y) & Comparisons",
            title = "Unit 6 • Object Pronouns (le/la/lui/y) & City Comparisons",
            subtitle = "Avoiding repetition with COD/COI/y, comparing cities & DELF A2 invitations",
            certificationGoal = "Speak naturally without repeating nouns & ace DELF A2 comparisons",
            canDoOutcomes = listOf(
                "Place direct (le/la/les) and indirect (lui/leur) object pronouns BEFORE the verb",
                "Replace places introduced by 'à/dans/en' cleanly using the pronoun 'y'",
                "Compare housing, transport, and cities with 'plus/moins/aussi ... que'"
            ),
            xpReward = 90L,
            examBlueprint = CurriculumBuilders.delfA2Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Object Pronouns Go BEFORE the Verb!",
                    syllabusTag = "DELF A2 • COD / COI / Y",
                    conceptExplanation = "English puts 'it/him/her' AFTER the verb ('I see him'). French puts object pronouns DIRECTLY BEFORE the conjugated verb! Use le/la/les for direct objects, lui/leur for 'to him/her/them', and 'y' for places ('there').",
                    tableHeaders = listOf("Replaces...", "Pronoun", "Natural French"),
                    tableRows = listOf(
                        ConceptTableRow("Direct object (le film)", "le / la / les", "Je le regarde ce soir."),
                        ConceptTableRow("à + person (à Marie)", "lui / leur", "Je lui téléphone demain."),
                        ConceptTableRow("Place (à Paris / au parc)", "y ('there')", "J'y vais en métro.")
                    ),
                    workedExamples = listOf(
                        "Ce quartier est calme : j'y habite depuis deux ans." to "This neighborhood is quiet: I have lived there for two years.",
                        "Tu connais Marc ? Oui, je lui écris souvent." to "Do you know Marc? Yes, I write to him often."
                    ),
                    commonMistake = "Je téléphone lui demain (English post-verb order!)",
                    examCorrectForm = "Je lui téléphone demain (Pronoun sits BEFORE the verb!)",
                    checkQuestion = "Replace 'à Lyon' with the pronoun 'y': 'Je vais à Lyon' ->",
                    checkOptions = listOf("J'y vais.", "Je vais y.", "Je le vais.", "Je lui vais."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Spot on! 'y' replaces 'à + place' and goes right before 'vais' -> 'J'y vais'."
                ),
                TeachingSlide(
                    title = "2. Making Clear Comparisons (plus / moins / aussi ... que)",
                    syllabusTag = "DELF A2 • COMPARATIVES",
                    conceptExplanation = "Comparing two apartments, jobs, or cities is a favorite DELF A2 oral task. Watch the famous irregular comparative: 'bon' (good) NEVER becomes 'plus bon' — it becomes 'meilleur(e)'!",
                    tableHeaders = listOf("Structure", "Meaning", "Example"),
                    tableRows = listOf(
                        ConceptTableRow("plus + adj + que", "more ... than", "Le métro est plus rapide que le bus."),
                        ConceptTableRow("moins + adj + que", "less ... than", "La banlieue est moins chère que le centre."),
                        ConceptTableRow("aussi + adj + que", "as ... as", "Lyon est aussi dynamique que Bordeaux."),
                        ConceptTableRow("meilleur(e) ★", "better (NOT plus bon!)", "Ce restaurant est meilleur que l'autre.")
                    ),
                    workedExamples = listOf(
                        "Le train est plus rapide et moins cher que l'avion." to "The train is faster and less expensive than the plane.",
                        "Cet appartement est meilleur que l'ancien." to "This apartment is better than the old one."
                    ),
                    commonMistake = "Ce café est plus bon que le thé",
                    examCorrectForm = "Ce café est meilleur que le thé (ALWAYS 'meilleur'!)",
                    checkQuestion = "Choose the correct comparative of 'bon' (good):",
                    checkOptions = listOf("meilleur", "plus bon", "mieux bon", "aussi meilleur"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Exact! 'bon' -> 'meilleur(e)' (adjective), while 'bien' -> 'mieux' (adverb)."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Pronoun 'y' for Places", "'y' replaces any location introduced by à, en, dans, chez, sur.", "Tu vas à la bibliothèque ? Oui, j'y vais.", "Are you going to the library? Yes, I'm going there."),
                GrammarRuleNote("meilleur vs mieux", "Use 'meilleur(e)' for nouns ('un meilleur hôtel') and 'mieux' for verbs ('je parle mieux').", "Je parle mieux français aujourd'hui.", "I speak French better today.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_a2_pronouns", "A2", "DELF A2", 75L, "Pronouns & Comparisons"),
            flashcards = listOf(
                FlashcardItem("frp1", "j'y vais", "I am going there", "zhee VEH", "A2", "Pronoun 'y'", "Paris est superbe, j'y vais souvent.", "Paris is superb, I go there often.", "'y' replaces 'à/en/dans + place'."),
                FlashcardItem("frp2", "lui (COI)", "to him / to her", "lwee", "A2", "Indirect Pronoun", "Je lui envoie un message ce soir.", "I am sending him/her a message tonight.", "Same form 'lui' for both masculine and feminine!"),
                FlashcardItem("frp3", "meilleur(e)", "better (adjective)", "may-YUHR", "A2", "Comparative", "Ce quartier est meilleur pour les familles.", "This neighborhood is better for families.", "Never say 'plus bon'!"),
                FlashcardItem("frp4", "moins cher que", "less expensive than", "mwahn shehr kuh", "A2", "Comparative", "Le train est moins cher que la voiture.", "The train is less expensive than the car.", "Essential DELF A2 consumer comparison.")
            ),
            quizQuestions = listOf(
                QuizQuestion("frpq1", "Replace 'à mon ami' with the indirect object pronoun:", "Je téléphone à mon ami -> Je ___ téléphone.", listOf("lui", "le", "y", "les"), 0, "'téléphoner à' + singular person takes 'lui'.", "A2"),
                QuizQuestion("frpq2", "Complete the irregular comparison: 'Ce gâteau est ___ que l'autre.'", "Comparative of 'bon'", listOf("meilleur", "plus bon", "mieux", "très bon"), 0, "Adjective 'bon' becomes 'meilleur'.", "A2")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frps1", "The metro is faster than the bus.", listOf("Le", "métro", "est", "plus", "rapide", "que", "le", "bus"), listOf("meilleur", "y"), "A2")
            ),
            speakingPhrases = listOf(
                "Le métro est plus rapide et moins cher que le taxi" to "The subway is faster and cheaper than the taxi",
                "Ce musée est superbe j'y vais souvent le dimanche" to "This museum is superb I often go there on Sundays"
            ),
            listeningPrompts = listOf(
                ListeningItem("frpl1", "Nous avons visité deux appartements. Le deuxième est plus grand et moins bruyant que le premier, mais il est un peu plus loin du métro.", "Why do they like the second apartment?", listOf("It is bigger and quieter than the first", "It is right above the subway", "It is smaller and noisier", "It is free"), 0, "We visited two apartments. The second is larger and less noisy than the first, though a bit farther from the subway.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DELF A2 • Compréhension écrite (Invitation Reply)",
                passageTitle = "Invitation fête de quartier",
                passageText = "Salut Nadia, merci pour ton invitation ! Malheureusement je ne peux pas venir samedi car je travaille, mais je t'appelle dimanche matin pour déjeuner ensemble. Le nouveau café près du parc est meilleur que l'ancien !",
                question = "Why can't the writer attend Saturday's neighborhood party?",
                options = listOf("Because they are working on Saturday", "Because they are sick", "Because they dislike the café", "Because they are traveling"),
                correctIndex = 0,
                explanation = "'je ne peux pas venir samedi car je travaille'."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DELF A2 • Production écrite (Compare Two Cities)",
                scenarioPrompt = "Compare living in the city center vs the suburbs in 4–5 sentences.",
                requiredPoints = listOf("Use 'plus ... que' or 'moins ... que'", "Use 'meilleur(e)' or 'mieux'", "Use at least one object pronoun ('y', 'le', or 'lui')"),
                modelAnswer = "Le centre-ville est plus vivant que la banlieue et les transports y sont plus rapides. En revanche, les logements sont moins chers en banlieue et la qualité de vie y est souvent meilleure pour les familles. J'y habite depuis un an !",
                wordTarget = "45–60 words"
            )
        ),

        // ==================== B1 UNIT 7: SUBJUNCTIVE NECESSITY & OPINIONS ====================
        CefrUnit(
            id = "fr_b1_exam",
            unitNumber = 7,
            courseId = "french",
            cefrLevel = "B1",
            examBadge = "DELF B1",
            syllabusDomain = "B1 Core • Subjunctive (Il faut que) & Balanced Opinions",
            title = "Unit 7 • Subjunctive Necessity & B1 Opinion Framing",
            subtitle = "Expressing necessity (il faut que + subjonctif), cependant & DELF B1 arguments",
            certificationGoal = "Pass DELF B1 Production Écrite & Orale opinion defense",
            canDoOutcomes = listOf(
                "Trigger and conjugate the French Subjunctive after 'il faut que' and 'je veux que'",
                "Upgrade basic 'mais' to B1 logical connectors ('cependant', 'en effet', 'pourtant')",
                "Structure a balanced DELF B1 opinion paragraph"
            ),
            xpReward = 110L,
            examBlueprint = CurriculumBuilders.delfB1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. Necessity Triggers the Subjunctive (Il faut que)",
                    syllabusTag = "DELF B1 • SUBJONCTIF PRÉSENT",
                    conceptExplanation = "At DELF B1, using the Subjunctive mood unlocks top grammar scores! Trigger it whenever you express necessity ('il faut que'), desire ('je voudrais que'), or emotion. Take the 'ils' present stem + -e, -es, -e, -ions, -iez, -ent — and memorize key irregulars: être → soit, avoir → ait, faire → fasse!",
                    tableHeaders = listOf("Verb", "Trigger + Subjunctive", "English"),
                    tableRows = listOf(
                        ConceptTableRow("protéger (reg.)", "Il faut que nous protégions...", "We must protect..."),
                        ConceptTableRow("être ★", "Il faut qu'il soit prêt.", "He must be ready."),
                        ConceptTableRow("faire ★", "Il faut que vous fassiez attention.", "You must pay attention."),
                        ConceptTableRow("avoir ★", "Il faut qu'elle ait confiance.", "She must have confidence.")
                    ),
                    workedExamples = listOf(
                        "Il faut que nous protégions l'environnement." to "It is necessary that we protect the environment.",
                        "Il faut que le projet soit réaliste." to "The project must be realistic."
                    ),
                    commonMistake = "Il faut que nous sommes prêts (using Indicative instead of Subjunctive!)",
                    examCorrectForm = "Il faut que nous soyons prêts ('il faut que' ALWAYS demands Subjunctive!)",
                    checkQuestion = "Choose the correct Subjunctive form of 'être': 'Il faut que cette solution ___ durable.'",
                    checkOptions = listOf("soit", "est", "sera", "était"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Magnifique! 'soit' is the 3rd-person singular subjunctive of 'être'."
                ),
                TeachingSlide(
                    title = "2. B1 Logical Connectors (Articulateurs Logiques)",
                    syllabusTag = "DELF B1 • COHESION & OPINION",
                    conceptExplanation = "DELF B1 rubrics explicitly award points for 'cohérence et cohésion'. Replace repetitive 'et / mais' with crisp B1 discourse markers.",
                    tableHeaders = listOf("Function", "B1 Connector", "Model Sentence"),
                    tableRows = listOf(
                        ConceptTableRow("Opinion", "À mon avis / Selon moi", "À mon avis, apprendre deux langues est un atout."),
                        ConceptTableRow("Contrast", "cependant / pourtant", "Le projet est ambitieux ; cependant, il est réalisable."),
                        ConceptTableRow("Proof", "en effet / par exemple", "En effet, le télétravail réduit le stress.")
                    ),
                    workedExamples = listOf(
                        "Le projet est ambitieux ; cependant, il est réalisable." to "The project is ambitious; however, it is feasible.",
                        "À mon avis, le télétravail présente un grand avantage." to "In my opinion, remote work presents a big advantage."
                    ),
                    commonMistake = "Writing 'mais ... mais ... mais' in every paragraph",
                    examCorrectForm = "Alternate 'cependant', 'pourtant', and 'par contre'",
                    checkQuestion = "Which B1 connector formally replaces 'mais' (however)?",
                    checkOptions = listOf("cependant", "hier", "beaucoup", "toujours"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Exact! 'cependant' instantly elevates essay and oral register."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Necessity Triggers the Subjunctive", "'Il faut que' always introduces the subjunctive mood (que nous protégions, qu'il soit).", "Il faut que nous protégions l'environnement.", "It is necessary that we protect the environment."),
                GrammarRuleNote("Logical Connectors ('cependant')", "Replace basic 'mais' with 'cependant' (however) to boost cohesion points in DELF B1.", "Le projet est ambitieux ; cependant, il est réalisable.", "The project is ambitious; however, it is feasible.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_b1_exam", "B1", "DELF B1", 85L, "Subjunctive & Opinions"),
            flashcards = listOf(
                FlashcardItem("fr10", "cependant", "however", "suh-pahn-DAHN", "B1", "Connector", "Le projet est ambitieux ; cependant, il est réalisable.", "The project is ambitious; however, it is feasible.", "High-value DELF B1 essay transition."),
                FlashcardItem("fr11", "il faut que", "it is necessary that", "eel foh kuh", "B1", "Expression", "Il faut que nous protégions l'environnement.", "We must protect the environment.", "Always triggers the French subjunctive mood!"),
                FlashcardItem("fr12", "à mon avis", "in my opinion", "ah mohn ah-VEE", "B1", "Discourse", "À mon avis, apprendre deux langues est un atout.", "In my opinion, learning two languages is an asset.", "Essential for DELF B1 oral defense."),
                FlashcardItem("fr13", "un avantage", "an advantage", "uhn ah-vahn-TAHZH", "B1", "Noun (m)", "Le télétravail présente un grand avantage.", "Remote work presents a big advantage.", "Pair with 'un inconvénient' (drawback).")
            ),
            quizQuestions = listOf(
                QuizQuestion("frq4", "Which connector cleanly contrasts two arguments in DELF B1 writing?", "Essay Cohesion", listOf("cependant", "bonjour", "hier", "beaucoup"), 0, "'cependant' (however) raises coherence scores in DELF B1.", "B1"),
                QuizQuestion("frbq2", "Complete with the Subjunctive of 'faire': 'Il faut que nous ___ un effort.'", "Subjunctive Trigger", listOf("fassions", "faisons", "ferons", "avons fait"), 0, "Irregular subjunctive stem of 'faire' is 'fass-' -> 'que nous fassions'.", "B1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frs4", "In my opinion, remote work has a big advantage.", listOf("À", "mon", "avis", "le", "télétravail", "a", "un", "avantage"), listOf("retard", "gare"), "B1")
            ),
            speakingPhrases = listOf(
                "À mon avis le télétravail présente un grand avantage" to "In my opinion remote work presents a big advantage",
                "Il faut que nous protégions l'environnement ensemble" to "We must protect the environment together"
            ),
            listeningPrompts = listOf(
                ListeningItem("frl3", "À mon avis, le télétravail est très pratique ; cependant, il faut garder le contact avec son équipe.", "What nuance does the speaker make?", listOf("Remote work is practical, however staying in touch with the team matters", "Remote work should be banned", "They only work weekends", "Teams never meet"), 0, "In my opinion, remote work is very practical; however, you must keep in touch with your team.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DELF B1 • Compréhension écrite (Opinion Column)",
                passageTitle = "Travailler à distance : liberté ou isolement ?",
                passageText = "Le télétravail permet de réduire le temps de trajet et d'améliorer l'équilibre personnel. Cependant, de nombreux managers soulignent qu'il faut que les équipes maintiennent des réunions régulières pour préserver l'esprit collectif.",
                question = "What do many managers insist is necessary for remote teams?",
                options = listOf("Maintaining regular meetings to preserve team spirit", "Ending remote work immediately", "Increasing commute times", "Eliminating all managers"),
                correctIndex = 0,
                explanation = "'il faut que les équipes maintiennent des réunions régulières pour préserver l'esprit collectif'."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DELF B1 • Production écrite (Forum Opinion)",
                scenarioPrompt = "Give your opinion on remote work in a DELF B1 online forum.",
                requiredPoints = listOf("Open with 'À mon avis'", "Use 'cependant' to show a nuanced drawback", "Include one 'il faut que + subjonctif' recommendation"),
                modelAnswer = "À mon avis, le télétravail présente un grand avantage car il évite les embouteillages. Cependant, il peut parfois créer de l'isolement. C'est pourquoi il faut que l'entreprise organise des journées communes au bureau afin que l'équipe soit soudée.",
                wordTarget = "55–75 words"
            )
        ),

        // ==================== B1 UNIT 8: FUTUR SIMPLE & CONDITIONNEL ====================
        CefrUnit(
            id = "fr_b1_tenses",
            unitNumber = 8,
            courseId = "french",
            cefrLevel = "B1",
            examBadge = "DELF B1",
            syllabusDomain = "B1 Hypotheses • Futur Simple, Conditionnel & Si-Clauses",
            title = "Unit 8 • Futur Simple, Conditionnel & Si-Clauses",
            subtitle = "Long-term plans, polite advice (je devrais/ferais) & hypothetical 'Si + Imparfait'",
            certificationGoal = "Discuss future career goals and hypothetical solutions cleanly in DELF B1",
            canDoOutcomes = listOf(
                "Conjugate Futur Simple (infinitive + -ai/-as/-a/-ons/-ez/-ont) & key stems (ser-, aur-, fer-, ir-)",
                "Form Conditionnel Présent (future stem + Imparfait endings) for advice and wishes",
                "Build error-free French Si-clauses ('Si j'avais..., je ferais...')"
            ),
            xpReward = 115L,
            examBlueprint = CurriculumBuilders.delfB1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. One Stem, Two Tenses: Futur Simple & Conditionnel",
                    syllabusTag = "DELF B1 • FUTURE & CONDITIONAL",
                    conceptExplanation = "Awesome shortcut! Futur Simple ('will') and Conditionnel ('would') share the EXACT SAME stem (usually the full infinitive, or irregulars: être → ser-, avoir → aur-, faire → fer-, aller → ir-, pouvoir → pourr-). Add 'avoir' endings for Future, or Imparfait endings (-ais, -ait...) for Conditional!",
                    tableHeaders = listOf("Verb (Stem)", "Futur Simple ('will')", "Conditionnel ('would')"),
                    tableRows = listOf(
                        ConceptTableRow("parler (parler-)", "je parlerai", "je parlerais"),
                        ConceptTableRow("être (ser-)", "ce sera utile", "ce serait utile"),
                        ConceptTableRow("faire (fer-)", "nous ferons", "nous ferions"),
                        ConceptTableRow("pouvoir (pourr-)", "vous pourrez", "vous pourriez")
                    ),
                    workedExamples = listOf(
                        "L'an prochain, je passerai le DELF B1 à Lyon." to "Next year, I will take the DELF B1 in Lyon.",
                        "À votre place, je choisirais cette formation." to "In your place, I would choose this training."
                    ),
                    commonMistake = "Putting 'conditionnel' right after 'si' ('Si j'aurais le temps...')",
                    examCorrectForm = "NEVER put -rais right after 'si'! Always: 'Si + IMPARFAIT, ... CONDITIONNEL'",
                    checkQuestion = "Fix the classic error: 'Si j'___ plus de temps, je voyagerais.'",
                    checkOptions = listOf("avais (Imparfait)", "aurais (Conditionnel)", "aurai (Futur)", "ai (Présent)"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Golden DELF B1 rule mastered! 'Si + Imparfait (avais) -> Conditionnel (voyagerais)'."
                ),
                TeachingSlide(
                    title = "2. The Two Essential Si-Clauses for DELF B1",
                    syllabusTag = "DELF B1 • HYPOTHETICAL REASONING",
                    conceptExplanation = "Memorize the two exact tense pairings after 'si' (if) — they cover 95% of DELF B1 planning and hypothetical speaking prompts!",
                    tableHeaders = listOf("Type", "Si-Clause", "Main Clause"),
                    tableRows = listOf(
                        ConceptTableRow("Real / Likely", "Si + Présent", "Futur Simple ('Si tu étudies, tu réussiras.')"),
                        ConceptTableRow("Hypothetical", "Si + Imparfait", "Conditionnel ('Si j'habitais à Paris, j'irais au théâtre.')")
                    ),
                    workedExamples = listOf(
                        "Si nous investissons dans les trains, les gens voyageront mieux." to "If we invest in trains, people will travel better.",
                        "Si j'avais un meilleur salaire, j'achèterais un vélo électrique." to "If I had a better salary, I would buy an e-bike."
                    ),
                    commonMistake = "Saying 'Si tu étudieras, tu réussiras' (no future right after 'si'!)",
                    examCorrectForm = "'Si tu étudies, tu réussiras' (Present after 'si', Future in main clause!)",
                    checkQuestion = "Complete the likely future condition: 'Si le temps est beau, nous ___ au parc.'",
                    checkOptions = listOf("irons", "allions", "irions", "sommes allés"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Exact! 'Si + Présent (est)' pairs with 'Futur Simple (irons)'."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("No Future or Conditional Directly After 'Si'", "After 'si' (= if), use Présent (for real future) or Imparfait (for hypotheticals) — NEVER Futur or Conditionnel!", "Si je pouvais, je partirais demain.", "If I could, I would leave tomorrow."),
                GrammarRuleNote("Giving Diplomatic Advice With 'devrais / pourrais'", "Conditionnel of 'devoir' & 'pouvoir' softens recommendations gracefully.", "Vous devriez essayer cette méthode.", "You should try this method.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_b1_tenses", "B1", "DELF B1", 90L, "Futur, Conditionnel & Si"),
            flashcards = listOf(
                FlashcardItem("frt1", "ce serait", "it would be", "suh suh-REH", "B1", "Conditionnel", "Ce serait une excellente idée.", "It would be an excellent idea.", "Conditionnel of 'être' (stem 'ser-')."),
                FlashcardItem("frt2", "vous devriez", "you should (polite)", "voo duh-vree-YAY", "B1", "Conditionnel", "Vous devriez préparer un plan clair.", "You should prepare a clear outline.", "High-value DELF B1 advice phrase."),
                FlashcardItem("frt3", "à ta / votre place", "in your place", "ah voh-truh plahs", "B1", "Expression", "À votre place, j'accepterais cette offre.", "In your place, I would accept this offer.", "Classic trigger for Conditionnel."),
                FlashcardItem("frt4", "réussir", "to succeed / pass (exam)", "ray-yoo-SEER", "B1", "Verb", "Si tu pratiques chaque jour, tu réussiras.", "If you practice daily, you will pass.", "Future stem: réussir- + -as.")
            ),
            quizQuestions = listOf(
                QuizQuestion("frtq1", "Complete the hypothetical Si-clause:", "Si nous ___ plus de budget, nous créerions un parc.", listOf("avions", "aurions", "aurons", "avons"), 0, "'Si + Imparfait (avions)' + Conditionnel ('créerions').", "B1"),
                QuizQuestion("frtq2", "Choose the Conditionnel of 'pouvoir' for polite request:", "___-vous m'aider, s'il vous plaît ?", listOf("Pourriez", "Pouvez", "Pourrez", "Pouviez"), 0, "Irregular stem 'pourr-' + '-iez' = 'Pourriez-vous'.", "B1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frts1", "In your place, I would accept this offer.", listOf("À", "votre", "place", "j'accepterais", "cette", "offre"), listOf("acceptais", "serai"), "B1")
            ),
            speakingPhrases = listOf(
                "Si j'avais plus de temps j'apprendrais une troisième langue" to "If I had more time I would learn a third language",
                "À votre place je choisirais cette formation professionnelle" to "In your place I would choose this professional training"
            ),
            listeningPrompts = listOf(
                ListeningItem("frtl1", "Si j'obtiens mon diplôme l'année prochaine, je chercherai un emploi à Montréal. Ce serait une expérience incroyable !", "What will the speaker do if they graduate next year?", listOf("Look for a job in Montreal", "Move back home immediately", "Quit studying French", "Open a bakery in Lyon"), 0, "If I get my degree next year, I will look for a job in Montreal. It would be an incredible experience!")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DELF B1 • Compréhension écrite (Advice Letter)",
                passageTitle = "Changer de carrière à 35 ans ?",
                passageText = "Si vous souhaitez changer de métier, vous devriez d'abord faire un bilan de compétences. Si vous prenez le temps de vous former, vous trouverez plus facilement un poste épanouissant.",
                question = "What is the first step recommended before switching careers?",
                options = listOf("Doing a skills assessment ('bilan de compétences')", "Quitting immediately with no plan", "Moving abroad without training", "Ignoring your skills"),
                correctIndex = 0,
                explanation = "'vous devriez d'abord faire un bilan de compétences'."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DELF B1 • Production écrite (Advice Email)",
                scenarioPrompt = "Your friend wants to learn French to study in Paris. Give advice using Si-clauses & Conditionnel.",
                requiredPoints = listOf("Use one 'Si + Présent -> Futur Simple'", "Use one 'À ta place / Tu devrais + infinitif'", "Encourage them warmly"),
                modelAnswer = "Salut Sam ! Si tu écoutes un podcast français chaque matin, tu progresseras très vite. À ta place, je m'inscrirais aussi à un atelier de conversation : ce serait idéal pour prendre confiance. Tu devrais viser le DELF B1 dès juin ! Courage, Ana.",
                wordTarget = "50–65 words"
            )
        ),

        // ==================== B1 UNIT 9: RELATIVE PRONOUNS (DONT) & ORAL DEFENSE ====================
        CefrUnit(
            id = "fr_b1_debate",
            unitNumber = 9,
            courseId = "french",
            cefrLevel = "B1",
            examBadge = "DELF B1",
            syllabusDomain = "B1 Capstone • Relative Pronouns (qui/que/dont/où) & Point de Vue",
            title = "Unit 9 • Relative Pronouns (qui/que/dont/où) & B1 Defense",
            subtitle = "Complex sentence linking with 'dont' & mastering DELF B1 Production Orale Part 3",
            certificationGoal = "Deliver the official DELF B1 Point de Vue monologue & pass B1 certification",
            canDoOutcomes = listOf(
                "Choose accurately among qui (subject), que (object), où (place/time), and dont (de + noun)",
                "Deliver a structured 3-minute DELF B1 Part 3 Point de Vue monologue",
                "Respond confidently to examiner follow-up questions"
            ),
            xpReward = 125L,
            examBlueprint = CurriculumBuilders.delfB1Blueprint,
            teachingSlides = listOf(
                TeachingSlide(
                    title = "1. The 4 Relative Pronouns: qui, que, où, dont",
                    syllabusTag = "DELF B1 • SENTENCE LINKING",
                    conceptExplanation = "Stop writing choppy short sentences! Link ideas like a native B1 speaker using 4 pronouns. Secret trick for 'dont': whenever a verb or phrase uses 'DE' (parler de, avoir besoin de, être fier de), ALWAYS use 'dont'!",
                    tableHeaders = listOf("Pronoun", "Followed By / Replaces", "DELF B1 Example"),
                    tableRows = listOf(
                        ConceptTableRow("qui", "Followed directly by a VERB", "C'est un sujet qui intéresse tout le monde."),
                        ConceptTableRow("que / qu'", "Followed by a SUBJECT + verb", "Le livre que je lis est passionnant."),
                        ConceptTableRow("où", "Place or Time ('where/when')", "La ville où j'habite est verte."),
                        ConceptTableRow("dont ★", "Replaces 'DE + noun'", "Voici le projet dont je suis fier.")
                    ),
                    workedExamples = listOf(
                        "C'est un défi dont nous devons parler ensemble." to "It is a challenge that we must talk about together.",
                        "L'article que nous avons lu pose une question essentielle." to "The article that we read raises an essential question."
                    ),
                    commonMistake = "Le film que je t'ai parlé (parler DE -> must use 'dont'!)",
                    examCorrectForm = "Le film dont je t'ai parlé (parler de -> 'dont'!)",
                    checkQuestion = "Since 'avoir besoin DE' uses 'de', fill the blank: 'C'est l'outil ___ j'ai besoin.'",
                    checkOptions = listOf("dont", "que", "qui", "où"),
                    checkCorrectIndex = 0,
                    checkFeedback = "Bravo! 'avoir besoin de' -> 'dont' ('l'outil dont j'ai besoin')."
                ),
                TeachingSlide(
                    title = "2. DELF B1 Production Orale Part 3: Point de Vue",
                    syllabusTag = "DELF B1 • ORAL MONOLOGUE PLAN",
                    conceptExplanation = "In DELF B1 Speaking Part 3, you read a short press clip, take 10 minutes to prep, and present your viewpoint for 3 minutes followed by a live discussion with the examiner.",
                    tableHeaders = listOf("Monologue Step", "B1 Power Formula", "Goal"),
                    tableRows = listOf(
                        ConceptTableRow("1. Intro", "Ce document aborde la question de...", "Summarize the article's theme"),
                        ConceptTableRow("2. Plan", "Dans un premier temps..., puis...", "Announce your 2-part plan"),
                        ConceptTableRow("3. Example", "Pour illustrer mon propos...", "Ground arguments in real life"),
                        ConceptTableRow("4. Conclusion", "En conclusion, je pense qu'il faut...", "Clear final takeaway")
                    ),
                    workedExamples = listOf(
                        "Ce document aborde la question de l'usage des écrans chez les jeunes." to "This document addresses the issue of screen use among young people.",
                        "En conclusion, je pense qu'un équilibre est indispensable." to "In conclusion, I think a balance is essential."
                    ),
                    commonMistake = "Reading the prompt word-for-word instead of giving your own structured viewpoint",
                    examCorrectForm = "Paraphrase the topic in 1 sentence, then present 2 personal arguments + conclusion",
                    checkQuestion = "Which phrase cleanly introduces the article's topic in DELF B1 Speaking Part 3?",
                    checkOptions = listOf("Ce document aborde la question de...", "Bonjour, je voudrais un café.", "Hier, il faisait beau.", "L'addition, s'il vous plaît."),
                    checkCorrectIndex = 0,
                    checkFeedback = "Examiner-approved! Clear framing immediately sets a B1 tone."
                )
            ),
            grammarNotes = listOf(
                GrammarRuleNote("Quick Check: qui vs que", "If a verb comes right after the blank, pick 'qui'. If a subject (je/tu/nous/le...) comes after, pick 'que' (unless the verb takes 'de' -> 'dont').", "Les compétences que nous développons sont clés.", "The skills that we develop are key."),
                GrammarRuleNote("Top 'dont' Verbs", "parler de, avoir besoin de, avoir envie de, rêver de, être fier de -> ALWAYS use 'dont'.", "C'est le diplôme dont je rêve.", "That is the diploma I dream of.")
            ),
            lessons = CurriculumBuilders.buildTeachPracticeTestLessons("fr_b1_debate", "B1", "DELF B1", 95L, "Relative Pronouns & Defense"),
            flashcards = listOf(
                FlashcardItem("frb1", "dont", "of which / about which / whose", "dohn", "B1", "Rel. Pronoun", "C'est un métier dont je suis passionné.", "It is a profession I am passionate about.", "Replaces any phrase built with 'de'."),
                FlashcardItem("frb2", "aborder la question de", "to address the issue of", "ah-bor-DAY", "B1", "Oral Opener", "Cet article aborde la question du climat.", "This article addresses the issue of climate.", "Gold-standard DELF B1 Point de Vue opener."),
                FlashcardItem("frb3", "dans un premier temps", "firstly / in a first stage", "dahn zuhn pruh-myay tahn", "B1", "Discourse", "Dans un premier temps, analysons les bénéfices.", "Firstly, let us analyze the benefits.", "Signals clear B1 oral structure."),
                FlashcardItem("frb4", "un équilibre", "a balance", "uhn ay-kee-LEE-bruh", "B1", "Noun (m)", "Il faut trouver un juste équilibre.", "We must find a fair balance.", "Universal DELF B1 conclusion keyword.")
            ),
            quizQuestions = listOf(
                QuizQuestion("frbq3", "Fill the blank ('rêver de' takes 'de'): 'Voici le voyage ___ je rêve.'", "Relative Pronoun", listOf("dont", "que", "qui", "où"), 0, "'rêver de' requires 'dont'.", "B1"),
                QuizQuestion("frbq4", "Choose 'qui' or 'que': 'C'est une initiative ___ aide les étudiants.'", "Subject Relative", listOf("qui", "que", "dont", "où"), 0, "A verb ('aide') directly follows the blank, so use subject pronoun 'qui'.", "B1")
            ),
            sentenceChallenges = listOf(
                SentenceChallenge("frbs1", "This is the tool that I need.", listOf("Voici", "l'outil", "dont", "j'ai", "besoin"), listOf("que", "qui"), "B1")
            ),
            speakingPhrases = listOf(
                "Ce document aborde la question de l'équilibre entre travail et vie privée" to "This document addresses the question of work-life balance",
                "C'est un projet dont toute notre équipe est fière" to "It is a project of which our whole team is proud"
            ),
            listeningPrompts = listOf(
                ListeningItem("frbl1", "Dans un premier temps, cet article montre l'importance du sport à l'école, un sujet dont les parents parlent de plus en plus.", "What topic are parents discussing more and more?", listOf("The importance of sports in school", "Cancelling summer holidays", "Train ticket prices", "Cooking recipes"), 0, "Firstly, this article shows the importance of sports at school, a subject that parents talk about more and more.")
            ),
            certReadingTask = CertReadingTask(
                examSectionLabel = "DELF B1 • Compréhension écrite (Capstone Press Clip)",
                passageTitle = "Les bibliothèques deviennent des tiers-lieux",
                passageText = "Les bibliothèques municipales ne sont plus seulement des lieux silencieux où l'on emprunte des livres. Ce sont aujourd'hui des espaces vivants qui proposent des ateliers numériques dont les citoyens ont besoin.",
                question = "How have municipal libraries evolved according to the article?",
                options = listOf("They now act as lively spaces offering digital workshops citizens need", "They stopped lending books completely", "They became silent-only archives", "They closed to the public"),
                correctIndex = 0,
                explanation = "'des espaces vivants qui proposent des ateliers numériques dont les citoyens ont besoin'."
            ),
            certWritingTask = CertWritingTask(
                examSectionLabel = "DELF B1 • Production Orale/Écrite Capstone Script",
                scenarioPrompt = "Draft a 4-sentence DELF B1 Point de Vue outline on 'Public Libraries in the Digital Age'.",
                requiredPoints = listOf("Open with 'Ce document aborde la question de...'", "Use 'dont' or 'qui' cleanly", "Conclude with 'En conclusion...'"),
                modelAnswer = "Ce document aborde la question du rôle des bibliothèques aujourd'hui. Dans un premier temps, ce sont des lieux gratuits qui garantissent l'accès au savoir dont tous les étudiants ont besoin. En conclusion, elles restent indispensables malgré Internet.",
                wordTarget = "40–55 words"
            )
        )
    )
}
