package com.gautam.recipes.domain.repository

import com.gautam.recipes.domain.model.Area
import com.gautam.recipes.domain.model.Category
import com.gautam.recipes.domain.model.Meal
import com.gautam.recipes.util.Resource
import kotlinx.coroutines.flow.Flow

interface MealRepository {
    fun searchMealsByName(query: String): Flow<Resource<List<Meal>>>
    fun getMealById(id: String): Flow<Resource<Meal>>
    fun getRandomMeal(): Flow<Resource<Meal>>
    fun filterByArea(area: String): Flow<Resource<List<Meal>>>
    fun filterByCategory(category: String): Flow<Resource<List<Meal>>>
    fun filterByIngredient(ingredient: String): Flow<Resource<List<Meal>>>
    fun getCategories(): Flow<Resource<List<Category>>>
    fun getAreas(): Flow<Resource<List<Area>>>
    suspend fun addToFavorites(meal: Meal)
    suspend fun removeFromFavorites(mealId: String)
    fun getFavoriteMeals(): Flow<List<Meal>>
    suspend fun isFavorite(mealId: String): Boolean
}

