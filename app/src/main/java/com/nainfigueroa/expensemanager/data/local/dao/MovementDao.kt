package com.nainfigueroa.expensemanager.data.local.dao

import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Update
import com.nainfigueroa.expensemanager.data.local.entity.Movement
import com.nainfigueroa.expensemanager.data.local.relation.CategoryWithMovements
import kotlinx.coroutines.flow.Flow

interface MovementDao {
    @Insert
    suspend fun insert(movement: Movement)

    @Update
    suspend fun update(movement: Movement)

    @Delete
    suspend fun delete(movement: Movement)

    @Transaction
    @Query("SELECT * FROM movements")
    fun getMovementsWithCategory(): Flow<List<CategoryWithMovements>>
}