package com.example.vipian.vpn

import libv2ray.Libv2ray
import javax.inject.Inject

/** Единственное место, где мы обращаемся к библиотеке Xray. */
class XrayVersionProvider @Inject constructor() {

    fun getVersion(): String = try {
        Libv2ray.checkVersionX()
    } catch (e: Throwable) {
        "недоступно: ${e.message}"
    }
}
