package com.example.ui.components

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.data.local.LessonEntity
import com.example.data.local.QuizQuestionEntity
import com.example.data.local.UserPrefs
import com.example.data.model.SamacheerSubject

@Composable
fun AdminPinDialog(
    onDismiss: () -> Unit,
    onVerifyPin: (String) -> Boolean
) {
    var pinInput by remember { mutableStateOf("") }
    var isError by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Admin Mode PIN சரிபார்ப்பு", style = MaterialTheme.typography.titleMedium) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "புதிய 2026–2027 பாடங்கள், ஆடியோ இணைப்புகள் மற்றும் அறிவிப்புகளைச் சேர்க்க Admin PIN-ஐ உள்ளிடவும். (இயல்புநிலை PIN: 2026)",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                OutlinedTextField(
                    value = pinInput,
                    onValueChange = {
                        pinInput = it
                        isError = false
                    },
                    label = { Text("4-இலக்க PIN") },
                    singleLine = true,
                    isError = isError,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_pin_input")
                )
                if (isError) {
                    Text(
                        text = "தவறான PIN! மீண்டும் முயற்சிக்கவும்.",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (onVerifyPin(pinInput)) {
                        onDismiss()
                    } else {
                        isError = true
                    }
                },
                modifier = Modifier.testTag("admin_pin_submit")
            ) {
                Text("திறக்கவும்")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("ரத்து") }
        }
    )
}

@Composable
fun AddEditLessonDialog(
    existingLesson: LessonEntity?,
    onDismiss: () -> Unit,
    onSave: (LessonEntity) -> Unit
) {
    var selectedSubject by remember {
        mutableStateOf(SamacheerSubject.fromId(existingLesson?.subjectId ?: "tamil"))
    }
    var category by remember {
        mutableStateOf(existingLesson?.category ?: selectedSubject.categories.getOrElse(1) { "செய்யுள்" })
    }
    var unitLabel by remember { mutableStateOf(existingLesson?.unitLabel ?: "இயல் 1") }
    var title by remember { mutableStateOf(existingLesson?.title ?: "") }
    var subtitle by remember { mutableStateOf(existingLesson?.subtitle ?: "") }
    var contentText by remember { mutableStateOf(existingLesson?.contentText ?: "") }
    var audioUrl by remember { mutableStateOf(existingLesson?.audioUrl ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (existingLesson == null || existingLesson.id == 0) "புதிய 2026–2027 பாடம் சேர்" else "பாடத்தைத் திருத்து",
                style = MaterialTheme.typography.titleMedium
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("பாடப் பிரிவு (Subject):", style = MaterialTheme.typography.labelMedium)
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    SamacheerSubject.entries.forEach { subj ->
                        FilterChip(
                            selected = selectedSubject == subj,
                            onClick = {
                                selectedSubject = subj
                                category = subj.categories.getOrElse(1) { subj.categories.first() }
                            },
                            label = { Text(subj.tamilTitle) }
                        )
                    }
                }

                OutlinedTextField(
                    value = category,
                    onValueChange = { category = it },
                    label = { Text("வகை (செய்யுள் / Prose / சூத்திரங்கள்)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = unitLabel,
                    onValueChange = { unitLabel = it },
                    label = { Text("இயல் / அலகு (எ.கா: இயல் 1)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("பாடத்தின் தலைப்பு *") },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_lesson_title_input")
                )
                OutlinedTextField(
                    value = subtitle,
                    onValueChange = { subtitle = it },
                    label = { Text("துணைத் தலைப்பு / ஆசிரியர்") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = contentText,
                    onValueChange = { contentText = it },
                    label = { Text("ஆடியோ பாடம் வரிகள் (ஒவ்வொரு வரியும் புதிய வரியில்) *") },
                    minLines = 4,
                    maxLines = 8,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("admin_lesson_content_input")
                )
                OutlinedTextField(
                    value = audioUrl,
                    onValueChange = { audioUrl = it },
                    label = { Text("விருப்ப ஆடியோ இணைப்பு (Audio URL - Optional)") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (title.isNotBlank() && contentText.isNotBlank()) {
                        val lineCount = contentText.lines().count { it.isNotBlank() }.coerceAtLeast(1)
                        onSave(
                            LessonEntity(
                                id = existingLesson?.id ?: 0,
                                subjectId = selectedSubject.id,
                                category = category.ifBlank { "பொது" },
                                unitLabel = unitLabel.ifBlank { "இயல் 1" },
                                title = title.trim(),
                                subtitle = subtitle.trim(),
                                contentText = contentText.trim(),
                                audioUrl = audioUrl.trim(),
                                durationMinutes = (lineCount / 2).coerceIn(2, 15),
                                isTamilPrimary = selectedSubject != SamacheerSubject.ENGLISH,
                                isCompleted = existingLesson?.isCompleted ?: false,
                                isCustomAdmin = true
                            )
                        )
                        onDismiss()
                    }
                },
                enabled = title.isNotBlank() && contentText.isNotBlank(),
                modifier = Modifier.testTag("admin_save_lesson_btn")
            ) {
                Text("சேமி")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("ரத்து") }
        }
    )
}

@Composable
fun AddAnnouncementDialog(
    onDismiss: () -> Unit,
    onSave: (title: String, message: String, dateLabel: String, isPinned: Boolean) -> Unit
) {
    var title by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var dateLabel by remember { mutableStateOf("2026–2027 புதிய அறிவிப்பு") }
    var isPinned by remember { mutableStateOf(true) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("புதிய அறிவிப்பு வெளியிடு", style = MaterialTheme.typography.titleMedium) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("அறிவிப்பு தலைப்பு *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = message,
                    onValueChange = { message = it },
                    label = { Text("விளக்கம் *") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = dateLabel,
                    onValueChange = { dateLabel = it },
                    label = { Text("தேதி / குறிச்சொல்") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = isPinned, onCheckedChange = { isPinned = it })
                    Text("முகப்புப் பக்கத்தில் முதலில் காட்டு (Pin)", style = MaterialTheme.typography.bodyMedium)
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (title.isNotBlank() && message.isNotBlank()) {
                        onSave(title, message, dateLabel, isPinned)
                        onDismiss()
                    }
                },
                enabled = title.isNotBlank() && message.isNotBlank()
            ) {
                Text("வெளியிடு")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("ரத்து") } }
    )
}

@Composable
fun AddQuizQuestionDialog(
    onDismiss: () -> Unit,
    onSave: (QuizQuestionEntity) -> Unit
) {
    var selectedSubject by remember { mutableStateOf(SamacheerSubject.TAMIL) }
    var question by remember { mutableStateOf("") }
    var optionA by remember { mutableStateOf("") }
    var optionB by remember { mutableStateOf("") }
    var optionC by remember { mutableStateOf("") }
    var optionD by remember { mutableStateOf("") }
    var correctIndex by remember { mutableIntStateOf(0) }
    var explanation by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("புதிய 1-மதிப்பெண் வினா சேர்", style = MaterialTheme.typography.titleMedium) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    SamacheerSubject.entries.forEach { subj ->
                        FilterChip(
                            selected = selectedSubject == subj,
                            onClick = { selectedSubject = subj },
                            label = { Text(subj.tamilTitle) }
                        )
                    }
                }
                OutlinedTextField(
                    value = question,
                    onValueChange = { question = it },
                    label = { Text("கேள்வி *") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(value = optionA, onValueChange = { optionA = it }, label = { Text("விருப்பம் A *") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optionB, onValueChange = { optionB = it }, label = { Text("விருப்பம் B *") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optionC, onValueChange = { optionC = it }, label = { Text("விருப்பம் C *") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = optionD, onValueChange = { optionD = it }, label = { Text("விருப்பம் D *") }, modifier = Modifier.fillMaxWidth())

                Text("சரியான விடை:", style = MaterialTheme.typography.labelMedium)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("A", "B", "C", "D").forEachIndexed { idx, label ->
                        FilterChip(
                            selected = correctIndex == idx,
                            onClick = { correctIndex = idx },
                            label = { Text(label) }
                        )
                    }
                }
                OutlinedTextField(
                    value = explanation,
                    onValueChange = { explanation = it },
                    label = { Text("விளக்கம்") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (question.isNotBlank() && optionA.isNotBlank() && optionB.isNotBlank()) {
                        onSave(
                            QuizQuestionEntity(
                                subjectId = selectedSubject.id,
                                question = question.trim(),
                                optionA = optionA.trim(),
                                optionB = optionB.trim(),
                                optionC = optionC.ifBlank { "-" }.trim(),
                                optionD = optionD.ifBlank { "-" }.trim(),
                                correctIndex = correctIndex,
                                explanation = explanation.trim()
                            )
                        )
                        onDismiss()
                    }
                },
                enabled = question.isNotBlank() && optionA.isNotBlank() && optionB.isNotBlank()
            ) {
                Text("சேர்")
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("ரத்து") } }
    )
}

@Composable
fun EditCreatorProfileDialog(
    currentPrefs: UserPrefs,
    onDismiss: () -> Unit,
    onSave: (name: String, bio: String, photoUri: String, phone: String, instagramUrl: String) -> Unit
) {
    var name by remember { mutableStateOf(currentPrefs.ownerName) }
    var bio by remember { mutableStateOf(currentPrefs.ownerBio) }
    var photoUri by remember { mutableStateOf(currentPrefs.ownerPhotoUri) }
    var phone by remember { mutableStateOf(currentPrefs.ownerPhone) }
    var instagramUrl by remember { mutableStateOf(currentPrefs.ownerInstagramUrl) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri ->
            if (uri != null) {
                photoUri = uri.toString()
            }
        }
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("உரிமையாளர் சுயவிவரம் திருத்து", style = MaterialTheme.typography.titleMedium) },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        photoPickerLauncher.launch(
                            PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                        )
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (photoUri.isBlank()) "புகைப்படம் தேர்வு செய் (Photo Picker)" else "புதிய புகைப்படம் மாற்று")
                }

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("உரிமையாளர் பெயர்") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = bio,
                    onValueChange = { bio = it },
                    label = { Text("அறிமுகம் (Bio)") },
                    minLines = 3,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = phone,
                    onValueChange = { phone = it },
                    label = { Text("தொலைபேசி / WhatsApp எண்") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = instagramUrl,
                    onValueChange = { instagramUrl = it },
                    label = { Text("Instagram இணைப்பு") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSave(
                        name.ifBlank { currentPrefs.ownerName },
                        bio.ifBlank { currentPrefs.ownerBio },
                        photoUri,
                        phone.ifBlank { currentPrefs.ownerPhone },
                        instagramUrl.ifBlank { currentPrefs.ownerInstagramUrl }
                    )
                    onDismiss()
                }
            ) {
                Text("சேமி")
            }
        },
        dismissButton = {
            Spacer(modifier = Modifier.height(4.dp))
            TextButton(onClick = onDismiss) { Text("ரத்து") }
        }
    )
}
