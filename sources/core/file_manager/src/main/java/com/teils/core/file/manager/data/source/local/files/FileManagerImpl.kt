package com.teils.core.file.manager.data.source.local.files

import android.content.ContentValues
import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.annotation.RequiresApi
import com.teils.core.file.manager.data.source.local.files.exceptions.FileCreationException
import com.teils.core.file.manager.data.source.local.files.exceptions.FileReadException
import com.teils.core.file.manager.utils.filetypes.FileType
import java.io.File

internal class FileManagerImpl(private val context: Context) : FileManager {

    override fun saveFile(fileName: String, content: String) =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            saveFileMediaStore(fileName, content)
        } else {
            saveFileExternalDir(fileName, content)
        }

    override fun readFile(uri: Uri): String =
        context.contentResolver.openInputStream(uri)
            ?.bufferedReader()
            ?.use { it.readText() }
            ?: throw FileReadException()

    override fun getFileType(uri: Uri): FileType =
        context.contentResolver.getType(uri)
            ?.let { mimeType -> FileType.entries.find { it.mimeTypes.contains(mimeType) } }
            ?: throw FileReadException()

    @RequiresApi(Build.VERSION_CODES.Q)
    private fun saveFileMediaStore(fileName: String, content: String) {
        val uri = context.contentResolver.insert(
            MediaStore.Downloads.EXTERNAL_CONTENT_URI,
            ContentValues().apply {
                put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
                put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS)
            },
        ) ?: throw FileCreationException()

        context.contentResolver.openOutputStream(uri)
            ?.use { it.write(content.toByteArray()) }
            ?: throw FileCreationException()
    }

    private fun saveFileExternalDir(fileName: String, content: String) =
        File(
            Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS),
            fileName,
        ).writeText(content)
}
