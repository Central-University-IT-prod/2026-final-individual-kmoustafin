package com.teils.core.database.data.source.local.room.converters

import androidx.room.TypeConverter
import com.teils.core.database.data.source.local.room.encryption.EncryptionUtils
import com.teils.core.database.data.source.local.room.encryption.models.EncryptedString

internal class EncryptedStringConverter {

    @TypeConverter
    fun encrypt(value: EncryptedString?): String? {
        return value?.value?.let { EncryptionUtils.encrypt(it) }
    }

    @TypeConverter
    fun decrypt(value: String?): EncryptedString {
        return value?.let { EncryptedString(EncryptionUtils.decrypt(it)) }
            ?: EncryptedString()
    }
}