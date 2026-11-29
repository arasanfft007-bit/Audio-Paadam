package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bedtime
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Forward10
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Repeat
import androidx.compose.material.icons.rounded.RepeatOne
import androidx.compose.material.icons.rounded.Replay10
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.StarBorder
import androidx.compose.material.icons.rounded.TextFields
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.audio.AudioPlaybackState
import com.example.audio.RepeatMode
import com.example.data.model.SamacheerSubject
import com.example.ui.theme.EmeraldTertiary
import com.example.ui.theme.OutlineSubtle
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SaffronSecondary
import com.example.ui.theme.WarmPaper
import com.example.ui.theme.WhatsAppGreen
import com.example.util.ExternalIntents

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LyricsPlayerSheet(
    playbackState: AudioPlaybackState,
    isLessonCompleted: Boolean,
    isLessonBookmarked: Boolean,
    readingFontScale: Float,
    onDismiss: () -> Unit,
    onTogglePlayPause: () -> Unit,
    onSkipBack: () -> Unit,
    onSkipForward: () -> Unit,
    onJumpToLine: (Int) -> Unit,
    onSelectRate: (Float) -> Unit,
    onSelectPitch: (Float) -> Unit,
    onSelectVoice: (String) -> Unit,
    onToggleLoudnessBoost: (Boolean) -> Unit,
    onSetMediaVolumePercent: (Int) -> Unit,
    onCycleRepeatMode: () -> Unit,
    onSelectReadingFontScale: (Float) -> Unit,
    onSelectSleepTimer: (Int) -> Unit,
    onToggleComplete: () -> Unit,
    onToggleBookmark: () -> Unit
) {
    val context = LocalContext.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val listState = rememberLazyListState()
    val subject = SamacheerSubject.fromId(playbackState.subjectId)

    var showVoicePicker by remember { mutableStateOf(false) }
    var showSleepPicker by remember { mutableStateOf(false) }

    LaunchedEffect(playbackState.currentLineIndex) {
        if (playbackState.lines.isNotEmpty()) {
            listState.animateScrollToItem(
                index = playbackState.currentLineIndex.coerceAtLeast(0),
                scrollOffset = -120
            )
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = PureWhite,
        dragHandle = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding()
                .padding(top = 12.dp)
        ) {
            // Top Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = subject.containerColor,
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = subject.tamilTitle,
                        style = MaterialTheme.typography.labelMedium,
                        color = subject.accentColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = playbackState.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = playbackState.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                if (playbackState.lessonId != null) {
                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier.testTag("player_bookmark_button")
                    ) {
                        Icon(
                            imageVector = if (isLessonBookmarked) Icons.Rounded.Star else Icons.Rounded.StarBorder,
                            contentDescription = "Bookmark lesson",
                            tint = if (isLessonBookmarked) SaffronSecondary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = onToggleComplete,
                        modifier = Modifier.testTag("player_complete_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = "Mark lesson complete",
                            tint = if (isLessonCompleted) EmeraldTertiary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                IconButton(
                    onClick = {
                        ExternalIntents.shareLessonOnWhatsApp(
                            context = context,
                            subjectId = playbackState.subjectId,
                            lessonTitle = playbackState.title,
                            unitLabel = playbackState.subtitle,
                            lines = playbackState.lines
                        )
                    },
                    modifier = Modifier.testTag("player_share_whatsapp")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = "Share on WhatsApp",
                        tint = WhatsAppGreen
                    )
                }

                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("close_player_sheet")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Close player"
                    )
                }
            }

            if (playbackState.audioUrl.isNotBlank()) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp)
                        .clickable { ExternalIntents.openWebUrl(context, playbackState.audioUrl) },
                    color = subject.containerColor,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                            contentDescription = "External Audio Link",
                            tint = subject.accentColor,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "கூடுதல் ஆடியோ இணைப்பைத் திறக்கவும்",
                            style = MaterialTheme.typography.labelMedium,
                            color = subject.accentColor
                        )
                    }
                }
            }

            // Synchronized Line-by-Line Lyrics View
            Surface(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                shape = RoundedCornerShape(22.dp),
                color = WarmPaper,
                border = BorderStroke(1.dp, OutlineSubtle)
            ) {
                LazyColumn(
                    state = listState,
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    itemsIndexed(playbackState.lines) { index, line ->
                        val isActive = index == playbackState.currentLineIndex
                        val bgColor by animateColorAsState(
                            targetValue = if (isActive) subject.containerColor else PureWhite,
                            label = "lineBg"
                        )
                        val borderColor by animateColorAsState(
                            targetValue = if (isActive) subject.accentColor else OutlineSubtle,
                            label = "lineBorder"
                        )

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("lyrics_line_$index")
                                .clickable { onJumpToLine(index) },
                            shape = RoundedCornerShape(14.dp),
                            color = bgColor,
                            border = BorderStroke(if (isActive) 1.5.dp else 1.dp, borderColor)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Text(
                                    text = "${index + 1}.",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isActive) subject.accentColor else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(top = 2.dp, end = 8.dp)
                                )
                                Text(
                                    text = line,
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        fontSize = ((if (isActive) 18f else 16f) * readingFontScale).sp,
                                        lineHeight = ((if (isActive) 28f else 25f) * readingFontScale).sp,
                                        fontWeight = if (isActive) FontWeight.SemiBold else FontWeight.Normal
                                    ),
                                    color = if (isActive) subject.accentColor else MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.weight(1f)
                                )
                                if (isActive && playbackState.isPlaying) {
                                    Icon(
                                        imageVector = Icons.Rounded.GraphicEq,
                                        contentDescription = "Speaking line",
                                        tint = subject.accentColor,
                                        modifier = Modifier
                                            .padding(start = 6.dp)
                                            .size(20.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Voice, Speed, Sleep Timer Chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilterChip(
                    selected = true,
                    onClick = { showVoicePicker = true },
                    label = {
                        val activeVoice = playbackState.availableVoices
                            .find { it.name == playbackState.selectedVoiceName }
                        Text(
                            text = activeVoice?.displayLabel?.substringBefore(" (") ?: "குரல் தேர்வு",
                            style = MaterialTheme.typography.labelMedium
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.RecordVoiceOver,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = subject.containerColor,
                        selectedLabelColor = subject.accentColor,
                        selectedLeadingIconColor = subject.accentColor
                    ),
                    modifier = Modifier.testTag("voice_picker_chip")
                )

                listOf(0.75f, 0.95f, 1.0f, 1.25f, 1.5f).forEach { rate ->
                    val selected = kotlin.math.abs(playbackState.speechRate - rate) < 0.04f
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectRate(rate) },
                        label = { Text(if (rate == 0.95f) "0.95x Clear" else "${rate}x") },
                        leadingIcon = if (selected) {
                            {
                                Icon(
                                    imageVector = Icons.Rounded.Speed,
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp)
                                )
                            }
                        } else null,
                        modifier = Modifier.testTag("speed_chip_${rate}")
                    )
                }

                FilterChip(
                    selected = playbackState.isLoudnessBoostEnabled,
                    onClick = { onToggleLoudnessBoost(!playbackState.isLoudnessBoostEnabled) },
                    label = {
                        Text(if (playbackState.isLoudnessBoostEnabled) "Boost ON (+9dB)" else "Boost OFF")
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = subject.containerColor,
                        selectedLabelColor = subject.accentColor,
                        selectedLeadingIconColor = subject.accentColor
                    ),
                    modifier = Modifier.testTag("sound_boost_chip")
                )

                FilterChip(
                    selected = playbackState.repeatMode != RepeatMode.NONE,
                    onClick = onCycleRepeatMode,
                    label = {
                        val txt = when (playbackState.repeatMode) {
                            RepeatMode.NONE -> "Repeat Off"
                            RepeatMode.REPEAT_LINE -> "வரி Loop"
                            RepeatMode.REPEAT_LESSON -> "பாடம் Loop"
                        }
                        Text(txt)
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = if (playbackState.repeatMode == RepeatMode.REPEAT_LINE) Icons.Rounded.RepeatOne else Icons.Rounded.Repeat,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = subject.containerColor,
                        selectedLabelColor = subject.accentColor,
                        selectedLeadingIconColor = subject.accentColor
                    ),
                    modifier = Modifier.testTag("repeat_mode_chip")
                )

                FilterChip(
                    selected = readingFontScale > 1.05f,
                    onClick = {
                        val nextScale = when {
                            readingFontScale < 1.05f -> 1.15f
                            readingFontScale < 1.25f -> 1.3f
                            else -> 1.0f
                        }
                        onSelectReadingFontScale(nextScale)
                    },
                    label = {
                        val sizeLabel = when {
                            readingFontScale >= 1.25f -> "எழுத்து A++"
                            readingFontScale >= 1.1f -> "எழுத்து A+"
                            else -> "எழுத்து A"
                        }
                        Text(sizeLabel)
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.TextFields,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                )

                FilterChip(
                    selected = playbackState.sleepTimerRemainingSeconds > 0,
                    onClick = { showSleepPicker = true },
                    label = {
                        val text = if (playbackState.sleepTimerRemainingSeconds > 0) {
                            val m = playbackState.sleepTimerRemainingSeconds / 60
                            val s = playbackState.sleepTimerRemainingSeconds % 60
                            "Sleep %d:%02d".format(m, s)
                        } else {
                            "Sleep Timer"
                        }
                        Text(text)
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Rounded.Bedtime,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    modifier = Modifier.testTag("sleep_timer_chip")
                )
            }

            // Media Volume Slider Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "ஒலி அளவு (Sound): ${playbackState.deviceMediaVolumePercent}%",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.width(155.dp)
                )
                Slider(
                    value = playbackState.deviceMediaVolumePercent.toFloat(),
                    onValueChange = { onSetMediaVolumePercent(it.toInt()) },
                    valueRange = 20f..100f,
                    colors = SliderDefaults.colors(
                        thumbColor = subject.accentColor,
                        activeTrackColor = subject.accentColor
                    ),
                    modifier = Modifier.weight(1f)
                )
            }

            // Pitch Slider Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "குரல் சுருதி (Pitch): ${"%.2f".format(playbackState.speechPitch)}",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.width(155.dp)
                )
                Slider(
                    value = playbackState.speechPitch,
                    onValueChange = onSelectPitch,
                    valueRange = 0.75f..1.35f,
                    colors = SliderDefaults.colors(
                        thumbColor = subject.accentColor,
                        activeTrackColor = subject.accentColor
                    ),
                    modifier = Modifier.weight(1f)
                )
            }

            // Main Transport Controls (-10s, Play/Pause, +10s)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 18.dp, top = 4.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onSkipBack,
                    modifier = Modifier
                        .size(54.dp)
                        .testTag("full_player_skip_back")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Replay10,
                        contentDescription = "Skip back 10s",
                        modifier = Modifier.size(32.dp),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }

                Spacer(modifier = Modifier.width(24.dp))

                Box(
                    modifier = Modifier
                        .size(68.dp)
                        .clip(CircleShape)
                        .background(subject.accentColor)
                        .testTag("full_player_play_pause")
                        .clickable(onClick = onTogglePlayPause),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (playbackState.isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = if (playbackState.isPlaying) "Pause" else "Play",
                        tint = PureWhite,
                        modifier = Modifier.size(36.dp)
                    )
                }

                Spacer(modifier = Modifier.width(24.dp))

                IconButton(
                    onClick = onSkipForward,
                    modifier = Modifier
                        .size(54.dp)
                        .testTag("full_player_skip_forward")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Forward10,
                        contentDescription = "Skip forward 10s",
                        modifier = Modifier.size(32.dp),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
    }

    if (showVoicePicker) {
        AlertDialog(
            onDismissRequest = { showVoicePicker = false },
            title = { Text("தமிழ் & ஆங்கிலக் குரல் தேர்வு", style = MaterialTheme.typography.titleMedium) },
            text = {
                if (playbackState.availableVoices.isEmpty()) {
                    Text(
                        "சாதனத்தின் இயல்புநிலை தமிழ் (ta-IN) மற்றும் ஆங்கிலக் குரல் பயன்படுத்தப்படுகிறது.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                } else {
                    LazyColumn(modifier = Modifier.height(280.dp)) {
                        itemsIndexed(playbackState.availableVoices) { _, voice ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onSelectVoice(voice.name)
                                        showVoicePicker = false
                                    }
                                    .padding(vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                RadioButton(
                                    selected = voice.name == playbackState.selectedVoiceName,
                                    onClick = {
                                        onSelectVoice(voice.name)
                                        showVoicePicker = false
                                    }
                                )
                                Column(modifier = Modifier.padding(start = 8.dp)) {
                                    Text(
                                        text = voice.displayLabel,
                                        style = MaterialTheme.typography.bodyMedium,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = if (voice.isNetworkVoice) "${voice.languageTag} • Online HD" else "${voice.languageTag} • Offline Ready",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showVoicePicker = false }) {
                    Text("சரி")
                }
            }
        )
    }

    if (showSleepPicker) {
        AlertDialog(
            onDismissRequest = { showSleepPicker = false },
            title = { Text("Sleep Timer (தூக்க நேரக்கணிப்பான்)", style = MaterialTheme.typography.titleMedium) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(0 to "Off (நிறுத்தவும்)", 5 to "5 நிமிடங்கள்", 10 to "10 நிமிடங்கள்", 15 to "15 நிமிடங்கள்", 30 to "30 நிமிடங்கள்").forEach { (mins, label) ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSelectSleepTimer(mins)
                                    showSleepPicker = false
                                },
                            shape = RoundedCornerShape(12.dp),
                            color = if (playbackState.sleepTimerMinutes == mins) subject.containerColor else WarmPaper,
                            border = BorderStroke(1.dp, OutlineSubtle)
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showSleepPicker = false }) {
                    Text("மூடு")
                }
            }
        )
    }
}
