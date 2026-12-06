package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.SlowMotionVideo
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.data.CefrUnit
import com.example.data.PracticeMode
import com.example.media.SpeechAudioManager
import com.example.ui.components.CefrBadge
import com.example.ui.components.ChunkyButton
import com.example.ui.components.GamifiedCard
import com.example.ui.theme.LocalLingoAccents

@Composable
fun LessonGameRunnerScreen(
    unit: CefrUnit,
    mode: PracticeMode,
    lessonNode: com.example.data.CourseLessonNode? = null,
    speechManager: SpeechAudioManager,
    onClose: () -> Unit,
    onComplete: (xpEarned: Long, accuracyPercent: Int, learnedWords: List<String>) -> Unit
) {
    BackHandler(onBack = onClose)

    DisposableEffect(Unit) {
        onDispose { speechManager.stopListening() }
    }

    var progress by remember { mutableStateOf(0.15f) }
    val baseXp = lessonNode?.xpReward ?: unit.xpReward

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            IconButton(onClick = onClose, modifier = Modifier.testTag("close_lesson_button")) {
                Icon(Icons.Default.Close, contentDescription = "Exit session")
            }
            LinearProgressIndicator(
                progress = { progress.coerceIn(0f, 1f) },
                modifier = Modifier
                    .weight(1f)
                    .height(10.dp)
                    .clip(RoundedCornerShape(50)),
                color = MaterialTheme.colorScheme.primary
            )
            CefrBadge(unit.cefrLevel)
        }

        Text(
            text = lessonNode?.let { "${it.title} • ${unit.examBadge}" } ?: "${mode.label} • ${unit.title}",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )

        Spacer(Modifier.height(8.dp))

        Box(modifier = Modifier.weight(1f).fillMaxWidth()) {
            when (mode) {
                PracticeMode.TEACH_LESSON -> InteractiveTeachBody(
                    unit = unit,
                    speechManager = speechManager,
                    onProgress = { progress = it },
                    onFinish = { acc, words -> onComplete(baseXp, acc, words) }
                )
                PracticeMode.COURSE_LESSON -> GuidedCourseLessonBody(
                    unit = unit,
                    speechManager = speechManager,
                    onProgress = { progress = it },
                    onFinish = { acc, words -> onComplete(baseXp, acc, words) }
                )
                PracticeMode.FLASHCARDS -> FlashcardSprintBody(
                    unit = unit,
                    speechManager = speechManager,
                    onProgress = { progress = it },
                    onFinish = { words -> onComplete(baseXp, 100, words) }
                )
                PracticeMode.MATCH_GAME -> MatchMadnessBody(
                    unit = unit,
                    onProgress = { progress = it },
                    onFinish = { acc, words -> onComplete(baseXp + 15L, acc, words) }
                )
                PracticeMode.SENTENCE_SPRINT -> SentenceBuilderBody(
                    unit = unit,
                    speechManager = speechManager,
                    onProgress = { progress = it },
                    onFinish = { acc, words -> onComplete(baseXp + 10L, acc, words) }
                )
                PracticeMode.EXAM_QUIZ -> CertificationExamBody(
                    unit = unit,
                    speechManager = speechManager,
                    onProgress = { progress = it },
                    onFinish = { acc, words -> onComplete(baseXp + 25L, acc, words) }
                )
                PracticeMode.SPEAKING_DRILL -> SpeakingDrillBody(
                    unit = unit,
                    speechManager = speechManager,
                    onProgress = { progress = it },
                    onFinish = { acc, words -> onComplete(baseXp + 15L, acc, words) }
                )
                PracticeMode.LISTENING_LAB -> ListeningLabBody(
                    unit = unit,
                    speechManager = speechManager,
                    onProgress = { progress = it },
                    onFinish = { acc, words -> onComplete(baseXp + 15L, acc, words) }
                )
            }
        }
    }
}

@Composable
private fun FlashcardSprintBody(
    unit: CefrUnit,
    speechManager: SpeechAudioManager,
    onProgress: (Float) -> Unit,
    onFinish: (List<String>) -> Unit
) {
    val cards = unit.flashcards
    var index by remember { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }
    val mastered = remember { mutableStateListOf<String>() }

    val card = cards[index]
    onProgress((index + 1).toFloat() / cards.size.toFloat())

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        GamifiedCard(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { flipped = !flipped }
                .testTag("flashcard_surface"),
            containerColor = if (flipped) {
                MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
            } else {
                MaterialTheme.colorScheme.surface
            },
            borderColor = if (flipped) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = if (flipped) "EXAM BREAKDOWN" else "${card.partOfSpeech.uppercase()} • TAP TO FLIP",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(Modifier.height(16.dp))
                Text(
                    text = card.targetWord,
                    style = MaterialTheme.typography.displayLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "/ ${card.phonetic} /",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(Modifier.height(14.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable { speechManager.speak(card.targetWord, unit.courseId, slow = false) },
                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.VolumeUp, contentDescription = "Listen normal speed", tint = MaterialTheme.colorScheme.primary)
                            Spacer(Modifier.width(6.dp))
                            Text("Listen", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                        }
                    }
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .clickable { speechManager.speak(card.exampleTarget, unit.courseId, slow = true) },
                        color = MaterialTheme.colorScheme.secondary.copy(alpha = 0.14f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.SlowMotionVideo, contentDescription = "Listen slow", tint = MaterialTheme.colorScheme.secondary)
                            Spacer(Modifier.width(6.dp))
                            Text("0.7x Example", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.secondary)
                        }
                    }
                }

                AnimatedVisibility(visible = flipped) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = card.english,
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(12.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(card.exampleTarget, style = MaterialTheme.typography.titleSmall)
                                Text(card.exampleEnglish, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Spacer(Modifier.height(8.dp))
                                Text("CEFR Exam Tip: ${card.examTip}", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ChunkyButton(
                text = if (flipped) "Hide" else "Flip Card",
                containerColor = MaterialTheme.colorScheme.secondary,
                depthColor = LocalLingoAccents.current.secondaryDepth,
                modifier = Modifier.weight(1f),
                onClick = { flipped = !flipped }
            )
            ChunkyButton(
                text = if (index == cards.lastIndex) "Master & Finish" else "Got It ->",
                leadingIcon = Icons.Default.Check,
                tag = "flashcard_next_button",
                modifier = Modifier.weight(1f),
                onClick = {
                    if (card.targetWord !in mastered) mastered.add(card.targetWord)
                    if (index < cards.lastIndex) {
                        index++
                        flipped = false
                    } else {
                        onFinish(mastered.toList())
                    }
                }
            )
        }
    }
}

@Composable
private fun MatchMadnessBody(
    unit: CefrUnit,
    onProgress: (Float) -> Unit,
    onFinish: (Int, List<String>) -> Unit
) {
    val pairs = remember(unit.id) { unit.flashcards.take(5) }
    val leftWords = remember(unit.id) { pairs.map { it.id to it.targetWord }.shuffled() }
    val rightWords = remember(unit.id) { pairs.map { it.id to it.english }.shuffled() }

    var selectedLeft by remember { mutableStateOf<String?>(null) }
    var selectedRight by remember { mutableStateOf<String?>(null) }
    val matchedIds = remember { mutableStateListOf<String>() }
    var mistakes by remember { mutableIntStateOf(0) }
    var combo by remember { mutableIntStateOf(0) }

    onProgress(matchedIds.size.toFloat() / pairs.size.coerceAtLeast(1).toFloat())

    fun evaluateMatch(left: String?, right: String?) {
        if (left != null && right != null) {
            if (left == right) {
                if (left !in matchedIds) matchedIds.add(left)
                combo++
            } else {
                mistakes++
                combo = 0
            }
            selectedLeft = null
            selectedRight = null
        }
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Tap matching CEFR pairs!", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "Combo x$combo",
                    style = MaterialTheme.typography.titleSmall,
                    color = LocalLingoAccents.current.streak
                )
            }
            Spacer(Modifier.height(14.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    leftWords.forEach { (id, label) ->
                        val isMatched = id in matchedIds
                        val isSelected = selectedLeft == id
                        MatchTile(
                            text = label,
                            matched = isMatched,
                            selected = isSelected,
                            onClick = {
                                if (!isMatched) {
                                    selectedLeft = id
                                    evaluateMatch(id, selectedRight)
                                }
                            }
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    rightWords.forEach { (id, label) ->
                        val isMatched = id in matchedIds
                        val isSelected = selectedRight == id
                        MatchTile(
                            text = label,
                            matched = isMatched,
                            selected = isSelected,
                            onClick = {
                                if (!isMatched) {
                                    selectedRight = id
                                    evaluateMatch(selectedLeft, id)
                                }
                            }
                        )
                    }
                }
            }
        }

        if (matchedIds.size == pairs.size) {
            val accuracy = ((pairs.size.toFloat() / (pairs.size + mistakes).coerceAtLeast(1)) * 100f).toInt()
            ChunkyButton(
                text = "All Pairs Matched! Claim XP",
                leadingIcon = Icons.Default.Check,
                tag = "match_finish_button",
                modifier = Modifier.fillMaxWidth(),
                onClick = { onFinish(accuracy, pairs.map { it.targetWord }) }
            )
        }
    }
}

@Composable
private fun MatchTile(
    text: String,
    matched: Boolean,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(enabled = !matched, onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = when {
            matched -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
            selected -> MaterialTheme.colorScheme.secondaryContainer
            else -> MaterialTheme.colorScheme.surface
        },
        border = BorderStroke(
            width = if (selected) 2.5.dp else 1.5.dp,
            color = when {
                matched -> MaterialTheme.colorScheme.primary
                selected -> MaterialTheme.colorScheme.secondary
                else -> MaterialTheme.colorScheme.outline
            }
        )
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleSmall,
            color = if (matched) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 16.dp)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SentenceBuilderBody(
    unit: CefrUnit,
    speechManager: SpeechAudioManager,
    onProgress: (Float) -> Unit,
    onFinish: (Int, List<String>) -> Unit
) {
    val challenges = unit.sentenceChallenges
    var idx by remember { mutableIntStateOf(0) }
    val current = challenges[idx]
    val bank = remember(current.id) { (current.correctTokens + current.distractorTokens).shuffled() }
    val selected = remember(current.id) { mutableStateListOf<String>() }
    var checked by remember(current.id) { mutableStateOf(false) }
    var correctCount by remember { mutableIntStateOf(0) }

    onProgress((idx + 1).toFloat() / challenges.size.toFloat())
    val isCorrect = selected.toList() == current.correctTokens

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            Text("Translate into CEFR ${current.cefrLevel} order:", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
            Spacer(Modifier.height(6.dp))
            GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                Text(current.englishPrompt, style = MaterialTheme.typography.headlineMedium)
            }
            Spacer(Modifier.height(14.dp))
            GamifiedCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
            ) {
                if (selected.isEmpty()) {
                    Text("Tap words below to build your sentence...", color = MaterialTheme.colorScheme.onSurfaceVariant)
                } else {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        selected.forEachIndexed { pos, word ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.clickable(enabled = !checked) { selected.removeAt(pos) }
                            ) {
                                Text(word, color = Color.White, modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp))
                            }
                        }
                    }
                }
            }
            Spacer(Modifier.height(16.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                bank.forEach { token ->
                    val alreadyUsed = selected.count { it == token } >= bank.count { it == token }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (alreadyUsed) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.clickable(enabled = !checked && !alreadyUsed) { selected.add(token) }
                    ) {
                        Text(
                            text = token,
                            color = if (alreadyUsed) MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f) else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                        )
                    }
                }
            }
            if (checked) {
                Spacer(Modifier.height(14.dp))
                Surface(
                    color = if (isCorrect) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.error.copy(alpha = 0.14f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = if (isCorrect) "Perfect CEFR Word Order!" else "Correct sentence: ${current.correctTokens.joinToString(" ")}",
                            style = MaterialTheme.typography.titleSmall,
                            color = if (isCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
                        )
                    }
                }
            }
        }

        if (!checked) {
            ChunkyButton(
                text = "Check Sentence",
                enabled = selected.isNotEmpty(),
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    checked = true
                    if (isCorrect) {
                        correctCount++
                        speechManager.speak(current.correctTokens.joinToString(" "), unit.courseId)
                    }
                }
            )
        } else {
            ChunkyButton(
                text = if (idx < challenges.lastIndex) "Next Sentence" else "Complete Sprint",
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    if (idx < challenges.lastIndex) idx++ else {
                        val acc = ((correctCount.toFloat() / challenges.size) * 100f).toInt()
                        onFinish(acc, unit.flashcards.map { it.targetWord })
                    }
                }
            )
        }
    }
}

@Composable
private fun ExamQuizBody(
    unit: CefrUnit,
    onProgress: (Float) -> Unit,
    onFinish: (Int, List<String>) -> Unit
) {
    val questions = unit.quizQuestions
    var idx by remember { mutableIntStateOf(0) }
    val q = questions[idx]
    var chosen by remember(q.id) { mutableStateOf<Int?>(null) }
    var score by remember { mutableIntStateOf(0) }

    onProgress((idx + 1).toFloat() / questions.size.toFloat())

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                Text(q.targetHighlight, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                Spacer(Modifier.height(6.dp))
                Text(q.prompt, style = MaterialTheme.typography.titleLarge)
            }
            Spacer(Modifier.height(14.dp))
            q.options.forEachIndexed { optionIdx, label ->
                val isSelected = chosen == optionIdx
                val isAnswer = optionIdx == q.correctIndex
                val bg = when {
                    chosen == null -> MaterialTheme.colorScheme.surface
                    isAnswer -> MaterialTheme.colorScheme.primaryContainer
                    isSelected -> MaterialTheme.colorScheme.error.copy(alpha = 0.14f)
                    else -> MaterialTheme.colorScheme.surface
                }
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable(enabled = chosen == null) {
                            chosen = optionIdx
                            if (optionIdx == q.correctIndex) score++
                        },
                    shape = RoundedCornerShape(16.dp),
                    color = bg,
                    border = BorderStroke(
                        1.5.dp,
                        if (chosen != null && isAnswer) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                    )
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.titleSmall,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
            if (chosen != null) {
                Spacer(Modifier.height(10.dp))
                GamifiedCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                ) {
                    Text("Exam Rule: ${q.explanation}", style = MaterialTheme.typography.bodyMedium)
                }
            }
        }

        if (chosen != null) {
            ChunkyButton(
                text = if (idx < questions.lastIndex) "Next Exam Question" else "Finish Exam Drill",
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    if (idx < questions.lastIndex) idx++ else {
                        val acc = ((score.toFloat() / questions.size) * 100f).toInt()
                        onFinish(acc, unit.flashcards.map { it.targetWord })
                    }
                }
            )
        }
    }
}

@Composable
private fun SpeakingDrillBody(
    unit: CefrUnit,
    speechManager: SpeechAudioManager,
    onProgress: (Float) -> Unit,
    onFinish: (Int, List<String>) -> Unit
) {
    val context = LocalContext.current
    val phrases = unit.speakingPhrases
    var idx by remember { mutableIntStateOf(0) }
    val (targetPhrase, englishHint) = phrases[idx]

    var listening by remember { mutableStateOf(false) }
    var transcript by remember(idx) { mutableStateOf("") }
    var scorePercent by remember(idx) { mutableStateOf<Int?>(null) }
    var micError by remember(idx) { mutableStateOf<String?>(null) }
    val scores = remember { mutableStateListOf<Int>() }

    onProgress((idx + 1).toFloat() / phrases.size.toFloat())

    fun beginSpeechCapture() {
        micError = null
        listening = true
        speechManager.startListening(
            courseId = unit.courseId,
            onPartial = { transcript = it },
            onResult = { spoken ->
                listening = false
                transcript = spoken
                val pct = SpeechAudioManager.pronunciationScorePercent(targetPhrase, spoken)
                scorePercent = pct
            },
            onError = { err ->
                listening = false
                micError = err
            }
        )
    }

    val micPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) beginSpeechCapture()
        else micError = "Microphone permission denied. Please enable it to practice speaking."
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                Text("SAY THIS OUT LOUD", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.height(8.dp))
                Text(targetPhrase, style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(6.dp))
                Text(englishHint, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(12.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ChunkyButton(
                        text = "Hear Native",
                        leadingIcon = Icons.Default.VolumeUp,
                        containerColor = MaterialTheme.colorScheme.secondary,
                        depthColor = LocalLingoAccents.current.secondaryDepth,
                        modifier = Modifier.weight(1f),
                        onClick = { speechManager.speak(targetPhrase, unit.courseId, slow = false) }
                    )
                    ChunkyButton(
                        text = "0.7x Slow",
                        leadingIcon = Icons.Default.SlowMotionVideo,
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        depthColor = MaterialTheme.colorScheme.outline,
                        contentColor = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f),
                        onClick = { speechManager.speak(targetPhrase, unit.courseId, slow = true) }
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            Box(
                modifier = Modifier
                    .size(88.dp)
                    .clip(CircleShape)
                    .background(if (listening) LocalLingoAccents.current.danger else MaterialTheme.colorScheme.primary)
                    .clickable {
                        if (listening) {
                            speechManager.stopListening()
                            listening = false
                        } else {
                            val hasPerm = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
                                PackageManager.PERMISSION_GRANTED
                            if (hasPerm) beginSpeechCapture()
                            else micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                        }
                    }
                    .testTag("speaking_mic_button"),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (listening) Icons.Default.Stop else Icons.Default.Mic,
                    contentDescription = if (listening) "Stop listening" else "Tap to speak",
                    tint = Color.White,
                    modifier = Modifier.size(38.dp)
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = if (listening) "Listening... speak clearly now" else "Tap microphone to record pronunciation",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (transcript.isNotBlank()) {
                Spacer(Modifier.height(14.dp))
                GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Heard: \"$transcript\"", style = MaterialTheme.typography.titleSmall)
                    scorePercent?.let { pct ->
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "Pronunciation Match: $pct%",
                            style = MaterialTheme.typography.titleMedium,
                            color = if (pct >= 65) MaterialTheme.colorScheme.primary else LocalLingoAccents.current.streak
                        )
                    }
                }
            }
            if (micError != null) {
                Spacer(Modifier.height(10.dp))
                Text(micError ?: "", color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
            }
        }

        ChunkyButton(
            text = if (idx < phrases.lastIndex) "Next Speaking Phrase" else "Complete Speaking Lab",
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                scores.add(scorePercent ?: 75)
                if (idx < phrases.lastIndex) idx++ else {
                    val avg = scores.average().toInt().coerceIn(50, 100)
                    onFinish(avg, unit.flashcards.map { it.targetWord })
                }
            }
        )
    }
}

@Composable
private fun ListeningLabBody(
    unit: CefrUnit,
    speechManager: SpeechAudioManager,
    onProgress: (Float) -> Unit,
    onFinish: (Int, List<String>) -> Unit
) {
    val items = unit.listeningPrompts
    var idx by remember { mutableIntStateOf(0) }
    val item = items[idx]
    var chosen by remember(item.id) { mutableStateOf<Int?>(null) }
    var correct by remember { mutableIntStateOf(0) }

    onProgress((idx + 1).toFloat() / items.size.toFloat())

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
            GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                Text("CEFR AUDIO COMPREHENSION", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                Spacer(Modifier.height(10.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ChunkyButton(
                        text = "Play Audio",
                        leadingIcon = Icons.Default.VolumeUp,
                        modifier = Modifier.weight(1f),
                        onClick = { speechManager.speak(item.spokenText, unit.courseId, slow = false) }
                    )
                    ChunkyButton(
                        text = "0.7x Slow",
                        leadingIcon = Icons.Default.Replay,
                        containerColor = MaterialTheme.colorScheme.secondary,
                        depthColor = LocalLingoAccents.current.secondaryDepth,
                        modifier = Modifier.weight(1f),
                        onClick = { speechManager.speak(item.spokenText, unit.courseId, slow = true) }
                    )
                }
                Spacer(Modifier.height(14.dp))
                Text(item.question, style = MaterialTheme.typography.titleMedium)
            }

            Spacer(Modifier.height(12.dp))

            item.options.forEachIndexed { optIdx, text ->
                val isAnswer = optIdx == item.correctIndex
                val isPicked = chosen == optIdx
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 5.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .clickable(enabled = chosen == null) {
                            chosen = optIdx
                            if (isAnswer) correct++
                        },
                    shape = RoundedCornerShape(16.dp),
                    color = when {
                        chosen == null -> MaterialTheme.colorScheme.surface
                        isAnswer -> MaterialTheme.colorScheme.primaryContainer
                        isPicked -> MaterialTheme.colorScheme.error.copy(alpha = 0.14f)
                        else -> MaterialTheme.colorScheme.surface
                    },
                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Text(text, style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(16.dp))
                }
            }

            if (chosen != null) {
                Spacer(Modifier.height(10.dp))
                GamifiedCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                ) {
                    Text("Transcript: ${item.spokenText}", style = MaterialTheme.typography.titleSmall)
                    Spacer(Modifier.height(4.dp))
                    Text("English: ${item.englishTranscript}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        if (chosen != null) {
            ChunkyButton(
                text = if (idx < items.lastIndex) "Next Audio Clip" else "Finish Listening Lab",
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    if (idx < items.lastIndex) idx++ else {
                        val acc = ((correct.toFloat() / items.size) * 100f).toInt()
                        onFinish(acc, unit.flashcards.map { it.targetWord })
                    }
                }
            )
        }
    }
}
