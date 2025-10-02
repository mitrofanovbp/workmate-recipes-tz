package com.workmate.recipes.data.paging

import androidx.paging.*
import androidx.room.withTransaction
import com.workmate.recipes.data.local.AppDatabase
import com.workmate.recipes.data.local.entity.RecipeEntity
import com.workmate.recipes.data.mapper.toEntity
import com.workmate.recipes.data.mapper.toFts
import com.workmate.recipes.data.remote.SpoonacularApi
import kotlinx.coroutines.delay

@OptIn(ExperimentalPagingApi::class)
class RandomRecipesRemoteMediator(
    private val db: AppDatabase,
    private val api: SpoonacularApi,
    private val pageSize: Int,
    private val categoryTags: String?
) : RemoteMediator<Int, RecipeEntity>() {

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, RecipeEntity>
    ): MediatorResult {
        return try {
            val dao = db.recipeDao()
            val isRefresh = loadType == LoadType.REFRESH
            if (isRefresh && state.pages.isEmpty()) {
                db.withTransaction { dao.clearFts() }
            }
            delay(200L)
            val res = api.getRandomRecipes(number = pageSize, tags = categoryTags)
            val entities = res.recipes.map { it.toEntity() }
            val fts = res.recipes.map { it.toFts() }
            db.withTransaction {
                dao.upsertAll(entities)
                dao.upsertFtsAll(fts)
            }
            MediatorResult.Success(endOfPaginationReached = res.recipes.isEmpty())
        } catch (e: Exception) {
            MediatorResult.Error(e)
        }
    }
}
