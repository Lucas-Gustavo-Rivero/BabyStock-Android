package com.example.babystock2

import android.app.Application
import com.example.babystock2.di.repositoryModule
import com.example.babystock2.di.roomModule
import com.example.babystock2.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class MyApp: Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@MyApp)
            modules(repositoryModule, viewModelModule, roomModule)
        }
    }
}