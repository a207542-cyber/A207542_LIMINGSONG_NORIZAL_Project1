package com.example.a207542_limingsong_norizal_project1.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.a207542_limingsong_norizal_project1.navigation.Routes
import com.example.a207542_limingsong_norizal_project1.ui.HealthViewModel
import com.example.a207542_limingsong_norizal_project1.ui.components.ScreenFooter
import com.example.a207542_limingsong_norizal_project1.ui.components.ScreenHeader
import com.example.a207542_limingsong_norizal_project1.ui.components.StatRow
import com.example.a207542_limingsong_norizal_project1.ui.theme.A207542_LIMINGSONG_NORIZAL_Project1Theme

/**
 * SCREEN 4 - Item detail.
 *
 * Reached with "entry/{entryId}". The id is read in MainActivity and the entry
 * is fetched from the shared ViewModel.
 */
@Composable
fun EntryDetailScreen(
    entryId: Long,
    viewModel: HealthViewModel,
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val entry = viewModel.entryById(entryId)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ScreenHeader(
            screenLabel = "Screen 4/5",
            title = "Activity Details",
            subtitle = "Route argument: entryId = $entryId"
        )

        if (entry == null) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Activity not found",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "This record was deleted, so there is nothing to show.",
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 13.sp
                    )
                }
            }
        } else {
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
                        text = entry.type,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    StatRow(label = "Steps", value = "${entry.steps}")
                    StatRow(
                        label = "Distance",
                        value = "${"%.2f".format(entry.distanceKm)} km"
                    )
                    StatRow(label = "Active minutes", value = "${entry.minutes} min")
                    StatRow(label = "Calories", value = "${entry.calories} kcal")
                    StatRow(label = "Date", value = entry.date)
                    StatRow(label = "Note", value = entry.note.ifBlank { "—" })
                }
            }

            Button(
                onClick = {
                    viewModel.deleteEntry(entry.id)
                    navController.popBackStack()
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error,
                    contentColor = MaterialTheme.colorScheme.onError
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Delete this activity")
            }
        }

        OutlinedButton(
            onClick = {
                if (!navController.popBackStack()) {
                    navController.navigate(Routes.ENTRIES)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Back to History")
        }

        ScreenFooter(text = "Screen 4 of 5 · Activity Details")
    }
}

@Preview(showBackground = true)
@Composable
fun EntryDetailScreenPreview() {
    val viewModel = HealthViewModel()
    viewModel.addEntry("Walking", 5000, 40, "22 Nov 2026", "Morning walk")
    A207542_LIMINGSONG_NORIZAL_Project1Theme {
        EntryDetailScreen(
            entryId = 1L,
            viewModel = viewModel,
            navController = rememberNavController()
        )
    }
}
