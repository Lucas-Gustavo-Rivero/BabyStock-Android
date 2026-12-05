package com.example.babystock2.di

import com.example.babystock2.data.repository.CategoriaRepository
import com.example.babystock2.data.repository.CategoriaRepositoryImpl
import com.example.babystock2.data.repository.ProductoRepository
import com.example.babystock2.data.repository.ProductoRepositoryImpl
import org.koin.dsl.module

val repositoryModule = module {
    single<CategoriaRepository> {
        CategoriaRepositoryImpl(categoriaDao = get())
    }
    single<ProductoRepository>{
        ProductoRepositoryImpl(productoDao = get())
    }
}