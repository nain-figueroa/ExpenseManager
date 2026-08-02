package com.nainfigueroa.expensemanager.data.repository

import com.nainfigueroa.expensemanager.data.local.dao.ProfileDao
import com.nainfigueroa.expensemanager.data.local.entity.Profile

class ProfileRepository(
    private val dao: ProfileDao
) {
    val profiles = dao.getAll()

    suspend fun insert(profile: Profile){
        dao.insert(profile)
    }

    suspend fun delete(profile: Profile){
        dao.delete(profile)
    }

    suspend fun update(profile: Profile){
        dao.update(profile)
    }
}