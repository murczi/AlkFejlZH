package com.example.alkfejlzh.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "trails")
data class Trail(
    @PrimaryKey
    val id: Long,
    val name: String,
    val location: String,
    val distanceKm: Double,
    val difficulty: String,
    val elevationGain: Int,
    val durationHours: Double,
    val description: String
)