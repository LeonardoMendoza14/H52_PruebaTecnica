package com.mendoxy.h52pruebatecnica.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.mendoxy.h52pruebatecnica.data.local.entity.FormEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FormsDao {

    @Query("SELECT * FROM form_table WHERE id = :id")
    suspend fun getFormById(id: Long): FormEntity?

    @Query("SELECT * FROM form_table")
    fun getAllForms(): Flow<List<FormEntity>>

    @Query("SELECT * FROM form_table WHERE isSynced = 0")
    suspend fun getUnsyncedForms(): List<FormEntity>

    @Query("UPDATE form_table SET isSynced = 1 WHERE id = :id")
    suspend fun markAsSynced(id: Long)


    @Insert(onConflict = (OnConflictStrategy.REPLACE))
    suspend fun insertForm(form: FormEntity)

    @Delete
    suspend fun deleteForm(form: FormEntity)

    @Update
    suspend fun updateForm(form: FormEntity)

}