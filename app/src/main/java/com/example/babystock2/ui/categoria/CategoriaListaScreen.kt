package com.example.babystock2.ui.categoria

import android.widget.Space
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BabyChangingStation
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.babystock2.domain.Categoria
import com.example.babystock2.ui.components.BabyStockBottomBar
import org.koin.androidx.compose.koinViewModel
import androidx.core.graphics.toColorInt
import com.example.babystock2.R
import com.example.babystock2.domain.CateogriaLista

@Composable
fun CategoriaListaScreen(
    viewModel: CategoriaListaViewModel = koinViewModel(),
    onNavegateCreate: () -> Unit,
    onNavegateDetail: (Int) -> Unit,
    onNavigateToProductos: () -> Unit
){
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()


    Scaffold(
        modifier = Modifier.padding(16.dp), // Not sure why you put padding 16dp here for Scaffold, usually it is on the Column
        topBar ={HeaderScreen(onAddClick = {onNavegateCreate()})},
        bottomBar = {
            BabyStockBottomBar(
                currentRoute = "Categorías",
                onNavigateToProductos = onNavigateToProductos,
                onNavigateToCategorias = {}
            )
        },
        containerColor = Color(0xFFFBF8F3)
    ) {paddingValues ->
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues)
        ) {
            CategoriaSearch(searchQuery = uiState.searchQuery, onSearchQueryChange = {viewModel.buscarCategoria(searchQuery = it)})
            CategoriaListaHead(cantidad = uiState.categorias.size)
            CategoriaLista(
                categorias = uiState.categorias,
                onCategoriaClick = {onNavegateDetail(it)}
            )
        }
    }
}

@Composable
fun obtenerIconoCategoria(nombreIcono: String) = when (nombreIcono){
    "ic_gota" -> painterResource(id = R.drawable.ic_gota)
    "ic_botella" -> painterResource(id = R.drawable.ic_botella)
    else -> painterResource(id = R.drawable.ic_box)
}
@Composable
fun CategoriaCard(
    categoria: CateogriaLista,
    cantidadProductos: Int,
    onClick: () -> Unit
){
    val backgroundColor = try{
        Color(categoria.ColorIcon.toColorInt())
    }catch (e: Exception){
        Color(0xFFEAEAEA)
    }

    val subtitulo = when(cantidadProductos){
        0 -> "Sin productos todavía"
        else -> "$cantidadProductos productos"
    }

    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        ),
        elevation = CardDefaults.cardElevation(0.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(64.dp).background(color = backgroundColor, shape = RoundedCornerShape(18.dp)),
                contentAlignment = Alignment.Center
            ){
                Icon(
                    painter = obtenerIconoCategoria(categoria.Icon),
                    contentDescription = categoria.Nombre,
                    tint = Color(0xFF233B35),
                    modifier = Modifier.size(32.dp)
                )
            }
            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = categoria.Nombre,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF233B35),
                    fontSize = 18.sp
                )
                Text(
                    text = subtitulo,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF64736D),
                    fontSize = 14.sp
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = "Ver detalles",
                tint = Color(0xFF64736D)
            )
        }
    }
}

@Composable
fun CategoriaLista(
    categorias: List<CateogriaLista>,
    onCategoriaClick: (Int) -> Unit
){
    if (categorias.isEmpty()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "No hay categorías disponibles aún",
                style = MaterialTheme.typography.bodyLarge,
                color = Color(0xFF64736D)
            )
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp),
            contentPadding = PaddingValues(vertical = 8.dp)
        ) {
            items(items = categorias, key = {it.id}){ categoria ->
                CategoriaCard(
                    categoria = categoria,
                    cantidadProductos = categoria.CantidadProducto,
                    onClick = {onCategoriaClick(categoria.id)}
                )
            }
        }
    }
}

@Composable
fun CategoriaListaHead(cantidad: Int){
    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 8.dp)) {
        Text(
            "Cada cosa, en su lugar.",
            style = MaterialTheme.typography.displayMedium,
            fontSize = 22.sp
        )
        Text(
            text = "$cantidad categorías para organizar tu día a día",
            style = MaterialTheme.typography.labelLarge,
            fontSize = 14.sp
            )
    }
}

@Composable
fun CategoriaSearch(
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit
){
    Card(
        modifier = Modifier.fillMaxWidth().padding(18.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 18.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(Icons.Default.Search, contentDescription = "Buscar Categoria", tint = Color(0xFF64736D)
            )
            TextField(
                modifier = Modifier.weight(1f),
                value = searchQuery,
                onValueChange = onSearchQueryChange,
                singleLine = true,
                placeholder = {Text("Buscar una categoría")},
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
fun HeaderScreen(
    onAddClick: () -> Unit
){

    Column(
        modifier = Modifier.fillMaxWidth().padding(18.dp),
        horizontalAlignment = Alignment.Start,
    ) {
        Text("BabyStock", style = MaterialTheme.typography.labelLarge, color = Color(0xFF285E52), fontSize = 17.sp)
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("Categorías", style = MaterialTheme.typography.displaySmall, color = Color(0xFF233B35), fontSize = 30.sp)
            FilledIconButton(
                onClick = onAddClick,
                modifier = Modifier.size(54.dp),
                shape = RoundedCornerShape(20.dp),
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = Color(0xFF285E52),
                    contentColor = Color(0xFFFFFFFF)
                )
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Agregar categoria")
            }
        }
    }
}