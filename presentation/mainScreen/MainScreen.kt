package com.example.mealdbapp.presentation.mainScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mealdbapp.presentation.mainScreen.components.MainTopBar
import com.example.mealdbapp.presentation.mainScreen.components.MealCard

@Composable
fun MainScreen(
    viewModel: MainViewModel,
    onMealClick: (String) -> Unit,
    onSeeFavoritesClick: () -> Unit
) {
    var showSearchDialog by remember { mutableStateOf(false) }
    var searchText by remember { mutableStateOf("") }

    Scaffold(
        topBar = { MainTopBar() },
        bottomBar = {

            Button(
                onClick = onSeeFavoritesClick,
                modifier = Modifier.fillMaxWidth(),
                shape = RectangleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.LightGray,
                    contentColor = Color.Black
                )
            ) {
                Text("See Favourites")
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)

        ) {
            Text(
                text = "Categories",
                fontSize = 20.sp,
                modifier = Modifier.padding(8.dp)
            )

            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
                    ,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(viewModel.categories) { category ->
                    Button(
                        onClick = {
                            viewModel.loadMealsByCategory(category.strCategory)
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Black
                        )
                    ) {
                        Text(category.strCategory)
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Button(
                    onClick = { showSearchDialog = true }
                ) {
                    Text("Search Food")
                }

                viewModel.selectedCategory.value?.let { category ->
                    Text(
                        text = "Category: $category",
                        fontSize = 16.sp,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }

            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                if (viewModel.isSearching.value) {
                    if (viewModel.searchResults.isEmpty()) {
                        item {
                            Text(
                                text = "No meals found",
                                fontSize = 18.sp,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    } else {
                        items(viewModel.searchResults) { meal ->
                            MealCard(
                                meal = meal,
                                isFavorite = viewModel.isFavorite(meal.strMeal),
                                onMealClick = { onMealClick(meal.idMeal) },
                                onFavoriteClick = { viewModel.toggleFavorite(meal.strMeal) }
                            )
                        }
                    }
                } else {
                    items(viewModel.meals) { meal ->
                        MealCard(
                            meal = meal,
                            isFavorite = viewModel.isFavorite(meal.strMeal),
                            onMealClick = { onMealClick(meal.idMeal) },
                            onFavoriteClick = { viewModel.toggleFavorite(meal.strMeal) }
                        )
                    }
                }
            }
        }

        if (showSearchDialog) {
            AlertDialog(
                onDismissRequest = { showSearchDialog = false },
                title = { Text("Search Food") },
                text = {
                    TextField(
                        value = searchText,
                        onValueChange = { searchText = it },
                        placeholder = { Text("Enter food name") }
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            if (searchText.isNotBlank()) {
                                viewModel.searchMeal(searchText)
                                showSearchDialog = false
                                searchText = ""
                            }
                        }
                    ) {
                        Text("Search")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showSearchDialog = false }) {
                        Text("Cancel")
                    }
                }
            )
        }
    }
}