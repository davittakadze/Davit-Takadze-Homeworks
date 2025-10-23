package com.example.homeworkstbc.screen

import androidx.recyclerview.widget.GridLayoutManager
import com.example.homeworkstbc.screen.Adapter
import com.example.homeworkstbc.screen.ProductItem
import com.example.homeworkstbc.R
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentStarterBinding

class StarterFragment : BaseFragment<FragmentStarterBinding>(FragmentStarterBinding::inflate) {
    private lateinit var products: List<ProductItem>

    val adapter: Adapter by lazy { Adapter() }

    override fun bind() = with(binding) {
        rvItems.layoutManager = GridLayoutManager(requireContext(), 2)
        rvItems.adapter = adapter

        products = mutableListOf(
            ProductItem(
                R.drawable.camping1, getString(R.string.belt_suit_blazer),
                getString(R.string.price), "camping"
            ),
            ProductItem(
                R.drawable.camping2,
                getString(R.string.belt_suit_blazer),
                getString(R.string.price),
                "camping"
            ),
            ProductItem(
                R.drawable.party1,
                getString(R.string.belt_suit_blazer),
                getString(R.string.price),
                "party"
            ),
            ProductItem(
                R.drawable.party2,
                getString(R.string.belt_suit_blazer),
                getString(R.string.price),
                "party"
            ),
            ProductItem(
                R.drawable.camping1,
                getString(R.string.belt_suit_blazer),
                getString(R.string.price),
                "camping"
            ),
            ProductItem(
                R.drawable.camping2,
                getString(R.string.belt_suit_blazer),
                getString(R.string.price),
                "camping"
            ),
            ProductItem(
                R.drawable.party1,
                getString(R.string.belt_suit_blazer),
                getString(R.string.price),
                "party"
            ),
            ProductItem(
                R.drawable.party2,
                getString(R.string.belt_suit_blazer),
                getString(R.string.price),
                "party"
            ),
        )

        adapter.submitList(products)

    }

    override fun listeners() = with(binding) {
        chipGroupCategories.setOnCheckedStateChangeListener { _, checkedIds ->
            val selectedCategory = when (checkedIds.firstOrNull()) {
                R.id.chipAll -> "All"
                R.id.chipCamping -> "camping"
                R.id.chipParty -> "party"
                R.id.chipBeach -> "beach"
                else -> "All"
            }

            val filtered = if (selectedCategory == "All") products
            else products.filter { it.categoryType == selectedCategory }

            adapter.submitList(filtered)
        }
    }
}