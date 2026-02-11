package com.example.eventbookingfullcreative.ui.screen.home

import com.example.eventbookingfullcreative.data.local.entiity.EventBookingEntity
import com.example.eventbookingfullcreative.domain.DeleteEventBookingUseCase
import com.example.eventbookingfullcreative.domain.ObserveEventBookings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    @Mock
    private lateinit var mockObserveEventBookings: ObserveEventBookings
    @Mock
    private lateinit var deleteEventBookingUseCase: DeleteEventBookingUseCase

    private lateinit var viewModel: HomeViewModel

    @OptIn(ExperimentalCoroutinesApi::class)
    private val testDispatcher = StandardTestDispatcher()

    @Before
    @OptIn(ExperimentalCoroutinesApi::class)
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        MockitoAnnotations.openMocks(this)
    }

    @After
    @OptIn(ExperimentalCoroutinesApi::class)
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `test initial uiState has empty events list`() = runTest {
        // Arrange
        whenever(mockObserveEventBookings.invoke()).thenReturn(flowOf(emptyList()))
        whenever(deleteEventBookingUseCase.invoke(1L)).thenReturn(emptyFlow())

        // Act
        viewModel = HomeViewModel(mockObserveEventBookings,deleteEventBookingUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        assert(viewModel.uiState.value.events.isEmpty())
    }

    @Test
    fun `test loadEvents updates uiState with events`() = runTest {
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
        whenever(mockObserveEventBookings.invoke()).thenReturn(flowOf(events))

        // Act
        viewModel = HomeViewModel(mockObserveEventBookings,deleteEventBookingUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        val state = viewModel.uiState.value
        assert(state.events.size == 2)
        assert(state.events[0].customerName == "John Doe")
        assert(state.events[0].phoneNumber == "9876543210")
        assert(state.events[1].customerName == "Jane Smith")
        assert(state.events[1].phoneNumber == "9123456789")
    }

    @Test
    fun `test loadEvents maps EventBookingEntity to Event correctly`() = runTest {
        // Arrange
        val entity = EventBookingEntity(
            id = 1,
            slotId = "slot_123",
            customerName = "Alice Johnson",
            phoneNumber = "9876543210",
            slotTime = "10:00 - 12:00",
            createdAt = System.currentTimeMillis()
        )
        whenever(mockObserveEventBookings.invoke()).thenReturn(flowOf(listOf(entity)))

        // Act
        viewModel = HomeViewModel(mockObserveEventBookings,deleteEventBookingUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        val mappedEvent = viewModel.uiState.value.events[0]
        assert(mappedEvent.slotId == "slot_123")
        assert(mappedEvent.customerName == "Alice Johnson")
        assert(mappedEvent.phoneNumber == "9876543210")
        assert(mappedEvent.slotTime == "10:00 - 12:00")
    }

    @Test
    fun `test loadEvents with empty list updates uiState to empty events`() = runTest {
        // Arrange
        whenever(mockObserveEventBookings.invoke()).thenReturn(flowOf(emptyList()))

        // Act
        viewModel = HomeViewModel(mockObserveEventBookings,deleteEventBookingUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        assert(viewModel.uiState.value.events.isEmpty())
    }

    @Test
    fun `test loadEvents preserves event data integrity`() = runTest {
        // Arrange
        val events = listOf(
            EventBookingEntity(
                id = 1,
                slotId = "slot_1",
                customerName = "Event One",
                phoneNumber = "1234567890",
                slotTime = "09:00 - 11:00"
            ),
            EventBookingEntity(
                id = 2,
                slotId = "slot_2",
                customerName = "Event Two",
                phoneNumber = "0987654321",
                slotTime = "15:00 - 17:00"
            ),
            EventBookingEntity(
                id = 3,
                slotId = "slot_3",
                customerName = "Event Three",
                phoneNumber = "5555555555",
                slotTime = "11:00 - 13:00"
            )
        )
        whenever(mockObserveEventBookings.invoke()).thenReturn(flowOf(events))

        // Act
        viewModel = HomeViewModel(mockObserveEventBookings,deleteEventBookingUseCase)
        testDispatcher.scheduler.advanceUntilIdle()

        // Assert
        val uiEvents = viewModel.uiState.value.events
        assert(uiEvents.size == 3)
        assert(uiEvents[0].slotId == "slot_1")
        assert(uiEvents[1].slotId == "slot_2")
        assert(uiEvents[2].slotId == "slot_3")
        assert(uiEvents[0].customerName == "Event One")
        assert(uiEvents[1].customerName == "Event Two")
        assert(uiEvents[2].customerName == "Event Three")
    }
}

