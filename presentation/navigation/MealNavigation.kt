package com.example.mealdbapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.mealdbapp.presentation.detailsScreen.DetailsScreen
import com.example.mealdbapp.presentation.detailsScreen.DetailsViewModel
import com.example.mealdbapp.presentation.favoritesScreen.FavoritesScreen
import com.example.mealdbapp.presentation.favoritesScreen.FavoritesViewModel
import com.example.mealdbapp.presentation.mainScreen.MainScreen
import com.example.mealdbapp.presentation.mainScreen.MainViewModel
import kotlinx.serialization.Serializable

@Composable
fun MealNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = MainScreenRoute
    ) {
        composable<MainScreenRoute> {
            val viewModel = viewModel<MainViewModel>()
            MainScreen(
                viewModel = viewModel,
                onMealClick = { mealId ->
                    navController.navigate(DetailsScreenRoute(mealId = mealId))
                },
                onSeeFavoritesClick = {
                    navController.navigate(FavoritesScreenRoute)
                }
            )
        }

        composable<DetailsScreenRoute> { backStackEntry ->
            val viewModel = viewModel<DetailsViewModel>()
            val route = backStackEntry.toRoute<DetailsScreenRoute>()
            DetailsScreen(
                viewModel = viewModel,
                mealId = route.mealId
            )
        }

        composable<FavoritesScreenRoute> {
            val viewModel = viewModel<FavoritesViewModel>()
            FavoritesScreen(viewModel = viewModel)
        }
    }
}

@Serializable
data object MainScreenRoute

@Serializable
data class DetailsScreenRoute(val mealId: String)

@Serializable
data object FavoritesScreenRoute