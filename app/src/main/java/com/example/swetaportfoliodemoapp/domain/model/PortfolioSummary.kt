package com.example.swetaportfoliodemoapp.domain.model

data class PortfolioSummary(
    val currentValue: Double,
    val totalInvestment: Double,
    val totalPnL: Double,
    val todaysPnL: Double
)

data class PortfolioSummaryUI(
    val currentValue: String,
    val totalInvestment: String,
    val totalPnL: String,
    val todaysPnL: String,
    val totalPnLColor: Int,
    val todaysPnLColor: Int
)