package com.example.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.model.CharacterEntry
import com.example.model.CharacterStrokeData
import com.example.model.LessonEntry
import com.example.model.PracticeGridStyle
import com.example.model.QuizMode
import com.example.model.RadicalEntry
import com.example.model.ZhuyinSymbol
import com.example.viewmodel.QuizSessionState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PracticeHubScreen(
    activeTab: Int,
    onSelectTab: (Int) -> Unit,
    currentGlyph: String,
    metaTitle: String,
    metaZhuyin: String,
    ttsText: String,
    strokeData: CharacterStrokeData?,
    gridStyle: PracticeGridStyle,
    practicedGlyphs: Set<String>,
    zhuyinSymbols: List<ZhuyinSymbol>,
    radicals: List<RadicalEntry>,
    characters: List<CharacterEntry>,
    lessons: List<LessonEntry>,
    studiedLessonIds: Set<String>,
    quizBestScores: Map<String, Int>,
    lastStudiedLessonId: String,
    quizState: QuizSessionState,
    activeUtteranceId: String?,
    onSelectGlyph: (glyph: String, title: String, zhuyin: String, ttsText: String) -> Unit,
    onSpeakText: (text: String, utteranceId: String, slow: Boolean) -> Unit,
    onToggleGrid: () -> Unit,
    onMarkPracticed: (String) -> Unit,
    onStartQuiz: (grade: Int, lessonNumber: Int, mode: QuizMode) -> Unit,
    onOpenLesson: (grade: Int, lessonNumber: Int) -> Unit,
    onSelectQuizOption: (String) -> Unit,
    onNextQuizQuestion: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
        ) {
            PrimaryTabRow(selectedTabIndex = activeTab) {
                Tab(
                    selected = activeTab == 0,
                    onClick = { onSelectTab(0) },
                    text = {
                        Text(
                            "筆順練習 · Bút thuận",
                            style = MaterialTheme.typography.labelLarge
                        )
                    },
                    modifier = Modifier.testTag("practice_tab_stroke")
                )
                Tab(
                    selected = activeTab == 1,
                    onClick = { onSelectTab(1) },
                    text = {
                        Text(
                            "隨堂測驗 · Kiểm tra",
                            style = MaterialTheme.typography.labelLarge
                        )
                    },
                    modifier = Modifier.testTag("practice_tab_quiz")
                )
            }

            if (activeTab == 0) {
                StrokeLabScreen(
                    currentGlyph = currentGlyph,
                    metaTitle = metaTitle,
                    metaZhuyin = metaZhuyin,
                    ttsText = ttsText,
                    strokeData = strokeData,
                    gridStyle = gridStyle,
                    practicedGlyphs = practicedGlyphs,
                    zhuyinSymbols = zhuyinSymbols,
                    radicals = radicals,
                    characters = characters,
                    activeUtteranceId = activeUtteranceId,
                    onSelectGlyph = onSelectGlyph,
                    onSpeakText = onSpeakText,
                    onToggleGrid = onToggleGrid,
                    onMarkPracticed = onMarkPracticed,
                    modifier = Modifier.weight(1f)
                )
            } else {
                QuizScreen(
                    quizState = quizState,
                    lessons = lessons,
                    studiedLessonIds = studiedLessonIds,
                    quizBestScores = quizBestScores,
                    lastStudiedLessonId = lastStudiedLessonId,
                    activeUtteranceId = activeUtteranceId,
                    onStartQuiz = onStartQuiz,
                    onOpenLesson = onOpenLesson,
                    onSpeakText = onSpeakText,
                    onSelectOption = onSelectQuizOption,
                    onNextQuestion = onNextQuizQuestion,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
