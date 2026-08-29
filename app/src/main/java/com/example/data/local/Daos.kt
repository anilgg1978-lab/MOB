package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedJourneyDao {
    @Query("SELECT * FROM saved_journeys ORDER BY createdAt DESC")
    fun getAllJourneys(): Flow<List<SavedJourneyEntity>>

    @Query("SELECT * FROM saved_journeys WHERE id = :id LIMIT 1")
    suspend fun getJourneyById(id: String): SavedJourneyEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJourney(journey: SavedJourneyEntity)

    @Query("DELETE FROM saved_journeys WHERE id = :id")
    suspend fun deleteJourney(id: String)
}

@Dao
interface SavedDestinationDao {
    @Query("SELECT destinationId FROM saved_destinations")
    fun getSavedDestinationIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveDestination(entity: SavedDestinationEntity)

    @Query("DELETE FROM saved_destinations WHERE destinationId = :id")
    suspend fun removeSavedDestination(id: String)

    @Query("SELECT EXISTS(SELECT 1 FROM saved_destinations WHERE destinationId = :id)")
    suspend fun isDestinationSaved(id: String): Boolean
}
