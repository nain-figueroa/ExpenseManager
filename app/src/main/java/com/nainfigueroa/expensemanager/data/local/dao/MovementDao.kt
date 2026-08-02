package com.nainfigueroa.expensemanager.data.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import com.nainfigueroa.expensemanager.data.local.entity.Movement

@Dao
interface MovementDao {
    @Insert
    suspend fun insert(movement: Movement)

    @Update
    suspend fun update(movement: Movement)

    @Delete
    suspend fun delete(movement: Movement)
    @Query("SELECT * FROM movements WHERE id_category = :categoryId")
    suspend fun getMovementsWithCategory(categoryId: Long): List<Movement>
}