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
import com.example.a207542_limingsong_norizal_project1.ui.components.EntryCard
import com.example.a207542_limingsong_norizal_project1.ui.components.ScreenFooter
import com.example.a207542_limingsong_norizal_project1.ui.components.ScreenHeader
import com.example.a207542_limingsong_norizal_project1.ui.theme.A207542_LIMINGSONG_NORIZAL_Project1Theme

/**
 * SCREEN 5 - Summary list.
 *
 * Every activity added on screen 2 is shown here, newest first.
 */
@Composable
fun EntriesScreen(
    viewModel: HealthViewModel,
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    val entries = viewModel.entries.reversed()

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ScreenHeader(
            screenLabel = "Screen 5/5",
            title = "Activity History",
            subtitle = "Newest first"
        )

        Text(
            text = "${entries.size} activities · ${viewModel.totalSteps} steps",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontSize = 13.sp
        )

        if (entries.isEmpty()) {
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
                        text = "Nothing here yet",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Add your first activity and it will appear in this list.",
                        color = MaterialTheme.colorScheme.onSurface,
                        fontSize = 13.sp
                    )
                }
            }
        } else {
            entries.forEach { entry ->
                EntryCard(
                    entry = entry,
                    onClick = { navController.navigate(Routes.detail(entry.id)) }
                )
            }
        }

        Button(
            onClick = { navController.navigate(Routes.ADD) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Add Activity")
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

        ScreenFooter(text = "Screen 5 of 5 · Activity History")
    }
}

@Preview(showBackground = true)
@Composable
fun EntriesScreenPreview() {
    A207542_LIMINGSONG_NORIZAL_Project1Theme {
        EntriesScreen(viewModel = HealthViewModel(), navController = rememberNavController())
    }
}
