package com.example.homeworkstbc.screen

import android.annotation.SuppressLint
import androidx.fragment.app.setFragmentResultListener
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.card.CardItem
import com.example.homeworkstbc.card.CardsPagerAdapter
import com.example.view_model.CardsViewModel
import com.example.homeworkstbc.bottom_sheet.DeleteCardBottomSheet
import com.example.homeworkstbc.R
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentPaymentBinding
import com.google.gson.Gson
import kotlinx.coroutines.launch

class PaymentFragment : BaseFragment<FragmentPaymentBinding>(FragmentPaymentBinding::inflate) {
    private val viewModel: CardsViewModel by viewModels()
    private val cardsAdapter: CardsPagerAdapter by lazy { CardsPagerAdapter() }

    override fun bind() {
        setUpAdapter()
        observer()
    }

    private fun setUpAdapter(){
        binding.pager.adapter = cardsAdapter
        cardsAdapter.submitList(viewModel.cards.value)

        cardsAdapter.onCardLongClickListener = { item ->
            val bottomSheet = DeleteCardBottomSheet.Companion.newInstance(item.id)
            bottomSheet.show(childFragmentManager, DeleteCardBottomSheet.Companion.TAG)
        }
    }
    private fun observer() {
        lifecycleScope.launch {
            viewModel.cards.collect { newList ->
                cardsAdapter.submitList(newList)
            }
        }
    }

    @SuppressLint("NewApi")
    override fun listeners() = with(binding) {
        childFragmentManager.setFragmentResultListener("deleteRequest", viewLifecycleOwner) { requestKey, bundle ->
            val cardId = bundle.getInt("CARD_ID")
            if (cardId != -1) {
                viewModel.deleteCard(cardId)
            }
        }

        addNewCard.setOnClickListener {
            val action = PaymentFragmentDirections.actionPaymentFragmentToAddCardFragment()
            findNavController().navigate(action)
        }

        setFragmentResultListener("requestKey") { _, bundle ->
            val newCard = bundle.getParcelable("newCard", CardItem::class.java)
            newCard?.let {
                viewModel.addCard(it)
            }
        }
    }

}