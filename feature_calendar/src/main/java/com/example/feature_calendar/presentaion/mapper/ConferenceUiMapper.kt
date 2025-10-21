package com.example.feature_calendar.presentaion.mapper

import com.example.feature_calendar.domain.model.Conference
import com.example.feature_calendar.presentaion.model.ConferenceUI
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

object ConferenceUiMapper {
    fun Conference.toUI(): ConferenceUI {
        return ConferenceUI(
            name = name,
            startDay = fromDateToDay(startDate),
            endDay = fromDateToDay(endDate),
            startMonth = fromDateToMonth(startDate),
            endMonth = fromDateToMonth(endDate),
            startMonthShort = fromDateToMonth(startDate, true),
            endMonthShort = fromDateToMonth(endDate, true),
            year = fromDateToYear(startDate),
            category = categories,
            place = "$city, $country",
            imgConference = imageUrl
        )
    }

    private fun fromDateToDay(date: String): String {
        val localDate = LocalDate.parse(date)
        return localDate.dayOfMonth.toString()
    }

    private fun fromDateToMonth(date: String, short: Boolean = false): String {
        val localDate = LocalDate.parse(date)
        val style = if (short) TextStyle.SHORT_STANDALONE else TextStyle.FULL_STANDALONE
        return localDate.month
            .getDisplayName(style, Locale(Locale.getDefault().language))
            .let { name ->
                if (short) name.uppercase().replace(".", "")
                else name.replaceFirstChar { it.uppercase() }
            }
    }

    private fun fromDateToYear(date: String): String {
        val localDate = LocalDate.parse(date)
        return localDate.year.toString()
    }
}