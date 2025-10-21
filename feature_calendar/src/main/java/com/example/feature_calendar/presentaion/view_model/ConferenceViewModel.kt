package com.example.feature_calendar.presentaion.view_model

import androidx.core.os.bundleOf
import androidx.lifecycle.ViewModel
import com.example.feature_calendar.domain.GetConferencesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import androidx.lifecycle.viewModelScope
import com.example.feature_calendar.presentaion.ConferenceUiState
import com.example.feature_calendar.presentaion.adapter.ConferenceListItem
import com.example.feature_calendar.presentaion.mapper.ConferenceUiMapper.toUI
import com.example.feature_calendar.presentaion.model.ConferenceUI
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ConferenceViewModel(
    private val getConferencesUseCase: GetConferencesUseCase
): ViewModel() {
    private val _uiState = MutableStateFlow<ConferenceUiState>(ConferenceUiState.Loading)
    val uiState: StateFlow<ConferenceUiState> = _uiState.asStateFlow()

    fun loadConferences() {
        viewModelScope.launch {
            _uiState.value = ConferenceUiState.Loading
            try {
                val conferences = getConferencesUseCase()
                val conferencesUI = conferences.map { conference ->
                    conference.toUI()
                }
                _uiState.value = ConferenceUiState.Success(conferencesUI)
            } catch (e: Exception) {
                _uiState.value = ConferenceUiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun groupConferencesByMonth(conferences: List<ConferenceUI>): List<ConferenceListItem> {
        val result = mutableListOf<ConferenceListItem>()
        conferences
            .sortedBy { it.startDay }
            .groupBy { "${it.startMonth}, ${it.year}" }
            .forEach { (month, list) ->
                result.add(ConferenceListItem.Header(month))
                list.forEach { conf ->
                    result.add(ConferenceListItem.ConferenceCard(conf))
                }
            }
        return result
    }
}
