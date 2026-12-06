package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AiChatMessage
import com.example.data.AiTranslationInsight
import com.example.data.AiTutorRepository
import com.example.data.CefrUnit
import com.example.data.CourseAnnouncement
import com.example.data.CourseEnrollment
import com.example.data.CourseLessonNode
import com.example.data.CurriculumCatalog
import com.example.data.FriendRequest
import com.example.data.InterpreterTurn
import com.example.data.LingoRepository
import com.example.data.MilestonePrize
import com.example.data.PracticeMode
import com.example.data.PublicProfile
import com.example.data.SpeakerOriginProfile
import com.example.data.TwoWayReplyResult
import com.example.data.UiState
import com.example.data.UserAccount
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class MainTab(val label: String) {
    LEARN("Courses"),
    TRANSLATE("Interpreter"),
    AI_TUTOR("AI Tutor"),
    SOCIAL("Compete"),
    DASHBOARD("Dashboard")
}

data class ActivePracticeSession(
    val unit: CefrUnit,
    val mode: PracticeMode,
    val lessonNode: CourseLessonNode? = null
)

class LingoViewModel(
    private val repository: LingoRepository,
    private val aiTutorRepository: AiTutorRepository,
    val currentUserId: String
) : ViewModel() {

    private val _selectedTab = MutableStateFlow(MainTab.LEARN)
    val selectedTab: StateFlow<MainTab> = _selectedTab.asStateFlow()

    private val _activeSession = MutableStateFlow<ActivePracticeSession?>(null)
    val activeSession: StateFlow<ActivePracticeSession?> = _activeSession.asStateFlow()

    private val _showAdminConsole = MutableStateFlow(false)
    val showAdminConsole: StateFlow<Boolean> = _showAdminConsole.asStateFlow()

    private val _statusBanner = MutableStateFlow<String?>(null)
    val statusBanner: StateFlow<String?> = _statusBanner.asStateFlow()

    // --- AI TUTOR STATE ---
    private val _aiScenario = MutableStateFlow("CEFR Exam Role-Play")
    val aiScenario: StateFlow<String> = _aiScenario.asStateFlow()

    private val _aiMessages = MutableStateFlow<List<AiChatMessage>>(emptyList())
    val aiMessages: StateFlow<List<AiChatMessage>> = _aiMessages.asStateFlow()

    private val _aiBusy = MutableStateFlow(false)
    val aiBusy: StateFlow<Boolean> = _aiBusy.asStateFlow()

    private val _aiError = MutableStateFlow<String?>(null)
    val aiError: StateFlow<String?> = _aiError.asStateFlow()

    // --- TWO-WAY LIVE VOICE INTERPRETER & ORIGIN/DIALECT PROFILER STATE ---
    private val _translatorLanguage = MutableStateFlow("auto")
    val translatorLanguage: StateFlow<String> = _translatorLanguage.asStateFlow()

    private val _translatorState = MutableStateFlow<UiState<AiTranslationInsight?>>(UiState.Success(null))
    val translatorState: StateFlow<UiState<AiTranslationInsight?>> = _translatorState.asStateFlow()

    private val _activeSpeakerProfile = MutableStateFlow<SpeakerOriginProfile?>(null)
    val activeSpeakerProfile: StateFlow<SpeakerOriginProfile?> = _activeSpeakerProfile.asStateFlow()

    private val _matchSpeakerDialect = MutableStateFlow(true)
    val matchSpeakerDialect: StateFlow<Boolean> = _matchSpeakerDialect.asStateFlow()

    private val _autoSpeakReplies = MutableStateFlow(true)
    val autoSpeakReplies: StateFlow<Boolean> = _autoSpeakReplies.asStateFlow()

    private val _replyState = MutableStateFlow<UiState<TwoWayReplyResult?>>(UiState.Success(null))
    val replyState: StateFlow<UiState<TwoWayReplyResult?>> = _replyState.asStateFlow()

    private val _interpreterConversation = MutableStateFlow<List<InterpreterTurn>>(emptyList())
    val interpreterConversation: StateFlow<List<InterpreterTurn>> = _interpreterConversation.asStateFlow()

    // --- FIRESTORE STREAMS WITH TWO-TIER ERROR UNWRAPPING ---
    val accountState: StateFlow<UiState<UserAccount?>> = repository.observeUserAccount(currentUserId)
        .asUiState("Failed to load account")
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Loading)

    val enrollmentsState: StateFlow<UiState<List<CourseEnrollment>>> = repository.observeEnrollments(currentUserId)
        .asUiState("Failed to load enrollments")
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Loading)

    val leaderboardState: StateFlow<UiState<List<PublicProfile>>> = repository.observeLeaderboard(currentUserId)
        .asUiState("Failed to load leaderboard")
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Loading)

    val friendRequestsState: StateFlow<UiState<List<FriendRequest>>> = repository.observeFriendRequests(currentUserId)
        .asUiState("Failed to load friend requests")
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Loading)

    val announcementsState: StateFlow<UiState<List<CourseAnnouncement>>> = repository.observeAnnouncements(currentUserId)
        .asUiState("Failed to load announcements")
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Loading)

    @OptIn(kotlinx.coroutines.ExperimentalCoroutinesApi::class)
    val adminUsersState: StateFlow<UiState<List<UserAccount>>> = accountState
        .flatMapLatest { state ->
            val account = (state as? UiState.Success)?.data
            if (account?.hasAdminPrivileges() == true) {
                repository.observeAllUsersForAdmin(currentUserId)
                    .asUiState("Failed to load accounts for admin")
            } else {
                flowOf(UiState.Success(emptyList()))
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Loading)

    init {
        viewModelScope.launch {
            val result = repository.ensureUserInitialized()
            if (result.isFailure) {
                _statusBanner.value = result.exceptionOrNull()?.localizedMessage ?: "Account sync failed"
            }
        }
    }

    fun selectTab(tab: MainTab) {
        _selectedTab.value = tab
    }

    fun openAdminConsole(open: Boolean) {
        _showAdminConsole.value = open
    }

    fun dismissBanner() {
        _statusBanner.value = null
    }

    fun launchPractice(
        account: UserAccount,
        unit: CefrUnit,
        mode: PracticeMode,
        lessonNode: CourseLessonNode? = null
    ) {
        val allowed = when (mode) {
            PracticeMode.SPEAKING_DRILL -> account.featureSpeaking
            PracticeMode.LISTENING_LAB -> account.featureListening
            PracticeMode.MATCH_GAME, PracticeMode.SENTENCE_SPRINT -> account.featureGames
            else -> true
        }
        if (!allowed) {
            _statusBanner.value = "${mode.label} is currently restricted by an administrator."
            return
        }
        if (!account.hasUnlimitedEnergy() && account.energy <= 0L) {
            _statusBanner.value = "Out of Energy! Claim a milestone prize or tap Quick Refill on Courses."
            return
        }
        _activeSession.value = ActivePracticeSession(unit = unit, mode = mode, lessonNode = lessonNode)
    }

    fun closePractice() {
        _activeSession.value = null
    }

    fun completePractice(
        account: UserAccount,
        session: ActivePracticeSession,
        xpEarned: Long,
        accuracyPercent: Int,
        learnedWords: List<String>
    ) {
        val completionId = session.lessonNode?.lessonId ?: session.unit.id
        viewModelScope.launch {
            val res = repository.recordSessionCompletion(
                account = account,
                courseId = session.unit.courseId,
                unitId = completionId,
                xpEarned = xpEarned,
                accuracyPercent = accuracyPercent,
                newlyLearnedWords = learnedWords
            )
            if (res.isSuccess) {
                val label = session.lessonNode?.title ?: session.unit.title
                _statusBanner.value = "Completed \"$label\" • +$xpEarned XP & ${learnedWords.size} words synced!"
            } else {
                _statusBanner.value = res.exceptionOrNull()?.localizedMessage ?: "Could not save session progress."
            }
            _activeSession.value = null
        }
    }

    fun switchCourse(account: UserAccount, courseId: String) {
        viewModelScope.launch {
            val res = repository.switchActiveCourse(account, courseId)
            if (res.isSuccess) {
                _aiMessages.value = emptyList()
                _statusBanner.value = "Switched flagship track to ${CurriculumCatalog.courseDisplayName(courseId)}"
            } else {
                _statusBanner.value = res.exceptionOrNull()?.localizedMessage ?: "Failed to switch course"
            }
        }
    }

    fun claimMilestone(account: UserAccount, prize: MilestonePrize) {
        viewModelScope.launch {
            val res = repository.claimMilestonePrize(account, prize)
            _statusBanner.value = if (res.isSuccess) {
                "Prize claimed: +${prize.energyReward} Energy & +${prize.xpBonus} XP!"
            } else {
                res.exceptionOrNull()?.localizedMessage ?: "Unable to claim milestone"
            }
        }
    }

    fun rechargeEnergy(account: UserAccount) {
        viewModelScope.launch {
            val res = repository.practiceEnergyRecharge(account)
            _statusBanner.value = if (res.isSuccess) {
                "Quick Refill complete! +2 Energy restored."
            } else {
                res.exceptionOrNull()?.localizedMessage ?: "Energy refill failed"
            }
        }
    }

    fun updateEnrollment(
        courseId: String,
        targetCefr: String,
        examDateMillis: Long,
        dailyGoalXp: Long,
        active: Boolean
    ) {
        viewModelScope.launch {
            val res = repository.upsertCourseEnrollment(courseId, targetCefr, examDateMillis, dailyGoalXp, active)
            _statusBanner.value = if (res.isSuccess) {
                "Saved ${CurriculumCatalog.courseDisplayName(courseId)} certification target ($targetCefr)"
            } else {
                res.exceptionOrNull()?.localizedMessage ?: "Could not update enrollment"
            }
        }
    }

    fun updateReminders(enabled: Boolean, hour: Int) {
        viewModelScope.launch {
            val res = repository.updateReminderSettings(enabled, hour)
            if (res.isFailure) {
                _statusBanner.value = res.exceptionOrNull()?.localizedMessage ?: "Failed to save reminder settings"
            }
        }
    }

    // --- AI TUTOR ACTIONS ---
    fun setAiScenario(scenario: String) {
        _aiScenario.value = scenario
        _aiMessages.value = emptyList()
        _aiError.value = null
    }

    fun resetAiChat() {
        _aiMessages.value = emptyList()
        _aiError.value = null
    }

    fun sendAiTutorMessage(account: UserAccount, userText: String) {
        val clean = userText.trim()
        if (clean.isBlank() || _aiBusy.value) return
        if (!account.featureAiTutor) {
            _aiError.value = "AI Tutor access is currently disabled by an administrator."
            return
        }
        if (!account.hasUnlimitedEnergy() && account.energy <= 0L) {
            _aiError.value = "Out of Energy! Claim a milestone prize or recharge to continue."
            return
        }

        val courseId = account.activeCourseId
        val cefrLevel = CurriculumCatalog.computedCefrLevel(account, courseId)
        val knownWords = account.knownWordsFor(courseId)
        val priorHistory = _aiMessages.value.filter { !it.streaming }
        val userMsg = AiChatMessage("u_${System.currentTimeMillis()}", true, clean)
        val botMsgId = "m_${System.currentTimeMillis() + 1}"

        _aiMessages.value = priorHistory + userMsg + AiChatMessage(botMsgId, false, "", streaming = true)
        _aiBusy.value = true
        _aiError.value = null

        viewModelScope.launch {
            try {
                val reply = aiTutorRepository.streamTutorReply(
                    courseId = courseId,
                    cefrLevel = cefrLevel,
                    knownWords = knownWords,
                    scenarioTitle = _aiScenario.value,
                    history = priorHistory,
                    userMessage = clean,
                    onChunk = { partial ->
                        _aiMessages.value = _aiMessages.value.map { msg ->
                            if (msg.id == botMsgId) msg.copy(text = partial) else msg
                        }
                    }
                )
                if (reply.isNotBlank()) {
                    _aiMessages.value = _aiMessages.value.map { msg ->
                        if (msg.id == botMsgId) msg.copy(text = reply, streaming = false) else msg
                    }
                    repository.spendEnergyForAiTurn(account)
                } else {
                    _aiMessages.value = _aiMessages.value.filterNot { it.id == botMsgId }
                    _aiError.value = "AI Tutor returned an empty reply. Please retry."
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(VM_TAG, "AI Tutor timed out", e)
                _aiMessages.value = _aiMessages.value.filterNot { it.id == botMsgId }
                _aiError.value = "AI Tutor timed out. Please try again."
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(VM_TAG, "AI Tutor failed", e)
                _aiMessages.value = _aiMessages.value.filterNot { it.id == botMsgId }
                _aiError.value = e.localizedMessage ?: "AI Tutor request failed."
            } finally {
                _aiBusy.value = false
            }
        }
    }

    // --- TWO-WAY LIVE VOICE INTERPRETER & ORIGIN/SLANG ACTIONS ---
    fun setTranslatorLanguage(courseId: String) {
        if (_translatorLanguage.value != courseId) {
            _translatorLanguage.value = courseId
            _activeSpeakerProfile.value = null
            _translatorState.value = UiState.Success(null)
            _replyState.value = UiState.Success(null)
        }
    }

    fun setMatchSpeakerDialect(enabled: Boolean) {
        _matchSpeakerDialect.value = enabled
    }

    fun setAutoSpeakReplies(enabled: Boolean) {
        _autoSpeakReplies.value = enabled
    }

    fun clearInterpreterSession() {
        _activeSpeakerProfile.value = null
        _translatorState.value = UiState.Success(null)
        _replyState.value = UiState.Success(null)
        _interpreterConversation.value = emptyList()
    }

    fun analyzeRecordedSpeech(account: UserAccount, transcript: String) {
        val clean = transcript.trim()
        if (clean.isBlank()) {
            _translatorState.value = UiState.Error("Please record or type what the person said first.")
            return
        }
        if (!account.featureTranslator) {
            _translatorState.value = UiState.Error("Live AI Interpreter access is currently disabled by an administrator.")
            return
        }
        val lang = _translatorLanguage.value
        _translatorState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val insight = aiTutorRepository.analyzeSpokenTranslation(lang, clean)
                _translatorState.value = UiState.Success(insight)
                _activeSpeakerProfile.value = insight.speakerProfile
                val turn = InterpreterTurn.IncomingForeign(
                    id = "in_${System.currentTimeMillis()}",
                    insight = insight
                )
                _interpreterConversation.value = (listOf(turn) + _interpreterConversation.value).take(20)
            } catch (e: TimeoutCancellationException) {
                Log.e(VM_TAG, "Live interpreter timed out", e)
                _translatorState.value = UiState.Error("Translation analysis timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(VM_TAG, "Live interpreter failed", e)
                _translatorState.value = UiState.Error(e.localizedMessage ?: "Failed to analyze speech.")
            }
        }
    }

    fun translateAndReplyToListener(
        account: UserAccount,
        userEnglishText: String,
        onReplyReady: (TwoWayReplyResult) -> Unit
    ) {
        val clean = userEnglishText.trim()
        if (clean.isBlank()) {
            _replyState.value = UiState.Error("Speak or type what you want to say in English first.")
            return
        }
        if (!account.featureTranslator) {
            _replyState.value = UiState.Error("Live AI Interpreter access is currently disabled by an administrator.")
            return
        }
        val langLabel = _translatorLanguage.value
        val profile = _activeSpeakerProfile.value
        val shouldMatch = _matchSpeakerDialect.value
        _replyState.value = UiState.Loading
        viewModelScope.launch {
            try {
                val reply = aiTutorRepository.generateDialectMatchedReply(
                    userEnglishText = clean,
                    targetLanguageLabel = langLabel,
                    speakerProfile = profile,
                    matchSpeakerStyle = shouldMatch
                )
                _replyState.value = UiState.Success(reply)
                val turn = InterpreterTurn.OutgoingReply(
                    id = "out_${System.currentTimeMillis()}",
                    reply = reply
                )
                _interpreterConversation.value = (listOf(turn) + _interpreterConversation.value).take(20)
                onReplyReady(reply)
            } catch (e: TimeoutCancellationException) {
                Log.e(VM_TAG, "Two-way reply timed out", e)
                _replyState.value = UiState.Error("Reply translation timed out. Please try again.")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(VM_TAG, "Two-way reply failed", e)
                _replyState.value = UiState.Error(e.localizedMessage ?: "Failed to translate reply.")
            }
        }
    }

    fun saveTranslatedWordsToVocab(account: UserAccount, insight: AiTranslationInsight) {
        val detected = insight.detectedLanguage.lowercase()
        val courseId = when {
            "french" in detected || "français" in detected -> "french"
            "german" in detected || "deutsch" in detected -> "german"
            else -> null
        }
        if (courseId == null) {
            _statusBanner.value = "Vocab sync currently applies to German & French CEFR tracks."
            return
        }
        val words = insight.keyPhrases.map { it.phrase }.filter { it.isNotBlank() }
        if (words.isEmpty()) return
        viewModelScope.launch {
            val res = repository.saveLearnedWords(account, courseId, words)
            _statusBanner.value = if (res.isSuccess) {
                "Added ${words.size} words to your ${CurriculumCatalog.courseDisplayName(courseId)} vocabulary!"
            } else {
                res.exceptionOrNull()?.localizedMessage ?: "Failed to save words"
            }
        }
    }

    // --- SOCIAL ACTIONS ---
    fun sendFollowRequest(account: UserAccount, target: PublicProfile) {
        if (!account.featureSocial) {
            _statusBanner.value = "Friends & Follow Requests are currently restricted."
            return
        }
        viewModelScope.launch {
            val res = repository.sendFollowRequest(account, target)
            _statusBanner.value = if (res.isSuccess) {
                "Follow request sent to ${target.displayName}!"
            } else {
                res.exceptionOrNull()?.localizedMessage ?: "Could not send follow request"
            }
        }
    }

    fun respondFollowRequest(requestId: String, accept: Boolean) {
        viewModelScope.launch {
            val res = repository.respondToFollowRequest(requestId, accept)
            _statusBanner.value = if (res.isSuccess) {
                if (accept) "Friend request accepted!" else "Request declined."
            } else {
                res.exceptionOrNull()?.localizedMessage ?: "Could not update request"
            }
        }
    }

    fun removeFriendConnection(requestId: String) {
        viewModelScope.launch {
            val res = repository.removeFriendRequest(requestId)
            if (res.isFailure) {
                _statusBanner.value = res.exceptionOrNull()?.localizedMessage ?: "Could not remove connection"
            }
        }
    }

    // --- ADMIN ACTIONS ---
    fun adminToggleFeature(targetUid: String, field: String, enabled: Boolean) {
        viewModelScope.launch {
            val res = repository.adminUpdateFeatureFlag(targetUid, field, enabled)
            if (res.isFailure) {
                _statusBanner.value = res.exceptionOrNull()?.localizedMessage ?: "Failed to update feature flag"
            }
        }
    }

    fun adminToggleBan(targetUid: String, banned: Boolean, reason: String) {
        viewModelScope.launch {
            val res = repository.adminSetBanStatus(targetUid, banned, reason)
            _statusBanner.value = if (res.isSuccess) {
                if (banned) "User banned for guideline violation." else "User ban lifted."
            } else {
                res.exceptionOrNull()?.localizedMessage ?: "Failed to update ban status"
            }
        }
    }

    fun adminGrantEnergy(targetUid: String, currentEnergy: Long, delta: Long) {
        viewModelScope.launch {
            val res = repository.adminGrantEnergy(targetUid, currentEnergy, delta)
            if (res.isSuccess) {
                _statusBanner.value = "Granted +$delta Energy to user account."
            } else {
                _statusBanner.value = res.exceptionOrNull()?.localizedMessage ?: "Failed to grant energy"
            }
        }
    }

    fun adminPublishAnnouncement(courseId: String, title: String, message: String, category: String) {
        viewModelScope.launch {
            val res = repository.adminPublishAnnouncement(courseId, title, message, category)
            _statusBanner.value = if (res.isSuccess) {
                "Course update published to all learners!"
            } else {
                res.exceptionOrNull()?.localizedMessage ?: "Failed to publish announcement"
            }
        }
    }

    private fun <T> Flow<T>.asUiState(fallbackError: String): Flow<UiState<T>> =
        this.map<T, UiState<T>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val root = firestoreError ?: error
                Log.w(VM_TAG, fallbackError, root)
                emit(UiState.Error(root.message ?: fallbackError))
            }

    private companion object {
        const val VM_TAG = "LingoViewModel"
        const val STOP_TIMEOUT_MS = 5000L
    }
}
