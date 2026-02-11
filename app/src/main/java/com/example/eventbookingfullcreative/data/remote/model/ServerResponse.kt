package com.example.eventbookingfullcreative.data.remote.model

data class ServerResponse<T>(
    val status: String = "",
    val message: String? = null,
    val data: T? = null
) {
    val isSuccess = status == "success"
}
