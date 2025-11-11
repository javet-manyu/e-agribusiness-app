package com.example.eagribusinessapp.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.eagribusinessapp.data.dao.CropListingDao
import com.example.eagribusinessapp.data.dao.UserDao
import com.example.eagribusinessapp.data.model.CropListing
import com.example.eagribusinessapp.data.model.User

@Database(entities = [User::class, CropListing::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun cropListingDao(): CropListingDao
}
