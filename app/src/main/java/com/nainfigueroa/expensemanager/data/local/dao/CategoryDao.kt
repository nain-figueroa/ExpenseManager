package com.nainfigueroa.expensemanager.data.local.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import com.nainfigueroa.expensemanager.data.local.entity.Category

@Dao
interface CategoryDao {
    @Insert
    suspend fun insert(category: Category)

    @Update
    suspend fun update(category: Category)

    @Delete
    suspend fun delete(category: Category)

    @Query("SELECT * FROM categories WHERE id_profile = :profileId")
    suspend fun getCategoriesWithProfile(profileId: Long): List<Category>
}