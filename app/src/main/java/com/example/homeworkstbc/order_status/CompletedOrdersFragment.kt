package com.example.homeworkstbc.order_status

import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homeworkstbc.view_model.OrdersViewModel
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentCompletedOrdersBinding
import com.example.homeworkstbc.order_status.adapter.ActiveAdapter
import com.example.homeworkstbc.order_status.adapter.CompletedAdapter
import com.example.homeworkstbc.screen.ReviewBottomSheetFragment
import kotlinx.coroutines.launch
import kotlin.getValue

class CompletedOrdersFragment : BaseFragment<FragmentCompletedOrdersBinding>(
    FragmentCompletedOrdersBinding::inflate) {
    private val viewModel: OrdersViewModel by activityViewModels()
    private val completedAdapter: CompletedAdapter by lazy { CompletedAdapter() { itemId ->
        val reviewSheet = ReviewBottomSheetFragment.newInstance(itemId)
        reviewSheet.show(parentFragmentManager, "ReviewBottomSheetFragment")
    } }

    override fun bind() {
        setUpCompletedAdapter()
        observer()
    }

    private fun observer() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.completedOrders.collect { list ->
                    completedAdapter.submitList(list)
                }
            }
        }
    }

    private fun setUpCompletedAdapter() = with(binding) {
        rvCompleted.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        val adapter = completedAdapter
        rvCompleted.adapter = adapter

        adapter.submitList(viewModel.completedOrders.value)
    }

    override fun listeners() {

    }
}