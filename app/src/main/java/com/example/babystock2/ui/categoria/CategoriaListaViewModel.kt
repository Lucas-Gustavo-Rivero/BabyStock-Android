package com.example.babystock2.ui.categoria

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.babystock2.data.repository.CategoriaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class CategoriaListaViewModel(
    private val repository: CategoriaRepository
): ViewModel() {

    private val _searchQuery = MutableStateFlow<String>("")
    val uiState: StateFlow<CategoriaListaUiState> = combine(
        repository.getCategorias(),
        _searchQuery
    ){ categorias, searchQuery ->
        val listaFiltrada = categorias.filter { it.Nombre.contains(searchQuery, ignoreCase = true) }
        CategoriaListaUiState(
            categorias = listaFiltrada,
            searchQuery = searchQuery
        )
    }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = CategoriaListaUiState()
        )


    fun buscarCategoria(searchQuery: String){
        _searchQuery.value = searchQuery
    }
}
