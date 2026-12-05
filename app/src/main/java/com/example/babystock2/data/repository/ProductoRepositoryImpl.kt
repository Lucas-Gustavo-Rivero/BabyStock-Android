package com.example.babystock2.data.repository

import com.example.babystock2.data.dao.ProductoDao
import com.example.babystock2.domain.Producto
import com.example.babystock2.domain.toDomain
import com.example.babystock2.domain.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProductoRepositoryImpl(
    private val productoDao: ProductoDao
): ProductoRepository {
    override suspend fun insertProducto(
        producto: Producto,
        categoriaId: Int
    ): Result<Unit> {
        return try{
            productoDao.insertProducto(producto.toEntity(categoriaId))
            Result.success(Unit)
        }catch (e: Exception){
            Result.failure(e)
        }
    }

    override suspend fun updateProducto(producto: Producto): Result<Unit> {
        return try{
            productoDao.updateProducto(producto.toEntity())
            Result.success(Unit)
        }catch (e: Exception){
            Result.failure(e)
        }
    }

    override suspend fun deleteProducto(producto: Producto): Result<Unit> {
        return try {
            productoDao.deleteProducto(producto.toEntity())
            Result.success(Unit)
        }catch (e: Exception){
            Result.failure(e)
        }
    }

    override suspend fun getProductoById(id: Int): Result<Producto?> {
        return try {
            val producto = productoDao.getProductoConCategoriaPorId(productoId = id)?.toDomain()
            Result.success(producto)
        }catch (e: Exception){
            Result.failure(e)
        }
    }

    override fun getProductos(): Flow<List<Producto>> {
        return productoDao.getProductosConCategoria().map { entity ->
            entity.map{it.toDomain()}
        }
    }
}