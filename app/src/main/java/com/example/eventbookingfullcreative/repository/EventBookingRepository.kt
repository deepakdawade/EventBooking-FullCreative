package com.example.eventbookingfullcreative.repository

import com.example.eventbookingfullcreative.data.local.entiity.EventBookingEntity
import com.example.eventbookingfullcreative.data.remote.model.request.CreateEventApiRequest
import com.example.eventbookingfullcreative.data.remote.model.response.AvailableSlotApiResponse
import kotlinx.coroutines.flow.Flow

interface EventBookingRepository {

    suspend fun getAvailableSlots(): List<AvailableSlotApiResponse>

    suspend fun createEvent(event: CreateEventApiRequest): Boolean

    fun getAllEventBookings(): Flow<List<EventBookingEntity>>

    suspend fun deleteEventBooking(eventId: Long)
}