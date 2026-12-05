package com.example.babystock2.ui.producto

import com.example.babystock2.domain.Producto

data class ProductoListaUiState(
    val productos: List<Producto> = emptyList(),
    val searchQuery: String = ""
)
