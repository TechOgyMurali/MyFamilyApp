package com.myfamily.app

import android.app.Application
import com.myfamily.app.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MyFamilyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyFamilyApplication)
            modules(appModule)
        }
    }
}
