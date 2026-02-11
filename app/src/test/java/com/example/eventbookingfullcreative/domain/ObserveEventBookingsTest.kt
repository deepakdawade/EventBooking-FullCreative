package com.example.eventbookingfullcreative.domain

import com.example.eventbookingfullcreative.data.local.entiity.EventBookingEntity
import com.example.eventbookingfullcreative.repository.EventBookingRepository
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.whenever

class ObserveEventBookingsTest {

    @Mock
    private lateinit var mockRepository: EventBookingRepository

    private lateinit var observeEventBookings: ObserveEventBookings

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        observeEventBookings = ObserveEventBookings(mockRepository)
    }

    @Test
    fun `test invoke returns flow of event bookings`() = runTest {
        // Arrange
        val events = listOf(
            EventBookingEntity(1, "1", "John Doe", "9876543210", "08:00 - 10:00"),
            EventBookingEntity(2, "2", "Jane Smith", "9123456789", "14:00 - 16:00")
        )
        whenever(mockRepository.getAllEventBookings()).thenReturn(flowOf(events))

        // Act
        val result = mutableListOf<List<EventBookingEntity>>()
        observeEventBookings.invoke().collect { result.add(it) }

        // Assert
        assert(result.size == 1)
        assert(result[0].size == 2)
        assert(result[0][0].customerName == "John Doe")
        assert(result[0][1].customerName == "Jane Smith")
    }

    @Test
    fun `test invoke returns empty flow when no bookings exist`() = runTest {
        // Arrange
        whenever(mockRepository.getAllEventBookings()).thenReturn(flowOf(emptyList()))

        // Act
        val result = mutableListOf<List<EventBookingEntity>>()
        observeEventBookings.invoke().collect { result.add(it) }

        // Assert
        assert(result.size == 1)
        assert(result[0].isEmpty())
    }

    @Test
    fun `test invoke preserves event booking data`() = runTest {
        // Arrange
        val events = listOf(
            EventBookingEntity(
                id = 1,
                slotId = "slot_abc",
                customerName = "Alice Johnson",
                phoneNumber = "9876543210",
                slotTime = "10:00 - 12:00",
                createdAt = System.currentTimeMillis()
            )
        )
        whenever(mockRepository.getAllEventBookings()).thenReturn(flowOf(events))

        // Act
        val result = mutableListOf<List<EventBookingEntity>>()
        observeEventBookings.invoke().collect { result.add(it) }

        // Assert
        val booking = result[0][0]
        assert(booking.slotId == "slot_abc")
        assert(booking.customerName == "Alice Johnson")
        assert(booking.phoneNumber == "9876543210")
        assert(booking.slotTime == "10:00 - 12:00")
    }
}

