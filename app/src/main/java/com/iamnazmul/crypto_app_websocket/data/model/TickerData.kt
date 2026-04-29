package com.iamnazmul.crypto_app_websocket.data.model

data class TickerData(
    val symbol: String,
    val price: String,
    val change: String,
    val changePercentage: String,
    val high: String,
    val low: String,
    val volume: String
)