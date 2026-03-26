package com.teils.core.database.data.source.local.room.tables.orders

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.teils.core.database.data.source.local.room.AppDatabaseTables
import com.teils.core.database.data.source.local.room.converters.EncryptedStringConverter
import com.teils.core.database.data.source.local.room.encryption.models.EncryptedString
import java.time.LocalDateTime

/**
 * # OrderEntity
 *
 * Таблица с заявками на кредит
 */
@Entity(tableName = AppDatabaseTables.ORDERS)
data class OrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val isNew: Boolean = true,
    val type: String,
    val createdAt: LocalDateTime,

    @field:TypeConverters(EncryptedStringConverter::class)
    val fullName: EncryptedString = EncryptedString(),
    @field:TypeConverters(EncryptedStringConverter::class)
    val firstName: EncryptedString = EncryptedString(),
    @field:TypeConverters(EncryptedStringConverter::class)
    val secondName: EncryptedString = EncryptedString(),
    @field:TypeConverters(EncryptedStringConverter::class)
    val patronymicName: EncryptedString = EncryptedString(),
    @field:TypeConverters(EncryptedStringConverter::class)
    val passportSeries: EncryptedString,
    @field:TypeConverters(EncryptedStringConverter::class)
    val passportNumber: EncryptedString,
    @field:TypeConverters(EncryptedStringConverter::class)
    val passportIssuedBy: EncryptedString,
    @field:TypeConverters(EncryptedStringConverter::class)
    val passportDivisionCode: EncryptedString,
    @field:TypeConverters(EncryptedStringConverter::class)
    val passportIssueDate: EncryptedString,
    @field:TypeConverters(EncryptedStringConverter::class)
    val registrationAddress: EncryptedString,
    @field:TypeConverters(EncryptedStringConverter::class)
    val inn: EncryptedString,
    @field:TypeConverters(EncryptedStringConverter::class)
    val snils: EncryptedString,

    @field:TypeConverters(EncryptedStringConverter::class)
    val email: EncryptedString = EncryptedString(),
    @field:TypeConverters(EncryptedStringConverter::class)
    val phoneNumber: EncryptedString,
    val postalCode: String = "",
    val employerName: String,
    val employerINN: String,
    @field:TypeConverters(EncryptedStringConverter::class)
    val monthlyIncome: EncryptedString,
    val monthlyIncomeCurrency: String,

    val loanAmount: String = "",
    val loanAmountCurrency: String = "",
    val loanDurationYears: Int = 1,
    val leasingGoal: String = "",
    val objectToBuy: String = "",
    val vehicleToBuy: String = "",
)