package com.example.whatsfordinner

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

// ------------------------- HOME SCREEN -------------------------
/**
 * Displays the list of all recipes stored in the ViewModel.
 * Users can tap on a recipe card to view its details.
 *
 * Concepts:
 * - LazyColumn
 * - Scaffold + TopAppBar
 * - Material 3 Card styling
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: RecipeViewModel, onSelect: (Int) -> Unit) {
    Scaffold(
        topBar = {
            // Material 3 TopAppBar for consistent header
            TopAppBar(
                title = { Text("What's for Dinner?", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        // Show placeholder text if no recipes exist
        if (viewModel.recipes.isEmpty()) {
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text("No recipes yet. Add one!", color = Color.Gray)
            }
        } else {
            // LazyColumn to display a scrollable list of recipes
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Each recipe is displayed as a clickable Card
                items(viewModel.recipes) { recipe ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onSelect(recipe.id) },
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(Modifier.padding(16.dp)) {
                            Text(
                                recipe.title,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Text(
                                text = "Tap to view recipe details",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color.Gray
                            )
                        }
                    }
                }
            }
        }
    }
}

// ------------------------- ADD SCREEN -------------------------
/**
 * Screen for adding a new recipe.
 * Users enter title, ingredients, and steps using TextFields.
 *
 * Concepts used:
 * - remember { mutableStateOf() }
 * - Scaffold + OutlinedTextField
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRecipeScreen(onAdd: (String, String, String) -> Unit) {
    // Local state for form input
    var title by remember { mutableStateOf("") }
    var ing by remember { mutableStateOf("") }
    var steps by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Recipe") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Recipe Title input
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Recipe Title") },
                modifier = Modifier.fillMaxWidth()
            )
            // Ingredients input
            OutlinedTextField(
                value = ing,
                onValueChange = { ing = it },
                label = { Text("Ingredients") },
                modifier = Modifier.fillMaxWidth()
            )
            // Steps input
            OutlinedTextField(
                value = steps,
                onValueChange = { steps = it },
                label = { Text("Steps") },
                modifier = Modifier.fillMaxWidth()
            )
            // Submit button
            Button(
                onClick = { onAdd(title, ing, steps) },
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(top = 8.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
                Spacer(Modifier.width(4.dp))
                Text("Add Recipe")
            }
        }
    }
}

// ------------------------- DETAIL SCREEN -------------------------
/**
 * Displays the full recipe details.
 * Shows ingredients and steps for the selected recipe.
 *
 * Concepts used:
 * - Passing route arguments
 * - Text styling and layout
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(recipe: Recipe) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(recipe.title) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            // Ingredients Section
            Text(
                text = "Ingredients",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
            Text(recipe.ingredients, Modifier.padding(bottom = 16.dp))

            // Steps Section
            Text(
                text = "Steps",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )
            Text(recipe.steps, textAlign = TextAlign.Start)
        }
    }
}

// ------------------------- SETTINGS SCREEN -------------------------
/**
 * Placeholder Settings screen.
 * Demonstrates consistent Scaffold + TopAppBar usage across all screens.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { padding ->
        Column(
            Modifier
                .padding(padding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(Icons.Default.Settings, contentDescription = null, tint = Color.Gray)
            Text("Settings Placeholder", color = Color.Gray)
        }
    }
}
