package com.example

import com.example.data.FillInBlankGrade1To3Data
import com.example.data.FillInBlankGrade4To6Data
import com.example.data.UserPreferencesRepository
import com.example.model.CharacterEntry
import com.example.model.LessonEntry
import com.example.model.QuizMode
import com.example.model.VocabEntry
import com.example.viewmodel.QuizBuilder
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File
import kotlin.random.Random

class QuizBuilderTest {

    private fun makeChar(grade: Int, lessonTag: String, idx: Int): CharacterEntry = CharacterEntry(
        char = "${lessonTag}字$idx",
        zhuyin = "ㄗˋ",
        pinyin = "zì",
        hanViet = "Tự$idx",
        hanVietHint = "văn 〔tự〕 ($lessonTag$idx)",
        meaningVi = "Nghĩa $lessonTag-$idx",
        meaningZh = "義 $lessonTag-$idx",
        radical = "子",
        strokeCount = 6,
        grade = grade,
        unitTitleVi = "Bài $lessonTag",
        unitTitleZh = "第$lessonTag",
        exampleWord = "${lessonTag}詞$idx",
        exampleWordZhuyin = "ㄘˊ",
        exampleWordVi = "Ví dụ $lessonTag-$idx"
    )

    private fun makeVocab(grade: Int, lessonId: String, idx: Int): VocabEntry = VocabEntry(
        id = "${lessonId}_v$idx",
        word = "${lessonId}詞$idx",
        zhuyin = "ㄘˊ",
        pinyin = "cí",
        hanViet = "từ 〔ngữ〕",
        meaningVi = "Từ nghĩa $lessonId-$idx",
        categoryVi = if (idx == 2) "Thành ngữ" else "Từ vựng",
        categoryZh = if (idx == 2) "成語" else "詞彙",
        grade = grade,
        isIdiom = idx == 2,
        sentenceZh = "例句 $lessonId-$idx",
        sentenceZhuyin = "ㄌㄧˋ ㄐㄩˋ",
        sentenceVi = "Câu ví dụ $lessonId-$idx"
    )

    private fun makeLesson(grade: Int, lessonNumber: Int): LessonEntry {
        val id = "g${grade}_l$lessonNumber"
        return LessonEntry(
            id = id,
            grade = grade,
            lessonNumber = lessonNumber,
            titleZh = "第${lessonNumber}課",
            titleVi = "Bài $lessonNumber",
            themeVi = "Chủ đề $grade-$lessonNumber",
            grammarNoteVi = "Ghi chú $grade-$lessonNumber",
            characters = (1..4).map { makeChar(grade, id, it) },
            vocabulary = (1..2).map { makeVocab(grade, id, it) }
        )
    }

    private fun buildAll60Lessons(): List<LessonEntry> =
        (1..6).flatMap { grade ->
            (1..10).map { lessonNumber -> makeLesson(grade, lessonNumber) }
        }

    @Test
    fun all60LessonsGenerateValidMixedQuizzesScopedToLesson() {
        val allLessons = buildAll60Lessons()
        assertEquals(60, allLessons.size)

        allLessons.forEachIndexed { i, target ->
            val questions = QuizBuilder.buildLessonQuestions(
                targetLesson = target,
                allLessons = allLessons,
                mode = QuizMode.MIXED_LESSON,
                random = Random(100 + i)
            )
            val expectedPictureCount = if (target.grade <= 2) 2 else 0
            val expectedTotal = 8 + expectedPictureCount
            assertEquals("Expected $expectedTotal mixed questions for ${target.id}", expectedTotal, questions.size)
            assertEquals(2, questions.count { it.mode == QuizMode.LISTEN_AND_CHOOSE })
            assertEquals(2, questions.count { it.mode == QuizMode.MEANING_MATCH })
            assertEquals(2, questions.count { it.mode == QuizMode.VOCAB_CHALLENGE })
            assertEquals(2, questions.count { it.mode == QuizMode.FILL_IN_BLANK })
            assertEquals(expectedPictureCount, questions.count { it.mode == QuizMode.LOOK_AND_CIRCLE })

            val targetCharIds = target.characters.map { it.char }.toSet()
            val targetVocabIds = target.vocabulary.map { it.id }.toSet()

            questions.forEach { q ->
                val expectedOpts = if (q.mode == QuizMode.LOOK_AND_CIRCLE) 2 else 4
                assertEquals("Each question must have $expectedOpts options for ${q.id}", expectedOpts, q.options.size)
                assertEquals("Option IDs must be unique", expectedOpts, q.options.map { it.id }.toSet().size)
                assertTrue(
                    "Correct option must exist in options for ${q.id}",
                    q.options.any { it.id == q.correctOptionId }
                )
                when (q.mode) {
                    QuizMode.VOCAB_CHALLENGE -> assertTrue(
                        "Vocab target must belong to ${target.id}",
                        q.correctOptionId in targetVocabIds
                    )
                    QuizMode.FILL_IN_BLANK -> {
                        assertTrue("Blank marker □ missing in ${q.id}: ${q.promptZh}", "□" in q.promptZh)
                        assertTrue(
                            "Full TTS sentence must replace □ for ${q.id}",
                            "□" !in q.ttsText && q.correctOptionId in q.ttsText
                        )
                    }
                    QuizMode.LOOK_AND_CIRCLE -> {
                        assertTrue("Expected Grade 1-2 lesson for ${q.id}", target.grade <= 2)
                        assertTrue("Pictograms required for ${q.id}", q.options.all { it.pictogram.isNotBlank() && it.wordZh.isNotBlank() })
                    }
                    else -> assertTrue(
                        "Char target must belong to ${target.id}",
                        q.correctOptionId in targetCharIds
                    )
                }
            }
        }
    }

    @Test
    fun individualModesReturnExpectedQuestionCounts() {
        val allLessons = buildAll60Lessons()
        val target = allLessons.first { it.id == "g3_l5" }

        val listenQs = QuizBuilder.buildLessonQuestions(
            targetLesson = target,
            allLessons = allLessons,
            mode = QuizMode.LISTEN_AND_CHOOSE,
            random = Random(42)
        )
        assertEquals(4, listenQs.size)
        assertTrue(listenQs.all { it.mode == QuizMode.LISTEN_AND_CHOOSE })

        val meaningQs = QuizBuilder.buildLessonQuestions(
            targetLesson = target,
            allLessons = allLessons,
            mode = QuizMode.MEANING_MATCH,
            random = Random(42)
        )
        assertEquals(4, meaningQs.size)
        assertTrue(meaningQs.all { it.mode == QuizMode.MEANING_MATCH })

        val vocabQs = QuizBuilder.buildLessonQuestions(
            targetLesson = target,
            allLessons = allLessons,
            mode = QuizMode.VOCAB_CHALLENGE,
            random = Random(42)
        )
        assertEquals(target.vocabulary.size, vocabQs.size)
        assertTrue(vocabQs.all { it.mode == QuizMode.VOCAB_CHALLENGE })

        val fillQs = QuizBuilder.buildLessonQuestions(
            targetLesson = target,
            allLessons = allLessons,
            mode = QuizMode.FILL_IN_BLANK,
            random = Random(42)
        )
        assertEquals(2, fillQs.size)
        assertTrue(fillQs.all { it.mode == QuizMode.FILL_IN_BLANK })

        val g1Target = allLessons.first { it.id == "g1_l8" }
        val pictureQs = QuizBuilder.buildLessonQuestions(
            targetLesson = g1Target,
            allLessons = allLessons,
            mode = QuizMode.LOOK_AND_CIRCLE,
            random = Random(42)
        )
        assertEquals(4, pictureQs.size)
        assertTrue(pictureQs.all { it.mode == QuizMode.LOOK_AND_CIRCLE && it.options.size == 2 })
    }

    @Test
    fun curatedFillInBlankCoversAll60LessonsWithValidLessonCharsAndOptions() {
        val allItems = FillInBlankGrade1To3Data.items + FillInBlankGrade4To6Data.items
        assertEquals("Expected 120 curated fill-in-the-blank items", 120, allItems.size)
        assertEquals("All item IDs must be unique", 120, allItems.map { it.id }.toSet().size)

        val raw = listOf(
            File("src/main/assets/grades_curriculum.json"),
            File("app/src/main/assets/grades_curriculum.json")
        ).firstOrNull { it.exists() }?.readText(Charsets.UTF_8)
            ?: error("Could not locate grades_curriculum.json")

        val lessonIdRegex = Regex("\"id\"\\s*:\\s*\"(g\\d+_l\\d+)\"")
        val charRegex = Regex("\"char\"\\s*:\\s*\"([^\"]+)\"")
        val matches = lessonIdRegex.findAll(raw).toList()
        val lessonChars = mutableMapOf<String, Set<String>>()
        for (i in matches.indices) {
            val start = matches[i].range.first
            val end = if (i + 1 < matches.size) matches[i + 1].range.first else raw.length
            val block = raw.substring(start, end)
            val id = matches[i].groupValues[1]
            lessonChars[id] = charRegex.findAll(block).map { it.groupValues[1] }.toSet()
        }

        val expectedLessonIds = (1..6).flatMap { g -> (1..10).map { l -> "g${g}_l$l" } }.toSet()
        val byLesson = allItems.groupBy { it.lessonId }
        assertEquals("Curated fill-in-the-blank must cover all 60 lessons", expectedLessonIds, byLesson.keys)

        val validZy = Regex("^[\\u3100-\\u312Fˊˇˋ˙]+$")
        val trailingDot = Regex("[\\u3100-\\u312F]+˙")

        byLesson.forEach { (lessonId, items) ->
            assertEquals("Lesson $lessonId must have 2 fill-in-the-blank items", 2, items.size)
            val validChars = lessonChars.getValue(lessonId)
            items.forEach { item ->
                assertEquals("Item ${item.id} must have exactly one □", 1, item.sentenceWithBlank.count { it == '□' })
                assertTrue(
                    "Answer '${item.answerChar}' for ${item.id} must belong to lesson $lessonId chars $validChars",
                    item.answerChar in validChars
                )
                assertEquals("Item ${item.id} must have 3 distractors", 3, item.distractors.size)
                val allOpts = listOf(item.answerChar) + item.distractors.map { it.first }
                assertEquals("Item ${item.id} options must be 4 unique chars: $allOpts", 4, allOpts.toSet().size)
                assertTrue("Item ${item.id} answerZhuyin invalid: ${item.answerZhuyin}", validZy.matches(item.answerZhuyin) && !trailingDot.containsMatchIn(item.answerZhuyin))
                item.distractors.forEach { (dChar, dZy, dMeaning) ->
                    assertTrue("Distractor $dChar invalid Zhuyin '$dZy' in ${item.id}", validZy.matches(dZy) && !trailingDot.containsMatchIn(dZy))
                    assertTrue("Distractor $dChar missing meaning in ${item.id}", dMeaning.isNotBlank())
                }
                assertTrue("Missing hintVi in ${item.id}", item.hintVi.isNotBlank())
                assertTrue("Missing fullSentenceVi in ${item.id}", item.fullSentenceVi.isNotBlank())
            }
        }

        // Spot-check the user's exact example style
        val appleItem = allItems.first { it.id == "g2_l4_fb1" }
        assertEquals("小妹喜歡□蘋果。", appleItem.sentenceWithBlank)
        assertEquals("吃", appleItem.answerChar)
        assertEquals(setOf("打", "吃", "玩", "爬"), (listOf(appleItem.answerChar) + appleItem.distractors.map { it.first }).toSet())
    }

    @Test
    fun distractorsPrioritizeSameGradeProgressedLessons() {
        val allLessons = buildAll60Lessons()
        val target = allLessons.first { it.id == "g2_l4" }
        val progressedIds = setOf("g2_l1", "g2_l2", "g2_l3")

        val questions = QuizBuilder.buildLessonQuestions(
            targetLesson = target,
            allLessons = allLessons,
            mode = QuizMode.LISTEN_AND_CHOOSE,
            random = Random(7)
        )

        questions.forEach { q ->
            val distractors = q.options.filter { it.id != q.correctOptionId }
            assertEquals(3, distractors.size)
            distractors.forEach { opt ->
                assertTrue(
                    "Distractor ${opt.id} should come from progressed same-grade lessons (g2_l1..g2_l3)",
                    progressedIds.any { opt.id.startsWith(it) }
                )
            }
        }
    }

    @Test
    fun scoreEncodingRoundTripsClampsAndIgnoresInvalidEntries() {
        assertEquals(67, UserPreferencesRepository.PASS_THRESHOLD_PERCENT)

        val encoded = UserPreferencesRepository.encodeScores(
            mapOf("g2_l3" to 83, "g1_l1" to 150, "g6_l10" to -10)
        )
        assertEquals("g1_l1:100,g2_l3:83,g6_l10:0", encoded)

        val decoded = UserPreferencesRepository.decodeScores("g1_l1:100,bad,g2_l3:abc,:50,g3_l2:120,g4_l1:-5")
        assertEquals(
            mapOf("g1_l1" to 100, "g3_l2" to 100, "g4_l1" to 0),
            decoded
        )
        assertTrue(UserPreferencesRepository.decodeScores(null).isEmpty())
        assertTrue(UserPreferencesRepository.decodeScores("   ").isEmpty())
    }
}
