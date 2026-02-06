package dev.alejo.ksafekmp.di

import eu.anifantakis.lib.ksafe.KSafe
import org.koin.android.ext.koin.androidApplication
import org.koin.dsl.module

actual val platformModule = module {
    single<KSafe> {
        KSafe(androidApplication())
    }
}