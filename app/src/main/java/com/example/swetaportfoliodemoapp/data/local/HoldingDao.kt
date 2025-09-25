package com.example.swetaportfoliodemoapp.data.local


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.swetaportfoliodemoapp.domain.model.Holding

@Dao
interface HoldingDao {
    @Query("SELECT * FROM holdings")
    suspend fun getAll(): List<Holding>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(holdings: List<Holding>)

    @Query("DELETE FROM holdings")
    suspend fun clearAll()
}