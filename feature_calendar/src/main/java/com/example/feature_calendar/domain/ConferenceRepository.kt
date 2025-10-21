package com.example.feature_calendar.domain

import com.example.feature_calendar.domain.model.Conference

interface ConferenceRepository {
    suspend fun getConferences(): List<Conference>
}