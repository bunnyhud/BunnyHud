package com.nexora.vpn.data

import java.net.URI

/**
 * Metadata for a server whose configuration has been obtained from a trusted source.
 * Credentials and private keys must be stored separately and never displayed in UI.
 */
data class ServerProfile(
    val id: String,
    val name: String,
    val countryCode: String,
    val countryName: String,
    val protocol: VpnProtocol,
    val endpoint: String,
    val sourceName: String,
    val sourceUrl: String
) {
    fun isValid(): Boolean {
        if (id.isBlank() || name.isBlank() || countryCode.length != 2) return false
        if (sourceName.isBlank()) return false

        val endpointUri = parseEndpoint(endpoint) ?: return false
        val sourceUri = parseEndpoint(sourceUrl) ?: return false

        return endpointUri.host != null &&
            endpointUri.port in 1..65535 &&
            sourceUri.scheme == "https" &&
            sourceUri.host != null
    }

    private fun parseEndpoint(value: String): URI? =
        runCatching { URI(value) }.getOrNull()
}
