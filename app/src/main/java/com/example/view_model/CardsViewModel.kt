package com.example.view_model

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import com.example.homeworkstbc.R
import com.example.homeworkstbc.card.CardItem
import com.google.gson.Gson
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class CardsViewModel(application: Application) : AndroidViewModel(application) {
    private val _cards = MutableStateFlow<List<CardItem>>(listOf())
    val cards: StateFlow<List<CardItem>> get() = _cards

    fun setCards(list: List<CardItem>) {
        _cards.value = list
    }

    init {
        loadCardsFromJson()
    }

    private fun loadCardsFromJson() {
        val context = getApplication<Application>().applicationContext
        val input = context.resources.openRawResource(R.raw.cards)
        val json = input.bufferedReader().use { it.readText() }
        _cards.value = Gson().fromJson(json, Array<CardItem>::class.java).toList()
    }
    fun deleteCard(cardId: Int) {
        val currentList = _cards.value ?: return

        val updatedList = currentList.filterNot { it.id == cardId }

        _cards.value = updatedList
    }

    fun addCard(newItem: CardItem) {
        val currentList = _cards.value

        val maxId = currentList.maxOfOrNull { it.id } ?: -1

        val newCorrectItem = newItem.copy(id = maxId + 1)

        val newList = currentList + newCorrectItem
        _cards.value = newList
    }
}