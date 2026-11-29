package com.example.data.model

data class StudyBadge(
    val id: String,
    val titleTamil: String,
    val titleEnglish: String,
    val description: String,
    val isUnlocked: Boolean,
    val progressText: String
)

object BadgeEvaluator {
    fun evaluate(
        completedLessons: Int,
        streakDays: Int,
        quizzesPassed: Int,
        recordingsCount: Int,
        notesCount: Int
    ): List<StudyBadge> = listOf(
        StudyBadge(
            id = "first_lesson",
            titleTamil = "தொடக்க வீரர்",
            titleEnglish = "First Lesson",
            description = "முதல் ஆடியோ பாடத்தை முழுமையாகக் கேட்டவர்",
            isUnlocked = completedLessons >= 1,
            progressText = "${completedLessons.coerceAtMost(1)}/1"
        ),
        StudyBadge(
            id = "five_lessons",
            titleTamil = "பாட சாதனையாளர்",
            titleEnglish = "5 Lessons Master",
            description = "5 பாடங்களை வெற்றிகரமாக முடித்தவர்",
            isUnlocked = completedLessons >= 5,
            progressText = "${completedLessons.coerceAtMost(5)}/5"
        ),
        StudyBadge(
            id = "streak_3",
            titleTamil = "தொடர் முயற்சி",
            titleEnglish = "3-Day Streak",
            description = "தொடர்ந்து 3 நாட்கள் ஆடியோ பாடம் படித்தவர்",
            isUnlocked = streakDays >= 3,
            progressText = "${streakDays.coerceAtMost(3)}/3 நாட்கள்"
        ),
        StudyBadge(
            id = "quiz_champ",
            titleTamil = "வினாடி வினா மன்னர்",
            titleEnglish = "Quiz Winner",
            description = "1-மதிப்பெண் ஆடியோ தேர்வில் வெற்றி பெற்றவர்",
            isUnlocked = quizzesPassed >= 1,
            progressText = "${quizzesPassed.coerceAtMost(1)}/1"
        ),
        StudyBadge(
            id = "formula_voice",
            titleTamil = "குரல் குறிப்பாளர்",
            titleEnglish = "Voice Recorder",
            description = "சொந்த சூத்திரத்தைக் குரல் பதிவு செய்தவர்",
            isUnlocked = recordingsCount >= 1 || notesCount >= 1,
            progressText = "${(recordingsCount + notesCount).coerceAtMost(1)}/1"
        ),
        StudyBadge(
            id = "centum_ready",
            titleTamil = "100/100 இலக்கு",
            titleEnglish = "Board Exam Ready",
            description = "15 பாடங்களை முடித்துத் தேர்வுக்குத் தயாரானவர்",
            isUnlocked = completedLessons >= 15,
            progressText = "${completedLessons.coerceAtMost(15)}/15"
        )
    )
}
