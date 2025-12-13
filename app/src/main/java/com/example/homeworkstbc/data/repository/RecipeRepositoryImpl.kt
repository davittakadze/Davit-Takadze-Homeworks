package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.common.asResource
import com.example.homeworkstbc.data.mapper.toDomain
import com.example.homeworkstbc.data.source.remote.api_service.RecipeApiService
import com.example.homeworkstbc.domain.model.Recipe
import com.example.homeworkstbc.domain.model.Resource
import com.example.homeworkstbc.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class RecipeRepositoryImpl @Inject constructor(
    private val api: RecipeApiService,
    private val handleResponse: HandleResponse
) : RecipeRepository {

    override fun searchRecipes(query: String): Flow<Resource<List<Recipe>>> {
        return handleResponse.safeApiCall {
            api.searchRecipes(query)
        }.asResource { recipeResponse ->
            recipeResponse.recipes.map {
                it.toDomain()
            }
        }
    }
}