package com.example.whatsfordinner

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
/**
 * ViewModel that holds all recipes and handles data logic.
 *
 * Demonstrates:
 * - State management in ViewModel
 * - mutableStateListOf() for reactive UI updates
 * - in-memory persistence across configuration changes
 */

class RecipeViewModel : ViewModel() {
    // Mutable state list that Compose observes automatically
    private val _recipes = mutableStateListOf(
        Recipe(1, "Spaghetti", "Pasta, Tomato Sauce", "Boil pasta, add sauce"),
        Recipe(2, "Pancakes", "Flour, Milk, Eggs", "Mix, fry, serve")
    )
    // Expose as immutable list for UI
    val recipes: List<Recipe> = _recipes
    // Used to assign unique IDs to new recipes
    private var nextId = 3

    /**
     * Adds a new recipe to the list.
     * Automatically updates any composables observing this list.
     */
    fun addRecipe(title: String, ingredients: String, steps: String) {
        _recipes.add(Recipe(nextId++, title, ingredients, steps))
    }
}