package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.TaiwanTtsManager
import com.example.data.Grade1To3CurriculumData
import com.example.data.Grade4To6CurriculumData
import com.example.data.GradesCurriculumRepository
import com.example.data.RadicalsCurriculumData
import com.example.data.RadicalsCurriculumRepository
import com.example.data.StrokeRepository
import com.example.data.TaiwanDialoguesData
import com.example.data.UserPreferences
import com.example.data.UserPreferencesRepository
import com.example.data.ZhuyinCurriculumData
import com.example.model.CharacterEntry
import com.example.model.CharacterStrokeData
import com.example.model.DialogueScenario
import com.example.model.GradeLevelInfo
import com.example.model.LessonEntry
import com.example.model.LessonReading
import com.example.model.PracticeGridStyle
import com.example.ui.components.ReadingUtteranceIds
import com.example.model.QuizMode
import com.example.model.QuizQuestion
import com.example.model.RadicalEntry
import com.example.model.RadicalLesson
import com.example.model.UiLanguageMode
import com.example.model.VocabEntry
import com.example.model.ZhuyinComboExample
import com.example.model.ZhuyinSymbol
import com.example.model.ZhuyinTone
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

data class QuizSessionState(
    val selectedGrade: Int = 1,
    val selectedLessonNumber: Int = 1,
    val activeLessonId: String = "g1_l1",
    val activeLessonTitleVi: String = "",
    val activeLessonTitleZh: String = "",
    val selectedMode: QuizMode = QuizMode.MIXED_LESSON,
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOptionId: String? = null,
    val isCurrentAnswered: Boolean = false,
    val score: Int = 0,
    val isCompleted: Boolean = false
)

class LearningViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = UserPreferencesRepository(application)
    private val strokeRepo = StrokeRepository(application)
    private val gradesRepo = GradesCurriculumRepository(application)
    private val radicalsRepo = RadicalsCurriculumRepository(application)
    private val ttsManager = TaiwanTtsManager(application)

    val preferences: StateFlow<UserPreferences> = prefsRepo.preferencesFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserPreferences())

    val isTtsReady: StateFlow<Boolean> = ttsManager.isReady
    val isTaiwanTtsAvailable: StateFlow<Boolean> = ttsManager.isTaiwanLocaleAvailable
    val activeUtteranceId: StateFlow<String?> = ttsManager.activeUtteranceId

    val zhuyinSymbols: List<ZhuyinSymbol> = ZhuyinCurriculumData.symbols
    val zhuyinTones: List<ZhuyinTone> = ZhuyinCurriculumData.tones
    val zhuyinCombos: List<ZhuyinComboExample> = ZhuyinCurriculumData.blenderCombos
    val dialogueScenarios: List<DialogueScenario> = TaiwanDialoguesData.scenarios

    private val _radicalLessons = MutableStateFlow<List<RadicalLesson>>(emptyList())
    val radicalLessons: StateFlow<List<RadicalLesson>> = _radicalLessons.asStateFlow()

    val radicals: StateFlow<List<RadicalEntry>> = _radicalLessons
        .map { lessonsList ->
            val flattened = lessonsList.flatMap { it.radicals }
            flattened.ifEmpty { RadicalsCurriculumData.radicals }
        }
        .stateIn(viewModelScope, SharingStarted.Eagerly, RadicalsCurriculumData.radicals)

    val gradeLevels: List<GradeLevelInfo> =
        Grade1To3CurriculumData.gradeLevels + Grade4To6CurriculumData.gradeLevels

    private val _lessons = MutableStateFlow<List<LessonEntry>>(emptyList())
    val lessons: StateFlow<List<LessonEntry>> = _lessons.asStateFlow()

    val allCharacters: StateFlow<List<CharacterEntry>> = _lessons
        .map { list -> list.flatMap { it.characters } }
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val allVocabulary: StateFlow<List<VocabEntry>> = _lessons
        .map { list -> list.flatMap { it.vocabulary } }
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    // Active Zhuyin Symbol selection
    private val _selectedZhuyin = MutableStateFlow(zhuyinSymbols.first())
    val selectedZhuyin: StateFlow<ZhuyinSymbol> = _selectedZhuyin.asStateFlow()

    // Active Radical Lesson (1..10) & Radical selection
    private val _selectedRadicalLesson = MutableStateFlow(1)
    val selectedRadicalLesson: StateFlow<Int> = _selectedRadicalLesson.asStateFlow()

    private val _selectedRadical = MutableStateFlow(RadicalsCurriculumData.radicals.first())
    val selectedRadical: StateFlow<RadicalEntry> = _selectedRadical.asStateFlow()

    // Active Grade (1..6) and Lesson (1..10) selection
    private val _selectedGrade = MutableStateFlow(1)
    val selectedGrade: StateFlow<Int> = _selectedGrade.asStateFlow()

    private val _selectedLessonNumber = MutableStateFlow(1)
    val selectedLessonNumber: StateFlow<Int> = _selectedLessonNumber.asStateFlow()

    // Active Real-Life Taiwan Dialogue selection
    private val _selectedDialogueId = MutableStateFlow(TaiwanDialoguesData.scenarios.first().id)
    val selectedDialogueId: StateFlow<String> = _selectedDialogueId.asStateFlow()

    // Active Stroke Lab character & strokes
    private val _practiceGlyph = MutableStateFlow("人")
    val practiceGlyph: StateFlow<String> = _practiceGlyph.asStateFlow()

    private val _practiceMetaTitle = MutableStateFlow("人 · Con người")
    val practiceMetaTitle: StateFlow<String> = _practiceMetaTitle.asStateFlow()

    private val _practiceMetaZhuyin = MutableStateFlow("ㄖㄣˊ")
    val practiceMetaZhuyin: StateFlow<String> = _practiceMetaZhuyin.asStateFlow()

    private val _practiceTtsText = MutableStateFlow("人")
    val practiceTtsText: StateFlow<String> = _practiceTtsText.asStateFlow()

    private val _practiceStrokes = MutableStateFlow<CharacterStrokeData?>(null)
    val practiceStrokes: StateFlow<CharacterStrokeData?> = _practiceStrokes.asStateFlow()

    // Session practiced items count
    private val _practicedGlyphs = MutableStateFlow<Set<String>>(emptySet())
    val practicedGlyphs: StateFlow<Set<String>> = _practicedGlyphs.asStateFlow()

    // Quiz State
    private val _quizState = MutableStateFlow(QuizSessionState())
    val quizState: StateFlow<QuizSessionState> = _quizState.asStateFlow()

    init {
        loadStrokeDataFor("人", "人 · Con người", "ㄖㄣˊ", "人")
        viewModelScope.launch {
            val loadedRadicals = radicalsRepo.getRadicalLessons()
            if (loadedRadicals.isNotEmpty()) {
                _radicalLessons.value = loadedRadicals
                val firstLesson = loadedRadicals.firstOrNull { it.lessonNumber == _selectedRadicalLesson.value }
                    ?: loadedRadicals.first()
                val matching = firstLesson.radicals.firstOrNull { it.radical == _selectedRadical.value.radical }
                _selectedRadical.value = matching ?: firstLesson.radicals.first()
            }
        }
        viewModelScope.launch {
            val loadedLessons = gradesRepo.getLessons()
            _lessons.value = loadedLessons
            val savedPrefs = prefsRepo.preferencesFlow.firstOrNull()
            val lastId = savedPrefs?.lastStudiedLessonId ?: "g1_l1"
            val parsedLesson = loadedLessons.firstOrNull { it.id == lastId }
                ?: loadedLessons.firstOrNull()
            if (parsedLesson != null) {
                _selectedGrade.value = parsedLesson.grade
                _selectedLessonNumber.value = parsedLesson.lessonNumber
                startQuiz(
                    grade = parsedLesson.grade,
                    lessonNumber = parsedLesson.lessonNumber,
                    mode = QuizMode.MIXED_LESSON
                )
            }
        }
    }

    fun speak(text: String, utteranceId: String = text, slowOverride: Boolean = false) {
        val rate = if (slowOverride) 0.58f else preferences.value.speechRate
        ttsManager.speak(
            text = text,
            speechRate = rate,
            utteranceId = utteranceId,
            volume = preferences.value.audioVolume
        )
    }

    fun stopSpeaking() {
        ttsManager.stop()
    }

    fun selectZhuyin(symbol: ZhuyinSymbol) {
        _selectedZhuyin.value = symbol
        speak(symbol.symbol, utteranceId = "zhuyin_${symbol.symbol}")
    }

    fun selectRadicalLesson(lessonNumber: Int) {
        val clamped = lessonNumber.coerceIn(1, 10)
        _selectedRadicalLesson.value = clamped
        val lesson = _radicalLessons.value.firstOrNull { it.lessonNumber == clamped }
        if (lesson != null && lesson.radicals.isNotEmpty()) {
            _selectedRadical.value = lesson.radicals.first()
        }
    }

    fun selectRadical(radical: RadicalEntry) {
        _selectedRadical.value = radical
        if (radical.lessonNumber in 1..10) {
            _selectedRadicalLesson.value = radical.lessonNumber
        }
        speak(radical.radical, utteranceId = "radical_${radical.radical}")
    }

    fun selectGrade(grade: Int) {
        val clamped = grade.coerceIn(1, 6)
        if (_selectedGrade.value != clamped) {
            _selectedGrade.value = clamped
            _selectedLessonNumber.value = 1
            viewModelScope.launch {
                prefsRepo.setLastStudiedLesson("g${clamped}_l1")
            }
        }
    }

    fun selectLessonNumber(lessonNumber: Int) {
        val clamped = lessonNumber.coerceIn(1, 10)
        _selectedLessonNumber.value = clamped
        viewModelScope.launch {
            prefsRepo.setLastStudiedLesson("g${_selectedGrade.value}_l$clamped")
        }
    }

    fun markLessonStudied(lessonId: String) {
        viewModelScope.launch {
            prefsRepo.markLessonStudied(lessonId)
        }
    }

    fun selectDialogue(dialogueId: String) {
        stopSpeaking()
        _selectedDialogueId.value = dialogueId
    }

    fun markDialoguePracticed(dialogueId: String) {
        viewModelScope.launch {
            prefsRepo.markDialoguePracticed(dialogueId)
        }
    }

    fun speakDialogueSequence(scenario: DialogueScenario, slowOverride: Boolean = false) {
        val rate = if (slowOverride) 0.58f else preferences.value.speechRate
        val pairs = scenario.lines.map { line -> line.textZh to "dlg_line_${line.id}" }
        ttsManager.speakSequence(
            items = pairs,
            speechRate = rate,
            volume = preferences.value.audioVolume
        )
        markDialoguePracticed(scenario.id)
    }

    fun speakReadingSequence(lessonId: String, reading: LessonReading, slowOverride: Boolean = false) {
        val rate = if (slowOverride) 0.58f else preferences.value.speechRate
        val items = buildList {
            if (reading.titleZh.isNotBlank()) {
                add(reading.titleZh to ReadingUtteranceIds.title(lessonId, slowOverride))
            }
            reading.sentences.forEachIndexed { idx, sentence ->
                if (sentence.textZh.isNotBlank()) {
                    add(sentence.textZh to ReadingUtteranceIds.seqSentence(lessonId, idx, slowOverride))
                }
            }
        }
        ttsManager.speakSequence(
            items = items,
            speechRate = rate,
            volume = preferences.value.audioVolume,
            pauseMs = 380L
        )
        markLessonStudied(lessonId)
    }

    fun openInStrokeLab(
        glyph: String,
        metaTitle: String,
        zhuyin: String,
        ttsText: String = glyph
    ) {
        loadStrokeDataFor(glyph, metaTitle, zhuyin, ttsText)
    }

    private fun loadStrokeDataFor(
        glyph: String,
        metaTitle: String,
        zhuyin: String,
        ttsText: String
    ) {
        _practiceGlyph.value = glyph
        _practiceMetaTitle.value = metaTitle
        _practiceMetaZhuyin.value = zhuyin
        _practiceTtsText.value = ttsText
        viewModelScope.launch {
            _practiceStrokes.value = strokeRepo.getStrokesFor(glyph)
        }
    }

    fun markGlyphPracticed(glyph: String) {
        _practicedGlyphs.value = _practicedGlyphs.value + glyph
    }

    // Preferences updates
    fun setLanguageMode(mode: UiLanguageMode) {
        viewModelScope.launch { prefsRepo.setLanguageMode(mode) }
    }

    fun setSpeechRate(rate: Float) {
        viewModelScope.launch { prefsRepo.setSpeechRate(rate) }
    }

    fun setAudioVolume(volume: Float) {
        viewModelScope.launch { prefsRepo.setAudioVolume(volume) }
    }

    fun setShowZhuyinRuby(show: Boolean) {
        viewModelScope.launch { prefsRepo.setShowZhuyinRuby(show) }
    }

    fun setShowHanViet(show: Boolean) {
        viewModelScope.launch { prefsRepo.setShowHanViet(show) }
    }

    fun setGridStyle(style: PracticeGridStyle) {
        viewModelScope.launch { prefsRepo.setGridStyle(style) }
    }

    // Quiz generation & flow (60 lesson-linked quizzes: Grades 1–6 × Lessons 1–10)
    fun startQuiz(
        grade: Int,
        lessonNumber: Int,
        mode: QuizMode = QuizMode.MIXED_LESSON
    ) {
        val safeGrade = grade.coerceIn(1, 6)
        val safeLessonNum = lessonNumber.coerceIn(1, 10)
        val effectiveMode = if (mode == QuizMode.LOOK_AND_CIRCLE && safeGrade > 2) {
            QuizMode.MIXED_LESSON
        } else {
            mode
        }
        val allLessons = _lessons.value
        val targetLesson = allLessons.firstOrNull {
            it.grade == safeGrade && it.lessonNumber == safeLessonNum
        } ?: allLessons.firstOrNull()

        val questions = if (targetLesson != null) {
            QuizBuilder.buildLessonQuestions(
                targetLesson = targetLesson,
                allLessons = allLessons,
                mode = effectiveMode
            )
        } else {
            emptyList()
        }

        _quizState.value = QuizSessionState(
            selectedGrade = safeGrade,
            selectedLessonNumber = safeLessonNum,
            activeLessonId = targetLesson?.id ?: "g${safeGrade}_l$safeLessonNum",
            activeLessonTitleVi = targetLesson?.titleVi.orEmpty(),
            activeLessonTitleZh = targetLesson?.titleZh.orEmpty(),
            selectedMode = effectiveMode,
            questions = questions,
            currentIndex = 0,
            selectedOptionId = null,
            isCurrentAnswered = false,
            score = 0,
            isCompleted = false
        )
    }

    fun submitQuizAnswer(optionId: String) {
        val current = _quizState.value
        if (current.isCurrentAnswered || current.isCompleted) return
        val activeQ = current.questions.getOrNull(current.currentIndex) ?: return
        val isCorrect = optionId == activeQ.correctOptionId
        _quizState.value = current.copy(
            selectedOptionId = optionId,
            isCurrentAnswered = true,
            score = if (isCorrect) current.score + 1 else current.score
        )
    }

    fun nextQuizQuestion() {
        val current = _quizState.value
        val nextIdx = current.currentIndex + 1
        if (nextIdx >= current.questions.size) {
            val total = current.questions.size.coerceAtLeast(1)
            val pct = ((current.score * 100f) / total).roundToInt().coerceIn(0, 100)
            val passed = pct >= UserPreferencesRepository.PASS_THRESHOLD_PERCENT
            viewModelScope.launch {
                prefsRepo.recordQuizScore(
                    lessonId = current.activeLessonId,
                    scorePercent = pct,
                    passed = passed
                )
            }
            _quizState.value = current.copy(isCompleted = true)
        } else {
            _quizState.value = current.copy(
                currentIndex = nextIdx,
                selectedOptionId = null,
                isCurrentAnswered = false
            )
        }
    }

    override fun onCleared() {
        ttsManager.shutdown()
        super.onCleared()
    }
}
