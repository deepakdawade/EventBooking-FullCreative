package com.example.eventbookingfullcreative.repository

import com.example.eventbookingfullcreative.data.remote.model.ServerResponse
import com.example.eventbookingfullcreative.data.remote.model.request.CreateEventApiRequest
import com.example.eventbookingfullcreative.data.remote.model.response.AvailableSlotApiResponse
import kotlinx.coroutines.flow.Flow

interface EventBookingRepository {

    suspend fun getAvailableSlots(): List<AvailableSlotApiResponse>

    suspend fun createEvent(event: CreateEventApiRequest): Boolean
}