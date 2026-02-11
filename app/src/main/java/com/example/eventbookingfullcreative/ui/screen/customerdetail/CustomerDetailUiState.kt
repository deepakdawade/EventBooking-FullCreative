package com.example.eventbookingfullcreative.ui.screen.customerdetail

import androidx.compose.runtime.Immutable
import com.example.eventbookingfullcreative.ui.screen.slotselection.TimeSlot

@Immutable
data class CustomerDetailUiState(
    val customerName: String = "",
    val phoneNumber: String = "",
    val selectedSlot: TimeSlot? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false,
    val successMessage: String = ""
) {

    fun isValidName(): Boolean {
        val regex = Regex("^[A-Za-z]+([ .-][A-Za-z]+)*$")
        return regex.matches(customerName.trim())
    }

    fun isValidPhone(): Boolean {
        val regex = Regex("^[6-9]\\d{9}$")
        return regex.matches(phoneNumber)
    }
    val isFormValid: Boolean
        get() {
            return !isLoading && customerName.isNotBlank() && isValidName() && phoneNumber.isNotBlank() && isValidPhone() && selectedSlot != null
        }

}