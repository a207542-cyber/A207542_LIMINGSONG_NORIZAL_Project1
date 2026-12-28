package com.example.a207542_limingsong_norizal_project1.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.a207542_limingsong_norizal_project1.R
import com.example.a207542_limingsong_norizal_project1.data.HealthFactors
import com.example.a207542_limingsong_norizal_project1.navigation.Routes
import com.example.a207542_limingsong_norizal_project1.ui.HealthViewModel
import com.example.a207542_limingsong_norizal_project1.ui.components.EntryCard
import com.example.a207542_limingsong_norizal_project1.ui.components.GoalProgressBar
import com.example.a207542_limingsong_norizal_project1.ui.components.ScreenFooter
import com.example.a207542_limingsong_norizal_project1.ui.components.ScreenHeader
import com.example.a207542_limingsong_norizal_project1.ui.components.StatRow
import com.example.a207542_limingsong_norizal_project1.ui.theme.A207542_LIMINGSONG_NORIZAL_Project1Theme

/**
 * SCREEN 1 - Home menu.
 *
 * SDG 3 message, totals from the shared ViewModel, weekly goal progress and
 * buttons to the other four screens.
 */
@Composable
fun HomeScreen(
    viewModel: HealthViewModel,
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val entries = viewModel.entries
    val recentEntries = entries.takeLast(3).reversed()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "A207542_LIMINGSONG_NORIZAL_Project1",
            color = MaterialTheme.colorScheme.outline,
            fontSize = 10.sp
        )

        ScreenHeader(
            screenLabel = "Screen 1/5",
            title = "FitTrack",
            subtitle = "SDG 3 · Good health and well-being"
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
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.award_icon),
                        contentDescription = "SDG 3 badge",
                        modifier = Modifier.size(44.dp),
                        contentScale = ContentScale.Fit
                    )
                    Text(
                        text = "Reduce non-communicable diseases",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.weight(1f)
                    )
                }
                Text(
                    text = "Many people do not reach 150 active minutes a week. " +
                        "FitTrack logs your activity and turns it into steps, distance, " +
                        "calories and active minutes.",
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 13.sp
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
                    text = "This week",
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
                GoalProgressBar(progress = viewModel.stepGoalProgress)
                Text(
                    text = "${viewModel.totalSteps} of " +
                        "${HealthFactors.WEEKLY_STEP_GOAL} steps " +
                        "(${(viewModel.stepGoalProgress * 100).toInt()}%)",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 12.sp
                )
            }
        }

        Button(
            onClick = { navController.navigate(Routes.ADD) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Add Activity")
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = { navController.navigate(Routes.ENTRIES) },
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "History")
            }
            OutlinedButton(
                onClick = { navController.navigate(Routes.IMPACT) },
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "Progress")
            }
        }

        if (recentEntries.isEmpty()) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "No activities yet",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Tap Add Activity to record the first one.",
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 13.sp
                    )
                }
            }
        } else {
            Text(
                text = "Recent activities",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            recentEntries.forEach { entry ->
                EntryCard(
                    entry = entry,
                    onClick = { navController.navigate(Routes.detail(entry.id)) }
                )
            }
            TextButton(
                onClick = { navController.navigate(Routes.ENTRIES) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "View full history")
            }
        }

        ScreenFooter(text = "Screen 1 of 5 · Home · ${entries.size} activities")
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    A207542_LIMINGSONG_NORIZAL_Project1Theme {
        HomeScreen(viewModel = HealthViewModel(), navController = rememberNavController())
    }
}
