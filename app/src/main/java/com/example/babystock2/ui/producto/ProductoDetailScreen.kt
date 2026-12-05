package com.example.babystock2.ui.producto

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.core.graphics.toColorInt
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.babystock2.domain.Producto
import com.example.babystock2.ui.categoria.obtenerIconoCategoria
import org.koin.androidx.compose.koinViewModel

@Composable
fun ProductoDetailScreen(
    productoId: Int,
    viewModel: ProductoDetailViewModel = koinViewModel(),
    onNavigateBack: () -> Unit,
    onNavigateEdit: (Int) -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { evento ->
            when (evento) {
                is ProductoDetailViewModel.UiEvent.VolverAtras -> {
                    onNavigateBack()
                }
            }
        }
    }

    LaunchedEffect(productoId) {
        viewModel.cargarProducto(productoId)
    }

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = { TopBarProductoDetalle(onBackClick = onNavigateBack) },
        containerColor = Color(0xFFFBF8F3)
    ) { paddingValues ->
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color(0xFF233B35))
            }
        } else if (uiState.errorMessage != null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(uiState.errorMessage!!, color = MaterialTheme.colorScheme.error)
            }
        } else {
            val producto = uiState.producto!!

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Text(
                    text = "DETALLE DEL PRODUCTO",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF64736D),
                    letterSpacing = 1.sp
                )

                HeroCardProducto(producto = producto)

                StockStatusCard(producto = producto)
                
                DetallesListProducto(producto = producto)

                Spacer(modifier = Modifier.weight(1f))

                BotonesDetalleProducto(
                    onEditClick = { onNavigateEdit(producto.id) },
                    onDeleteClick = { showDeleteDialog = true }
                )
                
                Spacer(modifier = Modifier.height(16.dp))
            }

            if (showDeleteDialog) {
                DialogoConfirmarEliminacionProducto(
                    nombreProducto = producto.Nombre,
                    onDismiss = { showDeleteDialog = false },
                    onConfirm = {
                        showDeleteDialog = false

                        viewModel.eliminarProducto(producto.id)
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarProductoDetalle(onBackClick: () -> Unit) {
    TopAppBar(
        title = {
            Text(
                text = "Tu producto",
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
fun HeroCardProducto(producto: Producto) {
    val backgroundColor = try {
        Color(producto.categoria?.ColorIcon?.toColorInt() ?: 0xFFE2EFE9.toInt())
    } catch (e: Exception) {
        Color(0xFFE2EFE9)
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .background(Color.White.copy(alpha = 0.5f), RoundedCornerShape(24.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = obtenerIconoCategoria(producto.categoria?.Icon ?: "ic_box"),
                    contentDescription = null,
                    tint = Color(0xFF233B35),
                    modifier = Modifier.size(36.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = producto.Nombre,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF233B35),
                fontSize = 26.sp
            )
            
            if (!producto.Descripcion.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = producto.Descripcion + " · ID BS-${String.format("%03d", producto.id)}", 
                    color = Color(0xFF233B35).copy(alpha = 0.8f),
                    fontSize = 14.sp
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Etiquetas (Pills)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start
            ) {
                // Etiqueta de Categoría
                Box(
                    modifier = Modifier
                        .background(Color.White.copy(alpha = 0.5f), RoundedCornerShape(12.dp))
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = producto.categoria?.Nombre ?: "Sin categoría",
                        color = Color(0xFF285E52),
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
                
                // Etiqueta de Stock (si corresponde)
                if (producto.Cantidad < producto.StockMinimo) {
                    Spacer(modifier = Modifier.width(8.dp))
                    Box(
                        modifier = Modifier
                            .background(Color(0xFFF3D3BD), RoundedCornerShape(12.dp)) // Naranja clarito
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = "Stock bajo",
                            color = Color(0xFFB3261E), // Texto rojo/naranja oscuro
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StockStatusCard(producto: Producto) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = "Stock actual",
                    color = Color(0xFF64736D),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = producto.Cantidad.toString(),
                        color = Color(0xFF233B35),
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.alignByBaseline()
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = producto.Unidad.name.lowercase(),
                        color = Color(0xFF64736D),
                        fontSize = 14.sp,
                        modifier = Modifier.alignByBaseline()
                    )
                }
            }
            
            Column {
                Text(
                    text = "Mínimo recomendado",
                    color = Color(0xFF64736D),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "${producto.StockMinimo} ${producto.Unidad.name.lowercase()}s",
                    color = Color(0xFF233B35),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun DetallesListProducto(producto: Producto) {
    Column {
        Text(
            text = "Los detalles",
            fontWeight = FontWeight.Bold,
            color = Color(0xFF233B35),
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        HorizontalDivider(color = Color(0xFFE0E0E0))
        
        // Fila Categoría
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Categoría", color = Color(0xFF64736D), fontSize = 14.sp)
            Text(producto.categoria?.Nombre ?: "Sin categoría", fontWeight = FontWeight.Bold, color = Color(0xFF233B35), fontSize = 14.sp)
        }
        
        HorizontalDivider(color = Color(0xFFE0E0E0))
        
        // Fila Unidad
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Unidad de medida", color = Color(0xFF64736D), fontSize = 14.sp)
            Text(
                text = producto.Unidad.name.lowercase().replaceFirstChar { it.uppercase() }, 
                fontWeight = FontWeight.Bold, 
                color = Color(0xFF233B35), 
                fontSize = 14.sp
            )
        }
        
        HorizontalDivider(color = Color(0xFFE0E0E0))
    }
}

@Composable
fun BotonesDetalleProducto(onEditClick: () -> Unit, onDeleteClick: () -> Unit) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(
            onClick = onEditClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF285E52),
                contentColor = Color.White
            )
        ) {
            Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Editar producto", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }

        Button(
            onClick = onDeleteClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFCEAE8),
                contentColor = Color(0xFFB3261E)
            ),
            elevation = ButtonDefaults.buttonElevation(0.dp)
        ) {
            Icon(Icons.Default.DeleteOutline, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Eliminar producto", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}

@Composable
fun DialogoConfirmarEliminacionProducto(
    nombreProducto: String,
    onDismiss: () -> Unit,
    onConfirm: () -> Unit
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(dismissOnBackPress = true, dismissOnClickOutside = true)
    ) {
        Card(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFFBF8F3)),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color(0xFFFCEAE8), RoundedCornerShape(12.dp))
                        .align(Alignment.Start),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.DeleteOutline,
                        contentDescription = "Eliminar",
                        tint = Color(0xFFB3261E)
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "¿Eliminar producto?",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF233B35),
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Se quitará $nombreProducto de tu inventario.\nEsta acción no se puede deshacer.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF64736D),
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = onConfirm,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFB3261E),
                        contentColor = Color.White
                    )
                ) {
                    Text("Sí, eliminar producto", fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Color(0xFFE2EFE9)),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color(0xFF285E52)
                    )
                ) {
                    Text("Cancelar", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}