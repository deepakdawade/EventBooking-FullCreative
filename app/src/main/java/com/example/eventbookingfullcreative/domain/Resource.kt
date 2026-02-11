package com.example.eventbookingfullcreative.domain

sealed class Resource<out T> {
    data class Success<T>(val data: T) : Resource<T>()

    data class Error(val exception: Exception) : Resource<Nothing>()

    object Loading : Resource<Nothing>()
}

