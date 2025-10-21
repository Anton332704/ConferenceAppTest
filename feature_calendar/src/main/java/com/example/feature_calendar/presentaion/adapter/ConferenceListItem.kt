package com.example.feature_calendar.presentaion.adapter

import com.example.feature_calendar.presentaion.model.ConferenceUI

sealed class ConferenceListItem {
    data class Header(val month: String) : ConferenceListItem()
    data class ConferenceCard(val conference: ConferenceUI) : ConferenceListItem()
}