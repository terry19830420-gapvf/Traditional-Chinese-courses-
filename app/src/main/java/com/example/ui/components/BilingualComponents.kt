package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CharacterEntry
import com.example.model.UiLanguageMode
import com.example.model.VocabEntry
import com.example.ui.theme.TraditionalChineseFontFamily

@Composable
fun bilingualText(
    mode: UiLanguageMode,
    vi: String,
    zh: String
): String {
    return when (mode) {
        UiLanguageMode.VIETNAMESE -> vi
        UiLanguageMode.CHINESE -> zh
        UiLanguageMode.BILINGUAL -> "$zh · $vi"
    }
}

/**
 * Highlights 〔syllable〕 markers inside Vietnamese Hán-Việt memory-bridge phrases
 * so learners immediately spot the anchor syllable inside a familiar compound word.
 */
fun highlightBridgeText(
    text: String,
    highlightColor: Color
): AnnotatedString {
    return buildAnnotatedString {
        var cursor = 0
        while (cursor < text.length) {
            val openIdx = text.indexOf('〔', cursor)
            if (openIdx < 0) {
                append(text.substring(cursor))
                break
            }
            val closeIdx = text.indexOf('〕', openIdx + 1)
            if (closeIdx < 0) {
                append(text.substring(cursor))
                break
            }
            if (openIdx > cursor) {
                append(text.substring(cursor, openIdx))
            }
            withStyle(
                SpanStyle(
                    color = highlightColor,
                    fontWeight = FontWeight.Bold
                )
            ) {
                append(text.substring(openIdx, closeIdx + 1))
            }
            cursor = closeIdx + 1
        }
    }
}

@Composable
fun CharacterLearningCard(
    entry: CharacterEntry,
    showZhuyin: Boolean,
    showHanViet: Boolean,
    isPracticed: Boolean,
    activeUtteranceId: String?,
    onSpeakChar: () -> Unit,
    onSpeakExample: () -> Unit,
    onOpenStrokeLab: () -> Unit,
    modifier: Modifier = Modifier
) {
    val charUttId = "char_${entry.char}"
    val exUttId = "char_ex_${entry.char}"

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Big Traditional Chinese Glyph Tile
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.size(84.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = entry.char,
                            fontFamily = TraditionalChineseFontFamily,
                            fontSize = 44.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Spacer(modifier = Modifier.width(14.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (showZhuyin) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(
                                    text = entry.zhuyin,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                        Text(
                            text = entry.pinyin,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (isPracticed) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = "Đã luyện viết",
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = entry.meaningVi,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    Text(
                        text = "Bộ ${entry.radical} · ${entry.strokeCount} nét",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (showHanViet) {
                        val bridgeText = entry.hanVietHint.ifBlank { entry.hanViet }
                        Text(
                            text = buildAnnotatedString {
                                append("聯想詞 (Hán-Việt): ")
                                append(highlightBridgeText(bridgeText, MaterialTheme.colorScheme.secondary))
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                TtsIconButton(
                    isSpeaking = activeUtteranceId == charUttId,
                    onClick = onSpeakChar,
                    contentDescription = "Phát âm chữ ${entry.char}",
                    testTag = "speak_char_${entry.char}"
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Từ ghép: ${entry.exampleWord}" + if (showZhuyin) " (${entry.exampleWordZhuyin})" else "",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = entry.exampleWordVi,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TtsIconButton(
                        isSpeaking = activeUtteranceId == exUttId,
                        onClick = onSpeakExample,
                        contentDescription = "Nghe từ ghép ${entry.exampleWord}",
                        testTag = "speak_word_${entry.char}"
                    )
                    OutlinedButton(
                        onClick = onOpenStrokeLab,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("stroke_char_${entry.char}")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Brush,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Bút thuận", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun VocabLearningCard(
    entry: VocabEntry,
    showZhuyin: Boolean,
    showHanViet: Boolean,
    activeUtteranceId: String?,
    availableStrokeChars: Set<String>,
    onSpeakWord: () -> Unit,
    onSpeakSentence: () -> Unit,
    onPracticeCharacter: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val wordUttId = "vocab_${entry.id}"
    val sentUttId = "vocab_sent_${entry.id}"

    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = if (entry.isIdiom) {
                                MaterialTheme.colorScheme.tertiaryContainer
                            } else {
                                MaterialTheme.colorScheme.secondaryContainer
                            }
                        ) {
                            Text(
                                text = if (entry.isIdiom) "成語 · Thành ngữ" else entry.categoryVi,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (entry.isIdiom) {
                                    MaterialTheme.colorScheme.onTertiaryContainer
                                } else {
                                    MaterialTheme.colorScheme.onSecondaryContainer
                                },
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        if (showHanViet) {
                            Text(
                                text = "漢越音 (Âm Hán-Việt): ${entry.hanViet}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.align(Alignment.CenterVertically)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = entry.word,
                        fontFamily = TraditionalChineseFontFamily,
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    if (showZhuyin) {
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "${entry.zhuyin}  (${entry.pinyin})",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = entry.meaningVi,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                TtsIconButton(
                    isSpeaking = activeUtteranceId == wordUttId,
                    onClick = onSpeakWord,
                    contentDescription = "Phát âm từ ${entry.word}",
                    testTag = "speak_vocab_${entry.id}"
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Example sentence block
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = entry.sentenceZh,
                            fontFamily = TraditionalChineseFontFamily,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (showZhuyin) {
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = entry.sentenceZhuyin,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = entry.sentenceVi,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    TtsIconButton(
                        isSpeaking = activeUtteranceId == sentUttId,
                        onClick = onSpeakSentence,
                        contentDescription = "Nghe câu ví dụ",
                        testTag = "speak_sentence_${entry.id}"
                    )
                }
            }

            // Tap any character in the word with available stroke data to open in Stroke Lab
            val strokeableChars = entry.word.map { it.toString() }.distinct().filter { it in availableStrokeChars }
            if (strokeableChars.isNotEmpty()) {
                Spacer(modifier = Modifier.height(10.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Luyện nét:",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )
                    strokeableChars.forEach { ch ->
                        Surface(
                            onClick = { onPracticeCharacter(ch) },
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier
                                .height(36.dp)
                                .testTag("vocab_stroke_${entry.id}_$ch")
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(horizontal = 10.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Brush,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(14.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = ch,
                                    fontFamily = TraditionalChineseFontFamily,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
