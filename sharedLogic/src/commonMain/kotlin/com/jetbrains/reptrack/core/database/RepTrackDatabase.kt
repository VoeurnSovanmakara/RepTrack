package com.jetbrains.reptrack.core.database

import androidx.room3.ConstructedBy
import androidx.room3.Database
import androidx.room3.RoomDatabase
import androidx.room3.RoomDatabaseConstructor
import com.jetbrains.reptrack.core.database.dao.ExerciseDao
import com.jetbrains.reptrack.core.database.entity.ExerciseEntity

@Database(
    entities = [
        ExerciseEntity::class
    ],
    version = 1,
)

@ConstructedBy(RepTrackDatabaseConstructor::class)
abstract class RepTrackDatabase : RoomDatabase() {
    abstract fun exerciseDao(): ExerciseDao
}

@Suppress("KotlinNoActualForExpect")
expect object RepTrackDatabaseConstructor :
    RoomDatabaseConstructor<RepTrackDatabase> {
    override fun initialize(): RepTrackDatabase
}