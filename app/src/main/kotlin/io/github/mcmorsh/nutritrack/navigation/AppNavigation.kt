package io.github.mcmorsh.nutritrack.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import io.github.mcmorsh.nutritrack.NutriTrackApplication
import io.github.mcmorsh.nutritrack.ui.add.AddScreen
import io.github.mcmorsh.nutritrack.ui.home.HomeScreen
import io.github.mcmorsh.nutritrack.ui.profile.ProfileScreen
import io.github.mcmorsh.nutritrack.ui.progress.ProgressScreen
import io.github.mcmorsh.nutritrack.ui.viewmodel.SupplementViewModel
import io.github.mcmorsh.nutritrack.ui.viewmodel.SupplementViewModelFactory


@Composable
fun AppNavigation(navController: NavHostController, innerPadding: PaddingValues) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = Modifier.padding(innerPadding)
    ) {
        composable(Screen.Home.route) {
            val context = LocalContext.current
            val application = context.applicationContext as NutriTrackApplication

            val viewModel: SupplementViewModel = viewModel(
                factory = SupplementViewModelFactory(application.supplementRepository)
            )

            val supplements by viewModel.supplements.collectAsState()

            HomeScreen(
                supplements = supplements,
                onAddClick = {
                    navController.navigate(Screen.Add.route)
                },
                onProfileClick = {
                    navController.navigate(Screen.Profile.route)
                }
            )
        }
        composable(Screen.Add.route) {
            val context = LocalContext.current
            val application = context.applicationContext as NutriTrackApplication
            val viewModel: SupplementViewModel = viewModel(
                factory = SupplementViewModelFactory(application.supplementRepository)
            )

            AddScreen(onSave = viewModel::addSupplement)
        }
        composable(Screen.Progress.route) { ProgressScreen() }
        composable(Screen.Profile.route) { ProfileScreen() }
    }
}
