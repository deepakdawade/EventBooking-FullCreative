package com.example.eventbookingfullcreative.data.remote.model.request

data class CreateEventApiRequest(
    val customerName: String,
    val phoneNumber: String,
    val slotId: String
)