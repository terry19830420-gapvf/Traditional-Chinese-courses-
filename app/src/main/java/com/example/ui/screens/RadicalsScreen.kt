package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.PictographRadicalFamilyData
import com.example.model.RadicalEntry
import com.example.model.RadicalLesson
import com.example.ui.components.PictographRadicalFamilyCard
import com.example.ui.components.TtsIconButton
import com.example.ui.components.TtsPillButton
import com.example.ui.components.highlightBridgeText
import com.example.ui.theme.TraditionalChineseFontFamily

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun RadicalsScreen(
    radicalLessons: List<RadicalLesson>,
    allRadicals: List<RadicalEntry>,
    selectedLessonNumber: Int,
    selectedRadical: RadicalEntry,
    activeUtteranceId: String?,
    onSelectLesson: (Int) -> Unit,
    onSelectRadical: (RadicalEntry) -> Unit,
    onSpeakText: (text: String, utteranceId: String) -> Unit,
    onOpenStrokeLab: (glyph: String, title: String, zhuyin: String, ttsText: String) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    val lessonRowState = rememberLazyListState()

    val currentLesson = remember(radicalLessons, selectedLessonNumber) {
        radicalLessons.firstOrNull { it.lessonNumber == selectedLessonNumber } ?: radicalLessons.firstOrNull()
    }

    LaunchedEffect(selectedLessonNumber, radicalLessons.size) {
        val idx = radicalLessons.indexOfFirst { it.lessonNumber == selectedLessonNumber }
        if (idx >= 0) {
            lessonRowState.animateScrollToItem(idx)
        }
    }

    val displayedRadicals = remember(searchQuery, allRadicals, currentLesson) {
        val q = searchQuery.trim()
        if (q.isEmpty()) {
            currentLesson?.radicals ?: allRadicals
        } else {
            val qLower = q.lowercase()
            allRadicals.filter { rad ->
                rad.radical.contains(q) ||
                    rad.variants.contains(q) ||
                    rad.hanViet.lowercase().contains(qLower) ||
                    rad.hanVietHint.lowercase().contains(qLower) ||
                    rad.nameVi.lowercase().contains(qLower) ||
                    rad.meaningVi.lowercase().contains(qLower) ||
                    rad.kangxiNumber.toString() == q ||
                    rad.examples.any {
                        it.char.contains(q) ||
                            it.meaningVi.lowercase().contains(qLower) ||
                            it.hanVietHint.lowercase().contains(qLower)
                    }
            }
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Header
            item {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "康熙 214 部首 · 10 Bài Học",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Trọn bộ 214 bộ thủ Khang Hy chia thành 10 bài từ 1 nét đến 18 nét, giúp bạn nắm vững cấu tạo chữ Phồn thể Đài Loan.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // 10-Lesson Strip
            if (radicalLessons.isNotEmpty()) {
                item {
                    LazyRow(
                        state = lessonRowState,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(radicalLessons, key = { it.lessonNumber }) { lesson ->
                            val isSelected = lesson.lessonNumber == selectedLessonNumber && searchQuery.isBlank()
                            FilterChip(
                                selected = isSelected,
                                onClick = {
                                    searchQuery = ""
                                    onSelectLesson(lesson.lessonNumber)
                                },
                                label = {
                                    Text(
                                        text = "Bài ${lesson.lessonNumber} (${lesson.strokeRangeLabel})",
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.secondary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onSecondary
                                ),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("radical_lesson_${lesson.lessonNumber}")
                            )
                        }
                    }
                }
            }

            // Active Lesson Overview Banner
            if (currentLesson != null && searchQuery.isBlank()) {
                item {
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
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
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = MaterialTheme.colorScheme.secondary
                                ) {
                                    Text(
                                        text = "Bài ${currentLesson.lessonNumber}/10 · ${currentLesson.strokeRangeLabel}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSecondary,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                Text(
                                    text = "${currentLesson.radicals.size} bộ thủ",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                            }

                            Text(
                                text = currentLesson.titleZh,
                                fontFamily = TraditionalChineseFontFamily,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${currentLesson.titleVi} — ${currentLesson.subtitleVi}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedButton(
                                    onClick = { onSelectLesson(selectedLessonNumber - 1) },
                                    enabled = selectedLessonNumber > 1,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("btn_radical_prev_lesson")
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Bài trước")
                                }
                                OutlinedButton(
                                    onClick = { onSelectLesson(selectedLessonNumber + 1) },
                                    enabled = selectedLessonNumber < radicalLessons.size,
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(48.dp)
                                        .testTag("btn_radical_next_lesson")
                                ) {
                                    Text("Bài tiếp")
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Selected Radical Spotlight Card
            item {
                val radUttId = "radical_${selectedRadical.radical}"
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = RoundedCornerShape(16.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                modifier = Modifier.size(84.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = selectedRadical.radical,
                                        fontFamily = TraditionalChineseFontFamily,
                                        fontSize = 44.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.width(14.dp))

                            Column(modifier = Modifier.weight(1f)) {
                                if (selectedRadical.kangxiNumber > 0) {
                                    Text(
                                        text = "Khang Hy #${selectedRadical.kangxiNumber} · Bài ${selectedRadical.lessonNumber}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Text(
                                    text = "${selectedRadical.nameZh} · ${selectedRadical.nameVi}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Biến thể: ${selectedRadical.variants} · ${selectedRadical.strokeCount} nét",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                val radBridge = selectedRadical.hanVietHint.ifBlank { selectedRadical.hanViet }
                                Text(
                                    text = buildAnnotatedString {
                                        append("聯想詞 (Hán-Việt): ")
                                        append(highlightBridgeText(radBridge, MaterialTheme.colorScheme.secondary))
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = selectedRadical.meaningVi,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Chữ ví dụ dùng bộ ${selectedRadical.radical} (chạm 🖌 để xem & luyện nét):",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Spacer(modifier = Modifier.height(8.dp))

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            selectedRadical.examples.forEach { ex ->
                                val exUttId = "rad_ex_${ex.char}"
                                val singleChars = ex.char.map { it.toString() }.distinct()
                                val primaryStrokeChar = singleChars.firstOrNull().orEmpty()
                                val openPrimaryStroke = {
                                    if (primaryStrokeChar.isNotEmpty()) {
                                        onOpenStrokeLab(
                                            primaryStrokeChar,
                                            "${ex.char} · ${ex.meaningVi}",
                                            ex.zhuyin,
                                            ex.char
                                        )
                                    }
                                }
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = MaterialTheme.colorScheme.surfaceContainer,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable(onClick = openPrimaryStroke)
                                        .testTag("rad_ex_card_${ex.char}")
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 12.dp, vertical = 8.dp)
                                    ) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = ex.char,
                                                fontFamily = TraditionalChineseFontFamily,
                                                fontSize = 26.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Spacer(modifier = Modifier.width(12.dp))
                                            Column(modifier = Modifier.weight(1f)) {
                                                Row(
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                                ) {
                                                    Surface(
                                                        shape = RoundedCornerShape(6.dp),
                                                        color = MaterialTheme.colorScheme.primaryContainer
                                                    ) {
                                                        Text(
                                                            text = ex.zhuyin,
                                                            fontFamily = TraditionalChineseFontFamily,
                                                            style = MaterialTheme.typography.labelMedium,
                                                            fontWeight = FontWeight.SemiBold,
                                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                        )
                                                    }
                                                    if (ex.pinyin.isNotBlank()) {
                                                        Text(
                                                            text = ex.pinyin,
                                                            style = MaterialTheme.typography.labelMedium,
                                                            color = MaterialTheme.colorScheme.primary
                                                        )
                                                    }
                                                }
                                                Spacer(modifier = Modifier.height(2.dp))
                                                Text(
                                                    text = ex.meaningVi,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    fontWeight = FontWeight.Medium,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                val exBridge = ex.hanVietHint.ifBlank { ex.hanViet }
                                                Text(
                                                    text = buildAnnotatedString {
                                                        append("聯想詞: ")
                                                        append(highlightBridgeText(exBridge, MaterialTheme.colorScheme.secondary))
                                                    },
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                            IconButton(
                                                onClick = openPrimaryStroke,
                                                modifier = Modifier.testTag("btn_rad_ex_stroke_${ex.char}")
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Filled.Brush,
                                                    contentDescription = "Xem nét & luyện viết ${primaryStrokeChar}",
                                                    tint = MaterialTheme.colorScheme.secondary,
                                                    modifier = Modifier.size(20.dp)
                                                )
                                            }
                                            TtsIconButton(
                                                isSpeaking = activeUtteranceId == exUttId,
                                                onClick = { onSpeakText(ex.char, exUttId) },
                                                contentDescription = "Phát âm ${ex.char}",
                                                testTag = "btn_rad_ex_${ex.char}"
                                            )
                                        }

                                        if (singleChars.size > 1) {
                                            Spacer(modifier = Modifier.height(6.dp))
                                            FlowRow(
                                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                verticalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                singleChars.forEach { ch ->
                                                    OutlinedButton(
                                                        onClick = {
                                                            onOpenStrokeLab(
                                                                ch,
                                                                "$ch (trong ${ex.char}) · ${ex.meaningVi}",
                                                                ex.zhuyin,
                                                                ch
                                                            )
                                                        },
                                                        shape = RoundedCornerShape(10.dp),
                                                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                                                        modifier = Modifier
                                                            .height(48.dp)
                                                            .testTag("btn_rad_ex_char_stroke_${ex.char}_$ch")
                                                    ) {
                                                        Icon(
                                                            imageVector = Icons.Filled.Brush,
                                                            contentDescription = null,
                                                            modifier = Modifier.size(14.dp)
                                                        )
                                                        Spacer(modifier = Modifier.width(4.dp))
                                                        Text(
                                                            text = "Luyện $ch",
                                                            fontFamily = TraditionalChineseFontFamily,
                                                            style = MaterialTheme.typography.labelMedium
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            TtsPillButton(
                                label = "Phát âm bộ",
                                isSpeaking = activeUtteranceId == radUttId,
                                onClick = { onSpeakText(selectedRadical.radical, radUttId) },
                                testTag = "btn_radical_speak",
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedButton(
                                onClick = {
                                    onOpenStrokeLab(
                                        selectedRadical.radical,
                                        "${selectedRadical.nameZh} · ${selectedRadical.nameVi}",
                                        "Bộ ${selectedRadical.hanViet}",
                                        selectedRadical.radical
                                    )
                                },
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .testTag("btn_radical_stroke")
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

            // Pictographic Radical Family Tree (我會認字) for 28 curated elementary radicals
            val selectedFamily = PictographRadicalFamilyData.byRadical[selectedRadical.radical]
            if (selectedFamily != null) {
                item(key = "pictograph_${selectedFamily.radical}") {
                    PictographRadicalFamilyCard(
                        family = selectedFamily,
                        activeUtteranceId = activeUtteranceId,
                        onSpeakText = onSpeakText,
                        onOpenStrokeLab = onOpenStrokeLab,
                        utterancePrefix = "rad_fam"
                    )
                }
            }

            // Search across all 214 radicals
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    singleLine = true,
                    placeholder = { Text("Tìm nhanh trong 214 bộ (vd: 水, Thủy, nước, 85)...") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = null
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(
                                onClick = { searchQuery = "" },
                                modifier = Modifier.testTag("btn_radical_clear_search")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Close,
                                    contentDescription = "Xóa tìm kiếm"
                                )
                            }
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_radical_search")
                )
            }

            // Grid of Radicals in selected lesson (or search results)
            item {
                val sectionTitle = if (searchQuery.isBlank()) {
                    "Danh sách bộ thủ Bài $selectedLessonNumber (${displayedRadicals.size} bộ):"
                } else {
                    "Kết quả tìm kiếm (${displayedRadicals.size}/214 bộ):"
                }
                Text(
                    text = sectionTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "✦ = có sơ đồ 象形部首家族 (${PictographRadicalFamilyData.families.size} bộ cơ bản) · chạm bộ thủ để xem ngay",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))

                if (displayedRadicals.isEmpty()) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "Không tìm thấy bộ thủ phù hợp với \"$searchQuery\". Hãy thử từ khóa khác như Mộc, 氵, lửa, hoặc số Khang Hy.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                } else {
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        displayedRadicals.forEach { entry ->
                            val isSelected = entry.radical == selectedRadical.radical
                            Surface(
                                onClick = { onSelectRadical(entry) },
                                shape = RoundedCornerShape(14.dp),
                                color = if (isSelected) {
                                    MaterialTheme.colorScheme.secondary
                                } else {
                                    MaterialTheme.colorScheme.surface
                                },
                                border = BorderStroke(
                                    width = if (isSelected) 2.dp else 1.dp,
                                    color = if (isSelected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outlineVariant
                                ),
                                modifier = Modifier
                                    .size(width = 78.dp, height = 84.dp)
                                    .testTag("radical_key_${entry.radical}")
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(horizontal = 4.dp, vertical = 5.dp)
                                ) {
                                    Text(
                                        text = if (entry.kangxiNumber > 0) "#${entry.kangxiNumber}" else "",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontSize = 10.sp,
                                        color = if (isSelected) {
                                            MaterialTheme.colorScheme.onSecondary.copy(alpha = 0.85f)
                                        } else {
                                            MaterialTheme.colorScheme.primary
                                        },
                                        modifier = Modifier.align(Alignment.TopStart)
                                    )
                                    Text(
                                        text = "${entry.strokeCount}n",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontSize = 10.sp,
                                        color = if (isSelected) {
                                            MaterialTheme.colorScheme.onSecondary.copy(alpha = 0.8f)
                                        } else {
                                            MaterialTheme.colorScheme.onSurfaceVariant
                                        },
                                        modifier = Modifier.align(Alignment.TopEnd)
                                    )
                                    Column(
                                        modifier = Modifier
                                            .align(Alignment.Center)
                                            .padding(top = 8.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        val hasPictograph = entry.radical in PictographRadicalFamilyData.byRadical
                                        Row(
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(2.dp)
                                        ) {
                                            Text(
                                                text = entry.radical,
                                                fontFamily = TraditionalChineseFontFamily,
                                                fontSize = 26.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (isSelected) MaterialTheme.colorScheme.onSecondary else MaterialTheme.colorScheme.onSurface
                                            )
                                            if (hasPictograph) {
                                                Text(
                                                    text = "✦",
                                                    fontSize = 9.sp,
                                                    color = if (isSelected) {
                                                        MaterialTheme.colorScheme.onSecondary.copy(alpha = 0.9f)
                                                    } else {
                                                        MaterialTheme.colorScheme.tertiary
                                                    }
                                                )
                                            }
                                        }
                                        Text(
                                            text = entry.hanViet,
                                            style = MaterialTheme.typography.labelSmall,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            color = if (isSelected) {
                                                MaterialTheme.colorScheme.onSecondary.copy(alpha = 0.92f)
                                            } else {
                                                MaterialTheme.colorScheme.onSurfaceVariant
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
