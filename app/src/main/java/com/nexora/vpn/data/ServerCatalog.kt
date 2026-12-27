package com.nexora.vpn.data

/**
 * The catalog intentionally starts empty.
 *
 * A server is added only after its provider, protocol, endpoint and configuration
 * have been checked. Never populate this list with invented or unverified nodes.
 */
class ServerCatalog(
    private val profiles: List<ServerProfile> = emptyList()
) {
    fun availableServers(): List<ServerProfile> =
        profiles.filter(ServerProfile::isValid)

    fun findById(id: String): ServerProfile? =
        availableServers().firstOrNull { it.id == id }
}
