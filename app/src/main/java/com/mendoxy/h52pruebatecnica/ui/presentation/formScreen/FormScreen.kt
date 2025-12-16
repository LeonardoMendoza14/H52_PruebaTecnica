package com.mendoxy.h52pruebatecnica.ui.presentation.formScreen

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mendoxy.h52pruebatecnica.utils.BerryType
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil.compose.AsyncImage
import com.mendoxy.h52pruebatecnica.ui.components.DefaultHeader
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

@Composable
fun FormScreen(
    modifier: Modifier = Modifier,
    formModel: Long?,
    onBack: () -> Unit = {},
    vm: FormViewModel = hiltViewModel()
) {
    val state by vm.formState.collectAsState()

    Scaffold(
        topBar = {
            Column {
                DefaultHeader(
                    modifier = Modifier.statusBarsPadding(),
                    title = "Nuevo Registro",
                    content = "Completa la información del producto cosechado",
                    leadingContent = {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.clickable {
                                onBack()
                            }
                        )
                    }
                )
                HorizontalDivider(thickness = 1.dp, color = MaterialTheme.colorScheme.outline)
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ){
            LazyColumn (
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Column {
                        SectionCard(
                            title = "Información Básica"
                        ) {
                            LabeledTextField(
                                label = "ID del Lote",
                                value = state.id,
                                onValueChange = { new ->
                                    vm.onEvent(FormEvent.EditId(new))
                                },
                                placeholder = "Ej: 232321",
                                isRequired = true
                            )

                            Spacer(Modifier.height(16.dp))

                            BerryDropdownSelector(
                                label = "Tipo de Berry",
                                selectedOption = state.type,
                                onOptionSelected = { new ->
                                    vm.onEvent(FormEvent.EditType(new))
                                },
                                isRequired = true
                            )
                        }
                    }
                }

                item {
                    Column {
                        SectionCard(
                            title = "Evaluación de Calidad"
                        ) {
                            ProductQualitySelector(
                                currentValue = state.quality,
                                onValueChange = { new ->
                                    vm.onEvent(FormEvent.EditQuality(new))
                                }
                            )
                        }
                    }
                }

                item {
                    Column {
                        SectionCard(
                            title = "Fotografía"
                        ) {
                            ImagePickerField{ new ->
                                vm.onEvent(FormEvent.EditUri(new))
                            }
                        }
                    }
                }

                item {
                    Column {
                        SectionCard(
                            title = "Comentarios"
                        ) {
                            LabeledTextField(
                                label = "Comentario",
                                value = state.comments,
                                onValueChange = { new ->
                                    vm.onEvent(FormEvent.EditComment(new))
                                },
                                placeholder = "Ej: Buen producto",
                                isRequired = true,
                                singleLine = false
                            )
                        }
                    }
                }

                item {
                    FormActionButtonsRow(
                        onCancelClick = {
                            onBack()
                        },
                        onSaveClick = {
                            vm.onEvent(FormEvent.Save)
                            onBack()
                        }
                    )
                }

            }

        }
    }
}

@Composable
fun FormActionButtonsRow(
    onCancelClick: () -> Unit = {},
    onSaveClick: () -> Unit = {}
) {

    val CancelButtonBorder = Color(0xFF90A4AE) // Azul grisáceo para el borde
    val CancelButtonText = Color(0xFF546E7A)   // Azul grisáceo más oscuro para el texto
    val SaveButtonGreen = Color(0xFF00A86B)    // Verde sólido

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp), // Margen externo para que no se pegue a los bordes de la pantalla
        horizontalArrangement = Arrangement.spacedBy(16.dp) // Espacio entre los botones
    ) {
        // --- Botón "Cancelar" (OutlinedButton) ---
        OutlinedButton(
            onClick = onCancelClick,
            // Usamos weight(1f) para que ocupe la mitad del espacio disponible
            modifier = Modifier.weight(1f).height(50.dp),
            shape = RoundedCornerShape(8.dp), // Bordes redondeados suaves
            border = BorderStroke(1.dp, CancelButtonBorder),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = CancelButtonText,
                containerColor = Color.Transparent // Fondo transparente explícito
            )
        ) {
            Text(
                text = "Cancelar",
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }

        // --- Botón "Guardar Registro" (Button rellenado) ---
        Button(
            onClick = onSaveClick,
            // Usamos weight(1f) para que ocupe la otra mitad
            modifier = Modifier.weight(1f).height(50.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = SaveButtonGreen,
                contentColor = Color.White // Texto blanco
            ),
            // Sombra ligera para dar profundidad (opcional, quitar si se prefiere plano)
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
        ) {
            Text(
                text = "Guardar", // Texto corregido y completo
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun ProductQualitySelector(
    currentValue: Int, // Valor actual (1 a 5)
    onValueChange: (Int) -> Unit // Callback para retornar el valor seleccionado
) {
    // 1. Definimos los colores del diseño
    val GreenActive = Color(0xFF00C853)
    val GreenLight = Color(0xFFB9F6CA)
    val GrayInactive = Color(0xFFE0E0E0)
    val TextGray = Color(0xFF9E9E9E)
    val OrangeScore = Color(0xFFE65100)
    val BlueLabel = Color(0xFF1976D2)

    // Mapeo de valores a etiquetas de texto (ejemplo)
    val labelText = when (currentValue) {
        1 -> "Mala"
        2 -> "Baja"
        3 -> "Media"
        4 -> "Buena"
        5 -> "Excelente"
        else -> ""
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .background(Color.White)
    ) {
        // --- SECCIÓN SUPERIOR (Header) ---
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Text(
                text = "Calidad del Producto",
                color = Color(0xFF2C3E50),
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "$currentValue/5",
                    color = OrangeScore,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                // Etiqueta con borde punteado
                Box(
                    modifier = Modifier
                        .padding(top = 4.dp)
                        .border(
                            width = 1.dp,
                            color = BlueLabel.copy(alpha = 0.5f),
                            shape = RoundedCornerShape(4.dp),
                            // Efecto punteado simple (PathEffect no soportado direct en border modifier simple,
                            // pero visualmente el solid es aceptable o se usa Canvas. Usaremos solid simple por brevedad)
                        )
                        .padding(horizontal = 4.dp, vertical = 2.dp)
                ) {
                    Text(
                        text = labelText,
                        color = Color(0xFF78909C),
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- SLIDER PERSONALIZADO ---
        // Usamos BoxWithConstraints para alinear los números con el slider
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val width = maxWidth

            // Slider Experimental de Material 3 permite personalizar track y thumb
            @OptIn(ExperimentalMaterial3Api::class)
            Slider(
                value = currentValue.toFloat(),
                onValueChange = { newValue ->
                    // Redondeamos para asegurar que sea entero
                    onValueChange(newValue.roundToInt())
                },
                valueRange = 1f..5f,
                steps = 3, // (Total 5 puntos) - (Min) - (Max) = 3 pasos intermedios
                modifier = Modifier.fillMaxWidth(),
                thumb = {
                    // Dejamos el thumb (el círculo que se arrastra) invisible o muy pequeño
                    // ya que el diseño usa la barra llena como indicador
                    Spacer(modifier = Modifier.size(1.dp))
                },
                track = { sliderState ->
                    // 1. Calculamos el porcentaje manualmente
                    // Fórmula: (ValorActual - Mínimo) / (Máximo - Mínimo)
                    val fraction = (sliderState.value - sliderState.valueRange.start) /
                            (sliderState.valueRange.endInclusive - sliderState.valueRange.start)

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(10.dp)
                            .clip(RoundedCornerShape(5.dp))
                            .background(GrayInactive) // Fondo gris
                    ) {
                        // Barra de progreso verde
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(fraction) // <--- Usamos el cálculo manual aquí
                                .fillMaxHeight()
                                .background(GreenActive)
                        )
                    }
                }
            )
        }

        // --- NÚMEROS DEBAJO DEL SLIDER ---
        // Usamos un Row con Arrangement.SpaceBetween para alinear con los pasos del slider
        Row(
            modifier = Modifier
                .fillMaxWidth()
                // Pequeño ajuste de padding horizontal para alinear visualmente con el inicio/fin del slider
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            for (i in 1..5) {
                val isSelected = i <= currentValue
                val isCurrentSpot = i == currentValue

                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .size(40.dp) // Tamaño del círculo
                        .clip(CircleShape)
                        .background(if (isSelected) GreenLight else Color(0xFFF5F6F9))
                ) {
                    Text(
                        text = i.toString(),
                        color = if (isSelected) Color(0xFF2E7D32) else TextGray,
                        fontWeight = if (isCurrentSpot) FontWeight.Bold else FontWeight.Normal
                    )
                }
            }
        }
    }
}

@Composable
fun SectionCard(
    title: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = title,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onPrimary
            )
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                color = MaterialTheme.colorScheme.outline
            )
            content()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BerryDropdownSelector(
    label: String,
    options: List<BerryType> = BerryType.entries, // Por defecto todas, pero puedes filtrar
    selectedOption: BerryType?,
    onOptionSelected: (BerryType) -> Unit,
    isRequired: Boolean = false, // Para poner el asterisco rojo si quieres
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Column(modifier = modifier) {
        // --- LABEL (Fuera de la caja, estilo imagen) ---
        Text(
            text = buildAnnotatedString {
                append(label)
                if (isRequired) {
                    withStyle(style = SpanStyle(color = Color.Red)) {
                        append(" *")
                    }
                }
            },
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF374151), // Gris oscuro (Slate-700)
            modifier = Modifier.padding(bottom = 6.dp)
        )

        // --- CAJA DEL DROPDOWN ---
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = selectedOption?.displayName ?: "",
                onValueChange = {},
                readOnly = true, // Importante: evita que salga el teclado
                placeholder = {
                    Text(
                        text = "Selecciona una opción",
                        color = Color(0xFF9CA3AF), // Gris placeholder
                        fontSize = 15.sp
                    )
                },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                },
                shape = RoundedCornerShape(12.dp), // Bordes redondeados como la imagen
                colors = OutlinedTextFieldDefaults.colors(
                    // Colores inactivos (Borde azul grisáceo suave)
                    unfocusedBorderColor = Color(0xFFCFD8DC),
                    unfocusedContainerColor = Color.White,
                    // Colores activos (Al abrir)
                    focusedBorderColor = Color(0xFF3B82F6),
                    focusedContainerColor = Color.White,
                    // Colores de texto
                    focusedTextColor = Color(0xFF1F2937),
                    unfocusedTextColor = Color(0xFF1F2937)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .menuAnchor() // Necesario para anclar el menú
            )

            // --- MENU DESPLEGABLE ---
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.background(Color.White)
            ) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                text = option.displayName,
                                fontSize = 16.sp,
                                color = Color(0xFF374151)
                            )
                        },
                        onClick = {
                            onOptionSelected(option) // Retorna el Enum completo
                            expanded = false
                        },
                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                    )
                }
            }
        }
    }
}

@Composable
fun LabeledTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    isRequired: Boolean = false,
    enabled: Boolean = true,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    singleLine: Boolean = true
) {
    Column(modifier = modifier) {
        // --- LABEL (Estilo idéntico al Dropdown) ---
        Text(
            text = buildAnnotatedString {
                append(label)
                if (isRequired) {
                    withStyle(style = SpanStyle(color = Color.Red)) {
                        append(" *")
                    }
                }
            },
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF374151), // Gris Slate-700
            modifier = Modifier.padding(bottom = 6.dp)
        )

        // --- CAJA DE TEXTO ---
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            enabled = enabled,
            singleLine = singleLine,
            placeholder = {
                Text(
                    text = placeholder,
                    color = Color(0xFF9CA3AF), // Gris placeholder
                    fontSize = 15.sp
                )
            },
            keyboardOptions = keyboardOptions, // Para controlar si es numérico, texto, etc.
            shape = RoundedCornerShape(12.dp), // Curvatura idéntica al Dropdown
            colors = OutlinedTextFieldDefaults.colors(
                // Bordes
                unfocusedBorderColor = Color(0xFFCFD8DC), // Gris azulado suave
                focusedBorderColor = Color(0xFF3B82F6),   // Azul activo
                disabledBorderColor = Color(0xFFE5E7EB),

                // Fondos
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color(0xFFF9FAFB),

                // Texto
                focusedTextColor = Color(0xFF1F2937),
                unfocusedTextColor = Color(0xFF1F2937),
                disabledTextColor = Color(0xFF6B7280)
            ),
            modifier = Modifier.fillMaxWidth()
        )
    }
}

// Colores aproximados del diseño
val GrayBorder = Color(0xFFCFD8DC)
val TextPrimary = Color(0xFF37474F)
val TextSecondary = Color(0xFF78909C)
val IconBackground = Color(0xFFECEFF1)

@Composable
fun ImagePickerField(
    modifier: Modifier = Modifier,
    onImageSelected: (Uri) -> Unit = {} // Callback opcional si necesitas el URI fuera
) {
    // 1. ESTADO: Guarda el URI de la imagen seleccionada. Inicialmente nulo.
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }

    // 2. LANZADOR: Configura el selector de fotos moderno de Android
    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia(),
        onResult = { uri ->
            // Cuando el usuario selecciona algo, actualizamos el estado
            selectedImageUri = uri
            if (uri != null) {
                onImageSelected(uri)
            }
        }
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp) // Altura fija para el ejemplo
            // Bordes redondeados y color
            .border(width = 1.dp, color = GrayBorder, shape = RoundedCornerShape(12.dp))
            .clip(RoundedCornerShape(12.dp)) // Asegura que la imagen respete las esquinas
            .background(Color.White)
            // IMPORTANTE: Al hacer click, lanzamos el selector
            .clickable {
                // Lanzamos la petición para seleccionar solo imágenes
                photoPickerLauncher.launch(
                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                )
            },
        contentAlignment = Alignment.Center
    ) {
        // 3. LÓGICA DE VISUALIZACIÓN: ¿Tenemos imagen o no?
        if (selectedImageUri != null) {
            // --- CASO A: Si HAY imagen seleccionada ---
            // Usamos AsyncImage (de la librería Coil) para cargar el URI
            AsyncImage(
                model = selectedImageUri,
                contentDescription = "Fotografía seleccionada",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop // Recorta la imagen para llenar el espacio
            )
        } else {
            // --- CASO B: Si NO hay imagen (Estado Inicial) ---
            // Mostramos el diseño del placeholder que enviaste
            PlaceholderContent()
        }
    }
}

@Composable
fun PlaceholderContent() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.padding(16.dp)
    ) {
        // Ícono de cámara con fondo circular
        Box(
            modifier = Modifier
                .size(64.dp)
                .background(IconBackground, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Filled.AccountBox,
                contentDescription = null,
                tint = TextSecondary,
                modifier = Modifier.size(32.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Texto principal
        Text(
            text = "Agregar fotografía",
            color = TextPrimary,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Texto secundario
        Text(
            text = "Toca para usar la cámara\no seleccionar archivo",
            color = TextSecondary,
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            lineHeight = 20.sp
        )
    }
}