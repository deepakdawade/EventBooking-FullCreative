package com.example.eventbookingfullcreative.data.remote.model.response

import android.annotation.SuppressLint
import kotlinx.serialization.Serializable

@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class AvailableSlotApiResponse(
    val slotId: String,
    val name: String,
    val startTime: String,
    val endTime: String
)

