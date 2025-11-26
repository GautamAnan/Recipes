package com.gautam.recipes.data.remote

import com.gautam.recipes.data.remote.dto.*
import retrofit2.http.GET
import retrofit2.http.Query

interface MealApiService {

    @GET("search.php")
    suspend fun searchMealByName(
        @Query("s") name: String
    ): MealsResponse

    @GET("search.php")
    suspend fun searchMealByFirstLetter(
        @Query("f") letter: String
    ): MealsResponse

    @GET("lookup.php")
    suspend fun getMealById(
        @Query("i") id: String
    ): MealsResponse

    @GET("random.php")
    suspend fun getRandomMeal(): MealsResponse

    @GET("categories.php")
    suspend fun getCategories(): CategoriesResponse

    @GET("list.php")
    suspend fun getAreas(
        @Query("a") area: String = "list"
    ): AreasResponse

    @GET("list.php")
    suspend fun getIngredients(
        @Query("i") ingredient: String = "list"
    ): IngredientsResponse

    @GET("filter.php")
    suspend fun filterByCategory(
        @Query("c") category: String
    ): MealsResponse

    @GET("filter.php")
    suspend fun filterByArea(
        @Query("a") area: String
    ): MealsResponse

    @GET("filter.php")
    suspend fun filterByIngredient(
        @Query("i") ingredient: String
    ): MealsResponse
}

