package com.example.data

import android.content.Context
import com.example.model.CharacterStrokeData
import com.example.model.StrokePoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import org.json.JSONObject

class StrokeRepository(private val context: Context) {

    private val cacheMutex = Mutex()
    private var cachedMap: Map<String, CharacterStrokeData>? = null

    suspend fun getStrokesFor(character: String): CharacterStrokeData? {
        val map = ensureLoaded()
        return map[character]
    }

    suspend fun getAllAvailableCharacters(): List<String> {
        return ensureLoaded().keys.toList()
    }

    private suspend fun ensureLoaded(): Map<String, CharacterStrokeData> {
        cachedMap?.let { return it }
        return cacheMutex.withLock {
            cachedMap?.let { return@withLock it }
            val loaded = withContext(Dispatchers.IO) {
                parseStrokesAsset()
            }
            cachedMap = loaded
            loaded
        }
    }

    private fun parseStrokesAsset(): Map<String, CharacterStrokeData> {
        return runCatching {
            val jsonStr = context.assets.open("strokes.json").bufferedReader().use { it.readText() }
            val root = JSONObject(jsonStr)
            val result = LinkedHashMap<String, CharacterStrokeData>(root.length())
            val keys = root.keys()
            while (keys.hasNext()) {
                val glyph = keys.next()
                val strokeArray = root.getJSONArray(glyph)
                val strokes = ArrayList<List<StrokePoint>>(strokeArray.length())
                for (i in 0 until strokeArray.length()) {
                    val pointArray = strokeArray.getJSONArray(i)
                    val points = ArrayList<StrokePoint>(pointArray.length())
                    for (j in 0 until pointArray.length()) {
                        val pt = pointArray.getJSONArray(j)
                        points.add(
                            StrokePoint(
                                x = pt.getDouble(0).toFloat(),
                                y = pt.getDouble(1).toFloat()
                            )
                        )
                    }
                    if (points.isNotEmpty()) {
                        strokes.add(points)
                    }
                }
                result[glyph] = CharacterStrokeData(character = glyph, strokes = strokes)
            }
            result
        }.getOrDefault(emptyMap())
    }
}
