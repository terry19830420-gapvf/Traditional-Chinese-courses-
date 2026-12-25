package com.example.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.media.PlaybackParams
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.annotation.RawRes
import com.example.R
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

class TaiwanTtsManager(context: Context) {

    private val appContext = context.applicationContext

    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady.asStateFlow()

    private val _isTaiwanLocaleAvailable = MutableStateFlow(true)
    val isTaiwanLocaleAvailable: StateFlow<Boolean> = _isTaiwanLocaleAvailable.asStateFlow()

    private val _activeUtteranceId = MutableStateFlow<String?>(null)
    val activeUtteranceId: StateFlow<String?> = _activeUtteranceId.asStateFlow()

    private var tts: TextToSpeech? = null
    private var mediaPlayer: MediaPlayer? = null

    init {
        tts = TextToSpeech(appContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                configureTaiwanLocale()
            } else {
                _isReady.value = false
                _isTaiwanLocaleAvailable.value = false
            }
        }
    }

    private fun configureTaiwanLocale() {
        val engine = tts ?: return
        val taiwanLocale = Locale.Builder()
            .setLanguage("zh")
            .setRegion("TW")
            .build()

        val candidates = listOf(
            taiwanLocale,
            Locale.TRADITIONAL_CHINESE,
            Locale.CHINESE
        )

        var configured = false
        for (locale in candidates) {
            val result = engine.setLanguage(locale)
            if (result != TextToSpeech.LANG_MISSING_DATA &&
                result != TextToSpeech.LANG_NOT_SUPPORTED
            ) {
                configured = true
                break
            }
        }

        _isTaiwanLocaleAvailable.value = configured
        _isReady.value = true

        engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                _activeUtteranceId.value = utteranceId
            }

            override fun onDone(utteranceId: String?) {
                if (_activeUtteranceId.value == utteranceId) {
                    _activeUtteranceId.value = null
                }
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                if (_activeUtteranceId.value == utteranceId) {
                    _activeUtteranceId.value = null
                }
            }

            override fun onError(utteranceId: String?, errorCode: Int) {
                if (_activeUtteranceId.value == utteranceId) {
                    _activeUtteranceId.value = null
                }
            }
        })
    }

    fun speak(
        text: String,
        speechRate: Float = 0.85f,
        utteranceId: String = text,
        volume: Float = DEFAULT_VOLUME
    ) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return
        val safeVolume = volume.coerceIn(0.0f, 1.0f)

        stopMediaPlayer()
        tts?.stop()

        val zhuyinRawRes = ZHUYIN_RAW_MAP[trimmed]
        if (zhuyinRawRes != null) {
            playZhuyinClip(
                rawRes = zhuyinRawRes,
                speechRate = speechRate,
                volume = safeVolume,
                utteranceId = utteranceId
            )
            return
        }

        val engine = tts ?: return
        if (!_isReady.value) return
        engine.setSpeechRate(speechRate.coerceIn(0.4f, 1.5f))
        engine.setPitch(1.0f)
        val params = Bundle().apply {
            putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, safeVolume)
        }
        _activeUtteranceId.value = utteranceId
        engine.speak(trimmed, TextToSpeech.QUEUE_FLUSH, params, utteranceId)
    }

    fun speakSequence(
        items: List<Pair<String, String>>,
        speechRate: Float = 0.85f,
        volume: Float = DEFAULT_VOLUME,
        pauseMs: Long = 450L
    ) {
        val validItems = items.filter { it.first.isNotBlank() }
        if (validItems.isEmpty()) return
        val safeVolume = volume.coerceIn(0.0f, 1.0f)

        stopMediaPlayer()
        val engine = tts ?: return
        if (!_isReady.value) return
        engine.stop()
        engine.setSpeechRate(speechRate.coerceIn(0.4f, 1.5f))
        engine.setPitch(1.0f)

        val params = Bundle().apply {
            putFloat(TextToSpeech.Engine.KEY_PARAM_VOLUME, safeVolume)
        }
        validItems.forEachIndexed { idx, (text, utteranceId) ->
            val queueMode = if (idx == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
            if (idx == 0) {
                _activeUtteranceId.value = utteranceId
            }
            engine.speak(text.trim(), queueMode, params, utteranceId)
            if (idx < validItems.lastIndex && pauseMs > 0L) {
                engine.playSilentUtterance(pauseMs, TextToSpeech.QUEUE_ADD, "${utteranceId}_pause")
            }
        }
    }

    private fun playZhuyinClip(
        @RawRes rawRes: Int,
        speechRate: Float,
        volume: Float,
        utteranceId: String
    ) {
        try {
            val player = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .build()
                )
                appContext.resources.openRawResourceFd(rawRes).use { afd ->
                    setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                }
                prepare()
                setVolume(volume, volume)
                val targetSpeed = if (speechRate < 0.72f) 0.70f else 1.0f
                if (targetSpeed != 1.0f) {
                    runCatching {
                        playbackParams = PlaybackParams().setSpeed(targetSpeed)
                    }
                }
                setOnCompletionListener { mp ->
                    if (_activeUtteranceId.value == utteranceId) {
                        _activeUtteranceId.value = null
                    }
                    if (mediaPlayer === mp) {
                        mediaPlayer = null
                    }
                    mp.release()
                }
                setOnErrorListener { mp, _, _ ->
                    if (_activeUtteranceId.value == utteranceId) {
                        _activeUtteranceId.value = null
                    }
                    if (mediaPlayer === mp) {
                        mediaPlayer = null
                    }
                    mp.release()
                    true
                }
            }
            mediaPlayer = player
            _activeUtteranceId.value = utteranceId
            player.start()
        } catch (_: Throwable) {
            if (_activeUtteranceId.value == utteranceId) {
                _activeUtteranceId.value = null
            }
        }
    }

    private fun stopMediaPlayer() {
        mediaPlayer?.let { player ->
            runCatching {
                if (player.isPlaying) {
                    player.stop()
                }
            }
            runCatching { player.release() }
        }
        mediaPlayer = null
    }

    fun stop() {
        stopMediaPlayer()
        tts?.stop()
        _activeUtteranceId.value = null
    }

    fun shutdown() {
        stopMediaPlayer()
        tts?.stop()
        tts?.shutdown()
        tts = null
        _activeUtteranceId.value = null
    }

    companion object {
        const val DEFAULT_VOLUME = 0.8f

        // Official Taiwan MOE 《國語注音符號手冊》 audio mapping (CC BY 4.0)
        private val ZHUYIN_RAW_MAP: Map<String, Int> = mapOf(
            "ㄅ" to R.raw.zy_01,
            "ㄆ" to R.raw.zy_02,
            "ㄇ" to R.raw.zy_03,
            "ㄈ" to R.raw.zy_04,
            "ㄉ" to R.raw.zy_05,
            "ㄊ" to R.raw.zy_06,
            "ㄋ" to R.raw.zy_07,
            "ㄌ" to R.raw.zy_08,
            "ㄍ" to R.raw.zy_09,
            "ㄎ" to R.raw.zy_10,
            "ㄏ" to R.raw.zy_11,
            "ㄐ" to R.raw.zy_12,
            "ㄑ" to R.raw.zy_13,
            "ㄒ" to R.raw.zy_14,
            "ㄓ" to R.raw.zy_15,
            "ㄔ" to R.raw.zy_16,
            "ㄕ" to R.raw.zy_17,
            "ㄖ" to R.raw.zy_18,
            "ㄗ" to R.raw.zy_19,
            "ㄘ" to R.raw.zy_20,
            "ㄙ" to R.raw.zy_21,
            "ㄚ" to R.raw.zy_22,
            "ㄛ" to R.raw.zy_23,
            "ㄜ" to R.raw.zy_24,
            "ㄝ" to R.raw.zy_25,
            "ㄞ" to R.raw.zy_26,
            "ㄟ" to R.raw.zy_27,
            "ㄠ" to R.raw.zy_28,
            "ㄡ" to R.raw.zy_29,
            "ㄢ" to R.raw.zy_30,
            "ㄣ" to R.raw.zy_31,
            "ㄤ" to R.raw.zy_32,
            "ㄥ" to R.raw.zy_33,
            "ㄦ" to R.raw.zy_34,
            "ㄧ" to R.raw.zy_35,
            "ㄨ" to R.raw.zy_36,
            "ㄩ" to R.raw.zy_37
        )
    }
}
