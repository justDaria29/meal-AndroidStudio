package com.example.mealdbapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.mealdbapp.presentation.navigation.MealNavigation
import com.example.mealdbapp.ui.theme.MealDBAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MealDBAppTheme {
                MealNavigation()
            }
        }
    }
}