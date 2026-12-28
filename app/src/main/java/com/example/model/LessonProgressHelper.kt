package com.example.model

enum class LessonQuizStatus {
    NOT_ATTEMPTED,
    ATTEMPTED_BELOW_100,
    PASSED_100
}

data class LessonCoord(
    val grade: Int,
    val lessonNumber: Int
) {
    val lessonId: String get() = "g${grade}_l$lessonNumber"
    val labelZh: String get() = "${grade}年級 第${lessonNumber}課"
    val labelVi: String get() = "Lớp $grade · Bài $lessonNumber"
    val shortLabel: String get() = "L$grade·B$lessonNumber"
}

data class LearningProgressSummary(
    val studiedCount: Int,
    val attemptedBelow100Count: Int,
    val passedCount: Int,
    val latestStudied: LessonCoord?,
    val latestPassed: LessonCoord?
)

object LessonProgressHelper {
    const val TOTAL_LESSONS = 60
    const val PASS_SCORE_PERCENT = 100

    private val LESSON_ID_REGEX = Regex("^g([1-6])_l([1-9]|10)$")

    fun quizStatus(bestScore: Int?): LessonQuizStatus = when {
        bestScore == null -> LessonQuizStatus.NOT_ATTEMPTED
        bestScore >= PASS_SCORE_PERCENT -> LessonQuizStatus.PASSED_100
        else -> LessonQuizStatus.ATTEMPTED_BELOW_100
    }

    fun parseLessonId(lessonId: String?): LessonCoord? {
        if (lessonId.isNullOrBlank()) return null
        val match = LESSON_ID_REGEX.matchEntire(lessonId.trim()) ?: return null
        val grade = match.groupValues[1].toIntOrNull() ?: return null
        val lesson = match.groupValues[2].toIntOrNull() ?: return null
        return LessonCoord(grade = grade, lessonNumber = lesson)
    }

    fun computeSummary(
        studiedLessonIds: Set<String>,
        quizBestScores: Map<String, Int>,
        lastStudiedLessonId: String
    ): LearningProgressSummary {
        val validStudied = studiedLessonIds.mapNotNull(::parseLessonId).toSet()
        val validScores = quizBestScores.entries
            .mapNotNull { (id, score) -> parseLessonId(id)?.let { it to score } }
            .toMap()

        val passedCoords = validScores.filterValues { it >= PASS_SCORE_PERCENT }.keys
        val below100Coords = validScores.filterValues { it < PASS_SCORE_PERCENT }.keys

        val comparator = compareBy<LessonCoord>({ it.grade }, { it.lessonNumber })
        val latestStudied = validStudied.maxWithOrNull(comparator)
            ?: if (validStudied.isNotEmpty()) parseLessonId(lastStudiedLessonId) else null
        val latestPassed = passedCoords.maxWithOrNull(comparator)

        return LearningProgressSummary(
            studiedCount = validStudied.size,
            attemptedBelow100Count = below100Coords.size,
            passedCount = passedCoords.size,
            latestStudied = latestStudied,
            latestPassed = latestPassed
        )
    }
}
