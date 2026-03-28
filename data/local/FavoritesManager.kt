package com.example.mealdbapp.data.local

object FavoritesManager {

    private val favoritesList = mutableListOf<String>()

    fun getFavorites(): List<String> {
        return favoritesList.toList()
    }

    fun addFavorite(mealName: String) {
        if (!favoritesList.contains(mealName)) {
            favoritesList.add(mealName)
        }
    }

    fun removeFavorite(mealName: String) {
        favoritesList.remove(mealName)
    }

    fun isFavorite(mealName: String): Boolean {
        return favoritesList.contains(mealName)
    }

    fun clearFavorites() {
        favoritesList.clear()
    }
}