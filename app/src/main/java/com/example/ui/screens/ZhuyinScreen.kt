package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ZhuyinArticulationData
import com.example.model.ZhuyinCategory
import com.example.model.ZhuyinComboExample
import com.example.model.ZhuyinExample
import com.example.model.ZhuyinSymbol
import com.example.model.ZhuyinTone
import com.example.ui.components.TtsIconButton
import com.example.ui.components.TtsPillButton
import com.example.ui.components.ZhuyinMouthAnimationCard
import com.example.ui.theme.Tone1Color
import com.example.ui.theme.Tone2Color
import com.example.ui.theme.Tone3Color
import com.example.ui.theme.Tone4Color
import com.example.ui.theme.Tone5Color
import com.example.ui.theme.TraditionalChineseFontFamily

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ZhuyinScreen(
    symbols: List<ZhuyinSymbol>,
    tones: List<ZhuyinTone>,
    combos: List<ZhuyinComboExample>,
    selectedSymbol: ZhuyinSymbol,
    activeUtteranceId: String?,
    onSelectSymbol: (ZhuyinSymbol) -> Unit,
    onSpeakText: (text: String, utteranceId: String, slow: Boolean) -> Unit,
    onOpenStrokeLab: (glyph: String, title: String, zhuyin: String, ttsText: String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    val tabs = listOf("37 Ký hiệu (符號)", "5 Thanh điệu (聲調)", "Ghép âm (拼音)")

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) {
                Text(
                    text = "注音符號 · Bảng Chú Âm Đài Loan",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Chạm vào từng ký hiệu để nghe phát âm chuẩn Đài Loan và xem mẹo phát âm cho người Việt",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            PrimaryTabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { idx, title ->
                    Tab(
                        selected = selectedTab == idx,
                        onClick = { selectedTab = idx },
                        text = { Text(title, maxLines = 1, style = MaterialTheme.typography.labelLarge) },
                        modifier = Modifier.testTag("zhuyin_tab_$idx")
                    )
                }
            }

            when (selectedTab) {
                0 -> ZhuyinSymbolsTab(
                    symbols = symbols,
                    selectedSymbol = selectedSymbol,
                    activeUtteranceId = activeUtteranceId,
                    onSelectSymbol = onSelectSymbol,
                    onSpeakText = onSpeakText,
                    onOpenStrokeLab = onOpenStrokeLab
                )
                1 -> ZhuyinTonesTab(
                    tones = tones,
                    activeUtteranceId = activeUtteranceId,
                    onSpeakText = onSpeakText
                )
                2 -> ZhuyinBlenderTab(
                    combos = combos,
                    activeUtteranceId = activeUtteranceId,
                    onSpeakText = onSpeakText,
                    onOpenStrokeLab = onOpenStrokeLab
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ZhuyinSymbolsTab(
    symbols: List<ZhuyinSymbol>,
    selectedSymbol: ZhuyinSymbol,
    activeUtteranceId: String?,
    onSelectSymbol: (ZhuyinSymbol) -> Unit,
    onSpeakText: (text: String, utteranceId: String, slow: Boolean) -> Unit,
    onOpenStrokeLab: (glyph: String, title: String, zhuyin: String, ttsText: String) -> Unit
) {
    val initials = symbols.filter { it.category == ZhuyinCategory.INITIAL }
    val medials = symbols.filter { it.category == ZhuyinCategory.MEDIAL }
    val finals = symbols.filter { it.category == ZhuyinCategory.FINAL }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Spotlight Detail Card for selected Zhuyin symbol
        item {
            val uttId = "zhuyin_${selectedSymbol.symbol}"
            val exUttId = "zhuyin_ex_${selectedSymbol.symbol}"

            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(80.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = selectedSymbol.symbol,
                                    fontFamily = TraditionalChineseFontFamily,
                                    fontSize = 44.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = when (selectedSymbol.category) {
                                    ZhuyinCategory.INITIAL -> "聲母 · Thanh mẫu (Phụ âm đầu)"
                                    ZhuyinCategory.MEDIAL -> "介音 · Giới âm (Âm đệm)"
                                    ZhuyinCategory.FINAL -> "韻母 · Vận mẫu (Vần)"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Pinyin: ${selectedSymbol.pinyin}   IPA: ${selectedSymbol.ipa}",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Số nét viết: ${selectedSymbol.strokeCount} nét · Âm đọc chuẩn (呼讀音): ${selectedSymbol.readingNotation}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Animated mouth-shape & sagittal tongue articulation guide
                    val articulationProfile = ZhuyinArticulationData.bySymbol[selectedSymbol.symbol]
                    if (articulationProfile != null) {
                        val animUttId = "zy_anim_${selectedSymbol.symbol}"
                        ZhuyinMouthAnimationCard(
                            profile = articulationProfile,
                            isSpeaking = activeUtteranceId == animUttId || activeUtteranceId == uttId,
                            onSpeakSynced = { slow -> onSpeakText(selectedSymbol.symbol, animUttId, slow) }
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }

                    // Vietnamese pronunciation guide
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = "Mẹo phát âm cho người Việt:",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = selectedSymbol.vietnameseTip,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // 10 playable example words with distinct target-syllable pronunciations
                    val exampleList = selectedSymbol.examples.ifEmpty {
                        listOf(
                            ZhuyinExample(
                                word = selectedSymbol.exampleWord,
                                zhuyin = selectedSymbol.exampleZhuyin,
                                pinyin = "",
                                meaningVi = selectedSymbol.exampleVi
                            )
                        )
                    }
                    val sectionLabel = if (selectedSymbol.symbol == "ㄦ") {
                        "${exampleList.size} từ ví dụ (đủ 3 thanh ér / ěr / èr):"
                    } else {
                        "${exampleList.size} từ ví dụ phát âm khác nhau:"
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = sectionLabel,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Chạm để nghe",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    if (selectedSymbol.symbol == "ㄦ") {
                        Text(
                            text = "Lưu ý: Trong tiếng Trung, âm ㄦ chỉ có 3 thanh thông dụng (ㄦˊ, ㄦˇ, ㄦˋ), nên danh sách gồm 10 từ khác nhau trải đều 3 thanh.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        exampleList.chunked(2).forEachIndexed { rowIdx, pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                pair.forEachIndexed { colIdx, ex ->
                                    val idx = rowIdx * 2 + colIdx
                                    val itemUttId = if (idx == 0) exUttId else "zhuyin_ex_${selectedSymbol.symbol}_$idx"
                                    ZhuyinExampleTile(
                                        example = ex,
                                        targetSymbol = selectedSymbol.symbol,
                                        isSpeaking = activeUtteranceId == itemUttId,
                                        onClick = { onSpeakText(ex.word, itemUttId, false) },
                                        testTag = if (idx == 0) "btn_zhuyin_example_audio" else "btn_zhuyin_example_$idx",
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                if (pair.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        TtsPillButton(
                            label = "Phát âm chuẩn",
                            isSpeaking = activeUtteranceId == uttId,
                            onClick = { onSpeakText(selectedSymbol.symbol, uttId, false) },
                            testTag = "btn_zhuyin_speak",
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedButton(
                            onClick = {
                                onOpenStrokeLab(
                                    selectedSymbol.symbol,
                                    "Chú Âm ${selectedSymbol.symbol} (${selectedSymbol.readingNotation})",
                                    selectedSymbol.symbol,
                                    selectedSymbol.symbol
                                )
                            },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("btn_zhuyin_stroke")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Brush,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Luyện viết nét", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }
        }

        // 21 Initials
        item {
            ZhuyinGroupSection(
                title = "21 Thanh mẫu (聲母)",
                subtitle = "Âm đầu · Chạm để nghe và xem hướng dẫn",
                items = initials,
                selectedSymbol = selectedSymbol,
                onSelect = onSelectSymbol
            )
        }

        // 3 Medials
        item {
            ZhuyinGroupSection(
                title = "3 Giới âm (介音)",
                subtitle = "Vừa làm âm đệm vừa làm vần chính",
                items = medials,
                selectedSymbol = selectedSymbol,
                onSelect = onSelectSymbol
            )
        }

        // 13 Finals
        item {
            ZhuyinGroupSection(
                title = "13 Vận mẫu (韻母)",
                subtitle = "Âm vần phía sau",
                items = finals,
                selectedSymbol = selectedSymbol,
                onSelect = onSelectSymbol
            )
        }
    }
}

private fun highlightZhuyinSyllable(
    zhuyin: String,
    targetSymbol: String,
    highlightColor: Color
): AnnotatedString {
    return buildAnnotatedString {
        val syllables = zhuyin.split(" ")
        syllables.forEachIndexed { idx, syll ->
            if (idx > 0) append(" ")
            if (targetSymbol in syll) {
                withStyle(
                    SpanStyle(
                        color = highlightColor,
                        fontWeight = FontWeight.Bold
                    )
                ) {
                    append(syll)
                }
            } else {
                append(syll)
            }
        }
    }
}

@Composable
private fun ZhuyinExampleTile(
    example: ZhuyinExample,
    targetSymbol: String,
    isSpeaking: Boolean,
    onClick: () -> Unit,
    testTag: String,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = if (isSpeaking) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceContainer
        },
        border = BorderStroke(
            width = if (isSpeaking) 1.5.dp else 1.dp,
            color = if (isSpeaking) {
                MaterialTheme.colorScheme.primary
            } else {
                MaterialTheme.colorScheme.outlineVariant
            }
        ),
        modifier = modifier
            .heightIn(min = 78.dp)
            .testTag(testTag)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = example.word,
                    fontFamily = TraditionalChineseFontFamily,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = if (isSpeaking) {
                        MaterialTheme.colorScheme.onPrimaryContainer
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    },
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                    contentDescription = "Nghe từ ví dụ ${example.word}",
                    tint = if (isSpeaking) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.72f)
                    },
                    modifier = Modifier.size(16.dp)
                )
            }
            Text(
                text = highlightZhuyinSyllable(
                    zhuyin = example.zhuyin,
                    targetSymbol = targetSymbol,
                    highlightColor = MaterialTheme.colorScheme.primary
                ),
                fontFamily = TraditionalChineseFontFamily,
                style = MaterialTheme.typography.labelMedium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = if (isSpeaking) {
                    MaterialTheme.colorScheme.onPrimaryContainer
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                }
            )
            if (example.pinyin.isNotBlank()) {
                Text(
                    text = example.pinyin,
                    style = MaterialTheme.typography.labelSmall,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.85f)
                )
            }
            Text(
                text = example.meaningVi,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = if (isSpeaking) {
                    MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f)
                } else {
                    MaterialTheme.colorScheme.onSurfaceVariant
                }
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ZhuyinGroupSection(
    title: String,
    subtitle: String,
    items: List<ZhuyinSymbol>,
    selectedSymbol: ZhuyinSymbol,
    onSelect: (ZhuyinSymbol) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items.forEach { sym ->
                val isSelected = sym.symbol == selectedSymbol.symbol
                Surface(
                    onClick = { onSelect(sym) },
                    shape = RoundedCornerShape(14.dp),
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.surface
                    },
                    border = BorderStroke(
                        width = if (isSelected) 2.dp else 1.dp,
                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier
                        .size(width = 66.dp, height = 64.dp)
                        .testTag("zhuyin_key_${sym.symbol}")
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = sym.symbol,
                            fontFamily = TraditionalChineseFontFamily,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = sym.pinyin,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isSelected) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f) else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ZhuyinTonesTab(
    tones: List<ZhuyinTone>,
    activeUtteranceId: String?,
    onSpeakText: (text: String, utteranceId: String, slow: Boolean) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.secondaryContainer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Tiếng Trung Đài Loan có 4 thanh điệu chính + 1 thanh nhẹ. Người Việt có lợi thế lớn vì tiếng Việt cũng là ngôn ngữ thanh điệu!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(14.dp)
                )
            }
        }

        items(tones, key = { it.number }) { tone ->
            val toneColor = when (tone.number) {
                1 -> Tone1Color
                2 -> Tone2Color
                3 -> Tone3Color
                4 -> Tone4Color
                else -> Tone5Color
            }
            val uttId = "tone_${tone.number}"

            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = toneColor.copy(alpha = 0.14f),
                        modifier = Modifier.size(64.dp)
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = tone.exampleChar,
                                fontFamily = TraditionalChineseFontFamily,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = toneColor
                            )
                            Text(
                                text = tone.exampleZhuyin,
                                style = MaterialTheme.typography.labelSmall,
                                color = toneColor
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${tone.nameVi} · ${tone.nameZh}",
                            style = MaterialTheme.typography.titleMedium,
                            color = toneColor
                        )
                        Text(
                            text = "Dấu: ${tone.mark} · Cao độ: ${tone.contour}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = tone.descriptionVi,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Ví dụ: ${tone.exampleChar} (${tone.exampleZhuyin}) = ${tone.exampleVi}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    TtsIconButton(
                        isSpeaking = activeUtteranceId == uttId,
                        onClick = { onSpeakText(tone.exampleChar, uttId, true) },
                        contentDescription = "Nghe thanh ${tone.number}",
                        testTag = "btn_tone_speak_${tone.number}"
                    )
                }
            }
        }
    }
}

@Composable
private fun ZhuyinBlenderTab(
    combos: List<ZhuyinComboExample>,
    activeUtteranceId: String?,
    onSpeakText: (text: String, utteranceId: String, slow: Boolean) -> Unit,
    onOpenStrokeLab: (glyph: String, title: String, zhuyin: String, ttsText: String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "Ghép Thanh mẫu + Giới âm + Vận mẫu + Thanh điệu để tạo thành âm tiết tiếng Trung Đài Loan hoàn chỉnh.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(14.dp)
                )
            }
        }

        items(combos, key = { it.combinedZhuyin + it.character }) { combo ->
            val uttId = "combo_${combo.character}"
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        modifier = Modifier.size(60.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = combo.character,
                                fontFamily = TraditionalChineseFontFamily,
                                fontSize = 30.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        val formula = listOf(combo.initial, combo.medial, combo.finalSymbol)
                            .filter { it.isNotEmpty() }
                            .joinToString(" + ")
                        Text(
                            text = "$formula  →  ${combo.combinedZhuyin}",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "${combo.character} · ${combo.meaningVi}",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    TtsIconButton(
                        isSpeaking = activeUtteranceId == uttId,
                        onClick = { onSpeakText(combo.character, uttId, false) },
                        contentDescription = "Nghe ${combo.character}",
                        testTag = "btn_combo_speak_${combo.character}"
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    OutlinedButton(
                        onClick = {
                            onOpenStrokeLab(
                                combo.character,
                                "${combo.character} · ${combo.meaningVi}",
                                combo.combinedZhuyin,
                                combo.character
                            )
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.height(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Brush,
                            contentDescription = "Luyện viết ${combo.character}",
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}
