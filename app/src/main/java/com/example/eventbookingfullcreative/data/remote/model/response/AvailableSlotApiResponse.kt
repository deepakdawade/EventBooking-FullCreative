package com.example.eventbookingfullcreative.data.remote.model.response

data class AvailableSlotApiResponse(
    val slotId: String,
    val name: String,
    val startTime: String,
    val endTime: String
)

