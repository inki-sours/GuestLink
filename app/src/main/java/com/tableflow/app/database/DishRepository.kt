package com.tableflow.app.database

import kotlinx.coroutines.flow.Flow

class DishRepository(private val dishDao: DishDao) {
    fun getAllDishes(): Flow<List<DishEntity>> = dishDao.getAllDishes()

    fun getDishesByCategory(category: String): Flow<List<DishEntity>> {
        return if (category == "Все") {
            dishDao.getAllDishes()
        } else {
            dishDao.getDishesByCategory(category)
        }
    }
    suspend fun  insertDish(dish:DishEntity){
dishDao.insertDish(dish)
    }
    suspend fun deleteDish(id: Int) {
        dishDao.deleteDish(id)
    }

}