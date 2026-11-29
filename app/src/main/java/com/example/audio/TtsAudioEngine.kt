package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioManager
import android.media.audiofx.LoudnessEnhancer
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.Locale

data class TtsVoiceOption(
    val name: String,
    val displayLabel: String,
    val languageTag: String,
    val isTamil: Boolean,
    val isNetworkVoice: Boolean,
    val quality: Int
)

enum class RepeatMode {
    NONE,
    REPEAT_LINE,
    REPEAT_LESSON
}

data class AudioPlaybackState(
    val isTtsReady: Boolean = false,
    val lessonId: Int? = null,
    val subjectId: String = "tamil",
    val title: String = "",
    val subtitle: String = "",
    val audioUrl: String = "",
    val lines: List<String> = emptyList(),
    val currentLineIndex: Int = 0,
    val isPlaying: Boolean = false,
    val speechRate: Float = 0.95f,
    val speechPitch: Float = 1.0f,
    val volumeLevel: Float = 1.0f,
    val isLoudnessBoostEnabled: Boolean = true,
    val deviceMediaVolumePercent: Int = 85,
    val repeatMode: RepeatMode = RepeatMode.NONE,
    val availableVoices: List<TtsVoiceOption> = emptyList(),
    val selectedVoiceName: String = "",
    val sleepTimerMinutes: Int = 0,
    val sleepTimerRemainingSeconds: Int = 0,
    val onLessonFinishedCallback: ((Int) -> Unit)? = null
)

class TtsAudioEngine(context: Context) {

    private val appContext = context.applicationContext
    private val audioManager = appContext.getSystemService(Context.AUDIO_SERVICE) as AudioManager
    private val audioSessionId: Int = audioManager.generateAudioSessionId()
    private var loudnessEnhancer: LoudnessEnhancer? = null

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private var tts: TextToSpeech? = null
    private var voiceMap: Map<String, Voice> = emptyMap()
    private var sleepTimerJob: Job? = null

    private val _state = MutableStateFlow(
        AudioPlaybackState(deviceMediaVolumePercent = readMediaVolumePercent())
    )
    val state: StateFlow<AudioPlaybackState> = _state.asStateFlow()

    @Volatile
    private var activeSpeakToken: Long = 0L

    var onLineSpokenCallback: ((Int) -> Unit)? = null

    fun cycleRepeatMode() {
        _state.update {
            val next = when (it.repeatMode) {
                RepeatMode.NONE -> RepeatMode.REPEAT_LINE
                RepeatMode.REPEAT_LINE -> RepeatMode.REPEAT_LESSON
                RepeatMode.REPEAT_LESSON -> RepeatMode.NONE
            }
            it.copy(repeatMode = next)
        }
    }

    init {
        initLoudnessEnhancer()
        tts = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                configureVoicesAndListener()
            }
        }
    }

    private fun initLoudnessEnhancer() {
        try {
            loudnessEnhancer = LoudnessEnhancer(audioSessionId).apply {
                setTargetGain(900) // +9 dB clean speech boost
                enabled = _state.value.isLoudnessBoostEnabled
            }
        } catch (_: Exception) {
            loudnessEnhancer = null
        }
    }

    private fun readMediaVolumePercent(): Int {
        val max = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC).coerceAtLeast(1)
        val cur = audioManager.getStreamVolume(AudioManager.STREAM_MUSIC)
        return ((cur * 100f) / max).toInt().coerceIn(0, 100)
    }

    fun setDeviceMediaVolumePercent(percent: Int) {
        val clamped = percent.coerceIn(10, 100)
        val max = audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC).coerceAtLeast(1)
        val target = ((clamped / 100f) * max).toInt().coerceIn(1, max)
        try {
            audioManager.setStreamVolume(AudioManager.STREAM_MUSIC, target, 0)
        } catch (_: Exception) {
        }
        _state.update { it.copy(deviceMediaVolumePercent = readMediaVolumePercent()) }
    }

    private fun ensureAudibleMediaVolume() {
        val currentPercent = readMediaVolumePercent()
        if (currentPercent < 75) {
            setDeviceMediaVolumePercent(85)
        } else {
            _state.update { it.copy(deviceMediaVolumePercent = currentPercent) }
        }
    }

    private fun configureVoicesAndListener() {
        val engine = tts ?: return
        engine.setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                .build()
        )
        engine.language = Locale.forLanguageTag("ta-IN")

        val discoveredVoices = engine.voices.orEmpty()
        val relevantVoices = discoveredVoices
            .filter { v ->
                val lang = v.locale.language.lowercase(Locale.ROOT)
                val features = v.features.orEmpty()
                val notInstalled = features.contains(TextToSpeech.Engine.KEY_FEATURE_NOT_INSTALLED)
                (lang == "ta" || lang == "en") && !notInstalled
            }
            .sortedWith(
                compareByDescending<Voice> { it.locale.language.equals("ta", ignoreCase = true) }
                    .thenByDescending { it.quality }
                    .thenBy { it.latency }
                    .thenBy { it.isNetworkConnectionRequired }
            )

        voiceMap = relevantVoices.associateBy { it.name }

        var tamilIndex = 1
        var englishIndex = 1
        val voiceOptions = relevantVoices.map { voice ->
            val isTamil = voice.locale.language.equals("ta", ignoreCase = true)
            val lower = voice.name.lowercase(Locale.ROOT)
            val genderHint = when {
                lower.contains("female") || lower.contains("taf") || lower.contains("-c-") || lower.contains("-e-") -> "பெண் / Female"
                lower.contains("male") || lower.contains("tam") || lower.contains("-b-") || lower.contains("-d-") -> "ஆண் / Male"
                else -> "தெளிவான குரல் / Clear"
            }
            val qualityTag = if (voice.quality >= Voice.QUALITY_HIGH) "HD" else "Std"
            val label = if (isTamil) {
                "தமிழ் குரல் ${tamilIndex++} ($genderHint • $qualityTag)"
            } else {
                "English (${voice.locale.country.ifBlank { "IN" }}) ${englishIndex++} • $qualityTag"
            }
            TtsVoiceOption(
                name = voice.name,
                displayLabel = label,
                languageTag = voice.locale.toLanguageTag(),
                isTamil = isTamil,
                isNetworkVoice = voice.isNetworkConnectionRequired,
                quality = voice.quality
            )
        }

        val defaultTamilVoice = voiceOptions
            .filter { it.isTamil }
            .maxByOrNull { it.quality - (if (it.isNetworkVoice) 50 else 0) }
            ?: voiceOptions.firstOrNull()

        val currentSelected = _state.value.selectedVoiceName.ifBlank {
            defaultTamilVoice?.name ?: ""
        }

        engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {}

            override fun onDone(utteranceId: String?) {
                val id = utteranceId ?: return
                val parts = id.split(":")
                if (parts.size != 2) return
                val token = parts[0].toLongOrNull() ?: return
                val finishedIndex = parts[1].toIntOrNull() ?: return

                scope.launch {
                    if (token != activeSpeakToken || !_state.value.isPlaying) return@launch
                    val stateNow = _state.value
                    val lines = stateNow.lines
                    if (lines.isEmpty()) return@launch
                    onLineSpokenCallback?.invoke(8)

                    when (stateNow.repeatMode) {
                        RepeatMode.REPEAT_LINE -> {
                            speakCurrentLine(finishedIndex)
                        }
                        RepeatMode.REPEAT_LESSON -> {
                            val nextIndex = if (finishedIndex + 1 < lines.size) finishedIndex + 1 else 0
                            _state.update { it.copy(currentLineIndex = nextIndex) }
                            speakCurrentLine(nextIndex)
                        }
                        RepeatMode.NONE -> {
                            val nextIndex = finishedIndex + 1
                            if (nextIndex < lines.size) {
                                _state.update { it.copy(currentLineIndex = nextIndex) }
                                speakCurrentLine(nextIndex)
                            } else {
                                val completedId = stateNow.lessonId
                                val callback = stateNow.onLessonFinishedCallback
                                _state.update { it.copy(isPlaying = false, currentLineIndex = 0) }
                                if (completedId != null) {
                                    callback?.invoke(completedId)
                                }
                            }
                        }
                    }
                }
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                scope.launch {
                    _state.update { it.copy(isPlaying = false) }
                }
            }
        })

        _state.update {
            it.copy(
                isTtsReady = true,
                availableVoices = voiceOptions,
                selectedVoiceName = currentSelected
            )
        }
    }

    fun applyPreferences(
        voiceName: String,
        rate: Float,
        pitch: Float,
        volumeLevel: Float,
        loudnessBoostEnabled: Boolean
    ) {
        _state.update {
            it.copy(
                selectedVoiceName = voiceName.ifBlank { it.selectedVoiceName },
                speechRate = rate.coerceIn(0.75f, 1.5f),
                speechPitch = pitch.coerceIn(0.75f, 1.35f),
                volumeLevel = volumeLevel.coerceIn(0.3f, 1.0f),
                isLoudnessBoostEnabled = loudnessBoostEnabled
            )
        }
        try {
            loudnessEnhancer?.enabled = loudnessBoostEnabled
        } catch (_: Exception) {
        }
    }

    fun loadAndPlay(
        lessonId: Int?,
        subjectId: String,
        title: String,
        subtitle: String,
        lines: List<String>,
        audioUrl: String = "",
        startIndex: Int = 0,
        onLessonFinished: ((Int) -> Unit)? = null
    ) {
        if (lines.isEmpty()) return
        ensureAudibleMediaVolume()
        val safeStart = startIndex.coerceIn(0, lines.lastIndex)
        _state.update {
            it.copy(
                lessonId = lessonId,
                subjectId = subjectId,
                title = title,
                subtitle = subtitle,
                audioUrl = audioUrl,
                lines = lines,
                currentLineIndex = safeStart,
                isPlaying = true,
                onLessonFinishedCallback = onLessonFinished
            )
        }
        speakCurrentLine(safeStart)
    }

    fun togglePlayPause() {
        val current = _state.value
        if (current.lines.isEmpty()) return
        if (current.isPlaying) {
            pause()
        } else {
            ensureAudibleMediaVolume()
            _state.update { it.copy(isPlaying = true) }
            speakCurrentLine(current.currentLineIndex)
        }
    }

    fun pause() {
        activeSpeakToken++
        tts?.stop()
        _state.update { it.copy(isPlaying = false) }
    }

    fun jumpToLine(index: Int) {
        val lines = _state.value.lines
        if (lines.isEmpty()) return
        ensureAudibleMediaVolume()
        val safeIndex = index.coerceIn(0, lines.lastIndex)
        _state.update { it.copy(currentLineIndex = safeIndex, isPlaying = true) }
        speakCurrentLine(safeIndex)
    }

    fun skipBackward() {
        val current = _state.value
        if (current.lines.isEmpty()) return
        val target = (current.currentLineIndex - 1).coerceAtLeast(0)
        jumpToLine(target)
    }

    fun skipForward() {
        val current = _state.value
        if (current.lines.isEmpty()) return
        val target = (current.currentLineIndex + 1).coerceAtMost(current.lines.lastIndex)
        jumpToLine(target)
    }

    fun setSpeechRate(rate: Float) {
        val clamped = rate.coerceIn(0.75f, 1.5f)
        _state.update { it.copy(speechRate = clamped) }
        if (_state.value.isPlaying) {
            speakCurrentLine(_state.value.currentLineIndex)
        }
    }

    fun setSpeechPitch(pitch: Float) {
        val clamped = pitch.coerceIn(0.75f, 1.35f)
        _state.update { it.copy(speechPitch = clamped) }
        if (_state.value.isPlaying) {
            speakCurrentLine(_state.value.currentLineIndex)
        }
    }

    fun setVolumeLevel(volume: Float) {
        val clamped = volume.coerceIn(0.3f, 1.0f)
        _state.update { it.copy(volumeLevel = clamped) }
        if (_state.value.isPlaying) {
            speakCurrentLine(_state.value.currentLineIndex)
        }
    }

    fun setLoudnessBoost(enabled: Boolean) {
        _state.update { it.copy(isLoudnessBoostEnabled = enabled) }
        try {
            loudnessEnhancer?.enabled = enabled
        } catch (_: Exception) {
        }
        if (enabled) {
            ensureAudibleMediaVolume()
        }
    }

    fun selectVoice(voiceName: String) {
        _state.update { it.copy(selectedVoiceName = voiceName) }
        if (_state.value.isPlaying) {
            speakCurrentLine(_state.value.currentLineIndex)
        }
    }

    fun setSleepTimer(minutes: Int) {
        cancelSleepTimer()
        if (minutes <= 0) {
            _state.update { it.copy(sleepTimerMinutes = 0, sleepTimerRemainingSeconds = 0) }
            return
        }
        val totalSeconds = minutes * 60
        _state.update {
            it.copy(
                sleepTimerMinutes = minutes,
                sleepTimerRemainingSeconds = totalSeconds
            )
        }
        sleepTimerJob = scope.launch {
            var remaining = totalSeconds
            while (remaining > 0) {
                delay(1000L)
                remaining--
                _state.update { it.copy(sleepTimerRemainingSeconds = remaining) }
            }
            pause()
            _state.update { it.copy(sleepTimerMinutes = 0, sleepTimerRemainingSeconds = 0) }
        }
    }

    fun cancelSleepTimer() {
        sleepTimerJob?.cancel()
        sleepTimerJob = null
    }

    fun speakSingleSnippet(text: String) {
        val engine = tts ?: return
        if (text.isBlank()) return
        ensureAudibleMediaVolume()
        activeSpeakToken++
        val token = activeSpeakToken
        _state.update { it.copy(isPlaying = false) }
        applyVoiceForText(engine, text)
        engine.setSpeechRate(_state.value.speechRate)
        engine.setPitch(_state.value.speechPitch)
        engine.speak(normalizeForClearSpeech(text), TextToSpeech.QUEUE_FLUSH, buildSpeakBundle(), "$token:snippet")
    }

    private fun buildSpeakBundle(): Bundle = Bundle().apply {
        putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, _state.value.volumeLevel)
        putInt(TextToSpeech.Engine.KEY_PARAM_SESSION_ID, audioSessionId)
    }

    private fun speakCurrentLine(lineIndex: Int) {
        val engine = tts ?: return
        val current = _state.value
        val lineText = current.lines.getOrNull(lineIndex) ?: return

        activeSpeakToken++
        val token = activeSpeakToken

        applyVoiceForText(engine, lineText)
        engine.setSpeechRate(current.speechRate)
        engine.setPitch(current.speechPitch)

        val spokenText = normalizeForClearSpeech(lineText)
        engine.speak(spokenText, TextToSpeech.QUEUE_FLUSH, buildSpeakBundle(), "$token:$lineIndex")
    }

    private fun applyVoiceForText(engine: TextToSpeech, text: String) {
        val tamilCount = text.count { it in '\u0B80'..'\u0BFF' }
        val isTamilLine = tamilCount >= 2
        val selectedVoice = voiceMap[_state.value.selectedVoiceName]

        if (isTamilLine) {
            if (selectedVoice != null && selectedVoice.locale.language.equals("ta", ignoreCase = true)) {
                engine.voice = selectedVoice
            } else {
                val fallbackTamil = voiceMap.values
                    .filter { it.locale.language.equals("ta", ignoreCase = true) }
                    .maxByOrNull { it.quality }
                if (fallbackTamil != null) {
                    engine.voice = fallbackTamil
                } else {
                    engine.language = Locale.forLanguageTag("ta-IN")
                }
            }
        } else {
            if (selectedVoice != null && selectedVoice.locale.language.equals("en", ignoreCase = true)) {
                engine.voice = selectedVoice
            } else {
                val englishIndia = voiceMap.values
                    .filter {
                        it.locale.language.equals("en", ignoreCase = true) &&
                            it.locale.country.equals("IN", ignoreCase = true)
                    }
                    .maxByOrNull { it.quality }
                    ?: voiceMap.values
                        .filter { it.locale.language.equals("en", ignoreCase = true) }
                        .maxByOrNull { it.quality }
                if (englishIndia != null) {
                    engine.voice = englishIndia
                } else {
                    engine.language = Locale.forLanguageTag("en-IN")
                }
            }
        }
    }

    private fun normalizeForClearSpeech(raw: String): String {
        return raw
            .replace(":", ", ")
            .replace("•", ", ")
            .replace(";", ", ")
            .replace("—", ", ")
            .replace("(", ", ")
            .replace(")", ", ")
            .replace("^2", " squared ")
            .replace("^3", " cubed ")
            .replace("×", " பெருக்கல் ")
            .replace("÷", " வகுத்தல் ")
            .replace("±", " பிளஸ் அல்லது மைனஸ் ")
            .replace("≠", " சமமல்ல ")
            .replace("≤", " சிறியது அல்லது சமம் ")
            .replace("≥", " பெரியது அல்லது சமம் ")
            .replace("→", " தருகிறது ")
            .replace("π", " பை ")
            .replace("θ", " தீட்டா ")
            .replace("Δ", " டெல்டா ")
            .replace("σ", " சிக்மா ")
            .replace("μ", " மியூ ")
            .replace("√", " வர்க்கமூலம் ")
            .replace("CSA", " வளைபரப்பு ")
            .replace("TSA", " மொத்தப் புறப்பரப்பு ")
            .replace("GDP", " ஜி டி பி ")
            .replace("GNP", " ஜி என் பி ")
            .replace("ATP", " ஏ டி பி ")
            .replace("pH", " பி எச் ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    fun release() {
        cancelSleepTimer()
        try {
            loudnessEnhancer?.release()
        } catch (_: Exception) {
        }
        loudnessEnhancer = null
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
