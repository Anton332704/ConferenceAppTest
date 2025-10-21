package com.example.feature_calendar.domain

import com.example.feature_calendar.domain.model.Conference

class GetConferencesUseCase(
    private val repository: ConferenceRepository
) {
    suspend operator fun invoke(): List<Conference> {
        return repository.getConferences()
    }
}