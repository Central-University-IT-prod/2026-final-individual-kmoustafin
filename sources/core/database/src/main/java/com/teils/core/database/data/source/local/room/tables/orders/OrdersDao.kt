package com.teils.core.database.data.source.local.room.tables.orders

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.teils.core.database.data.source.local.room.AppDatabaseTables

/**
 * # OrdersDao
 *
 * Dao таблицы с заявками на кредит
 */
@Dao
interface OrdersDao {
    @Query("SELECT * FROM ${AppDatabaseTables.ORDERS}")
    suspend fun getAllOrders(): List<OrderEntity>

    @Query("SELECT * FROM ${AppDatabaseTables.ORDERS} WHERE id = :id")
    suspend fun getOrderById(id: Long): OrderEntity?

    @Query(
        """
        SELECT * FROM ${AppDatabaseTables.ORDERS} 
        WHERE type = (SELECT type FROM ${AppDatabaseTables.ORDERS} WHERE id = :id)
        AND id != :id
        """
    )
    suspend fun getSimilarOrdersById(id: Long): List<OrderEntity>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertOrder(order: OrderEntity): Long

    @Query("DELETE FROM ${AppDatabaseTables.ORDERS} WHERE id = :id")
    suspend fun deleteOrderById(id: Long)

    @Query("UPDATE ${AppDatabaseTables.ORDERS} SET isNew = 0 WHERE isNew = 1")
    suspend fun markAllAsNotNew()
}