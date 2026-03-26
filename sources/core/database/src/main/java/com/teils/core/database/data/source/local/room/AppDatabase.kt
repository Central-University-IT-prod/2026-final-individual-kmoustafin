package com.teils.core.database.data.source.local.room

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.teils.core.database.data.source.local.room.converters.LocalDateTimeConverters
import com.teils.core.database.data.source.local.room.tables.orders.OrderEntity
import com.teils.core.database.data.source.local.room.tables.orders.OrdersDao

@Database(
    entities = [OrderEntity::class],
    version = 1,
    exportSchema = false,
)
@TypeConverters(LocalDateTimeConverters::class)
internal abstract class AppDatabase : RoomDatabase() {
    abstract fun ordersDao(): OrdersDao
}