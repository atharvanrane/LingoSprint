package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.AiChatMessage
import com.example.data.CurriculumCatalog
import com.example.data.UserAccount
import com.example.media.SpeechAudioManager
import com.example.ui.components.CefrBadge
import com.example.ui.components.FeatureLockedCard
import com.example.ui.components.GamifiedCard
import com.example.ui.theme.LocalLingoAccents

@Composable
fun AiTutorScreen(
    account: UserAccount,
    scenario: String,
    messages: List<AiChatMessage>,
    busy: Boolean,
    error: String?,
    speechManager: SpeechAudioManager,
    onSelectScenario: (String) -> Unit,
    onSendMessage: (String) -> Unit,
    onResetChat: () -> Unit
) {
    if (!account.featureAiTutor) {
        Box(modifier = Modifier.fillMaxSize().padding(16.dp), contentAlignment = Alignment.Center) {
            FeatureLockedCard("AI Conversation Tutor")
        }
        return
    }

    val context = LocalContext.current
    val courseId = account.activeCourseId
    val cefrLevel = CurriculumCatalog.computedCefrLevel(account, courseId)
    val knownWords = account.knownWordsFor(courseId)
    val langLabel = if (courseId == "french") "French" else "German"

    var showVocabPanel by remember { mutableStateOf(false) }
    var inputText by remember { mutableStateOf("") }
    var isVoiceListening by remember { mutableStateOf(false) }

    DisposableEffect(Unit) {
        onDispose { speechManager.stopListening() }
    }

    val scenarios = remember(courseId) {
        if (courseId == "french") {
            listOf("DELF Café Order", "Train Station Ticket", "Doctor Appointment", "B1 Work Debate")
        } else {
            listOf("Goethe Café Order", "Berlin Train Station", "Scheduling a Termin", "B1 Career Interview")
        }
    }

    fun startVoiceDictation() {
        isVoiceListening = true
        speechManager.startListening(
            courseId = courseId,
            onPartial = { inputText = it },
            onResult = { spoken ->
                isVoiceListening = false
                inputText = spoken
            },
            onError = { isVoiceListening = false }
        )
    }

    val micPermission = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) startVoiceDictation()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .testTag("ai_tutor_screen")
    ) {
        // Vocabulary-Aware Header Card
        GamifiedCard(
            modifier = Modifier.fillMaxWidth(),
            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
            borderColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                    Spacer(Modifier.width(8.dp))
                    Text("$langLabel AI Tutor", style = MaterialTheme.typography.titleMedium)
                    Spacer(Modifier.width(8.dp))
                    CefrBadge(cefrLevel)
                }
                IconButton(onClick = onResetChat) {
                    Icon(Icons.Default.Refresh, contentDescription = "Restart conversation")
                }
            }
            Spacer(Modifier.height(4.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { showVocabPanel = !showVocabPanel }
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Synced with your ${knownWords.size} known $langLabel words (new words auto-translated)",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = if (showVocabPanel) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = "Toggle known words preview",
                    tint = MaterialTheme.colorScheme.secondary
                )
            }
            AnimatedVisibility(visible = showVocabPanel) {
                Text(
                    text = knownWords.joinToString(" • "),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 6.dp)
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            items(scenarios) { item ->
                FilterChip(
                    selected = scenario == item,
                    onClick = { onSelectScenario(item) },
                    label = { Text(item) }
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        // Chat Stream
        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentPadding = PaddingValues(vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (messages.isEmpty()) {
                item {
                    GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "Start your $langLabel CEFR conversation!",
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "I have checked your progress (${knownWords.size} mastered words). I'll speak using words you know and show English translations in parentheses whenever I introduce a new word.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(10.dp))
                        val starter = if (courseId == "french") "Bonjour ! Je voudrais pratiquer." else "Hallo! Ich möchte üben."
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                            modifier = Modifier
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { onSendMessage(starter) }
                                .testTag("ai_quick_starter_chip")
                        ) {
                            Text(
                                text = "Tap to say: \"$starter\"",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                            )
                        }
                    }
                }
            }

            items(messages, key = { it.id }) { msg ->
                val alignment = if (msg.fromUser) Alignment.CenterEnd else Alignment.CenterStart
                val bubbleColor = if (msg.fromUser) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.surface
                }
                val textColor = if (msg.fromUser) Color.White else MaterialTheme.colorScheme.onSurface

                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = alignment) {
                    Surface(
                        shape = RoundedCornerShape(
                            topStart = 18.dp,
                            topEnd = 18.dp,
                            bottomStart = if (msg.fromUser) 18.dp else 4.dp,
                            bottomEnd = if (msg.fromUser) 4.dp else 18.dp
                        ),
                        color = bubbleColor,
                        border = if (msg.fromUser) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth(0.88f)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            if (msg.streaming && msg.text.isEmpty()) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp)
                                    Spacer(Modifier.width(8.dp))
                                    Text("Checking your known words...", style = MaterialTheme.typography.bodySmall)
                                }
                            } else {
                                Text(
                                    text = msg.text,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = textColor,
                                    fontWeight = if (msg.fromUser) FontWeight.Medium else FontWeight.Normal
                                )
                            }
                            if (!msg.fromUser && msg.text.isNotBlank() && !msg.streaming) {
                                Row(
                                    modifier = Modifier.fillMaxWidth().padding(top = 6.dp),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.14f),
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(50))
                                            .clickable { speechManager.speak(msg.text, courseId) }
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(Icons.Default.VolumeUp, contentDescription = "Listen to AI reply", tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(4.dp))
                                            Text("Listen", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(vertical = 4.dp)
            )
        }

        // Composer Row with Mic + Send
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            IconButton(
                onClick = {
                    if (isVoiceListening) {
                        speechManager.stopListening()
                        isVoiceListening = false
                    } else {
                        val hasPerm = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
                            PackageManager.PERMISSION_GRANTED
                        if (hasPerm) startVoiceDictation()
                        else micPermission.launch(Manifest.permission.RECORD_AUDIO)
                    }
                },
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(if (isVoiceListening) LocalLingoAccents.current.danger else MaterialTheme.colorScheme.surfaceVariant)
            ) {
                Icon(
                    imageVector = if (isVoiceListening) Icons.Default.Stop else Icons.Default.Mic,
                    contentDescription = "Speak reply",
                    tint = if (isVoiceListening) Color.White else MaterialTheme.colorScheme.primary
                )
            }
            OutlinedTextField(
                value = inputText,
                onValueChange = { inputText = it },
                placeholder = { Text("Reply in $langLabel or English...") },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .weight(1f)
                    .testTag("ai_chat_input")
            )
            IconButton(
                enabled = inputText.isNotBlank() && !busy,
                onClick = {
                    val toSend = inputText
                    inputText = ""
                    onSendMessage(toSend)
                },
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(if (inputText.isNotBlank() && !busy) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant)
                    .testTag("ai_chat_send_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.Send,
                    contentDescription = "Send message",
                    tint = Color.White
                )
            }
        }
    }
}
