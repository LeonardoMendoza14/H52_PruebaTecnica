package com.mendoxy.h52pruebatecnica.ui.components

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mendoxy.h52pruebatecnica.ui.theme.H52PruebaTecnicaTheme


@Composable
fun DefaultHeader(
    modifier: Modifier = Modifier,
    title: String = "",
    content: String = "",
    regs: String = "",
    onLeadingClick: () -> Unit = {},
    onTrailingClick: () -> Unit = {},
    leadingContent: (@Composable () -> Unit)? = null,
    trailingContent: (@Composable () -> Unit)? = null
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .widthIn(max = 500.dp)
            .height(80.dp)
            .background(color = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .matchParentSize()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (leadingContent != null) {
                    leadingContent()
                    Spacer(Modifier.width(16.dp))
                }
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                    ,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(text = title, color = MaterialTheme.colorScheme.onPrimary)
                    Text(text = "${regs} $content", color = MaterialTheme.colorScheme.onSecondary)


                }
            }

            if (trailingContent != null) {
                Button(
                    shape = RoundedCornerShape(10.dp),
                    onClick = {
                        onTrailingClick()
                    }
                ) {
                    trailingContent()
                }
            }

        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewDefaultHeader() {
    MaterialTheme {
        H52PruebaTecnicaTheme {
            DefaultHeader(
                title = "Control de Cosecha",
                content = "0 registros en total",
                leadingContent = {
                    Icon(
                        imageVector = Icons.Filled.Home,
                        contentDescription = null
                    )
                },
                trailingContent = {
                    Icon(
                        imageVector = Icons.Filled.Add,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.surface
                    )
                }
            )
        }
    }
}