package com.mendoxy.h52pruebatecnica.data.local.entity

import android.net.Uri
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "form_table")
data class FormEntity(
    @PrimaryKey(autoGenerate = false) val id: Long,
    val type: String,
    val quality: Int,
    val photo: String,
    val date: Long,
    val comment: String,
    val isSynced: Boolean
)
