package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.core.authStateFlow
import com.example.core.configureAppCheck
import com.example.core.signOutUser
import com.example.data.AiChatMessage
import com.example.data.AiTranslationInsight
import com.example.data.AiTutorRepository
import com.example.data.CourseAnnouncement
import com.example.data.CourseEnrollment
import com.example.data.FriendRequest
import com.example.data.InterpreterTurn
import com.example.data.LingoRepository
import com.example.data.PublicProfile
import com.example.data.SpeakerOriginProfile
import com.example.data.TwoWayReplyResult
import com.example.data.UiState
import com.example.data.UserAccount
import com.example.media.SpeechAudioManager
import com.example.notifications.DeadlineNotificationManager
import com.example.ui.screens.AdminConsoleScreen
import com.example.ui.screens.AiTutorScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.BannedAccountScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.LearnPathScreen
import com.example.ui.screens.LessonGameRunnerScreen
import com.example.ui.screens.LiveTranslatorScreen
import com.example.ui.screens.SocialLeaderboardScreen
import com.example.ui.theme.LingoSprintTheme
import com.example.viewmodel.LingoViewModel
import com.example.viewmodel.MainTab
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure App Check with launch intent BEFORE any UI, ViewModels, or Firebase operations.
        configureAppCheck(this, intent)
        DeadlineNotificationManager.ensureChannel(this)
        enableEdgeToEdge()

        setContent {
            LingoSprintTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LingoSprintRoot()
                }
            }
        }
    }
}

@Composable
private fun LingoSprintRoot() {
    val auth = Firebase.auth
    val currentUser by auth.authStateFlow().collectAsStateWithLifecycle(initialValue = auth.currentUser)
    val user = currentUser

    if (user == null) {
        AuthScreen(onAuthSuccess = { /* AuthStateFlow transitions automatically */ })
    } else {
        key(user.uid) {
            AuthenticatedShell(currentUserId = user.uid)
        }
    }
}

@Composable
private fun AuthenticatedShell(currentUserId: String) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val speechManager = remember(context) { SpeechAudioManager(context) }

    DisposableEffect(speechManager) {
        onDispose { speechManager.release() }
    }

    val viewModel: LingoViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                LingoViewModel(
                    repository = LingoRepository(db),
                    aiTutorRepository = AiTutorRepository(),
                    currentUserId = currentUserId
                )
            }
        }
    )

    val accountState by viewModel.accountState.collectAsStateWithLifecycle()
    val enrollmentsState by viewModel.enrollmentsState.collectAsStateWithLifecycle()
    val leaderboardState by viewModel.leaderboardState.collectAsStateWithLifecycle()
    val friendRequestsState by viewModel.friendRequestsState.collectAsStateWithLifecycle()
    val announcementsState by viewModel.announcementsState.collectAsStateWithLifecycle()
    val adminUsersState by viewModel.adminUsersState.collectAsStateWithLifecycle()

    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val activeSession by viewModel.activeSession.collectAsStateWithLifecycle()
    val showAdminConsole by viewModel.showAdminConsole.collectAsStateWithLifecycle()
    val statusBanner by viewModel.statusBanner.collectAsStateWithLifecycle()

    val aiScenario by viewModel.aiScenario.collectAsStateWithLifecycle()
    val aiMessages by viewModel.aiMessages.collectAsStateWithLifecycle()
    val aiBusy by viewModel.aiBusy.collectAsStateWithLifecycle()
    val aiError by viewModel.aiError.collectAsStateWithLifecycle()

    val translatorLanguage by viewModel.translatorLanguage.collectAsStateWithLifecycle()
    val translatorState by viewModel.translatorState.collectAsStateWithLifecycle()
    val activeSpeakerProfile by viewModel.activeSpeakerProfile.collectAsStateWithLifecycle()
    val matchSpeakerDialect by viewModel.matchSpeakerDialect.collectAsStateWithLifecycle()
    val autoSpeakReplies by viewModel.autoSpeakReplies.collectAsStateWithLifecycle()
    val replyState by viewModel.replyState.collectAsStateWithLifecycle()
    val interpreterConversation by viewModel.interpreterConversation.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(statusBanner) {
        val msg = statusBanner
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            viewModel.dismissBanner()
        }
    }

    val handleSignOut: () -> Unit = {
        speechManager.stopListening()
        signOutUser(credentialManager, scope)
    }

    when (val state = accountState) {
        is UiState.Loading -> {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return
        }
        is UiState.Error -> {
            Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                Text(
                    text = state.message,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            return
        }
        is UiState.Success -> {
            val account = state.data
            if (account == null) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
                return
            }

            if (account.banned) {
                BannedAccountScreen(banReason = account.banReason, onSignOut = handleSignOut)
                return
            }

            val session = activeSession
            if (session != null) {
                LessonGameRunnerScreen(
                    unit = session.unit,
                    mode = session.mode,
                    lessonNode = session.lessonNode,
                    speechManager = speechManager,
                    onClose = { viewModel.closePractice() },
                    onComplete = { xp, acc, words ->
                        viewModel.completePractice(account, session, xp, acc, words)
                    }
                )
                return
            }

            if (showAdminConsole && account.hasAdminPrivileges()) {
                AdminConsoleScreen(
                    adminAccount = account,
                    usersState = adminUsersState,
                    onClose = { viewModel.openAdminConsole(false) },
                    onToggleFeature = { uid, field, enabled -> viewModel.adminToggleFeature(uid, field, enabled) },
                    onToggleBan = { uid, banned, reason -> viewModel.adminToggleBan(uid, banned, reason) },
                    onGrantEnergy = { uid, current, delta -> viewModel.adminGrantEnergy(uid, current, delta) },
                    onPublishAnnouncement = { c, t, m, cat -> viewModel.adminPublishAnnouncement(c, t, m, cat) }
                )
                return
            }

            val navItems = remember {
                listOf(
                    MainTab.LEARN to Icons.Default.School,
                    MainTab.TRANSLATE to Icons.Default.Translate,
                    MainTab.AI_TUTOR to Icons.Default.AutoAwesome,
                    MainTab.SOCIAL to Icons.Default.EmojiEvents,
                    MainTab.DASHBOARD to Icons.Default.Dashboard
                )
            }

            BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
                val useRail = maxWidth >= 600.dp

                if (useRail) {
                    Row(modifier = Modifier.fillMaxSize()) {
                        NavigationRail(
                            modifier = Modifier
                                .windowInsetsPadding(WindowInsets.statusBars)
                                .windowInsetsPadding(WindowInsets.navigationBars)
                        ) {
                            navItems.forEach { (tab, icon) ->
                                NavigationRailItem(
                                    selected = selectedTab == tab,
                                    onClick = { viewModel.selectTab(tab) },
                                    icon = { Icon(icon, contentDescription = tab.label) },
                                    label = { Text(tab.label) },
                                    modifier = Modifier.testTag("nav_${tab.name.lowercase()}")
                                )
                            }
                        }
                        Scaffold(
                            modifier = Modifier.weight(1f),
                            snackbarHost = { SnackbarHost(snackbarHostState) },
                            contentWindowInsets = WindowInsets.statusBars
                        ) { innerPadding ->
                            TabBody(
                                modifier = Modifier.padding(innerPadding),
                                selectedTab = selectedTab,
                                account = account,
                                enrollmentsState = enrollmentsState,
                                leaderboardState = leaderboardState,
                                friendRequestsState = friendRequestsState,
                                announcementsState = announcementsState,
                                aiScenario = aiScenario,
                                aiMessages = aiMessages,
                                aiBusy = aiBusy,
                                aiError = aiError,
                                translatorLanguage = translatorLanguage,
                                translatorState = translatorState,
                                activeSpeakerProfile = activeSpeakerProfile,
                                matchSpeakerDialect = matchSpeakerDialect,
                                autoSpeakReplies = autoSpeakReplies,
                                replyState = replyState,
                                interpreterConversation = interpreterConversation,
                                speechManager = speechManager,
                                viewModel = viewModel,
                                onSignOut = handleSignOut
                            )
                        }
                    }
                } else {
                    Scaffold(
                        snackbarHost = { SnackbarHost(snackbarHostState) },
                        contentWindowInsets = WindowInsets.statusBars,
                        bottomBar = {
                            NavigationBar(
                                windowInsets = WindowInsets.navigationBars
                            ) {
                                navItems.forEach { (tab, icon) ->
                                    NavigationBarItem(
                                        selected = selectedTab == tab,
                                        onClick = { viewModel.selectTab(tab) },
                                        icon = { Icon(icon, contentDescription = tab.label) },
                                        label = { Text(tab.label) },
                                        modifier = Modifier.testTag("nav_${tab.name.lowercase()}")
                                    )
                                }
                            }
                        }
                    ) { innerPadding ->
                        TabBody(
                            modifier = Modifier.padding(innerPadding),
                            selectedTab = selectedTab,
                            account = account,
                            enrollmentsState = enrollmentsState,
                            leaderboardState = leaderboardState,
                            friendRequestsState = friendRequestsState,
                            announcementsState = announcementsState,
                            aiScenario = aiScenario,
                            aiMessages = aiMessages,
                            aiBusy = aiBusy,
                            aiError = aiError,
                            translatorLanguage = translatorLanguage,
                            translatorState = translatorState,
                            activeSpeakerProfile = activeSpeakerProfile,
                            matchSpeakerDialect = matchSpeakerDialect,
                            autoSpeakReplies = autoSpeakReplies,
                            replyState = replyState,
                            interpreterConversation = interpreterConversation,
                            speechManager = speechManager,
                            viewModel = viewModel,
                            onSignOut = handleSignOut
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TabBody(
    modifier: Modifier,
    selectedTab: MainTab,
    account: UserAccount,
    enrollmentsState: UiState<List<CourseEnrollment>>,
    leaderboardState: UiState<List<PublicProfile>>,
    friendRequestsState: UiState<List<FriendRequest>>,
    announcementsState: UiState<List<CourseAnnouncement>>,
    aiScenario: String,
    aiMessages: List<AiChatMessage>,
    aiBusy: Boolean,
    aiError: String?,
    translatorLanguage: String,
    translatorState: UiState<AiTranslationInsight?>,
    activeSpeakerProfile: SpeakerOriginProfile?,
    matchSpeakerDialect: Boolean,
    autoSpeakReplies: Boolean,
    replyState: UiState<TwoWayReplyResult?>,
    interpreterConversation: List<InterpreterTurn>,
    speechManager: SpeechAudioManager,
    viewModel: LingoViewModel,
    onSignOut: () -> Unit
) {
    Box(modifier = modifier.fillMaxSize()) {
        when (selectedTab) {
            MainTab.LEARN -> LearnPathScreen(
                account = account,
                onSwitchCourse = { viewModel.switchCourse(account, it) },
                onLaunchPractice = { unit, mode, node -> viewModel.launchPractice(account, unit, mode, node) },
                onClaimMilestone = { viewModel.claimMilestone(account, it) },
                onRechargeEnergy = { viewModel.rechargeEnergy(account) },
                onOpenTranslator = { viewModel.selectTab(MainTab.TRANSLATE) }
            )
            MainTab.TRANSLATE -> LiveTranslatorScreen(
                account = account,
                selectedLanguage = translatorLanguage,
                translatorState = translatorState,
                activeSpeakerProfile = activeSpeakerProfile,
                matchSpeakerDialect = matchSpeakerDialect,
                autoSpeakReplies = autoSpeakReplies,
                replyState = replyState,
                conversation = interpreterConversation,
                speechManager = speechManager,
                onSelectLanguage = { viewModel.setTranslatorLanguage(it) },
                onToggleMatchDialect = { viewModel.setMatchSpeakerDialect(it) },
                onToggleAutoSpeak = { viewModel.setAutoSpeakReplies(it) },
                onAnalyzeTranscript = { viewModel.analyzeRecordedSpeech(account, it) },
                onTranslateReply = { englishText, onReady ->
                    viewModel.translateAndReplyToListener(account, englishText, onReady)
                },
                onSaveWordsToVocab = { viewModel.saveTranslatedWordsToVocab(account, it) },
                onResetConversation = { viewModel.clearInterpreterSession() }
            )
            MainTab.AI_TUTOR -> AiTutorScreen(
                account = account,
                scenario = aiScenario,
                messages = aiMessages,
                busy = aiBusy,
                error = aiError,
                speechManager = speechManager,
                onSelectScenario = { viewModel.setAiScenario(it) },
                onSendMessage = { viewModel.sendAiTutorMessage(account, it) },
                onResetChat = { viewModel.resetAiChat() }
            )
            MainTab.SOCIAL -> SocialLeaderboardScreen(
                account = account,
                leaderboardState = leaderboardState,
                friendRequestsState = friendRequestsState,
                onSendFollowRequest = { viewModel.sendFollowRequest(account, it) },
                onRespondFollowRequest = { id, accept -> viewModel.respondFollowRequest(id, accept) },
                onRemoveConnection = { viewModel.removeFriendConnection(it) }
            )
            MainTab.DASHBOARD -> DashboardScreen(
                account = account,
                enrollmentsState = enrollmentsState,
                announcementsState = announcementsState,
                onUpdateEnrollment = { c, t, e, g, a -> viewModel.updateEnrollment(c, t, e, g, a) },
                onUpdateReminders = { enabled, hour -> viewModel.updateReminders(enabled, hour) },
                onOpenAdminConsole = { viewModel.openAdminConsole(true) },
                onSignOut = onSignOut
            )
        }
    }
}
