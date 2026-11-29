package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.AudioPlaybackState
import com.example.audio.TtsAudioEngine
import com.example.audio.VoiceRecorderManager
import com.example.audio.VoiceRecorderState
import com.example.data.local.AnnouncementEntity
import com.example.data.local.AudioPaadamDatabase
import com.example.data.local.AudioPaadamRepository
import com.example.data.local.CustomNoteEntity
import com.example.data.local.LessonEntity
import com.example.data.local.QuizQuestionEntity
import com.example.data.local.UserPreferencesRepository
import com.example.data.local.UserPrefs
import com.example.data.local.VoiceRecordingEntity
import com.example.data.model.BadgeEvaluator
import com.example.data.model.StudyBadge
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class QuizSessionState(
    val selectedSubjectFilter: String = "all",
    val currentIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val score: Int = 0,
    val answeredCount: Int = 0,
    val isFinished: Boolean = false
)

data class AppUiState(
    val lessons: List<LessonEntity> = emptyList(),
    val notes: List<CustomNoteEntity> = emptyList(),
    val recordings: List<VoiceRecordingEntity> = emptyList(),
    val quizQuestions: List<QuizQuestionEntity> = emptyList(),
    val announcements: List<AnnouncementEntity> = emptyList(),
    val userPrefs: UserPrefs = UserPrefs(),
    val badges: List<StudyBadge> = emptyList(),
    val searchQuery: String = "",
    val isAdminModeUnlocked: Boolean = false,
    val showLyricsSheet: Boolean = false
)

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AudioPaadamDatabase.getInstance(application)
    private val prefsRepo = UserPreferencesRepository(application)
    private val repository = AudioPaadamRepository(database, prefsRepo)

    val ttsEngine = TtsAudioEngine(application)
    val recorderManager = VoiceRecorderManager(application)

    val playbackState: StateFlow<AudioPlaybackState> = ttsEngine.state
    val recorderState: StateFlow<VoiceRecorderState> = recorderManager.state

    private val _searchQuery = MutableStateFlow("")
    private val _isAdminMode = MutableStateFlow(false)
    private val _showLyricsSheet = MutableStateFlow(false)

    private val _quizState = MutableStateFlow(QuizSessionState())
    val quizState: StateFlow<QuizSessionState> = _quizState.asStateFlow()

    val uiState: StateFlow<AppUiState> = combine(
        repository.allLessons,
        repository.allNotes,
        repository.allRecordings,
        repository.allQuestions,
        repository.allAnnouncements,
        repository.userPrefs,
        _searchQuery,
        _isAdminMode,
        _showLyricsSheet
    ) { values ->
        @Suppress("UNCHECKED_CAST")
        val lessons = values[0] as List<LessonEntity>
        @Suppress("UNCHECKED_CAST")
        val notes = values[1] as List<CustomNoteEntity>
        @Suppress("UNCHECKED_CAST")
        val recordings = values[2] as List<VoiceRecordingEntity>
        @Suppress("UNCHECKED_CAST")
        val questions = values[3] as List<QuizQuestionEntity>
        @Suppress("UNCHECKED_CAST")
        val announcements = values[4] as List<AnnouncementEntity>
        val prefs = values[5] as UserPrefs
        val query = values[6] as String
        val adminMode = values[7] as Boolean
        val showSheet = values[8] as Boolean

        val completedCount = lessons.count { it.isCompleted }
        val badges = BadgeEvaluator.evaluate(
            completedLessons = completedCount,
            streakDays = prefs.streakDays,
            quizzesPassed = prefs.quizzesPassed,
            recordingsCount = recordings.size,
            notesCount = notes.size
        )

        AppUiState(
            lessons = lessons,
            notes = notes,
            recordings = recordings,
            quizQuestions = questions,
            announcements = announcements,
            userPrefs = prefs,
            badges = badges,
            searchQuery = query,
            isAdminModeUnlocked = adminMode,
            showLyricsSheet = showSheet
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000L),
        initialValue = AppUiState()
    )

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            val epochDay = System.currentTimeMillis() / 86_400_000L
            repository.recordDailyStudy(epochDay)
        }
        ttsEngine.onLineSpokenCallback = { seconds ->
            viewModelScope.launch {
                val epochDay = System.currentTimeMillis() / 86_400_000L
                repository.addStudySeconds(seconds, epochDay)
            }
        }
        viewModelScope.launch {
            repository.userPrefs.collect { prefs ->
                ttsEngine.applyPreferences(
                    voiceName = prefs.selectedVoiceName,
                    rate = prefs.speechRate,
                    pitch = prefs.speechPitch,
                    volumeLevel = prefs.volumeLevel,
                    loudnessBoostEnabled = prefs.isLoudnessBoostEnabled
                )
            }
        }
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun openLyricsSheet() {
        _showLyricsSheet.value = true
    }

    fun closeLyricsSheet() {
        _showLyricsSheet.value = false
    }

    fun playLesson(lesson: LessonEntity, openPlayerSheet: Boolean = true) {
        val lines = lesson.lines()
        if (lines.isEmpty()) return
        ttsEngine.loadAndPlay(
            lessonId = lesson.id,
            subjectId = lesson.subjectId,
            title = lesson.title,
            subtitle = "${lesson.unitLabel} • ${lesson.category}",
            lines = lines,
            audioUrl = lesson.audioUrl,
            startIndex = 0,
            onLessonFinished = { finishedId ->
                viewModelScope.launch {
                    repository.setLessonCompleted(finishedId, true)
                }
            }
        )
        if (openPlayerSheet) {
            _showLyricsSheet.value = true
        }
        viewModelScope.launch {
            val epochDay = System.currentTimeMillis() / 86_400_000L
            repository.recordDailyStudy(epochDay)
        }
    }

    fun playCustomNote(note: CustomNoteEntity, openPlayerSheet: Boolean = true) {
        val lines = note.lines()
        if (lines.isEmpty()) return
        ttsEngine.loadAndPlay(
            lessonId = null,
            subjectId = "tamil",
            title = note.title,
            subtitle = "ஒட்டி & கேள் (Custom Audio Note)",
            lines = lines,
            startIndex = 0
        )
        if (openPlayerSheet) {
            _showLyricsSheet.value = true
        }
    }

    fun playPastedTextImmediately(title: String, rawText: String) {
        val cleanTitle = title.ifBlank { "எனது ஆடியோ குறிப்பு" }
        val lines = rawText
            .split(Regex("(?<=[.!?।\\n])\\s+|\\n+"))
            .map { it.trim() }
            .filter { it.isNotEmpty() }
        if (lines.isEmpty()) return
        ttsEngine.loadAndPlay(
            lessonId = null,
            subjectId = "tamil",
            title = cleanTitle,
            subtitle = "Paste & Listen • Instant Audio",
            lines = lines,
            startIndex = 0
        )
        _showLyricsSheet.value = true
    }

    fun toggleLessonCompleted(lessonId: Int, completed: Boolean) {
        viewModelScope.launch {
            repository.setLessonCompleted(lessonId, completed)
        }
    }

    fun toggleLessonBookmarked(lessonId: Int, bookmarked: Boolean) {
        viewModelScope.launch {
            repository.setLessonBookmarked(lessonId, bookmarked)
        }
    }

    fun setReadingFontScale(scale: Float) {
        viewModelScope.launch {
            repository.setReadingFontScale(scale)
        }
    }

    fun cycleRepeatMode() {
        ttsEngine.cycleRepeatMode()
    }

    fun saveCustomNote(title: String, content: String) {
        if (content.isBlank()) return
        viewModelScope.launch {
            repository.addCustomNote(
                title = title.ifBlank { "சுய குறிப்பு (${uiState.value.notes.size + 1})" },
                content = content.trim()
            )
        }
    }

    fun deleteCustomNote(id: Int) {
        viewModelScope.launch { repository.deleteCustomNote(id) }
    }

    fun saveVoiceRecording(title: String, subjectTag: String, filePath: String, durationSeconds: Int) {
        viewModelScope.launch {
            repository.addVoiceRecording(
                VoiceRecordingEntity(
                    title = title.ifBlank { "சூத்திரப் பதிவு" },
                    subjectTag = subjectTag,
                    filePath = filePath,
                    durationSeconds = durationSeconds
                )
            )
            recorderManager.clearPendingFile()
        }
    }

    fun deleteVoiceRecording(recording: VoiceRecordingEntity) {
        if (recorderState.value.playingRecordingId == recording.id) {
            recorderManager.stopPlayback()
        }
        recorderManager.deleteFile(recording.filePath)
        viewModelScope.launch {
            repository.deleteVoiceRecording(recording)
        }
    }

    // TTS Settings
    fun selectVoice(voiceName: String) {
        ttsEngine.selectVoice(voiceName)
        viewModelScope.launch { repository.setSelectedVoice(voiceName) }
    }

    fun setSpeechRate(rate: Float) {
        ttsEngine.setSpeechRate(rate)
        viewModelScope.launch { repository.setSpeechRate(rate) }
    }

    fun setSpeechPitch(pitch: Float) {
        ttsEngine.setSpeechPitch(pitch)
        viewModelScope.launch { repository.setSpeechPitch(pitch) }
    }

    fun setVolumeLevel(volume: Float) {
        ttsEngine.setVolumeLevel(volume)
        viewModelScope.launch { repository.setVolumeLevel(volume) }
    }

    fun setLoudnessBoost(enabled: Boolean) {
        ttsEngine.setLoudnessBoost(enabled)
        viewModelScope.launch { repository.setLoudnessBoost(enabled) }
    }

    fun setDeviceMediaVolumePercent(percent: Int) {
        ttsEngine.setDeviceMediaVolumePercent(percent)
    }

    // Quiz Actions
    fun setQuizSubjectFilter(subjectId: String) {
        _quizState.value = QuizSessionState(selectedSubjectFilter = subjectId)
    }

    fun selectQuizOption(optionIndex: Int, correctIndex: Int) {
        val current = _quizState.value
        if (current.selectedOptionIndex != null) return
        val isCorrect = optionIndex == correctIndex
        _quizState.update {
            it.copy(
                selectedOptionIndex = optionIndex,
                score = if (isCorrect) it.score + 1 else it.score,
                answeredCount = it.answeredCount + 1
            )
        }
    }

    fun nextQuizQuestion(totalInPool: Int) {
        val current = _quizState.value
        if (current.currentIndex + 1 < totalInPool) {
            _quizState.update {
                it.copy(
                    currentIndex = it.currentIndex + 1,
                    selectedOptionIndex = null
                )
            }
        } else {
            _quizState.update { it.copy(isFinished = true) }
            if (current.score >= (totalInPool / 2).coerceAtLeast(1)) {
                viewModelScope.launch { repository.incrementQuizzesPassed() }
            }
        }
    }

    fun restartQuiz() {
        val subject = _quizState.value.selectedSubjectFilter
        _quizState.value = QuizSessionState(selectedSubjectFilter = subject)
    }

    fun speakQuizText(text: String) {
        ttsEngine.speakSingleSnippet(text)
    }

    // Admin Mode Actions (PIN-Protected)
    fun verifyAdminPin(pin: String): Boolean {
        val expected = uiState.value.userPrefs.adminPin
        val ok = pin.trim() == expected
        if (ok) _isAdminMode.value = true
        return ok
    }

    fun lockAdminMode() {
        _isAdminMode.value = false
    }

    fun upsertAdminLesson(lesson: LessonEntity) {
        viewModelScope.launch { repository.upsertLesson(lesson) }
    }

    fun deleteAdminLesson(lessonId: Int) {
        viewModelScope.launch { repository.deleteLesson(lessonId) }
    }

    fun addAdminAnnouncement(title: String, message: String, dateLabel: String, isPinned: Boolean) {
        if (title.isBlank() || message.isBlank()) return
        viewModelScope.launch {
            repository.addAnnouncement(
                AnnouncementEntity(
                    title = title.trim(),
                    message = message.trim(),
                    dateLabel = dateLabel.ifBlank { "2026–2027 அறிவிப்பு" },
                    isPinned = isPinned
                )
            )
        }
    }

    fun deleteAdminAnnouncement(id: Int) {
        viewModelScope.launch { repository.deleteAnnouncement(id) }
    }

    fun addAdminQuizQuestion(question: QuizQuestionEntity) {
        viewModelScope.launch { repository.addQuizQuestion(question) }
    }

    fun deleteAdminQuizQuestion(id: Int) {
        viewModelScope.launch { repository.deleteQuizQuestion(id) }
    }

    fun updateCreatorProfile(
        name: String,
        bio: String,
        photoUri: String,
        phone: String,
        instagramUrl: String
    ) {
        viewModelScope.launch {
            repository.updateCreatorProfile(name, bio, photoUri, phone, instagramUrl)
        }
    }

    fun updateAdminPin(newPin: String) {
        if (newPin.length < 4) return
        viewModelScope.launch { repository.updateAdminPin(newPin) }
    }

    override fun onCleared() {
        super.onCleared()
        ttsEngine.release()
        recorderManager.release()
    }
}
