package com.example.labo6.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.labo6.viewmodel.MealViewModel

@Composable
fun MealScreen(viewModel: MealViewModel = viewModel()) {

    when {
        viewModel.isLoading -> {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
        }
        viewModel.errorMessage != null -> {
            // Muestra el error si algo falla (ej. sin internet)
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(text = viewModel.errorMessage!!)
            }
        }
        else -> {
            LazyColumn {
                items(viewModel.meals) { meal ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            AsyncImage(
                                model = meal.strMealThumb,
                                contentDescription = "Imagen de ${meal.strMeal}",
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(200.dp),
                                contentScale = ContentScale.Crop
                            )

                            Spacer(modifier = Modifier.height(8.dp))

                            Text(text = meal.strMeal, style = MaterialTheme.typography.titleLarge)
                            Text(text = "Categoría: ${meal.strCategory}", style = MaterialTheme.typography.bodyMedium)
                            Text(text = "Origen: ${meal.strArea}", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}