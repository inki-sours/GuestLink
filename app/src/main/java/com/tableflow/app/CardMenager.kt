package com.tableflow.app

import androidx.compose.runtime.mutableStateListOf

class CardManager {
    private val items = mutableStateListOf<CardItem>()

    val cardItems: List<CardItem>
        get() = items.toList()

    val totalPrice: Int
        get() = items.sumOf { it.totalPrice }

    val totalQuantity: Int
        get() = items.sumOf { it.quantity }



    fun addDish(dish: MenuDish) {
        val index = items.indexOfFirst { it.dish.id == dish.id }

        if (index != -1) {
            val item = items[index]
            items[index] = item.copy(quantity = item.quantity + 1)
        } else {
            items.add(CardItem(dish = dish, quantity = 1))
        }
    }


    fun removeDish(dish: MenuDish) {
        val index = items.indexOfFirst { it.dish.id == dish.id }
        if (index != -1) {
            val item = items[index]
            if (item.quantity <= 1) {
                items.removeAt(index)
            } else {
                items[index] = item.copy(quantity = item.quantity - 1)
            }
        }
    }

    fun clearCard() {
        items.clear()
    }
    }
