package com.nainfigueroa.expensemanager.data.local.relation

import androidx.room3.Embedded
import androidx.room3.Relation
import com.nainfigueroa.expensemanager.data.local.entity.Category
import com.nainfigueroa.expensemanager.data.local.entity.Profile

data class ProfileWithCategories(
    @Embedded
    val profile: Profile,

    @Relation(
        parentColumns = ["id"],
        entityColumns = ["id_profile"]
    )
    val categories: List<Category>
)
