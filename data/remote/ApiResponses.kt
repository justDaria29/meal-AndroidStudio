package com.example.mealdbapp.data.remote

import com.example.mealdbapp.model.Category
import com.example.mealdbapp.model.Meal
import com.example.mealdbapp.model.MealDetails

data class CategoriesResponse(
    val categories: List<Category>
)

data class MealsResponse(
    val meals: List<Meal>?
)

data class MealDetailsResponse(
    val meals: List<MealDetails>?
)