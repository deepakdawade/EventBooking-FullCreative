package com.example.eventbookingfullcreative.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.eventbookingfullcreative.ui.screen.bookingresult.BookingResultScreen
import com.example.eventbookingfullcreative.ui.screen.customerdetail.CustomerDetailsScreen
import com.example.eventbookingfullcreative.ui.screen.home.HomeScreen
import com.example.eventbookingfullcreative.ui.screen.slotselection.SlotSelectionScreen
import kotlinx.serialization.Serializable

sealed interface EventBookingRoutes {
    @Serializable
    object Home : EventBookingRoutes

    @Serializable
    data object SlotSelection : EventBookingRoutes

    @Serializable
    data class CustomerDetails(
        val slotId: String,
        val name: String,
        val startTime: String,
        val endTime: String
    ) : EventBookingRoutes

    @Serializable
    data class BookingResult(
        val isSuccess: Boolean,
        val message: String = ""
    ) : EventBookingRoutes
}

@Composable
internal fun EventBookingNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = EventBookingRoutes.Home,
        modifier = modifier
    ) {
        composable<EventBookingRoutes.Home> {
            HomeScreen(
                onBookEventClick = {
                    navController.navigate(EventBookingRoutes.SlotSelection)
                }
            )
        }

        composable<EventBookingRoutes.SlotSelection> {
            SlotSelectionScreen(
                onSlotSelected = { slot ->
                    navController.navigate(
                        EventBookingRoutes.CustomerDetails(
                            slotId = slot.slotId,
                            name = slot.name,
                            startTime = slot.startTime,
                            endTime = slot.endTime
                        )
                    )
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<EventBookingRoutes.CustomerDetails> { _ ->
            CustomerDetailsScreen(
                onBookingSuccess = { isSuccess, message ->
                    navController.navigate(
                        EventBookingRoutes.BookingResult(
                            isSuccess = isSuccess,
                            message = message
                        )
                    )
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<EventBookingRoutes.BookingResult> { backStackEntry ->
            val args = backStackEntry.toRoute<EventBookingRoutes.BookingResult>()
            BookingResultScreen(
                isSuccess = args.isSuccess,
                message = args.message,
                onHomeClick = {
                    navController.navigate(EventBookingRoutes.Home) {
                        popUpTo(EventBookingRoutes.Home) { inclusive = true }
                    }
                }
            )
        }
    }
}
