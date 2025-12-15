package com.mendoxy.h52pruebatecnica.ui.presentation.homeScreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.room.util.TableInfo
import com.mendoxy.h52pruebatecnica.ui.components.DefaultHeader
import com.mendoxy.h52pruebatecnica.ui.components.EmtpyCard
import com.mendoxy.h52pruebatecnica.ui.components.FormCard
import com.mendoxy.h52pruebatecnica.ui.theme.H52PruebaTecnicaTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onSelectForm: (String) -> Unit = {}, // todo: Cambiar por el model
    onNewForm: () -> Unit = {}
) {
    Scaffold(
        topBar = {
            H52PruebaTecnicaTheme {
                Column {
                    DefaultHeader(
                        modifier = Modifier.statusBarsPadding(),
                        title = "Control de Cosecha",
                        content = "registros en total",
                        regs = 0,
                        trailingContent = {
                            Icon(
                                imageVector = Icons.Filled.Add,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.surface
                            )
                        }
                    )
                    HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.outline)
                }
            }
        }
    ){paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ){
//            EmtpyCard {  }
            FormCard()
        }
    }
}

