package com.teils.common.orders.data.source.local.files.orders

import android.net.Uri
import com.teils.common.orders.data.source.local.files.orders.dto.OrderFileSourceDto
import com.teils.common.orders.data.source.local.files.orders.serializers.OrderCsvSerializer
import com.teils.core.file.manager.data.source.local.files.FileManager
import com.teils.core.file.manager.utils.filetypes.FileType
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import javax.inject.Inject

internal class OrderFilesSource @Inject constructor(private val fileManager: FileManager) {

    companion object {
        private const val ORDER_FILE_PREFIX = "order_"
    }

    fun export(order: OrderFileSourceDto, fileType: FileType): Result<Unit> = runCatching {
        val fileName = "${ORDER_FILE_PREFIX}${order.id}.${fileType.extension}"

        val fileContent = when (fileType) {
            FileType.JSON -> Json.encodeToString(order)
            FileType.CSV -> OrderCsvSerializer.serialize(order)
        }

        fileManager.saveFile(fileName, fileContent)
    }

    fun import(fileUri: Uri): Result<OrderFileSourceDto> = runCatching {
        val fileType = fileManager.getFileType(fileUri)
        val content = fileManager.readFile(fileUri)

        when (fileType) {
            FileType.JSON -> Json.decodeFromString<OrderFileSourceDto>(content)
            FileType.CSV -> OrderCsvSerializer.deserialize(content)
        }
    }
}