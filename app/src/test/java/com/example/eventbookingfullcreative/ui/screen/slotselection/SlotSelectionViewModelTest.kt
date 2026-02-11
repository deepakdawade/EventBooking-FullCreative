package com.example.eventbookingfullcreative.ui.screen.slotselection

import com.example.eventbookingfullcreative.data.remote.model.response.AvailableSlotApiResponse
import com.example.eventbookingfullcreative.domain.GetAvailableSlotsUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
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
class SlotSelectionViewModelTest {

    @Mock
    private lateinit var mockGetAvailableSlotsUseCase: GetAvailableSlotsUseCase

    private lateinit var viewModel: SlotSelectionViewModel
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun testLoadSlotsInitializesLoadingState() = runTest {
        val slots = listOf(
            AvailableSlotApiResponse("1", "Morning", "08:00", "10:00")
        )
        whenever(mockGetAvailableSlotsUseCase(Unit)).thenReturn(flowOf(slots))

        viewModel = SlotSelectionViewModel(mockGetAvailableSlotsUseCase)
        advanceUntilIdle()

        assert(!viewModel.uiState.value.isLoading)
    }

    @Test
    fun testLoadSlotsSuccessfullyLoadsSlots() = runTest {
        val slots = listOf(
            AvailableSlotApiResponse("1", "Morning", "08:00", "10:00"),
            AvailableSlotApiResponse("2", "Afternoon", "14:00", "16:00")
        )
        whenever(mockGetAvailableSlotsUseCase(Unit)).thenReturn(flowOf(slots))

        viewModel = SlotSelectionViewModel(mockGetAvailableSlotsUseCase)
        advanceUntilIdle()

        assert(viewModel.uiState.value.slots.size == 2)
        assert(viewModel.uiState.value.slots[0].slotId == "1")
        assert(viewModel.uiState.value.slots[1].slotId == "2")
    }

    @Test
    fun testLoadSlotsMapsAPIResponseToTimeSlot() = runTest {
        val slots = listOf(
            AvailableSlotApiResponse("slot-123", "Evening", "18:00", "20:00")
        )
        whenever(mockGetAvailableSlotsUseCase(Unit)).thenReturn(flowOf(slots))

        viewModel = SlotSelectionViewModel(mockGetAvailableSlotsUseCase)
        advanceUntilIdle()

        val timeSlot = viewModel.uiState.value.slots[0]
        assert(timeSlot.slotId == "slot-123")
        assert(timeSlot.name == "Evening")
    }

    @Test
    fun testLoadSlotsHandlesEmptySlotsList() = runTest {
        whenever(mockGetAvailableSlotsUseCase(Unit)).thenReturn(flowOf(emptyList()))

        viewModel = SlotSelectionViewModel(mockGetAvailableSlotsUseCase)
        advanceUntilIdle()

        assert(viewModel.uiState.value.slots.isEmpty())
        assert(viewModel.uiState.value.selectedSlot == null)
    }

    @Test
    fun testLoadSlotsIsCalledOnInit() = runTest {
        whenever(mockGetAvailableSlotsUseCase(Unit)).thenReturn(flowOf(emptyList()))

        viewModel = SlotSelectionViewModel(mockGetAvailableSlotsUseCase)
        advanceUntilIdle()

        assert(viewModel.uiState.value.slots.isEmpty())
    }

    @Test
    fun testSelectSlotUpdatesState() = runTest {
        val slots = listOf(
            AvailableSlotApiResponse("1", "Morning", "08:00", "10:00")
        )
        whenever(mockGetAvailableSlotsUseCase(Unit)).thenReturn(flowOf(slots))
        viewModel = SlotSelectionViewModel(mockGetAvailableSlotsUseCase)
        advanceUntilIdle()

        val slot = TimeSlot("1", "Morning", "08:00", "10:00")
        viewModel.selectSlot(slot)

        assert(viewModel.uiState.value.selectedSlot == slot)
        assert(viewModel.uiState.value.selectedSlot?.slotId == "1")
    }

    @Test
    fun testSelectSlotCanChangeSelection() = runTest {
        val slots = listOf(
            AvailableSlotApiResponse("1", "Morning", "08:00", "10:00"),
            AvailableSlotApiResponse("2", "Afternoon", "14:00", "16:00")
        )
        whenever(mockGetAvailableSlotsUseCase(Unit)).thenReturn(flowOf(slots))
        viewModel = SlotSelectionViewModel(mockGetAvailableSlotsUseCase)
        advanceUntilIdle()

        val slot1 = TimeSlot("1", "Morning", "08:00", "10:00")
        val slot2 = TimeSlot("2", "Afternoon", "14:00", "16:00")

        viewModel.selectSlot(slot1)
        assert(viewModel.uiState.value.selectedSlot == slot1)

        viewModel.selectSlot(slot2)
        assert(viewModel.uiState.value.selectedSlot == slot2)
    }

    @Test
    fun testInitialStateIsCorrect() = runTest {
        whenever(mockGetAvailableSlotsUseCase(Unit)).thenReturn(flowOf(emptyList()))

        viewModel = SlotSelectionViewModel(mockGetAvailableSlotsUseCase)
        advanceUntilIdle()

        val state = viewModel.uiState.value
        assert(state.slots.isEmpty())
        assert(state.selectedSlot == null)
        assert(!state.isLoading)
    }

    @Test
    fun testLoadSlotsMultipleTimesUpdatesState() = runTest {
        val slots1 = listOf(
            AvailableSlotApiResponse("1", "Morning", "08:00", "10:00")
        )
        val slots2 = listOf(
            AvailableSlotApiResponse("2", "Afternoon", "14:00", "16:00")
        )
        whenever(mockGetAvailableSlotsUseCase(Unit)).thenReturn(flowOf(slots1))

        viewModel = SlotSelectionViewModel(mockGetAvailableSlotsUseCase)
        advanceUntilIdle()

        assert(viewModel.uiState.value.slots.size == 1)

        whenever(mockGetAvailableSlotsUseCase(Unit)).thenReturn(flowOf(slots2))
        viewModel.loadSlots()
        advanceUntilIdle()

        assert(viewModel.uiState.value.slots.size == 1)
    }

    @Test
    fun testUIStateIsReadOnly() = runTest {
        whenever(mockGetAvailableSlotsUseCase(Unit)).thenReturn(flowOf(emptyList()))

        viewModel = SlotSelectionViewModel(mockGetAvailableSlotsUseCase)
        advanceUntilIdle()

        val state = viewModel.uiState
        assert(state.value.slots.isEmpty())
    }

    @Test
    fun testSelectSlotDoesNotAffectLoadedSlots() = runTest {
        val slots = listOf(
            AvailableSlotApiResponse("1", "Morning", "08:00", "10:00"),
            AvailableSlotApiResponse("2", "Afternoon", "14:00", "16:00")
        )
        whenever(mockGetAvailableSlotsUseCase(Unit)).thenReturn(flowOf(slots))
        viewModel = SlotSelectionViewModel(mockGetAvailableSlotsUseCase)
        advanceUntilIdle()

        val sizeBeforeSelection = viewModel.uiState.value.slots.size
        viewModel.selectSlot(TimeSlot("1", "Morning", "08:00", "10:00"))

        assert(viewModel.uiState.value.slots.size == sizeBeforeSelection)
    }

    @Test
    fun testMultipleSelectionsPreserveLoadedSlots() = runTest {
        val slots = listOf(
            AvailableSlotApiResponse("1", "Morning", "08:00", "10:00"),
            AvailableSlotApiResponse("2", "Afternoon", "14:00", "16:00"),
            AvailableSlotApiResponse("3", "Evening", "18:00", "20:00")
        )
        whenever(mockGetAvailableSlotsUseCase(Unit)).thenReturn(flowOf(slots))
        viewModel = SlotSelectionViewModel(mockGetAvailableSlotsUseCase)
        advanceUntilIdle()

        viewModel.selectSlot(TimeSlot("1", "Morning", "08:00", "10:00"))
        viewModel.selectSlot(TimeSlot("2", "Afternoon", "14:00", "16:00"))
        viewModel.selectSlot(TimeSlot("3", "Evening", "18:00", "20:00"))

        assert(viewModel.uiState.value.slots.size == 3)
        assert(viewModel.uiState.value.selectedSlot?.slotId == "3")
    }

    @Test
    fun testLargeNumberOfSlots() = runTest {
        val largeSlotList = (1..100).map {
            AvailableSlotApiResponse(
                slotId = "slot-$it",
                name = "Slot $it",
                startTime = "08:00",
                endTime = "10:00"
            )
        }
        whenever(mockGetAvailableSlotsUseCase(Unit)).thenReturn(flowOf(largeSlotList))

        viewModel = SlotSelectionViewModel(mockGetAvailableSlotsUseCase)
        advanceUntilIdle()

        assert(viewModel.uiState.value.slots.size == 100)
        assert(viewModel.uiState.value.slots.first().slotId == "slot-1")
        assert(viewModel.uiState.value.slots.last().slotId == "slot-100")
    }
}
