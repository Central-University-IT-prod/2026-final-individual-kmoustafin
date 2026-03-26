package com.teils.core.time.utils.localdatetime

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * Расширение, которое приводит объект [LocalDateTime] к строке формата **дд.мм.гггг чч:мм**
 */
fun LocalDateTime.toFormattedString(): String =
    format(DateTimeFormatter.ofPattern("dd.MM.yy HH:mm"))