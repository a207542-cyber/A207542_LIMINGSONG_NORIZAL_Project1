package com.example.a207542_limingsong_norizal_project1.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.a207542_limingsong_norizal_project1.data.ActivityTypes
import com.example.a207542_limingsong_norizal_project1.navigation.Routes
import com.example.a207542_limingsong_norizal_project1.ui.HealthViewModel
import com.example.a207542_limingsong_norizal_project1.ui.components.ScreenFooter
import com.example.a207542_limingsong_norizal_project1.ui.components.ScreenHeader
import com.example.a207542_limingsong_norizal_project1.ui.theme.A207542_LIMINGSONG_NORIZAL_Project1Theme


@Composable
fun AddEntryScreen(
    viewModel: HealthViewModel,
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    var type by remember { mutableStateOf(ActivityTypes.ALL.first()) }
    var steps by remember { mutableStateOf("") }
    var minutes by remember { mutableStateOf("") }
    var date by remember { mutableStateOf(HealthViewModel.todayLabel()) }
    var note by remember { mutableStateOf("") }

    var typeMenuOpen by remember { mutableStateOf(false) }
    var showErrors by remember { mutableStateOf(false) }

    val stepsValue = steps.toIntOrNull()
    val minutesValue = minutes.toIntOrNull()
    val stepsError = showErrors && (stepsValue == null || stepsValue < 0)
    val minutesError = showErrors && (minutesValue == null || minutesValue <= 0)

    fun saveEntry() {
        showErrors = true
        if (stepsValue == null || stepsValue < 0) return
        if (minutesValue == null || minutesValue <= 0) return

        viewModel.addEntry(
            type = type,
            steps = stepsValue,
            minutes = minutesValue,
            date = date,
            note = note
        )
        navController.navigate(Routes.ENTRIES) {
            popUpTo(Routes.HOME)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        ScreenHeader(
            screenLabel = "Screen 2/5",
            title = "Add Activity",
            subtitle = "Record what you did today"
        )
        Box(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = { typeMenuOpen = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Activity: $type")
            }
            DropdownMenu(
                expanded = typeMenuOpen,
                onDismissRequest = { typeMenuOpen = false }
            ) {
                ActivityTypes.ALL.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option) },
                        onClick = {
                            type = option
                            typeMenuOpen = false
                        }
                    )
                }
            }
        }

        OutlinedTextField(
            value = steps,
            onValueChange = { steps = it },
            label = { Text("Steps") },
            placeholder = { Text("e.g. 5000") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            isError = stepsError,
            supportingText = {
                Text(if (stepsError) "Enter a whole number of 0 or more" else "How many steps?")
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = minutes,
            onValueChange = { minutes = it },
            label = { Text("Active minutes") },
            placeholder = { Text("e.g. 40") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            isError = minutesError,
            supportingText = {
                Text(if (minutesError) "Enter minutes greater than 0" else "How long did you exercise?")
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = date,
            onValueChange = { date = it },
            label = { Text("Date") },
            supportingText = { Text("Defaults to today, you can edit it") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = note,
            onValueChange = { note = it },
            label = { Text("Note (optional)") },
            placeholder = { Text("e.g. morning walk in the park") },
            minLines = 2,
            modifier = Modifier.fillMaxWidth()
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
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = "Why record it?",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "One step is about 0.04 kcal and 0.7 metres. " +
                        "The Progress screen uses your entries to show steps, " +
                        "distance, calories and active minutes.",
                    color = MaterialTheme.colorScheme.onSurface,
                    fontSize = 13.sp
                )
            }
        }

        Button(
            onClick = { saveEntry() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Save Activity")
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "Cancel")
            }
            OutlinedButton(
                onClick = {
                    type = ActivityTypes.ALL.first()
                    steps = ""
                    minutes = ""
                    date = HealthViewModel.todayLabel()
                    note = ""
                    showErrors = false
                },
                modifier = Modifier.weight(1f)
            ) {
                Text(text = "Clear")
            }
        }

        ScreenFooter(text = "Screen 2 of 5 · Add Activity")
    }
}

@Preview(showBackground = true)
@Composable
fun AddEntryScreenPreview() {
    A207542_LIMINGSONG_NORIZAL_Project1Theme {
        AddEntryScreen(viewModel = HealthViewModel(), navController = rememberNavController())
    }
}
