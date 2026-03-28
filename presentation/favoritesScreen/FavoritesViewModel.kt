package com.example.mealdbapp.presentation.favoritesScreen

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.mealdbapp.data.local.FavoritesManager

class FavoritesViewModel : ViewModel() {

    var favorites = mutableStateListOf<String>()
        private set

    init {
        loadFavorites()
    }

    fun loadFavorites() {
        favorites.clear()
        favorites.addAll(FavoritesManager.getFavorites())
    }

    fun clearFavorites() {
        FavoritesManager.clearFavorites()
        favorites.clear()
    }
}