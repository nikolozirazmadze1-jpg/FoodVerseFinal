package com.example.foodverse.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.foodverse.R
import com.example.foodverse.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        com.google.firebase.FirebaseApp.initializeApp(this)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // აი აქ პროგრამულად ვუცვლით ქვედა ბარის პირველ იკონკას შენი ახალი იკონკით!
        val menu = binding.bottomNavigation.menu
        val homeItem = menu.findItem(R.id.nav_home)
        if (homeItem != null) {
            homeItem.setIcon(R.drawable.restaurant_icon)
        } else {
            menu.getItem(0).setIcon(R.drawable.restaurant_icon)
        }

        // აპლიკაციის ჩართვისას პირდაპირ ჩავტვირთოთ HomeFragment
        if (savedInstanceState == null) {
            replaceFragment(HomeFragment())
        }

        // მენიუს ღილაკებზე კლიკის მოსმენა (findViewById-ის გარეშე, ბაინდინგით!)
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    replaceFragment(HomeFragment())
                    true
                }
                R.id.nav_favorites -> {
                    replaceFragment(FavoritesFragment())
                    true
                }
                else -> false
            }
        }
    }

    // ფუნქცია, რომელიც პასუხისმგებელია ფრაგმენტების ჩანაცვლებაზე კონტეინერში
    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}