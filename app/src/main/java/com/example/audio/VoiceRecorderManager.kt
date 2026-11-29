package com.example.audio

import android.content.Context
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.os.Build
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File

data class VoiceRecorderState(
    val isRecording: Boolean = false,
    val recordingSeconds: Int = 0,
    val pendingFilePath: String? = null,
    val playingRecordingId: Int? = null,
    val errorMessage: String? = null
)

class VoiceRecorderManager(private val context: Context) {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main)
    private var recorder: MediaRecorder? = null
    private var player: MediaPlayer? = null
    private var timerJob: Job? = null
    private var currentRecordingFile: File? = null

    private val _state = MutableStateFlow(VoiceRecorderState())
    val state: StateFlow<VoiceRecorderState> = _state.asStateFlow()

    fun startRecording() {
        stopPlayback()
        try {
            val dir = File(context.filesDir, "recordings").apply { mkdirs() }
            val outputFile = File(dir, "formula_${System.currentTimeMillis()}.m4a")
            currentRecordingFile = outputFile

            val mr = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                MediaRecorder(context)
            } else {
                @Suppress("DEPRECATION")
                MediaRecorder()
            }

            mr.apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                setAudioEncodingBitRate(96000)
                setAudioSamplingRate(44100)
                setOutputFile(outputFile.absolutePath)
                prepare()
                start()
            }
            recorder = mr

            _state.update {
                it.copy(
                    isRecording = true,
                    recordingSeconds = 0,
                    pendingFilePath = null,
                    errorMessage = null
                )
            }

            timerJob?.cancel()
            timerJob = scope.launch {
                while (_state.value.isRecording) {
                    delay(1000L)
                    _state.update { it.copy(recordingSeconds = it.recordingSeconds + 1) }
                }
            }
        } catch (e: Exception) {
            _state.update {
                it.copy(
                    isRecording = false,
                    errorMessage = "குரல் பதிவைத் தொடங்க முடியவில்லை: ${e.localizedMessage ?: "Error"}"
                )
            }
        }
    }

    fun stopRecording(): Pair<String, Int>? {
        timerJob?.cancel()
        val duration = _state.value.recordingSeconds.coerceAtLeast(1)
        val filePath = currentRecordingFile?.absolutePath
        try {
            recorder?.apply {
                stop()
                release()
            }
        } catch (_: Exception) {
            // Ignore short stop exceptions
        } finally {
            recorder = null
        }

        _state.update {
            it.copy(
                isRecording = false,
                pendingFilePath = filePath
            )
        }
        return if (filePath != null && File(filePath).exists()) {
            filePath to duration
        } else {
            null
        }
    }

    fun clearPendingFile() {
        _state.update { it.copy(pendingFilePath = null, recordingSeconds = 0) }
    }

    fun togglePlayRecording(recordingId: Int, filePath: String) {
        if (_state.value.playingRecordingId == recordingId) {
            stopPlayback()
            return
        }
        stopPlayback()
        val file = File(filePath)
        if (!file.exists()) {
            _state.update { it.copy(errorMessage = "ஆடியோ கோப்பு கிடைக்கவில்லை.") }
            return
        }
        try {
            val mp = MediaPlayer().apply {
                setDataSource(filePath)
                prepare()
                setOnCompletionListener {
                    stopPlayback()
                }
                start()
            }
            player = mp
            _state.update { it.copy(playingRecordingId = recordingId, errorMessage = null) }
        } catch (e: Exception) {
            _state.update {
                it.copy(
                    playingRecordingId = null,
                    errorMessage = "இயக்க முடியவில்லை: ${e.localizedMessage ?: "Error"}"
                )
            }
        }
    }

    fun stopPlayback() {
        try {
            player?.apply {
                if (isPlaying) stop()
                release()
            }
        } catch (_: Exception) {
        } finally {
            player = null
            _state.update { it.copy(playingRecordingId = null) }
        }
    }

    fun deleteFile(filePath: String) {
        try {
            File(filePath).delete()
        } catch (_: Exception) {
        }
    }

    fun release() {
        timerJob?.cancel()
        try {
            recorder?.release()
        } catch (_: Exception) {
        }
        recorder = null
        stopPlayback()
    }
}
