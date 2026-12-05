package com.example.babystock2.di

import com.example.babystock2.ui.categoria.CategoriaDetailViewModel
import com.example.babystock2.ui.categoria.CategoriaFormViewModel
import com.example.babystock2.ui.categoria.CategoriaListaViewModel
import com.example.babystock2.ui.producto.ProductoDetailViewModel
import com.example.babystock2.ui.producto.ProductoFormViewModel
import com.example.babystock2.ui.producto.ProductoListaViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val viewModelModule = module {

    viewModel {
        CategoriaListaViewModel(repository = get())
    }
    
    viewModel {
        CategoriaFormViewModel(repository = get())
    }

    viewModel{
        CategoriaDetailViewModel(repository = get())
    }

    viewModel{
        ProductoListaViewModel(repository = get())
    }

    viewModel {
        ProductoDetailViewModel(repository = get())
    }

    viewModel {
        ProductoFormViewModel(productoRepository = get(), categoriaRepository = get())
    }
}