package com.example.homeworkstbc.screen

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homeworkstbc.screen.ProductItem
import com.example.homeworkstbc.databinding.ItemLayoutBinding

class Adapter : ListAdapter<ProductItem, Adapter.ProductViewHolder>(
    object : DiffUtil.ItemCallback<ProductItem>(){
        override fun areItemsTheSame(
            oldItem: ProductItem,
            newItem: ProductItem
        ): Boolean {
            return oldItem.categoryType == newItem.categoryType
        }

        override fun areContentsTheSame(
            oldItem: ProductItem,
            newItem: ProductItem
        ): Boolean {
            return oldItem == newItem
        }
    }
) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {
        return ProductViewHolder(ItemLayoutBinding.inflate(LayoutInflater.from(parent.context), parent,false))
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind()
    }

    inner class ProductViewHolder(private val binding: ItemLayoutBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val currentProduct = getItem(bindingAdapterPosition)

            person.setImageResource(currentProduct.image)
            title.text = currentProduct.title
            price.text = currentProduct.price
        }
    }

}