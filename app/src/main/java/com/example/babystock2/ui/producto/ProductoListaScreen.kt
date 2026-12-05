package com.example.babystock2.ui.producto

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.babystock2.domain.Producto
import com.example.babystock2.ui.categoria.obtenerIconoCategoria
import com.example.babystock2.ui.components.BabyStockBottomBar
import org.koin.androidx.compose.koinViewModel

@Composable
fun ProductoListaScreen(
    viewModel: ProductoListaViewModel = koinViewModel(),
    onNavigateCreate: () -> Unit,
    onNavigateDetail: (Int) -> Unit,
    onNavigateToCategorias: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = { HeaderProductoLista(onAddClick = onNavigateCreate) },
        bottomBar = { 
            BabyStockBottomBar(
                currentRoute = "Productos",
                onNavigateToProductos = {}, 
                onNavigateToCategorias = onNavigateToCategorias
            ) 
        },
        containerColor = Color(0xFFFBF8F3)
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            ProductoSearch(
                searchQuery = uiState.searchQuery,
                onSearchQueryChange = { viewModel.buscarProducto(it) }
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            SummaryCardProductos(productoLista = uiState.productos)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Tus productos · ${uiState.productos.size}",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF233B35),
                    fontSize = 14.sp
                )
                Text(
                    text = "Recientes",
                    color = Color(0xFF64736D),
                    fontSize = 12.sp
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))

            ProductoLista(
                productos = uiState.productos,
                onProductoClick = onNavigateDetail
            )
        }
    }
}

@Composable
fun HeaderProductoLista(onAddClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp),
        horizontalAlignment = Alignment.Start,
    ) {
        Text("babyStock", style = MaterialTheme.typography.labelLarge, color = Color(0xFF285E52), fontSize = 17.sp)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Productos", style = MaterialTheme.typography.displaySmall, color = Color(0xFF233B35), fontSize = 32.sp, fontWeight = FontWeight.Bold)
            FilledIconButton(
                onClick = onAddClick,
                modifier = Modifier.size(54.dp),
                shape = RoundedCornerShape(20.dp),
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color(0xFF285E52),
                    contentColor = Color(0xFFFFFFFF)
                )
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Agregar producto")
            }
        }
    }
}

@Composable
fun ProductoSearch(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(Icons.Default.Search, contentDescription = "Buscar producto", tint = Color(0xFF64736D))
            TextField(
                modifier = Modifier.weight(1f),
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                singleLine = true,
                placeholder = { Text("Buscar un producto", color = Color(0xFF64736D)) },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    disabledContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    disabledIndicatorColor = Color.Transparent
                )
            )
        }
    }
}

@Composable
fun SummaryCardProductos(productoLista: List<Producto>) {

    val totalProductos = productoLista.size
    val totalCategoria = productoLista.mapNotNull { it.categoria?.id }.distinct().count()
    val totalStockBajo = productoLista.count{it.Cantidad <= it.StockMinimo}

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFE2EFE9)),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {
            Text(
                text = "Todo listo para cuidar",
                fontWeight = FontWeight.Bold,
                color = Color(0xFF233B35),
                fontSize = 18.sp
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "$totalProductos productos · $totalCategoria categorías · $totalStockBajo con stock bajo", // Hardcodeado por ahora
                color = Color(0xFF285E52),
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun ProductoLista(
    productos: List<Producto>,
    onProductoClick: (Int) -> Unit
) {
    if (productos.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No hay productos disponibles aún",
                style = MaterialTheme.typography.bodyLarge,
                color = Color(0xFF64736D)
            )
        }
    } else {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            items(items = productos, key = { it.id }) { producto ->
                ProductoCard(
                    producto = producto,
                    onClick = { onProductoClick(producto.id) }
                )
            }
        }
    }
}

@Composable
fun ProductoCard(
    producto: Producto,
    onClick: () -> Unit
) {
    val backgroundColor = try {
        Color(producto.categoria?.ColorIcon?.toColorInt() ?: 0xFFEAEAEA.toInt())
    } catch (e: Exception) {
        Color(0xFFEAEAEA)
    }
    
    val iconName = producto.categoria?.Icon ?: "ic_box"
    
    val isStockBajo = producto.Seguimiento && producto.Cantidad <= producto.StockMinimo
    val badgeBackgroundColor = if (isStockBajo) Color(0xFFFFEBEE) else backgroundColor
    val badgeTextColor = if (isStockBajo) Color(0xFFB3261E) else Color(0xFF233B35)
    
    // Muestra "Higiene · botella de 500 ml" o solo la categoría/descripción si falta algo
    val subtitulo = buildString {
        append(producto.categoria?.Nombre ?: "Sin categoría")
        if (!producto.Descripcion.isNullOrBlank()) {
            append(" · ${producto.Descripcion}")
        }
    }

    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(color = backgroundColor, shape = RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = obtenerIconoCategoria(iconName),
                    contentDescription = null,
                    tint = Color(0xFF233B35),
                    modifier = Modifier.size(28.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = producto.Nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF233B35),
                    fontSize = 16.sp
                )
                Text(
                    text = subtitulo,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF64736D),
                    fontSize = 12.sp,
                    maxLines = 1
                )
            }
            
            Spacer(modifier = Modifier.width(8.dp))
            
            // Etiqueta de cantidad (ej: 1 ud.)
            Box(
                modifier = Modifier
                    .background(badgeBackgroundColor, RoundedCornerShape(12.dp))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(
                    text = "${producto.Cantidad} ${producto.Unidad.name.take(2).lowercase()}.",
                    fontWeight = FontWeight.Bold,
                    color = badgeTextColor,
                    fontSize = 12.sp
                )
            }
        }
    }
}
