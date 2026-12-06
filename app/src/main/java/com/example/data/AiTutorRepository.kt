package com.example.data

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

private const val AI_TAG = "AiTutorRepo"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

class AiTutorRepository {

    private val translationInsightSchema = Schema.obj(
        properties = mapOf(
            "detectedLanguage" to Schema.string(description = "Exact language automatically identified from the speech — can be ANY world language including Indian languages (Hindi, Marathi, Tamil, Telugu, Bengali, Gujarati, Punjabi, Kannada, Malayalam, Urdu), African languages (Swahili, Yoruba, Zulu, Amharic, Hausa, Igbo, Xhosa, Afrikaans, Twi), European, Asian, Middle Eastern, or mixed code-switching."),
            "englishTranslation" to Schema.string(description = "Natural, idiomatic English translation of what the speaker said."),
            "toneAndIntent" to Schema.string(description = "Short label describing tone & speaker intent, e.g., Warm Welcoming Host, Hurried Street Vendor, Respectful Formal Elder, Playful Colloquial."),
            "cefrLevel" to Schema.enumeration(values = listOf("A1", "A2", "B1", "B2", "C1", "C2"), description = "Estimated linguistic complexity level."),
            "plainExplanation" to Schema.string(description = "Clear, friendly explanation for a traveler of what the speaker is really communicating, any hidden context, and what the traveler should expect or do next."),
            "speakerProfile" to Schema.obj(
                properties = mapOf(
                    "detectedLanguage" to Schema.string(description = "Name of the detected language (e.g., Marathi, Swahili, Yoruba, Tamil, Bavarian German, Québécois French, Japanese)."),
                    "detectedOrigin" to Schema.string(description = "Estimated regional origin, city/state, or dialect region of the speaker (e.g., 'Pune / Western Maharashtra, India', 'Coastal Kenya / Mombasa, East Africa', 'Lagos, Southwestern Nigeria', 'Chennai / Tamil Nadu, India', 'Bavaria / Munich, Germany', 'Quebec, Canada')."),
                    "regionConfidence" to Schema.enumeration(values = listOf("High", "Medium", "Neutral Standard"), description = "Confidence in the regional/dialect cues."),
                    "toneLabel" to Schema.string(description = "Concise emotional/social tone (e.g., Warm & Hospitable, Direct & Urgent, Formal & Respectful, Playful & Slangy)."),
                    "formalityLevel" to Schema.enumeration(values = listOf("Casual / Slang", "Friendly Informal", "Polite Neutral", "Formal"), description = "Detected social register/formality."),
                    "dialectAndSlangStyle" to Schema.string(description = "Short description of local slang, honorifics, dialect markers, or cadence (e.g., 'Puneri Marathi colloquialisms', 'Sheng / Nairobi urban Swahili', 'Bavarian Servus/gell', 'Respectful Tamil -nga suffix')."),
                    "originAndCultureBackground" to Schema.string(description = "2-3 vivid, respectful sentences explaining the speaker's region, cultural heritage, and typical social communication norms so the traveler truly understands the people and place."),
                    "originClues" to Schema.array(
                        items = Schema.string(),
                        description = "1 to 3 concrete linguistic, lexical, or honorific clues pointing to this language/origin."
                    ),
                    "recommendedTtsLocale" to Schema.string(description = "Valid BCP-47 locale tag for speaking back in this exact language & region (e.g., 'hi-IN', 'mr-IN', 'ta-IN', 'te-IN', 'bn-IN', 'gu-IN', 'kn-IN', 'ml-IN', 'sw-KE', 'yo-NG', 'zu-ZA', 'am-ET', 'ha-NG', 'de-AT', 'de-CH', 'de-DE', 'fr-CA', 'fr-FR', 'es-MX', 'ja-JP', 'ar-EG')."),
                    "recommendedSpeechRate" to Schema.double(description = "Recommended TTS speech rate between 0.85 and 1.08.")
                )
            ),
            "localReferences" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "term" to Schema.string(description = "The local food, dish, drink, animal, bird, plant, vehicle, clothing, tool, human-made object, place, or cultural custom mentioned or implied in the speech."),
                        "category" to Schema.enumeration(
                            values = listOf("Food & Drink", "Animal / Bird / Nature", "Object / Craft / Transit", "Place / Landmark", "Custom / Festival"),
                            description = "Category of the local regional item."
                        ),
                        "whatItIs" to Schema.string(description = "Clear, vivid description for an outsider who has never seen or tasted it (ingredients, appearance, function, or what animal/bird/object it is)."),
                        "culturalSignificance" to Schema.string(description = "Why it matters locally in that region or a helpful tip for a visitor.")
                    )
                ),
                description = "List of any local regional foods, dishes, animals, birds, plants, man-made objects, vehicles, clothing, places, or traditions referenced in what the person said. Return an empty array only if there are truly none."
            ),
            "culturalInsights" to Schema.array(
                items = Schema.string(),
                description = "2 to 4 practical cultural, etiquette, hospitality, or gesture insights tailored to the speaker's specific region & culture."
            ),
            "keyPhrases" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "phrase" to Schema.string(description = "Key word, local slang, or honorific from the speech."),
                        "literalMeaning" to Schema.string(description = "Direct English meaning."),
                        "usageNote" to Schema.string(description = "Short practical note on grammar, slang nuance, or when locals use it.")
                    )
                ),
                description = "2 to 4 important words/phrases worth understanding."
            ),
            "suggestedReplies" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "targetText" to Schema.string(description = "Short natural reply in the speaker's EXACT detected language & regional style/slang."),
                        "phonetic" to Schema.string(description = "Easy English phonetic pronunciation guide."),
                        "englishMeaning" to Schema.string(description = "What the reply means in English."),
                        "dialectStyleNote" to Schema.string(description = "Tiny note explaining how this reply mirrors their tone, respect level, or regional phrasing.")
                    )
                ),
                description = "2 warm, culturally calibrated replies in the detected language matching the speaker's origin & tone."
            )
        )
    )

    private val twoWayReplySchema = Schema.obj(
        properties = mapOf(
            "targetLanguage" to Schema.string(description = "Exact language of the translated reply (e.g., Marathi, Swahili, Hindi, Yoruba, German, French)."),
            "translatedSpeech" to Schema.string(description = "Natural, ready-to-speak translation in the target language adapted to the listener's detected tone, formality, and authentic regional slang/expressions."),
            "standardEquivalent" to Schema.string(description = "Standard textbook equivalent in that language for comparison."),
            "phoneticGuide" to Schema.string(description = "Easy English phonetic pronunciation guide."),
            "adaptedForOrigin" to Schema.string(description = "Short badge label for the regional flavor applied (e.g., 'Mumbai Marathi Style', 'Nairobi Swahili Style', 'Bavarian German Style')."),
            "adaptedToneAndSlang" to Schema.string(description = "Short description of the tone, honorifics, and local expressions mirrored in the reply."),
            "dialectChoicesNote" to Schema.string(description = "1-2 sentences explaining which local words, slang, or respect markers were used so the listener feels warmly understood."),
            "ttsLocaleTag" to Schema.string(description = "Valid BCP-47 locale tag matching this language and regional accent (e.g., 'mr-IN', 'hi-IN', 'ta-IN', 'sw-KE', 'yo-NG', 'zu-ZA', 'de-AT', 'fr-CA')."),
            "speechRate" to Schema.double(description = "Natural TTS speech rate between 0.85 and 1.08.")
        )
    )

    private fun translationConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = translationInsightSchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private fun twoWayReplyConfig(level: ThinkingLevel) = generationConfig {
        responseMimeType = "application/json"
        responseSchema = twoWayReplySchema
        maxOutputTokens = 4096
        thinkingConfig = thinkingConfig {
            thinkingLevel = level
        }
    }

    private val primaryTranslatorModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = translationConfig(ThinkingLevel.LOW)
        )
    }

    private val fallbackTranslatorModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = translationConfig(ThinkingLevel.MINIMAL)
        )
    }

    private val primaryTwoWayReplyModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            generationConfig = twoWayReplyConfig(ThinkingLevel.LOW)
        )
    }

    private val fallbackTwoWayReplyModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            generationConfig = twoWayReplyConfig(ThinkingLevel.MINIMAL)
        )
    }

    private fun buildSystemPrompt(
        languageName: String,
        cefrLevel: String,
        knownWords: List<String>,
        scenarioTitle: String
    ): Content {
        val vocabList = if (knownWords.isEmpty()) {
            "Basic greetings only"
        } else {
            knownWords.joinToString(", ")
        }
        val prompt = """
            You are LingoSprint AI, a warm, encouraging CEFR ($cefrLevel) certification tutor for $languageName.
            Current practice scenario: $scenarioTitle.

            CRITICAL VOCABULARY RULE (MUST FOLLOW STRICTLY):
            1. First inspect the learner's KNOWN VOCABULARY list below:
               [$vocabList]
            2. Speak primarily in $languageName using ONLY words from their known vocabulary list plus tiny connecting words so the learner never feels overwhelmed or confused.
            3. Whenever you MUST use ANY new $languageName word or phrase that is NOT in their known vocabulary list, IMMEDIATELY provide its English translation in parentheses right beside it — for example: Bahnhof (train station) or cependant (however).
            4. Keep replies concise (2-4 short sentences) and end with ONE gentle follow-up question in $languageName to keep the conversation flowing.
            5. If you introduced any new words, add a tiny bullet line at the bottom: "New words: word (English), ...".
            6. If the learner makes a grammar mistake relevant to CEFR $cefrLevel certification, kindly show the corrected phrase in one short tip line.
        """.trimIndent()
        return content { text(prompt) }
    }

    private fun createChatModel(
        modelName: String,
        level: ThinkingLevel,
        systemInstruction: Content
    ): GenerativeModel = Firebase.ai.generativeModel(
        modelName = modelName,
        systemInstruction = systemInstruction,
        generationConfig = generationConfig {
            thinkingConfig = thinkingConfig {
                thinkingLevel = level
            }
        }
    )

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    suspend fun streamTutorReply(
        courseId: String,
        cefrLevel: String,
        knownWords: List<String>,
        scenarioTitle: String,
        history: List<AiChatMessage>,
        userMessage: String,
        onChunk: (String) -> Unit
    ): String {
        val languageName = if (courseId == "french") "French" else "German"
        val sysPrompt = buildSystemPrompt(languageName, cefrLevel, knownWords, scenarioTitle)
        val primary = createChatModel("gemini-4-hydrogen", ThinkingLevel.LOW, sysPrompt)
        val fallback = createChatModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, sysPrompt)

        val chatHistory = history.map { msg ->
            content(role = if (msg.fromUser) "user" else "model") { text(msg.text) }
        }

        return runWithFallback(primary, fallback) { model ->
            val chat = model.startChat(history = chatHistory)
            val accumulated = StringBuilder()
            chat.sendMessageStream(userMessage).collect { chunk ->
                val delta = chunk.text
                if (!delta.isNullOrEmpty()) {
                    accumulated.append(delta)
                    onChunk(accumulated.toString())
                }
            }
            accumulated.toString()
        }
    }

    /**
     * Universal Global AI Voice Interpreter & Cultural Ethnographer.
     * Automatically identifies ANY spoken or transliterated world language (Indian, African,
     * European, Asian, Middle Eastern, etc.), analyzes speaker tone, regional origin & culture,
     * explains local foods/animals/birds/man-made items/customs, and generates dialect-matched replies.
     */
    suspend fun analyzeSpokenTranslation(
        sourceLanguageHint: String,
        transcript: String
    ): AiTranslationInsight {
        val cleanTranscript = transcript.trim()
        require(cleanTranscript.isNotBlank()) { "Please record or enter what the speaker said first." }

        val hintNote = if (sourceLanguageHint.isBlank() || sourceLanguageHint.equals("auto", ignoreCase = true)) {
            "NO language pre-selected — AUTOMATICALLY identify the exact language (it could be ANY language worldwide: an Indian language like Hindi, Marathi, Tamil, Telugu, Bengali, Gujarati, Punjabi, Kannada, Malayalam; an African language like Swahili, Yoruba, Zulu, Amharic, Hausa, Igbo, Afrikaans; German, French, Spanish, Arabic, Japanese, etc., including native script OR romanized/phonetic spelling or code-switching!)."
        } else {
            "User's optional mic hint was '$sourceLanguageHint', BUT ALWAYS verify and trust the actual words in the transcript — if the speaker actually spoke a different language or regional dialect, identify the TRUE language!"
        }

        val prompt = """
            A traveler just heard someone speaking in real life and wants a deep AI interpretation that goes far beyond simple translation.

            $hintNote

            Captured speech transcript:
            "$cleanTranscript"

            Perform a rich global linguistic, regional-origin, and cultural breakdown:
            1. AUTO-DETECT THE EXACT LANGUAGE (and dialect/code-switching if present).
            2. Translate into clear, natural English.
            3. Analyze TONE, formality, and likely REGIONAL ORIGIN (country, state/city, dialect region) from greetings, honorifics, slang, or idioms — plus write a warm, informative 2-3 sentence `originAndCultureBackground` about that speaker's region and communication culture.
            4. Explain plainly (`plainExplanation`) what the person really means and what the traveler should expect or do next.
            5. SPOT AND EXPLAIN LOCAL REGIONAL THINGS (`localReferences`): Carefully check if the speaker mentioned ANY region-specific food/dish/drink (e.g., Vada Pav, Misal, Injera, Jollof, Biltong, Weißwurst, Raclette), local animal/bird/plant (e.g., Koel, Hornbill, Springbok, Marabou, Banyan), human-made object/vehicle/garment/tool (e.g., Matatu, Auto-rickshaw, Kanga, Dhoti, Dirndl, Samovar, Djembe), landmark, or local festival/custom that an outsider wouldn't recognize — and vividly explain what it is and why it matters!
            6. Provide 2-4 practical `culturalInsights` and 2-4 `keyPhrases`.
            7. Suggest 2 warm, natural replies in the speaker's EXACT detected language, mirroring their detected tone, respect level, and regional phrasing/slang — with easy English phonetic guides.
            8. Output the best matching BCP-47 `recommendedTtsLocale` (e.g., hi-IN, mr-IN, ta-IN, sw-KE, yo-NG, zu-ZA, am-ET, de-AT, fr-CA, es-MX, ja-JP, etc.) and `recommendedSpeechRate`.
        """.trimIndent()

        val jsonString = runWithFallback(primaryTranslatorModel, fallbackTranslatorModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("AI interpreter returned an empty response. Please try again.")
        }

        val json = JSONObject(jsonString)
        val detectedLang = json.optString("detectedLanguage").trim().ifBlank { "Detected Language" }

        val profileObj = json.optJSONObject("speakerProfile")
        val cluesArr = profileObj?.optJSONArray("originClues")
        val originClues = mutableListOf<String>()
        if (cluesArr != null) {
            for (i in 0 until cluesArr.length()) {
                val clue = cluesArr.optString(i).trim()
                if (clue.isNotBlank()) originClues.add(clue)
            }
        }
        val profileLang = profileObj?.optString("detectedLanguage").orEmpty().ifBlank { detectedLang }
        val speakerProfile = SpeakerOriginProfile(
            detectedLanguage = profileLang,
            detectedOrigin = profileObj?.optString("detectedOrigin").orEmpty().ifBlank { "General $profileLang Region" },
            regionConfidence = profileObj?.optString("regionConfidence").orEmpty().ifBlank { "Medium" },
            toneLabel = profileObj?.optString("toneLabel").orEmpty().ifBlank { json.optString("toneAndIntent", "Conversational") },
            formalityLevel = profileObj?.optString("formalityLevel").orEmpty().ifBlank { "Polite Neutral" },
            dialectAndSlangStyle = profileObj?.optString("dialectAndSlangStyle").orEmpty().ifBlank { "Natural spoken register" },
            originAndCultureBackground = profileObj?.optString("originAndCultureBackground").orEmpty(),
            originClues = originClues,
            recommendedTtsLocale = profileObj?.optString("recommendedTtsLocale").orEmpty().ifBlank { "en-US" },
            recommendedSpeechRate = (profileObj?.optDouble("recommendedSpeechRate", 0.96) ?: 0.96).toFloat().coerceIn(0.82f, 1.12f)
        )

        val localRefsArr = json.optJSONArray("localReferences")
        val localReferences = mutableListOf<LocalReferenceItem>()
        if (localRefsArr != null) {
            for (i in 0 until localRefsArr.length()) {
                val obj = localRefsArr.optJSONObject(i) ?: continue
                val term = obj.optString("term").trim()
                if (term.isNotBlank()) {
                    localReferences.add(
                        LocalReferenceItem(
                            term = term,
                            category = obj.optString("category", "Local Reference"),
                            whatItIs = obj.optString("whatItIs"),
                            culturalSignificance = obj.optString("culturalSignificance")
                        )
                    )
                }
            }
        }

        val insightsArr = json.optJSONArray("culturalInsights")
        val insights = mutableListOf<String>()
        if (insightsArr != null) {
            for (i in 0 until insightsArr.length()) {
                val item = insightsArr.optString(i).trim()
                if (item.isNotBlank()) insights.add(item)
            }
        }

        val phrasesArr = json.optJSONArray("keyPhrases")
        val phrases = mutableListOf<TranslatedKeyPhrase>()
        if (phrasesArr != null) {
            for (i in 0 until phrasesArr.length()) {
                val obj = phrasesArr.optJSONObject(i) ?: continue
                phrases.add(
                    TranslatedKeyPhrase(
                        phrase = obj.optString("phrase"),
                        literalMeaning = obj.optString("literalMeaning"),
                        usageNote = obj.optString("usageNote")
                    )
                )
            }
        }

        val repliesArr = json.optJSONArray("suggestedReplies")
        val replies = mutableListOf<SuggestedReply>()
        if (repliesArr != null) {
            for (i in 0 until repliesArr.length()) {
                val obj = repliesArr.optJSONObject(i) ?: continue
                replies.add(
                    SuggestedReply(
                        targetText = obj.optString("targetText"),
                        phonetic = obj.optString("phonetic"),
                        englishMeaning = obj.optString("englishMeaning"),
                        dialectStyleNote = obj.optString("dialectStyleNote")
                    )
                )
            }
        }

        return AiTranslationInsight(
            sourceTranscript = cleanTranscript,
            sourceLanguage = sourceLanguageHint,
            detectedLanguage = profileLang,
            englishTranslation = json.optString("englishTranslation"),
            toneAndIntent = json.optString("toneAndIntent", speakerProfile.toneLabel),
            cefrLevel = json.optString("cefrLevel", "A2"),
            plainExplanation = json.optString("plainExplanation"),
            speakerProfile = speakerProfile,
            localReferences = localReferences,
            culturalInsights = insights,
            keyPhrases = phrases,
            suggestedReplies = replies
        )
    }

    /**
     * Universal Two-Way Cross-Communication Reply Generator:
     * Translates the user's spoken English into ANY detected world language (Indian, African,
     * European, Asian, etc.), matching the listener's detected tone, regional origin, honorifics,
     * and authentic local slang/expressions, and returns the exact BCP-47 locale for TTS playback.
     */
    suspend fun generateDialectMatchedReply(
        userEnglishText: String,
        targetLanguageLabel: String,
        speakerProfile: SpeakerOriginProfile?,
        matchSpeakerStyle: Boolean
    ): TwoWayReplyResult {
        val cleanInput = userEnglishText.trim()
        require(cleanInput.isNotBlank()) { "Please speak or type your English reply first." }

        val effectiveLanguage = speakerProfile?.detectedLanguage?.takeIf { it.isNotBlank() }
            ?: targetLanguageLabel.takeIf { it.isNotBlank() && !it.equals("auto", ignoreCase = true) }
            ?: "German"

        val adaptationInstruction = if (matchSpeakerStyle && speakerProfile != null) {
            """
            ADAPTATION TARGET (MATCH THE LISTENER'S DETECTED LANGUAGE, ORIGIN, TONE & SLANG):
            - Target Language: ${speakerProfile.detectedLanguage}
            - Listener's Detected Origin: ${speakerProfile.detectedOrigin} (Confidence: ${speakerProfile.regionConfidence})
            - Listener's Tone: ${speakerProfile.toneLabel}
            - Listener's Formality: ${speakerProfile.formalityLevel}
            - Listener's Local Dialect/Slang Style: ${speakerProfile.dialectAndSlangStyle}
            - Preferred Regional TTS Accent Tag: ${speakerProfile.recommendedTtsLocale}

            Translate the user's English message into natural spoken ${speakerProfile.detectedLanguage} that sounds warm and authentic to someone from ${speakerProfile.detectedOrigin}, mirroring their formality (${speakerProfile.formalityLevel}), tone (${speakerProfile.toneLabel}), and tasteful local idioms, honorifics, or regional slang (never caricature or disrespectful).
            """.trimIndent()
        } else {
            """
            ADAPTATION TARGET:
            Translate the user's English message into clear, natural, polite everyday spoken $effectiveLanguage suitable for speaking out loud to a local listener.
            """.trimIndent()
        }

        val prompt = """
            You are powering a universal live two-way voice interpreter supporting ALL world languages. The user just spoke in English and the phone will IMMEDIATELY read your $effectiveLanguage translation out loud to the listener.

            User's English message:
            "$cleanInput"

            $adaptationInstruction

            Requirements:
            - Produce clean, natural spoken $effectiveLanguage in `translatedSpeech` (in its proper native script so TTS pronounces it accurately, with NO English annotations or brackets!).
            - Provide `standardEquivalent` (textbook $effectiveLanguage) so the user can see what regional/slang nuance was added.
            - Provide `phoneticGuide` (easy Latin phonetic reading for the user), `adaptedForOrigin`, `adaptedToneAndSlang`, `dialectChoicesNote`, valid BCP-47 `ttsLocaleTag`, and `speechRate`.
        """.trimIndent()

        val jsonString = runWithFallback(primaryTwoWayReplyModel, fallbackTwoWayReplyModel) { model ->
            val buffer = StringBuilder()
            model.generateContentStream(prompt).collect { chunk ->
                buffer.append(chunk.text.orEmpty())
            }
            buffer.toString()
        }

        if (jsonString.isBlank()) {
            throw IllegalStateException("AI voice interpreter returned an empty reply. Please try again.")
        }

        val json = JSONObject(jsonString)
        val outLang = json.optString("targetLanguage").ifBlank { effectiveLanguage }
        return TwoWayReplyResult(
            userEnglishInput = cleanInput,
            targetLanguage = outLang,
            translatedSpeech = json.optString("translatedSpeech"),
            standardEquivalent = json.optString("standardEquivalent"),
            phoneticGuide = json.optString("phoneticGuide"),
            adaptedForOrigin = json.optString("adaptedForOrigin")
                .ifBlank { speakerProfile?.detectedOrigin ?: outLang },
            adaptedToneAndSlang = json.optString("adaptedToneAndSlang")
                .ifBlank { speakerProfile?.toneLabel ?: "Polite Conversational" },
            dialectChoicesNote = json.optString("dialectChoicesNote"),
            ttsLocaleTag = json.optString("ttsLocaleTag").ifBlank { speakerProfile?.recommendedTtsLocale ?: "en-US" },
            speechRate = json.optDouble("speechRate", (speakerProfile?.recommendedSpeechRate ?: 0.96f).toDouble())
                .toFloat().coerceIn(0.82f, 1.12f)
        )
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(AI_TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; failing over", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(AI_TAG, "Primary model hit transient error; failing over", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }
}
