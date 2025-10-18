package com.example.homeworkstbc

import android.annotation.SuppressLint
import android.app.Activity.RESULT_OK
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.databinding.FragmentAddUserBinding
import com.example.homeworkstbc.databinding.FragmentStarterBinding

class StarterFragment : Fragment() {
    private var _binding: FragmentStarterBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentStarterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setActiveDeletedUI()
        listeners()
    }

    private fun listeners() = with(binding) {
        btnUpdateUser.setOnClickListener {
            if (UserManager.usersContainer.isEmpty()) {
                root.showSnackBar(getString(R.string.there_are_no_users))
                return@setOnClickListener
            }

            val randomUser = UserManager.usersContainer.entries.random()

            val bundle = Bundle().apply {
                putParcelable("user", randomUser.value)
            }

            findNavController().navigate(
                R.id.action_starterFragment_to_updateUserFragment,
                bundle
            )
        }

        btnAdd.setOnClickListener {
            findNavController().navigate(R.id.action_starterFragment_to_addUserFragment)
        }
    }

    @SuppressLint("SetTextI18n")
    private fun setActiveDeletedUI() = with(binding) {
        numberOfActive.text =
            "${getString(R.string.number_of_active_users)} ${UserManager.numberOfActiveUsers}"
        numberOfDeleted.text =
            "${getString(R.string.number_of_deleted_users)} ${UserManager.numberOfDeletedUsers}"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {

        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) = StarterFragment()
    }
}