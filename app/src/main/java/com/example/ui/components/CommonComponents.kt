package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.CameraAlt
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.EventAvailable
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarBorder
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.local.LessonEntity
import com.example.data.local.UserPrefs
import com.example.data.model.SamacheerSubject
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldTertiary
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.InstagramRose
import com.example.ui.theme.OutlineSubtle
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronSecondary
import com.example.ui.theme.WarmPaper
import com.example.ui.theme.WhatsAppGreen
import com.example.util.ExternalIntents

@Composable
fun StreakBadgePill(
    streakDays: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        color = SaffronContainer,
        shape = RoundedCornerShape(50),
        border = BorderStroke(1.dp, SaffronSecondary.copy(alpha = 0.25f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.LocalFireDepartment,
                contentDescription = "Study streak",
                tint = SaffronSecondary,
                modifier = Modifier.size(18.dp)
            )
            Text(
                text = "$streakDays நாள்",
                style = MaterialTheme.typography.labelMedium,
                color = Color(0xFF92400E),
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun DailyGoalAndExamCard(
    dailyStudySeconds: Int,
    dailyGoalMinutes: Int,
    modifier: Modifier = Modifier
) {
    val goalSeconds = (dailyGoalMinutes.coerceAtLeast(1)) * 60
    val progress = (dailyStudySeconds.toFloat() / goalSeconds.toFloat()).coerceIn(0f, 1f)
    val studiedMinutes = dailyStudySeconds / 60
    val goalReached = dailyStudySeconds >= goalSeconds

    val daysToExam = androidx.compose.runtime.remember {
        val today = java.util.Calendar.getInstance().apply {
            set(java.util.Calendar.HOUR_OF_DAY, 0)
            set(java.util.Calendar.MINUTE, 0)
            set(java.util.Calendar.SECOND, 0)
            set(java.util.Calendar.MILLISECOND, 0)
        }
        val examDate = java.util.Calendar.getInstance().apply {
            set(2027, java.util.Calendar.MARCH, 25, 0, 0, 0)
            set(java.util.Calendar.MILLISECOND, 0)
        }
        val diffMillis = (examDate.timeInMillis - today.timeInMillis).coerceAtLeast(0L)
        java.util.concurrent.TimeUnit.MILLISECONDS.toDays(diffMillis).toInt()
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("daily_goal_exam_card"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        border = BorderStroke(1.dp, OutlineSubtle),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        color = if (goalReached) EmeraldContainer else IndigoPrimary.copy(alpha = 0.1f),
                        shape = CircleShape,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Schedule,
                                contentDescription = null,
                                tint = if (goalReached) EmeraldTertiary else IndigoPrimary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                    Column {
                        Text(
                            text = "இன்றைய கற்றல் இலக்கு",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (goalReached) {
                                "$studiedMinutes / $dailyGoalMinutes நிமிடம் முடிந்தது!"
                            } else {
                                "$studiedMinutes / $dailyGoalMinutes நிமிடம் கேட்டது"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = if (goalReached) EmeraldTertiary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                Surface(
                    color = SaffronContainer,
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, SaffronSecondary.copy(alpha = 0.25f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.EventAvailable,
                            contentDescription = null,
                            tint = SaffronSecondary,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (daysToExam > 0) "SSLC 2027: $daysToExam நாள்" else "SSLC 2027 தேர்வு",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF92400E)
                        )
                    }
                }
            }

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(50)),
                color = if (goalReached) EmeraldTertiary else IndigoPrimary,
                trackColor = WarmPaper
            )
        }
    }
}

@Composable
fun SubjectCard(
    subject: SamacheerSubject,
    totalLessons: Int,
    completedLessons: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val progress = if (totalLessons > 0) completedLessons.toFloat() / totalLessons else 0f

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("subject_card_${subject.id}")
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        border = BorderStroke(1.dp, OutlineSubtle),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(52.dp)
                        .clip(RoundedCornerShape(16.dp))
                        .background(subject.containerColor),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = subject.icon,
                        contentDescription = subject.englishTitle,
                        tint = subject.accentColor,
                        modifier = Modifier.size(28.dp)
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = subject.tamilTitle,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontWeight = FontWeight.Bold
                        )
                        Surface(
                            color = subject.containerColor,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = subject.englishTitle,
                                style = MaterialTheme.typography.labelSmall,
                                color = subject.accentColor,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = subject.subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .weight(1f)
                        .height(7.dp)
                        .clip(RoundedCornerShape(50)),
                    color = subject.accentColor,
                    trackColor = subject.containerColor
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = "$completedLessons/$totalLessons பாடங்கள்",
                    style = MaterialTheme.typography.labelMedium,
                    color = subject.accentColor,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
fun LessonRowCard(
    lesson: LessonEntity,
    isCurrentlyPlaying: Boolean,
    isAdminMode: Boolean,
    onPlayClick: () -> Unit,
    onToggleComplete: () -> Unit,
    onToggleBookmark: () -> Unit,
    onShareWhatsApp: () -> Unit,
    onEditClick: (() -> Unit)? = null,
    onDeleteClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val subject = SamacheerSubject.fromId(lesson.subjectId)
    val borderColor = if (isCurrentlyPlaying) subject.accentColor else OutlineSubtle
    val containerColor = if (isCurrentlyPlaying) subject.containerColor.copy(alpha = 0.55f) else PureWhite

    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("lesson_card_${lesson.id}")
            .clickable(onClick = onPlayClick),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = BorderStroke(if (isCurrentlyPlaying) 1.5.dp else 1.dp, borderColor)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    color = subject.containerColor,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = lesson.unitLabel,
                        style = MaterialTheme.typography.labelSmall,
                        color = subject.accentColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Surface(
                    color = WarmPaper,
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, OutlineSubtle)
                ) {
                    Text(
                        text = lesson.category,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                if (lesson.isCustomAdmin) {
                    Surface(
                        color = IndigoPrimary.copy(alpha = 0.12f),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "2026–27 புதியது",
                            style = MaterialTheme.typography.labelSmall,
                            color = IndigoPrimary,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = "${lesson.durationMinutes} நிமி",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = lesson.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.Bold
            )
            if (lesson.subtitle.isNotBlank()) {
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = lesson.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onPlayClick,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = subject.accentColor),
                    modifier = Modifier
                        .height(42.dp)
                        .testTag("play_lesson_${lesson.id}")
                ) {
                    Icon(
                        imageVector = if (isCurrentlyPlaying) Icons.Rounded.GraphicEq else Icons.Rounded.PlayArrow,
                        contentDescription = "Play lesson",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isCurrentlyPlaying) "இயங்குகிறது" else "கேட்கவும்",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                IconButton(
                    onClick = onToggleComplete,
                    modifier = Modifier.testTag("complete_lesson_${lesson.id}")
                ) {
                    Icon(
                        imageVector = if (lesson.isCompleted) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                        contentDescription = if (lesson.isCompleted) "Completed" else "Mark completed",
                        tint = if (lesson.isCompleted) EmeraldTertiary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                IconButton(
                    onClick = onToggleBookmark,
                    modifier = Modifier.testTag("bookmark_lesson_${lesson.id}")
                ) {
                    Icon(
                        imageVector = if (lesson.isBookmarked) Icons.Rounded.Star else Icons.Rounded.StarBorder,
                        contentDescription = if (lesson.isBookmarked) "Bookmarked" else "Bookmark lesson",
                        tint = if (lesson.isBookmarked) SaffronSecondary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                IconButton(
                    onClick = onShareWhatsApp,
                    modifier = Modifier.testTag("share_lesson_${lesson.id}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = "Share lesson on WhatsApp",
                        tint = WhatsAppGreen
                    )
                }

                if (isAdminMode) {
                    Spacer(modifier = Modifier.weight(1f))
                    onEditClick?.let {
                        IconButton(onClick = it) {
                            Icon(
                                imageVector = Icons.Rounded.Edit,
                                contentDescription = "Edit lesson",
                                tint = IndigoPrimary
                            )
                        }
                    }
                    onDeleteClick?.let {
                        IconButton(onClick = it) {
                            Icon(
                                imageVector = Icons.Rounded.Delete,
                                contentDescription = "Delete lesson",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CreatorProfileCard(
    userPrefs: UserPrefs,
    showEditButton: Boolean = false,
    onEditProfileClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = WarmPaper),
        border = BorderStroke(1.dp, OutlineSubtle)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(68.dp)
                        .clip(CircleShape)
                        .border(2.dp, IndigoPrimary, CircleShape)
                ) {
                    if (userPrefs.ownerPhotoUri.isNotBlank()) {
                        AsyncImage(
                            model = userPrefs.ownerPhotoUri,
                            contentDescription = "Creator Photo",
                            modifier = Modifier.size(68.dp),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Image(
                            painter = painterResource(id = R.drawable.img_creator_avatar),
                            contentDescription = "Creator Avatar",
                            modifier = Modifier.size(68.dp),
                            contentScale = ContentScale.Crop
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = userPrefs.ownerName,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        Icon(
                            imageVector = Icons.Rounded.Verified,
                            contentDescription = "Verified Creator",
                            tint = IndigoPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Surface(
                        color = EmeraldContainer,
                        shape = RoundedCornerShape(50),
                        modifier = Modifier.padding(top = 4.dp)
                    ) {
                        Text(
                            text = "Verified Creator • Audio Paadam",
                            style = MaterialTheme.typography.labelSmall,
                            color = EmeraldTertiary,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }

                if (showEditButton && onEditProfileClick != null) {
                    FilledTonalIconButton(
                        onClick = onEditProfileClick,
                        modifier = Modifier.testTag("edit_creator_profile_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Edit,
                            contentDescription = "Edit Creator Profile"
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = userPrefs.ownerBio,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { ExternalIntents.dialSupportPhone(context, userPrefs.ownerPhone) },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("creator_call_btn"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = IndigoPrimary)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Call,
                        contentDescription = "Call support",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Call", style = MaterialTheme.typography.labelLarge)
                }

                Button(
                    onClick = { ExternalIntents.openWhatsAppSupport(context, userPrefs.ownerPhone) },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("creator_whatsapp_btn"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = WhatsAppGreen)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Chat,
                        contentDescription = "WhatsApp support",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("WhatsApp", style = MaterialTheme.typography.labelLarge)
                }

                OutlinedButton(
                    onClick = { ExternalIntents.openWebUrl(context, userPrefs.ownerInstagramUrl) },
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("creator_instagram_btn"),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, InstagramRose.copy(alpha = 0.5f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = InstagramRose)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CameraAlt,
                        contentDescription = "Instagram",
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                        contentDescription = null,
                        modifier = Modifier.size(14.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "உதவி எண்: ${userPrefs.ownerPhone} • சமச்சீர் கல்வி 2026–2027",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
