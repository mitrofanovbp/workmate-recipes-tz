package com.workmate.recipes.domain.repo

import androidx.paging.PagingData
import com.workmate.recipes.domain.model.Recipe
import kotlinx.coroutines.flow.Flow

interface RecipeRepository {
    fun popularRecipesPaged(categoryTag: String? = null): Flow<PagingData<Recipe>>
    fun searchRecipesPaged(query: String, categoryTag: String? = null): Flow<PagingData<Recipe>>
    fun observeRecipe(id: Long): Flow<Recipe?>
}
