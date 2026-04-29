package com.iamnazmul.crypto_app_websocket.presentation.view.crypto_list

import androidx.lifecycle.ViewModel
import com.iamnazmul.crypto_app_websocket.domain.model.CryptoModel
import com.iamnazmul.crypto_app_websocket.domain.store.CryptoStore
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class CryptoListViewModel @Inject constructor(
    private val cryptoStore: CryptoStore
) : ViewModel() {
    val cryptoList: ArrayList<CryptoModel>
        get() = cryptoStore.cryptoList

    fun connectSocket(
        cryptoList: ArrayList<CryptoModel>,
        onUpdate: (ArrayList<CryptoModel>) -> Unit
    ) {
        cryptoStore.connectMultipleSocket(cryptoList) { list -> onUpdate(list) }
    }
}