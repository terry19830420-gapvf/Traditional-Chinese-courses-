package com.example

import com.example.viewmodel.NavHistoryEntry
import com.example.viewmodel.NavHistoryTracker
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class NavHistoryTrackerTest {

    @Test
    fun labelForFormatsExactDestinationContext() {
        assertEquals("Trang chủ", NavHistoryTracker.labelFor("home", 0, 1, 1, 1))
        assertEquals("Chú Âm", NavHistoryTracker.labelFor("zhuyin", 0, 1, 1, 1))
        assertEquals("Bộ thủ · Bài 7", NavHistoryTracker.labelFor("radicals", 0, 1, 1, 7))
        assertEquals("Lớp 3 · Bài 4", NavHistoryTracker.labelFor("grades", 0, 3, 4, 1))
        assertEquals("Hội thoại", NavHistoryTracker.labelFor("dialogues", 0, 1, 1, 1))
        assertEquals("Bút thuận", NavHistoryTracker.labelFor("practice", 0, 1, 1, 1))
        assertEquals("Kiểm tra", NavHistoryTracker.labelFor("practice", 1, 1, 1, 1))
    }

    @Test
    fun pushAndPopPreservesExactLessonAfterStrokeAndQuizJumps() {
        val stack = mutableListOf<NavHistoryEntry>()
        val grade3Lesson4 = NavHistoryEntry(
            route = "grades",
            grade = 3,
            lessonNumber = 4,
            label = "Lớp 3 · Bài 4"
        )
        val strokeLab = NavHistoryEntry(
            route = "practice",
            practiceTabIndex = 0,
            grade = 3,
            lessonNumber = 4,
            label = "Bút thuận"
        )
        val radicalsLesson5 = NavHistoryEntry(
            route = "radicals",
            radicalLessonNumber = 5,
            label = "Bộ thủ · Bài 5"
        )

        NavHistoryTracker.pushIfChanged(stack, grade3Lesson4, targetRoute = "practice", targetPracticeTabIndex = 0)
        // Same route & same tab must not push duplicate
        NavHistoryTracker.pushIfChanged(stack, strokeLab, targetRoute = "practice", targetPracticeTabIndex = 0)
        // Switching Stroke Lab -> Quiz tab MUST push Stroke Lab
        NavHistoryTracker.pushIfChanged(stack, strokeLab, targetRoute = "practice", targetPracticeTabIndex = 1)
        // Jumping from Radicals -> Dialogues MUST push Radicals Lesson 5
        NavHistoryTracker.pushIfChanged(stack, radicalsLesson5, targetRoute = "dialogues")

        assertEquals(3, stack.size)
        assertEquals(radicalsLesson5, NavHistoryTracker.popPrevious(stack))
        assertEquals(strokeLab, NavHistoryTracker.popPrevious(stack))
        val restoredGrade = NavHistoryTracker.popPrevious(stack)
        assertEquals("grades", restoredGrade?.route)
        assertEquals(3, restoredGrade?.grade)
        assertEquals(4, restoredGrade?.lessonNumber)
        assertNull(NavHistoryTracker.popPrevious(stack))
    }

    @Test
    fun historyStackCapsAtMaxSize() {
        val stack = mutableListOf<NavHistoryEntry>()
        for (i in 1..40) {
            val entry = NavHistoryEntry(
                route = if (i % 2 == 0) "grades" else "radicals",
                grade = (i % 6) + 1,
                lessonNumber = (i % 10) + 1,
                radicalLessonNumber = (i % 10) + 1,
                label = "Step $i"
            )
            NavHistoryTracker.pushIfChanged(
                stack = stack,
                current = entry,
                targetRoute = if (i % 2 == 0) "radicals" else "grades"
            )
        }
        assertEquals(NavHistoryTracker.MAX_HISTORY_SIZE, stack.size)
        assertEquals("Step 40", stack.last().label)
    }
}
