package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.QuizMode
import com.example.ui.components.TtsPillButton
import com.example.ui.theme.TraditionalChineseFontFamily
import com.example.viewmodel.QuizSessionState

@Composable
fun QuizScreen(
    quizState: QuizSessionState,
    activeUtteranceId: String?,
    onStartQuiz: (gradeFilter: Int, mode: QuizMode) -> Unit,
    onSpeakText: (text: String, utteranceId: String, slow: Boolean) -> Unit,
    onSelectOption: (String) -> Unit,
    onNextQuestion: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val gradeFilters = listOf(0 to "Tất cả (L1–6)") + (1..6).map { it to "Lớp $it" }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .verticalScroll(scrollState)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Column {
                Text(
                    text = "隨堂測驗 · Kiểm Tra Kiến Thức",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Luyện nghe giọng Đài Loan, ghép nghĩa chữ Hán và ôn thành ngữ Tiểu học",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Mode Chips
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = quizState.selectedMode == QuizMode.LISTEN_AND_CHOOSE,
                    onClick = { onStartQuiz(quizState.selectedGradeFilter, QuizMode.LISTEN_AND_CHOOSE) },
                    label = { Text("Nghe phát âm") },
                    modifier = Modifier.testTag("quiz_mode_listen")
                )
                FilterChip(
                    selected = quizState.selectedMode == QuizMode.MEANING_MATCH,
                    onClick = { onStartQuiz(quizState.selectedGradeFilter, QuizMode.MEANING_MATCH) },
                    label = { Text("Nghĩa chữ Hán") },
                    modifier = Modifier.testTag("quiz_mode_meaning")
                )
                FilterChip(
                    selected = quizState.selectedMode == QuizMode.VOCAB_CHALLENGE,
                    onClick = { onStartQuiz(quizState.selectedGradeFilter, QuizMode.VOCAB_CHALLENGE) },
                    label = { Text("Từ vựng") },
                    modifier = Modifier.testTag("quiz_mode_vocab")
                )
            }

            // Grade Filter Strip
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(gradeFilters, key = { it.first }) { (grade, label) ->
                    FilterChip(
                        selected = quizState.selectedGradeFilter == grade,
                        onClick = { onStartQuiz(grade, quizState.selectedMode) },
                        label = { Text(label) },
                        modifier = Modifier.testTag("quiz_grade_$grade")
                    )
                }
            }

            if (quizState.questions.isEmpty()) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Không có câu hỏi cho bộ lọc này. Hãy chọn lại cấp lớp.",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(20.dp)
                    )
                }
            } else if (quizState.isCompleted) {
                val total = quizState.questions.size
                val passed = quizState.score >= (total + 1) / 2
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.EmojiEvents,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(56.dp)
                        )
                        Text(
                            text = if (passed) "Tuyệt vời! 太棒了！" else "Cố lên nhé! 加油！",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Điểm của bạn: ${quizState.score} / $total câu đúng",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Button(
                            onClick = { onStartQuiz(quizState.selectedGradeFilter, quizState.selectedMode) },
                            shape = RoundedCornerShape(14.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("btn_quiz_retry")
                        ) {
                            Icon(imageVector = Icons.Filled.Refresh, contentDescription = null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Làm đề mới", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            } else {
                val q = quizState.questions[quizState.currentIndex]
                val total = quizState.questions.size
                val progress = (quizState.currentIndex + 1).toFloat() / total.toFloat()

                // Progress bar + score
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Câu ${quizState.currentIndex + 1} / $total",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "Điểm: ${quizState.score}",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                    )
                }

                // Question Card
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = q.promptVi,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        if (q.mode != QuizMode.LISTEN_AND_CHOOSE) {
                            Text(
                                text = q.promptZh,
                                fontFamily = TraditionalChineseFontFamily,
                                fontSize = if (q.promptZh.length <= 2) 48.sp else 32.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = q.promptZhuyin,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }

                        val qUttId = "quiz_${q.id}"
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            TtsPillButton(
                                label = "Nghe phát âm",
                                isSpeaking = activeUtteranceId == qUttId,
                                onClick = { onSpeakText(q.ttsText, qUttId, false) },
                                testTag = "btn_quiz_play_audio"
                            )
                            TtsPillButton(
                                label = "Nghe chậm",
                                isSpeaking = activeUtteranceId == "${qUttId}_slow",
                                isSlow = true,
                                onClick = { onSpeakText(q.ttsText, "${qUttId}_slow", true) },
                                testTag = "btn_quiz_play_slow"
                            )
                        }
                    }
                }

                // Options
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    q.options.forEach { opt ->
                        val isSelected = quizState.selectedOptionId == opt.id
                        val isCorrect = opt.id == q.correctOptionId

                        val containerColor = when {
                            !quizState.isCurrentAnswered -> MaterialTheme.colorScheme.surface
                            isCorrect -> MaterialTheme.colorScheme.secondaryContainer
                            isSelected && !isCorrect -> MaterialTheme.colorScheme.errorContainer
                            else -> MaterialTheme.colorScheme.surface
                        }

                        val borderColor = when {
                            !quizState.isCurrentAnswered -> MaterialTheme.colorScheme.outlineVariant
                            isCorrect -> MaterialTheme.colorScheme.secondary
                            isSelected && !isCorrect -> MaterialTheme.colorScheme.error
                            else -> MaterialTheme.colorScheme.outlineVariant
                        }

                        Surface(
                            onClick = { onSelectOption(opt.id) },
                            shape = RoundedCornerShape(16.dp),
                            color = containerColor,
                            border = BorderStroke(1.5.dp, borderColor),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quiz_option_${opt.id}")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = opt.primaryText,
                                        fontFamily = TraditionalChineseFontFamily,
                                        fontSize = if (q.mode == QuizMode.LISTEN_AND_CHOOSE) 26.sp else 17.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (opt.secondaryText.isNotBlank() &&
                                        (q.mode != QuizMode.LISTEN_AND_CHOOSE || quizState.isCurrentAnswered)
                                    ) {
                                        Text(
                                            text = opt.secondaryText,
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                if (quizState.isCurrentAnswered) {
                                    if (isCorrect) {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = "Đáp án đúng",
                                            tint = MaterialTheme.colorScheme.secondary
                                        )
                                    } else if (isSelected) {
                                        Icon(
                                            imageVector = Icons.Filled.Close,
                                            contentDescription = "Đáp án sai",
                                            tint = MaterialTheme.colorScheme.error
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (quizState.isCurrentAnswered) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = q.explanationVi,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Button(
                                onClick = onNextQuestion,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("btn_quiz_next")
                            ) {
                                Text(
                                    text = if (quizState.currentIndex + 1 >= total) "Xem kết quả" else "Câu tiếp theo",
                                    style = MaterialTheme.typography.labelLarge
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
