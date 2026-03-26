package com.teils.common.orders.data.mapper

import com.teils.common.orders.utils.export.OrderExportFileType
import com.teils.common.orders.utils.export.OrderExportFileType.CSV
import com.teils.common.orders.utils.export.OrderExportFileType.JSON
import com.teils.core.file.manager.utils.filetypes.FileType

internal fun OrderExportFileType.mapToFileType() = when (this) {
    JSON -> FileType.JSON
    CSV -> FileType.CSV
}