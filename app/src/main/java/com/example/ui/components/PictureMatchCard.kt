package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Draw
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.PictureChoice
import com.example.model.PictureMatchItem
import com.example.ui.theme.TraditionalChineseFontFamily
import kotlin.random.Random

/**
 * Interactive Taiwan elementary 「我會國字 · 圈圈看」 worksheet card
 * placed at the end of each Grade 1–2 lesson.
 * Before answering, only the illustration and vertical Taiwan Zhuyin are shown.
 * Tapping a choice animates a hand-drawn circle ring around it and reveals both words.
 */
@Composable
fun PictureMatchWorksheetCard(
    lessonId: String,
    items: List<PictureMatchItem>,
    onSpeakText: (text: String, utteranceId: String, slow: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    if (items.isEmpty()) return

    var shuffleSeed by rememberSaveable(lessonId) { mutableIntStateOf(0) }
    val selectedByRow = remember(lessonId, shuffleSeed) { mutableStateMapOf<String, String>() }

    val orderedChoices = remember(lessonId, shuffleSeed, items) {
        val rng = Random(lessonId.hashCode() + shuffleSeed * 31)
        items.associate { item ->
            val pair = if (rng.nextBoolean()) {
                item.correct to item.distractor
            } else {
                item.distractor to item.correct
            }
            item.id to pair
        }
    }

    val answeredCount = selectedByRow.size
    val correctCount = items.count { selectedByRow[it.id] == it.correct.id }

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("card_picture_worksheet_$lessonId")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Worksheet Header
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
                            imageVector = Icons.Filled.Draw,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "我會國字 · 圈圈看",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                    }
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = if (answeredCount == items.size && correctCount == items.size) {
                            MaterialTheme.colorScheme.secondary
                        } else {
                            MaterialTheme.colorScheme.primaryContainer
                        }
                    ) {
                        Text(
                            text = "$correctCount/${items.size}",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = if (answeredCount == items.size && correctCount == items.size) {
                                MaterialTheme.colorScheme.onSecondary
                            } else {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            },
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    IconButton(
                        onClick = { shuffleSeed += 1 },
                        modifier = Modifier.testTag("btn_worksheet_reset_$lessonId")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Refresh,
                            contentDescription = "Làm lại bài圈圈看",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Text(
                text = "看左邊的國字，把正確的圖案圈起來 · Chạm vào hình khớp với chữ Hán bên trái",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items.forEachIndexed { idx, item ->
                    val chosenId = selectedByRow[item.id]
                    val isAnswered = chosenId != null
                    val pair = orderedChoices[item.id] ?: (item.correct to item.distractor)

                    WorksheetRow(
                        item = item,
                        leftChoice = pair.first,
                        rightChoice = pair.second,
                        selectedChoiceId = chosenId,
                        rowIndex = idx,
                        onPick = { choice ->
                            if (!isAnswered) {
                                selectedByRow[item.id] = choice.id
                                onSpeakText(
                                    item.correct.wordZh,
                                    "ws_${item.id}_${choice.id}",
                                    false
                                )
                            } else {
                                onSpeakText(choice.wordZh, "ws_replay_${choice.id}", false)
                            }
                        }
                    )
                }
            }

            AnimatedVisibility(
                visible = answeredCount == items.size,
                enter = fadeIn() + expandVertically()
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (correctCount == items.size) {
                        MaterialTheme.colorScheme.secondaryContainer
                    } else {
                        MaterialTheme.colorScheme.tertiaryContainer
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp)
                ) {
                    Text(
                        text = if (correctCount == items.size) {
                            "太棒了！全對 $correctCount/${items.size} 🎉 Chạm lại từng hình để nghe phát âm nhé!"
                        } else {
                            "Hoàn thành $correctCount/${items.size}！Chạm nút làm lại để luyện phân biệt âm gần nhau."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = if (correctCount == items.size) {
                            MaterialTheme.colorScheme.onSecondaryContainer
                        } else {
                            MaterialTheme.colorScheme.onTertiaryContainer
                        },
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun WorksheetRow(
    item: PictureMatchItem,
    leftChoice: PictureChoice,
    rightChoice: PictureChoice,
    selectedChoiceId: String?,
    rowIndex: Int,
    onPick: (PictureChoice) -> Unit
) {
    val isAnswered = selectedChoiceId != null
    val isRowCorrect = selectedChoiceId == item.correct.id

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.72f),
        border = BorderStroke(
            width = if (isAnswered) 1.5.dp else 1.dp,
            color = when {
                !isAnswered -> MaterialTheme.colorScheme.outlineVariant
                isRowCorrect -> MaterialTheme.colorScheme.secondary.copy(alpha = 0.65f)
                else -> MaterialTheme.colorScheme.error.copy(alpha = 0.5f)
            }
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("ws_row_${item.id}")
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Left: Big Traditional Chinese Character Card
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
                    modifier = Modifier
                        .width(68.dp)
                        .heightIn(min = 88.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = item.targetChar,
                            fontFamily = TraditionalChineseFontFamily,
                            fontSize = 40.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                // Right: Two Illustrated Choices with Vertical Zhuyin
                Row(
                    modifier = Modifier.weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf(leftChoice, rightChoice).forEachIndexed { colIdx, choice ->
                        PictureChoiceSticker(
                            choice = choice,
                            isAnswered = isAnswered,
                            isCorrect = choice.id == item.correct.id,
                            isSelected = selectedChoiceId == choice.id,
                            tintSeed = rowIndex * 2 + colIdx,
                            onClick = { onPick(choice) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("ws_choice_${choice.id}")
                        )
                    }
                }
            }

            AnimatedVisibility(
                visible = isAnswered,
                enter = fadeIn() + expandVertically()
            ) {
                Column(modifier = Modifier.padding(top = 8.dp)) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = item.contrastNoteVi,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

/**
 * Reusable single illustrated sticker choice with authentic vertical Taiwan Zhuyin
 * and an animated hand-drawn circle ring (`圈起來！`) when answered.
 */
@Composable
fun PictureChoiceSticker(
    choice: PictureChoice,
    isAnswered: Boolean,
    isCorrect: Boolean,
    isSelected: Boolean,
    tintSeed: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    minHeightDp: Int = 88
) {
    val showCorrectCircle = isAnswered && isCorrect
    val showWrongCircle = isAnswered && isSelected && !isCorrect

    val circleColor = when {
        showCorrectCircle -> MaterialTheme.colorScheme.secondary
        showWrongCircle -> MaterialTheme.colorScheme.error
        else -> Color.Transparent
    }
    val sweepAngle by animateFloatAsState(
        targetValue = if (showCorrectCircle || showWrongCircle) 352f else 0f,
        animationSpec = spring(stiffness = 260f, dampingRatio = 0.72f),
        label = "circle_sweep"
    )
    val bgColor by animateColorAsState(
        targetValue = when {
            showCorrectCircle -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
            showWrongCircle -> MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f)
            else -> MaterialTheme.colorScheme.surface
        },
        label = "sticker_bg"
    )
    val stickerCircleColor = when (tintSeed % 4) {
        0 -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
        1 -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f)
        2 -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f)
        else -> MaterialTheme.colorScheme.surfaceContainerHighest.copy(alpha = 0.7f)
    }

    Surface(
        shape = RoundedCornerShape(14.dp),
        color = bgColor,
        border = BorderStroke(
            width = 1.dp,
            color = when {
                showCorrectCircle -> MaterialTheme.colorScheme.secondary
                showWrongCircle -> MaterialTheme.colorScheme.error
                else -> MaterialTheme.colorScheme.outlineVariant
            }
        ),
        modifier = modifier
            .heightIn(min = minHeightDp.dp)
            .clickable(onClick = onClick)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp, vertical = 8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    // Illustrated sticker pictogram
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .size(52.dp)
                            .background(color = stickerCircleColor, shape = CircleShape)
                    ) {
                        Text(
                            text = choice.pictogram,
                            fontSize = 30.sp,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.width(6.dp))

                    // Authentic vertical Taiwan Zhuyin beside the illustration
                    VerticalZhuyinWord(
                        zhuyinPhrase = choice.zhuyin,
                        symbolColor = MaterialTheme.colorScheme.onSurface,
                        toneColor = MaterialTheme.colorScheme.primary
                    )
                }

                // Reveal word & Vietnamese meaning only AFTER answering (spoiler-free!)
                if (isAnswered) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        if (isCorrect) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = "Đáp án đúng",
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                        } else if (isSelected) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Đáp án sai",
                                tint = MaterialTheme.colorScheme.error,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                        }
                        Text(
                            text = "${choice.wordZh} · ${choice.meaningVi}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center,
                            maxLines = 2
                        )
                    }
                }
            }

            // Animated hand-drawn circle ring around the picture ("圈起來！")
            if (sweepAngle > 0f) {
                Canvas(
                    modifier = Modifier
                        .matchParentSize()
                        .padding(3.dp)
                ) {
                    val strokePx = 3.dp.toPx()
                    drawArc(
                        color = circleColor,
                        startAngle = -100f,
                        sweepAngle = sweepAngle,
                        useCenter = false,
                        topLeft = Offset(strokePx / 2f, strokePx / 2f),
                        size = Size(size.width - strokePx, size.height - strokePx),
                        style = Stroke(width = strokePx, cap = StrokeCap.Round)
                    )
                }
            }
        }
    }
}

/**
 * Renders a Zhuyin phrase (space-separated syllables) stacked vertically,
 * matching Taiwan elementary textbook worksheets (leading neutral dot ˙ sits on top).
 */
@Composable
fun VerticalZhuyinWord(
    zhuyinPhrase: String,
    symbolColor: Color,
    toneColor: Color,
    modifier: Modifier = Modifier
) {
    val syllables = remember(zhuyinPhrase) {
        zhuyinPhrase.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
    }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
        modifier = modifier
    ) {
        syllables.forEach { syllable ->
            val hasNeutral = '˙' in syllable
            val tone = syllable.firstOrNull { it == 'ˊ' || it == 'ˇ' || it == 'ˋ' }
            val bases = syllable.filter { it != '˙' && it != 'ˊ' && it != 'ˇ' && it != 'ˋ' }

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                if (hasNeutral) {
                    Text(
                        text = "˙",
                        fontFamily = TraditionalChineseFontFamily,
                        fontSize = 8.sp,
                        lineHeight = 7.sp,
                        fontWeight = FontWeight.Bold,
                        color = toneColor
                    )
                }
                bases.forEachIndexed { i, ch ->
                    val isLast = i == bases.lastIndex
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = ch.toString(),
                            fontFamily = TraditionalChineseFontFamily,
                            fontSize = 10.sp,
                            lineHeight = 10.5.sp,
                            fontWeight = FontWeight.Medium,
                            color = symbolColor
                        )
                        if (isLast && tone != null) {
                            Text(
                                text = tone.toString(),
                                fontFamily = TraditionalChineseFontFamily,
                                fontSize = 10.sp,
                                lineHeight = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = toneColor
                            )
                        }
                    }
                }
            }
        }
    }
}
