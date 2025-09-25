package com.example.swetaportfoliodemoapp.data.remote

import com.example.swetaportfoliodemoapp.domain.model.Holding

data class HoldingResponse(
    val data: HoldingData
)

data class HoldingData(
    val userHolding: List<Holding>
)