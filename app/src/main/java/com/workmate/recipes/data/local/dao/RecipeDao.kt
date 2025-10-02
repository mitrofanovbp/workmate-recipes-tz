package com.workmate.recipes.data.local.dao

import androidx.paging.PagingSource
import androidx.room.*
import com.workmate.recipes.data.local.entity.RecipeEntity
import com.workmate.recipes.data.local.entity.RecipeFtsEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RecipeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(entities: List<RecipeEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertFtsAll(fts: List<RecipeFtsEntity>)

    @Query("SELECT * FROM recipes ORDER BY id DESC")
    fun paging(): PagingSource<Int, RecipeEntity>

    @Query(
        """
        SELECT * FROM recipes
        WHERE (:category IS NULL OR dishTypes LIKE '%' || :category || '%' OR cuisines LIKE '%' || :category || '%')
        ORDER BY id DESC
    """
    )
    fun pagingByCategory(category: String?): PagingSource<Int, RecipeEntity>

    @Query(
        """
        SELECT * FROM recipes 
        WHERE (title LIKE '%' || :q || '%' OR summary LIKE '%' || :q || '%')
        AND (:category IS NULL OR dishTypes LIKE '%' || :category || '%' OR cuisines LIKE '%' || :category || '%')
        ORDER BY id DESC
    """
    )
    fun searchPaging(q: String, category: String?): PagingSource<Int, RecipeEntity>

    @Query("SELECT * FROM recipes WHERE id = :id LIMIT 1")
    fun observeById(id: Long): Flow<RecipeEntity?>

    @Query("DELETE FROM recipes")
    suspend fun clearAll()

    @Query("DELETE FROM recipes_fts")
    suspend fun clearFts()
}
