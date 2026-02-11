package com.example.eventbookingfullcreative.domain

import com.example.eventbookingfullcreative.data.remote.model.response.AvailableSlotApiResponse
import com.example.eventbookingfullcreative.repository.EventBookingRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GetAvailableSlotsUseCase @Inject constructor(
    private val repository: EventBookingRepository
) : BaseInvokeUseCase<Unit, List<AvailableSlotApiResponse>>() {
    override suspend fun doWork(params: Unit): List<AvailableSlotApiResponse> {
        return repository.getAvailableSlots()
    }
}