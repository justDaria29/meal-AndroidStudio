package com.example.mealdbapp.presentation.detailsScreen

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mealdbapp.data.remote.MealApiInstance
import com.example.mealdbapp.model.MealDetails
import kotlinx.coroutines.launch

class DetailsViewModel : ViewModel() {

    var mealDetails = mutableStateOf<MealDetails?>(null)
        private set

    fun loadMealDetails(mealId: String) {
        viewModelScope.launch {
            try {
                val response = MealApiInstance.api.getMealDetails(mealId)
                mealDetails.value = response.meals?.firstOrNull()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}