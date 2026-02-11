package com.example.eventbookingfullcreative.di

import com.example.eventbookingfullcreative.repository.EventBookingRepository
import com.example.eventbookingfullcreative.repository.EventBookingRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Singleton
    @Provides
    fun provideEventBookingRepository(
        repository: EventBookingRepositoryImpl
    ): EventBookingRepository = repository

}