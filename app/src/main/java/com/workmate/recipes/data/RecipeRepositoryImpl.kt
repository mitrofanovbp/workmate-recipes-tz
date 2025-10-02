package com.workmate.recipes.data

import androidx.paging.*
import com.workmate.recipes.data.local.AppDatabase
import com.workmate.recipes.data.mapper.toDomain
import com.workmate.recipes.data.paging.RandomRecipesRemoteMediator
import com.workmate.recipes.data.remote.SpoonacularApi
import com.workmate.recipes.domain.model.Recipe
import com.workmate.recipes.domain.repo.RecipeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RecipeRepositoryImpl(
    private val db: AppDatabase,
    private val api: SpoonacularApi
) : RecipeRepository {

    @OptIn(ExperimentalPagingApi::class)
    override fun popularRecipesPaged(categoryTag: String?): Flow<PagingData<Recipe>> {
        val dao = db.recipeDao()
        val mediator =
            RandomRecipesRemoteMediator(db, api, pageSize = 20, categoryTags = categoryTag)
        val src = if (categoryTag.isNullOrBlank()) {
            { dao.paging() }
        } else {
            { dao.pagingByCategory(categoryTag) }
        }
        return Pager(
            config = PagingConfig(pageSize = 20, enablePlaceholders = false, prefetchDistance = 5),
            remoteMediator = mediator,
            pagingSourceFactory = src
        ).flow.map { it.map { e -> e.toDomain() } }
    }

    override fun searchRecipesPaged(query: String, categoryTag: String?): Flow<PagingData<Recipe>> =
        Pager(
            config = PagingConfig(pageSize = 20, enablePlaceholders = false, prefetchDistance = 5),
            pagingSourceFactory = { db.recipeDao().searchPaging(query.trim(), categoryTag) }
        ).flow.map { it.map { e -> e.toDomain() } }

    override fun observeRecipe(id: Long) = db.recipeDao().observeById(id).map { it?.toDomain() }
}
