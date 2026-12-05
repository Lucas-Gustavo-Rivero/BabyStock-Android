package com.example.babystock2.ui.producto


import com.example.babystock2.domain.Producto

data class ProductoDetailUiState(
    val producto: Producto? = null,
    val isLoading: Boolean = true,
    val errorMessage: String? = null

    )
