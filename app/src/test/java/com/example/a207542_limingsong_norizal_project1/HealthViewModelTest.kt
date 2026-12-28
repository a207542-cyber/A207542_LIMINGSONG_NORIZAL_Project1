package com.example.a207542_limingsong_norizal_project1

import com.example.a207542_limingsong_norizal_project1.ui.HealthViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/**
 * JVM unit tests for the Project 1 ViewModel.
 * They cover adding activities, the derived totals and deletion.
 */
class HealthViewModelTest {

    @Test
    fun addEntry_appearsInTheList() {
        val viewModel = HealthViewModel()

        val id = viewModel.addEntry(
            type = "Walking",
            steps = 5000,
            minutes = 40,
            date = "22 Nov 2026",
            note = "Morning walk"
        )

        assertEquals(1, viewModel.entries.size)
        assertEquals("Walking", viewModel.entries.first().type)
        assertEquals(5000, viewModel.entries.first().steps)
        assertEquals(40, viewModel.entries.first().minutes)
        assertEquals(id, viewModel.entries.first().id)
    }

    @Test
    fun calories_areCalculatedFromStepsAndMinutes() {
        val viewModel = HealthViewModel()

        viewModel.addEntry("Walking", 5000, 40, "22 Nov 2026", "")

        // 5000 * 0.04 + 40 * 3 = 200 + 120 = 320
        assertEquals(320, viewModel.entries.first().calories)
    }

    @Test
    fun totals_areCalculatedFromAllEntries() {
        val viewModel = HealthViewModel()
        viewModel.addEntry("Walking", 5000, 40, "22 Nov 2026", "")
        viewModel.addEntry("Running", 6000, 35, "22 Nov 2026", "")

        assertEquals(11000, viewModel.totalSteps)
        assertEquals(75, viewModel.totalMinutes)
        assertEquals(7.7, viewModel.totalDistanceKm, 0.0001)
    }

    @Test
    fun goalProgress_isClampedTo100Percent() {
        val viewModel = HealthViewModel()
        viewModel.addEntry("Walking", 100000, 200, "22 Nov 2026", "")

        assertEquals(1.0f, viewModel.stepGoalProgress, 0.0001f)
        assertEquals(1.0f, viewModel.minutesGoalProgress, 0.0001f)
    }

    @Test
    fun deleteEntry_removesOnlyThatActivity() {
        val viewModel = HealthViewModel()
        val first = viewModel.addEntry("Walking", 5000, 40, "22 Nov 2026", "")
        viewModel.addEntry("Running", 6000, 35, "22 Nov 2026", "")

        viewModel.deleteEntry(first)

        assertEquals(1, viewModel.entries.size)
        assertEquals("Running", viewModel.entries.first().type)
        assertNull(viewModel.entryById(first))
    }

    @Test
    fun typeTotals_onlyContainUsedTypes() {
        val viewModel = HealthViewModel()
        viewModel.addEntry("Walking", 5000, 40, "22 Nov 2026", "")
        viewModel.addEntry("Running", 6000, 35, "22 Nov 2026", "")

        val totals = viewModel.typeTotals.toMap()

        assertEquals(40, totals["Walking"])
        assertEquals(35, totals["Running"])
        assertEquals(null, totals["Cycling"])
    }
}
