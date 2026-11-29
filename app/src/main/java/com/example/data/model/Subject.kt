package com.example.data.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Science
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.ui.theme.EnglishAccent
import com.example.ui.theme.EnglishContainer
import com.example.ui.theme.MathsAccent
import com.example.ui.theme.MathsContainer
import com.example.ui.theme.ScienceAccent
import com.example.ui.theme.ScienceContainer
import com.example.ui.theme.SocialAccent
import com.example.ui.theme.SocialContainer
import com.example.ui.theme.TamilAccent
import com.example.ui.theme.TamilContainer

enum class SamacheerSubject(
    val id: String,
    val tamilTitle: String,
    val englishTitle: String,
    val subtitle: String,
    val accentColor: Color,
    val containerColor: Color,
    val icon: ImageVector,
    val categories: List<String>
) {
    TAMIL(
        id = "tamil",
        tamilTitle = "தமிழ்",
        englishTitle = "Tamil",
        subtitle = "2026–2027 பாடத்திட்டம் • இயல் 1 முதல் 9 வரை (ஒரே வரிசைப் பிரிவு)",
        accentColor = TamilAccent,
        containerColor = TamilContainer,
        icon = Icons.Rounded.MenuBook,
        categories = listOf("இயல் 1 – 9 (அனைத்தும்)")
    ),
    ENGLISH(
        id = "english",
        tamilTitle = "ஆங்கிலம்",
        englishTitle = "English",
        subtitle = "2026–2027 Syllabus • Unit 1 to 7 (Order-wise Prose, Poem & Grammar)",
        accentColor = EnglishAccent,
        containerColor = EnglishContainer,
        icon = Icons.Rounded.AutoStories,
        categories = listOf("All (Unit 1–7)", "Prose & Poem", "Grammar")
    ),
    MATHS(
        id = "maths",
        tamilTitle = "கணிதம்",
        englishTitle = "Mathematics",
        subtitle = "8 இயல்கள் • அனைத்து முக்கிய சூத்திரங்கள் & தேற்றங்கள்",
        accentColor = MathsAccent,
        containerColor = MathsContainer,
        icon = Icons.Rounded.Calculate,
        categories = listOf("அனைத்தும்", "சூத்திரங்கள்", "தேற்றங்கள்")
    ),
    SCIENCE(
        id = "science",
        tamilTitle = "அறிவியல்",
        englishTitle = "Science",
        subtitle = "இயற்பியல், வேதியியல், உயிரியல் • விதிகள் & 2, 4, 7 மதிப்பெண் வினா-விடை",
        accentColor = ScienceAccent,
        containerColor = ScienceContainer,
        icon = Icons.Rounded.Science,
        categories = listOf("அனைத்தும்", "இயற்பியல்", "வேதியியல்", "உயிரியல்")
    ),
    SOCIAL(
        id = "social",
        tamilTitle = "சமூக அறிவியல்",
        englishTitle = "Social Science",
        subtitle = "வரலாறு, புவியியல், குடிமையியல், பொருளியல் • முக்கிய ஆண்டுகள் & குறிப்புகள்",
        accentColor = SocialAccent,
        containerColor = SocialContainer,
        icon = Icons.Rounded.Public,
        categories = listOf("அனைத்தும்", "வரலாறு", "புவியியல்", "குடிமையியல்", "பொருளியல்")
    );

    companion object {
        fun fromId(id: String): SamacheerSubject =
            entries.find { it.id == id } ?: TAMIL
    }
}
