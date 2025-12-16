package com.mendoxy.h52pruebatecnica.utils

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.mendoxy.h52pruebatecnica.data.network.BerryApiService
import com.mendoxy.h52pruebatecnica.domain.repository.FormRepository
import dagger.hilt.EntryPoint
import dagger.hilt.InstallIn
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.EntryPointAccessors
import dagger.hilt.components.SingletonComponent
import okhttp3.Response

class SyncWorker(
    context: Context,
    workerParams: WorkerParameters
): CoroutineWorker(context, workerParams) {

    @EntryPoint
    @InstallIn(SingletonComponent::class)
    interface SyncWorkerEntryPoint {
        fun getRepository(): FormRepository
        fun getApiService(): BerryApiService
    }

    override suspend fun doWork(): Result{
        val appContext = applicationContext
        val entryPoint = EntryPointAccessors.fromApplication(
            appContext,
            SyncWorkerEntryPoint::class.java
        )
        val repository = entryPoint.getRepository()
        val apiService = entryPoint.getApiService()

        return try{
            val pendingForms = repository.getUnsyncedForms()

            if (pendingForms.isEmpty()){
                return Result.success()
            }

            for(form in pendingForms){
                val base64Image = fileToBase64(form.photo.toString()) ?: ""

                val request = form.toWrapper(base64Image)

                // Enviar el objeto
                val exist = apiService.getInspectionById(form.id.toString()).isSuccessful
                var response: retrofit2.Response<Unit>
                if(exist){
                    response = apiService.updateInspection(form.id.toString(), request)
                    Log.d("SyncWorker", "Formulario actualizado")
                }else{
                    response = apiService.sendFormat(request)
                    Log.d("SyncWorker", "Formulario enviado")
                }

                if(response.isSuccessful){
                    repository.markAsSynced(form.id)
                    Log.d("SyncWorker", "Formulario subido correctamente")
                }else{
                    Log.d("SyncWorker", "Error al subir el formulario")
                }

            }
            Result.success()

        }catch (e: Exception){
            Log.d("SyncWorker", "Error general")
            Result.retry()
        }

    }

}

