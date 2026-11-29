package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.LessonEntity
import com.example.data.model.SamacheerSubject
import com.example.ui.components.LessonRowCard
import com.example.ui.theme.PureWhite
import com.example.util.ExternalIntents

@Composable
fun SubjectDetailScreen(
    subject: SamacheerSubject,
    lessons: List<LessonEntity>,
    activeLessonId: Int?,
    isPlaying: Boolean,
    isAdminMode: Boolean,
    bottomPadding: PaddingValues,
    onBack: () -> Unit,
    onPlayLesson: (LessonEntity) -> Unit,
    onToggleComplete: (Int, Boolean) -> Unit,
    onToggleBookmark: (Int, Boolean) -> Unit,
    onAddLessonClick: () -> Unit,
    onEditLesson: (LessonEntity) -> Unit,
    onDeleteLesson: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val context = LocalContext.current
    var selectedCategory by remember(subject.id) { mutableStateOf(subject.categories.first()) }

    val subjectLessons = lessons.filter { it.subjectId == subject.id }
    val filteredLessons = if (selectedCategory == subject.categories.first()) {
        subjectLessons
    } else {
        subjectLessons.filter { it.category.equals(selectedCategory, ignoreCase = true) }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize()
        ) {
            // Top Subject Banner
            Surface(
                color = subject.containerColor,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier.testTag("subject_back_btn")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Back",
                                tint = subject.accentColor
                            )
                        }
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(PureWhite),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = subject.icon,
                                contentDescription = null,
                                tint = subject.accentColor
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${subject.tamilTitle} (${subject.englishTitle})",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = subject.accentColor
                            )
                            Text(
                                text = "${subjectLessons.count { it.isCompleted }}/${subjectLessons.size} பாடங்கள் முடிந்தது",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    if (subject.categories.size > 1) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            subject.categories.forEach { category ->
                                val selected = category == selectedCategory
                                FilterChip(
                                    selected = selected,
                                    onClick = { selectedCategory = category },
                                    label = { Text(category) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = subject.accentColor,
                                        selectedLabelColor = PureWhite
                                    )
                                )
                            }
                        }
                    } else {
                        Surface(
                            color = PureWhite.copy(alpha = 0.85f),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = subject.categories.firstOrNull().orEmpty(),
                                style = MaterialTheme.typography.labelMedium,
                                color = subject.accentColor,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                    }
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 14.dp,
                    bottom = bottomPadding.calculateBottomPadding() + 80.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredLessons, key = { it.id }) { lesson ->
                    LessonRowCard(
                        lesson = lesson,
                        isCurrentlyPlaying = isPlaying && activeLessonId == lesson.id,
                        isAdminMode = isAdminMode,
                        onPlayClick = { onPlayLesson(lesson) },
                        onToggleComplete = { onToggleComplete(lesson.id, !lesson.isCompleted) },
                        onToggleBookmark = { onToggleBookmark(lesson.id, !lesson.isBookmarked) },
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
        }

        if (isAdminMode) {
            FloatingActionButton(
                onClick = onAddLessonClick,
                containerColor = subject.accentColor,
                contentColor = PureWhite,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 20.dp, bottom = bottomPadding.calculateBottomPadding() + 18.dp)
                    .testTag("subject_admin_add_lesson_fab")
            ) {
                Icon(Icons.Rounded.Add, contentDescription = "Add new lesson")
            }
        }
    }
}
