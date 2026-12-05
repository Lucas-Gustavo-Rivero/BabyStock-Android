package com.example.babystock2.ui.categoria

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel

// Definimos los colores posibles y los íconos posibles para usar en la UI
val coloresDisponibles = listOf(
    "#E2EFE9", // Verde claro (default)
    "#F3D3BD", // Naranja claro
    "#EADFF2", // Lila
    "#F2E5B1", // Amarillo
    "#D9EAF5"  // Celeste
)
val iconosDisponibles = listOf("ic_box", "ic_gota", "ic_botella")

@Composable
fun CategoriaFormScreen(
    categoriaId: Int? = null,
    viewModel: CategoriaFormViewModel = koinViewModel(),
    onNavigateBack: () -> Unit
) {

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { evento ->
            when (evento) {
                is CategoriaFormViewModel.CategoriaFormEvent.VolverAtras -> {
                    onNavigateBack()
                }
            }
        }
    }


    LaunchedEffect(categoriaId) {
        if (categoriaId != null && categoriaId != 0) {
            viewModel.cargarCategoria(categoriaId)
        } else {

            viewModel.onColorIconChanged(coloresDisponibles.first())
            viewModel.onIconChanged(iconosDisponibles.first())
        }
    }

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isEditMode = categoriaId != null && categoriaId != 0

    Scaffold(
        topBar = { TopBarFormulario(isEditMode = isEditMode, onBackClick = onNavigateBack) },
        containerColor = Color(0xFFFBF8F3)
    ) { paddingValues ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color(0xFF233B35))
            }
        } else if (uiState.errorMessage != null) {
            // Manejo básico de error (podés mejorarlo luego)
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(uiState.errorMessage!!)
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                HeaderFormulario()

                PreviewCategoriaCard(
                    nombre = uiState.Nombre.ifEmpty { "Tu categoría" },
                    colorHex = uiState.ColorIcon.ifEmpty { coloresDisponibles.first() },
                    icono = uiState.Icon.ifEmpty { iconosDisponibles.first() }
                )

                SeccionNombre(
                    nombre = uiState.Nombre,
                    onNombreChange = { viewModel.onNombreChanged(it) }
                )

                SeccionColores(
                    colorSeleccionado = uiState.ColorIcon,
                    onColorSelect = { viewModel.onColorIconChanged(it) }
                )

                SeccionIconos(
                    iconoSeleccionado = uiState.Icon,
                    onIconSelect = { viewModel.onIconChanged(it) }
                )

                CardInfoFinal()

                BotonesFormulario(
                    isEditMode = isEditMode,
                    onCrearClick = {
                        viewModel.guardarCategoria()
                    },
                    onCancelarClick = onNavigateBack
                )
                
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarFormulario(isEditMode: Boolean, onBackClick: () -> Unit) {
    TopAppBar(
        title = {
            Text(
                text = if (isEditMode) "Modificar categoría" else "Nueva categoría",
                fontWeight = FontWeight.Bold,
                color = Color(0xFF233B35),
                fontSize = 22.sp
            )
        },
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver", tint = Color(0xFF233B35))
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
    )
}

@Composable
fun HeaderFormulario() {
    Text(
        text = "Organizá lo que necesitás, a tu manera.",
        style = MaterialTheme.typography.bodyMedium,
        color = Color(0xFF64736D)
    )
}

@Composable
fun PreviewCategoriaCard(nombre: String, colorHex: String, icono: String) {
    val backgroundColor = try {
        Color(colorHex.toColorInt())
    } catch (e: Exception) {
        Color(0xFFE2EFE9)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(Color.White.copy(alpha = 0.5f), RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = obtenerIconoCategoria(icono),
                    contentDescription = null,
                    tint = Color(0xFF233B35),
                    modifier = Modifier.size(28.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(
                    text = nombre,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF233B35),
                    fontSize = 18.sp
                )
                Text(
                    text = "Así se verá en tu lista",
                    color = Color(0xFF285E52),
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun SeccionNombre(nombre: String, onNombreChange: (String) -> Unit) {
    Column {
        Text(
            text = "Nombre de la categoría *",
            fontWeight = FontWeight.Bold,
            color = Color(0xFF233B35),
            fontSize = 14.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = nombre,
            onValueChange = onNombreChange,
            placeholder = { Text("Ej. Higiene", color = Color(0xFF9E9E9E)) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF285E52),
                unfocusedBorderColor = Color(0xFFE0E0E0),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            )
        )
        Text(
            text = "Máximo 30 caracteres.",
            color = Color(0xFF64736D),
            fontSize = 12.sp,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Composable
fun SeccionColores(colorSeleccionado: String, onColorSelect: (String) -> Unit) {
    Column {
        Text(
            text = "Color de la categoría",
            fontWeight = FontWeight.Bold,
            color = Color(0xFF233B35),
            fontSize = 14.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            coloresDisponibles.forEach { hex ->
                val isSelected = hex == colorSeleccionado
                val composeColor = try { Color(hex.toColorInt()) } catch (e: Exception) { Color.Gray }
                
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(composeColor, CircleShape)
                        .clickable { onColorSelect(hex) },
                    contentAlignment = Alignment.Center
                ) {
                    if (isSelected) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Transparent, CircleShape)
                                .padding(2.dp) // Para el borde externo
                        ) {
                            androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
                                drawCircle(
                                    color = Color(0xFF233B35),
                                    style = androidx.compose.ui.graphics.drawscope.Stroke(width = 4f)
                                )
                            }
                        }
                        Icon(Icons.Default.Check, contentDescription = "Seleccionado", tint = Color(0xFF233B35))
                    }
                }
            }
        }
        Text(
            text = "Un color para encontrarla de un vistazo.",
            color = Color(0xFF64736D),
            fontSize = 12.sp,
            modifier = Modifier.padding(top = 12.dp)
        )
    }
}

@Composable
fun SeccionIconos(iconoSeleccionado: String, onIconSelect: (String) -> Unit) {
    Column {
        Text(
            text = "Ícono de la categoría",
            fontWeight = FontWeight.Bold,
            color = Color(0xFF233B35),
            fontSize = 14.sp,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            iconosDisponibles.forEach { nombreIcono ->
                val isSelected = nombreIcono == iconoSeleccionado
                
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .background(if (isSelected) Color(0xFFE2EFE9) else Color.White, RoundedCornerShape(16.dp))
                        .clickable { onIconSelect(nombreIcono) },
                    contentAlignment = Alignment.Center
                ) {
                    // Borde si está seleccionado
                    if(isSelected){
                        Box(modifier = Modifier
                            .fillMaxSize()
                            .background(Color.Transparent, RoundedCornerShape(16.dp))
                            .padding(1.dp)
                        ){
                            androidx.compose.foundation.Canvas(modifier = Modifier.fillMaxSize()) {
                                drawRoundRect(
                                    color = Color(0xFF233B35),
                                    style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3f),
                                    cornerRadius = androidx.compose.ui.geometry.CornerRadius(16.dp.toPx(), 16.dp.toPx())
                                )
                            }
                        }
                    }
                    
                    Icon(
                        painter = obtenerIconoCategoria(nombreIcono),
                        contentDescription = null,
                        tint = if (isSelected) Color(0xFF233B35) else Color(0xFF64736D),
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun CardInfoFinal() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Icon(
                Icons.Outlined.Info,
                contentDescription = "Info",
                tint = Color(0xFF285E52),
                modifier = Modifier.padding(top = 2.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = "Primero la categoría, después el stock",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF233B35),
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Podés crearla vacía y asignar productos cuando los agregues al inventario.",
                    color = Color(0xFF64736D),
                    fontSize = 14.sp,
                    lineHeight = 20.sp
                )
            }
        }
    }
}

@Composable
fun BotonesFormulario(isEditMode: Boolean, onCrearClick: () -> Unit, onCancelarClick: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(
            onClick = onCrearClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE2EFE9), // Verde muy clarito
                contentColor = Color(0xFF233B35) // Verde oscuro
            ),
            elevation = ButtonDefaults.buttonElevation(0.dp)
        ) {
            Text(
                text = if (isEditMode) "Guardar cambios" else "Crear categoría",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
        }
        
        Text(
            text = "Cancelar",
            fontWeight = FontWeight.Bold,
            color = Color(0xFF285E52),
            fontSize = 16.sp,
            modifier = Modifier
                .clickable { onCancelarClick() }
                .padding(8.dp)
        )
    }
}