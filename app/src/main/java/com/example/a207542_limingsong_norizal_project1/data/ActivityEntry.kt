package com.example.a207542_limingsong_norizal_project1.data

/**
 * Project 1 - one activity entry (e.g. "Walking, 5000 steps, 40 minutes").
 *
 * The ViewModel stores a list of these, and every screen reads that same list.
 */
data class ActivityEntry(
    val id: Long,
    val type: String,
    val steps: Int,
    val minutes: Int,
    val calories: Int,
    val date: String,
    val note: String = ""
) {
    /** 1 step is roughly 0.7 m. */
    val distanceKm: Double
        get() = steps * HealthFactors.METERS_PER_STEP / 1000.0
}

/** Activity types offered on the Add form. */
object ActivityTypes {
    val ALL = listOf("Walking", "Running", "Cycling", "Swimming")
}

/**
 * Rough health numbers used by the app (and shown on the Progress screen):
 *  - 1 step burns about 0.04 kcal
 *  - 1 minute of exercise adds about 3 kcal
 *  - 1 step is about 0.7 m
 *  - weekly goals: 70,000 steps and 150 active minutes (WHO recommendation:
 *    150 minutes of moderate activity per week)
 */
object HealthFactors {
    const val CALORIES_PER_STEP = 0.04
    const val METERS_PER_STEP = 0.7
    const val MINUTES_CALORIES = 3.0
    const val WEEKLY_STEP_GOAL = 70_000
    const val WEEKLY_MINUTES_GOAL = 150
}
