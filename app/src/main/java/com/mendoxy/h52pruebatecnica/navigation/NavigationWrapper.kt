package com.mendoxy.picksyproyect.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.mendoxy.h52pruebatecnica.ui.presentation.formScreen.FormScreen
import com.mendoxy.h52pruebatecnica.ui.presentation.homeScreen.HomeScreen
import java.util.Map.entry

@Composable
fun NavigationWrapper() {
    val backStack = rememberNavBackStack(NavigationRoutes.HomeScreen)

    NavDisplay(
        backStack = backStack,
        onBack = {backStack.backLast()},
        entryProvider = entryProvider {
            entry<NavigationRoutes.HomeScreen> {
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
                    onBack = {backStack.backTo(NavigationRoutes.HomeScreen)}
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