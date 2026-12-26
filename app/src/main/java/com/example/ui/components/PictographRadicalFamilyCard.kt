package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.PictographMotif
import com.example.model.PictographRadicalFamily
import com.example.model.RadicalFamilyChild
import com.example.ui.theme.TraditionalChineseFontFamily
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * Interactive pictographic radical family tree card modeled after
 * Taiwan elementary 「我會認字」 textbooks (e.g. 雨 ㄩˇ -> 雲 ㄩㄣˊ / 雷 ㄌㄟˊ / 電 ㄉㄧㄢˋ).
 *
 * Uses Material 3 theme roles for dark/light harmony, custom Canvas pictograph
 * silhouettes + 3 radiating branch arrows, VerticalZhuyinWord, and tap-to-listen TTS.
 */
@Composable
fun PictographRadicalFamilyCard(
    family: PictographRadicalFamily,
    activeUtteranceId: String?,
    onSpeakText: (text: String, utteranceId: String) -> Unit,
    modifier: Modifier = Modifier,
    onOpenStrokeLab: ((glyph: String, title: String, zhuyin: String, ttsText: String) -> Unit)? = null,
    utterancePrefix: String = "fam"
) {
    val palette = motifPalette(family.motif)
    val radicalUttId = "${utterancePrefix}_rad_${family.radical}"
    val isRadicalSpeaking = activeUtteranceId == radicalUttId

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.5.dp, palette.accent.copy(alpha = 0.45f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("card_pictograph_family_${family.radical}")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = palette.container
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = null,
                            tint = palette.accent,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "象形部首家族 · 我會認字",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = palette.onContainer
                        )
                    }
                }

                if (family.variantHint != family.radical) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerHighest
                    ) {
                        Text(
                            text = "變體 ${family.variantHint}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "看象形記一族字 · Chạm vào bộ thủ hoặc từng chữ để nghe phát âm",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Main Tree Stage (soft gradient canvas backing just like textbook slide)
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = Color.Transparent,
                border = BorderStroke(1.dp, palette.accent.copy(alpha = 0.22f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            brush = Brush.verticalGradient(
                                colors = listOf(
                                    palette.container.copy(alpha = 0.55f),
                                    palette.container.copy(alpha = 0.22f)
                                )
                            )
                        )
                        .padding(horizontal = 10.dp, vertical = 14.dp)
                ) {
                    // Central Pictograph Radical Node
                    CentralRadicalNode(
                        family = family,
                        palette = palette,
                        isSpeaking = isRadicalSpeaking,
                        onClick = { onSpeakText(family.radical, radicalUttId) },
                        modifier = Modifier.testTag("btn_family_root_${family.radical}")
                    )

                    // Three Radiating Branch Arrows
                    BranchArrowsCanvas(
                        arrowColor = palette.arrowColor,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(34.dp)
                            .padding(horizontal = 18.dp)
                    )

                    // Three Derived Family Character Nodes
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        family.children.forEach { child ->
                            val childUttId = "${utterancePrefix}_child_${family.radical}_${child.char}"
                            val speakText = child.wordExample.ifBlank { child.char }
                            FamilyChildTile(
                                child = child,
                                palette = palette,
                                isSpeaking = activeUtteranceId == childUttId,
                                onClick = { onSpeakText(speakText, childUttId) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("btn_family_child_${family.radical}_${child.char}")
                            )
                        }
                    }

                    if (onOpenStrokeLab != null) {
                        Spacer(modifier = Modifier.height(8.dp))
                        FamilyStrokePillRow(
                            family = family,
                            onOpenStrokeLab = onOpenStrokeLab,
                            tagPrefix = "btn_family_stroke"
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Pictographic Origin Note (Vietnamese)
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                ) {
                    Text(
                        text = family.pictogram,
                        fontSize = 20.sp
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = family.originVi,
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
 * Compact collapsible card placed at the end of Grade 1–2 lessons that introduce
 * characters belonging to curated pictographic radicals (Option B linkage).
 */
@Composable
fun LessonRadicalFamilyCard(
    lessonId: String,
    families: List<PictographRadicalFamily>,
    activeUtteranceId: String?,
    onSpeakText: (text: String, utteranceId: String) -> Unit,
    modifier: Modifier = Modifier,
    onOpenStrokeLab: ((glyph: String, title: String, zhuyin: String, ttsText: String) -> Unit)? = null
) {
    if (families.isEmpty()) return

    var expanded by rememberSaveable(lessonId) { mutableStateOf(false) }
    var selectedIdx by rememberSaveable(lessonId) { mutableIntStateOf(0) }
    val safeIdx = selectedIdx.coerceIn(0, families.lastIndex)
    val activeFamily = families[safeIdx]
    val palette = motifPalette(activeFamily.motif)

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("card_lesson_radical_family_$lessonId")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Collapsible Header (>= 48.dp touch target)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable { expanded = !expanded }
                    .padding(horizontal = 4.dp, vertical = 4.dp)
                    .testTag("btn_toggle_lesson_radical_family_$lessonId")
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = activeFamily.pictogram,
                            fontSize = 20.sp
                        )
                    }
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "象形部首家族 · 我會認字",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    val radNames = families.joinToString(" · ") { "${it.radical}部" }
                    Text(
                        text = "Liên kết bài học: $radNames (${families.size} sơ đồ)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                    contentDescription = if (expanded) "Thu gọn sơ đồ bộ thủ" else "Mở rộng sơ đồ bộ thủ",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            AnimatedVisibility(
                visible = expanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(modifier = Modifier.padding(top = 10.dp)) {
                    if (families.size > 1) {
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 10.dp)
                        ) {
                            itemsIndexed(families, key = { _, fam -> fam.radical }) { idx, fam ->
                                FilterChip(
                                    selected = idx == safeIdx,
                                    onClick = { selectedIdx = idx },
                                    label = {
                                        Text(
                                            text = "${fam.pictogram} ${fam.radical}部",
                                            style = MaterialTheme.typography.labelLarge
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = palette.accent,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    modifier = Modifier
                                        .height(48.dp)
                                        .testTag("chip_lesson_family_${lessonId}_${fam.radical}")
                                )
                            }
                        }
                    }

                    // Embedded interactive tree inside lesson card
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = Color.Transparent,
                        border = BorderStroke(1.dp, palette.accent.copy(alpha = 0.22f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    brush = Brush.verticalGradient(
                                        colors = listOf(
                                            palette.container.copy(alpha = 0.55f),
                                            palette.container.copy(alpha = 0.22f)
                                        )
                                    )
                                )
                                .padding(horizontal = 10.dp, vertical = 14.dp)
                        ) {
                            val rootUttId = "lesson_fam_${lessonId}_rad_${activeFamily.radical}"
                            CentralRadicalNode(
                                family = activeFamily,
                                palette = palette,
                                isSpeaking = activeUtteranceId == rootUttId,
                                onClick = { onSpeakText(activeFamily.radical, rootUttId) },
                                modifier = Modifier.testTag("btn_lesson_family_root_${activeFamily.radical}")
                            )

                            BranchArrowsCanvas(
                                arrowColor = palette.arrowColor,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(30.dp)
                                    .padding(horizontal = 18.dp)
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                activeFamily.children.forEach { child ->
                                    val childUttId = "lesson_fam_${lessonId}_child_${activeFamily.radical}_${child.char}"
                                    val speakText = child.wordExample.ifBlank { child.char }
                                    FamilyChildTile(
                                        child = child,
                                        palette = palette,
                                        isSpeaking = activeUtteranceId == childUttId,
                                        onClick = { onSpeakText(speakText, childUttId) },
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag("btn_lesson_family_child_${activeFamily.radical}_${child.char}")
                                    )
                                }
                            }

                            if (onOpenStrokeLab != null) {
                                Spacer(modifier = Modifier.height(8.dp))
                                FamilyStrokePillRow(
                                    family = activeFamily,
                                    onOpenStrokeLab = onOpenStrokeLab,
                                    tagPrefix = "btn_lesson_family_stroke"
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = activeFamily.originVi,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 18.sp
                    )
                }
            }
        }
    }
}

@Composable
private fun FamilyStrokePillRow(
    family: PictographRadicalFamily,
    onOpenStrokeLab: (glyph: String, title: String, zhuyin: String, ttsText: String) -> Unit,
    tagPrefix: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        family.children.forEach { child ->
            OutlinedButton(
                onClick = {
                    onOpenStrokeLab(
                        child.char,
                        "${child.char} · ${child.meaningVi}",
                        child.zhuyin,
                        child.char
                    )
                },
                shape = RoundedCornerShape(12.dp),
                contentPadding = PaddingValues(horizontal = 6.dp, vertical = 4.dp),
                modifier = Modifier
                    .weight(1f)
                    .height(48.dp)
                    .testTag("${tagPrefix}_${family.radical}_${child.char}")
            ) {
                Icon(
                    imageVector = Icons.Filled.Brush,
                    contentDescription = null,
                    modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "寫 ${child.char}",
                    fontFamily = TraditionalChineseFontFamily,
                    style = MaterialTheme.typography.labelMedium,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun CentralRadicalNode(
    family: PictographRadicalFamily,
    palette: MotifPalette,
    isSpeaking: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val ringColor by animateColorAsState(
        targetValue = if (isSpeaking) palette.accent else palette.accent.copy(alpha = 0.25f),
        animationSpec = spring(),
        label = "root_ring"
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .size(width = 196.dp, height = 112.dp)
            .clip(RoundedCornerShape(28.dp))
            .clickable(onClick = onClick)
            .semantics {
                contentDescription = "Bộ ${family.radical}, chú âm ${family.radicalZhuyin}. Chạm để nghe phát âm."
            }
    ) {
        // Custom Canvas pictographic silhouette (e.g. raindrop + side drops for 雨)
        Canvas(modifier = Modifier.matchParentSize()) {
            drawMotifBackdrop(
                motif = family.motif,
                fill = palette.nodeFill,
                accent = palette.accent,
                ringColor = ringColor,
                isSpeaking = isSpeaking
            )
        }

        // Character + Vertical Taiwan Zhuyin inside the pictograph silhouette
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.padding(top = if (family.motif == PictographMotif.RAINDROP) 12.dp else 0.dp)
        ) {
            Text(
                text = family.radical,
                fontFamily = TraditionalChineseFontFamily,
                fontSize = 44.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.width(6.dp))
            VerticalZhuyinWord(
                zhuyinPhrase = family.radicalZhuyin,
                symbolColor = MaterialTheme.colorScheme.onSurface,
                toneColor = palette.accent
            )
        }

        // Small audio badge indicator
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 10.dp, bottom = 6.dp)
                .size(22.dp)
                .background(
                    color = if (isSpeaking) palette.accent else MaterialTheme.colorScheme.surface.copy(alpha = 0.9f),
                    shape = CircleShape
                )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                contentDescription = null,
                tint = if (isSpeaking) MaterialTheme.colorScheme.onPrimary else palette.accent,
                modifier = Modifier.size(13.dp)
            )
        }
    }
}

@Composable
private fun FamilyChildTile(
    child: RadicalFamilyChild,
    palette: MotifPalette,
    isSpeaking: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bgColor by animateColorAsState(
        targetValue = if (isSpeaking) {
            palette.container
        } else {
            MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
        },
        label = "child_bg"
    )
    val borderColor by animateColorAsState(
        targetValue = if (isSpeaking) palette.accent else palette.accent.copy(alpha = 0.28f),
        label = "child_border"
    )

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = bgColor,
        border = BorderStroke(width = if (isSpeaking) 2.dp else 1.dp, color = borderColor),
        modifier = modifier
            .heightIn(min = 122.dp)
            .clickable(onClick = onClick)
            .semantics {
                contentDescription = "${child.char}, ${child.meaningVi}, chú âm ${child.zhuyin}. Chạm để nghe."
            }
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 10.dp)
        ) {
            // Top: Character + Vertical Zhuyin
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = child.char,
                    fontFamily = TraditionalChineseFontFamily,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.width(3.dp))
                VerticalZhuyinWord(
                    zhuyinPhrase = child.zhuyin,
                    symbolColor = MaterialTheme.colorScheme.onSurface,
                    toneColor = palette.accent
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Middle: Pictogram sticker circle
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(44.dp)
                    .background(
                        color = palette.container.copy(alpha = 0.65f),
                        shape = CircleShape
                    )
            ) {
                Text(
                    text = child.pictogram,
                    fontSize = 24.sp,
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(5.dp))

            // Bottom: Vietnamese meaning + compact word example
            Text(
                text = child.meaningVi,
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (child.wordExample.isNotBlank()) {
                Text(
                    text = child.wordExample,
                    fontFamily = TraditionalChineseFontFamily,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun BranchArrowsCanvas(
    arrowColor: Color,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val strokePx = 3.dp.toPx()
        val headLen = 8.dp.toPx()

        val startCenter = Offset(w * 0.5f, 2.dp.toPx())
        val targets = listOf(
            Offset(w * 0.14f, h - 3.dp.toPx()),
            Offset(w * 0.5f, h - 3.dp.toPx()),
            Offset(w * 0.86f, h - 3.dp.toPx())
        )
        val starts = listOf(
            Offset(w * 0.36f, startCenter.y),
            Offset(w * 0.5f, startCenter.y),
            Offset(w * 0.64f, startCenter.y)
        )

        starts.zip(targets).forEach { (start, end) ->
            drawLine(
                color = arrowColor,
                start = start,
                end = end,
                strokeWidth = strokePx,
                cap = StrokeCap.Round
            )
            val angle = kotlin.math.atan2(end.y - start.y, end.x - start.x)
            val leftAngle = angle + (PI * 0.78).toFloat()
            val rightAngle = angle - (PI * 0.78).toFloat()
            val headPath = Path().apply {
                moveTo(end.x, end.y)
                lineTo(end.x + headLen * cos(leftAngle), end.y + headLen * sin(leftAngle))
                moveTo(end.x, end.y)
                lineTo(end.x + headLen * cos(rightAngle), end.y + headLen * sin(rightAngle))
            }
            drawPath(
                path = headPath,
                color = arrowColor,
                style = Stroke(width = strokePx, cap = StrokeCap.Round, join = StrokeJoin.Round)
            )
        }
    }
}

private data class MotifPalette(
    val container: Color,
    val onContainer: Color,
    val nodeFill: Color,
    val accent: Color,
    val arrowColor: Color
)

@Composable
private fun motifPalette(motif: PictographMotif): MotifPalette {
    val scheme = MaterialTheme.colorScheme
    return when (motif) {
        PictographMotif.RAINDROP,
        PictographMotif.WAVE -> MotifPalette(
            container = scheme.primaryContainer,
            onContainer = scheme.onPrimaryContainer,
            nodeFill = scheme.surface.copy(alpha = 0.92f),
            accent = scheme.primary,
            arrowColor = scheme.primary.copy(alpha = 0.75f)
        )
        PictographMotif.FLAME,
        PictographMotif.SUN,
        PictographMotif.HEART -> MotifPalette(
            container = scheme.tertiaryContainer,
            onContainer = scheme.onTertiaryContainer,
            nodeFill = scheme.surface.copy(alpha = 0.92f),
            accent = scheme.tertiary,
            arrowColor = scheme.tertiary.copy(alpha = 0.75f)
        )
        PictographMotif.LEAF,
        PictographMotif.MOUNTAIN,
        PictographMotif.ARCH -> MotifPalette(
            container = scheme.secondaryContainer,
            onContainer = scheme.onSecondaryContainer,
            nodeFill = scheme.surface.copy(alpha = 0.92f),
            accent = scheme.secondary,
            arrowColor = scheme.secondary.copy(alpha = 0.75f)
        )
        PictographMotif.MOON,
        PictographMotif.SPEECH,
        PictographMotif.BADGE -> MotifPalette(
            container = scheme.primaryContainer.copy(alpha = 0.78f),
            onContainer = scheme.onPrimaryContainer,
            nodeFill = scheme.surface.copy(alpha = 0.94f),
            accent = scheme.primary,
            arrowColor = scheme.secondary.copy(alpha = 0.75f)
        )
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawMotifBackdrop(
    motif: PictographMotif,
    fill: Color,
    accent: Color,
    ringColor: Color,
    isSpeaking: Boolean
) {
    val cx = size.width / 2f
    val cy = size.height / 2f
    val strokePx = if (isSpeaking) 3.dp.toPx() else 2.dp.toPx()

    when (motif) {
        PictographMotif.RAINDROP -> {
            // Central raindrop + 3 small floating droplets matching the classic textbook slide
            val drop = Path().apply {
                val r = size.height * 0.36f
                moveTo(cx, 6.dp.toPx())
                cubicTo(cx + r * 0.4f, cy - r * 0.5f, cx + r * 1.45f, cy - r * 0.05f, cx + r * 1.15f, cy + r * 0.72f)
                cubicTo(cx + r * 0.85f, size.height - 6.dp.toPx(), cx - r * 0.85f, size.height - 6.dp.toPx(), cx - r * 1.15f, cy + r * 0.72f)
                cubicTo(cx - r * 1.45f, cy - r * 0.05f, cx - r * 0.4f, cy - r * 0.5f, cx, 6.dp.toPx())
                close()
            }
            drawPath(drop, color = fill)
            drawPath(drop, color = ringColor, style = Stroke(width = strokePx))

            // Side decorative droplets
            drawSmallDroplet(Offset(cx - 68.dp.toPx(), cy - 10.dp.toPx()), 11.dp.toPx(), accent.copy(alpha = 0.35f))
            drawSmallDroplet(Offset(cx + 68.dp.toPx(), cy - 18.dp.toPx()), 13.dp.toPx(), accent.copy(alpha = 0.35f))
            drawSmallDroplet(Offset(cx + 58.dp.toPx(), cy + 20.dp.toPx()), 8.dp.toPx(), accent.copy(alpha = 0.28f))
        }

        PictographMotif.WAVE -> {
            val rx = size.width * 0.38f
            val ry = size.height * 0.42f
            drawOval(
                color = fill,
                topLeft = Offset(cx - rx, cy - ry),
                size = Size(rx * 2f, ry * 2f)
            )
            drawOval(
                color = ringColor,
                topLeft = Offset(cx - rx, cy - ry),
                size = Size(rx * 2f, ry * 2f),
                style = Stroke(width = strokePx)
            )
            drawCircle(accent.copy(alpha = 0.26f), radius = 8.dp.toPx(), center = Offset(cx - 72.dp.toPx(), cy + 6.dp.toPx()))
            drawCircle(accent.copy(alpha = 0.32f), radius = 6.dp.toPx(), center = Offset(cx + 74.dp.toPx(), cy - 12.dp.toPx()))
            drawCircle(accent.copy(alpha = 0.22f), radius = 4.dp.toPx(), center = Offset(cx + 64.dp.toPx(), cy + 16.dp.toPx()))
        }

        PictographMotif.SUN -> {
            val r = size.height * 0.42f
            for (i in 0 until 8) {
                val a = (i * 45.0) * PI / 180.0
                val inner = Offset(cx + (r * 1.15f) * cos(a).toFloat(), cy + (r * 0.9f) * sin(a).toFloat())
                val outer = Offset(cx + (r * 1.48f) * cos(a).toFloat(), cy + (r * 1.12f) * sin(a).toFloat())
                drawLine(accent.copy(alpha = 0.28f), inner, outer, strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)
            }
            drawRoundRect(
                color = fill,
                topLeft = Offset(cx - 56.dp.toPx(), cy - 42.dp.toPx()),
                size = Size(112.dp.toPx(), 84.dp.toPx()),
                cornerRadius = CornerRadius(42.dp.toPx(), 42.dp.toPx())
            )
            drawRoundRect(
                color = ringColor,
                topLeft = Offset(cx - 56.dp.toPx(), cy - 42.dp.toPx()),
                size = Size(112.dp.toPx(), 84.dp.toPx()),
                cornerRadius = CornerRadius(42.dp.toPx(), 42.dp.toPx()),
                style = Stroke(width = strokePx)
            )
        }

        PictographMotif.MOUNTAIN -> {
            val leftPeak = Path().apply {
                moveTo(cx - 86.dp.toPx(), size.height - 14.dp.toPx())
                lineTo(cx - 56.dp.toPx(), 26.dp.toPx())
                lineTo(cx - 28.dp.toPx(), size.height - 14.dp.toPx())
                close()
            }
            val rightPeak = Path().apply {
                moveTo(cx + 28.dp.toPx(), size.height - 14.dp.toPx())
                lineTo(cx + 58.dp.toPx(), 32.dp.toPx())
                lineTo(cx + 88.dp.toPx(), size.height - 14.dp.toPx())
                close()
            }
            drawPath(leftPeak, accent.copy(alpha = 0.16f))
            drawPath(rightPeak, accent.copy(alpha = 0.16f))
            drawRoundRect(
                color = fill,
                topLeft = Offset(cx - 56.dp.toPx(), 10.dp.toPx()),
                size = Size(112.dp.toPx(), size.height - 20.dp.toPx()),
                cornerRadius = CornerRadius(26.dp.toPx(), 26.dp.toPx())
            )
            drawRoundRect(
                color = ringColor,
                topLeft = Offset(cx - 56.dp.toPx(), 10.dp.toPx()),
                size = Size(112.dp.toPx(), size.height - 20.dp.toPx()),
                cornerRadius = CornerRadius(26.dp.toPx(), 26.dp.toPx()),
                style = Stroke(width = strokePx)
            )
        }

        PictographMotif.SPEECH -> {
            drawRoundRect(
                color = fill,
                topLeft = Offset(cx - 60.dp.toPx(), 10.dp.toPx()),
                size = Size(120.dp.toPx(), size.height - 24.dp.toPx()),
                cornerRadius = CornerRadius(28.dp.toPx(), 28.dp.toPx())
            )
            drawRoundRect(
                color = ringColor,
                topLeft = Offset(cx - 60.dp.toPx(), 10.dp.toPx()),
                size = Size(120.dp.toPx(), size.height - 24.dp.toPx()),
                cornerRadius = CornerRadius(28.dp.toPx(), 28.dp.toPx()),
                style = Stroke(width = strokePx)
            )
            val tail = Path().apply {
                moveTo(cx - 10.dp.toPx(), size.height - 14.dp.toPx())
                lineTo(cx, size.height - 3.dp.toPx())
                lineTo(cx + 10.dp.toPx(), size.height - 14.dp.toPx())
                close()
            }
            drawPath(tail, fill)
        }

        else -> {
            // Soft organic pill/badge with flanking accents for LEAF, FLAME, MOON, HEART, ARCH, BADGE
            drawCircle(accent.copy(alpha = 0.16f), radius = 14.dp.toPx(), center = Offset(cx - 68.dp.toPx(), cy))
            drawCircle(accent.copy(alpha = 0.16f), radius = 14.dp.toPx(), center = Offset(cx + 68.dp.toPx(), cy))
            drawRoundRect(
                color = fill,
                topLeft = Offset(cx - 58.dp.toPx(), 10.dp.toPx()),
                size = Size(116.dp.toPx(), size.height - 20.dp.toPx()),
                cornerRadius = CornerRadius(32.dp.toPx(), 32.dp.toPx())
            )
            drawRoundRect(
                color = ringColor,
                topLeft = Offset(cx - 58.dp.toPx(), 10.dp.toPx()),
                size = Size(116.dp.toPx(), size.height - 20.dp.toPx()),
                cornerRadius = CornerRadius(32.dp.toPx(), 32.dp.toPx()),
                style = Stroke(width = strokePx)
            )
        }
    }
}

private fun androidx.compose.ui.graphics.drawscope.DrawScope.drawSmallDroplet(
    center: Offset,
    radius: Float,
    color: Color
) {
    val p = Path().apply {
        moveTo(center.x, center.y - radius * 1.25f)
        cubicTo(center.x + radius * 0.45f, center.y - radius * 0.3f, center.x + radius, center.y + radius * 0.1f, center.x + radius * 0.72f, center.y + radius * 0.75f)
        cubicTo(center.x + radius * 0.4f, center.y + radius * 1.15f, center.x - radius * 0.4f, center.y + radius * 1.15f, center.x - radius * 0.72f, center.y + radius * 0.75f)
        cubicTo(center.x - radius, center.y + radius * 0.1f, center.x - radius * 0.45f, center.y - radius * 0.3f, center.x, center.y - radius * 1.25f)
        close()
    }
    drawPath(p, color = color)
}
