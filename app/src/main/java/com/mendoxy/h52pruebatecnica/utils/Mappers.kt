package com.mendoxy.h52pruebatecnica.utils

import android.net.Uri
import androidx.core.net.toUri
import com.mendoxy.h52pruebatecnica.data.local.entity.FormEntity
import com.mendoxy.h52pruebatecnica.data.network.formResponse.FormResponseWrapper
import com.mendoxy.h52pruebatecnica.domain.model.FormModel

fun FormModel.toEntity() = FormEntity(
    id = id,
    type = type.displayName,
    quality = quality,
    photo = photo.toString(),
    date = date,
    comment = comment,
    isSynced = isSynced
)

fun FormEntity.toModel() = FormModel(
    id = id,
    type = BerryType.valueOf(value = type),
    quality = quality,
    photo = photo.toUri(),
    date = date,
    comment = comment,
    isSynced = isSynced
)

fun FormModel.toWrapper(image: String) = FormResponseWrapper(
    id = id,
    berryType = type.name,
    quality = quality,
    imagebase64 = image,
    createdAt = date,
    comment = comment
)