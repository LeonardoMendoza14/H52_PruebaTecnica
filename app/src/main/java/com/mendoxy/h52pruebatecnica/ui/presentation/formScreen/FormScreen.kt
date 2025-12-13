package com.mendoxy.h52pruebatecnica.ui.presentation.formScreen

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun FormScreen(
    modifier: Modifier = Modifier,
    formModel: String?, // todo: Cambiar por el model
    onBack: () -> Unit = {}
) {
    Text("Form Screen")
}