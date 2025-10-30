package com.example.homeworkstbc.screen

import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homeworkstbc.view_model.OrdersViewModel
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentOrdersBinding
import com.example.homeworkstbc.filter.FilterAdapter
import com.example.homeworkstbc.order.OrderAdapter
import kotlinx.coroutines.launch

class OrdersFragment : BaseFragment<FragmentOrdersBinding>(FragmentOrdersBinding::inflate) {
    private val viewModel: OrdersViewModel by activityViewModels()

    private val adapterFilter: FilterAdapter by lazy {
        FilterAdapter() { itemId ->
            viewModel.toggleSelect(itemId)
        }
    }
    private val adapterOrder: OrderAdapter by lazy { OrderAdapter() { itemId ->
        navigateToDetails(itemId)
    } }


    override fun bind() {
        setUpFilterAdapter()
        setUpOrdersAdapter()
        observeFilters()
        observeOrders()
    }

    private fun navigateToDetails(itemId: Int) {
        val action = OrdersFragmentDirections.actionOrdersFragmentToDetailsFragment(itemId)
        findNavController().navigate(action)
    }

    private fun setUpOrdersAdapter() = with(binding) {
        rvOrders.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        rvOrders.adapter = adapterOrder
    }

    fun setUpFilterAdapter() {
        binding.rvFilters.layoutManager =
            LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        binding.rvFilters.adapter = adapterFilter
    }

    private fun observeFilters() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.filtersList.collect { list ->
                    adapterFilter.submitList(list)
                    adapterOrder.submitList(viewModel.getFilteredOrders())
                }
            }
        }
    }

    private fun observeOrders() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle((Lifecycle.State.STARTED)) {
                viewModel.orders.collect { list ->
                    adapterOrder.submitList(viewModel.getFilteredOrders())
                }
            }
        }
    }

    override fun listeners() {
    }
}