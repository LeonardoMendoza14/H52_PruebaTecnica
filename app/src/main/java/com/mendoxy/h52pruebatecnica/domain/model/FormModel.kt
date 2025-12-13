package com.mendoxy.h52pruebatecnica.domain.model

import com.mendoxy.h52pruebatecnica.utils.BerryType

data class FormModel(
    val id: Long,
    val type: BerryType,
    val quality: Int,
    val photo: String,
    val isSynced: Boolean,
    val date: Long = System.currentTimeMillis(),
    val comment: String
)