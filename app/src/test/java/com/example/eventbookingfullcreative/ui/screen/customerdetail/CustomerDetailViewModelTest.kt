package com.example.eventbookingfullcreative.ui.screen.customerdetail

import androidx.lifecycle.SavedStateHandle
import com.example.eventbookingfullcreative.domain.CreateEventUseCase
import com.example.eventbookingfullcreative.ui.EventBookingRoutes
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.MockitoAnnotations

class CustomerDetailViewModelTest {

    @Mock
    private lateinit var mockCreateEventUseCase: CreateEventUseCase

    private lateinit var viewModel: CustomerDetailViewModel

    private val testArgs = EventBookingRoutes.CustomerDetails(
        slotId = "slot_1",
        name = "Morning Slot",
        startTime = "08:00",
        endTime = "10:00"
    )

    @Before
    fun setUp() {
        MockitoAnnotations.openMocks(this)
        // Create ViewModel with empty SavedStateHandle (init block will fail gracefully)
        val savedStateHandle = SavedStateHandle()
        viewModel = CustomerDetailViewModel(savedStateHandle, mockCreateEventUseCase)
        // Initialize with test args directly
        viewModel.initializeWithArgs(testArgs)
    }

    @Test
    fun `test initial uiState has slot info from args`() {
        // Assert
        val state = viewModel.uiState.value
        assert(state.selectedSlot != null)
        assert(state.selectedSlot?.slotId == "slot_1")
        assert(state.selectedSlot?.name == "Morning Slot")
    }

    @Test
    fun `test updateCustomerName updates customer name in state`() {
        // Act
        viewModel.updateCustomerName("John Doe")

        // Assert
        assert(viewModel.uiState.value.customerName == "John Doe")
    }

    @Test
    fun `test updatePhoneNumber updates phone number in state`() {
        // Act
        viewModel.updatePhoneNumber("9876543210")

        // Assert
        assert(viewModel.uiState.value.phoneNumber == "9876543210")
    }

    @Test
    fun `test resetSuccess clears success state`() {
        // Arrange
        viewModel.updateCustomerName("John Doe")
        viewModel.updatePhoneNumber("9876543210")

        // Act
        viewModel.resetSuccess()

        // Assert
        val newState = viewModel.uiState.value
        assert(!newState.success)
        assert(newState.successMessage.isEmpty())
    }

    @Test
    fun `test form validation with valid data`() {
        // Act
        viewModel.updateCustomerName("John Doe")
        viewModel.updatePhoneNumber("9876543210")

        // Assert
        val state = viewModel.uiState.value
        assert(state.isFormValid)
    }

    @Test
    fun `test form validation fails with invalid name`() {
        // Act
        viewModel.updateCustomerName("123Invalid")
        viewModel.updatePhoneNumber("9876543210")

        // Assert
        val state = viewModel.uiState.value
        assert(!state.isFormValid)
    }

    @Test
    fun `test form validation fails with invalid phone number`() {
        // Act
        viewModel.updateCustomerName("John Doe")
        viewModel.updatePhoneNumber("1234567890")

        // Assert
        val state = viewModel.uiState.value
        assert(!state.isFormValid)
    }

    @Test
    fun `test form validation fails with empty customer name`() {
        // Act
        viewModel.updateCustomerName("")
        viewModel.updatePhoneNumber("9876543210")

        // Assert
        val state = viewModel.uiState.value
        assert(!state.isFormValid)
    }

    @Test
    fun `test multiple customer name updates`() {
        // Act & Assert
        viewModel.updateCustomerName("John")
        assert(viewModel.uiState.value.customerName == "John")

        viewModel.updateCustomerName("John Doe")
        assert(viewModel.uiState.value.customerName == "John Doe")

        viewModel.updateCustomerName("Jane Smith")
        assert(viewModel.uiState.value.customerName == "Jane Smith")
    }

    @Test
    fun `test phone number validation accepts valid formats`() {
        // Arrange
        viewModel.updateCustomerName("John Doe")

        // Act & Assert
        viewModel.updatePhoneNumber("9876543210")
        assert(viewModel.uiState.value.isFormValid)

        viewModel.updatePhoneNumber("9123456789")
        assert(viewModel.uiState.value.isFormValid)

        viewModel.updatePhoneNumber("8765432109")
        assert(viewModel.uiState.value.isFormValid)
    }

    @Test
    fun `test phone number validation rejects phone starting with invalid digit`() {
        // Arrange
        viewModel.updateCustomerName("John Doe")

        // Act
        viewModel.updatePhoneNumber("1234567890")

        // Assert
        assert(!viewModel.uiState.value.isFormValid)
    }
}

