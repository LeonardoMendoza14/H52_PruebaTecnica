package com.mendoxy.h52pruebatecnica.data.network.formResponse

import com.google.gson.annotations.SerializedName

data class FormResponseWrapper(
    @SerializedName(value = "id") val id: Long,
    @SerializedName(value = "berryType") val berryType: String,
    @SerializedName(value = "quality") val quality: Int,
    @SerializedName(value = "imagebase64") val imagebase64: String,
    @SerializedName(value = "createdAt") val createdAt: Long,
    @SerializedName(value = "comment") val comment: String
)
