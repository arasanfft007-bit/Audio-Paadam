package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lessons")
data class LessonEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subjectId: String,
    val category: String,
    val unitLabel: String,
    val title: String,
    val subtitle: String,
    val contentText: String,
    val audioUrl: String = "",
    val durationMinutes: Int = 4,
    val isTamilPrimary: Boolean = true,
    val isCompleted: Boolean = false,
    val isBookmarked: Boolean = false,
    val isCustomAdmin: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
) {
    fun lines(): List<String> = contentText
        .split("\n")
        .map { it.trim() }
        .filter { it.isNotEmpty() }
}

@Entity(tableName = "custom_notes")
data class CustomNoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val contentText: String,
    val createdAt: Long = System.currentTimeMillis()
) {
    fun lines(): List<String> = contentText
        .split(Regex("(?<=[.!?।\\n])\\s+|\\n+"))
        .map { it.trim() }
        .filter { it.isNotEmpty() }
}

@Entity(tableName = "voice_recordings")
data class VoiceRecordingEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val subjectTag: String,
    val filePath: String,
    val durationSeconds: Int,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_questions")
data class QuizQuestionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val subjectId: String,
    val question: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctIndex: Int,
    val explanation: String
)

@Entity(tableName = "announcements")
data class AnnouncementEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val message: String,
    val dateLabel: String,
    val isPinned: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)
