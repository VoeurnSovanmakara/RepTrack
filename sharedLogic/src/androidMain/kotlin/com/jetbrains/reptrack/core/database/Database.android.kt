package com.jetbrains.reptrack.core.database

import android.content.Context
import androidx.room3.Room
import androidx.room3.RoomDatabase

fun getDatabaseBuilder(
    context: Context
): RoomDatabase.Builder<RepTrackDatabase> {
    val appContext = context.applicationContext
    val dbFile = appContext.getDatabasePath("reptrack.db")

    return Room.databaseBuilder<RepTrackDatabase>(
        context = appContext,
        name = dbFile.absolutePath
    )
}