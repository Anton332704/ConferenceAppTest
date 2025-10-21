package com.example.test_proj.di

import com.example.core.di.networkModule
import com.example.feature_calendar.di.conferenceModule
import org.koin.dsl.module

val appModule = module {
    includes(networkModule, conferenceModule, navigationModule)
}