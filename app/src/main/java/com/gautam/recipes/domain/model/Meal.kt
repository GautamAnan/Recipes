package com.gautam.recipes.domain.model

data class Meal(
    val idMeal: String,
    val strMeal: String,
    val strCategory: String?,
    val strArea: String?,
    val strInstructions: String?,
    val strMealThumb: String?,
    val strTags: String?,
    val strYoutube: String?,
    val ingredients: List<Pair<String, String>>,
    val isFavorite: Boolean = false
) {
    fun getTags(): List<String> {
        return strTags?.split(",")?.map { it.trim() } ?: emptyList()
    }
}

data class Category(
    val idCategory: String,
    val strCategory: String,
    val strCategoryThumb: String?,
    val strCategoryDescription: String?
)

data class Area(
    val strArea: String
)

data class Ingredient(
    val idIngredient: String,
    val strIngredient: String,
    val strDescription: String?,
    val strType: String?
)

