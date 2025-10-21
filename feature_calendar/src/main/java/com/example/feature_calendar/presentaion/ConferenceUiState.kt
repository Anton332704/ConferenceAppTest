package com.example.feature_calendar.presentaion

import com.example.feature_calendar.presentaion.model.ConferenceUI


sealed class ConferenceUiState {
    object Loading : ConferenceUiState()
    data class Success(val conferences: List<ConferenceUI>) : ConferenceUiState()
    data class Error(val message: String) : ConferenceUiState()
}