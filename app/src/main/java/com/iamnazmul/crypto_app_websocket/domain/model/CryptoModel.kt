package com.iamnazmul.crypto_app_websocket.domain.model

import java.io.Serializable

data class CryptoModel(
    val id: String,
    val symbol: String,
    val symbolWithCurrency: String,
    val socketSymbol: String,
    val name: String,
    val image: String,
    val price: String,
    val change: String,
    val changePercentage: String,
    val high: String,
    val low: String,
    val volume: String,
    val marketCap: String,
) : Serializable
