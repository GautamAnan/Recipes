package com.gautam.recipes.data.repository

import com.gautam.recipes.data.local.entity.FavoriteMealEntity
import com.gautam.recipes.data.mapper.toFavoriteMealEntity
import com.gautam.recipes.data.mapper.toMeal
import com.gautam.recipes.data.remote.MealApiService
import com.gautam.recipes.domain.model.Area
import com.gautam.recipes.domain.model.Category
import com.gautam.recipes.domain.model.Meal
import com.gautam.recipes.domain.repository.MealRepository
import com.gautam.recipes.util.Resource
import io.realm.kotlin.Realm
import io.realm.kotlin.ext.query
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class MealRepositoryImpl @Inject constructor(
    private val api: MealApiService,
    private val realm: Realm
) : MealRepository {

    override fun searchMealsByName(query: String): Flow<Resource<List<Meal>>> = flow {
        emit(Resource.Loading())
        try {
            val response = api.searchMealByName(query)
            val favoriteIds = getFavoriteIds()
            val meals = response.meals?.map { it.toMeal(favoriteIds.contains(it.idMeal)) } ?: emptyList()
            emit(Resource.Success(meals))
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection."))
        }
    }

    override fun getMealById(id: String): Flow<Resource<Meal>> = flow {
        emit(Resource.Loading())
        try {
            val response = api.getMealById(id)
            val favoriteIds = getFavoriteIds()
            val meal = response.meals?.firstOrNull()?.toMeal(favoriteIds.contains(id))
            if (meal != null) {
                emit(Resource.Success(meal))
            } else {
                emit(Resource.Error("Meal not found"))
            }
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection."))
        }
    }

    override fun getRandomMeal(): Flow<Resource<Meal>> = flow {
        emit(Resource.Loading())
        try {
            val response = api.getRandomMeal()
            val favoriteIds = getFavoriteIds()
            val meal = response.meals?.firstOrNull()?.toMeal(favoriteIds.contains(response.meals.firstOrNull()?.idMeal))
            if (meal != null) {
                emit(Resource.Success(meal))
            } else {
                emit(Resource.Error("No meal found"))
            }
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection."))
        }
    }

    override fun filterByArea(area: String): Flow<Resource<List<Meal>>> = flow {
        emit(Resource.Loading())
        try {
            val response = api.filterByArea(area)
            val favoriteIds = getFavoriteIds()
            val meals = response.meals?.map { it.toMeal(favoriteIds.contains(it.idMeal)) } ?: emptyList()
            emit(Resource.Success(meals))
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection."))
        }
    }

    override fun filterByCategory(category: String): Flow<Resource<List<Meal>>> = flow {
        emit(Resource.Loading())
        try {
            val response = api.filterByCategory(category)
            val favoriteIds = getFavoriteIds()
            val meals = response.meals?.map { it.toMeal(favoriteIds.contains(it.idMeal)) } ?: emptyList()
            emit(Resource.Success(meals))
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection."))
        }
    }

    override fun filterByIngredient(ingredient: String): Flow<Resource<List<Meal>>> = flow {
        emit(Resource.Loading())
        try {
            val response = api.filterByIngredient(ingredient)
            val favoriteIds = getFavoriteIds()
            val meals = response.meals?.map { it.toMeal(favoriteIds.contains(it.idMeal)) } ?: emptyList()
            emit(Resource.Success(meals))
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection."))
        }
    }

    override fun getCategories(): Flow<Resource<List<Category>>> = flow {
        emit(Resource.Loading())
        try {
            val response = api.getCategories()
            val categories = response.categories?.map {
                Category(
                    idCategory = it.idCategory,
                    strCategory = it.strCategory,
                    strCategoryThumb = it.strCategoryThumb,
                    strCategoryDescription = it.strCategoryDescription
                )
            } ?: emptyList()
            emit(Resource.Success(categories))
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection."))
        }
    }

    override fun getAreas(): Flow<Resource<List<Area>>> = flow {
        emit(Resource.Loading())
        try {
            val response = api.getAreas()
            val areas = response.areas?.map { Area(it.strArea) } ?: emptyList()
            emit(Resource.Success(areas))
        } catch (e: HttpException) {
            emit(Resource.Error(e.localizedMessage ?: "An unexpected error occurred"))
        } catch (e: IOException) {
            emit(Resource.Error("Couldn't reach server. Check your internet connection."))
        }
    }

    override suspend fun addToFavorites(meal: Meal) {
        realm.write {
            val existingMeal = query<FavoriteMealEntity>("idMeal == $0", meal.idMeal).first().find()
            if (existingMeal == null) {
                copyToRealm(meal.toFavoriteMealEntity())
            }
        }
    }

    override suspend fun removeFromFavorites(mealId: String) {
        realm.write {
            val meal = query<FavoriteMealEntity>("idMeal == $0", mealId).first().find()
            meal?.let { delete(it) }
        }
    }

    override fun getFavoriteMeals(): Flow<List<Meal>> {
        return realm.query<FavoriteMealEntity>().asFlow().map { results ->
            results.list.map { it.toMeal() }
        }
    }

    override suspend fun isFavorite(mealId: String): Boolean {
        return realm.query<FavoriteMealEntity>("idMeal == $0", mealId).first().find() != null
    }

    private suspend fun getFavoriteIds(): Set<String> {
        return realm.query<FavoriteMealEntity>().find().map { it.idMeal }.toSet()
    }
}

