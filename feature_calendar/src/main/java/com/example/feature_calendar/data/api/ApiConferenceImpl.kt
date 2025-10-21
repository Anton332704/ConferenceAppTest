package com.example.feature_calendar.data.api

import android.util.Log
import com.example.feature_calendar.data.ConferenceResponseDto
import kotlinx.coroutines.flow.Flow

class ApiConferenceImpl(
    private val api: ApiRequestConference
) : ApiConference {
    override suspend fun getConferences(): ConferenceResponseDto {
        return api.getConferenceList()
    }
}