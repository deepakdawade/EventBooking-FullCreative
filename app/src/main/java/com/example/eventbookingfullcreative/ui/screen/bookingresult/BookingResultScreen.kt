package com.example.eventbookingfullcreative.ui.screen.bookingresult

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.eventbookingfullcreative.R
import kotlinx.coroutines.delay

@Composable
fun BookingResultScreen(
    isSuccess: Boolean,
    message: String = "",
    onHomeClick: () -> Unit
) {
    val scale = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        // Animate icon scale
        scale.animateTo(1f, animationSpec = tween(durationMillis = 500))
        // Wait 3 seconds then navigate home
        delay(3000)
        onHomeClick()
    }

    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            imageVector = if (isSuccess) Icons.Filled.CheckCircle else Icons.Outlined.Close,
            contentDescription = if (isSuccess) "Success" else "Error",
            modifier = Modifier
                .size(120.dp)
                .graphicsLayer(scaleX = scale.value, scaleY = scale.value),
            tint = if (isSuccess) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = if (isSuccess) {
                stringResource(R.string.booking_successful)
            } else {
                stringResource(R.string.booking_failed)
            },
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = message.ifEmpty {
                if (isSuccess) {
                    stringResource(R.string.event_booked_successfully)
                } else {
                    stringResource(R.string.booking_failed_try_again)
                }
            },
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(R.string.redirecting_to_home),
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.outline
        )
    }
}

