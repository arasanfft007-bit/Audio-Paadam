package com.example.data.local

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class AudioPaadamRepository(
    private val database: AudioPaadamDatabase,
    private val preferences: UserPreferencesRepository
) {
    val allLessons: Flow<List<LessonEntity>> = database.lessonDao().getAllLessons()
    val allNotes: Flow<List<CustomNoteEntity>> = database.customNoteDao().getAllNotes()
    val allRecordings: Flow<List<VoiceRecordingEntity>> = database.voiceRecordingDao().getAllRecordings()
    val allQuestions: Flow<List<QuizQuestionEntity>> = database.quizQuestionDao().getAllQuestions()
    val allAnnouncements: Flow<List<AnnouncementEntity>> = database.announcementDao().getAllAnnouncements()
    val userPrefs: Flow<UserPrefs> = preferences.prefsFlow

    companion object {
        const val CURRENT_SYLLABUS_SEED_VERSION = 3
    }

    suspend fun ensureSeeded() {
        AudioPaadamDatabase.seedIfEmpty(database)
        val prefs = preferences.prefsFlow.first()
        if (prefs.seedVersion < CURRENT_SYLLABUS_SEED_VERSION) {
            database.lessonDao().deleteBundledLessons()
            database.lessonDao().insertAll(SamacheerSeedData.initialLessons())
            if (database.quizQuestionDao().getCount() <= 20) {
                database.quizQuestionDao().insertAll(SamacheerSeedData.initialQuizQuestions())
            }
            preferences.setSeedVersion(CURRENT_SYLLABUS_SEED_VERSION)
        }
    }

    suspend fun setLessonCompleted(lessonId: Int, completed: Boolean) =
        database.lessonDao().setLessonCompleted(lessonId, completed)

    suspend fun setLessonBookmarked(lessonId: Int, bookmarked: Boolean) =
        database.lessonDao().setLessonBookmarked(lessonId, bookmarked)

    suspend fun upsertLesson(lesson: LessonEntity) {
        if (lesson.id == 0) {
            database.lessonDao().insert(lesson)
        } else {
            database.lessonDao().update(lesson)
        }
    }

    suspend fun deleteLesson(lessonId: Int) = database.lessonDao().deleteById(lessonId)

    suspend fun addCustomNote(title: String, content: String) {
        database.customNoteDao().insert(CustomNoteEntity(title = title, contentText = content))
    }

    suspend fun deleteCustomNote(id: Int) = database.customNoteDao().deleteById(id)

    suspend fun addVoiceRecording(recording: VoiceRecordingEntity) =
        database.voiceRecordingDao().insert(recording)

    suspend fun deleteVoiceRecording(recording: VoiceRecordingEntity) =
        database.voiceRecordingDao().delete(recording)

    suspend fun addQuizQuestion(question: QuizQuestionEntity) =
        database.quizQuestionDao().insert(question)

    suspend fun deleteQuizQuestion(id: Int) = database.quizQuestionDao().deleteById(id)

    suspend fun addAnnouncement(announcement: AnnouncementEntity) =
        database.announcementDao().insert(announcement)

    suspend fun deleteAnnouncement(id: Int) = database.announcementDao().deleteById(id)

    suspend fun setSelectedVoice(voiceName: String) = preferences.setSelectedVoice(voiceName)
    suspend fun setSpeechRate(rate: Float) = preferences.setSpeechRate(rate)
    suspend fun setSpeechPitch(pitch: Float) = preferences.setSpeechPitch(pitch)
    suspend fun setVolumeLevel(volume: Float) = preferences.setVolumeLevel(volume)
    suspend fun setLoudnessBoost(enabled: Boolean) = preferences.setLoudnessBoost(enabled)
    suspend fun setReadingFontScale(scale: Float) = preferences.setReadingFontScale(scale)
    suspend fun addStudySeconds(seconds: Int, epochDay: Long) = preferences.addStudySeconds(seconds, epochDay)
    suspend fun recordDailyStudy(epochDay: Long) = preferences.recordDailyStudy(epochDay)
    suspend fun incrementQuizzesPassed() = preferences.incrementQuizzesPassed()

    suspend fun updateCreatorProfile(
        name: String,
        bio: String,
        photoUri: String,
        phone: String,
        instagramUrl: String
    ) = preferences.updateCreatorProfile(name, bio, photoUri, phone, instagramUrl)

    suspend fun updateAdminPin(newPin: String) = preferences.updateAdminPin(newPin)
}
