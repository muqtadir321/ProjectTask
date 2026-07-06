package com.example.projecttask

import android.app.Application
import com.example.projecttask.core.di.InitKoin

class AppClass(): Application() {

    override fun onCreate() {
        super.onCreate()
        InitKoin(this).load()
    }
}