package com.example.homeworkstbc.screen

import android.os.Bundle
import android.view.View
import androidx.core.os.bundleOf
import androidx.core.view.children
import androidx.fragment.app.setFragmentResult
import androidx.navigation.fragment.findNavController
import com.example.homeworkstbc.R
import com.example.homeworkstbc.card.CardItem
import com.example.homeworkstbc.common.BaseFragment
import com.example.homeworkstbc.databinding.FragmentAddCardBinding

class AddCardFragment : BaseFragment<FragmentAddCardBinding>(FragmentAddCardBinding::inflate) {
    private var currentCard = "master_card"


    override fun bind() {
        setUpStarterScreen()
    }

    override fun listeners() {
        changeCard()
        addNewCard()
        navBackWithArrowBtn()
    }

    private fun navBackWithArrowBtn() = with(binding) {
        arrowBack.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun addNewCard() = with(binding) {
        btnAddCard.setOnClickListener {
            val holderName = inputName.text.toString()
            val cardNumberInput = inputCardNumber.text.toString().trim()
            val expires = inputExpires.text.toString()
            val cvv = inputCvv.text.toString()

            if (inputsAreEmpty(holderName, cardNumberInput, expires, cvv)) return@setOnClickListener
            if (cardNumberIsValid(cardNumberInput)) return@setOnClickListener

            val validCardNumber = convertInValidFormat(cardNumberInput)

            val newCard = CardItem(1, holderName, validCardNumber, expires, currentCard)

            setFragmentResult("requestKey", bundleOf("newCard" to newCard))
            findNavController().navigateUp()
        }
    }

    private fun convertInValidFormat(cardNumberInput: String) : String = cardNumberInput.chunked(4).joinToString(" ")

    private fun cardNumberIsValid(cardNumber: String) = (cardNumber.length < 16)

    private fun inputsAreEmpty(
        holderName: String,
        cardNumber: String,
        expires: String,
        cvv: String
    ): Boolean =
        (holderName.isEmpty() || cardNumber.isEmpty() || expires.isEmpty() || cvv.isEmpty())


    private fun changeCard() = with(binding) {
        ratioGrp.setOnCheckedChangeListener { group, checkedId ->
            when (checkedId) {
                R.id.rbVisa -> {
                    includeVisa.root.visibility = View.VISIBLE
                    includeMastercard.root.visibility = View.GONE
                    currentCard = "visa"
                }

                R.id.rbMastercard -> {
                    includeVisa.root.visibility = View.GONE
                    includeMastercard.root.visibility = View.VISIBLE
                    currentCard = "master_card"
                }
            }
        }
    }

    private fun setUpStarterScreen() = with(binding) {
        includeVisa.root.visibility = View.GONE
        includeMastercard.root.visibility = View.VISIBLE
    }
}