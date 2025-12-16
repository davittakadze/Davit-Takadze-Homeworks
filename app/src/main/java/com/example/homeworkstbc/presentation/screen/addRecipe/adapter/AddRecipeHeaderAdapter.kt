package com.example.homeworkstbc.presentation.screen.addRecipe.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.widget.doOnTextChanged
import androidx.recyclerview.widget.RecyclerView
import com.example.homeworkstbc.databinding.ItemAddRecipeHeaderBinding

class AddRecipeHeaderAdapter(
    private val onTitleChanged: (String) -> Unit,
    private val onInstructionsChanged: (String) -> Unit
) : RecyclerView.Adapter<AddRecipeHeaderAdapter.HeaderViewHolder>() {

    inner class HeaderViewHolder(private val binding: ItemAddRecipeHeaderBinding) :
        RecyclerView.ViewHolder(binding.root) {
        init {
            binding.etRecipeTitle.doOnTextChanged { text, _, _, _ ->
                onTitleChanged(text.toString())
            }
            binding.etRecipeInstructions.doOnTextChanged { text, _, _, _ ->
                onInstructionsChanged(text.toString())
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HeaderViewHolder {
        return HeaderViewHolder(
            ItemAddRecipeHeaderBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun getItemCount(): Int = 1

    override fun onBindViewHolder(holder: HeaderViewHolder, position: Int) {}
}