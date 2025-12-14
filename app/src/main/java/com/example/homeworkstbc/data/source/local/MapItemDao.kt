package com.example.homeworkstbc.data.source.local


import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MapItemDao {
    @Query("SELECT * FROM map_items")
    fun getAllItems(): Flow<List<MapItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<MapItemEntity>)

    @Query("DELETE FROM map_items")
    suspend fun deleteAll()
}