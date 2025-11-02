package com.example.homeworkstbc.order_status.adapter

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.homeworkstbc.order_status.ActiveOrdersFragment
import com.example.homeworkstbc.order_status.CompletedOrdersFragment

class OrdersPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
    override fun createFragment(position: Int): Fragment {
        return when(position) {
            0 -> ActiveOrdersFragment()
            1 -> CompletedOrdersFragment()
            else -> throw IllegalStateException("Invalid position $position")
        }
    }

    override fun getItemCount(): Int = 2
}