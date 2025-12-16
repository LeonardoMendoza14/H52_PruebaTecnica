package com.mendoxy.h52pruebatecnica.utils

sealed class UiState{
    data object Idle: UiState()
    data object Loading: UiState()
    data class Success(val data: Any): UiState()
    data class Error(val message: Any): UiState()
}

enum class BerryType(val id: Int, val displayName: String){
    FRESA(1, "Fresa"),
    ARANDANO(2, "Arandano"),
    FRAMBUESA(3, "Frambuesa"),
    MORA(4, "Mora"),
    ZARZAMORA(5, "Zarzamora");

    companion object {
        fun getById(id: Int): BerryType? = entries.find { it.id == id }
    }

}