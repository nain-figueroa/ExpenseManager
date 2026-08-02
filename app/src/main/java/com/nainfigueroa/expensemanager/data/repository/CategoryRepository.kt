package com.nainfigueroa.expensemanager.data.repository

import com.nainfigueroa.expensemanager.data.local.dao.CategoryDao
import com.nainfigueroa.expensemanager.data.local.entity.Category

class CategoryRepository(
    private val dao: CategoryDao
) {
    suspend fun insert(category: Category){
        dao.insert(category)
    }

    suspend fun delete(category: Category){
        dao.delete(category)
    }

    suspend fun update(category: Category){
        dao.update(category)
    }

    suspend fun getCategoriesByProfile(profileId: Long): List<Category>{
        return dao.getCategoriesWithProfile(profileId)
    }
}