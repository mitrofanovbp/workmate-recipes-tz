package com.workmate.recipes.domain.model

data class Recipe(
    val id: Long,
    val title: String,
    val image: String?,
    val summary: String?,
    val dishTypes: List<String>,
    val cuisines: List<String>,
    val vegetarian: Boolean,
    val vegan: Boolean,
    val glutenFree: Boolean,
    val dairyFree: Boolean,
    val readyInMinutes: Int?,
    val likes: Int,
    val sourceUrl: String?
)
