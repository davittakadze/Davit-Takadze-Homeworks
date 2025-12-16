package com.example.homeworkstbc.presentation.screen.my_recipe_details

import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.screen.myRecipes.model.MyRecipeModel
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject

@HiltViewModel
class MyRecipeDetailsViewModel @Inject constructor() : BaseViewModel<MyRecipeDetailsState,MyRecipeDetailsSideEffect>(MyRecipeDetailsState()) {

    fun onEvent(event: MyRecipeDetailsEvent) {
        when(event) {
            is MyRecipeDetailsEvent.LoadMyRecipe -> loadMyRecipe(event.recipe)
        }
    }

    private fun loadMyRecipe(recipe: MyRecipeModel) {
        updateState { it.copy(recipe = recipe) }
    }
}