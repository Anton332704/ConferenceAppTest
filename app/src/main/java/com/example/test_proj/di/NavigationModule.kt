package com.example.test_proj.di

import com.example.core.presentation.navigation.Navigation
import com.example.test_proj.navigation.NavigationImpl
import org.koin.dsl.module

val navigationModule = module {
    single<Navigation> { NavigationImpl() }
}