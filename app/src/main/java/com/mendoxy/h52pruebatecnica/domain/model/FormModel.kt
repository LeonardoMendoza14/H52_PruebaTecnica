package com.mendoxy.h52pruebatecnica.domain.model

import android.net.Uri
import com.mendoxy.h52pruebatecnica.utils.BerryType

data class FormModel(
    val id: Long,
    val type: BerryType,
    val quality: Int,
    val photo: Uri,
    val date: Long = System.currentTimeMillis(),
    val comment: String,
    val isSynced: Boolean
)