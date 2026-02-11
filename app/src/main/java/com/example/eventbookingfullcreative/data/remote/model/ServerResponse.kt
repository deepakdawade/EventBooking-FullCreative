package com.example.eventbookingfullcreative.data.remote.model

import android.annotation.SuppressLint
import kotlinx.serialization.Serializable

@SuppressLint("UnsafeOptInUsageError")
@Serializable
data class ServerResponse<T>(
    val status: String = "",
    val message: String? = null,
    val data: T? = null
) {
    val isSuccess = status == "success"
    val dataOrThrow: T? by lazy { if(isSuccess) data else error(message.orEmpty()) }
}
