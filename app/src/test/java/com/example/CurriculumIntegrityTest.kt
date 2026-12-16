package com.example

import com.example.data.Grade1To3CurriculumData
import com.example.data.Grade4To6CurriculumData
import com.example.data.RadicalsCurriculumData
import com.example.data.ZhuyinCurriculumData
import com.example.model.ZhuyinCategory
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.File

class CurriculumIntegrityTest {

    private data class ParsedLessonMeta(
        val id: String,
        val grade: Int,
        val lessonNumber: Int,
        val charCount: Int,
        val vocabCount: Int,
        val hasReading: Boolean,
        val readingSentenceCount: Int,
        val annotatedTokenCount: Int
    )

    private data class ParsedCharMeta(
        val char: String,
        val strokeCount: Int
    )

    private fun locateAsset(fileName: String): File {
        val candidatePaths = listOf(
            File("src/main/assets/$fileName"),
            File("app/src/main/assets/$fileName")
        )
        return candidatePaths.firstOrNull { it.exists() }
            ?: error("Could not locate $fileName in ${File(".").absolutePath}")
    }

    private fun locateRawAudio(resName: String): File {
        val candidatePaths = listOf(
            File("src/main/res/raw/$resName.ogg"),
            File("app/src/main/res/raw/$resName.ogg")
        )
        return candidatePaths.firstOrNull { it.exists() }
            ?: error("Could not locate raw audio $resName.ogg in ${File(".").absolutePath}")
    }

    @Test
    fun zhuyinHasAll37SymbolsAnd5Tones() {
        val symbols = ZhuyinCurriculumData.symbols
        assertEquals(37, symbols.size)
        assertEquals(21, symbols.count { it.category == ZhuyinCategory.INITIAL })
        assertEquals(3, symbols.count { it.category == ZhuyinCategory.MEDIAL })
        assertEquals(13, symbols.count { it.category == ZhuyinCategory.FINAL })
        assertEquals(5, ZhuyinCurriculumData.tones.size)

        val uniqueAudioRes = symbols.map { it.audioResName }.toSet()
        assertEquals("Each of 37 Zhuyin symbols must map to a unique audio file", 37, uniqueAudioRes.size)

        val awkwardHanzi = setOf("玻", "嘚", "訥", "呵", "疵", "淤", "吖", "婀", "誒", "凹", "骯", "佛", "特", "勒", "日", "欸", "亨", "兒")
        symbols.forEach { sym ->
            assertTrue("Missing tip/reading for ${sym.symbol}", sym.readingNotation.isNotBlank() && sym.vietnameseTip.isNotBlank())
            assertTrue("Reading notation for ${sym.symbol} should mark Thanh 1", sym.readingNotation.contains("Thanh 1"))
            assertTrue(
                "Awkward Hanzi character leaked into readingNotation for ${sym.symbol}: ${sym.readingNotation}",
                awkwardHanzi.none { it in sym.readingNotation }
            )
            val audioFile = locateRawAudio(sym.audioResName)
            assertTrue("Audio file ${audioFile.name} must be non-empty", audioFile.length() > 4096)
            assertTrue(
                "Example word '${sym.exampleWord}' (${sym.exampleZhuyin}) for ${sym.symbol} must contain ${sym.symbol}",
                sym.symbol in sym.exampleZhuyin
            )
        }
    }

    private data class ParsedRadicalExample(
        val char: String,
        val zhuyin: String,
        val hanViet: String,
        val meaningVi: String
    )

    private data class ParsedRadical(
        val kangxiNumber: Int,
        val radical: String,
        val strokeCount: Int,
        val meaningVi: String,
        val examples: List<ParsedRadicalExample>
    )

    private data class ParsedRadicalLesson(
        val lessonNumber: Int,
        val titleZh: String,
        val titleVi: String,
        val radicals: List<ParsedRadical>
    )

    @Test
    fun radicalsHave214KangxiEntriesAcross10ProgressiveLessons() {
        val raw = locateAsset("radicals_curriculum.json").readText(Charsets.UTF_8)
        val parsedLessons = parseRadicalLessonsFromJson(raw)
        assertEquals("Expected 10 progressive radical lessons", 10, parsedLessons.size)

        val zhuyinRegex = Regex("^[\\u3100-\\u312Fˊˇˋ˙ ]+$")
        val allKangxi = mutableListOf<Int>()
        val allRadicals = mutableMapOf<String, List<String>>()
        var prevAvgStrokes = 0.0

        parsedLessons.forEachIndexed { i, lesson ->
            assertEquals("Lesson numbers must be 1..10 sequentially", i + 1, lesson.lessonNumber)
            assertTrue(lesson.titleZh.isNotBlank())
            assertTrue(lesson.titleVi.isNotBlank())
            assertTrue("Lesson ${lesson.lessonNumber} should have >= 20 radicals", lesson.radicals.size >= 20)

            var strokeSum = 0
            lesson.radicals.forEach { rad ->
                allKangxi.add(rad.kangxiNumber)
                strokeSum += rad.strokeCount
                assertTrue("Meaning missing for ${rad.radical}", rad.meaningVi.isNotBlank())
                assertTrue("Expected >= 3 examples for #${rad.kangxiNumber} ${rad.radical}", rad.examples.size >= 3)
                rad.examples.forEach { ex ->
                    assertTrue(
                        "Invalid Zhuyin '${ex.zhuyin}' for example '${ex.char}' under #${rad.kangxiNumber} ${rad.radical}",
                        zhuyinRegex.matches(ex.zhuyin)
                    )
                    assertTrue(ex.hanViet.isNotBlank())
                    assertTrue(ex.meaningVi.isNotBlank())
                }
                allRadicals[rad.radical] = rad.examples.map { it.char }
            }

            val avgStrokes = strokeSum.toDouble() / lesson.radicals.size
            assertTrue(
                "Lesson ${lesson.lessonNumber} average strokes ($avgStrokes) should increase from previous lesson ($prevAvgStrokes)",
                avgStrokes >= prevAvgStrokes
            )
            prevAvgStrokes = avgStrokes
        }

        assertEquals("Expected exact Kangxi #1..#214", (1..214).toList(), allKangxi)
        assertEquals("Expected 214 unique radical glyphs", 214, allRadicals.size)

        // Regression checks ensuring misclassified examples stay fixed
        assertTrue("聽 must not be under 口部", allRadicals.getValue("口").none { it == "聽" })
        assertTrue("肚 must not be under 月部", allRadicals.getValue("月").none { it == "肚" })
        assertTrue("歲 must not be under 山部", allRadicals.getValue("山").none { it == "歲" })
        assertTrue("問 must not be under 門部", allRadicals.getValue("門").none { it == "問" })
        assertTrue("句 must not be under 勹部", allRadicals.getValue("勹").none { it == "句" })
        assertTrue("壓 must not be under 厂部", allRadicals.getValue("厂").none { it == "壓" })
        assertTrue("冬 must not be under 夂部", allRadicals.getValue("夂").none { it == "冬" })
        assertTrue("棄 must not be under 廾部", allRadicals.getValue("廾").none { it == "棄" })
        assertTrue("網 must not be under 网部", allRadicals.getValue("网").none { it == "網" })
        assertTrue("裡 must not be under 里部", allRadicals.getValue("里").none { it == "裡" })
    }

    @Test
    fun grades1To6EachHave10ProgressiveLessonsWithCharactersAndVocabulary() {
        val levels = Grade1To3CurriculumData.gradeLevels + Grade4To6CurriculumData.gradeLevels
        assertEquals(listOf(1, 2, 3, 4, 5, 6), levels.map { it.grade })

        val raw = locateAsset("grades_curriculum.json").readText(Charsets.UTF_8)
        val parsedLessons = parseLessonsFromJson(raw)
        assertEquals("Expected 60 lessons across Grades 1-6", 60, parsedLessons.size)

        for (grade in 1..6) {
            val gradeLessons = parsedLessons.filter { it.grade == grade }.sortedBy { it.lessonNumber }
            assertEquals("Grade $grade must have 10 lessons", 10, gradeLessons.size)
            assertEquals((1..10).toList(), gradeLessons.map { it.lessonNumber })
            gradeLessons.forEach { lesson ->
                assertTrue("Lesson ${lesson.id} should have characters", lesson.charCount >= 4)
                assertTrue("Lesson ${lesson.id} should have vocabulary", lesson.vocabCount >= 2)
                assertTrue("Lesson ${lesson.id} must have reading passage", lesson.hasReading)
                assertTrue(
                    "Lesson ${lesson.id} must have >= 3 reading sentences",
                    lesson.readingSentenceCount >= 3
                )
                assertTrue(
                    "Lesson ${lesson.id} must have Zhuyin-annotated tokens",
                    lesson.annotatedTokenCount >= 12
                )
            }
        }
    }

    @Test
    fun strokesJsonCoversAllCurriculumGlyphsWithMatchingStrokeCounts() {
        val strokesRaw = locateAsset("strokes.json").readText(Charsets.UTF_8)
        val parsedCounts = parseStrokeCountsFromJson(strokesRaw)

        ZhuyinCurriculumData.symbols.forEach { sym ->
            val actual = parsedCounts[sym.symbol]
            assertTrue("Missing stroke data for Zhuyin ${sym.symbol}", actual != null)
            assertEquals("Stroke count mismatch for Zhuyin ${sym.symbol}", sym.strokeCount, actual)
        }

        val radicalLessons = parseRadicalLessonsFromJson(locateAsset("radicals_curriculum.json").readText(Charsets.UTF_8))
        val allRadicals = radicalLessons.flatMap { it.radicals }
        assertEquals(214, allRadicals.size)
        allRadicals.forEach { rad ->
            val actual = parsedCounts[rad.radical]
            assertTrue("Missing stroke data for Radical ${rad.radical}", actual != null)
            assertEquals("Stroke count mismatch for Radical ${rad.radical}", rad.strokeCount, actual)
        }

        RadicalsCurriculumData.radicals.forEach { rad ->
            val actual = parsedCounts[rad.radical]
            assertTrue("Missing stroke data for fallback Radical ${rad.radical}", actual != null)
            assertEquals("Stroke count mismatch for fallback Radical ${rad.radical}", rad.strokeCount, actual)
        }

        val curriculumRaw = locateAsset("grades_curriculum.json").readText(Charsets.UTF_8)
        val curriculumChars = parseCharsFromJson(curriculumRaw)
        assertEquals("Expected 240 unique lesson characters", 240, curriculumChars.map { it.char }.toSet().size)

        curriculumChars.forEach { ch ->
            val actual = parsedCounts[ch.char]
            assertTrue("Missing stroke data for Char ${ch.char}", actual != null)
            assertEquals("Stroke count mismatch for Char ${ch.char}", ch.strokeCount, actual)
        }
    }

    private fun parseRadicalLessonsFromJson(raw: String): List<ParsedRadicalLesson> {
        val lessonHeaderRegex = Regex("\"lessonNumber\"\\s*:\\s*(\\d+),\\s*\\n\\s*\"titleZh\"\\s*:\\s*\"([^\"]+)\",\\s*\\n\\s*\"titleVi\"\\s*:\\s*\"([^\"]+)\"")
        val radHeaderRegex = Regex("\"kangxiNumber\"\\s*:\\s*(\\d+),[\\s\\S]*?\"radical\"\\s*:\\s*\"([^\"]+)\",[\\s\\S]*?\"meaningVi\"\\s*:\\s*\"([^\"]+)\",\\s*\\n\\s*\"strokeCount\"\\s*:\\s*(\\d+)")
        val exRegex = Regex("\"char\"\\s*:\\s*\"([^\"]+)\",\\s*\\n\\s*\"zhuyin\"\\s*:\\s*\"([^\"]+)\",\\s*\\n\\s*\"hanViet\"\\s*:\\s*\"([^\"]+)\",\\s*\\n\\s*\"meaningVi\"\\s*:\\s*\"([^\"]+)\"")

        val lessonMatches = lessonHeaderRegex.findAll(raw).toList()
        return lessonMatches.mapIndexed { idx, lMatch ->
            val lStart = lMatch.range.first
            val lEnd = if (idx + 1 < lessonMatches.size) lessonMatches[idx + 1].range.first else raw.length
            val lessonBlock = raw.substring(lStart, lEnd)

            val radMatches = radHeaderRegex.findAll(lessonBlock).toList()
            val radicals = radMatches.mapIndexed { rIdx, rMatch ->
                val rStart = rMatch.range.first
                val rEnd = if (rIdx + 1 < radMatches.size) radMatches[rIdx + 1].range.first else lessonBlock.length
                val radBlock = lessonBlock.substring(rStart, rEnd)
                val examples = exRegex.findAll(radBlock).map { eMatch ->
                    ParsedRadicalExample(
                        char = eMatch.groupValues[1],
                        zhuyin = eMatch.groupValues[2],
                        hanViet = eMatch.groupValues[3],
                        meaningVi = eMatch.groupValues[4]
                    )
                }.toList()

                ParsedRadical(
                    kangxiNumber = rMatch.groupValues[1].toInt(),
                    radical = rMatch.groupValues[2],
                    meaningVi = rMatch.groupValues[3],
                    strokeCount = rMatch.groupValues[4].toInt(),
                    examples = examples
                )
            }

            ParsedRadicalLesson(
                lessonNumber = lMatch.groupValues[1].toInt(),
                titleZh = lMatch.groupValues[2],
                titleVi = lMatch.groupValues[3],
                radicals = radicals
            )
        }
    }

    private fun parseStrokeCountsFromJson(raw: String): Map<String, Int> {
        val parsedCounts = mutableMapOf<String, Int>()
        var idx = 0
        while (idx < raw.length) {
            val q1 = raw.indexOf('"', idx)
            if (q1 < 0) break
            val q2 = raw.indexOf('"', q1 + 1)
            val key = raw.substring(q1 + 1, q2)
            val arrStart = raw.indexOf('[', q2)
            var depth = 0
            var strokeCount = 0
            var j = arrStart
            while (j < raw.length) {
                when (raw[j]) {
                    '[' -> {
                        depth++
                        if (depth == 2) strokeCount++
                    }
                    ']' -> {
                        depth--
                        if (depth == 0) break
                    }
                }
                j++
            }
            parsedCounts[key] = strokeCount
            idx = j + 1
        }
        return parsedCounts
    }

    private fun parseLessonsFromJson(raw: String): List<ParsedLessonMeta> {
        val lessons = mutableListOf<ParsedLessonMeta>()
        val idRegex = Regex("\"id\"\\s*:\\s*\"(g\\d+_l\\d+)\"")
        val gradeRegex = Regex("\"grade\"\\s*:\\s*(\\d+)")
        val lessonNumRegex = Regex("\"lessonNumber\"\\s*:\\s*(\\d+)")
        val charEntryRegex = Regex("\"char\"\\s*:\\s*\"")
        val vocabIdRegex = Regex("\"id\"\\s*:\\s*\"g\\d+_l\\d+_v\\d+\"")
        val readingRegex = Regex("\"reading\"\\s*:\\s*\\{")
        val textZhRegex = Regex("\"textZh\"\\s*:\\s*\"")
        val zyTokenRegex = Regex("\\[\\s*\"[^\"]+\"\\s*,\\s*\"[\\u3100-\\u312Fˊˇˋ˙]+\"\\s*]")

        val matches = idRegex.findAll(raw).toList()
        for (i in matches.indices) {
            val start = matches[i].range.first
            val end = if (i + 1 < matches.size) matches[i + 1].range.first else raw.length
            val block = raw.substring(start, end)
            val id = matches[i].groupValues[1]
            val grade = gradeRegex.find(block)?.groupValues?.get(1)?.toInt() ?: 0
            val lessonNumber = lessonNumRegex.find(block)?.groupValues?.get(1)?.toInt() ?: 0
            val charCount = charEntryRegex.findAll(block).count()
            val vocabCount = vocabIdRegex.findAll(block).count()
            val hasReading = readingRegex.containsMatchIn(block)
            val readingSentenceCount = textZhRegex.findAll(block).count()
            val annotatedTokenCount = zyTokenRegex.findAll(block).count()
            lessons.add(
                ParsedLessonMeta(
                    id = id,
                    grade = grade,
                    lessonNumber = lessonNumber,
                    charCount = charCount,
                    vocabCount = vocabCount,
                    hasReading = hasReading,
                    readingSentenceCount = readingSentenceCount,
                    annotatedTokenCount = annotatedTokenCount
                )
            )
        }
        return lessons
    }

    private fun parseCharsFromJson(raw: String): List<ParsedCharMeta> {
        val charRegex = Regex("\"char\"\\s*:\\s*\"([^\"]+)\"[\\s\\S]*?\"strokeCount\"\\s*:\\s*(\\d+)")
        return charRegex.findAll(raw).map { match ->
            ParsedCharMeta(
                char = match.groupValues[1],
                strokeCount = match.groupValues[2].toInt()
            )
        }.toList()
    }
}
