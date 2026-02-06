package dev.alejo.ksafekmp.di

import dev.alejo.ksafekmp.example.ExampleViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val presentationModule = module {
    viewModelOf(::ExampleViewModel)
}