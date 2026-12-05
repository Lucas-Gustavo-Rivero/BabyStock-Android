package com.example.babystock2.ui.categoria

import com.example.babystock2.domain.Categoria
import com.example.babystock2.domain.CateogriaLista

data class CategoriaListaUiState(
    val categorias: List<CateogriaLista> = emptyList(),
    val searchQuery: String = ""
)

