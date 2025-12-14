package com.mendoxy.h52pruebatecnica.ui.presentation.formScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.Constraints
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkManager
import com.mendoxy.h52pruebatecnica.data.local.entity.FormEntity
import com.mendoxy.h52pruebatecnica.domain.repository.FormRepository
import com.mendoxy.h52pruebatecnica.utils.SyncWorker
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FormViewModel @Inject constructor(
    private val workManager: WorkManager
): ViewModel() {

    fun saveForm(entity: FormEntity){
        // todo: Esto en realidad va dentro del onEvent cuando se presiona guardar. No lo deberiamos mandar al useCase por motivos de separacion de responsabilidades
        viewModelScope.launch {
            // Guardar en room
            // useCase.save()
            // iniciar sincronizacion
            triggerSync()
            // Avisar a la Ui (feedback de guardado)
        }
    }

    private fun triggerSync(){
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

    }

}