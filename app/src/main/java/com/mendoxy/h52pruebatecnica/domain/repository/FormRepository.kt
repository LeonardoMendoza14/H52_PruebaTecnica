package com.mendoxy.h52pruebatecnica.domain.repository

import com.mendoxy.h52pruebatecnica.data.local.entity.FormEntity
import com.mendoxy.h52pruebatecnica.domain.model.FormModel
import kotlinx.coroutines.flow.Flow

interface FormRepository {

    fun getAllForms(): Flow<List<FormModel>>
    suspend fun getFormById(id: Long): FormModel?
    suspend fun getUnsyncedForms(): List<FormModel>
    suspend fun markAsSynced(id: Long)
    suspend fun insertForm(form: FormModel)
    suspend fun deleteForm(form: FormModel)
    suspend fun updateForm(form: FormModel)

}