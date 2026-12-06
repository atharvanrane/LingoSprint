package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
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
import com.example.data.CefrUnit
import com.example.media.SpeechAudioManager
import com.example.ui.components.CefrBadge
import com.example.ui.components.ChunkyButton
import com.example.ui.components.GamifiedCard
import com.example.ui.theme.LocalLingoAccents
import kotlinx.coroutines.delay

/**
 * Phase 3 (TEST): Authentic 4-Module Certification Mock Exam Simulator.
 * Follows the exact Goethe/TestDaF (Lesen, Hören, Schreiben, Sprechen) &
 * DELF/DALF (Compréhension écrite, Compréhension orale, Production écrite, Production orale) pattern,
 * concluding with an Official Certification Score Report benchmarked to the 60% / 50% pass threshold.
 */
@Composable
fun CertificationExamBody(
    unit: CefrUnit,
    speechManager: SpeechAudioManager,
    onProgress: (Float) -> Unit,
    onFinish: (accuracyPercent: Int, learnedWords: List<String>) -> Unit
) {
    val accents = LocalLingoAccents.current
    val isFrench = unit.courseId == "french"
    var section by remember(unit.id) { mutableIntStateOf(0) } // 0=Reading+Grammar, 1=Listening, 2=Writing, 3=Speaking, 4=Report
    var elapsedSeconds by remember(unit.id) { mutableIntStateOf(0) }

    var readingScore by remember(unit.id) { mutableIntStateOf(0) }
    var listeningScore by remember(unit.id) { mutableIntStateOf(0) }
    var writingScore by remember(unit.id) { mutableIntStateOf(0) }
    var speakingScore by remember(unit.id) { mutableIntStateOf(0) }

    LaunchedEffect(section) {
        while (section < 4) {
            delay(1000L)
            elapsedSeconds++
        }
    }

    val mm = elapsedSeconds / 60
    val ss = elapsedSeconds % 60
    val timerText = String.format("%02d:%02d", mm, ss)

    onProgress((section + 1).toFloat() / 5f)

    Column(modifier = Modifier.fillMaxSize()) {
        // Official Exam Status Header
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = accents.cefrViolet.copy(alpha = 0.12f),
            border = BorderStroke(1.dp, accents.cefrViolet.copy(alpha = 0.35f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Icon(Icons.Default.WorkspacePremium, contentDescription = null, tint = accents.cefrViolet, modifier = Modifier.size(18.dp))
                    Text(
                        text = "${unit.examBadge} • Pass ≥ ${unit.examBlueprint.passThresholdPercent}%",
                        style = MaterialTheme.typography.labelMedium,
                        color = accents.cefrViolet,
                        fontWeight = FontWeight.Bold
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(Icons.Default.Timer, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(16.dp))
                    Text(timerText, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                }
            }
        }
        Spacer(Modifier.height(10.dp))

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            when (section) {
                // MODULE 1: READING PASSAGE + CERTIFICATION GRAMMAR (LESEN / COMPRÉHENSION ÉCRITE)
                0 -> {
                    val reading = unit.certReadingTask
                    val quiz = unit.quizQuestions.first()
                    var pickedReading by remember(unit.id) { mutableStateOf<Int?>(null) }
                    var pickedGrammar by remember(unit.id) { mutableStateOf<Int?>(null) }
                    val bothDone = pickedReading != null && pickedGrammar != null

                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = if (isFrench) "MODULE 1/4 • COMPRÉHENSION ÉCRITE & GRAMMAIRE" else "MODULE 1/4 • LESEN & GRAMMATIK",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            GamifiedCard(
                                modifier = Modifier.fillMaxWidth(),
                                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f)
                            ) {
                                Text(reading.examSectionLabel, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                Spacer(Modifier.height(4.dp))
                                Text(reading.passageTitle, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(6.dp))
                                Text(reading.passageText, style = MaterialTheme.typography.bodyMedium)
                            }
                            Text(reading.question, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            reading.options.forEachIndexed { idx, opt ->
                                ExamOptionRow(
                                    text = opt,
                                    chosen = pickedReading,
                                    optionIdx = idx,
                                    correctIndex = reading.correctIndex,
                                    onPick = { pickedReading = idx }
                                )
                            }
                            if (pickedReading != null) {
                                Text(
                                    text = "Key: ${reading.explanation}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }

                            Spacer(Modifier.height(4.dp))
                            GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                                Text("PART B • ${quiz.targetHighlight}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                Spacer(Modifier.height(4.dp))
                                Text(quiz.prompt, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            }
                            quiz.options.forEachIndexed { idx, opt ->
                                ExamOptionRow(
                                    text = opt,
                                    chosen = pickedGrammar,
                                    optionIdx = idx,
                                    correctIndex = quiz.correctIndex,
                                    onPick = { pickedGrammar = idx }
                                )
                            }
                            if (pickedGrammar != null) {
                                Text(
                                    text = "Rule: ${quiz.explanation}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }
                            Spacer(Modifier.height(6.dp))
                        }

                        ChunkyButton(
                            text = if (isFrench) "Next: Compréhension Orale ->" else "Next: Hören (Listening) ->",
                            enabled = bothDone,
                            tag = "cert_exam_next_listening",
                            modifier = Modifier.fillMaxWidth(),
                            onClick = {
                                val pts = (if (pickedReading == reading.correctIndex) 50 else 0) +
                                    (if (pickedGrammar == quiz.correctIndex) 50 else 0)
                                readingScore = pts
                                section = 1
                            }
                        )
                    }
                }

                // MODULE 2: LISTENING (HÖREN / COMPRÉHENSION ORALE)
                1 -> {
                    val clip = unit.listeningPrompts.first()
                    var picked by remember(unit.id) { mutableStateOf<Int?>(null) }
                    var playsUsed by remember(unit.id) { mutableIntStateOf(0) }

                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = if (isFrench) "MODULE 2/4 • COMPRÉHENSION ORALE" else "MODULE 2/4 • HÖREN (AUDIO EXAM)",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.Bold
                            )
                            GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                                Text("Audio Replays Used: $playsUsed (Official exams play audio twice)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(Modifier.height(10.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    ChunkyButton(
                                        text = "Play Exam Audio",
                                        leadingIcon = Icons.Default.VolumeUp,
                                        modifier = Modifier.weight(1f),
                                        onClick = {
                                            playsUsed++
                                            speechManager.speak(clip.spokenText, unit.courseId, slow = false)
                                        }
                                    )
                                    ChunkyButton(
                                        text = "0.7x Slow",
                                        leadingIcon = Icons.Default.Replay,
                                        containerColor = MaterialTheme.colorScheme.secondary,
                                        depthColor = accents.secondaryDepth,
                                        modifier = Modifier.weight(1f),
                                        onClick = {
                                            playsUsed++
                                            speechManager.speak(clip.spokenText, unit.courseId, slow = true)
                                        }
                                    )
                                }
                                Spacer(Modifier.height(12.dp))
                                Text(clip.question, style = MaterialTheme.typography.titleMedium)
                            }
                            clip.options.forEachIndexed { idx, opt ->
                                ExamOptionRow(
                                    text = opt,
                                    chosen = picked,
                                    optionIdx = idx,
                                    correctIndex = clip.correctIndex,
                                    onPick = { picked = idx }
                                )
                            }
                            if (picked != null) {
                                GamifiedCard(
                                    modifier = Modifier.fillMaxWidth(),
                                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f)
                                ) {
                                    Text("Official Transcript: ${clip.spokenText}", style = MaterialTheme.typography.titleSmall)
                                    Spacer(Modifier.height(4.dp))
                                    Text(clip.englishTranscript, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }

                        ChunkyButton(
                            text = if (isFrench) "Next: Production Écrite ->" else "Next: Schreiben (Writing) ->",
                            enabled = picked != null,
                            tag = "cert_exam_next_writing",
                            modifier = Modifier.fillMaxWidth(),
                            onClick = {
                                listeningScore = if (picked == clip.correctIndex) 100 else 30
                                section = 2
                            }
                        )
                    }
                }

                // MODULE 3: WRITING (SCHREIBEN / PRODUCTION ÉCRITE)
                2 -> {
                    val writing = unit.certWritingTask
                    var draftText by remember(unit.id) { mutableStateOf("") }
                    var submitted by remember(unit.id) { mutableStateOf(false) }
                    val checkedPoints = remember(unit.id) {
                        mutableStateListOf<Boolean>().apply { repeat(writing.requiredPoints.size) { add(false) } }
                    }
                    val wordCount = remember(draftText) {
                        draftText.trim().split(Regex("\\s+")).count { it.isNotBlank() }
                    }

                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = if (isFrench) "MODULE 3/4 • PRODUCTION ÉCRITE" else "MODULE 3/4 • SCHREIBEN (WRITING)",
                                style = MaterialTheme.typography.labelMedium,
                                color = accents.cefrViolet,
                                fontWeight = FontWeight.Bold
                            )
                            GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                                Text(writing.examSectionLabel, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                Spacer(Modifier.height(4.dp))
                                Text(writing.scenarioPrompt, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(6.dp))
                                Text("Target length: ${writing.wordTarget} • Current: $wordCount words", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                            }

                            OutlinedTextField(
                                value = draftText,
                                onValueChange = { if (!submitted) draftText = it },
                                label = { Text("Write your ${unit.cefrLevel} response in ${if (isFrench) "French" else "German"}...") },
                                minLines = 4,
                                maxLines = 7,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("cert_writing_input")
                            )

                            GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                                Text("OFFICIAL EXAM RUBRIC CHECKLIST (TICK COVERED POINTS)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(4.dp))
                                writing.requiredPoints.forEachIndexed { idx, pt ->
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { checkedPoints[idx] = !checkedPoints[idx] }
                                    ) {
                                        Checkbox(
                                            checked = checkedPoints[idx],
                                            onCheckedChange = { checkedPoints[idx] = it }
                                        )
                                        Text(pt, style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }

                            if (submitted) {
                                GamifiedCard(
                                    modifier = Modifier.fillMaxWidth(),
                                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                                    borderColor = MaterialTheme.colorScheme.primary
                                ) {
                                    Text("OFFICIAL ${unit.cefrLevel} MODEL ANSWER", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                    Spacer(Modifier.height(4.dp))
                                    Text(writing.modelAnswer, style = MaterialTheme.typography.bodyMedium)
                                }
                            }
                            Spacer(Modifier.height(6.dp))
                        }

                        if (!submitted) {
                            ChunkyButton(
                                text = "Submit & Compare With Model Answer",
                                enabled = wordCount >= 4,
                                tag = "cert_submit_writing",
                                modifier = Modifier.fillMaxWidth(),
                                onClick = {
                                    submitted = true
                                    val checklistPct = if (checkedPoints.isEmpty()) 80 else ((checkedPoints.count { it }.toFloat() / checkedPoints.size) * 65f).toInt()
                                    val lengthBonus = (wordCount * 2).coerceAtMost(35)
                                    writingScore = (checklistPct + lengthBonus).coerceIn(45, 100)
                                }
                            )
                        } else {
                            ChunkyButton(
                                text = if (isFrench) "Final Module: Production Orale ->" else "Final Module: Sprechen ->",
                                tag = "cert_exam_next_speaking",
                                modifier = Modifier.fillMaxWidth(),
                                onClick = { section = 3 }
                            )
                        }
                    }
                }

                // MODULE 4: SPEAKING (SPRECHEN / PRODUCTION ORALE)
                3 -> {
                    val context = LocalContext.current
                    val (targetPhrase, englishHint) = unit.speakingPhrases.first()
                    var listening by remember(unit.id) { mutableStateOf(false) }
                    var transcript by remember(unit.id) { mutableStateOf("") }
                    var scorePct by remember(unit.id) { mutableStateOf<Int?>(null) }
                    var micError by remember(unit.id) { mutableStateOf<String?>(null) }

                    fun startCapture() {
                        micError = null
                        listening = true
                        speechManager.startListening(
                            courseId = unit.courseId,
                            onPartial = { transcript = it },
                            onResult = { spoken ->
                                listening = false
                                transcript = spoken
                                scorePct = SpeechAudioManager.pronunciationScorePercent(targetPhrase, spoken)
                            },
                            onError = { err ->
                                listening = false
                                micError = err
                            }
                        )
                    }

                    val micLauncher = rememberLauncherForActivityResult(
                        ActivityResultContracts.RequestPermission()
                    ) { granted ->
                        if (granted) startCapture()
                        else micError = "Microphone permission denied. You may finish with self-assessment."
                    }

                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .verticalScroll(rememberScrollState()),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = if (isFrench) "MODULE 4/4 • PRODUCTION ORALE" else "MODULE 4/4 • SPRECHEN (ORAL EXAM)",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.fillMaxWidth()
                            )
                            GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                                Text("DELIVER THIS ${unit.cefrLevel} ORAL EXAM STATEMENT", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                Spacer(Modifier.height(6.dp))
                                Text(targetPhrase, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(4.dp))
                                Text(englishHint, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(Modifier.height(10.dp))
                                ChunkyButton(
                                    text = "Hear Examiner Model",
                                    leadingIcon = Icons.Default.VolumeUp,
                                    containerColor = MaterialTheme.colorScheme.secondary,
                                    depthColor = accents.secondaryDepth,
                                    modifier = Modifier.fillMaxWidth(),
                                    onClick = { speechManager.speak(targetPhrase, unit.courseId, slow = false) }
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .size(84.dp)
                                    .clip(CircleShape)
                                    .background(if (listening) accents.danger else MaterialTheme.colorScheme.primary)
                                    .clickable {
                                        if (listening) {
                                            speechManager.stopListening()
                                            listening = false
                                        } else {
                                            val hasPerm = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED
                                            if (hasPerm) startCapture() else micLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                        }
                                    }
                                    .testTag("cert_speaking_mic"),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (listening) Icons.Default.Stop else Icons.Default.Mic,
                                    contentDescription = "Record oral exam answer",
                                    tint = Color.White,
                                    modifier = Modifier.size(36.dp)
                                )
                            }
                            Text(
                                text = if (listening) "Recording oral answer..." else "Tap microphone & speak clearly",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            if (transcript.isNotBlank()) {
                                GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                                    Text("Heard: \"$transcript\"", style = MaterialTheme.typography.bodyMedium)
                                    scorePct?.let { pct ->
                                        Text("Pronunciation Score: $pct%", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                            if (micError != null) {
                                Text(micError ?: "", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                            }
                        }

                        ChunkyButton(
                            text = "Generate Official Score Report ->",
                            tag = "cert_finish_speaking",
                            modifier = Modifier.fillMaxWidth(),
                            onClick = {
                                speakingScore = scorePct ?: 75
                                section = 4
                            }
                        )
                    }
                }

                // MODULE 5: OFFICIAL CERTIFICATION SCORE REPORT
                else -> {
                    val overall = ((readingScore + listeningScore + writingScore + speakingScore) / 4).coerceIn(0, 100)
                    val passed = overall >= unit.examBlueprint.passThresholdPercent

                    Column(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            GamifiedCard(
                                modifier = Modifier.fillMaxWidth(),
                                containerColor = if (passed) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f) else accents.streak.copy(alpha = 0.14f),
                                borderColor = if (passed) MaterialTheme.colorScheme.primary else accents.streak
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    CefrBadge(unit.cefrLevel)
                                    Text("Time: $timerText", style = MaterialTheme.typography.labelMedium)
                                }
                                Spacer(Modifier.height(10.dp))
                                Text(
                                    text = if (passed) "CERTIFICATION MOCK PASSED ✓" else "KEEP PRACTICING — ALMOST THERE",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = if (passed) MaterialTheme.colorScheme.primary else accents.streak,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = "$overall% Overall",
                                    style = MaterialTheme.typography.displayMedium,
                                    fontWeight = FontWeight.ExtraBold
                                )
                                Text(
                                    text = "${unit.examBlueprint.officialExamName} • Required Pass Mark: ${unit.examBlueprint.passThresholdPercent}%",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                                Text("4-MODULE EXAM BREAKDOWN", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.height(8.dp))
                                ModuleScoreRow(if (isFrench) "Compréhension écrite (Reading)" else "Lesen & Grammatik (Reading)", readingScore)
                                ModuleScoreRow(if (isFrench) "Compréhension orale (Listening)" else "Hören (Listening)", listeningScore)
                                ModuleScoreRow(if (isFrench) "Production écrite (Writing)" else "Schreiben (Writing)", writingScore)
                                ModuleScoreRow(if (isFrench) "Production orale (Speaking)" else "Sprechen (Speaking)", speakingScore)
                            }
                        }

                        ChunkyButton(
                            text = if (passed) "Claim Certification XP & Unlock Next!" else "Save Progress & Review Unit",
                            leadingIcon = Icons.Default.Check,
                            tag = "cert_report_finish",
                            modifier = Modifier.fillMaxWidth(),
                            onClick = { onFinish(overall, unit.flashcards.map { it.targetWord }) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ExamOptionRow(
    text: String,
    chosen: Int?,
    optionIdx: Int,
    correctIndex: Int,
    onPick: () -> Unit
) {
    val isAnswer = optionIdx == correctIndex
    val isPicked = chosen == optionIdx
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .clickable(enabled = chosen == null, onClick = onPick),
        shape = RoundedCornerShape(14.dp),
        color = when {
            chosen == null -> MaterialTheme.colorScheme.surface
            isAnswer -> MaterialTheme.colorScheme.primaryContainer
            isPicked -> MaterialTheme.colorScheme.error.copy(alpha = 0.14f)
            else -> MaterialTheme.colorScheme.surface
        },
        border = BorderStroke(
            1.5.dp,
            if (chosen != null && isAnswer) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
        )
    ) {
        Text(text, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(14.dp))
    }
}

@Composable
private fun ModuleScoreRow(label: String, score: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = null,
                tint = if (score >= 60) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline,
                modifier = Modifier.size(16.dp)
            )
            Text(label, style = MaterialTheme.typography.bodySmall)
        }
        Text(
            text = "$score%",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = if (score >= 60) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
        )
    }
}
