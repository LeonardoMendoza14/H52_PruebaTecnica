package com.mendoxy.h52pruebatecnica.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.graphics.drawable.toDrawable
import androidx.lifecycle.LifecycleObserver
import androidx.lifecycle.LifecycleOwner
import coil.compose.AsyncImage
import com.mendoxy.h52pruebatecnica.R
import com.skydoves.balloon.ArrowPositionRules
import com.skydoves.balloon.Balloon
import com.skydoves.balloon.BalloonAnimation
import com.skydoves.balloon.BalloonSizeSpec

@Composable
fun FormCard(
    modifier: Modifier = Modifier,
    id: String = "322412",
    berry: String = "Arándano",
    quality: String = "3/5",
    comment: String = "Comentarios del producto",
    date: String = "14 dic 2025, 22:16",
    onEditClick: () -> Unit = {},
    onDeleteClick: () -> Unit = {}
) {
    val context = LocalContext.current
    val lifecycle = context as LifecycleOwner


    var showMenu by remember { mutableStateOf(false) }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .widthIn(400.dp)
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(20.dp)
            )
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = RoundedCornerShape(20.dp)
            ),
        contentAlignment = Alignment.TopStart
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.Start

        ) {
            Box() {
                AsyncImage(
                    model = R.drawable.form_image,
                    contentDescription = "",
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 200.dp)
                        .height(200.dp)
                        .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)),
                    contentScale = ContentScale.Crop
                )

                Box(
                    modifier = Modifier
                        .size(70.dp)
                        .align(Alignment.TopEnd)
                        .padding(16.dp)
                        .background(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(10.dp))
                        .clickable{
                            showMenu = !showMenu
                        },
                    contentAlignment = Alignment.Center
                ){
                    Icon(
                        imageVector = Icons.Filled.MoreVert,
                        contentDescription = "",
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }

                this@Column.AnimatedVisibility(
                    visible = showMenu,
                    modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .width(140.dp)
                            .height(90.dp)
                            .background(color = MaterialTheme.colorScheme.surface, shape = RoundedCornerShape(10.dp)),
                    ){
                        Column(
                            modifier = Modifier
                                .matchParentSize()
                                .padding(8.dp),
                            horizontalAlignment = Alignment.Start,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Row(
                                modifier = Modifier
                                    .clickable{
                                        onEditClick()
                                    }
                            ){
                                Icon(
                                    imageVector = Icons.Filled.Edit,
                                    contentDescription = "",
                                    tint = MaterialTheme.colorScheme.onSecondary
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = "Editar",
                                    color = MaterialTheme.colorScheme.onSecondary
                                )
                            }
                            Spacer(Modifier.height(12.dp))
                            Row(
                                modifier = Modifier
                                    .clickable{
                                        onDeleteClick()
                                    }
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Delete,
                                    contentDescription = "",
                                    tint = MaterialTheme.colorScheme.error
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(
                                    text = "Eliminar",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }

            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    FormCardComplement.InfoField(
                        label = "Lote",
                        content = id
                    )

                    FormCardComplement.InfoField(
                        label = "Calidad",
                        content = quality
                    )

                }

                Spacer(Modifier.height(12.dp))


                FormCardComplement.InfoField(
                    label = "Berry",
                    content = berry
                )
                Spacer(Modifier.height(12.dp))

                FormCardComplement.InfoField(
                    label = "Comentario",
                    content = comment
                )

                Spacer(Modifier.height(12.dp))

                HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.outline)

                Spacer(Modifier.height(12.dp))

                Row {
                    Icon(
                        imageVector = Icons.Filled.DateRange,
                        contentDescription = "",
                        tint = MaterialTheme.colorScheme.onSecondary
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = date,
                        color = MaterialTheme.colorScheme.onSecondary
                    )
                }

            }

        }

    }
}

private object FormCardComplement {
    @Composable
    fun InfoField(
        modifier: Modifier = Modifier,
        label: String = "",
        content: String = ""
    ) {
        Column(
            modifier = modifier
        ) {
            Text(text = label, color = MaterialTheme.colorScheme.onSecondary)
            Text(text = content, color = MaterialTheme.colorScheme.onPrimary)

        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewFormCard() {
    MaterialTheme {
        FormCard()
    }

}