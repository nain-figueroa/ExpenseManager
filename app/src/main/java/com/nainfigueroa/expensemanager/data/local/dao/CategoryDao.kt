package com.nainfigueroa.expensemanager.data.local.dao

import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Transaction
import androidx.room3.Update
import com.nainfigueroa.expensemanager.data.local.entity.Category
import com.nainfigueroa.expensemanager.data.local.relation.ProfileWithCategories
import kotlinx.coroutines.flow.Flow

interface CategoryDao {
    @Insert
    suspend fun insert(category: Category)

    @Update
    suspend fun update(category: Category)

    @Delete
    suspend fun delete(category: Category)

    @Transaction
    @Query("SELECT * FROM categories")
    fun getCategoriesWithProfile(): Flow<List<ProfileWithCategories>>
}