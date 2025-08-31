package com.example.appfootballmatch

import android.app.Application
import com.example.appfootballmatch.koin.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class AppFootballMatchApplication : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@AppFootballMatchApplication)
            modules(appModule)
        }
    }
}
