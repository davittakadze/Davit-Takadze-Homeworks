package com.example.homeworkstbc.data.repository

import com.example.homeworkstbc.data.common.HandleResponse
import com.example.homeworkstbc.data.common.asResource
import com.example.homeworkstbc.data.mapper.toDomain
import com.example.homeworkstbc.data.source.remote.api_service.DetailsApiService
import com.example.homeworkstbc.data.source.remote.api_service.RecipeApiService
import com.example.homeworkstbc.domain.model.Recipe
import com.example.homeworkstbc.domain.model.RecipeDetails
import com.example.homeworkstbc.domain.model.Resource
import com.example.homeworkstbc.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RecipeRepositoryImpl @Inject constructor(
    private val recipeApiService: RecipeApiService,
    private val handleResponse: HandleResponse,
    private val detailsApiService: DetailsApiService
) : RecipeRepository {

    override fun searchRecipes(query: String): Flow<Resource<List<Recipe>>> {
        return handleResponse.safeApiCall {
            recipeApiService.searchRecipes(query)
        }.asResource { recipeResponse ->
            recipeResponse.recipes.map {
                it.toDomain()
            }
        }
    }

    override fun getRecipeDetails(id: String): Flow<Resource<RecipeDetails>> {
        return handleResponse.safeApiCall {
            detailsApiService.getRecipeDetails(id)
        }.asResource { recipe ->
            recipe.recipe.toDomain()
        }
    }
}