package com.example.vipian.vpn

import com.example.vipian.core.model.VpnError

/** Ошибка запуска VPN с кодом этапа и исходной причиной. */
class VpnStartException(
    val error: VpnError,
    cause: Throwable? = null
) : Exception(cause?.message, cause)
