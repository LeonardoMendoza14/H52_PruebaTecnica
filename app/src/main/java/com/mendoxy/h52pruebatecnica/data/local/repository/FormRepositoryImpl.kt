package com.mendoxy.h52pruebatecnica.data.local.repository

import com.mendoxy.h52pruebatecnica.data.local.dao.FormsDao
import com.mendoxy.h52pruebatecnica.domain.model.FormModel
import com.mendoxy.h52pruebatecnica.domain.repository.FormRepository
import com.mendoxy.h52pruebatecnica.utils.toEntity
import com.mendoxy.h52pruebatecnica.utils.toModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class FormRepositoryImpl @Inject constructor(
    private val formDao: FormsDao
): FormRepository {
    override fun getAllForms(): Flow<List<FormModel>> {
        return formDao.getAllForms().map { form ->
            form.map {
                it.toModel()
            }
        }
    }

    override suspend fun getFormById(id: Long): FormModel? {
        return formDao.getFormById(id)?.toModel()
    }

    override suspend fun getUnsyncedForms(): List<FormModel> {
        return formDao.getUnsyncedForms().map {
            it.toModel()
        }
    }

    override suspend fun markAsSynced(id: Long) {
        val form = formDao.getFormById(id)
        if(form != null){
            formDao.updateForm(form.copy(isSynced = true))
        }
    }

    override suspend fun insertForm(form: FormModel) {
        // deuda: Esto deberiamos atraparlo con un try-catch y retornar un Result
        formDao.insertForm(form.toEntity())
    }

    override suspend fun deleteForm(form: FormModel) {
        // deuda: Esto deberiamos atraparlo con un try-catch y retornar un Result
        formDao.deleteForm(form.toEntity())
    }

    override suspend fun updateForm(form: FormModel) {
        // deuda: Esto deberiamos atraparlo con un try-catch y retornar un Result
        formDao.updateForm(form.toEntity())
    }


}