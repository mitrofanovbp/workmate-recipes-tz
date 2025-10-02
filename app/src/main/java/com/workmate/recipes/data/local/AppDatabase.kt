package com.workmate.recipes.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.workmate.recipes.data.local.dao.RecipeDao
import com.workmate.recipes.data.local.entity.RecipeEntity
import com.workmate.recipes.data.local.entity.RecipeFtsEntity

@Database(
    entities = [RecipeEntity::class, RecipeFtsEntity::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun recipeDao(): RecipeDao
}
