package com.myaioffice.app

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

fun now(): Long = System.currentTimeMillis()

fun formatTime(epochMs: Long): String {
    val z = ZoneId.systemDefault()
    val dt = Instant.ofEpochMilli(epochMs).atZone(z)
    val today = LocalDate.now(z)
    val date = dt.toLocalDate()
    val time = dt.format(DateTimeFormatter.ofPattern("HH:mm", Locale.getDefault()))
    return when {
        date == today -> "Hari ini $time"
        date == today.minusDays(1) -> "Semalam $time"
        else -> dt.format(DateTimeFormatter.ofPattern("d MMM yyyy HH:mm", Locale.getDefault()))
    }
}

fun formatEpochDay(epochDay: Long?): String {
    if (epochDay == null) return "\u2014"
    return LocalDate.ofEpochDay(epochDay)
        .format(DateTimeFormatter.ofPattern("d MMM yyyy", Locale.getDefault()))
}

fun formatDay(epochDay: Long): String =
    LocalDate.ofEpochDay(epochDay).format(DateTimeFormatter.ofPattern("d MMM yyyy", Locale.getDefault()))

fun OfficeData.projectName(id: String?): String? = projects.firstOrNull { it.id == id }?.name

fun Task.isOverdue(): Boolean {
    if (status == TaskStatus.DONE || dueDate == null) return false
    return dueDate < LocalDate.now().toEpochDay()
}

fun todayEpochDay(): Long = LocalDate.now().toEpochDay()

fun millisToEpochDay(millis: Long): Long = Instant.ofEpochMilli(millis).atZone(ZoneId.systemDefault()).toLocalDate().toEpochDay()
