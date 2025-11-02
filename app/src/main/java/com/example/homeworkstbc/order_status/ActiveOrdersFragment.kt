package com.example.homeworkstbc.order_status

import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homeworkstbc.view_model.OrdersViewModel
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentActiveOrdersBinding
import com.example.homeworkstbc.order_status.adapter.ActiveAdapter

class ActiveOrdersFragment : BaseFragment<FragmentActiveOrdersBinding>(FragmentActiveOrdersBinding::inflate) {
    private val viewModel: OrdersViewModel by activityViewModels()
    private val activeAdapter: ActiveAdapter by lazy { ActiveAdapter() }

    override fun bind() = with(binding) {
        rvActive.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        val adapter = activeAdapter
        rvActive.adapter = adapter

        adapter.submitList(viewModel.activOrders.value)
    }

    override fun listeners() {

    }


}