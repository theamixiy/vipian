package com.example.vipian.core.common

import java.util.Locale

/**
 * Функции, которые превращают числа в читаемый текст.
 * Это «чистые» функции: результат зависит только от аргументов.
 */
object Formatters {

    private val UNITS = arrayOf("Б", "КБ", "МБ", "ГБ", "ТБ")

    /** 512 → «512 Б», 1536 → «1.5 КБ». */
    fun formatBytes(bytes: Long, locale: Locale = Locale.getDefault()): String {
        var value = bytes.coerceAtLeast(0).toDouble()
        var unitIndex = 0

        while (value >= 1024 && unitIndex < UNITS.lastIndex) {
            value /= 1024
            unitIndex++
        }

        return if (unitIndex == 0) {
            "${value.toLong()} ${UNITS[0]}"
        } else {
            String.format(locale, "%.1f %s", value, UNITS[unitIndex])
        }
    }

    /** Тот же формат с добавкой «/с». */
    fun formatSpeed(bytesPerSecond: Long, locale: Locale = Locale.getDefault()): String =
        formatBytes(bytesPerSecond, locale) + "/с"

    /** 75 → «01:15», 3725 → «1:02:05». */
    fun formatDuration(totalSeconds: Long): String {
        val seconds = totalSeconds.coerceAtLeast(0)
        val hours = seconds / 3600
        val minutes = (seconds % 3600) / 60
        val rest = seconds % 60

        return if (hours > 0) {
            String.format(Locale.ROOT, "%d:%02d:%02d", hours, minutes, rest)
        } else {
            String.format(Locale.ROOT, "%02d:%02d", minutes, rest)
        }
    }
}
