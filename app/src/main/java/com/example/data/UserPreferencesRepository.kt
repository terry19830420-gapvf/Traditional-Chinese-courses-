package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.LessonProgressHelper
import com.example.model.PracticeGridStyle
import com.example.model.UiLanguageMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

data class UserPreferences(
    val languageMode: UiLanguageMode = UiLanguageMode.BILINGUAL,
    val speechRate: Float = 0.85f,
    val audioVolume: Float = 0.8f,
    val showZhuyinRuby: Boolean = true,
    val showHanViet: Boolean = true,
    val gridStyle: PracticeGridStyle = PracticeGridStyle.MI_ZI_GE,
    val studiedLessonIds: Set<String> = emptySet(),
    val quizBestScores: Map<String, Int> = emptyMap(),
    val lastStudiedLessonId: String = "g1_l1",
    val practicedDialogueIds: Set<String> = emptySet()
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val LANGUAGE_MODE = stringPreferencesKey("language_mode")
        val SPEECH_RATE = floatPreferencesKey("speech_rate")
        val AUDIO_VOLUME = floatPreferencesKey("audio_volume")
        val SHOW_ZHUYIN_RUBY = booleanPreferencesKey("show_zhuyin_ruby")
        val SHOW_HAN_VIET = booleanPreferencesKey("show_han_viet")
        val GRID_STYLE = stringPreferencesKey("grid_style")
        val STUDIED_LESSON_IDS = stringSetPreferencesKey("studied_lesson_ids")
        val QUIZ_BEST_SCORES = stringPreferencesKey("quiz_best_scores")
        val LAST_STUDIED_LESSON_ID = stringPreferencesKey("last_studied_lesson_id")
        val PRACTICED_DIALOGUE_IDS = stringSetPreferencesKey("practiced_dialogue_ids")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        val lang = prefs[Keys.LANGUAGE_MODE]?.let {
            runCatching { UiLanguageMode.valueOf(it) }.getOrNull()
        } ?: UiLanguageMode.BILINGUAL
        val grid = prefs[Keys.GRID_STYLE]?.let {
            runCatching { PracticeGridStyle.valueOf(it) }.getOrNull()
        } ?: PracticeGridStyle.MI_ZI_GE
        UserPreferences(
            languageMode = lang,
            speechRate = (prefs[Keys.SPEECH_RATE] ?: 0.85f).coerceIn(0.5f, 1.3f),
            audioVolume = (prefs[Keys.AUDIO_VOLUME] ?: 0.8f).coerceIn(0.0f, 1.0f),
            showZhuyinRuby = prefs[Keys.SHOW_ZHUYIN_RUBY] ?: true,
            showHanViet = prefs[Keys.SHOW_HAN_VIET] ?: true,
            gridStyle = grid,
            studiedLessonIds = prefs[Keys.STUDIED_LESSON_IDS] ?: emptySet(),
            quizBestScores = decodeScores(prefs[Keys.QUIZ_BEST_SCORES]),
            lastStudiedLessonId = prefs[Keys.LAST_STUDIED_LESSON_ID]?.takeIf { it.isNotBlank() } ?: "g1_l1",
            practicedDialogueIds = prefs[Keys.PRACTICED_DIALOGUE_IDS] ?: emptySet()
        )
    }

    suspend fun setLanguageMode(mode: UiLanguageMode) {
        context.dataStore.edit { it[Keys.LANGUAGE_MODE] = mode.name }
    }

    suspend fun setSpeechRate(rate: Float) {
        context.dataStore.edit { it[Keys.SPEECH_RATE] = rate.coerceIn(0.5f, 1.3f) }
    }

    suspend fun setAudioVolume(volume: Float) {
        context.dataStore.edit { it[Keys.AUDIO_VOLUME] = volume.coerceIn(0.0f, 1.0f) }
    }

    suspend fun setShowZhuyinRuby(show: Boolean) {
        context.dataStore.edit { it[Keys.SHOW_ZHUYIN_RUBY] = show }
    }

    suspend fun setShowHanViet(show: Boolean) {
        context.dataStore.edit { it[Keys.SHOW_HAN_VIET] = show }
    }

    suspend fun setGridStyle(style: PracticeGridStyle) {
        context.dataStore.edit { it[Keys.GRID_STYLE] = style.name }
    }

    suspend fun setLastStudiedLesson(lessonId: String) {
        if (lessonId.isBlank()) return
        context.dataStore.edit { it[Keys.LAST_STUDIED_LESSON_ID] = lessonId }
    }

    suspend fun markLessonStudied(lessonId: String) {
        if (lessonId.isBlank()) return
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.STUDIED_LESSON_IDS] ?: emptySet()
            prefs[Keys.STUDIED_LESSON_IDS] = current + lessonId
            prefs[Keys.LAST_STUDIED_LESSON_ID] = lessonId
        }
    }

    suspend fun markDialoguePracticed(dialogueId: String) {
        if (dialogueId.isBlank()) return
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.PRACTICED_DIALOGUE_IDS] ?: emptySet()
            prefs[Keys.PRACTICED_DIALOGUE_IDS] = current + dialogueId
        }
    }

    suspend fun recordQuizScore(lessonId: String, scorePercent: Int, passed: Boolean) {
        if (lessonId.isBlank()) return
        val clamped = scorePercent.coerceIn(0, 100)
        context.dataStore.edit { prefs ->
            val scores = decodeScores(prefs[Keys.QUIZ_BEST_SCORES]).toMutableMap()
            val prev = scores[lessonId] ?: 0
            if (clamped > prev || lessonId !in scores) {
                scores[lessonId] = maxOf(prev, clamped)
                prefs[Keys.QUIZ_BEST_SCORES] = encodeScores(scores)
            }
            if (passed) {
                val studied = prefs[Keys.STUDIED_LESSON_IDS] ?: emptySet()
                prefs[Keys.STUDIED_LESSON_IDS] = studied + lessonId
            }
            prefs[Keys.LAST_STUDIED_LESSON_ID] = lessonId
        }
    }

    companion object {
        const val PASS_THRESHOLD_PERCENT = LessonProgressHelper.PASS_SCORE_PERCENT

        internal fun decodeScores(raw: String?): Map<String, Int> {
            if (raw.isNullOrBlank()) return emptyMap()
            return raw.split(",")
                .mapNotNull { entry ->
                    val parts = entry.split(":")
                    if (parts.size != 2) return@mapNotNull null
                    val id = parts[0].trim()
                    val pct = parts[1].trim().toIntOrNull() ?: return@mapNotNull null
                    if (id.isEmpty()) null else id to pct.coerceIn(0, 100)
                }
                .toMap()
        }

        internal fun encodeScores(scores: Map<String, Int>): String {
            return scores.entries
                .sortedBy { it.key }
                .joinToString(",") { "${it.key}:${it.value.coerceIn(0, 100)}" }
        }
    }
}
