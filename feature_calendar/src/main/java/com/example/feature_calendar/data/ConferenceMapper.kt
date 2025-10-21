package com.example.feature_calendar.data

import android.util.Log
import com.example.feature_calendar.domain.model.Conference


fun ConferenceResponseDto.toDomainList(): List<Conference> {
    return data.result.map { it.conference.toDomain() }
}

fun ConferenceItemDto.toDomain(): Conference {
    return Conference(
        id = id,
        name = name,
        startDate = startDate,
        endDate = endDate,
        city = city,
        country = country,
        imageUrl = image?.url,
        categories = categories.map { it.name },
        type = type.name,
        statusTitle = statusTitle
    )
}