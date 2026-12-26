package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Undo
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.GridOn
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.CharacterStrokeData
import com.example.model.PracticeGridStyle
import com.example.model.StrokePoint
import com.example.ui.theme.TraditionalChineseFontFamily
import kotlinx.coroutines.delay

@Composable
fun StrokePracticeBoard(
    glyph: String,
    strokeData: CharacterStrokeData?,
    gridStyle: PracticeGridStyle,
    onToggleGrid: () -> Unit,
    onMarkPracticed: () -> Unit,
    isPracticed: Boolean,
    modifier: Modifier = Modifier
) {
    var isWritingMode by remember(glyph) { mutableStateOf(false) }
    var showGuideWatermark by remember { mutableStateOf(true) }
    var isPlaying by remember(glyph) { mutableStateOf(true) }
    var currentStrokeIndex by remember(glyph) { mutableIntStateOf(0) }
    var replayTrigger by remember(glyph) { mutableIntStateOf(0) }

    val strokeProgress = remember(glyph) { Animatable(0f) }
    val userStrokes = remember(glyph) { mutableStateListOf<List<Offset>>() }
    var activeUserStroke by remember(glyph) { mutableStateOf<List<Offset>>(emptyList()) }

    val totalStrokes = strokeData?.strokes?.size ?: 0

    // Sequential animation loop for stroke order player
    LaunchedEffect(glyph, strokeData, isPlaying, replayTrigger, isWritingMode) {
        if (isWritingMode || strokeData == null || strokeData.strokes.isEmpty()) return@LaunchedEffect
        if (!isPlaying) return@LaunchedEffect

        if (currentStrokeIndex >= strokeData.strokes.size) {
            currentStrokeIndex = 0
        }

        while (isPlaying && !isWritingMode) {
            for (idx in currentStrokeIndex until strokeData.strokes.size) {
                currentStrokeIndex = idx
                strokeProgress.snapTo(0f)
                strokeProgress.animateTo(
                    targetValue = 1f,
                    animationSpec = tween(durationMillis = 680, easing = LinearEasing)
                )
                delay(180)
                if (!isPlaying || isWritingMode) break
            }
            if (isPlaying && !isWritingMode) {
                delay(900)
                currentStrokeIndex = 0
            }
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Mode Switcher: Stroke Order Animation vs Handwriting Practice
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    MaterialTheme.colorScheme.surfaceContainer,
                    RoundedCornerShape(14.dp)
                )
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            val animSelected = !isWritingMode
            Surface(
                onClick = { isWritingMode = false },
                shape = RoundedCornerShape(10.dp),
                color = if (animSelected) MaterialTheme.colorScheme.primary else Color.Transparent,
                modifier = Modifier
                    .weight(1f)
                    .height(44.dp)
                    .testTag("mode_stroke_animation")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "筆順動畫 · Thứ tự nét",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (animSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            Surface(
                onClick = {
                    isWritingMode = true
                    isPlaying = false
                },
                shape = RoundedCornerShape(10.dp),
                color = if (isWritingMode) MaterialTheme.colorScheme.secondary else Color.Transparent,
                modifier = Modifier
                    .weight(1f)
                    .height(44.dp)
                    .testTag("mode_handwriting_pad")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = "手寫練習 · Tập viết",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (isWritingMode) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Main Square Practice Canvas (Tian-zi-ge / Mi-zi-ge)
        val gridLineColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
        val borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
        val guideStrokeColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.14f)
        val completedStrokeColor = MaterialTheme.colorScheme.onSurface
        val activeStrokeColor = MaterialTheme.colorScheme.primary
        val userInkColor = MaterialTheme.colorScheme.secondary

        Box(
            modifier = Modifier
                .fillMaxWidth(0.76f)
                .aspectRatio(1f)
                .clip(RoundedCornerShape(18.dp))
                .background(MaterialTheme.colorScheme.surface)
                .border(2.dp, borderColor, RoundedCornerShape(18.dp))
                .clipToBounds()
                .testTag("stroke_practice_canvas")
        ) {
            // Large typography ghost watermark in writing mode, or clear reference when no stroke animation exists
            if ((isWritingMode && showGuideWatermark) || (!isWritingMode && strokeData == null)) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = glyph,
                        fontFamily = TraditionalChineseFontFamily,
                        fontSize = MaterialTheme.typography.displayLarge.fontSize * 5.2f,
                        fontWeight = FontWeight.Normal,
                        color = MaterialTheme.colorScheme.onSurface.copy(
                            alpha = if (isWritingMode) 0.10f else 0.72f
                        )
                    )
                    if (!isWritingMode && strokeData == null) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.94f),
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(10.dp)
                        ) {
                            Text(
                                text = "Chưa có nét động · chạm Tập viết để luyện",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
            }

            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .then(
                        if (isWritingMode) {
                            Modifier.pointerInput(glyph) {
                                detectDragGestures(
                                    onDragStart = { offset ->
                                        activeUserStroke = listOf(offset)
                                    },
                                    onDrag = { change, _ ->
                                        change.consume()
                                        activeUserStroke = activeUserStroke + change.position
                                    },
                                    onDragEnd = {
                                        if (activeUserStroke.size >= 2) {
                                            userStrokes.add(activeUserStroke)
                                        }
                                        activeUserStroke = emptyList()
                                    },
                                    onDragCancel = {
                                        activeUserStroke = emptyList()
                                    }
                                )
                            }
                        } else {
                            Modifier
                        }
                    )
            ) {
                drawPracticeGrid(
                    gridStyle = gridStyle,
                    lineColor = gridLineColor
                )

                if (!isWritingMode && strokeData != null) {
                    // 1. Faint full glyph outline
                    strokeData.strokes.forEach { pts ->
                        val p = buildSmoothPath(pts, size.width, size.height)
                        drawPath(
                            path = p,
                            color = guideStrokeColor,
                            style = Stroke(
                                width = size.minDimension * 0.068f,
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round
                            )
                        )
                    }

                    // 2. Completed strokes up to currentStrokeIndex - 1
                    for (i in 0 until currentStrokeIndex.coerceAtMost(strokeData.strokes.size)) {
                        val p = buildSmoothPath(strokeData.strokes[i], size.width, size.height)
                        drawPath(
                            path = p,
                            color = completedStrokeColor,
                            style = Stroke(
                                width = size.minDimension * 0.068f,
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round
                            )
                        )
                    }

                    // 3. Currently animating stroke
                    if (currentStrokeIndex < strokeData.strokes.size) {
                        val fullPath = buildSmoothPath(
                            strokeData.strokes[currentStrokeIndex],
                            size.width,
                            size.height
                        )
                        val measure = PathMeasure()
                        measure.setPath(fullPath, false)
                        val segment = Path()
                        val endDist = measure.length * strokeProgress.value.coerceIn(0f, 1f)
                        measure.getSegment(0f, endDist, segment, true)

                        drawPath(
                            path = segment,
                            color = activeStrokeColor,
                            style = Stroke(
                                width = size.minDimension * 0.072f,
                                cap = StrokeCap.Round,
                                join = StrokeJoin.Round
                            )
                        )

                        // Pen tip indicator
                        if (endDist > 0f) {
                            val tipPos = measure.getPosition(endDist)
                            drawCircle(
                                color = activeStrokeColor.copy(alpha = 0.25f),
                                radius = size.minDimension * 0.042f,
                                center = tipPos
                            )
                            drawCircle(
                                color = Color.White,
                                radius = size.minDimension * 0.016f,
                                center = tipPos
                            )
                        }
                    }
                } else if (isWritingMode) {
                    // User drawn strokes
                    val penWidth = size.minDimension * 0.062f
                    userStrokes.forEach { stroke ->
                        drawUserStroke(stroke, userInkColor, penWidth)
                    }
                    if (activeUserStroke.isNotEmpty()) {
                        drawUserStroke(activeUserStroke, userInkColor, penWidth)
                    }
                }
            }

            // Stroke Counter Badge in top-right corner
            if (totalStrokes > 0) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.92f),
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(10.dp)
                ) {
                    Text(
                        text = if (!isWritingMode) {
                            "Nét ${(currentStrokeIndex + 1).coerceAtMost(totalStrokes)} / $totalStrokes"
                        } else {
                            "Đã viết: ${userStrokes.size} / $totalStrokes nét"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Controls row below canvas
        if (!isWritingMode) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilledTonalIconButton(
                    onClick = {
                        isPlaying = !isPlaying
                    },
                    modifier = Modifier.size(48.dp).testTag("btn_stroke_play_pause")
                ) {
                    Icon(
                        imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                        contentDescription = if (isPlaying) "Tạm dừng" else "Phát"
                    )
                }

                FilledTonalIconButton(
                    onClick = {
                        if (totalStrokes > 0) {
                            isPlaying = false
                            currentStrokeIndex = (currentStrokeIndex + 1) % totalStrokes
                        }
                    },
                    modifier = Modifier.size(48.dp).testTag("btn_stroke_next")
                ) {
                    Icon(
                        imageVector = Icons.Filled.SkipNext,
                        contentDescription = "Nét tiếp theo"
                    )
                }

                FilledTonalIconButton(
                    onClick = {
                        currentStrokeIndex = 0
                        isPlaying = true
                        replayTrigger++
                    },
                    modifier = Modifier.size(48.dp).testTag("btn_stroke_replay")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Replay,
                        contentDescription = "Xem lại từ đầu"
                    )
                }

                IconButton(
                    onClick = onToggleGrid,
                    modifier = Modifier.size(48.dp).testTag("btn_toggle_grid")
                ) {
                    Icon(
                        imageVector = Icons.Filled.GridOn,
                        contentDescription = "Đổi khung ô chữ (Điền / Mễ)",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilledTonalIconButton(
                    onClick = {
                        if (userStrokes.isNotEmpty()) {
                            userStrokes.removeAt(userStrokes.lastIndex)
                        }
                    },
                    modifier = Modifier.size(48.dp).testTag("btn_writing_undo")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.Undo,
                        contentDescription = "Hoàn tác một nét"
                    )
                }

                FilledTonalIconButton(
                    onClick = { userStrokes.clear() },
                    modifier = Modifier.size(48.dp).testTag("btn_writing_clear")
                ) {
                    Icon(
                        imageVector = Icons.Filled.CleaningServices,
                        contentDescription = "Xóa bảng viết"
                    )
                }

                IconButton(
                    onClick = { showGuideWatermark = !showGuideWatermark },
                    modifier = Modifier.size(48.dp).testTag("btn_writing_watermark")
                ) {
                    Icon(
                        imageVector = if (showGuideWatermark) Icons.Filled.Visibility else Icons.Filled.VisibilityOff,
                        contentDescription = "Ẩn/hiện chữ mẫu mờ"
                    )
                }

                FilledTonalButton(
                    onClick = onMarkPracticed,
                    modifier = Modifier.height(48.dp).testTag("btn_mark_practiced")
                ) {
                    Icon(
                        imageVector = Icons.Filled.CheckCircle,
                        contentDescription = null,
                        tint = if (isPracticed) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isPracticed) "Đã luyện" else "Hoàn thành",
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
    }
}

private fun DrawScope.drawPracticeGrid(
    gridStyle: PracticeGridStyle,
    lineColor: Color
) {
    val dash = PathEffect.dashPathEffect(floatArrayOf(14f, 10f), 0f)
    val strokeWidth = 2.5f

    // Horizontal center line
    drawLine(
        color = lineColor,
        start = Offset(0f, size.height / 2f),
        end = Offset(size.width, size.height / 2f),
        strokeWidth = strokeWidth,
        pathEffect = dash
    )
    // Vertical center line
    drawLine(
        color = lineColor,
        start = Offset(size.width / 2f, 0f),
        end = Offset(size.width / 2f, size.height),
        strokeWidth = strokeWidth,
        pathEffect = dash
    )

    if (gridStyle == PracticeGridStyle.MI_ZI_GE) {
        drawLine(
            color = lineColor.copy(alpha = lineColor.alpha * 0.7f),
            start = Offset(0f, 0f),
            end = Offset(size.width, size.height),
            strokeWidth = strokeWidth,
            pathEffect = dash
        )
        drawLine(
            color = lineColor.copy(alpha = lineColor.alpha * 0.7f),
            start = Offset(size.width, 0f),
            end = Offset(0f, size.height),
            strokeWidth = strokeWidth,
            pathEffect = dash
        )
    }
}

private fun buildSmoothPath(points: List<StrokePoint>, width: Float, height: Float): Path {
    val path = Path()
    if (points.isEmpty()) return path
    val scaleX = width / 1000f
    val scaleY = height / 1000f
    path.moveTo(points[0].x * scaleX, points[0].y * scaleY)
    if (points.size == 1) {
        path.lineTo(points[0].x * scaleX + 1f, points[0].y * scaleY + 1f)
        return path
    }
    for (i in 1 until points.size) {
        val prev = points[i - 1]
        val curr = points[i]
        val midX = ((prev.x + curr.x) * 0.5f) * scaleX
        val midY = ((prev.y + curr.y) * 0.5f) * scaleY
        if (i == 1) {
            path.lineTo(midX, midY)
        } else {
            path.quadraticTo(prev.x * scaleX, prev.y * scaleY, midX, midY)
        }
    }
    val last = points.last()
    path.lineTo(last.x * scaleX, last.y * scaleY)
    return path
}

private fun DrawScope.drawUserStroke(
    points: List<Offset>,
    color: Color,
    strokeWidth: Float
) {
    if (points.isEmpty()) return
    val path = Path()
    path.moveTo(points[0].x, points[0].y)
    for (i in 1 until points.size) {
        val prev = points[i - 1]
        val curr = points[i]
        path.quadraticTo(prev.x, prev.y, (prev.x + curr.x) / 2f, (prev.y + curr.y) / 2f)
    }
    path.lineTo(points.last().x, points.last().y)
    drawPath(
        path = path,
        color = color,
        style = Stroke(width = strokeWidth, cap = StrokeCap.Round, join = StrokeJoin.Round)
    )
}
