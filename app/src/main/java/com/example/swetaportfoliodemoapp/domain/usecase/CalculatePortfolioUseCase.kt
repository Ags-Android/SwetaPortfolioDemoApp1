package com.example.swetaportfoliodemoapp.domain.usecase

import com.example.swetaportfoliodemoapp.domain.model.Holding
import com.example.swetaportfoliodemoapp.domain.model.PortfolioSummary
import javax.inject.Inject

class CalculatePortfolioUseCase @Inject constructor() {
    fun execute(holdings: List<Holding>): PortfolioSummary {
        //all calculations
        val currentValue = holdings.sumOf { it.ltp * it.quantity }
        val totalInvestment = holdings.sumOf { it.avgPrice * it.quantity }
        val totalPnL = currentValue - totalInvestment
        val todaysPnL = holdings.sumOf { (it.close - it.ltp) * it.quantity }
        return PortfolioSummary(currentValue, totalInvestment, totalPnL, todaysPnL)
    }
}
