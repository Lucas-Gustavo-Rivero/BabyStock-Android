package com.example.babystock2.ui.categoria

data class CategoriaFormUiState(
    val id: Int? = null,
    val Nombre: String = "",
    val ColorIcon: String = "",
    val Icon: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
