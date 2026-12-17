package com.jetbrains.reptrack.core.di

import com.jetbrains.reptrack.core.database.RepTrackDatabase
import com.jetbrains.reptrack.core.database.createDatabase
import com.jetbrains.reptrack.core.database.getDatabaseBuilder
import org.koin.dsl.module

fun iosDatabaseModule() = module {
    single<RepTrackDatabase> {
        createDatabase(getDatabaseBuilder())
    }
    single {
        get<RepTrackDatabase>().exerciseDao()
    }
}