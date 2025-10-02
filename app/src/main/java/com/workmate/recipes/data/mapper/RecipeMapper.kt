package com.workmate.recipes.data.mapper

import com.workmate.recipes.data.local.entity.RecipeEntity
import com.workmate.recipes.data.local.entity.RecipeFtsEntity
import com.workmate.recipes.data.remote.model.RecipeDto
import com.workmate.recipes.domain.model.Recipe

fun RecipeDto.toEntity(): RecipeEntity = RecipeEntity(
    id = id,
    title = title,
    image = image,
    summary = summary?.let { htmlToPlain(it) },
    dishTypes = dishTypes.joinToString(","),
    cuisines = cuisines.joinToString(","),
    vegetarian = vegetarian,
    vegan = vegan,
    glutenFree = glutenFree,
    dairyFree = dairyFree,
    readyInMinutes = readyInMinutes,
    aggregateLikes = aggregateLikes,
    sourceUrl = sourceUrl
)

fun RecipeDto.toFts(): RecipeFtsEntity = RecipeFtsEntity(
    recipeId = id,
    title = title,
    summary = summary?.let { htmlToPlain(it) }
)

fun RecipeEntity.toDomain(): Recipe = Recipe(
    id = id,
    title = title,
    image = image,
    summary = summary,
    dishTypes = dishTypes.split(',').filter { it.isNotBlank() },
    cuisines = cuisines.split(',').filter { it.isNotBlank() },
    vegetarian = vegetarian,
    vegan = vegan,
    glutenFree = glutenFree,
    dairyFree = dairyFree,
    readyInMinutes = readyInMinutes,
    likes = aggregateLikes ?: 0,
    sourceUrl = sourceUrl
)

private fun htmlToPlain(html: String): String =
    html.replace(Regex("<.*?>"), "").replace("&amp;", "&")
