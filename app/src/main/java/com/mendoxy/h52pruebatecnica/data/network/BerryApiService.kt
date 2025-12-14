package com.mendoxy.h52pruebatecnica.data.network

import com.mendoxy.h52pruebatecnica.data.network.formResponse.FormResponseWrapper
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface BerryApiService {

    @POST("api/inspections")
    suspend fun sendFormat(@Body inspection: FormResponseWrapper): Response<Unit>



}