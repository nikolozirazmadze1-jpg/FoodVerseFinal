package com.example.foodverse.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.foodverse.data.Restaurant
import com.google.firebase.database.*

class RestViewModel : ViewModel() {

    private val dbRef = FirebaseDatabase.getInstance().getReference("restaurants")

    private val _restaurants = MutableLiveData<List<Restaurant>>()
    val restaurants: LiveData<List<Restaurant>> get() = _restaurants

    private var allRestaurantsList = Companion.allRestaurantsList

    init {
        fetchRestaurants()
    }

    private fun fetchRestaurants() {
        dbRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<Restaurant>()
                for (restSnapshot in snapshot.children) {
                    val restaurant = restSnapshot.getValue(Restaurant::class.java)
                    if (restaurant != null) {
                        list.add(restaurant)
                    }
                }
                Companion.allRestaurantsList = list
                allRestaurantsList = list
                _restaurants.value = list
            }

            override fun onCancelled(error: DatabaseError) {
                // შეცდომის დამუშავება
            }
        })
    }

    fun filterCity(city: String) {
        if (city == "ყველა") {
            _restaurants.value = allRestaurantsList
        } else {
            _restaurants.value = allRestaurantsList.filter {
                it.city.equals(city, ignoreCase = true)
            }
        }
    }

    fun toggleFavorite(restaurant: Restaurant) {
        val newFavoriteStatus = !restaurant.isFavorite
        dbRef.child(restaurant.id).child("isFavorite").setValue(newFavoriteStatus)
    }

    fun updateRating(restaurant: Restaurant, newRating: Float) {
        dbRef.child(restaurant.id).child("myRating").setValue(newRating)
    }

    companion object {
        private var allRestaurantsList = listOf<Restaurant>()
    }
}