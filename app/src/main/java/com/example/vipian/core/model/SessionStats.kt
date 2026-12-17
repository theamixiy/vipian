package com.example.vipian.core.model

/** Статистика текущего VPN-подключения; форматированием занимается экран. */
data class SessionStats(
    val uploadBytes: Long = 0,
    val downloadBytes: Long = 0,
    val uploadSpeed: Long = 0,
    val downloadSpeed: Long = 0,
    val elapsedSeconds: Long = 0
) {
    companion object {
        val EMPTY = SessionStats()
    }
}
