package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "audio_paadam_prefs")

data class UserPrefs(
    val selectedVoiceName: String = "",
    val speechRate: Float = 0.95f,
    val speechPitch: Float = 1.0f,
    val volumeLevel: Float = 1.0f,
    val isLoudnessBoostEnabled: Boolean = true,
    val readingFontScale: Float = 1.0f,
    val streakDays: Int = 1,
    val lastStudyEpochDay: Long = 0L,
    val dailyStudySeconds: Int = 0,
    val dailyGoalMinutes: Int = 15,
    val quizzesPassed: Int = 0,
    val ownerName: String = "S.Tamilarasan",
    val ownerBio: String = "தமிழ்நாடு அரசுப் பள்ளி 10-ஆம் வகுப்பு மாணவர்கள் எளிமையாகக் கேட்டுப் படித்து 100/100 மதிப்பெண் பெற S.Tamilarasan அவர்களால் உருவாக்கப்பட்ட 2026–2027 ஆடியோ கல்வித் தளம்.",
    val ownerPhotoUri: String = "",
    val ownerPhone: String = "8270890964",
    val ownerInstagramUrl: String = "https://www.instagram.com/tamilan_2025_14?evlk=ZnJjZmJ5OWgwdzdv",
    val adminPin: String = "2026",
    val seedVersion: Int = 0
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val SELECTED_VOICE = stringPreferencesKey("selected_voice_name")
        val SPEECH_RATE = floatPreferencesKey("speech_rate")
        val SPEECH_PITCH = floatPreferencesKey("speech_pitch")
        val VOLUME_LEVEL = floatPreferencesKey("volume_level")
        val LOUDNESS_BOOST = booleanPreferencesKey("loudness_boost_enabled")
        val READING_FONT_SCALE = floatPreferencesKey("reading_font_scale")
        val STREAK_DAYS = intPreferencesKey("streak_days")
        val LAST_STUDY_DAY = longPreferencesKey("last_study_epoch_day")
        val DAILY_STUDY_SECONDS = intPreferencesKey("daily_study_seconds")
        val DAILY_STUDY_DAY = longPreferencesKey("daily_study_day")
        val QUIZZES_PASSED = intPreferencesKey("quizzes_passed")
        val OWNER_NAME = stringPreferencesKey("owner_name")
        val OWNER_BIO = stringPreferencesKey("owner_bio")
        val OWNER_PHOTO_URI = stringPreferencesKey("owner_photo_uri")
        val OWNER_PHONE = stringPreferencesKey("owner_phone")
        val OWNER_INSTAGRAM = stringPreferencesKey("owner_instagram")
        val ADMIN_PIN = stringPreferencesKey("admin_pin")
        val SEED_VERSION = intPreferencesKey("seed_version")
    }

    val prefsFlow: Flow<UserPrefs> = context.dataStore.data.map { p ->
        val rawOwner = p[Keys.OWNER_NAME]
        val resolvedOwner = if (rawOwner.isNullOrBlank() || rawOwner == "தமிழன் (Audio Paadam Creator)") {
            "S.Tamilarasan"
        } else {
            rawOwner
        }
        val today = System.currentTimeMillis() / 86_400_000L
        val savedStudyDay = p[Keys.DAILY_STUDY_DAY] ?: today
        val dailySec = if (savedStudyDay == today) (p[Keys.DAILY_STUDY_SECONDS] ?: 0) else 0

        UserPrefs(
            selectedVoiceName = p[Keys.SELECTED_VOICE] ?: "",
            speechRate = p[Keys.SPEECH_RATE] ?: 0.95f,
            speechPitch = p[Keys.SPEECH_PITCH] ?: 1.0f,
            volumeLevel = p[Keys.VOLUME_LEVEL] ?: 1.0f,
            isLoudnessBoostEnabled = p[Keys.LOUDNESS_BOOST] ?: true,
            readingFontScale = p[Keys.READING_FONT_SCALE] ?: 1.0f,
            streakDays = p[Keys.STREAK_DAYS] ?: 1,
            lastStudyEpochDay = p[Keys.LAST_STUDY_DAY] ?: 0L,
            dailyStudySeconds = dailySec,
            dailyGoalMinutes = 15,
            quizzesPassed = p[Keys.QUIZZES_PASSED] ?: 0,
            ownerName = resolvedOwner,
            ownerBio = p[Keys.OWNER_BIO]
                ?: "தமிழ்நாடு அரசுப் பள்ளி 10-ஆம் வகுப்பு மாணவர்கள் எளிமையாகக் கேட்டுப் படித்து 100/100 மதிப்பெண் பெற S.Tamilarasan அவர்களால் உருவாக்கப்பட்ட 2026–2027 ஆடியோ கல்வித் தளம்.",
            ownerPhotoUri = p[Keys.OWNER_PHOTO_URI] ?: "",
            ownerPhone = p[Keys.OWNER_PHONE] ?: "8270890964",
            ownerInstagramUrl = p[Keys.OWNER_INSTAGRAM]
                ?: "https://www.instagram.com/tamilan_2025_14?evlk=ZnJjZmJ5OWgwdzdv",
            adminPin = p[Keys.ADMIN_PIN] ?: "2026",
            seedVersion = p[Keys.SEED_VERSION] ?: 0
        )
    }

    suspend fun setSelectedVoice(voiceName: String) {
        context.dataStore.edit { it[Keys.SELECTED_VOICE] = voiceName }
    }

    suspend fun setSpeechRate(rate: Float) {
        context.dataStore.edit { it[Keys.SPEECH_RATE] = rate.coerceIn(0.75f, 1.5f) }
    }

    suspend fun setSpeechPitch(pitch: Float) {
        context.dataStore.edit { it[Keys.SPEECH_PITCH] = pitch.coerceIn(0.75f, 1.35f) }
    }

    suspend fun setVolumeLevel(volume: Float) {
        context.dataStore.edit { it[Keys.VOLUME_LEVEL] = volume.coerceIn(0.3f, 1.0f) }
    }

    suspend fun setLoudnessBoost(enabled: Boolean) {
        context.dataStore.edit { it[Keys.LOUDNESS_BOOST] = enabled }
    }

    suspend fun setReadingFontScale(scale: Float) {
        context.dataStore.edit { it[Keys.READING_FONT_SCALE] = scale.coerceIn(0.85f, 1.35f) }
    }

    suspend fun setSeedVersion(version: Int) {
        context.dataStore.edit { it[Keys.SEED_VERSION] = version }
    }

    suspend fun addStudySeconds(seconds: Int, todayEpochDay: Long) {
        context.dataStore.edit { p ->
            val savedDay = p[Keys.DAILY_STUDY_DAY] ?: 0L
            val prev = if (savedDay == todayEpochDay) (p[Keys.DAILY_STUDY_SECONDS] ?: 0) else 0
            p[Keys.DAILY_STUDY_DAY] = todayEpochDay
            p[Keys.DAILY_STUDY_SECONDS] = prev + seconds
        }
    }

    suspend fun recordDailyStudy(todayEpochDay: Long) {
        context.dataStore.edit { p ->
            val lastDay = p[Keys.LAST_STUDY_DAY] ?: 0L
            val currentStreak = p[Keys.STREAK_DAYS] ?: 1
            when {
                lastDay == 0L -> {
                    p[Keys.STREAK_DAYS] = 1
                    p[Keys.LAST_STUDY_DAY] = todayEpochDay
                }
                todayEpochDay == lastDay + 1L -> {
                    p[Keys.STREAK_DAYS] = currentStreak + 1
                    p[Keys.LAST_STUDY_DAY] = todayEpochDay
                }
                todayEpochDay > lastDay + 1L -> {
                    p[Keys.STREAK_DAYS] = 1
                    p[Keys.LAST_STUDY_DAY] = todayEpochDay
                }
            }
        }
    }

    suspend fun incrementQuizzesPassed() {
        context.dataStore.edit { p ->
            p[Keys.QUIZZES_PASSED] = (p[Keys.QUIZZES_PASSED] ?: 0) + 1
        }
    }

    suspend fun updateCreatorProfile(
        name: String,
        bio: String,
        photoUri: String,
        phone: String,
        instagramUrl: String
    ) {
        context.dataStore.edit { p ->
            p[Keys.OWNER_NAME] = name
            p[Keys.OWNER_BIO] = bio
            p[Keys.OWNER_PHOTO_URI] = photoUri
            p[Keys.OWNER_PHONE] = phone
            p[Keys.OWNER_INSTAGRAM] = instagramUrl
        }
    }

    suspend fun updateAdminPin(newPin: String) {
        context.dataStore.edit { p ->
            p[Keys.ADMIN_PIN] = newPin
        }
    }
}
