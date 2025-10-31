package com.example.alkfejlzh.remote

import com.example.alkfejlzh.model.TrailDTO
import retrofit2.http.GET

interface TrailApiService {
    @GET("udemx/hr-resources/refs/heads/master/trails.json")
    suspend fun getTrails(): List<TrailDTO>
}