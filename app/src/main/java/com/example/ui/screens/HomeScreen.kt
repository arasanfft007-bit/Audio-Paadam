package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.LessonEntity
import com.example.data.model.SamacheerSubject
import com.example.ui.components.CreatorProfileCard
import com.example.ui.components.DailyGoalAndExamCard
import com.example.ui.components.LessonRowCard
import com.example.ui.components.StreakBadgePill
import com.example.ui.components.SubjectCard
import com.example.ui.theme.IndigoContainer
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.OnIndigoContainer
import com.example.ui.theme.OutlineSubtle
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronSecondary
import com.example.ui.theme.WarmPaper
import com.example.ui.viewmodel.AppUiState
import com.example.util.ExternalIntents

@Composable
fun HomeScreen(
    uiState: AppUiState,
    activeLessonId: Int?,
    isPlaying: Boolean,
    bottomPadding: PaddingValues,
    onSearchQueryChange: (String) -> Unit,
    onSubjectClick: (SamacheerSubject) -> Unit,
    onPlayLesson: (LessonEntity) -> Unit,
    onToggleLessonComplete: (Int, Boolean) -> Unit,
    onToggleLessonBookmark: (Int, Boolean) -> Unit,
    onEditLesson: (LessonEntity) -> Unit,
    onDeleteLesson: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val totalLessons = uiState.lessons.size
    val completedLessons = uiState.lessons.count { it.isCompleted }

    val searchResults = if (uiState.searchQuery.isBlank()) {
        emptyList()
    } else {
        val q = uiState.searchQuery.trim().lowercase()
        uiState.lessons.filter {
            it.title.lowercase().contains(q) ||
                it.subtitle.lowercase().contains(q) ||
                it.category.lowercase().contains(q) ||
                it.unitLabel.lowercase().contains(q) ||
                it.contentText.lowercase().contains(q)
        }
    }

    val featuredLesson = uiState.lessons.firstOrNull { !it.isCompleted } ?: uiState.lessons.firstOrNull()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 12.dp,
                bottom = bottomPadding.calculateBottomPadding() + 20.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Top Brand Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Audio Paadam",
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = IndigoPrimary
                        )
                        Text(
                            text = "10-ஆம் வகுப்பு சமச்சீர் கல்வி • 2026–2027",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    StreakBadgePill(streakDays = uiState.userPrefs.streakDays)
                }
            }

            // Search Bar
            item {
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = onSearchQueryChange,
                    placeholder = {
                        Text(
                            "பாடம், திருக்குறள், சூத்திரம் தேடுங்கள்...",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Search,
                            contentDescription = "Search",
                            tint = IndigoPrimary
                        )
                    },
                    trailingIcon = {
                        if (uiState.searchQuery.isNotBlank()) {
                            IconButton(onClick = { onSearchQueryChange("") }) {
                                Icon(Icons.Rounded.Close, contentDescription = "Clear search")
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = WarmPaper,
                        unfocusedContainerColor = WarmPaper,
                        focusedBorderColor = IndigoPrimary,
                        unfocusedBorderColor = OutlineSubtle
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_search_input")
                )
            }

            if (uiState.searchQuery.isNotBlank()) {
                item {
                    Text(
                        text = "தேடல் முடிவுகள் (${searchResults.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
                if (searchResults.isEmpty()) {
                    item {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = WarmPaper),
                            border = BorderStroke(1.dp, OutlineSubtle)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(24.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Headphones,
                                    contentDescription = null,
                                    tint = IndigoPrimary,
                                    modifier = Modifier.size(36.dp)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = "பொருத்தமான பாடம் கிடைக்கவில்லை. வேறு வார்த்தையில் தேடவும்.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                } else {
                    items(searchResults, key = { it.id }) { lesson ->
                        LessonRowCard(
                            lesson = lesson,
                            isCurrentlyPlaying = isPlaying && activeLessonId == lesson.id,
                            isAdminMode = uiState.isAdminModeUnlocked,
                            onPlayClick = { onPlayLesson(lesson) },
                            onToggleComplete = { onToggleLessonComplete(lesson.id, !lesson.isCompleted) },
                            onToggleBookmark = { onToggleLessonBookmark(lesson.id, !lesson.isBookmarked) },
                            onShareWhatsApp = {
                                ExternalIntents.shareLessonOnWhatsApp(
                                    context,
                                    lesson.subjectId,
                                    lesson.title,
                                    lesson.unitLabel,
                                    lesson.lines()
                                )
                            },
                            onEditClick = { onEditLesson(lesson) },
                            onDeleteClick = { onDeleteLesson(lesson.id) }
                        )
                    }
                }
            } else {
                // Hero Banner Card
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = IndigoContainer),
                        border = BorderStroke(1.dp, IndigoPrimary.copy(alpha = 0.15f))
                    ) {
                        Box(modifier = Modifier.fillMaxWidth()) {
                            Image(
                                painter = painterResource(id = R.drawable.img_hero_study),
                                contentDescription = "10th Tamil Medium Study Banner",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(172.dp),
                                contentScale = ContentScale.Crop
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(172.dp)
                                    .background(
                                        Brush.horizontalGradient(
                                            colors = listOf(
                                                Color(0xF01E3A8A),
                                                Color(0xCC1D4ED8),
                                                Color(0x331D4ED8)
                                            )
                                        )
                                    )
                            )
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(18.dp),
                                verticalArrangement = Arrangement.SpaceBetween
                            ) {
                                Surface(
                                    color = PureWhite.copy(alpha = 0.2f),
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "ஆஃப்லைன் ஆடியோ கற்றல் • $completedLessons/$totalLessons முடிந்தது",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = PureWhite,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Text(
                                    text = "கேட்டுப் படி, தேர்வில் வெல்!",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = PureWhite,
                                    fontWeight = FontWeight.Bold
                                )

                                if (featuredLesson != null) {
                                    Text(
                                        text = "அடுத்து: ${featuredLesson.title}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = PureWhite.copy(alpha = 0.92f),
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Button(
                                        onClick = { onPlayLesson(featuredLesson) },
                                        shape = RoundedCornerShape(12.dp),
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = PureWhite,
                                            contentColor = OnIndigoContainer
                                        ),
                                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
                                        modifier = Modifier.testTag("hero_continue_btn")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.PlayArrow,
                                            contentDescription = null,
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("தொடர்ந்து கேட்கவும்", fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }

                // Daily Study Goal & 2027 Public Exam Countdown
                item {
                    DailyGoalAndExamCard(
                        dailyStudySeconds = uiState.userPrefs.dailyStudySeconds,
                        dailyGoalMinutes = uiState.userPrefs.dailyGoalMinutes
                    )
                }

                // Bookmarked Quick Revision Strip
                val bookmarked = uiState.lessons.filter { it.isBookmarked }
                if (bookmarked.isNotEmpty()) {
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Star,
                                    contentDescription = null,
                                    tint = SaffronSecondary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = "சேமித்த முக்கிய பாடங்கள் (${bookmarked.size})",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                items(bookmarked, key = { "bm_${it.id}" }) { lesson ->
                                    val subj = SamacheerSubject.fromId(lesson.subjectId)
                                    Card(
                                        onClick = { onPlayLesson(lesson) },
                                        modifier = Modifier.width(200.dp),
                                        shape = RoundedCornerShape(16.dp),
                                        colors = CardDefaults.cardColors(containerColor = subj.containerColor.copy(alpha = 0.65f)),
                                        border = BorderStroke(1.dp, subj.accentColor.copy(alpha = 0.3f))
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp)) {
                                            Text(
                                                text = "${subj.tamilTitle} • ${lesson.unitLabel}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = subj.accentColor,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = lesson.title,
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // Announcements
                if (uiState.announcements.isNotEmpty()) {
                    val topAnnouncement = uiState.announcements.first()
                    item {
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            color = SaffronContainer.copy(alpha = 0.65f),
                            border = BorderStroke(1.dp, SaffronSecondary.copy(alpha = 0.3f))
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.Top,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Campaign,
                                    contentDescription = "Announcement",
                                    tint = SaffronSecondary,
                                    modifier = Modifier.size(24.dp)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = topAnnouncement.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF78350F),
                                            modifier = Modifier.weight(1f)
                                        )
                                        Text(
                                            text = topAnnouncement.dateLabel,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = SaffronSecondary
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(
                                        text = topAnnouncement.message,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = Color(0xFF78350F)
                                    )
                                }
                            }
                        }
                    }
                }

                // 5 Core Subjects Section
                item {
                    Text(
                        text = "5 முக்கிய பாடங்கள் (2026–2027)",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }

                items(SamacheerSubject.entries, key = { it.id }) { subject ->
                    val subjectLessons = uiState.lessons.filter { it.subjectId == subject.id }
                    SubjectCard(
                        subject = subject,
                        totalLessons = subjectLessons.size,
                        completedLessons = subjectLessons.count { it.isCompleted },
                        onClick = { onSubjectClick(subject) }
                    )
                }

                // Study Badges Strip
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "சாதனைப் பதக்கங்கள் (Badges)",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            items(uiState.badges, key = { it.id }) { badge ->
                                Card(
                                    modifier = Modifier.width(156.dp),
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (badge.isUnlocked) SaffronContainer.copy(alpha = 0.55f) else WarmPaper
                                    ),
                                    border = BorderStroke(
                                        1.dp,
                                        if (badge.isUnlocked) SaffronSecondary.copy(alpha = 0.5f) else OutlineSubtle
                                    )
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            modifier = Modifier.fillMaxWidth()
                                        ) {
                                            Icon(
                                                imageVector = if (badge.isUnlocked) Icons.Rounded.EmojiEvents else Icons.Rounded.Lock,
                                                contentDescription = badge.titleEnglish,
                                                tint = if (badge.isUnlocked) SaffronSecondary else MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(22.dp)
                                            )
                                            Text(
                                                text = badge.progressText,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = if (badge.isUnlocked) SaffronSecondary else MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = badge.titleTamil,
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = badge.description,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Creator & Support Footer
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = "உருவாக்குநர் & மாணவர் உதவி மையம்",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        CreatorProfileCard(
                            userPrefs = uiState.userPrefs,
                            showEditButton = false
                        )
                    }
                }
            }
        }
    }
}
