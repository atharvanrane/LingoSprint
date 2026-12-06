package com.example.data

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

const val BOOTSTRAP_ADMIN_EMAIL = "atharvarane606@gmail.com"

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

@Keep
@IgnoreExtraProperties
data class UserAccount(
    @DocumentId val id: String = "",
    val userId: String = "",
    val email: String = "",
    val displayName: String = "",
    val role: String = "LEARNER",
    val banned: Boolean = false,
    val banReason: String? = null,
    val energy: Long = 5L,
    val maxEnergy: Long = 5L,
    val unlimitedEnergy: Boolean = false,
    val streakDays: Long = 0L,
    val longestStreak: Long = 0L,
    val totalXp: Long = 0L,
    val activeCourseId: String = "german",
    val completedLessonIds: List<String> = emptyList(),
    val knownWordsGerman: List<String> = emptyList(),
    val knownWordsFrench: List<String> = emptyList(),
    val claimedMilestones: List<String> = emptyList(),
    val featureAiTutor: Boolean = true,
    val featureSpeaking: Boolean = true,
    val featureListening: Boolean = true,
    val featureGames: Boolean = true,
    val featureSocial: Boolean = true,
    val featureLeaderboard: Boolean = true,
    val featureTranslator: Boolean = true,
    val remindersEnabled: Boolean = true,
    val reminderHour: Long = 19L,
    val lastActiveDate: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun hasAdminPrivileges(): Boolean = role == "ADMIN"
    fun hasUnlimitedEnergy(): Boolean = unlimitedEnergy || role == "ADMIN"
    fun knownWordsFor(courseId: String): List<String> =
        if (courseId == "french") knownWordsFrench else knownWordsGerman
}

@Keep
@IgnoreExtraProperties
data class PublicProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val activeCourseId: String = "german",
    val cefrLevel: String = "A1",
    val totalXp: Long = 0L,
    val streakDays: Long = 0L,
    val discoverable: Boolean = true,
    val banned: Boolean = false,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CourseEnrollment(
    @DocumentId val id: String = "",
    val courseId: String = "german",
    val currentCefr: String = "A1",
    val targetCefr: String = "B1",
    val examDateMillis: Long = 0L,
    val dailyGoalXp: Long = 80L,
    val lessonsCompleted: Long = 0L,
    val totalLessons: Long = 8L,
    val accuracyPercent: Long = 0L,
    val active: Boolean = true,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class FriendRequest(
    @DocumentId val id: String = "",
    val fromUserId: String = "",
    val fromDisplayName: String = "",
    val toUserId: String = "",
    val toDisplayName: String = "",
    val participantUids: List<String> = emptyList(),
    val status: String = "PENDING",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CourseAnnouncement(
    @DocumentId val id: String = "",
    val courseId: String = "all",
    val title: String = "",
    val message: String = "",
    val category: String = "COURSE_UPDATE",
    val published: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

data class FlashcardItem(
    val id: String,
    val targetWord: String,
    val english: String,
    val phonetic: String,
    val cefrLevel: String,
    val partOfSpeech: String,
    val exampleTarget: String,
    val exampleEnglish: String,
    val examTip: String
)

data class QuizQuestion(
    val id: String,
    val prompt: String,
    val targetHighlight: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val cefrLevel: String
)

data class SentenceChallenge(
    val id: String,
    val englishPrompt: String,
    val correctTokens: List<String>,
    val distractorTokens: List<String>,
    val cefrLevel: String
)

data class GrammarRuleNote(
    val title: String,
    val ruleSummary: String,
    val exampleTarget: String,
    val exampleEnglish: String
)

data class ConceptTableRow(
    val col1: String,
    val col2: String,
    val col3: String = "",
    val col4: String = ""
)

data class TeachingSlide(
    val title: String,
    val syllabusTag: String,
    val conceptExplanation: String,
    val tableHeaders: List<String> = emptyList(),
    val tableRows: List<ConceptTableRow> = emptyList(),
    val workedExamples: List<Pair<String, String>> = emptyList(),
    val commonMistake: String = "",
    val examCorrectForm: String = "",
    val checkQuestion: String = "",
    val checkOptions: List<String> = emptyList(),
    val checkCorrectIndex: Int = 0,
    val checkFeedback: String = ""
)

data class CertReadingTask(
    val examSectionLabel: String,
    val passageTitle: String,
    val passageText: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

data class CertWritingTask(
    val examSectionLabel: String,
    val scenarioPrompt: String,
    val requiredPoints: List<String>,
    val modelAnswer: String,
    val wordTarget: String
)

enum class LearningPhase(val label: String) {
    TEACH("TEACH"),
    PRACTICE("PRACTICE"),
    TEST("CERT EXAM")
}

enum class LessonNodeType(val badge: String, val phase: LearningPhase) {
    TEACH_LESSON("1. Teach Classroom", LearningPhase.TEACH),
    GUIDED_COURSE("2. Guided Practice", LearningPhase.PRACTICE),
    LISTENING_LAB("3. Listening Practice", LearningPhase.PRACTICE),
    SPEAKING_LAB("4. Speaking Practice", LearningPhase.PRACTICE),
    GRAMMAR_SPRINT("Syntax Practice", LearningPhase.PRACTICE),
    CERT_CHECKPOINT("5. Official Mock Exam", LearningPhase.TEST)
}

data class CourseLessonNode(
    val lessonId: String,
    val unitId: String,
    val orderIndex: Int,
    val title: String,
    val subtitle: String,
    val nodeType: LessonNodeType,
    val mode: PracticeMode,
    val xpReward: Long,
    val estimatedMinutes: Int
)

data class ExamBlueprint(
    val officialExamName: String,
    val totalDurationMinutes: Int,
    val passThresholdPercent: Int,
    val examModules: List<String>,
    val examStrategyTip: String
)

data class CefrUnit(
    val id: String,
    val unitNumber: Int,
    val courseId: String,
    val cefrLevel: String,
    val examBadge: String,
    val syllabusDomain: String,
    val title: String,
    val subtitle: String,
    val certificationGoal: String,
    val canDoOutcomes: List<String>,
    val xpReward: Long,
    val examBlueprint: ExamBlueprint,
    val teachingSlides: List<TeachingSlide>,
    val grammarNotes: List<GrammarRuleNote>,
    val lessons: List<CourseLessonNode>,
    val flashcards: List<FlashcardItem>,
    val quizQuestions: List<QuizQuestion>,
    val sentenceChallenges: List<SentenceChallenge>,
    val speakingPhrases: List<Pair<String, String>>,
    val listeningPrompts: List<ListeningItem>,
    val certReadingTask: CertReadingTask,
    val certWritingTask: CertWritingTask
)

data class ListeningItem(
    val id: String,
    val spokenText: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val englishTranscript: String
)

data class MilestonePrize(
    val id: String,
    val title: String,
    val requirement: String,
    val energyReward: Long,
    val xpBonus: Long,
    val predicate: (UserAccount) -> Boolean
)

enum class PracticeMode(val label: String) {
    TEACH_LESSON("Interactive Classroom"),
    COURSE_LESSON("Guided Practice"),
    FLASHCARDS("Vocab Deck"),
    MATCH_GAME("Match Madness"),
    SENTENCE_SPRINT("Sentence Builder"),
    EXAM_QUIZ("Certification Mock Exam"),
    SPEAKING_DRILL("Speaking Lab"),
    LISTENING_LAB("Listening Lab")
}

data class AiChatMessage(
    val id: String,
    val fromUser: Boolean,
    val text: String,
    val streaming: Boolean = false
)

data class TranslatedKeyPhrase(
    val phrase: String,
    val literalMeaning: String,
    val usageNote: String
)

data class SuggestedReply(
    val targetText: String,
    val phonetic: String,
    val englishMeaning: String,
    val dialectStyleNote: String = ""
)

data class LocalReferenceItem(
    val term: String,
    val category: String,
    val whatItIs: String,
    val culturalSignificance: String
)

data class SpeakerOriginProfile(
    val detectedLanguage: String,
    val detectedOrigin: String,
    val regionConfidence: String,
    val toneLabel: String,
    val formalityLevel: String,
    val dialectAndSlangStyle: String,
    val originAndCultureBackground: String,
    val originClues: List<String>,
    val recommendedTtsLocale: String,
    val recommendedSpeechRate: Float = 0.96f
)

data class AiTranslationInsight(
    val sourceTranscript: String,
    val sourceLanguage: String,
    val detectedLanguage: String,
    val englishTranslation: String,
    val toneAndIntent: String,
    val cefrLevel: String,
    val plainExplanation: String,
    val speakerProfile: SpeakerOriginProfile,
    val localReferences: List<LocalReferenceItem>,
    val culturalInsights: List<String>,
    val keyPhrases: List<TranslatedKeyPhrase>,
    val suggestedReplies: List<SuggestedReply>
)

data class TwoWayReplyResult(
    val userEnglishInput: String,
    val targetLanguage: String,
    val translatedSpeech: String,
    val standardEquivalent: String,
    val phoneticGuide: String,
    val adaptedForOrigin: String,
    val adaptedToneAndSlang: String,
    val dialectChoicesNote: String,
    val ttsLocaleTag: String,
    val speechRate: Float = 0.96f
)

sealed interface InterpreterTurn {
    val id: String

    data class IncomingForeign(
        override val id: String,
        val insight: AiTranslationInsight
    ) : InterpreterTurn

    data class OutgoingReply(
        override val id: String,
        val reply: TwoWayReplyResult
    ) : InterpreterTurn
}


