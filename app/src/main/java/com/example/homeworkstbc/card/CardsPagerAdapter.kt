package com.example.homeworkstbc.card

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.homeworkstbc.card.CardItem
import com.example.homeworkstbc.databinding.MastercardItemBinding
import com.example.homeworkstbc.databinding.VisaCardItemBinding

class CardsPagerAdapter : ListAdapter<CardItem, RecyclerView.ViewHolder>(
    object : DiffUtil.ItemCallback<CardItem>() {
        override fun areItemsTheSame(
            oldItem: CardItem,
            newItem: CardItem
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: CardItem,
            newItem: CardItem
        ): Boolean {
            return oldItem == newItem
        }

    }
) {
    var onCardLongClickListener: ((CardItem) -> Unit)? = null

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {
        return when (viewType) {
            VIEW_TYPE_MASTER -> MastercardViewHolder(
                MastercardItemBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )

            else -> VisaViewHolder(
                VisaCardItemBinding.inflate(
                    LayoutInflater.from(parent.context),
                    parent,
                    false
                )
            )
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {
        when (holder) {
            is MastercardViewHolder -> holder.bind()
            is VisaViewHolder -> holder.bind()
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (currentList[position].cardType) {
            "master_card" -> VIEW_TYPE_MASTER
            else  -> VIEW_TYPE_VISA
        }
    }

    inner class MastercardViewHolder(val binding: MastercardItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val item = currentList[bindingAdapterPosition]
            val cardNumberList = item.cardNumber.split(" ")
            tvCardNumOne.text = cardNumberList[0]
            tvCardNumTwo.text = cardNumberList[1]
            tvCardNumThree.text = cardNumberList[2]
            tvCardNumFour.text = cardNumberList[3]


            tvHolderName.text = item.holderName
            tvValidThru.text = item.validThru

            binding.root.setOnLongClickListener {
                onCardLongClickListener?.invoke(item)
                true
            }
        }
    }

    inner class VisaViewHolder(val binding: VisaCardItemBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind() = with(binding) {
            val item = currentList[bindingAdapterPosition]
            val cardNumberList = item.cardNumber.split(" ")
            tvCardNumOne.text = cardNumberList[0]
            tvCardNumTwo.text = cardNumberList[1]
            tvCardNumThree.text = cardNumberList[2]
            tvCardNumFour.text = cardNumberList[3]


            tvHolderName.text = item.holderName
            tvValidThru.text = item.validThru

            binding.root.setOnLongClickListener {
                onCardLongClickListener?.invoke(item)
                true
            }
        }
    }

    companion object {
        private const val VIEW_TYPE_MASTER = 1
        private const val VIEW_TYPE_VISA = 2
    }
}