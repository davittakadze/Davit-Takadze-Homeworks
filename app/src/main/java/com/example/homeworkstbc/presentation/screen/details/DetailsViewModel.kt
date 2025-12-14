package com.example.homeworkstbc.presentation.screen.details

import androidx.lifecycle.viewModelScope
import com.example.homeworkstbc.domain.model.Resource
import com.example.homeworkstbc.domain.use_case.recipe.GetRecipeDetailsUseCase
import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class DetailsViewModel @Inject constructor(private val getRecipeDetailsUseCase : GetRecipeDetailsUseCase) : BaseViewModel<DetailsState, DetailsSideEffect>(DetailsState()){

    fun onEvent(event: DetailsEvent) {
        when(event) {
            is DetailsEvent.GetRecipeDetails -> getRecipeDetails(event.recipeId)
            DetailsEvent.OnFavoriteClicked -> onFavoriteClicked()
        }
    }

    private fun onFavoriteClicked() {
        updateState { it.copy(isFavorite = !it.isFavorite) }
    }
    fun getRecipeDetails(recipeId: String) {
        viewModelScope.launch {
            getRecipeDetailsUseCase(recipeId).collect { resource ->
                when(resource) {
                    is Resource.Error -> {
                        emitSideEffect(DetailsSideEffect.ShowError)
                        updateState { it.copy(isLoading = false) }
                    }
                    is Resource.Loader -> updateState { it.copy(isLoading = resource.isLoading) }
                    is Resource.Success -> {
                        emitSideEffect(DetailsSideEffect.ShowRecipeDetails(resource.data.toPresentation()))
                        updateState { it.copy(isLoading = false) }
                    }
                }
            }
        }
    }
}