package com.nexora.vpn

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.net.VpnService
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private val pageColor = Color.rgb(13, 15, 20)
    private val cardColor = Color.rgb(28, 29, 40)
    private val accentColor = Color.rgb(174, 112, 255)
    private lateinit var connectionStatus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = pageColor
        window.navigationBarColor = pageColor

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.TOP
            setPadding(24, 38, 24, 24)
            setBackgroundColor(pageColor)
        }

        page.addView(text("NEXORA", 30, Color.WHITE, true))
        page.addView(text("VPN  /  ЗАЩИЩЁННОЕ ПОДКЛЮЧЕНИЕ", 11, accentColor, true))

        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(20, 28, 20, 24)
            setBackgroundColor(cardColor)
        }
        connectionStatus = text("Не подключено", 21, Color.WHITE, true)
        card.addView(connectionStatus)
        card.addView(text("Выберите сервер после загрузки каталога", 13, Color.LTGRAY, false))

        val connectButton = Button(this).apply {
            text = "ПОДГОТОВИТЬ VPN"
            setTextColor(Color.WHITE)
            setBackgroundColor(accentColor)
            setOnClickListener { requestVpnPermission() }
        }
        card.addView(connectButton)
        page.addView(card)

        page.addView(text("СЕРВЕРЫ", 14, accentColor, true).apply {
            setPadding(0, 30, 0, 8)
        })
        page.addView(text(
            "Каталог пока не подключён. Здесь появятся только серверы с полученными конфигурациями и проверенным источником.",
            14, Color.LTGRAY, false
        ))
        page.addView(text(
            "Важно: разрешение Android VPN само по себе не создаёт туннель. Для реального подключения требуется интегрированный VPN-движок и рабочая конфигурация сервера.",
            12, Color.GRAY, false
        ).apply { setPadding(0, 18, 0, 0) })

        setContentView(page)
    }

    private fun text(value: String, size: Int, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            text = value
            textSize = size.toFloat()
            setTextColor(color)
            if (bold) setTypeface(typeface, Typeface.BOLD)
            setPadding(0, 6, 0, 6)
        }

    private fun requestVpnPermission() {
        val permissionIntent = VpnService.prepare(this)
        if (permissionIntent == null) {
            connectionStatus.text = "Разрешение уже выдано — движок ещё не подключён"
        } else {
            startActivityForResult(permissionIntent, VPN_PERMISSION_REQUEST)
        }
    }

    @Deprecated("Deprecated by Android")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == VPN_PERMISSION_REQUEST && resultCode == RESULT_OK) {
            connectionStatus.text = "Разрешение выдано — VPN-движок ещё не подключён"
        }
    }

    private companion object {
        const val VPN_PERMISSION_REQUEST = 100
    }
}
