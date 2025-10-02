package com.workmate.recipes.di

import com.workmate.recipes.data.RecipeRepositoryImpl
import com.workmate.recipes.data.local.AppDatabase
import com.workmate.recipes.data.remote.SpoonacularApi
import com.workmate.recipes.domain.repo.RecipeRepository
import com.workmate.recipes.domain.usecase.GetPopularRecipes
import com.workmate.recipes.domain.usecase.ObserveRecipeDetails
import com.workmate.recipes.domain.usecase.SearchRecipes
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideRecipeRepository(db: AppDatabase, api: SpoonacularApi): RecipeRepository =
        RecipeRepositoryImpl(db, api)

    @Provides
    fun provideGetPopular(r: RecipeRepository) = GetPopularRecipes(r)

    @Provides
    fun provideSearch(r: RecipeRepository) = SearchRecipes(r)

    @Provides
    fun provideObserveDetails(r: RecipeRepository) = ObserveRecipeDetails(r)
}
