package com.example.babystock2.data.repository

import com.example.babystock2.domain.Categoria
import com.example.babystock2.domain.CategoriaDetail
import com.example.babystock2.domain.CateogriaLista
import kotlinx.coroutines.flow.Flow

interface CategoriaRepository {

    suspend fun insertCategoria(categoria: Categoria): Result<Unit>

    suspend fun updateCategoria(categoria: Categoria): Result<Unit>

    suspend fun deleteCategoria(categoria: Categoria): Result<Unit>

    fun getCategorias(): Flow<List<CateogriaLista>>

    suspend fun getCategoriaById(id: Int): Result<CategoriaDetail?>
}