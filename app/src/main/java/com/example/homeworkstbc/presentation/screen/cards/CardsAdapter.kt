package com.example.homeworkstbc.presentation.screen.cards

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.ItemCardBinding
import com.example.homeworkstbc.domain.model.Card

class CardsAdapter : ListAdapter<Card, CardsAdapter.CardViewHolder>(CardDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val binding = ItemCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CardViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        holder.bind()
    }

    inner class CardViewHolder(private val binding: ItemCardBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind() = with(binding){
            val item = getItem(bindingAdapterPosition)
            ivImage.load(R.mipmap.test)

            tvTitle.text = item.title
            tvLocation.text = item.location
            tvAltitude.text = item.altitudeMeters.toString()

            tvRating.text = "★".repeat(item.rating)
        }
    }
}

class CardDiffCallback : DiffUtil.ItemCallback<Card>() {
    override fun areItemsTheSame(oldItem: Card, newItem: Card): Boolean {
        return oldItem.title == newItem.title
    }

    override fun areContentsTheSame(oldItem: Card, newItem: Card): Boolean {
        return oldItem == newItem
    }
}