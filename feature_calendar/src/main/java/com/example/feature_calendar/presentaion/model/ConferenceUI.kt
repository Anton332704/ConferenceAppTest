package com.example.feature_calendar.presentaion.model

data class ConferenceUI (
    val name : String,
    val startDay: String,
    val endDay: String,
    val startMonth: String,
    val endMonth: String,
    val startMonthShort: String,
    val endMonthShort: String,
    val year: String,
    val category: List<String>,
    val place: String,
    val imgConference: String?
)