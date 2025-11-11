package com.example.eagribusinessapp

import android.app.Application
import androidx.room.Room
import com.example.eagribusinessapp.data.database.AppDatabase

class AppApplication : Application() {
    lateinit var database: AppDatabase
        private set

    override fun onCreate() {
        super.onCreate()
        database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "eagribusiness_db"
        ).build()
    }
}
