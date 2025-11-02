package com.example.homeworkstbc.screen

import android.content.res.ColorStateList
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.widget.ImageViewCompat
import androidx.fragment.app.activityViewModels
import com.example.homeworkstbc.R
import com.example.homeworkstbc.databinding.BottomSheetReviewBinding
import com.example.homeworkstbc.order_status.OrderItem
import com.example.homeworkstbc.order_status.Status
import com.example.homeworkstbc.view_model.OrdersViewModel
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

private const val ARG_ITEM_ID = "arg_item_id"

class ReviewBottomSheetFragment : BottomSheetDialogFragment() {
    private var _binding: BottomSheetReviewBinding? = null
    private val binding get() = _binding!!
    private val viewModel: OrdersViewModel by activityViewModels()
    private var itemId: Int = -1


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            itemId = it.getInt(ARG_ITEM_ID)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = BottomSheetReviewBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        bind()
        listeners()
    }

    private fun bind() = with(binding) {
        if (itemId == -1) {
            dismiss()
            return
        }

        val item = viewModel.completedOrders.value.find { it.id == itemId }?.let {
            insertItemView(it)
        }
    }

    private fun insertItemView(item: OrderItem) = with(binding){
        with(itemInclude){
            val color = ContextCompat.getColor(requireContext(), R.color.selected_item_bg)
            root.backgroundTintList = ColorStateList.valueOf(color)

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
            button.visibility = View.GONE
        }
    }

    private fun listeners() = with(binding){
        buttonCancel.setOnClickListener {
            dismiss()
        }

        buttonSubmit.setOnClickListener {
            viewModel.addReview(itemId)
            dismiss()
        }
    }



    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance(itemId: Int) : ReviewBottomSheetFragment {
            val fragment = ReviewBottomSheetFragment()
            val args = Bundle().apply {
                putInt(ARG_ITEM_ID, itemId)
            }
            fragment.arguments = args
            return fragment
        }
    }
}