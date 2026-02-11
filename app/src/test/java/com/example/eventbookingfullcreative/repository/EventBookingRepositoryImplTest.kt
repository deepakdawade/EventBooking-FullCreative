package com.example.eventbookingfullcreative.repository

import com.example.eventbookingfullcreative.data.local.dao.EventBookingDao
import com.example.eventbookingfullcreative.data.local.entiity.EventBookingEntity
import com.example.eventbookingfullcreative.data.remote.EventBookingApiService
import com.example.eventbookingfullcreative.data.remote.model.ServerResponse
import com.example.eventbookingfullcreative.data.remote.model.request.CreateEventApiRequest
import com.example.eventbookingfullcreative.data.remote.model.response.AvailableSlotApiResponse
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.any
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

class EventBookingRepositoryImplTest {

    @Mock
    private lateinit var mockApiService: EventBookingApiService

    @Mock
    private lateinit var mockEventBookingDao: EventBookingDao

    private lateinit var repositoryImpl: EventBookingRepositoryImpl

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        repositoryImpl = EventBookingRepositoryImpl(mockApiService, mockEventBookingDao)
    }

    @Test
    fun `test getAvailableSlots returns list of slots`() = runTest {
        // Arrange
        val slots = listOf(
            AvailableSlotApiResponse(
                slotId = "1",
                name = "Morning Slot",
                startTime = "08:00",
                endTime = "10:00"
            ),
            AvailableSlotApiResponse(
                slotId = "2",
                name = "Afternoon Slot",
                startTime = "14:00",
                endTime = "16:00"
            )
        )
        val response = ServerResponse(
            status = "success",
            message = "Slots fetched successfully",
            data = slots
        )
        whenever(mockApiService.getAvailableSlots()).thenReturn(response)

        // Act
        val result = repositoryImpl.getAvailableSlots()

        // Assert
        assert(result.size == 2)
        assert(result[0].slotId == "1")
        assert(result[1].slotId == "2")
    }

    @Test
    fun `test getAvailableSlots returns empty list when data is null`() = runTest {
        // Arrange
        val response = ServerResponse<List<AvailableSlotApiResponse>>(
            status = "success",
            message = "No slots available",
            data = null
        )
        whenever(mockApiService.getAvailableSlots()).thenReturn(response)

        // Act
        val result = repositoryImpl.getAvailableSlots()

        // Assert
        assert(result.isEmpty())
    }

    @Test
    fun `test createEvent inserts event and returns success message`() = runTest {
        // Arrange
        val request = CreateEventApiRequest(
            slotId = "1",
            customerName = "John Doe",
            phoneNumber = "9876543210",
            slotTime = "08:00 - 10:00"
        )
        val response = ServerResponse(
            status = "success",
            message = "Event created successfully",
            data = "Event ID: 123"
        )
        whenever(mockApiService.createEvent(request)).thenReturn(response)

        // Act
        val result = repositoryImpl.createEvent(request)

        // Assert
        assert(result == "Event created successfully")
        verify(mockEventBookingDao).insertEvent(any<EventBookingEntity>())
    }

    @Test
    fun `test createEvent throws exception on failure`() = runTest {
        // Arrange
        val request = CreateEventApiRequest(
            slotId = "1",
            customerName = "John Doe",
            phoneNumber = "9876543210",
            slotTime = "08:00 - 10:00"
        )
        val response = ServerResponse<String>(
            status = "error",
            message = "Failed to create event",
            data = null
        )
        whenever(mockApiService.createEvent(request)).thenReturn(response)

        // Act & Assert
        try {
            repositoryImpl.createEvent(request)
            assert(false) { "Should have thrown an exception" }
        } catch (e: IllegalStateException) {
            assert(e.message?.contains("Something went wrong") == true)
        }
    }

    @Test
    fun `test getAllEventBookings returns flow of events`() = runTest {
        // Arrange
        val events = listOf(
            EventBookingEntity(
                id = 1,
                slotId = "1",
                customerName = "John Doe",
                phoneNumber = "9876543210",
                slotTime = "08:00 - 10:00"
            ),
            EventBookingEntity(
                id = 2,
                slotId = "2",
                customerName = "Jane Smith",
                phoneNumber = "9123456789",
                slotTime = "14:00 - 16:00"
            )
        )
        whenever(mockEventBookingDao.getAllEvents()).thenReturn(flowOf(events))

        // Act
        val result = repositoryImpl.getAllEventBookings()

        // Assert
        result.collect { eventList ->
            assert(eventList.size == 2)
            assert(eventList[0].customerName == "John Doe")
            assert(eventList[1].customerName == "Jane Smith")
        }
    }

    @Test
    fun `test deleteEventBooking deletes event by id`() = runTest {
        // Arrange
        val eventId = 1L

        // Act
        repositoryImpl.deleteEventBooking(eventId)

        // Assert
        verify(mockEventBookingDao).deleteEvent(eventId)
    }

    @Test
    fun `test createEvent with valid event data inserts correct entity`() = runTest {
        // Arrange
        val request = CreateEventApiRequest(
            slotId = "slot_123",
            customerName = "Alice Johnson",
            phoneNumber = "9876543210",
            slotTime = "10:00 - 12:00"
        )
        val response = ServerResponse(
            status = "success",
            message = "Event booked successfully",
            data = "Booking ID: ABC123"
        )
        whenever(mockApiService.createEvent(request)).thenReturn(response)

        // Act
        val result = repositoryImpl.createEvent(request)

        // Assert
        assert(result == "Event booked successfully")
        verify(mockEventBookingDao).insertEvent(any<EventBookingEntity>())
    }
}

