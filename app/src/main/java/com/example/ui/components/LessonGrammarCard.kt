package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.TipsAndUpdates
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.LessonGrammar
import com.example.ui.theme.TraditionalChineseFontFamily

@Composable
fun LessonGrammarCard(
    lessonId: String,
    grammar: LessonGrammar,
    showZhuyin: Boolean,
    activeUtteranceId: String?,
    onSpeakText: (text: String, utteranceId: String, slow: Boolean) -> Unit,
    onStopSpeaking: () -> Unit,
    modifier: Modifier = Modifier
) {
    var isExpanded by rememberSaveable(lessonId) { mutableStateOf(true) }
    var zoomIndex by rememberSaveable(lessonId) { mutableStateOf(ReadingZoomConfig.DEFAULT_INDEX) }
    val animatedZoomScale by animateFloatAsState(
        targetValue = ReadingZoomConfig.scaleForIndex(zoomIndex),
        animationSpec = spring(stiffness = 500f),
        label = "grammar_zoom_$lessonId"
    )

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.35f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("card_lesson_grammar_$lessonId")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header row (entire header is clickable to expand/collapse, min height 48.dp)
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .clickable { isExpanded = !isExpanded }
                    .padding(vertical = 2.dp)
                    .testTag("btn_toggle_grammar_$lessonId"),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.tertiaryContainer
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "文法講解 · Ngữ pháp trọng tâm",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onTertiaryContainer
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(start = 8.dp)
                ) {
                    Text(
                        text = if (isExpanded) "Thu gọn" else "Xem",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.width(2.dp))
                    Icon(
                        imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                        contentDescription = if (isExpanded) "Thu gọn phần ngữ pháp" else "Mở phần ngữ pháp",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = grammar.titleZh,
                fontFamily = TraditionalChineseFontFamily,
                fontSize = (19f * animatedZoomScale).sp,
                lineHeight = (25f * animatedZoomScale).sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = grammar.titleVi,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontSize = (14f * animatedZoomScale).sp,
                    lineHeight = (20f * animatedZoomScale).sp
                ),
                color = MaterialTheme.colorScheme.tertiary
            )

            AnimatedVisibility(
                visible = isExpanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column(modifier = Modifier.padding(top = 6.dp)) {
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                    )
                    ZoomControlBar(
                        zoomIndex = zoomIndex,
                        onZoomOut = { zoomIndex = ReadingZoomConfig.clampIndex(zoomIndex - 1) },
                        onZoomIn = { zoomIndex = ReadingZoomConfig.clampIndex(zoomIndex + 1) },
                        onResetZoom = { zoomIndex = ReadingZoomConfig.DEFAULT_INDEX },
                        descriptionZh = "文法區",
                        descriptionVi = "phần ngữ pháp",
                        testTagSuffix = "grammar_$lessonId"
                    )
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.5f)
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    // Formula / Pattern callout box
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)) {
                            Text(
                                text = "句型公式 · Công thức",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontSize = (12f * animatedZoomScale).sp,
                                    lineHeight = (16f * animatedZoomScale).sp
                                ),
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = grammar.pattern,
                                fontFamily = TraditionalChineseFontFamily,
                                fontSize = (16f * animatedZoomScale).sp,
                                lineHeight = (23f * animatedZoomScale).sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Vietnamese grammar explanation
                    Text(
                        text = grammar.explanationVi,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = (14f * animatedZoomScale).sp,
                            lineHeight = (22f * animatedZoomScale).sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "例句示範 · Ví dụ minh họa",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontSize = (14f * animatedZoomScale).sp,
                            lineHeight = (20f * animatedZoomScale).sp
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        grammar.examples.forEachIndexed { idx, ex ->
                            val uttId = "grammar_ex_${lessonId}_$idx"
                            val isSpeaking = activeUtteranceId == uttId
                            val bgColor by animateColorAsState(
                                targetValue = if (isSpeaking) {
                                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
                                } else {
                                    MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.72f)
                                },
                                label = "grammar_ex_bg"
                            )
                            val borderColor by animateColorAsState(
                                targetValue = if (isSpeaking) {
                                    MaterialTheme.colorScheme.primary
                                } else {
                                    MaterialTheme.colorScheme.outlineVariant
                                },
                                label = "grammar_ex_border"
                            )

                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = bgColor,
                                border = BorderStroke(1.dp, borderColor),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(start = 12.dp, end = 6.dp, top = 8.dp, bottom = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = ex.textZh,
                                            fontFamily = TraditionalChineseFontFamily,
                                            fontSize = (17f * animatedZoomScale).sp,
                                            lineHeight = (24f * animatedZoomScale).sp,
                                            fontWeight = FontWeight.Medium,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        if (showZhuyin && ex.zhuyin.isNotBlank()) {
                                            Spacer(modifier = Modifier.height(2.dp))
                                            Text(
                                                text = ex.zhuyin,
                                                style = MaterialTheme.typography.bodySmall.copy(
                                                    fontSize = (12f * animatedZoomScale).sp,
                                                    lineHeight = (17f * animatedZoomScale).sp
                                                ),
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(3.dp))
                                        Text(
                                            text = ex.meaningVi,
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                fontSize = (12f * animatedZoomScale).sp,
                                                lineHeight = (17f * animatedZoomScale).sp
                                            ),
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }

                                    TtsIconButton(
                                        isSpeaking = isSpeaking,
                                        onClick = {
                                            if (isSpeaking) {
                                                onStopSpeaking()
                                            } else {
                                                onSpeakText(ex.textZh, uttId, false)
                                            }
                                        },
                                        contentDescription = "Nghe ví dụ ngữ pháp ${idx + 1}",
                                        testTag = "btn_grammar_ex_${lessonId}_$idx"
                                    )
                                }
                            }
                        }
                    }

                    if (grammar.tipVi.isNotBlank()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.5f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.TipsAndUpdates,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = grammar.tipVi,
                                    style = MaterialTheme.typography.bodySmall.copy(
                                        fontSize = (12f * animatedZoomScale).sp,
                                        lineHeight = (18f * animatedZoomScale).sp
                                    ),
                                    color = MaterialTheme.colorScheme.onTertiaryContainer
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
