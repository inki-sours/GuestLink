package com.tableflow.app

import android.app.Application
import com.tableflow.app.database.AppDatabase
import com.tableflow.app.database.DishRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob

class GuestLinkApplication: Application() {

    private val applicationScope = CoroutineScope(SupervisorJob())

    val  database by lazy {
        AppDatabase.getDatabase(this, applicationScope)
    }

    val dishRepository by lazy {
        DishRepository(database.dishDao())
    }
}