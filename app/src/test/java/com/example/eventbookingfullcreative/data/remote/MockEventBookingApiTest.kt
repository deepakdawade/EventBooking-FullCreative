package com.example.eventbookingfullcreative.data.remote

import com.example.eventbookingfullcreative.data.remote.model.request.CreateEventApiRequest
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit
import kotlin.test.assertEquals

class MockEventBookingApiTest {
    private lateinit var api: EventBookingApiService

    @Before
    fun setup() {
        val json = Json {
            ignoreUnknownKeys = true
            isLenient = true
        }

        val okHttpClient = OkHttpClient.Builder()
            .addInterceptor(MockInterceptor())
            .build()

        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.example.com/")
            .client(okHttpClient)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()

        api = retrofit.create(EventBookingApiService::class.java)
    }

    @Test
    fun getAvailableSlots_returnsCorrectData() = runTest {
        // Act
        val response = api.getAvailableSlots()
        val list = response.data.orEmpty()
        // Assert
        assertEquals("success", response.status)
        assertEquals(4, list.size)
        assertEquals("SLOT001", list[0].slotId)
        assertEquals("Morning Slot", list[0].name)
        assertEquals("09:00", list[0].startTime)
        assertEquals("10:00", list[0].endTime)
    }

    @Test
    fun createEvent_validData_returnsSuccess() = runTest {
        // Arrange
        val request = CreateEventApiRequest("John Doe", "1234567890", "SLOT001")

        // Act
        val response = api.createEvent(request)

        // Assert
        assertEquals("success", response.status)
        assertEquals("Event created successfully", response.message)
    }

    @Test
    fun getAvailableSlots_statusIsSuccess() = runTest {
        // Act
        val response = api.getAvailableSlots()

        // Assert
        assertEquals("success", response.status)
        assertEquals("Available slots fetched successfully", response.message)
    }

    @Test
    fun getAvailableSlots_hasAllSlots() = runTest {
        // Act
        val response = api.getAvailableSlots()
        val slots = response.data.orEmpty()

        // Assert
        assertEquals(4, slots.size)
        assertEquals(listOf("SLOT001", "SLOT002", "SLOT003", "SLOT004"),
                    slots.map { it.slotId })
    }
}

