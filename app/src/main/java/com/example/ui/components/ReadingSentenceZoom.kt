package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.ZoomIn
import androidx.compose.material.icons.filled.ZoomOut
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.RubyToken
import com.example.ui.theme.TraditionalChineseFontFamily
import kotlin.math.roundToInt

/**
 * Discrete zoom levels shared by each lesson reading paragraph/sentence card.
 */
object ReadingZoomConfig {
    val steps: List<Float> = listOf(0.85f, 1.0f, 1.2f, 1.4f, 1.65f, 1.9f)
    const val DEFAULT_INDEX: Int = 1 // 100%

    fun clampIndex(index: Int): Int = index.coerceIn(0, steps.lastIndex)

    fun scaleForIndex(index: Int): Float = steps[clampIndex(index)]

    fun canZoomOut(index: Int): Boolean = clampIndex(index) > 0

    fun canZoomIn(index: Int): Boolean = clampIndex(index) < steps.lastIndex

    fun labelForIndex(index: Int): String = "${(scaleForIndex(index) * 100f).roundToInt()}%"
}

/**
 * Compact reusable zoom bar with 48.dp touch targets for zoom out, reset (tap percentage), and zoom in.
 */
@Composable
fun ZoomControlBar(
    zoomIndex: Int,
    onZoomOut: () -> Unit,
    onZoomIn: () -> Unit,
    onResetZoom: () -> Unit,
    descriptionZh: String,
    descriptionVi: String,
    testTagSuffix: String,
    modifier: Modifier = Modifier,
    defaultLabel: String = "字級"
) {
    val clampedIndex = ReadingZoomConfig.clampIndex(zoomIndex)
    val canZoomOut = ReadingZoomConfig.canZoomOut(clampedIndex)
    val canZoomIn = ReadingZoomConfig.canZoomIn(clampedIndex)
    val isModified = clampedIndex != ReadingZoomConfig.DEFAULT_INDEX
    val percentLabel = ReadingZoomConfig.labelForIndex(clampedIndex)

    val pillBg by animateColorAsState(
        targetValue = if (isModified) {
            MaterialTheme.colorScheme.primaryContainer
        } else {
            MaterialTheme.colorScheme.surfaceContainerHigh
        },
        label = "zoom_pill_bg"
    )
    val pillBorder by animateColorAsState(
        targetValue = if (isModified) {
            MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
        } else {
            MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)
        },
        label = "zoom_pill_border"
    )
    val pillContentColor = if (isModified) {
        MaterialTheme.colorScheme.onPrimaryContainer
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Left: current zoom percentage pill (tap to reset when modified)
        Box(
            contentAlignment = Alignment.CenterStart,
            modifier = Modifier
                .minimumInteractiveComponentSize()
                .clip(RoundedCornerShape(10.dp))
                .then(
                    if (isModified) {
                        Modifier.clickable(onClick = onResetZoom)
                    } else {
                        Modifier
                    }
                )
                .semantics {
                    contentDescription = if (isModified) {
                        "重設${descriptionZh}字級為 100% · Đặt lại cỡ chữ $descriptionVi"
                    } else {
                        "${descriptionZh}字級 $percentLabel · Cỡ chữ $descriptionVi: $percentLabel"
                    }
                }
                .testTag("btn_zoom_reset_$testTagSuffix")
        ) {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = pillBg,
                border = BorderStroke(1.dp, pillBorder)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = if (isModified) percentLabel else "$defaultLabel $percentLabel",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = if (isModified) FontWeight.Bold else FontWeight.Medium,
                        color = pillContentColor
                    )
                    if (isModified) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            imageVector = Icons.Filled.RestartAlt,
                            contentDescription = null,
                            tint = pillContentColor,
                            modifier = Modifier.size(14.dp)
                        )
                    }
                }
            }
        }

        // Right: zoom out / zoom in buttons (full default 48.dp touch target)
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(
                onClick = onZoomOut,
                enabled = canZoomOut,
                colors = IconButtonDefaults.iconButtonColors(
                    contentColor = MaterialTheme.colorScheme.primary,
                    disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.28f)
                ),
                modifier = Modifier.testTag("btn_zoom_out_$testTagSuffix")
            ) {
                Icon(
                    imageVector = Icons.Filled.ZoomOut,
                    contentDescription = "縮小${descriptionZh} · Thu nhỏ $descriptionVi",
                    modifier = Modifier.size(22.dp)
                )
            }

            IconButton(
                onClick = onZoomIn,
                enabled = canZoomIn,
                colors = IconButtonDefaults.iconButtonColors(
                    contentColor = MaterialTheme.colorScheme.primary,
                    disabledContentColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.28f)
                ),
                modifier = Modifier.testTag("btn_zoom_in_$testTagSuffix")
            ) {
                Icon(
                    imageVector = Icons.Filled.ZoomIn,
                    contentDescription = "放大${descriptionZh} · Phóng to $descriptionVi",
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}

/**
 * Compact per-paragraph zoom bar with 48.dp touch targets for zoom out, reset (tap percentage), and zoom in.
 */
@Composable
fun SentenceZoomBar(
    sentenceIndex: Int,
    zoomIndex: Int,
    onZoomOut: () -> Unit,
    onZoomIn: () -> Unit,
    onResetZoom: () -> Unit,
    modifier: Modifier = Modifier
) {
    ZoomControlBar(
        zoomIndex = zoomIndex,
        onZoomOut = onZoomOut,
        onZoomIn = onZoomIn,
        onResetZoom = onResetZoom,
        descriptionZh = "第 ${sentenceIndex + 1} 段",
        descriptionVi = "câu ${sentenceIndex + 1}",
        testTagSuffix = "sent_$sentenceIndex",
        modifier = modifier
    )
}

/**
 * Authentic Taiwan textbook style: Traditional character on the left, vertical Zhuyin + tone right beside it.
 * Scales smoothly with [zoomScale] and uses heightIn(min = ...) so tall stacks or system font scaling never clip.
 */
@Composable
fun ZhuyinCharacterToken(
    token: RubyToken,
    showZhuyin: Boolean,
    zoomScale: Float = 1.0f
) {
    val charFontSize = (22f * zoomScale).sp
    val charLineHeight = (26f * zoomScale).sp
    val minRowHeight = (38f * zoomScale).dp

    if (token.zhuyin.isBlank() || !showZhuyin) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier.heightIn(min = minRowHeight)
        ) {
            Text(
                text = token.text,
                fontFamily = TraditionalChineseFontFamily,
                fontSize = charFontSize,
                lineHeight = charLineHeight,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        return
    }

    val parsed = remember(token.zhuyin) { parseZhuyinLayout(token.zhuyin) }
    val zhuyinSymbolSize = (9f * zoomScale).sp
    val zhuyinSymbolLineHeight = (9.5f * zoomScale).sp
    val neutralDotSize = (8f * zoomScale).sp
    val neutralDotLineHeight = (7f * zoomScale).sp

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .heightIn(min = minRowHeight)
            .padding(end = (2f * zoomScale).dp)
    ) {
        Text(
            text = token.text,
            fontFamily = TraditionalChineseFontFamily,
            fontSize = charFontSize,
            lineHeight = charLineHeight,
            fontWeight = FontWeight.Medium,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.width((1f * zoomScale).dp))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (parsed.hasNeutralDot) {
                Text(
                    text = "˙",
                    fontFamily = TraditionalChineseFontFamily,
                    fontSize = neutralDotSize,
                    lineHeight = neutralDotLineHeight,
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
                        fontSize = zhuyinSymbolSize,
                        lineHeight = zhuyinSymbolLineHeight,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    if (isLast && parsed.toneMark != null) {
                        Text(
                            text = parsed.toneMark.toString(),
                            fontFamily = TraditionalChineseFontFamily,
                            fontSize = zhuyinSymbolSize,
                            lineHeight = zhuyinSymbolLineHeight,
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
