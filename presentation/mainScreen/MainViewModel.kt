package com.example.mealdbapp.presentation.mainScreen

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mealdbapp.data.local.FavoritesManager
import com.example.mealdbapp.data.remote.MealApiInstance
import com.example.mealdbapp.model.Category
import com.example.mealdbapp.model.Meal
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    var categories = mutableStateListOf<Category>()
        private set

    var meals = mutableStateListOf<Meal>()
        private set

    var selectedCategory = mutableStateOf<String?>(null)
        private set

    var searchResults = mutableStateListOf<Meal>()
        private set

    var isSearching = mutableStateOf(false)
        private set

    init {
        loadCategories()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            try {
                val response = MealApiInstance.api.getCategories()
                categories.clear()
                categories.addAll(response.categories)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun loadMealsByCategory(category: String) {
        viewModelScope.launch {
            try {
                selectedCategory.value = category
                isSearching.value = false
                val response = MealApiInstance.api.getMealsByCategory(category)
                meals.clear()
                response.meals?.let { meals.addAll(it) }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun searchMeal(mealName: String) {
        viewModelScope.launch {
            try {
                isSearching.value = true
                val response = MealApiInstance.api.searchMeal(mealName)
                searchResults.clear()
                response.meals?.let { searchResults.addAll(it) }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun toggleFavorite(mealName: String) {
        if (FavoritesManager.isFavorite(mealName)) {
            FavoritesManager.removeFavorite(mealName)
        } else {
            FavoritesManager.addFavorite(mealName)
        }
    }

    fun isFavorite(mealName: String): Boolean {
        return FavoritesManager.isFavorite(mealName)
    }
}