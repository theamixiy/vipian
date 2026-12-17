package com.example.vipian.domain.repository

/** Источник публичного IP-адреса устройства. */
interface IpRepository {

    /** Возвращает IP или null, если все источники недоступны. */
    suspend fun getPublicIp(): String?
}
