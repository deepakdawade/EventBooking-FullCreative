package com.example.eventbookingfullcreative.ui.screen.home

import androidx.compose.runtime.Immutable

@Immutable
data class HomeUiState(
    val events: List<Event> = emptyList()
)


@Immutable
data class Event(
    val id: Long,
    val slotId: String,
    val customerName: String,
    val phoneNumber: String,
    val slotTime: String = ""
)