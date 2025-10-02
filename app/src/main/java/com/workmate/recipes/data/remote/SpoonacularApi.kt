package com.workmate.recipes.data.remote

import com.workmate.recipes.BuildConfig
import com.workmate.recipes.data.remote.model.RandomRecipesResponse
import com.workmate.recipes.data.remote.model.RecipeDto
import retrofit2.http.GET
import retrofit2.http.Query

interface SpoonacularApi {
    @GET("recipes/random")
    suspend fun getRandomRecipes(
        @Query("number") number: Int = 20,
        @Query("tags") tags: String? = null,
        @Query("apiKey") apiKey: String = BuildConfig.SPOONACULAR_API_KEY
    ): RandomRecipesResponse

    @GET("recipes/informationBulk")
    suspend fun getInformationBulk(
        @Query("ids") ids: String,
        @Query("includeNutrition") includeNutrition: Boolean = false,
        @Query("apiKey") apiKey: String = BuildConfig.SPOONACULAR_API_KEY
    ): List<RecipeDto>
}
