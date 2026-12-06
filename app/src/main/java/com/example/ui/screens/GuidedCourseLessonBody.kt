package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.CefrUnit
import com.example.media.SpeechAudioManager
import com.example.ui.components.ChunkyButton
import com.example.ui.components.GamifiedCard
import com.example.ui.theme.LocalLingoAccents

/**
 * Duolingo-style multi-exercise guided CEFR course lesson.
 * Seamlessly flows through 5 distinct certification stages in a single session:
 * 1) Grammar Concept Brief with Audio
 * 2) Context Vocabulary Recognition
 * 3) Mini Pair-Matching Sprint
 * 4) Exam Listening Comprehension Clip
 * 5) Sentence Tile Construction
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun GuidedCourseLessonBody(
    unit: CefrUnit,
    speechManager: SpeechAudioManager,
    onProgress: (Float) -> Unit,
    onFinish: (accuracyPercent: Int, learnedWords: List<String>) -> Unit
) {
    val accents = LocalLingoAccents.current
    val totalStages = 5
    var stage by remember(unit.id) { mutableIntStateOf(0) }
    var correctSteps by remember(unit.id) { mutableIntStateOf(0) }
    var gradedSteps by remember(unit.id) { mutableIntStateOf(0) }

    onProgress((stage + 1).toFloat() / totalStages.toFloat())

    fun advanceOrFinish() {
        if (stage < totalStages - 1) {
            stage++
        } else {
            val acc = if (gradedSteps == 0) 100 else ((correctSteps.toFloat() / gradedSteps) * 100f).toInt().coerceIn(50, 100)
            onFinish(acc, unit.flashcards.map { it.targetWord })
        }
    }

    when (stage) {
        // STAGE 1: Grammar Concept & Exam Strategy Mini-Brief
        0 -> {
            val note = unit.grammarNotes.firstOrNull()
            val leadCard = unit.flashcards.firstOrNull()
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.School, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "STAGE 1 OF 5 • ${unit.examBadge.uppercase()} CONCEPT",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    Spacer(Modifier.height(10.dp))
                    GamifiedCard(
                        modifier = Modifier.fillMaxWidth(),
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                        borderColor = MaterialTheme.colorScheme.primary
                    ) {
                        Text(
                            text = note?.title ?: unit.title,
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = note?.ruleSummary ?: unit.subtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(Modifier.height(14.dp))
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text("EXAM MODEL SENTENCE", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = note?.exampleTarget ?: leadCard?.exampleTarget.orEmpty(),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = note?.exampleEnglish ?: leadCard?.exampleEnglish.orEmpty(),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(Modifier.height(10.dp))
                                ChunkyButton(
                                    text = "Listen to Model Audio",
                                    leadingIcon = Icons.Default.VolumeUp,
                                    containerColor = MaterialTheme.colorScheme.secondary,
                                    depthColor = accents.secondaryDepth,
                                    modifier = Modifier.fillMaxWidth(),
                                    onClick = {
                                        speechManager.speak(
                                            note?.exampleTarget ?: leadCard?.exampleTarget.orEmpty(),
                                            unit.courseId
                                        )
                                    }
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                        Text("Official Exam Tip", style = MaterialTheme.typography.titleSmall, color = accents.cefrViolet)
                        Spacer(Modifier.height(4.dp))
                        Text(unit.examBlueprint.examStrategyTip, style = MaterialTheme.typography.bodySmall)
                    }
                }
                ChunkyButton(
                    text = "Start Interactive Drills ->",
                    tag = "guided_stage1_continue",
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { advanceOrFinish() }
                )
            }
        }

        // STAGE 2: Context Vocabulary & Exam Rule Recognition
        1 -> {
            val q = unit.quizQuestions.first()
            var chosen by remember(q.id) { mutableStateOf<Int?>(null) }
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Text(
                        text = "STAGE 2 OF 5 • GRAMMAR & REGISTER CHECK",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(Modifier.height(8.dp))
                    GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                        Text(q.targetHighlight, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary)
                        Spacer(Modifier.height(6.dp))
                        Text(q.prompt, style = MaterialTheme.typography.titleLarge)
                    }
                    Spacer(Modifier.height(12.dp))
                    q.options.forEachIndexed { optIdx, label ->
                        val isAnswer = optIdx == q.correctIndex
                        val isPicked = chosen == optIdx
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .clickable(enabled = chosen == null) {
                                    chosen = optIdx
                                    gradedSteps++
                                    if (isAnswer) correctSteps++
                                },
                            shape = RoundedCornerShape(16.dp),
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
                            Text(label, style = MaterialTheme.typography.titleSmall, modifier = Modifier.padding(16.dp))
                        }
                    }
                    if (chosen != null) {
                        Spacer(Modifier.height(10.dp))
                        GamifiedCard(
                            modifier = Modifier.fillMaxWidth(),
                            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f)
                        ) {
                            Text("Exam Explanation: ${q.explanation}", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
                if (chosen != null) {
                    ChunkyButton(
                        text = "Continue to Pair Matching ->",
                        tag = "guided_stage2_continue",
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { advanceOrFinish() }
                    )
                }
            }
        }

        // STAGE 3: Rapid Match-the-Pairs Exercise
        2 -> {
            val pairs = remember(unit.id) { unit.flashcards.take(4) }
            val left = remember(unit.id) { pairs.map { it.id to it.targetWord }.shuffled() }
            val right = remember(unit.id) { pairs.map { it.id to it.english }.shuffled() }
            var selL by remember(unit.id) { mutableStateOf<String?>(null) }
            var selR by remember(unit.id) { mutableStateOf<String?>(null) }
            val matched = remember(unit.id) { mutableStateListOf<String>() }
            var mistakes by remember(unit.id) { mutableIntStateOf(0) }

            fun check(l: String?, r: String?) {
                if (l != null && r != null) {
                    if (l == r) {
                        if (l !in matched) matched.add(l)
                        val word = pairs.firstOrNull { it.id == l }?.targetWord.orEmpty()
                        if (word.isNotBlank()) speechManager.speak(word, unit.courseId)
                    } else {
                        mistakes++
                    }
                    selL = null
                    selR = null
                }
            }

            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Text(
                        text = "STAGE 3 OF 5 • TAP MATCHING EXAM PAIRS",
                        style = MaterialTheme.typography.labelMedium,
                        color = accents.cefrViolet
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            left.forEach { (id, word) ->
                                val isDone = id in matched
                                val isSelected = selL == id
                                GuidedMatchChip(word, isDone, isSelected) {
                                    if (!isDone) {
                                        selL = id
                                        check(id, selR)
                                    }
                                }
                            }
                        }
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            right.forEach { (id, eng) ->
                                val isDone = id in matched
                                val isSelected = selR == id
                                GuidedMatchChip(eng, isDone, isSelected) {
                                    if (!isDone) {
                                        selR = id
                                        check(selL, id)
                                    }
                                }
                            }
                        }
                    }
                }
                if (matched.size == pairs.size) {
                    ChunkyButton(
                        text = "Matched! Next: Listening Clip ->",
                        leadingIcon = Icons.Default.Check,
                        tag = "guided_stage3_continue",
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            gradedSteps++
                            if (mistakes <= 1) correctSteps++
                            advanceOrFinish()
                        }
                    )
                }
            }
        }

        // STAGE 4: CEFR Audio Listening Comprehension
        3 -> {
            val clip = unit.listeningPrompts.first()
            var chosen by remember(clip.id) { mutableStateOf<Int?>(null) }
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Text(
                        text = "STAGE 4 OF 5 • LISTENING COMPREHENSION",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(Modifier.height(8.dp))
                    GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            ChunkyButton(
                                text = "Play Clip",
                                leadingIcon = Icons.Default.VolumeUp,
                                modifier = Modifier.weight(1f),
                                onClick = { speechManager.speak(clip.spokenText, unit.courseId, slow = false) }
                            )
                            ChunkyButton(
                                text = "0.7x Slow",
                                leadingIcon = Icons.Default.Replay,
                                containerColor = MaterialTheme.colorScheme.secondary,
                                depthColor = accents.secondaryDepth,
                                modifier = Modifier.weight(1f),
                                onClick = { speechManager.speak(clip.spokenText, unit.courseId, slow = true) }
                            )
                        }
                        Spacer(Modifier.height(12.dp))
                        Text(clip.question, style = MaterialTheme.typography.titleMedium)
                    }
                    Spacer(Modifier.height(10.dp))
                    clip.options.forEachIndexed { optIdx, text ->
                        val isAnswer = optIdx == clip.correctIndex
                        val isPicked = chosen == optIdx
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 5.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .clickable(enabled = chosen == null) {
                                    chosen = optIdx
                                    gradedSteps++
                                    if (isAnswer) correctSteps++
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
                        Spacer(Modifier.height(8.dp))
                        GamifiedCard(
                            modifier = Modifier.fillMaxWidth(),
                            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                        ) {
                            Text("Audio Transcript: ${clip.spokenText}", style = MaterialTheme.typography.titleSmall)
                            Text(clip.englishTranscript, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
                if (chosen != null) {
                    ChunkyButton(
                        text = "Final Stage: Build Exam Sentence ->",
                        tag = "guided_stage4_continue",
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { advanceOrFinish() }
                    )
                }
            }
        }

        // STAGE 5: Sentence Architecture Tile Builder
        else -> {
            val challenge = unit.sentenceChallenges.first()
            val bank = remember(challenge.id) { (challenge.correctTokens + challenge.distractorTokens).shuffled() }
            val selected = remember(challenge.id) { mutableStateListOf<String>() }
            var checked by remember(challenge.id) { mutableStateOf(false) }
            val isCorrect = selected.toList() == challenge.correctTokens

            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                    Text(
                        text = "STAGE 5 OF 5 • BUILD THE ${unit.cefrLevel} SENTENCE",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Spacer(Modifier.height(8.dp))
                    GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                        Text(challenge.englishPrompt, style = MaterialTheme.typography.headlineMedium)
                    }
                    Spacer(Modifier.height(12.dp))
                    GamifiedCard(
                        modifier = Modifier.fillMaxWidth(),
                        containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
                    ) {
                        if (selected.isEmpty()) {
                            Text("Tap words below in accurate ${unit.cefrLevel} order...", color = MaterialTheme.colorScheme.onSurfaceVariant)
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
                    Spacer(Modifier.height(14.dp))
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
                        Spacer(Modifier.height(12.dp))
                        Surface(
                            color = if (isCorrect) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.error.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = if (isCorrect) "Exam-Perfect Syntax!" else "Correct: ${challenge.correctTokens.joinToString(" ")}",
                                style = MaterialTheme.typography.titleSmall,
                                color = if (isCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                                modifier = Modifier.padding(12.dp)
                            )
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
                            gradedSteps++
                            if (isCorrect) {
                                correctSteps++
                                speechManager.speak(challenge.correctTokens.joinToString(" "), unit.courseId)
                            }
                        }
                    )
                } else {
                    ChunkyButton(
                        text = "Complete Lesson & Claim XP!",
                        leadingIcon = Icons.Default.Check,
                        tag = "guided_lesson_finish",
                        modifier = Modifier.fillMaxWidth(),
                        onClick = { advanceOrFinish() }
                    )
                }
            }
        }
    }
}

@Composable
private fun GuidedMatchChip(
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
