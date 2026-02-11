package com.example.eventbookingfullcreative.repository

import com.example.eventbookingfullcreative.data.local.dao.EventBookingDao
import com.example.eventbookingfullcreative.data.local.entiity.EventBookingEntity
import com.example.eventbookingfullcreative.data.remote.EventBookingApiService
import com.example.eventbookingfullcreative.data.remote.model.request.CreateEventApiRequest
import com.example.eventbookingfullcreative.data.remote.model.response.AvailableSlotApiResponse
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EventBookingRepositoryImpl @Inject constructor(
    private val apiService: EventBookingApiService,
    private val eventBookingDao: EventBookingDao
): EventBookingRepository {

    override suspend fun getAvailableSlots(): List<AvailableSlotApiResponse> {
        delay(2000) // mock delay
        val response =  apiService.getAvailableSlots()
        return response.dataOrThrow.orEmpty()
    }

    override suspend fun createEvent(event: CreateEventApiRequest): String {
        delay(2000) // mock delay
        val response = apiService.createEvent(event)
        return if (response.isSuccess) {
            val eventEntity = EventBookingEntity(
                slotId = event.slotId,
                customerName = event.customerName,
                phoneNumber = event.phoneNumber,
                slotTime = event.slotTime
            )
            eventBookingDao.insertEvent(eventEntity)
            response.message.orEmpty()
        }else throw IllegalStateException("Something went wrong please try again")
    }

    override fun getAllEventBookings(): Flow<List<EventBookingEntity>> {
        return eventBookingDao.getAllEvents()
    }

    override suspend fun deleteEventBooking(slotId: String) {
        eventBookingDao.deleteEvent(slotId)
    }
}