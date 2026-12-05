package com.example.babystock2.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.example.babystock2.ui.categoria.CategoriaDetailScreen
import com.example.babystock2.ui.categoria.CategoriaFormScreen
import com.example.babystock2.ui.categoria.CategoriaListaScreen
import com.example.babystock2.ui.producto.ProductoDetailScreen
import com.example.babystock2.ui.producto.ProductoFormScreen
import com.example.babystock2.ui.producto.ProductoListaScreen

@Composable
fun AppNavigation(){


    val backStack = rememberNavBackStack(ProductoLista)

    NavDisplay(
        backStack = backStack,
        onBack = {backStack.removeLastOrNull()},
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),
        entryProvider = entryProvider {

            entry<CategoriaLista> {
                CategoriaListaScreen(
                    onNavegateCreate = {backStack.add(CategoriaCrear)},
                    onNavegateDetail = {id -> backStack.add(CategoriaDetalle(id))},
                    onNavigateToProductos = {
                        backStack.clear()
                        backStack.add(ProductoLista)
                    }
                )
            }
            entry<CategoriaCrear> {
                CategoriaFormScreen(categoriaId = null, onNavigateBack = {backStack.removeLastOrNull()})
            }
            entry<CategoriaDetalle>{key ->
                CategoriaDetailScreen(categoriaId = key.id,
                    onNavigateBack = {backStack.removeLastOrNull()},
                    onNavigateEdit = {id -> backStack.add(CategoriaModificar(id))})
            }
            entry<CategoriaModificar> {key ->
                CategoriaFormScreen(categoriaId = key.id, onNavigateBack = {backStack.removeLastOrNull()})
            }
            
            // --- PRODUCTOS ---
            entry<ProductoLista> {
                ProductoListaScreen(
                    onNavigateCreate = { backStack.add(ProductoCrear) },
                    onNavigateDetail = { id -> backStack.add(ProductoDetalle(id)) },
                    onNavigateToCategorias = { 
                        backStack.clear()
                        backStack.add(CategoriaLista) 
                    }
                )
            }
            entry<ProductoCrear> {
                ProductoFormScreen(productoId = null, onNavigateBack = { backStack.removeLastOrNull() })
            }
            entry<ProductoDetalle> { key ->
                ProductoDetailScreen(
                    productoId = key.id,
                    onNavigateBack = { backStack.removeLastOrNull() },
                    onNavigateEdit = { id -> backStack.add(ProductoModificar(id)) }
                )
            }
            entry<ProductoModificar> { key ->
                ProductoFormScreen(productoId = key.id, onNavigateBack = { backStack.removeLastOrNull() })
            }
        }
    )
}