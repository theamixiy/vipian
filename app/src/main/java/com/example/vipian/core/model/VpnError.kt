package com.example.vipian.core.model

/** Причины, по которым VPN не включился или не заработал. */
enum class VpnError {
    INVALID_SERVER_LINK,
    TUNNEL_NOT_CREATED,
    CORE_START_FAILED,
    SERVER_UNREACHABLE,
    UNKNOWN
}
