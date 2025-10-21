package com.example.feature_calendar.data

import com.example.feature_calendar.data.api.ApiConference
import com.example.feature_calendar.domain.ConferenceRepository
import com.example.feature_calendar.domain.model.Conference

class ConferenceRepositoryImpl(
    val api: ApiConference
): ConferenceRepository {
    override suspend fun getConferences(): List<Conference> {
        val response = api.getConferences()
        return response.toDomainList()
    }
}