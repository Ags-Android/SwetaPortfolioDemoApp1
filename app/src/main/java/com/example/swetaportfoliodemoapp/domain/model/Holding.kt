package com.example.swetaportfoliodemoapp.domain.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "holdings")
data class Holding(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val symbol: String,
    val quantity: Int,
    val avgPrice: Double,
    val ltp: Double,
    val close: Double

)
data class HoldingUI(
    val symbol: String,
    val quantityText : String,
    val ltpText: String,
    val avgPriceText: String,
    val pnlText: String,
    val pnlColor: Int
)