package com.teils.common.orders.utils.export

internal sealed class OrderExportStatus {
    object NotCompleted : OrderExportStatus()
    object Error : OrderExportStatus()
    object Success : OrderExportStatus()
}