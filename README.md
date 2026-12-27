# NEXORA VPN

Android VPN client foundation. Kotlin + Gradle.

## Current implementation
- Android project structure and Gradle configuration.
- Dark NEXORA VPN starter screen.
- Android VPN permission request.
- VPN service declaration.

## Not implemented yet
- WireGuard/OpenVPN tunnel engines.
- Trusted server catalog and configuration import.
- Real connection, routing, DNS, and leak testing.

A VPN permission prompt is not a working VPN. Do not treat this foundation as
protecting network traffic. Public free VPN servers may be operated by unknown
parties and can be unreliable or collect traffic metadata.

## Build
Open the repository in Android Studio with JDK 17 and sync Gradle.
