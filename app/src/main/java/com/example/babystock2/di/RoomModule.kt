package com.example.babystock2.di

import com.example.babystock2.data.AppDataBase
import org.koin.dsl.module

val roomModule = module {
    single {
        AppDataBase.getDataBase(context = get())
    }

    single {
        get<AppDataBase>().CategoriaDao()
    }

    single {
        get<AppDataBase>().ProductoDao()
    }
}