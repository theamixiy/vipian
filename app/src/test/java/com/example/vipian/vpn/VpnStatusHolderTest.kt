package com.example.vipian.vpn

import com.example.vipian.core.model.ConnectionState
import org.junit.Assert.assertEquals
import org.junit.Test

/** Проверяем начальное состояние и обновление общего табло VPN. */
class VpnStatusHolderTest {

    @Test
    fun `в начале VPN выключен`() {
        assertEquals(ConnectionState.DISCONNECTED, VpnStatusHolder().state.value)
    }

    @Test
    fun `обновление меняет состояние`() {
        val holder = VpnStatusHolder()
        holder.update(ConnectionState.CONNECTED)
        assertEquals(ConnectionState.CONNECTED, holder.state.value)
    }
}
