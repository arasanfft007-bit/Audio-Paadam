package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.local.QuizQuestionEntity
import com.example.data.model.SamacheerSubject
import com.example.data.model.StudyBadge
import com.example.ui.theme.EmeraldContainer
import com.example.ui.theme.EmeraldTertiary
import com.example.ui.theme.ErrorContainerLight
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.IndigoContainer
import com.example.ui.theme.IndigoPrimary
import com.example.ui.theme.OutlineSubtle
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SaffronContainer
import com.example.ui.theme.SaffronSecondary
import com.example.ui.theme.WarmPaper
import com.example.ui.viewmodel.QuizSessionState

@Composable
fun QuizScreen(
    allQuestions: List<QuizQuestionEntity>,
    quizState: QuizSessionState,
    badges: List<StudyBadge>,
    bottomPadding: PaddingValues,
    onSelectSubjectFilter: (String) -> Unit,
    onSpeakText: (String) -> Unit,
    onSelectOption: (Int, Int) -> Unit,
    onNextQuestion: (Int) -> Unit,
    onRestartQuiz: () -> Unit,
    modifier: Modifier = Modifier
) {
    val pool = if (quizState.selectedSubjectFilter == "all") {
        allQuestions
    } else {
        allQuestions.filter { it.subjectId == quizState.selectedSubjectFilter }
    }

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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(
                    text = "1-மதிப்பெண் ஆடியோ தேர்வு",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "கேள்வியைக் காதால் கேட்டுச் சரியான விடையைத் தேர்ந்தெடுக்கவும்",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Subject Filter Chips
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = quizState.selectedSubjectFilter == "all",
                        onClick = { onSelectSubjectFilter("all") },
                        label = { Text("அனைத்தும் (${allQuestions.size})") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = IndigoPrimary,
                            selectedLabelColor = PureWhite
                        )
                    )
                    SamacheerSubject.entries.forEach { subj ->
                        val count = allQuestions.count { it.subjectId == subj.id }
                        FilterChip(
                            selected = quizState.selectedSubjectFilter == subj.id,
                            onClick = { onSelectSubjectFilter(subj.id) },
                            label = { Text("${subj.tamilTitle} ($count)") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = subj.accentColor,
                                selectedLabelColor = PureWhite
                            )
                        )
                    }
                }
            }

            if (pool.isEmpty()) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = WarmPaper),
                        border = BorderStroke(1.dp, OutlineSubtle)
                    ) {
                        Text(
                            text = "இந்தப் பாடத்தில் இன்னும் வினாக்கள் இல்லை.",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(20.dp)
                        )
                    }
                }
            } else if (quizState.isFinished) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = SaffronContainer.copy(alpha = 0.55f)),
                        border = BorderStroke(1.dp, SaffronSecondary.copy(alpha = 0.4f))
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.EmojiEvents,
                                contentDescription = "Quiz complete",
                                tint = SaffronSecondary,
                                modifier = Modifier.size(56.dp)
                            )
                            Text(
                                text = "தேர்வு முடிந்தது!",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "உங்கள் மதிப்பெண்: ${quizState.score} / ${pool.size}",
                                style = MaterialTheme.typography.titleLarge,
                                color = IndigoPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Button(
                                onClick = onRestartQuiz,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("quiz_restart_btn")
                            ) {
                                Icon(Icons.Rounded.Refresh, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("மீண்டும் எழுதவும்")
                            }
                        }
                    }
                }
            } else {
                val q = pool[quizState.currentIndex.coerceIn(0, pool.lastIndex)]
                val subject = SamacheerSubject.fromId(q.subjectId)
                val options = listOf(q.optionA, q.optionB, q.optionC, q.optionD)
                val isAnswered = quizState.selectedOptionIndex != null

                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "கேள்வி ${quizState.currentIndex + 1} / ${pool.size}",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = subject.accentColor
                            )
                            Text(
                                text = "மதிப்பெண்: ${quizState.score}",
                                style = MaterialTheme.typography.labelLarge,
                                fontWeight = FontWeight.Bold,
                                color = EmeraldTertiary
                            )
                        }

                        LinearProgressIndicator(
                            progress = { (quizState.currentIndex + 1).toFloat() / pool.size },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(50)),
                            color = subject.accentColor,
                            trackColor = subject.containerColor
                        )

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = PureWhite),
                            border = BorderStroke(1.dp, OutlineSubtle)
                        ) {
                            Column(
                                modifier = Modifier.padding(18.dp),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        color = subject.containerColor,
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = subject.tamilTitle,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = subject.accentColor,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }

                                    FilledTonalButton(
                                        onClick = {
                                            val spoken = "${q.question}. விருப்பங்கள்: A. ${q.optionA}. B. ${q.optionB}. C. ${q.optionC}. D. ${q.optionD}"
                                            onSpeakText(spoken)
                                        },
                                        modifier = Modifier.testTag("quiz_listen_btn")
                                    ) {
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                            contentDescription = "Listen question",
                                            modifier = Modifier.size(18.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text("கேள்வியைக் கேள்")
                                    }
                                }

                                Text(
                                    text = q.question,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )

                                options.forEachIndexed { idx, optText ->
                                    val isSelected = quizState.selectedOptionIndex == idx
                                    val isCorrect = q.correctIndex == idx

                                    val cardColor = when {
                                        !isAnswered -> WarmPaper
                                        isCorrect -> EmeraldContainer
                                        isSelected -> ErrorContainerLight
                                        else -> WarmPaper
                                    }
                                    val borderColor = when {
                                        !isAnswered -> OutlineSubtle
                                        isCorrect -> EmeraldTertiary
                                        isSelected -> ErrorRed
                                        else -> OutlineSubtle
                                    }

                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("quiz_option_$idx")
                                            .clickable(enabled = !isAnswered) {
                                                onSelectOption(idx, q.correctIndex)
                                            },
                                        shape = RoundedCornerShape(14.dp),
                                        color = cardColor,
                                        border = BorderStroke(if (isSelected || (isAnswered && isCorrect)) 1.5.dp else 1.dp, borderColor)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(14.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            val prefix = listOf("A", "B", "C", "D")[idx]
                                            Text(
                                                text = "$prefix.",
                                                style = MaterialTheme.typography.titleSmall,
                                                fontWeight = FontWeight.Bold,
                                                color = IndigoPrimary,
                                                modifier = Modifier.width(26.dp)
                                            )
                                            Text(
                                                text = optText,
                                                style = MaterialTheme.typography.bodyMedium,
                                                modifier = Modifier.weight(1f)
                                            )
                                            if (isAnswered && isCorrect) {
                                                Icon(
                                                    imageVector = Icons.Rounded.CheckCircle,
                                                    contentDescription = "Correct",
                                                    tint = EmeraldTertiary
                                                )
                                            } else if (isAnswered && isSelected) {
                                                Icon(
                                                    imageVector = Icons.Rounded.Cancel,
                                                    contentDescription = "Wrong",
                                                    tint = ErrorRed
                                                )
                                            }
                                        }
                                    }
                                }

                                if (isAnswered) {
                                    if (q.explanation.isNotBlank()) {
                                        Surface(
                                            color = IndigoContainer.copy(alpha = 0.5f),
                                            shape = RoundedCornerShape(12.dp)
                                        ) {
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(12.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Text(
                                                    text = "விளக்கம்: ${q.explanation}",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                Icon(
                                                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                                    contentDescription = "Read explanation",
                                                    tint = IndigoPrimary,
                                                    modifier = Modifier
                                                        .padding(start = 8.dp)
                                                        .clickable { onSpeakText(q.explanation) }
                                                )
                                            }
                                        }
                                    }

                                    Button(
                                        onClick = { onNextQuestion(pool.size) },
                                        shape = RoundedCornerShape(14.dp),
                                        colors = ButtonDefaults.buttonColors(containerColor = subject.accentColor),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(48.dp)
                                            .testTag("quiz_next_btn")
                                    ) {
                                        Text(
                                            if (quizState.currentIndex + 1 < pool.size) "அடுத்த கேள்வி" else "முடிவைக் காண்க"
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Badges Summary at bottom of Quiz tab
            item {
                Text(
                    text = "உங்கள் சாதனைப் பதக்கங்கள் (${badges.count { it.isUnlocked }}/${badges.size})",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    badges.forEach { badge ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
                            color = if (badge.isUnlocked) SaffronContainer.copy(alpha = 0.45f) else WarmPaper,
                            border = BorderStroke(1.dp, OutlineSubtle)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.EmojiEvents,
                                    contentDescription = null,
                                    tint = if (badge.isUnlocked) SaffronSecondary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(26.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "${badge.titleTamil} (${badge.titleEnglish})",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = badge.description,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Text(
                                    text = if (badge.isUnlocked) "பெற்றது" else badge.progressText,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (badge.isUnlocked) EmeraldTertiary else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
