package com.iamnazmul.crypto_app_websocket.data.remote

import android.util.Log
import com.iamnazmul.crypto_app_websocket.data.model.TickerData
import com.iamnazmul.crypto_app_websocket.presentation.util.AppConstants.SOCKET_BASE_URL
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import org.json.JSONObject
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SocketManager @Inject constructor() {
    private val client = OkHttpClient()
    private var webSocket: WebSocket? = null

    fun connect(
        symbols: List<String>,
        onMessage: (tickerData: TickerData) -> Unit
    ) {
        disconnect()

        if (symbols.isEmpty()) return

        val streams = symbols.joinToString("/") { symbol -> "$symbol@ticker" }
        Log.d("URL", "${SOCKET_BASE_URL}stream?streams=$streams")
        val request = Request.Builder()
            .url("${SOCKET_BASE_URL}stream?streams=$streams")
            .build()

        webSocket = client.newWebSocket(request, object : WebSocketListener() {
            override fun onMessage(webSocket: WebSocket, text: String) {
                Log.d("socketData", text)
                val json = JSONObject(text)
                val data = json.getJSONObject("data")
                val symbol = data.getString("s").lowercase()
                val price = data.getString("c")
                val change = data.getString("p")
                val changePercentage = data.getString("P")
                val high = data.getString("h")
                val low = data.getString("l")
                val volume = data.getString("v")

                val tickerData = TickerData(
                    symbol = symbol,
                    price = price,
                    change = change,
                    changePercentage = changePercentage,
                    high = high,
                    low = low,
                    volume = volume
                )
                onMessage(tickerData)
            }
        })
    }

    fun disconnect() {
        webSocket?.cancel()
        webSocket = null
    }
}