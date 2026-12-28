package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.CircleShape
import com.example.data.UserPreferencesRepository
import com.example.model.LessonEntry
import com.example.model.LessonProgressHelper
import com.example.model.LessonQuizStatus
import com.example.model.PictureChoice
import com.example.model.QuizMode
import com.example.ui.components.PictureChoiceSticker
import com.example.ui.components.TtsPillButton
import com.example.ui.theme.TraditionalChineseFontFamily
import com.example.viewmodel.QuizSessionState
import kotlin.math.roundToInt

@Composable
fun QuizScreen(
    quizState: QuizSessionState,
    lessons: List<LessonEntry>,
    studiedLessonIds: Set<String>,
    quizBestScores: Map<String, Int>,
    lastStudiedLessonId: String,
    activeUtteranceId: String?,
    onStartQuiz: (grade: Int, lessonNumber: Int, mode: QuizMode) -> Unit,
    onOpenLesson: (grade: Int, lessonNumber: Int) -> Unit,
    onSpeakText: (text: String, utteranceId: String, slow: Boolean) -> Unit,
    onSelectOption: (String) -> Unit,
    onNextQuestion: () -> Unit,
    modifier: Modifier = Modifier
) {
    val scrollState = rememberScrollState()
    val gradeStripState = rememberLazyListState()
    val lessonStripState = rememberLazyListState()

    val passThreshold = UserPreferencesRepository.PASS_THRESHOLD_PERCENT
    val totalPassed = remember(quizBestScores) {
        quizBestScores.count { it.value >= passThreshold }
    }
    val gradeLessons = remember(lessons, quizState.selectedGrade) {
        lessons.filter { it.grade == quizState.selectedGrade }.sortedBy { it.lessonNumber }
    }
    val gradePassed = remember(quizBestScores, quizState.selectedGrade) {
        (1..10).count { n -> (quizBestScores["g${quizState.selectedGrade}_l$n"] ?: 0) >= passThreshold }
    }

    // Recommend next unpassed lesson linked to the learner's latest learning progress
    val recommendedLesson = remember(lessons, quizBestScores, lastStudiedLessonId) {
        val sorted = lessons.sortedWith(compareBy({ it.grade }, { it.lessonNumber }))
        val lastIdx = sorted.indexOfFirst { it.id == lastStudiedLessonId }.coerceAtLeast(0)
        val forward = sorted.drop(lastIdx).firstOrNull { (quizBestScores[it.id] ?: 0) < passThreshold }
        forward ?: sorted.firstOrNull { (quizBestScores[it.id] ?: 0) < passThreshold }
    }

    LaunchedEffect(quizState.selectedGrade) {
        gradeStripState.animateScrollToItem((quizState.selectedGrade - 1).coerceIn(0, 5))
    }
    LaunchedEffect(quizState.selectedGrade, quizState.selectedLessonNumber) {
        lessonStripState.animateScrollToItem((quizState.selectedLessonNumber - 1).coerceIn(0, 9))
    }
    LaunchedEffect(quizState.isCurrentAnswered, quizState.currentIndex, quizState.activeLessonId) {
        if (quizState.isCurrentAnswered) {
            withFrameNanos { }
            withFrameNanos { }
            scrollState.animateScrollTo(scrollState.maxValue)
        }
    }

    val modes = remember(quizState.selectedGrade) {
        buildList {
            add(QuizMode.MIXED_LESSON to "Tổng hợp")
            if (quizState.selectedGrade <= 2) {
                add(QuizMode.LOOK_AND_CIRCLE to "看字選圖")
            }
            add(QuizMode.FILL_IN_BLANK to "Điền chỗ trống")
            add(QuizMode.LISTEN_AND_CHOOSE to "Nghe phát âm")
            add(QuizMode.MEANING_MATCH to "Nghĩa chữ Hán")
            add(QuizMode.VOCAB_CHALLENGE to "Từ vựng")
        }
    }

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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column {
                Text(
                    text = "隨堂測驗 · 60 Đề Kiểm Tra (Lớp 1–6)",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Mỗi lớp có 10 bài kiểm tra gắn trực tiếp với từng bài học và tiến độ của bạn",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Learning Progress Summary & Smart Recommendation
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Tiến độ kiểm tra · 測驗進度",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "$totalPassed / 60 bài đạt",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    LinearProgressIndicator(
                        progress = { totalPassed / 60f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Đã học ${studiedLessonIds.size}/60 bài · Lớp ${quizState.selectedGrade}: $gradePassed/10 đạt",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f)
                        )
                        if (recommendedLesson != null && recommendedLesson.id != quizState.activeLessonId) {
                            Spacer(modifier = Modifier.width(8.dp))
                            Surface(
                                onClick = {
                                    onStartQuiz(
                                        recommendedLesson.grade,
                                        recommendedLesson.lessonNumber,
                                        QuizMode.MIXED_LESSON
                                    )
                                },
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .height(36.dp)
                                    .testTag("btn_quiz_recommended")
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(horizontal = 10.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.PlayArrow,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onPrimary,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "L${recommendedLesson.grade}·B${recommendedLesson.lessonNumber}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onPrimary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Grade 1..6 Selector Strip
            LazyRow(
                state = gradeStripState,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items((1..6).toList(), key = { it }) { grade ->
                    val gPassed = (1..10).count { n -> (quizBestScores["g${grade}_l$n"] ?: 0) >= passThreshold }
                    FilterChip(
                        selected = quizState.selectedGrade == grade,
                        onClick = { onStartQuiz(grade, 1, quizState.selectedMode) },
                        label = {
                            Text(
                                text = "Lớp $grade ($gPassed/10)",
                                style = MaterialTheme.typography.labelLarge
                            )
                        },
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("quiz_grade_$grade")
                    )
                }
            }

            // 10 Quizzes (Bài 1..10) Strip for Selected Grade
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Chọn bài kiểm tra Lớp ${quizState.selectedGrade} (10 đề · 100%過關):",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                // Compact 3-state color legend
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    QuizStatusLegendDot(
                        color = MaterialTheme.colorScheme.surfaceContainerHigh,
                        borderColor = MaterialTheme.colorScheme.outline,
                        label = "還沒考 · Chưa thi"
                    )
                    QuizStatusLegendDot(
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        borderColor = MaterialTheme.colorScheme.tertiary,
                        label = "<100分 · Đang ôn"
                    )
                    QuizStatusLegendDot(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        borderColor = MaterialTheme.colorScheme.secondary,
                        label = "100分 · Đạt"
                    )
                }
                LazyRow(
                    state = lessonStripState,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items((1..10).toList(), key = { "${quizState.selectedGrade}_$it" }) { lessonNum ->
                        val lessonId = "g${quizState.selectedGrade}_l$lessonNum"
                        val best = quizBestScores[lessonId]
                        val status = LessonProgressHelper.quizStatus(best)
                        val isStudied = lessonId in studiedLessonIds
                        val isSelected = quizState.selectedLessonNumber == lessonNum
                        val chipLabel = when {
                            best != null -> "Bài $lessonNum · $best%"
                            isStudied -> "Bài $lessonNum · Đã học"
                            else -> "Bài $lessonNum"
                        }

                        val containerColor = when (status) {
                            LessonQuizStatus.PASSED_100 ->
                                if (isSelected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.secondaryContainer
                            LessonQuizStatus.ATTEMPTED_BELOW_100 ->
                                if (isSelected) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.tertiaryContainer
                            LessonQuizStatus.NOT_ATTEMPTED ->
                                if (isSelected) MaterialTheme.colorScheme.surfaceContainerHigh else MaterialTheme.colorScheme.surfaceContainer
                        }
                        val labelColor = when (status) {
                            LessonQuizStatus.PASSED_100 ->
                                if (isSelected) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.onSecondaryContainer
                            LessonQuizStatus.ATTEMPTED_BELOW_100 ->
                                if (isSelected) MaterialTheme.colorScheme.onTertiary else MaterialTheme.colorScheme.onTertiaryContainer
                            LessonQuizStatus.NOT_ATTEMPTED ->
                                if (isSelected) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                        }
                        val borderColor = when (status) {
                            LessonQuizStatus.PASSED_100 -> MaterialTheme.colorScheme.secondary
                            LessonQuizStatus.ATTEMPTED_BELOW_100 -> MaterialTheme.colorScheme.tertiary
                            LessonQuizStatus.NOT_ATTEMPTED ->
                                if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                        }
                        val borderWidth = if (isSelected) 2.dp else 1.dp

                        FilterChip(
                            selected = isSelected,
                            onClick = { onStartQuiz(quizState.selectedGrade, lessonNum, quizState.selectedMode) },
                            leadingIcon = when (status) {
                                LessonQuizStatus.PASSED_100 -> {
                                    {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = "Đã đạt 100%",
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                                LessonQuizStatus.ATTEMPTED_BELOW_100 -> {
                                    {
                                        Icon(
                                            imageVector = Icons.Filled.Replay,
                                            contentDescription = "Chưa đạt 100%",
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                                LessonQuizStatus.NOT_ATTEMPTED -> null
                            },
                            label = {
                                Text(
                                    text = chipLabel,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = if (isSelected || status != LessonQuizStatus.NOT_ATTEMPTED) {
                                        FontWeight.Bold
                                    } else {
                                        FontWeight.Medium
                                    }
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                containerColor = containerColor,
                                labelColor = labelColor,
                                iconColor = labelColor,
                                selectedContainerColor = containerColor,
                                selectedLabelColor = labelColor,
                                selectedLeadingIconColor = labelColor
                            ),
                            border = BorderStroke(borderWidth, borderColor),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("quiz_lesson_${quizState.selectedGrade}_$lessonNum")
                        )
                    }
                }
            }

            // Active Lesson Banner with Direct Link Back to Lesson
            val activeBest = quizBestScores[quizState.activeLessonId]
            val activeStudied = quizState.activeLessonId in studiedLessonIds
            val activeLessonObj = gradeLessons.firstOrNull { it.lessonNumber == quizState.selectedLessonNumber }
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Lớp ${quizState.selectedGrade} · 第${quizState.selectedLessonNumber}課",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = activeLessonObj?.titleZh ?: quizState.activeLessonTitleZh,
                            fontFamily = TraditionalChineseFontFamily,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        val statusText = when {
                            activeBest != null && activeBest >= passThreshold -> "Điểm cao nhất: $activeBest% (Đạt)"
                            activeBest != null -> "Điểm cao nhất: $activeBest% (Cần ôn thêm)"
                            activeStudied -> "Bạn đã học bài này — sẵn sàng kiểm tra!"
                            else -> "Chưa đánh dấu đã học — hãy xem bài hoặc thử sức"
                        }
                        Text(
                            text = statusText,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    OutlinedButton(
                        onClick = { onOpenLesson(quizState.selectedGrade, quizState.selectedLessonNumber) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("btn_quiz_open_lesson")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.MenuBook,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Xem bài", style = MaterialTheme.typography.labelMedium)
                    }
                }
            }

            // Mode Chips
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(modes, key = { it.first.name }) { (mode, label) ->
                    FilterChip(
                        selected = quizState.selectedMode == mode,
                        onClick = { onStartQuiz(quizState.selectedGrade, quizState.selectedLessonNumber, mode) },
                        label = { Text(label) },
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("quiz_mode_${mode.name.lowercase()}")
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
                        text = "Đang tải câu hỏi cho bài học này...",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(20.dp)
                    )
                }
            } else if (quizState.isCompleted) {
                val total = quizState.questions.size
                val pct = ((quizState.score * 100f) / total.coerceAtLeast(1)).roundToInt()
                val passed = pct >= passThreshold
                val hasNextLesson = quizState.selectedLessonNumber < 10 || quizState.selectedGrade < 6
                val nextGrade = if (quizState.selectedLessonNumber < 10) quizState.selectedGrade else quizState.selectedGrade + 1
                val nextLessonNum = if (quizState.selectedLessonNumber < 10) quizState.selectedLessonNumber + 1 else 1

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
                            tint = if (passed) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(56.dp)
                        )
                        Text(
                            text = if (passed) "Đạt chuẩn! 太棒了！" else "Cố lên nhé! 加油！",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Lớp ${quizState.selectedGrade} · Bài ${quizState.selectedLessonNumber}: ${quizState.score}/$total ($pct%)",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = if (passed) {
                                "Hoàn hảo 100%! Đã lưu vào tiến độ qua màn!"
                            } else {
                                "Hãy ôn lại bài học rồi thử lại để đạt 100%."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            OutlinedButton(
                                onClick = {
                                    onOpenLesson(quizState.selectedGrade, quizState.selectedLessonNumber)
                                },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("btn_quiz_review_lesson")
                            ) {
                                Icon(imageVector = Icons.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Ôn bài", style = MaterialTheme.typography.labelLarge)
                            }
                            OutlinedButton(
                                onClick = {
                                    onStartQuiz(quizState.selectedGrade, quizState.selectedLessonNumber, quizState.selectedMode)
                                },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("btn_quiz_retry")
                            ) {
                                Icon(imageVector = Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Làm lại", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                        if (hasNextLesson) {
                            Button(
                                onClick = { onStartQuiz(nextGrade, nextLessonNum, QuizMode.MIXED_LESSON) },
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("btn_quiz_next_lesson")
                            ) {
                                Text(
                                    text = "Đề tiếp theo: Lớp $nextGrade · Bài $nextLessonNum",
                                    style = MaterialTheme.typography.labelLarge
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                            }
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
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                        if (q.mode == QuizMode.FILL_IN_BLANK) {
                            val parts = q.promptZh.split("□")
                            val blankDisplay = buildAnnotatedString {
                                parts.forEachIndexed { idx, part ->
                                    append(part)
                                    if (idx < parts.lastIndex) {
                                        if (quizState.isCurrentAnswered) {
                                            withStyle(
                                                SpanStyle(
                                                    color = MaterialTheme.colorScheme.secondary,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    textDecoration = TextDecoration.Underline,
                                                    fontSize = 30.sp
                                                )
                                            ) {
                                                append(" ${q.correctOptionId} ")
                                            }
                                        } else {
                                            withStyle(
                                                SpanStyle(
                                                    color = MaterialTheme.colorScheme.primary,
                                                    fontWeight = FontWeight.ExtraBold,
                                                    fontSize = 30.sp
                                                )
                                            ) {
                                                append(" □ ")
                                            }
                                        }
                                    }
                                }
                            }
                            Text(
                                text = blankDisplay,
                                fontFamily = TraditionalChineseFontFamily,
                                fontSize = 26.sp,
                                lineHeight = 38.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp)
                                    .testTag("quiz_fill_blank_prompt")
                            )
                            Text(
                                text = q.promptZhuyin,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                        } else if (q.mode == QuizMode.LOOK_AND_CIRCLE) {
                            Text(
                                text = q.promptZh,
                                fontFamily = TraditionalChineseFontFamily,
                                fontSize = 64.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.testTag("quiz_picture_prompt")
                            )
                            if (quizState.isCurrentAnswered) {
                                Text(
                                    text = q.promptZhuyin,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        } else if (q.mode != QuizMode.LISTEN_AND_CHOOSE) {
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
                        // Hide audio before answering on fill-in-the-blank and look-and-circle so TTS does not spoil the answer
                        if (q.mode != QuizMode.FILL_IN_BLANK && q.mode != QuizMode.LOOK_AND_CIRCLE) {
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
                }

                // Options (2x2 sticker grid for Look-and-Circle; 2x2 grid for Fill-in-the-Blank; vertical list for others)
                if (q.mode == QuizMode.LOOK_AND_CIRCLE) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        q.options.chunked(2).forEachIndexed { rowIdx, rowOpts ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                rowOpts.forEachIndexed { colIdx, opt ->
                                    val idx = rowIdx * 2 + colIdx
                                    val isSelected = quizState.selectedOptionId == opt.id
                                    val isCorrect = opt.id == q.correctOptionId
                                    val choice = PictureChoice(
                                        id = opt.id,
                                        pictogram = opt.pictogram,
                                        wordZh = opt.wordZh,
                                        zhuyin = opt.primaryText,
                                        meaningVi = opt.secondaryText
                                    )
                                    PictureChoiceSticker(
                                        choice = choice,
                                        isAnswered = quizState.isCurrentAnswered,
                                        isCorrect = isCorrect,
                                        isSelected = isSelected,
                                        tintSeed = idx,
                                        minHeightDp = 112,
                                        onClick = {
                                            if (!quizState.isCurrentAnswered) {
                                                onSelectOption(opt.id)
                                                onSpeakText(q.ttsText, "quiz_${q.id}", false)
                                            } else {
                                                onSpeakText(opt.wordZh.ifBlank { q.ttsText }, "quiz_replay_${opt.id}", false)
                                            }
                                        },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("quiz_option_${opt.id}")
                                    )
                                }
                            }
                        }
                    }
                } else if (q.mode == QuizMode.FILL_IN_BLANK) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        q.options.chunked(2).forEach { rowOpts ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                rowOpts.forEach { opt ->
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
                                            .weight(1f)
                                            .testTag("quiz_option_${opt.id}")
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 12.dp, vertical = 14.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally,
                                            verticalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                                            ) {
                                                Text(
                                                    text = opt.primaryText,
                                                    fontFamily = TraditionalChineseFontFamily,
                                                    fontSize = 30.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                if (quizState.isCurrentAnswered) {
                                                    if (isCorrect) {
                                                        Icon(
                                                            imageVector = Icons.Filled.CheckCircle,
                                                            contentDescription = "Đáp án đúng",
                                                            tint = MaterialTheme.colorScheme.secondary,
                                                            modifier = Modifier.size(20.dp)
                                                        )
                                                    } else if (isSelected) {
                                                        Icon(
                                                            imageVector = Icons.Filled.Close,
                                                            contentDescription = "Đáp án sai",
                                                            tint = MaterialTheme.colorScheme.error,
                                                            modifier = Modifier.size(20.dp)
                                                        )
                                                    }
                                                }
                                            }
                                            if (quizState.isCurrentAnswered && opt.secondaryText.isNotBlank()) {
                                                Text(
                                                    text = opt.secondaryText,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                    textAlign = TextAlign.Center
                                                )
                                            }
                                        }
                                    }
                                }
                                if (rowOpts.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                } else {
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
                                        if (opt.secondaryText.isNotBlank() && quizState.isCurrentAnswered) {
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
                }

                if (quizState.isCurrentAnswered) {
                    val qUttId = "quiz_${q.id}"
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
                            if (q.mode == QuizMode.FILL_IN_BLANK || q.mode == QuizMode.LOOK_AND_CIRCLE) {
                                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                    TtsPillButton(
                                        label = if (q.mode == QuizMode.LOOK_AND_CIRCLE) "Nghe từ đúng" else "Nghe câu hoàn chỉnh",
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

@Composable
private fun QuizStatusLegendDot(
    color: Color,
    borderColor: Color,
    label: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Surface(
            shape = CircleShape,
            color = color,
            border = BorderStroke(1.2.dp, borderColor),
            modifier = Modifier.size(10.dp)
        ) {}
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1
        )
    }
}

