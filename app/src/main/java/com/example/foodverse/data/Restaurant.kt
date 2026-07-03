package com.example.foodverse.data

data class Restaurant(
    val id: String = "",          // უნიკალური ID თითოეული რესტორნისთვის
    val name: String = "",        // რესტორნის სახელი
    val city: String = "",        // ქალაქი (თბილისი, ბათუმი და ა.შ.) ფილტრაციისთვის
    val imageUrl: String = "",    // სურათის ლინკი, რომელსაც Glide ჩატვირთავს
    val rating: Float = 0.0f,     // საშუალო რეიტინგი (მაგ: 4.5)
    @field:JvmField               // ეს აუცილებელია, რომ ბაზაში "isFavorite" სწორად წაიკითხოს
    var isFavorite: Boolean = false, // არის თუ არა ფავორიტებში დამატებული
    val myRating: Float = 0.0f // პირადი შეფასების ველი
)