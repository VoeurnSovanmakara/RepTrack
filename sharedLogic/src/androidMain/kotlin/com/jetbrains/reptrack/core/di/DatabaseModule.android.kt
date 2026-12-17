package com.jetbrains.reptrack.core.di

import androidx.room3.RoomDatabase
import com.jetbrains.reptrack.core.database.RepTrackDatabase
import com.jetbrains.reptrack.core.database.createDatabase
import org.koin.dsl.module

fun androidDatabaseModule(
    builder: RoomDatabase.Builder<RepTrackDatabase>
) = module {
    single<RepTrackDatabase> {
        createDatabase(builder)
    }
    single {
        get<RepTrackDatabase>().exerciseDao()
    }
}