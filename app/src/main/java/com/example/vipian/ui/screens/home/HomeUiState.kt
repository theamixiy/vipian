package com.example.vipian.ui.screens.home

import com.example.vipian.core.model.ConnectionState
import com.example.vipian.core.model.SessionStats
import com.example.vipian.core.model.VpnError

/** Всё, что нужно главному экрану, чтобы нарисоваться. */
data class HomeUiState(
    val connectionState: ConnectionState = ConnectionState.DISCONNECTED,
    val ipAddress: String? = null,
    val isIpLoading: Boolean = true,
    val pingMs: Int? = null,
    val isPingLoading: Boolean = false,
    val isPingVisible: Boolean = false,
    val isAuthorized: Boolean = true,
    val error: VpnError? = null,
    val session: SessionStats = SessionStats.EMPTY
)
