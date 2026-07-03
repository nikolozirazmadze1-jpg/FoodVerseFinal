package com.example.foodverse.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.foodverse.R
import com.example.foodverse.databinding.FragmentHomeBinding
import com.example.foodverse.databinding.ResFilterBinding
import com.example.foodverse.databinding.ResRatingBinding
import com.example.foodverse.data.Restaurant
import com.example.foodverse.viewmodel.RestViewModel
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var viewModel: RestViewModel
    private lateinit var restAdapter: RestAdapter
    private var isFirstLoad = true
    private var currentSelectedCity = "ყველა"

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this)[RestViewModel::class.java]

        setupRecyclerView()
        observeViewModel()

        binding.ivFilterIcon.setOnClickListener {
            showFilterCityDialog()
        }
    }

    private fun setupRecyclerView() {
        restAdapter = RestAdapter(emptyList(),
            onFavoriteClick = { clickedRestaurant ->
                viewModel.toggleFavorite(clickedRestaurant)
            },
            onItemClick = { clickedRestaurant ->
                showRatingDialog(clickedRestaurant)
            }
        )

        binding.rvRestaurants.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = restAdapter
        }
    }

    private fun showFilterCityDialog() {
        val dialog = BottomSheetDialog(requireContext())
        // ვიყენებთ View Binding-ს დიალოგისთვის!
        val dialogBinding = ResFilterBinding.inflate(layoutInflater)
        dialog.setContentView(dialogBinding.root)

        dialog.setOnShowListener { dialogInterface ->
            val d = dialogInterface as BottomSheetDialog
            val bottomSheet = d.findViewById<View>(com.google.android.material.R.id.design_bottom_sheet)
            if (bottomSheet != null) {
                BottomSheetBehavior.from(bottomSheet).state = BottomSheetBehavior.STATE_EXPANDED
            }
        }

        val buttonToCheck = when (currentSelectedCity) {
            "თბილისი" -> R.id.rbTbilisi
            "ბათუმი" -> R.id.rbBatumi
            "თელავი" -> R.id.rbTelavi
            "ქუთაისი" -> R.id.rbKutaisi
            "სიღნაღი" -> R.id.rbSignagi
            "მცხეთა" -> R.id.rbMtskheta
            "ახალციხე" -> R.id.rbAkhaltsikhe
            "ყვარელი" -> R.id.rbKvareli
            "სტეფანწმინდა" -> R.id.rbStepantsminda
            "წყალტუბო" -> R.id.rbTskaltubo
            "გორი" -> R.id.rbGori
            "მესტია" -> R.id.rbMestia
            "გუდაური" -> R.id.rbGudauri
            "ანაკლია" -> R.id.rbAnaklia
            "ბორჯომი" -> R.id.rbBorjomi
            "ფოთი" -> R.id.rbPoti
            "მარტვილი" -> R.id.rbMartvili
            "ზუგდიდი" -> R.id.rbZugdidi
            "ამბროლაური" -> R.id.rbAmbrolauri
            "ოზურგეთი" -> R.id.rbOzurgeti
            "ცაგერი" -> R.id.rbTsageri
            "რუსთავი" -> R.id.rbRustavi
            "ხაშური" -> R.id.rbKhashuri
            "სურამი" -> R.id.rbSurami
            "ურეკი" -> R.id.rbUreki
            "ქობულეთი" -> R.id.rbKobuleti
            else -> R.id.rbAll
        }
        dialogBinding.rgCities.check(buttonToCheck)

        dialogBinding.rgCities.setOnCheckedChangeListener { _, checkedId ->
            val selectedCity = when (checkedId) {
                R.id.rbTbilisi -> "თბილისი"
                R.id.rbBatumi -> "ბათუმი"
                R.id.rbTelavi -> "თელავი"
                R.id.rbKutaisi -> "ქუთაისი"
                R.id.rbSignagi -> "სიღნაღი"
                R.id.rbMtskheta -> "მცხეთა"
                R.id.rbAkhaltsikhe -> "ახალციხე"
                R.id.rbKvareli -> "ყვარელი"
                R.id.rbStepantsminda -> "სტეფანწმინდა"
                R.id.rbTskaltubo -> "წყალტუბო"
                R.id.rbGori -> "გორი"
                R.id.rbMestia -> "მესტია"
                R.id.rbGudauri -> "გუდაური"
                R.id.rbAnaklia -> "ანაკლია"
                R.id.rbBorjomi -> "ბორჯომი"
                R.id.rbPoti -> "ფოთი"
                R.id.rbMartvili -> "მარტვილი"
                R.id.rbZugdidi -> "ზუგდიდი"
                R.id.rbAmbrolauri -> "ამბროლაური"
                R.id.rbOzurgeti -> "ოზურგეთი"
                R.id.rbTsageri -> "ცაგერი"
                R.id.rbRustavi -> "რუსთავი"
                R.id.rbKhashuri -> "ხაშური"
                R.id.rbSurami -> "სურამი"
                R.id.rbUreki -> "ურეკი"
                R.id.rbKobuleti -> "ქობულეთი"
                else -> "ყველა"
            }

            currentSelectedCity = selectedCity
            viewModel.filterCity(selectedCity)
            dialog.dismiss()
        }

        dialog.setOnDismissListener {
            viewModel.filterCity(currentSelectedCity)
        }

        dialog.show()
    }

    private fun showRatingDialog(restaurant: Restaurant) {
        val dialog = BottomSheetDialog(requireContext())
        // აქაც ვიყენებთ რეიტინგის დიალოგის View Binding-ს!
        val dialogBinding = ResRatingBinding.inflate(layoutInflater)
        dialog.setContentView(dialogBinding.root)

        dialogBinding.tvRatingTitle.text = "როგორ შეაფასებდით: ${restaurant.name}?"
        dialogBinding.ratingBar.rating = restaurant.myRating

        dialogBinding.btnSubmitRating.setOnClickListener {
            val newRating = dialogBinding.ratingBar.rating
            viewModel.updateRating(restaurant, newRating)
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun observeViewModel() {
        viewModel.restaurants.observe(viewLifecycleOwner) { restaurantList ->
            if (isFirstLoad && restaurantList.isNotEmpty()) {
                isFirstLoad = false
                restAdapter.updateData(restaurantList)
                showFilterCityDialog()
            } else {
                val filteredList = if (currentSelectedCity == "ყველა") {
                    restaurantList
                } else {
                    restaurantList.filter { it.city.equals(currentSelectedCity, ignoreCase = true) }
                }
                restAdapter.updateData(filteredList)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}