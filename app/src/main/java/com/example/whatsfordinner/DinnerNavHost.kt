package com.example.whatsfordinner


import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.compose.ui.Modifier

/**
 * NavHost defines the navigation graph for the app.
 *
 *  concepts:
 * - NavHostController & NavHost
 * - composable() destinations with routes
 * - route arguments (detail/{id})
 * - popUpTo() and launchSingleTop for stack control
 */
@Composable
fun DinnerNavHost(
    navController: NavHostController,
    viewModel: RecipeViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Routes.Home.route,
        modifier = modifier
    ) {
        // ----------------------------
        // HOME SCREEN
        composable(Routes.Home.route) {
            // Navigate to DetailScreen with recipe ID as argument
            HomeScreen(viewModel) { id ->
                navController.navigate(Routes.Detail.createRoute(id))
            }
        }
        // ----------------------------
        // ADD SCREEN
        composable(Routes.Add.route) {
            AddRecipeScreen(onAdd = { title, ingredients, steps ->
                // Add the new recipe to ViewModel
                viewModel.addRecipe(title, ingredients, steps)
                // Navigate back to Home after adding recipe
                navController.navigate(Routes.Home.route) {
                    popUpTo(Routes.Home.route) { inclusive = false }
                    launchSingleTop = true
                }
            })
        }
        // ----------------------------
        // DETAIL SCREEN
        composable(
            route = Routes.Detail.route,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            val recipe = viewModel.recipes.find { it.id == id }
            recipe?.let { DetailScreen(it) }
        }
        // ----------------------------
        // SETTINGS SCREEN
        composable(Routes.Settings.route) {
            SettingsScreen()
        }
    }
}
