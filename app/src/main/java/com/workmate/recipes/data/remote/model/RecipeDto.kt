package com.workmate.recipes.data.remote.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RandomRecipesResponse(val recipes: List<RecipeDto> = emptyList())

@Serializable
data class RecipeDto(
    val id: Long,
    val title: String,
    val image: String? = null,
    val summary: String? = null,
    @SerialName("dishTypes") val dishTypes: List<String> = emptyList(),
    val cuisines: List<String> = emptyList(),
    val vegetarian: Boolean = false,
    val vegan: Boolean = false,
    val glutenFree: Boolean = false,
    val dairyFree: Boolean = false,
    val readyInMinutes: Int? = null,
    val aggregateLikes: Int? = null,
    val sourceUrl: String? = null,
    @SerialName("extendedIngredients") val ingredients: List<IngredientDto> = emptyList(),
    val instructions: String? = null
)

@Serializable
data class IngredientDto(
    val id: Long? = null,
    val name: String = "",
    val original: String = "",
)
