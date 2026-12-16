package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.SlowMotionVideo
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.LessonReading
import com.example.model.RubyToken
import com.example.ui.theme.TraditionalChineseFontFamily

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LessonReadingCard(
    lessonId: String,
    reading: LessonReading,
    globalShowZhuyin: Boolean,
    activeUtteranceId: String?,
    onSpeakText: (text: String, utteranceId: String, slow: Boolean) -> Unit,
    onStopSpeaking: () -> Unit,
    modifier: Modifier = Modifier
) {
    var localShowZhuyin by rememberSaveable(lessonId) { mutableStateOf(globalShowZhuyin) }
    var showTranslation by rememberSaveable(lessonId) { mutableStateOf(true) }

    LaunchedEffect(globalShowZhuyin) {
        localShowZhuyin = globalShowZhuyin
    }

    val fullUttId = "reading_full_$lessonId"
    val slowUttId = "reading_slow_$lessonId"
    val isFullSpeaking = activeUtteranceId == fullUttId
    val isSlowSpeaking = activeUtteranceId == slowUttId

    val fullTextToRead = remember(reading) {
        buildString {
            append(reading.titleZh)
            append("。")
            reading.sentences.forEach { append(it.textZh) }
        }
    }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header Badge + Toggles
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.MenuBook,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "課文朗讀 · Bài đọc khóa",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }

                Text(
                    text = "${reading.sentences.size} câu",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Passage Title (Traditional Chinese + Zhuyin + Vietnamese)
            Text(
                text = reading.titleZh,
                fontFamily = TraditionalChineseFontFamily,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (localShowZhuyin && reading.titleZhuyin.isNotBlank()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = reading.titleZhuyin,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = reading.titleVi,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.secondary
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Read-Aloud Controls (Full passage + Slow read + Stop)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = {
                        if (isFullSpeaking) {
                            onStopSpeaking()
                        } else {
                            onSpeakText(fullTextToRead, fullUttId, false)
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isFullSpeaking) {
                            MaterialTheme.colorScheme.error
                        } else {
                            MaterialTheme.colorScheme.primary
                        },
                        contentColor = if (isFullSpeaking) {
                            MaterialTheme.colorScheme.onError
                        } else {
                            MaterialTheme.colorScheme.onPrimary
                        }
                    ),
                    modifier = Modifier
                        .weight(1.2f)
                        .height(48.dp)
                        .testTag("btn_read_passage")
                ) {
                    Icon(
                        imageVector = if (isFullSpeaking) {
                            Icons.Filled.Stop
                        } else {
                            Icons.AutoMirrored.Filled.VolumeUp
                        },
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isFullSpeaking) "停止 · Dừng" else "朗讀課文 · Đọc bài",
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1
                    )
                }

                OutlinedButton(
                    onClick = {
                        if (isSlowSpeaking) {
                            onStopSpeaking()
                        } else {
                            onSpeakText(fullTextToRead, slowUttId, true)
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                    modifier = Modifier
                        .weight(0.9f)
                        .height(48.dp)
                        .testTag("btn_read_passage_slow")
                ) {
                    Icon(
                        imageVector = if (isSlowSpeaking) {
                            Icons.Filled.Stop
                        } else {
                            Icons.Filled.SlowMotionVideo
                        },
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isSlowSpeaking) "Dừng" else "慢速 · Chậm",
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Display Toggles (Zhuyin beside char + Vietnamese translation)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                FilterChip(
                    selected = localShowZhuyin,
                    onClick = { localShowZhuyin = !localShowZhuyin },
                    leadingIcon = {
                        Icon(
                            imageVector = if (localShowZhuyin) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    label = {
                        Text(
                            text = "注音 · Chú Âm",
                            style = MaterialTheme.typography.labelMedium
                        )
                    },
                    modifier = Modifier
                        .height(40.dp)
                        .testTag("btn_toggle_reading_zhuyin")
                )

                FilterChip(
                    selected = showTranslation,
                    onClick = { showTranslation = !showTranslation },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Translate,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    label = {
                        Text(
                            text = "Dịch Việt",
                            style = MaterialTheme.typography.labelMedium
                        )
                    },
                    modifier = Modifier
                        .height(40.dp)
                        .testTag("btn_toggle_reading_vi")
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(12.dp))

            // Sentences with Zhuyin placed vertically beside each Chinese character
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                reading.sentences.forEachIndexed { idx, sentence ->
                    val sentUttId = "reading_sent_${lessonId}_$idx"
                    val isSentSpeaking = activeUtteranceId == sentUttId

                    val sentContainerColor by animateColorAsState(
                        targetValue = if (isSentSpeaking) {
                            MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                        } else {
                            MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.72f)
                        },
                        label = "sent_bg"
                    )
                    val sentBorderColor by animateColorAsState(
                        targetValue = if (isSentSpeaking) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.outlineVariant
                        },
                        label = "sent_border"
                    )

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = sentContainerColor,
                        border = BorderStroke(1.dp, sentBorderColor),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.Top
                            ) {
                                // Sentence index badge
                                Surface(
                                    shape = CircleShape,
                                    color = if (isSentSpeaking) {
                                        MaterialTheme.colorScheme.primary
                                    } else {
                                        MaterialTheme.colorScheme.secondaryContainer
                                    },
                                    modifier = Modifier
                                        .padding(top = 4.dp)
                                        .size(22.dp)
                                ) {
                                    Box(contentAlignment = Alignment.Center) {
                                        Text(
                                            text = "${idx + 1}",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSentSpeaking) {
                                                MaterialTheme.colorScheme.onPrimary
                                            } else {
                                                MaterialTheme.colorScheme.onSecondaryContainer
                                            }
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.width(10.dp))

                                // Zhuyin-annotated character stream
                                FlowRow(
                                    modifier = Modifier.weight(1f),
                                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    sentence.tokens.forEach { token ->
                                        ZhuyinCharacterToken(
                                            token = token,
                                            showZhuyin = localShowZhuyin
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.width(6.dp))

                                TtsIconButton(
                                    isSpeaking = isSentSpeaking,
                                    onClick = {
                                        if (isSentSpeaking) {
                                            onStopSpeaking()
                                        } else {
                                            onSpeakText(sentence.textZh, sentUttId, false)
                                        }
                                    },
                                    contentDescription = "Đọc câu ${idx + 1}",
                                    testTag = "btn_read_sent_$idx"
                                )
                            }

                            if (showTranslation && sentence.textVi.isNotBlank()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = sentence.textVi,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(start = 32.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ZhuyinCharacterToken(
    token: RubyToken,
    showZhuyin: Boolean
) {
    if (token.zhuyin.isBlank() || !showZhuyin) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.height(38.dp)
        ) {
            Text(
                text = token.text,
                fontFamily = TraditionalChineseFontFamily,
                fontSize = 22.sp,
                lineHeight = 26.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        return
    }

    val parsed = remember(token.zhuyin) { parseZhuyinLayout(token.zhuyin) }

    // Authentic Taiwan textbook style: Traditional character on the left, vertical Zhuyin + tone right beside it
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .height(38.dp)
            .padding(end = 2.dp)
    ) {
        Text(
            text = token.text,
            fontFamily = TraditionalChineseFontFamily,
            fontSize = 22.sp,
            lineHeight = 26.sp,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.width(1.dp))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (parsed.hasNeutralDot) {
                Text(
                    text = "˙",
                    fontFamily = TraditionalChineseFontFamily,
                    fontSize = 8.sp,
                    lineHeight = 7.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            parsed.baseSymbols.forEachIndexed { symIndex, symbolChar ->
                val isLast = symIndex == parsed.baseSymbols.lastIndex
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = symbolChar.toString(),
                        fontFamily = TraditionalChineseFontFamily,
                        fontSize = 9.sp,
                        lineHeight = 9.5.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    if (isLast && parsed.toneMark != null) {
                        Text(
                            text = parsed.toneMark.toString(),
                            fontFamily = TraditionalChineseFontFamily,
                            fontSize = 9.sp,
                            lineHeight = 9.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.tertiary
                        )
                    }
                }
            }
        }
    }
}

private data class ParsedZhuyin(
    val baseSymbols: List<Char>,
    val toneMark: Char?,
    val hasNeutralDot: Boolean
)

private fun parseZhuyinLayout(zhuyin: String): ParsedZhuyin {
    var hasNeutral = false
    var tone: Char? = null
    val bases = ArrayList<Char>(3)
    for (ch in zhuyin) {
        when (ch) {
            '˙' -> hasNeutral = true
            'ˊ', 'ˇ', 'ˋ' -> tone = ch
            else -> bases.add(ch)
        }
    }
    return ParsedZhuyin(
        baseSymbols = bases,
        toneMark = tone,
        hasNeutralDot = hasNeutral
    )
}
