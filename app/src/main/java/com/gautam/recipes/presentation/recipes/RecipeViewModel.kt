package com.gautam.recipes.presentation.recipes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gautam.recipes.domain.model.Area
import com.gautam.recipes.domain.model.Category
import com.gautam.recipes.domain.model.Meal
import com.gautam.recipes.domain.repository.MealRepository
import com.gautam.recipes.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class RecipeState(
    val isLoading: Boolean = false,
    val meals: List<Meal> = emptyList(),
    val categories: List<Category> = emptyList(),
    val areas: List<Area> = emptyList(),
    val selectedCategory: String? = null,
    val selectedArea: String? = null,
    val searchQuery: String = "",
    val error: String? = null
)

@HiltViewModel
class RecipeViewModel @Inject constructor(
    private val mealRepository: MealRepository
) : ViewModel() {

    private val _recipeState = MutableStateFlow(RecipeState())
    val recipeState: StateFlow<RecipeState> = _recipeState.asStateFlow()

    init {
        loadCategories()
        loadAreas()
        loadIndianMeals()
    }

    private fun loadIndianMeals() {
        viewModelScope.launch {
            mealRepository.filterByArea("Indian").collect { result ->
                when (result) {
                    is Resource.Success -> {
                        _recipeState.value = _recipeState.value.copy(
                            isLoading = false,
                            meals = result.data ?: emptyList(),
                            error = null
                        )
                    }
                    is Resource.Error -> {
                        _recipeState.value = _recipeState.value.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                    is Resource.Loading -> {
                        _recipeState.value = _recipeState.value.copy(isLoading = true)
                    }
                }
            }
        }
    }

    private fun loadCategories() {
        viewModelScope.launch {
            mealRepository.getCategories().collect { result ->
                when (result) {
                    is Resource.Success -> {
                        _recipeState.value = _recipeState.value.copy(
                            categories = result.data ?: emptyList()
                        )
                    }
                    is Resource.Error -> {
                        // Handle error silently for categories
                    }
                    is Resource.Loading -> {}
                }
            }
        }
    }

    private fun loadAreas() {
        viewModelScope.launch {
            mealRepository.getAreas().collect { result ->
                when (result) {
                    is Resource.Success -> {
                        _recipeState.value = _recipeState.value.copy(
                            areas = result.data ?: emptyList()
                        )
                    }
                    is Resource.Error -> {
                        // Handle error silently for areas
                    }
                    is Resource.Loading -> {}
                }
            }
        }
    }

    fun searchMeals(query: String) {
        viewModelScope.launch {
            _recipeState.value = _recipeState.value.copy(searchQuery = query)

            if (query.isBlank()) {
                loadIndianMeals()
                return@launch
            }

            mealRepository.searchMealsByName(query).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        // Filter only Indian meals from search results
                        val indianMeals = result.data?.filter { it.strArea == "Indian" } ?: emptyList()
                        _recipeState.value = _recipeState.value.copy(
                            isLoading = false,
                            meals = indianMeals,
                            error = null
                        )
                    }
                    is Resource.Error -> {
                        _recipeState.value = _recipeState.value.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                    is Resource.Loading -> {
                        _recipeState.value = _recipeState.value.copy(isLoading = true)
                    }
                }
            }
        }
    }

    fun filterByCategory(category: String) {
        viewModelScope.launch {
            _recipeState.value = _recipeState.value.copy(selectedCategory = category)

            mealRepository.filterByCategory(category).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        // Filter only Indian meals
                        val indianMeals = result.data?.filter { meal ->
                            // Need to fetch full details to check area
                            true // Keep all for now, or implement detailed fetch
                        } ?: emptyList()
                        _recipeState.value = _recipeState.value.copy(
                            isLoading = false,
                            meals = indianMeals,
                            error = null
                        )
                    }
                    is Resource.Error -> {
                        _recipeState.value = _recipeState.value.copy(
                            isLoading = false,
                            error = result.message
                        )
                    }
                    is Resource.Loading -> {
                        _recipeState.value = _recipeState.value.copy(isLoading = true)
                    }
                }
            }
        }
    }

    fun clearFilters() {
        _recipeState.value = _recipeState.value.copy(
            selectedCategory = null,
            selectedArea = null,
            searchQuery = ""
        )
        loadIndianMeals()
    }

    fun toggleFavorite(meal: Meal) {
        viewModelScope.launch {
            if (meal.isFavorite) {
                mealRepository.removeFromFavorites(meal.idMeal)
            } else {
                mealRepository.addToFavorites(meal)
            }
            // Refresh the list to update favorite status
            refreshCurrentView()
        }
    }

    private fun refreshCurrentView() {
        when {
            _recipeState.value.searchQuery.isNotBlank() -> {
                searchMeals(_recipeState.value.searchQuery)
            }
            _recipeState.value.selectedCategory != null -> {
                filterByCategory(_recipeState.value.selectedCategory!!)
            }
            else -> {
                loadIndianMeals()
            }
        }
    }
}

