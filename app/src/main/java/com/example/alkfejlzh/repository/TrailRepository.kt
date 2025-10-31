package com.example.alkfejlzh.repository

import com.example.alkfejlzh.local.TrailDao
import com.example.alkfejlzh.model.Trail
import com.example.alkfejlzh.model.TrailDTO
import com.example.alkfejlzh.remote.TrailApiService
import kotlinx.coroutines.flow.Flow

class TrailRepository(
    private val trailApiService: TrailApiService,
    private val trailDao: TrailDao
) {
    fun getFavoriteTrails(): Flow<List<Trail>> {
        return trailDao.getAllTrails()
    }

    suspend fun getTrails(): List<Trail> {
        return trailApiService.getTrails().map { it.toTrail() }
    }

    suspend fun getTrailById(id: Long): Trail? {
        val favorite = trailDao.getTrailById(id)
        if (favorite != null) return favorite

        return getTrails().find { it.id == id }
    }

    suspend fun saveTrail(trail: Trail) {
        trailDao.insert(trail)
    }

    suspend fun deleteTrail(trail: Trail) {
        trailDao.delete(trail)
    }
}

private fun TrailDTO.toTrail(): Trail {
    return Trail(
        id = id,
        name = name,
        location = location,
        distanceKm = distanceKm,
        difficulty = difficulty,
        elevationGain = elevationGain,
        durationHours = durationHours,
        description = description
    )
}