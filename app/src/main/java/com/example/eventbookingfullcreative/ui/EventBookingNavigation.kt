package com.example.eventbookingfullcreative.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

sealed interface EventBookingRoutes {
    object Home : EventBookingRoutes
    object SlotSelection : EventBookingRoutes
    object CustomerDetails : EventBookingRoutes
}

@Composable
internal fun EventBookingNavigation(modifier: Modifier = Modifier) {

}