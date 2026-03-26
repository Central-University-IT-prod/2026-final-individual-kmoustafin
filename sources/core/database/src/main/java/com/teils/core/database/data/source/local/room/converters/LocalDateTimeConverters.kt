package com.teils.core.database.data.source.local.room.converters

import androidx.room.TypeConverter
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneOffset

internal class LocalDateTimeConverters {

    @TypeConverter
    fun localDateTimeToEpochMillis(dateTime: LocalDateTime?): Long? =
        dateTime?.toInstant(ZoneOffset.UTC)?.toEpochMilli()

    @TypeConverter
    fun epochMillisToLocalDateTime(value: Long?): LocalDateTime? = value?.let {
        Instant.ofEpochMilli(it).atOffset(ZoneOffset.UTC).toLocalDateTime()
    }
}