package com.example.homeworkstbc.screen

import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.R
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentStarterBinding

class StarterFragment : BaseFragment<FragmentStarterBinding>(FragmentStarterBinding::inflate) {
    override fun bind() = with(binding){
    }

    override fun listeners() = with(binding) {
        btnStartGame.setOnClickListener {

            val selectedId = rgGridSize.checkedRadioButtonId
            val gridSize = when (selectedId) {
                R.id.rb4x4 -> 4
                R.id.rb5x5 -> 5
                else -> 3
            }

            val action = StarterFragmentDirections.actionStarterFragmentToTicTacFragment(gridSize)
            findNavController().navigate(action)
        }
    }
}