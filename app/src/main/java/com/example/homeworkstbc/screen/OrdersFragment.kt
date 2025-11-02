package com.example.homeworkstbc.screen

import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentOrdersBinding
import com.example.homeworkstbc.order_status.adapter.OrdersPagerAdapter
import com.google.android.material.tabs.TabLayoutMediator

class OrdersFragment : BaseFragment<FragmentOrdersBinding>(FragmentOrdersBinding::inflate) {
    override fun bind() = with(binding) {
        val viewPager = pager
        val tabLayout = tabLayout

        val adapter = OrdersPagerAdapter(this@OrdersFragment)
        viewPager.adapter = adapter

        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            when(position) {
                0 -> tab.text = "Active"
                1 -> tab.text = "Completed"
            }
        }.attach()
    }

    override fun listeners() {

    }
}