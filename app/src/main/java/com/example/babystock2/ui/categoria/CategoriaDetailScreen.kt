package com.example.babystock2.ui.categoria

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
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.foundation.BorderStroke
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import com.example.babystock2.domain.Categoria
import com.example.babystock2.domain.ProductoSinCate
import com.example.babystock2.domain.CategoriaDetail
import org.koin.androidx.compose.koinViewModel

@Composable
fun CategoriaDetailScreen(
    categoriaId: Int,
    viewModel: CategoriaDetailViewModel = koinViewModel(),
    onNavigateBack: () -> Unit,
    onNavigateEdit: (Int) -> Unit
) {
    // Estado para controlar el diálogo
    var showDeleteDialog by remember { mutableStateOf(false) }

    // 1. Escuchamos los eventos únicos (Volver atrás al borrar)
    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { evento ->
            when(evento){
                is CategoriaDetailViewModel.UiEvent.VolverAtras -> {
                    onNavigateBack()
                }
            }
        }
    }

    // 2. Ordenamos cargar la categoría al iniciar
    LaunchedEffect(categoriaId) {
        viewModel.cargarCategoria(categoriaId)
    }

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = { TopBarDetalle(onBackClick = onNavigateBack) },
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
            // El ! al final es seguro acá porque si isLoading es false y no hay error, la categoría NO es null.
            val categoriaDetail = uiState.categoria!! 

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 24.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                
                Text(
                    text = "DETALLE DE CATEGORÍA",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF64736D),
                    letterSpacing = 1.sp
                )

                HeroCardCategoria(categoriaDetail = categoriaDetail)

                SeccionProductos(
                    categoria = categoriaDetail.categoria,
                    productos = categoriaDetail.productos,
                    onProductoClick = {} //TODO: Navegar a detalle producto si es necesario
                )
                
                Spacer(modifier = Modifier.weight(1f)) // Empuja los botones hacia abajo

                BotonesDetalle(
                    onEditClick = { onNavigateEdit(categoriaDetail.categoria.id) },
                    onDeleteClick = { showDeleteDialog = true } // Acá abrimos el diálogo!
                )
                
                Spacer(modifier = Modifier.height(16.dp))
            }
            
            // Acá usamos el componente del Diálogo si showDeleteDialog es true
            if (showDeleteDialog) {
                DialogoConfirmarEliminacion(
                    nombreCategoria = categoriaDetail.categoria.Nombre,
                    onDismiss = { showDeleteDialog = false },
                    onConfirm = { 
                        showDeleteDialog = false
                        viewModel.eliminarCategoria(categoriaDetail.categoria.id)
                    }
                )
            }
        }
    }
}

@Composable
fun DialogoConfirmarEliminacion(
    nombreCategoria: String,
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
                // Ícono de tachito rojo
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

                // Título
                Text(
                    text = "¿Eliminar producto?", // Dejé "producto" como en la foto, aunque sea categoría
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF233B35),
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Texto descriptivo
                Text(
                    text = "Se quitará $nombreCategoria de tu inventario.\nEsta acción no se puede deshacer.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF64736D),
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Botón Rojo (Confirmar)
                Button(
                    onClick = onConfirm,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFB3261E), // Rojo de tu diseño
                        contentColor = Color.White
                    )
                ) {
                    Text("Sí, eliminar producto", fontWeight = FontWeight.Bold)
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Botón Cancelar (Bordeado)
                OutlinedButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Color(0xFFE2EFE9)), // Borde verde clarito
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color(0xFF285E52) // Texto verde oscuro
                    )
                ) {
                    Text("Cancelar", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarDetalle(onBackClick: () -> Unit) {
    TopAppBar(
        title = {
            Text(
                text = "Tu categoría",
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
fun HeroCardCategoria(categoriaDetail: CategoriaDetail) {
    val categoria = categoriaDetail.categoria
    val productos = categoriaDetail.productos
    val totalProductos = productos.size
    val totalStockBajo = productos.count { it.Seguimiento && it.Cantidad <= it.StockMinimo }

    val backgroundColor = try {
        Color(categoria.ColorIcon.toColorInt())
    } catch (e: Exception) {
        Color(0xFFE2EFE9) // Default verde clarito
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Ícono
                Box(
                    modifier = Modifier
                        .size(64.dp)
                        .background(Color.White.copy(alpha = 0.5f), RoundedCornerShape(20.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = obtenerIconoCategoria(categoria.Icon),
                        contentDescription = null,
                        tint = Color(0xFF233B35),
                        modifier = Modifier.size(32.dp)
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                // Textos
                Column {
                    Text(
                        text = categoria.Nombre,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF233B35),
                        fontSize = 26.sp
                    )
                    Text(
                        text = "Categoría · BS-C01", // Hardcodeado por ahora
                        color = Color(0xFF285E52),
                        fontSize = 14.sp
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            // Resumen de productos
            Row(verticalAlignment = Alignment.Bottom) {
                Text(
                    text = "$totalProductos",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF233B35),
                    fontSize = 36.sp,
                    modifier = Modifier.alignByBaseline()
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if(totalProductos == 1) "producto" else "productos",
                    color = Color(0xFF285E52),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.alignByBaseline()
                )
            }
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = "$totalStockBajo con stock bajo",
                color = Color(0xFF285E52),
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun SeccionProductos(
    categoria: Categoria,
    productos: List<ProductoSinCate>,
    onProductoClick: (Int) -> Unit
) {
    Column {
        Text(
            text = "Productos de esta categoría",
            fontWeight = FontWeight.Bold,
            color = Color(0xFF233B35),
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        if (productos.isEmpty()) {
            // Placeholder vacío
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(16.dp))
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Sin productos todavía",
                    color = Color(0xFF64736D),
                    fontSize = 14.sp
                )
            }
        } else {
            // Lista de productos
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                productos.forEach { producto ->
                    ProductoMiniCard(
                        producto = producto,
                        categoria = categoria,
                        onClick = { onProductoClick(producto.id) }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Un cambio de nombre no afecta tus productos.",
            color = Color(0xFF64736D),
            fontSize = 12.sp
        )
    }
}

@Composable
fun ProductoMiniCard(
    producto: ProductoSinCate,
    categoria: Categoria,
    onClick: () -> Unit
) {
    val isStockBajo = producto.Seguimiento && producto.Cantidad <= producto.StockMinimo
    
    // El fondo hereda directamente el color de la categoría (naranja clarito, verde clarito, etc.)
    val backgroundColor = try {
        Color(categoria.ColorIcon.toColorInt())
    } catch (e: Exception) {
        Color(0xFFE2EFE9)
    }
    
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Ícono cuadrado redondeado con el color de la categoría
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(color = backgroundColor, shape = RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = obtenerIconoCategoria(categoria.Icon),
                    contentDescription = null,
                    tint = Color(0xFF233B35), // Color del trazo del ícono
                    modifier = Modifier.size(28.dp)
                )
            }
            
            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = producto.Nombre,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF233B35),
                    fontSize = 16.sp
                )
                
                // Texto de cantidad y alerta de stock
                val textoCantidad = "${producto.Cantidad} ${producto.Unidad.name.lowercase()}s" 
                val estadoStockTexto = if (isStockBajo) " · stock bajo" else " disponibles"
                
                Text(
                    text = "$textoCantidad$estadoStockTexto",
                    color = Color(0xFF64736D),
                    fontSize = 13.sp
                )
            }
            
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Ver detalle",
                tint = Color(0xFF64736D), // Grisáceo como en la imagen
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
fun BotonesDetalle(onEditClick: () -> Unit, onDeleteClick: () -> Unit) {
    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Botón Editar
        Button(
            onClick = onEditClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF285E52), // Verde oscuro
                contentColor = Color.White
            ),
            elevation = ButtonDefaults.buttonElevation(0.dp)
        ) {
            Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Editar categoría", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }

        // Botón Eliminar
        Button(
            onClick = onDeleteClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFCEAE8), // Rojito claro de fondo
                contentColor = Color(0xFFB3261E)    // Rojo oscuro de material para el texto
            ),
            elevation = ButtonDefaults.buttonElevation(0.dp)
        ) {
            Icon(Icons.Default.DeleteOutline, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Eliminar categoría", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}