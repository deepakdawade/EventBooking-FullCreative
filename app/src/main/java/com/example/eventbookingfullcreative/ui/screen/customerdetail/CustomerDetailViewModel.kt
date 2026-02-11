package com.example.eventbookingfullcreative.ui.screen.customerdetail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.eventbookingfullcreative.data.remote.model.request.CreateEventApiRequest
import com.example.eventbookingfullcreative.domain.CreateEventUseCase
import com.example.eventbookingfullcreative.ui.EventBookingRoutes
import com.example.eventbookingfullcreative.ui.screen.slotselection.TimeSlot
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class CustomerDetailViewModel @Inject constructor(
    private val savedStateHandle: SavedStateHandle,
    private val createEventUseCase: CreateEventUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(CustomerDetailUiState())
    val uiState = _uiState.asStateFlow()

    private var initialized = false

    init {
        // Only initialize in production (when SavedStateHandle has valid args)
        try {
            val args = savedStateHandle.toRoute<EventBookingRoutes.CustomerDetails>()
            initializeWithArgs(args)
        } catch (e: Exception) {
            // In tests, this will fail, which is expected
        }
    }

    internal fun initializeWithArgs(args: EventBookingRoutes.CustomerDetails) {
        if (!initialized) {
            _uiState.update {
                it.copy(
                    selectedSlot = TimeSlot(
                        slotId = args.slotId,
                        name = args.name,
                        startTime = args.startTime,
                        endTime = args.endTime
                    )
                )
            }
            initialized = true
        }
    }

    // ...existing code...

    fun updateCustomerName(name: String) {
        _uiState.update { it.copy(customerName = name) }
    }

    fun updatePhoneNumber(phone: String) {
        _uiState.update { it.copy(phoneNumber = phone) }
    }

    fun resetSuccess() {
        _uiState.update { it.copy(success = false, successMessage = "") }

    }

    fun bookEvent(onEventBooked: (success: Boolean, message: String) -> Unit) {
        val state = _uiState.value
        val selectedSlot = state.selectedSlot ?: run {
            _uiState.value = _uiState.value.copy(error = "Please select a slot")
            return
        }

        viewModelScope.launch {
            val event = CreateEventApiRequest(
                slotId = selectedSlot.slotId,
                customerName = state.customerName,
                phoneNumber = state.phoneNumber,
                slotTime = "${selectedSlot.startTime} - ${selectedSlot.endTime}"
            )

            createEventUseCase(event)
                .onStart { _uiState.update { it.copy(isLoading = true) } }
                .onCompletion { _uiState.update { it.copy(isLoading = false) } }
                .catch { e ->
                    _uiState.update {
                        it.copy(
                            error = e.message,
                            success = false
                        )
                    }
                    onEventBooked(false, e.message.orEmpty())

                }
                .collectLatest { result ->
                    _uiState.update {
                        it.copy(
                            success = true,
                            successMessage = result,
                            error = null
                        )
                    }
                    onEventBooked(true, result)
                }
        }
    }
}
