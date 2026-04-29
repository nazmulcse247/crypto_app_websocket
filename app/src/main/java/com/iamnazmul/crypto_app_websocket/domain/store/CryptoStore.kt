package com.iamnazmul.crypto_app_websocket.domain.store

import com.iamnazmul.crypto_app_websocket.data.remote.SocketManager
import com.iamnazmul.crypto_app_websocket.domain.model.CryptoModel
import com.iamnazmul.crypto_app_websocket.domain.repository.Repository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CryptoStore @Inject constructor(
    private val repository: Repository,
    private val socket: SocketManager
) {
    private var _cryptoList: ArrayList<CryptoModel> = ArrayList()
    val cryptoList: ArrayList<CryptoModel>
        get() = _cryptoList


    suspend fun setCryptos() {
        try {
            val cryptoList = repository.getMarketData()
            _cryptoList = cryptoList
        } catch (e: Exception) {
            throw e
        }
    }

    fun connectMultipleSocket(
        cryptoModelList: ArrayList<CryptoModel>,
        onUpdate: (list: ArrayList<CryptoModel>) -> Unit
    ) {
        val symbolList = cryptoModelList.map { cryptoModel -> cryptoModel.socketSymbol }.toList()
        socket.connect(symbolList) { tickerData ->
            val updatedList = ArrayList(_cryptoList.map { cryptoModel ->
                if (cryptoModel.socketSymbol == tickerData.symbol) {
                    cryptoModel.copy(
                        price = tickerData.price,
                        change = tickerData.change,
                        changePercentage = tickerData.changePercentage,
                        high = tickerData.high,
                        low = tickerData.low,
                        volume = tickerData.volume
                    )
                } else {
                    cryptoModel
                }
            })
            _cryptoList = updatedList
            onUpdate(_cryptoList)
        }
    }

    fun connectSingleSocket(
        cryptoModel: CryptoModel,
        onUpdate: (cryptoModel: CryptoModel) -> Unit
    ) {
        val symbolList = ArrayList<String>()
        symbolList.add(cryptoModel.socketSymbol)

        socket.connect(symbolList) { tickerData ->
            val updatedCryptoModel = cryptoModel.copy(
                price = tickerData.price,
                change = tickerData.change,
                changePercentage = tickerData.changePercentage,
                high = tickerData.high,
                low = tickerData.low,
                volume = tickerData.volume
            )

            val index = _cryptoList.indexOfFirst { it.id == cryptoModel.id }
            if (index != -1) _cryptoList[index] = updatedCryptoModel

            onUpdate(updatedCryptoModel)
        }
    }

    fun getCryptoById(id: String): CryptoModel? {
        return _cryptoList.firstOrNull { it.id == id }
    }

    fun getCryptoBySocketSymbol(socketSymbol: String): CryptoModel? {
        return _cryptoList.firstOrNull { it.socketSymbol == socketSymbol }
    }
}