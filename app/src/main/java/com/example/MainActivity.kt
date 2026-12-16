package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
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
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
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
import com.example.ui.screens.ZhuyinScreen
import com.example.ui.theme.HoaNguDaiTheme
import com.example.viewmodel.LearningViewModel

object AppRoutes {
    const val ROUTE_HOME = "home"
    const val ROUTE_ZHUYIN = "zhuyin"
    const val ROUTE_RADICALS = "radicals"
    const val ROUTE_GRADES = "grades"
    const val ROUTE_PRACTICE = "practice"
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

    var showSettingsSheet by remember { mutableStateOf(false) }
    var practiceTabIndex by rememberSaveable { mutableIntStateOf(0) } // 0 = Stroke Lab, 1 = Quiz

    val availableStrokeChars = remember(viewModel.zhuyinSymbols, radicals, allCharacters) {
        (viewModel.zhuyinSymbols.map { it.symbol } +
            radicals.map { it.radical } +
            allCharacters.map { it.char }).toSet()
    }

    fun navigateToTab(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun openInStrokeLab(glyph: String, title: String, zhuyin: String, ttsText: String) {
        viewModel.openInStrokeLab(glyph, title, zhuyin, ttsText)
        practiceTabIndex = 0
        navigateToTab(AppRoutes.ROUTE_PRACTICE)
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
                            isTaiwanTtsAvailable = isTaiwanTtsAvailable,
                            onOpenZhuyin = { navigateToTab(AppRoutes.ROUTE_ZHUYIN) },
                            onOpenRadicals = { navigateToTab(AppRoutes.ROUTE_RADICALS) },
                            onOpenGrade = { grade ->
                                viewModel.selectGrade(grade)
                                navigateToTab(AppRoutes.ROUTE_GRADES)
                            },
                            onOpenStrokeLab = {
                                practiceTabIndex = 0
                                navigateToTab(AppRoutes.ROUTE_PRACTICE)
                            },
                            onOpenQuiz = {
                                practiceTabIndex = 1
                                navigateToTab(AppRoutes.ROUTE_PRACTICE)
                            },
                            onOpenSettings = { showSettingsSheet = true }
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
                            onStopSpeaking = viewModel::stopSpeaking,
                            onOpenStrokeLab = ::openInStrokeLab,
                            onStartGradeQuiz = { grade ->
                                viewModel.startQuiz(grade, QuizMode.MEANING_MATCH)
                                practiceTabIndex = 1
                                navigateToTab(AppRoutes.ROUTE_PRACTICE)
                            }
                        )
                    }

                    composable(AppRoutes.ROUTE_PRACTICE) {
                        PracticeHubScreen(
                            activeTab = practiceTabIndex,
                            onSelectTab = { practiceTabIndex = it },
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
                            onSelectQuizOption = viewModel::submitQuizAnswer,
                            onNextQuizQuestion = viewModel::nextQuizQuestion
                        )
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
            onShowZhuyinChange = viewModel::setShowZhuyinRuby,
            onShowHanVietChange = viewModel::setShowHanViet,
            onGridStyleChange = viewModel::setGridStyle,
            onDismiss = { showSettingsSheet = false }
        )
    }
}
