package com.example.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface LessonDao {
    @Query("SELECT * FROM lessons ORDER BY subjectId, id ASC")
    fun getAllLessons(): Flow<List<LessonEntity>>

    @Query("SELECT COUNT(*) FROM lessons")
    suspend fun getLessonCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(lessons: List<LessonEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(lesson: LessonEntity): Long

    @Update
    suspend fun update(lesson: LessonEntity)

    @Query("UPDATE lessons SET isCompleted = :completed WHERE id = :lessonId")
    suspend fun setLessonCompleted(lessonId: Int, completed: Boolean)

    @Query("UPDATE lessons SET isBookmarked = :bookmarked WHERE id = :lessonId")
    suspend fun setLessonBookmarked(lessonId: Int, bookmarked: Boolean)

    @Query("DELETE FROM lessons WHERE id = :lessonId")
    suspend fun deleteById(lessonId: Int)

    @Query("DELETE FROM lessons WHERE isCustomAdmin = 0")
    suspend fun deleteBundledLessons()
}

@Dao
interface CustomNoteDao {
    @Query("SELECT * FROM custom_notes ORDER BY createdAt DESC")
    fun getAllNotes(): Flow<List<CustomNoteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(note: CustomNoteEntity): Long

    @Query("DELETE FROM custom_notes WHERE id = :id")
    suspend fun deleteById(id: Int)
}

@Dao
interface VoiceRecordingDao {
    @Query("SELECT * FROM voice_recordings ORDER BY createdAt DESC")
    fun getAllRecordings(): Flow<List<VoiceRecordingEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(recording: VoiceRecordingEntity): Long

    @Delete
    suspend fun delete(recording: VoiceRecordingEntity)
}

@Dao
interface QuizQuestionDao {
    @Query("SELECT * FROM quiz_questions ORDER BY id ASC")
    fun getAllQuestions(): Flow<List<QuizQuestionEntity>>

    @Query("SELECT COUNT(*) FROM quiz_questions")
    suspend fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(questions: List<QuizQuestionEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(question: QuizQuestionEntity): Long

    @Query("DELETE FROM quiz_questions WHERE id = :id")
    suspend fun deleteById(id: Int)
}

@Dao
interface AnnouncementDao {
    @Query("SELECT * FROM announcements ORDER BY isPinned DESC, createdAt DESC")
    fun getAllAnnouncements(): Flow<List<AnnouncementEntity>>

    @Query("SELECT COUNT(*) FROM announcements")
    suspend fun getCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<AnnouncementEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(announcement: AnnouncementEntity): Long

    @Query("DELETE FROM announcements WHERE id = :id")
    suspend fun deleteById(id: Int)
}
