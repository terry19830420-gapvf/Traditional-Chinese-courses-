package com.example.data

import android.content.Context
import com.example.model.CharacterEntry
import com.example.model.LessonEntry
import com.example.model.LessonReading
import com.example.model.ReadingSentence
import com.example.model.RubyToken
import com.example.model.VocabEntry
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

class GradesCurriculumRepository(private val context: Context) {

    private val cacheMutex = Mutex()
    private var cachedLessons: List<LessonEntry>? = null

    suspend fun getLessons(): List<LessonEntry> {
        cachedLessons?.let { return it }
        return cacheMutex.withLock {
            cachedLessons?.let { return@withLock it }
            val loaded = withContext(Dispatchers.IO) {
                parseLessonsAsset()
            }
            cachedLessons = loaded
            loaded
        }
    }

    private fun parseLessonsAsset(): List<LessonEntry> {
        return runCatching {
            val jsonStr = context.assets.open("grades_curriculum.json").bufferedReader().use { it.readText() }
            val rootArray = JSONArray(jsonStr)
            val result = ArrayList<LessonEntry>(rootArray.length())
            for (i in 0 until rootArray.length()) {
                val obj = rootArray.getJSONObject(i)
                val grade = obj.getInt("grade")
                val titleZh = obj.getString("titleZh")
                val titleVi = obj.getString("titleVi")

                val charsJson = obj.getJSONArray("characters")
                val characters = ArrayList<CharacterEntry>(charsJson.length())
                for (j in 0 until charsJson.length()) {
                    val c = charsJson.getJSONObject(j)
                    characters.add(
                        CharacterEntry(
                            char = c.getString("char"),
                            zhuyin = c.getString("zhuyin"),
                            pinyin = c.getString("pinyin"),
                            hanViet = c.getString("hanViet"),
                            hanVietHint = c.optString("hanVietHint", ""),
                            meaningVi = c.getString("meaningVi"),
                            meaningZh = c.getString("meaningZh"),
                            radical = c.getString("radical"),
                            strokeCount = c.getInt("strokeCount"),
                            grade = grade,
                            unitTitleVi = titleVi,
                            unitTitleZh = titleZh,
                            exampleWord = c.getString("exampleWord"),
                            exampleWordZhuyin = c.getString("exampleWordZhuyin"),
                            exampleWordVi = c.getString("exampleWordVi")
                        )
                    )
                }

                val vocabJson = obj.getJSONArray("vocabulary")
                val vocabulary = ArrayList<VocabEntry>(vocabJson.length())
                for (j in 0 until vocabJson.length()) {
                    val v = vocabJson.getJSONObject(j)
                    vocabulary.add(
                        VocabEntry(
                            id = v.getString("id"),
                            word = v.getString("word"),
                            zhuyin = v.getString("zhuyin"),
                            pinyin = v.getString("pinyin"),
                            hanViet = v.getString("hanViet"),
                            meaningVi = v.getString("meaningVi"),
                            categoryVi = v.getString("categoryVi"),
                            categoryZh = v.getString("categoryZh"),
                            grade = grade,
                            isIdiom = v.optBoolean("isIdiom", false),
                            sentenceZh = v.getString("sentenceZh"),
                            sentenceZhuyin = v.getString("sentenceZhuyin"),
                            sentenceVi = v.getString("sentenceVi")
                        )
                    )
                }

                val reading = obj.optJSONObject("reading")?.let(::parseReading)

                val lessonId = obj.getString("id")
                val grammar = LessonGrammarGrade1To3Data.byLessonId[lessonId]
                    ?: LessonGrammarGrade4To6Data.byLessonId[lessonId]

                result.add(
                    LessonEntry(
                        id = lessonId,
                        grade = grade,
                        lessonNumber = obj.getInt("lessonNumber"),
                        titleZh = titleZh,
                        titleVi = titleVi,
                        themeVi = obj.getString("themeVi"),
                        grammarNoteVi = obj.getString("grammarNoteVi"),
                        characters = characters,
                        vocabulary = vocabulary,
                        reading = reading,
                        grammar = grammar
                    )
                )
            }
            result
        }.getOrDefault(emptyList())
    }

    private fun parseReading(r: JSONObject): LessonReading {
        val sentencesJson = r.getJSONArray("sentences")
        val sentences = ArrayList<ReadingSentence>(sentencesJson.length())
        for (i in 0 until sentencesJson.length()) {
            val s = sentencesJson.getJSONObject(i)
            val tokensJson = s.getJSONArray("tokens")
            val tokens = ArrayList<RubyToken>(tokensJson.length())
            for (k in 0 until tokensJson.length()) {
                val pair = tokensJson.getJSONArray(k)
                tokens.add(
                    RubyToken(
                        text = pair.getString(0),
                        zhuyin = pair.getString(1)
                    )
                )
            }
            sentences.add(
                ReadingSentence(
                    textZh = s.getString("textZh"),
                    textVi = s.getString("textVi"),
                    tokens = tokens
                )
            )
        }
        return LessonReading(
            titleZh = r.getString("titleZh"),
            titleZhuyin = r.getString("titleZhuyin"),
            titleVi = r.getString("titleVi"),
            sentences = sentences
        )
    }
}
