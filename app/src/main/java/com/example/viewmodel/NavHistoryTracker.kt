package com.example.viewmodel

import androidx.compose.runtime.Immutable

@Immutable
data class NavHistoryEntry(
    val route: String,
    val practiceTabIndex: Int = 0,
    val grade: Int = 1,
    val lessonNumber: Int = 1,
    val radicalLessonNumber: Int = 1,
    val dialogueId: String = "dlg_bubble_tea",
    val label: String
)

/**
 * Lightweight universal navigation history stack so learners can always return
 * directly to their previous exact course, lesson, radical lesson, or tool
 * (e.g. after opening Stroke Lab or Quiz) without going back through Home.
 */
object NavHistoryTracker {
    const val MAX_HISTORY_SIZE = 30

    fun labelFor(
        route: String,
        practiceTabIndex: Int,
        grade: Int,
        lessonNumber: Int,
        radicalLessonNumber: Int
    ): String = when (route) {
        "home" -> "Trang chủ"
        "zhuyin" -> "Chú Âm"
        "radicals" -> "Bộ thủ · Bài $radicalLessonNumber"
        "grades" -> "Lớp $grade · Bài $lessonNumber"
        "dialogues" -> "Hội thoại"
        "practice" -> if (practiceTabIndex == 0) "Bút thuận" else "Kiểm tra"
        else -> "Trang chủ"
    }

    fun pushIfChanged(
        stack: MutableList<NavHistoryEntry>,
        current: NavHistoryEntry,
        targetRoute: String,
        targetPracticeTabIndex: Int = current.practiceTabIndex
    ) {
        if (current.route == targetRoute &&
            (targetRoute != "practice" || current.practiceTabIndex == targetPracticeTabIndex)
        ) {
            return
        }
        if (stack.lastOrNull() == current) return
        stack.add(current)
        if (stack.size > MAX_HISTORY_SIZE) {
            stack.removeAt(0)
        }
    }

    fun popPrevious(stack: MutableList<NavHistoryEntry>): NavHistoryEntry? {
        if (stack.isEmpty()) return null
        return stack.removeAt(stack.lastIndex)
    }
}
