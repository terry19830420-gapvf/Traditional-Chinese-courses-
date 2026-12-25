package com.example.model

import androidx.compose.runtime.Immutable

enum class UiLanguageMode {
    BILINGUAL,
    VIETNAMESE,
    CHINESE
}

enum class PracticeGridStyle {
    TIAN_ZI_GE,
    MI_ZI_GE
}

enum class ZhuyinCategory {
    INITIAL,
    MEDIAL,
    FINAL
}

@Immutable
data class ZhuyinExample(
    val word: String,
    val zhuyin: String,
    val pinyin: String,
    val meaningVi: String
)

@Immutable
data class ZhuyinSymbol(
    val symbol: String,
    val category: ZhuyinCategory,
    val readingNotation: String,
    val audioResName: String,
    val pinyin: String,
    val ipa: String,
    val strokeCount: Int,
    val vietnameseTip: String,
    val chineseTip: String,
    val exampleWord: String,
    val exampleZhuyin: String,
    val exampleVi: String,
    val examples: List<ZhuyinExample> = emptyList()
)

@Immutable
data class ZhuyinTone(
    val number: Int,
    val mark: String,
    val nameZh: String,
    val nameVi: String,
    val contour: String,
    val descriptionVi: String,
    val exampleChar: String,
    val exampleZhuyin: String,
    val exampleVi: String
)

@Immutable
data class ZhuyinComboExample(
    val initial: String,
    val medial: String,
    val finalSymbol: String,
    val tone: Int,
    val combinedZhuyin: String,
    val character: String,
    val meaningVi: String
)

@Immutable
data class RadicalEntry(
    val kangxiNumber: Int = 0,
    val lessonNumber: Int = 1,
    val radical: String,
    val variants: String,
    val nameZh: String,
    val nameVi: String,
    val meaningVi: String,
    val strokeCount: Int,
    val hanViet: String,
    val hanVietHint: String = "",
    val examples: List<RadicalExample>
)

@Immutable
data class RadicalExample(
    val char: String,
    val zhuyin: String,
    val hanViet: String,
    val meaningVi: String,
    val pinyin: String = "",
    val hanVietHint: String = ""
)

@Immutable
data class RadicalLesson(
    val lessonNumber: Int,
    val titleZh: String,
    val titleVi: String,
    val subtitleVi: String,
    val strokeRangeLabel: String,
    val radicals: List<RadicalEntry>
)

enum class PictographMotif {
    RAINDROP,
    WAVE,
    FLAME,
    LEAF,
    SUN,
    MOON,
    MOUNTAIN,
    SPEECH,
    HEART,
    ARCH,
    BADGE
}

@Immutable
data class RadicalFamilyChild(
    val char: String,
    val zhuyin: String,
    val pictogram: String,
    val meaningVi: String,
    val wordExample: String = ""
)

@Immutable
data class PictographRadicalFamily(
    val radical: String,
    val radicalZhuyin: String,
    val variantHint: String,
    val pictogram: String,
    val motif: PictographMotif,
    val originVi: String,
    val children: List<RadicalFamilyChild>
)

@Immutable
data class CharacterEntry(
    val char: String,
    val zhuyin: String,
    val pinyin: String,
    val hanViet: String,
    val hanVietHint: String = "",
    val meaningVi: String,
    val meaningZh: String,
    val radical: String,
    val strokeCount: Int,
    val grade: Int,
    val unitTitleVi: String,
    val unitTitleZh: String,
    val exampleWord: String,
    val exampleWordZhuyin: String,
    val exampleWordVi: String
)

@Immutable
data class VocabEntry(
    val id: String,
    val word: String,
    val zhuyin: String,
    val pinyin: String,
    val hanViet: String,
    val meaningVi: String,
    val categoryVi: String,
    val categoryZh: String,
    val grade: Int,
    val isIdiom: Boolean = false,
    val sentenceZh: String,
    val sentenceZhuyin: String,
    val sentenceVi: String
)

@Immutable
data class GradeLevelInfo(
    val grade: Int,
    val titleZh: String,
    val titleVi: String,
    val cefrHint: String,
    val descriptionVi: String,
    val descriptionZh: String
)

@Immutable
data class RubyToken(
    val text: String,
    val zhuyin: String
)

@Immutable
data class ReadingSentence(
    val textZh: String,
    val textVi: String,
    val tokens: List<RubyToken>
)

@Immutable
data class LessonReading(
    val titleZh: String,
    val titleZhuyin: String,
    val titleVi: String,
    val sentences: List<ReadingSentence>
)

@Immutable
data class GrammarExample(
    val textZh: String,
    val zhuyin: String,
    val meaningVi: String
)

@Immutable
data class LessonGrammar(
    val titleZh: String,
    val titleVi: String,
    val pattern: String,
    val explanationVi: String,
    val examples: List<GrammarExample>,
    val tipVi: String = ""
)

@Immutable
data class LessonEntry(
    val id: String,
    val grade: Int,
    val lessonNumber: Int,
    val titleZh: String,
    val titleVi: String,
    val themeVi: String,
    val grammarNoteVi: String,
    val characters: List<CharacterEntry>,
    val vocabulary: List<VocabEntry>,
    val reading: LessonReading? = null,
    val grammar: LessonGrammar? = null
)

enum class QuizMode {
    MIXED_LESSON,
    LISTEN_AND_CHOOSE,
    MEANING_MATCH,
    VOCAB_CHALLENGE,
    FILL_IN_BLANK,
    LOOK_AND_CIRCLE
}

@Immutable
data class QuizQuestion(
    val id: String,
    val promptZh: String,
    val promptZhuyin: String,
    val promptVi: String,
    val ttsText: String,
    val mode: QuizMode,
    val options: List<QuizOption>,
    val correctOptionId: String,
    val explanationVi: String
)

@Immutable
data class QuizOption(
    val id: String,
    val primaryText: String,
    val secondaryText: String,
    val pictogram: String = "",
    val wordZh: String = ""
)

@Immutable
data class PictureChoice(
    val id: String,
    val pictogram: String,
    val wordZh: String,
    val zhuyin: String,
    val meaningVi: String
)

@Immutable
data class PictureMatchItem(
    val id: String,
    val lessonId: String,
    val targetChar: String,
    val targetZhuyin: String,
    val correct: PictureChoice,
    val distractor: PictureChoice,
    val contrastNoteVi: String
)

@Immutable
data class DialogueLine(
    val id: String,
    val speakerZh: String,
    val speakerVi: String,
    val isUserSide: Boolean,
    val textZh: String,
    val zhuyin: String,
    val pinyin: String,
    val meaningVi: String
)

@Immutable
data class DialoguePhrase(
    val id: String,
    val textZh: String,
    val zhuyin: String,
    val meaningVi: String
)

@Immutable
data class DialogueScenario(
    val id: String,
    val number: Int,
    val titleZh: String,
    val titleVi: String,
    val subtitleVi: String,
    val levelLabel: String,
    val lines: List<DialogueLine>,
    val keyPhrases: List<DialoguePhrase>,
    val cultureTipVi: String
)
