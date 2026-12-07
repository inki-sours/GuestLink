package com.tableflow.app

import android.R.attr.category
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tableflow.app.database.DishEntity
import com.tableflow.app.database.DishRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn


class MenuViewModel(
    private val repository: DishRepository
) : ViewModel() {

    val dishes: StateFlow<List<MenuDish>> = repository
        .getAllDishes()
        .map { entities ->
            entities.map { entity ->
                MenuDish(
                    id = entity.id,
                    name = entity.name,
                    description = entity.description,
                    price = entity.price,
                    image = entity.image,
                    category = entity.category

                )
            }
        }
        .stateIn(
            scope = viewModelScope,
            started =
                SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )


    fun getDishesByCategory(category: String): Flow<List<DishEntity>> {
        return repository.getDishesByCategory(category)
    }
}
