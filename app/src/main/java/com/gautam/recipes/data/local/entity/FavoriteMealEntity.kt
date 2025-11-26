package com.gautam.recipes.data.local.entity

import io.realm.kotlin.types.RealmObject
import io.realm.kotlin.types.annotations.PrimaryKey

class FavoriteMealEntity : RealmObject {
    @PrimaryKey
    var idMeal: String = ""
    var strMeal: String = ""
    var strCategory: String? = null
    var strArea: String? = null
    var strInstructions: String? = null
    var strMealThumb: String? = null
    var strTags: String? = null
    var strYoutube: String? = null
    var ingredients: String = "" // JSON string of ingredients list
    var addedAt: Long = System.currentTimeMillis()
}

