package com.example.eventbookingfullcreative.ui.screen.slotselection

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.eventbookingfullcreative.domain.GetAvailableSlotsUseCase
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
class SlotSelectionViewModel @Inject constructor(
    private val getAvailableSlotsUseCase: GetAvailableSlotsUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(SlotSelectionUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadSlots()
    }

    fun loadSlots() {
        viewModelScope.launch {
            getAvailableSlotsUseCase(Unit)
                .onStart { _uiState.update { it.copy(isLoading = true) } }
                .onCompletion { _uiState.update { it.copy(isLoading = false) } }
                .catch { _uiState.update { it.copy(error = it.error) } }
                .collectLatest { result ->
                    val slots = result.map {
                        TimeSlot(
                            slotId = it.slotId,
                            name = it.name,
                            startTime = it.startTime,
                            endTime = it.endTime
                        )
                    }
                    _uiState.update { it.copy(slots = slots) }
                }
        }
    }

    fun selectSlot(slot: TimeSlot) {
        _uiState.value = _uiState.value.copy(selectedSlot = slot)
    }
}

