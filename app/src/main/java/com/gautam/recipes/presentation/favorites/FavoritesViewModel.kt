package com.gautam.recipes.presentation.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gautam.recipes.domain.model.Meal
import com.gautam.recipes.domain.repository.MealRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class FavoritesState(
    val favoriteMeals: List<Meal> = emptyList()
)

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val mealRepository: MealRepository
) : ViewModel() {

    private val _favoritesState = MutableStateFlow(FavoritesState())
    val favoritesState: StateFlow<FavoritesState> = _favoritesState.asStateFlow()

    init {
        loadFavorites()
    }

    private fun loadFavorites() {
        viewModelScope.launch {
            mealRepository.getFavoriteMeals().collect { favorites ->
                _favoritesState.value = FavoritesState(favoriteMeals = favorites)
            }
        }
    }

    fun removeFromFavorites(mealId: String) {
        viewModelScope.launch {
            mealRepository.removeFromFavorites(mealId)
        }
    }
}

