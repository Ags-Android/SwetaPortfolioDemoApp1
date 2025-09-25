package com.example.swetaportfoliodemoapp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.swetaportfoliodemoapp.domain.model.Holding

@Database(entities = [Holding::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun holdingDao(): HoldingDao
}