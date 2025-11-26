package com.gautam.recipes.data.mapper

import com.gautam.recipes.data.local.entity.FavoriteMealEntity
import com.gautam.recipes.data.remote.dto.MealDto
import com.gautam.recipes.domain.model.Meal
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

fun MealDto.toMeal(isFavorite: Boolean = false): Meal {
    return Meal(
        idMeal = idMeal,
        strMeal = strMeal,
        strCategory = strCategory,
        strArea = strArea,
        strInstructions = strInstructions,
        strMealThumb = strMealThumb,
        strTags = strTags,
        strYoutube = strYoutube,
        ingredients = getIngredients(),
        isFavorite = isFavorite
    )
}

fun Meal.toFavoriteMealEntity(): FavoriteMealEntity {
    val entity = FavoriteMealEntity()
    entity.idMeal = idMeal
    entity.strMeal = strMeal
    entity.strCategory = strCategory
    entity.strArea = strArea
    entity.strInstructions = strInstructions
    entity.strMealThumb = strMealThumb
    entity.strTags = strTags
    entity.strYoutube = strYoutube
    entity.ingredients = Gson().toJson(ingredients)
    entity.addedAt = System.currentTimeMillis()
    return entity
}

fun FavoriteMealEntity.toMeal(): Meal {
    val ingredientsType = object : TypeToken<List<Pair<String, String>>>() {}.type
    val ingredientsList: List<Pair<String, String>> = try {
        Gson().fromJson(ingredients, ingredientsType) ?: emptyList()
    } catch (e: Exception) {
        emptyList()
    }

    return Meal(
        idMeal = idMeal,
        strMeal = strMeal,
        strCategory = strCategory,
        strArea = strArea,
        strInstructions = strInstructions,
        strMealThumb = strMealThumb,
        strTags = strTags,
        strYoutube = strYoutube,
        ingredients = ingredientsList,
        isFavorite = true
    )
}

