package com.jetbrains.reptrack.core.di

import org.koin.core.context.startKoin


fun doInitKoinIos() {
    startKoin {
        modules(
            appModule,
            iosDatabaseModule()
        )
    }
}