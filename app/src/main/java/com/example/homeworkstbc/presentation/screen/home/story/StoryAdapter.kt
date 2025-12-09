package com.example.homeworkstbc.presentation.screen.home.story

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.homeworkstbc.databinding.ItemStoryBinding

class StoryAdapter : ListAdapter<StoryModel, StoryAdapter.StoryViewHolder>(StoryDiffUtil()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): StoryViewHolder {
        val binding = ItemStoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return StoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) {
        holder.bind()
    }

    inner class StoryViewHolder(private val binding: ItemStoryBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding){
            val item = getItem(bindingAdapterPosition)
            storyTitle.text = item.title
            storyImage.load(item.cover)
        }
    }
}

private class StoryDiffUtil : DiffUtil.ItemCallback<StoryModel>() {
    override fun areItemsTheSame(
        oldItem: StoryModel,
        newItem: StoryModel
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: StoryModel,
        newItem: StoryModel
    ): Boolean {
        return oldItem == newItem
    }

}