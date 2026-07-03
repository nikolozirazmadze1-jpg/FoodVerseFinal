package com.example.foodverse.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.foodverse.data.Restaurant
import com.example.foodverse.databinding.ContRestaurantBinding

class RestAdapter(
    private var restaurants: List<Restaurant>,
    private val onFavoriteClick: (Restaurant) -> Unit,
    private val onItemClick: (Restaurant) -> Unit
) : RecyclerView.Adapter<RestAdapter.RestViewHolder>() {

    class RestViewHolder(val binding: ContRestaurantBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RestViewHolder {
        val binding = ContRestaurantBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RestViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RestViewHolder, position: Int) {
        val restaurant = restaurants[position]
        val binding = holder.binding

        binding.tvRestaurantName.text = restaurant.name
        binding.tvRestaurantCity.text = restaurant.city
        binding.tvRestaurantRating.text = "★ ${restaurant.rating}"

        // თუ მომხმარებელს შეფასებული აქვს (ანუ მეტია 0-ზე), გამოვაჩინოთ მისი იისფერი რეიტინგიც
        if (restaurant.myRating > 0) {
            binding.tvMyRating.text = "ჩემი: ${restaurant.myRating} ★"
            binding.tvMyRating.visibility = View.VISIBLE
        } else {
            binding.tvMyRating.visibility = View.GONE
        }

        Glide.with(binding.root.context)
            .load(restaurant.imageUrl)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .into(binding.ivRestaurant)

        if (restaurant.isFavorite) {
            binding.ivFavorite.setImageResource(android.R.drawable.btn_star_big_on)
        } else {
            binding.ivFavorite.setImageResource(android.R.drawable.btn_star_big_off)
        }

        binding.ivFavorite.setOnClickListener {
            onFavoriteClick(restaurant)
        }

        binding.root.setOnClickListener {
            onItemClick(restaurant)
        }
    }

    override fun getItemCount(): Int = restaurants.size

    fun updateData(newRestaurants: List<Restaurant>) {
        this.restaurants = newRestaurants
        notifyDataSetChanged()
    }
}