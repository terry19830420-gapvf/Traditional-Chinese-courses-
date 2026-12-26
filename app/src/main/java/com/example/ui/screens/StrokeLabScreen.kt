package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.CharacterEntry
import com.example.model.CharacterStrokeData
import com.example.model.PracticeGridStyle
import com.example.model.RadicalEntry
import com.example.model.ZhuyinSymbol
import com.example.ui.components.StrokePracticeBoard
import com.example.ui.components.TtsIconButton
import com.example.ui.theme.TraditionalChineseFontFamily

@Composable
fun StrokeLabScreen(
    currentGlyph: String,
    metaTitle: String,
    metaZhuyin: String,
    ttsText: String,
    strokeData: CharacterStrokeData?,
    gridStyle: PracticeGridStyle,
    practicedGlyphs: Set<String>,
    zhuyinSymbols: List<ZhuyinSymbol>,
    radicals: List<RadicalEntry>,
    characters: List<CharacterEntry>,
    activeUtteranceId: String?,
    onSelectGlyph: (glyph: String, title: String, zhuyin: String, ttsText: String) -> Unit,
    onSpeakText: (text: String, utteranceId: String, slow: Boolean) -> Unit,
    onToggleGrid: () -> Unit,
    onMarkPracticed: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var pickerCategory by rememberSaveable { mutableIntStateOf(0) } // 0=Chars, 1=Zhuyin, 2=Radicals
    val scrollState = rememberScrollState()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Compact Current Glyph Header + Audio
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.primaryContainer,
                        modifier = Modifier.size(56.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = currentGlyph,
                                fontFamily = TraditionalChineseFontFamily,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = metaTitle,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1
                        )
                        val strokeCount = strokeData?.strokes?.size ?: 0
                        val strokeSummary = if (strokeCount > 0) "$strokeCount nét" else "Tự luyện viết"
                        Text(
                            text = "Chú Âm: $metaZhuyin · $strokeSummary",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    val normId = "lab_norm_$currentGlyph"
                    val slowId = "lab_slow_$currentGlyph"
                    TtsIconButton(
                        isSpeaking = activeUtteranceId == normId,
                        onClick = { onSpeakText(ttsText, normId, false) },
                        contentDescription = "Đọc chuẩn $currentGlyph",
                        testTag = "btn_lab_speak_normal"
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    TtsIconButton(
                        isSpeaking = activeUtteranceId == slowId,
                        onClick = { onSpeakText(ttsText, slowId, true) },
                        contentDescription = "Đọc chậm $currentGlyph",
                        testTag = "btn_lab_speak_slow"
                    )
                }
            }

            // Interactive Stroke Practice Board
            StrokePracticeBoard(
                glyph = currentGlyph,
                strokeData = strokeData,
                gridStyle = gridStyle,
                onToggleGrid = onToggleGrid,
                onMarkPracticed = { onMarkPracticed(currentGlyph) },
                isPracticed = currentGlyph in practicedGlyphs
            )

            // Quick Switcher Strip
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(
                    text = "Chọn nhanh chữ để luyện viết:",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = pickerCategory == 0,
                        onClick = { pickerCategory = 0 },
                        label = { Text("Chữ Hán (${characters.size})") }
                    )
                    FilterChip(
                        selected = pickerCategory == 1,
                        onClick = { pickerCategory = 1 },
                        label = { Text("Chú Âm (${zhuyinSymbols.size})") }
                    )
                    FilterChip(
                        selected = pickerCategory == 2,
                        onClick = { pickerCategory = 2 },
                        label = { Text("Bộ thủ (${radicals.size})") }
                    )
                }

                LazyRow(
                    contentPadding = PaddingValues(vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    when (pickerCategory) {
                        0 -> items(characters, key = { it.char }) { item ->
                            GlyphChip(
                                glyph = item.char,
                                sub = "L${item.grade}",
                                selected = item.char == currentGlyph,
                                onClick = {
                                    onSelectGlyph(
                                        item.char,
                                        "${item.char} · ${item.meaningVi}",
                                        item.zhuyin,
                                        item.char
                                    )
                                }
                            )
                        }
                        1 -> items(zhuyinSymbols, key = { it.symbol }) { item ->
                            GlyphChip(
                                glyph = item.symbol,
                                sub = item.pinyin,
                                selected = item.symbol == currentGlyph,
                                onClick = {
                                    onSelectGlyph(
                                        item.symbol,
                                        "Chú Âm ${item.symbol} (${item.readingNotation})",
                                        item.symbol,
                                        item.symbol
                                    )
                                }
                            )
                        }
                        else -> items(radicals, key = { it.radical }) { item ->
                            GlyphChip(
                                glyph = item.radical,
                                sub = item.hanViet,
                                selected = item.radical == currentGlyph,
                                onClick = {
                                    onSelectGlyph(
                                        item.radical,
                                        "${item.nameZh} · ${item.nameVi}",
                                        "Bộ ${item.hanViet}",
                                        item.radical
                                    )
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun GlyphChip(
    glyph: String,
    sub: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
        border = BorderStroke(
            1.dp,
            if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = Modifier
            .size(width = 64.dp, height = 64.dp)
            .testTag("lab_pick_$glyph")
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = glyph,
                fontFamily = TraditionalChineseFontFamily,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = if (selected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = sub,
                style = MaterialTheme.typography.labelSmall,
                color = if (selected) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f) else MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
