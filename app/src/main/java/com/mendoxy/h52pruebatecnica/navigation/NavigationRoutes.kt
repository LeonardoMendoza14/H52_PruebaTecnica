package com.mendoxy.picksyproyect.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class NavigationRoutes(): NavKey{
    @Serializable
    data object HomeScreen: NavigationRoutes()
    @Serializable
    data class FormScreen(val model: String?): NavigationRoutes() // todo: Cambiar el string por el model del form
}
