package com.example.homeworkstbc.presentation.screen.home

import com.example.homeworkstbc.domain.usecase.product.GetCategoryUseCase
import com.example.homeworkstbc.domain.usecase.product.GetProductsUseCase
import com.example.homeworkstbc.presentation.common.BaseViewModel
import com.example.homeworkstbc.presentation.screen.home.mapper.toPresentation
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getProductsUseCase: GetProductsUseCase,
    private val getCategoryUseCase: GetCategoryUseCase,
) :
    BaseViewModel<HomeState, HomeEvent, HomeSideEffect>(HomeState()) {

    override fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.FetchProducts -> fetchProducts()
            is HomeEvent.FetchCategories -> fetchCategories()
            is HomeEvent.OnCategoryClick -> {
                val updatedCategories = state.value.categories.map { category ->
                    category.copy(isSelected = (category.id == event.category.id))
                }
                val filteredProducts =
                    if (event.category.category.equals("all", ignoreCase = true)) {
                        state.value.items
                    } else {
                        state.value.items.filter { product ->
                            product.categoryType == event.category.category
                        }
                    }
                updateState {
                    it.copy(
                        categories = updatedCategories,
                        filteredItems = filteredProducts
                    )
                }
            }

            is HomeEvent.OnFavoriteClick -> {
                val updatedAllItems = state.value.items.map { product ->
                    if (product.id == event.product.id) {
                        product.copy(isSelected = !product.isSelected)
                    } else {
                        product
                    }
                }

                val updatedFilteredItems = state.value.filteredItems.map { product ->
                    if (product.id == event.product.id) {
                        product.copy(isSelected = !product.isSelected)
                    } else {
                        product
                    }
                }

                updateState { it.copy(items = updatedAllItems, filteredItems = updatedFilteredItems) }
            }
        }
    }

    private fun fetchCategories() {
        handleResponse(
            apiCall = { getCategoryUseCase.invoke() },
            onSuccess = { categories ->
                val updatedCategories = categories.map {
                    if (it.category.equals("all", ignoreCase = true)) {
                        it.toPresentation().copy(isSelected = true)
                    } else {
                        it.toPresentation()
                    }
                }

                updateState {
                    it.copy(
                        categories = updatedCategories,
                        loader = false
                    )
                }
            },
            onError = { resource ->
                updateState { it.copy(loader = false) }
                emitSideEffect(HomeSideEffect.ShowSnack(resource))
            },
            onLoading = { updateState { it.copy(loader = true) } }
        )
    }

    private fun fetchProducts() {
        handleResponse(
            apiCall = { getProductsUseCase.invoke() },
            onSuccess = { products ->
                updateState {
                    val mappedProducts = products.map { it.toPresentation() }
                    it.copy(
                        items = mappedProducts,
                        filteredItems = mappedProducts,
                        loader = false
                    )
                }
            },
            onError = { resource ->
                updateState { it.copy(loader = false) }
                emitSideEffect(HomeSideEffect.ShowSnack(resource))
            },
            onLoading = { updateState { it.copy(loader = true) } }
        )
    }
}