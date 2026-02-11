package com.example.eventbookingfullcreative.ui.screen.slotselection

import androidx.compose.runtime.Immutable

@Immutable
data class SlotSelectionUiState (
    val slots: List<TimeSlot> = emptyList(),
    val selectedSlot: TimeSlot? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)

@Immutable
data class TimeSlot(
    val slotId: String,
    val name: String,
    val startTime: String,
    val endTime: String
)