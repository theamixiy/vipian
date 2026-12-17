package com.example.vipian.vpn

import android.content.Context
import androidx.core.content.ContextCompat
import com.example.vipian.core.model.ConnectionState
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

/** Пульт управления VPN для остального приложения. */
@Singleton
class VpnController @Inject constructor(
    @ApplicationContext private val context: Context,
    statusHolder: VpnStatusHolder
) {

    val state: StateFlow<ConnectionState> = statusHolder.state

    /** Разрешения должны быть получены до вызова. */
    fun connect() {
        ContextCompat.startForegroundService(context, FastikVpnService.startIntent(context))
    }

    fun disconnect() {
        context.startService(FastikVpnService.stopIntent(context))
    }
}
