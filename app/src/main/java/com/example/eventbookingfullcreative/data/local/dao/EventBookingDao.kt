package com.example.eventbookingfullcreative.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.eventbookingfullcreative.data.local.entiity.EventBookingEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EventBookingDao {
    @Query("SELECT * FROM event_booking ORDER BY createdAt DESC")
    fun getAllEvents(): Flow<List<EventBookingEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEvent(event: EventBookingEntity): Long

    @Query("DELETE FROM event_booking WHERE slotId = :eventId")
    suspend fun deleteEvent(eventId: String)

    @Query("DELETE FROM event_booking")
    suspend fun deleteAllEvents()
}