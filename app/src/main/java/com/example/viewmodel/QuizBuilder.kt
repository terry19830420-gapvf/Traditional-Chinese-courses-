package com.example.viewmodel

import com.example.data.FillInBlankGrade1To3Data
import com.example.data.FillInBlankGrade4To6Data
import com.example.data.FillInBlankItem
import com.example.data.PictureMatchGrade1To2Data
import com.example.model.CharacterEntry
import com.example.model.LessonEntry
import com.example.model.PictureChoice
import com.example.model.PictureMatchItem
import com.example.model.QuizMode
import com.example.model.QuizOption
import com.example.model.QuizQuestion
import com.example.model.VocabEntry
import kotlin.random.Random

/**
 * Generates lesson-scoped quiz questions for each of the 60 Grade 1–6 lessons.
 * Target items always come from the active lesson, while distractors prioritize
 * same-grade and already-progressed lessons so quizzes stay aligned with learning progress.
 */
object QuizBuilder {

    private data class DistractorPool<T>(
        val items: List<T>,
        val progressedCount: Int
    )

    private val curatedFillInBlankByLesson: Map<String, List<FillInBlankItem>> by lazy {
        (FillInBlankGrade1To3Data.items + FillInBlankGrade4To6Data.items).groupBy { it.lessonId }
    }

    fun buildLessonQuestions(
        targetLesson: LessonEntry,
        allLessons: List<LessonEntry>,
        mode: QuizMode,
        random: Random = Random.Default
    ): List<QuizQuestion> {
        val grade = targetLesson.grade
        val lessonNumber = targetLesson.lessonNumber

        val charDistractorPool = buildCharDistractorPool(targetLesson, allLessons)
        val vocabDistractorPool = buildVocabDistractorPool(targetLesson, allLessons)

        val lessonChars = targetLesson.characters.shuffled(random)
        val lessonVocab = targetLesson.vocabulary.shuffled(random)
        val fillItems = getFillInBlankItemsForLesson(targetLesson, charDistractorPool, random)

        return when (mode) {
            QuizMode.MIXED_LESSON -> {
                val listenChars = lessonChars.take(2)
                val meaningChars = lessonChars.drop(2).take(2)
                val vocabItems = lessonVocab.take(2)
                val selectedFillItems = fillItems.shuffled(random).take(2)

                val listenQs = listenChars.mapIndexed { idx, target ->
                    buildListenQuestion(
                        id = "${targetLesson.id}_mix_l_$idx",
                        target = target,
                        distractorPool = charDistractorPool,
                        grade = grade,
                        lessonNumber = lessonNumber,
                        random = random
                    )
                }
                val meaningQs = meaningChars.mapIndexed { idx, target ->
                    buildMeaningQuestion(
                        id = "${targetLesson.id}_mix_m_$idx",
                        target = target,
                        distractorPool = charDistractorPool,
                        grade = grade,
                        lessonNumber = lessonNumber,
                        random = random
                    )
                }
                val vocabQs = vocabItems.mapIndexed { idx, target ->
                    buildVocabQuestion(
                        id = "${targetLesson.id}_mix_v_$idx",
                        target = target,
                        distractorPool = vocabDistractorPool,
                        grade = grade,
                        lessonNumber = lessonNumber,
                        random = random
                    )
                }
                val fillQs = selectedFillItems.mapIndexed { idx, item ->
                    buildFillInBlankQuestion(
                        id = "${targetLesson.id}_mix_fb_$idx",
                        item = item,
                        grade = grade,
                        lessonNumber = lessonNumber,
                        random = random
                    )
                }
                val pictureItems = PictureMatchGrade1To2Data.byLessonId[targetLesson.id].orEmpty()
                val pictureQs = pictureItems.shuffled(random).take(2).mapIndexed { idx, item ->
                    buildPictureMatchQuestion(
                        id = "${targetLesson.id}_mix_pm_$idx",
                        item = item,
                        grade = grade,
                        lessonNumber = lessonNumber,
                        random = random
                    )
                }
                listenQs + meaningQs + vocabQs + fillQs + pictureQs
            }

            QuizMode.LISTEN_AND_CHOOSE -> lessonChars.mapIndexed { idx, target ->
                buildListenQuestion(
                    id = "${targetLesson.id}_listen_$idx",
                    target = target,
                    distractorPool = charDistractorPool,
                    grade = grade,
                    lessonNumber = lessonNumber,
                    random = random
                )
            }

            QuizMode.MEANING_MATCH -> lessonChars.mapIndexed { idx, target ->
                buildMeaningQuestion(
                    id = "${targetLesson.id}_meaning_$idx",
                    target = target,
                    distractorPool = charDistractorPool,
                    grade = grade,
                    lessonNumber = lessonNumber,
                    random = random
                )
            }

            QuizMode.VOCAB_CHALLENGE -> lessonVocab.mapIndexed { idx, target ->
                buildVocabQuestion(
                    id = "${targetLesson.id}_vocab_$idx",
                    target = target,
                    distractorPool = vocabDistractorPool,
                    grade = grade,
                    lessonNumber = lessonNumber,
                    random = random
                )
            }

            QuizMode.FILL_IN_BLANK -> fillItems.shuffled(random).take(MAX_STANDALONE_FILL_IN_BLANK).mapIndexed { idx, item ->
                buildFillInBlankQuestion(
                    id = "${targetLesson.id}_fb_$idx",
                    item = item,
                    grade = grade,
                    lessonNumber = lessonNumber,
                    random = random
                )
            }

            QuizMode.LOOK_AND_CIRCLE -> {
                val pictureItems = PictureMatchGrade1To2Data.byLessonId[targetLesson.id].orEmpty()
                pictureItems.shuffled(random).mapIndexed { idx, item ->
                    buildPictureMatchQuestion(
                        id = "${targetLesson.id}_pm_$idx",
                        item = item,
                        grade = grade,
                        lessonNumber = lessonNumber,
                        random = random
                    )
                }
            }
        }
    }

    private const val MAX_STANDALONE_FILL_IN_BLANK = 6
    private const val PICTURE_MATCH_OPTION_COUNT = 4

    private val allPictureChoices: List<PictureChoice> by lazy {
        PictureMatchGrade1To2Data.items
            .flatMap { listOf(it.correct, it.distractor) }
            .distinctBy { it.wordZh }
    }

    private fun buildPictureMatchQuestion(
        id: String,
        item: PictureMatchItem,
        grade: Int,
        lessonNumber: Int,
        random: Random
    ): QuizQuestion {
        val baseChoices = listOf(item.correct, item.distractor)
        val usedWords = baseChoices.map { it.wordZh }.toMutableSet()
        val usedZhuyin = baseChoices.map { it.zhuyin }.toMutableSet()
        val usedPictograms = baseChoices.map { it.pictogram }.toMutableSet()

        val extraDistractors = allPictureChoices
            .shuffled(random)
            .filter { candidate ->
                candidate.wordZh !in usedWords &&
                    candidate.zhuyin !in usedZhuyin &&
                    candidate.pictogram !in usedPictograms &&
                    usedWords.add(candidate.wordZh) &&
                    usedZhuyin.add(candidate.zhuyin) &&
                    usedPictograms.add(candidate.pictogram)
            }
            .take((PICTURE_MATCH_OPTION_COUNT - baseChoices.size).coerceAtLeast(0))

        val options = (baseChoices + extraDistractors)
            .shuffled(random)
            .map { choice ->
                QuizOption(
                    id = choice.id,
                    primaryText = choice.zhuyin,
                    secondaryText = choice.meaningVi,
                    pictogram = choice.pictogram,
                    wordZh = choice.wordZh
                )
            }
        return QuizQuestion(
            id = id,
            promptZh = item.targetChar,
            promptZhuyin = item.targetZhuyin,
            promptVi = "Nhìn chữ Hán và khoanh tròn hình đúng (Lớp $grade · Bài $lessonNumber)",
            ttsText = item.correct.wordZh,
            mode = QuizMode.LOOK_AND_CIRCLE,
            options = options,
            correctOptionId = item.correct.id,
            explanationVi = "${item.targetChar} (${item.targetZhuyin}): ${item.correct.wordZh} (${item.correct.meaningVi})\n${item.contrastNoteVi}"
        )
    }

    private fun getFillInBlankItemsForLesson(
        targetLesson: LessonEntry,
        charDistractorPool: DistractorPool<CharacterEntry>,
        random: Random
    ): List<FillInBlankItem> {
        val curated = curatedFillInBlankByLesson[targetLesson.id].orEmpty()
        val seenKeys = mutableSetOf<Pair<String, String>>()
        curated.forEach { seenKeys.add(it.answerChar to it.fullSentenceZh.trim()) }

        val derived = mutableListOf<FillInBlankItem>()
        var autoIdx = 0

        fun addDerivedIfValid(target: CharacterEntry, textZh: String, hintVi: String, fullVi: String) {
            val cleanText = textZh.trim()
            if (target.char.length != 1) return
            val targetChar = target.char[0]
            if (cleanText.count { it == targetChar } != 1) return
            val key = target.char to cleanText
            if (!seenKeys.add(key)) return

            val blanked = cleanText.replaceFirst(target.char, "□")
            if ('□' !in blanked) return
            val distractors = pickCharDistractors(target, charDistractorPool, random).map {
                Triple(it.char, it.zhuyin, it.meaningVi)
            }
            if (distractors.size < 3) return
            derived.add(
                FillInBlankItem(
                    id = "${targetLesson.id}_auto_fb_${autoIdx++}",
                    lessonId = targetLesson.id,
                    sentenceWithBlank = blanked,
                    answerChar = target.char,
                    answerZhuyin = target.zhuyin,
                    answerMeaningVi = target.meaningVi,
                    distractors = distractors,
                    hintVi = hintVi.trim().ifBlank { target.meaningVi },
                    fullSentenceVi = fullVi.trim().ifBlank { target.meaningVi }
                )
            )
        }

        // Derive authentic cloze items from lesson reading sentences
        targetLesson.reading?.sentences.orEmpty().forEach { sentence ->
            if (sentence.textZh.length >= 4) {
                targetLesson.characters.forEach { ch ->
                    addDerivedIfValid(ch, sentence.textZh, sentence.textVi, sentence.textVi)
                }
            }
        }

        // Derive from vocabulary example sentences
        targetLesson.vocabulary.forEach { vocab ->
            if (vocab.sentenceZh.length >= 4) {
                targetLesson.characters.forEach { ch ->
                    addDerivedIfValid(ch, vocab.sentenceZh, vocab.sentenceVi, vocab.sentenceVi)
                }
            }
        }

        // Derive from character example words
        targetLesson.characters.forEach { ch ->
            if (ch.exampleWord.length >= 2) {
                addDerivedIfValid(ch, ch.exampleWord, ch.exampleWordVi, ch.exampleWordVi)
            }
        }

        val combined = curated + derived
        if (combined.isNotEmpty()) return combined

        // Fallback for synthetic lessons without matching sentences
        return targetLesson.characters.take(2).mapIndexed { idx, ch ->
            val distractors = pickCharDistractors(ch, charDistractorPool, random).map {
                Triple(it.char, it.zhuyin, it.meaningVi)
            }
            val wordWithBlank = ch.exampleWord.replaceFirst(ch.char, "□")
            FillInBlankItem(
                id = "${targetLesson.id}_fallback_fb_$idx",
                lessonId = targetLesson.id,
                sentenceWithBlank = if ("□" in wordWithBlank) wordWithBlank else "□",
                answerChar = ch.char,
                answerZhuyin = ch.zhuyin,
                answerMeaningVi = ch.meaningVi,
                distractors = distractors,
                hintVi = ch.exampleWordVi,
                fullSentenceVi = ch.exampleWordVi
            )
        }
    }

    private fun buildFillInBlankQuestion(
        id: String,
        item: FillInBlankItem,
        grade: Int,
        lessonNumber: Int,
        random: Random
    ): QuizQuestion {
        val allChoices = (listOf(Triple(item.answerChar, item.answerZhuyin, item.answerMeaningVi)) + item.distractors)
            .distinctBy { it.first }
            .shuffled(random)
        val options = allChoices.map { (ch, zy, meaning) ->
            QuizOption(
                id = ch,
                primaryText = ch,
                secondaryText = "$zy · $meaning"
            )
        }
        return QuizQuestion(
            id = id,
            promptZh = item.sentenceWithBlank,
            promptZhuyin = "Lớp $grade · Bài $lessonNumber",
            promptVi = "Chọn chữ đúng điền vào chỗ trống:\n${item.hintVi}",
            ttsText = item.fullSentenceZh,
            mode = QuizMode.FILL_IN_BLANK,
            options = options,
            correctOptionId = item.answerChar,
            explanationVi = "${item.fullSentenceZh}\n(${item.answerChar}: ${item.answerZhuyin} · ${item.answerMeaningVi})\n${item.fullSentenceVi}"
        )
    }

    private fun buildCharDistractorPool(
        targetLesson: LessonEntry,
        allLessons: List<LessonEntry>
    ): DistractorPool<CharacterEntry> {
        val progressedSameGrade = allLessons
            .filter { it.grade == targetLesson.grade && it.lessonNumber <= targetLesson.lessonNumber && it.id != targetLesson.id }
            .flatMap { it.characters }
            .distinctBy { it.char }
        val restSameGrade = allLessons
            .filter { it.grade == targetLesson.grade && it.lessonNumber > targetLesson.lessonNumber }
            .flatMap { it.characters }
        val otherGrades = allLessons
            .filter { it.grade != targetLesson.grade }
            .sortedBy { kotlin.math.abs(it.grade - targetLesson.grade) }
            .flatMap { it.characters }
        val items = (progressedSameGrade + restSameGrade + otherGrades).distinctBy { it.char }
        return DistractorPool(items = items, progressedCount = progressedSameGrade.size)
    }

    private fun buildVocabDistractorPool(
        targetLesson: LessonEntry,
        allLessons: List<LessonEntry>
    ): DistractorPool<VocabEntry> {
        val progressedSameGrade = allLessons
            .filter { it.grade == targetLesson.grade && it.lessonNumber <= targetLesson.lessonNumber && it.id != targetLesson.id }
            .flatMap { it.vocabulary }
            .distinctBy { it.id }
        val restSameGrade = allLessons
            .filter { it.grade == targetLesson.grade && it.lessonNumber > targetLesson.lessonNumber }
            .flatMap { it.vocabulary }
        val otherGrades = allLessons
            .filter { it.grade != targetLesson.grade }
            .sortedBy { kotlin.math.abs(it.grade - targetLesson.grade) }
            .flatMap { it.vocabulary }
        val items = (progressedSameGrade + restSameGrade + otherGrades).distinctBy { it.id }
        return DistractorPool(items = items, progressedCount = progressedSameGrade.size)
    }

    private fun pickCharDistractors(
        target: CharacterEntry,
        pool: DistractorPool<CharacterEntry>,
        random: Random
    ): List<CharacterEntry> {
        val candidates = pool.items.filter { it.char != target.char }
        // Prioritize all progressed same-grade candidates up to the full pool; keep minimum 12-item bucket for early lessons.
        val bucketSize = maxOf(12, pool.progressedCount).coerceAtMost(candidates.size)
        val primaryBucket = candidates.take(bucketSize).shuffled(random)
        return (primaryBucket + candidates.drop(bucketSize).shuffled(random)).take(3)
    }

    private fun pickVocabDistractors(
        target: VocabEntry,
        pool: DistractorPool<VocabEntry>,
        random: Random
    ): List<VocabEntry> {
        val candidates = pool.items.filter { it.id != target.id }
        val bucketSize = maxOf(10, pool.progressedCount).coerceAtMost(candidates.size)
        val primaryBucket = candidates.take(bucketSize).shuffled(random)
        return (primaryBucket + candidates.drop(bucketSize).shuffled(random)).take(3)
    }

    private fun buildListenQuestion(
        id: String,
        target: CharacterEntry,
        distractorPool: DistractorPool<CharacterEntry>,
        grade: Int,
        lessonNumber: Int,
        random: Random
    ): QuizQuestion {
        val distractors = pickCharDistractors(target, distractorPool, random)
        val options = (listOf(target) + distractors).shuffled(random).map {
            QuizOption(
                id = it.char,
                primaryText = it.char,
                secondaryText = it.zhuyin
            )
        }
        return QuizQuestion(
            id = id,
            promptZh = "聽發音，選出正確的國字",
            promptZhuyin = "Lớp $grade · Bài $lessonNumber",
            promptVi = "Nghe phát âm và chọn chữ Hán đúng (Lớp $grade · Bài $lessonNumber)",
            ttsText = target.char,
            mode = QuizMode.LISTEN_AND_CHOOSE,
            options = options,
            correctOptionId = target.char,
            explanationVi = "${target.char} (${target.zhuyin} / ${target.pinyin}) · 聯想詞 (Hán-Việt): ${target.hanVietHint.ifBlank { target.hanViet }} · ${target.meaningVi}"
        )
    }

    private fun buildMeaningQuestion(
        id: String,
        target: CharacterEntry,
        distractorPool: DistractorPool<CharacterEntry>,
        grade: Int,
        lessonNumber: Int,
        random: Random
    ): QuizQuestion {
        val distractors = pickCharDistractors(target, distractorPool, random)
        val options = (listOf(target) + distractors).shuffled(random).map {
            val hvText = if (it.hanVietHint.isNotBlank()) {
                "聯想詞 (Hán-Việt): ${it.hanVietHint}"
            } else {
                "漢越音 (Âm Hán-Việt): ${it.hanViet}"
            }
            QuizOption(
                id = it.char,
                primaryText = it.meaningVi,
                secondaryText = hvText
            )
        }
        return QuizQuestion(
            id = id,
            promptZh = target.char,
            promptZhuyin = target.zhuyin,
            promptVi = "Chọn nghĩa tiếng Việt đúng (Lớp $grade · Bài $lessonNumber)",
            ttsText = target.char,
            mode = QuizMode.MEANING_MATCH,
            options = options,
            correctOptionId = target.char,
            explanationVi = "${target.char} (${target.zhuyin}) nghĩa là '${target.meaningVi}'. Ví dụ: ${target.exampleWord} (${target.exampleWordVi})"
        )
    }

    private fun buildVocabQuestion(
        id: String,
        target: VocabEntry,
        distractorPool: DistractorPool<VocabEntry>,
        grade: Int,
        lessonNumber: Int,
        random: Random
    ): QuizQuestion {
        val distractors = pickVocabDistractors(target, distractorPool, random)
        val options = (listOf(target) + distractors).shuffled(random).map {
            QuizOption(
                id = it.id,
                primaryText = it.meaningVi,
                secondaryText = "${it.word} (${it.zhuyin}) · 漢越音 (Âm Hán-Việt): ${it.hanViet}"
            )
        }
        return QuizQuestion(
            id = id,
            promptZh = target.word,
            promptZhuyin = target.zhuyin,
            promptVi = if (target.isIdiom) {
                "Chọn nghĩa đúng cho thành ngữ (Lớp $grade · Bài $lessonNumber)"
            } else {
                "Chọn nghĩa đúng cho từ vựng (Lớp $grade · Bài $lessonNumber)"
            },
            ttsText = target.word,
            mode = QuizMode.VOCAB_CHALLENGE,
            options = options,
            correctOptionId = target.id,
            explanationVi = "${target.word} (${target.zhuyin} / ${target.pinyin}): ${target.meaningVi}\n漢越音 (Âm Hán-Việt): ${target.hanViet}\nVí dụ: ${target.sentenceZh} (${target.sentenceVi})"
        )
    }
}
