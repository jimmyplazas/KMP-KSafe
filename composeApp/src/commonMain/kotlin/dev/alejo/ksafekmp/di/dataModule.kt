package dev.alejo.ksafekmp.di

import dev.alejo.ksafekmp.data.auth.KSafeSessionStorage
import dev.alejo.ksafekmp.domain.SessionStorage
import dev.alejo.ksafekmp.example.ExampleViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val dataModule = module {
    singleOf(::KSafeSessionStorage) bind SessionStorage::class
}