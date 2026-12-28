package com.example.a207542_limingsong_norizal_project1.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.a207542_limingsong_norizal_project1.data.HealthFactors
import com.example.a207542_limingsong_norizal_project1.navigation.Routes
import com.example.a207542_limingsong_norizal_project1.ui.HealthViewModel
import com.example.a207542_limingsong_norizal_project1.ui.components.ExpandableInfoCard
import com.example.a207542_limingsong_norizal_project1.ui.components.GoalProgressBar
import com.example.a207542_limingsong_norizal_project1.ui.components.ScreenFooter
import com.example.a207542_limingsong_norizal_project1.ui.components.ScreenHeader
import com.example.a207542_limingsong_norizal_project1.ui.components.StatRow
import com.example.a207542_limingsong_norizal_project1.ui.theme.A207542_LIMINGSONG_NORIZAL_Project1Theme

/**
 * SCREEN 3 - Calculation / processing.
 *
 * Turns the activity list into weekly totals, goal progress and a breakdown by
 * activity type.
 */
@Composable
fun ImpactScreen(
    viewModel: HealthViewModel,
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val typeTotals = viewModel.typeTotals
    var formulaExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ScreenHeader(
            screenLabel = "Screen 3/5",
            title = "Progress Report",
            subtitle = "Calculated from the shared ViewModel"
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Totals",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                StatRow(label = "Steps", value = "${viewModel.totalSteps}")
                StatRow(
                    label = "Distance",
                    value = "${"%.2f".format(viewModel.totalDistanceKm)} km"
                )
                StatRow(label = "Calories", value = "${viewModel.totalCalories} kcal")
                StatRow(label = "Active minutes", value = "${viewModel.totalMinutes} min")
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Weekly goals",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                GoalProgressBar(progress = viewModel.stepGoalProgress)
                Text(
                    text = "${viewModel.totalSteps} / " +
                        "${HealthFactors.WEEKLY_STEP_GOAL} steps " +
                        "(${(viewModel.stepGoalProgress * 100).toInt()}%)",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp
                )
                GoalProgressBar(progress = viewModel.minutesGoalProgress)
                Text(
                    text = "${viewModel.totalMinutes} / " +
                        "${HealthFactors.WEEKLY_MINUTES_GOAL} active minutes " +
                        "(${(viewModel.minutesGoalProgress * 100).toInt()}%)",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 13.sp
                )
                Text(
                    text = if (viewModel.stepGoalProgress >= 1f &&
                        viewModel.minutesGoalProgress >= 1f
                    ) {
                        "Both weekly goals reached — great job!"
                    } else {
                        "Keep adding activities to reach both weekly goals."
                    },
                    color = MaterialTheme.colorScheme.primary,
                    fontSize = 12.sp
                )
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "By activity",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                if (typeTotals.isEmpty()) {
                    Text(
                        text = "No activities yet — add one to see the breakdown.",
                        color = MaterialTheme.colorScheme.outline,
                        fontSize = 13.sp
                    )
                } else {
                    typeTotals.forEach { (type, minutes) ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = type,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 14.sp
                            )
                            Text(
                                text = "$minutes min",
                                color = MaterialTheme.colorScheme.onSurface,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        ExpandableInfoCard(
            title = "How we calculate",
            expanded = formulaExpanded,
            onToggle = { formulaExpanded = !formulaExpanded }
        ) {
            Text(
                text = "Calories = steps × 0.04 + minutes × 3",
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 13.sp
            )
            Text(
                text = "Distance = steps × 0.7 m",
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 13.sp
            )
            Text(
                text = "Weekly goals: 70,000 steps and 150 active minutes (WHO).",
                color = MaterialTheme.colorScheme.onSurface,
                fontSize = 13.sp
            )
            Text(
                text = "Factors are rough averages used for this demo.",
                color = MaterialTheme.colorScheme.outline,
                fontSize = 12.sp
            )
        }

        OutlinedButton(
            onClick = {
                if (!navController.popBackStack()) {
                    navController.navigate(Routes.HOME)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Back to Home")
        }

        ScreenFooter(text = "Screen 3 of 5 · Progress Report")
    }
}

@Preview(showBackground = true)
@Composable
fun ImpactScreenPreview() {
    val viewModel = HealthViewModel()
    viewModel.addEntry("Walking", 5000, 40, "22 Nov 2026", "")
    viewModel.addEntry("Running", 6000, 35, "22 Nov 2026", "")
    A207542_LIMINGSONG_NORIZAL_Project1Theme {
        ImpactScreen(viewModel = viewModel, navController = rememberNavController())
    }
}
