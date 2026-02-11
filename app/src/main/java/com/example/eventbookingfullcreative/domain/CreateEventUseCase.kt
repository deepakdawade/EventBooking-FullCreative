package com.example.eventbookingfullcreative.domain

import com.example.eventbookingfullcreative.data.remote.model.request.CreateEventApiRequest
import com.example.eventbookingfullcreative.repository.EventBookingRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CreateEventUseCase @Inject constructor(
    private val repository: EventBookingRepository
) : BaseInvokeUseCase<CreateEventApiRequest, String>() {
    override suspend fun doWork(params: CreateEventApiRequest): String {
        return repository.createEvent(params)
    }
}