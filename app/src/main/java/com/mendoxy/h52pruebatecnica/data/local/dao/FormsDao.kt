package com.mendoxy.h52pruebatecnica.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.mendoxy.h52pruebatecnica.data.local.entity.FormEntity
import kotlinx.coroutines.flow.Flow
import kotlin.jvm.java

@Dao
interface FormsDao {

    @Query("SELECT * FROM form_table WHERE id = :id")
    suspend fun getFormById(id: Long): FormEntity?

    @Query("SELECT * FROM form_table")
    fun getAllForms(): Flow<List<FormEntity>>

    @Query("SELECT * FROM form_table WHERE isSynced = 0")
    suspend fun getUnsyncedForms(): List<FormEntity>

    @Insert(onConflict = (OnConflictStrategy.REPLACE))
    suspend fun insertForm(form: FormEntity): Int

    @Delete
    suspend fun deleteForm(form: FormEntity)

    @Update
    suspend fun updateForm(form: FormEntity)

}