package com.example.eventbookingfullcreative.domain

import com.example.eventbookingfullcreative.data.local.entiity.EventBookingEntity
import com.example.eventbookingfullcreative.repository.EventBookingRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ObserveEventBookings @Inject constructor(
    private val repository: EventBookingRepository
) {
    operator fun invoke(): Flow<List<EventBookingEntity>> = repository.getAllEventBookings()
}