package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Hearing
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.AiTranslationInsight
import com.example.data.InterpreterTurn
import com.example.data.SpeakerOriginProfile
import com.example.data.TwoWayReplyResult
import com.example.data.UiState
import com.example.data.UserAccount
import com.example.media.SpeechAudioManager
import com.example.ui.components.ChunkyButton
import com.example.ui.components.FeatureLockedCard
import com.example.ui.components.GamifiedCard
import com.example.ui.theme.LocalLingoAccents

private enum class MicCaptureMode {
    NONE,
    FOREIGN_SPEAKER,
    USER_ENGLISH_REPLY
}

private data class WorldMicHint(
    val id: String,
    val label: String,
    val bcp47: String
)

private val WORLD_MIC_HINTS = listOf(
    WorldMicHint("auto", "Auto-Detect (Any)", "auto"),
    WorldMicHint("Hindi", "Hindi", "hi-IN"),
    WorldMicHint("Marathi", "Marathi", "mr-IN"),
    WorldMicHint("Tamil", "Tamil", "ta-IN"),
    WorldMicHint("Telugu", "Telugu", "te-IN"),
    WorldMicHint("Bengali", "Bengali", "bn-IN"),
    WorldMicHint("Gujarati", "Gujarati", "gu-IN"),
    WorldMicHint("Kannada", "Kannada", "kn-IN"),
    WorldMicHint("Swahili", "Swahili", "sw-KE"),
    WorldMicHint("Yoruba", "Yoruba", "yo-NG"),
    WorldMicHint("Zulu", "Zulu", "zu-ZA"),
    WorldMicHint("Amharic", "Amharic", "am-ET"),
    WorldMicHint("Hausa", "Hausa", "ha-NG"),
    WorldMicHint("German", "German", "de-DE"),
    WorldMicHint("French", "French", "fr-FR"),
    WorldMicHint("Spanish", "Spanish", "es-ES"),
    WorldMicHint("Arabic", "Arabic", "ar-SA"),
    WorldMicHint("Japanese", "Japanese", "ja-JP")
)

@Composable
fun LiveTranslatorScreen(
    account: UserAccount,
    selectedLanguage: String,
    translatorState: UiState<AiTranslationInsight?>,
    activeSpeakerProfile: SpeakerOriginProfile?,
    matchSpeakerDialect: Boolean,
    autoSpeakReplies: Boolean,
    replyState: UiState<TwoWayReplyResult?>,
    conversation: List<InterpreterTurn>,
    speechManager: SpeechAudioManager,
    onSelectLanguage: (String) -> Unit,
    onToggleMatchDialect: (Boolean) -> Unit,
    onToggleAutoSpeak: (Boolean) -> Unit,
    onAnalyzeTranscript: (String) -> Unit,
    onTranslateReply: (String, (TwoWayReplyResult) -> Unit) -> Unit,
    onSaveWordsToVocab: (AiTranslationInsight) -> Unit,
    onResetConversation: () -> Unit
) {
    if (!account.featureTranslator) {
        Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
            FeatureLockedCard("Universal Live AI Interpreter")
        }
        return
    }

    val context = LocalContext.current
    val accents = LocalLingoAccents.current
    val selectedHint = remember(selectedLanguage) {
        WORLD_MIC_HINTS.firstOrNull { it.id.equals(selectedLanguage, ignoreCase = true) }
            ?: WORLD_MIC_HINTS.first()
    }
    val replyTargetLabel = activeSpeakerProfile?.detectedLanguage
        ?: if (selectedHint.id == "auto") "Their Language" else selectedHint.label

    var incomingTranscript by remember { mutableStateOf("") }
    var userEnglishReplyInput by remember { mutableStateOf("") }
    var micMode by remember { mutableStateOf(MicCaptureMode.NONE) }
    var pendingMicAction by remember { mutableStateOf(MicCaptureMode.NONE) }
    var activeInputTab by remember { mutableStateOf(0) } // 0 = Listen to Any Language, 1 = Speak Back in English
    var recorderNotice by remember { mutableStateOf<String?>(null) }

    DisposableEffect(Unit) {
        onDispose { speechManager.stopListening() }
    }

    fun triggerReplyTranslation(englishSpoken: String) {
        onTranslateReply(englishSpoken) { result ->
            if (autoSpeakReplies) {
                speechManager.speakWithLocale(
                    text = result.translatedSpeech,
                    localeTag = result.ttsLocaleTag,
                    speechRate = result.speechRate,
                    slow = false
                )
            }
        }
    }

    fun startCapture(mode: MicCaptureMode) {
        recorderNotice = null
        micMode = mode
        val localeTag = when (mode) {
            MicCaptureMode.USER_ENGLISH_REPLY -> "en-US"
            MicCaptureMode.FOREIGN_SPEAKER -> selectedHint.bcp47
            MicCaptureMode.NONE -> return
        }
        speechManager.startListeningLocale(
            localeTag = localeTag,
            onPartial = { partial ->
                if (mode == MicCaptureMode.FOREIGN_SPEAKER) incomingTranscript = partial
                else userEnglishReplyInput = partial
            },
            onResult = { finalSpeech ->
                micMode = MicCaptureMode.NONE
                if (mode == MicCaptureMode.FOREIGN_SPEAKER) {
                    incomingTranscript = finalSpeech
                    onAnalyzeTranscript(finalSpeech)
                } else {
                    userEnglishReplyInput = finalSpeech
                    triggerReplyTranslation(finalSpeech)
                }
            },
            onError = { err ->
                micMode = MicCaptureMode.NONE
                recorderNotice = err
            }
        )
    }

    val audioPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        val action = pendingMicAction
        pendingMicAction = MicCaptureMode.NONE
        if (granted && action != MicCaptureMode.NONE) {
            startCapture(action)
        } else if (!granted) {
            recorderNotice = "Microphone permission is required for live voice capture. You can still type or paste speech below."
        }
    }

    fun toggleMic(targetMode: MicCaptureMode) {
        if (micMode == targetMode) {
            speechManager.stopListening()
            micMode = MicCaptureMode.NONE
            return
        }
        if (micMode != MicCaptureMode.NONE) {
            speechManager.stopListening()
            micMode = MicCaptureMode.NONE
        }
        activeInputTab = if (targetMode == MicCaptureMode.FOREIGN_SPEAKER) 0 else 1
        val granted = ContextCompat.checkSelfPermission(
            context, Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (granted) {
            startCapture(targetMode)
        } else {
            pendingMicAction = targetMode
            audioPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    val pulseTransition = rememberInfiniteTransition(label = "micPulse")
    val pulseScale by pulseTransition.animateFloat(
        initialValue = 1f,
        targetValue = if (micMode != MicCaptureMode.NONE) 1.12f else 1f,
        animationSpec = infiniteRepeatable(tween(600), RepeatMode.Reverse),
        label = "pulseScale"
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("live_translator_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Universal Global Interpreter Hero Banner
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.horizontalGradient(
                            listOf(accents.cefrViolet, MaterialTheme.colorScheme.primary)
                        )
                    )
                    .padding(18.dp)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Language, contentDescription = null, tint = Color.White)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "Global AI Voice Interpreter",
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        if (conversation.isNotEmpty() || activeSpeakerProfile != null) {
                            Surface(
                                color = Color.White.copy(alpha = 0.22f),
                                shape = RoundedCornerShape(50),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(50))
                                    .clickable {
                                        incomingTranscript = ""
                                        userEnglishReplyInput = ""
                                        onResetConversation()
                                    }
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Default.Refresh, contentDescription = "Reset conversation", tint = Color.White, modifier = Modifier.size(14.dp))
                                    Spacer(Modifier.width(4.dp))
                                    Text("New", style = MaterialTheme.typography.labelSmall, color = Color.White)
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = "Open to ALL languages worldwide (Indian, African, European, Asian & more). AI auto-identifies language, tone, origin, culture & regional items like local foods, animals, or objects — then replies aloud in their dialect!",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.92f)
                    )
                }
            }
        }

        // 2. Open World Language Strip (Auto-Detect Default + Optional Mic Accent Hints)
        item {
            Text(
                text = "Listener Language (AI Auto-Detects Any Language)",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(Modifier.height(6.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(WORLD_MIC_HINTS, key = { it.id }) { hint ->
                    FilterChip(
                        selected = selectedHint.id == hint.id,
                        onClick = { onSelectLanguage(hint.id) },
                        label = { Text(hint.label) },
                        modifier = Modifier.testTag("translate_lang_${hint.id.lowercase()}")
                    )
                }
            }

            if (activeSpeakerProfile != null) {
                Spacer(Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = accents.cefrViolet.copy(alpha = 0.12f),
                    border = BorderStroke(1.dp, accents.cefrViolet.copy(alpha = 0.4f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.LocationOn, contentDescription = null, tint = accents.cefrViolet, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${activeSpeakerProfile.detectedLanguage} • ${activeSpeakerProfile.detectedOrigin}",
                                style = MaterialTheme.typography.labelLarge,
                                color = accents.cefrVioletDepth,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${activeSpeakerProfile.toneLabel} • ${activeSpeakerProfile.dialectAndSlangStyle} (${activeSpeakerProfile.recommendedTtsLocale})",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // 3. Dual Cross-Way Voice Console (Hear Any Language vs Speak Back in English Aloud)
        item {
            GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // MIC 1: Listen to Speaker in Any Language
                    val listeningForeign = micMode == MicCaptureMode.FOREIGN_SPEAKER
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { toggleMic(MicCaptureMode.FOREIGN_SPEAKER) }
                            .testTag("translator_record_button"),
                        shape = RoundedCornerShape(18.dp),
                        color = if (listeningForeign) accents.danger.copy(alpha = 0.14f) else accents.cefrViolet.copy(alpha = 0.1f),
                        border = BorderStroke(
                            width = if (activeInputTab == 0 || listeningForeign) 2.dp else 1.dp,
                            color = if (listeningForeign) accents.danger else accents.cefrViolet
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .scale(if (listeningForeign) pulseScale else 1f)
                                    .clip(CircleShape)
                                    .background(if (listeningForeign) accents.danger else accents.cefrViolet),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (listeningForeign) Icons.Default.Stop else Icons.Default.Hearing,
                                    contentDescription = "Record speaker in any language",
                                    tint = Color.White,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = if (listeningForeign) "Listening..." else "Hear Speaker",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (listeningForeign) accents.danger else accents.cefrVioletDepth,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = if (selectedHint.id == "auto") "Auto-detect any language" else "Hint: ${selectedHint.label}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    // MIC 2: User Speaks English -> Translates & Reads Out Loud to Listener
                    val listeningUser = micMode == MicCaptureMode.USER_ENGLISH_REPLY
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { toggleMic(MicCaptureMode.USER_ENGLISH_REPLY) }
                            .testTag("translator_speak_reply_button"),
                        shape = RoundedCornerShape(18.dp),
                        color = if (listeningUser) accents.danger.copy(alpha = 0.14f) else MaterialTheme.colorScheme.primary.copy(alpha = 0.1f),
                        border = BorderStroke(
                            width = if (activeInputTab == 1 || listeningUser) 2.dp else 1.dp,
                            color = if (listeningUser) accents.danger else MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(vertical = 14.dp, horizontal = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(56.dp)
                                    .scale(if (listeningUser) pulseScale else 1f)
                                    .clip(CircleShape)
                                    .background(if (listeningUser) accents.danger else MaterialTheme.colorScheme.primary),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (listeningUser) Icons.Default.Stop else Icons.Default.Mic,
                                    contentDescription = "Speak English to translate aloud",
                                    tint = Color.White,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Spacer(Modifier.height(8.dp))
                            Text(
                                text = if (listeningUser) "Listening..." else "Speak English",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (listeningUser) accents.danger else MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "Speak aloud in $replyTargetLabel",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                Spacer(Modifier.height(10.dp))

                // Smart Voice Settings Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Match Speaker's Origin, Tone & Slang", style = MaterialTheme.typography.labelLarge)
                        Text(
                            text = if (activeSpeakerProfile != null) {
                                "Adapting reply to ${activeSpeakerProfile.detectedOrigin}"
                            } else {
                                "Will auto-adapt once the speaker is analyzed"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Switch(checked = matchSpeakerDialect, onCheckedChange = onToggleMatchDialect)
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Auto-Read Reply Out Loud to Listener", style = MaterialTheme.typography.labelLarge)
                    Switch(checked = autoSpeakReplies, onCheckedChange = onToggleAutoSpeak)
                }

                if (recorderNotice != null) {
                    Spacer(Modifier.height(6.dp))
                    Text(recorderNotice ?: "", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                }

                Spacer(Modifier.height(10.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = activeInputTab == 0,
                        onClick = { activeInputTab = 0 },
                        label = { Text("1. Decode Any Language") }
                    )
                    FilterChip(
                        selected = activeInputTab == 1,
                        onClick = { activeInputTab = 1 },
                        label = { Text("2. Reply in English") }
                    )
                }

                Spacer(Modifier.height(8.dp))

                if (activeInputTab == 0) {
                    OutlinedTextField(
                        value = incomingTranscript,
                        onValueChange = { incomingTranscript = it },
                        label = { Text("Recorded or typed speech (any world language)") },
                        placeholder = {
                            Text("e.g., Bhau, garma-garam Vada Pav aani cutting chai ghe na! / Karibu, panda matatu hadi Mombasa!")
                        },
                        minLines = 2,
                        maxLines = 4,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("translator_transcript_input")
                    )
                    Spacer(Modifier.height(10.dp))
                    ChunkyButton(
                        text = "Auto-Detect, Explain Culture & Local Things",
                        leadingIcon = Icons.Default.AutoAwesome,
                        containerColor = accents.cefrViolet,
                        depthColor = accents.cefrVioletDepth,
                        enabled = incomingTranscript.isNotBlank() && translatorState !is UiState.Loading,
                        tag = "translator_analyze_button",
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { onAnalyzeTranscript(incomingTranscript) }
                    )
                } else {
                    OutlinedTextField(
                        value = userEnglishReplyInput,
                        onValueChange = { userEnglishReplyInput = it },
                        label = { Text("Speak or type your reply in English") },
                        placeholder = { Text("e.g., Thank you so much! That dish sounds delicious, can I try one mild?") },
                        minLines = 2,
                        maxLines = 4,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("translator_reply_input")
                    )
                    Spacer(Modifier.height(10.dp))
                    ChunkyButton(
                        text = "Translate & Speak Aloud in $replyTargetLabel",
                        leadingIcon = Icons.Default.Campaign,
                        enabled = userEnglishReplyInput.isNotBlank() && replyState !is UiState.Loading,
                        tag = "translator_send_reply_button",
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { triggerReplyTranslation(userEnglishReplyInput) }
                    )
                }
            }
        }

        // 4. Outgoing Two-Way Reply Status & Playback Card
        when (replyState) {
            is UiState.Loading -> {
                item {
                    GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.padding(vertical = 6.dp)
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(26.dp), color = MaterialTheme.colorScheme.primary)
                            Column {
                                Text("Crafting accent & slang-matched reply...", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    text = "Translating your English into $replyTargetLabel and preparing aloud voice playback",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
            is UiState.Error -> {
                item {
                    GamifiedCard(modifier = Modifier.fillMaxWidth(), borderColor = MaterialTheme.colorScheme.error) {
                        Text("Reply Error", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.error)
                        Text(replyState.message, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            is UiState.Success -> {
                val reply = replyState.data
                if (reply != null) {
                    item {
                        OutgoingSpokenReplyCard(reply = reply, speechManager = speechManager)
                    }
                }
            }
        }

        // 5. Incoming Speaker Deep Analysis Status & Cards
        when (translatorState) {
            is UiState.Loading -> {
                item {
                    GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier.padding(vertical = 6.dp)
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(26.dp), color = accents.cefrViolet)
                            Column {
                                Text("Detecting language, origin & local references...", style = MaterialTheme.typography.titleSmall)
                                Text(
                                    "Translating to English, analyzing speaker culture & explaining regional items",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
            is UiState.Error -> {
                item {
                    GamifiedCard(modifier = Modifier.fillMaxWidth(), borderColor = MaterialTheme.colorScheme.error) {
                        Text("Analysis Error", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.error)
                        Text(translatorState.message, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            is UiState.Success -> {
                val insight = translatorState.data
                if (insight != null) {
                    item {
                        TranslationInsightDetailCards(
                            insight = insight,
                            speechManager = speechManager,
                            onSaveWords = { onSaveWordsToVocab(insight) }
                        )
                    }
                }
            }
        }

        // 6. Live Cross-Way Conversation Log
        if (conversation.size > 1) {
            item {
                Text("Live Two-Way Exchange Log", style = MaterialTheme.typography.titleMedium)
            }
            items(conversation, key = { it.id }) { turn ->
                when (turn) {
                    is InterpreterTurn.IncomingForeign -> {
                        GamifiedCard(
                            modifier = Modifier.fillMaxWidth(),
                            containerColor = accents.cefrViolet.copy(alpha = 0.06f)
                        ) {
                            Text(
                                text = "${turn.insight.detectedLanguage.uppercase()} • ${turn.insight.speakerProfile.detectedOrigin}",
                                style = MaterialTheme.typography.labelSmall,
                                color = accents.cefrVioletDepth,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(turn.insight.englishTranslation, style = MaterialTheme.typography.titleSmall)
                            Text("\"${turn.insight.sourceTranscript}\"", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    is InterpreterTurn.OutgoingReply -> {
                        GamifiedCard(
                            modifier = Modifier.fillMaxWidth(),
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "YOU REPLIED IN ${turn.reply.targetLanguage.uppercase()} (${turn.reply.adaptedForOrigin})",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(Modifier.height(2.dp))
                                    Text(turn.reply.translatedSpeech, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text("English: \"${turn.reply.userEnglishInput}\"", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                IconButton(
                                    onClick = {
                                        speechManager.speakWithLocale(
                                            text = turn.reply.translatedSpeech,
                                            localeTag = turn.reply.ttsLocaleTag,
                                            speechRate = turn.reply.speechRate
                                        )
                                    }
                                ) {
                                    Icon(Icons.Default.VolumeUp, contentDescription = "Replay spoken translation", tint = MaterialTheme.colorScheme.primary)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
