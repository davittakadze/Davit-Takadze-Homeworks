package com.example.homeworkstbc.presentation.screen.addRecipe.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.homeworkstbc.databinding.ItemAddRecipeFooterBinding

class AddRecipeFooterAdapter(
    private val onSaveClicked: () -> Unit
) : RecyclerView.Adapter<AddRecipeFooterAdapter.FooterViewHolder>() {

    inner class FooterViewHolder(binding: ItemAddRecipeFooterBinding) : RecyclerView.ViewHolder(binding.root) {
        init {
            binding.btnSaveRecipe.setOnClickListener {
                onSaveClicked()
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FooterViewHolder {
        return FooterViewHolder(
            ItemAddRecipeFooterBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun getItemCount(): Int = 1

    override fun onBindViewHolder(holder: FooterViewHolder, position: Int) {}
}