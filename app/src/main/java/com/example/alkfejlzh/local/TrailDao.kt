package com.example.alkfejlzh.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.alkfejlzh.model.Trail
import kotlinx.coroutines.flow.Flow

@Dao
interface TrailDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(trail: Trail)

    @Delete
    suspend fun delete(trail: Trail)

    @Query("SELECT * FROM trails WHERE id = :id")
    suspend fun getTrailById(id: Long): Trail?

    @Query("SELECT * FROM trails")
    fun getAllTrails(): Flow<List<Trail>>
}