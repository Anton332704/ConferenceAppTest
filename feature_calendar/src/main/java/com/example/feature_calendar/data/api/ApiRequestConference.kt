package com.example.feature_calendar.data.api

import com.example.core.data.api.ApiKey
import com.example.core.data.api.Consts
import com.example.feature_calendar.data.ConferenceResponseDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.url
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.flow.Flow

class ApiRequestConference(private val client: HttpClient) {
    suspend fun getConferenceList(): ConferenceResponseDto {
        return client.get {
            url("${Consts.BASE_HOST}${Consts.CALENDAR_INFO}")
            parameter("api_key", ApiKey.KEY)
            contentType(ContentType.Application.Json)
        }.body()
    }
}