package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.NoteAlt
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Stop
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
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.core.content.ContextCompat
import com.example.audio.VoiceRecorderState
import com.example.data.local.CustomNoteEntity
import com.example.data.local.VoiceRecordingEntity
import com.example.data.model.SamacheerSubject
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldTertiary
import com.example.ui.theme.ErrorContainerLight
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.IndigoContainer
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.OutlineSubtle
import com.example.ui.theme.PureWhite
import com.example.ui.theme.WarmPaper

@Composable
fun StudioScreen(
    notes: List<CustomNoteEntity>,
    recordings: List<VoiceRecordingEntity>,
    recorderState: VoiceRecorderState,
    bottomPadding: PaddingValues,
    onPlayPastedText: (title: String, text: String) -> Unit,
    onSaveCustomNote: (title: String, text: String) -> Unit,
    onPlaySavedNote: (CustomNoteEntity) -> Unit,
    onDeleteNote: (Int) -> Unit,
    onStartRecording: () -> Unit,
    onStopRecording: () -> Unit,
    onSaveRecording: (title: String, subjectTag: String, filePath: String, durationSeconds: Int) -> Unit,
    onDiscardPendingRecording: () -> Unit,
    onTogglePlayRecording: (Int, String) -> Unit,
    onDeleteRecording: (VoiceRecordingEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Paste & Listen, 1 = Voice Recorder

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 720.dp)
                .fillMaxSize()
                .padding(top = 12.dp)
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                Text(
                    text = "மாணவர் ஆடியோ ஸ்டுடியோ",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "குறிப்புகளை ஒட்டி ஆடியோவாகக் கேளுங்கள் அல்லது சூத்திரங்களைப் பதிவு செய்யுங்கள்",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(12.dp))

                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    SegmentedButton(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2),
                        icon = { Icon(Icons.Rounded.NoteAlt, contentDescription = null) },
                        modifier = Modifier.testTag("studio_tab_paste")
                    ) {
                        Text("ஒட்டி & கேள்")
                    }
                    SegmentedButton(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2),
                        icon = { Icon(Icons.Rounded.Mic, contentDescription = null) },
                        modifier = Modifier.testTag("studio_tab_recorder")
                    ) {
                        Text("குரல் பதிவு")
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (selectedTab == 0) {
                PasteAndListenTab(
                    notes = notes,
                    bottomPadding = bottomPadding,
                    onPlayPastedText = onPlayPastedText,
                    onSaveCustomNote = onSaveCustomNote,
                    onPlaySavedNote = onPlaySavedNote,
                    onDeleteNote = onDeleteNote
                )
            } else {
                VoiceRecorderTab(
                    recordings = recordings,
                    recorderState = recorderState,
                    bottomPadding = bottomPadding,
                    onStartRecording = onStartRecording,
                    onStopRecording = onStopRecording,
                    onSaveRecording = onSaveRecording,
                    onDiscardPendingRecording = onDiscardPendingRecording,
                    onTogglePlayRecording = onTogglePlayRecording,
                    onDeleteRecording = onDeleteRecording
                )
            }
        }
    }
}

@Composable
private fun PasteAndListenTab(
    notes: List<CustomNoteEntity>,
    bottomPadding: PaddingValues,
    onPlayPastedText: (String, String) -> Unit,
    onSaveCustomNote: (String, String) -> Unit,
    onPlaySavedNote: (CustomNoteEntity) -> Unit,
    onDeleteNote: (Int) -> Unit
) {
    var noteTitle by remember { mutableStateOf("") }
    var noteContent by remember { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = 4.dp,
            bottom = bottomPadding.calculateBottomPadding() + 20.dp
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = WarmPaper),
                border = BorderStroke(1.dp, OutlineSubtle)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Paste & Listen (குறிப்பு-ஆடியோ மாற்றி)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = IndigoPrimary
                    )
                    OutlinedTextField(
                        value = noteTitle,
                        onValueChange = { noteTitle = it },
                        label = { Text("தலைப்பு (எ.கா: அறிவியல் 4-மதிப்பெண் குறிப்பு)") },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("paste_note_title")
                    )
                    OutlinedTextField(
                        value = noteContent,
                        onValueChange = { noteContent = it },
                        label = { Text("தமிழ் அல்லது ஆங்கிலப் பாடக் குறிப்பை இங்கே ஒட்டவும்...") },
                        minLines = 4,
                        maxLines = 8,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("paste_note_content")
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = { onPlayPastedText(noteTitle, noteContent) },
                            enabled = noteContent.isNotBlank(),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("paste_listen_now_btn")
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("உடனே கேள்")
                        }
                        OutlinedButton(
                            onClick = {
                                onSaveCustomNote(noteTitle, noteContent)
                                noteTitle = ""
                                noteContent = ""
                            },
                            enabled = noteContent.isNotBlank(),
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("paste_save_btn")
                        ) {
                            Icon(Icons.Rounded.BookmarkAdd, contentDescription = null)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("சேமி")
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "சேமித்த ஆடியோ குறிப்புகள் (${notes.size})",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        if (notes.isEmpty()) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = WarmPaper,
                    border = BorderStroke(1.dp, OutlineSubtle)
                ) {
                    Text(
                        text = "நீங்கள் சேமிக்கும் தமிழ்/ஆங்கிலக் குறிப்புகள் இங்கே ஆஃப்லைனில் சேமிக்கப்படும்.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(18.dp)
                    )
                }
            }
        } else {
            items(notes, key = { it.id }) { note ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, OutlineSubtle)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = note.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = note.contentText,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        IconButton(onClick = { onPlaySavedNote(note) }) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = "Play note", tint = IndigoPrimary)
                        }
                        IconButton(onClick = { onDeleteNote(note.id) }) {
                            Icon(Icons.Rounded.Delete, contentDescription = "Delete note", tint = ErrorRed)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VoiceRecorderTab(
    recordings: List<VoiceRecordingEntity>,
    recorderState: VoiceRecorderState,
    bottomPadding: PaddingValues,
    onStartRecording: () -> Unit,
    onStopRecording: () -> Unit,
    onSaveRecording: (title: String, subjectTag: String, filePath: String, durationSeconds: Int) -> Unit,
    onDiscardPendingRecording: () -> Unit,
    onTogglePlayRecording: (Int, String) -> Unit,
    onDeleteRecording: (VoiceRecordingEntity) -> Unit
) {
    val context = LocalContext.current
    var permissionDeniedMsg by remember { mutableStateOf(false) }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { granted ->
            if (granted) {
                permissionDeniedMsg = false
                onStartRecording()
            } else {
                permissionDeniedMsg = true
            }
        }
    )

    var pendingTitle by remember { mutableStateOf("") }
    var pendingSubject by remember { mutableStateOf(SamacheerSubject.MATHS.tamilTitle) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(
            start = 16.dp,
            end = 16.dp,
            top = 4.dp,
            bottom = bottomPadding.calculateBottomPadding() + 20.dp
        ),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = WarmPaper),
                border = BorderStroke(1.dp, OutlineSubtle)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "சொந்த சூத்திரக் குரல் பதிவு",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "கணிதச் சூத்திரங்கள், திருக்குறள் மற்றும் விதிகளை உங்கள் குரலில் பதிவு செய்து திருப்புதல் செய்யுங்கள்",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    val mins = recorderState.recordingSeconds / 60
                    val secs = recorderState.recordingSeconds % 60
                    Text(
                        text = "%02d:%02d".format(mins, secs),
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold,
                        color = if (recorderState.isRecording) ErrorRed else IndigoPrimary
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Surface(
                        onClick = {
                            if (recorderState.isRecording) {
                                onStopRecording()
                            } else {
                                val hasPerm = ContextCompat.checkSelfPermission(
                                    context,
                                    Manifest.permission.RECORD_AUDIO
                                ) == PackageManager.PERMISSION_GRANTED
                                if (hasPerm) {
                                    permissionDeniedMsg = false
                                    onStartRecording()
                                } else {
                                    permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
                                }
                            }
                        },
                        shape = CircleShape,
                        color = if (recorderState.isRecording) ErrorRed else IndigoPrimary,
                        modifier = Modifier
                            .size(76.dp)
                            .testTag("voice_record_toggle_btn")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (recorderState.isRecording) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                contentDescription = if (recorderState.isRecording) "Stop recording" else "Start recording",
                                tint = PureWhite,
                                modifier = Modifier.size(34.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (recorderState.isRecording) "நிறுத்த அழுத்தவும்" else "பதிவு செய்ய அழுத்தவும்",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (recorderState.isRecording) ErrorRed else IndigoPrimary
                    )

                    if (permissionDeniedMsg) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            color = ErrorContainerLight,
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = "குரல் பதிவு செய்ய Microphone அனுமதி தேவை. Settings-ல் அனுமதி வழங்கவும்.",
                                style = MaterialTheme.typography.labelSmall,
                                color = ErrorRed,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }

                    recorderState.errorMessage?.let { err ->
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(err, color = ErrorRed, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
        }

        // Pending Save Card after stopping recording
        val pendingPath = recorderState.pendingFilePath
        if (pendingPath != null && !recorderState.isRecording) {
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = EmeraldContainer.copy(alpha = 0.5f)),
                    border = BorderStroke(1.dp, EmeraldTertiary.copy(alpha = 0.4f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "புதிய குரல் பதிவைச் சேமிக்கவும் (${recorderState.recordingSeconds} விநாடிகள்)",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = EmeraldTertiary
                        )
                        OutlinedTextField(
                            value = pendingTitle,
                            onValueChange = { pendingTitle = it },
                            label = { Text("தலைப்பு (எ.கா: அளவியல் சூத்திரம்)") },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("recording_title_input")
                        )
                        Row(
                            modifier = Modifier.horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            SamacheerSubject.entries.forEach { subj ->
                                FilterChip(
                                    selected = pendingSubject == subj.tamilTitle,
                                    onClick = { pendingSubject = subj.tamilTitle },
                                    label = { Text(subj.tamilTitle) }
                                )
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = {
                                    onSaveRecording(
                                        pendingTitle,
                                        pendingSubject,
                                        pendingPath,
                                        recorderState.recordingSeconds.coerceAtLeast(1)
                                    )
                                    pendingTitle = ""
                                },
                                colors = ButtonDefaults.buttonColors(containerColor = EmeraldTertiary),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("save_recording_btn")
                            ) {
                                Text("சேமி")
                            }
                            OutlinedButton(onClick = onDiscardPendingRecording) {
                                Text("நீக்கு")
                            }
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = "சேமித்த குரல் பதிவுகள் (${recordings.size})",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        if (recordings.isEmpty()) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = WarmPaper,
                    border = BorderStroke(1.dp, OutlineSubtle)
                ) {
                    Text(
                        text = "இதுவரை குரல் பதிவுகள் இல்லை. மேலே உள்ள மைக் பட்டனை அழுத்தி உங்கள் முதல் சூத்திரத்தைப் பதிவு செய்யுங்கள்!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(18.dp)
                    )
                }
            }
        } else {
            items(recordings, key = { it.id }) { rec ->
                val isPlayingThis = recorderState.playingRecordingId == rec.id
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, if (isPlayingThis) IndigoPrimary else OutlineSubtle)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                                .background(IndigoContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (isPlayingThis) Icons.Rounded.GraphicEq else Icons.Rounded.Mic,
                                contentDescription = null,
                                tint = IndigoPrimary
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = rec.title,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${rec.subjectTag} • ${rec.durationSeconds} விநாடிகள்",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = { onTogglePlayRecording(rec.id, rec.filePath) }) {
                            Icon(
                                imageVector = if (isPlayingThis) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                contentDescription = "Play recording",
                                tint = IndigoPrimary
                            )
                        }
                        IconButton(onClick = { onDeleteRecording(rec) }) {
                            Icon(
                                imageVector = Icons.Rounded.Delete,
                                contentDescription = "Delete recording",
                                tint = ErrorRed
                            )
                        }
                    }
                }
            }
        }
    }
}
