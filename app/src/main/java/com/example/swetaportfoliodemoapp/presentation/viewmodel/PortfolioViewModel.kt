package com.example.swetaportfoliodemoapp.presentation.viewmodel

import android.R
import android.graphics.Color
import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.swetaportfoliodemoapp.domain.model.Holding
import com.example.swetaportfoliodemoapp.domain.model.HoldingUI
import com.example.swetaportfoliodemoapp.domain.model.PortfolioSummary
import com.example.swetaportfoliodemoapp.domain.model.PortfolioSummaryUI
import com.example.swetaportfoliodemoapp.domain.repository.PortfolioRepository
import com.example.swetaportfoliodemoapp.domain.usecase.CalculatePortfolioUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PortfolioViewModel @Inject constructor(
    private val repository: PortfolioRepository
) : ViewModel() {

    private val _holdings = MutableLiveData<List<HoldingUI>>()
    val holdings: LiveData<List<HoldingUI>> = _holdings

    val summary = MediatorLiveData<PortfolioSummaryUI>()

    fun loadPortfolio() {
        viewModelScope.launch {
            val data = repository.getHoldings()
            val uiData = data.map { h ->
                val pnl = (h.ltp - h.avgPrice) * h.quantity
                HoldingUI(
                    symbol = h.symbol,
                    quantityText = " Net QTY: ${h.quantity}",
                    ltpText = "LTP : ₹${String.format("%.2f", h.ltp)}",
                    avgPriceText = "₹${String.format("%.2f", h.avgPrice)}",
                    pnlText = "P&L: ₹${String.format("%.2f", pnl)}",
                    pnlColor = if (pnl >= 0) Color.parseColor("#388E3C") // green
                    else Color.parseColor("#D32F2F") // red

                )
            }
            _holdings.postValue(uiData)
            calculateSummary(data)
        }
    }

    private fun calculateSummary(holdings: List<Holding>) {
        val currentValue = holdings.sumOf { it.ltp * it.quantity }
        val totalInvestment = holdings.sumOf { it.avgPrice * it.quantity }
        val totalPnL = currentValue - totalInvestment
        val todaysPnL = holdings.sumOf { (it.close - it.ltp) * it.quantity }

        summary.postValue(
            PortfolioSummaryUI(
                currentValue = "₹${String.format("%.2f", currentValue)}",
                totalInvestment = "₹${String.format("%.2f", totalInvestment)}",
                totalPnL = "₹${String.format("%.2f", totalPnL)}",
                todaysPnL = "₹${String.format("%.2f", todaysPnL)}",
                totalPnLColor = if (totalPnL >= 0) Color.parseColor("#388E3C") else Color.parseColor("#D32F2F"),
                todaysPnLColor = if (todaysPnL >= 0) Color.parseColor("#388E3C") else Color.parseColor("#D32F2F")
            )
        )
    }
}