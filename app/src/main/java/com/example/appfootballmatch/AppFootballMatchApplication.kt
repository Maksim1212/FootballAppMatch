package com.example.appfootballmatch

import android.app.Application
import android.util.Log
import com.example.appfootballmatch.koin.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class AppFootballMatchApplication : Application() {
    override fun onCreate() {
        Log.d("AppInit", "Starting Koin with appModule")
        super.onCreate()

        startKoin {
            androidContext(this@AppFootballMatchApplication)
            modules(appModule)
        }
    }
}
