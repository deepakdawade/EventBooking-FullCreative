package com.example.eventbookingfullcreative.data.remote.model.request

import kotlinx.serialization.Serializable

@Serializable
data class CreateEventApiRequest(
    val customerName: String,
    val phoneNumber: String,
    val slotId: String,
    val slotTime: String = ""
)