package com.mendoxy.h52pruebatecnica.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.mendoxy.h52pruebatecnica.data.local.dao.FormsDao
import com.mendoxy.h52pruebatecnica.data.local.entity.FormEntity

@Database(entities = [FormEntity::class], version = 1)
abstract class FormsDatabase : RoomDatabase() {
    abstract fun formsDao(): FormsDao

}