package com.nainfigueroa.expensemanager.data.local.database

import androidx.room3.Database
import androidx.room3.RoomDatabase
import com.nainfigueroa.expensemanager.data.local.dao.CategoryDao
import com.nainfigueroa.expensemanager.data.local.dao.MovementDao
import com.nainfigueroa.expensemanager.data.local.dao.ProfileDao
import com.nainfigueroa.expensemanager.data.local.entity.Category
import com.nainfigueroa.expensemanager.data.local.entity.Movement
import com.nainfigueroa.expensemanager.data.local.entity.Profile

@Database(
    entities = [
        Profile::class,
        Category::class,
        Movement::class
    ],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun profileDao(): ProfileDao
    abstract fun categoryDao(): CategoryDao
    abstract fun movementDao(): MovementDao
}