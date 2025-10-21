package com.example.feature_calendar.di

import com.example.feature_calendar.data.ConferenceRepositoryImpl
import com.example.feature_calendar.data.api.ApiConference
import com.example.feature_calendar.data.api.ApiConferenceImpl
import com.example.feature_calendar.data.api.ApiRequestConference
import com.example.feature_calendar.domain.ConferenceRepository
import com.example.feature_calendar.domain.GetConferencesUseCase
import com.example.feature_calendar.presentaion.view_model.ConferenceViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val conferenceModule = module {
    single { ApiRequestConference(get()) }
    single<ApiConference> { ApiConferenceImpl(get()) }
    single<ConferenceRepository> { ConferenceRepositoryImpl(get()) }
    factory { GetConferencesUseCase(get()) }
    viewModel { ConferenceViewModel(get()) }
}