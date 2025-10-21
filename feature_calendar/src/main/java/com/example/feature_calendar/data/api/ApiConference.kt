package com.example.feature_calendar.data.api

import com.example.feature_calendar.data.ConferenceResponseDto

interface ApiConference {
    suspend fun getConferences(): ConferenceResponseDto
}