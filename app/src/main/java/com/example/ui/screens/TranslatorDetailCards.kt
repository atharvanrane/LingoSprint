package com.example.ui.screens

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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Celebration
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Handyman
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.SlowMotionVideo
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AiTranslationInsight
import com.example.data.LocalReferenceItem
import com.example.data.SpeakerOriginProfile
import com.example.data.TwoWayReplyResult
import com.example.media.SpeechAudioManager
import com.example.ui.components.ChunkyButton
import com.example.ui.components.GamifiedCard
import com.example.ui.theme.LocalLingoAccents

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SpeakerOriginDnaCard(
    profile: SpeakerOriginProfile,
    modifier: Modifier = Modifier
) {
    val accents = LocalLingoAccents.current
    GamifiedCard(
        modifier = modifier.fillMaxWidth(),
        containerColor = accents.cefrViolet.copy(alpha = 0.08f),
        borderColor = accents.cefrViolet.copy(alpha = 0.5f)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.LocationOn, contentDescription = null, tint = accents.cefrViolet)
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "SPEAKER ORIGIN & CULTURE",
                    style = MaterialTheme.typography.labelSmall,
                    color = accents.cefrVioletDepth,
                    fontWeight = FontWeight.Bold
                )
            }
            Surface(
                color = accents.cefrViolet.copy(alpha = 0.16f),
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = "${profile.detectedLanguage} • ${profile.recommendedTtsLocale}",
                    style = MaterialTheme.typography.labelSmall,
                    color = accents.cefrVioletDepth,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            text = profile.detectedOrigin,
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.height(6.dp))
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Tone: ${profile.toneLabel}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
            Surface(
                color = accents.gold.copy(alpha = 0.24f),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = profile.formalityLevel,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF422C00),
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
            Surface(
                color = MaterialTheme.colorScheme.primaryContainer,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Confidence: ${profile.regionConfidence}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Dialect / Slang Register: ${profile.dialectAndSlangStyle}",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
        if (profile.originAndCultureBackground.isNotBlank()) {
            Spacer(Modifier.height(8.dp))
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = "ABOUT THEIR REGION & CULTURE",
                        style = MaterialTheme.typography.labelSmall,
                        color = accents.cefrVioletDepth,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(3.dp))
                    Text(
                        text = profile.originAndCultureBackground,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
        if (profile.originClues.isNotEmpty()) {
            Spacer(Modifier.height(6.dp))
            profile.originClues.forEach { clue ->
                Text(
                    text = "• $clue",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(vertical = 1.dp)
                )
            }
        }
    }
}

@Composable
fun LocalReferencesExplainedCard(
    references: List<LocalReferenceItem>,
    modifier: Modifier = Modifier
) {
    val accents = LocalLingoAccents.current
    GamifiedCard(
        modifier = modifier
            .fillMaxWidth()
            .testTag("local_references_card"),
        containerColor = accents.streak.copy(alpha = 0.08f),
        borderColor = accents.streak.copy(alpha = 0.45f)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Explore, contentDescription = null, tint = accents.streak)
            Spacer(Modifier.width(8.dp))
            Column {
                Text("Local Things & Regional References Explained", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "Regional foods, animals, birds, objects & customs you might not know",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        references.forEach { item ->
            val (icon, tint) = localReferenceIconAndTint(item.category)
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, tint.copy(alpha = 0.35f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(tint.copy(alpha = 0.14f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(icon, contentDescription = item.category, tint = tint, modifier = Modifier.size(22.dp))
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = item.term,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Surface(
                                color = tint.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(50)
                            ) {
                                Text(
                                    text = item.category,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = tint,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                )
                            }
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = item.whatItIs,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (item.culturalSignificance.isNotBlank()) {
                            Spacer(Modifier.height(4.dp))
                            Text(
                                text = "Local context: ${item.culturalSignificance}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun localReferenceIconAndTint(category: String): Pair<ImageVector, Color> {
    val accents = LocalLingoAccents.current
    return when {
        "Food" in category || "Drink" in category -> Icons.Default.Restaurant to accents.streak
        "Animal" in category || "Bird" in category || "Nature" in category -> Icons.Default.Pets to MaterialTheme.colorScheme.primary
        "Object" in category || "Craft" in category || "Transit" in category -> Icons.Default.Handyman to MaterialTheme.colorScheme.secondary
        "Place" in category || "Landmark" in category -> Icons.Default.Place to accents.cefrViolet
        else -> Icons.Default.Celebration to accents.goldDepth
    }
}

@Composable
fun OutgoingSpokenReplyCard(
    reply: TwoWayReplyResult,
    speechManager: SpeechAudioManager,
    modifier: Modifier = Modifier
) {
    val accents = LocalLingoAccents.current
    GamifiedCard(
        modifier = modifier.fillMaxWidth(),
        containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
        borderColor = MaterialTheme.colorScheme.primary
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Campaign, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(6.dp))
                Text(
                    text = "PLAY ALOUD (${reply.targetLanguage.uppercase()})",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
            }
            Surface(
                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = "${reply.adaptedForOrigin} (${reply.ttsLocaleTag})",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                )
            }
        }
        Spacer(Modifier.height(10.dp))
        Text(
            text = reply.translatedSpeech,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "Phonetic: ${reply.phoneticGuide}",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.secondary
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "You said: \"${reply.userEnglishInput}\"",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        if (reply.dialectChoicesNote.isNotBlank()) {
            Spacer(Modifier.height(6.dp))
            Surface(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(10.dp)) {
                    Text(
                        text = "Tone & Slang Adaptation (${reply.adaptedToneAndSlang})",
                        style = MaterialTheme.typography.labelSmall,
                        color = accents.cefrVioletDepth,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = reply.dialectChoicesNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (reply.standardEquivalent.isNotBlank() &&
                        !reply.standardEquivalent.equals(reply.translatedSpeech, ignoreCase = true)
                    ) {
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "Standard equivalent: \"${reply.standardEquivalent}\"",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            ChunkyButton(
                text = "Speak Aloud",
                leadingIcon = Icons.Default.VolumeUp,
                tag = "speak_reply_loud_button",
                modifier = Modifier.weight(1f),
                onClick = {
                    speechManager.speakWithLocale(
                        text = reply.translatedSpeech,
                        localeTag = reply.ttsLocaleTag,
                        speechRate = reply.speechRate,
                        slow = false
                    )
                }
            )
            ChunkyButton(
                text = "0.7x Slow",
                leadingIcon = Icons.Default.SlowMotionVideo,
                containerColor = MaterialTheme.colorScheme.secondary,
                depthColor = accents.secondaryDepth,
                modifier = Modifier.weight(1f),
                onClick = {
                    speechManager.speakWithLocale(
                        text = reply.translatedSpeech,
                        localeTag = reply.ttsLocaleTag,
                        speechRate = reply.speechRate,
                        slow = true
                    )
                }
            )
        }
    }
}

@Composable
fun TranslationInsightDetailCards(
    insight: AiTranslationInsight,
    speechManager: SpeechAudioManager,
    onSaveWords: () -> Unit
) {
    val accents = LocalLingoAccents.current
    val canSaveToCefrTrack = insight.detectedLanguage.lowercase().let {
        "german" in it || "deutsch" in it || "french" in it || "français" in it
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // 1. Auto-Detected Language + Natural English Translation
        GamifiedCard(
            modifier = Modifier.fillMaxWidth(),
            containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
            borderColor = MaterialTheme.colorScheme.secondary
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(50)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Language, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(14.dp))
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = "Detected: ${insight.detectedLanguage}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Surface(
                    color = accents.cefrViolet.copy(alpha = 0.16f),
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = insight.toneAndIntent,
                        style = MaterialTheme.typography.labelSmall,
                        color = accents.cefrVioletDepth,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "WHAT THEY SAID (ENGLISH)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = insight.englishTranslation,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                IconButton(
                    onClick = { speechManager.speakWithLocale(insight.englishTranslation, "en-US") }
                ) {
                    Icon(Icons.Default.VolumeUp, contentDescription = "Read English translation aloud", tint = MaterialTheme.colorScheme.secondary)
                }
            }
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Original (${insight.detectedLanguage}): \"${insight.sourceTranscript}\"",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        // 2. Speaker Origin, Tone, Slang & Cultural Heritage DNA
        SpeakerOriginDnaCard(profile = insight.speakerProfile)

        // 3. Plain-Language Meaning ("What They Really Mean")
        GamifiedCard(modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Psychology, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                Spacer(Modifier.width(8.dp))
                Text("AI Explanation • What They Really Mean", style = MaterialTheme.typography.titleMedium)
            }
            Spacer(Modifier.height(6.dp))
            Text(
                text = insight.plainExplanation,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        // 4. Local Things & Regional Concepts Explained (Foods, Animals/Birds, Objects, Customs)
        if (insight.localReferences.isNotEmpty()) {
            LocalReferencesExplainedCard(references = insight.localReferences)
        }

        // 5. Cultural & Etiquette Insights
        if (insight.culturalInsights.isNotEmpty()) {
            GamifiedCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = accents.gold.copy(alpha = 0.1f),
                borderColor = accents.gold.copy(alpha = 0.5f)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Lightbulb, contentDescription = null, tint = accents.goldDepth)
                    Spacer(Modifier.width(8.dp))
                    Text("Cultural & Etiquette Insights", style = MaterialTheme.typography.titleMedium)
                }
                Spacer(Modifier.height(8.dp))
                insight.culturalInsights.forEach { tip ->
                    Text(
                        text = "• $tip",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(vertical = 3.dp)
                    )
                }
            }
        }

        // 6. Key Phrases & Slang Breakdown (+ Save to CEFR Vocab if German/French)
        if (insight.keyPhrases.isNotEmpty()) {
            GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Key Phrases & Local Expressions", style = MaterialTheme.typography.titleMedium)
                    if (canSaveToCefrTrack) {
                        Surface(
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(50),
                            modifier = Modifier
                                .clip(RoundedCornerShape(50))
                                .clickable(onClick = onSaveWords)
                                .testTag("save_translated_vocab_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.AddCircleOutline, contentDescription = "Save words", tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(4.dp))
                                Text("Save to Vocab", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
                Spacer(Modifier.height(8.dp))
                insight.keyPhrases.forEach { kp ->
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text("${kp.phrase}  =  ${kp.literalMeaning}", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.primary)
                            Text(kp.usageNote, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }

        // 7. Dialect-Matched Suggested Replies (Tap to Speak Out Loud in Detected Language & Accent)
        if (insight.suggestedReplies.isNotEmpty()) {
            GamifiedCard(modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.RecordVoiceOver, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(Modifier.width(8.dp))
                    Text("Reply in ${insight.detectedLanguage} (Matched Style)", style = MaterialTheme.typography.titleMedium)
                }
                Spacer(Modifier.height(8.dp))
                insight.suggestedReplies.forEach { reply ->
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(reply.targetText, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("Pronounce: ${reply.phonetic}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary)
                                Text(reply.englishMeaning, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                if (reply.dialectStyleNote.isNotBlank()) {
                                    Text(
                                        text = "Style: ${reply.dialectStyleNote}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = accents.cefrVioletDepth
                                    )
                                }
                            }
                            IconButton(
                                onClick = {
                                    speechManager.speakWithLocale(
                                        text = reply.targetText,
                                        localeTag = insight.speakerProfile.recommendedTtsLocale,
                                        speechRate = insight.speakerProfile.recommendedSpeechRate
                                    )
                                }
                            ) {
                                Icon(Icons.Default.VolumeUp, contentDescription = "Speak reply aloud in matched accent", tint = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            }
        }
    }
}
