package com.example.eventbookingfullcreative.ui.screen.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eventbookingfullcreative.domain.DeleteEventBookingUseCase
import com.example.eventbookingfullcreative.domain.ObserveEventBookings
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val observeEventBookings: ObserveEventBookings,
    private val deleteEventBookingUseCase: DeleteEventBookingUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadEvents()
    }

    private fun loadEvents() {
        viewModelScope.launch {
            observeEventBookings.invoke().collectLatest { eventList ->
                _uiState.update {
                    it.copy(events = eventList.map {
                        Event(
                            id = it.id,
                            slotId = it.slotId,
                            customerName = it.customerName,
                            phoneNumber = it.phoneNumber,
                            slotTime = it.slotTime
                        )
                    })
                }
            }
        }
    }

    fun deleteEvent(id: Long) {
        viewModelScope.launch {
            deleteEventBookingUseCase.invoke(id).collect()
        }
    }
}
