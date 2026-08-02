package com.nainfigueroa.expensemanager.data

import androidx.room3.ColumnTypeConverter
import java.util.Date

object DateConverters {
    @ColumnTypeConverter
    fun fromTimestamp(value: Long?): Date? =
        value?.let(::Date)

    @ColumnTypeConverter
    fun toTimestamp(date: Date?): Long? =
        date?.time
}