package com.example.eventbookingfullcreative.domain

import com.example.eventbookingfullcreative.data.remote.model.request.CreateEventApiRequest
import com.example.eventbookingfullcreative.repository.EventBookingRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DeleteEventBookingUseCase @Inject constructor(
    private val repository: EventBookingRepository
) : BaseInvokeUseCase<String, Unit>() {
    override suspend fun doWork(params: String) {
        repository.deleteEventBooking(params)
    }
}