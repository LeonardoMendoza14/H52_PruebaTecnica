package com.mendoxy.h52pruebatecnica.domain.useCase

import com.mendoxy.h52pruebatecnica.data.network.BerryApiService
import com.mendoxy.h52pruebatecnica.domain.model.FormModel
import com.mendoxy.h52pruebatecnica.domain.repository.FormRepository
import com.mendoxy.h52pruebatecnica.domain.repository.SyncScheduler
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FormUseCase @Inject constructor(
    private val room: FormRepository,
    private val syncScheduler: SyncScheduler
) {

    suspend fun saveForm(form: FormModel){
        room.insertForm(form)
        syncScheduler.scheduleOneTimeSync()
    }

    suspend fun updateForm(form: FormModel){
        room.updateForm(form)
        syncScheduler.scheduleOneTimeSync()
    }

    suspend fun getFormatById(id : Long){
        room.getFormById(id)
    }

    suspend fun getAllFormats(): Flow<List<FormModel>>{
        return room.getAllForms()
    }

}