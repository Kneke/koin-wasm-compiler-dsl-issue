package com.example.wasmerror

import android.app.Application
import com.example.wasmerror.di.initDi
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class MainApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        initDi {
            androidContext(this@MainApplication)
            androidLogger()
        }
    }
}
