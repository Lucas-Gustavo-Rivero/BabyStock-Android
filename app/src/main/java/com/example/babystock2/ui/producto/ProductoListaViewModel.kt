package com.example.babystock2.ui.producto

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.babystock2.data.repository.ProductoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

class ProductoListaViewModel(
    private val repository: ProductoRepository
): ViewModel() {

    private val _searchQuery = MutableStateFlow<String>("")
    val uiState: StateFlow<ProductoListaUiState> = combine(
        repository.getProductos(),
        _searchQuery
    ){
        productos, searchQuery ->
        val listaFiltrada = productos.filter{it.Nombre.contains(searchQuery, ignoreCase = true)}
        ProductoListaUiState(
            productos = listaFiltrada,
            searchQuery = searchQuery
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = ProductoListaUiState()
    )

    fun buscarProducto(query: String){
        _searchQuery.value = query
    }
}