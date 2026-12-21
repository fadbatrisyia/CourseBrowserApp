package com.example.coursebrowserapp


import HomeFragment
import android.R.id.toggle
import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.activity.viewModels
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.GravityCompat
import androidx.fragment.app.Fragment
import com.example.coursebrowserapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val viewModel: NavViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)




        viewModel.destination.observe(this) { id ->

            val fragment: Fragment
            val pageTitle: String

            when (id) {

                R.id.nav_list -> {
                    fragment = ListFragment()
                    pageTitle = "Student List"
                }

                R.id.nav_profile -> {
                    fragment = ProfileFragment.newInstance(
                        "Fadlin",
                        "S76145"
                    )
                    pageTitle = "Profile"
                }

                R.id.nav_settings -> {
                    fragment = SettingsFragment()
                    pageTitle = "Settings"
                }

                else -> {
                    fragment = HomeFragment()
                    pageTitle = "Home"
                }
            }

            val currentFragment =
                supportFragmentManager.findFragmentById(
                    R.id.fragmentContainer
                )

            if (currentFragment?.javaClass != fragment.javaClass) {

                supportFragmentManager.beginTransaction()
                    .replace(R.id.fragmentContainer, fragment)
                    .commit()
            }

            supportActionBar?.title = pageTitle

        }

        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {

                override fun handleOnBackPressed() {

                    if (binding.drawerLayout.isDrawerOpen(
                            GravityCompat.START
                        )
                    ) {

                        binding.drawerLayout.closeDrawer(
                            GravityCompat.START
                        )

                    } else if (
                        viewModel.destination.value != R.id.nav_home
                    ) {

                        viewModel.navigateTo(R.id.nav_home)

                    } else {

                        finish()
                    }
}
}
)
}
}