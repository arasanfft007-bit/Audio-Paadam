package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        LessonEntity::class,
        CustomNoteEntity::class,
        VoiceRecordingEntity::class,
        QuizQuestionEntity::class,
        AnnouncementEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AudioPaadamDatabase : RoomDatabase() {
    abstract fun lessonDao(): LessonDao
    abstract fun customNoteDao(): CustomNoteDao
    abstract fun voiceRecordingDao(): VoiceRecordingDao
    abstract fun quizQuestionDao(): QuizQuestionDao
    abstract fun announcementDao(): AnnouncementDao

    companion object {
        @Volatile
        private var INSTANCE: AudioPaadamDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE lessons ADD COLUMN isBookmarked INTEGER NOT NULL DEFAULT 0")
            }
        }

        fun getInstance(context: Context): AudioPaadamDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AudioPaadamDatabase::class.java,
                    "audio_paadam_2026_db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            CoroutineScope(Dispatchers.IO).launch {
                                val database = getInstance(context)
                                seedIfEmpty(database)
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }

        suspend fun seedIfEmpty(database: AudioPaadamDatabase) {
            if (database.lessonDao().getLessonCount() == 0) {
                database.lessonDao().insertAll(SamacheerSeedData.initialLessons())
            }
            if (database.quizQuestionDao().getCount() == 0) {
                database.quizQuestionDao().insertAll(SamacheerSeedData.initialQuizQuestions())
            }
            if (database.announcementDao().getCount() == 0) {
                database.announcementDao().insertAll(SamacheerSeedData.initialAnnouncements())
            }
        }
    }
}
