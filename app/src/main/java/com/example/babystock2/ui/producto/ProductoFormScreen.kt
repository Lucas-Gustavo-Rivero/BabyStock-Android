package com.example.babystock2.ui.producto

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.babystock2.data.entity.UnidadMedida
import com.example.babystock2.domain.Categoria
import org.koin.androidx.compose.koinViewModel

@Composable
fun ProductoFormScreen(
    productoId: Int? = null,
    viewModel: ProductoFormViewModel = koinViewModel(),
    onNavigateBack: () -> Unit
) {

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { evento ->
            when(evento){
                is ProductoFormViewModel.UiEvent.VolverAtras -> {onNavigateBack()}
            }

        }
    }

    LaunchedEffect(productoId) {
        if (productoId != null && productoId != 0) {
            viewModel.cargarProducto(productoId)
        }
    }

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isEditMode = productoId != null && productoId != 0

    Scaffold(
        topBar = { TopBarProductoFormulario(isEditMode = isEditMode, onBackClick = onNavigateBack) },
        containerColor = Color(0xFFFBF8F3)
    ) { paddingValues ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color(0xFF233B35))
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = if (isEditMode) "Actualizá la información de tu inventario." else "Un lugar para cada cosa de tu bebé.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF64736D)
                )

                if (uiState.errorMessage != null) {
                    Text(text = uiState.errorMessage!!, color = MaterialTheme.colorScheme.error)
                }

                // Nombre
                CampoTextoProducto(
                    label = "Nombre del producto *",
                    value = uiState.Nombre,
                    onValueChange = { viewModel.onNombreChanged(it) },
                    placeholder = "Ej. Óleo calcáreo"
                )

                // Categoría (Dropdown)
                CampoCategoriaDropdown(
                    categorias = uiState.categoriasDisponibles,
                    categoriaSeleccionadaId = uiState.CategoriaId,
                    onCategoriaSelect = { viewModel.onCategoriaIdChanged(it) }
                )

                // Unidad de medida (Dropdown)
                CampoUnidadDropdown(
                    unidadSeleccionada = uiState.Unidad,
                    onUnidadSelect = { viewModel.onUnidadChanged(it) }
                )

                // Stock (Fila)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        CampoNumeroProducto(
                            label = "Stock actual *",
                            value = uiState.Cantidad.toString(),
                            onValueChange = { viewModel.onCantidadChanged(it.toIntOrNull() ?: 0) }
                        )
                    }
                    Box(modifier = Modifier.weight(1f)) {
                        CampoNumeroProducto(
                            label = "Stock mínimo",
                            value = uiState.StockMinimo.toString(),
                            onValueChange = { viewModel.onStockMinimoChanged(it.toIntOrNull() ?: 0) }
                        )
                    }
                }
                
                Text(
                    text = "Te avisamos cuando el stock esté por debajo del mínimo.",
                    color = Color(0xFF64736D),
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 8.dp) // Ajuste visual por el spacing de la columna
                )

                // Seguimiento
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { viewModel.onSeguimientoChanged(!uiState.Seguimiento) }
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = uiState.Seguimiento,
                        onCheckedChange = { viewModel.onSeguimientoChanged(it) },
                        colors = CheckboxDefaults.colors(checkedColor = Color(0xFF285E52))
                    )
                    Text(
                        text = "Activar seguimiento de stock mínimo",
                        color = Color(0xFF233B35),
                        fontSize = 14.sp
                    )
                }

                // Presentación
                CampoTextoProducto(
                    label = "Presentación · opcional",
                    value = uiState.Descripcion,
                    onValueChange = { viewModel.onDescripcionChanged(it) },
                    placeholder = "Ej. Botella de 500 ml"
                )

                // Card info
                CardInfoFormularioProducto(isEditMode = isEditMode)

                Spacer(modifier = Modifier.height(16.dp))

                BotonesFormularioProducto(
                    isEditMode = isEditMode,
                    onGuardarClick = { viewModel.guardarProducto() },
                    onCancelarClick = onNavigateBack
                )
                
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarProductoFormulario(isEditMode: Boolean, onBackClick: () -> Unit) {
    TopAppBar(
        title = {
            Text(
                text = if (isEditMode) "Editar producto" else "Nuevo producto",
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
fun CampoTextoProducto(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String
) {
    Column {
        Text(
            text = label,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF233B35),
            fontSize = 14.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = Color(0xFF9E9E9E)) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF285E52),
                unfocusedBorderColor = Color(0xFFE0E0E0),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            )
        )
    }
}

@Composable
fun CampoNumeroProducto(
    label: String,
    value: String,
    onValueChange: (String) -> Unit
) {
    Column {
        Text(
            text = label,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF233B35),
            fontSize = 14.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF285E52),
                unfocusedBorderColor = Color(0xFFE0E0E0),
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedTextColor = Color.Black,
                unfocusedTextColor = Color.Black
            )
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CampoCategoriaDropdown(
    categorias: List<com.example.babystock2.domain.CateogriaLista>,
    categoriaSeleccionadaId: Int?,
    onCategoriaSelect: (Int) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    
    val selectedText = categorias.find { it.id == categoriaSeleccionadaId }?.Nombre ?: "Seleccionar categoría"

    Column {
        Text(
            text = "Categoría *",
            fontWeight = FontWeight.Bold,
            color = Color(0xFF233B35),
            fontSize = 14.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = selectedText,
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF285E52),
                    unfocusedBorderColor = Color(0xFFE0E0E0),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black
                )
            )
            
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.background(Color.White)
            ) {
                categorias.forEach { categoria ->
                    DropdownMenuItem(
                        text = { Text(categoria.Nombre, color = Color(0xFF233B35)) },
                        onClick = {
                            onCategoriaSelect(categoria.id)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CampoUnidadDropdown(
    unidadSeleccionada: UnidadMedida,
    onUnidadSelect: (UnidadMedida) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val unidades = UnidadMedida.entries

    Column {
        Text(
            text = "Unidad de medida *",
            fontWeight = FontWeight.Bold,
            color = Color(0xFF233B35),
            fontSize = 14.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = unidadSeleccionada.name.lowercase().replaceFirstChar { it.uppercase() } + "s", // Ej: Unidades
                onValueChange = {},
                readOnly = true,
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF285E52),
                    unfocusedBorderColor = Color(0xFFE0E0E0),
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black
                )
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false },
                modifier = Modifier.background(Color.White)
            ) {
                unidades.forEach { unidad ->
                    DropdownMenuItem(
                        text = { Text(unidad.name.lowercase().replaceFirstChar { it.uppercase() }, color = Color(0xFF233B35)) },
                        onClick = {
                            onUnidadSelect(unidad)
                            expanded = false
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun CardInfoFormularioProducto(isEditMode: Boolean) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE2EFE9).copy(alpha = 0.5f)),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                Icons.Outlined.Info,
                contentDescription = "Info",
                tint = Color(0xFF285E52)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = if (isEditMode) "Los cambios se aplicarán solo a este producto." else "Completá los campos con * para habilitar la creación.",
                color = Color(0xFF233B35),
                fontSize = 14.sp,
                lineHeight = 20.sp
            )
        }
    }
}

@Composable
fun BotonesFormularioProducto(
    isEditMode: Boolean,
    onGuardarClick: () -> Unit,
    onCancelarClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Button(
            onClick = onGuardarClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isEditMode) Color(0xFF285E52) else Color(0xFFE2EFE9), // Verde oscuro editar, clarito crear
                contentColor = if (isEditMode) Color.White else Color(0xFF233B35)
            ),
            elevation = ButtonDefaults.buttonElevation(0.dp)
        ) {
            Text(
                text = if (isEditMode) "Guardar cambios" else "Crear producto",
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