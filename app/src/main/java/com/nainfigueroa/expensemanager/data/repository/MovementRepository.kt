package com.nainfigueroa.expensemanager.data.repository

import com.nainfigueroa.expensemanager.data.local.dao.MovementDao
import com.nainfigueroa.expensemanager.data.local.entity.Movement

class MovementRepository(
    private val dao: MovementDao
) {
    suspend fun insert(movement: Movement){
        dao.insert(movement)
    }

    suspend fun delete(movement: Movement){
        dao.delete(movement)
    }

    suspend fun update(movement: Movement){
        dao.update(movement)
    }

    suspend fun getMovementsByCategory(categoryId: Long): List<Movement>{
        return dao.getMovementsWithCategory(categoryId)
    }
}