package com.workmate.recipes.presentation.screens.home

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import coil.compose.AsyncImage
import com.workmate.recipes.domain.model.Recipe

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onOpenDetails: (Long) -> Unit,
    vm: HomeViewModel = hiltViewModel()
) {
    val paging = vm.paging.collectAsLazyPagingItems()
    val query by vm.query.collectAsState()
    val category by vm.category.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Recipes") }) }) { padding ->
        Column(Modifier.padding(padding)) {

            OutlinedTextField(
                value = query,
                onValueChange = vm::setQuery,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                placeholder = { Text("Поиск рецептов (офлайн)") },
                singleLine = true
            )

            CategoryRow(selected = category, onSelect = vm::setCategory)

            when {
                paging.loadState.refresh is LoadState.Loading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }

                paging.loadState.refresh is LoadState.Error -> {
                    val e = (paging.loadState.refresh as LoadState.Error).error
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Ошибка: ${e.localizedMessage ?: e.javaClass.simpleName}")
                    }
                }

                paging.itemCount == 0 -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Ничего не найдено")
                    }
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // БЕЗ paging-compose items: просто по индексам
                        items(count = paging.itemCount) { index ->
                            val recipe = paging[index]
                            if (recipe != null) {
                                RecipeCard(recipe) { onOpenDetails(recipe.id) }
                            }
                        }


                        when (val s = paging.loadState.append) {
                            is LoadState.Loading -> item {
                                LinearProgressIndicator(Modifier.fillMaxWidth())
                            }

                            is LoadState.Error -> item {
                                Text(
                                    "Ошибка догрузки: ${s.error.localizedMessage}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }

                            else -> Unit
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CategoryRow(selected: String?, onSelect: (String?) -> Unit) {
    val tags = listOf(
        null,
        "dessert",
        "breakfast",
        "main course",
        "salad",
        "soup",
        "italian",
        "mexican",
        "asian"
    )
    Row(Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
        tags.forEach { tag ->
            FilterChip(
                selected = selected == tag,
                onClick = { onSelect(tag) },
                label = { Text(tag ?: "Все") },
                modifier = Modifier.padding(end = 8.dp)
            )
        }
    }
}

@Composable
private fun RecipeCard(item: Recipe, onClick: () -> Unit) {
    ElevatedCard(Modifier
        .fillMaxWidth()
        .clickable(onClick = onClick)) {
        Row(Modifier.padding(12.dp)) {
            AsyncImage(
                model = item.image,
                contentDescription = item.title,
                modifier = Modifier.size(96.dp)
            )
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    item.title,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                if (!item.summary.isNullOrBlank()) {
                    Spacer(Modifier.height(6.dp))
                    Text(item.summary!!, maxLines = 3, overflow = TextOverflow.Ellipsis)
                }
                Spacer(Modifier.height(6.dp))
                val chips = (item.dishTypes + item.cuisines).take(3)
                if (chips.isNotEmpty()) Text(chips.joinToString(" • "))
            }
        }
    }
}
