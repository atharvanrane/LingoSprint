package com.example.media

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.util.Log
import java.util.Locale

private const val SPEECH_TAG = "SpeechAudioManager"

private data class PendingSpeech(
    val text: String,
    val localeTag: String,
    val speechRate: Float
)

class SpeechAudioManager(context: Context) {
    private val appContext = context.applicationContext
    private var tts: TextToSpeech? = null
    private var ttsReady = false
    private var pendingSpeech: PendingSpeech? = null
    private var speechRecognizer: SpeechRecognizer? = null

    private fun ensureTtsInitialized() {
        if (tts != null) return
        tts = TextToSpeech(appContext) { status ->
            ttsReady = (status == TextToSpeech.SUCCESS)
            if (ttsReady) {
                val queued = pendingSpeech
                pendingSpeech = null
                if (queued != null) {
                    speakNow(queued.text, queued.localeTag, queued.speechRate)
                }
            } else {
                Log.w(SPEECH_TAG, "TextToSpeech initialization failed with status=$status")
            }
        }
    }

    fun speak(text: String, courseId: String, slow: Boolean = false) {
        val localeTag = when (courseId) {
            "french" -> "fr-FR"
            "english" -> "en-US"
            else -> "de-DE"
        }
        val rate = if (slow) 0.68f else 0.96f
        speakWithLocale(text = text, localeTag = localeTag, speechRate = rate, slow = false)
    }

    /**
     * Speaks text out loud using a specific regional BCP-47 locale (e.g., de-AT, de-CH, de-DE,
     * fr-CA, fr-BE, fr-CH, fr-FR, en-US) so two-way voice replies match the listener's regional
     * accent when available, with automatic fallback to the base language voice.
     */
    fun speakWithLocale(
        text: String,
        localeTag: String,
        speechRate: Float = 0.96f,
        slow: Boolean = false
    ) {
        if (text.isBlank()) return
        val effectiveRate = if (slow) 0.68f else speechRate.coerceIn(0.65f, 1.15f)
        if (tts == null) {
            pendingSpeech = PendingSpeech(text, localeTag, effectiveRate)
            ensureTtsInitialized()
            return
        }
        if (!ttsReady) {
            pendingSpeech = PendingSpeech(text, localeTag, effectiveRate)
            return
        }
        speakNow(text, localeTag, effectiveRate)
    }

    fun stopSpeaking() {
        pendingSpeech = null
        try {
            tts?.stop()
        } catch (_: Exception) {
        }
    }

    private fun speakNow(text: String, localeTag: String, speechRate: Float) {
        val engine = tts ?: return
        val cleanTag = localeTag.trim().ifBlank { "en-US" }
        val requested = Locale.forLanguageTag(cleanTag)
        val primaryResult = engine.setLanguage(requested)
        if (primaryResult == TextToSpeech.LANG_MISSING_DATA || primaryResult == TextToSpeech.LANG_NOT_SUPPORTED) {
            val baseLangCode = cleanTag.substringBefore("-").substringBefore("_")
            val baseLocale = if (baseLangCode.isNotBlank()) Locale.forLanguageTag(baseLangCode) else Locale.US
            val fallbackResult = engine.setLanguage(baseLocale)
            if (fallbackResult == TextToSpeech.LANG_MISSING_DATA || fallbackResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                engine.setLanguage(Locale.US)
            }
        }
        engine.setSpeechRate(speechRate)
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "lingo_${System.currentTimeMillis()}")
    }

    fun isSpeechRecognitionAvailable(): Boolean =
        SpeechRecognizer.isRecognitionAvailable(appContext)

    fun startListening(
        courseId: String,
        onPartial: (String) -> Unit,
        onResult: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        val localeTag = when (courseId) {
            "french" -> "fr-FR"
            "english" -> "en-US"
            "german" -> "de-DE"
            else -> "auto"
        }
        startListeningLocale(localeTag, onPartial, onResult, onError)
    }

    fun startListeningLocale(
        localeTag: String,
        onPartial: (String) -> Unit,
        onResult: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        stopListening()
        if (!SpeechRecognizer.isRecognitionAvailable(appContext)) {
            onError("Speech recognition service is unavailable on this device.")
            return
        }
        val recognizer = SpeechRecognizer.createSpeechRecognizer(appContext)
        speechRecognizer = recognizer
        recognizer.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {}
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}
            override fun onError(error: Int) {
                val msg = when (error) {
                    SpeechRecognizer.ERROR_NO_MATCH -> "No speech recognized. Try speaking clearly closer to the mic."
                    SpeechRecognizer.ERROR_SPEECH_TIMEOUT -> "Listening timed out. Tap the mic to try again."
                    SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> "Microphone permission is required."
                    SpeechRecognizer.ERROR_AUDIO -> "Audio recording error."
                    else -> "Speech recognition error (code $error). Try again."
                }
                onError(msg)
            }

            override fun onResults(results: Bundle?) {
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                val best = matches?.firstOrNull().orEmpty()
                if (best.isNotBlank()) onResult(best) else onError("Could not capture speech. Try again.")
            }

            override fun onPartialResults(partialResults: Bundle?) {
                val partial = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull()
                if (!partial.isNullOrBlank()) onPartial(partial)
            }

            override fun onEvent(eventType: Int, params: Bundle?) {}
        })

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            if (localeTag.isNotBlank() && !localeTag.equals("auto", ignoreCase = true)) {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, localeTag)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, localeTag)
            }
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
        }
        try {
            recognizer.startListening(intent)
        } catch (e: Exception) {
            Log.e(SPEECH_TAG, "Failed to start speech recognizer", e)
            onError(e.localizedMessage ?: "Unable to start microphone")
        }
    }

    fun stopListening() {
        try {
            speechRecognizer?.stopListening()
            speechRecognizer?.destroy()
        } catch (_: Exception) {
        }
        speechRecognizer = null
    }

    fun release() {
        stopListening()
        pendingSpeech = null
        try {
            tts?.stop()
            tts?.shutdown()
        } catch (_: Exception) {
        }
        tts = null
        ttsReady = false
    }

    companion object {
        fun pronunciationScorePercent(expected: String, spoken: String): Int {
            val cleanExpected = normalize(expected).split(" ").filter { it.isNotBlank() }
            val cleanSpoken = normalize(spoken).split(" ").filter { it.isNotBlank() }
            if (cleanExpected.isEmpty() || cleanSpoken.isEmpty()) return 0
            val matches = cleanExpected.count { token ->
                cleanSpoken.any { it == token || levenshtein(it, token) <= 1 }
            }
            return ((matches.toDouble() / cleanExpected.size) * 100.0).toInt().coerceIn(0, 100)
        }

        private fun normalize(text: String): String =
            text.lowercase(Locale.ROOT)
                .replace(Regex("[^a-zäöüßéèêëàâîïôùûçœ\\s]"), " ")
                .replace(Regex("\\s+"), " ")
                .trim()

        private fun levenshtein(a: String, b: String): Int {
            val dp = Array(a.length + 1) { IntArray(b.length + 1) }
            for (i in 0..a.length) dp[i][0] = i
            for (j in 0..b.length) dp[0][j] = j
            for (i in 1..a.length) {
                for (j in 1..b.length) {
                    val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                    dp[i][j] = minOf(dp[i - 1][j] + 1, dp[i][j - 1] + 1, dp[i - 1][j - 1] + cost)
                }
            }
            return dp[a.length][b.length]
        }
    }
}
