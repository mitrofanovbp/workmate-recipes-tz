package com.workmate.recipes.domain.usecase

import androidx.paging.PagingData
import com.workmate.recipes.domain.model.Recipe
import com.workmate.recipes.domain.repo.RecipeRepository
import kotlinx.coroutines.flow.Flow

class GetPopularRecipes(private val repo: RecipeRepository) {
    operator fun invoke(categoryTag: String?): Flow<PagingData<Recipe>> =
        repo.popularRecipesPaged(categoryTag)
}
