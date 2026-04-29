package com.iamnazmul.crypto_app_websocket.domain.repository

import com.iamnazmul.crypto_app_websocket.domain.model.CryptoModel

interface Repository {
    suspend fun getMarketData(): ArrayList<CryptoModel>
}