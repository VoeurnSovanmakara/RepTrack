package com.jetbrains.reptrack.core.di

import android.content.Context
import com.jetbrains.reptrack.core.database.RepTrackDatabase
import com.jetbrains.reptrack.core.database.createDatabase
import com.jetbrains.reptrack.core.database.getDatabaseBuilder
import org.koin.core.context.startKoin
import org.koin.dsl.module

fun doInitKoin(context: Context) {
    val databaseModule = module {
        single<RepTrackDatabase> {
            createDatabase(
                getDatabaseBuilder(context)
            )
        }

        single {
            get<RepTrackDatabase>().exerciseDao()
        }
    }

    startKoin {
        modules(
            appModule,
            databaseModule
        )
    }
}