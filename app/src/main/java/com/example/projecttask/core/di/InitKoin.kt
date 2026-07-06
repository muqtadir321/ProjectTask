package com.example.projecttask.core.di

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin
import org.koin.core.context.loadKoinModules

class InitKoin(var context: Application) {

    fun load() {
        startKoin {
            androidContext(context)
            androidLogger()
            loadKoinModules(listOf(diModule))
        }
    }
}