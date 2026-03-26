package com.teils.common.orders.data.repository

import android.net.Uri
import com.teils.common.orders.data.mapper.mapToFileType
import com.teils.common.orders.data.mapper.mapToOrderDto
import com.teils.common.orders.data.mapper.mapToOrderEntity
import com.teils.common.orders.data.mapper.mapToOrderModel
import com.teils.common.orders.data.repository.exceptions.OrderAlreadyExistsException
import com.teils.common.orders.data.source.local.files.orders.OrderFilesSource
import com.teils.common.orders.domain.repository.OrdersRepository
import com.teils.common.orders.utils.export.OrderExportFileType
import com.teils.common.orders.utils.order.OrderModel
import com.teils.core.database.data.source.local.room.tables.orders.OrdersDao
import javax.inject.Inject

internal class OrdersRepositoryImpl @Inject constructor(
    private val ordersDao: OrdersDao,
    private val orderFilesSource: OrderFilesSource,
) : OrdersRepository {

    override suspend fun getOrdersList(): List<OrderModel> {
        val orders = ordersDao.getAllOrders().map { it.mapToOrderModel() }
        ordersDao.markAllAsNotNew()
        return orders
    }

    override suspend fun getOrderById(id: Long): OrderModel? =
        ordersDao.getOrderById(id)?.mapToOrderModel()

    override suspend fun getSimilarOrdersById(id: Long): List<OrderModel> =
        ordersDao.getSimilarOrdersById(id).map { it.mapToOrderModel() }

    override suspend fun createOrder(order: OrderModel) =
        ordersDao.insertOrder(order.mapToOrderEntity())

    override suspend fun deleteOrderById(id: Long) =
        ordersDao.deleteOrderById(id)

    override suspend fun exportOrder(
        order: OrderModel,
        fileType: OrderExportFileType
    ): Result<Unit> = orderFilesSource.export(order.mapToOrderDto(), fileType.mapToFileType())

    override suspend fun importOrder(uri: Uri): Result<Unit> =
        orderFilesSource.import(uri).mapCatching { files ->
            val order = files.mapToOrderModel()
            val insertResult = ordersDao.insertOrder(order.mapToOrderEntity())

            if (insertResult == -1L) throw OrderAlreadyExistsException()
        }
}