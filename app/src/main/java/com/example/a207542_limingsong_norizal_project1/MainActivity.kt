package com.example.a207542_limingsong_norizal_project1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a207542_limingsong_norizal_project1.navigation.Routes
import com.example.a207542_limingsong_norizal_project1.ui.HealthViewModel
import com.example.a207542_limingsong_norizal_project1.ui.screens.AddEntryScreen
import com.example.a207542_limingsong_norizal_project1.ui.screens.EntriesScreen
import com.example.a207542_limingsong_norizal_project1.ui.screens.EntryDetailScreen
import com.example.a207542_limingsong_norizal_project1.ui.screens.HomeScreen
import com.example.a207542_limingsong_norizal_project1.ui.screens.ImpactScreen
import com.example.a207542_limingsong_norizal_project1.ui.theme.A207542_LIMINGSONG_NORIZAL_Project1Theme

/**
 * Project 1 - FitTrack, a five-screen SDG 3 application.
 *
 * One HealthViewModel is created once here, so all five screens share the same
 * list of activities.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            A207542_LIMINGSONG_NORIZAL_Project1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    FitApp()
                }
            }
        }
    }
}

@Composable
fun FitApp(fitViewModel: HealthViewModel = viewModel()) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        // Screen 1 - dashboard
        composable(Routes.HOME) {
            HomeScreen(viewModel = fitViewModel, navController = navController)
        }

        // Screen 2 - form input
        composable(Routes.ADD) {
            AddEntryScreen(viewModel = fitViewModel, navController = navController)
        }

        // Screen 3 - calculation / processing
        composable(Routes.IMPACT) {
            ImpactScreen(viewModel = fitViewModel, navController = navController)
        }

        // Screen 4 - item detail, receives one route argument
        composable(
            route = Routes.DETAIL,
            arguments = listOf(
                navArgument(Routes.ENTRY_ID) { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val entryId = backStackEntry.arguments?.getLong(Routes.ENTRY_ID) ?: 0L
            EntryDetailScreen(
                entryId = entryId,
                viewModel = fitViewModel,
                navController = navController
            )
        }

        // Screen 5 - summary list
        composable(Routes.ENTRIES) {
            EntriesScreen(viewModel = fitViewModel, navController = navController)
        }
    }
}
