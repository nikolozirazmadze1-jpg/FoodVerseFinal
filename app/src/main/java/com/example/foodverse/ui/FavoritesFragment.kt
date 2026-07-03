package com.example.foodverse.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.foodverse.databinding.FragmentFavoritesBinding
import com.example.foodverse.viewmodel.RestViewModel

class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: RestViewModel
    private lateinit var restAdapter: RestAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // ვიყენებთ იგივე ViewModel-ს, რადგან მონაცემები ერთი და იგივე ბაზიდან მოდის
        viewModel = ViewModelProvider(this)[RestViewModel::class.java]

        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        // ადაპტერს გადავცემთ კლიკებსაც, რომ ფავორიტების გვერდიდანვე შეეძლოს მომხმარებელს გულის მოხსნა
        restAdapter = RestAdapter(emptyList(),
            onFavoriteClick = { clickedRestaurant ->
                viewModel.toggleFavorite(clickedRestaurant)
            },
            onItemClick = {
                // თუ გინდა აქაც გახსნას რეიტინგის დიალოგი, შეგიძლია მოგვიანებით ჩაწერო
            }
        )

        binding.rvFavorites.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = restAdapter
        }
    }

    private fun observeViewModel() {
        viewModel.restaurants.observe(viewLifecycleOwner) { restaurantList ->
            // აი აქ ხდება მთელი ჯადოქრობა: სიიდან ვტოვებთ მხოლოდ მონიშნულებს
            val favoriteRestaurants = restaurantList.filter { it.isFavorite }
            restAdapter.updateData(favoriteRestaurants)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}