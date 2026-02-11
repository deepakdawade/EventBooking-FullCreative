package com.example.eventbookingfullcreative.data.local

import com.example.eventbookingfullcreative.data.local.dao.EventBookingDao

abstract class AppDatabase {
    abstract fun eventBookingDao(): EventBookingDao
}