package com.example.swetaportfoliodemoapp.di

import com.example.swetaportfoliodemoapp.data.remote.PortfolioApi
import com.example.swetaportfoliodemoapp.data.repository.PortfolioRepositoryImpl
import com.example.swetaportfoliodemoapp.domain.repository.PortfolioRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

private const val BASE_URL = "https://35dee773a9ec441e9f38d5fc249406ce.api.mockbin.io" // Base Url

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindPortfolioRepository(
        impl: PortfolioRepositoryImpl
    ): PortfolioRepository
}

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun providePortfolioApi(): PortfolioApi {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PortfolioApi::class.java)
    }
}