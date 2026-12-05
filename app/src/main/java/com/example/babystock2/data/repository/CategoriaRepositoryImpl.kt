package com.example.babystock2.data.repository

import com.example.babystock2.data.dao.CategoriaDao
import com.example.babystock2.domain.Categoria
import com.example.babystock2.domain.CategoriaDetail
import com.example.babystock2.domain.CateogriaLista
import com.example.babystock2.domain.toDomain
import com.example.babystock2.domain.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CategoriaRepositoryImpl(
    private val categoriaDao: CategoriaDao
): CategoriaRepository {

    override suspend fun insertCategoria(categoria: Categoria): Result<Unit> {
        return try {
            categoriaDao.insert(categoria.toEntity())
            Result.success(Unit)
        }catch (e: Exception){
            Result.failure(e)
        }
    }

    override suspend fun updateCategoria(categoria: Categoria): Result<Unit> {
        return try{
            categoriaDao.update(categoria.toEntity())
            Result.success(Unit)
        }catch (e: Exception){
            Result.failure(e)
        }
    }

    override suspend fun deleteCategoria(categoria: Categoria): Result<Unit> {
        return try{
            categoriaDao.delete(categoria.toEntity())
            Result.success(Unit)
        }catch (e: Exception){
            Result.failure(e)
        }
    }

    override fun getCategorias(): Flow<List<CateogriaLista>> {
        return categoriaDao.getCategoriasConConteo().map { entity ->
            entity.map { it.toDomain()  }
        }
    }

    override suspend fun getCategoriaById(id: Int): Result<CategoriaDetail?> {
        return try{
            val categoria = categoriaDao.getCategoriaConProductos(id)?.toDomain()
            Result.success(categoria)
        }catch (e: Exception){
            Result.failure(e)
        }
    }

}
