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
        // Obtener las dependencias correspondientes
        val entryPoint = EntryPointAccessors.fromApplication(
            appContext,
            SyncWorkerEntryPoint::class.java
        )
        val repository = entryPoint.getRepository()
        val apiService = entryPoint.getApiService()

        return try{
            // Buscamos en room lo que falte de subir
            // Aserarme de tener la siguiente funcion en el repo: GetUnsyncedForms()
            val pendingForms = repository.getUnsyncedForms()

            if (pendingForms.isEmpty()){
                return Result.success()
            }

            // Iteramos para subir uno por uno
            for(form in pendingForms){
                // Convertir la imagen a Base 64
                val base64Image = fileToBase64(form.photo) ?: ""

                // Crear el objeto para enviarlo
                val request = form.toWrapper(base64Image)

                // Enviar el objeto
                val response = apiService.sendFormat(request)

                if(response.isSuccessful){
                    repository.markAsSynced(form.id)
                    Log.d("SyncWorker", "Formulario subido correctamente")
                }else{
                    // Si falla uno no pasa nada, continuamos con el for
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

