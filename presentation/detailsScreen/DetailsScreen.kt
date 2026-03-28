package com.example.mealdbapp.presentation.detailsScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage

@Composable
fun DetailsScreen(
    viewModel: DetailsViewModel,
    mealId: String
) {
    LaunchedEffect(mealId) {
        viewModel.loadMealDetails(mealId)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        val meal = viewModel.mealDetails.value

        if (meal != null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                AsyncImage(
                    model = meal.strMealThumb,
                    contentDescription = meal.strMeal,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp),
                    contentScale = ContentScale.Crop
                )

                Text(
                    text = meal.strMeal,
                    fontSize = 28.sp,
                    modifier = Modifier.padding(top = 16.dp)
                )

                Text(
                    text = "Category: ${meal.strCategory}",
                    fontSize = 18.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )

                Text(
                    text = "Area: ${meal.strArea}",
                    fontSize = 18.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )

                Text(
                    text = "Instructions:",
                    fontSize = 20.sp,
                    modifier = Modifier.padding(top = 16.dp)
                )

                Text(
                    text = meal.strInstructions,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
        } else {
            Text(
                text = "Loading...",
                fontSize = 20.sp,
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}