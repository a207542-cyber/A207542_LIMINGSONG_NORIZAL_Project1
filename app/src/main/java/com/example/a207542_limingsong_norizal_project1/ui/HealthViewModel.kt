package com.example.a207542_limingsong_norizal_project1.ui

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.a207542_limingsong_norizal_project1.data.ActivityEntry
import com.example.a207542_limingsong_norizal_project1.data.ActivityTypes
import com.example.a207542_limingsong_norizal_project1.data.HealthFactors
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Project 1 - the ONE ViewModel that owns all application data.
 *
 * `entries` is a `mutableStateOf` list, so Compose recomposes every screen that
 * reads it. No database is used: the Project 1 brief requires ViewModel state
 * only (Room / Firebase are forbidden).
 *
 * All totals are derived from the same list, so Home, Progress, History and
 * Detail always show consistent numbers.
 */
class HealthViewModel : ViewModel() {

    var entries by mutableStateOf<List<ActivityEntry>>(emptyList())
        private set

    private var nextId = 1L

    /** Adds one activity and returns its new id. */
    fun addEntry(
        type: String,
        steps: Int,
        minutes: Int,
        date: String,
        note: String
    ): Long {
        val safeSteps = steps.coerceAtLeast(0)
        val safeMinutes = minutes.coerceAtLeast(0)
        val calories = (safeSteps * HealthFactors.CALORIES_PER_STEP +
            safeMinutes * HealthFactors.MINUTES_CALORIES).toInt()

        val entry = ActivityEntry(
            id = nextId++,
            type = type,
            steps = safeSteps,
            minutes = safeMinutes,
            calories = calories,
            date = date.trim(),
            note = note.trim()
        )
        entries = entries + entry
        return entry.id
    }

    fun deleteEntry(id: Long) {
        entries = entries.filterNot { it.id == id }
    }

    fun entryById(id: Long): ActivityEntry? = entries.firstOrNull { it.id == id }

    /** Totals shown on Home and Progress. */
    val totalSteps: Int
        get() = entries.sumOf { it.steps }

    val totalMinutes: Int
        get() = entries.sumOf { it.minutes }

    val totalCalories: Int
        get() = entries.sumOf { it.calories }

    val totalDistanceKm: Double
        get() = totalSteps * HealthFactors.METERS_PER_STEP / 1000.0

    /** 0..1 progress towards the weekly step goal. */
    val stepGoalProgress: Float
        get() = (totalSteps.toFloat() / HealthFactors.WEEKLY_STEP_GOAL).coerceIn(0f, 1f)

    /** 0..1 progress towards the weekly active-minutes goal. */
    val minutesGoalProgress: Float
        get() = (totalMinutes.toFloat() / HealthFactors.WEEKLY_MINUTES_GOAL).coerceIn(0f, 1f)

    /** Active minutes per activity type, only for types that have entries. */
    val typeTotals: List<Pair<String, Int>>
        get() = ActivityTypes.ALL
            .map { type -> type to entries.filter { it.type == type }.sumOf { it.minutes } }
            .filter { it.second > 0 }

    companion object {
        /** Default date shown on the Add form. */
        fun todayLabel(): String =
            SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date())
    }
}
