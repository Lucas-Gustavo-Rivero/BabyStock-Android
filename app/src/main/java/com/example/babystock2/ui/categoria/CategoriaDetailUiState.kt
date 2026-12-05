package com.example.babystock2.ui.categoria

import com.example.babystock2.domain.Categoria
import com.example.babystock2.domain.CategoriaDetail

data class CategoriaDetailUiState(
    val categoria: CategoriaDetail? = null,
    val isLoading: Boolean = true,
    val errorMessage: String? = null
)
