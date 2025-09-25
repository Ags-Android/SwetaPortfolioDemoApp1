package com.example.swetaportfoliodemoapp.domain.repository

import com.example.swetaportfoliodemoapp.data.local.HoldingDao
import com.example.swetaportfoliodemoapp.data.remote.PortfolioApi
import com.example.swetaportfoliodemoapp.domain.model.Holding
import javax.inject.Inject

interface PortfolioRepository {
    suspend fun getHoldings(): List<Holding>
}