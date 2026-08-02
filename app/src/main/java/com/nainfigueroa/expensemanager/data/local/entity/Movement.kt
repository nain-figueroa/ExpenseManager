package com.nainfigueroa.expensemanager.data.local.entity

import androidx.room3.ColumnInfo
import androidx.room3.ColumnTypeConverters
import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.PrimaryKey
import com.nainfigueroa.expensemanager.data.DateConverters
import java.util.Date

@ColumnTypeConverters(DateConverters::class)
@Entity(
    tableName = "movements",
    foreignKeys = [
        ForeignKey(
            entity = Category::class,
            parentColumns = ["id"],
            childColumns = ["id_category"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Movement(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    @ColumnInfo(name = "id_category")
    val idCategory: Int,
    val title: String,
    val description: String,
    @ColumnInfo(name = "date_movement")
    val dateMovement: Date,
    val amount: Int
)
