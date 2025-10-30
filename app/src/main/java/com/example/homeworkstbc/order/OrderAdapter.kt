package com.example.homeworkstbc.order

import android.icu.text.SimpleDateFormat
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.OrderItemBinding
import java.util.Date
import java.util.Locale

class OrderAdapter(val changeStatus: (Int) -> Unit) : androidx.recyclerview.widget.ListAdapter<OrderItem, OrderAdapter.OrderViewHolder>(
    object : DiffUtil.ItemCallback<OrderItem>(){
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
    ): OrderViewHolder {
        return OrderViewHolder(OrderItemBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(
        holder: OrderViewHolder,
        position: Int
    ) {
        holder.bind()
    }

    inner class OrderViewHolder(val binding: OrderItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding){
            val item = getItem(bindingAdapterPosition)

            tvOrder.text = item.Order
            tvTrackingNumber.text = item.tacking_number
            tvQuanlityNumber.text = item.quanlity
            tvStatus.text = item.status.toString()

            when (item.status) {
                Status.PENDING -> tvStatus.setTextColor(ContextCompat.getColor(tvStatus.context, R.color.pending))
                Status.DELIVERED -> tvStatus.setTextColor(ContextCompat.getColor(tvStatus.context, R.color.delivered))
                else -> tvStatus.setTextColor(ContextCompat.getColor(tvStatus.context, R.color.cancelled))
            }

            val date = Date(item.date)
            val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
            val dateString = formatter.format(date)

            tvDate.text = dateString
            tvPrice.text = item.price

            if (item.status == Status.PENDING) btnDetails.setOnClickListener { changeStatus(item.id) }
            else btnDetails.setOnClickListener(null)
        }
    }
}