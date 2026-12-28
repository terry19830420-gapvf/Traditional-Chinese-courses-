package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountTree
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.outlined.AccountTree
import androidx.compose.material.icons.outlined.Brush
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.RecordVoiceOver
import androidx.compose.material.icons.outlined.School
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.model.PracticeGridStyle
import com.example.model.QuizMode
import com.example.ui.screens.GradeLessonsScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PracticeHubScreen
import com.example.ui.screens.RadicalsScreen
import com.example.ui.screens.SettingsBottomSheet
import com.example.ui.screens.TaiwanDialoguesScreen
import com.example.ui.screens.ZhuyinScreen
import com.example.ui.theme.HoaNguDaiTheme
import com.example.viewmodel.LearningViewModel
import com.example.viewmodel.NavHistoryEntry
import com.example.viewmodel.NavHistoryTracker

object AppRoutes {
    const val ROUTE_HOME = "home"
    const val ROUTE_ZHUYIN = "zhuyin"
    const val ROUTE_RADICALS = "radicals"
    const val ROUTE_GRADES = "grades"
    const val ROUTE_PRACTICE = "practice"
    const val ROUTE_DIALOGUES = "dialogues"
}

private data class NavItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val TopNavItems = listOf(
    NavItem(AppRoutes.ROUTE_HOME, "Học", Icons.Filled.Home, Icons.Outlined.Home),
    NavItem(AppRoutes.ROUTE_ZHUYIN, "Chú Âm", Icons.Filled.RecordVoiceOver, Icons.Outlined.RecordVoiceOver),
    NavItem(AppRoutes.ROUTE_RADICALS, "Bộ thủ", Icons.Filled.AccountTree, Icons.Outlined.AccountTree),
    NavItem(AppRoutes.ROUTE_GRADES, "Lớp 1–6", Icons.Filled.School, Icons.Outlined.School),
    NavItem(AppRoutes.ROUTE_PRACTICE, "Ôn tập", Icons.Filled.Brush, Icons.Outlined.Brush)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HoaNguDaiTheme {
                HoaNguDaiApp()
            }
        }
    }
}

@Composable
fun HoaNguDaiApp(
    viewModel: LearningViewModel = viewModel()
) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: AppRoutes.ROUTE_HOME

    val preferences by viewModel.preferences.collectAsStateWithLifecycle()
    val isTaiwanTtsAvailable by viewModel.isTaiwanTtsAvailable.collectAsStateWithLifecycle()
    val activeUtteranceId by viewModel.activeUtteranceId.collectAsStateWithLifecycle()
    val selectedZhuyin by viewModel.selectedZhuyin.collectAsStateWithLifecycle()
    val radicalLessons by viewModel.radicalLessons.collectAsStateWithLifecycle()
    val radicals by viewModel.radicals.collectAsStateWithLifecycle()
    val selectedRadicalLesson by viewModel.selectedRadicalLesson.collectAsStateWithLifecycle()
    val selectedRadical by viewModel.selectedRadical.collectAsStateWithLifecycle()
    val selectedGrade by viewModel.selectedGrade.collectAsStateWithLifecycle()
    val selectedLessonNumber by viewModel.selectedLessonNumber.collectAsStateWithLifecycle()
    val lessons by viewModel.lessons.collectAsStateWithLifecycle()
    val allCharacters by viewModel.allCharacters.collectAsStateWithLifecycle()
    val allVocabulary by viewModel.allVocabulary.collectAsStateWithLifecycle()
    val practiceGlyph by viewModel.practiceGlyph.collectAsStateWithLifecycle()
    val practiceMetaTitle by viewModel.practiceMetaTitle.collectAsStateWithLifecycle()
    val practiceMetaZhuyin by viewModel.practiceMetaZhuyin.collectAsStateWithLifecycle()
    val practiceTtsText by viewModel.practiceTtsText.collectAsStateWithLifecycle()
    val practiceStrokes by viewModel.practiceStrokes.collectAsStateWithLifecycle()
    val practicedGlyphs by viewModel.practicedGlyphs.collectAsStateWithLifecycle()
    val quizState by viewModel.quizState.collectAsStateWithLifecycle()
    val selectedDialogueId by viewModel.selectedDialogueId.collectAsStateWithLifecycle()

    var showSettingsSheet by remember { mutableStateOf(false) }
    var practiceTabIndex by rememberSaveable { mutableIntStateOf(0) } // 0 = Stroke Lab, 1 = Quiz
    val historyStack = remember { mutableStateListOf<NavHistoryEntry>() }
    val previousHistoryEntry = historyStack.lastOrNull()

    val availableStrokeChars = remember(viewModel.zhuyinSymbols, radicals, allCharacters) {
        (viewModel.zhuyinSymbols.map { it.symbol } +
            radicals.map { it.radical } +
            allCharacters.map { it.char }).toSet()
    }

    fun captureCurrentEntry(): NavHistoryEntry = NavHistoryEntry(
        route = currentRoute,
        practiceTabIndex = practiceTabIndex,
        grade = selectedGrade,
        lessonNumber = selectedLessonNumber,
        radicalLessonNumber = selectedRadicalLesson,
        dialogueId = selectedDialogueId,
        label = NavHistoryTracker.labelFor(
            route = currentRoute,
            practiceTabIndex = practiceTabIndex,
            grade = selectedGrade,
            lessonNumber = selectedLessonNumber,
            radicalLessonNumber = selectedRadicalLesson
        )
    )

    fun navigateDirect(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun navigateToTab(route: String, targetPracticeTab: Int = practiceTabIndex) {
        val current = captureCurrentEntry()
        NavHistoryTracker.pushIfChanged(
            stack = historyStack,
            current = current,
            targetRoute = route,
            targetPracticeTabIndex = targetPracticeTab
        )
        navigateDirect(route)
    }

    fun goBackStep() {
        val prev = NavHistoryTracker.popPrevious(historyStack) ?: return
        viewModel.stopSpeaking()
        when (prev.route) {
            AppRoutes.ROUTE_GRADES -> {
                viewModel.selectGrade(prev.grade)
                viewModel.selectLessonNumber(prev.lessonNumber)
            }
            AppRoutes.ROUTE_RADICALS -> {
                viewModel.selectRadicalLesson(prev.radicalLessonNumber)
            }
            AppRoutes.ROUTE_DIALOGUES -> {
                viewModel.selectDialogue(prev.dialogueId)
            }
            AppRoutes.ROUTE_PRACTICE -> {
                practiceTabIndex = prev.practiceTabIndex
            }
        }
        if (currentRoute != prev.route) {
            navigateDirect(prev.route)
        }
    }

    BackHandler(enabled = historyStack.isNotEmpty()) {
        goBackStep()
    }

    fun openInStrokeLab(glyph: String, title: String, zhuyin: String, ttsText: String) {
        val current = captureCurrentEntry()
        NavHistoryTracker.pushIfChanged(
            stack = historyStack,
            current = current,
            targetRoute = AppRoutes.ROUTE_PRACTICE,
            targetPracticeTabIndex = 0
        )
        viewModel.openInStrokeLab(glyph, title, zhuyin, ttsText)
        practiceTabIndex = 0
        navigateDirect(AppRoutes.ROUTE_PRACTICE)
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background,
            bottomBar = {
                if (!useNavRail) {
                    NavigationBar {
                        TopNavItems.forEach { item ->
                            val selected = currentRoute == item.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(item.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = item.label
                                    )
                                },
                                label = { Text(item.label, maxLines = 1) },
                                modifier = Modifier.testTag("nav_${item.route}")
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useNavRail) {
                    NavigationRail {
                        TopNavItems.forEach { item ->
                            val selected = currentRoute == item.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(item.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                        contentDescription = item.label
                                    )
                                },
                                label = { Text(item.label, maxLines = 1) },
                                modifier = Modifier.testTag("rail_${item.route}")
                            )
                        }
                    }
                }

                Column(modifier = Modifier.weight(1f)) {
                    AnimatedVisibility(
                        visible = previousHistoryEntry != null,
                        enter = expandVertically() + fadeIn(),
                        exit = shrinkVertically() + fadeOut()
                    ) {
                        previousHistoryEntry?.let { prev ->
                            Surface(
                                color = MaterialTheme.colorScheme.primaryContainer,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(52.dp)
                                            .clickable { goBackStep() }
                                            .padding(horizontal = 12.dp)
                                            .testTag("btn_back_previous_step"),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Surface(
                                            shape = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
                                            color = MaterialTheme.colorScheme.primary
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Icon(
                                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                                    contentDescription = "回上一步 / Quay lại",
                                                    tint = MaterialTheme.colorScheme.onPrimary,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                                Spacer(modifier = Modifier.width(4.dp))
                                                Text(
                                                    text = "回上一步",
                                                    style = MaterialTheme.typography.labelLarge,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.onPrimary
                                                )
                                            }
                                        }
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Text(
                                            text = "Quay lại ${prev.label}",
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.weight(1f)
                                        )
                                        if (historyStack.size > 1) {
                                            Surface(
                                                shape = androidx.compose.foundation.shape.CircleShape,
                                                color = MaterialTheme.colorScheme.primary.copy(alpha = 0.18f),
                                                modifier = Modifier.padding(start = 8.dp)
                                            ) {
                                                Text(
                                                    text = "${historyStack.size}",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    fontWeight = FontWeight.Bold,
                                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                                )
                                            }
                                        }
                                    }
                                    HorizontalDivider(
                                        thickness = 1.dp,
                                        color = MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)
                                    )
                                }
                            }
                        }
                    }

                    NavHost(
                        navController = navController,
                        startDestination = AppRoutes.ROUTE_HOME,
                        modifier = Modifier.weight(1f)
                    ) {
                    composable(AppRoutes.ROUTE_HOME) {
                        HomeScreen(
                            languageMode = preferences.languageMode,
                            gradeLevels = viewModel.gradeLevels,
                            practicedCount = practicedGlyphs.size,
                            studiedLessonIds = preferences.studiedLessonIds,
                            quizBestScores = preferences.quizBestScores,
                            lastStudiedLessonId = preferences.lastStudiedLessonId,
                            practicedDialogueCount = viewModel.dialogueScenarios.count { it.id in preferences.practicedDialogueIds },
                            totalDialogueCount = viewModel.dialogueScenarios.size,
                            isTaiwanTtsAvailable = isTaiwanTtsAvailable,
                            onOpenZhuyin = { navigateToTab(AppRoutes.ROUTE_ZHUYIN) },
                            onOpenRadicals = { navigateToTab(AppRoutes.ROUTE_RADICALS) },
                            onOpenDialogues = {
                                navigateToTab(AppRoutes.ROUTE_DIALOGUES)
                            },
                            onOpenGrade = { grade ->
                                val current = captureCurrentEntry()
                                NavHistoryTracker.pushIfChanged(historyStack, current, AppRoutes.ROUTE_GRADES)
                                viewModel.selectGrade(grade)
                                navigateDirect(AppRoutes.ROUTE_GRADES)
                            },
                            onOpenLesson = { grade, lessonNum ->
                                val current = captureCurrentEntry()
                                NavHistoryTracker.pushIfChanged(historyStack, current, AppRoutes.ROUTE_GRADES)
                                viewModel.selectGrade(grade)
                                viewModel.selectLessonNumber(lessonNum)
                                navigateDirect(AppRoutes.ROUTE_GRADES)
                            },
                            onOpenStrokeLab = {
                                navigateToTab(AppRoutes.ROUTE_PRACTICE, targetPracticeTab = 0)
                                practiceTabIndex = 0
                            },
                            onOpenQuiz = {
                                navigateToTab(AppRoutes.ROUTE_PRACTICE, targetPracticeTab = 1)
                                practiceTabIndex = 1
                            },
                            onOpenSettings = { showSettingsSheet = true }
                        )
                    }

                    composable(AppRoutes.ROUTE_DIALOGUES) {
                        TaiwanDialoguesScreen(
                            scenarios = viewModel.dialogueScenarios,
                            selectedScenarioId = selectedDialogueId,
                            practicedDialogueIds = preferences.practicedDialogueIds,
                            showZhuyinDefault = preferences.showZhuyinRuby,
                            activeUtteranceId = activeUtteranceId,
                            onBack = ::goBackStep,
                            onSelectScenario = viewModel::selectDialogue,
                            onPlayFullDialogue = viewModel::speakDialogueSequence,
                            onStopSpeaking = viewModel::stopSpeaking,
                            onSpeakText = { text, id, slow -> viewModel.speak(text, id, slow) },
                            onMarkPracticed = viewModel::markDialoguePracticed,
                            showInlineBackButton = previousHistoryEntry == null
                        )
                    }

                    composable(AppRoutes.ROUTE_ZHUYIN) {
                        ZhuyinScreen(
                            symbols = viewModel.zhuyinSymbols,
                            tones = viewModel.zhuyinTones,
                            combos = viewModel.zhuyinCombos,
                            selectedSymbol = selectedZhuyin,
                            activeUtteranceId = activeUtteranceId,
                            onSelectSymbol = viewModel::selectZhuyin,
                            onSpeakText = { text, id, slow -> viewModel.speak(text, id, slow) },
                            onOpenStrokeLab = ::openInStrokeLab
                        )
                    }

                    composable(AppRoutes.ROUTE_RADICALS) {
                        RadicalsScreen(
                            radicalLessons = radicalLessons,
                            allRadicals = radicals,
                            selectedLessonNumber = selectedRadicalLesson,
                            selectedRadical = selectedRadical,
                            activeUtteranceId = activeUtteranceId,
                            onSelectLesson = viewModel::selectRadicalLesson,
                            onSelectRadical = viewModel::selectRadical,
                            onSpeakText = { text, id -> viewModel.speak(text, id) },
                            onOpenStrokeLab = ::openInStrokeLab
                        )
                    }

                    composable(AppRoutes.ROUTE_GRADES) {
                        GradeLessonsScreen(
                            gradeLevels = viewModel.gradeLevels,
                            selectedGrade = selectedGrade,
                            selectedLessonNumber = selectedLessonNumber,
                            lessons = lessons,
                            characters = allCharacters,
                            vocabulary = allVocabulary,
                            availableStrokeChars = availableStrokeChars,
                            practicedGlyphs = practicedGlyphs,
                            preferences = preferences,
                            activeUtteranceId = activeUtteranceId,
                            onSelectGrade = viewModel::selectGrade,
                            onSelectLessonNumber = viewModel::selectLessonNumber,
                            onSpeakText = { text, id, slow -> viewModel.speak(text, id, slow) },
                            onSpeakReadingSequence = viewModel::speakReadingSequence,
                            onStopSpeaking = viewModel::stopSpeaking,
                            onOpenStrokeLab = ::openInStrokeLab,
                            onMarkLessonStudied = viewModel::markLessonStudied,
                            onStartLessonQuiz = { grade, lessonNum ->
                                val current = captureCurrentEntry()
                                NavHistoryTracker.pushIfChanged(
                                    stack = historyStack,
                                    current = current,
                                    targetRoute = AppRoutes.ROUTE_PRACTICE,
                                    targetPracticeTabIndex = 1
                                )
                                viewModel.startQuiz(grade, lessonNum, QuizMode.MIXED_LESSON)
                                practiceTabIndex = 1
                                navigateDirect(AppRoutes.ROUTE_PRACTICE)
                            }
                        )
                    }

                    composable(AppRoutes.ROUTE_PRACTICE) {
                        PracticeHubScreen(
                            activeTab = practiceTabIndex,
                            onSelectTab = { nextTab ->
                                val current = captureCurrentEntry()
                                NavHistoryTracker.pushIfChanged(
                                    stack = historyStack,
                                    current = current,
                                    targetRoute = AppRoutes.ROUTE_PRACTICE,
                                    targetPracticeTabIndex = nextTab
                                )
                                practiceTabIndex = nextTab
                            },
                            currentGlyph = practiceGlyph,
                            metaTitle = practiceMetaTitle,
                            metaZhuyin = practiceMetaZhuyin,
                            ttsText = practiceTtsText,
                            strokeData = practiceStrokes,
                            gridStyle = preferences.gridStyle,
                            practicedGlyphs = practicedGlyphs,
                            zhuyinSymbols = viewModel.zhuyinSymbols,
                            radicals = radicals,
                            characters = allCharacters,
                            lessons = lessons,
                            studiedLessonIds = preferences.studiedLessonIds,
                            quizBestScores = preferences.quizBestScores,
                            lastStudiedLessonId = preferences.lastStudiedLessonId,
                            quizState = quizState,
                            activeUtteranceId = activeUtteranceId,
                            onSelectGlyph = { g, t, z, tts ->
                                viewModel.openInStrokeLab(g, t, z, tts)
                            },
                            onSpeakText = { text, id, slow -> viewModel.speak(text, id, slow) },
                            onToggleGrid = {
                                val next = if (preferences.gridStyle == PracticeGridStyle.MI_ZI_GE) {
                                    PracticeGridStyle.TIAN_ZI_GE
                                } else {
                                    PracticeGridStyle.MI_ZI_GE
                                }
                                viewModel.setGridStyle(next)
                            },
                            onMarkPracticed = viewModel::markGlyphPracticed,
                            onStartQuiz = viewModel::startQuiz,
                            onOpenLesson = { grade, lessonNum ->
                                val current = captureCurrentEntry()
                                NavHistoryTracker.pushIfChanged(historyStack, current, AppRoutes.ROUTE_GRADES)
                                viewModel.selectGrade(grade)
                                viewModel.selectLessonNumber(lessonNum)
                                navigateDirect(AppRoutes.ROUTE_GRADES)
                            },
                            onSelectQuizOption = viewModel::submitQuizAnswer,
                            onNextQuizQuestion = viewModel::nextQuizQuestion
                        )
                    }
                    }
                }
            }
        }
    }

    if (showSettingsSheet) {
        SettingsBottomSheet(
            preferences = preferences,
            onLanguageChange = viewModel::setLanguageMode,
            onSpeechRateChange = viewModel::setSpeechRate,
            onAudioVolumeChange = viewModel::setAudioVolume,
            onShowZhuyinChange = viewModel::setShowZhuyinRuby,
            onShowHanVietChange = viewModel::setShowHanViet,
            onGridStyleChange = viewModel::setGridStyle,
            onDismiss = { showSettingsSheet = false }
        )
    }
}
