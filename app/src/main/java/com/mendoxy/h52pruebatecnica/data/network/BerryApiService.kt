package com.mendoxy.h52pruebatecnica.data.network

import com.mendoxy.h52pruebatecnica.data.network.formResponse.FormResponseWrapper
import kotlinx.coroutines.flow.Flow
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface BerryApiService {

    @POST("api/inspections")
    suspend fun sendFormat(@Body inspection: FormResponseWrapper): Response<Unit>

    @GET("api/inspections")
    suspend fun getInspections(): Flow<List<FormResponseWrapper>>

    @GET("api/inspections/{id}")
    suspend fun getInspectionById(
        @Path("id") id: String
    ): Response<FormResponseWrapper>

    @PUT("api/inspections")
    suspend fun updateInspection(
        @Query("id") id: String,
        @Body inspection: FormResponseWrapper
    ): Response<Unit>

    @DELETE("api/inspections")
    suspend fun deleteInspection(
        @Query("id") id: String
    )

}