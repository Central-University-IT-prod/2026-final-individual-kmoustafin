package com.teils.common.orders.domain.repository

import android.net.Uri
import com.teils.common.orders.utils.export.OrderExportFileType
import com.teils.common.orders.utils.order.OrderModel

interface OrdersRepository {
    suspend fun getOrdersList(): List<OrderModel>
    suspend fun getOrderById(id: Long): OrderModel?
    suspend fun getSimilarOrdersById(id: Long): List<OrderModel>
    suspend fun createOrder(order: OrderModel): Long
    suspend fun deleteOrderById(id: Long)
    suspend fun exportOrder(order: OrderModel, fileType: OrderExportFileType): Result<Unit>
    suspend fun importOrder(uri: Uri): Result<Unit>
}