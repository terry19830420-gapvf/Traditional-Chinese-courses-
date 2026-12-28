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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.PictographRadicalFamilyData
import com.example.data.PictureMatchGrade1To2Data
import com.example.data.UserPreferences
import com.example.data.UserPreferencesRepository
import com.example.model.CharacterEntry
import com.example.model.GradeLevelInfo
import com.example.model.LessonEntry
import com.example.model.LessonProgressHelper
import com.example.model.LessonQuizStatus
import com.example.model.LessonReading
import com.example.model.VocabEntry
import com.example.ui.components.CharacterLearningCard
import com.example.ui.components.LessonGrammarCard
import com.example.ui.components.LessonRadicalFamilyCard
import com.example.ui.components.LessonReadingCard
import com.example.ui.components.PictureMatchWorksheetCard
import com.example.ui.components.ReadingUtteranceIds
import com.example.ui.components.VocabLearningCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GradeLessonsScreen(
    gradeLevels: List<GradeLevelInfo>,
    selectedGrade: Int,
    selectedLessonNumber: Int,
    lessons: List<LessonEntry>,
    characters: List<CharacterEntry>,
    vocabulary: List<VocabEntry>,
    availableStrokeChars: Set<String>,
    practicedGlyphs: Set<String>,
    preferences: UserPreferences,
    activeUtteranceId: String?,
    onSelectGrade: (Int) -> Unit,
    onSelectLessonNumber: (Int) -> Unit,
    onSpeakText: (text: String, utteranceId: String, slow: Boolean) -> Unit,
    onSpeakReadingSequence: (lessonId: String, reading: LessonReading, slow: Boolean) -> Unit,
    onStopSpeaking: () -> Unit,
    onOpenStrokeLab: (glyph: String, title: String, zhuyin: String, ttsText: String) -> Unit,
    onMarkLessonStudied: (String) -> Unit,
    onStartLessonQuiz: (grade: Int, lessonNumber: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var viewTab by rememberSaveable { mutableIntStateOf(0) } // 0 = Per-Lesson (1..10), 1 = Full Grade Overview
    var overviewSubTab by rememberSaveable { mutableIntStateOf(0) } // 0 = Chars, 1 = Vocab

    val currentGradeInfo = gradeLevels.firstOrNull { it.grade == selectedGrade } ?: gradeLevels.first()
    val gradeLessons = lessons.filter { it.grade == selectedGrade }.sortedBy { it.lessonNumber }
    val activeLesson = gradeLessons.firstOrNull { it.lessonNumber == selectedLessonNumber } ?: gradeLessons.firstOrNull()
    val gradeChars = characters.filter { it.grade == selectedGrade }
    val gradeVocab = vocabulary.filter { it.grade == selectedGrade }

    val lessonStripState = rememberLazyListState()
    val contentListState = rememberLazyListState()

    LaunchedEffect(selectedGrade, selectedLessonNumber) {
        val idx = (selectedLessonNumber - 1).coerceIn(0, (gradeLessons.size - 1).coerceAtLeast(0))
        if (gradeLessons.isNotEmpty()) {
            lessonStripState.animateScrollToItem(idx)
        }
        contentListState.scrollToItem(0)
    }

    LaunchedEffect(activeUtteranceId, activeLesson?.id) {
        val lesson = activeLesson ?: return@LaunchedEffect
        if (lesson.reading == null) return@LaunchedEffect
        if (!ReadingUtteranceIds.isAnyForLesson(activeUtteranceId, lesson.id)) return@LaunchedEffect
        val readingKey = "reading_${lesson.id}"
        val isReadingVisible = contentListState.layoutInfo.visibleItemsInfo.any { it.key == readingKey }
        if (!isReadingVisible) {
            contentListState.animateScrollToItem(1)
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
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                Text(
                    text = "國小一至六年級 · Lớp 1 – Lớp 6",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "60 bài học tuần tự từ dễ đến nâng cao (10 bài / lớp) · Đọc Đài Loan & Bút thuận",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Grade 1..6 Selector Strip
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(gradeLevels, key = { it.grade }) { info ->
                    FilterChip(
                        selected = info.grade == selectedGrade,
                        onClick = { onSelectGrade(info.grade) },
                        label = {
                            Text(
                                text = "Lớp ${info.grade} · ${info.grade}年級",
                                style = MaterialTheme.typography.labelLarge
                            )
                        },
                        modifier = Modifier
                            .height(40.dp)
                            .testTag("grade_chip_${info.grade}")
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            PrimaryTabRow(selectedTabIndex = viewTab) {
                Tab(
                    selected = viewTab == 0,
                    onClick = { viewTab = 0 },
                    text = {
                        Text(
                            "10 Bài học · 分課",
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1
                        )
                    },
                    modifier = Modifier.testTag("grade_tab_lessons")
                )
                Tab(
                    selected = viewTab == 1,
                    onClick = { viewTab = 1 },
                    text = {
                        Text(
                            "Tổng hợp Lớp $selectedGrade",
                            style = MaterialTheme.typography.labelLarge,
                            maxLines = 1
                        )
                    },
                    modifier = Modifier.testTag("grade_tab_overview")
                )
            }

            if (viewTab == 0) {
                // Lesson 1..10 Selector Strip
                LazyRow(
                    state = lessonStripState,
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(gradeLessons, key = { it.id }) { lesson ->
                        val isSelected = lesson.lessonNumber == (activeLesson?.lessonNumber ?: selectedLessonNumber)
                        val best = preferences.quizBestScores[lesson.id]
                        val quizStatus = LessonProgressHelper.quizStatus(best)
                        val isPassed = quizStatus == LessonQuizStatus.PASSED_100
                        val isAttempted = quizStatus == LessonQuizStatus.ATTEMPTED_BELOW_100
                        val isStudied = lesson.id in preferences.studiedLessonIds
                        FilterChip(
                            selected = isSelected,
                            onClick = { onSelectLessonNumber(lesson.lessonNumber) },
                            leadingIcon = if (isPassed || isAttempted || isStudied) {
                                {
                                    Icon(
                                        imageVector = when {
                                            isPassed -> Icons.Filled.CheckCircle
                                            isAttempted -> Icons.Filled.Replay
                                            else -> Icons.Filled.CheckCircle
                                        },
                                        contentDescription = when {
                                            isPassed -> "Đã đạt 100%"
                                            isAttempted -> "Đang ôn (<100%)"
                                            else -> "Đã học"
                                        },
                                        tint = when {
                                            isPassed -> MaterialTheme.colorScheme.secondary
                                            isAttempted -> MaterialTheme.colorScheme.tertiary
                                            else -> MaterialTheme.colorScheme.primary
                                        },
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            } else {
                                null
                            },
                            label = {
                                Text(
                                    text = "Bài ${lesson.lessonNumber} · 第${lesson.lessonNumber}課",
                                    style = MaterialTheme.typography.labelMedium
                                )
                            },
                            modifier = Modifier
                                .height(40.dp)
                                .testTag("lesson_chip_${lesson.grade}_${lesson.lessonNumber}")
                        )
                    }
                }

                LazyColumn(
                    state = contentListState,
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 24.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (activeLesson != null) {
                        // Active Lesson Header + Grammar / Cultural Tip
                        item(key = "header_${activeLesson.id}") {
                            LessonOverviewCard(
                                lesson = activeLesson,
                                totalLessons = gradeLessons.size,
                                gradeInfo = currentGradeInfo,
                                isStudied = activeLesson.id in preferences.studiedLessonIds,
                                bestQuizScore = preferences.quizBestScores[activeLesson.id],
                                onMarkStudied = { onMarkLessonStudied(activeLesson.id) },
                                onStartLessonQuiz = {
                                    onStartLessonQuiz(activeLesson.grade, activeLesson.lessonNumber)
                                }
                            )
                        }

                        // Lesson Reading Passage (課文) with Zhuyin beside each character & read-aloud
                        activeLesson.reading?.let { reading ->
                            item(key = "reading_${activeLesson.id}") {
                                LessonReadingCard(
                                    lessonId = activeLesson.id,
                                    reading = reading,
                                    globalShowZhuyin = preferences.showZhuyinRuby,
                                    activeUtteranceId = activeUtteranceId,
                                    onSpeakText = onSpeakText,
                                    onSpeakReadingSequence = onSpeakReadingSequence,
                                    onStopSpeaking = onStopSpeaking
                                )
                            }
                        }

                        // Structured Grammar Explanation (文法講解) tailored for Vietnamese learners
                        activeLesson.grammar?.let { grammar ->
                            item(key = "grammar_${activeLesson.id}") {
                                LessonGrammarCard(
                                    lessonId = activeLesson.id,
                                    grammar = grammar,
                                    showZhuyin = preferences.showZhuyinRuby,
                                    activeUtteranceId = activeUtteranceId,
                                    onSpeakText = onSpeakText,
                                    onStopSpeaking = onStopSpeaking
                                )
                            }
                        }

                        // Characters Section
                        item(key = "chars_title_${activeLesson.id}") {
                            SectionTitleRow(
                                title = "生字 · Chữ Hán trong bài (${activeLesson.characters.size})",
                                subtitle = "Chạm loa để nghe phát âm Đài Loan hoặc mở Phòng Bút Thuận"
                            )
                        }

                        items(activeLesson.characters, key = { "lesson_char_${activeLesson.id}_${it.char}" }) { entry ->
                            CharacterLearningCard(
                                entry = entry,
                                showZhuyin = preferences.showZhuyinRuby,
                                showHanViet = preferences.showHanViet,
                                isPracticed = entry.char in practicedGlyphs,
                                activeUtteranceId = activeUtteranceId,
                                onSpeakChar = {
                                    onMarkLessonStudied(activeLesson.id)
                                    onSpeakText(entry.char, "char_${entry.char}", false)
                                },
                                onSpeakExample = {
                                    onMarkLessonStudied(activeLesson.id)
                                    onSpeakText(entry.exampleWord, "char_ex_${entry.char}", false)
                                },
                                onOpenStrokeLab = {
                                    onMarkLessonStudied(activeLesson.id)
                                    onOpenStrokeLab(
                                        entry.char,
                                        "${entry.char} · ${entry.meaningVi}",
                                        entry.zhuyin,
                                        entry.char
                                    )
                                }
                            )
                        }

                        // Vocabulary & Idioms Section
                        item(key = "vocab_title_${activeLesson.id}") {
                            SectionTitleRow(
                                title = "生詞與例句 · Từ vựng & Mẫu câu (${activeLesson.vocabulary.size})",
                                subtitle = "Chạm vào từng chữ Hán bên dưới từ để xem thứ tự nét"
                            )
                        }

                        items(activeLesson.vocabulary, key = { it.id }) { vocab ->
                            VocabLearningCard(
                                entry = vocab,
                                showZhuyin = preferences.showZhuyinRuby,
                                showHanViet = preferences.showHanViet,
                                activeUtteranceId = activeUtteranceId,
                                availableStrokeChars = availableStrokeChars,
                                onSpeakWord = { onSpeakText(vocab.word, "vocab_${vocab.id}", false) },
                                onSpeakSentence = { onSpeakText(vocab.sentenceZh, "vocab_sent_${vocab.id}", false) },
                                onPracticeCharacter = { ch ->
                                    val charMatch = characters.firstOrNull { it.char == ch }
                                    onOpenStrokeLab(
                                        ch,
                                        if (charMatch != null) "${charMatch.char} · ${charMatch.meaningVi}" else "$ch (trong ${vocab.word})",
                                        charMatch?.zhuyin ?: vocab.zhuyin,
                                        ch
                                    )
                                }
                            )
                        }

                        // Linked Pictographic Radical Family Trees (象形部首家族 · 我會認字) for Grades 1–2
                        val lessonFamilies = PictographRadicalFamilyData.familiesForLesson(
                            grade = activeLesson.grade,
                            characters = activeLesson.characters
                        )
                        if (lessonFamilies.isNotEmpty()) {
                            item(key = "radical_family_${activeLesson.id}") {
                                LessonRadicalFamilyCard(
                                    lessonId = activeLesson.id,
                                    families = lessonFamilies,
                                    activeUtteranceId = activeUtteranceId,
                                    onSpeakText = { text, uttId -> onSpeakText(text, uttId, false) },
                                    onOpenStrokeLab = onOpenStrokeLab
                                )
                            }
                        }

                        // End-of-lesson 「我會國字 · 圈圈看」 visual worksheet (Grades 1–2)
                        val worksheetItems = PictureMatchGrade1To2Data.byLessonId[activeLesson.id].orEmpty()
                        if (worksheetItems.isNotEmpty()) {
                            item(key = "worksheet_${activeLesson.id}") {
                                PictureMatchWorksheetCard(
                                    lessonId = activeLesson.id,
                                    items = worksheetItems,
                                    onSpeakText = onSpeakText
                                )
                            }
                        }

                        // Previous / Next Lesson Controls
                        item(key = "nav_${activeLesson.id}") {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                OutlinedButton(
                                    onClick = { onSelectLessonNumber(activeLesson.lessonNumber - 1) },
                                    enabled = activeLesson.lessonNumber > 1,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("btn_prev_lesson")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Bài trước")
                                }

                                Button(
                                    onClick = {
                                        if (activeLesson.lessonNumber < gradeLessons.size) {
                                            onSelectLessonNumber(activeLesson.lessonNumber + 1)
                                        } else if (selectedGrade < 6) {
                                            onSelectGrade(selectedGrade + 1)
                                        }
                                    },
                                    enabled = activeLesson.lessonNumber < gradeLessons.size || selectedGrade < 6,
                                    shape = RoundedCornerShape(14.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("btn_next_lesson")
                                ) {
                                    Text(
                                        if (activeLesson.lessonNumber < gradeLessons.size) {
                                            "Bài tiếp (${activeLesson.lessonNumber + 1}/10)"
                                        } else if (selectedGrade < 6) {
                                            "Lên Lớp ${selectedGrade + 1}"
                                        } else {
                                            "Hoàn thành Lớp 6"
                                        },
                                        maxLines = 1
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
            } else {
                // Full Grade Overview (all 40 chars + all vocab in selected grade)
                Column(modifier = Modifier.fillMaxSize()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = overviewSubTab == 0,
                            onClick = { overviewSubTab = 0 },
                            label = { Text("Chữ Hán (${gradeChars.size})") },
                            modifier = Modifier.testTag("overview_chars_chip")
                        )
                        FilterChip(
                            selected = overviewSubTab == 1,
                            onClick = { overviewSubTab = 1 },
                            label = { Text("Từ vựng & Thành ngữ (${gradeVocab.size})") },
                            modifier = Modifier.testTag("overview_vocab_chip")
                        )
                    }

                    LazyColumn(
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (overviewSubTab == 0) {
                            items(gradeChars, key = { "all_char_${it.char}" }) { entry ->
                                CharacterLearningCard(
                                    entry = entry,
                                    showZhuyin = preferences.showZhuyinRuby,
                                    showHanViet = preferences.showHanViet,
                                    isPracticed = entry.char in practicedGlyphs,
                                    activeUtteranceId = activeUtteranceId,
                                    onSpeakChar = { onSpeakText(entry.char, "char_${entry.char}", false) },
                                    onSpeakExample = { onSpeakText(entry.exampleWord, "char_ex_${entry.char}", false) },
                                    onOpenStrokeLab = {
                                        onOpenStrokeLab(
                                            entry.char,
                                            "${entry.char} · ${entry.meaningVi}",
                                            entry.zhuyin,
                                            entry.char
                                        )
                                    }
                                )
                            }
                        } else {
                            items(gradeVocab, key = { "all_vocab_${it.id}" }) { vocab ->
                                VocabLearningCard(
                                    entry = vocab,
                                    showZhuyin = preferences.showZhuyinRuby,
                                    showHanViet = preferences.showHanViet,
                                    activeUtteranceId = activeUtteranceId,
                                    availableStrokeChars = availableStrokeChars,
                                    onSpeakWord = { onSpeakText(vocab.word, "vocab_${vocab.id}", false) },
                                    onSpeakSentence = { onSpeakText(vocab.sentenceZh, "vocab_sent_${vocab.id}", false) },
                                    onPracticeCharacter = { ch ->
                                        val charMatch = characters.firstOrNull { it.char == ch }
                                        onOpenStrokeLab(
                                            ch,
                                            if (charMatch != null) "${charMatch.char} · ${charMatch.meaningVi}" else "$ch (trong ${vocab.word})",
                                            charMatch?.zhuyin ?: vocab.zhuyin,
                                            ch
                                        )
                                    }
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
private fun LessonOverviewCard(
    lesson: LessonEntry,
    totalLessons: Int,
    gradeInfo: GradeLevelInfo,
    isStudied: Boolean,
    bestQuizScore: Int?,
    onMarkStudied: () -> Unit,
    onStartLessonQuiz: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.MenuBook,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "${gradeInfo.titleZh} · Bài ${lesson.lessonNumber}/$totalLessons",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.primary
                ) {
                    Text(
                        text = "${gradeInfo.cefrHint} · ${lesson.themeVi}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = lesson.titleZh,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                text = lesson.titleVi,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f)
            )

            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(10.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Icon(
                        imageVector = Icons.Filled.Lightbulb,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = lesson.grammarNoteVi,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                val quizStatus = LessonProgressHelper.quizStatus(bestQuizScore)
                val quizContainer = when (quizStatus) {
                    LessonQuizStatus.PASSED_100 -> MaterialTheme.colorScheme.secondaryContainer
                    LessonQuizStatus.ATTEMPTED_BELOW_100 -> MaterialTheme.colorScheme.tertiaryContainer
                    LessonQuizStatus.NOT_ATTEMPTED -> MaterialTheme.colorScheme.surfaceContainerHigh
                }
                val quizContent = when (quizStatus) {
                    LessonQuizStatus.PASSED_100 -> MaterialTheme.colorScheme.onSecondaryContainer
                    LessonQuizStatus.ATTEMPTED_BELOW_100 -> MaterialTheme.colorScheme.onTertiaryContainer
                    LessonQuizStatus.NOT_ATTEMPTED -> MaterialTheme.colorScheme.onSurface
                }
                val quizBorder = when (quizStatus) {
                    LessonQuizStatus.PASSED_100 -> MaterialTheme.colorScheme.secondary
                    LessonQuizStatus.ATTEMPTED_BELOW_100 -> MaterialTheme.colorScheme.tertiary
                    LessonQuizStatus.NOT_ATTEMPTED -> MaterialTheme.colorScheme.outline
                }
                FilledTonalButton(
                    onClick = onStartLessonQuiz,
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.filledTonalButtonColors(
                        containerColor = quizContainer,
                        contentColor = quizContent
                    ),
                    border = BorderStroke(1.dp, quizBorder.copy(alpha = 0.7f)),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("btn_quiz_lesson_${lesson.grade}_${lesson.lessonNumber}")
                ) {
                    Icon(
                        imageVector = when (quizStatus) {
                            LessonQuizStatus.PASSED_100 -> Icons.Filled.CheckCircle
                            LessonQuizStatus.ATTEMPTED_BELOW_100 -> Icons.Filled.Replay
                            LessonQuizStatus.NOT_ATTEMPTED -> Icons.Filled.Quiz
                        },
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    val quizLabel = when (quizStatus) {
                        LessonQuizStatus.PASSED_100 -> "Bài ${lesson.lessonNumber} · 100%"
                        LessonQuizStatus.ATTEMPTED_BELOW_100 -> "Bài ${lesson.lessonNumber} · ${bestQuizScore}%"
                        LessonQuizStatus.NOT_ATTEMPTED -> "Kiểm tra Bài ${lesson.lessonNumber}"
                    }
                    Text(quizLabel, maxLines = 1, fontWeight = FontWeight.SemiBold)
                }

                OutlinedButton(
                    onClick = onMarkStudied,
                    enabled = !isStudied,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("btn_mark_studied_${lesson.id}")
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (isStudied) "Đã học" else "Đánh dấu")
                }
            }
        }
    }
}

@Composable
private fun SectionTitleRow(
    title: String,
    subtitle: String
) {
    Column(modifier = Modifier.padding(top = 4.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
