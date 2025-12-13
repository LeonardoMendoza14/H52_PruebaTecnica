package com.mendoxy.h52pruebatecnica.utils

sealed class UiState{
    data object Idle: UiState()
    data object Loading: UiState()
    data class Success(val data: Any): UiState()
    data class Error(val message: Any): UiState()
}

enum class BerryType{
    FRESA,
    ARANDANO,
    FRAMBUESA,
    MORA,
    ZARZAMORA
}