package com.teils.core.file.manager.data.source.local.files

import android.net.Uri
import com.teils.core.file.manager.data.source.local.files.exceptions.FileCreationException
import com.teils.core.file.manager.data.source.local.files.exceptions.FileReadException
import com.teils.core.file.manager.utils.filetypes.FileType

/**
 * # FileManager
 *
 * Общий компонент для работы с файлами. Позволяет загружать файлы из приложения на
 * устройство пользователя, а также читать уже существующие.
 */
interface FileManager {
    
    /**
     * Сохраняет текстовый файл в Downloads
     *
     * @param fileName имя файла (например, "prod.lottie")
     * @param content содержимое файла в виде строки
     *
     * @throws FileCreationException
     * */
    fun saveFile(fileName: String, content: String)

    /**
     * Получает содержимое файла по Uri
     *
     * @throws FileReadException
     */
    fun readFile(uri: Uri): String

    /**
     * Получает расширение файла
     *
     * @throws FileReadException
     */
    fun getFileType(uri: Uri): FileType
}