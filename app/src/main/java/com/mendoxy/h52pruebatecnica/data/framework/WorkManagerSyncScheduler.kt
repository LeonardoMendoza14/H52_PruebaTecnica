package com.mendoxy.h52pruebatecnica.data.framework

import android.util.Log
import androidx.work.Constraints
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager
import com.mendoxy.h52pruebatecnica.domain.repository.SyncScheduler
import com.mendoxy.h52pruebatecnica.utils.SyncWorker
import javax.inject.Inject

class WorkManagerSyncScheduler @Inject constructor(
    private val workManager: WorkManager
): SyncScheduler {

    override fun scheduleOneTimeSync(){
        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val syncRequest = OneTimeWorkRequest.Builder(SyncWorker::class.java)
            .setConstraints(constraints = constraints)
            .build()

        // Aqui agrego a la cola, enqueueUniqueWork se asegura de que no se dubpliquen peticiones
        workManager.enqueueUniqueWork(
            "sync_format",
            ExistingWorkPolicy.KEEP, // Si ya hay uno en cola no agregamos otro
            syncRequest
        )
        Log.e("SALIDA", "Agregado a la cola")
    }

}