package com.example.viewmodel

import com.example.data.FillInBlankGrade1To3Data
import com.example.data.FillInBlankGrade4To6Data
import com.example.data.FillInBlankItem
import com.example.data.PictureMatchGrade1To2Data
import com.example.model.CharacterEntry
import com.example.model.LessonEntry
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

        // Prioritize distractors from same grade up to the current lesson, then rest of grade, then adjacent grades.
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

            QuizMode.FILL_IN_BLANK -> fillItems.shuffled(random).mapIndexed { idx, item ->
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

    private fun buildPictureMatchQuestion(
        id: String,
        item: PictureMatchItem,
        grade: Int,
        lessonNumber: Int,
        random: Random
    ): QuizQuestion {
        val options = listOf(item.correct, item.distractor)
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
        charDistractorPool: List<CharacterEntry>,
        random: Random
    ): List<FillInBlankItem> {
        val curated = curatedFillInBlankByLesson[targetLesson.id]
        if (!curated.isNullOrEmpty()) return curated

        // Fallback for synthetic/test lessons not present in the curated bank
        return targetLesson.characters.take(2).mapIndexed { idx, ch ->
            val distractors = pickCharDistractors(ch, charDistractorPool, random).map {
                Triple(it.char, it.zhuyin, it.meaningVi)
            }
            val wordWithBlank = ch.exampleWord.replaceFirst(ch.char, "□")
            FillInBlankItem(
                id = "${targetLesson.id}_auto_fb_$idx",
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
    ): List<CharacterEntry> {
        val progressedSameGrade = allLessons
            .filter { it.grade == targetLesson.grade && it.lessonNumber <= targetLesson.lessonNumber && it.id != targetLesson.id }
            .flatMap { it.characters }
        val restSameGrade = allLessons
            .filter { it.grade == targetLesson.grade && it.lessonNumber > targetLesson.lessonNumber }
            .flatMap { it.characters }
        val otherGrades = allLessons
            .filter { it.grade != targetLesson.grade }
            .sortedBy { kotlin.math.abs(it.grade - targetLesson.grade) }
            .flatMap { it.characters }
        return (progressedSameGrade + restSameGrade + otherGrades).distinctBy { it.char }
    }

    private fun buildVocabDistractorPool(
        targetLesson: LessonEntry,
        allLessons: List<LessonEntry>
    ): List<VocabEntry> {
        val progressedSameGrade = allLessons
            .filter { it.grade == targetLesson.grade && it.lessonNumber <= targetLesson.lessonNumber && it.id != targetLesson.id }
            .flatMap { it.vocabulary }
        val restSameGrade = allLessons
            .filter { it.grade == targetLesson.grade && it.lessonNumber > targetLesson.lessonNumber }
            .flatMap { it.vocabulary }
        val otherGrades = allLessons
            .filter { it.grade != targetLesson.grade }
            .sortedBy { kotlin.math.abs(it.grade - targetLesson.grade) }
            .flatMap { it.vocabulary }
        return (progressedSameGrade + restSameGrade + otherGrades).distinctBy { it.id }
    }

    private fun pickCharDistractors(
        target: CharacterEntry,
        pool: List<CharacterEntry>,
        random: Random
    ): List<CharacterEntry> {
        val candidates = pool.filter { it.char != target.char }
        val primaryBucket = candidates.take(12).shuffled(random)
        return (primaryBucket + candidates.drop(12).shuffled(random)).take(3)
    }

    private fun pickVocabDistractors(
        target: VocabEntry,
        pool: List<VocabEntry>,
        random: Random
    ): List<VocabEntry> {
        val candidates = pool.filter { it.id != target.id }
        val primaryBucket = candidates.take(10).shuffled(random)
        return (primaryBucket + candidates.drop(10).shuffled(random)).take(3)
    }

    private fun buildListenQuestion(
        id: String,
        target: CharacterEntry,
        distractorPool: List<CharacterEntry>,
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
        distractorPool: List<CharacterEntry>,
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
        distractorPool: List<VocabEntry>,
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
