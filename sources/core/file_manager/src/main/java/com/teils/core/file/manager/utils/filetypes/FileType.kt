package com.teils.core.file.manager.utils.filetypes

/**
 * # FileType
 *
 * Описывает типы файлов
 *
 * @param extension расширение файла в формате "json", "txt", "csv"
 * @param mimeTypes список возможных mime-типов файла в формате "application/json"
 */
enum class FileType(val extension: String, val mimeTypes: List<String>) {
    JSON(
        extension = "json",
        mimeTypes = listOf(
            "application/json",
            "text/json",
            "application/x-json",
        )
    ),
    CSV(
        extension = "csv",
        mimeTypes = listOf(
            "text/csv",
            "text/plain",
            "text/x-csv",
            "application/vnd.ms-excel",
            "application/csv",
            "application/x-csv",
            "text/comma-separated-values",
            "text/x-comma-separated-values",
            "text/tab-separated-values",
        )
    ),
}