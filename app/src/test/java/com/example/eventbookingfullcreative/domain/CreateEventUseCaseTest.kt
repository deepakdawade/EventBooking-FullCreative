package com.example.eventbookingfullcreative.domain

import com.example.eventbookingfullcreative.data.remote.model.request.CreateEventApiRequest
import com.example.eventbookingfullcreative.repository.EventBookingRepository
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.whenever

class CreateEventUseCaseTest {

    @Mock
    private lateinit var mockRepository: EventBookingRepository

    private lateinit var useCase: CreateEventUseCase

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        useCase = CreateEventUseCase(mockRepository)
    }

    @Test
    fun `test invoke creates event and returns success message`() = runTest {
        // Arrange
        val request = CreateEventApiRequest(
            slotId = "1",
            customerName = "John Doe",
            phoneNumber = "9876543210",
            slotTime = "08:00 - 10:00"
        )
        val successMessage = "Event created successfully"
        whenever(mockRepository.createEvent(request)).thenReturn(successMessage)

        // Act
        val result = mutableListOf<String>()
        useCase(request).collect { result.add(it) }

        // Assert
        assert(result.size == 1)
        assert(result[0] == "Event created successfully")
    }

    @Test
    fun `test invoke passes correct request parameters to repository`() = runTest {
        // Arrange
        val request = CreateEventApiRequest(
            slotId = "slot_123",
            customerName = "Alice Johnson",
            phoneNumber = "9876543210",
            slotTime = "10:00 - 12:00"
        )
        val message = "Booking confirmed"
        whenever(mockRepository.createEvent(request)).thenReturn(message)

        // Act
        val result = mutableListOf<String>()
        useCase(request).collect { result.add(it) }

        // Assert
        assert(result[0] == "Booking confirmed")
    }

    @Test
    fun `test invoke emits error when repository throws exception`() = runTest {
        // Arrange
        val request = CreateEventApiRequest(
            slotId = "1",
            customerName = "John Doe",
            phoneNumber = "9876543210",
            slotTime = "08:00 - 10:00"
        )
        val exception = IllegalStateException("Failed to create event")
        whenever(mockRepository.createEvent(request)).thenThrow(exception)

        // Act & Assert
        try {
            useCase(request).collect { }
            assert(false) { "Should have thrown exception" }
        } catch (e: Exception) {
            assert(e is IllegalStateException)
        }
    }

    @Test
    fun `test invoke returns repository response message`() = runTest {
        // Arrange
        val request = CreateEventApiRequest(
            slotId = "2",
            customerName = "Bob Smith",
            phoneNumber = "9123456789",
            slotTime = "14:00 - 16:00"
        )
        val responseMessage = "Your booking is confirmed with ID: XYZ123"
        whenever(mockRepository.createEvent(request)).thenReturn(responseMessage)

        // Act
        val result = mutableListOf<String>()
        useCase(request).collect { result.add(it) }

        // Assert
        assert(result[0] == "Your booking is confirmed with ID: XYZ123")
    }
}

