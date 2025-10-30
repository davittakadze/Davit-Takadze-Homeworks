package com.example.homeworkstbc.filter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.FilterItemBinding

class FilterAdapter(val toggleSelect: (Int) -> Unit): ListAdapter<FilterItem, FilterAdapter.FilterViewHolder>(
    object : DiffUtil.ItemCallback<FilterItem>() {
        override fun areItemsTheSame(
            oldItem: FilterItem,
            newItem: FilterItem
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: FilterItem,
            newItem: FilterItem
        ): Boolean {
            return oldItem == newItem
        }

    }
) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FilterViewHolder {
        return FilterViewHolder(FilterItemBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: FilterViewHolder, position: Int) {
        holder.bind()
    }

    inner class FilterViewHolder(val binding: FilterItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val item = getItem(bindingAdapterPosition)

            tvFilter.text = item.text
            if (item.isSelected) {
                tvFilter.setBackgroundResource(R.drawable.filter_btn_selected)
                tvFilter.setTextColor(ContextCompat.getColor(tvFilter.context, R.color.white))
            } else {
                tvFilter.setBackgroundResource(R.drawable.filter_btn_normal)
                tvFilter.setTextColor(ContextCompat.getColor(tvFilter.context, R.color.black))
            }

            tvFilter.setOnClickListener {
                toggleSelect(item.id)
            }
        }
    }
}