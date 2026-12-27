package com.nexora.vpn

import android.content.Intent
import android.net.VpnService

/**
 * Service placeholder. It deliberately does not establish a fake tunnel.
 * Integrate a maintained WireGuard or OpenVPN engine before enabling connection.
 */
class NexoraVpnService : VpnService() {
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        stopSelf(startId)
        return START_NOT_STICKY
    }
}
