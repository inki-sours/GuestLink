package com.tableflow.app.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface DishDao {
// получаем все блюда из базы
    @Query("SELECT * FROM dishes ORDER BY id ASC")
    fun getAllDishes(): Flow<List<DishEntity>>

// получаем определенную категорию блюд
    @Query("SELECT * FROM dishes WHERE category = :category")
    fun getDishesByCategory(category: String): Flow<List<DishEntity>>

// обновляем список блюд если оно уже есть то обновляем его в фоновом потоке
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDishes(dishes: List<DishEntity>)

// добавляем блюдо в базу если оно уже было то обновляем его
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDish(dish: DishEntity)

// удаляем блюдо из базы по id
    @Query("DELETE FROM dishes WHERE id = :id")
    suspend fun deleteDish(id: Int)

}
