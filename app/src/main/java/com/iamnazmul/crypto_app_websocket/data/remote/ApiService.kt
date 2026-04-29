package com.iamnazmul.crypto_app_websocket.data.remote
import com.iamnazmul.crypto_app_websocket.data.model.CryptoDto
import com.iamnazmul.crypto_app_websocket.presentation.util.AppConstants.CURRENCY
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("coins/markets")
    suspend fun getMarketData(@Query("vs_currency") currency: String = CURRENCY): Response<ArrayList<CryptoDto>>
}