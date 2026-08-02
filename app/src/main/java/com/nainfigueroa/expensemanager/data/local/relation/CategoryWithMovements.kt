package com.nainfigueroa.expensemanager.data.local.relation

import androidx.room3.Embedded
import androidx.room3.Relation
import com.nainfigueroa.expensemanager.data.local.entity.Category
import com.nainfigueroa.expensemanager.data.local.entity.Movement

data class CategoryWithMovements(
    @Embedded
    val category: Category,

    @Relation(
        parentColumns = ["id"],
        entityColumns = ["id_category"]
    )
    val movements: Movement
)
