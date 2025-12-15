package com.mendoxy.h52pruebatecnica.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun EmtpyCard(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
) {

    Box(
        modifier = modifier
            .fillMaxWidth()
            .widthIn(400.dp)
            .height(400.dp)
            .background(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(20.dp))
            .border(width = 1.dp, color = MaterialTheme.colorScheme.outline, shape = RoundedCornerShape(20.dp))
        ,
        contentAlignment = Alignment.Center
    ){
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                modifier = Modifier.size(56.dp),
                imageVector = Icons.Filled.MailOutline,
                contentDescription = "",
                tint = MaterialTheme.colorScheme.tertiary
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = "No hay registros",
                color = MaterialTheme.colorScheme.onPrimary
            )
            Text(
                text = "Comienza creando tu primer registro de cosecha",
                color = MaterialTheme.colorScheme.onSecondary
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = "+ Crear registro",
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.clickable{
                    onClick()
                }
            )
        }
    }

}

@Preview(showBackground = true)
@Composable
fun PreviewEmptyCard(){
    MaterialTheme {
        EmtpyCard()
    }
}