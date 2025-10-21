package com.example.test_proj.presentation.activity

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import com.example.test_proj.R
import com.example.test_proj.databinding.ActivityMainBinding
import com.example.core.presentation.navigation.Navigation
import org.koin.android.ext.android.inject
import org.koin.core.context.loadKoinModules
import org.koin.core.parameter.parametersOf
import org.koin.dsl.module

class MainActivity: AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val navigation: Navigation by inject {
        parametersOf(navController)
    }

    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initViews()
//        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
//        navController = navHostFragment.navController
//        navigation.openConferenceScreen()
        setNavigation()
    }

    private fun setNavigation() {
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController
        navigation.setController(navController)
    }

    private fun initViews() {
        binding.toolbarTitle.text = "Conferences"
    }
}