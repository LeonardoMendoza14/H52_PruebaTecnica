package com.mendoxy.h52pruebatecnica.ui.presentation.homeScreen

import android.content.ClipData
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.mendoxy.h52pruebatecnica.domain.model.FormModel
import com.mendoxy.h52pruebatecnica.ui.components.DefaultHeader
import com.mendoxy.h52pruebatecnica.ui.components.EmptyCard
import com.mendoxy.h52pruebatecnica.ui.components.FormCard
import com.mendoxy.h52pruebatecnica.ui.theme.H52PruebaTecnicaTheme
import com.mendoxy.h52pruebatecnica.utils.BerryType
import kotlin.collections.listOf
import kotlin.collections.mutableListOf

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onSelectForm: (String) -> Unit = {}, // todo: Cambiar por el model
    onNewForm: () -> Unit = {}
) {

    val formList: List<FormModel> = emptyList()

    Scaffold(
        topBar = {
            H52PruebaTecnicaTheme {
                Column {
                    DefaultHeader(
                        modifier = Modifier.statusBarsPadding(),
                        title = "Control de Cosecha",
                        content = "registros en total",
                        regs = "0",
                        trailingContent = {
                            Icon(
                                imageVector = Icons.Filled.Add,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.surface
                            )
                        },
                        onTrailingClick = {
                            onNewForm()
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
            if(formList.isEmpty()) {
                EmptyCard {
                    onNewForm()
                }
            }else{
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(formList.size) { index ->
                        FormCard(
                            id = formList[index].id.toString(),
                            berry = formList[index].type.name,
                            quality = formList[index].quality.toString(),
                            comment = formList[index].comment,
                            date = formList[index].date.toString(),
                            onEditClick = {

                            },
                            onDeleteClick = {

                            }
                        )
                    }
                }
            }
        }
    }
}

