package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.SlowMotionVideo
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CefrUnit
import com.example.data.TeachingSlide
import com.example.media.SpeechAudioManager
import com.example.ui.components.CefrBadge
import com.example.ui.components.ChunkyButton
import com.example.ui.components.GamifiedCard
import com.example.ui.theme.LocalLingoAccents

/**
 * Phase 1 (TEACH): Interactive Certification Classroom.
 * Teaches the learner step-by-step BEFORE testing them:
 * - Step 0: Official Certification Syllabus & Can-Do Outcomes
 * - Steps 1..N: Structured Grammar/Phonetics Tables + Audio Examples + Mistake vs Exam Correct + Instant Check
 * - Final Step: Guided Vocabulary & Pronunciation Walkthrough
 */
@Composable
fun InteractiveTeachBody(
    unit: CefrUnit,
    speechManager: SpeechAudioManager,
    onProgress: (Float) -> Unit,
    onFinish: (accuracyPercent: Int, learnedWords: List<String>) -> Unit
) {
    val accents = LocalLingoAccents.current
    val totalSteps = 1 + unit.teachingSlides.size + 1 // Intro + slides + vocab walkthrough
    var step by remember(unit.id) { mutableIntStateOf(0) }
    var checksCorrect by remember(unit.id) { mutableIntStateOf(0) }
    var checksTotal by remember(unit.id) { mutableIntStateOf(0) }

    onProgress((step + 1).toFloat() / totalSteps.toFloat())

    when {
        // STEP 0: Syllabus Objective & Exam Alignment Briefing
        step == 0 -> {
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
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Default.AutoStories, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(
                            text = "PHASE 1: INTERACTIVE CLASSROOM • SYLLABUS BRIEF",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    GamifiedCard(
                        modifier = Modifier.fillMaxWidth(),
                        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                        borderColor = MaterialTheme.colorScheme.primary
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            CefrBadge(unit.cefrLevel)
                            Text(
                                text = unit.examBlueprint.officialExamName,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        Text(unit.title, style = MaterialTheme.typography.headlineMedium)
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = unit.syllabusDomain,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            text = unit.certificationGoal,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "WHAT YOU WILL LEARN IN THIS CLASS",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(8.dp))
                        unit.canDoOutcomes.forEach { outcome ->
                            Row(
                                modifier = Modifier.padding(vertical = 4.dp),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.CheckCircle,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Text(outcome, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }

                    GamifiedCard(
                        modifier = Modifier.fillMaxWidth(),
                        containerColor = accents.cefrViolet.copy(alpha = 0.09f),
                        borderColor = accents.cefrViolet.copy(alpha = 0.35f)
                    ) {
                        Text(
                            text = "OFFICIAL EXAM ALIGNMENT (${unit.examBlueprint.passThresholdPercent}% PASS)",
                            style = MaterialTheme.typography.labelSmall,
                            color = accents.cefrViolet,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = unit.examBlueprint.examModules.joinToString("  •  "),
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            text = "Strategy: ${unit.examBlueprint.examStrategyTip}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                }

                ChunkyButton(
                    text = "Start Lesson 1 of ${unit.teachingSlides.size} ->",
                    tag = "teach_start_slides_button",
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { step = 1 }
                )
            }
        }

        // STEPS 1..N: Interactive Teaching Slides
        step in 1..unit.teachingSlides.size -> {
            val slideIndex = step - 1
            val slide = unit.teachingSlides[slideIndex]
            TeachingSlideView(
                slide = slide,
                slideNumber = slideIndex + 1,
                totalSlides = unit.teachingSlides.size,
                courseId = unit.courseId,
                speechManager = speechManager,
                onBack = { step-- },
                onNext = { answeredCorrect ->
                    if (slide.checkQuestion.isNotBlank()) {
                        checksTotal++
                        if (answeredCorrect) checksCorrect++
                    }
                    step++
                }
            )
        }

        // FINAL STEP: Guided Vocabulary & Pronunciation Walkthrough
        else -> {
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
                        text = "CORE VOCABULARY WALKTHROUGH • TAP TO HEAR NATIVE AUDIO",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Listen & read each high-value ${unit.cefrLevel} term before practicing.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    unit.flashcards.forEach { card ->
                        GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = card.partOfSpeech.uppercase(),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    Text(
                                        text = card.targetWord,
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "${card.english}  •  /${card.phonetic}/",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                    IconButton(
                                        onClick = { speechManager.speak(card.targetWord, unit.courseId, slow = false) }
                                    ) {
                                        Icon(Icons.Default.VolumeUp, contentDescription = "Hear word", tint = MaterialTheme.colorScheme.primary)
                                    }
                                    IconButton(
                                        onClick = { speechManager.speak(card.exampleTarget, unit.courseId, slow = true) }
                                    ) {
                                        Icon(Icons.Default.SlowMotionVideo, contentDescription = "Hear slow example", tint = MaterialTheme.colorScheme.secondary)
                                    }
                                }
                            }
                            Spacer(Modifier.height(6.dp))
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Text(card.exampleTarget, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                    Text(card.exampleEnglish, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        text = "Exam Tip: ${card.examTip}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant,
                        modifier = Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .clickable { step-- }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Previous slide",
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                    ChunkyButton(
                        text = "Classroom Complete! Ready to Practice",
                        leadingIcon = Icons.Default.Check,
                        tag = "teach_finish_button",
                        modifier = Modifier.weight(1f),
                        onClick = {
                            val acc = if (checksTotal == 0) 100 else ((checksCorrect.toFloat() / checksTotal) * 100f).toInt().coerceIn(70, 100)
                            onFinish(acc, unit.flashcards.map { it.targetWord })
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun TeachingSlideView(
    slide: TeachingSlide,
    slideNumber: Int,
    totalSlides: Int,
    courseId: String,
    speechManager: SpeechAudioManager,
    onBack: () -> Unit,
    onNext: (answeredCorrect: Boolean) -> Unit
) {
    val accents = LocalLingoAccents.current
    var chosenCheck by remember(slide.title) { mutableStateOf<Int?>(null) }
    val hasCheck = slide.checkQuestion.isNotBlank() && slide.checkOptions.isNotEmpty()
    val canProceed = !hasCheck || chosenCheck != null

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
            Text(
                text = "CONCEPT $slideNumber OF $totalSlides • ${slide.syllabusTag}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            // Main Explanation Card
            GamifiedCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = MaterialTheme.colorScheme.surface,
                borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
            ) {
                Text(slide.title, style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(8.dp))
                Text(slide.conceptExplanation, style = MaterialTheme.typography.bodyMedium)
            }

            // Structured Grammar / Pronunciation Pattern Table
            if (slide.tableHeaders.isNotEmpty() && slide.tableRows.isNotEmpty()) {
                GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                    val colCount = slide.tableHeaders.size.coerceAtMost(4)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f))
                            .padding(horizontal = 8.dp, vertical = 6.dp)
                    ) {
                        slide.tableHeaders.take(colCount).forEachIndexed { i, h ->
                            val w = if (colCount == 3 && i == 2) 1.35f else 1f
                            Text(
                                text = h,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.weight(w)
                            )
                        }
                    }
                    slide.tableRows.forEachIndexed { idx, row ->
                        if (idx > 0) HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = row.col1,
                                style = MaterialTheme.typography.bodySmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = row.col2,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.weight(1f)
                            )
                            if (colCount >= 3) {
                                Text(
                                    text = row.col3,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (colCount == 4) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = if (colCount == 4) FontWeight.SemiBold else FontWeight.Normal,
                                    modifier = Modifier.weight(if (colCount == 3) 1.35f else 1f)
                                )
                            }
                            if (colCount >= 4) {
                                Text(
                                    text = row.col4,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            // Audio Worked Examples
            if (slide.workedExamples.isNotEmpty()) {
                GamifiedCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.35f),
                    borderColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)
                ) {
                    Text(
                        text = "WORKED EXAMPLES (TAP TO LISTEN)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(8.dp))
                    slide.workedExamples.forEach { (target, eng) ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surface,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { speechManager.speak(target, courseId, slow = false) }
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(target, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(eng, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                IconButton(onClick = { speechManager.speak(target, courseId, slow = false) }) {
                                    Icon(Icons.Default.VolumeUp, contentDescription = "Listen normal", tint = MaterialTheme.colorScheme.primary)
                                }
                                IconButton(onClick = { speechManager.speak(target, courseId, slow = true) }) {
                                    Icon(Icons.Default.SlowMotionVideo, contentDescription = "Listen slow", tint = MaterialTheme.colorScheme.secondary)
                                }
                            }
                        }
                    }
                }
            }

            // Common Mistake vs Exam Gold Standard
            if (slide.commonMistake.isNotBlank() && slide.examCorrectForm.isNotBlank()) {
                GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Default.Close, contentDescription = null, tint = accents.danger, modifier = Modifier.size(16.dp))
                        Text("AVOID THIS COMMON MISTAKE", style = MaterialTheme.typography.labelSmall, color = accents.danger, fontWeight = FontWeight.Bold)
                    }
                    Text(slide.commonMistake, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Default.Check, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                        Text("EXAM GOLD STANDARD", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                    }
                    Text(slide.examCorrectForm, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                }
            }

            // Instant Zero-Penalty Concept Check
            if (hasCheck) {
                GamifiedCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = accents.gold.copy(alpha = 0.1f),
                    borderColor = accents.gold.copy(alpha = 0.55f)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Icon(Icons.Default.Lightbulb, contentDescription = null, tint = accents.goldDepth, modifier = Modifier.size(18.dp))
                        Text("QUICK CONCEPT CHECK", style = MaterialTheme.typography.labelSmall, color = accents.goldDepth, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.height(6.dp))
                    Text(slide.checkQuestion, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(8.dp))
                    slide.checkOptions.forEachIndexed { idx, opt ->
                        val isAnswer = idx == slide.checkCorrectIndex
                        val isPicked = chosenCheck == idx
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable(enabled = chosenCheck == null) { chosenCheck = idx },
                            shape = RoundedCornerShape(12.dp),
                            color = when {
                                chosenCheck == null -> MaterialTheme.colorScheme.surface
                                isAnswer -> MaterialTheme.colorScheme.primaryContainer
                                isPicked -> MaterialTheme.colorScheme.error.copy(alpha = 0.14f)
                                else -> MaterialTheme.colorScheme.surface
                            },
                            border = BorderStroke(
                                1.5.dp,
                                if (chosenCheck != null && isAnswer) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
                            )
                        ) {
                            Text(opt, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(12.dp))
                        }
                    }
                    if (chosenCheck != null) {
                        Spacer(Modifier.height(6.dp))
                        val isRight = chosenCheck == slide.checkCorrectIndex
                        Text(
                            text = (if (isRight) "✓ " else "Note: ") + slide.checkFeedback,
                            style = MaterialTheme.typography.bodySmall,
                            color = if (isRight) MaterialTheme.colorScheme.primary else accents.danger,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
            Spacer(Modifier.height(6.dp))
        }

        Spacer(Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceVariant,
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(onClick = onBack)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Previous slide",
                    modifier = Modifier.padding(14.dp)
                )
            }
            ChunkyButton(
                text = if (slideNumber < totalSlides) "Next Concept ->" else "Vocab Walkthrough ->",
                enabled = canProceed,
                tag = "teach_next_slide_$slideNumber",
                modifier = Modifier.weight(1f),
                onClick = { onNext(chosenCheck == slide.checkCorrectIndex) }
            )
        }
    }
}
