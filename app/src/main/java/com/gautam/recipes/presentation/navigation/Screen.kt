package com.gautam.recipes.presentation.navigation

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object SignUp : Screen("signup")
    object RecipeList : Screen("recipe_list")
    object RecipeDetail : Screen("recipe_detail/{mealId}") {
        fun createRoute(mealId: String) = "recipe_detail/$mealId"
    }
    object Favorites : Screen("favorites")
    object Profile : Screen("profile")
}

