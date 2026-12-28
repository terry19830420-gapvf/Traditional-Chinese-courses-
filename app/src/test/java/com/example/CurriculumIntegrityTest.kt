package com.example

import com.example.audio.TaiwanTtsManager
import com.example.data.Grade1To3CurriculumData
import com.example.data.Grade4To6CurriculumData
import com.example.data.LessonGrammarGrade1To3Data
import com.example.data.LessonGrammarGrade4To6Data
import com.example.data.PictographRadicalFamilyData
import com.example.data.PictureMatchGrade1To2Data
import com.example.data.RadicalsCurriculumData
import com.example.data.TaiwanDialoguesData
import com.example.data.ZhuyinArticulationData
import com.example.data.ZhuyinCurriculumData
import com.example.model.CharacterEntry
import com.example.model.ZhuyinCategory
import com.example.ui.components.ReadingUtteranceIds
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
    fun taiwanTtsNormalizesPolyphonicPhrasesWithoutAlteringFourToneCountWords() {
        assertEquals("我們一起鼠一二三！", TaiwanTtsManager.normalizeForTaiwanTts("我們一起數一二三！"))
        assertEquals("鼠一鼠", TaiwanTtsManager.normalizeForTaiwanTts("數一數"))
        assertEquals("我們一起鼠一鼠。", TaiwanTtsManager.normalizeForTaiwanTts("我們一起數一數。"))
        assertEquals("鼠一鼠二", TaiwanTtsManager.normalizeForTaiwanTts("數一數二"))
        assertEquals("鼠數字", TaiwanTtsManager.normalizeForTaiwanTts("數數字"))

        // 4th-tone 數 (ㄕㄨˋ) words must remain untouched
        assertEquals("數位科技", TaiwanTtsManager.normalizeForTaiwanTts("數位科技"))
        assertEquals("我們認識了數百個正體字。", TaiwanTtsManager.normalizeForTaiwanTts("我們認識了數百個正體字。"))
        assertEquals("數字五", TaiwanTtsManager.normalizeForTaiwanTts("數字五"))

        // 背 (ㄅㄟ carry vs ㄅㄟˋ memorize) and 長 (ㄓㄤˇ grow)
        assertEquals("我杯著書包去上學。", TaiwanTtsManager.normalizeForTaiwanTts("我背著書包去上學。"))
        assertEquals("杯書包", TaiwanTtsManager.normalizeForTaiwanTts("背書包"))
        assertEquals("一天貝三個詞", TaiwanTtsManager.normalizeForTaiwanTts("一天背三個詞"))
        assertEquals("死貝", TaiwanTtsManager.normalizeForTaiwanTts("死背"))
        assertEquals("貝書", TaiwanTtsManager.normalizeForTaiwanTts("背書"))
        assertEquals("泥土裡掌出青草。", TaiwanTtsManager.normalizeForTaiwanTts("泥土裡長出青草。"))
    }

    @Test
    fun readingUtteranceIdsDoNotCollideAcrossLessonsOrSpeeds() {
        val g1l1Title = ReadingUtteranceIds.title("g1_l1", slow = false)
        val g1l1SlowTitle = ReadingUtteranceIds.title("g1_l1", slow = true)
        val g1l1Sent2 = ReadingUtteranceIds.seqSentence("g1_l1", 2, slow = false)
        val g1l1SlowSent2 = ReadingUtteranceIds.seqSentence("g1_l1", 2, slow = true)
        val g1l1Single1 = ReadingUtteranceIds.singleSentence("g1_l1", 1)
        val g1l10Sent0 = ReadingUtteranceIds.seqSentence("g1_l10", 0, slow = false)

        assertTrue(ReadingUtteranceIds.isFullNormal(g1l1Title, "g1_l1"))
        assertTrue(!ReadingUtteranceIds.isFullSlow(g1l1Title, "g1_l1"))
        assertTrue(ReadingUtteranceIds.isFullSlow(g1l1SlowTitle, "g1_l1"))
        assertTrue(!ReadingUtteranceIds.isFullNormal(g1l1SlowTitle, "g1_l1"))
        assertTrue(ReadingUtteranceIds.isTitleActive(g1l1Title, "g1_l1"))
        assertTrue(ReadingUtteranceIds.isTitleActive(g1l1SlowTitle, "g1_l1"))
        assertEquals(null, ReadingUtteranceIds.activeSentenceIndex(g1l1Title, "g1_l1"))
        assertEquals(2, ReadingUtteranceIds.activeSentenceIndex(g1l1Sent2, "g1_l1"))
        assertEquals(2, ReadingUtteranceIds.activeSentenceIndex(g1l1SlowSent2, "g1_l1"))
        assertEquals(1, ReadingUtteranceIds.activeSentenceIndex(g1l1Single1, "g1_l1"))
        assertTrue(!ReadingUtteranceIds.isFullNormal(g1l1Single1, "g1_l1"))
        assertTrue(!ReadingUtteranceIds.isAnyForLesson(g1l10Sent0, "g1_l1"))
        assertEquals(null, ReadingUtteranceIds.activeSentenceIndex(g1l10Sent0, "g1_l1"))
        assertEquals(0, ReadingUtteranceIds.activeSentenceIndex(g1l10Sent0, "g1_l10"))
    }

    @Test
    fun polyphonicZhuyinEntriesMatchTaiwanMoeReadings() {
        val gradesRaw = locateAsset("grades_curriculum.json").readText(Charsets.UTF_8)
        assertTrue(gradesRaw.contains("\"titleZhuyin\": \"ㄕㄨˇ ㄧˋ ㄕㄨˇ\""))
        assertTrue(gradesRaw.contains("\"exampleWord\": \"校園\",\n        \"exampleWordZhuyin\": \"ㄒㄧㄠˋ ㄩㄢˊ\""))
        assertTrue(gradesRaw.contains("\"exampleWord\": \"究竟\",\n        \"exampleWordZhuyin\": \"ㄐㄧㄡˋ ㄐㄧㄥˋ\""))
        assertTrue(!gradesRaw.contains("ㄕㄨˇ ㄧˊ ㄕㄨˇ"))

        val radicalsRaw = locateAsset("radicals_curriculum.json").readText(Charsets.UTF_8)
        assertTrue(radicalsRaw.contains("\"char\": \"長大\",\n            \"zhuyin\": \"ㄓㄤˇ ㄉㄚˋ\""))
        assertTrue(radicalsRaw.contains("\"pinyin\": \"zhǎng dà\""))

        val pianYi = ZhuyinCurriculumData.symbols
            .flatMap { it.examples }
            .firstOrNull { it.word == "便宜" }
        assertEquals("ㄆㄧㄢˊ ㄧˊ", pianYi?.zhuyin)
        assertEquals("pián yí", pianYi?.pinyin)

        // Ensure associations use meaningful native words instead of transliterated loanwords
        val gongQiao = PictographRadicalFamilyData.byRadical["工"]
            ?.children
            ?.firstOrNull { it.char == "巧" }
        assertEquals("巧妙", gongQiao?.wordExample)
        val fuDie = PictographRadicalFamilyData.byRadical["父"]
            ?.children
            ?.firstOrNull { it.char == "爹" }
        assertEquals("老爹", fuDie?.wordExample)

        val allZhuyinWords = ZhuyinCurriculumData.symbols.flatMap { it.examples }.map { it.word }.toSet()
        listOf("巧克力", "咖啡", "卡車", "可樂").forEach { banned ->
            assertTrue("Transliterated Zhuyin example must not remain: $banned", banned !in allZhuyinWords)
        }
        val allPmWords = PictureMatchGrade1To2Data.items.flatMap { listOf(it.correct.wordZh, it.distractor.wordZh) }.toSet()
        listOf("巴士", "吐司").forEach { banned ->
            assertTrue("Transliterated picture-match choice must not remain: $banned", banned !in allPmWords)
        }
        listOf("萊卡", "羅漢", "捷豹", "巴黎", "亂倫").forEach { banned ->
            assertTrue("Banned hint must not remain in radicals_curriculum.json: $banned", !radicalsRaw.contains(banned))
        }
    }

    @Test
    fun taiwanWordingExcludesMainlandExpressions() {
        val bannedTerms = listOf("早上好", "午飯", "寫作業", "作業本", "買單", "紙巾", "一次性", "大堂", "污染", "收拾好", "質量", "污衊", "污辱")
        val gradesRaw = locateAsset("grades_curriculum.json").readText(Charsets.UTF_8)
        val radicalsRaw = locateAsset("radicals_curriculum.json").readText(Charsets.UTF_8)
        val grammarRaw = (LessonGrammarGrade1To3Data.byLessonId + LessonGrammarGrade4To6Data.byLessonId)
            .values
            .flatMap { g -> listOf(g.titleZh, g.pattern) + g.examples.map { it.textZh } }
            .joinToString("\n")
        val dialoguesRaw = TaiwanDialoguesData.scenarios
            .flatMap { s -> s.lines.map { it.textZh } + s.keyPhrases.map { it.textZh } }
            .joinToString("\n")

        bannedTerms.forEach { term ->
            assertTrue("Mainland wording '$term' found in grades_curriculum.json", !gradesRaw.contains(term))
            assertTrue("Mainland wording '$term' found in radicals_curriculum.json", !radicalsRaw.contains(term))
            assertTrue("Mainland wording '$term' found in lesson grammar", !grammarRaw.contains(term))
            assertTrue("Mainland wording '$term' found in Taiwan dialogues", !dialoguesRaw.contains(term))
        }
        assertTrue(gradesRaw.contains("\"textZh\": \"早安！太陽出來了。\""))
        assertTrue(gradesRaw.contains("\"exampleWord\": \"白飯\""))
        assertTrue(gradesRaw.contains("\"textZh\": \"少用免洗的塑膠製品，能大大減少海洋汙染。\""))
        assertTrue(dialoguesRaw.contains("麻煩幫我結帳"))
        assertTrue(grammarRaw.contains("肚子好餓，我們去吃午餐吧！"))
        assertTrue(grammarRaw.contains("少用塑膠製品，能大大減少汙染。"))
        assertTrue(radicalsRaw.contains("số 〔lượng〕 (數量)"))
        val fillInPath = listOf(
            File("src/main/java/com/example/data/FillInBlankGrade4To6Data.kt"),
            File("app/src/main/java/com/example/data/FillInBlankGrade4To6Data.kt")
        ).firstOrNull { it.exists() }
        if (fillInPath != null) {
            val fillInRaw = fillInPath.readText(Charsets.UTF_8)
            assertTrue("寫作業 must not remain in FillInBlankGrade4To6Data.kt", !fillInRaw.contains("寫作業"))
            assertTrue(fillInRaw.contains("他寫功課的時候非常認□"))
        }
    }

    @Test
    fun zhuyinArticulationCoversAll37SymbolsWithValidPoses() {
        val expected = ZhuyinCurriculumData.symbols.map { it.symbol }.toSet()
        val profiles = ZhuyinArticulationData.profiles
        assertEquals("Expected 37 articulation profiles", 37, profiles.size)
        assertEquals("Articulation profiles must match all 37 Zhuyin symbols", expected, profiles.map { it.symbol }.toSet())

        profiles.forEach { p ->
            assertTrue("Empty labels/cue for ${p.symbol}", p.groupLabelZh.isNotBlank() && p.groupLabelVi.isNotBlank() && p.airBadgeZh.isNotBlank() && p.cueVi.isNotBlank())
            listOf(p.startPose, p.endPose).forEach { pose ->
                val coords = listOf(
                    pose.lipOpen, pose.lipRound, pose.lowerLipToTeeth,
                    pose.tongueTipX, pose.tongueTipY,
                    pose.tongueBodyX, pose.tongueBodyY, pose.tongueCurl
                )
                assertTrue("Out-of-range pose coordinate for ${p.symbol}: $coords", coords.all { it in 0f..1f })
            }
        }
        // Spot-check key phonetic features
        assertTrue(ZhuyinArticulationData.bySymbol.getValue("ㄆ").aspirated)
        assertTrue(ZhuyinArticulationData.bySymbol.getValue("ㄇ").nasal)
        assertTrue(ZhuyinArticulationData.bySymbol.getValue("ㄢ").nasal)
        assertTrue(ZhuyinArticulationData.bySymbol.getValue("ㄤ").nasal)
        assertTrue(ZhuyinArticulationData.bySymbol.getValue("ㄈ").startPose.lowerLipToTeeth >= 0.9f)
        assertTrue(ZhuyinArticulationData.bySymbol.getValue("ㄓ").startPose.tongueCurl >= 0.9f)
        assertTrue(ZhuyinArticulationData.bySymbol.getValue("ㄦ").endPose.tongueCurl >= 0.9f)
    }

    @Test
    fun pictographRadicalFamiliesAreValidAndLinkedToRadicals() {
        val families = PictographRadicalFamilyData.families
        assertEquals("Expected 104 curated pictographic/basic radical families", 104, families.size)
        assertEquals("All radical family keys must be unique", 104, families.map { it.radical }.toSet().size)

        val radicalLessons = parseRadicalLessonsFromJson(locateAsset("radicals_curriculum.json").readText(Charsets.UTF_8))
        val validKangxiRadicals = radicalLessons.flatMap { it.radicals }.map { it.radical }.toSet()

        val validZy = Regex("^[\\u3100-\\u312Fˊˇˋ˙]+$")
        val trailingDot = Regex("[\\u3100-\\u312F]+˙")
        val cjk = Regex("[\\u4E00-\\u9FFF]")

        families.forEach { fam ->
            assertTrue("Family radical ${fam.radical} must exist in Kangxi 214 list", fam.radical in validKangxiRadicals)
            assertTrue("Invalid radical Zhuyin for ${fam.radical}: ${fam.radicalZhuyin}", validZy.matches(fam.radicalZhuyin))
            assertTrue("Trailing neutral dot for ${fam.radical}: ${fam.radicalZhuyin}", !trailingDot.containsMatchIn(fam.radicalZhuyin))
            assertTrue("Empty originVi for ${fam.radical}", fam.originVi.isNotBlank())
            assertTrue("Pictogram must not be raw CJK for ${fam.radical}", !cjk.containsMatchIn(fam.pictogram))
            assertEquals("Expected 3 derived children for ${fam.radical}", 3, fam.children.size)

            fam.children.forEach { child ->
                assertEquals("Child char must be 1 Hanzi in ${fam.radical}: ${child.char}", 1, child.char.length)
                assertTrue("Invalid child Zhuyin in ${fam.radical}/${child.char}: ${child.zhuyin}", validZy.matches(child.zhuyin))
                assertTrue("Trailing neutral dot in ${fam.radical}/${child.char}: ${child.zhuyin}", !trailingDot.containsMatchIn(child.zhuyin))
                assertTrue("Child pictogram must not be raw CJK in ${fam.radical}/${child.char}", !cjk.containsMatchIn(child.pictogram))
                assertTrue("Empty meaningVi in ${fam.radical}/${child.char}", child.meaningVi.isNotBlank())
                if (child.wordExample.isNotBlank()) {
                    assertTrue(
                        "wordExample '${child.wordExample}' must contain child char '${child.char}' under ${fam.radical}",
                        child.char in child.wordExample
                    )
                }
            }
        }

        // Spot-check classic 雨 -> 雲 / 雷 / 電 family tree
        val rain = PictographRadicalFamilyData.byRadical["雨"]
        assertEquals(listOf("雲", "雷", "電"), rain?.children?.map { it.char })

        // Verify Grade 3+ returns empty linkage while Grade 2 returns matching families
        val rainChar = CharacterEntry(
            char = "雨", zhuyin = "ㄩˇ", pinyin = "yǔ", hanViet = "Vũ",
            meaningVi = "Mưa", meaningZh = "雨", radical = "雨", strokeCount = 8,
            grade = 2, unitTitleVi = "", unitTitleZh = "",
            exampleWord = "下雨", exampleWordZhuyin = "ㄒㄧㄚˋ ㄩˇ", exampleWordVi = "Trời mưa"
        )
        assertEquals(listOf("雨"), PictographRadicalFamilyData.familiesForLesson(2, listOf(rainChar)).map { it.radical })
        assertTrue(PictographRadicalFamilyData.familiesForLesson(3, listOf(rainChar)).isEmpty())
    }

    @Test
    fun grade1And2PictureMatchCoversAll80CharactersWithValidZhuyin() {
        val items = PictureMatchGrade1To2Data.items
        assertEquals("Expected 80 picture-match items for Grades 1-2", 80, items.size)
        assertEquals("All picture-match IDs must be unique", 80, items.map { it.id }.toSet().size)

        val expectedLessonIds = (1..2).flatMap { g -> (1..10).map { l -> "g${g}_l$l" } }.toSet()
        val byLesson = PictureMatchGrade1To2Data.byLessonId
        assertEquals("Picture-match must cover all 20 Grade 1-2 lessons", expectedLessonIds, byLesson.keys)

        val raw = locateAsset("grades_curriculum.json").readText(Charsets.UTF_8)
        val lessonIdRegex = Regex("\"id\"\\s*:\\s*\"(g\\d+_l\\d+)\"")
        val charRegex = Regex("\"char\"\\s*:\\s*\"([^\"]+)\"")
        val matches = lessonIdRegex.findAll(raw).toList()
        val lessonChars = mutableMapOf<String, Set<String>>()
        for (i in matches.indices) {
            val start = matches[i].range.first
            val end = if (i + 1 < matches.size) matches[i + 1].range.first else raw.length
            val id = matches[i].groupValues[1]
            lessonChars[id] = charRegex.findAll(raw.substring(start, end)).map { it.groupValues[1] }.toSet()
        }

        val trailingDot = Regex("[\\u3100-\\u312F]+˙")
        val cjk = Regex("[\\u4E00-\\u9FFF]")
        val zhuyinSyll = Regex("[˙ˊˇˋ\\u3100-\\u312F]+")

        byLesson.forEach { (lessonId, lessonItems) ->
            assertEquals("Lesson $lessonId must have 4 picture-match items", 4, lessonItems.size)
            assertEquals(
                "Picture-match targetChars must match lesson $lessonId characters",
                lessonChars.getValue(lessonId),
                lessonItems.map { it.targetChar }.toSet()
            )
            lessonItems.forEach { item ->
                assertTrue("Empty contrastNoteVi in ${item.id}", item.contrastNoteVi.isNotBlank())
                listOf(item.correct, item.distractor).forEach { choice ->
                    assertTrue("Empty pictogram in ${choice.id}", choice.pictogram.isNotBlank())
                    assertTrue("Pictogram must not be raw CJK in ${choice.id}: ${choice.pictogram}", !cjk.containsMatchIn(choice.pictogram))
                    assertTrue("Empty wordZh/zhuyin/meaningVi in ${choice.id}", choice.wordZh.isNotBlank() && choice.zhuyin.isNotBlank() && choice.meaningVi.isNotBlank())
                    assertTrue("Trailing neutral dot in ${choice.id}: ${choice.zhuyin}", !trailingDot.containsMatchIn(choice.zhuyin))
                    assertEquals(
                        "Zhuyin syllable count mismatch in ${choice.id}: ${choice.wordZh} | ${choice.zhuyin}",
                        cjk.findAll(choice.wordZh).count(),
                        zhuyinSyll.findAll(choice.zhuyin).count()
                    )
                }
            }
        }
    }

    @Test
    fun all60LessonsHaveStructuredGrammarWithValidZhuyin() {
        val g1To3 = LessonGrammarGrade1To3Data.byLessonId
        val g4To6 = LessonGrammarGrade4To6Data.byLessonId
        assertEquals("No duplicate lesson IDs across grammar files", emptySet<String>(), g1To3.keys intersect g4To6.keys)

        val allGrammar = g1To3 + g4To6
        val expectedIds = (1..6).flatMap { g -> (1..10).map { l -> "g${g}_l${l}" } }.toSet()
        assertEquals("Every one of the 60 lessons must have a grammar explanation", expectedIds, allGrammar.keys)

        val trailingNeutralDot = Regex("[\\u3100-\\u312F]+˙")
        val cjkChar = Regex("[\\u4E00-\\u9FFF]")
        val zhuyinSyllable = Regex("[˙ˊˇˋ\\u3100-\\u312F]+")

        allGrammar.forEach { (lessonId, grammar) ->
            assertTrue("Empty titleZh in $lessonId", grammar.titleZh.isNotBlank())
            assertTrue("Empty titleVi in $lessonId", grammar.titleVi.isNotBlank())
            assertTrue("Empty pattern in $lessonId", grammar.pattern.isNotBlank())
            assertTrue("Empty explanationVi in $lessonId", grammar.explanationVi.isNotBlank())
            assertTrue("Expected >= 2 grammar examples in $lessonId", grammar.examples.size >= 2)

            grammar.examples.forEachIndexed { idx, ex ->
                assertTrue("Empty textZh in $lessonId ex$idx", ex.textZh.isNotBlank())
                assertTrue("Empty zhuyin in $lessonId ex$idx", ex.zhuyin.isNotBlank())
                assertTrue("Empty meaningVi in $lessonId ex$idx", ex.meaningVi.isNotBlank())
                assertTrue(
                    "Trailing neutral dot in $lessonId ex$idx: ${ex.zhuyin}",
                    !trailingNeutralDot.containsMatchIn(ex.zhuyin)
                )
                assertEquals(
                    "Zhuyin syllable count mismatch in $lessonId ex$idx: ${ex.textZh} | ${ex.zhuyin}",
                    cjkChar.findAll(ex.textZh).count(),
                    zhuyinSyllable.findAll(ex.zhuyin).count()
                )
            }
        }
    }

    @Test
    fun taiwanDialoguesHave8ScenariosWithValidZhuyinAndBothSpeakers() {
        val scenarios = TaiwanDialoguesData.scenarios
        assertEquals("Expected 8 real-life Taiwan dialogue scenarios", 8, scenarios.size)
        assertEquals("Scenario IDs must be unique", 8, scenarios.map { it.id }.toSet().size)
        assertEquals((1..8).toList(), scenarios.map { it.number })

        val trailingNeutralDot = Regex("[\\u3100-\\u312F]+˙")
        val seenLineIds = mutableSetOf<String>()
        val seenPhraseIds = mutableSetOf<String>()

        scenarios.forEach { scenario ->
            assertTrue("Missing titles for ${scenario.id}", scenario.titleZh.isNotBlank() && scenario.titleVi.isNotBlank())
            assertTrue("Missing cultureTipVi for ${scenario.id}", scenario.cultureTipVi.isNotBlank())
            assertTrue("Expected >= 5 turns in ${scenario.id}", scenario.lines.size >= 5)
            assertTrue("Scenario ${scenario.id} must include user-side lines", scenario.lines.any { it.isUserSide })
            assertTrue("Scenario ${scenario.id} must include other-speaker lines", scenario.lines.any { !it.isUserSide })
            assertEquals("Expected 4 key phrases in ${scenario.id}", 4, scenario.keyPhrases.size)

            scenario.lines.forEach { line ->
                assertTrue("Duplicate line ID ${line.id}", seenLineIds.add(line.id))
                assertTrue("Empty Chinese text in ${line.id}", line.textZh.isNotBlank())
                assertTrue("Empty Zhuyin in ${line.id}", line.zhuyin.isNotBlank())
                assertTrue("Empty Pinyin in ${line.id}", line.pinyin.isNotBlank())
                assertTrue("Empty Vietnamese meaning in ${line.id}", line.meaningVi.isNotBlank())
                assertTrue(
                    "Trailing neutral dot in ${line.id}: ${line.zhuyin}",
                    !trailingNeutralDot.containsMatchIn(line.zhuyin)
                )
            }

            scenario.keyPhrases.forEach { phrase ->
                assertTrue("Duplicate phrase ID ${phrase.id}", seenPhraseIds.add(phrase.id))
                assertTrue("Empty phrase fields in ${phrase.id}", phrase.textZh.isNotBlank() && phrase.zhuyin.isNotBlank() && phrase.meaningVi.isNotBlank())
                assertTrue(
                    "Trailing neutral dot in ${phrase.id}: ${phrase.zhuyin}",
                    !trailingNeutralDot.containsMatchIn(phrase.zhuyin)
                )
            }
        }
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
            assertEquals("Symbol ${sym.symbol} must have exactly 10 example words", 10, sym.examples.size)
            assertEquals(
                "First example word for ${sym.symbol} must match exampleWord",
                sym.exampleWord,
                sym.examples.first().word
            )
            assertEquals(
                "First example Zhuyin for ${sym.symbol} must match exampleZhuyin",
                sym.exampleZhuyin,
                sym.examples.first().zhuyin
            )

            val trailingDot = Regex("[\\u3100-\\u312F]+˙")
            val validZy = Regex("^[\\u3100-\\u312Fˊˇˋ˙ ]+$")
            val seenWords = mutableSetOf<String>()
            val seenFullZy = mutableSetOf<String>()
            val targetSyllables = mutableSetOf<String>()

            sym.examples.forEach { ex ->
                assertTrue("Duplicate example word '${ex.word}' for ${sym.symbol}", seenWords.add(ex.word))
                assertTrue("Duplicate full Zhuyin '${ex.zhuyin}' for ${sym.symbol}", seenFullZy.add(ex.zhuyin))
                assertTrue("Invalid Zhuyin '${ex.zhuyin}' for '${ex.word}'", validZy.matches(ex.zhuyin))
                assertTrue("Trailing neutral dot in '${ex.zhuyin}' for '${ex.word}'", !trailingDot.containsMatchIn(ex.zhuyin))
                assertTrue("Missing target symbol ${sym.symbol} in '${ex.zhuyin}' (${ex.word})", sym.symbol in ex.zhuyin)
                assertTrue("Missing pinyin for '${ex.word}'", ex.pinyin.isNotBlank())
                assertTrue("Missing Vietnamese meaning for '${ex.word}'", ex.meaningVi.isNotBlank())

                val sylls = ex.zhuyin.split(" ")
                assertEquals("Syllable count mismatch between Zhuyin and pinyin for '${ex.word}'", sylls.size, ex.pinyin.split(" ").size)
                val matching = sylls.filter { sym.symbol in it }
                val primaryTarget = matching.firstOrNull { !it.startsWith('˙') } ?: matching.first()
                targetSyllables.add(primaryTarget)
            }

            if (sym.symbol != "ㄦ") {
                assertEquals(
                    "Symbol ${sym.symbol} must have 10 distinct toned target-syllable pronunciations: $targetSyllables",
                    10,
                    targetSyllables.size
                )
            } else {
                assertEquals("Symbol ㄦ must cover all 3 common tones", setOf("ㄦˊ", "ㄦˇ", "ㄦˋ"), targetSyllables)
            }
        }

        // Spot-check Taiwan MOE dictionary readings
        val byWord = symbols.flatMap { it.examples }.associateBy { it.word }
        assertEquals("ㄐㄧ ㄔㄤˊ", byWord["機場"]?.zhuyin)
        assertEquals("ㄑㄧㄡˊ ㄔㄤˊ", byWord["球場"]?.zhuyin)
        assertEquals("ㄉㄡˋ ˙ㄈㄨ", byWord["豆腐"]?.zhuyin)
        assertEquals("ㄆㄧㄠˋ ˙ㄌㄧㄤ", byWord["漂亮"]?.zhuyin)
        assertEquals("ㄧ ˙ㄈㄨ", byWord["衣服"]?.zhuyin)
        assertEquals("ㄍㄨㄚ ㄋㄧㄡˊ", byWord["蝸牛"]?.zhuyin)
    }

    private data class ParsedRadicalExample(
        val char: String,
        val zhuyin: String,
        val hanViet: String,
        val meaningVi: String,
        val pinyin: String,
        val hanVietHint: String
    )

    private data class ParsedRadical(
        val kangxiNumber: Int,
        val radical: String,
        val strokeCount: Int,
        val meaningVi: String,
        val hanVietHint: String,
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
        val trailingNeutralDot = Regex("[\\u3100-\\u312F]+˙")
        val allKangxi = mutableListOf<Int>()
        val allRadicals = mutableMapOf<String, List<String>>()
        val exampleMap = mutableMapOf<String, Triple<String, String, String>>()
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
                assertTrue("hanVietHint missing for #${rad.kangxiNumber} ${rad.radical}", rad.hanVietHint.isNotBlank())
                assertTrue("Expected >= 3 examples for #${rad.kangxiNumber} ${rad.radical}", rad.examples.size >= 3)
                rad.examples.forEach { ex ->
                    assertTrue(
                        "Invalid Zhuyin '${ex.zhuyin}' for example '${ex.char}' under #${rad.kangxiNumber} ${rad.radical}",
                        zhuyinRegex.matches(ex.zhuyin)
                    )
                    assertTrue(
                        "Neutral tone dot must precede Zhuyin syllable for '${ex.char}': ${ex.zhuyin}",
                        !trailingNeutralDot.containsMatchIn(ex.zhuyin)
                    )
                    assertTrue("Missing Pinyin for '${ex.char}' under #${rad.kangxiNumber}", ex.pinyin.isNotBlank())
                    assertTrue("Missing hanVietHint for '${ex.char}' under #${rad.kangxiNumber}", ex.hanVietHint.isNotBlank())
                    assertTrue(ex.hanViet.isNotBlank())
                    assertTrue(ex.meaningVi.isNotBlank())
                    exampleMap["${rad.kangxiNumber}_${ex.char}"] = Triple(ex.zhuyin, ex.pinyin, ex.hanViet)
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

        // Pronunciation accuracy regression checks (Mandarin Zhuyin + Pinyin vs Sino-Vietnamese Hán-Việt)
        assertEquals(Triple("ㄗㄨㄛˋ", "zuò", "Tác"), exampleMap["9_作"])
        assertEquals(Triple("ㄑㄧㄤˊ", "qiáng", "Tường"), exampleMap["90_爿"])
        assertEquals(Triple("ㄈㄥˊ", "féng", "Phong"), exampleMap["34_夆"])
        assertEquals(Triple("ㄑㄩㄣ", "qūn", "Thuân"), exampleMap["35_夋"])
        assertEquals("˙ㄌㄜ", exampleMap["6_了"]?.first)
        assertEquals("˙ㄉㄜ", exampleMap["106_的"]?.first)
        assertEquals("˙ㄇㄜ", exampleMap["200_麼"]?.first)

        // Memory-bridge compound checks for radicals and examples
        val radicalHints = parsedLessons.flatMap { it.radicals }.associate { it.radical to it.hanVietHint }
        val exampleHints = parsedLessons.flatMap { it.radicals }.flatMap { rad ->
            rad.examples.map { "${rad.kangxiNumber}_${it.char}" to it.hanVietHint }
        }.toMap()
        assertEquals("cá 〔nhân〕 (個人)", radicalHints["人"])
        assertEquals("hợp 〔tác〕 (合作)", exampleHints["9_作"])
        assertEquals("kình 〔ngư〕 (鯨魚)", radicalHints["魚"])

        // Ensure fallback radicals & examples also stay synced with memory bridges
        RadicalsCurriculumData.radicals.forEach { rad ->
            assertTrue("Fallback radical ${rad.radical} missing hanVietHint", rad.hanVietHint.isNotBlank())
            rad.examples.forEach { ex ->
                assertTrue("Fallback example ${ex.char} missing hanVietHint", ex.hanVietHint.isNotBlank())
            }
        }

        val gradesRaw = locateAsset("grades_curriculum.json").readText(Charsets.UTF_8)
        assertTrue(
            "grades_curriculum.json must not have trailing neutral-tone dots",
            !trailingNeutralDot.containsMatchIn(gradesRaw)
        )
        assertTrue(
            "grades_curriculum.json must mark 惜 pinyin as xí matching Taiwan MOE ㄒㄧˊ",
            gradesRaw.contains("\"char\": \"惜\",\n        \"zhuyin\": \"ㄒㄧˊ\",\n        \"pinyin\": \"xí\"")
        )
        assertTrue(
            "grades_curriculum.json must mark 又便宜又好 pinyin with yí",
            gradesRaw.contains("\"pinyin\": \"yòu pián yí yòu hǎo\"")
        )
        val gradeCharHints = Regex("\"char\"\\s*:\\s*\"([^\"]+)\"[\\s\\S]*?\"hanVietHint\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])+)\"")
            .findAll(gradesRaw)
            .map { it.groupValues[1] to it.groupValues[2] }
            .toList()
        assertEquals("Expected all 240 grade characters to carry hanVietHint", 240, gradeCharHints.size)
        val gradeHintMap = gradeCharHints.toMap()
        assertEquals("thống 〔nhất〕 (統一)", gradeHintMap["一"])
        assertEquals("〔tứ〕 phương (四方)", gradeHintMap["四"])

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
        val exRegex = Regex("\"char\"\\s*:\\s*\"([^\"]+)\",\\s*\\n\\s*\"zhuyin\"\\s*:\\s*\"([^\"]+)\",\\s*\\n\\s*\"hanViet\"\\s*:\\s*\"([^\"]+)\",\\s*\\n\\s*\"meaningVi\"\\s*:\\s*\"([^\"]+)\",\\s*\\n\\s*\"pinyin\"\\s*:\\s*\"([^\"]+)\",\\s*\\n\\s*\"hanVietHint\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])+)\"")
        val radHintRegex = Regex("\\],\\s*\\n\\s*\"hanVietHint\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])+)\"")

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
                        meaningVi = eMatch.groupValues[4],
                        pinyin = eMatch.groupValues[5],
                        hanVietHint = eMatch.groupValues[6]
                    )
                }.toList()
                val radHint = radHintRegex.find(radBlock)?.groupValues?.get(1).orEmpty()

                ParsedRadical(
                    kangxiNumber = rMatch.groupValues[1].toInt(),
                    radical = rMatch.groupValues[2],
                    meaningVi = rMatch.groupValues[3],
                    strokeCount = rMatch.groupValues[4].toInt(),
                    hanVietHint = radHint,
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
