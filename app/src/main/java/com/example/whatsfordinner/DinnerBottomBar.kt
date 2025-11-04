package com.example.whatsfordinner

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState

/**
 * Bottom navigation bar for the "What's for Dinner" app.
 *
 * concepts:
 * - BottomNavigation & NavigationBarItem
 * - currentBackStackEntryAsState() for dynamic highlighting
 * - popBackStack() to reset to Home screen
 * - popUpTo(), launchSingleTop, restoreState for tab navigation
 */

@Composable
fun DinnerBottomBar(nav: NavHostController) {
    // Define all tabs (Home, Add, Settings)
    val items = listOf(Routes.Home, Routes.Add, Routes.Settings)

    // Track the current route for highlight state
    val currentBackStack by nav.currentBackStackEntryAsState()
    val currentDestination = currentBackStack?.destination

    NavigationBar {
        items.forEach { screen ->
            // Determine if this tab is currently selected
            val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true

            NavigationBarItem(
                selected = selected,
                onClick = {
                    if (screen == Routes.Home) {
                        // Always go back to the Home list
                        // Pops everything above Home in the back stack
                        nav.popBackStack(Routes.Home.route, inclusive = false)
                    } else {
                        // Normal navigation for Add/Settings
                        nav.navigate(screen.route) {
                            popUpTo(nav.graph.startDestinationId) {
                                saveState = true
                            }
                            launchSingleTop = true   // avoid duplicate destinations
                            restoreState = true      // preserve previous state
                        }
                    }
                },
                icon = { Icon(Icons.Default.Menu, contentDescription = null) },
                label = {
                    Text(
                        screen.route.substringBefore("/")
                            .replaceFirstChar { it.uppercase() }
                    )
                }
            )
        }
    }
}
