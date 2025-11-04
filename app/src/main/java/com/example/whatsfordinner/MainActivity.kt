package com.example.whatsfordinner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.example.whatsfordinner.ui.theme.WhatsForDinnerTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WhatsForDinnerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DinnerApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

/**
 * Root composable for the entire app.
 * Wraps NavHost + BottomBar inside a Scaffold.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DinnerApp( modifier: Modifier = Modifier) {
    // Controller to manage navigation
    val navController = rememberNavController()
    // ViewModel instance for data persistence
    val viewModel: RecipeViewModel = viewModel()

    // Scaffold provides BottomNavigation for global navigation
    Scaffold(
        modifier = modifier,
        bottomBar = { DinnerBottomBar(navController) }
    ) { innerPadding ->
        // NavHost for handling screen routes
        DinnerNavHost(
            navController = navController,
            viewModel = viewModel,
            modifier = Modifier.padding(innerPadding)
        )
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    WhatsForDinnerTheme {
        DinnerApp()
    }
}