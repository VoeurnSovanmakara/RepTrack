package com.jetbrains.reptrack.core.database.entity

import androidx.room3.Entity
import androidx.room3.Index
import androidx.room3.PrimaryKey

@Entity(
    tableName = "exercises",
    indices = [
        Index(value = ["name"]),
        Index(value = ["primaryMuscleGroup"]),
        Index(value = ["equipment"]),
        Index(value = ["exerciseType"])
    ]
)
data class ExerciseEntity(
    @PrimaryKey
    val id: String,

    val name: String,
    val description: String? = null,

    val primaryMuscleGroup: String,
    val equipment: String,
    val exerciseType: String,

    val instructions: String? = null,

    val isCustom: Boolean = false,
    val isArchived: Boolean = false,

    val createdAt: Long,
    val updatedAt: Long
)