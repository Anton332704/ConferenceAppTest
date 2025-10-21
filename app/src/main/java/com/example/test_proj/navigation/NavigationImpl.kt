package com.example.test_proj.navigation

import androidx.navigation.NavController
import com.example.core.presentation.navigation.Navigation
import com.example.test_proj.R

class NavigationImpl: Navigation {

    private var navController: NavController? = null

    override fun setController(navControllerParam: NavController) {
        navController = navControllerParam
    }

    override fun openConferenceScreen() {
        navController?.navigate(R.id.conferenceFragment)
    }

    override fun openConferenceInfoScreen() {
        navController?.navigate(R.id.conferenceInfoFragment)
    }
}