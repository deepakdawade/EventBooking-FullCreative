package com.example.eventbookingfullcreative.data.remote

import com.example.eventbookingfullcreative.data.remote.model.ServerResponse
import com.example.eventbookingfullcreative.data.remote.model.request.CreateEventApiRequest
import com.example.eventbookingfullcreative.data.remote.model.response.AvailableSlotApiResponse

interface EventBookingApiService {
//    @GET("slots")
    suspend fun getAvailableSlots(): ServerResponse<List<AvailableSlotApiResponse>>

//    @POST("events")
    suspend fun createEvent(request: CreateEventApiRequest): ServerResponse<String>
}