package com.mendoxy.h52pruebatecnica.di.network

import com.mendoxy.h52pruebatecnica.data.network.BerryApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://h52berryinspectorapi-h4aeaubthhfhdhbf.canadacentral-01.azurewebsites.net/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideBerryApiService(retrofit: Retrofit): BerryApiService {
        return retrofit.create(BerryApiService::class.java)

    }

}