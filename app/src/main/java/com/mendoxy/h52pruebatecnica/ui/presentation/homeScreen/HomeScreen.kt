package com.mendoxy.h52pruebatecnica.ui.presentation.homeScreen

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onSelectForm: (String) -> Unit = {}, // todo: Cambiar por el model
    onNewForm: () -> Unit = {}
) {
    Text("HomeScreen")
}