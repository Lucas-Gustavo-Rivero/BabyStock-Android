package com.example.babystock2.ui.producto

import com.example.babystock2.data.entity.UnidadMedida
import com.example.babystock2.domain.Categoria

data class ProductoFormUiState(
    val id: Int? = null,
    val Nombre: String = "",
    val Descripcion: String = "",
    val Cantidad: Int = 0,
    val Unidad: UnidadMedida = UnidadMedida.UNIDAD,
    val StockMinimo: Int = 0,
    val Seguimiento: Boolean = false,
    val CategoriaId: Int? = null,
    val categoriasDisponibles: List<com.example.babystock2.domain.CateogriaLista> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
