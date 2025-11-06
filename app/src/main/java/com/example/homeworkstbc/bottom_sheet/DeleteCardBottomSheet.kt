package com.example.homeworkstbc.bottom_sheet

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.setFragmentResult
import com.example.homeworkstbc.databinding.BottomsheetDeleteCardBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class DeleteCardBottomSheet : BottomSheetDialogFragment() {
    private var _binding: BottomsheetDeleteCardBinding? = null
    private val binding get() = _binding!!
    private var cardIdToDelete: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        cardIdToDelete = arguments?.getInt("CARD_ID") ?: -1
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BottomsheetDeleteCardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnDelete.setOnClickListener {
            setFragmentResult("deleteRequest", bundleOf("CARD_ID" to cardIdToDelete))
            dismiss()
        }

        binding.btnCancel.setOnClickListener {
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val TAG = "DeleteCardBottomSheet"
        fun newInstance(cardId: Int): DeleteCardBottomSheet {
            return DeleteCardBottomSheet().apply {
                arguments = bundleOf("CARD_ID" to cardId)
            }
        }
    }

}