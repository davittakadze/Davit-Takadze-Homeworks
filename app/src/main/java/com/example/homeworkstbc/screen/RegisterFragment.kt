package com.example.homeworkstbc.screen

import android.util.Log
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.homeworkstbc.view_model.FieldsViewModel
import com.example.homeworkstbc.form.FormsSectionAdapter
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentRegisterBinding
import kotlinx.coroutines.launch

class RegisterFragment : BaseFragment<FragmentRegisterBinding>(FragmentRegisterBinding::inflate) {
    private val viewModel: FieldsViewModel by viewModels()
    private val formAdapter = FormsSectionAdapter()


    override fun bind() {
        binding.formRecyclerView.adapter = formAdapter


        viewModel.loadData(requireContext())

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.formSections.collect { sections ->
                if (sections.isNotEmpty()) {
                    Log.d("taya", "მონაცემები ჩაიტვირთა: $sections")
                    formAdapter.submitList(sections)
                }
            }
        }
    }

    override fun listeners() {
    }
}