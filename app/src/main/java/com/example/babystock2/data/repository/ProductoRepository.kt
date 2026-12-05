package com.example.babystock2.data.repository

import com.example.babystock2.domain.Producto
import kotlinx.coroutines.flow.Flow

interface ProductoRepository {
    suspend fun insertProducto(producto: Producto, categoriaId: Int): Result<Unit>
    suspend fun updateProducto(producto: Producto): Result<Unit>
    suspend fun deleteProducto(producto: Producto): Result<Unit>
    suspend fun getProductoById(id: Int): Result<Producto?>
    fun getProductos(): Flow<List<Producto>>
}