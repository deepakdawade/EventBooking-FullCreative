package com.example.eventbookingfullcreative.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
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

        composable<EventBookingRoutes.CustomerDetails> { backStackEntry ->
            CustomerDetailsScreen(
                onBookingSuccess = {
                    navController.navigate(EventBookingRoutes.Home) {
                        popUpTo(EventBookingRoutes.Home) { inclusive = true }
                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}