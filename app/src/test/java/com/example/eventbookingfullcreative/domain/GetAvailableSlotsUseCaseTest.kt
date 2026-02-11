package com.example.eventbookingfullcreative.domain

import com.example.eventbookingfullcreative.data.remote.model.response.AvailableSlotApiResponse
import com.example.eventbookingfullcreative.repository.EventBookingRepository
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.whenever

class GetAvailableSlotsUseCaseTest {

    @Mock
    private lateinit var mockRepository: EventBookingRepository

    private lateinit var useCase: GetAvailableSlotsUseCase

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        useCase = GetAvailableSlotsUseCase(mockRepository)
    }

    @Test
    fun `test invoke returns list of available slots`() = runTest {
        // Arrange
        val slots = listOf(
            AvailableSlotApiResponse("1", "Morning", "08:00", "10:00"),
            AvailableSlotApiResponse("2", "Afternoon", "14:00", "16:00")
        )
        whenever(mockRepository.getAvailableSlots()).thenReturn(slots)

        // Act
        val result = mutableListOf<List<AvailableSlotApiResponse>>()
        useCase(Unit).collect { result.add(it) }

        // Assert
        assert(result.size == 1)
        assert(result[0].size == 2)
        assert(result[0][0].slotId == "1")
        assert(result[0][1].slotId == "2")
    }

    @Test
    fun `test invoke with Unit parameter returns slots from repository`() = runTest {
        // Arrange
        val expectedSlots = listOf(
            AvailableSlotApiResponse("slot1", "Slot 1", "07:00", "09:00"),
            AvailableSlotApiResponse("slot2", "Slot 2", "10:00", "12:00"),
            AvailableSlotApiResponse("slot3", "Slot 3", "15:00", "17:00")
        )
        whenever(mockRepository.getAvailableSlots()).thenReturn(expectedSlots)

        // Act
        val result = mutableListOf<List<AvailableSlotApiResponse>>()
        useCase(Unit).collect { result.add(it) }

        // Assert
        assert(result[0].size == 3)
        assert(result[0][0].name == "Slot 1")
        assert(result[0][2].endTime == "17:00")
    }

    @Test
    fun `test invoke returns empty list when repository returns empty`() = runTest {
        // Arrange
        whenever(mockRepository.getAvailableSlots()).thenReturn(emptyList())

        // Act
        val result = mutableListOf<List<AvailableSlotApiResponse>>()
        useCase(Unit).collect { result.add(it) }

        // Assert
        assert(result.size == 1)
        assert(result[0].isEmpty())
    }
}

