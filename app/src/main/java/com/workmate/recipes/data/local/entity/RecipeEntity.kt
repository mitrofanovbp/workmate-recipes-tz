package com.workmate.recipes.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey val id: Long,
    val title: String,
    val image: String?,
    val summary: String?,
    val dishTypes: String,
    val cuisines: String,
    val vegetarian: Boolean,
    val vegan: Boolean,
    val glutenFree: Boolean,
    val dairyFree: Boolean,
    val readyInMinutes: Int?,
    val aggregateLikes: Int?,
    val sourceUrl: String?
)

@Entity(tableName = "recipes_fts")
data class RecipeFtsEntity(
    @PrimaryKey(autoGenerate = true) val rowId: Long = 0,
    val recipeId: Long,
    val title: String,
    val summary: String?
)
