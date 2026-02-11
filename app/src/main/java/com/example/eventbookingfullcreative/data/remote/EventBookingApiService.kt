package com.example.eventbookingfullcreative.data.remote

import com.example.eventbookingfullcreative.data.remote.model.ServerResponse
import com.example.eventbookingfullcreative.data.remote.model.request.CreateEventApiRequest
import com.example.eventbookingfullcreative.data.remote.model.response.AvailableSlotApiResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface EventBookingApiService {
    @GET("slots")
    suspend fun getAvailableSlots(): ServerResponse<List<AvailableSlotApiResponse>>

    @POST("events")
    suspend fun createEvent(@Body request: CreateEventApiRequest): ServerResponse<String>
}