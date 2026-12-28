package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.UserPreferencesRepository
import com.example.model.GradeLevelInfo
import com.example.model.LessonProgressHelper
import com.example.model.LessonQuizStatus
import com.example.model.LearningProgressSummary
import com.example.model.UiLanguageMode
import com.example.ui.components.bilingualText
import com.example.ui.theme.TraditionalChineseFontFamily

private data class NextStepSuggestion(
    val badge: String,
    val title: String,
    val subtitle: String,
    val buttonLabel: String,
    val activeStepNumber: Int,
    val onClick: () -> Unit
)

@Composable
fun HomeScreen(
    languageMode: UiLanguageMode,
    gradeLevels: List<GradeLevelInfo>,
    practicedCount: Int,
    studiedLessonIds: Set<String> = emptySet(),
    quizBestScores: Map<String, Int> = emptyMap(),
    lastStudiedLessonId: String = "g1_l1",
    practicedDialogueCount: Int = 0,
    totalDialogueCount: Int = 8,
    isTaiwanTtsAvailable: Boolean,
    onOpenZhuyin: () -> Unit,
    onOpenRadicals: () -> Unit,
    onOpenDialogues: () -> Unit = {},
    onOpenGrade: (Int) -> Unit,
    onOpenLesson: (Int, Int) -> Unit = { grade, _ -> onOpenGrade(grade) },
    onOpenStrokeLab: () -> Unit,
    onOpenQuiz: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier
) {
    val passThreshold = UserPreferencesRepository.PASS_THRESHOLD_PERCENT
    val progressSummary = remember(studiedLessonIds, quizBestScores, lastStudiedLessonId) {
        LessonProgressHelper.computeSummary(
            studiedLessonIds = studiedLessonIds,
            quizBestScores = quizBestScores,
            lastStudiedLessonId = lastStudiedLessonId
        )
    }
    val totalPassedQuizzes = progressSummary.passedCount
    val hasStartedGrades = studiedLessonIds.isNotEmpty() || totalPassedQuizzes > 0

    // Parse last studied lesson ID (e.g. "g2_l4") safely
    val nextStep = remember(
        studiedLessonIds,
        quizBestScores,
        lastStudiedLessonId,
        practicedDialogueCount,
        totalDialogueCount
    ) {
        if (!hasStartedGrades && practicedDialogueCount == 0) {
            NextStepSuggestion(
                badge = "BƯỚC 1 · 從這裡開始",
                title = "注音符號 · 37 Chú Âm",
                subtitle = "Học phát âm chuẩn Đài Loan trước khi vào chữ Hán",
                buttonLabel = "Bắt đầu học",
                activeStepNumber = 1,
                onClick = onOpenZhuyin
            )
        } else {
            val allLessonCoords = (1..6).flatMap { g -> (1..10).map { l -> g to l } }
            val startIdx = allLessonCoords.indexOfFirst { (g, l) -> "g${g}_l$l" == lastStudiedLessonId }
                .coerceAtLeast(0)
            val nextLesson = allLessonCoords.drop(startIdx)
                .firstOrNull { (g, l) -> (quizBestScores["g${g}_l$l"] ?: 0) < passThreshold }
                ?: allLessonCoords.firstOrNull { (g, l) -> (quizBestScores["g${g}_l$l"] ?: 0) < passThreshold }

            when {
                nextLesson != null -> {
                    val (g, l) = nextLesson
                    NextStepSuggestion(
                        badge = "TIẾP THEO · 繼續學習",
                        title = "Lớp $g · Bài $l",
                        subtitle = "Đi tiếp theo lộ trình Tiểu học Đài Loan (Lớp 1–6)",
                        buttonLabel = "Tiếp tục Lớp $g · Bài $l",
                        activeStepNumber = g + 2, // Step 3 = Grade 1 ... Step 8 = Grade 6
                        onClick = { onOpenLesson(g, l) }
                    )
                }
                practicedDialogueCount < totalDialogueCount -> NextStepSuggestion(
                    badge = "BƯỚC 9 · 實戰應用",
                    title = "Hội thoại thực tế Đài Loan",
                    subtitle = "Luyện $totalDialogueCount tình huống giao tiếp hằng ngày",
                    buttonLabel = "Luyện hội thoại",
                    activeStepNumber = 9,
                    onClick = onOpenDialogues
                )
                else -> NextStepSuggestion(
                    badge = "XUẤT SẮC · 全部完成",
                    title = "Ôn tập & Thử thách",
                    subtitle = "Bạn đã hoàn thành toàn bộ lộ trình chính!",
                    buttonLabel = "Làm bài ôn tập",
                    activeStepNumber = 9,
                    onClick = onOpenQuiz
                )
            }
        }
    }

    val totalUnits = 60 + totalDialogueCount
    val completedUnits = totalPassedQuizzes + practicedDialogueCount
    val overallProgress = completedUnits.toFloat() / totalUnits.coerceAtLeast(1).toFloat()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            // Minimal Header
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "HoaNgữ Đài · 華語小課堂",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = bilingualText(
                                languageMode,
                                vi = "Lộ trình từ dễ đến khó — học lần lượt từng bước",
                                zh = "循序漸進 · 由淺到深學習路徑"
                            ),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = onOpenSettings,
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("btn_open_settings")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Settings,
                            contentDescription = "Cài đặt học tập"
                        )
                    }
                }
            }

            // Single Focused "Continue / Start Next" Card
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 14.dp)
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = R.drawable.img_hero_taiwan),
                            contentDescription = "Bàn học tiếng Trung Đài Loan",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.matchParentSize()
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            MaterialTheme.colorScheme.surface.copy(alpha = 0.96f),
                                            MaterialTheme.colorScheme.surface.copy(alpha = 0.88f),
                                            MaterialTheme.colorScheme.surface.copy(alpha = 0.38f)
                                        )
                                    )
                                )
                        )

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.primaryContainer
                            ) {
                                Text(
                                    text = nextStep.badge,
                                    style = MaterialTheme.typography.labelMedium,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }

                            Column(modifier = Modifier.fillMaxWidth(0.84f)) {
                                Text(
                                    text = nextStep.title,
                                    fontFamily = TraditionalChineseFontFamily,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = nextStep.subtitle,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Column(
                                modifier = Modifier.fillMaxWidth(0.84f),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Text(
                                        text = "Tiến độ chung",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = "$totalPassedQuizzes/60 bài đạt · $practicedDialogueCount/$totalDialogueCount hội thoại",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                                LinearProgressIndicator(
                                    progress = { overallProgress },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(6.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                )
                            }

                            Button(
                                onClick = nextStep.onClick,
                                shape = RoundedCornerShape(14.dp),
                                modifier = Modifier
                                    .height(48.dp)
                                    .testTag("btn_home_continue")
                            ) {
                                Text(
                                    text = nextStep.buttonLabel,
                                    style = MaterialTheme.typography.labelLarge
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Dedicated Read & 100%-Pass Progress Bar Card
            item {
                LearningProgressOverviewCard(
                    summary = progressSummary,
                    studiedLessonIds = studiedLessonIds,
                    quizBestScores = quizBestScores,
                    onClickRead = {
                        val target = progressSummary.latestStudied
                        if (target != null) {
                            onOpenLesson(target.grade, target.lessonNumber)
                        } else {
                            onOpenLesson(1, 1)
                        }
                    },
                    onClickPassed = onOpenQuiz,
                    modifier = Modifier.padding(bottom = 14.dp)
                )
            }

            if (!isTaiwanTtsAvailable) {
                item {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 14.dp)
                    ) {
                        Text(
                            text = "Lưu ý: Thiết bị chưa cài giọng đọc Tiếng Trung (Đài Loan zh-TW). Bạn có thể cài thêm trong Cài đặt TTS của Android.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }

            // Stage 1: Foundation
            item {
                PathSectionHeader(
                    title = "基礎入門 · Bước đầu nền tảng",
                    modifier = Modifier.padding(top = 6.dp, bottom = 8.dp)
                )
            }
            item {
                RoadmapStepRow(
                    stepNumber = 1,
                    title = "注音符號 · 37 Chú Âm",
                    subtitle = "Thanh mẫu, vận mẫu, 5 thanh điệu & ghép âm",
                    icon = Icons.Filled.RecordVoiceOver,
                    accentColor = MaterialTheme.colorScheme.primary,
                    isActive = nextStep.activeStepNumber == 1,
                    isCompleted = hasStartedGrades,
                    showTopLine = false,
                    showBottomLine = true,
                    progress = null,
                    progressLabel = null,
                    testTag = "card_module_zhuyin",
                    onClick = onOpenZhuyin
                )
            }
            item {
                RoadmapStepRow(
                    stepNumber = 2,
                    title = "康熙部首 · 214 Bộ Thủ",
                    subtitle = "10 bài từ 1 đến 18 nét kèm từ liên tưởng Hán-Việt",
                    icon = Icons.Filled.AccountTree,
                    accentColor = MaterialTheme.colorScheme.secondary,
                    isActive = nextStep.activeStepNumber == 2,
                    isCompleted = hasStartedGrades,
                    showTopLine = true,
                    showBottomLine = true,
                    progress = null,
                    progressLabel = null,
                    testTag = "card_module_radicals",
                    onClick = onOpenRadicals
                )
            }

            // Stage 2: Grades 1 -> 6
            item {
                PathSectionHeader(
                    title = "國小一至六年級 · Từ Lớp 1 đến Lớp 6",
                    modifier = Modifier.padding(top = 12.dp, bottom = 8.dp)
                )
            }
            gradeLevels.forEachIndexed { idx, gradeInfo ->
                item(key = "grade_step_${gradeInfo.grade}") {
                    val gradePassed = (1..10).count { lessonNum ->
                        (quizBestScores["g${gradeInfo.grade}_l$lessonNum"] ?: 0) >= passThreshold
                    }
                    val gradeStudied = (1..10).count { lessonNum ->
                        "g${gradeInfo.grade}_l$lessonNum" in studiedLessonIds
                    }
                    val stepNum = gradeInfo.grade + 2
                    RoadmapStepRow(
                        stepNumber = stepNum,
                        title = "${gradeInfo.titleZh} · ${gradeInfo.titleVi}",
                        subtitle = gradeInfo.descriptionVi,
                        icon = Icons.Filled.School,
                        accentColor = MaterialTheme.colorScheme.primary,
                        isActive = nextStep.activeStepNumber == stepNum,
                        isCompleted = gradePassed == 10,
                        showTopLine = true,
                        showBottomLine = true,
                        progress = gradePassed / 10f,
                        progressLabel = "Đã học $gradeStudied/10 · Đạt $gradePassed/10",
                        testTag = "grade_card_${gradeInfo.grade}",
                        onClick = { onOpenGrade(gradeInfo.grade) }
                    )
                }
            }

            // Stage 3: Real-Life Taiwan Application
            item {
                PathSectionHeader(
                    title = "實戰應用 · Giao tiếp đời sống tại Đài Loan",
                    modifier = Modifier.padding(top = 12.dp, bottom = 8.dp)
                )
            }
            item {
                RoadmapStepRow(
                    stepNumber = 9,
                    title = "台灣生活會話 · 8 Tình Huống",
                    subtitle = "Trà sữa, cửa hàng tiện lợi, MRT, chợ đêm, khám bệnh, thuê nhà",
                    icon = Icons.Filled.Forum,
                    accentColor = MaterialTheme.colorScheme.tertiary,
                    isActive = nextStep.activeStepNumber == 9,
                    isCompleted = practicedDialogueCount >= totalDialogueCount && totalDialogueCount > 0,
                    showTopLine = true,
                    showBottomLine = false,
                    progress = practicedDialogueCount.toFloat() / totalDialogueCount.coerceAtLeast(1).toFloat(),
                    progressLabel = "$practicedDialogueCount/$totalDialogueCount tình huống đã luyện",
                    testTag = "card_module_dialogues",
                    onClick = onOpenDialogues
                )
            }

            // Quiet Practice Shortcuts Footer (less clutter than top tiles, still 1 tap away)
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "練習工具 · Luyện tập nhanh",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        CompactToolPill(
                            label = "Bút thuận ($practicedCount chữ)",
                            icon = Icons.Filled.Brush,
                            testTag = "tile_stroke_lab",
                            onClick = onOpenStrokeLab,
                            modifier = Modifier.weight(1f)
                        )
                        CompactToolPill(
                            label = "Kiểm tra ($totalPassedQuizzes/60)",
                            icon = Icons.Filled.Quiz,
                            testTag = "tile_quiz",
                            onClick = onOpenQuiz,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "開發者 · Nhà phát triển: Terry Tai & Denise Do",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("home_developer_credits")
                    )
                }
            }
        }
    }
}

@Composable
private fun LearningProgressOverviewCard(
    summary: LearningProgressSummary,
    studiedLessonIds: Set<String>,
    quizBestScores: Map<String, Int>,
    onClickRead: () -> Unit,
    onClickPassed: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalLessons = LessonProgressHelper.TOTAL_LESSONS.toFloat()
    val readFraction = (summary.studiedCount / totalLessons).coerceIn(0f, 1f)
    val passedFraction = (summary.passedCount / totalLessons).coerceIn(0f, 1f)

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
            .fillMaxWidth()
            .testTag("home_learning_progress_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "學習與通關進度 · Tiến độ học & thi",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (summary.attemptedBelow100Count > 0) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer
                    ) {
                        Text(
                            text = "待補滿 ${summary.attemptedBelow100Count}",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
            }

            // Progress Bar 1: Read progress (目前已讀到哪一年級哪一課)
            Surface(
                onClick = onClickRead,
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.28f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("home_progress_read_row")
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "目前已讀到 · Đã học đến",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = summary.latestStudied?.let { "${it.labelZh} · ${it.labelVi}" }
                                    ?: "尚未開始 · Chưa bắt đầu",
                                fontFamily = TraditionalChineseFontFamily,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "${summary.studiedCount}/${LessonProgressHelper.TOTAL_LESSONS}",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    LinearProgressIndicator(
                        progress = { readFraction },
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                    )
                }
            }

            // Progress Bar 2: Passed progress (100% 過關到哪一年級哪一課)
            Surface(
                onClick = onClickPassed,
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.34f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.32f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("home_progress_passed_row")
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "已考過關（100分）· Đã đạt 100%",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = summary.latestPassed?.let { "${it.labelZh} · ${it.labelVi}" }
                                    ?: "尚未過關 · Chưa đạt bài nào",
                                fontFamily = TraditionalChineseFontFamily,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "${summary.passedCount}/${LessonProgressHelper.TOTAL_LESSONS}",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                    LinearProgressIndicator(
                        progress = { passedFraction },
                        color = MaterialTheme.colorScheme.secondary,
                        trackColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(4.dp))
                    )
                }
            }

            // 6-Grade x 10-Lesson Micro-Progress Strip
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    for (grade in 1..6) {
                        Column(
                            modifier = Modifier.weight(1f),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(8.dp)
                                    .clip(RoundedCornerShape(4.dp)),
                                horizontalArrangement = Arrangement.spacedBy(1.5.dp)
                            ) {
                                for (lessonNum in 1..10) {
                                    val id = "g${grade}_l$lessonNum"
                                    val status = LessonProgressHelper.quizStatus(quizBestScores[id])
                                    val color = when {
                                        status == LessonQuizStatus.PASSED_100 -> MaterialTheme.colorScheme.secondary
                                        status == LessonQuizStatus.ATTEMPTED_BELOW_100 -> MaterialTheme.colorScheme.tertiary
                                        id in studiedLessonIds -> MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
                                        else -> MaterialTheme.colorScheme.surfaceContainerHigh
                                    }
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .fillMaxHeight()
                                            .background(color)
                                    )
                                }
                            }
                            Text(
                                text = "${grade}年",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ProgressLegendItem(color = MaterialTheme.colorScheme.surfaceContainerHigh, label = "未考")
                    ProgressLegendItem(color = MaterialTheme.colorScheme.primary.copy(alpha = 0.55f), label = "已讀")
                    ProgressLegendItem(color = MaterialTheme.colorScheme.tertiary, label = "<100分")
                    ProgressLegendItem(color = MaterialTheme.colorScheme.secondary, label = "100分過關")
                }
            }
        }
    }
}

@Composable
private fun ProgressLegendItem(color: Color, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Box(
            modifier = Modifier
                .size(8.dp)
                .clip(CircleShape)
                .background(color)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun PathSectionHeader(
    title: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier.padding(start = 4.dp)
    )
}

@Composable
private fun RoadmapStepRow(
    stepNumber: Int,
    title: String,
    subtitle: String,
    icon: ImageVector,
    accentColor: Color,
    isActive: Boolean,
    isCompleted: Boolean,
    showTopLine: Boolean,
    showBottomLine: Boolean,
    progress: Float?,
    progressLabel: String?,
    testTag: String,
    onClick: () -> Unit
) {
    val lineColor = if (isCompleted) {
        MaterialTheme.colorScheme.secondary.copy(alpha = 0.6f)
    } else {
        MaterialTheme.colorScheme.outlineVariant
    }
    val nodeBgColor = when {
        isCompleted -> MaterialTheme.colorScheme.secondary
        isActive -> MaterialTheme.colorScheme.primary
        else -> MaterialTheme.colorScheme.surfaceContainerHigh
    }
    val nodeContentColor = when {
        isCompleted -> MaterialTheme.colorScheme.onSecondary
        isActive -> MaterialTheme.colorScheme.onPrimary
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    val cardBorder = when {
        isActive -> BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
        isCompleted -> BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f))
        else -> BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {
        // Vertical timeline rail with numbered / checkmark node
        Column(
            modifier = Modifier
                .width(36.dp)
                .fillMaxHeight(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .height(14.dp)
                    .background(if (showTopLine) lineColor else Color.Transparent)
            )
            Box(
                modifier = Modifier
                    .size(28.dp)
                    .clip(CircleShape)
                    .background(nodeBgColor),
                contentAlignment = Alignment.Center
            ) {
                if (isCompleted) {
                    Icon(
                        imageVector = Icons.Filled.Check,
                        contentDescription = "Đã hoàn thành",
                        tint = nodeContentColor,
                        modifier = Modifier.size(16.dp)
                    )
                } else {
                    Text(
                        text = stepNumber.toString(),
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = nodeContentColor
                    )
                }
            }
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .weight(1f)
                    .background(if (showBottomLine) lineColor else Color.Transparent)
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        // Clean single-tap Step Card
        Card(
            onClick = onClick,
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = if (isActive) {
                    MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
                } else {
                    MaterialTheme.colorScheme.surface
                }
            ),
            border = cardBorder,
            modifier = Modifier
                .weight(1f)
                .padding(bottom = 10.dp)
                .testTag(testTag)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(accentColor.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    Text(
                        text = title,
                        fontFamily = TraditionalChineseFontFamily,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (progress != null && progressLabel != null) {
                        Spacer(modifier = Modifier.height(4.dp))
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(4.dp)
                                .clip(RoundedCornerShape(2.dp))
                        )
                        Text(
                            text = progressLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isCompleted) {
                                MaterialTheme.colorScheme.secondary
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            }
                        )
                    }
                }
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.Filled.ChevronRight,
                    contentDescription = "Mở bước $stepNumber",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}

@Composable
private fun CompactToolPill(
    label: String,
    icon: ImageVector,
    testTag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier
            .height(48.dp)
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
