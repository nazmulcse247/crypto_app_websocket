package com.iamnazmul.crypto_app_websocket.data.repository

import com.iamnazmul.crypto_app_websocket.data.model.toCryptoModelList
import com.iamnazmul.crypto_app_websocket.data.remote.ApiService
import com.iamnazmul.crypto_app_websocket.domain.model.CryptoModel
import com.iamnazmul.crypto_app_websocket.domain.repository.Repository
import javax.inject.Inject

class RepositoryImpl @Inject constructor(
    private val api: ApiService
) : Repository {
    override suspend fun getMarketData(): ArrayList<CryptoModel> {
        try {
            val response = api.getMarketData()
            if (response.isSuccessful) {
                return response.body()?.toCryptoModelList() ?: throw Exception()
            } else {
                throw Exception()
            }
        } catch (e: Exception) {
            throw e
        }
    }
}