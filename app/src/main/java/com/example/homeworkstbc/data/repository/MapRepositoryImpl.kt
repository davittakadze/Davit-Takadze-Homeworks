package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.common.LocationHelper
import com.example.homeworkstbc.data.mapper.toDomain
import com.example.homeworkstbc.data.mapper.toEntity
import com.example.homeworkstbc.data.source.local.MapItemDao
import com.example.homeworkstbc.data.source.remote.apiService.ApiService
import com.example.homeworkstbc.domain.model.MapItem
import com.example.homeworkstbc.domain.repository.MapRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.collections.map

@Singleton
class MapRepositoryImpl @Inject constructor(
    private val apiService: ApiService,
    private val mapItemDao: MapItemDao,
    private val locationHelper: LocationHelper
) : MapRepository {

    override fun getLocalItems(): Flow<List<MapItem>> {
        return mapItemDao.getAllItems().map { entityList ->
            entityList.map { it.toDomain() }
        }
    }

    override suspend fun getLocation(): android.location.Location? {
        return locationHelper.getCurrentLocation()
    }

    override suspend fun fetchAndCacheItems(latitude: Double?, longitude: Double?) {
        val lat = latitude ?: 41.7151
        val lon = longitude ?: 44.8271

        try {
            val remoteItemsDto = apiService.getMapData(lat, lon)

            val itemsToCache = remoteItemsDto.map { it.toEntity() }

            mapItemDao.deleteAll()
            mapItemDao.insertAll(itemsToCache)
        } catch (e: Exception) {
            throw e
        }
    }
}