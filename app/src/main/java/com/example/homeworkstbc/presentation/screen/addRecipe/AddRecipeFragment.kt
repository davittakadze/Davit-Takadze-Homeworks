package com.example.homeworkstbc.presentation.screen.addRecipe

import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.ConcatAdapter
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.FragmentAddRecipeBinding
import com.example.homeworkstbc.presentation.common.BaseFragment
import com.example.homeworkstbc.presentation.extension.collectFlow
import com.example.homeworkstbc.presentation.extension.showSnackBar
import com.example.homeworkstbc.presentation.screen.addRecipe.adapter.AddRecipeFooterAdapter
import com.example.homeworkstbc.presentation.screen.addRecipe.adapter.AddRecipeHeaderAdapter
import com.example.homeworkstbc.presentation.screen.addRecipe.adapter.AddRecipeIngredientsAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AddRecipeFragment : BaseFragment<FragmentAddRecipeBinding>(FragmentAddRecipeBinding::inflate) {

    private val viewModel: AddRecipeViewModel by viewModels()

    private lateinit var headerAdapter: AddRecipeHeaderAdapter
    private lateinit var ingredientsAdapter: AddRecipeIngredientsAdapter
    private lateinit var footerAdapter: AddRecipeFooterAdapter

    override fun bind() {
        observe()
        setupAdapters()
        setupRecyclerView()
    }

    override fun listeners() = with(binding){
        btnAddIngredient.setOnClickListener {
            viewModel.onEvent(AddRecipeEvent.AddIngredient)
        }
    }

    fun observe() = with(binding) {
        collectFlow(viewModel.state) { state ->
            ingredientsAdapter.submitList(state.ingredients)
        }
        collectFlow(viewModel.sideEffect) {
            when (it) {
                is AddRecipeSideEffect.ShowError -> root.showSnackBar(it.message)
                AddRecipeSideEffect.SaveSuccess -> {
                    val action = AddRecipeFragmentDirections.actionAddRecipeFragmentToHomeNavGraph()
                    findNavController().navigate(action)
                }
            }
        }
    }

    private fun setupAdapters() {
        headerAdapter = AddRecipeHeaderAdapter(
            onTitleChanged = { text -> viewModel.onEvent(AddRecipeEvent.TitleChanged(text)) },
            onInstructionsChanged = { text -> viewModel.onEvent(AddRecipeEvent.InstructionsChanged(text)) }
        )

        ingredientsAdapter = AddRecipeIngredientsAdapter(
            onIngredientChanged = { position, text ->
                viewModel.onEvent(AddRecipeEvent.IngredientChanged(position, text))
            },
            onRemoveClicked = { position ->
                viewModel.onEvent(AddRecipeEvent.RemoveIngredient(position))
            }
        )

        footerAdapter = AddRecipeFooterAdapter(
            onSaveClicked = {
                viewModel.onEvent(AddRecipeEvent.SaveRecipe)
            }
        )
    }

    private fun setupRecyclerView() {
        val concatAdapter = ConcatAdapter(headerAdapter, ingredientsAdapter, footerAdapter)
        binding.addRecipeRecyclerView.adapter = concatAdapter
    }
}