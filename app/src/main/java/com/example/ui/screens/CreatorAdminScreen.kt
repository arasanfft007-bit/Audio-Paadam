package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Key
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.LockOpen
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.audio.AudioPlaybackState
import com.example.data.local.LessonEntity
import com.example.ui.components.CreatorProfileCard
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldTertiary
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.IndigoContainer
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.OutlineSubtle
import com.example.ui.theme.PureWhite
import com.example.ui.theme.WarmPaper
import com.example.ui.viewmodel.AppUiState

@Composable
fun CreatorAdminScreen(
    uiState: AppUiState,
    playbackState: AudioPlaybackState,
    bottomPadding: PaddingValues,
    onRequestUnlockAdmin: () -> Unit,
    onLockAdmin: () -> Unit,
    onEditCreatorProfileClick: () -> Unit,
    onAddLessonClick: () -> Unit,
    onEditLessonClick: (LessonEntity) -> Unit,
    onDeleteLesson: (Int) -> Unit,
    onAddAnnouncementClick: () -> Unit,
    onDeleteAnnouncement: (Int) -> Unit,
    onAddQuizQuestionClick: () -> Unit,
    onSelectVoice: (String) -> Unit,
    onSelectRate: (Float) -> Unit,
    onSelectPitch: (Float) -> Unit,
    onToggleLoudnessBoost: (Boolean) -> Unit,
    onSetMediaVolumePercent: (Int) -> Unit,
    onTestVoice: () -> Unit,
    onChangeAdminPin: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var showChangePinDialog by remember { mutableStateOf(false) }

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
                bottom = bottomPadding.calculateBottomPadding() + 24.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = "உரிமையாளர் & Admin கட்டுப்பாடு",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "உதவித் தொடர்பு, குரல் அமைப்புகள் மற்றும் No-Code பாடம் சேர்க்கை",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Creator & Owner Profile Card
            item {
                CreatorProfileCard(
                    userPrefs = uiState.userPrefs,
                    showEditButton = uiState.isAdminModeUnlocked,
                    onEditProfileClick = onEditCreatorProfileClick
                )
            }

            // Default Voice & Speed Settings
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, OutlineSubtle)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.RecordVoiceOver,
                                    contentDescription = null,
                                    tint = IndigoPrimary
                                )
                                Text(
                                    text = "தமிழ் & ஆங்கிலக் குரல் அமைப்பு",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            TextButton(onClick = onTestVoice) {
                                Text("குரலைச் சோதி")
                            }
                        }

                        if (playbackState.availableVoices.isNotEmpty()) {
                            Text("தெளிவான குரலைத் தேர்ந்தெடுக்கவும்:", style = MaterialTheme.typography.labelMedium)
                            Row(
                                modifier = Modifier.horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                playbackState.availableVoices.take(8).forEach { voice ->
                                    FilterChip(
                                        selected = voice.name == playbackState.selectedVoiceName,
                                        onClick = { onSelectVoice(voice.name) },
                                        label = { Text(voice.displayLabel) }
                                    )
                                }
                            }
                        }

                        Text(
                            text = "வேகம் (Playback Speed): ${playbackState.speechRate}x",
                            style = MaterialTheme.typography.labelMedium
                        )
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(0.75f, 0.95f, 1.0f, 1.25f, 1.5f).forEach { r ->
                                FilterChip(
                                    selected = kotlin.math.abs(playbackState.speechRate - r) < 0.04f,
                                    onClick = { onSelectRate(r) },
                                    label = { Text(if (r == 0.95f) "0.95x Clear" else "${r}x") }
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "அதிக ஒலி (Loudness Boost +9dB)",
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = "குரலைத் தெளிவாகவும் சத்தமாகவும் உயர்த்தும்",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Switch(
                                checked = playbackState.isLoudnessBoostEnabled,
                                onCheckedChange = onToggleLoudnessBoost
                            )
                        }

                        Text(
                            text = "ஒலி அளவு (Media Volume): ${playbackState.deviceMediaVolumePercent}%",
                            style = MaterialTheme.typography.labelMedium
                        )
                        Slider(
                            value = playbackState.deviceMediaVolumePercent.toFloat(),
                            onValueChange = { onSetMediaVolumePercent(it.toInt()) },
                            valueRange = 20f..100f
                        )

                        Text(
                            text = "குரல் சுருதி (Pitch): ${"%.2f".format(playbackState.speechPitch)}",
                            style = MaterialTheme.typography.labelMedium
                        )
                        Slider(
                            value = playbackState.speechPitch,
                            onValueChange = onSelectPitch,
                            valueRange = 0.75f..1.35f
                        )
                    }
                }
            }

            // No-Code Admin Mode Toggle Card
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (uiState.isAdminModeUnlocked) EmeraldContainer.copy(alpha = 0.45f) else WarmPaper
                    ),
                    border = BorderStroke(
                        1.dp,
                        if (uiState.isAdminModeUnlocked) EmeraldTertiary else OutlineSubtle
                    )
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
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(
                                    imageVector = if (uiState.isAdminModeUnlocked) Icons.Rounded.LockOpen else Icons.Rounded.Lock,
                                    contentDescription = null,
                                    tint = if (uiState.isAdminModeUnlocked) EmeraldTertiary else IndigoPrimary
                                )
                                Column {
                                    Text(
                                        text = "No-Code Admin Mode",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = if (uiState.isAdminModeUnlocked) "திறக்கப்பட்டுள்ளது — பாடங்கள் & சுயவிவரத்தைத் திருத்தலாம்"
                                        else "PIN மூலம் திறந்து 2026–2027 பாடங்களைச் சேர்க்கலாம்",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Switch(
                                checked = uiState.isAdminModeUnlocked,
                                onCheckedChange = { checked ->
                                    if (checked) onRequestUnlockAdmin() else onLockAdmin()
                                },
                                modifier = Modifier.testTag("admin_mode_switch")
                            )
                        }

                        if (uiState.isAdminModeUnlocked) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Button(
                                        onClick = onAddLessonClick,
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("admin_add_lesson_btn"),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Icon(Icons.Rounded.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("பாடம் சேர்")
                                    }
                                    Button(
                                        onClick = onAddAnnouncementClick,
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("admin_add_announcement_btn"),
                                        shape = RoundedCornerShape(12.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = EmeraldTertiary)
                                    ) {
                                        Icon(Icons.Rounded.Campaign, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("அறிவிப்பு")
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    OutlinedButton(
                                        onClick = onAddQuizQuestionClick,
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("admin_add_quiz_btn"),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Icon(Icons.Rounded.Quiz, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("1-Mark வினா")
                                    }
                                    OutlinedButton(
                                        onClick = onEditCreatorProfileClick,
                                        modifier = Modifier.weight(1f),
                                        shape = RoundedCornerShape(12.dp)
                                    ) {
                                        Icon(Icons.Rounded.Edit, contentDescription = null, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("சுயவிவரம்")
                                    }
                                }

                                OutlinedButton(
                                    onClick = { showChangePinDialog = true },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Icon(Icons.Rounded.Key, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Admin PIN மாற்று")
                                }
                            }
                        }
                    }
                }
            }

            if (uiState.isAdminModeUnlocked) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Rounded.AdminPanelSettings, contentDescription = null, tint = IndigoPrimary)
                        Text(
                            text = "அறிவிப்புகள் மேலாண்மை (${uiState.announcements.size})",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                items(uiState.announcements, key = { "ann_${it.id}" }) { ann ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = PureWhite,
                        border = BorderStroke(1.dp, OutlineSubtle)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(ann.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(ann.message, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            IconButton(onClick = { onDeleteAnnouncement(ann.id) }) {
                                Icon(Icons.Rounded.Delete, contentDescription = "Delete announcement", tint = ErrorRed)
                            }
                        }
                    }
                }

                val customLessons = uiState.lessons.filter { it.isCustomAdmin }
                item {
                    Text(
                        text = "நீங்கள் சேர்த்த 2026–2027 பாடங்கள் (${customLessons.size})",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                items(customLessons, key = { "custom_${it.id}" }) { lesson ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        color = IndigoContainer.copy(alpha = 0.25f),
                        border = BorderStroke(1.dp, OutlineSubtle)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(lesson.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("${lesson.unitLabel} • ${lesson.category}", style = MaterialTheme.typography.labelSmall)
                            }
                            IconButton(onClick = { onEditLessonClick(lesson) }) {
                                Icon(Icons.Rounded.Edit, contentDescription = "Edit", tint = IndigoPrimary)
                            }
                            IconButton(onClick = { onDeleteLesson(lesson.id) }) {
                                Icon(Icons.Rounded.Delete, contentDescription = "Delete", tint = ErrorRed)
                            }
                        }
                    }
                }
            }
        }
    }

    if (showChangePinDialog) {
        var newPin by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showChangePinDialog = false },
            title = { Text("புதிய Admin PIN அமைக்கவும்", style = MaterialTheme.typography.titleMedium) },
            text = {
                OutlinedTextField(
                    value = newPin,
                    onValueChange = { newPin = it.filter { ch -> ch.isDigit() }.take(6) },
                    label = { Text("குறைந்தது 4 இலக்கங்கள்") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newPin.length >= 4) {
                            onChangeAdminPin(newPin)
                            showChangePinDialog = false
                        }
                    },
                    enabled = newPin.length >= 4
                ) { Text("மாற்று") }
            },
            dismissButton = {
                TextButton(onClick = { showChangePinDialog = false }) { Text("ரத்து") }
            }
        )
    }
}
