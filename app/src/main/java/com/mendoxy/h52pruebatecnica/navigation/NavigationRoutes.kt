package com.mendoxy.picksyproyect.navigation

import androidx.navigation3.runtime.NavKey
import com.mendoxy.h52pruebatecnica.domain.model.FormModel
import kotlinx.serialization.Serializable
import java.io.Serial

@Serializable
sealed class NavigationRoutes(): NavKey{
    @Serializable
    data object HomeScreenRoute: NavigationRoutes()
    @Serializable
    data class FormScreen(val model: String?): NavigationRoutes()
    @Serializable
    data object WebView: NavigationRoutes()
}
