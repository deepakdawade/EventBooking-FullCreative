package com.example.eventbookingfullcreative.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.eventbookingfullcreative.data.local.dao.EventBookingDao
import com.example.eventbookingfullcreative.data.local.entiity.EventBookingEntity

@Database(
    entities = [EventBookingEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase: RoomDatabase() {
    abstract fun eventBookingDao(): EventBookingDao
}