package com.example.homeworkstbc.screen

import android.os.Build
import android.os.Bundle
import androidx.annotation.RequiresApi
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.homeworkstbc.address.AddressAdapter
import com.example.homeworkstbc.address.AddressItem
import com.example.homeworkstbc.R
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentAddressBinding
import com.example.homeworkstbc.helper.FragmentKeys

class AddressFragment : BaseFragment<FragmentAddressBinding>(FragmentAddressBinding::inflate) {
    private lateinit var addressAdapter: AddressAdapter


    private var lst = listOf<AddressItem>()

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        lst = listOf(
            AddressItem(1, getString(R.string.my_home), getString(R.string.meskhishvilis_11_111)),
            AddressItem(2, getString(R.string.friend_s_home), getString(R.string.leonidze)),
        )

        parentFragmentManager.setFragmentResultListener(
            FragmentKeys.REQUEST_KEY_ADD_ADDRESS, this
        ) {
            requestKey, bundle ->
            val title = bundle.getString(FragmentKeys.KEY_TITLE) ?: ""
            val address = bundle.getString(FragmentKeys.KEY_ADDRESS) ?: ""

            addNewAddressToList(title, address)
        }

        parentFragmentManager.setFragmentResultListener(
            FragmentKeys.REQUEST_KEY_EDIT_ADDRESS, this
        ) {
            requestKey, bundle ->
            val editItem = bundle.getParcelable(FragmentKeys.KEY_EDITED_ITEM, AddressItem::class.java)

            editItem?.let {
                updateAddressInList(it)
            }
        }
    }

    private fun updateAddressInList(editedItem: AddressItem){
        val newList = lst.map { item ->
            if (item.id == editedItem.id) {
                editedItem
            }
            else {
                item
            }
        }
        lst = newList
        addressAdapter.submitList(newList)
    }


    private fun addNewAddressToList(title: String, address: String) {
        val newId = lst.size + 1
        val newItem = AddressItem(id = newId, title = title, fullAddress = address)

        lst = lst + newItem
        addressAdapter.submitList(lst)
    }


    override fun listeners() = with(binding) {
        btnAddAddress.setOnClickListener {
            val action = AddressFragmentDirections.actionAddressFragmentToAddAddressFragment()
            findNavController().navigate(action)
        }
    }

    override fun bind(){
        setUpAdapter()
    }

    private fun updateSelection(selectedId: Int) {
        val newList = lst.map { item ->
            if (item.id == selectedId) {
                item.copy(isSelected = true)
            }
            else {
                item.copy(isSelected = false)
            }
        }


        lst = newList

        addressAdapter.submitList(newList)
    }

    private fun setUpAdapter() = with(binding) {
        addressAdapter = AddressAdapter(
            onRadioSelected = { selectedId ->
                updateSelection(selectedId)
            },
            onEditSelected = { item ->
                val action = AddressFragmentDirections.actionAddressFragmentToEditFragment(item)
                findNavController().navigate(action)
            }
        )

        rvItems.layoutManager = LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false)
        rvItems.adapter = addressAdapter

        addressAdapter.submitList(lst)
    }
}