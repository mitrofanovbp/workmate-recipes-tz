package com.workmate.recipes.domain.usecase

import androidx.paging.PagingData
import com.workmate.recipes.domain.model.Recipe
import com.workmate.recipes.domain.repo.RecipeRepository
import kotlinx.coroutines.flow.Flow

class SearchRecipes(private val repo: RecipeRepository) {
    operator fun invoke(query: String, categoryTag: String?): Flow<PagingData<Recipe>> =
        repo.searchRecipesPaged(query, categoryTag)
}

