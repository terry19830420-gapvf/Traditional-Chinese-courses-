package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.PracticeGridStyle
import com.example.model.UiLanguageMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_preferences")

data class UserPreferences(
    val languageMode: UiLanguageMode = UiLanguageMode.BILINGUAL,
    val speechRate: Float = 0.85f,
    val showZhuyinRuby: Boolean = true,
    val showHanViet: Boolean = true,
    val gridStyle: PracticeGridStyle = PracticeGridStyle.MI_ZI_GE
)

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val LANGUAGE_MODE = stringPreferencesKey("language_mode")
        val SPEECH_RATE = floatPreferencesKey("speech_rate")
        val SHOW_ZHUYIN_RUBY = booleanPreferencesKey("show_zhuyin_ruby")
        val SHOW_HAN_VIET = booleanPreferencesKey("show_han_viet")
        val GRID_STYLE = stringPreferencesKey("grid_style")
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
            showZhuyinRuby = prefs[Keys.SHOW_ZHUYIN_RUBY] ?: true,
            showHanViet = prefs[Keys.SHOW_HAN_VIET] ?: true,
            gridStyle = grid
        )
    }

    suspend fun setLanguageMode(mode: UiLanguageMode) {
        context.dataStore.edit { it[Keys.LANGUAGE_MODE] = mode.name }
    }

    suspend fun setSpeechRate(rate: Float) {
        context.dataStore.edit { it[Keys.SPEECH_RATE] = rate.coerceIn(0.5f, 1.3f) }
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
}
