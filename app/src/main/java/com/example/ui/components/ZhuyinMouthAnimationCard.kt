package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.SlowMotionVideo
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.MouthPose
import com.example.data.ZhuyinArticulationProfile
import kotlin.math.PI
import kotlin.math.sin

/**
 * Interactive dual-view animated pronunciation card for all 37 Taiwan Bopomofo symbols:
 *  - Left: Front mouth shape (lips, teeth, jaw, tongue tip, airflow puff, nasal shimmer)
 *  - Right: Side sagittal cutaway (hard/soft palate, animated tongue, oral/nasal airflow, voicing pulse)
 *
 * Rendered natively with Jetpack Compose Canvas at 60 FPS (zero APK bloat, crisp at all DPIs).
 */
@Composable
fun ZhuyinMouthAnimationCard(
    profile: ZhuyinArticulationProfile,
    isSpeaking: Boolean,
    onSpeakSynced: (slow: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    var isPlaying by rememberSaveable { mutableStateOf(true) }
    var isSlow by rememberSaveable { mutableStateOf(false) }
    var replayToken by remember { mutableIntStateOf(0) }

    val cycle = remember(profile.symbol) { Animatable(0f) }

    LaunchedEffect(profile.symbol, isPlaying, isSlow, replayToken) {
        if (!isPlaying) return@LaunchedEffect
        val durationMs = if (isSlow) 2800 else 1550
        while (isPlaying) {
            cycle.snapTo(0f)
            cycle.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = durationMs, easing = LinearEasing)
            )
        }
    }

    val phase = cycle.value
    val morph = articulationMorph(phase)
    val currentPose = lerpPose(profile.startPose, profile.endPose, morph)
    // Airflow peaks strongly right as consonant releases (0.28..0.68)
    val airIntensity = when {
        profile.aspirated -> if (phase in 0.25f..0.72f) sin(((phase - 0.25f) / 0.47f) * PI).toFloat() else 0f
        profile.fricative -> if (phase in 0.16f..0.82f) 0.72f + 0.28f * sin(phase * 14f) else 0.15f
        profile.nasal -> if (phase in 0.10f..0.86f) 0.85f else 0.25f
        else -> 0f
    }

    val scheme = MaterialTheme.colorScheme
    val skinColor = lerp(scheme.tertiaryContainer, scheme.surfaceContainerHighest, 0.35f)
    val cheekColor = scheme.error.copy(alpha = 0.14f)
    val lipColor = lerp(scheme.error, scheme.primary, 0.38f).copy(alpha = 0.88f)
    val lipOutline = lerp(scheme.onSurface, scheme.error, 0.45f).copy(alpha = 0.42f)
    val cavityColor = lerp(scheme.onSurface, scheme.error, 0.25f).copy(alpha = 0.82f)
    val tongueColor = lerp(scheme.errorContainer, scheme.error, 0.56f)
    val palateColor = lerp(scheme.outlineVariant, scheme.secondaryContainer, 0.55f)
    val toothColor = scheme.surface
    val airColor = scheme.primary
    val nasalColor = scheme.secondary
    val voiceColor = scheme.tertiary

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = scheme.surfaceContainerLow,
        border = BorderStroke(1.dp, scheme.primary.copy(alpha = 0.28f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("card_mouth_animation_${profile.symbol}")
            .semantics {
                contentDescription = "Hình động khẩu hình phát âm ${profile.symbol}: ${profile.groupLabelVi}, ${profile.airBadgeVi}. ${profile.cueVi}"
            }
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            // Header + full-width readable phonetic badge (prevents ellipsis truncation)
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.RecordVoiceOver,
                        contentDescription = null,
                        tint = scheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "發音嘴型動畫 · Khẩu hình",
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.Bold,
                        color = scheme.onSurface
                    )
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = when {
                        profile.aspirated -> scheme.errorContainer
                        profile.nasal -> scheme.secondaryContainer
                        profile.voiced -> scheme.tertiaryContainer
                        else -> scheme.primaryContainer
                    }
                ) {
                    Text(
                        text = "${profile.airBadgeZh} · ${profile.airBadgeVi}",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.SemiBold,
                        color = when {
                            profile.aspirated -> scheme.onErrorContainer
                            profile.nasal -> scheme.onSecondaryContainer
                            profile.voiced -> scheme.onTertiaryContainer
                            else -> scheme.onPrimaryContainer
                        },
                        maxLines = 2,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Dual Animated Views: Front Mouth + Sagittal Cutaway
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                // Left: Front Mouth View
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = scheme.surface,
                        border = BorderStroke(1.dp, scheme.outlineVariant),
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1.12f)
                            .clip(RoundedCornerShape(14.dp))
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            drawFrontMouth(
                                pose = currentPose,
                                profile = profile,
                                phase = phase,
                                airIntensity = airIntensity,
                                skinColor = skinColor,
                                cheekColor = cheekColor,
                                lipColor = lipColor,
                                lipOutline = lipOutline,
                                cavityColor = cavityColor,
                                tongueColor = tongueColor,
                                toothColor = toothColor,
                                airColor = airColor,
                                nasalColor = nasalColor
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "正面嘴型 · Chính diện",
                        style = MaterialTheme.typography.labelSmall,
                        color = scheme.onSurfaceVariant
                    )
                }

                // Right: Side Sagittal Tongue & Airflow View
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = scheme.surface,
                        border = BorderStroke(1.dp, scheme.outlineVariant),
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(1.12f)
                            .clip(RoundedCornerShape(14.dp))
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            drawSagittalCutaway(
                                pose = currentPose,
                                profile = profile,
                                phase = phase,
                                airIntensity = airIntensity,
                                skinColor = skinColor,
                                cavityColor = cavityColor,
                                palateColor = palateColor,
                                tongueColor = tongueColor,
                                lipColor = lipColor,
                                toothColor = toothColor,
                                airColor = lerp(scheme.tertiary, scheme.tertiaryContainer, 0.22f),
                                nasalColor = scheme.secondary,
                                voiceColor = voiceColor,
                                outlineColor = scheme.onSurfaceVariant.copy(alpha = 0.55f)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "側面舌位 · Mặt cắt lưỡi",
                        style = MaterialTheme.typography.labelSmall,
                        color = scheme.onSurfaceVariant
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            val isRetroflex = profile.startPose.tongueCurl > 0.25f || profile.endPose.tongueCurl > 0.25f
            if (isRetroflex) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = scheme.secondaryContainer.copy(alpha = 0.65f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "↻ 箭頭：舌尖往上捲、靠近或頂住硬顎 · Mũi tên: uốn đầu lưỡi cong lên vòm cứng",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Medium,
                        color = scheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
            }

            // Cue strip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${profile.groupLabelZh} (${profile.groupLabelVi}): ${profile.cueVi}",
                    style = MaterialTheme.typography.bodySmall,
                    color = scheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Playback & Sync Controls (>= 48.dp touch targets)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilledTonalIconButton(
                    onClick = { isPlaying = !isPlaying },
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("btn_mouth_play_pause")
                ) {
                    Icon(
                        imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                        contentDescription = if (isPlaying) "Tạm dừng hình động" else "Phát hình động"
                    )
                }

                FilterChip(
                    selected = isSlow,
                    onClick = { isSlow = !isSlow },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.SlowMotionVideo,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    },
                    label = {
                        Text(
                            text = if (isSlow) "0.5x 慢速" else "1x 正常",
                            style = MaterialTheme.typography.labelMedium,
                            maxLines = 1
                        )
                    },
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("btn_mouth_speed")
                )

                FilledTonalButton(
                    onClick = {
                        isPlaying = true
                        replayToken += 1
                        onSpeakSynced(isSlow)
                    },
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("btn_mouth_sync_speak")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.VolumeUp,
                        contentDescription = null,
                        tint = if (isSpeaking) scheme.primary else scheme.onSecondaryContainer,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isSpeaking) "Đang đọc..." else "同步聽音",
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1
                    )
                }
            }
        }
    }
}

/**
 * Smooth ease curve across the 0..1 articulation cycle:
 * holds start pose -> smoothly transitions to end pose -> holds -> returns gently.
 */
private fun articulationMorph(phase: Float): Float {
    val raw = when {
        phase < 0.22f -> 0f
        phase < 0.62f -> (phase - 0.22f) / 0.40f
        phase < 0.86f -> 1f
        else -> 1f - ((phase - 0.86f) / 0.14f)
    }
    val t = raw.coerceIn(0f, 1f)
    return t * t * (3f - 2f * t)
}

private fun lerpPose(a: MouthPose, b: MouthPose, t: Float): MouthPose = MouthPose(
    lipOpen = a.lipOpen + (b.lipOpen - a.lipOpen) * t,
    lipRound = a.lipRound + (b.lipRound - a.lipRound) * t,
    lowerLipToTeeth = a.lowerLipToTeeth + (b.lowerLipToTeeth - a.lowerLipToTeeth) * t,
    tongueTipX = a.tongueTipX + (b.tongueTipX - a.tongueTipX) * t,
    tongueTipY = a.tongueTipY + (b.tongueTipY - a.tongueTipY) * t,
    tongueBodyX = a.tongueBodyX + (b.tongueBodyX - a.tongueBodyX) * t,
    tongueBodyY = a.tongueBodyY + (b.tongueBodyY - a.tongueBodyY) * t,
    tongueCurl = a.tongueCurl + (b.tongueCurl - a.tongueCurl) * t
)

private fun DrawScope.drawFrontMouth(
    pose: MouthPose,
    profile: ZhuyinArticulationProfile,
    phase: Float,
    airIntensity: Float,
    skinColor: Color,
    cheekColor: Color,
    lipColor: Color,
    lipOutline: Color,
    cavityColor: Color,
    tongueColor: Color,
    toothColor: Color,
    airColor: Color,
    nasalColor: Color
) {
    val w = size.width
    val h = size.height
    val cx = w * 0.5f
    val jawDrop = pose.lipOpen * h * 0.08f
    val mouthCy = h * 0.56f + jawDrop * 0.28f

    // Stylized lower face oval
    drawOval(
        color = skinColor,
        topLeft = Offset(w * 0.10f, h * 0.06f),
        size = Size(w * 0.80f, h * 0.90f + jawDrop * 0.45f)
    )
    // Soft rosy cheeks
    drawCircle(cheekColor, radius = w * 0.11f, center = Offset(w * 0.24f, h * 0.45f))
    drawCircle(cheekColor, radius = w * 0.11f, center = Offset(w * 0.76f, h * 0.45f))

    // Nose tip cue
    val nosePath = Path().apply {
        moveTo(cx - w * 0.06f, h * 0.30f)
        quadraticTo(cx, h * 0.35f, cx + w * 0.06f, h * 0.30f)
    }
    drawPath(
        path = nosePath,
        color = lipOutline,
        style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round)
    )

    // Nasal vibration shimmer beside nose for nasal sounds (ㄇ ㄋ ㄢ ㄣ ㄤ ㄥ)
    if (profile.nasal && airIntensity > 0.1f) {
        val pulse = 0.5f + 0.5f * sin(phase * 18f)
        val r1 = w * (0.045f + 0.02f * pulse)
        drawCircle(
            color = nasalColor.copy(alpha = 0.28f * airIntensity),
            radius = r1,
            center = Offset(cx - w * 0.11f, h * 0.27f),
            style = Stroke(width = 2.dp.toPx())
        )
        drawCircle(
            color = nasalColor.copy(alpha = 0.28f * airIntensity),
            radius = r1,
            center = Offset(cx + w * 0.11f, h * 0.27f),
            style = Stroke(width = 2.dp.toPx())
        )
    }

    // Mouth geometry driven by lipOpen & lipRound
    val halfWidth = w * (0.29f - 0.155f * pose.lipRound)
    val innerOpenH = h * (0.015f + pose.lipOpen * 0.24f)
    val upperLipY = mouthCy - innerOpenH * 0.42f
    val lowerLipY = mouthCy + innerOpenH * 0.58f - pose.lowerLipToTeeth * innerOpenH * 0.48f
    val leftCorner = Offset(cx - halfWidth, mouthCy + (0.015f - pose.lipRound * 0.02f) * h)
    val rightCorner = Offset(cx + halfWidth, mouthCy + (0.015f - pose.lipRound * 0.02f) * h)

    // Dark oral cavity inside lips
    val cavityPath = Path().apply {
        moveTo(leftCorner.x, leftCorner.y)
        quadraticTo(cx, upperLipY - innerOpenH * 0.15f, rightCorner.x, rightCorner.y)
        quadraticTo(cx, lowerLipY + innerOpenH * 0.15f, leftCorner.x, leftCorner.y)
        close()
    }
    if (pose.lipOpen > 0.03f) {
        drawPath(cavityPath, color = cavityColor)

        // Upper teeth arch
        if (pose.lipOpen > 0.09f || pose.lowerLipToTeeth > 0.5f) {
            val toothH = (h * 0.055f).coerceAtMost(innerOpenH * 0.55f + h * 0.02f)
            drawRoundRect(
                color = toothColor,
                topLeft = Offset(cx - halfWidth * 0.62f, upperLipY - h * 0.005f),
                size = Size(halfWidth * 1.24f, toothH),
                cornerRadius = CornerRadius(4.dp.toPx(), 4.dp.toPx())
            )
        }

        // Visible tongue blade inside cavity
        val tongueRise = (pose.tongueTipY * 0.55f + pose.tongueCurl * 0.35f) * innerOpenH
        val tongueW = halfWidth * 0.68f
        val tonguePath = Path().apply {
            moveTo(cx - tongueW, lowerLipY)
            quadraticTo(cx, lowerLipY - tongueRise - innerOpenH * 0.28f, cx + tongueW, lowerLipY)
            quadraticTo(cx, lowerLipY + innerOpenH * 0.06f, cx - tongueW, lowerLipY)
            close()
        }
        drawPath(tonguePath, color = tongueColor)
    }

    // Upper lip shape
    val upperThickness = h * (0.052f + pose.lipRound * 0.022f)
    val upperLip = Path().apply {
        moveTo(leftCorner.x - w * 0.02f, leftCorner.y)
        cubicTo(
            cx - halfWidth * 0.45f, upperLipY - upperThickness * 1.35f,
            cx - halfWidth * 0.12f, upperLipY - upperThickness * 0.9f,
            cx, upperLipY - upperThickness * 0.72f
        )
        cubicTo(
            cx + halfWidth * 0.12f, upperLipY - upperThickness * 0.9f,
            cx + halfWidth * 0.45f, upperLipY - upperThickness * 1.35f,
            rightCorner.x + w * 0.02f, rightCorner.y
        )
        quadraticTo(cx, upperLipY + h * 0.01f, leftCorner.x - w * 0.02f, leftCorner.y)
        close()
    }
    drawPath(upperLip, color = lipColor)

    // Lower lip shape (lifts tightly to upper teeth for ㄈ!)
    val lowerThickness = h * (0.062f + pose.lipRound * 0.025f)
    val lowerLip = Path().apply {
        moveTo(leftCorner.x - w * 0.02f, leftCorner.y)
        quadraticTo(cx, lowerLipY, rightCorner.x + w * 0.02f, rightCorner.y)
        cubicTo(
            cx + halfWidth * 0.45f, lowerLipY + lowerThickness * 1.25f,
            cx - halfWidth * 0.45f, lowerLipY + lowerThickness * 1.25f,
            leftCorner.x - w * 0.02f, leftCorner.y
        )
        close()
    }
    drawPath(lowerLip, color = lipColor)

    // Crisp lip seam when closed (ㄅ ㄆ ㄇ)
    if (pose.lipOpen <= 0.04f) {
        drawLine(
            color = lipOutline,
            start = leftCorner,
            end = rightCorner,
            strokeWidth = 2.dp.toPx(),
            cap = StrokeCap.Round
        )
    }

    // Aspirated / fricative airflow puffs fanning horizontally outward from lips
    if ((profile.aspirated || profile.fricative) && airIntensity > 0.08f) {
        val burstProgress = ((phase - 0.24f) / 0.48f).coerceIn(0f, 1f)
        val count = if (profile.aspirated) 5 else 3
        val centerSpread = mouthCy
        for (i in 0 until count) {
            val offsetNorm = if (count == 1) 0f else (i - (count - 1) / 2f) / ((count - 1) / 2f)
            val progress = if (profile.aspirated) {
                burstProgress
            } else {
                (phase * 2.4f + i * 0.28f) % 1f
            }
            val radial = w * (0.04f + progress * if (profile.aspirated) 0.20f else 0.12f)
            val dotX = cx + offsetNorm * (halfWidth * 0.55f + radial * 0.68f)
            val dotY = centerSpread - kotlin.math.abs(offsetNorm) * h * 0.02f + (if (i % 2 == 0) -1f else 1f) * progress * h * 0.045f
            drawCircle(
                color = airColor.copy(alpha = (0.72f * airIntensity * (1f - progress * 0.35f)).coerceIn(0f, 0.85f)),
                radius = (if (profile.aspirated) 4.0f else 2.6f).dp.toPx(),
                center = Offset(dotX, dotY)
            )
        }
    }
}

private fun DrawScope.drawSagittalCutaway(
    pose: MouthPose,
    profile: ZhuyinArticulationProfile,
    phase: Float,
    airIntensity: Float,
    skinColor: Color,
    cavityColor: Color,
    palateColor: Color,
    tongueColor: Color,
    lipColor: Color,
    toothColor: Color,
    airColor: Color,
    nasalColor: Color,
    voiceColor: Color,
    outlineColor: Color
) {
    val w = size.width
    val h = size.height

    // Outer head profile facing LEFT (single continuous closed contour)
    val jaw = pose.lipOpen * h * 0.09f
    val profilePath = Path().apply {
        moveTo(w * 0.26f, h * 0.06f)
        lineTo(w * 0.17f, h * 0.28f) // nose bridge
        quadraticTo(w * 0.08f, h * 0.36f, w * 0.19f, h * 0.42f) // nose tip
        lineTo(w * 0.21f, h * 0.50f) // philtrum
        quadraticTo(w * (0.14f - pose.lipRound * 0.05f), h * 0.54f, w * 0.21f, h * 0.555f) // upper lip
        lineTo(w * 0.30f, h * 0.555f) // inside upper lip
        lineTo(w * 0.30f, h * (0.605f + pose.lipOpen * 0.05f)) // inside lower lip
        lineTo(w * 0.21f, h * (0.605f + pose.lipOpen * 0.05f)) // lower lip
        quadraticTo(w * (0.15f - pose.lipRound * 0.04f), h * (0.635f + pose.lipOpen * 0.06f), w * 0.20f, h * 0.72f + jaw * 0.4f)
        quadraticTo(w * 0.20f, h * 0.80f + jaw * 0.4f, w * 0.38f, h * 0.82f + jaw * 0.25f)
        lineTo(w * 0.42f, h * 0.96f)
        lineTo(w * 0.94f, h * 0.96f)
        lineTo(w * 0.94f, h * 0.06f)
        close()
    }
    drawPath(profilePath, color = skinColor)

    // Nasal cavity dome
    val nasalCavity = Path().apply {
        moveTo(w * 0.20f, h * 0.39f)
        quadraticTo(w * 0.48f, h * 0.14f, w * 0.74f, h * 0.30f)
        quadraticTo(w * 0.78f, h * 0.44f, w * 0.74f, h * 0.52f)
        lineTo(w * 0.64f, h * 0.40f)
        quadraticTo(w * 0.44f, h * 0.36f, w * 0.26f, h * 0.42f)
        close()
    }
    drawPath(nasalCavity, color = cavityColor.copy(alpha = 0.65f))

    // Oral + Pharynx cavity
    val oralCavity = Path().apply {
        moveTo(w * 0.22f, h * 0.52f)
        lineTo(w * 0.34f, h * 0.46f)
        quadraticTo(w * 0.52f, h * 0.39f, w * 0.68f, h * 0.46f)
        lineTo(w * 0.75f, h * 0.50f)
        lineTo(w * 0.74f, h * 0.96f)
        lineTo(w * 0.54f, h * 0.96f)
        quadraticTo(w * 0.52f, h * 0.72f, w * 0.26f, h * (0.68f + pose.lipOpen * 0.07f))
        close()
    }
    drawPath(oralCavity, color = cavityColor)

    // Hard palate + pronounced alveolar ridge bump behind upper teeth
    val palatePath = Path().apply {
        moveTo(w * 0.29f, h * 0.49f)
        // Alveolar ridge bump right behind upper incisors
        cubicTo(
            w * 0.34f, h * 0.485f,
            w * 0.37f, h * 0.435f,
            w * 0.43f, h * 0.415f
        )
        // Domed hard palate arching back toward velum
        quadraticTo(w * 0.53f, h * 0.385f, w * 0.63f, h * 0.44f)
    }
    drawPath(
        path = palatePath,
        color = palateColor,
        style = Stroke(width = 6.5.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
    )

    // Animated soft palate (velum): drops down to open nasal passage when profile.nasal == true
    val velumDrop = if (profile.nasal) h * 0.095f else 0f
    val velumPath = Path().apply {
        moveTo(w * 0.63f, h * 0.44f)
        quadraticTo(w * 0.70f, h * 0.47f + velumDrop * 0.4f, w * (if (profile.nasal) 0.67f else 0.74f), h * 0.51f + velumDrop)
    }
    drawPath(
        path = velumPath,
        color = if (profile.nasal) nasalColor else palateColor,
        style = Stroke(width = 5.dp.toPx(), cap = StrokeCap.Round)
    )

    // Upper & lower teeth cross-sections
    drawRoundRect(
        color = toothColor,
        topLeft = Offset(w * 0.26f, h * 0.48f),
        size = Size(w * 0.052f, h * 0.075f),
        cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
    )
    val jawOffset = pose.lipOpen * h * 0.08f
    drawRoundRect(
        color = toothColor,
        topLeft = Offset(w * 0.27f, h * 0.585f + jawOffset - pose.lowerLipToTeeth * h * 0.02f),
        size = Size(w * 0.052f, h * 0.068f),
        cornerRadius = CornerRadius(2.dp.toPx(), 2.dp.toPx())
    )

    // Upper & lower lips cross-section (fixed jawOffset pixel-unit calculation)
    drawCircle(
        color = lipColor,
        radius = 5.5.dp.toPx(),
        center = Offset(w * (0.20f - pose.lipRound * 0.03f), h * 0.54f)
    )
    drawCircle(
        color = lipColor,
        radius = 5.5.dp.toPx(),
        center = Offset(
            w * (0.21f - pose.lipRound * 0.025f + pose.lowerLipToTeeth * 0.055f),
            h * (0.61f - pose.lowerLipToTeeth * 0.065f) + jawOffset * 0.9f
        )
    )

    // Animated Tongue Body + Tip (fixed jawOffset pixel-unit bug + unmistakable J-hook curl for ㄓㄔㄕㄖㄦ)
    val isRetroflexPose = pose.tongueCurl > 0.25f
    val tongueRootBack = Offset(w * 0.65f, h * 0.64f)
    val tongueBaseBack = Offset(w * 0.57f, h * 0.87f)
    val tongueBaseFront = Offset(w * 0.34f, h * 0.78f + jawOffset * 0.28f)
    val tipX = w * (0.31f + pose.tongueTipX * 0.19f)
    val tipY = h * (0.69f - pose.tongueTipY * 0.23f) + jawOffset * 0.22f
    val bodyX = w * (0.42f + pose.tongueBodyX * 0.23f)
    val bodyY = h * (0.69f - pose.tongueBodyY * 0.23f)

    if (isRetroflexPose) {
        // Explicit retroflex J-curl: underside faces forward, tip curls up & slightly backward to hard palate
        val curl = pose.tongueCurl.coerceIn(0f, 1f)
        val contactX = w * 0.485f
        val contactY = h * (0.455f + (1f - pose.tongueTipY) * 0.09f)
        val bladeFrontX = w * 0.355f

        val retroPath = Path().apply {
            // Start at front floor of tongue
            moveTo(tongueBaseFront.x, tongueBaseFront.y)
            // Sweeps up along the front underside of the curled tip
            cubicTo(
                bladeFrontX - w * 0.03f, h * 0.57f,
                contactX - w * (0.09f * curl + 0.02f), contactY + h * 0.01f,
                contactX + w * (0.01f * curl), contactY
            )
            // Rounded tip curving backward into a tiny cup/dip behind the curled tip
            cubicTo(
                contactX + w * (0.055f * curl), contactY - h * 0.005f,
                contactX + w * 0.025f, contactY + h * (0.075f * curl),
                w * 0.525f, h * (0.61f - pose.tongueBodyY * 0.08f)
            )
            // Back of tongue smoothly sloping into pharynx
            quadraticTo(w * 0.61f, h * 0.59f, tongueRootBack.x, tongueRootBack.y)
            quadraticTo(w * 0.66f, h * 0.78f, tongueBaseBack.x, tongueBaseBack.y)
            lineTo(tongueBaseFront.x, tongueBaseFront.y)
            close()
        }
        drawPath(retroPath, color = tongueColor)
        // Subtle underside highlight ribbon so learner immediately reads which face curls UP
        val undersideHighlight = Path().apply {
            moveTo(bladeFrontX + w * 0.01f, h * 0.675f + jawOffset * 0.22f)
            cubicTo(
                bladeFrontX + w * 0.005f, h * 0.575f,
                contactX - w * 0.065f, contactY + h * 0.032f,
                contactX - w * 0.005f, contactY + h * 0.016f
            )
        }
        drawPath(
            path = undersideHighlight,
            color = toothColor.copy(alpha = 0.52f),
            style = Stroke(width = 2.6.dp.toPx(), cap = StrokeCap.Round)
        )
        drawPath(
            path = retroPath,
            color = outlineColor,
            style = Stroke(width = 1.6.dp.toPx(), join = StrokeJoin.Round)
        )

        // Pulsing palate contact / near-contact target marker on the hard palate
        val pulse = 0.5f + 0.5f * sin(phase * 14f)
        val targetCenter = Offset(contactX, h * 0.415f)
        drawCircle(
            color = airColor.copy(alpha = 0.28f + 0.35f * pulse),
            radius = (5.dp.toPx() + 3.dp.toPx() * pulse),
            center = targetCenter
        )
        drawCircle(
            color = airColor,
            radius = 2.8.dp.toPx(),
            center = targetCenter
        )

        // Curved guide arrow inside open cavity showing UP-and-BACK retroflex curl toward hard palate
        val arrowPath = Path().apply {
            moveTo(w * 0.335f, h * 0.58f)
            quadraticTo(w * 0.345f, h * 0.46f, w * 0.435f, h * 0.45f)
        }
        drawPath(
            path = arrowPath,
            color = airColor.copy(alpha = 0.95f),
            style = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round)
        )
        // Arrowhead pointing right-up toward hard palate contact spot
        val arrowHead = Path().apply {
            moveTo(w * 0.412f, h * 0.425f)
            lineTo(w * 0.445f, h * 0.45f)
            lineTo(w * 0.415f, h * 0.478f)
        }
        drawPath(
            path = arrowHead,
            color = airColor.copy(alpha = 0.95f),
            style = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round)
        )
    } else {
        val tonguePath = Path().apply {
            moveTo(tongueBaseFront.x, h * 0.72f + jawOffset * 0.25f)
            quadraticTo(tipX - w * 0.02f, tipY, tipX + w * 0.025f, tipY)
            quadraticTo(bodyX, bodyY, tongueRootBack.x, tongueRootBack.y)
            quadraticTo(w * 0.66f, h * 0.78f, tongueBaseBack.x, tongueBaseBack.y)
            lineTo(tongueBaseFront.x, tongueBaseFront.y)
            close()
        }
        drawPath(tonguePath, color = tongueColor)
        drawPath(
            path = tonguePath,
            color = outlineColor,
            style = Stroke(width = 1.4.dp.toPx(), join = StrokeJoin.Round)
        )

        // Highlight contact point when alveolar tip (ㄉㄊㄋㄌㄗㄘㄙㄢㄣ) or velar back (ㄍㄎㄏㄤㄥ) rises high
        val highTip = pose.tongueTipY >= 0.78f
        val highBody = pose.tongueBodyY >= 0.84f
        if (highTip || highBody) {
            val dotCenter = if (highTip) Offset(tipX + w * 0.01f, tipY) else Offset(bodyX, (bodyY + h * 0.44f) * 0.5f)
            drawCircle(
                color = airColor.copy(alpha = 0.28f),
                radius = 5.dp.toPx(),
                center = dotCenter
            )
            drawCircle(
                color = airColor,
                radius = 2.3.dp.toPx(),
                center = dotCenter
            )
        }
    }

    // Animated Nasal Airflow curving up and out through nose
    if (profile.nasal && airIntensity > 0.1f) {
        val pts = listOf(
            Offset(w * 0.66f, h * 0.78f),
            Offset(w * 0.70f, h * 0.52f),
            Offset(w * 0.60f, h * 0.32f),
            Offset(w * 0.38f, h * 0.26f),
            Offset(w * 0.14f, h * 0.38f)
        )
        drawAnimatedFlowDots(pts, phase, nasalColor.copy(alpha = 0.9f), radiusDp = 3.2f)
    }

    // Animated Oral Airflow escaping past lips
    if ((profile.aspirated || profile.fricative) && airIntensity > 0.08f) {
        val pts = listOf(
            Offset(w * 0.58f, h * 0.52f),
            Offset(w * 0.42f, h * 0.48f),
            Offset(w * 0.24f, h * 0.55f),
            Offset(w * 0.05f, h * 0.56f)
        )
        drawAnimatedFlowDots(
            points = pts,
            phase = if (profile.aspirated) ((phase - 0.2f) * 1.4f).coerceIn(0f, 1f) else phase,
            color = airColor.copy(alpha = (0.85f * airIntensity).coerceIn(0f, 0.95f)),
            radiusDp = if (profile.aspirated) 3.8f else 2.6f
        )
    }

    // Vocal-cord voicing pulse at throat for voiced sounds & vowels
    if (profile.voiced) {
        val pulse = 0.5f + 0.5f * sin(phase * 22f)
        val throatCenter = Offset(w * 0.64f, h * 0.87f)
        drawCircle(
            color = voiceColor.copy(alpha = 0.25f + 0.35f * pulse),
            radius = (6.dp.toPx() + 3.dp.toPx() * pulse),
            center = throatCenter,
            style = Stroke(width = 2.dp.toPx())
        )
        drawCircle(
            color = voiceColor,
            radius = 3.dp.toPx(),
            center = throatCenter
        )
    }
}

private fun DrawScope.drawAnimatedFlowDots(
    points: List<Offset>,
    phase: Float,
    color: Color,
    radiusDp: Float
) {
    if (points.size < 2) return
    val segCount = points.size - 1
    for (dotIdx in 0 until 4) {
        val t = (phase * 1.5f + dotIdx * 0.25f) % 1f
        val scaled = t * segCount
        val seg = scaled.toInt().coerceIn(0, segCount - 1)
        val localT = scaled - seg
        val p0 = points[seg]
        val p1 = points[seg + 1]
        val pos = Offset(
            p0.x + (p1.x - p0.x) * localT,
            p0.y + (p1.y - p0.y) * localT
        )
        drawCircle(color = color, radius = radiusDp.dp.toPx(), center = pos)
    }
}
