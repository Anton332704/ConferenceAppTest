package com.example.core.presentation.navigation

import androidx.navigation.NavController


interface Navigation {
    fun setController(navControllerParam: NavController)
    fun openConferenceScreen()
    fun openConferenceInfoScreen()
}