package com.example.swetaportfoliodemoapp.data.repository

import android.content.Context
import android.net.ConnectivityManager
import com.example.swetaportfoliodemoapp.data.local.HoldingDao
import com.example.swetaportfoliodemoapp.data.remote.PortfolioApi
import com.example.swetaportfoliodemoapp.domain.model.Holding
import com.example.swetaportfoliodemoapp.domain.repository.PortfolioRepository
import com.example.swetaportfoliodemoapp.utils.NetworkHelper
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

import javax.inject.Inject

class PortfolioRepositoryImpl @Inject constructor(
    private val api: PortfolioApi,
    private val dao: HoldingDao,
    private val networkHelper: NetworkHelper
) : PortfolioRepository {

    override suspend fun getHoldings(): List<Holding> {
        return if (networkHelper.isNetworkConnected()) {
            val response = api.getHoldings().data.userHolding //  List<Holding>
            dao.clearAll()
            dao.insertAll(response)
            response
        } else {
            dao.getAll()
        }
    }
}