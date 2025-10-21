package com.example.feature_calendar.domain.model

data class Conference(
    val id: Int,
    val name: String,
    val startDate: String,
    val endDate: String,
    val city: String,
    val country: String,
    val imageUrl: String?,
    val categories: List<String>,
    val type: String,
    val statusTitle: String
)