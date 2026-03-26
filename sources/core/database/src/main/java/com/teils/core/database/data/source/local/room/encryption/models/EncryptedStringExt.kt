package com.teils.core.database.data.source.local.room.encryption.models

val String.encrypted
    get() = EncryptedString(this)