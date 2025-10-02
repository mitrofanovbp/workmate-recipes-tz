package com.workmate.recipes.presentation.screens.details

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsScreen(id: Long, onBack: () -> Unit, vm: DetailsViewModel = hiltViewModel()) {
    val recipe by vm.recipe.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(recipe?.title ?: "Подробности") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Filled.ArrowBack,
                            null
                        )
                    }
                }
            )
        }
    ) { padding ->
        if (recipe == null) {
            Box(
                Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Text("Нет данных офлайн. Откройте рецепт при наличии интернета.")
            }
        } else {
            Column(
                Modifier
                    .fillMaxSize()
                    .padding(padding)
            ) {
                AsyncImage(
                    model = recipe!!.image,
                    contentDescription = recipe!!.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                )
                Column(Modifier.padding(16.dp)) {
                    Text(recipe!!.title, style = MaterialTheme.typography.headlineSmall)
                    Spacer(Modifier.height(8.dp))
                    recipe!!.summary?.let { Text(it, style = MaterialTheme.typography.bodyMedium) }
                    Spacer(Modifier.height(12.dp))
                    Text("Готовность: ${recipe!!.readyInMinutes ?: "—"} мин • ❤ ${recipe!!.likes}")
                    Spacer(Modifier.height(8.dp))
                    val chips = (recipe!!.dishTypes + recipe!!.cuisines).take(6)
                    if (chips.isNotEmpty()) Text(chips.joinToString(" • "))
                    Spacer(Modifier.height(12.dp))
                    recipe!!.sourceUrl?.let {
                        Text(
                            "Источник: $it",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
            }
        }
    }
}
