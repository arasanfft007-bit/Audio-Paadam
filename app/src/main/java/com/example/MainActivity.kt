package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Mic
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.local.LessonEntity
import com.example.data.model.SamacheerSubject
import com.example.ui.components.AddAnnouncementDialog
import com.example.ui.components.AddEditLessonDialog
import com.example.ui.components.AddQuizQuestionDialog
import com.example.ui.components.AdminPinDialog
import com.example.ui.components.EditCreatorProfileDialog
import com.example.ui.components.LyricsPlayerSheet
import com.example.ui.components.MiniAudioPlayerBar
import com.example.ui.screens.CreatorAdminScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.StudioScreen
import com.example.ui.screens.SubjectDetailScreen
import com.example.ui.theme.AudioPaadamTheme
import com.example.ui.theme.IndigoContainer
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.PureWhite
import com.example.ui.viewmodel.MainViewModel

enum class TopTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME("home", "முகப்பு", Icons.Rounded.Home, Icons.Outlined.Home),
    STUDIO("studio", "ஸ்டுடியோ", Icons.Rounded.Mic, Icons.Outlined.Mic),
    QUIZ("quiz", "தேர்வு", Icons.Rounded.Quiz, Icons.Outlined.Quiz),
    CREATOR("creator", "உரிமையாளர்", Icons.Rounded.Person, Icons.Outlined.Person)
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AudioPaadamTheme {
                AudioPaadamApp()
            }
        }
    }
}

@Composable
fun AudioPaadamApp(
    viewModel: MainViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val playbackState by viewModel.playbackState.collectAsStateWithLifecycle()
    val recorderState by viewModel.recorderState.collectAsStateWithLifecycle()
    val quizState by viewModel.quizState.collectAsStateWithLifecycle()

    var currentTab by remember { mutableStateOf(TopTab.HOME) }
    var selectedSubject by remember { mutableStateOf<SamacheerSubject?>(null) }

    // Modal / Dialog states
    var showPinDialog by remember { mutableStateOf(false) }
    var editingLesson by remember { mutableStateOf<LessonEntity?>(null) }
    var showAddLessonDialog by remember { mutableStateOf(false) }
    var showAddAnnouncementDialog by remember { mutableStateOf(false) }
    var showAddQuizDialog by remember { mutableStateOf(false) }
    var showEditCreatorDialog by remember { mutableStateOf(false) }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWideScreen = maxWidth >= 680.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                Column {
                    MiniAudioPlayerBar(
                        playbackState = playbackState,
                        onOpenFullPlayer = { viewModel.openLyricsSheet() },
                        onTogglePlayPause = { viewModel.ttsEngine.togglePlayPause() },
                        onSkipBack = { viewModel.ttsEngine.skipBackward() },
                        onSkipForward = { viewModel.ttsEngine.skipForward() }
                    )
                    if (!isWideScreen) {
                        NavigationBar(
                            containerColor = PureWhite,
                            tonalElevation = 4.dp
                        ) {
                            TopTab.entries.forEach { tab ->
                                val isSelected = currentTab == tab && selectedSubject == null
                                NavigationBarItem(
                                    selected = currentTab == tab,
                                    onClick = {
                                        currentTab = tab
                                        if (tab != TopTab.HOME) selectedSubject = null
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (isSelected || currentTab == tab) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.label
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = tab.label,
                                            fontWeight = if (currentTab == tab) FontWeight.Bold else FontWeight.Normal
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = IndigoPrimary,
                                        selectedTextColor = IndigoPrimary,
                                        indicatorColor = IndigoContainer
                                    ),
                                    modifier = Modifier.testTag("nav_tab_${tab.route}")
                                )
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(modifier = Modifier.fillMaxSize()) {
                if (isWideScreen) {
                    NavigationRail(
                        containerColor = PureWhite,
                        modifier = Modifier.padding(top = innerPadding.calculateTopPadding())
                    ) {
                        TopTab.entries.forEach { tab ->
                            NavigationRailItem(
                                selected = currentTab == tab,
                                onClick = {
                                    currentTab = tab
                                    if (tab != TopTab.HOME) selectedSubject = null
                                },
                                icon = {
                                    Icon(
                                        imageVector = if (currentTab == tab) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) },
                                modifier = Modifier.testTag("rail_tab_${tab.route}")
                            )
                        }
                    }
                }

                val topOnlyPadding = androidx.compose.foundation.layout.PaddingValues(
                    top = innerPadding.calculateTopPadding(),
                    bottom = innerPadding.calculateBottomPadding()
                )

                val activeSubject = selectedSubject
                when {
                    currentTab == TopTab.HOME && activeSubject != null -> {
                        SubjectDetailScreen(
                            subject = activeSubject,
                            lessons = uiState.lessons,
                            activeLessonId = playbackState.lessonId,
                            isPlaying = playbackState.isPlaying,
                            isAdminMode = uiState.isAdminModeUnlocked,
                            bottomPadding = topOnlyPadding,
                            onBack = { selectedSubject = null },
                            onPlayLesson = { viewModel.playLesson(it) },
                            onToggleComplete = { id, done -> viewModel.toggleLessonCompleted(id, done) },
                            onToggleBookmark = { id, bm -> viewModel.toggleLessonBookmarked(id, bm) },
                            onAddLessonClick = {
                                editingLesson = LessonEntity(
                                    subjectId = activeSubject.id,
                                    category = activeSubject.categories.getOrElse(1) { "பொது" },
                                    unitLabel = "இயல் 1",
                                    title = "",
                                    subtitle = "",
                                    contentText = ""
                                )
                                showAddLessonDialog = true
                            },
                            onEditLesson = {
                                editingLesson = it
                                showAddLessonDialog = true
                            },
                            onDeleteLesson = { viewModel.deleteAdminLesson(it) },
                            modifier = Modifier.padding(top = innerPadding.calculateTopPadding())
                        )
                    }

                    currentTab == TopTab.HOME -> {
                        HomeScreen(
                            uiState = uiState,
                            activeLessonId = playbackState.lessonId,
                            isPlaying = playbackState.isPlaying,
                            bottomPadding = topOnlyPadding,
                            onSearchQueryChange = viewModel::updateSearchQuery,
                            onSubjectClick = { selectedSubject = it },
                            onPlayLesson = { viewModel.playLesson(it) },
                            onToggleLessonComplete = { id, done -> viewModel.toggleLessonCompleted(id, done) },
                            onToggleLessonBookmark = { id, bm -> viewModel.toggleLessonBookmarked(id, bm) },
                            onEditLesson = {
                                editingLesson = it
                                showAddLessonDialog = true
                            },
                            onDeleteLesson = { viewModel.deleteAdminLesson(it) },
                            modifier = Modifier.padding(top = innerPadding.calculateTopPadding())
                        )
                    }

                    currentTab == TopTab.STUDIO -> {
                        StudioScreen(
                            notes = uiState.notes,
                            recordings = uiState.recordings,
                            recorderState = recorderState,
                            bottomPadding = topOnlyPadding,
                            onPlayPastedText = viewModel::playPastedTextImmediately,
                            onSaveCustomNote = viewModel::saveCustomNote,
                            onPlaySavedNote = { viewModel.playCustomNote(it) },
                            onDeleteNote = viewModel::deleteCustomNote,
                            onStartRecording = { viewModel.recorderManager.startRecording() },
                            onStopRecording = { viewModel.recorderManager.stopRecording() },
                            onSaveRecording = viewModel::saveVoiceRecording,
                            onDiscardPendingRecording = { viewModel.recorderManager.clearPendingFile() },
                            onTogglePlayRecording = { id, path ->
                                viewModel.recorderManager.togglePlayRecording(id, path)
                            },
                            onDeleteRecording = viewModel::deleteVoiceRecording,
                            modifier = Modifier.padding(top = innerPadding.calculateTopPadding())
                        )
                    }

                    currentTab == TopTab.QUIZ -> {
                        QuizScreen(
                            allQuestions = uiState.quizQuestions,
                            quizState = quizState,
                            badges = uiState.badges,
                            bottomPadding = topOnlyPadding,
                            onSelectSubjectFilter = viewModel::setQuizSubjectFilter,
                            onSpeakText = viewModel::speakQuizText,
                            onSelectOption = viewModel::selectQuizOption,
                            onNextQuestion = viewModel::nextQuizQuestion,
                            onRestartQuiz = viewModel::restartQuiz,
                            modifier = Modifier.padding(top = innerPadding.calculateTopPadding())
                        )
                    }

                    currentTab == TopTab.CREATOR -> {
                        CreatorAdminScreen(
                            uiState = uiState,
                            playbackState = playbackState,
                            bottomPadding = topOnlyPadding,
                            onRequestUnlockAdmin = { showPinDialog = true },
                            onLockAdmin = viewModel::lockAdminMode,
                            onEditCreatorProfileClick = { showEditCreatorDialog = true },
                            onAddLessonClick = {
                                editingLesson = null
                                showAddLessonDialog = true
                            },
                            onEditLessonClick = {
                                editingLesson = it
                                showAddLessonDialog = true
                            },
                            onDeleteLesson = viewModel::deleteAdminLesson,
                            onAddAnnouncementClick = { showAddAnnouncementDialog = true },
                            onDeleteAnnouncement = viewModel::deleteAdminAnnouncement,
                            onAddQuizQuestionClick = { showAddQuizDialog = true },
                            onSelectVoice = viewModel::selectVoice,
                            onSelectRate = viewModel::setSpeechRate,
                            onSelectPitch = viewModel::setSpeechPitch,
                            onToggleLoudnessBoost = viewModel::setLoudnessBoost,
                            onSetMediaVolumePercent = viewModel::setDeviceMediaVolumePercent,
                            onTestVoice = {
                                viewModel.speakQuizText("வணக்கம்! S.Tamilarasan வழங்கும் Audio Paadam பத்தாம் வகுப்பு தமிழ் வழி ஆடியோ பாடங்களுக்கு வரவேற்கிறோம்.")
                            },
                            onChangeAdminPin = viewModel::updateAdminPin,
                            modifier = Modifier.padding(top = innerPadding.calculateTopPadding())
                        )
                    }
                }
            }
        }
    }

    // Full Synchronized Lyrics Player Modal Sheet
    if (uiState.showLyricsSheet && playbackState.lines.isNotEmpty()) {
        val activeLesson = uiState.lessons.find { it.id == playbackState.lessonId }
        LyricsPlayerSheet(
            playbackState = playbackState,
            isLessonCompleted = activeLesson?.isCompleted == true,
            isLessonBookmarked = activeLesson?.isBookmarked == true,
            readingFontScale = uiState.userPrefs.readingFontScale,
            onDismiss = { viewModel.closeLyricsSheet() },
            onTogglePlayPause = { viewModel.ttsEngine.togglePlayPause() },
            onSkipBack = { viewModel.ttsEngine.skipBackward() },
            onSkipForward = { viewModel.ttsEngine.skipForward() },
            onJumpToLine = { viewModel.ttsEngine.jumpToLine(it) },
            onSelectRate = viewModel::setSpeechRate,
            onSelectPitch = viewModel::setSpeechPitch,
            onSelectVoice = viewModel::selectVoice,
            onToggleLoudnessBoost = viewModel::setLoudnessBoost,
            onSetMediaVolumePercent = viewModel::setDeviceMediaVolumePercent,
            onCycleRepeatMode = viewModel::cycleRepeatMode,
            onSelectReadingFontScale = viewModel::setReadingFontScale,
            onSelectSleepTimer = { viewModel.ttsEngine.setSleepTimer(it) },
            onToggleComplete = {
                activeLesson?.let {
                    viewModel.toggleLessonCompleted(it.id, !it.isCompleted)
                }
            },
            onToggleBookmark = {
                activeLesson?.let {
                    viewModel.toggleLessonBookmarked(it.id, !it.isBookmarked)
                }
            }
        )
    }

    if (showPinDialog) {
        AdminPinDialog(
            onDismiss = { showPinDialog = false },
            onVerifyPin = viewModel::verifyAdminPin
        )
    }

    if (showAddLessonDialog) {
        AddEditLessonDialog(
            existingLesson = editingLesson?.takeIf { it.id != 0 || it.title.isNotBlank() }
                ?: editingLesson,
            onDismiss = {
                showAddLessonDialog = false
                editingLesson = null
            },
            onSave = { lesson ->
                viewModel.upsertAdminLesson(lesson)
            }
        )
    }

    if (showAddAnnouncementDialog) {
        AddAnnouncementDialog(
            onDismiss = { showAddAnnouncementDialog = false },
            onSave = viewModel::addAdminAnnouncement
        )
    }

    if (showAddQuizDialog) {
        AddQuizQuestionDialog(
            onDismiss = { showAddQuizDialog = false },
            onSave = viewModel::addAdminQuizQuestion
        )
    }

    if (showEditCreatorDialog) {
        EditCreatorProfileDialog(
            currentPrefs = uiState.userPrefs,
            onDismiss = { showEditCreatorDialog = false },
            onSave = viewModel::updateCreatorProfile
        )
    }
}
