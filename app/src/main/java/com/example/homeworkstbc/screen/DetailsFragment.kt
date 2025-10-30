package com.example.homeworkstbc.screen


import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentDetailsBinding
import com.example.homeworkstbc.order.Status
import com.example.homeworkstbc.view_model.OrdersViewModel
import kotlin.getValue

class DetailsFragment : BaseFragment<FragmentDetailsBinding>(FragmentDetailsBinding::inflate) {
    private val viewModel: OrdersViewModel by activityViewModels()
    val args: DetailsFragmentArgs by navArgs()

    override fun bind() {
    }

    override fun listeners() = with(binding) {
        btnDelivered.setOnClickListener {
            viewModel.changeStatus(args.ItemId, Status.DELIVERED)

            val action = DetailsFragmentDirections.actionDetailsFragmentToOrdersFragment()
            findNavController().navigate(action)
        }

        btnCanceled.setOnClickListener {
            viewModel.changeStatus(args.ItemId, Status.CANCELED)

            val action = DetailsFragmentDirections.actionDetailsFragmentToOrdersFragment()
            findNavController().navigate(action)
        }
    }
}