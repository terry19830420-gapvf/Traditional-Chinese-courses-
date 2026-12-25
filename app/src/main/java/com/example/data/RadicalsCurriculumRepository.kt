package com.example.data

import android.content.Context
import com.example.model.RadicalEntry
import com.example.model.RadicalExample
import com.example.model.RadicalLesson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.json.JSONArray

class RadicalsCurriculumRepository(private val context: Context) {

    private val cacheMutex = Mutex()
    private var cachedLessons: List<RadicalLesson>? = null

    suspend fun getRadicalLessons(): List<RadicalLesson> {
        cachedLessons?.let { return it }
        return cacheMutex.withLock {
            cachedLessons?.let { return@withLock it }
            val loaded = withContext(Dispatchers.IO) {
                parseRadicalLessonsAsset()
            }
            cachedLessons = loaded
            loaded
        }
    }

    private fun parseRadicalLessonsAsset(): List<RadicalLesson> {
        return runCatching {
            val jsonStr = context.assets.open("radicals_curriculum.json").bufferedReader().use { it.readText() }
            val rootArray = JSONArray(jsonStr)
            val result = ArrayList<RadicalLesson>(rootArray.length())
            for (i in 0 until rootArray.length()) {
                val obj = rootArray.getJSONObject(i)
                val lessonNumber = obj.getInt("lessonNumber")
                val radArray = obj.getJSONArray("radicals")
                val radicals = ArrayList<RadicalEntry>(radArray.length())
                for (j in 0 until radArray.length()) {
                    val r = radArray.getJSONObject(j)
                    val exArray = r.getJSONArray("examples")
                    val examples = ArrayList<RadicalExample>(exArray.length())
                    for (k in 0 until exArray.length()) {
                        val ex = exArray.getJSONObject(k)
                        examples.add(
                            RadicalExample(
                                char = ex.getString("char"),
                                zhuyin = ex.getString("zhuyin"),
                                hanViet = ex.getString("hanViet"),
                                meaningVi = ex.getString("meaningVi"),
                                pinyin = ex.optString("pinyin", ""),
                                hanVietHint = ex.optString("hanVietHint", "")
                            )
                        )
                    }
                    radicals.add(
                        RadicalEntry(
                            kangxiNumber = r.getInt("kangxiNumber"),
                            lessonNumber = r.optInt("lessonNumber", lessonNumber),
                            radical = r.getString("radical"),
                            variants = r.getString("variants"),
                            nameZh = r.getString("nameZh"),
                            nameVi = r.getString("nameVi"),
                            meaningVi = r.getString("meaningVi"),
                            strokeCount = r.getInt("strokeCount"),
                            hanViet = r.getString("hanViet"),
                            hanVietHint = r.optString("hanVietHint", ""),
                            examples = examples
                        )
                    )
                }
                result.add(
                    RadicalLesson(
                        lessonNumber = lessonNumber,
                        titleZh = obj.getString("titleZh"),
                        titleVi = obj.getString("titleVi"),
                        subtitleVi = obj.getString("subtitleVi"),
                        strokeRangeLabel = obj.getString("strokeRangeLabel"),
                        radicals = radicals
                    )
                )
            }
            result
        }.getOrDefault(emptyList())
    }
}
