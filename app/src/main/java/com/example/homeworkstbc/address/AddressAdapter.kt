package com.example.homeworkstbc.address

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homeworkstbc.address.AddressItem
import com.example.homeworkstbc.databinding.ItemLayoutBinding

class AddressAdapter(
    private val onRadioSelected: (Int) -> Unit,
    private val onEditSelected: (AddressItem) -> Unit
) : ListAdapter<AddressItem, AddressAdapter.AddressViewHolder>(
    object : DiffUtil.ItemCallback<AddressItem>() {
        override fun areItemsTheSame(
            oldItem: AddressItem,
            newItem: AddressItem
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: AddressItem,
            newItem: AddressItem
        ): Boolean {
            return oldItem == newItem
        }

    }
) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): AddressViewHolder {
        return AddressViewHolder(
            ItemLayoutBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(
        holder: AddressViewHolder,
        position: Int
    ) {
        holder.bind()
    }

    inner class AddressViewHolder(private val binding: ItemLayoutBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val item = getItem(bindingAdapterPosition)

            textViewTitle.text = item.title
            tvAddress.text = item.fullAddress

            btnRadio.isChecked = item.isSelected
            btnEdit.isEnabled = item.isSelected

            btnRadio.setOnClickListener {
                if (!item.isSelected)
                    onRadioSelected.invoke(item.id)
            }

            btnEdit.setOnClickListener {
                if (btnEdit.isEnabled)
                    onEditSelected.invoke(item)
            }
        }
    }
}