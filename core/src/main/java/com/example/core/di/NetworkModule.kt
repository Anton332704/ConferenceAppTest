package com.example.core.di

import com.example.core.data.api.HttpClientProvider
import org.koin.dsl.module

val networkModule = module {
    single { HttpClientProvider.provideClient() }
}