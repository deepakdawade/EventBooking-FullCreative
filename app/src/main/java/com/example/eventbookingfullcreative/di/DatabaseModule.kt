package com.example.eventbookingfullcreative.di

import android.content.Context
import androidx.room.Room
import com.example.eventbookingfullcreative.data.local.AppDatabase
import com.example.eventbookingfullcreative.data.local.dao.EventBookingDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Singleton
    @Provides
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "event_booking_database"
        ).build()
    }

    @Singleton
    @Provides
    fun provideEventBookingDao(database: AppDatabase): EventBookingDao {
        return database.eventBookingDao()
    }
}
