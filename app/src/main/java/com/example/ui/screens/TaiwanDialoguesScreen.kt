package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.relocation.BringIntoViewRequester
import androidx.compose.foundation.relocation.bringIntoViewRequester
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.DirectionsSubway
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.HomeWork
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Storefront
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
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
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.onSizeChanged
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.DialogueLine
import com.example.model.DialogueScenario
import com.example.ui.components.TtsIconButton
import com.example.ui.components.TtsPillButton
import com.example.ui.theme.TraditionalChineseFontFamily

private fun scenarioIcon(scenarioId: String): ImageVector = when (scenarioId) {
    "dlg_bubble_tea" -> Icons.Filled.LocalCafe
    "dlg_convenience_store" -> Icons.Filled.Storefront
    "dlg_mrt_bus" -> Icons.Filled.DirectionsSubway
    "dlg_night_market" -> Icons.Filled.Fastfood
    "dlg_directions" -> Icons.Filled.Directions
    "dlg_restaurant" -> Icons.Filled.Restaurant
    "dlg_clinic" -> Icons.Filled.MedicalServices
    "dlg_renting" -> Icons.Filled.HomeWork
    else -> Icons.Filled.Forum
}

private fun scenarioShortLabel(scenario: DialogueScenario): String = when (scenario.id) {
    "dlg_bubble_tea" -> "1. Trà sữa"
    "dlg_convenience_store" -> "2. Cửa hàng tiện lợi"
    "dlg_mrt_bus" -> "3. MRT & Xe buýt"
    "dlg_night_market" -> "4. Chợ đêm"
    "dlg_directions" -> "5. Hỏi đường"
    "dlg_restaurant" -> "6. Quán ăn"
    "dlg_clinic" -> "7. Phòng khám"
    "dlg_renting" -> "8. Thuê nhà"
    else -> "${scenario.number}. ${scenario.titleVi}"
}

@Composable
fun TaiwanDialoguesScreen(
    scenarios: List<DialogueScenario>,
    selectedScenarioId: String,
    practicedDialogueIds: Set<String>,
    showZhuyinDefault: Boolean,
    activeUtteranceId: String?,
    onBack: () -> Unit,
    onSelectScenario: (String) -> Unit,
    onPlayFullDialogue: (DialogueScenario, Boolean) -> Unit,
    onStopSpeaking: () -> Unit,
    onSpeakText: (text: String, utteranceId: String, slow: Boolean) -> Unit,
    onMarkPracticed: (String) -> Unit,
    showInlineBackButton: Boolean = true,
    modifier: Modifier = Modifier
) {
    val activeScenario = scenarios.firstOrNull { it.id == selectedScenarioId } ?: scenarios.first()
    val scrollState = rememberScrollState()
    val chipRowState = rememberLazyListState()
    var showVietnamese by rememberSaveable { mutableStateOf(true) }
    var showZhuyin by rememberSaveable { mutableStateOf(showZhuyinDefault) }

    val practicedCount = remember(scenarios, practicedDialogueIds) {
        scenarios.count { it.id in practicedDialogueIds }
    }
    val isScenarioPracticed = activeScenario.id in practicedDialogueIds
    val isPlayingAnyLineInScenario = remember(activeUtteranceId, activeScenario) {
        activeUtteranceId != null && activeScenario.lines.any { activeUtteranceId == "dlg_line_${it.id}" }
    }

    LaunchedEffect(activeScenario.id) {
        val idx = scenarios.indexOfFirst { it.id == activeScenario.id }.coerceAtLeast(0)
        chipRowState.animateScrollToItem(idx)
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .verticalScroll(scrollState)
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top Header with optional inline back button (hidden when global Back bar is visible)
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (showInlineBackButton) {
                    IconButton(
                        onClick = {
                            onStopSpeaking()
                            onBack()
                        },
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("btn_dialogue_back")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Quay lại trang chủ"
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "生活會話 · Hội thoại Đài Loan",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "8 tình huống thực tế có phát âm chậm & mẹo sống",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Progress Bar Card
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Tiến độ luyện hội thoại · 練習進度",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "$practicedCount / ${scenarios.size} tình huống",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    LinearProgressIndicator(
                        progress = { practicedCount.toFloat() / scenarios.size.coerceAtLeast(1).toFloat() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                    )
                }
            }

            // Scenario Selector Chips
            LazyRow(
                state = chipRowState,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(scenarios, key = { it.id }) { scenario ->
                    val isSelected = scenario.id == activeScenario.id
                    val isPracticed = scenario.id in practicedDialogueIds
                    FilterChip(
                        selected = isSelected,
                        onClick = { onSelectScenario(scenario.id) },
                        leadingIcon = if (isPracticed) {
                            {
                                Icon(
                                    imageVector = Icons.Filled.CheckCircle,
                                    contentDescription = "Đã luyện",
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        } else {
                            {
                                Icon(
                                    imageVector = scenarioIcon(scenario.id),
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        },
                        label = {
                            Text(
                                text = scenarioShortLabel(scenario),
                                style = MaterialTheme.typography.labelMedium
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                            selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("dialogue_chip_${scenario.id}")
                    )
                }
            }

            // Scenario Hero Card & Playback Controls
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            modifier = Modifier.size(52.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = scenarioIcon(activeScenario.id),
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = MaterialTheme.colorScheme.secondaryContainer
                                ) {
                                    Text(
                                        text = activeScenario.levelLabel,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                                Text(
                                    text = "${activeScenario.lines.size} lượt thoại",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = activeScenario.titleZh,
                                fontFamily = TraditionalChineseFontFamily,
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${activeScenario.titleVi} · ${activeScenario.subtitleVi}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = {
                                if (isPlayingAnyLineInScenario) {
                                    onStopSpeaking()
                                } else {
                                    onPlayFullDialogue(activeScenario, false)
                                }
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = if (isPlayingAnyLineInScenario) {
                                ButtonDefaults.buttonColors(
                                    containerColor = MaterialTheme.colorScheme.error,
                                    contentColor = MaterialTheme.colorScheme.onError
                                )
                            } else {
                                ButtonDefaults.buttonColors()
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("btn_dialogue_play_all")
                        ) {
                            Icon(
                                imageVector = if (isPlayingAnyLineInScenario) Icons.Filled.Stop else Icons.Filled.PlayArrow,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isPlayingAnyLineInScenario) "Dừng đọc" else "Nghe cả bài",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                        OutlinedButton(
                            onClick = { onPlayFullDialogue(activeScenario, true) },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("btn_dialogue_play_all_slow")
                        ) {
                            Text("Nghe chậm", style = MaterialTheme.typography.labelLarge)
                        }
                    }

                    // Display toggles + Practiced mark
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = showVietnamese,
                                onClick = { showVietnamese = !showVietnamese },
                                leadingIcon = {
                                    Icon(
                                        imageVector = if (showVietnamese) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                label = { Text("Nghĩa Việt", style = MaterialTheme.typography.labelMedium) },
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("toggle_dialogue_vi")
                            )
                        }
                        item {
                            FilterChip(
                                selected = showZhuyin,
                                onClick = { showZhuyin = !showZhuyin },
                                label = { Text("注音 Chú Âm", style = MaterialTheme.typography.labelMedium) },
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("toggle_dialogue_zhuyin")
                            )
                        }
                        item {
                            FilterChip(
                                selected = isScenarioPracticed,
                                onClick = { onMarkPracticed(activeScenario.id) },
                                leadingIcon = if (isScenarioPracticed) {
                                    {
                                        Icon(
                                            imageVector = Icons.Filled.CheckCircle,
                                            contentDescription = "Đã luyện",
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                } else {
                                    null
                                },
                                label = {
                                    Text(
                                        text = if (isScenarioPracticed) "Đã luyện" else "Đánh dấu đã luyện",
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                    selectedLeadingIconColor = MaterialTheme.colorScheme.secondary
                                ),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("btn_dialogue_mark_practiced")
                            )
                        }
                    }
                }
            }

            // Conversation Turns (Two-sided Chat Bubbles)
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                activeScenario.lines.forEach { line ->
                    val lineUttId = "dlg_line_${line.id}"
                    val lineSlowUttId = "${lineUttId}_slow"
                    DialogueTurnBubble(
                        line = line,
                        showZhuyin = showZhuyin,
                        showVietnamese = showVietnamese,
                        isSpeakingNormal = activeUtteranceId == lineUttId,
                        isSpeakingSlow = activeUtteranceId == lineSlowUttId,
                        onSpeakNormal = {
                            onSpeakText(line.textZh, lineUttId, false)
                            onMarkPracticed(activeScenario.id)
                        },
                        onSpeakSlow = {
                            onSpeakText(line.textZh, lineSlowUttId, true)
                            onMarkPracticed(activeScenario.id)
                        }
                    )
                }
            }

            // Key Swap Phrases Card
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "常用替換句 · Mẫu câu thay thế nhanh",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    activeScenario.keyPhrases.forEach { phrase ->
                        val phraseUttId = "dlg_phrase_${phrase.id}"
                        val isSpeaking = activeUtteranceId == phraseUttId
                        Surface(
                            onClick = {
                                onSpeakText(phrase.textZh, phraseUttId, false)
                                onMarkPracticed(activeScenario.id)
                            },
                            shape = RoundedCornerShape(14.dp),
                            color = if (isSpeaking) {
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                            } else {
                                MaterialTheme.colorScheme.surfaceContainer
                            },
                            border = if (isSpeaking) {
                                BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
                            } else {
                                null
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("dialogue_phrase_${phrase.id}")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = phrase.textZh,
                                        fontFamily = TraditionalChineseFontFamily,
                                        fontSize = 18.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (showZhuyin) {
                                        Text(
                                            text = phrase.zhuyin,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                    Text(
                                        text = phrase.meaningVi,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                TtsIconButton(
                                    isSpeaking = isSpeaking,
                                    onClick = {
                                        onSpeakText(phrase.textZh, phraseUttId, false)
                                        onMarkPracticed(activeScenario.id)
                                    },
                                    contentDescription = "Nghe mẫu câu ${phrase.textZh}",
                                    testTag = "speak_phrase_${phrase.id}"
                                )
                            }
                        }
                    }
                }
            }

            // Taiwan Culture & Living Tip
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.6f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.Top,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Lightbulb,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.size(24.dp)
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "台灣小撇步 · Mẹo sống tại Đài Loan",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                        Text(
                            text = activeScenario.cultureTipVi,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun DialogueTurnBubble(
    line: DialogueLine,
    showZhuyin: Boolean,
    showVietnamese: Boolean,
    isSpeakingNormal: Boolean,
    isSpeakingSlow: Boolean,
    onSpeakNormal: () -> Unit,
    onSpeakSlow: () -> Unit
) {
    val isActive = isSpeakingNormal || isSpeakingSlow
    val bringIntoViewRequester = remember(line.id) { BringIntoViewRequester() }
    var bubbleSize by remember(line.id) { mutableStateOf(IntSize.Zero) }
    val density = LocalDensity.current
    val verticalPadPx = remember(density) { with(density) { 48.dp.toPx() } }

    LaunchedEffect(isActive, line.id) {
        if (isActive) {
            withFrameNanos { }
            val rect = if (bubbleSize.height > 0) {
                Rect(
                    left = 0f,
                    top = -verticalPadPx,
                    right = bubbleSize.width.toFloat(),
                    bottom = bubbleSize.height.toFloat() + verticalPadPx
                )
            } else {
                null
            }
            bringIntoViewRequester.bringIntoView(rect)
        }
    }

    val containerColor = if (line.isUserSide) {
        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f)
    } else {
        MaterialTheme.colorScheme.surfaceContainer
    }
    val bubbleShape = RoundedCornerShape(
        topStart = 18.dp,
        topEnd = 18.dp,
        bottomStart = if (line.isUserSide) 18.dp else 4.dp,
        bottomEnd = if (line.isUserSide) 4.dp else 18.dp
    )
    val borderStroke = when {
        isActive -> BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
        !line.isUserSide -> BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        else -> null
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .onSizeChanged { bubbleSize = it }
            .bringIntoViewRequester(bringIntoViewRequester),
        horizontalArrangement = if (line.isUserSide) Arrangement.End else Arrangement.Start
    ) {
        Surface(
            shape = bubbleShape,
            color = containerColor,
            border = borderStroke,
            modifier = Modifier.fillMaxWidth(0.92f)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${line.speakerZh} · ${line.speakerVi}",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (line.isUserSide) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.secondary
                        }
                    )
                }

                Text(
                    text = line.textZh,
                    fontFamily = TraditionalChineseFontFamily,
                    fontSize = 19.sp,
                    lineHeight = 27.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                if (showZhuyin) {
                    Text(
                        text = line.zhuyin,
                        style = MaterialTheme.typography.bodySmall,
                        lineHeight = 18.sp,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = line.pinyin,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (showVietnamese) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = line.meaningVi,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TtsPillButton(
                        label = "Nghe",
                        isSpeaking = isSpeakingNormal,
                        onClick = onSpeakNormal,
                        testTag = "speak_${line.id}"
                    )
                    TtsPillButton(
                        label = "Chậm",
                        isSpeaking = isSpeakingSlow,
                        isSlow = true,
                        onClick = onSpeakSlow,
                        testTag = "speak_slow_${line.id}"
                    )
                }
            }
        }
    }
}
