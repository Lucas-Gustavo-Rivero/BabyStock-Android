package com.example.babystock2.ui.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object CategoriaLista: NavKey

@Serializable
data object CategoriaCrear: NavKey

@Serializable
data class CategoriaDetalle(val id: Int): NavKey

@Serializable
data class CategoriaModificar(val id: Int): NavKey

@Serializable
data object ProductoLista: NavKey

@Serializable
data object ProductoCrear: NavKey

@Serializable
data class ProductoDetalle(val id: Int): NavKey

@Serializable
data class ProductoModificar(val id: Int): NavKey