package com.example.eventbookingfullcreative.repository

import com.example.eventbookingfullcreative.data.local.dao.EventBookingDao
import com.example.eventbookingfullcreative.data.remote.EventBookingApiService
import com.example.eventbookingfullcreative.data.remote.model.request.CreateEventApiRequest
import com.example.eventbookingfullcreative.data.remote.model.response.AvailableSlotApiResponse
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EventBookingRepositoryImpl @Inject constructor(
    private val apiService: EventBookingApiService,
    private val dao: EventBookingDao
): EventBookingRepository {

    override suspend fun getAvailableSlots(): List<AvailableSlotApiResponse> {
        val response =  apiService.getAvailableSlots()
        return response.dataOrThrow.orEmpty()
    }

    override suspend fun createEvent(event: CreateEventApiRequest): Boolean {
        val response = apiService.createEvent(event)
        return response.isSuccess
    }
}