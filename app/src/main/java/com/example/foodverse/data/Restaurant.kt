package com.example.foodverse.data

data class Restaurant(
    val id: String = "",
    val name: String = "",
    val city: String = "",
    val imageUrl: String = "",
    val rating: Float = 0.0f,
    @field:JvmField
    var isFavorite: Boolean = false,
    val myRating: Float = 0.0f
)
