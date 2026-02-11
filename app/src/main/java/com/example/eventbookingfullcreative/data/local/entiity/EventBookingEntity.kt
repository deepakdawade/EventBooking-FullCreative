package com.example.eventbookingfullcreative.data.local.entiity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "event_booking")
data class EventBookingEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val slotId: String,
    val customerName: String,
    val phoneNumber: String,
    val slotTime: String,
    val createdAt: Long = System.currentTimeMillis()
)
