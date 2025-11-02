package com.example.homeworkstbc.order_status.adapter

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.widget.ImageViewCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.OrderItemBinding
import com.example.homeworkstbc.order_status.OrderItem
import com.example.homeworkstbc.order_status.Status

class CompletedAdapter(val onClickReview: (Int) -> Unit) : ListAdapter<OrderItem, CompletedAdapter.CompletedViewHolder>(
    object : DiffUtil.ItemCallback<OrderItem>() {
        override fun areItemsTheSame(
            oldItem: OrderItem,
            newItem: OrderItem
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: OrderItem,
            newItem: OrderItem
        ): Boolean {
            return oldItem == newItem
        }

    }
){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CompletedViewHolder {
        return CompletedViewHolder(OrderItemBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(
        holder: CompletedViewHolder,
        position: Int
    ) {
        holder.bind()
    }

    inner class CompletedViewHolder(val binding: OrderItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding){
            val item = getItem(bindingAdapterPosition)

            tvProductName.text = item.productName
            ivImage.setImageResource(item.image)
            ImageViewCompat.setImageTintList(ivColor, ColorStateList.valueOf(ContextCompat.getColor(ivColor.context,
                item.colorRes
            )))
            tvColorName.text = item.colorName
            tvQuantity.text = tvQuantity.context.getString(R.string.qty, item.quantity)
            tvStatus.text = if(item.status == Status.IN_DELIVERY) "In Delivery"
            else "Completed"

            tvPrice.text = item.price
            button.text = item.button

            if (item.button == "Leave Review") button.setOnClickListener { onClickReview(item.id) }
            else button.setOnClickListener(null)
        }
    }
}