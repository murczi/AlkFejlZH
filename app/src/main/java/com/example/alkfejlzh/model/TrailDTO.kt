package com.example.alkfejlzh.model

data class TrailDTO(
    val id: Long,
    val name: String,
    val location: String,
    val distanceKm: Double,
    val difficulty: String,
    val elevationGain: Int,
    val durationHours: Double,
    val description: String
)