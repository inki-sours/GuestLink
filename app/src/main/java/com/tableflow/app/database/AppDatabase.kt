package com.tableflow.app.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch


@Database(entities = [DishEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    // для вызова запросов к базе данных
    abstract fun dishDao(): DishDao

    // поля доступны из любого места программы по типу static
    companion object {
        // нужен для того чтобы остальные потоки узнали о создании бд
        @Volatile
        //  переменная для хранения  единственного экземпляра БД в памяти
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            //  synchronized(this)  защита от гонки потоков
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: run {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "tableflow_database"

                )
                    // cоздает в приложении при первом запуске базу и сохраняет ее
                    .addCallback(AppDatabaseCallback(scope))
                    .build()
                INSTANCE = instance
                instance
                    }
            }
        }
    }
    private class  AppDatabaseCallback(
        private val scope: CoroutineScope
    ): RoomDatabase.Callback(
    )  {
       // метод вызывается при создании базы данных один раз
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                  //   Все операции с диском и базами данных ДОЛЖНЫ выполняться на Dispatchers.IO, чтобы экран телефона не зависал
                scope.launch(Dispatchers.IO) {
                    database.dishDao().insertDishes(initialDishes)
                }
            }
        }
    }
}


// Начальные данные
val initialDishes = listOf(
    DishEntity(id = 1, name = "Паста Карбонара", description = "Паста с беконом и сливочным соусом", price = 490, category = "Горячие блюда", image = null),
    DishEntity(id = 2, name = "Цезарь с курицей", description = "Курица, салат, томаты и соус Цезарь", price = 420, category = "Салаты", image = null),
    DishEntity(id = 3, name = "Чизкейк", description = "Классический чизкейк", price = 320, category = "Десерты", image = null)
)
