package com.example.homeworkstbc.presentation.screen.home.post

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.ItemPostBinding
import com.google.android.flexbox.FlexboxLayout

class PostAdapter : ListAdapter<PostModel, PostAdapter.PostViewHolder>(PostDiffUtil()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PostViewHolder {
        val binding = ItemPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PostViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: PostViewHolder,
        position: Int
    ) {
        holder.bind()
    }

    inner class PostViewHolder(private val binding: ItemPostBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val item = getItem(bindingAdapterPosition)

            userName.text = item.firstName.plus(" ").plus(item.lastName)
            postText.text = item.postDesc
            postTime.text = item.formattedDate

            commentsCount.text =
                item.commentsCount.toString().plus(root.context.getString(R.string.comments))
            likesCount.text =
                item.likesCount.toString().plus(root.context.getString(R.string.likes))

            profileImage.load(item.avatar)

            val images = item.images
            val imageCount = images.size

            imageGalleryContainer.visibility = if (imageCount > 0) View.VISIBLE else View.GONE
            image1.visibility = View.GONE
            image2.visibility = View.GONE
            image3.visibility = View.GONE

            rightImagesContainer.visibility = View.GONE

            when (imageCount) {
                1 -> {
                    image1.visibility = View.VISIBLE
                    image1.load(images[0])

                    val params1 = image1.layoutParams as FlexboxLayout.LayoutParams
                    params1.flexBasisPercent = 1.0f
                    image1.layoutParams = params1
                }
                2 -> {
                    image1.visibility = View.VISIBLE
                    image1.load(images[0])
                    val params1 = image1.layoutParams as FlexboxLayout.LayoutParams
                    params1.flexBasisPercent = 0.5f
                    image1.layoutParams = params1

                    rightImagesContainer.visibility = View.VISIBLE
                    image2.visibility = View.VISIBLE
                    image2.load(images[1])
                }
                3 -> {
                    image1.visibility = View.VISIBLE
                    image1.load(images[0])
                    val params1 = image1.layoutParams as FlexboxLayout.LayoutParams
                    params1.flexBasisPercent = 0.6f
                    image1.layoutParams = params1

                    rightImagesContainer.visibility = View.VISIBLE
                    image2.visibility = View.VISIBLE
                    image3.visibility = View.VISIBLE
                    image2.load(images[1])
                    image3.load(images[2])
                }
            }

        }
    }
}

private class PostDiffUtil : DiffUtil.ItemCallback<PostModel>() {
    override fun areItemsTheSame(
        oldItem: PostModel,
        newItem: PostModel
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: PostModel,
        newItem: PostModel
    ): Boolean {
        return oldItem == newItem
    }

}