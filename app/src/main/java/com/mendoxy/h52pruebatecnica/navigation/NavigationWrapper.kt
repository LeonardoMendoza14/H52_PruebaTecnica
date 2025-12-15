package com.mendoxy.picksyproyect.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.mendoxy.h52pruebatecnica.ui.presentation.formScreen.FormScreen
import com.mendoxy.h52pruebatecnica.ui.presentation.homeScreen.HomeScreen

@Composable
fun NavigationWrapper() {
    val backStack = rememberNavBackStack(NavigationRoutes.HomeScreenRoute)

    NavDisplay(
        backStack = backStack,
        onBack = {backStack.backLast()},
        entryProvider = entryProvider {
            entry<NavigationRoutes.HomeScreenRoute> {
                HomeScreen(
                    onSelectForm = {form ->
                        backStack.navigateTo(NavigationRoutes.FormScreen(form))
                    },
                    onNewForm = {
                        backStack.navigateTo(NavigationRoutes.FormScreen(null))
                    }
                )
            }
            entry<NavigationRoutes.FormScreen>{args ->
                FormScreen(
                    formModel = args.model,
                    onBack = {backStack.backTo(NavigationRoutes.HomeScreenRoute)}
                )
            }
        }
    )

}

fun NavBackStack<NavKey>.navigateTo(route: NavigationRoutes){
    add(route)
}

fun NavBackStack<NavKey>.backLast(){
    if(isNotEmpty() && this.size > 1) {
        removeLastOrNull()
    }
}

fun NavBackStack<NavKey>.backTo(route: NavigationRoutes){
    if(isNotEmpty() && this.size > 1) {
        while(isNotEmpty() && this.last() != route) {
            removeLastOrNull()
        }
    }
}