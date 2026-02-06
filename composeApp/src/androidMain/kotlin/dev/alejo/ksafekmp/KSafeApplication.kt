package dev.alejo.ksafekmp

import android.app.Application
import dev.alejo.ksafekmp.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class KSafeApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin {
            androidContext(this@KSafeApplication)
            androidLogger()
        }
    }
}