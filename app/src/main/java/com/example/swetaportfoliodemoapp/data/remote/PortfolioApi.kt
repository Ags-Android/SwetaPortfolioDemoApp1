package com.example.swetaportfoliodemoapp.data.remote


import com.example.swetaportfoliodemoapp.domain.model.Holding
import retrofit2.http.GET

interface PortfolioApi {
    @GET("/")
    suspend fun getHoldings(): HoldingResponse
}
