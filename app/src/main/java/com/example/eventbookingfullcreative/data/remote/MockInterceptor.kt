package com.example.eventbookingfullcreative.data.remote

import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import kotlin.text.contains
import kotlin.text.trimIndent

class MockInterceptor : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val path = request.url.encodedPath

        return when {
            path.contains("slots") -> {
                val jsonResponse = """
                    {
                        "status": "success",
                        "message": "Available slots fetched successfully",
                        "data": [
                            {
                                "slotId": "SLOT001",
                                "name": "Morning Slot",
                                "startTime": "09:00",
                                "endTime": "10:00"
                            },
                            {
                                "slotId": "SLOT002",
                                "name": "Late Morning Slot",
                                "startTime": "10:00",
                                "endTime": "11:00"
                            },
                            {
                                "slotId": "SLOT003",
                                "name": "Afternoon Slot",
                                "startTime": "14:00",
                                "endTime": "15:00"
                            },
                            {
                                "slotId": "SLOT004",
                                "name": "Evening Slot",
                                "startTime": "16:00",
                                "endTime": "17:00"
                            }
                        ]
                    }
                """.trimIndent()
                buildResponse(request, 200, jsonResponse)
            }
            path.contains("events") -> {
                val jsonResponse = """
                    {
                        "status": "success",
                        "message": "Event created successfully"
                    }
                """.trimIndent()
                buildResponse(request, 201, jsonResponse)
            }
            else -> chain.proceed(request)
        }
    }

    private fun buildResponse(request: Request, code: Int, jsonBody: String): Response {
        return Response.Builder()
            .code(code)
            .message("OK")
            .request(request)
            .protocol(Protocol.HTTP_1_1)
            .body(jsonBody.toResponseBody("application/json".toMediaType()))
            .build()
    }
}

